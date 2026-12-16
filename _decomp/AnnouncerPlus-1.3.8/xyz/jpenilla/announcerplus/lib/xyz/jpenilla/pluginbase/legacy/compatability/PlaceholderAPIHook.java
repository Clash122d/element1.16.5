// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.xyz.jpenilla.pluginbase.legacy.compatability;

import me.clip.placeholderapi.PlaceholderAPI;
import org.bukkit.entity.Player;

public final class PlaceholderAPIHook
{
    public String replacePlaceholders(final Player player, final String msg) {
        return PlaceholderAPI.setPlaceholders(player, msg);
    }
}
