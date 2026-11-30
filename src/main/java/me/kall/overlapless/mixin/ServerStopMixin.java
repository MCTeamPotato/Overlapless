package me.kall.overlapless.mixin;

//? if fabric {
/*import me.kall.overlapless.platform.WorldGenStructures;
import net.minecraft.server.MinecraftServer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(MinecraftServer.class)
public abstract class ServerStopMixin {
    @Inject(method = "stopServer", at = @At("HEAD"))
    private void overlapless$clearIndexes(CallbackInfo ci) {
        WorldGenStructures.unloadAll();
    }
}
*///?}
