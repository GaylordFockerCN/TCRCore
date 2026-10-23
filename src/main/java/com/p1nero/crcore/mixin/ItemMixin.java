package com.p1nero.crcore.mixin;

import com.p1nero.crcore.util.ItemUtils;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Item.class)
public abstract class ItemMixin {
    @Shadow
    public abstract String toString();

    @Inject(method = {"getName", "m_7626_"}, at = @At("RETURN"), cancellable = true, remap = false)
    private void cr$getDesc(ItemStack itemStack, CallbackInfoReturnable<Component> cir){
        if(ItemUtils.eyesItems.contains((Item) (Object) this)){
            cir.setReturnValue(cir.getReturnValue().copy().withStyle(ChatFormatting.GOLD));
        }
    }
}
