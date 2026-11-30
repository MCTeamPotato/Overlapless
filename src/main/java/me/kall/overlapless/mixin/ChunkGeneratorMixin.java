package me.kall.overlapless.mixin;

import me.kall.overlapless.platform.WorldGenStructures;
import net.minecraft.core.SectionPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.chunk.ChunkGenerator;
import net.minecraft.world.level.levelgen.structure.StructureStart;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

//? if >=1.19 {
import net.minecraft.world.level.StructureManager;
import net.minecraft.world.level.chunk.StructureAccess;
import net.minecraft.world.level.levelgen.structure.Structure;
//?}
//? if >=1.17 && <1.19 {
/*import net.minecraft.world.level.StructureFeatureManager;
import net.minecraft.world.level.chunk.FeatureAccess;
import net.minecraft.world.level.levelgen.feature.ConfiguredStructureFeature;
*///?}
//? if <1.17 {
/*import net.minecraft.world.level.StructureFeatureManager;
import net.minecraft.world.level.chunk.FeatureAccess;
import net.minecraft.world.level.levelgen.feature.StructureFeature;
*///?}

@Mixin(ChunkGenerator.class)
public abstract class ChunkGeneratorMixin {
    //? if >=1.19 {
    @Redirect(method = "tryGenerateStructure", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/level/StructureManager;setStartForStructure(Lnet/minecraft/core/SectionPos;Lnet/minecraft/world/level/levelgen/structure/Structure;Lnet/minecraft/world/level/levelgen/structure/StructureStart;Lnet/minecraft/world/level/chunk/StructureAccess;)V"))
    private void overlapless$guardStructureStart(StructureManager structureManager, SectionPos sectionPos, Structure structure, StructureStart pendingStructure, StructureAccess structureAccess) {
        if (WorldGenStructures.allowGeneration(level(structureManager), pendingStructure, sectionPos.minBlockX(), sectionPos.minBlockZ())) {
            structureManager.setStartForStructure(sectionPos, structure, pendingStructure, structureAccess);
        }
    }
    //?}
    //? if >=1.17 && <1.19 {
    /*@Redirect(method = "tryGenerateStructure", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/level/StructureFeatureManager;setStartForFeature(Lnet/minecraft/core/SectionPos;Lnet/minecraft/world/level/levelgen/feature/ConfiguredStructureFeature;Lnet/minecraft/world/level/levelgen/structure/StructureStart;Lnet/minecraft/world/level/chunk/FeatureAccess;)V"))
    private void overlapless$guardStructureStart(StructureFeatureManager structureManager, SectionPos sectionPos, ConfiguredStructureFeature structure, StructureStart pendingStructure, FeatureAccess featureAccess) {
        if (WorldGenStructures.allowGeneration(level(structureManager), pendingStructure, sectionPos.minBlockX(), sectionPos.minBlockZ())) {
            structureManager.setStartForFeature(sectionPos, structure, pendingStructure, featureAccess);
        }
    }
    *///?}
    //? if <1.17 {
    /*@Redirect(method = "createStructure", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/level/StructureFeatureManager;setStartForFeature(Lnet/minecraft/core/SectionPos;Lnet/minecraft/world/level/levelgen/feature/StructureFeature;Lnet/minecraft/world/level/levelgen/structure/StructureStart;Lnet/minecraft/world/level/chunk/FeatureAccess;)V"))
    private void overlapless$guardStructureStart(StructureFeatureManager structureManager, SectionPos sectionPos, StructureFeature structure, StructureStart pendingStructure, FeatureAccess featureAccess) {
        if (WorldGenStructures.allowGeneration(level(structureManager), pendingStructure, sectionPos.minBlockX(), sectionPos.minBlockZ())) {
            structureManager.setStartForFeature(sectionPos, structure, pendingStructure, featureAccess);
        }
    }
    *///?}

    private static ServerLevel level(Object structureManager) {
        LevelAccessor levelAccessor = ((StructureManagerAccessor) structureManager).getLevel();
        if (levelAccessor instanceof WorldGenLevel) {
            return ((WorldGenLevel) levelAccessor).getLevel();
        }
        return (ServerLevel) levelAccessor;
    }
}
