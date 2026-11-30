package me.kall.overlapless.mixin;

import me.kall.overlapless.platform.WorldGenStructures;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.chunk.ChunkGenerator;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.configurations.FeatureConfiguration;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
//? if >=1.19 {
import net.minecraft.util.RandomSource;
//?}
//? if <1.19 {
/*import java.util.Random;
import net.minecraft.world.level.levelgen.feature.ConfiguredFeature;
*///?}

//? if >=1.19 {
@Mixin(Feature.class)
public abstract class FeatureMixin<FC extends FeatureConfiguration> {
    @Inject(method = "place(Lnet/minecraft/world/level/levelgen/feature/configurations/FeatureConfiguration;Lnet/minecraft/world/level/WorldGenLevel;Lnet/minecraft/world/level/chunk/ChunkGenerator;Lnet/minecraft/util/RandomSource;Lnet/minecraft/core/BlockPos;)Z", at = @At("HEAD"), cancellable = true)
    private void overlapless$skipFeature(FC config, WorldGenLevel reader, ChunkGenerator chunkGenerator, RandomSource random, BlockPos pos, CallbackInfoReturnable<Boolean> cir) {
        if (WorldGenStructures.isFeatureBlocked(reader.getLevel(), (Feature<?>) (Object) this, pos)) {
            cir.setReturnValue(false);
        }
    }
}
//?}
//? if >=1.18 && <1.19 {
/*@Mixin(ConfiguredFeature.class)
public abstract class FeatureMixin<FC extends FeatureConfiguration, F extends Feature<FC>> {
    @SuppressWarnings({"rawtypes", "unchecked"})
    @Redirect(method = "place", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/level/levelgen/feature/Feature;place(Lnet/minecraft/world/level/levelgen/feature/configurations/FeatureConfiguration;Lnet/minecraft/world/level/WorldGenLevel;Lnet/minecraft/world/level/chunk/ChunkGenerator;Ljava/util/Random;Lnet/minecraft/core/BlockPos;)Z"))
    private boolean overlapless$skipFeature(Feature feature, FeatureConfiguration config, WorldGenLevel reader, ChunkGenerator chunkGenerator, Random random, BlockPos pos) {
        if (WorldGenStructures.isFeatureBlocked(reader.getLevel(), feature, pos)) return false;
        return feature.place(config, reader, chunkGenerator, random, pos);
    }
}
*///?}
//? if <1.18 {
/*@Mixin(ConfiguredFeature.class)
public abstract class FeatureMixin<FC extends FeatureConfiguration, F extends Feature<FC>> {
    @SuppressWarnings({"rawtypes", "unchecked"})
    @Redirect(method = "place", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/level/levelgen/feature/Feature;place(Lnet/minecraft/world/level/WorldGenLevel;Lnet/minecraft/world/level/chunk/ChunkGenerator;Ljava/util/Random;Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/level/levelgen/feature/configurations/FeatureConfiguration;)Z"))
    private boolean overlapless$skipFeature(Feature feature, WorldGenLevel reader, ChunkGenerator chunkGenerator, Random random, BlockPos pos, FeatureConfiguration config) {
        if (WorldGenStructures.isFeatureBlocked(reader.getLevel(), feature, pos)) return false;
        return feature.place(reader, chunkGenerator, random, pos, config);
    }
}
*///?}
