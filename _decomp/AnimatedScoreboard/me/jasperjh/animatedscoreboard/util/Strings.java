// 
// Decompiled by Procyon v0.6.0
// 

package me.jasperjh.animatedscoreboard.util;

import java.util.regex.Matcher;
import java.util.logging.Level;
import me.jasperjh.animatedscoreboard.AnimatedScoreboard;
import me.jasperjh.animatedscoreboard.enums.PatternType;
import me.jasperjh.animatedscoreboard.enums.MinecraftVersion;
import me.jasperjh.animatedscoreboard.objects.ServerVersion;
import net.md_5.bungee.api.ChatColor;
import java.util.Arrays;

public class Strings
{
    public static String spaces(final int number) {
        final char[] text = new char[number];
        Arrays.fill(text, ' ');
        return new String(text);
    }
    
    public static boolean isColor(final ChatColor chatColor) {
        return !isFormat(chatColor);
    }
    
    public static boolean isFormat(final ChatColor chatColor) {
        return chatColor.equals((Object)ChatColor.BOLD) || chatColor.equals((Object)ChatColor.ITALIC) || chatColor.equals((Object)ChatColor.STRIKETHROUGH) || chatColor.equals((Object)ChatColor.UNDERLINE) || chatColor.equals((Object)ChatColor.MAGIC);
    }
    
    public static String parseColors(final String text) {
        if (!ServerVersion.current().isNewerThanOrEqualTo(MinecraftVersion.v1_16)) {
            return ChatColor.translateAlternateColorCodes('&', text);
        }
        final Matcher matcher = PatternType.HEX_COLOR.getMatcher(ChatColor.translateAlternateColorCodes('&', text));
        final StringBuffer buf = new StringBuffer(text.length());
        while (matcher.find()) {
            final String colorFormat = matcher.group(1);
            ChatColor color = null;
            try {
                color = ChatColor.of(colorFormat);
            }
            catch (final IllegalArgumentException e) {
                AnimatedScoreboard.getInstance().log(Level.SEVERE, "Cannot resolve colors for line {0} and color {1}!", text, colorFormat);
            }
            matcher.appendReplacement(buf, (color == null) ? colorFormat : color.toString());
        }
        return matcher.appendTail(buf).toString();
    }
}
