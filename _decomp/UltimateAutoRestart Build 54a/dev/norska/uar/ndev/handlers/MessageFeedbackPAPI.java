// 
// Decompiled by Procyon v0.6.0
// 

package dev.norska.uar.ndev.handlers;

import me.clip.placeholderapi.PlaceholderAPI;
import org.bukkit.entity.Player;

public class MessageFeedbackPAPI
{
    public static String replacePlaceholders(final Player p, final String string) {
        return PlaceholderAPI.setPlaceholders(p, string);
    }
}
