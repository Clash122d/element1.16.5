// 
// Decompiled by Procyon v0.6.0
// 

package fr.k0bus.creativemanager_libs.k0buscore.utils;

import me.clip.placeholderapi.PlaceholderAPI;
import org.bukkit.Bukkit;
import org.bukkit.OfflinePlayer;

public class Utils
{
    public static String PAPIParse(final String str, final OfflinePlayer player) {
        if (Bukkit.getServer().getPluginManager().isPluginEnabled("PlaceHolderAPI")) {
            return PlaceholderAPI.setPlaceholders(player, str);
        }
        return str;
    }
    
    public static String PAPIParse(final String str) {
        return PAPIParse(str, null);
    }
}
