package com.p1nero.crcore.capability.entity;

import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.NbtUtils;

public class CREntityPatch {
    private BlockPos spawnPos = BlockPos.ZERO;

    public void setSpawnPos(BlockPos spawnPos) {
        this.spawnPos = spawnPos;
    }

    public BlockPos getSpawnPos() {
        return spawnPos;
    }

    public boolean hasSpawnPos() {
        return !this.spawnPos.equals(BlockPos.ZERO);
    }

    public boolean isEmpty() {
        return this.equals(CREntityCapabilityProvider.EMPTY);
    }

    public void saveNBTData(CompoundTag tag) {
        tag.put("SpawnPos", NbtUtils.writeBlockPos(this.spawnPos));
    }

    public void loadNBTData(CompoundTag tag) {
        spawnPos = NbtUtils.readBlockPos(tag.getCompound("SpawnPos"));
    }
}
