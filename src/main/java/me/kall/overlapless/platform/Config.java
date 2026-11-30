package me.kall.overlapless.platform;

import com.google.common.base.Predicates;
import com.google.common.collect.Lists;
import it.unimi.dsi.fastutil.objects.ObjectOpenHashSet;
import me.kall.overlapless.Overlapless;
import net.minecraft.world.level.levelgen.feature.Feature;
//? if neoforge {
/*import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.config.ModConfig;
import net.neoforged.fml.event.config.ModConfigEvent;
import net.neoforged.neoforge.common.ModConfigSpec;
*///?}
//? if forge {
import net.minecraftforge.common.ForgeConfigSpec;
import net.minecraftforge.eventbus.api.IEventBus;
//?}
//? if forge && >=1.17 {
import net.minecraftforge.fml.ModLoadingContext;
import net.minecraftforge.fml.config.ModConfig;
import net.minecraftforge.fml.event.config.ModConfigEvent;
//?}
//? if forge && <1.17 {
/*import net.minecraftforge.fml.ModLoadingContext;
import net.minecraftforge.fml.config.ModConfig;
*///?}
//? if fabric {
/*import com.google.gson.GsonBuilder;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import net.fabricmc.loader.api.FabricLoader;

import java.io.IOException;
import java.io.Reader;
import java.io.Writer;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
*///?}
//? if >=1.19.3 {
import net.minecraft.core.registries.BuiltInRegistries;
//?}
//? if <1.19.3 {
/*import net.minecraft.core.Registry;
*///?}
//? if <1.21.9 {
import net.minecraft.resources.ResourceLocation;
//?}
//? if >=1.21.9 {
/*import net.minecraft.resources.Identifier;
*///?}
import org.jetbrains.annotations.NotNull;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Set;

public final class Config {
    //? if neoforge {
    /*private static final ModConfigSpec CONFIG;
    private static final ModConfigSpec.ConfigValue<List<? extends String>> UNSKIPPABLE_STRUCTURES_CONFIG, SKIPPABLE_FEATURES_CONFIG;
    private static final ModConfigSpec.BooleanValue PRINT_SKIPPING_STRUCTURE, PRINT_SKIPPING_FEATURE;
    *///?}
    //? if forge {
    private static final ForgeConfigSpec CONFIG;
    private static final ForgeConfigSpec.ConfigValue<List<? extends String>> UNSKIPPABLE_STRUCTURES_CONFIG, SKIPPABLE_FEATURES_CONFIG;
    private static final ForgeConfigSpec.BooleanValue PRINT_SKIPPING_STRUCTURE, PRINT_SKIPPING_FEATURE;
    //?}
    //? if fabric {
    /*private static List<? extends String> unskippableEntries = Collections.emptyList();
    private static List<? extends String> skippableEntries = Collections.emptyList();
    private static boolean logStructures;
    private static boolean logFeatures;
    *///?}

    private static volatile Set<String> unskippableStructures = Collections.emptySet();
    private static volatile Set<Feature<?>> skippableFeatures = Collections.emptySet();
    private static volatile boolean structuresLoaded;
    private static volatile boolean featuresLoaded;

    //? if neoforge {
    /*static {
        ModConfigSpec.Builder builder = new ModConfigSpec.Builder();
        builder.push("Overlapless");
        UNSKIPPABLE_STRUCTURES_CONFIG = builder.comment("These will always generate even if there are existing structures that occupy the chunk sections.").defineListAllowEmpty("UnskippableStructures", Lists.newArrayList(), () -> "namespace:path", Predicates.alwaysTrue());
        SKIPPABLE_FEATURES_CONFIG = builder
                .comment(
                        "If you still find overlapping generated structures in your world, they are most likely Features rather than Structures. For example, Desert Well and Amethyst Geode",
                        "You can write down the features' registry names here so they will not get overlapped with existing structures.",
                        "It's not acceptable to prevent all the features from getting overlapped with structures. Because trees/ores/flowers/etc small things are also features lol.",
                        "All the registered features: " + Arrays.toString(BuiltInRegistries.FEATURE.keySet().toArray())
                )
                .defineListAllowEmpty("SkippableFeatures", Lists.newArrayList(), () -> "namespace:path", Predicates.alwaysTrue());
        PRINT_SKIPPING_STRUCTURE = builder.define("PrintStructureSkipEventInLog", false);
        PRINT_SKIPPING_FEATURE = builder.define("PrintFeatureSkipEventInLog", false);
        builder.pop();
        CONFIG = builder.build();
    }
    *///?}
    //? if forge && >=1.19 {
    static {
        ForgeConfigSpec.Builder builder = new ForgeConfigSpec.Builder();
        builder.push("Overlapless");
        UNSKIPPABLE_STRUCTURES_CONFIG = builder.comment("These will always generate even if there are existing structures that occupy the chunk sections.").defineList("UnskippableStructures", Lists.newArrayList(), Predicates.alwaysTrue());
        SKIPPABLE_FEATURES_CONFIG = builder
                .comment(
                        "If you still find overlapping generated structures in your world, they are most likely Features rather than Structures. For example, Desert Well and Amethyst Geode",
                        "You can write down the features' registry names here so they will not get overlapped with existing structures.",
                        "It's not acceptable to prevent all the features from getting overlapped with structures. Because trees/ores/flowers/etc small things are also features lol.",
                        "All the registered features: " + Arrays.toString(BuiltInRegistries.FEATURE.keySet().toArray())
                )
                .defineListAllowEmpty("SkippableFeatures", Lists.newArrayList(), Predicates.alwaysTrue());
        PRINT_SKIPPING_STRUCTURE = builder.define("PrintStructureSkipEventInLog", false);
        PRINT_SKIPPING_FEATURE = builder.define("PrintFeatureSkipEventInLog", false);
        builder.pop();
        CONFIG = builder.build();
    }
    //?}
    //? if forge && <1.19 {
    /*static {
        ForgeConfigSpec.Builder builder = new ForgeConfigSpec.Builder();
        builder.push("Overlapless");
        UNSKIPPABLE_STRUCTURES_CONFIG = builder.comment("These will always generate even if there are existing structures that occupy the chunk sections.").defineList("UnskippableStructures", Lists.newArrayList(), Predicates.alwaysTrue());
        SKIPPABLE_FEATURES_CONFIG = builder
                .comment(
                        "If you still find overlapping generated structures in your world, they are most likely Features rather than Structures. For example, Desert Well and Amethyst Geode",
                        "You can write down the features' registry names here so they will not get overlapped with existing structures.",
                        "It's not acceptable to prevent all the features from getting overlapped with structures. Because trees/ores/flowers/etc small things are also features lol.",
                        "All the registered features: " + Arrays.toString(Registry.FEATURE.keySet().toArray())
                )
                .defineList("SkippableFeatures", Lists.newArrayList(), Predicates.alwaysTrue());
        PRINT_SKIPPING_STRUCTURE = builder.define("PrintStructureSkipEventInLog", false);
        PRINT_SKIPPING_FEATURE = builder.define("PrintFeatureSkipEventInLog", false);
        builder.pop();
        CONFIG = builder.build();
    }
    *///?}

    //? if neoforge {
    /*public static void register(@NotNull ModContainer container, @NotNull IEventBus modBus) {
        container.registerConfig(ModConfig.Type.COMMON, Config.CONFIG);
        modBus.addListener((ModConfigEvent.Reloading event) -> invalidate(event.getConfig().getModId()));
    }
    *///?}
    //? if forge && >=1.17 {
    public static void register(@NotNull ModLoadingContext context, @NotNull IEventBus modBus) {
        context.registerConfig(ModConfig.Type.COMMON, Config.CONFIG);
        modBus.addListener((ModConfigEvent.Reloading event) -> invalidate(event.getConfig().getModId()));
    }
    //?}
    //? if forge && <1.17 {
    /*public static void register(@NotNull ModLoadingContext context, @NotNull IEventBus modBus) {
        context.registerConfig(ModConfig.Type.COMMON, Config.CONFIG);
        modBus.addListener((ModConfig.Reloading event) -> invalidate(event.getConfig().getModId()));
    }
    *///?}
    //? if fabric {
    /*public static void load() {
        Path path = FabricLoader.getInstance().getConfigDir().resolve(Overlapless.MOD_ID + ".json");
        JsonObject root = new JsonObject();

        if (Files.exists(path)) {
            try (Reader reader = Files.newBufferedReader(path, StandardCharsets.UTF_8)) {
                JsonElement parsed = JsonParser.parseReader(reader);
                if (parsed != null && parsed.isJsonObject()) root = parsed.getAsJsonObject();
            } catch (IOException | RuntimeException exception) {
                Overlapless.LOGGER.error("Failed to read the Overlapless config, using defaults.", exception);
            }
        } else {
            root.add("unskippableStructures", new JsonArray());
            root.add("skippableFeatures", new JsonArray());
            root.addProperty("printStructureSkipEventInLog", false);
            root.addProperty("printFeatureSkipEventInLog", false);
            try {
                Files.createDirectories(path.getParent());
                try (Writer writer = Files.newBufferedWriter(path, StandardCharsets.UTF_8)) {
                    new GsonBuilder().setPrettyPrinting().create().toJson(root, writer);
                }
            } catch (IOException exception) {
                Overlapless.LOGGER.error("Failed to write the default Overlapless config.", exception);
            }
        }

        unskippableEntries = readEntries(root, "unskippableStructures");
        skippableEntries = readEntries(root, "skippableFeatures");
        logStructures = readBoolean(root, "printStructureSkipEventInLog");
        logFeatures = readBoolean(root, "printFeatureSkipEventInLog");
        reset();
    }

    private static List<String> readEntries(JsonObject root, String key) {
        List<String> entries = new ArrayList<>();
        JsonElement element = root.get(key);
        if (element == null || !element.isJsonArray()) return entries;
        for (JsonElement entry : element.getAsJsonArray()) {
            if (entry.isJsonPrimitive()) entries.add(entry.getAsString());
        }
        return entries;
    }

    private static boolean readBoolean(JsonObject root, String key) {
        JsonElement element = root.get(key);
        return element != null && element.isJsonPrimitive() && element.getAsBoolean();
    }
    *///?}

    private static void invalidate(String modId) {
        if (!Overlapless.MOD_ID.equals(modId)) return;
        reset();
    }

    private static void reset() {
        structuresLoaded = false;
        featuresLoaded = false;
        unskippableStructures = Collections.emptySet();
        skippableFeatures = Collections.emptySet();
    }

    public static boolean logSkipStructure() {
        //? if fabric {
        /*return logStructures;
        *///?}
        //? if !fabric {
        return PRINT_SKIPPING_STRUCTURE.get();
        //?}
    }

    public static boolean logSkipFeature() {
        //? if fabric {
        /*return logFeatures;
        *///?}
        //? if !fabric {
        return PRINT_SKIPPING_FEATURE.get();
        //?}
    }

    public static boolean isSkippable(Feature<?> feature) {
        if (!featuresLoaded) loadFeatures();
        return skippableFeatures.contains(feature);
    }

    public static boolean isUnskippable(String id) {
        if (!structuresLoaded) loadStructures();
        return unskippableStructures.contains(id);
    }

    //? if fabric {
    /*private static List<? extends String> skippableFeatureEntries() {
        return skippableEntries;
    }

    private static List<? extends String> unskippableStructureEntries() {
        return unskippableEntries;
    }
    *///?}
    //? if !fabric {
    private static List<? extends String> skippableFeatureEntries() {
        return SKIPPABLE_FEATURES_CONFIG.get();
    }

    private static List<? extends String> unskippableStructureEntries() {
        return UNSKIPPABLE_STRUCTURES_CONFIG.get();
    }
    //?}

    private static synchronized void loadFeatures() {
        if (featuresLoaded) return;

        Set<Feature<?>> features = Collections.newSetFromMap(new IdentityHashMap<Feature<?>, Boolean>());
        for (String entry : skippableFeatureEntries()) {
            //? if >=1.21.9 {
            /*Identifier id = Identifier.tryParse(entry);
            if (id == null) {
                Overlapless.LOGGER.error("Entry {} in SkippableFeatures config option is invalid. Failed to parse it as a resource location.", entry);
                continue;
            }
            Feature<?> feature = BuiltInRegistries.FEATURE.getValue(id);
            *///?}
            //? if >=1.21.2 && <1.21.9 {
            /*ResourceLocation id = ResourceLocation.tryParse(entry);
            if (id == null) {
                Overlapless.LOGGER.error("Entry {} in SkippableFeatures config option is invalid. Failed to parse it as a resource location.", entry);
                continue;
            }
            Feature<?> feature = BuiltInRegistries.FEATURE.get(id).map(reference -> reference.value()).orElse(null);
            *///?}
            //? if >=1.21 && <1.21.2 {
            /*ResourceLocation id = ResourceLocation.tryParse(entry);
            if (id == null) {
                Overlapless.LOGGER.error("Entry {} in SkippableFeatures config option is invalid. Failed to parse it as a resource location.", entry);
                continue;
            }
            Feature<?> feature = BuiltInRegistries.FEATURE.get(id);
            *///?}
            //? if >=1.19.3 && <1.21 {
            ResourceLocation id = ResourceLocation.tryParse(entry);
            if (id == null) {
                Overlapless.LOGGER.error("Entry {} in SkippableFeatures config option is invalid. Failed to parse it as a resource location.", entry);
                continue;
            }
            Feature<?> feature = BuiltInRegistries.FEATURE.get(id);
            //?}
            //? if <1.19.3 {
            /*ResourceLocation id;
            try {
                id = new ResourceLocation(entry);
            } catch (RuntimeException exception) {
                id = null;
            }
            if (id == null) {
                Overlapless.LOGGER.error("Entry {} in SkippableFeatures config option is invalid. Failed to parse it as a resource location.", entry);
                continue;
            }
            Feature<?> feature = Registry.FEATURE.get(id);
            *///?}
            if (feature == null) {
                Overlapless.LOGGER.error("Entry {} in SkippableFeatures config option is invalid. Failed to find corresponding feature registry element.", entry);
                continue;
            }
            features.add(feature);
        }

        skippableFeatures = features;
        featuresLoaded = true;
    }

    private static synchronized void loadStructures() {
        if (structuresLoaded) return;

        Set<String> structures = new ObjectOpenHashSet<>();
        for (String entry : unskippableStructureEntries()) {
            structures.add(entry.indexOf(':') >= 0 ? entry : "minecraft:" + entry);
        }

        unskippableStructures = structures;
        structuresLoaded = true;
    }
}
