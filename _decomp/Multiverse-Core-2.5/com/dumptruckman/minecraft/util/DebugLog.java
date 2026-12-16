// 
// Decompiled by Procyon v0.6.0
// 

package com.dumptruckman.minecraft.util;

import java.io.Writer;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.text.SimpleDateFormat;
import java.util.logging.LogRecord;
import java.util.Iterator;
import java.util.Set;
import java.io.IOException;
import java.util.logging.Formatter;
import java.util.logging.Level;
import java.util.logging.Handler;
import java.util.HashSet;
import java.util.logging.Logger;
import java.util.logging.FileHandler;

public class DebugLog
{
    static final int ORIGINAL_DEBUG_LEVEL = 0;
    private static String loggerName;
    private static String fileName;
    static volatile int debugLevel;
    private static DebugLog instance;
    protected final FileHandler fileHandler;
    protected final Logger log;
    
    static {
        DebugLog.loggerName = null;
        DebugLog.fileName = null;
        DebugLog.debugLevel = 0;
        DebugLog.instance = null;
    }
    
    public static synchronized void init(final String loggerName, final String fileName) {
        if (DebugLog.loggerName == null) {
            DebugLog.loggerName = loggerName;
            DebugLog.fileName = fileName;
        }
    }
    
    public static synchronized void shutdown() {
        DebugLog.loggerName = null;
        DebugLog.fileName = null;
        DebugLog.debugLevel = 0;
    }
    
    public static synchronized String getLoggerName() {
        return DebugLog.loggerName;
    }
    
    public static synchronized String getFileName() {
        return DebugLog.fileName;
    }
    
    public static void setDebugLevel(final int debugLevel) {
        DebugLog.debugLevel = debugLevel;
    }
    
    public static int getDebugLevel() {
        return DebugLog.debugLevel;
    }
    
    public static synchronized DebugLog getDebugLogger() {
        if (DebugLog.instance == null) {
            if (DebugLog.loggerName == null) {
                throw new IllegalStateException("DebugLog has not been initialized!");
            }
            DebugLog.instance = new DebugLog(DebugLog.loggerName, DebugLog.fileName);
        }
        return DebugLog.instance;
    }
    
    public static synchronized boolean isClosed() {
        return DebugLog.instance == null;
    }
    
    protected DebugLog(final String logger, final String file) {
        this.log = Logger.getLogger(logger);
        FileHandler fh = null;
        try {
            fh = new FileHandler(file, true);
            this.log.setUseParentHandlers(false);
            final Set<Handler> toRemove = new HashSet<Handler>(this.log.getHandlers().length);
            Handler[] handlers;
            for (int length = (handlers = this.log.getHandlers()).length, i = 0; i < length; ++i) {
                final Handler handler = handlers[i];
                toRemove.add(handler);
            }
            final Iterator<Handler> iterator = toRemove.iterator();
            while (iterator.hasNext()) {
                final Handler handler = iterator.next();
                this.log.removeHandler(handler);
            }
            this.log.addHandler(fh);
            this.log.setLevel(Level.ALL);
            fh.setFormatter(new LogFormatter(null));
        }
        catch (final SecurityException e) {
            e.printStackTrace();
        }
        catch (final IOException e2) {
            e2.printStackTrace();
        }
        if (fh != null) {
            this.fileHandler = fh;
        }
        else {
            this.fileHandler = fh;
        }
    }
    
    public void log(final LogRecord record) {
        this.log.log(record);
    }
    
    public void log(final Level level, final String msg) {
        this.log(new LogRecord(level, msg));
    }
    
    public synchronized void close() {
        this.log.removeHandler(this.fileHandler);
        this.fileHandler.close();
        DebugLog.instance = null;
    }
    
    private static class LogFormatter extends Formatter
    {
        private final SimpleDateFormat date;
        
        private LogFormatter() {
            this.date = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        }
        
        @Override
        public String format(final LogRecord record) {
            final StringBuilder builder = new StringBuilder();
            final Throwable ex = record.getThrown();
            builder.append(this.date.format(record.getMillis()));
            builder.append(" [");
            builder.append(record.getLevel().getLocalizedName().toUpperCase());
            builder.append("] ");
            builder.append(record.getMessage());
            builder.append('\n');
            if (ex != null) {
                final StringWriter writer = new StringWriter();
                ex.printStackTrace(new PrintWriter(writer));
                builder.append(writer);
            }
            return builder.toString();
        }
    }
}
