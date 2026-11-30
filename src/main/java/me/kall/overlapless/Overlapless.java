package me.kall.overlapless;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

/**
 * Loader independent constants. The actual mod entry points live in {@link OverlaplessForge}, {@link OverlaplessNeo}
 * and {@link OverlaplessFabric}.
 */
public final class Overlapless {
    public static final String MOD_ID = "overlapless";
    public static final Logger LOGGER = LogManager.getLogger("Overlapless");

    private Overlapless() {
    }
}
