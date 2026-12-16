// 
// Decompiled by Procyon v0.6.0
// 

package me.element.customdeathmessages.other;

import java.util.regex.Matcher;
import net.md_5.bungee.api.ChatColor;
import me.element.customdeathmessages.enums.VersionEnums;
import me.element.customdeathmessages.CustomDeathMessages;
import java.util.regex.Pattern;

public class HexChat
{
    private static final Pattern HEX_PATTERN;
    private static final char COLOR_CHAR = '§';
    
    public static String translateHexCodes(final String message, final CustomDeathMessages plugin) {
        return translate(HexChat.HEX_PATTERN, message, plugin);
    }
    
    public static String translateHexCodes(final String startTag, final String endTag, final String message, final CustomDeathMessages plugin) {
        final Pattern hexPattern = Pattern.compile(startTag + "([a-f0-9]{6})" + endTag);
        return translate(hexPattern, message, plugin);
    }
    
    private static String translate(final Pattern hex, final String message, final CustomDeathMessages plugin) {
        if (plugin.getServerVersion().getVersionInt() >= VersionEnums.VERSION_116.getVersionInt()) {
            final Matcher matcher = hex.matcher(message);
            final StringBuffer buffer = new StringBuffer(message.length() + 32);
            while (matcher.find()) {
                final String group = matcher.group(1);
                matcher.appendReplacement(buffer, "§x§" + group.charAt(0) + "§" + group.charAt(1) + "§" + group.charAt(2) + "§" + group.charAt(3) + "§" + group.charAt(4) + "§" + group.charAt(5));
            }
            return ChatColor.translateAlternateColorCodes('&', matcher.appendTail(buffer).toString());
        }
        return ChatColor.translateAlternateColorCodes('&', message);
    }
    
    static {
        HEX_PATTERN = Pattern.compile("&#([A-Fa-f0-9]{6})");
    }
}
