// 
// Decompiled by Procyon v0.6.0
// 

package me.jet315.antiafkpro.utils;

import java.util.regex.Matcher;
import org.bukkit.ChatColor;
import java.util.regex.Pattern;

public class Utils
{
    public static String translateColorCodes(String replace) {
        final Pattern compile = Pattern.compile("#[a-fA-F0-9]{6}");
        for (Matcher matcher = compile.matcher(replace); matcher.find(); matcher = compile.matcher(replace)) {
            final String substring = replace.substring(matcher.start(), matcher.end());
            final char[] charArray = substring.replace('#', 'x').toCharArray();
            final StringBuilder sb = new StringBuilder("");
            final char[] array = charArray;
            for (int length = array.length, i = 0; i < length; ++i) {
                sb.append("&" + array[i]);
            }
            replace = replace.replace(substring, sb.toString());
        }
        return ChatColor.translateAlternateColorCodes('&', replace);
    }
}
