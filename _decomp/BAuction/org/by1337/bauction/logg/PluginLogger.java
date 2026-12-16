// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.bauction.logg;

import java.util.Date;
import java.text.SimpleDateFormat;
import java.util.logging.SimpleFormatter;
import java.nio.charset.StandardCharsets;
import java.util.logging.Formatter;
import java.util.logging.LogRecord;
import java.util.logging.Level;
import java.util.logging.Handler;
import java.io.IOException;
import java.util.logging.FileHandler;
import java.util.logging.Logger;
import java.io.File;

public class PluginLogger
{
    private final File logFolder;
    private final Logger logger;
    private FileHandler logHandler;
    
    public PluginLogger(final File logFolder, final Logger logger) {
        (this.logFolder = logFolder).mkdirs();
        this.logger = logger;
        try {
            this.iniHandlers();
        }
        catch (final IOException e) {
            throw new RuntimeException(e);
        }
        logger.addHandler(this.logHandler);
        logFolder.mkdirs();
    }
    
    public void log(final String log) {
        this.logHandler.publish(new LogRecord(Level.INFO, log));
    }
    
    private void iniHandlers() throws IOException {
        final File logFile = LogUtil.renameIfExist(new File(this.logFolder, "latest.log"), this.logFolder);
        (this.logHandler = new FileHandler(logFile.getPath())).setFormatter(new CustomFormatter());
        this.logHandler.setLevel(Level.ALL);
        this.logHandler.setEncoding(StandardCharsets.UTF_8.name());
    }
    
    public void close() {
        this.logHandler.close();
        LogUtil.renameIfExist(new File(this.logFolder, "latest.log"), this.logFolder);
        this.logger.removeHandler(this.logHandler);
    }
    
    static class CustomFormatter extends SimpleFormatter
    {
        private static final String FORMAT = "[%s] [%s/%s]: %s%n";
        private final SimpleDateFormat dateFormat;
        
        CustomFormatter() {
            this.dateFormat = new SimpleDateFormat("HH:mm:ss");
        }
        
        @Override
        public synchronized String format(final LogRecord record) {
            final String date = this.dateFormat.format(new Date(record.getMillis()));
            final String threadName = Thread.currentThread().getName();
            final String level = record.getLevel().getLocalizedName();
            String message = this.formatMessage(record);
            if (record.getThrown() != null) {
                message = LogUtil.writeStackTrace(record.getThrown(), new StringBuilder(message).append("\n")).toString();
            }
            return String.format("[%s] [%s/%s]: %s%n", date, threadName, level, message);
        }
    }
}
