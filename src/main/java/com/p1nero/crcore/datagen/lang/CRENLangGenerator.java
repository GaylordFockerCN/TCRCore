package com.p1nero.crcore.datagen.lang;

import com.github.L_Ender.cataclysm.init.ModItems;
import com.hm.efn.registries.EFNItem;
import com.p1nero.crcore.CRCoreMod;
import com.p1nero.crcore.block.CRBlocks;
import com.p1nero.crcore.client.CRKeyMappings;
import com.p1nero.crcore.effect.CREffects;
import com.p1nero.crcore.entity.CREntities;
import com.p1nero.crcore.item.CRItems;
import com.p1nero.crcore.worldgen.CRBiomes;
import com.p1nero.p1nero_ec.effect.PECEffects;
import com.p1nero.tcr_bosses.entity.TCRBossEntities;
import com.yesman.epicskills.registry.entry.EpicSkillsItems;
import net.minecraft.data.PackOutput;
import net.minecraft.world.item.Items;

public class CRENLangGenerator extends CRLangProvider {
    public CRENLangGenerator(PackOutput output) {
        super(output, "en_us");
    }

    @Override
    protected void addTranslations() {
        this.add("gamerule.maxCloudlandPlayerCount", "Maximum Cloudland Player Count");
        this.add("gamerule.maxCloudlandPlayerCount.description", "Excess players will be unable to enter");
        this.add("gamerule.maxInfiniteSamsaraPlayerCount", "Maximum Infinite Samsara Player Count");
        this.add("gamerule.maxInfiniteSamsaraPlayerCount.description", "Excess players will be switched to spectator mode");

        this.addCRPonderText("falchion_basic_attack_combo", "Basic Attack Combo", "Basic Attacks", "Dash Attack", "Jump Attack");
        this.addCRPonderText("falchion_art", "Skill", "Use different skills with direction keys", "Forward + Skill: Double upward slash", "Left/Right + Skill: Fast slash with full super armor", "Backward + Skill: Sweeping slash combo that can knock down enemies");

        this.add("button.cr_core.menu.exit", "Exit");
        this.add("button.cr_core.menu.mods", "Mods");
        this.add("button.cr_core.menu.accessibility", "Accessibility");
        this.add("button.cr_core.menu.language", "Language");
        this.add("button.cr_core.menu.settings", "Settings");
        this.add("button.cr_core.menu.discord", "Official Discord");

        this.add("skill_tree.cr_core.magic", "Magic Skills");

        this.add("unlock_tip.epicskills.prodigy.critical_knowledge", "You are not destined to do this");
        this.add("unlock_tip.epicskills.prodigy.dancing_blade", "Kill 50 Saulomnk and 50 Evil Skeleton");
        this.add("unlock_tip.epicskills.prodigy.lethal_focus", "You are not destined to do this");

        this.add("unlock_tip.epicskills.prodigy.shooting_style", "Kill 2 Enderman");
        this.add("unlock_tip.epicskills.prodigy.punishment_kick", "Kill 25 Enderman");

        this.add("unlock_tip.epicskills.prodigy.arrow_tenacity", "Kill 5 skeleton");
        this.add("unlock_tip.epicskills.prodigy.dodge_master", "Kill 50 skeleton");

        this.add("unlock_tip.epicskills.prodigy.ender_step", "Kill 50 Enderman");
        this.add("unlock_tip.epicskills.prodigy.ender_obscuris", "Kill 250 Enderman");
        this.add("unlock_tip.epicskills.prodigy.time_travel", "Kill 1000 Enderman");

        this.add("unlock_tip.epicskills.prodigy.buster_parade", "Kill 10 Hollow");
        this.add("unlock_tip.epicskills.prodigy.perfect_bulwark", "Kill 50 Endermen");
        this.add("unlock_tip.epicskills.prodigy.avatar_of_might", "Kill 50 Hollow");

        this.add("unlock_tip.epicskills.prodigy.precise_roll", "Sprint 4 km");
        this.add("unlock_tip.epicskills.prodigy.bull_charge", "Kill 20 Ravager");

        this.add("unlock_tip.epicskills.prodigy.shulker_cloak", "Kill 36 shulker");
        this.add("unlock_tip.epicskills.prodigy.soul_protection", "Kill 60 Wither Skeleton");
        this.add("unlock_tip.epicskills.prodigy.vampirize", "Kill 20 Evil Skeleton");
        this.add("unlock_tip.epicskills.prodigy.dopamine", "Kill 27 Lycanth");
        this.add("unlock_tip.epicskills.prodigy.lunatic_vivacity", "Kill 9 Ghast");
        this.add("unlock_tip.epicskills.prodigy.voodoo_magic", "Kill 10 Evoker");
        this.add("unlock_tip.epicskills.prodigy.manipulator", "Kill 6 Saulomnk");

        this.add("unlock_tip.epicskills.prodigy.all_eyes_on_you", "Kill 100 Evil Skeleton");
        this.add("unlock_tip.epicskills.prodigy.all_eyes_on_me", "Kill 100 Saulomnk");

        this.add("unlock_tip.epicskills.prodigy.inner_growth", "Elimate the Ender Dragon");
        this.add("unlock_tip.epicskills.prodigy.shadow_step", "Elimate the Wither");

        this.add("travelerstitles.cr_core.sanctum", "Realm of Dreams");
        this.add("travelerstitles.cr_core.real", "The Unreal Reality");
        this.add("travelerstitles.minecraft.overworld", "Overworld");
        this.add("travelerstitles.aether.the_aether", "The Aether");
        this.add("travelerstitles.minecraft.the_nether", "The Nether");
        this.add("travelerstitles.minecraft.the_nether.color", "750909");
        this.add("travelerstitles.minecraft.the_end", "The End");
        this.add("travelerstitles.minecraft.the_end.color", "4f219e");
        this.add("travelerstitles.pbf1.sanctum_of_the_battle1", "Infinite Samsara");

        this.addBiome(CRBiomes.AIR, "");
        this.addBiome(CRBiomes.REAL, "");

        // Prologue

        this.addEffect(CREffects.SOUL_INCINERATOR, "Soul Fire");
        this.addEffect(PECEffects.SOUL_INCINERATOR, "Soul Fire");

        this.add("epicfight.skill_slot.passive4", "Passive 4");
        this.add("epicfight.skill_slot.passive5", "Passive 5");
        this.add("epicfight.skill_slot.passive6", "Passive 6");

        this.add("item.domesticationinnovation.collar_tag.cr_info", "It allows for special enchantments to be applied to pets.");
        this.add("block.domesticationinnovation.pet_bed_white.cr_info", "Allows pets to respawn on the pet bed.");
        this.addCRItemInfo(net.blay09.mods.waystones.item.ModItems.warpStone, "Click the §6[Scroll]§r button in the inventory to teleport to activated waystones!");
        this.addCRItemInfo(EFNItem.DEEPDARK_HEART.get(), "Obtained by defeating the §2[Warden]§r or §2[Captain Cornelia]§r");
        this.addCRItemInfo(ModItems.CORAL_CHUNK.get(), "Obtained by defeating the §a[Coral Colossus]§r in the §dcloudland of The Leviathan§r");
        this.addCRItemInfo(com.github.dodo.dodosmobs.init.ModItems.CHIERA_CLAW.get(), "Obtained by defeating the §e[Bone Chimera]§r");
        this.addCRItemInfo(ModItems.CHITIN_CLAW.get(), "Obtained by defeating the §3[Giant Claw Guard]§r in the §3cloudland of Scylla§r");
        this.addCRItemInfo(Items.DRAGON_EGG, "Obtained by defeating the §d[Ender Dragon]§r in the §dEnd§r");
        this.addCRItemInfo(EpicSkillsItems.ABILIITY_STONE.get(), "Right-click to use and gain skill points");
        this.addCRItemInfo(com.kuzhi.findme.common.ModItems.NAME_PAPER.get(), "Use on a tamed mount to register it in the Mount Manager");

        this.add("itemGroup.tcr.items", "The Casket of Reveries — Core Items");
        this.add("itemGroup.tcr.weapons", "The Casket of Reveries — Weapons");
        this.add("key.categories." + CRCoreMod.MOD_ID, "The Casket of Reveries — Core");
        this.addKeyMapping(CRKeyMappings.RIPTIDE, "Riptide");

        this.addKeyMapping(CRKeyMappings.EXIT_SPECTATOR, "Exit Spectator Mode");

        this.add("unlock_tip.cr_core.battleborn.water_avoid1", "Learned by trading with §6[Ribbit]§f using §d[Block of Amethyst]§f");
        this.add("unlock_tip.cr_core.get_vatansever", "Unlocks after obtaining the §d[Vatansever]§f");
        this.addSkill("water_avoid", "Water Avoidance Charm", "Allows breathing underwater!");
        this.addSkill("fire_avoid", "Fire Avoidance Charm", "Immunity to fire damage!");
        this.addSkill("perfect_dodge", "Dodge Effect", "Play a cool animation when perfect dodge!");
        this.addSkill("regen_mana", "Mana Regeneration", "After a perfect dodge or perfect parry, restore %d%% of max mana!");

        this.add(CRItems.BLOOD_LOTUS.get(), "Blood-Lotus of Carnage");
        this.addItemUsageInfo(CRItems.BLOOD_LOTUS.get(), "High-tier material. Can upgrade certain basic weapons into high-tier weapons.");
        this.add(CRItems.NINE_HEAVEN_DARKSTEEL.get(), "Nine Heavens Darksteel");
        this.addItemUsageInfo(CRItems.NINE_HEAVEN_DARKSTEEL.get(), "High-tier material. Can upgrade certain basic weapons into high-tier weapons.");
        this.add(CRItems.RETRACEMENT_STONE.get(), "Retracement Stone");
        this.addItemUsageInfo(CRItems.RETRACEMENT_STONE.get(), "After use, it will clear all entities in [%s] !");
        this.add(CRItems.BOSS_RUSH_MANAGER.get(), "Oracle");
        this.addItemUsageInfo(CRItems.BOSS_RUSH_MANAGER.get(), "Can only be used in Infinite Samsara. After use, it summons 8 bosses one by one in a random order. If you died you need to restart the challenge! The item will not be consumed.");
        this.add(CRItems.RESET_SKILL_STONE.get(), "Reset Skill Stone");
        this.addItemUsageInfo(CRItems.RESET_SKILL_STONE.get(), "After use, it will reset all skills in the skill tree and refund the points, very precious!");
        this.add(CRItems.PROOF_OF_ADVENTURE_PLUS.get(), "True · Proof of Adventure");
        this.addItemUsageInfo(CRItems.PROOF_OF_ADVENTURE_PLUS.get(), "The ultimate glory!");
        this.add(CRItems.PROOF_OF_BOSS_RUSH.get(), "Badge of Boss Rush");
        this.addItemUsageInfo(CRItems.PROOF_OF_BOSS_RUSH.get(), "YOU ARE ...INVINCIBLE!");
        this.add(CRItems.DIVINE_FRAGMENT.get(), "Divine Fragment");
        this.addItemUsageInfo(CRItems.DIVINE_FRAGMENT.get(), "It records the will of the gods.");
        this.add(CRItems.ABYSS_FRAGMENT.get(), "Echo of the Abyssal Dirge");
        this.add(CRItems.DESERT_FRAGMENT.get(), "Echo of Forgotten Sands");
        this.add(CRItems.ENDER_FRAGMENT.get(), "Shard of the Final Verse");
        this.add(CRItems.MECH_FRAGMENT.get(), "Remains of the Perpetual Gear");
        this.add(CRItems.NETHERITE_FRAGMENT.get(), "Embers of the Quenched Molten Heart");
        this.add(CRItems.FLAME_FRAGMENT.get(), "Echo of the First Flame");
        this.add(CRItems.STORM_FRAGMENT.get(), "Shard of the Thunderous Roar");
        this.add(CRItems.SOUL_FRAGMENT.get(), "Dust of the Cursed Bone Prison");
        this.add(CRItems.WITHER_SOUL_STONE.get(), "Wither Soul Stone");
        this.addItemUsageInfo(CRItems.WITHER_SOUL_STONE.get(), "It seems to have lost its magic for now, just a unique stone. Figure out how to reawaken it!");
        this.add(CRItems.WITHER_SOUL_STONE_ACTIVATED.get(), "Wither Soul Stone");
        this.addItemUsageInfo(CRItems.WITHER_SOUL_STONE_ACTIVATED.get(), "Can open a gateway to the §6[Infinite Samsara]§r.");
        this.add(CRItems.MAGIC_BOTTLE.get(), "Magic Bottle");
        this.addItemUsageInfo(CRItems.MAGIC_BOTTLE.get(), "Restores a certain percentage of mana when used. Once depleted, must be used in the Sanctum to replenish MP.");
        this.add(CRItems.DRAGON_FLUTE.get(), "Dragon Flute");
        this.addItemUsageInfo(CRItems.DRAGON_FLUTE.get(), "Right-click to capture a dragon; right-click again to release it.");
        this.add(CRItems.RESONANCE_STONE.get(), "Resonance Stone");
        this.add(CRItems.LAND_RESONANCE_STONE.get(), "Land Resonance Stone");
        this.add(CRItems.OCEAN_RESONANCE_STONE.get(), "Ocean Resonance Stone");
        this.add(CRItems.CURSED_RESONANCE_STONE.get(), "Cursed Resonance Stone");
        this.add(CRItems.CORE_RESONANCE_STONE.get(), "Core Resonance Stone");
        this.add(CRItems.NETHER_RESONANCE_STONE.get(), "Nether Resonance Stone");
        this.add(CRItems.SKY_RESONANCE_STONE.get(), "Aether Resonance Stone");
        this.add(CRItems.END_RESONANCE_STONE.get(), "End Resonance Stone");
        this.add(CRItems.CORE_FLINT.get(), "Core Flint");
        this.addItemUsageInfo(CRItems.CORE_FLINT.get(), "Use on an Obsidian Frame to open a Nether Portal.");
        this.add(CRItems.PROOF_OF_ADVENTURE.get(), "Proof of Adventure");
        this.addItemUsageInfo(CRItems.PROOF_OF_ADVENTURE.get(), "Forged from the names of all foes vanquished by your blade. Your journey has reached its end, and your courage is now legend.");
        this.add(CRItems.DUAL_BOKKEN.get(), "Bokeen");
        this.addItemUsageInfo(CRItems.DUAL_BOKKEN.get(), "I may have skill issue but I'm not lacking on dedication so do you lacking in dedication?");
        this.add(CRItems.VOID_CORE.get(), "Void Essence");
        this.addItemUsageInfo(CRItems.VOID_CORE.get(), "Dropped by the [Ender Guardian] when defeated");
        this.add(CRItems.ABYSS_CORE.get(), "Abyss Essence");
        this.addItemUsageInfo(CRItems.ABYSS_CORE.get(), "Dropped by [The Leviathan] when defeated");
        this.add(CRItems.ARTIFACT_TICKET.get(), "Artifact Essence");
        this.addItemUsageInfo(CRItems.ARTIFACT_TICKET.get(), "Can be used to refine artifact with the §3[Ferry girl]§r at the §d[Saint Harbor]§r");
        this.add(CRItems.RARE_ARTIFACT_TICKET.get(), "Golden Artifact Essence");
        this.addItemUsageInfo(CRItems.RARE_ARTIFACT_TICKET.get(), "Can be used to refine rare artifact with the §3[Ferry girl]§r at the §d[Saint Harbor]§r");
        this.add(CRItems.ANCIENT_ORACLE_FRAGMENT.get(), "Oracle Fragment");
        this.addItemUsageInfo(CRItems.ANCIENT_ORACLE_FRAGMENT.get(), "§c§kI'm Your...");

        this.add(CRItems.EMBERFANG.get(), "Emberfang");
        this.add(CRItems.MAGMAHEART.get(), "Magmaheart");
        this.add(CRItems.CINDERWYRM.get(), "Cinderwyrm");
        this.add(CRItems.PURGING_SWALLOW.get(), "Purging Swallow");
        this.add(CRItems.ASHEN_CRESCENT.get(), "Ashen Crescent");

        this.add(CRItems.LUX_JADAE.get(), "Lux Jadae");
        this.add(CRItems.GLACIS_JADAE.get(), "Glacis Jadae");
        this.add(CRItems.MONS_JADAE.get(), "Mons Jadae");
        this.add(CRItems.IRIS_JADAE.get(), "Iris Jadae");

        this.add(CRItems.MAGIC_DAGGER.get(), "Nightveil");
        this.add(CRItems.MAGIC_AXE.get(), "Landsever");
        this.add(CRItems.MAGIC_TACHI.get(), "Empyrean");
        this.add(CRItems.MAGIC_KATANA.get(), "Thoughtspring");
        this.add(CRItems.MAGIC_HALBERD.get(), "Legionfall");
        this.add(CRItems.MAGIC_SWORD.get(), "Honorbound");
        this.add(CRItems.MAGIC_LONGSWORD.get(), "Starfall");
        this.add(CRItems.MAGIC_GREATSWORD.get(), "Ninehold");
        this.add(CRItems.MAGIC_SPEAR.get(), "Heavenrend");

        this.addInfo("can_only_equip_one", "Only one badge can be equipped!");
        this.addInfo("time_used", "Time Used: [%s]");
        this.addInfo("difficulty", "Difficulty: [%s]");
        this.addInfo("boss_health_modified_by_players", "Affected by the number of nearby players, Boss attributes have changed!");
        this.addInfo("use_command_to_modify_limit", "[Warning]: The maximum number of players has been reached. Please contact the administrator to use \"%s\" to modify the game rules.");
        this.addInfo("use_command_to_modify_limit1", "[Warning]: The maximum number of players has been reached. Please contact the administrator");
        this.addInfo("use_command_to_modify_limit2", "to use \"%s\" to modify the game rules.");
        this.addInfo("ocean_tower_breaking", "Ocean Tower is answering the Abyss... Please wait.");
        this.addInfo("team_progress_synced", "Team progress synced!");
        this.addInfo("pet_respawn", "Player death detected, [%s] has respawned in sanctum...");
        this.addInfo("boss_will_respawn", "Boss will respawn in %ds...");
        this.addInfo("magic_sword_desc", "When playing air attack or dash attack, it will ignore cooldown and mana cost, automatically casting the equipped magic with half level.");
        this.addInfo("obey_rule", "You have defied the destiny!!");
        this.addInfo("difficulty_change_success", "Successfully changed game difficulty! Current difficulty: %s");
        this.addInfo("difficulty_change_failed", "Error: Failed to change game difficulty! No admin permission or invalid parameter!");
        this.addInfo("shake_penalty_warning", "[Warning]:Shake will consume more stamina!");
        this.addInfo("wither_parry_tip", "Perfect Parry to hurt [%s]!");
        this.addInfo("more_beautiful_models_and_trail", "Custom 3D weapon trail texture expansion, optional");
        this.addInfo("temp_dragon_flute", "[Temporary Dragon Flute]: It will be consumed after use!");
        this.addInfo("dragon_die_back", "Your dragon has died, no pet bed detected, and has beed saved to a new dragon flute");
        this.addInfo("only_work_on_dragon", "Only work on Dragon!");
        this.addInfo("creative_may_lost_progress", "Warning: Defeating the boss in Creative Mode will not progress the game!");
        this.addInfo("exit_spectator_in_pbf1", "Press [%s] to exit Spectator Mode and return to the Sanctum.");
        this.addInfo("cataclysm_humanoid_drop_desc", "Dropped at [%s] by defeating [%s]");
        this.addInfo("can_not_use_scroll_directly", "Please enchant the spell to a weapon to use it!!");
        this.addInfo("i18n_pack", "I18n pack, thanks to all translators!");
        this.addInfo("can_not_dodge", "Boss attacks cannot be dodged!");
        this.addInfo("can_not_guard", "Boss attacks cannot be blocked!");
        this.addInfo("mimic_defense", "%s's current defense: %s%%. Let %s learn more animations to lower its defense!");
        this.addInfo("pec_weapon_lock", "Weapon skill locked! In [%s] defeat [%s]  to unlock!");
        this.addInfo("resonance_stone_usage", "Can resonate with the location of the Angel's seal");
        this.addInfo("resonance_search_failed", "[ERROR]：Failed to Resonate! Please retry after restarting the game! Please keep the latest.log and report to the author! [%s]");
        this.addInfo("yamato_skill_lock", "[%s] are locked. Requires special enchantment book to unlock!");
        this.addInfo("open_backpack_tutorial", "Press [%s] to view Interspatial Storage");
        this.addInfo("boss_nearby_cannot_use_cinderous_soulcaller", "Cannot use Cinderous Soulcaller while a boss is nearby!");
        this.addInfo("resonance_stone_working", "[%s] Resonating... Please wait patiently...");
        this.addInfo("containing_dragon", "Type: [%s]");
        this.addInfo("dragon_owner", "Owner: [%s]");
        this.addInfo("map_pos_marked_press_to_open", "Labeled location, press [%s] to view the map.");
        this.addInfo("press_to_open_skill_tree", "Press %s to open Skill Tree");
        this.addInfo("please_use_custom_flint_and_steel", "Please use [%s] to spawn portal");
        this.addInfo("require_item_to_wake", "Require [%s]...");
        this.addInfo("weapon_no_interact", "Cannot interact! Please press [%s] vanilla mode or other item.");
        this.addInfo("nothing_happen_after_bless", "§dNothing happened... The [Eye] has been used.");
        this.addInfo("dim_max_players", "§6Maximum capacity reached");
        this.addInfo("can_not_enter_before_finish", "§6You are not destined to enter this cloudland.");
        this.addInfo("can_not_do_this_too_early", "§6You are not destined to do this.");
        this.addInfo("illegal_item_tip", "§cIllegal Item!");
        this.addInfo("illegal_item_tip2", "§6Currently, you are not destined to use this item.");

        this.addInfo("no_place_to_ship", "No space for ship!");
        this.addInfo("boss_killed_ready_return", "§6Boss has been defeated! Block interaction unlocked!");
        this.addInfo("click_to_return", "§a[Click to return]");
        this.addInfo("cs_warning", "§c§l WARNING！Compute Shader is inactive now! You could enable it in Epic Fight config to get a better experience!");
        this.addInfo("dim_block_no_interact", "§cBoss has not been defeated! Cannot interact with the cloudland blocks yet!");
        this.addInfo("dim_block_no_interact_no_drop", "§cBoss has not been defeated! Break block will not drop anything!!");
        this.addInfo("altar_dim_info", "Cloudland Info:");
        this.addInfo("related_loot", "Monster: [%s] | Related Loot: [%s]");
        this.add(CRBlocks.CURSED_ALTAR_BLOCK.get(), "Cursed Altar");
        this.add(CRBlocks.ABYSS_ALTAR_BLOCK.get(), "Abyss Altar");
        this.add(CRBlocks.STORM_ALTAR_BLOCK.get(), "Storm Altar");
        this.add(CRBlocks.FLAME_ALTAR_BLOCK.get(), "Flame Altar");
        this.add(CRBlocks.DESERT_ALTAR_BLOCK.get(), "Desert Altar");
        this.add(CRBlocks.MONST_ALTAR_BLOCK.get(), "Monst Altar");
        this.add(CRBlocks.VOID_ALTAR_BLOCK.get(), "Void Altar");
        this.add(CRBlocks.MECH_ALTAR_BLOCK.get(), "Mech Altar");

        this.addInfo("after_heal_stop_attack", "§6Stop attack to clear anggression.");
        this.addInfo("dim_demending", "§6Rebuilding... Wait[%d§6]s");
        this.addInfo("to_be_continue", "To Be Continue...");
        this.addInfo("to_be_continue2", "[P1nero]: §6Thank you for playing! More bosses are in the making, stay tuned for more!");
        this.addInfo("press_to_open_battle_mode", "§cPress [%s] to enable Battle Mode!§r");
        this.addInfo("iron_golem_name", "Sky Island Guardian");



        this.addInfo("reset_when_no_player", "If no players remain in the Cloudland, leaving for too long will reset the Cloudland!");
        this.addInfo("on_full_set", "Full Set Effect");
        this.addInfo("unlock_new_skill_page", "A new skill book interface has been unlocked!");
        this.addInfo("unlock_new_skill", "Unlocked [%s]!");
        this.addInfo("unlock_new_skill_sub", "Press §6[%s]§r to check new skill");
        this.addInfo("hit_barrier", "This area is not available yet. Come back later!");

        this.addInfo("death_info", "§6When enemies are too powerful, try combining different skills!");
        this.addInfo("enter_dimension_tip", "Right-click the altar core to enter the Cloudland");
        this.addInfo("use_true_eye_tip", "Please use [%s] to right-click the altar core");

        this.addInfo("add_item_tip", "New item obtained: %s × %d!");
        this.addInfo("press_to_open_portal_screen2", "Click the §6[Scroll]§r in the inventory to return to previously activated stones!");
        this.addInfo("lock_tutorial", "§6[[%s§6]§r to lock on");
        this.addInfo("lock_tutorial_sub", "§cMove the mouse to switch targets!");
        this.addInfo("riptide_tutorial", "§6[[%s§6]§f to §bRiptide");
        this.addInfo("dodge_tutorial", "§6[[%s§6]§f to dodge");
        this.addInfo("weapon_innate_tutorial", "§6[[%s§6]§f to use your weapon's skill");
        this.addInfo("weapon_innate_charge_tutorial", "§6[Perfect Dodge]§c or §6[Perfect Parry]§c can charge certain weapons!");
        this.addInfo("perfect_dodge_tutorial", "§cDodge in time to Perfect Dodge!");
        this.addInfo("hurt_damage", "Dealt [ %s ] damage!");
        this.addInfo("parry_tutorial", "§6[[%s§6]§f to guard");
        this.addInfo("perfect_parry_tutorial", "§cBlock in time to Perfect Parry!");
        this.addInfo("you_pass", "§6You passed!!");


        this.addInfo("eye_pos_mark", "Location of [%s]: [%s]");

        this.addAdvancement(CRCoreMod.MOD_ID, "The Casket of Reveries", "Where the dream begins.");

        this.add(CREntities.CHRONOS_SOL.get(), "Chronos Sol");
        this.add(CREntities.FERRY_GIRL.get(), "Ferry girl");
        this.add(CREntities.ORNN.get(), "Old Ornn");
        this.add(CREntities.AINE.get(), "Aine");
        this.add(CREntities.TUTORIAL_GOLEM.get(), "Training Golem");
        this.add(CREntities.TUTORIAL_HUMANOID.get(), "Humanoid Training Golem");
        this.add(CREntities.CR_MIMIC.get(), "Me?");
        this.add(CREntities.BOSS_RUSH_MANAGER.get(), "Boss Rush Manager");

        this.add(TCRBossEntities.LEVIATHAN_HUMANOID.get(), "Thalassa Mare");
        this.add(TCRBossEntities.HARBINGER_HUMANOID.get(), "Letum Quietus");
        this.add(TCRBossEntities.ENDER_GUARDIAN_HUMANOID.get(), "Nihil Vacuum");
        this.add(TCRBossEntities.IGNIS_HUMANOID.get(), "Ignis Ardens");
        this.add(TCRBossEntities.IGNIS_SHIELD.get(), "Ignis Ardens Shield");
        this.add(TCRBossEntities.SCYLLA_HUMANOID.get(), "Caelum Altum");
        this.add(TCRBossEntities.ANCIENT_REMNANT_HUMANOID.get(), "Terra Montis");
        this.add(TCRBossEntities.MALEDICTUS_HUMANOID.get(), "Anima Essentia");
        this.add(TCRBossEntities.NETHERITE_HUMANOID.get(), "Infernus Abyssus");

        this.add(TCRBossEntities.GOLDEN_EXECUTOR.get(), "Golden Executor");
        this.add(TCRBossEntities.VALKYRIE.get(), "Valkyrie Queen");
        this.add(TCRBossEntities.EVENING_GHOST.get(), "Evening Ghost");
        this.add(TCRBossEntities.GILDED_HUNTER.get(), "Gilded Hunter");

        // Show Armamentarium

        // Yamato trade
    }
}
