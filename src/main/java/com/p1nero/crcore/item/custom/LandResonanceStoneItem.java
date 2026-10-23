package com.p1nero.crcore.item.custom;

import com.p1nero.crcore.CRCoreMod;
import com.p1nero.crcore.capability.player.CRCapabilityProvider;
import com.p1nero.crcore.capability.player.CRPlayer;
import com.p1nero.crcore.compat.journeymap.JourneyMapCompat;
import com.p1nero.crcore.compat.xaero.XaeroWaypointUtils;
import com.p1nero.crcore.util.WorldUtils;
import com.yesman.epicskills.registry.entry.EpicSkillsSounds;
import java.util.function.BiConsumer;
import net.minecraft.ChatFormatting;
import net.minecraft.Util;
import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.network.protocol.game.ClientboundSoundPacket;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.NotNull;
import xaero.hud.minimap.waypoint.WaypointColor;

public class LandResonanceStoneItem extends ResonanceStoneItem{
    public LandResonanceStoneItem(Properties properties, ResourceLocation targetStructure, int y, ResourceKey<Level> dimension, BiConsumer<BlockPos, ServerPlayer> callback) {
        super(properties, targetStructure, y, dimension, callback);
    }

    /**
     * 额外搜索奇美拉地牢，用super怕丢了一个。。
     */
    @Override
    public @NotNull InteractionResultHolder<ItemStack> use(@NotNull Level level, Player player, @NotNull InteractionHand hand) {
        ItemStack itemStack = player.getItemInHand(hand);
        if(player instanceof ServerPlayer serverPlayer && !itemStack.getOrCreateTag().getBoolean("searching")) {
            if(level.dimension().equals(Level.OVERWORLD)) {
                itemStack.getOrCreateTag().putBoolean("searching", true);
                serverPlayer.displayClientMessage(CRCoreMod.getInfo("resonance_stone_working", this.getDescription()), true);
                serverPlayer.connection.send(new ClientboundSoundPacket(BuiltInRegistries.SOUND_EVENT.wrapAsHolder(EpicSkillsSounds.GAIN_ABILITY_POINTS.get()), SoundSource.PLAYERS, player.getX(), player.getY(), player.getZ(), 1.0F, 1.0F, player.getRandom().nextInt()));

                BlockPos pos = null;
                try {
                    pos = WorldUtils.getNearbyStructurePos(serverPlayer, targetStructure.toString(), y);
                } catch (Exception e) {
                    CRCoreMod.LOGGER.error("CRCore : Error finding structure [{}]: ", targetStructure, e);
                    player.displayClientMessage(CRCoreMod.getInfo("resonance_search_failed", targetStructure).withStyle(ChatFormatting.RED), false);
                    itemStack.getOrCreateTag().putBoolean("searching", false);
                }

                BlockPos pos1 = null;
                try {
                    //以大地高塔为中心搜奇美拉的位置
                    pos1 = WorldUtils.getNearbyStructurePos(serverPlayer.serverLevel(), pos, WorldUtils.BONE_CHIMERA_STRUCTURE, 999);
                } catch (Exception e) {
                    CRCoreMod.LOGGER.error("CRCore : Error finding structure [" + WorldUtils.BONE_CHIMERA_STRUCTURE + "]: ", e);
                    player.displayClientMessage(CRCoreMod.getInfo("resonance_search_failed", WorldUtils.BONE_CHIMERA_STRUCTURE).withStyle(ChatFormatting.RED), false);
                    itemStack.getOrCreateTag().putBoolean("searching", false);
                }
                CRPlayer crPlayer = CRCapabilityProvider.getCRPlayer(player);
                if(pos != null) {
                    if(y == 999) {
                        pos = WorldUtils.getSurfaceBlockPos(serverPlayer.serverLevel(), pos);
                    }
                    crPlayer.playDirectionParticle(player.getEyePosition(), new Vec3(pos.getX(), player.getEyeY(), pos.getZ()));
                    serverPlayer.connection.send(new ClientboundSoundPacket(BuiltInRegistries.SOUND_EVENT.wrapAsHolder(EpicSkillsSounds.GAIN_ABILITY_POINTS.get()), SoundSource.PLAYERS, player.getX(), player.getY(), player.getZ(), 1.0F, 1.0F, player.getRandom().nextInt()));
                } else {
                    player.displayClientMessage(CRCoreMod.getInfo("resonance_search_failed", targetStructure).withStyle(ChatFormatting.RED), false);
                    itemStack.getOrCreateTag().putBoolean("searching", false);
                }
                if(pos1 != null) {
                    if(y == 999) {
                        pos1 = WorldUtils.getSurfaceBlockPos(serverPlayer.serverLevel(), pos1);
                    }
                    crPlayer.playDirectionParticle(player.getEyePosition(), new Vec3(pos1.getX(), player.getEyeY(), pos1.getZ()));
                    if(CRCoreMod.isXaeroMapLoaded()) {
                        XaeroWaypointUtils.sendWaypoint(serverPlayer, "bone_chimera_mark", Component.translatable(Util.makeDescriptionId("structure", ResourceLocation.parse(WorldUtils.BONE_CHIMERA_STRUCTURE))), pos1, WaypointColor.YELLOW);
                    }
                    if(CRCoreMod.isJourneyMapLoaded()) {
                        JourneyMapCompat.sendWaypoint(serverPlayer, "bone_chimera_mark", Component.translatable(Util.makeDescriptionId("structure", ResourceLocation.parse(WorldUtils.BONE_CHIMERA_STRUCTURE))), pos1, ChatFormatting.YELLOW);
                    }
                } else {
                    player.displayClientMessage(CRCoreMod.getInfo("resonance_search_failed", WorldUtils.BONE_CHIMERA_STRUCTURE).withStyle(ChatFormatting.RED), false);
                    itemStack.getOrCreateTag().putBoolean("searching", false);
                }
                //保险，俩都找到再消耗
                if(pos != null && pos1 != null) {
                    itemStack.shrink(1);
                    if(!CRCoreMod.isXaeroMapLoaded() && !CRCoreMod.isJourneyMapLoaded()) {
                        ResonanceStoneItem.handleNoXaeroMap(Component.literal(targetStructure.toString()), pos, serverPlayer);
                        ResonanceStoneItem.handleNoXaeroMap(Component.literal(WorldUtils.BONE_CHIMERA_STRUCTURE), pos1, serverPlayer);
                    }
                    callback.accept(pos, serverPlayer);

                } else {
                    itemStack.getOrCreateTag().putBoolean("searching", false);
                }
            } else {
                player.displayClientMessage(CRCoreMod.getInfo("can_not_do_this_too_early"), false);
            }
        }
        return InteractionResultHolder.sidedSuccess(itemStack, level.isClientSide);
    }
}
