// 
// Decompiled by Procyon v0.6.0
// 

package me.onlyfire.firefreeze.utils;

import me.clip.placeholderapi.PlaceholderAPI;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import net.md_5.bungee.api.ChatColor;
import java.util.regex.Pattern;

public class ColorUtil
{
    private static final Pattern pattern;
    
    public static String colorize(String text) {
        text = getHEXString(text);
        return ChatColor.translateAlternateColorCodes('&', text);
    }
    
    public static String colorizePAPI(final Player player, String text) {
        text = getHEXString(text);
        if (Bukkit.getPluginManager().getPlugin("PlaceholderAPI") != null) {
            text = PlaceholderAPI.setPlaceholders(player, text);
        }
        return ChatColor.translateAlternateColorCodes('&', text);
    }
    
    private static String getHEXString(final String text) {
        return text;
    }
    
    static {
        pattern = Pattern.compile("#[a-fA-F0-9]{6}");
    }
}
