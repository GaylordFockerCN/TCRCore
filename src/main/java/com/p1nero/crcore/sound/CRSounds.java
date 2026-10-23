package com.p1nero.crcore.sound;

import com.p1nero.crcore.CRCoreMod;
import net.minecraft.sounds.SoundEvent;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class CRSounds {
    public static final DeferredRegister<SoundEvent> REGISTRY = DeferredRegister.create(ForgeRegistries.SOUND_EVENTS, CRCoreMod.MOD_ID);

    public static final RegistryObject<SoundEvent> CLAP = createEvent("sound.tcr.clap");


    private static RegistryObject<SoundEvent> createEvent(String sound) {
        return REGISTRY.register(sound, () -> SoundEvent.createVariableRangeEvent(CRCoreMod.prefix(sound)));
    }
}
