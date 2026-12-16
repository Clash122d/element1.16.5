// 
// Decompiled by Procyon v0.6.0
// 

package me.filoghost.holographicdisplays.api.internal;

import org.bukkit.block.Block;
import org.bukkit.entity.Entity;
import org.bukkit.Location;
import me.filoghost.holographicdisplays.api.Position;
import org.bukkit.World;
import me.filoghost.holographicdisplays.api.HolographicDisplaysAPI;
import org.bukkit.plugin.Plugin;
import org.jetbrains.annotations.ApiStatus;

@ApiStatus.Internal
public abstract class HolographicDisplaysAPIProvider
{
    public static final String ERROR_IMPLEMENTATION_NOT_SET = "Holographic Displays did not load properly (no API implementation was set)";
    private static HolographicDisplaysAPIProvider implementation;
    
    public static void setImplementation(final HolographicDisplaysAPIProvider implementation) {
        HolographicDisplaysAPIProvider.implementation = implementation;
    }
    
    public static HolographicDisplaysAPIProvider getImplementation() {
        if (HolographicDisplaysAPIProvider.implementation == null) {
            throw new IllegalStateException("Holographic Displays did not load properly (no API implementation was set)");
        }
        return HolographicDisplaysAPIProvider.implementation;
    }
    
    public abstract HolographicDisplaysAPI getHolographicDisplaysAPI(final Plugin p0);
    
    public abstract Position createPosition(final World p0, final double p1, final double p2, final double p3);
    
    public abstract Position createPosition(final String p0, final double p1, final double p2, final double p3);
    
    public abstract Position getPosition(final Location p0);
    
    public abstract Position getPosition(final Entity p0);
    
    public abstract Position getPosition(final Block p0);
}
