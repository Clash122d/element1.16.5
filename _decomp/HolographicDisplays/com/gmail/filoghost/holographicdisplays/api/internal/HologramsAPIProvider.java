// 
// Decompiled by Procyon v0.6.0
// 

package com.gmail.filoghost.holographicdisplays.api.internal;

import org.bukkit.entity.Entity;
import com.gmail.filoghost.holographicdisplays.api.placeholder.PlaceholderReplacer;
import java.util.Collection;
import com.gmail.filoghost.holographicdisplays.api.Hologram;
import org.bukkit.Location;
import org.bukkit.plugin.Plugin;
import org.jetbrains.annotations.ApiStatus;

@Deprecated
@ApiStatus.Internal
public abstract class HologramsAPIProvider
{
    private static HologramsAPIProvider implementation;
    
    @Deprecated
    public static void setImplementation(final HologramsAPIProvider implementation) {
        HologramsAPIProvider.implementation = implementation;
    }
    
    @Deprecated
    public static HologramsAPIProvider getImplementation() {
        if (HologramsAPIProvider.implementation == null) {
            throw new IllegalStateException("Holographic Displays did not load properly (no API implementation was set)");
        }
        return HologramsAPIProvider.implementation;
    }
    
    @Deprecated
    public abstract Hologram createHologram(final Plugin p0, final Location p1);
    
    @Deprecated
    public abstract Collection<Hologram> getHolograms(final Plugin p0);
    
    @Deprecated
    public abstract boolean registerPlaceholder(final Plugin p0, final String p1, final double p2, final PlaceholderReplacer p3);
    
    @Deprecated
    public abstract Collection<String> getRegisteredPlaceholders(final Plugin p0);
    
    @Deprecated
    public abstract boolean unregisterPlaceholder(final Plugin p0, final String p1);
    
    @Deprecated
    public abstract void unregisterPlaceholders(final Plugin p0);
    
    @Deprecated
    public abstract boolean isHologramEntity(final Entity p0);
}
