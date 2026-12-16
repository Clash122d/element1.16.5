// 
// Decompiled by Procyon v0.6.0
// 

package de.jeter.chatex.utils;

import java.text.DateFormat;
import java.util.Calendar;
import java.text.SimpleDateFormat;
import org.bukkit.entity.Player;
import java.io.IOException;
import java.io.Writer;
import java.io.FileWriter;
import java.io.File;
import de.jeter.chatex.ChatEx;
import java.io.BufferedWriter;

public class ChatLogger
{
    private static BufferedWriter chatWriter;
    private static BufferedWriter adWriter;
    
    public static void load() {
        try {
            final File logFolder = new File(ChatEx.getInstance().getDataFolder(), "logs");
            if (Config.LOGCHAT.getBoolean() || Config.ADS_LOG.getBoolean()) {
                logFolder.mkdirs();
            }
            if (Config.LOGCHAT.getBoolean()) {
                final File chatLog = new File(logFolder, fileName());
                chatLog.createNewFile();
                ChatLogger.chatWriter = new BufferedWriter(new FileWriter(chatLog, true));
            }
            if (Config.ADS_LOG.getBoolean()) {
                final File adLog = new File(logFolder, "ads.log");
                adLog.createNewFile();
                ChatLogger.adWriter = new BufferedWriter(new FileWriter(adLog, true));
            }
        }
        catch (final IOException ex) {
            ex.printStackTrace();
        }
    }
    
    public static void close() {
        try {
            if (ChatLogger.chatWriter != null) {
                ChatLogger.chatWriter.close();
            }
            if (ChatLogger.adWriter != null) {
                ChatLogger.adWriter.close();
            }
        }
        catch (final IOException ex) {
            ex.printStackTrace();
        }
    }
    
    public static void writeToFile(final Player player, final String message) {
        if (!Config.LOGCHAT.getBoolean() || ChatLogger.chatWriter == null) {
            return;
        }
        try {
            ChatLogger.chatWriter.write(prefix(false) + player.getName() + " (uuid: " + String.valueOf(player.getUniqueId()) + "): " + message);
            ChatLogger.chatWriter.newLine();
            ChatLogger.chatWriter.flush();
        }
        catch (final IOException ex) {
            ex.printStackTrace();
        }
    }
    
    public static void writeToAdFile(final Player player, final String message) {
        if (!Config.ADS_LOG.getBoolean() || ChatLogger.adWriter == null) {
            return;
        }
        try {
            ChatLogger.adWriter.write(prefix(true) + player.getName() + " (uuid: " + String.valueOf(player.getUniqueId()) + "): " + message);
            ChatLogger.adWriter.newLine();
            ChatLogger.adWriter.flush();
        }
        catch (final IOException ex) {
            ex.printStackTrace();
        }
    }
    
    private static String fileName() {
        final DateFormat date = new SimpleDateFormat("yyyy-MM-dd");
        final Calendar cal = Calendar.getInstance();
        return date.format(cal.getTime()) + ".log";
    }
    
    private static String prefix(final boolean day) {
        final DateFormat date = day ? new SimpleDateFormat("[yyyy-MM-dd HH:mm:ss] ") : new SimpleDateFormat("[HH:mm:ss] ");
        final Calendar cal = Calendar.getInstance();
        return date.format(cal.getTime());
    }
    
    static {
        ChatLogger.chatWriter = null;
        ChatLogger.adWriter = null;
    }
}
