package com.p1nero.crcore.item.custom;

import java.util.List;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public class OracleItem extends SimpleDescriptionItem{
    public OracleItem(Properties properties) {
        super(properties, true);
    }

    @Override
    public void appendHoverText(@NotNull ItemStack itemStack, @Nullable Level level, @NotNull List<Component> list, @NotNull TooltipFlag flag) {
        super.appendHoverText(itemStack, level, list, flag);
//        if(level != null && level.isClientSide){
//            if(!Minecraft.getInstance().isSingleplayer()) {
//                list.add(Component.translatable(this.getDescriptionId() + ".usage2").withStyle(ChatFormatting.GRAY));
//            }
//        }
//        if(itemStack.hasTag() && itemStack.getOrCreateTag().contains(CRPlayer.PLAYER_NAME)) {
//            list.add(Component.literal("——" + itemStack.getOrCreateTag().getString(CRPlayer.PLAYER_NAME)).withStyle(ChatFormatting.AQUA));
//        }
    }
}
