package me.kall.overlapless;

//? if forge {
import me.kall.overlapless.platform.Config;
//? if >=1.20 {
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
//?}
//? if <1.20 {
/*import net.minecraftforge.fml.ModLoadingContext;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
*///?}
import org.jetbrains.annotations.NotNull;

@Mod(Overlapless.MOD_ID)
public final class OverlaplessForge {
    //? if >=1.20 {
    public OverlaplessForge(@NotNull FMLJavaModLoadingContext context) {
        Config.register(context, context.getModEventBus());
    }
    //?}
    //? if <1.20 {
    /*public OverlaplessForge() {
        Config.register(ModLoadingContext.get(), FMLJavaModLoadingContext.get().getModEventBus());
    }
    *///?}
}
//?}
