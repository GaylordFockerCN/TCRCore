package com.p1nero.crcore.effect;

import com.p1nero.crcore.CRCoreMod;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class CREffects {
    public static final DeferredRegister<MobEffect> REGISTRY = DeferredRegister.create(ForgeRegistries.MOB_EFFECTS, CRCoreMod.MOD_ID);
    public static final RegistryObject<MobEffect> SOUL_INCINERATOR = REGISTRY.register("soul_incinerator", () -> new SimpleEffect(MobEffectCategory.BENEFICIAL, 0x6A5ACD));
}
