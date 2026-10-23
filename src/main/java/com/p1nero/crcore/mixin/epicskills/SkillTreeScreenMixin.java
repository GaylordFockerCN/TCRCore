package com.p1nero.crcore.mixin.epicskills;

import com.p1nero.crcore.client.gui.widget.AbilityPointsMeter;
import com.p1nero.crcore.client.gui.widget.OpenSkillEditorButton;
import com.yesman.epicskills.client.gui.screen.BackgroundRenderableScreen;
import com.yesman.epicskills.client.gui.screen.SkillTreeScreen;
import java.util.Map;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import org.apache.commons.lang3.mutable.MutableInt;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import yesman.epicfight.world.capabilities.skill.CapabilitySkill;

@Mixin(SkillTreeScreen.class)
public abstract class SkillTreeScreenMixin extends Screen implements BackgroundRenderableScreen {
    @Shadow(remap = false)
    private boolean backgroundMode;

    @Shadow(remap = false)
    @Final
    private Map<Integer, SkillTreeScreen.TreeSelectButton> skillTreeButtons;

    @Shadow(remap = false)
    @Final
    private Button scaleUpButton;

    @Shadow(remap = false)
    @Final
    private Button scaleDownButton;

    @Shadow(remap = false)
    @Final
    private CapabilitySkill playerSkills;

    protected SkillTreeScreenMixin(Component p_96550_) {
        super(p_96550_);
    }

    @Inject(method = "init", at = @At("HEAD"), cancellable = true)
    private void cr$init(CallbackInfo ci) {
        MutableInt posY = new MutableInt(10);
        this.backgroundMode = false;
        this.skillTreeButtons.values().forEach((button) -> {
            button.setY(posY.intValue());
            this.addRenderableWidget(button);
            posY.add(36);
        });
        this.addRenderableWidget(this.scaleUpButton);
        this.addRenderableWidget(this.scaleDownButton);
        this.addRenderableWidget(new OpenSkillEditorButton(this.width - 30, 8, 20, 20, playerSkills));
        this.addRenderableOnly(new AbilityPointsMeter(this.width - 116, 10, (SkillTreeScreen) (Object) this));
        ci.cancel();
    }

}
