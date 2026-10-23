package com.p1nero.crcore.event.gameplay;

import com.brass_amber.ba_bt.entity.hostile.golem.EndGolem;
import com.brass_amber.ba_bt.init.BTEntityType;
import com.github.L_Ender.cataclysm.init.ModItems;
import com.hm.efn.gameasset.EFNSkills;
import com.p1nero.battle_field1.worldgen.PBF1Dimensions;
import com.p1nero.cataclysm_dimension.CataclysmDimensionMod;
import com.p1nero.cataclysm_dimension.worldgen.CataclysmDimensions;
import com.p1nero.crcore.CRCoreMod;
import com.p1nero.crcore.capability.player.CRCapabilityProvider;
import com.p1nero.crcore.capability.player.CRPlayer;
import com.p1nero.crcore.capability.player.PlayerDataManager;
import com.p1nero.crcore.compat.ftb.FTBTeamUtils;
import com.p1nero.crcore.datagen.CRAdvancementData;
import com.p1nero.crcore.entity.CREntities;
import com.p1nero.crcore.entity.custom.fake_npc.fake_boss.FakeBossNpc;
import com.p1nero.crcore.entity.custom.fake_npc.fake_end_golem.FakeEndGolem;
import com.p1nero.crcore.item.CRItems;
import com.p1nero.crcore.network.CRPacketHandler;
import com.p1nero.crcore.network.packet.clientbound.CSTipPacket;
import com.p1nero.crcore.network.packet.clientbound.PlayItemPickupParticlePacket;
import com.p1nero.crcore.network.packet.clientbound.PlayTitlePacket;
import com.p1nero.crcore.util.EntityUtils;
import com.p1nero.crcore.util.ItemUtils;
import com.p1nero.crcore.util.WorldUtils;
import com.p1nero.crcore.world.data.CRDimSaveData;
import com.p1nero.crcore.worldgen.CRDimensions;
import com.p1nero.dpr.gameassets.DPRSkills;
import com.p1nero.fast_tpa.network.PacketRelay;
import com.p1nero.p1nero_ec.capability.PECDataManager;
import com.p1nero.tudigong.item.TDGItems;
import com.wintercogs.beyonddimensions.api.dimensionnet.DimensionsNet;
import com.wintercogs.beyonddimensions.api.storage.key.impl.ItemStackKey;
import com.wintercogs.beyonddimensions.common.init.BDItems;
import com.wintercogs.beyonddimensions.common.menu.DimensionsNetMenu;
import com.yesman.epicskills.registry.entry.EpicSkillsItems;
import com.yesman.epicskills.registry.entry.EpicSkillsSkillTrees;
import com.yesman.epicskills.skilltree.SkillTree;
import com.yesman.epicskills.world.capability.SkillTreeProgression;
import com.yungnickyoung.minecraft.betterendisland.world.IDragonFight;
import dev.ftb.mods.ftbteams.api.Team;
import dev.ftb.mods.ftbteams.api.event.PlayerJoinedPartyTeamEvent;
import dev.ftb.mods.ftbteams.api.event.TeamCreatedEvent;
import java.util.*;
import net.blay09.mods.waystones.block.ModBlocks;
import net.minecraft.ChatFormatting;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.protocol.game.ClientboundSoundPacket;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.tags.FluidTags;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.minecraft.world.level.GameRules;
import net.minecraft.world.level.GameType;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BedPart;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.event.entity.EntityTravelToDimensionEvent;
import net.minecraftforge.event.entity.living.LivingDeathEvent;
import net.minecraftforge.event.entity.player.*;
import net.minecraftforge.eventbus.api.Event;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.p1nero.ss.SwordSoaringMod;
import net.p1nero.ss.gameassets.skills.SwordControllerSkills;
import org.merlin204.wraithon.util.PositionTeleporter;
import org.merlin204.wraithon.worldgen.WraithonDimensions;
import top.theillusivec4.curios.api.event.CurioEquipEvent;
import yesman.epicfight.api.utils.math.MathUtils;
import yesman.epicfight.network.EpicFightNetworkManager;
import yesman.epicfight.skill.Skill;
import yesman.epicfight.skill.SkillContainer;
import yesman.epicfight.skill.SkillSlot;
import yesman.epicfight.skill.SkillSlots;
import yesman.epicfight.world.capabilities.EpicFightCapabilities;
import yesman.epicfight.world.capabilities.entitypatch.player.ServerPlayerPatch;
import yesman.epicfight.world.gamerule.EpicFightGameRules;

@Mod.EventBusSubscriber(modid = CRCoreMod.MOD_ID)
public class PlayerEventListeners {
    public static void onPlayerTeamChanged(PlayerJoinedPartyTeamEvent playerJoinedPartyTeamEvent) {
        ServerPlayer serverPlayer = playerJoinedPartyTeamEvent.getPlayer();
        Team team = playerJoinedPartyTeamEvent.getTeam();
        if(team == null) {
            return;
        }
        FTBTeamUtils.syncDataFromTeam(serverPlayer, team);
        if(!team.getOwner().equals(serverPlayer.getUUID())) {
            serverPlayer.displayClientMessage(CRCoreMod.getInfo("join_party_warning").withStyle(ChatFormatting.GOLD), false);
        }
    }

    public static void onTeamCreated(TeamCreatedEvent teamCreatedEvent) {
        if(teamCreatedEvent.getTeam().isPartyTeam()) {
            teamCreatedEvent.getCreator().displayClientMessage(CRCoreMod.getInfo("join_party_warning").withStyle(ChatFormatting.GOLD), false);
        }
    }

    @SubscribeEvent
    public static void onPlayerAdvancementEarn(AdvancementEvent.AdvancementEarnEvent event) {
        if (event.getEntity() instanceof ServerPlayer player) {
            String path = event.getAdvancement().getId().getPath();
            String namespace = event.getAdvancement().getId().getNamespace();
            if (namespace.equals(CRCoreMod.MOD_ID)) {
                if (path.equals("vatansever")) {
                    player.getCapability(SkillTreeProgression.SKILL_TREE_PROGRESSION).ifPresent(skillTreeProgression -> {
                        ResourceKey<SkillTree> resourceKey = ResourceKey.create(SkillTree.SKILL_TREE_REGISTRY_KEY, ResourceLocation.fromNamespaceAndPath(SwordSoaringMod.MOD_ID, "sword_soaring_skills"));
                        skillTreeProgression.unlockTree(resourceKey, player);
                        skillTreeProgression.unlockNode(resourceKey, SwordControllerSkills.RAIN_SWORD, player);
                        skillTreeProgression.unlockNode(resourceKey, SwordControllerSkills.SCREEN_SWORD, player);
                        skillTreeProgression.unlockNode(resourceKey, SwordControllerSkills.KILL_AURA_1, player);
                        skillTreeProgression.unlockNode(resourceKey, SwordControllerSkills.KILL_AURA_2, player);
                    });

                    player.displayClientMessage(CRCoreMod.getInfo("unlock_new_skill", SwordControllerSkills.RAIN_SWORD.getDisplayName()), false);
                    player.displayClientMessage(CRCoreMod.getInfo("unlock_new_skill", SwordControllerSkills.SCREEN_SWORD.getDisplayName()), false);
                    player.displayClientMessage(CRCoreMod.getInfo("unlock_new_skill", SwordControllerSkills.KILL_AURA_1.getDisplayName()), false);
                    player.displayClientMessage(CRCoreMod.getInfo("unlock_new_skill", SwordControllerSkills.KILL_AURA_2.getDisplayName()), false);
                }
            }

            if (namespace.equals("minecraft") && path.equals("recipes/transportation/oak_boat")) {
                PacketRelay.sendToPlayer(CRPacketHandler.INSTANCE, new PlayTitlePacket(PlayTitlePacket.RIPTIDE_TUTORIAL), player);
            }

        }
    }

    @SubscribeEvent
    public static void onPlayerLoggedIn(PlayerEvent.PlayerLoggedInEvent event) {
        Player player = event.getEntity();
        if (player instanceof ServerPlayer serverPlayer) {
            //如果同步成功就不用发包了
            if(!FTBTeamUtils.syncDataFromTeam(serverPlayer)) {
                CRCapabilityProvider.syncPlayerDataToClient(serverPlayer);
            }
            CRPlayer.updateSardineCount(serverPlayer);
            initializePlayer(serverPlayer);
        }
    }

    private static void initializePlayer(ServerPlayer serverPlayer) {
        if (!PlayerDataManager.firstJoint.get(serverPlayer)) {
            serverPlayer.setRespawnPosition(CRDimensions.SANCTUM_LEVEL_KEY, new BlockPos(WorldUtils.START_POS), 90, true, false);
            ServerLevel targetLevel = serverPlayer.server.getLevel(CRDimensions.SANCTUM_LEVEL_KEY);
            serverPlayer = (ServerPlayer) serverPlayer.changeDimension(targetLevel, new PositionTeleporter(new BlockPos(WorldUtils.START_POS)));
            CRAdvancementData.finishAdvancement(CRCoreMod.MOD_ID, serverPlayer);
            serverPlayer.server.getGameRules().getRule(GameRules.RULE_KEEPINVENTORY).set(true, serverPlayer.server);
            serverPlayer.server.getGameRules().getRule(GameRules.RULE_MOBGRIEFING).set(false, serverPlayer.server);
            serverPlayer.server.getGameRules().getRule(GameRules.RULE_DISABLE_RAIDS).set(true, serverPlayer.server);
            serverPlayer.server.getGameRules().getRule(EpicFightGameRules.SKILL_REPLACE_COOLDOWN.getRuleKey()).set(200, serverPlayer.server);
            ServerPlayer finalServerPlayer = serverPlayer;
            ResourceKey<SkillTree> dpr = ResourceKey.create(SkillTree.SKILL_TREE_REGISTRY_KEY, ResourceLocation.fromNamespaceAndPath("dodge_parry_reward", "passive"));
            serverPlayer.getCapability(SkillTreeProgression.SKILL_TREE_PROGRESSION).ifPresent(skillTreeProgression -> {
                skillTreeProgression.unlockNode(EpicSkillsSkillTrees.BATTLEBORN, EFNSkills.EFN_DODGE_ROLL, finalServerPlayer);
                skillTreeProgression.unlockNode(EpicSkillsSkillTrees.BATTLEBORN, EFNSkills.EFN_DODGE_STEP, finalServerPlayer);
                skillTreeProgression.unlockNode(EpicSkillsSkillTrees.BATTLEBORN, EFNSkills.EFN_PARRY, finalServerPlayer);
                skillTreeProgression.unlockNode(dpr, DPRSkills.STAMINA1, finalServerPlayer);
            });
            addSkill(serverPlayer, EFNSkills.EFN_DODGE_ROLL, SkillSlots.DODGE);
            addSkill(serverPlayer, EFNSkills.EFN_PARRY, SkillSlots.GUARD);
            addSkill(serverPlayer, DPRSkills.STAMINA1, SkillSlots.PASSIVE1);

            DimensionsNet net = addBeyondDimensionNet(serverPlayer);

            ItemUtils.addItem(serverPlayer, Items.LANTERN, 1);
            ItemUtils.addItem(serverPlayer, Items.BREAD, 32);
            ItemUtils.addItem(serverPlayer, EpicSkillsItems.ABILIITY_STONE.get(), 1);
            ItemUtils.addItem(serverPlayer, CRItems.RESET_SKILL_STONE.get(), 1);
            ItemUtils.addItem(serverPlayer, TDGItems.TUDI_COMMAND_SPELL.get(), 1);

            net.getUnifiedStorage().insert(new ItemStackKey(BDItems.XP_EXCHANGE_ITEM.get().getDefaultInstance()), 1, false);

            PECDataManager.resetAll(serverPlayer, true);

            PlayerDataManager.firstJoint.put(serverPlayer, true);
        }

        if (CRCoreMod.hasCoolMod()) {
            serverPlayer.addEffect(new MobEffectInstance(MobEffects.DAMAGE_BOOST, 9999, 9999));
            serverPlayer.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 9999, 9999));
            serverPlayer.addEffect(new MobEffectInstance(MobEffects.LUCK, 9999, 9999));
        }

        PacketRelay.sendToPlayer(CRPacketHandler.INSTANCE, new CSTipPacket(), serverPlayer);
    }

    public static DimensionsNet addBeyondDimensionNet(ServerPlayer player) {
        DimensionsNet net = DimensionsNet.getNetFromPlayer(player);
        if (net != null) {
            return net;
        }
        DimensionsNet.createNewNetForPlayer(player, Long.MAX_VALUE, Integer.MAX_VALUE);
        player.serverLevel().playSound(null, player.getX(), player.getY(), player.getZ(), SoundEvents.BEACON_ACTIVATE, SoundSource.PLAYERS, 0.8F, 1.0F);
        return DimensionsNet.getNetFromPlayer(player);
    }

    public static void addSkill(ServerPlayer player, Skill skill, SkillSlot slot) {
        ServerPlayerPatch playerpatch = EpicFightCapabilities.getEntityPatch(player, ServerPlayerPatch.class);
        SkillContainer skillContainer = playerpatch.getSkillCapability().getSkillContainerFor(slot);

        if (skillContainer.setSkill(skill)) {
            if (skill.getCategory().learnable()) {
                playerpatch.getSkillCapability().addLearnedSkill(skill);
            }

            EpicFightNetworkManager.sendToPlayer(skillContainer.createSyncPacketToLocalPlayer(), player);
            EpicFightNetworkManager.sendToAllPlayerTrackingThisEntity(skillContainer.createSyncPacketToRemotePlayer(), player);
        }
    }

    @SubscribeEvent
    public static void onPlayerInteractBlock(PlayerInteractEvent.RightClickBlock event) {
        if (event.getEntity() instanceof ServerPlayer serverPlayer) {
            BlockState blockState = event.getLevel().getBlockState(event.getPos());
            //第一次交互给传送石和提示
            if (blockState.is(ModBlocks.waystone)) {
                if (!PlayerDataManager.wayStoneInteracted.get(serverPlayer)) {
                    ItemUtils.addItemEntity(serverPlayer, net.blay09.mods.waystones.item.ModItems.warpStone.getDefaultInstance());
                    serverPlayer.displayClientMessage(CRCoreMod.getInfo("press_to_open_portal_screen2"), false);
                    PlayerDataManager.wayStoneInteracted.put(serverPlayer, true);
                }
            }

            //和女神像交互的处理
            else if (blockState.is(com.github.L_Ender.cataclysm.init.ModBlocks.GODDESS_STATUE.get()) && ItemUtils.eyesItems.contains(serverPlayer.getMainHandItem().getItem())) {
                CRPlayer crPlayer = CRCapabilityProvider.getCRPlayer(serverPlayer);
                ServerLevel serverLevel = serverPlayer.serverLevel();
                BlockPos blessPos = event.getPos();
                serverLevel.playSound(null, blessPos, SoundEvents.BEACON_AMBIENT,
                        SoundSource.AMBIENT, 0.7F, 0.5F + serverLevel.random.nextFloat() * 0.3F);

                if (!crPlayer.inBlessing()) {
                    crPlayer.setTickAfterBless(100);
                    crPlayer.setBlessPos(event.getPos());
                    crPlayer.setBlessItem(serverPlayer.getMainHandItem().getItem());
                }
            }

            //击败boss前禁止交互
            else if (CataclysmDimensions.LEVELS.contains(serverPlayer.serverLevel().dimension())) {
                boolean isChest = event.getLevel().getBlockState(event.getPos()).is(Blocks.CHEST) || event.getLevel().getBlockState(event.getPos()).is(noobanidus.mods.lootr.init.ModBlocks.CHEST.get());
                if (isChest && !CRDimSaveData.get(serverPlayer.serverLevel()).isBossKilled()) {
                    serverPlayer.displayClientMessage(CRCoreMod.getInfo("dim_block_no_interact"), true);
                    event.setCanceled(true);
                }
            }
        }
    }

    public static final Set<Item> illegalItems = new HashSet<>();

    @SubscribeEvent
    public static void onCurioEquip(CurioEquipEvent event) {
        if (illegalItems.contains(event.getStack().getItem())) {
            ///connection可能null，估计优化模组干的= =
            if (event.getEntity() instanceof ServerPlayer player && player.connection != null  && !player.isCreative()) {
                player.displayClientMessage(CRCoreMod.getInfo("illegal_item_tip"), true);
                event.setResult(Event.Result.DENY);
                event.getStack().shrink(1);
            }
        }
    }

    @SubscribeEvent
    public static void onPlayerTick(TickEvent.PlayerTickEvent event) {
        if (event.phase == TickEvent.Phase.START) {
            if (event.player.isLocalPlayer() && WorldUtils.inMainLand(event.player)) {
                if (isNearBarrier(event.player)) {
                    event.player.displayClientMessage(CRCoreMod.getInfo("hit_barrier"), true);
                }
            }
            if (event.player instanceof ServerPlayer serverPlayer) {
                if (WorldUtils.inMainLand(serverPlayer) && serverPlayer.isCreative()) {
                    if (serverPlayer.isSprinting()) {
                        serverPlayer.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 10, 2, false, false, true));
                    }
                }

            }

        }
    }

    public static boolean isNearBarrier(Player player) {
        if (player.noPhysics) {
            return false;
        } else {
            float f = player.getDimensions(player.getPose()).width * 1.5F;
            AABB aabb = AABB.ofSize(player.getEyePosition(), f, 1.0E-6D, f);
            return BlockPos.betweenClosedStream(aabb).anyMatch((p_201942_) -> {
                BlockState blockstate = player.level().getBlockState(p_201942_);
                return blockstate.is(Blocks.BARRIER);
            });
        }
    }

    @SubscribeEvent
    public static void onPlayerRespawn(PlayerEvent.PlayerRespawnEvent event) {
        Player player = event.getEntity();
        if (player instanceof ServerPlayer serverPlayer) {
            CRCapabilityProvider.syncPlayerDataToClient(serverPlayer);
            player.setHealth(player.getMaxHealth());
            EpicFightCapabilities.getUnparameterizedEntityPatch(player, ServerPlayerPatch.class).ifPresent(serverPlayerPatch -> {
                serverPlayerPatch.setStamina(serverPlayerPatch.getMaxStamina());
            });
        }
    }

    @SubscribeEvent
    public static void onPlayerBreak(PlayerEvent.BreakSpeed event) {
        if (event.getEntity().isEyeInFluid(FluidTags.WATER) && !EnchantmentHelper.hasAquaAffinity(event.getEntity())) {
            event.setNewSpeed(event.getOriginalSpeed() * 5);
        }

        if (!event.getEntity().onGround()) {
            event.setNewSpeed(event.getOriginalSpeed() * 5);
        }
    }

    @SubscribeEvent
    public static void onPlayerTryToEnterDim(EntityTravelToDimensionEvent event) {
        //维度重置时候的保护
        if (event.getEntity().level() instanceof ServerLevel serverLevel && CataclysmDimensions.LEVELS.contains(event.getDimension())) {
            ServerLevel targetLevel = serverLevel.getServer().getLevel(event.getDimension());
            CRDimSaveData dimSaveData = CRDimSaveData.get(targetLevel);
            if (dimSaveData.isResetting() || CataclysmDimensionMod.RESOURCE_LOCATION_INTEGER_MAP.getOrDefault(targetLevel.dimension().location(), 0) > 0) {
                if (event.getEntity() instanceof ServerPlayer serverPlayer) {
                    serverPlayer.displayClientMessage(CRCoreMod.getInfo("dim_demending", dimSaveData.getResetCooldown() / 20), false);
                }
                event.setCanceled(true);
                return;
            }
            if (event.getEntity() instanceof ServerPlayer serverPlayer && serverPlayer.tickCount < 300) {
                event.setCanceled(true);
                serverPlayer.displayClientMessage(CRCoreMod.getInfo("dim_demending", (300 - serverPlayer.tickCount) / 20), false);
            }
        }

        if (event.getEntity() instanceof ServerPlayer serverPlayer) {
            //允许创造和旁观进
            if (!serverPlayer.isCreative() && !serverPlayer.isSpectator()) {
                if (event.getDimension() == PBF1Dimensions.SANCTUM_OF_THE_BATTLE_LEVEL_KEY) {
                    ServerLevel targetLevel = serverPlayer.server.getLevel(PBF1Dimensions.SANCTUM_OF_THE_BATTLE_LEVEL_KEY);
                    if (targetLevel != null) {
                        if (!EntityUtils.hasAllowedPlayerCount(targetLevel)) {
                            serverPlayer.displayClientMessage(CRCoreMod.getInfo("dim_max_players"), true);
                            serverPlayer.displayClientMessage(CRCoreMod.getInfo("use_command_to_modify_limit", "/gamerule maxInfiniteSamsaraPlayerCount <count>").withStyle(ChatFormatting.RED), false);
                            serverPlayer.setGameMode(GameType.SPECTATOR);
                        }
                    }
                } else if (CataclysmDimensions.LEVELS.contains(event.getDimension())) {
                    ServerLevel targetLevel = serverPlayer.server.getLevel(event.getDimension());
                    if (targetLevel != null) {
                        if (!EntityUtils.hasAllowedPlayerCount(targetLevel)) {
                            event.setCanceled(true);
                            serverPlayer.displayClientMessage(CRCoreMod.getInfo("dim_max_players"), false);
                            serverPlayer.displayClientMessage(CRCoreMod.getInfo("use_command_to_modify_limit", "/gamerule maxInfiniteSamsaraPlayerCount <count>").withStyle(ChatFormatting.RED), false);
                        }
                    }

                    if ((event.getDimension() == CataclysmDimensions.CATACLYSM_SANCTUM_FALLEN_LEVEL_KEY && !PlayerDataManager.stormEyeGotten.get(serverPlayer))
                            || (event.getDimension() == CataclysmDimensions.CATACLYSM_INFERNOS_MAW_LEVEL_KEY && !PlayerDataManager.flameEyeGotten.get(serverPlayer))
                            || (event.getDimension() == CataclysmDimensions.CATACLYSM_ETERNAL_FROSTHOLD_LEVEL_KEY && !PlayerDataManager.cursedEyeGotten.get(serverPlayer))
                            || (event.getDimension() == CataclysmDimensions.CATACLYSM_PHARAOHS_BANE_LEVEL_KEY && !PlayerDataManager.desertEyeGotten.get(serverPlayer))
                            || (event.getDimension() == CataclysmDimensions.CATACLYSM_ABYSSAL_DEPTHS_LEVEL_KEY && !PlayerDataManager.abyssEyeGotten.get(serverPlayer))
                            || (event.getDimension() == CataclysmDimensions.CATACLYSM_SOULS_ANVIL_LEVEL_KEY && !PlayerDataManager.monstEyeGotten.get(serverPlayer))
                            || (event.getDimension() == CataclysmDimensions.CATACLYSM_BASTION_LOST_LEVEL_KEY && !PlayerDataManager.voidEyeGotten.get(serverPlayer))
                            || (event.getDimension() == CataclysmDimensions.CATACLYSM_FORGE_OF_AEONS_LEVEL_KEY && !PlayerDataManager.mechEyeGotten.get(serverPlayer))) {
                        serverPlayer.displayClientMessage(CRCoreMod.getInfo("can_not_enter_before_finish"), false);
                        event.setCanceled(true);
                    }
                }
            }

        }
    }

    @SubscribeEvent
    public static void onPlayerEnteredDim(PlayerEvent.PlayerChangedDimensionEvent event) {
        if (event.getEntity() instanceof ServerPlayer serverPlayer) {
            CRCapabilityProvider.syncPlayerDataToClient(serverPlayer);
            if (event.getFrom() == WraithonDimensions.SANCTUM_OF_THE_WRAITHON_LEVEL_KEY) {
                ServerLevel wraithonLevel = serverPlayer.server.getLevel(WraithonDimensions.SANCTUM_OF_THE_WRAITHON_LEVEL_KEY);
                if (wraithonLevel != null && wraithonLevel.players().isEmpty()) {
                    EntityUtils.safelyClearAll(wraithonLevel);
                    CRDimSaveData.get(wraithonLevel).setBossSummoned(false);
                }
            }
            if (CataclysmDimensions.LEVELS.contains(event.getTo())) {
                serverPlayer.displayClientMessage(CRCoreMod.getInfo("reset_when_no_player").withStyle(ChatFormatting.RED, ChatFormatting.BOLD), false);
                if (serverPlayer.serverLevel().players().size() <= 1) {
                    CRDimSaveData.get(serverPlayer.getServer().getLevel(event.getTo())).setBossKilled(false);
                }
                //和安聊聊幻境

            }

            //维度没有人就重制末影龙，方便多人
            if (event.getFrom().equals(Level.END)) {
                ServerLevel end = serverPlayer.server.getLevel(Level.END);
                if (end != null && end.players().isEmpty()) {
                    IDragonFight dragonFight = (IDragonFight) end.getDragonFight();
                    if (dragonFight != null) {
                        dragonFight.betterendisland$reset(true);
                        //移除末地傀儡和末地假傀儡和石碑
                        List<EndGolem> list1 = List.copyOf(end.getEntities(BTEntityType.END_GOLEM.get(), LivingEntity::isAlive));
                        list1.forEach(Entity::discard);
                        List<FakeEndGolem> list2 = List.copyOf(end.getEntities(CREntities.FAKE_END_GOLEM.get(), LivingEntity::isAlive));
                        list2.forEach(Entity::discard);
                        List<Entity> list3 = List.copyOf(end.getEntities(BTEntityType.END_MONOLITH.get(), Entity::isAlive));
                        list3.forEach(Entity::discard);
                    }
                }
            }

            //摆床
            if (event.getTo().equals(CRDimensions.REAL_LEVEL_KEY)) {
                if (!serverPlayer.serverLevel().getBlockState(new BlockPos(WorldUtils.BED_POS)).is(Blocks.WHITE_BED)) {
                    serverPlayer.serverLevel().setBlockAndUpdate(new BlockPos(WorldUtils.BED_POS).east(), Blocks.WHITE_BED.defaultBlockState().setValue(BlockStateProperties.BED_PART, BedPart.HEAD).setValue(BlockStateProperties.HORIZONTAL_FACING, Direction.EAST));
                    serverPlayer.serverLevel().setBlockAndUpdate(new BlockPos(WorldUtils.BED_POS), Blocks.WHITE_BED.defaultBlockState().setValue(BlockStateProperties.BED_PART, BedPart.FOOT).setValue(BlockStateProperties.HORIZONTAL_FACING, Direction.EAST));
                }

                ServerLevel realLevel = serverPlayer.server.getLevel(CRDimensions.REAL_LEVEL_KEY);
                if (realLevel != null && !CRDimSaveData.get(realLevel).isBossSummoned()) {
                    double[] angles = {
                            0, Math.PI / 4, Math.PI / 2, 3 * Math.PI / 4,
                            Math.PI, 5 * Math.PI / 4, 3 * Math.PI / 2, 7 * Math.PI / 4
                    };

                    List<EntityType<FakeBossNpc>> entityTypes = Arrays.asList(
                            CREntities.FAKE_MALEDICTUS_HUMANOID.get(),
                            CREntities.FAKE_IGNIS_HUMANOID.get(),
                            CREntities.FAKE_NETHERITE_HUMANOID.get(),
                            CREntities.FAKE_SCYLLA_HUMANOID.get(),
                            CREntities.FAKE_ENDER_GUARDIAN_HUMANOID.get(),
                            CREntities.FAKE_HARBINGER_HUMANOID.get(),
                            CREntities.FAKE_LEVIATHAN_HUMANOID.get(),
                            CREntities.FAKE_ANCIENT_REMNANT_HUMANOID.get()
                    );

                    for (int i = 0; i < 8; i++) {
                        double angle = angles[i];
                        double distance = 5 + realLevel.random.nextInt(4);
                        double dx = distance * Math.cos(angle);
                        double dz = distance * Math.sin(angle);

                        FakeBossNpc fakeBossNpc = entityTypes.get(i).create(realLevel);
                        if (fakeBossNpc != null) {
                            fakeBossNpc.setPos(WorldUtils.BED_POS.getX() + dx, WorldUtils.BED_POS.getY(), WorldUtils.BED_POS.getZ() + dz);
                            Vec3 dir = new BlockPos(WorldUtils.BED_POS).getCenter().subtract(fakeBossNpc.position());
                            float yRot = (float) MathUtils.getYRotOfVector(dir);
                            fakeBossNpc.setYRot(yRot);
                            fakeBossNpc.setYBodyRot(yRot);
                            fakeBossNpc.getLookControl().setLookAt(WorldUtils.BED_POS.getX(), WorldUtils.BED_POS.getY() + 2, WorldUtils.BED_POS.getZ());
                            realLevel.addFreshEntity(fakeBossNpc);
                        }
                    }
                    CRDimSaveData.get(realLevel).setBossSummoned(true);
                }
            }

            //离开后后日谈
            //无人看懂的艺术，删了吧ToT
//            if (event.getFrom().equals(CRDimensions.REAL_LEVEL_KEY)) {
//                }
//            }
            if(event.getFrom().equals(PBF1Dimensions.SANCTUM_OF_THE_BATTLE_LEVEL_KEY)) {
                if(serverPlayer.isSpectator()) {
                    serverPlayer.setGameMode(GameType.SPECTATOR);
                }
            }
//            updateHealth(serverPlayer, event.getFrom());
//            updateHealth(serverPlayer, event.getTo());
        }
    }

    /**
     * 动态改变多人血量，不用了，改用单独模组直接全局改之
     */
    public static void updateHealth(ServerPlayer serverPlayer, ResourceKey<Level> levelResourceKey) {
        if (CataclysmDimensions.LEVELS.contains(levelResourceKey)) {
            ServerLevel targetLevel = serverPlayer.server.getLevel(levelResourceKey);
            if (targetLevel != null) {
                int playerCnt = targetLevel.players().size();
                double healthMultiplier = 1.0;
                if (playerCnt == 2) {
                    healthMultiplier = 1.6;
                } else if (playerCnt == 3) {
                    healthMultiplier = 2.0;
                } else if (playerCnt >= 4) {
                    healthMultiplier = 2.4;
                }

                final double finalMultiplier = healthMultiplier;
                final UUID HEALTH_MODIFIER_UUID = UUID.fromString("11451419-1981-0234-1234-123456789abc");

                targetLevel.getAllEntities().forEach(entity -> {
                    if (entity instanceof LivingEntity living && living.isAlive() && !(living instanceof Player)) {
                        float preHealth = living.getHealth();
                        float preMaxHealth = living.getMaxHealth();
                        AttributeInstance maxHealthAttr = living.getAttribute(Attributes.MAX_HEALTH);
                        if (maxHealthAttr != null) {
                            maxHealthAttr.removeModifier(HEALTH_MODIFIER_UUID);
                            if (playerCnt > 1) {
                                AttributeModifier healthModifier = new AttributeModifier(
                                        HEALTH_MODIFIER_UUID,
                                        "team_health_boost",
                                        finalMultiplier - 1,
                                        AttributeModifier.Operation.MULTIPLY_TOTAL
                                );
                                maxHealthAttr.addPermanentModifier(healthModifier);
                                living.setHealth(preHealth * living.getMaxHealth() / preMaxHealth);
                            }
                        }
                    }
                });
            }
        }
    }

    /**
     * 开箱的时候删非法物品，省得出现拿到了用不了= =
     */
    @SubscribeEvent
    public static void onPlayerOpenContainer(PlayerContainerEvent.Open event) {
        if(event.getContainer() instanceof DimensionsNetMenu) {
            return;
        }
        for (int i = 0; i < event.getContainer().slots.size(); i++) {
            ItemStack itemStack = event.getContainer().getItems().get(i);

            if (illegalItems.contains(itemStack.getItem())) {
                itemStack.setCount(0);
            }
        }
    }

    /**
     * 捡起物品后才视为成功获取，才爆特效，而非用击杀判定
     * {@link LivingEntityEventListeners#onLivingDeath(LivingDeathEvent)}
     */
    @SubscribeEvent
    public static void onItemPickedUp(PlayerEvent.ItemPickupEvent event) {
        ItemStack itemStack = event.getStack();
        if (event.getEntity() instanceof ServerPlayer player) {
            if(itemStack.is(CRItems.PROOF_OF_BOSS_RUSH.get())) {
                giveOracleEffect(player, CRItems.PROOF_OF_BOSS_RUSH.get());
            }
            handleEyePickup(player, itemStack, ModItems.DESERT_EYE.get(), PlayerDataManager.desertEyeGotten);
            handleEyePickup(player, itemStack, ModItems.ABYSS_EYE.get(), PlayerDataManager.abyssEyeGotten);
            handleEyePickup(player, itemStack, ModItems.CURSED_EYE.get(), PlayerDataManager.cursedEyeGotten);
            handleEyePickup(player, itemStack, ModItems.FLAME_EYE.get(), PlayerDataManager.flameEyeGotten);
            handleEyePickup(player, itemStack, ModItems.MONSTROUS_EYE.get(), PlayerDataManager.monstEyeGotten);
            handleEyePickup(player, itemStack, ModItems.MECH_EYE.get(), PlayerDataManager.mechEyeGotten);
            handleEyePickup(player, itemStack, ModItems.STORM_EYE.get(), PlayerDataManager.stormEyeGotten);
            handleEyePickup(player, itemStack, ModItems.VOID_EYE.get(), PlayerDataManager.voidEyeGotten);
        }
    }

    private static void handleEyePickup(ServerPlayer player, ItemStack stack, Item eye, PlayerDataManager.BoolData obtained) {
        if (stack.is(eye) && !obtained.get(player)) {
            obtained.put(player, true);
            giveOracleEffect(player, eye);
        }
    }

    public static void giveOracleEffect(ServerPlayer player, Item toDisplay) {
        PacketRelay.sendToPlayer(CRPacketHandler.INSTANCE, new PlayItemPickupParticlePacket(toDisplay.getDefaultInstance()), player);
        player.connection.send(new ClientboundSoundPacket(BuiltInRegistries.SOUND_EVENT.wrapAsHolder(SoundEvents.TOTEM_USE), SoundSource.PLAYERS, player.getX(), player.getY(), player.getZ(), 1.0F, 1.0F, player.getRandom().nextInt()));
        player.connection.send(new ClientboundSoundPacket(BuiltInRegistries.SOUND_EVENT.wrapAsHolder(SoundEvents.UI_TOAST_CHALLENGE_COMPLETE), SoundSource.PLAYERS, player.getX(), player.getY(), player.getZ(), 1.0F, 1.0F, player.getRandom().nextInt()));
    }

}
