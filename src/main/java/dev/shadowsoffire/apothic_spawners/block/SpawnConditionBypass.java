package dev.shadowsoffire.apothic_spawners.block;

import dev.shadowsoffire.apothic_spawners.stats.SpawnerStats;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.level.LevelReader;

/**
 * Implemented (via mixin) on mobs that hide spawn conditions inside {@link Mob#checkSpawnObstruction(LevelReader)}, where they cannot
 * be skipped by {@link SpawnerStats#IGNORE_CONDITIONS}.
 */
public interface SpawnConditionBypass {

    /**
     * Sets if this mob should skip the spawn conditions that are part of its obstruction check.
     * <p>
     * The flag is not saved with the mob, and is only relevant while it is being spawned.
     */
    void apoth_setIgnoresSpawnConditions(boolean ignoresConditions);

}
