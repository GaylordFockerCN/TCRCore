//package com.p1nero.crcore.mixin;

//
//import com.p1nero.crcore.event.server.ServerEvents;
//import net.minecraft.server.MinecraftServer;
//import org.spongepowered.asm.mixin.Mixin;
//import org.spongepowered.asm.mixin.injection.At;
//import org.spongepowered.asm.mixin.injection.Inject;
//import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
//
//@Mixin(MinecraftServer.class)
//public class MinecraftServerMixin {
//
//    @Inject(method = "loadLevel", at = @At("HEAD"))
//    private void cr$loadLevel(CallbackInfo ci) {
//        ServerEvents.copyDuelDirectory((MinecraftServer) (Object) this);
//    }
//}
