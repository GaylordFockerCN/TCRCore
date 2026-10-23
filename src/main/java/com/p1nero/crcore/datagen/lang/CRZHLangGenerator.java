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

public class CRZHLangGenerator extends CRLangProvider {
    public CRZHLangGenerator(PackOutput output) {
        super(output, "zh_cn");
    }

    @Override
    protected void addTranslations() {
        this.add("gamerule.maxCloudlandPlayerCount", "最大幻境玩家数量");
        this.add("gamerule.maxCloudlandPlayerCount.description", "多余的玩家将无法进入");
        this.add("gamerule.maxInfiniteSamsaraPlayerCount", "最大轮回绝境玩家数量");
        this.add("gamerule.maxInfiniteSamsaraPlayerCount.description", "多余的玩家将转为观察者模式");

        this.addCRPonderText("falchion_basic_attack_combo", "基础连段演示", "普通攻击连段", "冲刺攻击派生", "跳跃攻击派生");
        this.addCRPonderText("falchion_art", "武技", "通过方向键使用不同技能", "前进键 + 技能: 二连挑击", "左右方向键 + 技能: 全程霸体的快速斩击", "后退键 + 技能: 可击倒目标的横扫劈砍连招");

        this.add("button.cr_core.menu.exit", "退出游戏");
        this.add("button.cr_core.menu.mods", "Mods");
        this.add("button.cr_core.menu.accessibility", "辅助功能");
        this.add("button.cr_core.menu.language", "语言");
        this.add("button.cr_core.menu.settings", "设置");
        this.add("button.cr_core.menu.discord", "官方Discord");

        this.add("skill_tree.cr_core.magic", "魔法技能");

        this.add("unlock_tip.epicskills.prodigy.critical_knowledge", "当前没有做此事的命运");
        this.add("unlock_tip.epicskills.prodigy.dancing_blade", "击杀50只索罗蒙僧和击杀50只邪恶骷髅");
        this.add("unlock_tip.epicskills.prodigy.lethal_focus", "当前没有做此事的命运");

        this.add("unlock_tip.epicskills.prodigy.shooting_style", "击杀2只末影人");
        this.add("unlock_tip.epicskills.prodigy.punishment_kick", "击杀25只末影人");

        this.add("unlock_tip.epicskills.prodigy.arrow_tenacity", "击杀5只骷髅");
        this.add("unlock_tip.epicskills.prodigy.dodge_master", "击杀50只骷髅");

        this.add("unlock_tip.epicskills.prodigy.ender_step", "击杀50只末影人");
        this.add("unlock_tip.epicskills.prodigy.ender_obscuris", "击杀250只末影人");
        this.add("unlock_tip.epicskills.prodigy.time_travel", "击杀1000只末影人");

        this.add("unlock_tip.epicskills.prodigy.buster_parade", "击杀10只活尸");
        this.add("unlock_tip.epicskills.prodigy.perfect_bulwark", "击杀50只末影人");
        this.add("unlock_tip.epicskills.prodigy.avatar_of_might", "击杀50只活尸");

        this.add("unlock_tip.epicskills.prodigy.precise_roll", "冲刺4公里");
        this.add("unlock_tip.epicskills.prodigy.bull_charge", "击杀40只劫掠兽");

        this.add("unlock_tip.epicskills.prodigy.shulker_cloak", "击杀36只潜影贝");
        this.add("unlock_tip.epicskills.prodigy.soul_protection", "击杀60只凋灵骷髅");
        this.add("unlock_tip.epicskills.prodigy.vampirize", "击杀20只邪恶骷髅");
        this.add("unlock_tip.epicskills.prodigy.dopamine", "击杀27只狼人");
        this.add("unlock_tip.epicskills.prodigy.lunatic_vivacity", "击杀9只恶魂");
        this.add("unlock_tip.epicskills.prodigy.voodoo_magic", "击杀10只唤魔者");
        this.add("unlock_tip.epicskills.prodigy.manipulator", "击杀6只索罗蒙僧");

        this.add("unlock_tip.epicskills.prodigy.all_eyes_on_you", "击杀100只邪恶骷髅");
        this.add("unlock_tip.epicskills.prodigy.all_eyes_on_me", "击杀100只索罗蒙僧");

        this.add("unlock_tip.epicskills.prodigy.inner_growth", "击败末影龙");
        this.add("unlock_tip.epicskills.prodigy.shadow_step", "击败凋灵");

        this.add("travelerstitles.cr_core.sanctum", "梦之领域");
        this.add("travelerstitles.cr_core.real", "永远抵达不到的现实");
        this.add("travelerstitles.minecraft.overworld", "记忆中的主世界");
        this.add("travelerstitles.aether.the_aether", "记忆中的天界");
        this.add("travelerstitles.minecraft.the_nether", "记忆中的下界");
        this.add("travelerstitles.minecraft.the_nether.color", "750909");
        this.add("travelerstitles.minecraft.the_end", "记忆中的终界");
        this.add("travelerstitles.minecraft.the_end.color", "4f219e");
        this.add("travelerstitles.pbf1.sanctum_of_the_battle1", "轮回绝境");

        this.addBiome(CRBiomes.AIR, "");
        this.addBiome(CRBiomes.REAL, "");

        this.addEffect(CREffects.SOUL_INCINERATOR, "灵魂火");
        this.addEffect(PECEffects.SOUL_INCINERATOR, "灵魂火");

        this.add("epicfight.skill_slot.passive4", "被动4");
        this.add("epicfight.skill_slot.passive5", "被动5");
        this.add("epicfight.skill_slot.passive6", "被动6");

        this.add("item.domesticationinnovation.collar_tag.cr_info", "可进行特殊附魔，并将附魔应用于宠物身上。");
        this.add("block.domesticationinnovation.pet_bed_white.cr_info", "可使宠物在宠物床复活。");
        this.addCRItemInfo(net.blay09.mods.waystones.item.ModItems.warpStone, "点击物品栏中的传送卷轴按钮以进行传送。");
        this.addCRItemInfo(EFNItem.DEEPDARK_HEART.get(), "击败§2[监守者]§r或§2[可妮莉亚船长]§r获取");
        this.addCRItemInfo(ModItems.CORAL_CHUNK.get(), "于§d利维坦幻境§r击败§a[珊瑚巨像]§r获取");
        this.addCRItemInfo(com.github.dodo.dodosmobs.init.ModItems.CHIERA_CLAW.get(), "击败§e[骸骨奇美拉]§r获取");
        this.addCRItemInfo(ModItems.CHITIN_CLAW.get(), "于§3斯库拉幻境§r击败§3巨钳守卫§r获取");
        this.addCRItemInfo(Items.DRAGON_EGG, "于§d末地§r击败§d[末影龙]§r获取");
        this.addCRItemInfo(EpicSkillsItems.ABILIITY_STONE.get(), "右键使用以获取技能点");
        this.addCRItemInfo(com.kuzhi.findme.common.ModItems.NAME_PAPER.get(), "对驯服的坐骑使用以登记进坐骑管理器");

        this.add("itemGroup.tcr.items", "远梦之棺 —— 核心 物品");
        this.add("itemGroup.tcr.weapons", "远梦之棺 —— 核心 武器");
        this.add("key.categories." + CRCoreMod.MOD_ID, "远梦之棺 —— 核心");
        this.addKeyMapping(CRKeyMappings.RIPTIDE, "激流");

        this.addKeyMapping(CRKeyMappings.EXIT_SPECTATOR, "退出观察者模式");

        this.add("unlock_tip.cr_core.battleborn.water_avoid1", "使用§d[紫水晶块]§f向§6[呱呱]§f交易习得");
        this.add("unlock_tip.cr_core.get_vatansever", "获得§d「卫疆刃」§f后解锁");
        this.addSkill("water_avoid", "避水咒", "可在水下自由呼吸！");
        this.addSkill("fire_avoid", "避火咒", "免疫火焰伤害！");
        this.addSkill("perfect_dodge", "闪避特效", "完美闪避时将有帅气的动作！");
        this.addSkill("regen_mana", "魔力回复", "完美闪避或完美招架后将恢复总魔力的%d%%点魔力！");

        this.add(CRItems.BLOOD_LOTUS.get(), "血戮莲华");
        this.addItemUsageInfo(CRItems.BLOOD_LOTUS.get(), "高阶材料，可将部分基础武器进阶为高阶武器。");
        this.add(CRItems.NINE_HEAVEN_DARKSTEEL.get(), "九天玄铁");
        this.addItemUsageInfo(CRItems.NINE_HEAVEN_DARKSTEEL.get(), "高阶材料，可将部分基础武器进阶为高阶武器");
        this.add(CRItems.RETRACEMENT_STONE.get(), "回溯之石");
        this.addItemUsageInfo(CRItems.RETRACEMENT_STONE.get(), "使用后将重置[%s]内的所有实体！");
        this.add(CRItems.BOSS_RUSH_MANAGER.get(), "神谕");
        this.addItemUsageInfo(CRItems.BOSS_RUSH_MANAGER.get(), "仅可在轮回绝境中使用。使用后会按随机顺序依次召唤 8 个 Boss。若死亡则将重新开始挑战！该物品不会消耗。");
        this.add(CRItems.RESET_SKILL_STONE.get(), "重置技能石");
        this.addItemUsageInfo(CRItems.RESET_SKILL_STONE.get(), "使用后将重置技能树中的所有技能并返还点数，十分的珍贵！");
        this.add(CRItems.PROOF_OF_ADVENTURE_PLUS.get(), "真·冒险之证");
        this.addItemUsageInfo(CRItems.PROOF_OF_ADVENTURE_PLUS.get(), "至高无上的荣耀！");
        this.add(CRItems.PROOF_OF_BOSS_RUSH.get(), "连战徽章");
        this.addItemUsageInfo(CRItems.PROOF_OF_BOSS_RUSH.get(), "你是...无坚不摧的！");
        this.add(CRItems.DIVINE_FRAGMENT.get(), "神性碎片");
        this.addItemUsageInfo(CRItems.DIVINE_FRAGMENT.get(), "上面记载了神的意志");
        this.add(CRItems.ABYSS_FRAGMENT.get(), "渊海葬歌的回响");
        this.add(CRItems.DESERT_FRAGMENT.get(), "遗忘之沙的回响");
        this.add(CRItems.ENDER_FRAGMENT.get(), "终末之诗的残片");
        this.add(CRItems.MECH_FRAGMENT.get(), "永动齿轮的残骸");
        this.add(CRItems.NETHERITE_FRAGMENT.get(), "熔心淬火的余烬");
        this.add(CRItems.FLAME_FRAGMENT.get(), "初火残响");
        this.add(CRItems.STORM_FRAGMENT.get(), "雷渊怒吼的碎片");
        this.add(CRItems.SOUL_FRAGMENT.get(), "咒骨囚魂的遗尘");
        this.add(CRItems.WITHER_SOUL_STONE.get(), "凋灵魂石");
        this.addItemUsageInfo(CRItems.WITHER_SOUL_STONE.get(), "它现在似乎失去了魔力，只是一块独特的石头。想办法激活它吧！");
        this.add(CRItems.WITHER_SOUL_STONE_ACTIVATED.get(), "凋灵魂石");
        this.addItemUsageInfo(CRItems.WITHER_SOUL_STONE_ACTIVATED.get(), "可打开前往[%s]的大门。");
        this.add(CRItems.MAGIC_BOTTLE.get(), "魔力之瓶");
        this.addItemUsageInfo(CRItems.MAGIC_BOTTLE.get(), "使用后可恢复一定比例的魔力。当用尽后，需在主城中使用以补充魔力。");
        this.add(CRItems.DRAGON_FLUTE.get(), "龙之笛");
        this.addItemUsageInfo(CRItems.DRAGON_FLUTE.get(), "右键可收服龙，再次右键可释放龙。");
        this.add(CRItems.RESONANCE_STONE.get(), "共鸣石");
        this.add(CRItems.LAND_RESONANCE_STONE.get(), "大地共鸣石");
        this.add(CRItems.OCEAN_RESONANCE_STONE.get(), "海洋共鸣石");
        this.add(CRItems.CURSED_RESONANCE_STONE.get(), "诅咒共鸣石");
        this.add(CRItems.CORE_RESONANCE_STONE.get(), "炉心共鸣石");
        this.add(CRItems.NETHER_RESONANCE_STONE.get(), "地狱共鸣石");
        this.add(CRItems.SKY_RESONANCE_STONE.get(), "天域共鸣石");
        this.add(CRItems.END_RESONANCE_STONE.get(), "终界共鸣石");
        this.add(CRItems.CORE_FLINT.get(), "炉心火石");
        this.addItemUsageInfo(CRItems.CORE_FLINT.get(), "在黑曜石框架上使用，可打开地狱之门。");
        this.add(CRItems.PROOF_OF_ADVENTURE.get(), "冒险之证");
        this.addItemUsageInfo(CRItems.PROOF_OF_ADVENTURE.get(), "此证乃是用所有败于你剑下的强敌之名铸就。你的冒险已抵达终点，你的勇气已化为传奇。");
        this.add(CRItems.DUAL_BOKKEN.get(), "双持木棍");
        this.addItemUsageInfo(CRItems.DUAL_BOKKEN.get(), "我或许能力不足，但绝不缺乏奉献精神，难道你缺少奉献精神吗？");
        this.add(CRItems.VOID_CORE.get(), "虚空精华");
        this.addItemUsageInfo(CRItems.VOID_CORE.get(), "击败[末影守卫]掉落");
        this.add(CRItems.ABYSS_CORE.get(), "深渊精华");
        this.addItemUsageInfo(CRItems.ABYSS_CORE.get(), "击败[利维坦]掉落");
        this.add(CRItems.ARTIFACT_TICKET.get(), "饰品精华");
        this.addItemUsageInfo(CRItems.ARTIFACT_TICKET.get(), "可在§d[圣殿港口]§r的§3[摆渡人]§r处提炼饰品");
        this.add(CRItems.RARE_ARTIFACT_TICKET.get(), "稀有饰品精华");
        this.addItemUsageInfo(CRItems.RARE_ARTIFACT_TICKET.get(), "可在§d[圣殿港口]§r的§3[摆渡人]§r处提炼稀有饰品");
        this.add(CRItems.ANCIENT_ORACLE_FRAGMENT.get(), "神谕残卷");
        this.addItemUsageInfo(CRItems.ANCIENT_ORACLE_FRAGMENT.get(), "§c§kI'm Your...");

        this.add(CRItems.EMBERFANG.get(), "紫金短刃");
        this.add(CRItems.MAGMAHEART.get(), "紫金斧");
        this.add(CRItems.CINDERWYRM.get(), "紫金长刀");
        this.add(CRItems.PURGING_SWALLOW.get(), "紫金雁翎");
        this.add(CRItems.ASHEN_CRESCENT.get(), "紫金戟");
        this.add(CRItems.LUX_JADAE.get(), "玉曜");
        this.add(CRItems.GLACIS_JADAE.get(), "玉霜");
        this.add(CRItems.MONS_JADAE.get(), "玉岳");
        this.add(CRItems.IRIS_JADAE.get(), "玉虹");

        this.add(CRItems.MAGIC_DAGGER.get(), "夜无痕");
        this.add(CRItems.MAGIC_AXE.get(), "断山河");
        this.add(CRItems.MAGIC_TACHI.get(), "天外天");
        this.add(CRItems.MAGIC_KATANA.get(), "一念生");
        this.add(CRItems.MAGIC_HALBERD.get(), "破千军");
        this.add(CRItems.MAGIC_SWORD.get(), "君子诺");
        this.add(CRItems.MAGIC_LONGSWORD.get(), "孤星落");
        this.add(CRItems.MAGIC_GREATSWORD.get(), "镇九州");
        this.add(CRItems.MAGIC_SPEAR.get(), "贯长空");

        this.addInfo("can_only_equip_one", "仅能佩戴一个徽章！");
        this.addInfo("time_used", "用时：[%s]");
        this.addInfo("difficulty", "难度：[%s]");
        this.addInfo("boss_health_modified_by_players", "受到附近玩家数量影响，Boss属性已发生变化！");
        this.addInfo("use_command_to_modify_limit", "[警告]:已达人数上限，请联系管理员使用\"%s\"以修改游戏规则。");
        this.addInfo("use_command_to_modify_limit1", "[警告]:已达人数上限，请联系管理员");
        this.addInfo("use_command_to_modify_limit2", "使用\"%s\"以修改游戏规则。");
        this.addInfo("ocean_tower_breaking", "海洋塔正在响应深渊呼唤，请等待...");
        this.addInfo("team_progress_synced", "团队进度同步！");
        this.addInfo("pet_respawn", "检测到玩家死亡，[%s] 已在主城重生...");
        this.addInfo("boss_will_respawn", "Boss将在 %ds 后重生...");
        this.addInfo("magic_sword_desc", "释放冲刺或跳跃攻击时将无视冷却无视法力值，自动释放所携带的魔法，但法术等级减半。");
        this.addInfo("obey_rule", "你违反了天意");
        this.addInfo("difficulty_change_success", "成功改变游戏难度！当前难度为：%s");
        this.addInfo("difficulty_change_failed", "错误：改变游戏难度失败！无管理员权限或参数错误！");
        this.addInfo("shake_penalty_warning", "[警告]:连续抖刀将增加耐力消耗！");
        this.addInfo("wither_parry_tip", "完美弹反以反击[%s]！");
        this.addInfo("more_beautiful_models_and_trail", "定制3D武器刀光制材质拓展，可选");
        this.addInfo("temp_dragon_flute", "[临时龙之笛]：使用后将消耗！");
        this.addInfo("dragon_die_back", "您的龙已死亡，未检测到宠物床，已转化为龙之笛。");
        this.addInfo("only_work_on_dragon", "只能对龙类使用！");
        this.addInfo("creative_may_lost_progress", "警告！创造模式下击败boss将无法推进游戏进度！");
        this.addInfo("exit_spectator_in_pbf1", "按[%s]以退出观察者模式并回到主城");
        this.addInfo("cataclysm_humanoid_drop_desc", "于[%s]击败[%s]掉落");
        this.addInfo("can_not_use_scroll_directly","请将法术附魔在武器上以使用！！");
        this.addInfo("i18n_pack", "国际化翻译包，感谢所有译者！");
        this.addInfo("can_not_dodge", "Boss攻击将无视闪避！");
        this.addInfo("can_not_guard", "Boss攻击将无视防御！");
        this.addInfo("mimic_defense", "%s当前防御度：%s%%。让%s学习更多动画以降低防御！");
        this.addInfo("pec_weapon_lock", "武器技能已锁定！在[%s]击败[%s]以解锁！");
        this.addInfo("resonance_stone_usage", "可与使徒封印的位置共鸣。");
        this.addInfo("resonance_search_failed", "错误：无法共鸣！请重启游戏后再次尝试！请保留latest.log并向作者报告此错误！[%s]");
        this.addInfo("yamato_skill_lock", "[%s]已锁定，需对应附魔书以解锁！");
        this.addInfo("open_backpack_tutorial", "按下 [%s] 以打开随身空间");
        this.addInfo("boss_nearby_cannot_use_cinderous_soulcaller", "附近存在Boss，无法使用余烬唤魂铃！");
        this.addInfo("resonance_stone_working", "[%s]共鸣中...请耐心等待...");
        this.addInfo("containing_dragon", "物种：[%s]");
        this.addInfo("dragon_owner", "主人：[%s]");
        this.addInfo("map_pos_marked_press_to_open", "已标记地点，按 [%s] 查看地图");
        this.addInfo("press_to_open_skill_tree", "按下 %s 以打开技能树");
        this.addInfo("please_use_custom_flint_and_steel", "请使用[%s]开启地狱传送门");
        this.addInfo("require_item_to_wake", "需要[%s]以唤醒...");
        this.addInfo("weapon_no_interact", "武器禁止交互！请使用其他物品或按[%s]切换非战斗模式");
        this.addInfo("dim_max_players", "§6已达人数上限");
        this.addInfo("can_not_enter_before_finish", "§6当前没有进入幻镜的命运。");
        this.addInfo("can_not_do_this_too_early", "§6当前没有做此事的命运。");
        this.addInfo("after_heal_stop_attack", "§6停止攻击以取消傀儡仇恨");
        this.addInfo("no_place_to_ship", "空间不足，无法摆放船只！");
        this.addInfo("boss_killed_ready_return", "§6幻境英灵已击败！已解锁方块交互！");
        this.addInfo("click_to_return", "§a[点击返回主城]");
        this.addInfo("cs_warning", "§c§l警告！Compute Shader未启用！建议在史诗战斗设置中开启以获得更流畅的体验！");
        this.addInfo("dim_block_no_interact", "§cBoss未击败！暂时无法与幻境方块交互！");
        this.addInfo("dim_block_no_interact_no_drop", "§cBoss未击败！破坏幻境方块将无法造成任何掉落！");
        this.addInfo("altar_dim_info", "幻境信息：");
        this.addInfo("related_loot", "魔物： [%s] | 相关战利品：[%s]");
        this.add(CRBlocks.CURSED_ALTAR_BLOCK.get(), "诅咒祭坛");
        this.add(CRBlocks.ABYSS_ALTAR_BLOCK.get(), "深渊祭坛");
        this.add(CRBlocks.STORM_ALTAR_BLOCK.get(), "风暴祭坛");
        this.add(CRBlocks.FLAME_ALTAR_BLOCK.get(), "烈焰祭坛");
        this.add(CRBlocks.DESERT_ALTAR_BLOCK.get(), "沙漠祭坛");
        this.add(CRBlocks.MONST_ALTAR_BLOCK.get(), "恶兽祭坛");
        this.add(CRBlocks.VOID_ALTAR_BLOCK.get(), "虚空祭坛");
        this.add(CRBlocks.MECH_ALTAR_BLOCK.get(), "机械祭坛");

        this.addInfo("nothing_happen_after_bless", "§d无事发生...看来该[神之眼]已经祈福过了");
        this.addInfo("illegal_item_tip", "§c检测到非法物品！");
        this.addInfo("illegal_item_tip2", "§6当前没有使用此物品的命运。");

        this.addInfo("dim_demending", "§6幻境重铸中...请等待[%d§6]秒");
        this.addInfo("to_be_continue", "未完待续...");
        this.addInfo("to_be_continue2", "[P1nero]: §6感谢游玩！更多Boss持续制作中，未完待续！");


        this.addInfo("press_to_open_battle_mode", "§c请按[%s]开启战斗模式!§r");
        this.addInfo("iron_golem_name", "天空岛之守卫");



        this.addInfo("reset_when_no_player", "当幻境内没有玩家存在时，离开幻境过久，幻境将会重置！");
        this.addInfo("on_full_set", "套装效果");
        this.addInfo("unlock_new_skill_page", "解锁了新的技能书界面！");
        this.addInfo("unlock_new_skill", "解锁了[%s]! ");
        this.addInfo("unlock_new_skill_sub", "按§6[%s]§r查看解锁的新技能");
        this.addInfo("hit_barrier", "前面的区域，以后再来探索吧！");

        this.addInfo("death_info", "§6敌人过于强大时，可以尝试搭配不同技能组合！");
        this.addInfo("enter_dimension_tip", "右键祭坛核心以进入英灵幻境");
        this.addInfo("use_true_eye_tip", "请使用 [%s] 右键祭坛核心");

        this.addInfo("add_item_tip", "获得新物品：%s × %d！");
        this.addInfo("press_to_open_portal_screen2", "点击物品栏中的§6[卷轴]§r以回到曾经点亮过的石碑！");
        this.addInfo("lock_tutorial", "按下§6[%s§6]§r以锁定目标");
        this.addInfo("lock_tutorial_sub", "§c晃动鼠标以切换锁定目标！再次按下以解除锁定！");
        this.addInfo("riptide_tutorial", "在水中按下§6[%s§6]键§f以释放§b激流");
        this.addInfo("dodge_tutorial", "按下§6[%s§6]§f以释放闪避技能");
        this.addInfo("weapon_innate_tutorial", "按下§6[%s§6]键§f以释放武器技能");
        this.addInfo("weapon_innate_charge_tutorial", "§6[完美闪避]§c或§6[完美招架]§c可以对部分武器进行充能！");
        this.addInfo("perfect_dodge_tutorial", "§c抓住时机闪避以释放完美闪避！");
        this.addInfo("hurt_damage", "造成[ %s ]点伤害！");
        this.addInfo("parry_tutorial", "按下§6[%s§6]§f以进行格挡");
        this.addInfo("perfect_parry_tutorial", "§c抓住时机格挡以触发完美招架！");
        this.addInfo("you_pass", "§6你过关！！");


        this.addInfo("eye_pos_mark", "[%s]之所在：[%s]");

        this.addAdvancement(CRCoreMod.MOD_ID, "远梦之棺", "梦开始的地方");

        this.add(CREntities.CHRONOS_SOL.get(), "羲轮｜Chronos Sol");
        this.add(CREntities.FERRY_GIRL.get(), "摆渡人");
        this.add(CREntities.AINE.get(), "安");
        this.add(CREntities.ORNN.get(), "老奥恩");
        this.add(CREntities.TUTORIAL_GOLEM.get(), "训练傀儡");
        this.add(CREntities.TUTORIAL_HUMANOID.get(), "人形训练傀儡");
        this.add(CREntities.CR_MIMIC.get(), "我？");
        this.add(CREntities.BOSS_RUSH_MANAGER.get(), "Boss Rush 管理器");

        this.add(TCRBossEntities.LEVIATHAN_HUMANOID.get(), "沧溟|Thalassa-Mare");
        this.add(TCRBossEntities.HARBINGER_HUMANOID.get(), "归寂|Letum-Quietus");
        this.add(TCRBossEntities.ENDER_GUARDIAN_HUMANOID.get(), "湮无|Nihil-Vacuum");
        this.add(TCRBossEntities.IGNIS_HUMANOID.get(), "烬煌|Ignis-Ardens");
        this.add(TCRBossEntities.IGNIS_SHIELD.get(), "烬煌盾");
        this.add(TCRBossEntities.SCYLLA_HUMANOID.get(), "穹霄|Caelum-Altum");
        this.add(TCRBossEntities.ANCIENT_REMNANT_HUMANOID.get(), "坤岳|Terra-Montis");
        this.add(TCRBossEntities.MALEDICTUS_HUMANOID.get(), "魂兮|Anima-Essentia");
        this.add(TCRBossEntities.NETHERITE_HUMANOID.get(), "狱渊|Infernus-Abyssus");

        this.add(TCRBossEntities.GOLDEN_EXECUTOR.get(), "黄金处刑者");
        this.add(TCRBossEntities.VALKYRIE.get(), "女武神之王");
        this.add(TCRBossEntities.EVENING_GHOST.get(), "暮色幽灵");
        this.add(TCRBossEntities.GILDED_HUNTER.get(), "镀金狩猎者");

        //拿百兵图

        //阎魔刀交易
    }
}
