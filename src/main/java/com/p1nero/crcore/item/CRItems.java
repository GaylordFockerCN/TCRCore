package com.p1nero.crcore.item;

import com.aetherteam.aether.data.resources.registries.AetherDimensions;
import com.brass_amber.ba_bt.init.BTItems;
import com.github.L_Ender.cataclysm.init.ModItems;
import com.github.L_Ender.cataclysm.items.CuriosItem.AttributeContainer;
import com.github.L_Ender.cataclysm.items.The_Incinerator;
import com.p1nero.crcore.CRCoreMod;
import com.p1nero.crcore.capability.player.PlayerDataManager;
import com.p1nero.crcore.compat.journeymap.JourneyMapCompat;
import com.p1nero.crcore.compat.xaero.XaeroWaypointUtils;
import com.p1nero.crcore.item.custom.AetherMagicSwordItem;
import com.p1nero.crcore.item.custom.AllMagicSwordItem;
import com.p1nero.crcore.item.custom.BadgeOfBossRushItem;
import com.p1nero.crcore.item.custom.BlueBottleItem;
import com.p1nero.crcore.item.custom.BossRushManagerItem;
import com.p1nero.crcore.item.custom.CataclysmHumanoidBossDropItem;
import com.p1nero.crcore.item.custom.CoreFlintItem;
import com.p1nero.crcore.item.custom.DragonFluteItem;
import com.p1nero.crcore.item.custom.DualBokkenItem;
import com.p1nero.crcore.item.custom.LandResonanceStoneItem;
import com.p1nero.crcore.item.custom.MultiResonanceStoneItem;
import com.p1nero.crcore.item.custom.NetherMagicAxeItem;
import com.p1nero.crcore.item.custom.NetherMagicSwordItem;
import com.p1nero.crcore.item.custom.OceanResonanceStoneItem;
import com.p1nero.crcore.item.custom.OracleItem;
import com.p1nero.crcore.item.custom.ProofOfAdventureItem;
import com.p1nero.crcore.item.custom.ResetSkillStoneItem;
import com.p1nero.crcore.item.custom.ResonanceStoneItem;
import com.p1nero.crcore.item.custom.RetracementStoneItem;
import com.p1nero.crcore.item.custom.SimpleDescriptionItem;
import com.p1nero.crcore.item.custom.WitherSoulStoneItem;
import com.p1nero.crcore.util.WorldUtils;
import com.p1nero.tcr_bosses.entity.TCRBossEntities;
import dev.shadowsoffire.attributeslib.api.ALObjects;
import io.redspace.ironsspellbooks.api.registry.AttributeRegistry;
import java.util.List;
import net.minecraft.ChatFormatting;
import net.minecraft.Util;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Rarity;
import net.minecraft.world.item.Tiers;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;
import xaero.hud.minimap.waypoint.WaypointColor;
import yesman.epicfight.world.entity.ai.attribute.EpicFightAttributes;

public class CRItems {
    public static final DeferredRegister<Item> REGISTRY = DeferredRegister.create(ForgeRegistries.ITEMS, CRCoreMod.MOD_ID);
    public static final RegistryObject<Item> ANCIENT_ORACLE_FRAGMENT = REGISTRY.register("ancient_oracle_fragment", () -> new OracleItem(new Item.Properties().stacksTo(1).rarity(Rarity.EPIC).fireResistant()));
    public static final RegistryObject<Item> ARTIFACT_TICKET = REGISTRY.register("artifact_ticket", () -> new SimpleDescriptionItem(new Item.Properties().stacksTo(1).rarity(Rarity.RARE).fireResistant(), true));
    public static final RegistryObject<Item> RARE_ARTIFACT_TICKET = REGISTRY.register("rare_artifact_ticket", () -> new SimpleDescriptionItem(new Item.Properties().stacksTo(1).rarity(Rarity.EPIC).fireResistant(), true));
    public static final RegistryObject<Item> ABYSS_CORE = REGISTRY.register("abyss_core", () -> new SimpleDescriptionItem(new Item.Properties().stacksTo(16).rarity(Rarity.EPIC).fireResistant(), true));
    public static final RegistryObject<Item> VOID_CORE = REGISTRY.register("void_core", () -> new SimpleDescriptionItem(new Item.Properties().stacksTo(16).rarity(Rarity.EPIC).fireResistant(), true));
    public static final RegistryObject<Item> DUAL_BOKKEN = REGISTRY.register("dual_bokken", () -> new DualBokkenItem(new Item.Properties().stacksTo(1).rarity(Rarity.UNCOMMON).fireResistant()));
    public static final RegistryObject<Item> PROOF_OF_ADVENTURE = REGISTRY.register("proof_of_adventure", () -> new ProofOfAdventureItem(new Item.Properties().stacksTo(1).rarity(Rarity.EPIC).fireResistant())
            .withPredicate(PlayerDataManager::isAllEyeKilled)
            .withAttributes("charm",
                    new AttributeContainer(Attributes.ATTACK_DAMAGE, 0.1, AttributeModifier.Operation.MULTIPLY_TOTAL),
                    new AttributeContainer(ALObjects.Attributes.CRIT_DAMAGE.get(), 0.2, AttributeModifier.Operation.ADDITION),
                    new AttributeContainer(ALObjects.Attributes.CRIT_CHANCE.get(), 0.1, AttributeModifier.Operation.ADDITION),
                    new AttributeContainer(Attributes.ARMOR, -0.25F, AttributeModifier.Operation.MULTIPLY_TOTAL)));
    public static final RegistryObject<Item> PROOF_OF_ADVENTURE_PLUS = REGISTRY.register("proof_of_adventure_plus", () -> new ProofOfAdventureItem(new Item.Properties().stacksTo(1).rarity(Rarity.EPIC).fireResistant())
            .withPredicate(PlayerDataManager::isAllHumanoidKilled)
            .withAttributes("charm",
                    new AttributeContainer(Attributes.ATTACK_DAMAGE, 0.1, AttributeModifier.Operation.MULTIPLY_TOTAL),
                    new AttributeContainer(ALObjects.Attributes.CRIT_DAMAGE.get(), 0.4, AttributeModifier.Operation.ADDITION),
                    new AttributeContainer(ALObjects.Attributes.CRIT_CHANCE.get(), 0.2, AttributeModifier.Operation.ADDITION),
                    new AttributeContainer(EpicFightAttributes.IMPACT.get(), 0.2, AttributeModifier.Operation.MULTIPLY_TOTAL),
                    new AttributeContainer(EpicFightAttributes.ARMOR_NEGATION.get(), 0.2, AttributeModifier.Operation.MULTIPLY_TOTAL),
                    new AttributeContainer(AttributeRegistry.MAX_MANA.get(), 0.5, AttributeModifier.Operation.MULTIPLY_TOTAL),
                    new AttributeContainer(AttributeRegistry.SPELL_POWER.get(), 0.5, AttributeModifier.Operation.MULTIPLY_TOTAL),
                    new AttributeContainer(Attributes.ARMOR, -0.5F, AttributeModifier.Operation.MULTIPLY_TOTAL),
                    new AttributeContainer(Attributes.MAX_HEALTH, -0.5F, AttributeModifier.Operation.MULTIPLY_TOTAL)));
    public static final RegistryObject<Item> PROOF_OF_BOSS_RUSH = REGISTRY.register("proof_of_boss_rush", () -> new BadgeOfBossRushItem(new Item.Properties().stacksTo(1).rarity(Rarity.EPIC).fireResistant())
            .withPredicate(player -> PlayerDataManager.bossRushFinished.get(player))
            .withAttributes("charm",
                    new AttributeContainer(Attributes.ATTACK_DAMAGE, 0.1, AttributeModifier.Operation.MULTIPLY_TOTAL),
                    new AttributeContainer(ALObjects.Attributes.CRIT_DAMAGE.get(), 0.4, AttributeModifier.Operation.ADDITION),
                    new AttributeContainer(ALObjects.Attributes.CRIT_CHANCE.get(), 0.2, AttributeModifier.Operation.ADDITION),
                    new AttributeContainer(EpicFightAttributes.IMPACT.get(), 0.2, AttributeModifier.Operation.MULTIPLY_TOTAL),
                    new AttributeContainer(EpicFightAttributes.ARMOR_NEGATION.get(), 0.2, AttributeModifier.Operation.MULTIPLY_TOTAL),
                    new AttributeContainer(AttributeRegistry.MAX_MANA.get(), 0.5, AttributeModifier.Operation.MULTIPLY_TOTAL),
                    new AttributeContainer(AttributeRegistry.SPELL_POWER.get(), 0.5, AttributeModifier.Operation.MULTIPLY_TOTAL)));
    public static final RegistryObject<Item> CORE_FLINT = REGISTRY.register("core_flint", () -> new CoreFlintItem(new Item.Properties().stacksTo(1).rarity(Rarity.EPIC).fireResistant()));
    public static final RegistryObject<Item> DRAGON_FLUTE = REGISTRY.register("dragon_flute", () -> new DragonFluteItem(new Item.Properties().stacksTo(1).rarity(Rarity.EPIC).fireResistant()));

    public static final RegistryObject<Item> ABYSS_FRAGMENT = REGISTRY.register("abyss_fragment", () -> new CataclysmHumanoidBossDropItem(new Item.Properties().stacksTo(16).rarity(Rarity.EPIC).fireResistant(), TCRBossEntities.LEVIATHAN_HUMANOID::get));
    public static final RegistryObject<Item> DESERT_FRAGMENT = REGISTRY.register("desert_fragment", () -> new CataclysmHumanoidBossDropItem(new Item.Properties().stacksTo(16).rarity(Rarity.EPIC).fireResistant(), TCRBossEntities.ANCIENT_REMNANT_HUMANOID::get));
    public static final RegistryObject<Item> ENDER_FRAGMENT = REGISTRY.register("ender_fragment", () -> new CataclysmHumanoidBossDropItem(new Item.Properties().stacksTo(16).rarity(Rarity.EPIC).fireResistant(), TCRBossEntities.ENDER_GUARDIAN_HUMANOID::get));
    public static final RegistryObject<Item> MECH_FRAGMENT = REGISTRY.register("mech_fragment", () -> new CataclysmHumanoidBossDropItem(new Item.Properties().stacksTo(16).rarity(Rarity.EPIC).fireResistant(), TCRBossEntities.HARBINGER_HUMANOID::get));
    public static final RegistryObject<Item> NETHERITE_FRAGMENT = REGISTRY.register("netherite_fragment", () -> new CataclysmHumanoidBossDropItem(new Item.Properties().stacksTo(16).rarity(Rarity.EPIC).fireResistant(), TCRBossEntities.NETHERITE_HUMANOID::get));
    public static final RegistryObject<Item> FLAME_FRAGMENT = REGISTRY.register("flame_fragment", () -> new CataclysmHumanoidBossDropItem(new Item.Properties().stacksTo(16).rarity(Rarity.EPIC).fireResistant(), TCRBossEntities.IGNIS_HUMANOID::get));
    public static final RegistryObject<Item> STORM_FRAGMENT = REGISTRY.register("storm_fragment", () -> new CataclysmHumanoidBossDropItem(new Item.Properties().stacksTo(16).rarity(Rarity.EPIC).fireResistant(), TCRBossEntities.SCYLLA_HUMANOID::get));
    public static final RegistryObject<Item> SOUL_FRAGMENT = REGISTRY.register("soul_fragment", () -> new CataclysmHumanoidBossDropItem(new Item.Properties().stacksTo(16).rarity(Rarity.EPIC).fireResistant(), TCRBossEntities.MALEDICTUS_HUMANOID::get));

    public static final RegistryObject<Item> RESONANCE_STONE = REGISTRY.register("resonance_stone", () -> new Item(new Item.Properties().stacksTo(1).rarity(Rarity.EPIC).fireResistant()));
    public static final RegistryObject<Item> RESET_SKILL_STONE = REGISTRY.register("reset_skill_stone", () -> new ResetSkillStoneItem(new Item.Properties().stacksTo(1).rarity(Rarity.EPIC).fireResistant()));

    public static final RegistryObject<Item> RETRACEMENT_STONE = REGISTRY.register("retracement_stone", () -> new RetracementStoneItem(new Item.Properties().stacksTo(1).rarity(Rarity.EPIC).fireResistant()));

    public static final RegistryObject<Item> LAND_RESONANCE_STONE = REGISTRY.register("land_resonance_stone",
            () -> new LandResonanceStoneItem(new Item.Properties().stacksTo(1).rarity(Rarity.EPIC).fireResistant(), ResourceLocation.parse(WorldUtils.LAND_GOLEM), ResonanceStoneItem.SURFACE, Level.OVERWORLD,
                    ((pos, serverPlayer) -> {
                        if (pos != null) {
                            if (CRCoreMod.isXaeroMapLoaded()) {
                                XaeroWaypointUtils.sendWaypoint(serverPlayer, "eye_pos_mark", CRCoreMod.getInfo("eye_pos_mark", ModItems.DESERT_EYE.get().getDescription(), Component.translatable(Util.makeDescriptionId("structure", ResourceLocation.parse(WorldUtils.LAND_GOLEM)))), pos, WaypointColor.YELLOW);
                            }
                            if (CRCoreMod.isJourneyMapLoaded()) {
                                JourneyMapCompat.sendWaypoint(serverPlayer, "eye_pos_mark", CRCoreMod.getInfo("eye_pos_mark", ModItems.DESERT_EYE.get().getDescription(), Component.translatable(Util.makeDescriptionId("structure", ResourceLocation.parse(WorldUtils.LAND_GOLEM)))), pos, ChatFormatting.YELLOW);
                            }

                        }
                    }))
    );

    public static final RegistryObject<Item> OCEAN_RESONANCE_STONE = REGISTRY.register("ocean_resonance_stone",
            () -> new OceanResonanceStoneItem(new Item.Properties().stacksTo(1).rarity(Rarity.EPIC).fireResistant(), ResourceLocation.parse(WorldUtils.OCEAN_GOLEM), 63, Level.OVERWORLD,
                    ((pos, serverPlayer) ->
                    {
                        if (CRCoreMod.isXaeroMapLoaded()) {
                            XaeroWaypointUtils.sendWaypoint(serverPlayer, "eye_pos_mark", CRCoreMod.getInfo("eye_pos_mark", ModItems.ABYSS_EYE.get().getDescription(), Component.translatable(Util.makeDescriptionId("structure", ResourceLocation.parse(WorldUtils.OCEAN_GOLEM)))), pos, WaypointColor.BLUE);
                        }
                        if (CRCoreMod.isJourneyMapLoaded()) {
                            JourneyMapCompat.sendWaypoint(serverPlayer, "eye_pos_mark", CRCoreMod.getInfo("eye_pos_mark", ModItems.ABYSS_EYE.get().getDescription(), Component.translatable(Util.makeDescriptionId("structure", ResourceLocation.parse(WorldUtils.OCEAN_GOLEM)))), pos, ChatFormatting.BLUE);
                        }

                    }))
    );

    public static final RegistryObject<Item> CURSED_RESONANCE_STONE = REGISTRY.register("cursed_resonance_stone",
            () -> new ResonanceStoneItem(new Item.Properties().stacksTo(1).rarity(Rarity.EPIC).fireResistant(), ResourceLocation.parse(WorldUtils.OCEAN_MONUMENT), 63, Level.OVERWORLD,
                    ((pos, serverPlayer) ->
                    {
                        if (CRCoreMod.isXaeroMapLoaded()) {
                            XaeroWaypointUtils.sendWaypoint(serverPlayer, "eye_pos_mark", CRCoreMod.getInfo("eye_pos_mark", ModItems.CURSED_EYE.get().getDescription(), WorldUtils.getStructureName(WorldUtils.OCEAN_MONUMENT)), pos, WaypointColor.DARK_GREEN);
                        }
                        if (CRCoreMod.isJourneyMapLoaded()) {
                            JourneyMapCompat.sendWaypoint(serverPlayer, "eye_pos_mark", CRCoreMod.getInfo("eye_pos_mark", ModItems.CURSED_EYE.get().getDescription(), WorldUtils.getStructureName(WorldUtils.OCEAN_MONUMENT)), pos, ChatFormatting.DARK_GREEN);
                        }

                    }))
    );

    public static final RegistryObject<Item> CORE_RESONANCE_STONE = REGISTRY.register("core_resonance_stone",
            () -> new ResonanceStoneItem(new Item.Properties().stacksTo(1).rarity(Rarity.EPIC).fireResistant(), ResourceLocation.parse(WorldUtils.CORE_GOLEM), -56, Level.OVERWORLD,
                    ((pos, serverPlayer) ->
                    {
                        if (CRCoreMod.isXaeroMapLoaded()) {
                            XaeroWaypointUtils.sendWaypoint(serverPlayer, "eye_pos_mark", CRCoreMod.getInfo("eye_pos_mark", ModItems.FLAME_EYE.get().getDescription(), Component.translatable(Util.makeDescriptionId("structure", ResourceLocation.parse(WorldUtils.CORE_GOLEM)))), pos, WaypointColor.RED);
                        }
                        if (CRCoreMod.isJourneyMapLoaded()) {
                            JourneyMapCompat.sendWaypoint(serverPlayer, "eye_pos_mark", CRCoreMod.getInfo("eye_pos_mark", ModItems.FLAME_EYE.get().getDescription(), Component.translatable(Util.makeDescriptionId("structure", ResourceLocation.parse(WorldUtils.CORE_GOLEM)))), pos, ChatFormatting.RED);
                        }

                    }))
    );

    public static final RegistryObject<Item> NETHER_RESONANCE_STONE = REGISTRY.register("nether_resonance_stone",
            () -> new MultiResonanceStoneItem(new Item.Properties().stacksTo(1).rarity(Rarity.EPIC).fireResistant(),
                    //地狱傀儡位置
                    List.of(new MultiResonanceStoneItem.TargetProperties(ResourceLocation.parse(WorldUtils.NETHER_GOLEM), 35, Level.NETHER,
                            ((pos, serverPlayer) ->
                            {
                                if (CRCoreMod.isXaeroMapLoaded()) {
                                    XaeroWaypointUtils.sendWaypoint(serverPlayer, "eye_pos_mark", CRCoreMod.getInfo("eye_pos_mark", ModItems.MONSTROUS_EYE.get().getDescription(), Component.translatable(Util.makeDescriptionId("structure", ResourceLocation.parse(WorldUtils.NETHER_GOLEM)))), pos, WaypointColor.DARK_RED);
                                }
                                if (CRCoreMod.isJourneyMapLoaded()) {
                                    JourneyMapCompat.sendWaypoint(serverPlayer, "eye_pos_mark", CRCoreMod.getInfo("eye_pos_mark", ModItems.MONSTROUS_EYE.get().getDescription(), Component.translatable(Util.makeDescriptionId("structure", ResourceLocation.parse(WorldUtils.NETHER_GOLEM)))), pos, ChatFormatting.DARK_RED);
                                }
                            }))
                            , //地狱钥匙位置1魔法城堡
                            new MultiResonanceStoneItem.TargetProperties(ResourceLocation.parse(WorldUtils.NETHER_KEY_1), 35, Level.NETHER,
                            ((pos, serverPlayer) ->
                            {
                                if (CRCoreMod.isXaeroMapLoaded()) {
                                    XaeroWaypointUtils.sendWaypoint(serverPlayer, "eye_pos_mark", CRCoreMod.getInfo("eye_pos_mark", BTItems.NETHER_MONOLITH_KEY.get().getDescription(), Component.translatable(Util.makeDescriptionId("structure", ResourceLocation.parse(WorldUtils.NETHER_KEY_1)))), pos, WaypointColor.DARK_RED);
                                }
                                if (CRCoreMod.isJourneyMapLoaded()) {
                                    JourneyMapCompat.sendWaypoint(serverPlayer, "eye_pos_mark", CRCoreMod.getInfo("eye_pos_mark", BTItems.NETHER_MONOLITH_KEY.get().getDescription(), Component.translatable(Util.makeDescriptionId("structure", ResourceLocation.parse(WorldUtils.NETHER_KEY_1)))), pos, ChatFormatting.DARK_RED);
                                }
                                //地狱钥匙位置2地狱堡垒
                            })), new MultiResonanceStoneItem.TargetProperties(ResourceLocation.parse(WorldUtils.NETHER_KEY_2), 35, Level.NETHER,
                            ((pos, serverPlayer) ->
                            {
                                if (CRCoreMod.isXaeroMapLoaded()) {
                                    XaeroWaypointUtils.sendWaypoint(serverPlayer, "eye_pos_mark", CRCoreMod.getInfo("eye_pos_mark", BTItems.NETHER_MONOLITH_KEY.get().getDescription(), Component.translatable(Util.makeDescriptionId("structure", ResourceLocation.parse(WorldUtils.NETHER_KEY_2)))), pos, WaypointColor.DARK_RED);
                                }
                                if (CRCoreMod.isJourneyMapLoaded()) {
                                    JourneyMapCompat.sendWaypoint(serverPlayer, "eye_pos_mark", CRCoreMod.getInfo("eye_pos_mark", BTItems.NETHER_MONOLITH_KEY.get().getDescription(), Component.translatable(Util.makeDescriptionId("structure", ResourceLocation.parse(WorldUtils.NETHER_KEY_2)))), pos, ChatFormatting.DARK_RED);
                                }
                            }))
                    )
            )
    );

    public static final RegistryObject<Item> SKY_RESONANCE_STONE = REGISTRY.register("sky_resonance_stone",
            () -> new MultiResonanceStoneItem(new Item.Properties().stacksTo(1).rarity(Rarity.EPIC).fireResistant(),
                    //天域傀儡位置
                    List.of(new MultiResonanceStoneItem.TargetProperties(ResourceLocation.parse(WorldUtils.SKY_GOLEM), 160, AetherDimensions.AETHER_LEVEL,
                            ((pos, serverPlayer) ->
                            {
                                if (CRCoreMod.isXaeroMapLoaded()) {
                                    XaeroWaypointUtils.sendWaypoint(serverPlayer, "eye_pos_mark", CRCoreMod.getInfo("eye_pos_mark", ModItems.STORM_EYE.get().getDescription(), Component.translatable(Util.makeDescriptionId("structure", ResourceLocation.parse(WorldUtils.SKY_GOLEM)))), pos, WaypointColor.AQUA);
                                }
                                if (CRCoreMod.isJourneyMapLoaded()) {
                                    JourneyMapCompat.sendWaypoint(serverPlayer, "eye_pos_mark", CRCoreMod.getInfo("eye_pos_mark", ModItems.STORM_EYE.get().getDescription(), Component.translatable(Util.makeDescriptionId("structure", ResourceLocation.parse(WorldUtils.SKY_GOLEM)))), pos, ChatFormatting.AQUA);
                                }

                            }))
                            //天域钥匙位置1
                            , new MultiResonanceStoneItem.TargetProperties(ResourceLocation.parse(WorldUtils.AETHER_KEY_1), ResonanceStoneItem.SURFACE, AetherDimensions.AETHER_LEVEL,
                            ((pos, serverPlayer) ->
                            {
                                if (CRCoreMod.isXaeroMapLoaded()) {
                                    XaeroWaypointUtils.sendWaypoint(serverPlayer, "eye_pos_mark", CRCoreMod.getInfo("eye_pos_mark", BTItems.SKY_MONOLITH_KEY.get().getDescription(), Component.translatable(Util.makeDescriptionId("structure", ResourceLocation.parse(WorldUtils.AETHER_KEY_1)))), pos, WaypointColor.AQUA);
                                }
                                if (CRCoreMod.isJourneyMapLoaded()) {
                                    JourneyMapCompat.sendWaypoint(serverPlayer, "eye_pos_mark", CRCoreMod.getInfo("eye_pos_mark", BTItems.SKY_MONOLITH_KEY.get().getDescription(), Component.translatable(Util.makeDescriptionId("structure", ResourceLocation.parse(WorldUtils.AETHER_KEY_1)))), pos, ChatFormatting.AQUA);
                                }
                                //天域钥匙位置2
                            })), new MultiResonanceStoneItem.TargetProperties(ResourceLocation.parse(WorldUtils.AETHER_KEY_2), 100, AetherDimensions.AETHER_LEVEL,
                            ((pos, serverPlayer) ->
                            {
                                if (CRCoreMod.isXaeroMapLoaded()) {
                                    XaeroWaypointUtils.sendWaypoint(serverPlayer, "eye_pos_mark", CRCoreMod.getInfo("eye_pos_mark", BTItems.SKY_MONOLITH_KEY.get().getDescription(), Component.translatable(Util.makeDescriptionId("structure", ResourceLocation.parse(WorldUtils.AETHER_KEY_2)))), pos, WaypointColor.AQUA);
                                }
                                if (CRCoreMod.isJourneyMapLoaded()) {
                                    JourneyMapCompat.sendWaypoint(serverPlayer, "eye_pos_mark", CRCoreMod.getInfo("eye_pos_mark", BTItems.SKY_MONOLITH_KEY.get().getDescription(), Component.translatable(Util.makeDescriptionId("structure", ResourceLocation.parse(WorldUtils.AETHER_KEY_2)))), pos, ChatFormatting.AQUA);
                                }
                            }))
                    )
            )
    );

    public static final RegistryObject<Item> END_RESONANCE_STONE = REGISTRY.register("end_resonance_stone",
            () -> new ResonanceStoneItem(new Item.Properties().stacksTo(1).rarity(Rarity.EPIC).fireResistant(), ResourceLocation.parse(WorldUtils.STRONG_HOLD), ResonanceStoneItem.SURFACE, Level.OVERWORLD,
                    ((pos, serverPlayer) ->
                    {
                        if (CRCoreMod.isXaeroMapLoaded()) {
                            XaeroWaypointUtils.sendWaypoint(serverPlayer, "eye_pos_mark", CRCoreMod.getInfo("eye_pos_mark", Blocks.END_PORTAL.getName(), Component.translatable(Util.makeDescriptionId("structure", ResourceLocation.parse(WorldUtils.STRONG_HOLD)))), pos, WaypointColor.PURPLE);
                        }
                        if (CRCoreMod.isJourneyMapLoaded()) {
                            JourneyMapCompat.sendWaypoint(serverPlayer, "eye_pos_mark", CRCoreMod.getInfo("eye_pos_mark", Blocks.END_PORTAL.getName(), Component.translatable(Util.makeDescriptionId("structure", ResourceLocation.parse(WorldUtils.STRONG_HOLD)))), pos, ChatFormatting.DARK_PURPLE);
                        }

                    }), false)
    );



    public static final RegistryObject<Item> WITHER_SOUL_STONE = REGISTRY.register("wither_soul_stone", () -> new SimpleDescriptionItem(new Item.Properties().stacksTo(1).rarity(Rarity.EPIC).fireResistant(), false));

    public static final RegistryObject<Item> WITHER_SOUL_STONE_ACTIVATED = REGISTRY.register("wither_soul_stone_activated", () -> new WitherSoulStoneItem(new Item.Properties().stacksTo(1).rarity(Rarity.EPIC).fireResistant()));

    public static final RegistryObject<Item> DIVINE_FRAGMENT = REGISTRY.register("divine_fragment", () -> new SimpleDescriptionItem(new Item.Properties().stacksTo(16).rarity(Rarity.EPIC).fireResistant(), true));

    public static final RegistryObject<Item> MAGIC_BOTTLE = REGISTRY.register("magic_bottle", () -> new BlueBottleItem(new Item.Properties().stacksTo(1).rarity(Rarity.EPIC).fireResistant()));

    public static final RegistryObject<Item> THE_INCINERATOR_SOUL = REGISTRY.register("the_incinerator_soul", () -> new The_Incinerator((new Item.Properties()).stacksTo(1).rarity(Rarity.EPIC).fireResistant()));

    // 血戮莲华
    public static final RegistryObject<Item> BLOOD_LOTUS = REGISTRY.register("blood_lotus", () -> new SimpleDescriptionItem(new Item.Properties().stacksTo(1).fireResistant().rarity(Rarity.EPIC)));

    // 九天玄铁
    public static final RegistryObject<Item> NINE_HEAVEN_DARKSTEEL = REGISTRY.register("nine_heaven_darksteel", () -> new SimpleDescriptionItem(new Item.Properties().stacksTo(1).fireResistant().rarity(Rarity.EPIC)));

    //召唤器
    public static final RegistryObject<Item> BOSS_RUSH_MANAGER = REGISTRY.register("boss_rush_manager", () -> new BossRushManagerItem(new Item.Properties().stacksTo(1).fireResistant().rarity(Rarity.EPIC)));

    // 地狱 · 紫金武器（炽焰熔岩风格）
    public static final RegistryObject<Item> EMBERFANG = REGISTRY.register("emberfang", () -> new NetherMagicSwordItem(Tiers.NETHERITE, 3, -2.4F, new Item.Properties().stacksTo(1).fireResistant().rarity(Rarity.EPIC))); // 紫金短刃（匕首模板）
    public static final RegistryObject<Item> MAGMAHEART = REGISTRY.register("magmaheart", () -> new NetherMagicAxeItem(Tiers.NETHERITE, 3, -2.4F, new Item.Properties().stacksTo(1).fireResistant().rarity(Rarity.EPIC))); // 紫金斧
    public static final RegistryObject<Item> CINDERWYRM = REGISTRY.register("cinderwyrm", () -> new NetherMagicSwordItem(Tiers.NETHERITE, 3, -2.4F, new Item.Properties().stacksTo(1).fireResistant().rarity(Rarity.EPIC))); // 紫金长刀（太刀模板）
    public static final RegistryObject<Item> PURGING_SWALLOW = REGISTRY.register("purging_swallow", () -> new NetherMagicSwordItem(Tiers.NETHERITE, 3, -2.4F, new Item.Properties().stacksTo(1).fireResistant().rarity(Rarity.EPIC))); // 紫金雁翎（打刀模板）
    public static final RegistryObject<Item> PURGING_SWALLOW_SHEATH = REGISTRY.register("purging_swallow_sheath", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    public static final RegistryObject<Item> PURGING_SWALLOW_SHEATH_ALTER = REGISTRY.register("purging_swallow_sheath_alter", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    public static final RegistryObject<Item> ASHEN_CRESCENT = REGISTRY.register("ashen_crescent", () -> new NetherMagicSwordItem(Tiers.NETHERITE, 3, -2.4F, new Item.Properties().stacksTo(1).fireResistant().rarity(Rarity.EPIC))); // 紫金戟（关刀模板）

    // 天域 · 玉系武器（神圣光曜风格）
    public static final RegistryObject<Item> LUX_JADAE = REGISTRY.register("lux_jadae", () -> new AetherMagicSwordItem(Tiers.NETHERITE, 3, -2.4F, new Item.Properties().stacksTo(1).fireResistant().rarity(Rarity.EPIC))); // 玉曜（原名：白金剑）
    public static final RegistryObject<Item> GLACIS_JADAE = REGISTRY.register("glacis_jadae", () -> new AetherMagicSwordItem(Tiers.NETHERITE, 3, -2.4F, new Item.Properties().stacksTo(1).fireResistant().rarity(Rarity.EPIC))); // 玉霜（原名：白金长剑）
    public static final RegistryObject<Item> MONS_JADAE = REGISTRY.register("mons_jadae", () -> new AetherMagicSwordItem(Tiers.NETHERITE, 3, -2.4F, new Item.Properties().stacksTo(1).fireResistant().rarity(Rarity.EPIC))); // 玉岳（原名：白金大剑）
    public static final RegistryObject<Item> IRIS_JADAE = REGISTRY.register("iris_jadae", () -> new AetherMagicSwordItem(Tiers.NETHERITE, 3, -2.4F, new Item.Properties().stacksTo(1).fireResistant().rarity(Rarity.EPIC))); // 玉虹（原名：白金枪）

    public static final RegistryObject<Item> MAGIC_DAGGER = REGISTRY.register("magic_dagger",
            () -> new AllMagicSwordItem(Tiers.NETHERITE, 3, -2.4F, new Item.Properties().stacksTo(1).fireResistant().rarity(Rarity.EPIC)));
    public static final RegistryObject<Item> MAGIC_AXE = REGISTRY.register("magic_axe",
            () -> new AllMagicSwordItem(Tiers.NETHERITE, 3, -2.4F, new Item.Properties().stacksTo(1).fireResistant().rarity(Rarity.EPIC)));
    public static final RegistryObject<Item> MAGIC_TACHI = REGISTRY.register("magic_tachi",
            () -> new AllMagicSwordItem(Tiers.NETHERITE, 3, -2.4F, new Item.Properties().stacksTo(1).fireResistant().rarity(Rarity.EPIC)));
    public static final RegistryObject<Item> MAGIC_KATANA = REGISTRY.register("magic_katana",
            () -> new AllMagicSwordItem(Tiers.NETHERITE, 3, -2.4F, new Item.Properties().stacksTo(1).fireResistant().rarity(Rarity.EPIC)));
    public static final RegistryObject<Item> MAGIC_KATANA_SHEATH = REGISTRY.register("magic_katana_sheath", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));
    public static final RegistryObject<Item> MAGIC_KATANA_SHEATH_ALTER = REGISTRY.register("magic_katana_sheath_alter", () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));

    public static final RegistryObject<Item> MAGIC_HALBERD = REGISTRY.register("magic_halberd",
            () -> new AllMagicSwordItem(Tiers.NETHERITE, 3, -2.4F, new Item.Properties().stacksTo(1).fireResistant().rarity(Rarity.EPIC)));
    public static final RegistryObject<Item> MAGIC_SWORD = REGISTRY.register("magic_sword",
            () -> new AllMagicSwordItem(Tiers.NETHERITE, 3, -2.4F, new Item.Properties().stacksTo(1).fireResistant().rarity(Rarity.EPIC)));
    public static final RegistryObject<Item> MAGIC_LONGSWORD = REGISTRY.register("magic_longsword",
            () -> new AllMagicSwordItem(Tiers.NETHERITE, 3, -2.4F, new Item.Properties().stacksTo(1).fireResistant().rarity(Rarity.EPIC)));
    public static final RegistryObject<Item> MAGIC_GREATSWORD = REGISTRY.register("magic_greatsword",
            () -> new AllMagicSwordItem(Tiers.NETHERITE, 3, -2.4F, new Item.Properties().stacksTo(1).fireResistant().rarity(Rarity.EPIC)));
    public static final RegistryObject<Item> MAGIC_SPEAR = REGISTRY.register("magic_spear",
            () -> new AllMagicSwordItem(Tiers.NETHERITE, 3, -2.4F, new Item.Properties().stacksTo(1).fireResistant().rarity(Rarity.EPIC)));

}
