// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.elementpklogger;

import lombok.Generated;
import ru.elementcraft.elementpklogger.utils.ZipUtils;
import java.util.Iterator;
import java.util.List;
import java.util.logging.Level;
import java.util.concurrent.TimeUnit;
import java.text.DateFormat;
import java.util.Date;
import java.text.SimpleDateFormat;
import java.io.IOException;
import java.util.concurrent.Executors;
import ru.elementcraft.commons.__libraries__.com.google.common.util.concurrent.ThreadFactoryBuilder;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.attribute.BasicFileAttributes;
import java.util.concurrent.ExecutorService;
import java.io.FileWriter;
import java.io.File;
import java.util.logging.Logger;

public class SimpleLogger
{
    private final Logger logger;
    private final File primaryDirectory;
    private final File directory;
    private final File latestLogFile;
    private FileWriter fileWriter;
    private ExecutorService executor;
    private String currentDateString;
    
    public SimpleLogger(final Logger logger, final File directory) {
        this.fileWriter = null;
        this.executor = null;
        this.currentDateString = this.createDateByTime(System.currentTimeMillis());
        this.logger = logger;
        this.primaryDirectory = directory;
        this.directory = new File(directory, "logs");
        this.latestLogFile = new File(this.directory, "latest.log");
    }
    
    public void load() throws IOException {
        this.directory.mkdirs();
        if (this.latestLogFile.exists()) {
            final BasicFileAttributes attr = Files.readAttributes(this.latestLogFile.toPath(), BasicFileAttributes.class, new LinkOption[0]);
            this.currentDateString = this.createDateByTime(attr.creationTime().toMillis());
        }
        if (this.fileWriter == null) {
            this.fileWriter = new FileWriter(this.latestLogFile, true);
        }
        this.checkAndZipLog();
        if (this.executor == null) {
            this.executor = Executors.newFixedThreadPool(1, new ThreadFactoryBuilder().setNameFormat("ElementPKLogger-logger-%d").build());
        }
    }
    
    private String createDateByTime(final long time) {
        final DateFormat dateFormat = new SimpleDateFormat("dd.MM.yyyy");
        return dateFormat.format(new Date(time));
    }
    
    public void unload() {
        if (this.executor != null) {
            final List<Runnable> tasks = this.executor.shutdownNow();
            try {
                this.executor.awaitTermination(5L, TimeUnit.SECONDS);
            }
            catch (final InterruptedException ex) {}
            for (final Runnable task : tasks) {
                task.run();
            }
            this.executor = null;
        }
        if (this.fileWriter != null) {
            try {
                this.fileWriter.close();
            }
            catch (final IOException e) {
                this.logger.log(Level.SEVERE, "Failed to close writer", e);
            }
            finally {
                this.fileWriter = null;
            }
        }
    }
    
    public void writeLog(final LogEntry logEntry) {
        if (this.executor == null) {
            return;
        }
        this.executor.execute(() -> {
            if (this.fileWriter != null) {
                this.checkAndZipLog();
                final String log = logEntry.createLog();
                if (log != null) {
                    try {
                        this.fileWriter.write(log);
                        this.fileWriter.flush();
                    }
                    catch (final IOException e) {
                        this.logger.log(Level.SEVERE, "Failed to write log", e);
                    }
                }
            }
        });
    }
    
    private void checkAndZipLog() {
        final String currentDate = this.createDateByTime(System.currentTimeMillis());
        if (this.currentDateString.equals(currentDate)) {
            return;
        }
        this.logger.log(Level.WARNING, "Another modification date (" + currentDate + " / " + this.currentDateString + ") of the file was detected, archive it...");
        final long start = System.currentTimeMillis();
        if (this.fileWriter != null) {
            try {
                this.fileWriter.close();
            }
            catch (final IOException e) {
                this.logger.log(Level.SEVERE, "Failed to close writer", e);
            }
            finally {
                this.fileWriter = null;
            }
        }
        final File zipFile = new File(this.directory, this.currentDateString + ".zip");
        ZipUtils.zipFile(this.latestLogFile, zipFile);
        this.latestLogFile.delete();
        this.currentDateString = currentDate;
        try {
            this.fileWriter = new FileWriter(this.latestLogFile, true);
        }
        catch (final IOException e2) {
            this.logger.log(Level.SEVERE, "Failed to create writer", e2);
        }
        final long end = System.currentTimeMillis();
        this.logger.log(Level.WARNING, "File '" + String.valueOf(zipFile.toPath()) + "' successfully archived for " + (end - start) + "ms");
    }
    
    @Generated
    public Logger getLogger() {
        return this.logger;
    }
    
    @Generated
    public File getPrimaryDirectory() {
        return this.primaryDirectory;
    }
}
