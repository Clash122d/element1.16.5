// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.elementpklogger.managers;

import lombok.Generated;
import java.util.HashMap;
import java.io.IOException;
import ru.elementcraft.elementpklogger.LoggerException;
import java.util.logging.Logger;
import java.util.Iterator;
import org.bukkit.plugin.Plugin;
import java.util.logging.Level;
import ru.elementcraft.elementpklogger.SimpleLogger;
import java.io.File;
import java.util.Map;
import ru.elementcraft.elementpklogger.utils.CpuChecker;
import ru.elementcraft.elementpklogger.utils.TpsChecker;
import ru.elementcraft.elementpklogger.ElementPKLogger;

public class LoggerManager
{
    public static final String NEXT_LINE = "\n";
    private final ElementPKLogger elementPKLogger;
    private TpsChecker tpsChecker;
    private CpuChecker cpuChecker;
    private final Map<File, SimpleLogger> registeredLoggers;
    private SimpleLogger simplePkLogger;
    private SimpleLogger simpleElementLogger;
    
    public void load() {
        try {
            this.simplePkLogger = this.registerLogger(this.elementPKLogger.getLogger(), this.elementPKLogger.getDataFolder());
        }
        catch (final Exception e) {
            this.elementPKLogger.getLogger().log(Level.SEVERE, "Failed to start simple pk logger", e);
        }
        try {
            this.simpleElementLogger = this.registerLogger(this.elementPKLogger.getLogger(), new File(this.elementPKLogger.getDataFolder(), "debug"));
        }
        catch (final Exception e) {
            this.elementPKLogger.getLogger().log(Level.SEVERE, "Failed to start simple element logger", e);
        }
        if (this.tpsChecker == null) {
            (this.tpsChecker = new TpsChecker()).runTaskTimer((Plugin)this.elementPKLogger, 20L, 20L);
        }
        if (this.cpuChecker == null) {
            (this.cpuChecker = new CpuChecker()).runTaskTimerAsynchronously((Plugin)this.elementPKLogger, 5L, 5L);
        }
    }
    
    public void unload() {
        for (final SimpleLogger simpleLogger : this.registeredLoggers.values()) {
            simpleLogger.unload();
        }
        this.registeredLoggers.clear();
        if (this.tpsChecker != null) {
            this.tpsChecker.cancel();
            this.tpsChecker = null;
        }
        if (this.cpuChecker != null) {
            this.cpuChecker.cancel();
            this.cpuChecker = null;
        }
    }
    
    public SimpleLogger registerLogger(final Logger logger, final File directory) throws LoggerException {
        final SimpleLogger simpleLogger = this.registeredLoggers.get(directory);
        if (simpleLogger != null) {
            throw new LoggerException("Logger with directory '" + String.valueOf(directory) + "' is already registered!");
        }
        final SimpleLogger newSimpleLogger = new SimpleLogger(logger, directory);
        this.registeredLoggers.put(directory, newSimpleLogger);
        try {
            newSimpleLogger.load();
        }
        catch (final IOException e) {
            throw new LoggerException(e);
        }
        return newSimpleLogger;
    }
    
    public void unregisterLogger(final SimpleLogger simpleLogger) throws LoggerException {
        this.unregisterLogger(simpleLogger.getPrimaryDirectory());
    }
    
    public void unregisterLogger(final File directory) throws LoggerException {
        final SimpleLogger simpleLogger = this.registeredLoggers.get(directory);
        if (simpleLogger == null) {
            throw new LoggerException("Logger with directory '" + String.valueOf(directory) + "' is not registered!");
        }
        simpleLogger.unload();
        this.registeredLoggers.remove(directory);
    }
    
    public double getTps() {
        if (this.tpsChecker == null) {
            return 0.0;
        }
        return this.tpsChecker.getTps();
    }
    
    public String getCpu(final boolean system) {
        if (this.cpuChecker == null) {
            return "0%";
        }
        return this.cpuChecker.getCpuUsage(system);
    }
    
    @Generated
    public LoggerManager(final ElementPKLogger elementPKLogger) {
        this.tpsChecker = null;
        this.cpuChecker = null;
        this.registeredLoggers = new HashMap<File, SimpleLogger>();
        this.simplePkLogger = null;
        this.simpleElementLogger = null;
        this.elementPKLogger = elementPKLogger;
    }
    
    @Generated
    public SimpleLogger getSimplePkLogger() {
        return this.simplePkLogger;
    }
    
    @Generated
    public SimpleLogger getSimpleElementLogger() {
        return this.simpleElementLogger;
    }
}
