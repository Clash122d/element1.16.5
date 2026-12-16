// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.api.util.logger;

import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.function.Function;
import java.util.Arrays;
import java.util.logging.Formatter;
import de.Keyle.MyPet.api.util.LogFormat;
import java.io.IOException;
import java.io.File;
import de.Keyle.MyPet.MyPetApi;
import java.util.logging.Handler;
import de.Keyle.MyPet.api.Configuration;
import java.util.Iterator;
import java.util.logging.Level;
import java.util.logging.LogRecord;
import java.lang.reflect.Field;
import de.Keyle.MyPet.api.util.ReflectionUtil;
import org.fusesource.jansi.Ansi;
import java.util.HashMap;
import org.bukkit.plugin.Plugin;
import java.util.logging.FileHandler;
import org.bukkit.ChatColor;
import java.util.Map;
import org.bukkit.plugin.PluginLogger;

public class MyPetLogger extends PluginLogger
{
    protected boolean debugSetup;
    private final Map<ChatColor, String> replacements;
    private static FileHandler debugLogFileHandler;
    private static boolean AnsiSupported;
    
    public MyPetLogger(final Plugin context) {
        super(context);
        this.debugSetup = false;
        this.replacements = new HashMap<ChatColor, String>();
        try {
            if (Ansi.isEnabled()) {
                this.registerStyles();
            }
        }
        catch (final NoClassDefFoundError e) {
            MyPetLogger.AnsiSupported = false;
        }
        final String prefix = context.getDescription().getPrefix();
        String pluginName = (prefix != null) ? ("[" + ChatColor.DARK_GREEN + prefix + ChatColor.RESET + "] ") : ("[" + ChatColor.DARK_GREEN + context.getDescription().getName() + ChatColor.RESET + "] ");
        if (MyPetLogger.AnsiSupported) {
            pluginName = this.applyStyles(pluginName);
        }
        try {
            final Field logger = ReflectionUtil.getField(PluginLogger.class, "pluginName");
            logger.set(this, pluginName);
        }
        catch (final IllegalAccessException e2) {
            e2.printStackTrace();
        }
    }
    
    public void log(final LogRecord logRecord) {
        if (!this.debugSetup) {
            this.setupDebugLogger();
            this.debugSetup = true;
        }
        String message = logRecord.getMessage();
        if (message != null) {
            if (logRecord.getLevel() == Level.WARNING || logRecord.getLevel() == Level.SEVERE) {
                message = ChatColor.RED + message;
            }
            if (MyPetLogger.AnsiSupported) {
                message = this.applyStyles(message);
            }
            logRecord.setMessage(message);
        }
        super.log(logRecord);
    }
    
    public String applyStyles(String message) {
        for (final ChatColor color : this.replacements.keySet()) {
            if (this.replacements.containsKey(color)) {
                message = message.replaceAll("(?i)" + color.toString(), this.replacements.get(color));
            }
            else {
                message = message.replaceAll("(?i)" + color.toString(), "");
            }
        }
        return message + Ansi.ansi().reset().toString();
    }
    
    public void updateDebugLoggerLogLevel() {
        if (MyPetLogger.debugLogFileHandler != null) {
            Level level;
            try {
                level = Level.parse(Configuration.Log.LEVEL);
            }
            catch (final IllegalArgumentException e) {
                level = Level.OFF;
                this.warning(e.getMessage());
            }
            MyPetLogger.debugLogFileHandler.setLevel(level);
        }
    }
    
    public void disableDebugLogger() {
        for (final Handler h : this.getHandlers()) {
            if (h.toString().equals("MyPet-Debug-Logger-FileHandler")) {
                this.removeHandler(h);
                h.close();
            }
        }
    }
    
    protected boolean setupDebugLogger() {
        if (this.getHandlers().length > 0) {
            final Handler[] handlers = this.getHandlers();
            final int length = handlers.length;
            int i = 0;
            while (i < length) {
                final Handler h = handlers[i];
                if (h.toString().equals("MyPet-Debug-Logger-FileHandler")) {
                    if (Configuration.Log.LEVEL.equalsIgnoreCase("OFF")) {
                        this.removeHandler(h);
                        h.close();
                        return false;
                    }
                    MyPetLogger.debugLogFileHandler = (FileHandler)h;
                    return true;
                }
                else {
                    ++i;
                }
            }
        }
        if (Configuration.Log.LEVEL.equalsIgnoreCase("OFF")) {
            return false;
        }
        if (MyPetLogger.debugLogFileHandler != null) {
            this.addHandler((Handler)MyPetLogger.debugLogFileHandler);
            return true;
        }
        try {
            final File logsFolder = new File(MyPetApi.getPlugin().getDataFolder(), "logs");
            logsFolder.mkdirs();
            final File logFile = new File(logsFolder, File.separator + "MyPet.log");
            final FileHandler fileHandler = new FileHandler(logFile.getAbsolutePath(), true) {
                @Override
                public String toString() {
                    return "MyPet-Debug-Logger-FileHandler";
                }
            };
            Level level;
            try {
                level = Level.parse(Configuration.Log.LEVEL);
            }
            catch (final IllegalArgumentException e) {
                level = Level.OFF;
                this.warning(e.getMessage());
            }
            fileHandler.setLevel(level);
            fileHandler.setFormatter(new LogFormat());
            this.addHandler((Handler)fileHandler);
            MyPetLogger.debugLogFileHandler = fileHandler;
            return true;
        }
        catch (final IOException e2) {
            e2.printStackTrace();
            return false;
        }
    }
    
    private void registerStyles() {
        this.replacements.put(ChatColor.BLACK, Ansi.ansi().a(Ansi.Attribute.RESET).fg(Ansi.Color.BLACK).boldOff().toString());
        this.replacements.put(ChatColor.DARK_BLUE, Ansi.ansi().a(Ansi.Attribute.RESET).fg(Ansi.Color.BLUE).boldOff().toString());
        this.replacements.put(ChatColor.DARK_GREEN, Ansi.ansi().a(Ansi.Attribute.RESET).fg(Ansi.Color.GREEN).boldOff().toString());
        this.replacements.put(ChatColor.DARK_AQUA, Ansi.ansi().a(Ansi.Attribute.RESET).fg(Ansi.Color.CYAN).boldOff().toString());
        this.replacements.put(ChatColor.DARK_RED, Ansi.ansi().a(Ansi.Attribute.RESET).fg(Ansi.Color.RED).boldOff().toString());
        this.replacements.put(ChatColor.DARK_PURPLE, Ansi.ansi().a(Ansi.Attribute.RESET).fg(Ansi.Color.MAGENTA).boldOff().toString());
        this.replacements.put(ChatColor.GOLD, Ansi.ansi().a(Ansi.Attribute.RESET).fg(Ansi.Color.YELLOW).boldOff().toString());
        this.replacements.put(ChatColor.GRAY, Ansi.ansi().a(Ansi.Attribute.RESET).fg(Ansi.Color.WHITE).boldOff().toString());
        this.replacements.put(ChatColor.DARK_GRAY, Ansi.ansi().a(Ansi.Attribute.RESET).fg(Ansi.Color.BLACK).bold().toString());
        this.replacements.put(ChatColor.BLUE, Ansi.ansi().a(Ansi.Attribute.RESET).fg(Ansi.Color.BLUE).bold().toString());
        this.replacements.put(ChatColor.GREEN, Ansi.ansi().a(Ansi.Attribute.RESET).fg(Ansi.Color.GREEN).bold().toString());
        this.replacements.put(ChatColor.AQUA, Ansi.ansi().a(Ansi.Attribute.RESET).fg(Ansi.Color.CYAN).bold().toString());
        this.replacements.put(ChatColor.RED, Ansi.ansi().a(Ansi.Attribute.RESET).fg(Ansi.Color.RED).bold().toString());
        this.replacements.put(ChatColor.LIGHT_PURPLE, Ansi.ansi().a(Ansi.Attribute.RESET).fg(Ansi.Color.MAGENTA).bold().toString());
        this.replacements.put(ChatColor.YELLOW, Ansi.ansi().a(Ansi.Attribute.RESET).fg(Ansi.Color.YELLOW).bold().toString());
        this.replacements.put(ChatColor.WHITE, Ansi.ansi().a(Ansi.Attribute.RESET).fg(Ansi.Color.WHITE).bold().toString());
        this.replacements.put(ChatColor.MAGIC, Ansi.ansi().a(Ansi.Attribute.BLINK_SLOW).toString());
        this.replacements.put(ChatColor.BOLD, Ansi.ansi().a(Ansi.Attribute.UNDERLINE_DOUBLE).toString());
        this.replacements.put(ChatColor.STRIKETHROUGH, Ansi.ansi().a(Ansi.Attribute.STRIKETHROUGH_ON).toString());
        this.replacements.put(ChatColor.UNDERLINE, Ansi.ansi().a(Ansi.Attribute.UNDERLINE).toString());
        this.replacements.put(ChatColor.ITALIC, Ansi.ansi().a(Ansi.Attribute.ITALIC).toString());
        this.replacements.put(ChatColor.RESET, Ansi.ansi().a(Ansi.Attribute.RESET).toString());
    }
    
    public void info(final Object... params) {
        this.info((String)Arrays.stream(params).map((Function<? super Object, ?>)String::valueOf).collect((Collector<? super Object, ?, String>)Collectors.joining(" ")));
    }
    
    public void warning(final Object... params) {
        this.warning((String)Arrays.stream(params).map((Function<? super Object, ?>)String::valueOf).collect((Collector<? super Object, ?, String>)Collectors.joining(" ")));
    }
    
    public void severe(final Object... params) {
        this.severe((String)Arrays.stream(params).map((Function<? super Object, ?>)String::valueOf).collect((Collector<? super Object, ?, String>)Collectors.joining(" ")));
    }
    
    public void config(final Object... params) {
        this.config((String)Arrays.stream(params).map((Function<? super Object, ?>)String::valueOf).collect((Collector<? super Object, ?, String>)Collectors.joining(" ")));
    }
    
    public void fine(final Object... params) {
        this.fine((String)Arrays.stream(params).map((Function<? super Object, ?>)String::valueOf).collect((Collector<? super Object, ?, String>)Collectors.joining(" ")));
    }
    
    public void finer(final Object... params) {
        this.finer((String)Arrays.stream(params).map((Function<? super Object, ?>)String::valueOf).collect((Collector<? super Object, ?, String>)Collectors.joining(" ")));
    }
    
    public void finest(final Object... params) {
        this.finest((String)Arrays.stream(params).map((Function<? super Object, ?>)String::valueOf).collect((Collector<? super Object, ?, String>)Collectors.joining(" ")));
    }
    
    static {
        MyPetLogger.debugLogFileHandler = null;
        MyPetLogger.AnsiSupported = true;
    }
}
