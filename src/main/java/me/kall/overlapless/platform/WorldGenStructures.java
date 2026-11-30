package me.kall.overlapless.platform;

import me.kall.overlapless.Overlapless;
import me.kall.overlapless.core.StructureBounds;
import me.kall.overlapless.core.StructureIndex;
import net.minecraft.core.BlockPos;
import net.minecraft.core.SectionPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.structure.BoundingBox;
import net.minecraft.world.level.levelgen.structure.StructureStart;
//? if >=1.19 {
import net.minecraft.core.Registry;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.level.levelgen.structure.Structure;
//?}
//? if >=1.19.3 {
import net.minecraft.core.registries.BuiltInRegistries;
//?}
//? if <1.19.3 {
/*import net.minecraftforge.registries.ForgeRegistries;
*///?}
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.concurrent.ConcurrentHashMap;

/**
 * The only non-mixin place where the core model touches Minecraft types. Everything version specific about the
 * world generation API belongs here.
 */
public final class WorldGenStructures {
    private static final String UNKNOWN = Overlapless.MOD_ID + ":unknown";

    private static final ConcurrentHashMap<ServerLevel, StructureIndex> INDEXES = new ConcurrentHashMap<>();

    /**
     * @return {@code true} when the structure should be generated, {@code false} when it is occupied
     */
    public static boolean allowGeneration(@NotNull ServerLevel level, @NotNull StructureStart start, int sectionX, int sectionZ) {
        StructureBounds bounds = bounds(level, start);

        if (Config.isUnskippable(bounds.id())) {
            index(level).record(bounds);
            return true;
        }

        StructureBounds occupied = index(level).reserve(bounds);
        if (occupied == null) return true;

        if (Config.logSkipStructure()) {
            Overlapless.LOGGER.info("Section at [{}, {minY: {}, maxY: {}}, {}] is occupied by structure {}. Skipping the generation of {} at [{}, {minY: {}, maxY: {}}, {}]", sectionX, occupied.minY(), occupied.maxY(), sectionZ, occupied.id(), bounds.id(), sectionX, bounds.minY(), bounds.maxY(), sectionZ);
        }
        return false;
    }

    public static boolean isFeatureBlocked(@NotNull ServerLevel level, Feature<?> feature, @NotNull BlockPos pos) {
        if (!Config.isSkippable(feature)) return false;

        StructureIndex index = INDEXES.get(level);
        if (index == null) return false;

        StructureBounds occupied = index.find(SectionPos.blockToSectionCoord(pos.getX()), SectionPos.blockToSectionCoord(pos.getZ()), pos.getY());
        if (occupied == null) return false;

        if (Config.logSkipFeature()) {
            Overlapless.LOGGER.info("Section at [{}] is occupied by structure {}. Skipping the generation of feature {}.", pos.toShortString(), occupied.id(), featureId(feature));
        }
        return true;
    }

    /**
     * Drops the index of a single dimension. Loader specific unload hooks call this.
     */
    public static void unload(@NotNull ServerLevel level) {
        INDEXES.remove(level);
    }

    /**
     * Drops every index. Used when a server stops, which unloads all of its dimensions at once.
     */
    public static void unloadAll() {
        INDEXES.clear();
    }

    private static @NotNull StructureBounds bounds(@NotNull ServerLevel level, @NotNull StructureStart start) {
        //? if <1.17 {
        /*String id = idOf(ForgeRegistries.STRUCTURE_FEATURES.getKey(start.getFeature()));
        *///?}
        //? if >=1.17 && <1.19 {
        /*String id = idOf(ForgeRegistries.STRUCTURE_FEATURES.getKey(start.getFeature().feature));
        *///?}
        //? if >=1.19 {
        String id = idOf(structureKey(level, start.getStructure()));
        //?}
        BoundingBox box = start.getBoundingBox();
        //? if <1.17 {
        /*return new StructureBounds(
                id,
                SectionPos.blockToSectionCoord(box.x0),
                SectionPos.blockToSectionCoord(box.x1),
                SectionPos.blockToSectionCoord(box.z0),
                SectionPos.blockToSectionCoord(box.z1),
                box.y0,
                box.y1
        );
        *///?}
        //? if >=1.17 {
        return new StructureBounds(
                id,
                SectionPos.blockToSectionCoord(box.minX()),
                SectionPos.blockToSectionCoord(box.maxX()),
                SectionPos.blockToSectionCoord(box.minZ()),
                SectionPos.blockToSectionCoord(box.maxZ()),
                box.minY(),
                box.maxY()
        );
        //?}
    }

    //? if >=1.19 {
    private static @Nullable Object structureKey(@NotNull ServerLevel level, @NotNull Structure structure) {
        //? if >=1.21.4 {
        /*Registry<Structure> registry = level.getServer().registryAccess().lookup(Registries.STRUCTURE).orElse(null);
        *///?}
        //? if >=1.19 && <1.21.4 {
        Registry<Structure> registry = level.getServer().registryAccess().registry(Registries.STRUCTURE).orElse(null);
        //?}
        return registry == null ? null : registry.getKey(structure);
    }
    //?}

    private static Object featureId(Feature<?> feature) {
        //? if >=1.19.3 {
        return BuiltInRegistries.FEATURE.getKey(feature);
        //?}
        //? if <1.19.3 {
        /*return ForgeRegistries.FEATURES.getKey(feature);
        *///?}
    }

    private static String idOf(@Nullable Object id) {
        return id == null ? UNKNOWN : id.toString();
    }

    private static StructureIndex index(ServerLevel level) {
        return INDEXES.computeIfAbsent(level, key -> new StructureIndex());
    }
}
