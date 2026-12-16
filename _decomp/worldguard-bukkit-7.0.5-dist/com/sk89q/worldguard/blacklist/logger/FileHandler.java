// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldguard.blacklist.logger;

import com.sk89q.worldguard.blacklist.target.Target;
import com.sk89q.worldguard.blacklist.event.BlacklistEvent;
import com.sk89q.worldedit.math.BlockVector3;
import java.util.Iterator;
import java.util.logging.Level;
import java.util.Map;
import java.io.Writer;
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.File;
import java.io.IOException;
import java.util.Date;
import com.sk89q.worldguard.LocalPlayer;
import java.util.regex.Matcher;
import java.util.GregorianCalendar;
import java.util.logging.Logger;
import java.util.TreeMap;
import java.text.SimpleDateFormat;
import java.util.regex.Pattern;

public class FileHandler implements LoggerHandler
{
    private static Pattern pattern;
    private static SimpleDateFormat dateFormat;
    private int cacheSize;
    private String pathPattern;
    private String worldName;
    private TreeMap<String, LogFileWriter> writers;
    private final Logger logger;
    
    public FileHandler(final String pathPattern, final String worldName, final Logger logger) {
        this.cacheSize = 10;
        this.writers = new TreeMap<String, LogFileWriter>();
        this.pathPattern = pathPattern;
        this.worldName = worldName;
        this.logger = logger;
    }
    
    public FileHandler(final String pathPattern, final int cacheSize, final String worldName, final Logger logger) {
        this.cacheSize = 10;
        this.writers = new TreeMap<String, LogFileWriter>();
        if (cacheSize < 1) {
            throw new IllegalArgumentException("Cache size cannot be less than 1");
        }
        this.pathPattern = pathPattern;
        this.cacheSize = cacheSize;
        this.worldName = worldName;
        this.logger = logger;
    }
    
    private String buildPath(final String playerName) {
        final GregorianCalendar calendar = new GregorianCalendar();
        final Matcher m = FileHandler.pattern.matcher(this.pathPattern);
        final StringBuffer buffer = new StringBuffer();
        while (m.find()) {
            final String group = m.group();
            String rep = "?";
            if (group.matches("%%")) {
                rep = "%";
            }
            else if (group.matches("%u")) {
                rep = playerName.toLowerCase().replaceAll("[^A-Za-z0-9_]", "_");
                if (rep.length() > 32) {
                    rep = rep.substring(0, 32);
                }
            }
            else if (group.matches("%w")) {
                rep = this.worldName.toLowerCase().replaceAll("[^A-Za-z0-9_]", "_");
                if (rep.length() > 32) {
                    rep = rep.substring(0, 32);
                }
            }
            else if (group.matches("%Y")) {
                rep = String.valueOf(calendar.get(1));
            }
            else if (group.matches("%m")) {
                rep = String.format("%02d", calendar.get(2));
            }
            else if (group.matches("%d")) {
                rep = String.format("%02d", calendar.get(5));
            }
            else if (group.matches("%W")) {
                rep = String.format("%02d", calendar.get(3));
            }
            else if (group.matches("%H")) {
                rep = String.format("%02d", calendar.get(11));
            }
            else if (group.matches("%h")) {
                rep = String.format("%02d", calendar.get(10));
            }
            else if (group.matches("%i")) {
                rep = String.format("%02d", calendar.get(12));
            }
            else if (group.matches("%s")) {
                rep = String.format("%02d", calendar.get(13));
            }
            m.appendReplacement(buffer, rep);
        }
        m.appendTail(buffer);
        return buffer.toString();
    }
    
    private void log(final LocalPlayer player, final String message, final String comment) {
        final String path = this.buildPath(player.getName());
        try {
            final String date = FileHandler.dateFormat.format(new Date());
            final String line = "[" + date + "] " + player.getName() + ": " + message + ((comment != null) ? (" (" + comment + ")") : "") + "\r\n";
            LogFileWriter writer = this.writers.get(path);
            if (writer != null) {
                try {
                    final BufferedWriter out = writer.getWriter();
                    out.write(line);
                    out.flush();
                    writer.updateLastUse();
                    return;
                }
                catch (final IOException ex) {}
            }
            final File file = new File(path);
            final File parent = file.getParentFile();
            if (parent != null && !parent.exists()) {
                parent.mkdirs();
            }
            final FileWriter stream = new FileWriter(path, true);
            final BufferedWriter out2 = new BufferedWriter(stream);
            out2.write(line);
            out2.flush();
            writer = new LogFileWriter(path, out2);
            this.writers.put(path, writer);
            if (this.writers.size() > this.cacheSize) {
                final Iterator<Map.Entry<String, LogFileWriter>> it = this.writers.entrySet().iterator();
                while (it.hasNext()) {
                    final Map.Entry<String, LogFileWriter> entry = it.next();
                    try {
                        entry.getValue().getWriter().close();
                    }
                    catch (final IOException ex2) {}
                    it.remove();
                    if (this.writers.size() <= this.cacheSize) {
                        break;
                    }
                }
            }
        }
        catch (final IOException e) {
            this.logger.log(Level.WARNING, "Failed to log blacklist event to '" + path + "': " + e.getMessage());
        }
    }
    
    private String getCoordinates(final BlockVector3 pos) {
        return "@" + pos.getBlockX() + "," + pos.getBlockY() + "," + pos.getBlockZ();
    }
    
    private void logEvent(final BlacklistEvent event, final String text, final Target target, final BlockVector3 pos, final String comment) {
        this.log(event.getPlayer(), "Tried to " + text + " " + target.getFriendlyName() + " " + this.getCoordinates(pos), comment);
    }
    
    @Override
    public void logEvent(final BlacklistEvent event, final String comment) {
        this.logEvent(event, event.getDescription(), event.getTarget(), event.getPosition(), comment);
    }
    
    @Override
    public void close() {
        for (final Map.Entry<String, LogFileWriter> entry : this.writers.entrySet()) {
            try {
                entry.getValue().getWriter().close();
            }
            catch (final IOException ex) {}
        }
        this.writers.clear();
    }
    
    static {
        FileHandler.pattern = Pattern.compile("%.");
        FileHandler.dateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
    }
}
