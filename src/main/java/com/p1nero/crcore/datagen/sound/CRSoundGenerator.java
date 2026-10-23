package com.p1nero.crcore.datagen.sound;

import com.p1nero.crcore.sound.CRSounds;
import net.minecraft.data.PackOutput;
import net.minecraftforge.common.data.ExistingFileHelper;

public class CRSoundGenerator extends CRSoundProvider {
    public CRSoundGenerator(PackOutput output, ExistingFileHelper helper) {
        super(output, helper);
    }

    @Override
    public void registerSounds() {
        generateNewSoundWithSubtitle(CRSounds.CLAP, "common/clap", 1);

    }
}
