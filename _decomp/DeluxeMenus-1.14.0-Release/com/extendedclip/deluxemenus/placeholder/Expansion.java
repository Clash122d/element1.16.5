// 
// Decompiled by Procyon v0.6.0
// 

package com.extendedclip.deluxemenus.placeholder;

import org.jetbrains.annotations.Nullable;
import org.bukkit.entity.Player;
import me.clip.placeholderapi.PlaceholderAPIPlugin;
import com.extendedclip.deluxemenus.utils.VersionHelper;
import me.clip.placeholderapi.PlaceholderAPI;
import org.bukkit.OfflinePlayer;
import org.jetbrains.annotations.NotNull;
import com.extendedclip.deluxemenus.DeluxeMenus;
import me.clip.placeholderapi.expansion.PlaceholderExpansion;

public class Expansion extends PlaceholderExpansion
{
    private final DeluxeMenus plugin;
    
    public Expansion(@NotNull final DeluxeMenus instance) {
        this.plugin = instance;
    }
    
    public boolean persist() {
        return true;
    }
    
    @NotNull
    public String getIdentifier() {
        return this.plugin.getName().toLowerCase();
    }
    
    @NotNull
    public String getAuthor() {
        return this.plugin.getDescription().getAuthors().toString();
    }
    
    @NotNull
    public String getVersion() {
        return this.plugin.getDescription().getVersion();
    }
    
    @Nullable
    public String onRequest(final OfflinePlayer offlinePlayer, @NotNull final String input) {
        if (offlinePlayer == null || !offlinePlayer.isOnline()) {
            return null;
        }
        final Player onlinePlayer = offlinePlayer.getPlayer();
        if (onlinePlayer == null) {
            return null;
        }
        final String parsedInput = PlaceholderAPI.setBracketPlaceholders(onlinePlayer, input);
        if (!input.startsWith("meta_")) {
            return null;
        }
        if (!VersionHelper.IS_PDC_VERSION) {
            return null;
        }
        final boolean isHasValueRequest = parsedInput.startsWith("meta_has_value_");
        final String finalInput = parsedInput.startsWith("meta_has_value_") ? parsedInput.substring(15) : parsedInput.substring(5);
        if (!finalInput.contains("_")) {
            return null;
        }
        final String[] parts = isHasValueRequest ? finalInput.split("_", 2) : finalInput.split("_", 3);
        if (parts.length < 2) {
            return null;
        }
        final String result = this.plugin.getPersistentMetaHandler().getMeta(onlinePlayer, parts[0], parts[1], null);
        if (isHasValueRequest) {
            return (result == null) ? PlaceholderAPIPlugin.booleanFalse() : PlaceholderAPIPlugin.booleanTrue();
        }
        if (result != null) {
            return result;
        }
        return (parts.length > 2) ? parts[2] : "";
    }
}
