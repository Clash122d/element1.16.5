// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xconomy.utils;

import java.util.regex.Matcher;
import net.md_5.bungee.api.ChatColor;
import me.yic.xconomy.info.MCVersion;
import java.util.regex.Pattern;

public class RGBColor
{
    private static final Pattern pattern;
    
    public static String translateHexColorCodes(String message) {
        if (MCVersion.hexsupport) {
            for (Matcher matcher = RGBColor.pattern.matcher(message); matcher.find(); matcher = RGBColor.pattern.matcher(message)) {
                final String color = message.substring(matcher.start(), matcher.start() + 7);
                message = message.replace(color, "" + ChatColor.of(color));
            }
        }
        return message;
    }
    
    static {
        pattern = Pattern.compile("#([a-fA-F0-9]{6})");
    }
}
