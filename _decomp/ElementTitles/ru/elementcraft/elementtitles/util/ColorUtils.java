// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.elementtitles.util;

import lombok.Generated;
import org.bukkit.ChatColor;

public final class ColorUtils
{
    public static String color(final String input) {
        return ChatColor.translateAlternateColorCodes('&', input);
    }
    
    @Generated
    private ColorUtils() {
        throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
    }
}
