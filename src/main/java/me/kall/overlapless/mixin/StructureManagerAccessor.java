package me.kall.overlapless.mixin;

import net.minecraft.world.level.LevelAccessor;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;
//? if >=1.19 {
import net.minecraft.world.level.StructureManager;
//?}
//? if <1.19 {
/*import net.minecraft.world.level.StructureFeatureManager;
*///?}

//? if >=1.19 {
@Mixin(StructureManager.class)
//?}
//? if <1.19 {
/*@Mixin(StructureFeatureManager.class)
*///?}
public interface StructureManagerAccessor {
    @Accessor("level")
    LevelAccessor getLevel();
}
