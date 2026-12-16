// 
// Decompiled by Procyon v0.6.0
// 

package org.black_ixx.playerpoints.libs.rosegarden.hook;

import org.bukkit.entity.Player;
import me.clip.placeholderapi.PlaceholderAPI;
import org.bukkit.OfflinePlayer;
import org.bukkit.Bukkit;

public final class PlaceholderAPIHook
{
    private static Boolean enabled;
    
    public static boolean enabled() {
        if (PlaceholderAPIHook.enabled != null) {
            return PlaceholderAPIHook.enabled;
        }
        return PlaceholderAPIHook.enabled = Bukkit.getPluginManager().isPluginEnabled("PlaceholderAPI");
    }
    
    public static String applyPlaceholders(final OfflinePlayer player, final String text) {
        if (enabled()) {
            return PlaceholderAPI.setPlaceholders(player, text);
        }
        return text;
    }
    
    public static String applyRelationalPlaceholders(final Player one, final Player two, final String text) {
        if (enabled()) {
            return PlaceholderAPI.setRelationalPlaceholders(one, two, text);
        }
        return text;
    }
}
