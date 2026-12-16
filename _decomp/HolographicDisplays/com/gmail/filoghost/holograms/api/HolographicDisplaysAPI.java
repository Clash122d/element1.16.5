// 
// Decompiled by Procyon v0.6.0
// 

package com.gmail.filoghost.holograms.api;

import java.util.HashSet;
import org.bukkit.entity.Entity;
import org.bukkit.ChatColor;
import org.bukkit.Bukkit;
import java.util.List;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.Location;
import org.bukkit.plugin.Plugin;
import java.util.Set;

@Deprecated
public class HolographicDisplaysAPI
{
    private static final Set<String> notifiedPlugins;
    
    @Deprecated
    public static Hologram createHologram(final Plugin plugin, final Location source, final String... lines) {
        throw removedAPIException(plugin);
    }
    
    @Deprecated
    public static FloatingItem createFloatingItem(final Plugin plugin, final Location source, final ItemStack itemstack) {
        throw removedAPIException(plugin);
    }
    
    @Deprecated
    public static Hologram createIndividualHologram(final Plugin plugin, final Location source, final Player whoCanSee, final String... lines) {
        throw removedAPIException(plugin);
    }
    
    @Deprecated
    public static Hologram createIndividualHologram(final Plugin plugin, final Location source, final List<Player> whoCanSee, final String... lines) {
        throw removedAPIException(plugin);
    }
    
    @Deprecated
    public static FloatingItem createIndividualFloatingItem(final Plugin plugin, final Location source, final Player whoCanSee, final ItemStack itemstack) {
        throw removedAPIException(plugin);
    }
    
    @Deprecated
    public static FloatingItem createIndividualFloatingItem(final Plugin plugin, final Location source, final List<Player> whoCanSee, final ItemStack itemstack) {
        throw removedAPIException(plugin);
    }
    
    @Deprecated
    public static Hologram[] getHolograms(final Plugin plugin) {
        throw removedAPIException(plugin);
    }
    
    @Deprecated
    public static FloatingItem[] getFloatingItems(final Plugin plugin) {
        throw removedAPIException(plugin);
    }
    
    private static RuntimeException removedAPIException(final Plugin plugin) {
        if (plugin != null && HolographicDisplaysAPI.notifiedPlugins.add(plugin.getName())) {
            Bukkit.getConsoleSender().sendMessage(ChatColor.RED + "[Holographic Displays] The plugin \"" + plugin.getName() + "\" is still using the API v1 of Holographic Displays,which has been removed. Please notify its author.");
        }
        return new IllegalStateException("The legacy Holographic Displays API v1 has been removed");
    }
    
    @Deprecated
    public static boolean isHologramEntity(final Entity bukkitEntity) {
        return false;
    }
    
    static {
        notifiedPlugins = new HashSet<String>();
    }
}
