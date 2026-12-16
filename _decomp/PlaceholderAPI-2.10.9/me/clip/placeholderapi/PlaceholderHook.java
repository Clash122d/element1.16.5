// 
// Decompiled by Procyon v0.6.0
// 

package me.clip.placeholderapi;

import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;
import org.bukkit.OfflinePlayer;

public abstract class PlaceholderHook
{
    public String onRequest(final OfflinePlayer player, @NotNull final String params) {
        if (player != null && player.isOnline()) {
            return this.onPlaceholderRequest((Player)player, params);
        }
        return this.onPlaceholderRequest(null, params);
    }
    
    public String onPlaceholderRequest(final Player player, @NotNull final String params) {
        return null;
    }
}
