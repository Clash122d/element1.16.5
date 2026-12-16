// 
// Decompiled by Procyon v0.6.0
// 

package me.filoghost.holographicdisplays.plugin.config;

import me.filoghost.holographicdisplays.plugin.lib.fcommons.Strings;
import java.time.DateTimeException;
import java.time.ZoneId;
import java.util.Iterator;
import me.filoghost.holographicdisplays.common.DebugLogger;
import java.util.HashMap;
import me.filoghost.holographicdisplays.plugin.format.DisplayFormat;
import me.filoghost.holographicdisplays.plugin.lib.fcommons.logging.ErrorCollector;
import java.util.Map;
import java.time.format.DateTimeFormatter;

public class Settings
{
    public static double spaceBetweenLines;
    public static int viewRange;
    public static boolean quickEditCommands;
    public static DateTimeFormatter timeFormat;
    public static boolean updateNotification;
    public static boolean placeholderAPIEnabled;
    public static boolean placeholderAPIExpandShortFormat;
    public static int placeholderAPIDefaultRefreshInternalTicks;
    public static String imageSymbol;
    public static String transparencySymbol;
    public static int bungeeRefreshSeconds;
    public static boolean useRedisBungee;
    public static boolean pingerEnabled;
    public static int pingerTimeout;
    public static String pingerOfflineMotd;
    public static String pingerStatusOnline;
    public static String pingerStatusOffline;
    public static boolean pingerTrimMotd;
    public static Map<String, ServerAddress> pingerServerAddresses;
    
    public static void load(final SettingsModel config, final ErrorCollector errorCollector) {
        Settings.spaceBetweenLines = config.spaceBetweenLines;
        Settings.viewRange = config.viewRange;
        Settings.quickEditCommands = config.quickEditCommands;
        Settings.timeFormat = parseTimeFormatter(config.timeFormat, config.timeZone, errorCollector);
        Settings.updateNotification = config.updateNotification;
        Settings.placeholderAPIEnabled = config.placeholderAPIEnabled;
        Settings.placeholderAPIExpandShortFormat = config.placeholderAPIShortFormat;
        Settings.placeholderAPIDefaultRefreshInternalTicks = config.placeholderAPIDefaultRefreshIntervalTicks;
        Settings.imageSymbol = DisplayFormat.apply(config.imageRenderingSolidPixel);
        Settings.transparencySymbol = DisplayFormat.apply(config.imageRenderingTransparentPixel);
        Settings.bungeeRefreshSeconds = parseBungeeRefreshInterval(config.bungeeRefreshSeconds, errorCollector);
        Settings.useRedisBungee = config.useRedisBungee;
        Settings.pingerEnabled = config.pingerEnable;
        Settings.pingerTimeout = parsePingerTimeout(config.pingerTimeout, errorCollector);
        Settings.pingerOfflineMotd = DisplayFormat.apply(config.pingerOfflineMotd);
        Settings.pingerStatusOnline = DisplayFormat.apply(config.pingerStatusOnline);
        Settings.pingerStatusOffline = DisplayFormat.apply(config.pingerStatusOffline);
        Settings.pingerTrimMotd = config.pingerTrimMotd;
        Settings.pingerServerAddresses = new HashMap<String, ServerAddress>();
        if (Settings.pingerEnabled) {
            for (final String singleServer : config.pingerServers) {
                final ServerAddress serverAddress = parseServerAddress(singleServer, errorCollector);
                if (serverAddress != null) {
                    Settings.pingerServerAddresses.put(serverAddress.getName(), serverAddress);
                }
            }
        }
        DebugLogger.setDebugEnabled(config.debug);
    }
    
    private static DateTimeFormatter parseTimeFormatter(final String pattern, final String timeZone, final ErrorCollector errorCollector) {
        DateTimeFormatter timeFormat;
        try {
            timeFormat = DateTimeFormatter.ofPattern(pattern);
        }
        catch (final IllegalArgumentException ex) {
            timeFormat = DateTimeFormatter.ofPattern("H:mm");
            errorCollector.add("time format not valid in the configuration, using the default");
        }
        try {
            timeFormat = timeFormat.withZone(ZoneId.of(timeZone));
        }
        catch (final DateTimeException e) {
            errorCollector.add("time zone not valid in the configuration, using the default");
        }
        return timeFormat;
    }
    
    private static int parseBungeeRefreshInterval(final int interval, final ErrorCollector errorCollector) {
        if (interval < 1) {
            errorCollector.add("the minimum interval for pinging BungeeCord's servers is 1 second. It has been automatically set");
            return 1;
        }
        if (interval > 60) {
            errorCollector.add("the maximum interval for pinging BungeeCord's servers is 60 seconds. It has been automatically set");
            return 60;
        }
        return interval;
    }
    
    private static int parsePingerTimeout(final int timeout, final ErrorCollector errorCollector) {
        if (timeout < 100) {
            errorCollector.add("the minimum timeout for pinging BungeeCord's servers is 100 milliseconds. It has been automatically set");
            return 100;
        }
        if (timeout > 10000) {
            errorCollector.add("the maximum timeout for pinging BungeeCord's servers is 10000 milliseconds. It has been automatically set");
            return 10000;
        }
        return timeout;
    }
    
    private static ServerAddress parseServerAddress(final String singleServer, final ErrorCollector errorCollector) {
        final String[] nameAndAddress = Strings.splitAndTrim(singleServer, ":", 2);
        if (nameAndAddress.length < 2) {
            errorCollector.add("the server info \"" + singleServer + "\" is not valid. There should be a name and an address, separated by a colon");
            return null;
        }
        final String name = nameAndAddress[0];
        final String address = nameAndAddress[1];
        String ip;
        int port;
        if (address.contains(":")) {
            final String[] ipAndPort = Strings.splitAndTrim(address, ":", 2);
            ip = ipAndPort[0];
            try {
                port = Integer.parseInt(ipAndPort[1]);
            }
            catch (final NumberFormatException e) {
                errorCollector.add("invalid port number in the server info \"" + singleServer + "\"");
                return null;
            }
        }
        else {
            ip = address;
            port = 25565;
        }
        return new ServerAddress(name, ip, port);
    }
}
