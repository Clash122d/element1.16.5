// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.elementtpcooldown.utils;

import lombok.Generated;
import org.bukkit.ChatColor;

public final class ColorUtils
{
    public static String translateHexColorCodes(final String message) {
        final StringBuilder translatedMessage = new StringBuilder();
        final char[] b = message.toCharArray();
        for (int i = 0; i < b.length; ++i) {
            if (i + 7 < b.length && b[i] == '&' && b[i + 1] == '#' && isHexCode(b, i + 2)) {
                translatedMessage.append(convertHexToColorCode(message.substring(i + 2, i + 8)));
                i += 7;
            }
            else {
                translatedMessage.append(b[i]);
            }
        }
        return ChatColor.translateAlternateColorCodes('&', translatedMessage.toString());
    }
    
    private static boolean isHexCode(final char[] b, final int start) {
        for (int i = 0; i < 6; ++i) {
            if (!isHexDigit(b[start + i])) {
                return false;
            }
        }
        return true;
    }
    
    private static boolean isHexDigit(final char c) {
        return (c >= '0' && c <= '9') || (c >= 'A' && c <= 'F') || (c >= 'a' && c <= 'f');
    }
    
    private static String convertHexToColorCode(final String hex) {
        final StringBuilder colorCode = new StringBuilder("§x");
        for (final char c : hex.toCharArray()) {
            colorCode.append('§').append(c);
        }
        return colorCode.toString();
    }
    
    @Generated
    private ColorUtils() {
        throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
    }
}
