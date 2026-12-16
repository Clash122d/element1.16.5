// 
// Decompiled by Procyon v0.6.0
// 

package com.gmail.filoghost.holographicdisplays.api;

import org.bukkit.entity.Entity;
import com.gmail.filoghost.holographicdisplays.api.placeholder.PlaceholderReplacer;
import java.util.Collection;
import com.gmail.filoghost.holographicdisplays.api.internal.HologramsAPIProvider;
import org.bukkit.Location;
import org.bukkit.plugin.Plugin;

@Deprecated
public class HologramsAPI
{
    private HologramsAPI() {
    }
    
    @Deprecated
    public static Hologram createHologram(final Plugin plugin, final Location source) {
        return HologramsAPIProvider.getImplementation().createHologram(plugin, source);
    }
    
    @Deprecated
    public static Collection<Hologram> getHolograms(final Plugin plugin) {
        return HologramsAPIProvider.getImplementation().getHolograms(plugin);
    }
    
    @Deprecated
    public static boolean registerPlaceholder(final Plugin plugin, final String textPlaceholder, final double refreshRate, final PlaceholderReplacer replacer) {
        return HologramsAPIProvider.getImplementation().registerPlaceholder(plugin, textPlaceholder, refreshRate, replacer);
    }
    
    @Deprecated
    public static Collection<String> getRegisteredPlaceholders(final Plugin plugin) {
        return HologramsAPIProvider.getImplementation().getRegisteredPlaceholders(plugin);
    }
    
    @Deprecated
    public static boolean unregisterPlaceholder(final Plugin plugin, final String textPlaceholder) {
        return HologramsAPIProvider.getImplementation().unregisterPlaceholder(plugin, textPlaceholder);
    }
    
    @Deprecated
    public static void unregisterPlaceholders(final Plugin plugin) {
        HologramsAPIProvider.getImplementation().unregisterPlaceholders(plugin);
    }
    
    @Deprecated
    public static boolean isHologramEntity(final Entity bukkitEntity) {
        return HologramsAPIProvider.getImplementation().isHologramEntity(bukkitEntity);
    }
}
