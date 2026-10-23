package com.p1nero.crcore.datagen.loot;

import java.util.List;
import net.minecraft.data.PackOutput;
import net.minecraft.data.loot.LootTableProvider;
import net.minecraft.world.level.storage.loot.parameters.LootContextParamSets;

public class CRLootTableProvider {
    public static LootTableProvider create(PackOutput output) {
        return new LootTableProvider(output, CRLoot.IMMUTABLE_LOOT_TABLES,List.of(
                new LootTableProvider.SubProviderEntry(CRChestLootTables::new, LootContextParamSets.CHEST),
                new LootTableProvider.SubProviderEntry(CREntityLootTables::new, LootContextParamSets.ENTITY)
        ));
    }
}
