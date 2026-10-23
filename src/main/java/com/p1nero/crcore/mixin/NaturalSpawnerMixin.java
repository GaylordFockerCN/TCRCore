package com.p1nero.crcore.mixin;

import com.p1nero.battle_field1.worldgen.PBF1Dimensions;
import com.p1nero.crcore.worldgen.CRDimensions;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.NaturalSpawner;
import net.minecraft.world.level.chunk.LevelChunk;
import org.merlin204.arachne.worldgen.ArachneDimensions;
import org.merlin204.leonidas.worldgen.LeonidasDimensions;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(NaturalSpawner.class)
public class NaturalSpawnerMixin {
    @Inject(method = "spawnForChunk", at = @At("HEAD"), cancellable = true)
    private static void cr$spawnForChunk(ServerLevel pLevel, LevelChunk pChunk, NaturalSpawner.SpawnState pSpawnState, boolean pSpawnFriendlies, boolean pSpawnMonsters, boolean pForcedDespawn, CallbackInfo ci) {
        if(pLevel.dimension() == CRDimensions.SANCTUM_LEVEL_KEY
                || pLevel.dimension() == CRDimensions.REAL_LEVEL_KEY
                || pLevel.dimension() == LeonidasDimensions.ROCKWIND_RUINS_LEVEL_KEY
                || pLevel.dimension() == ArachneDimensions.ARACHNE_NEST_LEVEL_KEY
                || pLevel.dimension() == PBF1Dimensions.SANCTUM_OF_THE_BATTLE_LEVEL_KEY) {
            ci.cancel();
        }
    }

}
