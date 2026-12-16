// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.locale.paper.papi;

import me.clip.placeholderapi.PlaceholderAPI;
import org.bukkit.entity.Player;
import net.kyori.adventure.audience.Audience;

public class PapiProcessor
{
    public static String process(final String st, final Audience receiver) {
        if (st == null) {
            return null;
        }
        if (receiver instanceof final Player player) {
            return PlaceholderAPI.setPlaceholders(player, st);
        }
        return PlaceholderAPI.setPlaceholders((Player)null, st);
    }
}
