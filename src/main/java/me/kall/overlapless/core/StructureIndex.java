package me.kall.overlapless.core;

import org.jetbrains.annotations.Contract;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.Arrays;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.locks.ReentrantLock;

/**
 * Sparse uniform grid over chunk coordinates. A structure is stored once per cell it touches instead of once per
 * chunk, so both the occupancy check and the insertion cost are proportional to the cell range of the bounding box.
 * <p>
 * Cell buckets are immutable arrays that are replaced on write, which lets readers walk them without any lock.
 * Writers are serialized by {@link #writeLock}, so "check then insert" stays atomic and two structures can never be
 * accepted into the same space.
 */
public final class StructureIndex {
    private static final int CELL_SHIFT = 3;

    private final ConcurrentHashMap<Long, StructureBounds[]> cells = new ConcurrentHashMap<>();
    private final ReentrantLock writeLock = new ReentrantLock();

    /**
     * Atomically checks the candidate against everything already indexed and, when nothing overlaps, indexes it.
     *
     * @return the occupying structure, or {@code null} when the candidate was accepted and indexed
     */
    public @Nullable StructureBounds reserve(StructureBounds candidate) {
        this.writeLock.lock();
        try {
            StructureBounds occupant = this.find(candidate);
            if (occupant != null) return occupant;
            this.insert(candidate);
            return null;
        } finally {
            this.writeLock.unlock();
        }
    }

    public void record(StructureBounds bounds) {
        this.writeLock.lock();
        try {
            this.insert(bounds);
        } finally {
            this.writeLock.unlock();
        }
    }

    public @Nullable StructureBounds find(int chunkX, int chunkZ, int y) {
        StructureBounds[] bucket = this.cells.get(cellKey(chunkX >> CELL_SHIFT, chunkZ >> CELL_SHIFT));
        if (bucket == null) return null;
        for (StructureBounds bounds : bucket) {
            if (bounds.contains(chunkX, chunkZ, y)) return bounds;
        }
        return null;
    }

    private @Nullable StructureBounds find(@NotNull StructureBounds query) {
        int minCellX = query.minChunkX() >> CELL_SHIFT;
        int maxCellX = query.maxChunkX() >> CELL_SHIFT;
        int minCellZ = query.minChunkZ() >> CELL_SHIFT;
        int maxCellZ = query.maxChunkZ() >> CELL_SHIFT;

        for (int cellX = minCellX; cellX <= maxCellX; cellX++) {
            for (int cellZ = minCellZ; cellZ <= maxCellZ; cellZ++) {
                StructureBounds[] bucket = this.cells.get(cellKey(cellX, cellZ));
                if (bucket == null) continue;
                for (StructureBounds bounds : bucket) {
                    if (bounds.intersects(query)) return bounds;
                }
            }
        }
        return null;
    }

    private void insert(@NotNull StructureBounds bounds) {
        int minCellX = bounds.minChunkX() >> CELL_SHIFT;
        int maxCellX = bounds.maxChunkX() >> CELL_SHIFT;
        int minCellZ = bounds.minChunkZ() >> CELL_SHIFT;
        int maxCellZ = bounds.maxChunkZ() >> CELL_SHIFT;

        for (int cellX = minCellX; cellX <= maxCellX; cellX++) {
            for (int cellZ = minCellZ; cellZ <= maxCellZ; cellZ++) {
                this.cells.compute(cellKey(cellX, cellZ), (key, bucket) -> append(bucket, bounds));
            }
        }
    }

    @Contract("null, _ -> new")
    private static StructureBounds @NotNull [] append(@Nullable StructureBounds[] bucket, StructureBounds bounds) {
        if (bucket == null) return new StructureBounds[]{bounds};
        StructureBounds[] grown = Arrays.copyOf(bucket, bucket.length + 1);
        grown[bucket.length] = bounds;
        return grown;
    }

    private static long cellKey(int cellX, int cellZ) {
        return ((long) cellX << 32) | (cellZ & 0xFFFFFFFFL);
    }
}
