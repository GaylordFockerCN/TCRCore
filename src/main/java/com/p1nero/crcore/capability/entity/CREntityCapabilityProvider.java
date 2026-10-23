package com.p1nero.crcore.capability.entity;

import com.brass_amber.ba_bt.entity.hostile.golem.EndGolem;
import com.github.dodo.dodosmobs.entity.InternalAnimationMonster.IABossMonsters.Bone_Chimera_Entity;
import com.p1nero.crcore.CRCoreMod;
import net.minecraft.core.Direction;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.Entity;
import net.minecraftforge.common.capabilities.*;
import net.minecraftforge.common.util.INBTSerializable;
import net.minecraftforge.common.util.LazyOptional;
import net.minecraftforge.event.AttachCapabilitiesEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Mod.EventBusSubscriber(modid = CRCoreMod.MOD_ID)
public class CREntityCapabilityProvider implements ICapabilityProvider, INBTSerializable<CompoundTag> {
    public static final CREntityPatch EMPTY = new CREntityPatch();

    public static Capability<CREntityPatch> CR_ENTITY = CapabilityManager.get(new CapabilityToken<>() {});

    private CREntityPatch CREntityPatch = null;

    private final LazyOptional<CREntityPatch> optional = LazyOptional.of(this::createTCREntityPatch);

    private CREntityPatch createTCREntityPatch() {
        if(this.CREntityPatch == null){
            this.CREntityPatch = new CREntityPatch();
        }

        return this.CREntityPatch;
    }

    @Override
    public @NotNull <T> LazyOptional<T> getCapability(@NotNull Capability<T> capability, @Nullable Direction direction) {
        if(capability == CR_ENTITY){
            return optional.cast();
        }

        return LazyOptional.empty();
    }

    @Override
    public CompoundTag serializeNBT() {
        CompoundTag tag = new CompoundTag();
        createTCREntityPatch().saveNBTData(tag);
        return tag;
    }

    @Override
    public void deserializeNBT(CompoundTag tag) {
        createTCREntityPatch().loadNBTData(tag);
    }

    @SubscribeEvent
    public static void attachEntityCapabilities(AttachCapabilitiesEvent<Entity> event) {
        if (event.getObject() instanceof Bone_Chimera_Entity || event.getObject() instanceof EndGolem) {
            if(!event.getObject().getCapability(CREntityCapabilityProvider.CR_ENTITY).isPresent()){
                event.addCapability(ResourceLocation.fromNamespaceAndPath(CRCoreMod.MOD_ID, "cr_entity"), new CREntityCapabilityProvider());
            }
        }
    }

    @SubscribeEvent
    public static void onRegisterCapabilities(RegisterCapabilitiesEvent event) {
        event.register(CREntityPatch.class);
    }

    public static CREntityPatch getCREntityPatch(Entity entity) {
        if(entity == null) {
            return EMPTY;
        }
        return entity.getCapability(CREntityCapabilityProvider.CR_ENTITY).orElse(EMPTY);
    }

}
