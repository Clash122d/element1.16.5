// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.api.util;

import java.io.Writer;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.logging.LogRecord;
import java.text.SimpleDateFormat;
import java.util.Collection;
import com.google.common.collect.Collections2;
import com.google.common.collect.Maps;
import clib.net.kyori.adventure.text.format.NamedTextColor;
import clib.net.kyori.adventure.text.format.Style;
import clib.net.kyori.adventure.text.minimessage.tag.Tag;
import java.util.Arrays;
import clib.net.kyori.adventure.text.format.TextDecoration;
import clib.net.kyori.adventure.text.minimessage.tag.resolver.TagResolver;
import net.citizensnpcs.api.npc.NPC;
import java.util.Iterator;
import org.bukkit.OfflinePlayer;
import org.bukkit.entity.Player;
import org.bukkit.command.CommandSender;
import clib.net.kyori.adventure.platform.bukkit.BukkitComponentSerializer;
import clib.net.kyori.adventure.platform.bukkit.MinecraftComponentSerializer;
import java.util.function.Supplier;
import java.util.logging.Level;
import java.util.regex.Matcher;
import org.bukkit.ChatColor;
import java.io.IOException;
import java.util.logging.Handler;
import java.util.logging.Formatter;
import java.util.logging.FileHandler;
import net.citizensnpcs.api.CitizensAPI;
import org.bukkit.Bukkit;
import java.io.File;
import com.google.common.base.Joiner;
import clib.net.kyori.adventure.text.minimessage.MiniMessage;
import java.util.logging.Logger;
import java.util.Map;
import com.google.common.base.Splitter;
import java.util.regex.Pattern;
import clib.net.kyori.adventure.platform.bukkit.BukkitAudiences;

public class Messaging
{
    private static BukkitAudiences AUDIENCES;
    private static final Pattern CHAT_NEWLINE;
    private static final Splitter CHAT_NEWLINE_SPLITTER;
    private static final Map<String, String> COLORCODE_CONVERTER;
    private static boolean DEBUG;
    private static Logger DEBUG_LOGGER;
    private static String ERROR_COLOUR;
    private static final Pattern ERROR_MATCHER;
    private static Pattern HEX_CODE_MATCHER;
    private static Pattern HEX_MATCHER;
    private static String HIGHLIGHT_COLOUR;
    private static final Pattern HIGHLIGHT_MATCHER;
    private static final Pattern LEGACY_COLORCODE_MATCHER;
    private static Logger LOGGER;
    private static String MESSAGE_COLOUR;
    private static MiniMessage MINIMESSAGE;
    private static Pattern MINIMESSAGE_COLORCODE_MATCHER;
    private static final Joiner SPACE;
    private static final Pattern TRANSLATION_MATCHER;
    
    public static void configure(final File debugFile, final boolean debug, final String messageColour, final String highlightColour, final String errorColour) {
        Messaging.DEBUG = debug;
        Messaging.MESSAGE_COLOUR = messageColour.replace("<a>", "<green>");
        Messaging.HIGHLIGHT_COLOUR = highlightColour.replace("<e>", "yellow").replace("<yellow>", "yellow");
        Messaging.ERROR_COLOUR = errorColour.replace("<c>", "<red>");
        if (Bukkit.getLogger() != null) {
            Messaging.LOGGER = Bukkit.getLogger();
            Messaging.DEBUG_LOGGER = Messaging.LOGGER;
        }
        if (CitizensAPI.getPlugin() != null) {
            try {
                Messaging.AUDIENCES = BukkitAudiences.create(CitizensAPI.getPlugin());
            }
            catch (final Exception e) {
                if (isDebugging()) {
                    e.printStackTrace();
                }
                else {
                    log("Unable to load Adventure, chat components will not work");
                }
            }
        }
        if (debugFile != null) {
            Messaging.DEBUG_LOGGER = Logger.getLogger("CitizensDebug");
            try {
                final FileHandler fh = new FileHandler(debugFile.getAbsolutePath(), true);
                fh.setFormatter(new DebugFormatter());
                Messaging.DEBUG_LOGGER.setUseParentHandlers(false);
                Messaging.DEBUG_LOGGER.addHandler(fh);
            }
            catch (final SecurityException e2) {
                e2.printStackTrace();
            }
            catch (final IOException e3) {
                e3.printStackTrace();
            }
        }
    }
    
    private static String convertLegacyCodes(String message) {
        if (message == null) {
            return null;
        }
        message = ChatColor.translateAlternateColorCodes('&', message);
        Matcher m = Messaging.HEX_MATCHER.matcher(message);
        StringBuffer sb = new StringBuffer();
        while (m.find()) {
            m.appendReplacement(sb, "<#$1$2$3$4$5$6>");
        }
        m.appendTail(sb);
        m = Messaging.HEX_CODE_MATCHER.matcher(sb.toString());
        sb = new StringBuffer();
        while (m.find()) {
            m.appendReplacement(sb, "<$1>");
        }
        m.appendTail(sb);
        m = Messaging.LEGACY_COLORCODE_MATCHER.matcher(sb.toString());
        sb = new StringBuffer();
        while (m.find()) {
            m.appendReplacement(sb, Messaging.COLORCODE_CONVERTER.get((m.group(1) == null) ? m.group(2).toLowerCase() : m.group(1).toLowerCase()));
        }
        m.appendTail(sb);
        return Messaging.MINIMESSAGE_COLORCODE_MATCHER.matcher(sb.toString()).replaceAll("$0<csr>");
    }
    
    public static void debug(final Object... msg) {
        if (isDebugging()) {
            Messaging.DEBUG_LOGGER.log(Level.INFO, "[Citizens] " + Messaging.SPACE.join(msg));
        }
    }
    
    public static void idebug(final Supplier<String> msg) {
        if (isDebugging()) {
            Messaging.DEBUG_LOGGER.log(Level.INFO, "[Citizens] " + msg.get());
        }
    }
    
    public static boolean isDebugging() {
        return Messaging.DEBUG;
    }
    
    private static void log(final Level level, final Object... msg) {
        Messaging.LOGGER.log(level, "[Citizens] " + Messaging.SPACE.join(msg));
    }
    
    public static void log(final Object... msg) {
        log(Level.INFO, msg);
    }
    
    public static void logTr(final String key, final Object... msg) {
        log(Level.INFO, Translator.translate(key, msg));
    }
    
    public static Object minecraftComponentFromRawMessage(final String raw) {
        if (Messaging.AUDIENCES != null && Messaging.MINIMESSAGE != null) {
            return MinecraftComponentSerializer.get().serialize(Messaging.MINIMESSAGE.deserialize((Object)convertLegacyCodes(raw)));
        }
        return null;
    }
    
    public static String parseComponents(final String raw) {
        if (Messaging.AUDIENCES != null && Messaging.MINIMESSAGE != null) {
            return BukkitComponentSerializer.legacy().serialize(Messaging.MINIMESSAGE.deserialize((Object)convertLegacyCodes(raw)));
        }
        return convertLegacyCodes(raw);
    }
    
    private static String prettify(String message) {
        final String trimmed = message.trim();
        String messageColour = Messaging.MESSAGE_COLOUR;
        if (!trimmed.isEmpty()) {
            if (trimmed.charAt(0) == '§') {
                final ChatColor test = ChatColor.getByChar(trimmed.substring(1, 2));
                if (test == null) {
                    message = messageColour + message;
                }
                else {
                    messageColour = test.toString();
                }
            }
            else {
                message = messageColour + message;
            }
        }
        message = Messaging.CHAT_NEWLINE.matcher(message).replaceAll("<reset><br>]]");
        message = Messaging.HIGHLIGHT_MATCHER.matcher(message).replaceAll("<" + Messaging.HIGHLIGHT_COLOUR + ">");
        message = Messaging.ERROR_MATCHER.matcher(message).replaceAll(Messaging.ERROR_COLOUR);
        return message.replace("]]", Messaging.MESSAGE_COLOUR);
    }
    
    public static void send(final CommandSender sender, final Object... msg) {
        sendMessageTo(sender, Messaging.SPACE.join(msg), true);
    }
    
    public static void sendColorless(final CommandSender sender, final Object... msg) {
        sendMessageTo(sender, Messaging.SPACE.join(msg), false);
    }
    
    public static void sendError(final CommandSender sender, final Object... msg) {
        send(sender, Messaging.ERROR_COLOUR + Messaging.SPACE.join(msg));
    }
    
    public static void sendErrorTr(final CommandSender sender, final String key, final Object... msg) {
        send(sender, Messaging.ERROR_COLOUR + Translator.translate(key, msg));
    }
    
    private static void sendMessageTo(final CommandSender sender, String rawMessage, final boolean messageColor) {
        if (sender instanceof Player) {
            rawMessage = Placeholders.replace(rawMessage, (OfflinePlayer)sender);
        }
        for (String message : Messaging.CHAT_NEWLINE_SPLITTER.split((CharSequence)rawMessage)) {
            if (messageColor) {
                message = prettify(message);
            }
            if (Messaging.AUDIENCES != null) {
                Messaging.AUDIENCES.sender(sender).sendMessage(Messaging.MINIMESSAGE.deserialize((Object)convertLegacyCodes(message)));
            }
            else {
                sender.sendMessage(convertLegacyCodes(rawMessage));
            }
        }
    }
    
    public static void sendTr(final CommandSender sender, final String key, final Object... msg) {
        sendMessageTo(sender, Translator.translate(key, msg), true);
    }
    
    public static void sendTrColorless(final CommandSender sender, final String key, final Object... msg) {
        sendMessageTo(sender, Translator.translate(key, msg), false);
    }
    
    public static void sendWithNPC(final CommandSender sender, final Object msg, final NPC npc) {
        sendMessageTo(sender, Placeholders.replace(msg.toString(), sender, npc), true);
    }
    
    public static void sendWithNPCColorless(final CommandSender sender, final Object msg, final NPC npc) {
        sendMessageTo(sender, Placeholders.replace(msg.toString(), sender, npc), false);
    }
    
    public static void severe(final Object... messages) {
        log(Level.SEVERE, messages);
    }
    
    public static void severeTr(final String key, final Object... messages) {
        log(Level.SEVERE, Translator.translate(key, messages));
    }
    
    public static String tr(final String key, final Object... messages) {
        return prettify(Translator.translate(key, messages));
    }
    
    public static String tryTranslate(final Object possible) {
        if (possible == null) {
            return "";
        }
        final String message = possible.toString();
        return Messaging.TRANSLATION_MATCHER.matcher(message).find() ? tr(message, new Object[0]) : message;
    }
    
    static {
        CHAT_NEWLINE = Pattern.compile("<br>|\\n", 8);
        CHAT_NEWLINE_SPLITTER = Splitter.on(Messaging.CHAT_NEWLINE);
        COLORCODE_CONVERTER = Maps.newHashMap();
        Messaging.DEBUG = false;
        Messaging.ERROR_COLOUR = "<red>";
        ERROR_MATCHER = Pattern.compile("{{", 16);
        Messaging.HEX_CODE_MATCHER = Pattern.compile("&(#[0-9a-f][0-9a-f][0-9a-f][0-9a-f][0-9a-f][0-9a-f])", 2);
        Messaging.HEX_MATCHER = Pattern.compile("&x&([0-9a-f])&([0-9a-f])&([0-9a-f])&([0-9a-f])&([0-9a-f])&([0-9a-f])".replace('&', '§'), 2);
        Messaging.HIGHLIGHT_COLOUR = "yellow";
        HIGHLIGHT_MATCHER = Pattern.compile("[[", 16);
        LEGACY_COLORCODE_MATCHER = Pattern.compile("§([0-9a-r])|<([0-9a-f])>", 2);
        Messaging.LOGGER = Logger.getLogger("Citizens");
        Messaging.MESSAGE_COLOUR = "<green>";
        SPACE = Joiner.on(" ").useForNull("null");
        TRANSLATION_MATCHER = Pattern.compile("^[a-zA-Z0-9]+\\.[a-zA-Z0-9]+\\.[a-zA-Z0-9.]+");
        Messaging.COLORCODE_CONVERTER.put("0", "<black>");
        Messaging.COLORCODE_CONVERTER.put("1", "<dark_blue>");
        Messaging.COLORCODE_CONVERTER.put("2", "<dark_green>");
        Messaging.COLORCODE_CONVERTER.put("3", "<dark_aqua>");
        Messaging.COLORCODE_CONVERTER.put("4", "<dark_red>");
        Messaging.COLORCODE_CONVERTER.put("5", "<dark_purple>");
        Messaging.COLORCODE_CONVERTER.put("6", "<gold>");
        Messaging.COLORCODE_CONVERTER.put("7", "<gray>");
        Messaging.COLORCODE_CONVERTER.put("8", "<dark_gray>");
        Messaging.COLORCODE_CONVERTER.put("9", "<blue>");
        Messaging.COLORCODE_CONVERTER.put("a", "<green>");
        Messaging.COLORCODE_CONVERTER.put("b", "<aqua>");
        Messaging.COLORCODE_CONVERTER.put("c", "<red>");
        Messaging.COLORCODE_CONVERTER.put("d", "<light_purple>");
        Messaging.COLORCODE_CONVERTER.put("e", "<yellow>");
        Messaging.COLORCODE_CONVERTER.put("f", "<white>");
        Messaging.COLORCODE_CONVERTER.put("m", "<st>");
        Messaging.COLORCODE_CONVERTER.put("n", "<u>");
        Messaging.COLORCODE_CONVERTER.put("k", "<obf>");
        Messaging.COLORCODE_CONVERTER.put("o", "<i>");
        Messaging.COLORCODE_CONVERTER.put("l", "<b>");
        Messaging.COLORCODE_CONVERTER.put("r", "<reset>");
        try {
            Messaging.MINIMESSAGE_COLORCODE_MATCHER = Pattern.compile(Joiner.on('|').join((Iterable)Collections2.transform((Collection)NamedTextColor.NAMES.values(), c -> '<' + c.toString() + '>')) + "|<#[a-f\\d]{6}>", 2);
            Messaging.MINIMESSAGE = MiniMessage.builder().editTags(t -> t.resolver((TagResolver)TagResolver.resolver("csr", Tag.styling(s -> Arrays.stream(TextDecoration.values()).forEach(td -> s.decoration(td, false)))))).build();
        }
        catch (final Throwable t) {}
    }
    
    private static class DebugFormatter extends Formatter
    {
        private final SimpleDateFormat date;
        
        private DebugFormatter() {
            this.date = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss ");
        }
        
        @Override
        public String format(final LogRecord rec) {
            final Throwable exception = rec.getThrown();
            String out = this.date.format(rec.getMillis());
            out = out + "[" + rec.getLevel().getName().toUpperCase() + "] ";
            out = out + rec.getMessage() + '\n';
            if (exception != null) {
                final StringWriter writer = new StringWriter();
                exception.printStackTrace(new PrintWriter(writer));
                return out + writer;
            }
            return out;
        }
    }
}
