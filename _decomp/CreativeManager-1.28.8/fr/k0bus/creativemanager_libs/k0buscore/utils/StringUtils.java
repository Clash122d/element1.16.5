// 
// Decompiled by Procyon v0.6.0
// 

package fr.k0bus.creativemanager_libs.k0buscore.utils;

import java.util.regex.Matcher;
import net.md_5.bungee.api.ChatColor;
import java.util.regex.Pattern;

public class StringUtils
{
    private static final Pattern HEX_PATTERN;
    
    public static String translateColor(final String s) {
        if (VersionUtils.getMCVersion() < 16) {
            return ChatColor.translateAlternateColorCodes('&', s);
        }
        final Matcher matcher = StringUtils.HEX_PATTERN.matcher(s);
        final StringBuffer buffer = new StringBuffer();
        while (matcher.find()) {
            matcher.appendReplacement(buffer, ChatColor.of("#" + matcher.group(1)).toString());
        }
        return ChatColor.translateAlternateColorCodes('&', matcher.appendTail(buffer).toString());
    }
    
    public static String proper(String str) {
        str = str.replace("_", " ");
        final String[] strings = str.split(" ");
        final StringBuilder finalString = new StringBuilder();
        for (String s : strings) {
            s = s.substring(0, 1).toUpperCase() + s.substring(1).toLowerCase();
            if (!finalString.toString().equals("")) {
                finalString.append(" ");
            }
            finalString.append(s);
        }
        return finalString.toString();
    }
    
    static {
        HEX_PATTERN = Pattern.compile("&#(\\w{5}[0-9a-f])");
    }
}
