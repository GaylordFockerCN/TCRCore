package com.p1nero.crcore.util;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.file.AtomicMoveNotSupportedException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.security.DigestInputStream;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.HexFormat;
import java.util.List;
import java.util.Properties;
import java.util.UUID;
import java.util.regex.Pattern;

final class DimensionPresetSync {
    private static final Pattern FILE = Pattern.compile("(region|entities|poi)/(r\\.-?\\d+\\.-?\\d+\\.mca|c\\.-?\\d+\\.-?\\d+\\.mcc)");

    static boolean install(Path source, Path root, String name) throws IOException {
        Path destination = root.resolve("dimensions/cr_core").resolve(name);
        Path manifest = root.resolve("cr_core/dim_presets").resolve(name + ".sha256");
        Properties previous = new Properties();
        if (Files.isRegularFile(manifest)) {
            try (InputStream input = Files.newInputStream(manifest)) {
                previous.load(input);
            } catch (IllegalArgumentException corrupted) {
                previous.clear();
            }
        }
        Properties hashes = new Properties();
        for (String folder : List.of("region", "entities", "poi")) {
            Path directory = source.resolve(folder);
            if (!Files.isDirectory(directory)) continue;
            try (var files = Files.list(directory)) {
                for (Path file : files.toList()) {
                    String relative = folder + "/" + file.getFileName();
                    if (FILE.matcher(relative).matches() && Files.isRegularFile(file)) {
                        hashes.setProperty(relative, sha256(file));
                    }
                }
            }
        }
        if (hashes.stringPropertyNames().stream().noneMatch(key -> key.startsWith("region/r."))) {
            throw new IOException("No region files in " + source);
        }
        if (hashes.equals(previous) && hashes.stringPropertyNames().stream().allMatch(key -> Files.isRegularFile(destination.resolve(key)))) {
            return false;
        }
        Files.createDirectories(manifest.getParent());
        Path backup = root.resolve("cr_core/preset_backups").resolve(name).resolve(UUID.randomUUID().toString());
        for (String relative : hashes.stringPropertyNames()) {
            Path target = destination.resolve(relative);
            Files.createDirectories(target.getParent());
            Path temporary = Files.createTempFile(target.getParent(), ".preset-", ".tmp");
            try {
                Files.copy(source.resolve(relative), temporary, StandardCopyOption.REPLACE_EXISTING);
                if (!sha256(temporary).equals(hashes.getProperty(relative))) {
                    throw new IOException("Preset changed while copying " + relative);
                }
                if (Files.exists(target)) {
                    Files.createDirectories(backup.resolve(relative).getParent());
                    Files.copy(target, backup.resolve(relative));
                }
                replace(temporary, target);
            } finally {
                Files.deleteIfExists(temporary);
            }
        }
        for (String relative : previous.stringPropertyNames()) {
            if (!FILE.matcher(relative).matches() || hashes.containsKey(relative)) continue;
            Path obsolete = destination.resolve(relative);
            if (Files.isRegularFile(obsolete)) {
                Files.createDirectories(backup.resolve(relative).getParent());
                Files.move(obsolete, backup.resolve(relative));
            }
        }
        Path pending = Files.createTempFile(manifest.getParent(), name, ".tmp");
        try {
            try (OutputStream output = Files.newOutputStream(pending)) {
                hashes.store(output, "SHA-256");
            }
            replace(pending, manifest);
        } finally {
            Files.deleteIfExists(pending);
        }
        return true;
    }

    private static void replace(Path source, Path destination) throws IOException {
        try {
            Files.move(source, destination, StandardCopyOption.ATOMIC_MOVE, StandardCopyOption.REPLACE_EXISTING);
        } catch (AtomicMoveNotSupportedException unsupported) {
            Files.move(source, destination, StandardCopyOption.REPLACE_EXISTING);
        }
    }

    private static String sha256(Path file) throws IOException {
        try {
            MessageDigest digest = MessageDigest.getInstance("SHA-256");
            try (var input = new DigestInputStream(Files.newInputStream(file), digest)) {
                input.transferTo(OutputStream.nullOutputStream());
            }
            return HexFormat.of().formatHex(digest.digest());
        } catch (NoSuchAlgorithmException unavailable) {
            throw new IllegalStateException(unavailable);
        }
    }
}
