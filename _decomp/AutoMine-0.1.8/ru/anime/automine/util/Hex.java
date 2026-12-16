// 
// Decompiled by Procyon v0.6.0
// 

package ru.anime.automine.util;

import me.clip.placeholderapi.PlaceholderAPI;
import org.bukkit.Bukkit;
import org.jetbrains.annotations.Nullable;
import org.bukkit.OfflinePlayer;
import java.util.regex.Matcher;
import net.md_5.bungee.api.ChatColor;
import org.jetbrains.annotations.NotNull;
import java.util.regex.Pattern;

public class Hex
{
    private static final Pattern hexPattern;
    
    @NotNull
    public static String hex(@NotNull String message) {
        final Matcher m = Hex.hexPattern.matcher(message);
        while (m.find()) {
            message = message.replace(m.group(), ChatColor.of(m.group(1)).toString());
        }
        return ChatColor.translateAlternateColorCodes('&', message);
    }
    
    @NotNull
    public static String setPlaceholders(@Nullable final OfflinePlayer player, @NotNull final String string) {
        if (Bukkit.getPluginManager().isPluginEnabled("PlaceholderAPI")) {
            try {
                return PlaceholderAPI.setPlaceholders(player, string);
            }
            catch (final Exception ex) {}
        }
        return string;
    }
    
    public static String color(final String string) {
        return org.bukkit.ChatColor.translateAlternateColorCodes('&', string);
    }
    
    static {
        hexPattern = Pattern.compile("&(#[a-f0-9]{6})", 2);
    }
}
