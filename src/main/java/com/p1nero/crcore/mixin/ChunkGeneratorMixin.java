package com.p1nero.crcore.mixin;

import net.minecraft.world.level.chunk.ChunkGenerator;
import org.spongepowered.asm.mixin.Mixin;

/**
 * 让结构和主线结构保持距离
 */
@Mixin(ChunkGenerator.class)
public class ChunkGeneratorMixin {
//
//    @Unique
//    private List<StructureSet.StructureSelectionEntry> cr$cacheOverworld = null, cr$cacheNether = null, cr$cacheAether = null;
//
//    @WrapMethod(method = "tryGenerateStructure")
//    private boolean cr$tryGenerateStructure(StructureSet.StructureSelectionEntry pStructureSelectionEntry, StructureManager pStructureManager, RegistryAccess pRegistryAccess, RandomState pRandom, StructureTemplateManager pStructureTemplateManager, long pSeed, ChunkAccess pChunk, ChunkPos pChunkPos, SectionPos pSectionPos, Operation<Boolean> original) {
//        ServerLevel serverLevel = ((ServerLevel) ((StructureManagerAccessor) pStructureManager).getLevel());
//        boolean canGenerate = true;
//
//        if (serverLevel != null) {
//            Registry<StructureSet> structureSetRegistry = pRegistryAccess.registryOrThrow(Registries.STRUCTURE_SET);
//
//            if (serverLevel.dimension() == ServerLevel.OVERWORLD) {
//                if (cr$cacheOverworld == null) {
//                    cr$cacheOverworld = new ArrayList<>();
//                    for (ResourceKey<StructureSet> key : MainStructureSets.NEED_SEPARATE_OVERWORLD) {
//                        Holder<StructureSet> holder = structureSetRegistry.getHolderOrThrow(key);
//                        cr$cacheOverworld.addAll(holder.get().structures());
//                    }
//                }
//
//                if (cr$cacheOverworld.contains(pStructureSelectionEntry)) {
//                    ChunkGeneratorStructureState state = serverLevel.getChunkSource().getGeneratorState();
//                    for (ResourceKey<StructureSet> key : MainStructureSets.NEED_SEPARATE_OVERWORLD) {
//                        Holder<StructureSet> holder = structureSetRegistry.getHolderOrThrow(key);
//                        if (state.hasStructureChunkInRange(holder, pChunkPos.x, pChunkPos.z, 6)) {
//                            canGenerate = false;
//                            break;
//                        }
//                    }
//                }
//            } else if (serverLevel.dimension() == ServerLevel.NETHER) {
//                if (cr$cacheNether == null) {
//                    cr$cacheNether = new ArrayList<>();
//                    for (ResourceKey<StructureSet> key : MainStructureSets.NEED_SEPARATE_NETHER) {
//                        Holder<StructureSet> holder = structureSetRegistry.getHolderOrThrow(key);
//                        cr$cacheNether.addAll(holder.get().structures());
//                    }
//                }
//
//                if (cr$cacheNether.contains(pStructureSelectionEntry)) {
//                    ChunkGeneratorStructureState state = serverLevel.getChunkSource().getGeneratorState();
//                    for (ResourceKey<StructureSet> key : MainStructureSets.NEED_SEPARATE_NETHER) {
//                        Holder<StructureSet> holder = structureSetRegistry.getHolderOrThrow(key);
//                        if (state.hasStructureChunkInRange(holder, pChunkPos.x, pChunkPos.z, 6)) {
//                            canGenerate = false;
//                            break;
//                        }
//                    }
//                }
//            } else if (serverLevel.dimension() == AetherDimensions.AETHER_LEVEL) {
//                if (cr$cacheAether == null) {
//                    cr$cacheAether = new ArrayList<>();
//                    for (ResourceKey<StructureSet> key : MainStructureSets.NEED_SEPARATE_AETHER) {
//                        Holder<StructureSet> holder = structureSetRegistry.getHolderOrThrow(key);
//                        cr$cacheAether.addAll(holder.get().structures());
//                    }
//                }
//
//                if (cr$cacheAether.contains(pStructureSelectionEntry)) {
//                    ChunkGeneratorStructureState state = serverLevel.getChunkSource().getGeneratorState();
//                    for (ResourceKey<StructureSet> key : MainStructureSets.NEED_SEPARATE_AETHER) {
//                        Holder<StructureSet> holder = structureSetRegistry.getHolderOrThrow(key);
//                        if (state.hasStructureChunkInRange(holder, pChunkPos.x, pChunkPos.z, 6)) {
//                            canGenerate = false;
//                            break;
//                        }
//                    }
//                }
//            }
//        }
//
//        return canGenerate ? original.call(pStructureSelectionEntry, pStructureManager, pRegistryAccess,
//                pRandom, pStructureTemplateManager, pSeed, pChunk, pChunkPos, pSectionPos) : false;
//    }
}
