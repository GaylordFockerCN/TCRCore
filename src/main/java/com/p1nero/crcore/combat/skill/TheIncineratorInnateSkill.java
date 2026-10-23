package com.p1nero.crcore.combat.skill;

import com.p1nero.crcore.CRCoreMod;
import com.p1nero.crcore.combat.CRAnimations;
import com.p1nero.p1nero_ec.capability.PECPlayer;
import com.p1nero.p1nero_ec.client.KeyMappings;
import com.p1nero.p1nero_ec.effect.PECEffects;
import java.util.List;
import net.minecraft.client.KeyMapping;
import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import yesman.epicfight.api.client.animation.property.TrailInfo;
import yesman.epicfight.skill.Skill;
import yesman.epicfight.skill.SkillBuilder;
import yesman.epicfight.skill.SkillContainer;
import yesman.epicfight.world.capabilities.entitypatch.EntityDecorations;
import yesman.epicfight.world.capabilities.entitypatch.player.ServerPlayerPatch;
import yesman.epicfight.world.capabilities.item.CapabilityItem;

public class TheIncineratorInnateSkill extends com.p1nero.p1nero_ec.skills.TheIncineratorInnateSkill {
    public TheIncineratorInnateSkill(SkillBuilder<? extends Skill> builder) {
        super(builder);
    }

    protected void tryExecuteSkill1(ServerPlayerPatch serverPlayerPatch, SkillContainer container) {
        if (PECPlayer.consumeSkillPoint(serverPlayerPatch.getOriginal(), 5)) {
            this.executeSkill1(serverPlayerPatch, container);
        } else {
            this.onSkillPointNotEnough(container, 5);
        }
    }

    @Override
    public void executeSkill1(ServerPlayerPatch serverPlayerPatch, SkillContainer container) {
        serverPlayerPatch.playAnimationSynchronized(CRAnimations.SOLAR_BRASERO_OBSCURIDAD, 0.15F);
    }

    @OnlyIn(Dist.CLIENT)
    @Override
    protected List<KeyMapping> getAvailableKeys() {
        return List.of(KeyMappings.SKILL_1, KeyMappings.SKILL_2, KeyMappings.SKILL_3);
    }

    @Override
    @OnlyIn(Dist.CLIENT)
    public void onInitiateClient(SkillContainer container) {
        container.getExecutor().getEntityDecorations().addTrailInfoModifier(ResourceLocation.fromNamespaceAndPath(CRCoreMod.MOD_ID,"modify_incinerator_trail"), new EntityDecorations.AnimationPropertyModifier<>() {
            @Override
            public TrailInfo getModifiedValue(TrailInfo original, CapabilityItem object) {
                if (container.getExecutor().getOriginal().hasEffect(PECEffects.SOUL_INCINERATOR.get())) {
                    TrailInfo.Builder builder = original.unpackAsBuilder();
                    builder.texture(ResourceLocation.fromNamespaceAndPath(CRCoreMod.MOD_ID, "textures/trail/yz2.png"));
                    return builder.create();
                }
                return original;
            }

            @Override
            public boolean shouldRemove() {
                return container.getExecutor().getSkill(TheIncineratorInnateSkill.this) == null;
            }
        });
    }
}
