// 
// Decompiled by Procyon v0.6.0
// 

package me.jasperjh.animatedscoreboard.core;

import org.bukkit.OfflinePlayer;
import me.jasperjh.animatedscoreboard.enums.PatternType;
import me.clip.placeholderapi.PlaceholderAPI;
import org.bukkit.Bukkit;
import me.jasperjh.animatedscoreboard.exceptions.PlaceholderParseException;
import org.bukkit.entity.Player;

public class PlaceholderHandler
{
    private boolean placeholderEnabled;
    
    public String replacePlaceholdersThrows(final Player player, final String text) throws PlaceholderParseException {
        if (this.placeholderEnabled) {
            return this.replaceBoth(player, text);
        }
        return text;
    }
    
    public String replacePlaceholders(final Player player, final String text) {
        if (this.placeholderEnabled) {
            try {
                return this.replaceBoth(player, text);
            }
            catch (final PlaceholderParseException e) {
                e.printStackTrace();
            }
        }
        return text;
    }
    
    public boolean containsPlaceholders(final String text) {
        if (this.placeholderEnabled && Bukkit.getPluginManager().isPluginEnabled("PlaceholderAPI")) {
            return PlaceholderAPI.containsPlaceholders(text);
        }
        return text != null && PatternType.PLACEHOLDER.getMatcher(text).find();
    }
    
    private String replaceBoth(final Player player, final String text) throws PlaceholderParseException {
        return this.replaceMVdWPlaceholders(player, this.replacePlaceholderAPI(player, text));
    }
    
    private String replacePlaceholderAPI(final Player player, final String text) throws PlaceholderParseException {
        if (Bukkit.getPluginManager().isPluginEnabled("PlaceholderAPI")) {
            try {
                return PlaceholderAPI.setPlaceholders(player, text);
            }
            catch (final Exception | LinkageError e) {
                throw new PlaceholderParseException("PlaceholderAPI", text, player, e);
            }
        }
        return text;
    }
    
    private String replaceMVdWPlaceholders(final Player player, final String text) throws PlaceholderParseException {
        if (Bukkit.getPluginManager().isPluginEnabled("MVdWPlaceholderAPI")) {
            try {
                return be.maximvdw.placeholderapi.PlaceholderAPI.replacePlaceholders((OfflinePlayer)player, text);
            }
            catch (final Exception | LinkageError e) {
                throw new PlaceholderParseException("MVdWPlaceholderAPI", text, player, e);
            }
        }
        return text;
    }
    
    public PlaceholderHandler(final boolean placeholderEnabled) {
        this.placeholderEnabled = placeholderEnabled;
    }
    
    public boolean isPlaceholderEnabled() {
        return this.placeholderEnabled;
    }
}
