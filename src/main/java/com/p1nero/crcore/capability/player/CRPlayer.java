package com.p1nero.crcore.capability.player;

import com.github.L_Ender.cataclysm.init.ModItems;
import com.p1nero.crcore.CRCoreMod;
import com.p1nero.crcore.compat.ftb.FTBTeamUtils;
import com.p1nero.crcore.network.CRPacketHandler;
import com.p1nero.crcore.network.packet.clientbound.SyncCRPlayerPacket;
import com.p1nero.crcore.util.ItemUtils;
import com.p1nero.fast_tpa.network.PacketRelay;
import com.yesman.epicskills.registry.entry.EpicSkillsItems;
import java.util.UUID;
import net.minecraft.ChatFormatting;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.NbtUtils;
import net.minecraft.network.chat.Component;
import net.minecraft.network.protocol.game.ClientboundSoundPacket;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.registries.ForgeRegistries;
import org.jetbrains.annotations.Nullable;
import yesman.epicfight.world.entity.ai.attribute.EpicFightAttributes;

public class CRPlayer {
    @Nullable
    private final Player original;
    public static final String PLAYER_NAME = "player_name";
    private int sardine;
    public static int SARDINE_COUNT;
    private CompoundTag data = new CompoundTag();
    private double healthAdder = 0;

    private int tickAfterBless;
    private BlockPos blessPos = BlockPos.ZERO;
    private Item blessItem;

    //=======指路粒子=====
    private int spawnParticleTimer = 0;
    private final int particleCount = 20;
    private Vec3 from = Vec3.ZERO;
    private Vec3 dir = Vec3.ZERO;

    public CRPlayer(@Nullable Player player) {
        this.original = player;
    }

    public void setSardine(int sardine) {
        this.sardine = sardine;
    }

    public int getSardine() {
        return sardine;
    }

    public static void updateSardineCount(ServerPlayer serverPlayer) {
        if(serverPlayer.server.isSingleplayer()) {
            SARDINE_COUNT = CRCapabilityProvider.getCRPlayer(serverPlayer).sardine;
        }
    }

    public double getHealthAdder() {
        return healthAdder;
    }

    public void setHealthAdder(double healthAdder) {
        this.healthAdder = healthAdder;
    }

    public void setTickAfterBless(int tickAfterBless) {
        this.tickAfterBless = tickAfterBless;
    }

    public void setBlessItem(Item blessItem) {
        this.blessItem = blessItem;
    }

    public boolean inBlessing() {
        return this.tickAfterBless > 1;
    }

    public void setBlessPos(BlockPos blessPos) {
        this.blessPos = blessPos;
    }

    public boolean getBoolean(String key) {
        return data.getBoolean(key);
    }

    public double getDouble(String key) {
        return data.getDouble(key);
    }

    public String getString(String key) {
        return data.getString(key);
    }

    public void putBoolean(String key, boolean value) {
        data.putBoolean(key, value);
    }

    public void putDouble(String key, double value) {
        data.putDouble(key, value);
    }

    public void putString(String key, String value) {
        data.putString(key, value);
    }

    public CompoundTag getData() {
        return data;
    }

    public CompoundTag saveNBTData(CompoundTag tag) {
        tag.put("customDataManager", data);
        tag.putDouble("healthAdder", healthAdder);

        tag.putInt("tickAfterBless", tickAfterBless);
        if(blessPos != null) {
            tag.put("blessPos", NbtUtils.writeBlockPos(blessPos));
        }
        if(blessItem != null &&ForgeRegistries.ITEMS.containsValue(blessItem)) {
            tag.putString("blessItem", ForgeRegistries.ITEMS.getKey(blessItem).toString());
        }

        tag.putInt("sardine", sardine);
        return tag;
    }

    public void loadNBTData(CompoundTag tag) {
        data = tag.getCompound("customDataManager");
        healthAdder = tag.getDouble("healthAdder");

        tickAfterBless = tag.getInt("tickAfterBless");
        ResourceLocation blessItemId = ResourceLocation.tryParse(tag.getString("blessItem"));
        blessItem = blessItemId == null ? null : ForgeRegistries.ITEMS.getValue(blessItemId);
        blessPos = NbtUtils.readBlockPos(tag.getCompound("blessPos"));

        sardine = tag.getInt("sardine");
    }

    /**
     * 给ftb团队用的
     */
    public boolean copyFromFTBTeamMember(ServerPlayer serverPlayer) {
        return copyFromFTBTeamMember(CRCapabilityProvider.getCRPlayer(serverPlayer));
    }

    /**
     * @param old 被复制的
     * @return 复制或被复制
     */
    public boolean copyFromFTBTeamMember(CRPlayer old) {
        if(this == old) {
            return false;
        }
        if (old.healthAdder < this.healthAdder) {
            old.copyFrom(this);
            return false;
        }
        this.copyFrom(old);
        return true;
    }

    public void copyFrom(CRPlayer old) {
        this.data = old.data.copy();
        this.healthAdder = old.healthAdder;

        this.tickAfterBless = old.tickAfterBless;

        this.sardine = old.sardine;
    }

    public void clear() {
        copyFrom(new CRPlayer(original));
    }

    public void playDirectionParticle(Vec3 from, Vec3 to) {
        this.from = from;
        this.dir = to.subtract(from).normalize();
        this.spawnParticleTimer = this.particleCount;
    }

    public void syncToClient(ServerPlayer serverPlayer) {
        PacketRelay.sendToPlayer(CRPacketHandler.INSTANCE, new SyncCRPlayerPacket(saveNBTData(new CompoundTag())), serverPlayer);
    }

    public void tick(Player player) {
        if (player instanceof ServerPlayer serverPlayer) {
            ServerLevel serverLevel = serverPlayer.serverLevel();

            handleBless(serverLevel, serverPlayer);
            handleParticle(serverPlayer);

        }
    }

    /**
     * 传送石冷却，6000tick后再完成充能
     */

    private void handleParticle(ServerPlayer serverPlayer) {
        double step = 5.0 / particleCount;
        if (spawnParticleTimer > 0) {
            spawnParticleTimer--;
            for (int i = particleCount - spawnParticleTimer; i <= particleCount; i++) {
                ParticleOptions particle = ParticleTypes.END_ROD;
                double distance = i * step;
                Vec3 particlePos = from.add(dir.scale(distance).add(0, i * 0.1, 0));
                serverPlayer.serverLevel().sendParticles(
                        particle,
                        particlePos.x,
                        particlePos.y,
                        particlePos.z,
                        0,
                        dir.x, dir.y, dir.z,
                        0.1f
                );
            }
        }
    }

    private void handleBless(ServerLevel serverLevel, ServerPlayer serverPlayer) {
        //女神像祈福
        if (tickAfterBless > 0) {
            tickAfterBless--;
            if (tickAfterBless % 10 == 0) {
                // 计算进度比例 (从100到1，所以进度是1.0到0.01)
                float progress = 1.0f - (tickAfterBless / 100.0f);

                // 播放紫水晶音效，音调随进度逐渐增高
                float pitch = 0.5f + progress * 1.5f; // 从0.5到2.0
                serverLevel.playSound(null, blessPos, SoundEvents.AMETHYST_BLOCK_CHIME,
                        SoundSource.AMBIENT, 3.0F, pitch);

                // 如果进度较高，额外播放一个音效增加史诗感
                if (progress > 0.7f) {
                    serverLevel.playSound(null, blessPos, SoundEvents.BEACON_AMBIENT,
                            SoundSource.AMBIENT, 3.0F, 0.8f + progress * 0.4f);
                }

                double centerX = blessPos.getX() + 0.5;
                double centerY = blessPos.getY() + 1.0;
                double centerZ = blessPos.getZ() + 0.5;

                // 根据进度计算粒子半径和数量（随进度增加而增大）
                double baseRadius = 2.0;
                double maxRadius = 6.0;
                double currentRadius = baseRadius + (maxRadius - baseRadius) * progress;

                int baseParticleCount = 8;
                int maxParticleCount = 32;
                int currentParticleCount = baseParticleCount + (int) ((maxParticleCount - baseParticleCount) * progress);

                // 在水平面上创建圆形粒子效果
                for (int i = 0; i < currentParticleCount; i++) {
                    double angle = 2 * Math.PI * i / currentParticleCount;

                    double x = centerX + currentRadius * Math.cos(angle);
                    double z = centerZ + currentRadius * Math.sin(angle);
                    double y = centerY + serverLevel.random.nextDouble() * 2.0;

                    // 从圆周向中心发射粒子
                    double speedX = (centerX - x) * 0.1;
                    double speedZ = (centerZ - z) * 0.1;
                    double speedY = 0.1;

                    serverLevel.sendParticles(ParticleTypes.END_ROD,
                            x, y, z,
                            1,
                            speedX, speedY, speedZ,
                            0.05);
                }

                // 在垂直方向上也创建粒子效果，数量也随进度增加
                int baseVerticalCount = 4;
                int maxVerticalCount = 12;
                int currentVerticalCount = baseVerticalCount + (int) ((maxVerticalCount - baseVerticalCount) * progress);

                double verticalRadius = 1.5 + progress * 2.5; // 垂直粒子半径也从1.5到4.0

                for (int i = 0; i < currentVerticalCount; i++) {
                    double angle = 2 * Math.PI * i / currentVerticalCount;

                    double x = centerX + verticalRadius * Math.cos(angle);
                    double z = centerZ + verticalRadius * Math.sin(angle);

                    // 从底部向上发射粒子
                    serverLevel.sendParticles(ParticleTypes.END_ROD,
                            x, centerY - 1, z,
                            1,
                            0, 0.2, 0,
                            0.02);
                }

                // 在中心位置添加一些随机粒子，数量也随进度增加
                int baseRandomCount = 3;
                int maxRandomCount = 10;
                int currentRandomCount = baseRandomCount + (int) ((maxRandomCount - baseRandomCount) * progress);

                for (int i = 0; i < currentRandomCount; i++) {
                    double offsetX = (serverLevel.random.nextDouble() - 0.5) * 2.0;
                    double offsetY = serverLevel.random.nextDouble() * 2.0;
                    double offsetZ = (serverLevel.random.nextDouble() - 0.5) * 2.0;

                    serverLevel.sendParticles(ParticleTypes.END_ROD,
                            centerX + offsetX, centerY + offsetY, centerZ + offsetZ,
                            1,
                            0, 0, 0,
                            0.1);
                }
            }
            //加血加耐
            if (tickAfterBless == 0) {
                final double oldAdder = healthAdder;
                ItemStack item = blessItem == null ? serverPlayer.getMainHandItem() : blessItem.getDefaultInstance();
                if (item.is(ModItems.STORM_EYE.get())  && !PlayerDataManager.stormEyeBlessed.get(serverPlayer)) {
                    healthAdder += 2.0;
                    PlayerDataManager.stormEyeBlessed.put(serverPlayer, true);
                } else if (item.is(ModItems.ABYSS_EYE.get()) && !PlayerDataManager.abyssEyeBlessed.get(serverPlayer)) {
                    healthAdder += 2.0;
                    PlayerDataManager.abyssEyeBlessed.put(serverPlayer, true);
                } else if (item.is(ModItems.DESERT_EYE.get()) && !PlayerDataManager.desertEyeBlessed.get(serverPlayer)) {
                    healthAdder += 2.0;
                    PlayerDataManager.desertEyeBlessed.put(serverPlayer, true);
                } else if (item.is(ModItems.CURSED_EYE.get()) && !PlayerDataManager.cursedEyeBlessed.get(serverPlayer)) {
                    healthAdder += 2.0;
                    PlayerDataManager.cursedEyeBlessed.put(serverPlayer, true);
                } else if (item.is(ModItems.FLAME_EYE.get()) && !PlayerDataManager.flameEyeBlessed.get(serverPlayer)) {
                    healthAdder += 2.0;
                    serverPlayer.connection.send(new ClientboundSoundPacket(BuiltInRegistries.SOUND_EVENT.wrapAsHolder(SoundEvents.END_PORTAL_SPAWN), SoundSource.PLAYERS, serverPlayer.getX(), serverPlayer.getY(), serverPlayer.getZ(), 1.0F, 1.0F, serverPlayer.getRandom().nextInt()));
                    PlayerDataManager.flameEyeBlessed.put(serverPlayer, true);
                } else if (item.is(ModItems.MONSTROUS_EYE.get()) && !PlayerDataManager.monstEyeBlessed.get(serverPlayer)) {
                    healthAdder += 2.0;
                    serverPlayer.connection.send(new ClientboundSoundPacket(BuiltInRegistries.SOUND_EVENT.wrapAsHolder(SoundEvents.END_PORTAL_SPAWN), SoundSource.PLAYERS, serverPlayer.getX(), serverPlayer.getY(), serverPlayer.getZ(), 1.0F, 1.0F, serverPlayer.getRandom().nextInt()));
                    PlayerDataManager.monstEyeBlessed.put(serverPlayer, true);
                } else if (item.is(ModItems.MECH_EYE.get()) && !PlayerDataManager.mechEyeBlessed.get(serverPlayer)) {
                    healthAdder += 2.0;
                    serverPlayer.connection.send(new ClientboundSoundPacket(BuiltInRegistries.SOUND_EVENT.wrapAsHolder(SoundEvents.END_PORTAL_SPAWN), SoundSource.PLAYERS, serverPlayer.getX(), serverPlayer.getY(), serverPlayer.getZ(), 1.0F, 1.0F, serverPlayer.getRandom().nextInt()));
                    PlayerDataManager.mechEyeBlessed.put(serverPlayer, true);
                } else if (item.is(ModItems.VOID_EYE.get()) && !PlayerDataManager.voidEyeBlessed.get(serverPlayer)) {
                    healthAdder += 2.0;
                    serverPlayer.connection.send(new ClientboundSoundPacket(BuiltInRegistries.SOUND_EVENT.wrapAsHolder(SoundEvents.END_PORTAL_SPAWN), SoundSource.PLAYERS, serverPlayer.getX(), serverPlayer.getY(), serverPlayer.getZ(), 1.0F, 1.0F, serverPlayer.getRandom().nextInt()));
                    PlayerDataManager.voidEyeBlessed.put(serverPlayer, true);
                }
                if (oldAdder < healthAdder) {
                    updateHealth(serverPlayer, true, oldAdder);
                    FTBTeamUtils.syncDataToTeamMembers(serverPlayer);
                    ItemUtils.addItemEntity(serverPlayer, EpicSkillsItems.ABILIITY_STONE.get(), 2, ChatFormatting.GOLD.getColor());
                    FTBTeamUtils.onlineTeamMembersDoIgnoreSelf(serverPlayer, member -> {
                        CRCapabilityProvider.getCRPlayer(member).updateHealth(member, true, 0);
                        ItemUtils.addItemEntity(member, EpicSkillsItems.ABILIITY_STONE.get(), 2, ChatFormatting.GOLD.getColor());
                    });

                } else {
                    serverPlayer.displayClientMessage(CRCoreMod.getInfo("nothing_happen_after_bless"), false);
                }
            }
        }
    }

    public void updateHealth(ServerPlayer serverPlayer, boolean showTip, double originalAdder) {
        final UUID HEALTH_MODIFIER_UUID = UUID.fromString("11451419-1981-0234-1234-123456789abc");
        float preHealth = serverPlayer.getHealth();
        float preMaxHealth = serverPlayer.getMaxHealth();
        AttributeInstance maxHealthAttr = serverPlayer.getAttribute(Attributes.MAX_HEALTH);
        if (maxHealthAttr != null) {
            maxHealthAttr.removeModifier(HEALTH_MODIFIER_UUID);
            AttributeModifier healthModifier = new AttributeModifier(
                    HEALTH_MODIFIER_UUID,
                    "health_boost",
                    healthAdder,
                    AttributeModifier.Operation.ADDITION
            );
            maxHealthAttr.addPermanentModifier(healthModifier);
            serverPlayer.setHealth(preHealth * serverPlayer.getMaxHealth() / preMaxHealth);
            if (showTip) {
                serverPlayer.displayClientMessage(Component.translatable(Attributes.MAX_HEALTH.getDescriptionId()).withStyle(ChatFormatting.RED).append(" + " + (healthAdder - originalAdder)), false);
            }
        }
        AttributeInstance staminaAttr = serverPlayer.getAttribute(EpicFightAttributes.MAX_STAMINA.get());
        if (staminaAttr != null) {
            staminaAttr.removeModifier(HEALTH_MODIFIER_UUID);
            AttributeModifier staminaModifier = new AttributeModifier(
                    HEALTH_MODIFIER_UUID,
                    "stamina_boost",
                    (healthAdder / 2.5F),
                    AttributeModifier.Operation.ADDITION
            );
            staminaAttr.addPermanentModifier(staminaModifier);
            if (showTip) {
                serverPlayer.displayClientMessage(Component.translatable(EpicFightAttributes.MAX_STAMINA.get().getDescriptionId()).withStyle(ChatFormatting.GOLD).append(String.format(" + %.1f", ((healthAdder - originalAdder) / 2.5F))), false);
            }
        }
    }
}
