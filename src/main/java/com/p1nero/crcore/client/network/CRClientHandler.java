package com.p1nero.crcore.client.network;

import com.p1nero.crcore.capability.player.CRCapabilityProvider;
import com.p1nero.crcore.capability.player.PlayerDataManager;
import net.minecraft.client.CameraType;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.nbt.CompoundTag;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;

@OnlyIn(Dist.CLIENT)
public class CRClientHandler {
    public static void syncBoolData(String key, boolean isLocked, boolean value) {
        if(Minecraft.getInstance().player != null && Minecraft.getInstance().level != null) {
            LocalPlayer player = Minecraft.getInstance().player;
            if (isLocked) {
                PlayerDataManager.putData(player, key + "isLocked", true);
                return;
            }
            PlayerDataManager.putData(player, key, value);
            PlayerDataManager.putData(player, key + "isLocked", false);
        }
    }

    public static void syncDoubleData(String key, boolean isLocked, double value) {
        if (Minecraft.getInstance().player != null && Minecraft.getInstance().level != null) {
            LocalPlayer player = Minecraft.getInstance().player;
            if (isLocked) {
                PlayerDataManager.putData(player, key + "isLocked", true);
                return;
            }
            PlayerDataManager.putData(player, key, value);
            PlayerDataManager.putData(player, key + "isLocked", false);
        }
    }

    public static void syncStringData(String key, boolean isLocked, String value){
        if (Minecraft.getInstance().player != null && Minecraft.getInstance().level != null) {
            LocalPlayer player = Minecraft.getInstance().player;
            if (isLocked) {
                PlayerDataManager.putData(player, key + "isLocked", true);
                return;
            }
            PlayerDataManager.putData(player, key, value);
            PlayerDataManager.putData(player, key + "isLocked", false);
        }
    }

    public static void syncCRPlayer(CompoundTag compoundTag) {
        if(Minecraft.getInstance().player != null && Minecraft.getInstance().level != null) {
            CRCapabilityProvider.getCRPlayer(Minecraft.getInstance().player).loadNBTData(compoundTag);
        }
    }

    public static void setThirdPerson() {
        Minecraft.getInstance().options.setCameraType(CameraType.THIRD_PERSON_BACK);
    }

}
