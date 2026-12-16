// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldguard.bukkit.internal;

import javax.annotation.Nullable;
import java.util.Iterator;
import java.util.List;
import org.bukkit.metadata.MetadataValue;
import org.bukkit.plugin.Plugin;
import org.bukkit.metadata.FixedMetadataValue;
import com.sk89q.worldguard.bukkit.WorldGuardPlugin;
import org.bukkit.metadata.Metadatable;

public final class WGMetadata
{
    private WGMetadata() {
    }
    
    public static void put(final Metadatable target, final String key, final Object value) {
        target.setMetadata(key, (MetadataValue)new FixedMetadataValue((Plugin)WorldGuardPlugin.inst(), value));
    }
    
    @Nullable
    public static <T> T getIfPresent(final Metadatable target, final String key, final Class<T> expected) {
        final List<MetadataValue> values = target.getMetadata(key);
        final WorldGuardPlugin owner = WorldGuardPlugin.inst();
        for (final MetadataValue value : values) {
            if (value.getOwningPlugin() == owner) {
                final Object v = value.value();
                if (expected.isInstance(v)) {
                    return (T)v;
                }
                continue;
            }
        }
        return null;
    }
    
    public static void remove(final Metadatable target, final String key) {
        target.removeMetadata(key, (Plugin)WorldGuardPlugin.inst());
    }
}
