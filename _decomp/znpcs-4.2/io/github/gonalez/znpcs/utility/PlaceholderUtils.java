// 
// Decompiled by Procyon v0.6.0
// 

package io.github.gonalez.znpcs.utility;

import org.bukkit.entity.Player;
import me.clip.placeholderapi.PlaceholderAPI;
import org.bukkit.Bukkit;

public final class PlaceholderUtils
{
    public static String formatPlaceholders(final String str) {
        return Bukkit.getOnlinePlayers().stream().findAny().map(player -> PlaceholderAPI.setPlaceholders(player, str)).orElse(str);
    }
}
