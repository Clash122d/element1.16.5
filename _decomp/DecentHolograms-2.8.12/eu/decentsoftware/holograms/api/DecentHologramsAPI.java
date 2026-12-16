// 
// Decompiled by Procyon v0.6.0
// 

package eu.decentsoftware.holograms.api;

import lombok.Generated;
import org.jetbrains.annotations.ApiStatus;
import lombok.NonNull;
import org.bukkit.plugin.java.JavaPlugin;

public final class DecentHologramsAPI
{
    private static DecentHolograms implementation;
    private static boolean enabled;
    
    @ApiStatus.Internal
    public static void onLoad(@NonNull final JavaPlugin plugin) {
        if (plugin == null) {
            throw new NullPointerException("plugin is marked non-null but is null");
        }
        if (DecentHologramsAPI.implementation != null) {
            return;
        }
        DecentHologramsAPI.implementation = new DecentHolograms(plugin);
    }
    
    @ApiStatus.Internal
    public static void onEnable() {
        if (DecentHologramsAPI.implementation == null) {
            return;
        }
        DecentHologramsAPI.enabled = true;
        DecentHologramsAPI.implementation.enable();
    }
    
    @ApiStatus.Internal
    public static void onDisable() {
        if (DecentHologramsAPI.implementation == null) {
            return;
        }
        DecentHologramsAPI.implementation.disable();
        DecentHologramsAPI.implementation = null;
        DecentHologramsAPI.enabled = false;
    }
    
    public static boolean isRunning() {
        return DecentHologramsAPI.implementation != null && DecentHologramsAPI.enabled;
    }
    
    public static DecentHolograms get() {
        if (DecentHologramsAPI.implementation == null || !DecentHologramsAPI.enabled) {
            throw new IllegalStateException("DecentHolograms is not running (yet). Do you have DecentHolograms plugin installed?");
        }
        return DecentHologramsAPI.implementation;
    }
    
    @Generated
    private DecentHologramsAPI() {
        throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
    }
    
    static {
        DecentHologramsAPI.enabled = false;
    }
}
