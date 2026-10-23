package com.p1nero.crcore.entity.custom.fake_npc.fake_boss;

import com.p1nero.crcore.combat.CRAnimations;
import net.minecraft.world.entity.PathfinderMob;
import yesman.epicfight.api.animation.Animator;
import yesman.epicfight.api.animation.LivingMotions;
import yesman.epicfight.world.capabilities.entitypatch.Factions;
import yesman.epicfight.world.capabilities.entitypatch.HumanoidMobPatch;

public class FakeBossPatch <T extends PathfinderMob> extends HumanoidMobPatch<T> {
    public FakeBossPatch() {
        super(Factions.VILLAGER);
    }

    @Override
    public void updateMotion(boolean considerInaction) {
        super.commonMobUpdateMotion(considerInaction);
    }

    @Override
    protected void initAnimator(Animator animator) {
        super.initAnimator(animator);
        animator.addLivingAnimation(LivingMotions.IDLE, CRAnimations.CLAP);
        animator.addLivingAnimation(LivingMotions.WALK, CRAnimations.CLAP);
        animator.addLivingAnimation(LivingMotions.CHASE, CRAnimations.CLAP);
        animator.addLivingAnimation(LivingMotions.FALL, CRAnimations.CLAP);
        animator.addLivingAnimation(LivingMotions.MOUNT, CRAnimations.CLAP);
        animator.addLivingAnimation(LivingMotions.DEATH, CRAnimations.CLAP);
    }
}
