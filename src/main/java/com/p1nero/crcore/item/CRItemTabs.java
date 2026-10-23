package com.p1nero.crcore.item;

import com.p1nero.crcore.CRCoreMod;
import com.p1nero.crcore.block.CRBlocks;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;

public class CRItemTabs {
    public static final DeferredRegister<CreativeModeTab> TABS = DeferredRegister.create(Registries.CREATIVE_MODE_TAB, CRCoreMod.MOD_ID);

    public static final RegistryObject<CreativeModeTab> WEAPONS = TABS.register("weapons",
            () -> CreativeModeTab.builder()
                    .title(Component.translatable("itemGroup.tcr.weapons"))
                    .icon(() -> new ItemStack(CRItems.GLACIS_JADAE.get()))
                    .withTabsAfter(CreativeModeTabs.BUILDING_BLOCKS)
                    .displayItems((params, output) -> {
                        output.accept(CRItems.EMBERFANG.get());
                        output.accept(CRItems.MAGMAHEART.get());
                        output.accept(CRItems.CINDERWYRM.get());
                        output.accept(CRItems.PURGING_SWALLOW.get());
                        output.accept(CRItems.ASHEN_CRESCENT.get());
                        output.accept(CRItems.LUX_JADAE.get());
                        output.accept(CRItems.GLACIS_JADAE.get());
                        output.accept(CRItems.MONS_JADAE.get());
                        output.accept(CRItems.IRIS_JADAE.get());
                        output.accept(CRItems.MAGIC_DAGGER.get());
                        output.accept(CRItems.MAGIC_AXE.get());
                        output.accept(CRItems.MAGIC_TACHI.get());
                        output.accept(CRItems.MAGIC_KATANA.get());
                        output.accept(CRItems.MAGIC_HALBERD.get());
                        output.accept(CRItems.MAGIC_SWORD.get());
                        output.accept(CRItems.MAGIC_LONGSWORD.get());
                        output.accept(CRItems.MAGIC_GREATSWORD.get());
                        output.accept(CRItems.MAGIC_SPEAR.get());
                    }).build());

    public static final RegistryObject<CreativeModeTab> ITEMS = TABS.register("items",
            () -> CreativeModeTab.builder()
                    .title(Component.translatable("itemGroup.tcr.items"))
                    .icon(() -> new ItemStack(CRItems.ANCIENT_ORACLE_FRAGMENT.get()))
                    .withTabsAfter(WEAPONS.getId())
                    .displayItems((params, output) -> {
                        output.accept(CRBlocks.CURSED_ALTAR_BLOCK.get());
                        output.accept(CRBlocks.ABYSS_ALTAR_BLOCK.get());
                        output.accept(CRBlocks.DESERT_ALTAR_BLOCK.get());
                        output.accept(CRBlocks.FLAME_ALTAR_BLOCK.get());
                        output.accept(CRBlocks.STORM_ALTAR_BLOCK.get());
                        output.accept(CRBlocks.VOID_ALTAR_BLOCK.get());
                        output.accept(CRBlocks.MECH_ALTAR_BLOCK.get());
                        output.accept(CRBlocks.MONST_ALTAR_BLOCK.get());
                        output.accept(CRItems.ANCIENT_ORACLE_FRAGMENT.get());
                        output.accept(CRItems.ARTIFACT_TICKET.get());
                        output.accept(CRItems.RARE_ARTIFACT_TICKET.get());
                        output.accept(CRItems.VOID_CORE.get());
                        output.accept(CRItems.ABYSS_CORE.get());
                        output.accept(CRItems.PROOF_OF_ADVENTURE.get());
                        output.accept(CRItems.PROOF_OF_ADVENTURE_PLUS.get());
                        output.accept(CRItems.PROOF_OF_BOSS_RUSH.get());
                        output.accept(CRItems.DRAGON_FLUTE.get());
                        output.accept(CRItems.CORE_FLINT.get());
                        output.accept(CRItems.LAND_RESONANCE_STONE.get());
                        output.accept(CRItems.OCEAN_RESONANCE_STONE.get());
                        output.accept(CRItems.CURSED_RESONANCE_STONE.get());
                        output.accept(CRItems.CORE_RESONANCE_STONE.get());
                        output.accept(CRItems.NETHER_RESONANCE_STONE.get());
                        output.accept(CRItems.SKY_RESONANCE_STONE.get());
                        output.accept(CRItems.END_RESONANCE_STONE.get());
                        output.accept(CRItems.MAGIC_BOTTLE.get());
                        output.accept(CRItems.WITHER_SOUL_STONE.get());
                        output.accept(CRItems.WITHER_SOUL_STONE_ACTIVATED.get());
                        output.accept(CRItems.BOSS_RUSH_MANAGER.get());
                        output.accept(CRItems.DIVINE_FRAGMENT.get());
                        output.accept(CRItems.ABYSS_FRAGMENT.get());
                        output.accept(CRItems.DESERT_FRAGMENT.get());
                        output.accept(CRItems.ENDER_FRAGMENT.get());
                        output.accept(CRItems.STORM_FRAGMENT.get());
                        output.accept(CRItems.SOUL_FRAGMENT.get());
                        output.accept(CRItems.FLAME_FRAGMENT.get());
                        output.accept(CRItems.MECH_FRAGMENT.get());
                        output.accept(CRItems.NETHERITE_FRAGMENT.get());
                        output.accept(CRItems.RESET_SKILL_STONE.get());
                        output.accept(CRItems.RETRACEMENT_STONE.get());
                        output.accept(CRItems.BLOOD_LOTUS.get());
                        output.accept(CRItems.NINE_HEAVEN_DARKSTEEL.get());
                    }).build());
}
