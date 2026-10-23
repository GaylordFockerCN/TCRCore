package com.p1nero.crcore.datagen;

import com.aetherteam.aether.block.AetherBlocks;
import com.cerbon.bosses_of_mass_destruction.item.BMDItems;
import com.github.L_Ender.cataclysm.init.ModItems;
import com.p1nero.crcore.CRCoreMod;
import com.p1nero.crcore.datagen.tags.CRItemTags;
import com.p1nero.crcore.item.CRItems;
import java.util.function.Consumer;
import net.minecraft.data.PackOutput;
import net.minecraft.data.recipes.*;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraftforge.common.crafting.conditions.IConditionBuilder;
import yesman.epicfight.world.item.EpicFightItems;

public class CRRecipeGenerator extends CRRecipeProvider implements IConditionBuilder {
    public CRRecipeGenerator(PackOutput output) {
        super(output);
    }
    @Override
    protected void buildRecipes(Consumer<FinishedRecipe> consumer) {
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, CRItems.DRAGON_FLUTE.get(), 1)
                .pattern(" AA")
                .pattern("AAA")
                .pattern("BA ")
                .define('A', ModItems.KOBOLETON_BONE.get())
                .define('B', Items.STICK)
                .unlockedBy(getHasName(Items.STICK), has(Items.STICK))
                .save(consumer);
        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, CRItems.WITHER_SOUL_STONE_ACTIVATED.get(), 1)
                .requires(CRItems.WITHER_SOUL_STONE.get())
                .requires(Items.GHAST_TEAR)
                .unlockedBy(getHasName(CRItems.WITHER_SOUL_STONE.get()), has(CRItems.WITHER_SOUL_STONE.get()))
                .save(consumer);
        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, CRItems.ANCIENT_ORACLE_FRAGMENT.get(), 1)
                .requires(CRItemTags.CATACLYSM_HUMANOID_BOSS_DROP)
                .requires(CRItemTags.CATACLYSM_HUMANOID_BOSS_DROP)
                .requires(CRItemTags.CATACLYSM_HUMANOID_BOSS_DROP)
                .requires(CRItemTags.CATACLYSM_HUMANOID_BOSS_DROP)
                .unlockedBy(getHasName(CRItems.WITHER_SOUL_STONE.get()), has(CRItems.WITHER_SOUL_STONE.get()))
                .save(consumer);
        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, CRItems.PROOF_OF_ADVENTURE_PLUS.get(), 1)
                .requires(CRItems.ABYSS_FRAGMENT.get())
                .requires(CRItems.STORM_FRAGMENT.get())
                .requires(CRItems.FLAME_FRAGMENT.get())
                .requires(CRItems.MECH_FRAGMENT.get())
                .requires(CRItems.SOUL_FRAGMENT.get())
                .requires(CRItems.DESERT_FRAGMENT.get())
                .requires(CRItems.ENDER_FRAGMENT.get())
                .requires(CRItems.NETHERITE_FRAGMENT.get())
                .requires(CRItems.DIVINE_FRAGMENT.get())
                .unlockedBy(getHasName(CRItems.WITHER_SOUL_STONE.get()), has(CRItems.WITHER_SOUL_STONE.get()))
                .save(consumer);

        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, CRItems.BOSS_RUSH_MANAGER.get(), 1)
                .requires(CRItems.ANCIENT_ORACLE_FRAGMENT.get())
                .requires(CRItems.ANCIENT_ORACLE_FRAGMENT.get())
                .unlockedBy(getHasName(CRItems.WITHER_SOUL_STONE.get()), has(CRItems.WITHER_SOUL_STONE.get()))
                .save(consumer);

        //紫金匕
        SmithingTransformRecipeBuilder.smithing(
                        Ingredient.of(CRItems.BLOOD_LOTUS.get()),
                        Ingredient.of(EpicFightItems.NETHERITE_DAGGER.get()),
                        Ingredient.of(ModItems.BLACK_STEEL_INGOT.get()),
                        RecipeCategory.COMBAT,
                        CRItems.EMBERFANG.get()
                ).unlocks("has_blood_lotus", has(CRItems.BLOOD_LOTUS.get()))
                .save(consumer, modLoc("emberfang_smithing"));

        // 紫金斧 Magmaheart 改手写，读config不让datagen
//        SmithingTransformRecipeBuilder.smithing(
//                        Ingredient.of(CRItems.BLOOD_LOTUS.get()),
//                        Ingredient.of(Items.NETHERITE_AXE),
//                        Ingredient.of(ItemHandler.WROUGHT_AXE.get()),
//                        RecipeCategory.COMBAT,
//                        CRItems.MAGMAHEART.get()
//                ).unlocks("has_blood_lotus", has(CRItems.BLOOD_LOTUS.get()))
//                .save(consumer, modLoc("magmaheart_smithing"));

        // 紫金长刀 Cinderwyrm
        SmithingTransformRecipeBuilder.smithing(
                        Ingredient.of(CRItems.BLOOD_LOTUS.get()),
                        Ingredient.of(EpicFightItems.NETHERITE_TACHI.get()),
                        Ingredient.of(Items.AMETHYST_SHARD),
                        RecipeCategory.COMBAT,
                        CRItems.CINDERWYRM.get()
                ).unlocks("has_blood_lotus", has(CRItems.BLOOD_LOTUS.get()))
                .save(consumer, modLoc("cinderwyrm_smithing"));

        // 紫金雁翎 Purging Swallow 改手写，读config不让datagen
//        SmithingTransformRecipeBuilder.smithing(
//                        Ingredient.of(CRItems.BLOOD_LOTUS.get()),
//                        Ingredient.of(EpicFightItems.UCHIGATANA.get()),
//                        Ingredient.of(ItemHandler.SOL_VISAGE.get()),
//                        RecipeCategory.COMBAT,
//                        CRItems.PURGING_SWALLOW.get()
//                ).unlocks("has_blood_lotus", has(CRItems.BLOOD_LOTUS.get()))
//                .save(consumer, modLoc("purging_swallow_smithing"));

        // 紫金戟 Ashen Crescent
        SmithingTransformRecipeBuilder.smithing(
                        Ingredient.of(CRItems.BLOOD_LOTUS.get()),
                        Ingredient.of(EpicFightItems.NETHERITE_SPEAR.get()),
                        Ingredient.of(BMDItems.VOID_THORN.get()),
                        RecipeCategory.COMBAT,
                        CRItems.ASHEN_CRESCENT.get()
                ).unlocks("has_blood_lotus", has(CRItems.BLOOD_LOTUS.get()))
                .save(consumer, modLoc("ashen_crescent_smithing"));

        // 玉曜 Lux Jadae
        SmithingTransformRecipeBuilder.smithing(
                        Ingredient.of(CRItems.NINE_HEAVEN_DARKSTEEL.get()),
                        Ingredient.of(Items.NETHERITE_SWORD),
                        Ingredient.of(AetherBlocks.GOLDEN_OAK_LEAVES.get()),
                        RecipeCategory.COMBAT,
                        CRItems.LUX_JADAE.get()
                ).unlocks("has_nine_heaven_darksteel", has(CRItems.NINE_HEAVEN_DARKSTEEL.get()))
                .save(consumer, modLoc("lux_jadae_smithing"));

        // 玉霜 Glacis Jadae  改手写，读config不让datagen
//        SmithingTransformRecipeBuilder.smithing(
//                        Ingredient.of(CRItems.NINE_HEAVEN_DARKSTEEL.get()),
//                        Ingredient.of(EpicFightItems.NETHERITE_LONGSWORD.get()),
//                        Ingredient.of(ItemHandler.ICE_CRYSTAL.get()),
//                        RecipeCategory.COMBAT,
//                        CRItems.GLACIS_JADAE.get()
//                ).unlocks("has_nine_heaven_darksteel", has(CRItems.NINE_HEAVEN_DARKSTEEL.get()))
//                .save(consumer, modLoc("glacis_jadae_smithing"));

        // 玉岳 Mons Jadae  改手写，读config不让datagen
//        SmithingTransformRecipeBuilder.smithing(
//                        Ingredient.of(CRItems.NINE_HEAVEN_DARKSTEEL.get()),
//                        Ingredient.of(EpicFightItems.NETHERITE_GREATSWORD.get()),
//                        Ingredient.of(ItemHandler.WROUGHT_HELMET.get()),
//                        RecipeCategory.COMBAT,
//                        CRItems.MONS_JADAE.get()
//                ).unlocks("has_nine_heaven_darksteel", has(CRItems.NINE_HEAVEN_DARKSTEEL.get()))
//                .save(consumer, modLoc("mons_jadae_smithing"));

        // 玉虹 Iris Jadae
        SmithingTransformRecipeBuilder.smithing(
                        Ingredient.of(CRItems.NINE_HEAVEN_DARKSTEEL.get()),
                        Ingredient.of(EpicFightItems.NETHERITE_SPEAR.get()),
                        Ingredient.of(Items.DIAMOND),
                        RecipeCategory.COMBAT,
                        CRItems.IRIS_JADAE.get()
                ).unlocks("has_nine_heaven_darksteel", has(CRItems.NINE_HEAVEN_DARKSTEEL.get()))
                .save(consumer, modLoc("iris_jadae_smithing"));

        // 魔纹匕首：紫金短刃 + 下界之星模板 + 神谕残卷
        SmithingTransformRecipeBuilder.smithing(
                        Ingredient.of(Items.NETHER_STAR),
                        Ingredient.of(CRItems.EMBERFANG.get()),
                        Ingredient.of(CRItems.ANCIENT_ORACLE_FRAGMENT.get()),
                        RecipeCategory.COMBAT,
                        CRItems.MAGIC_DAGGER.get()
                ).unlocks("has_nether_star", has(Items.NETHER_STAR))
                .save(consumer, modLoc("magic_dagger_smithing"));

        // 魔纹斧：紫金斧 + 下界之星模板 + 神谕残卷
        SmithingTransformRecipeBuilder.smithing(
                        Ingredient.of(Items.NETHER_STAR),
                        Ingredient.of(CRItems.MAGMAHEART.get()),
                        Ingredient.of(CRItems.ANCIENT_ORACLE_FRAGMENT.get()),
                        RecipeCategory.COMBAT,
                        CRItems.MAGIC_AXE.get()
                ).unlocks("has_nether_star", has(Items.NETHER_STAR))
                .save(consumer, modLoc("magic_axe_smithing"));

        // 魔纹太刀：紫金长刀 + 下界之星模板 + 神谕残卷
        SmithingTransformRecipeBuilder.smithing(
                        Ingredient.of(Items.NETHER_STAR),
                        Ingredient.of(CRItems.CINDERWYRM.get()),
                        Ingredient.of(CRItems.ANCIENT_ORACLE_FRAGMENT.get()),
                        RecipeCategory.COMBAT,
                        CRItems.MAGIC_TACHI.get()
                ).unlocks("has_nether_star", has(Items.NETHER_STAR))
                .save(consumer, modLoc("magic_tachi_smithing"));

        // 魔纹打刀：紫金雁翎 + 下界之星模板 + 神谕残卷
        SmithingTransformRecipeBuilder.smithing(
                        Ingredient.of(Items.NETHER_STAR),
                        Ingredient.of(CRItems.PURGING_SWALLOW.get()),
                        Ingredient.of(CRItems.ANCIENT_ORACLE_FRAGMENT.get()),
                        RecipeCategory.COMBAT,
                        CRItems.MAGIC_KATANA.get()
                ).unlocks("has_nether_star", has(Items.NETHER_STAR))
                .save(consumer, modLoc("magic_katana_smithing"));

        // 魔纹戟：紫金戟 + 下界之星模板 + 神谕残卷
        SmithingTransformRecipeBuilder.smithing(
                        Ingredient.of(Items.NETHER_STAR),
                        Ingredient.of(CRItems.ASHEN_CRESCENT.get()),
                        Ingredient.of(CRItems.ANCIENT_ORACLE_FRAGMENT.get()),
                        RecipeCategory.COMBAT,
                        CRItems.MAGIC_HALBERD.get()
                ).unlocks("has_nether_star", has(Items.NETHER_STAR))
                .save(consumer, modLoc("magic_halberd_smithing"));

        // 魔纹剑：玉曜 + 下界之星模板 + 神谕残卷
        SmithingTransformRecipeBuilder.smithing(
                        Ingredient.of(Items.NETHER_STAR),
                        Ingredient.of(CRItems.LUX_JADAE.get()),
                        Ingredient.of(CRItems.ANCIENT_ORACLE_FRAGMENT.get()),
                        RecipeCategory.COMBAT,
                        CRItems.MAGIC_SWORD.get()
                ).unlocks("has_nether_star", has(Items.NETHER_STAR))
                .save(consumer, modLoc("magic_sword_smithing"));

        // 魔纹长剑：玉霜 + 下界之星模板 + 神谕残卷
        SmithingTransformRecipeBuilder.smithing(
                        Ingredient.of(Items.NETHER_STAR),
                        Ingredient.of(CRItems.GLACIS_JADAE.get()),
                        Ingredient.of(CRItems.ANCIENT_ORACLE_FRAGMENT.get()),
                        RecipeCategory.COMBAT,
                        CRItems.MAGIC_LONGSWORD.get()
                ).unlocks("has_nether_star", has(Items.NETHER_STAR))
                .save(consumer, modLoc("magic_longsword_smithing"));

        // 魔纹大剑：玉岳 + 下界之星模板 + 神谕残卷
        SmithingTransformRecipeBuilder.smithing(
                        Ingredient.of(Items.NETHER_STAR),
                        Ingredient.of(CRItems.MONS_JADAE.get()),
                        Ingredient.of(CRItems.ANCIENT_ORACLE_FRAGMENT.get()),
                        RecipeCategory.COMBAT,
                        CRItems.MAGIC_GREATSWORD.get()
                ).unlocks("has_nether_star", has(Items.NETHER_STAR))
                .save(consumer, modLoc("magic_greatsword_smithing"));

        // 魔纹枪：玉虹 + 下界之星模板 + 神谕残卷
        SmithingTransformRecipeBuilder.smithing(
                        Ingredient.of(Items.NETHER_STAR),
                        Ingredient.of(CRItems.IRIS_JADAE.get()),
                        Ingredient.of(CRItems.ANCIENT_ORACLE_FRAGMENT.get()),
                        RecipeCategory.COMBAT,
                        CRItems.MAGIC_SPEAR.get()
                ).unlocks("has_nether_star", has(Items.NETHER_STAR))
                .save(consumer, modLoc("magic_spear_smithing"));
    }

    private ResourceLocation modLoc(String path) {
        return ResourceLocation.fromNamespaceAndPath(CRCoreMod.MOD_ID, path);
    }

}
