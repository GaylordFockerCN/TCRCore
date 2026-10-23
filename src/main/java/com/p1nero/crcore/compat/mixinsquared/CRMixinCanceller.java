package com.p1nero.crcore.compat.mixinsquared;

import com.bawnorton.mixinsquared.api.MixinCanceller;
import java.util.List;

public class CRMixinCanceller implements MixinCanceller {
    @Override
    public boolean shouldCancel(List<String> list, String s) {
        return s.equals("com.obscuria.obscureapi.mixin.client.MixinBossHealthOverlay")
                || s.contains("com.legacy.lost_aether.mixin.MusicManagerMixins")
                || s.contains("com.aetherteam.aether.mixin.mixins.client.TitleScreenMixin")
                || s.contains("net.shelmarow.betterlockon.compat.mixins.BasicMultipleAttackAnimationMixin");
    }
}
