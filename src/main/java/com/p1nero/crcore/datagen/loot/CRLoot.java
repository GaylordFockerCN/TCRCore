package com.p1nero.crcore.datagen.loot;

import com.p1nero.crcore.CRCoreMod;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import net.minecraft.resources.ResourceLocation;

public class CRLoot {
    // /give @p chest{BlockEntityTag:{LootTable:"mod_id:chests/xxx"}} 1
    // /give @p chest{BlockEntityTag:{LootTable:"mod_id:chests/xxx"},CustomName:'{"text":"Test Crate"}'} 1
    private static final Set<ResourceLocation> LOOT_TABLES = new HashSet<>();
    public static final Set<ResourceLocation> IMMUTABLE_LOOT_TABLES = Collections.unmodifiableSet(LOOT_TABLES);

    private static ResourceLocation register(String id) {
        return register(ResourceLocation.fromNamespaceAndPath(CRCoreMod.MOD_ID, id));
    }

    private static ResourceLocation register(ResourceLocation id) {
        if (LOOT_TABLES.add(id)) {
            return id;
        } else {
            throw new IllegalArgumentException(id + " is already a registered built-in loot table");
        }
    }
}
