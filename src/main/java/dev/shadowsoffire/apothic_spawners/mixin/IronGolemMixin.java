package dev.shadowsoffire.apothic_spawners.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import dev.shadowsoffire.apothic_spawners.block.SpawnConditionBypass;
import dev.shadowsoffire.apothic_spawners.stats.SpawnerStats;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.animal.golem.AbstractGolem;
import net.minecraft.world.entity.animal.golem.IronGolem;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelReader;

@Mixin(value = IronGolem.class, remap = false)
public abstract class IronGolemMixin extends AbstractGolem implements SpawnConditionBypass {

    @Unique
    private boolean apoth_ignoresSpawnConditions = false;

    protected IronGolemMixin(EntityType<? extends AbstractGolem> type, Level level) {
        super(type, level);
    }

    @Override
    public void apoth_setIgnoresSpawnConditions(boolean ignoresConditions) {
        this.apoth_ignoresSpawnConditions = ignoresConditions;
    }

    /**
     * Vanilla implements the Iron Golem's spawn conditions (a solid block below and open space above) inside
     * {@link IronGolem#checkSpawnObstruction(LevelReader)} instead of {@link Mob#checkSpawnRules}, so they are not skipped by {@link SpawnerStats#IGNORE_CONDITIONS}.
     * <p>
     * When the golem was spawned by a spawner that ignores conditions, fall back to the default obstruction check.
     */
    @Inject(at = @At("HEAD"), method = "checkSpawnObstruction(Lnet/minecraft/world/level/LevelReader;)Z", cancellable = true, require = 1)
    private void apoth_ignoreSpawnConditions(LevelReader level, CallbackInfoReturnable<Boolean> cir) {
        if (this.apoth_ignoresSpawnConditions) {
            cir.setReturnValue(super.checkSpawnObstruction(level));
        }
    }

}
