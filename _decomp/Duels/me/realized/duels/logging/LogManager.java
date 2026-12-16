// 
// Decompiled by Procyon v0.6.0
// 

package me.realized.duels.logging;

import lombok.Generated;
import java.io.IOException;
import java.util.logging.Handler;
import java.io.Writer;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.logging.LogRecord;
import java.util.logging.Formatter;
import me.realized.duels.util.DateUtil;
import java.util.Date;
import java.util.logging.Level;
import java.io.File;
import me.realized.duels.DuelsPlugin;
import java.util.logging.FileHandler;
import java.util.logging.Logger;
import me.realized.duels.util.Log;

public class LogManager implements Log.LogSource
{
    private final Logger logger;
    private final FileHandler handler;
    
    public LogManager(final DuelsPlugin plugin) throws IOException {
        this.logger = Logger.getAnonymousLogger();
        final File pluginFolder = plugin.getDataFolder();
        if (!pluginFolder.exists()) {
            pluginFolder.mkdir();
        }
        final File folder = new File(pluginFolder, "logs");
        if (!folder.exists()) {
            folder.mkdir();
        }
        this.logger.setLevel(Level.ALL);
        this.logger.setUseParentHandlers(false);
        final File file = new File(folder, DateUtil.formatDate(new Date()) + ".log");
        if (!file.exists()) {
            file.createNewFile();
        }
        (this.handler = new FileHandler(file.getCanonicalPath(), true)).setLevel(Level.ALL);
        this.handler.setFormatter(new Formatter() {
            @Override
            public String format(final LogRecord record) {
                String thrown = "";
                if (record.getThrown() != null) {
                    final StringWriter stringWriter = new StringWriter();
                    final PrintWriter printWriter = new PrintWriter(stringWriter);
                    record.getThrown().printStackTrace(printWriter);
                    printWriter.close();
                    thrown = stringWriter.toString();
                }
                return "[" + DateUtil.formatDatetime(record.getMillis()) + "] [" + record.getLevel().getName() + "] " + record.getMessage() + "\n" + thrown;
            }
        });
        this.logger.addHandler(this.handler);
    }
    
    public void handleDisable() {
        this.handler.close();
        this.logger.removeHandler(this.handler);
    }
    
    public void debug(final String s) {
        this.log(Level.INFO, "[DEBUG] " + s);
    }
    
    @Override
    public void log(final Level level, final String s) {
        this.log(level, s, null);
    }
    
    @Override
    public void log(final Level level, final String s, final Throwable thrown) {
        if (this.handler == null) {
            return;
        }
        if (thrown != null) {
            this.getLogger().log(level, s, thrown);
        }
        else {
            this.getLogger().log(level, s);
        }
    }
    
    @Generated
    public Logger getLogger() {
        return this.logger;
    }
}
