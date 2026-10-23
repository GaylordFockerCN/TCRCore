package com.p1nero.crcore.client.ponder;

import com.github.L_Ender.cataclysm.init.ModItems;
import com.p1nero.crcore.CRCoreMod;
import com.p1nero.crcore.item.CRItems;
import net.createmod.catnip.platform.ForgeRegisteredObjectsHelper;
import net.createmod.ponder.api.registration.PonderPlugin;
import net.createmod.ponder.api.registration.PonderSceneRegistrationHelper;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import org.arc.epic_ponder.client.ponder.EFPPonderPlugin;
import org.jetbrains.annotations.NotNull;

public class CRPonderPlugin implements PonderPlugin {
    @Override
    public @NotNull String getModId() {
        return CRCoreMod.MOD_ID;
    }

    @Override
    public void registerScenes(@NotNull PonderSceneRegistrationHelper<ResourceLocation> helper) {
        ForgeRegisteredObjectsHelper forgeRegisteredObjectsHelper = new ForgeRegisteredObjectsHelper();
        PonderSceneRegistrationHelper<Item> entryHelper = helper.withKeyFunction(forgeRegisteredObjectsHelper::getKeyOrThrow);
        entryHelper.forComponents(CRItems.WITHER_SOUL_STONE.get(), CRItems.WITHER_SOUL_STONE_ACTIVATED.get())
                .addStoryBoard("altar", CRBossesPonderScene::addHarbingerScene)
                .addStoryBoard("altar", CRBossesPonderScene::addScyllaScene)
                .addStoryBoard("altar", CRBossesPonderScene::addNetheriteScene)
                .addStoryBoard("altar", CRBossesPonderScene::addMaledictusScene)
                .addStoryBoard("altar", CRBossesPonderScene::addAncientRemainScene)
                .addStoryBoard("altar", CRBossesPonderScene::addEnderGuardianScene)
                .addStoryBoard("altar", CRBossesPonderScene::addIgnisScene)
                .addStoryBoard("altar", CRBossesPonderScene::addLeviathanScene);
        entryHelper.forComponents(ModItems.ESSENCE_OF_THE_STORM.get(), ModItems.LACRIMA.get())
                .addStoryBoard("altar", CRBossesPonderScene::addScyllaScene);
        entryHelper.forComponents(ModItems.IGNITIUM_INGOT.get())
                .addStoryBoard("altar", CRBossesPonderScene::addIgnisScene);
        entryHelper.forComponents(ModItems.CURSIUM_INGOT.get())
                .addStoryBoard("altar", CRBossesPonderScene::addMaledictusScene);
        entryHelper.forComponents(ModItems.MONSTROUS_HORN.get())
                .addStoryBoard("altar", CRBossesPonderScene::addNetheriteScene);
        entryHelper.forComponents(ModItems.NECKLACE_OF_THE_DESERT.get())
                .addStoryBoard("altar", CRBossesPonderScene::addAncientRemainScene);
        entryHelper.forComponents(CRItems.VOID_CORE.get())
                .addStoryBoard("altar", CRBossesPonderScene::addEnderGuardianScene);
        entryHelper.forComponents(ModItems.WITHERITE_INGOT.get())
                .addStoryBoard("altar", CRBossesPonderScene::addHarbingerScene);
        entryHelper.forComponents(CRItems.ABYSS_CORE.get())
                .addStoryBoard("altar", CRBossesPonderScene::addLeviathanScene);
        EFPPonderPlugin.registerWeapon(helper, "cr_core:falchion",
                CRWeaponScenes::showcaseFalchionBasicAttackCombo,
                CRWeaponScenes::showcaseFalchionArt);
    }

}
