// 
// Decompiled by Procyon v0.6.0
// 

package net.william278.husksync.util;

import java.util.Optional;
import org.bukkit.Keyed;
import org.bukkit.Material;
import org.bukkit.entity.EntityType;
import net.william278.husksync.libraries.annotations.Nullable;
import java.util.Arrays;
import org.bukkit.Statistic;
import net.william278.husksync.libraries.annotations.NotNull;

public final class BukkitKeyedAdapter
{
    @Nullable
    public static Statistic matchStatistic(@NotNull final String key) {
        try {
            return Arrays.stream(Statistic.values()).filter(stat -> stat.getKey().toString().equals(key)).findFirst().orElse(null);
        }
        catch (final Throwable e) {
            return null;
        }
    }
    
    @Nullable
    public static EntityType matchEntityType(@NotNull final String key) {
        try {
            return Arrays.stream(EntityType.values()).filter(entityType -> entityType.getKey().toString().equals(key)).findFirst().orElse(null);
        }
        catch (final Throwable e) {
            return null;
        }
    }
    
    @Nullable
    public static Material matchMaterial(@NotNull final String key) {
        try {
            return Material.matchMaterial(key);
        }
        catch (final Throwable e) {
            return null;
        }
    }
    
    public static Optional<String> getKeyName(@NotNull final Keyed keyed) {
        try {
            return Optional.of(keyed.getKey().toString());
        }
        catch (final Throwable e) {
            return Optional.empty();
        }
    }
}
