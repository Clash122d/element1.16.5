// 
// Decompiled by Procyon v0.6.0
// 

package com.onarandombox.MultiverseCore.utils;

import java.io.Writer;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.logging.LogRecord;
import java.text.SimpleDateFormat;
import com.onarandombox.MultiverseCore.MultiverseCoreConfiguration;
import java.util.Iterator;
import java.util.List;
import java.io.IOException;
import java.util.logging.Formatter;
import java.util.logging.Level;
import java.util.logging.Handler;
import java.util.Arrays;
import java.util.logging.FileHandler;
import java.util.logging.Logger;

@Deprecated
public class DebugLog extends Logger
{
    private FileHandler fh;
    private Logger standardLog;
    private String prefix;
    
    public DebugLog(final String logger, final String file) {
        super(logger, null);
        this.standardLog = null;
        this.prefix = "[MVCore-Debug] ";
        try {
            this.fh = new FileHandler(file, true);
            this.setUseParentHandlers(false);
            final List<Handler> toRemove = Arrays.asList(this.getHandlers());
            for (final Handler handler : toRemove) {
                this.removeHandler(handler);
            }
            this.addHandler(this.fh);
            this.setLevel(Level.ALL);
            this.fh.setFormatter(new LogFormatter((LogFormatter)null));
        }
        catch (final SecurityException e) {
            e.printStackTrace();
        }
        catch (final IOException e2) {
            e2.printStackTrace();
        }
    }
    
    public void setTag(final String tag) {
        this.prefix = String.valueOf(tag) + " ";
    }
    
    public void setStandardLogger(final Logger logger) {
        this.standardLog = logger;
    }
    
    @Override
    public void log(final Level level, final String msg) {
        if (MultiverseCoreConfiguration.isSet() && MultiverseCoreConfiguration.getInstance().getGlobalDebug() > 0) {
            if (level.intValue() < Level.INFO.intValue() && this.standardLog != null) {
                this.standardLog.log(Level.INFO, String.valueOf(this.prefix) + msg);
            }
            super.log(level, String.valueOf(this.prefix) + msg);
        }
    }
    
    public void close() {
        this.fh.close();
    }
    
    private class LogFormatter extends Formatter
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
