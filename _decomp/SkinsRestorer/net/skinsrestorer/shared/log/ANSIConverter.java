// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shared.log;

import java.util.EnumMap;
import java.util.Map;

public class ANSIConverter
{
    private static final Map<SRChatColor, String> replacements;
    private static final SRChatColor[] colors;
    
    public static String convertToAnsi(final String minecraftMessage) {
        String result = minecraftMessage;
        for (final SRChatColor color : ANSIConverter.colors) {
            result = result.replaceAll("(?i)" + (Object)color.toString(), ANSIConverter.replacements.getOrDefault(color, ""));
        }
        return result;
    }
    
    static {
        replacements = new EnumMap<SRChatColor, String>(SRChatColor.class);
        colors = SRChatColor.values();
        ANSIConverter.replacements.put(SRChatColor.BLACK, AnsiBuilder.ansi().fg(AnsiBuilder.Color.BLACK).boldOff().toString());
        ANSIConverter.replacements.put(SRChatColor.DARK_BLUE, AnsiBuilder.ansi().fg(AnsiBuilder.Color.BLUE).boldOff().toString());
        ANSIConverter.replacements.put(SRChatColor.DARK_GREEN, AnsiBuilder.ansi().fg(AnsiBuilder.Color.GREEN).boldOff().toString());
        ANSIConverter.replacements.put(SRChatColor.DARK_AQUA, AnsiBuilder.ansi().fg(AnsiBuilder.Color.CYAN).boldOff().toString());
        ANSIConverter.replacements.put(SRChatColor.DARK_RED, AnsiBuilder.ansi().fg(AnsiBuilder.Color.RED).boldOff().toString());
        ANSIConverter.replacements.put(SRChatColor.DARK_PURPLE, AnsiBuilder.ansi().fg(AnsiBuilder.Color.MAGENTA).boldOff().toString());
        ANSIConverter.replacements.put(SRChatColor.GOLD, AnsiBuilder.ansi().fg(AnsiBuilder.Color.YELLOW).boldOff().toString());
        ANSIConverter.replacements.put(SRChatColor.GRAY, AnsiBuilder.ansi().fg(AnsiBuilder.Color.WHITE).boldOff().toString());
        ANSIConverter.replacements.put(SRChatColor.DARK_GRAY, AnsiBuilder.ansi().fg(AnsiBuilder.Color.BLACK).bold().toString());
        ANSIConverter.replacements.put(SRChatColor.BLUE, AnsiBuilder.ansi().fg(AnsiBuilder.Color.BLUE).bold().toString());
        ANSIConverter.replacements.put(SRChatColor.GREEN, AnsiBuilder.ansi().fg(AnsiBuilder.Color.GREEN).bold().toString());
        ANSIConverter.replacements.put(SRChatColor.AQUA, AnsiBuilder.ansi().fg(AnsiBuilder.Color.CYAN).bold().toString());
        ANSIConverter.replacements.put(SRChatColor.RED, AnsiBuilder.ansi().fg(AnsiBuilder.Color.RED).bold().toString());
        ANSIConverter.replacements.put(SRChatColor.LIGHT_PURPLE, AnsiBuilder.ansi().fg(AnsiBuilder.Color.MAGENTA).bold().toString());
        ANSIConverter.replacements.put(SRChatColor.YELLOW, AnsiBuilder.ansi().fg(AnsiBuilder.Color.YELLOW).bold().toString());
        ANSIConverter.replacements.put(SRChatColor.WHITE, AnsiBuilder.ansi().fg(AnsiBuilder.Color.WHITE).bold().toString());
        ANSIConverter.replacements.put(SRChatColor.MAGIC, AnsiBuilder.ansi().a(AnsiBuilder.Attribute.BLINK_SLOW).toString());
        ANSIConverter.replacements.put(SRChatColor.BOLD, AnsiBuilder.ansi().a(AnsiBuilder.Attribute.UNDERLINE_DOUBLE).toString());
        ANSIConverter.replacements.put(SRChatColor.STRIKETHROUGH, AnsiBuilder.ansi().a(AnsiBuilder.Attribute.STRIKETHROUGH_ON).toString());
        ANSIConverter.replacements.put(SRChatColor.UNDERLINE, AnsiBuilder.ansi().a(AnsiBuilder.Attribute.UNDERLINE).toString());
        ANSIConverter.replacements.put(SRChatColor.ITALIC, AnsiBuilder.ansi().a(AnsiBuilder.Attribute.ITALIC).toString());
        ANSIConverter.replacements.put(SRChatColor.RESET, AnsiBuilder.ansi().a(AnsiBuilder.Attribute.RESET).fg(AnsiBuilder.Color.DEFAULT).toString());
    }
}
