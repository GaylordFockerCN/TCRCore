package com.p1nero.crcore.world.data;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.saveddata.SavedData;
import net.minecraft.world.level.storage.DimensionDataStorage;
import org.jetbrains.annotations.NotNull;

public class CRDimSaveData extends SavedData {
    private Level level;

    private boolean bossKilled;
    private boolean bossSummoned;
    private int resetCooldown;

    public boolean isResetting() {
        return resetCooldown > 0;
    }

    public void tickResetting() {
        if(resetCooldown > 0) {
            resetCooldown--;
        }
    }

    public int getResetCooldown() {
        return resetCooldown;
    }

    public void setResetCooldown(int resetCooldown) {
        this.resetCooldown = resetCooldown;
    }

    public boolean isBossSummoned() {
        return bossSummoned;
    }

    public void setBossSummoned(boolean bossSummoned) {
        this.bossSummoned = bossSummoned;
        setDirty();
    }

    public void setBossKilled(boolean bossKilled) {
        this.bossKilled = bossKilled;
    }

    public boolean isBossKilled() {
        return bossKilled;
    }

    public void setLevel(Level level) {
        this.level = level;
    }

    public static CRDimSaveData create() {
        return new CRDimSaveData();
    }

    @Override
    public @NotNull CompoundTag save(@NotNull CompoundTag pCompoundTag) {
        pCompoundTag.putBoolean("bossSummoned", bossSummoned);
        return pCompoundTag;
    }

    public void load(CompoundTag nbt) {
        bossSummoned = nbt.getBoolean("bossSummoned");
    }

    public static CRDimSaveData decode(CompoundTag tag){
        CRDimSaveData saveData = CRDimSaveData.create();
        saveData.load(tag);
        return saveData;
    }

    public static CRDimSaveData get(ServerLevel worldIn) {
        DimensionDataStorage dataStorage = worldIn.getDataStorage();
        CRDimSaveData levelSaveData = dataStorage.computeIfAbsent(CRDimSaveData::decode, CRDimSaveData::create, "cr_dim_data" + worldIn.dimension().location().getPath());
        levelSaveData.setLevel(worldIn);
        return levelSaveData;
    }
}
