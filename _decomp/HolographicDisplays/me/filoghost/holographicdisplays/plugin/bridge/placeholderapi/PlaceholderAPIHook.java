// 
// Decompiled by Procyon v0.6.0
// 

package me.filoghost.holographicdisplays.plugin.bridge.placeholderapi;

import me.clip.placeholderapi.PlaceholderAPI;
import org.jetbrains.annotations.NotNull;
import org.bukkit.entity.Player;
import org.bukkit.Bukkit;

public class PlaceholderAPIHook
{
    private static boolean enabled;
    
    public static void setup() {
        if (!Bukkit.getPluginManager().isPluginEnabled("PlaceholderAPI")) {
            return;
        }
        PlaceholderAPIHook.enabled = true;
    }
    
    @NotNull
    public static String replacePlaceholders(@NotNull final Player player, @NotNull final String text) {
        if (!PlaceholderAPIHook.enabled) {
            return text;
        }
        return PlaceholderAPI.setPlaceholders(player, text);
    }
    
    public static boolean isEnabled() {
        return PlaceholderAPIHook.enabled;
    }
}
