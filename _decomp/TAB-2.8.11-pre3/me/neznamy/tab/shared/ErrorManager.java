// 
// Decompiled by Procyon v0.6.0
// 

package me.neznamy.tab.shared;

import java.util.Arrays;
import java.util.List;
import me.neznamy.tab.api.bossbar.BarStyle;
import me.neznamy.tab.api.bossbar.BarColor;
import java.util.Date;
import java.io.IOException;
import java.io.Writer;
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.lang.reflect.InvocationTargetException;
import java.util.HashSet;
import java.io.File;
import java.util.Set;
import java.text.SimpleDateFormat;

public class ErrorManager
{
    private final SimpleDateFormat dateformat;
    private Set<String> oneTimeMessages;
    private int startupWarns;
    public File errorLog;
    public File papiErrorLog;
    public File antiOverrideLog;
    private TAB tab;
    
    public ErrorManager(final TAB tab) {
        this.dateformat = new SimpleDateFormat("dd.MM.yyyy - HH:mm:ss - ");
        this.oneTimeMessages = new HashSet<String>();
        this.startupWarns = 0;
        this.tab = tab;
        this.errorLog = new File(tab.getPlatform().getDataFolder(), "errors.log");
        this.papiErrorLog = new File(tab.getPlatform().getDataFolder(), "PlaceholderAPI.errors.log");
        this.antiOverrideLog = new File(tab.getPlatform().getDataFolder(), "anti-override.log");
        if (this.errorLog.exists() && this.errorLog.length() > 10L) {
            this.startupWarn("File &e" + this.errorLog.getPath() + "&c exists and is not empty. Take a look at the error messages and try to resolve them. After you do, delete the file.");
        }
    }
    
    public void printError(final String message) {
        this.printError(message, null, false);
    }
    
    public <T> T printError(final T defaultValue, final String message) {
        return this.printError(defaultValue, message, null);
    }
    
    public <T> T printError(final T defaultValue, final String message, final Throwable t) {
        this.printError(message, t, false);
        return defaultValue;
    }
    
    public void printError(final String message, final Throwable t) {
        this.printError(message, t, false);
    }
    
    public void printError(final String message, final Throwable t, final boolean intoConsoleToo) {
        this.printError(message, t, intoConsoleToo, this.errorLog);
    }
    
    public void printError(final String message, final Throwable t, final boolean intoConsoleToo, final File file) {
        Throwable error = t;
        if (error instanceof InvocationTargetException) {
            error = error.getCause();
        }
        try {
            if (!file.exists()) {
                file.createNewFile();
            }
            if (file.length() > 1000000L) {
                return;
            }
            final BufferedWriter buf = new BufferedWriter(new FileWriter(file, true));
            if (message != null) {
                this.write(buf, "&c[TAB v" + this.tab.getPluginVersion() + (this.tab.isPremium() ? " Premium" : "") + "] " + message, intoConsoleToo);
            }
            if (error != null) {
                this.write(buf, "&c" + error.getClass().getName() + ": " + error.getMessage(), intoConsoleToo);
                for (final StackTraceElement ste : error.getStackTrace()) {
                    this.write(buf, "&c       at " + ste.toString(), intoConsoleToo);
                }
            }
            buf.close();
        }
        catch (final Throwable ex) {
            this.tab.getPlatform().sendConsoleMessage("&c[TAB] An error occurred when printing error message into file", true);
            ex.printStackTrace();
            this.tab.getPlatform().sendConsoleMessage("&c[TAB] Original error: " + message, true);
            if (error != null) {
                error.printStackTrace();
            }
        }
    }
    
    private void write(final BufferedWriter buf, final String message, final boolean forceConsole) throws IOException {
        buf.write(this.getCurrentTime() + removeColors(message) + System.getProperty("line.separator"));
        if (this.tab.debugMode || forceConsole) {
            this.tab.getPlatform().sendConsoleMessage(message, true);
        }
    }
    
    private static String removeColors(final String text) {
        final StringBuilder sb = new StringBuilder();
        for (int i = 0; i < text.length(); ++i) {
            final char c = text.charAt(i);
            if (c == '&' || c == '§') {
                ++i;
            }
            else {
                sb.append(c);
            }
        }
        return sb.toString();
    }
    
    public void criticalError(final String message, final Throwable t) {
        this.printError(message, t, true);
    }
    
    public <T> T oneTimeConsoleError(final T defaultValue, final String message) {
        this.oneTimeConsoleError(message);
        return defaultValue;
    }
    
    public void oneTimeConsoleError(final String message) {
        if (this.oneTimeMessages.contains(message)) {
            return;
        }
        this.oneTimeMessages.add(message);
        this.printError(message, null, true);
    }
    
    private String getCurrentTime() {
        return this.dateformat.format(new Date());
    }
    
    public int parseInteger(final String string, final int defaultValue, final String place) {
        if (string == null || string.length() == 0) {
            return 0;
        }
        try {
            return (int)Math.round(Double.parseDouble(string));
        }
        catch (final Throwable e) {
            if (string.contains("%")) {
                return this.oneTimeConsoleError(defaultValue, "Value \"" + string + "\" used in " + place + " still has unparsed placeholders! Did you forget to download an expansion ?");
            }
            return this.oneTimeConsoleError(defaultValue, place + " only accepts numeric values! (Attempted to use \"" + string + "\")");
        }
    }
    
    public float parseFloat(final String string, final float defaultValue, final String place) {
        try {
            return Float.parseFloat(string);
        }
        catch (final Throwable e) {
            if (string.contains("%")) {
                return this.oneTimeConsoleError(defaultValue, "Value \"" + string + "\" used in " + place + " still has unparsed placeholders! Did you forget to download an expansion ?");
            }
            return this.oneTimeConsoleError(defaultValue, place + " only accepts numeric values! (Attempted to use \"" + string + "\")");
        }
    }
    
    public double parseDouble(final String string, final double defaultValue, final String place) {
        try {
            return Double.parseDouble(string);
        }
        catch (final Throwable e) {
            if (string.contains("%")) {
                return this.oneTimeConsoleError(defaultValue, "Value \"" + string + "\" used in " + place + " still has unparsed placeholders! Did you forget to download an expansion ?");
            }
            return this.oneTimeConsoleError(defaultValue, place + " only accepts numeric values! (Attempted to use \"" + string + "\")");
        }
    }
    
    public BarColor parseColor(final String string, final BarColor defaultValue, final String place) {
        try {
            return BarColor.valueOf(string);
        }
        catch (final Throwable e) {
            if (string.contains("%")) {
                return this.oneTimeConsoleError(defaultValue, "Value \"" + string + "\" used in " + place + " still has unparsed placeholders! Did you forget to download an expansion ?");
            }
            return this.oneTimeConsoleError(defaultValue, place + " only accepts one of the defined colors! (Attempted to use \"" + string + "\")");
        }
    }
    
    public BarStyle parseStyle(final String string, final BarStyle defaultValue, final String place) {
        try {
            return BarStyle.valueOf(string);
        }
        catch (final Throwable e) {
            if (string.contains("%")) {
                return this.oneTimeConsoleError(defaultValue, "Value \"" + string + "\" used in " + place + " still has unparsed placeholders! Did you forget to download an expansion ?");
            }
            return this.oneTimeConsoleError(defaultValue, place + " only accepts one of the defined styles! (Attempted to use \"" + string + "\")");
        }
    }
    
    public int fixAnimationInterval(final String name, final int interval) {
        if (interval == 0) {
            this.startupWarn("Animation \"&e" + name + "&c\" has refresh interval of 0 milliseconds! Did you forget to configure it? &bUsing 1000.");
            return 1000;
        }
        if (interval < 0) {
            this.startupWarn("Animation \"&e" + name + "&c\" has refresh interval of " + interval + ". Refresh cannot be negative! &bUsing 1000.");
            return 1000;
        }
        if (interval % 50 != 0) {
            int newInterval = interval - interval % 50;
            if (newInterval == 0) {
                newInterval = 50;
            }
            this.startupWarn("Animation \"&e" + name + "&c\" has refresh interval of " + interval + " which is not divisible by 50! Using " + newInterval + ".");
            return newInterval;
        }
        return interval;
    }
    
    public List<String> fixAnimationFrames(final String name, final List<String> list) {
        if (list == null) {
            this.startupWarn("Animation \"&e" + name + "&c\" does not have any texts! &bIgnoring.");
            return Arrays.asList("<Invalid Animation>");
        }
        return list;
    }
    
    public void startupWarn(final String message) {
        if (this.oneTimeMessages.contains(message)) {
            return;
        }
        this.oneTimeMessages.add(message);
        this.tab.getPlatform().sendConsoleMessage("&c[TAB] " + message, true);
        ++this.startupWarns;
    }
    
    public void missingAttribute(final String objectType, final Object objectName, final String attribute) {
        this.startupWarn(objectType + " \"&e" + objectName + "&c\" is missing \"&e" + attribute + "&c\" attribute!");
    }
    
    public void printConsoleWarnCount() {
        if (this.startupWarns > 0) {
            if (this.startupWarns == 1) {
                this.tab.getPlatform().sendConsoleMessage("&e[TAB] There was 1 startup warning.", true);
            }
            else {
                this.tab.getPlatform().sendConsoleMessage("&e[TAB] There were " + this.startupWarns + " startup warnings.", true);
            }
        }
    }
    
    public SimpleDateFormat createDateFormat(final String value, final String defaultValue) {
        try {
            return new SimpleDateFormat(value);
        }
        catch (final Exception e) {
            this.startupWarn("Format \"" + value + "\" is not a valid date/time format. Did you try to use color codes?");
            return new SimpleDateFormat(defaultValue);
        }
    }
}
