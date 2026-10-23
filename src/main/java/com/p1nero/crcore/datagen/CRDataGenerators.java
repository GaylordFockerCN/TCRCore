package com.p1nero.crcore.datagen;

import com.p1nero.crcore.CRCoreMod;
import com.p1nero.crcore.datagen.lang.CRENLangGenerator;
import com.p1nero.crcore.datagen.lang.CRZHLangGenerator;
import com.p1nero.crcore.datagen.loot.CRLootTableProvider;
import com.p1nero.crcore.datagen.sound.CRSoundGenerator;
import com.p1nero.crcore.datagen.tags.CRBlockTagGenerator;
import com.p1nero.crcore.datagen.tags.CREntityTagGenerator;
import com.p1nero.crcore.datagen.tags.CRItemTagGenerator;
import com.p1nero.crcore.datagen.tags.CRPoiTypeTagsProvider;
import com.p1nero.crcore.worldgen.CRWorldGenProvider;
import java.util.concurrent.CompletableFuture;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.DataGenerator;
import net.minecraft.data.DataProvider;
import net.minecraft.data.PackOutput;
import net.minecraftforge.common.data.ExistingFileHelper;
import net.minecraftforge.data.event.GatherDataEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = CRCoreMod.MOD_ID, bus = Mod.EventBusSubscriber.Bus.MOD)
public class CRDataGenerators {
    @SubscribeEvent
    public static void gatherData(GatherDataEvent event) {
        DataGenerator generator = event.getGenerator();
        PackOutput output = generator.getPackOutput();
        ExistingFileHelper helper = event.getExistingFileHelper();
        CompletableFuture<HolderLookup.Provider> lookupProvider = event.getLookupProvider();

        //Client
        generator.addProvider(event.includeClient(), new CRBlockStateProvider(output, helper));
        generator.addProvider(event.includeClient(), new CRItemModelProvider(output, helper));
        generator.addProvider(event.includeClient(), new CRENLangGenerator(output));
        generator.addProvider(event.includeClient(), new CRZHLangGenerator(output));
        generator.addProvider(event.includeClient(), new CRSoundGenerator(output, helper));

        //Server
        generator.addProvider(event.includeServer(), new CRRecipeGenerator(output));
        generator.addProvider(event.includeServer(), CRLootTableProvider.create(output));
        generator.addProvider(event.includeServer(), new CRAdvancementData(output, lookupProvider, helper));
        generator.addProvider(event.includeServer(), new CREntityTagGenerator(output, lookupProvider, helper));

        CRBlockTagGenerator blockTagGenerator = generator.addProvider(event.includeServer(),
                new CRBlockTagGenerator(output, lookupProvider, helper));
        generator.addProvider(event.includeServer(), new CRItemTagGenerator(output, lookupProvider, blockTagGenerator.contentsGetter(), helper));
        generator.addProvider(event.includeServer(), new CRPoiTypeTagsProvider(output, lookupProvider, helper));
        generator.addProvider(event.includeServer(), new CRWorldGenProvider(output, lookupProvider));

        event.getGenerator().addProvider(true, (DataProvider.Factory<CRSkillTreeProvider>) CRSkillTreeProvider::new);
    }
}
