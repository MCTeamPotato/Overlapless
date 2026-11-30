package me.kall.overlapless.platform;

import me.kall.overlapless.Overlapless;
import net.minecraft.server.level.ServerLevel;
//? if forge && <1.19 {
/*import net.minecraftforge.event.world.WorldEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
*///?}
//? if forge && >=1.19 {
import net.minecraftforge.event.level.LevelEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
//?}
//? if neoforge {
/*import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.level.LevelEvent;
*///?}

/**
 * Loader specific lifecycle hooks. Forge and NeoForge expose a level unload event, Fabric clears the indexes when the
 * server stops instead (see {@code ServerStopMixin}).
 */
//? if forge {
@Mod.EventBusSubscriber(modid = Overlapless.MOD_ID)
//?}
//? if neoforge {
/*@EventBusSubscriber(modid = Overlapless.MOD_ID)
*///?}
public final class PlatformEvents {
    //? if forge && <1.19 {
    /*@SubscribeEvent
    public static void unload(WorldEvent.Unload event) {
        if (event.getWorld() instanceof ServerLevel) {
            WorldGenStructures.unload((ServerLevel) event.getWorld());
        }
    }
    *///?}
    //? if forge && >=1.19 {
    @SubscribeEvent
    public static void unload(LevelEvent.Unload event) {
        if (event.getLevel() instanceof ServerLevel level) {
            WorldGenStructures.unload(level);
        }
    }
    //?}
    //? if neoforge {
    /*@SubscribeEvent
    public static void unload(LevelEvent.Unload event) {
        if (event.getLevel() instanceof ServerLevel level) {
            WorldGenStructures.unload(level);
        }
    }
    *///?}
}
