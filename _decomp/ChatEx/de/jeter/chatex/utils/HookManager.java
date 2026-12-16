// 
// Decompiled by Procyon v0.6.0
// 

package de.jeter.chatex.utils;

import org.bukkit.plugin.Plugin;
import org.bukkit.Bukkit;

public class HookManager
{
    public static boolean checkVault() {
        final Plugin plugin = Bukkit.getServer().getPluginManager().getPlugin("Vault");
        return plugin != null && plugin.isEnabled();
    }
    
    public static boolean checkPlaceholderAPI() {
        final Plugin plugin = Bukkit.getServer().getPluginManager().getPlugin("PlaceholderAPI");
        return plugin != null && plugin.isEnabled();
    }
    
    public static boolean checkEssentials() {
        final Plugin plugin = Bukkit.getServer().getPluginManager().getPlugin("Essentials");
        return plugin != null && plugin.isEnabled();
    }
}
