package com.p1nero.crcore.item.custom;

import com.github.L_Ender.cataclysm.items.CuriosItem.CuriosItem;
import com.p1nero.crcore.CRCoreMod;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.function.Predicate;
import net.minecraft.ChatFormatting;
import net.minecraft.client.Minecraft;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.level.Level;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import top.theillusivec4.curios.api.CuriosApi;
import top.theillusivec4.curios.api.SlotContext;
import top.theillusivec4.curios.api.type.capability.ICurioItem;

public class ProofOfAdventureItem extends CuriosItem implements ICurioItem {
    private Predicate<Player> predicate;

    public ProofOfAdventureItem(Properties properties) {
        super(properties);
    }

    @Override
    public boolean canEquip(SlotContext slotContext, ItemStack stack) {
        if(slotContext.entity() instanceof ServerPlayer player && !player.isCreative()) {
            if(player.connection == null) {
                return true;//不知为何，此时connection为null
            }
            if(predicate != null && !predicate.test(player)) {
                player.displayClientMessage(CRCoreMod.getInfo("can_not_do_this_too_early"), true);
                return false;
            }

            AtomicBoolean hasEquipped = new AtomicBoolean(false);
            CuriosApi.getCuriosInventory(player).ifPresent(iCuriosItemHandler -> {
                hasEquipped.set(iCuriosItemHandler.isEquipped(this));
            });
            //徽章只能戴一个
            if(hasEquipped.get()) {
                player.displayClientMessage(CRCoreMod.getInfo("can_only_equip_one"), true);
                return false;
            }

        }
        return true;
    }

    public ProofOfAdventureItem withPredicate(Predicate<Player> predicate) {
        this.predicate = predicate;
        return this;
    }

    @Override
    @OnlyIn(Dist.CLIENT)
    public void appendHoverText(@NotNull ItemStack itemStack, @Nullable Level level, @NotNull List<Component> list, @NotNull TooltipFlag flag) {
        list.add(Component.translatable(this.getDescriptionId() + ".usage").withStyle(ChatFormatting.GRAY));
        if(!predicate.test(Minecraft.getInstance().player)) {
            list.add(CRCoreMod.getInfo("illegal_item_tip2").withStyle(ChatFormatting.GOLD));
        }
    }

    @Override
    public boolean isFoil(@NotNull ItemStack pStack) {
        return true;
    }
}
