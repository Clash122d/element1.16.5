// 
// Decompiled by Procyon v0.6.0
// 

package dev.lone.LoneLibs.chat;

import java.util.EnumMap;
import java.util.regex.Matcher;
import java.awt.Color;
import org.fusesource.jansi.Ansi;
import java.util.logging.Level;
import org.bukkit.Bukkit;
import java.util.logging.Logger;
import java.util.regex.Pattern;
import org.bukkit.ChatColor;
import java.util.Map;

public class ColorLog
{
    private static final Map<ChatColor, String> BUKKIT_COLORS_TO_ANSI;
    private static final ChatColor[] BUKKIT_CHAT_COLORS;
    private static final String PATTERN_HEX_STRING = "\u001b[38;2;%d;%d;%dm";
    private static final Pattern PATTERN_HEX_TRANSLATE;
    private Logger logger;
    private String prefix;
    
    public ColorLog() {
        this("");
    }
    
    public ColorLog(final String prefix) {
        this.prefix = applyColors(prefix);
        if (Bukkit.getServer() == null) {
            this.logger = Logger.getGlobal();
        }
        else {
            this.logger = Bukkit.getLogger();
        }
    }
    
    public ColorLog(final String prefix, final Logger logger) {
        this.prefix = applyColors(prefix);
        this.logger = logger;
    }
    
    public void setPrefix(final String prefix) {
        this.prefix = applyColors(prefix);
    }
    
    public void setLogger(final Logger logger) {
        this.logger = logger;
    }
    
    public void log(final Level level, final String message) {
        this.logger.log(level, this.prefix + applyColors(message));
    }
    
    public void log(final Level level, final String message, final Throwable e) {
        this.logger.log(level, this.prefix + applyColors(message), e);
    }
    
    private static String applyColors(String string) {
        if (!string.isEmpty()) {
            string = ChatColor.translateAlternateColorCodes('&', string);
            String result = convertHexColors(string);
            for (final ChatColor color : ColorLog.BUKKIT_CHAT_COLORS) {
                result = result.replaceAll("(?i)" + color.toString(), ColorLog.BUKKIT_COLORS_TO_ANSI.getOrDefault(color, ""));
            }
            return result + Ansi.ansi().reset().toString();
        }
        return string;
    }
    
    private static String convertHexColors(final String input) {
        final Matcher matcher = ColorLog.PATTERN_HEX_TRANSLATE.matcher(input);
        final StringBuffer buffer = new StringBuffer();
        while (matcher.find()) {
            final String s = matcher.group().replace("§", "").replace('x', '#');
            final Color color = Color.decode(s);
            final int red = color.getRed();
            final int blue = color.getBlue();
            final int green = color.getGreen();
            final String replacement = String.format("\u001b[38;2;%d;%d;%dm", red, green, blue);
            matcher.appendReplacement(buffer, replacement);
        }
        matcher.appendTail(buffer);
        return buffer.toString();
    }
    
    static {
        (BUKKIT_COLORS_TO_ANSI = new EnumMap<ChatColor, String>(ChatColor.class)).put(ChatColor.BLACK, Ansi.ansi().a(Ansi.Attribute.RESET).fg(Ansi.Color.BLACK).boldOff().toString());
        ColorLog.BUKKIT_COLORS_TO_ANSI.put(ChatColor.DARK_BLUE, Ansi.ansi().a(Ansi.Attribute.RESET).fg(Ansi.Color.BLUE).boldOff().toString());
        ColorLog.BUKKIT_COLORS_TO_ANSI.put(ChatColor.DARK_GREEN, Ansi.ansi().a(Ansi.Attribute.RESET).fg(Ansi.Color.GREEN).boldOff().toString());
        ColorLog.BUKKIT_COLORS_TO_ANSI.put(ChatColor.DARK_AQUA, Ansi.ansi().a(Ansi.Attribute.RESET).fg(Ansi.Color.CYAN).boldOff().toString());
        ColorLog.BUKKIT_COLORS_TO_ANSI.put(ChatColor.DARK_RED, Ansi.ansi().a(Ansi.Attribute.RESET).fg(Ansi.Color.RED).boldOff().toString());
        ColorLog.BUKKIT_COLORS_TO_ANSI.put(ChatColor.DARK_PURPLE, Ansi.ansi().a(Ansi.Attribute.RESET).fg(Ansi.Color.MAGENTA).boldOff().toString());
        ColorLog.BUKKIT_COLORS_TO_ANSI.put(ChatColor.GOLD, Ansi.ansi().a(Ansi.Attribute.RESET).fg(Ansi.Color.YELLOW).boldOff().toString());
        ColorLog.BUKKIT_COLORS_TO_ANSI.put(ChatColor.GRAY, Ansi.ansi().a(Ansi.Attribute.RESET).fg(Ansi.Color.WHITE).boldOff().toString());
        ColorLog.BUKKIT_COLORS_TO_ANSI.put(ChatColor.DARK_GRAY, Ansi.ansi().a(Ansi.Attribute.RESET).fg(Ansi.Color.BLACK).bold().toString());
        ColorLog.BUKKIT_COLORS_TO_ANSI.put(ChatColor.BLUE, Ansi.ansi().a(Ansi.Attribute.RESET).fg(Ansi.Color.BLUE).bold().toString());
        ColorLog.BUKKIT_COLORS_TO_ANSI.put(ChatColor.GREEN, Ansi.ansi().a(Ansi.Attribute.RESET).fg(Ansi.Color.GREEN).bold().toString());
        ColorLog.BUKKIT_COLORS_TO_ANSI.put(ChatColor.AQUA, Ansi.ansi().a(Ansi.Attribute.RESET).fg(Ansi.Color.CYAN).bold().toString());
        ColorLog.BUKKIT_COLORS_TO_ANSI.put(ChatColor.RED, Ansi.ansi().a(Ansi.Attribute.RESET).fg(Ansi.Color.RED).bold().toString());
        ColorLog.BUKKIT_COLORS_TO_ANSI.put(ChatColor.LIGHT_PURPLE, Ansi.ansi().a(Ansi.Attribute.RESET).fg(Ansi.Color.MAGENTA).bold().toString());
        ColorLog.BUKKIT_COLORS_TO_ANSI.put(ChatColor.YELLOW, Ansi.ansi().a(Ansi.Attribute.RESET).fg(Ansi.Color.YELLOW).bold().toString());
        ColorLog.BUKKIT_COLORS_TO_ANSI.put(ChatColor.WHITE, Ansi.ansi().a(Ansi.Attribute.RESET).fg(Ansi.Color.WHITE).bold().toString());
        ColorLog.BUKKIT_COLORS_TO_ANSI.put(ChatColor.MAGIC, Ansi.ansi().a(Ansi.Attribute.BLINK_SLOW).toString());
        ColorLog.BUKKIT_COLORS_TO_ANSI.put(ChatColor.BOLD, Ansi.ansi().a(Ansi.Attribute.UNDERLINE_DOUBLE).toString());
        ColorLog.BUKKIT_COLORS_TO_ANSI.put(ChatColor.STRIKETHROUGH, Ansi.ansi().a(Ansi.Attribute.STRIKETHROUGH_ON).toString());
        ColorLog.BUKKIT_COLORS_TO_ANSI.put(ChatColor.UNDERLINE, Ansi.ansi().a(Ansi.Attribute.UNDERLINE).toString());
        ColorLog.BUKKIT_COLORS_TO_ANSI.put(ChatColor.ITALIC, Ansi.ansi().a(Ansi.Attribute.ITALIC).toString());
        ColorLog.BUKKIT_COLORS_TO_ANSI.put(ChatColor.RESET, Ansi.ansi().a(Ansi.Attribute.RESET).toString());
        BUKKIT_CHAT_COLORS = ChatColor.values();
        PATTERN_HEX_TRANSLATE = Pattern.compile("§x(§[A-F0-9]){6}", 2);
    }
}
