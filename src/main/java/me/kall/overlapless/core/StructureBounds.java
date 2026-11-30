package me.kall.overlapless.core;

import org.jetbrains.annotations.Contract;
import org.jetbrains.annotations.NotNull;

/**
 * Chunk aligned footprint of a structure. This type is deliberately free of Minecraft types; converting a
 * {@code StructureStart} into it is the platform layer's job.
 */
public final class StructureBounds {
    private final String id;
    private final int minChunkX;
    private final int maxChunkX;
    private final int minChunkZ;
    private final int maxChunkZ;
    private final int minY;
    private final int maxY;

    public StructureBounds(String id, int minChunkX, int maxChunkX, int minChunkZ, int maxChunkZ, int minY, int maxY) {
        this.id = id;
        this.minChunkX = minChunkX;
        this.maxChunkX = maxChunkX;
        this.minChunkZ = minChunkZ;
        this.maxChunkZ = maxChunkZ;
        this.minY = minY;
        this.maxY = maxY;
    }

    public String id() {
        return this.id;
    }

    public int minY() {
        return this.minY;
    }

    public int maxY() {
        return this.maxY;
    }

    int minChunkX() {
        return this.minChunkX;
    }

    int maxChunkX() {
        return this.maxChunkX;
    }

    int minChunkZ() {
        return this.minChunkZ;
    }

    int maxChunkZ() {
        return this.maxChunkZ;
    }

    @Contract(pure = true)
    boolean intersects(@NotNull StructureBounds other) {
        return this.minChunkX <= other.maxChunkX && other.minChunkX <= this.maxChunkX
                && this.minChunkZ <= other.maxChunkZ && other.minChunkZ <= this.maxChunkZ
                && this.minY <= other.maxY && other.minY <= this.maxY;
    }

    boolean contains(int chunkX, int chunkZ, int y) {
        return chunkX >= this.minChunkX && chunkX <= this.maxChunkX
                && chunkZ >= this.minChunkZ && chunkZ <= this.maxChunkZ
                && y >= this.minY && y <= this.maxY;
    }
}
