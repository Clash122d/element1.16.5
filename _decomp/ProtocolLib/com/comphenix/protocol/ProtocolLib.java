// 
// Decompiled by Procyon v0.6.0
// 

package com.comphenix.protocol;

import java.util.concurrent.TimeUnit;
import com.comphenix.protocol.error.BasicErrorReporter;
import org.bukkit.command.CommandSender;
import com.comphenix.protocol.async.AsyncFilterManager;
import org.bukkit.command.PluginCommand;
import java.util.List;
import java.io.File;
import java.util.ArrayList;
import org.bukkit.plugin.PluginManager;
import org.bukkit.Server;
import java.io.IOException;
import org.bukkit.command.CommandExecutor;
import com.comphenix.protocol.utility.ChatExtensions;
import java.util.logging.Level;
import java.util.logging.LogRecord;
import java.util.Collection;
import com.google.common.collect.Iterables;
import com.google.common.base.Splitter;
import java.util.HashSet;
import java.util.Set;
import com.comphenix.protocol.error.DelegatedErrorReporter;
import com.comphenix.protocol.utility.MinecraftVersion;
import com.comphenix.protocol.injector.PacketFilterManager;
import com.comphenix.protocol.scheduler.DefaultScheduler;
import com.comphenix.protocol.scheduler.FoliaScheduler;
import com.comphenix.protocol.utility.Util;
import com.comphenix.protocol.error.Report;
import org.bukkit.plugin.Plugin;
import com.comphenix.protocol.error.DetailedErrorReporter;
import com.comphenix.protocol.utility.ByteBuddyFactory;
import com.comphenix.protocol.scheduler.ProtocolScheduler;
import java.util.logging.Handler;
import com.comphenix.protocol.updater.Updater;
import com.comphenix.protocol.scheduler.Task;
import com.comphenix.protocol.metrics.Statistics;
import com.comphenix.protocol.error.ErrorReporter;
import com.comphenix.protocol.injector.InternalManager;
import java.util.logging.Logger;
import com.comphenix.protocol.error.ReportType;
import org.bukkit.plugin.java.JavaPlugin;

public class ProtocolLib extends JavaPlugin
{
    public static final ReportType REPORT_CANNOT_DELETE_CONFIG;
    public static final ReportType REPORT_PLUGIN_LOAD_ERROR;
    public static final ReportType REPORT_CANNOT_LOAD_CONFIG;
    public static final ReportType REPORT_PLUGIN_ENABLE_ERROR;
    public static final ReportType REPORT_METRICS_IO_ERROR;
    public static final ReportType REPORT_METRICS_GENERIC_ERROR;
    public static final ReportType REPORT_CANNOT_PARSE_MINECRAFT_VERSION;
    public static final ReportType REPORT_CANNOT_REGISTER_COMMAND;
    public static final ReportType REPORT_CANNOT_CREATE_TIMEOUT_TASK;
    public static final ReportType REPORT_CANNOT_UPDATE_PLUGIN;
    static final long MILLI_PER_SECOND;
    private static final int ASYNC_MANAGER_DELAY = 1;
    private static final String PERMISSION_INFO = "protocol.info";
    private static Logger logger;
    private static ProtocolConfig config;
    private static InternalManager protocolManager;
    private static ErrorReporter reporter;
    private Statistics statistics;
    private Task packetTask;
    private int tickCounter;
    private int configExpectedMod;
    private Updater updater;
    private Handler redirectHandler;
    private ProtocolScheduler scheduler;
    private CommandProtocol commandProtocol;
    private CommandPacket commandPacket;
    private CommandFilter commandFilter;
    private PacketLogging packetLogging;
    private boolean skipDisable;
    
    public ProtocolLib() {
        this.packetTask = null;
        this.tickCounter = 0;
        this.configExpectedMod = -1;
    }
    
    public void onLoad() {
        ProtocolLib.logger = this.getLogger();
        ProtocolLogger.init(this);
        ByteBuddyFactory.getInstance().setClassLoader(this.getClassLoader());
        final DetailedErrorReporter detailedReporter = new DetailedErrorReporter((Plugin)this);
        ProtocolLib.reporter = this.getFilteredReporter(detailedReporter);
        this.saveDefaultConfig();
        this.reloadConfig();
        try {
            ProtocolLib.config = new ProtocolConfig((Plugin)this);
        }
        catch (final Exception exception) {
            ProtocolLib.reporter.reportWarning(this, Report.newBuilder(ProtocolLib.REPORT_CANNOT_LOAD_CONFIG).error(exception));
            if (this.deleteConfig()) {
                ProtocolLib.config = new ProtocolConfig((Plugin)this);
            }
            else {
                ProtocolLib.reporter.reportWarning(this, Report.newBuilder(ProtocolLib.REPORT_CANNOT_DELETE_CONFIG));
            }
        }
        if (ProtocolLib.config.isDebug()) {
            ProtocolLib.logger.warning("Debug mode is enabled!");
        }
        if (ProtocolLib.config.isDetailedErrorReporting()) {
            detailedReporter.setDetailedReporting(true);
            ProtocolLib.logger.warning("Detailed error reporting enabled!");
        }
        try {
            this.scheduler = (Util.isUsingFolia() ? new FoliaScheduler((Plugin)this) : new DefaultScheduler((Plugin)this));
            this.scanForOtherProtocolLibJars();
            final MinecraftVersion version = this.verifyMinecraftVersion();
            this.updater = Updater.create((Plugin)this, 0, this.getFile(), Updater.UpdateType.NO_DOWNLOAD, true);
            ProtocolLib.protocolManager = PacketFilterManager.newBuilder().server(this.getServer()).library(this).minecraftVersion(version).reporter(ProtocolLib.reporter).build();
            ProtocolLibrary.init((Plugin)this, ProtocolLib.config, ProtocolLib.protocolManager, this.scheduler, ProtocolLib.reporter);
            detailedReporter.addGlobalParameter("manager", ProtocolLib.protocolManager);
            this.initializeCommands();
            this.setupBroadcastUsers("protocol.info");
        }
        catch (final Exception e) {
            ProtocolLib.reporter.reportDetailed(this, Report.newBuilder(ProtocolLib.REPORT_PLUGIN_LOAD_ERROR).error(e).callerParam(ProtocolLib.protocolManager));
            this.disablePlugin();
        }
    }
    
    private void initializeCommands() {
        for (final ProtocolCommand command : ProtocolCommand.values()) {
            try {
                switch (command.ordinal()) {
                    case 2: {
                        this.commandProtocol = new CommandProtocol(ProtocolLib.reporter, (Plugin)this, this.updater, ProtocolLib.config);
                        break;
                    }
                    case 0: {
                        this.commandFilter = new CommandFilter(ProtocolLib.reporter, (Plugin)this, ProtocolLib.config);
                        break;
                    }
                    case 1: {
                        this.commandPacket = new CommandPacket(ProtocolLib.reporter, (Plugin)this, ProtocolLib.logger, this.commandFilter, ProtocolLib.protocolManager);
                        break;
                    }
                    case 3: {
                        this.packetLogging = new PacketLogging((Plugin)this, ProtocolLib.protocolManager);
                        break;
                    }
                }
            }
            catch (final OutOfMemoryError e) {
                throw e;
            }
            catch (final LinkageError e2) {
                ProtocolLib.logger.warning("Failed to register command " + command.name() + ": " + e2);
            }
            catch (final Throwable e3) {
                ProtocolLib.reporter.reportWarning(this, Report.newBuilder(ProtocolLib.REPORT_CANNOT_REGISTER_COMMAND).messageParam(command.name(), e3.getMessage()).error(e3));
            }
        }
    }
    
    private ErrorReporter getFilteredReporter(final ErrorReporter reporter) {
        return new DelegatedErrorReporter(reporter) {
            private int lastModCount = -1;
            private Set<String> reports = new HashSet<String>();
            
            @Override
            protected Report filterReport(final Object sender, final Report report, final boolean detailed) {
                try {
                    final String canonicalName = ReportType.getReportName(sender, report.getType());
                    final String reportName = ((String)Iterables.getLast(Splitter.on("#").split((CharSequence)canonicalName))).toUpperCase();
                    if (ProtocolLib.config != null && ProtocolLib.config.getModificationCount() != this.lastModCount) {
                        this.reports = new HashSet<String>((Collection<? extends String>)ProtocolLib.config.getSuppressedReports());
                        this.lastModCount = ProtocolLib.config.getModificationCount();
                    }
                    if (this.reports.contains(canonicalName) || this.reports.contains(reportName)) {
                        return null;
                    }
                }
                catch (final Exception e) {
                    ProtocolLib.logger.warning("Error filtering reports: " + e);
                }
                return report;
            }
        };
    }
    
    private boolean deleteConfig() {
        return ProtocolLib.config.getFile().delete();
    }
    
    public void reloadConfig() {
        super.reloadConfig();
        if (ProtocolLib.config != null) {
            ProtocolLib.config.reloadConfig();
        }
    }
    
    private void setupBroadcastUsers(final String permission) {
        if (this.redirectHandler != null) {
            return;
        }
        this.redirectHandler = new Handler() {
            @Override
            public void publish(final LogRecord record) {
                if (record.getLevel().intValue() >= Level.WARNING.intValue()) {
                    ProtocolLib.this.commandPacket.broadcastMessageSilently(record.getMessage(), permission);
                }
            }
            
            @Override
            public void flush() {
            }
            
            @Override
            public void close() throws SecurityException {
            }
        };
        ProtocolLib.logger.addHandler(this.redirectHandler);
    }
    
    private void highlyVisibleError(final String... lines) {
        final Logger directLogging = Logger.getLogger("Minecraft");
        for (final String line : ChatExtensions.toFlowerBox(lines, "*", 3, 1)) {
            directLogging.severe(line);
        }
    }
    
    public void onEnable() {
        try {
            final Server server = this.getServer();
            final PluginManager manager = server.getPluginManager();
            if (ProtocolLib.protocolManager == null) {
                this.highlyVisibleError(" ProtocolLib does not support plugin reloaders! ", " Please use the built-in reload command! ");
                this.disablePlugin();
                return;
            }
            this.registerCommand("protocol", (CommandExecutor)this.commandProtocol);
            this.registerCommand("packet", (CommandExecutor)this.commandPacket);
            this.registerCommand("filter", (CommandExecutor)this.commandFilter);
            this.registerCommand("packetlog", (CommandExecutor)this.packetLogging);
            ProtocolLib.protocolManager.registerEvents(manager, (Plugin)this);
            this.createPacketTask(server);
        }
        catch (final OutOfMemoryError e) {
            throw e;
        }
        catch (final Throwable e2) {
            ProtocolLib.reporter.reportDetailed(this, Report.newBuilder(ProtocolLib.REPORT_PLUGIN_ENABLE_ERROR).error(e2));
            this.disablePlugin();
            return;
        }
        try {
            if (ProtocolLib.config.isMetricsEnabled()) {
                this.statistics = new Statistics(this);
            }
        }
        catch (final OutOfMemoryError e) {
            throw e;
        }
        catch (final IOException e3) {
            ProtocolLib.reporter.reportDetailed(this, Report.newBuilder(ProtocolLib.REPORT_METRICS_IO_ERROR).error(e3).callerParam(this.statistics));
        }
        catch (final Throwable e2) {
            ProtocolLib.reporter.reportDetailed(this, Report.newBuilder(ProtocolLib.REPORT_METRICS_GENERIC_ERROR).error(e2).callerParam(this.statistics));
        }
    }
    
    private MinecraftVersion verifyMinecraftVersion() {
        final MinecraftVersion minimum = new MinecraftVersion("1.8");
        final MinecraftVersion maximum = new MinecraftVersion("1.21.1");
        try {
            final MinecraftVersion current = new MinecraftVersion(this.getServer());
            if (!ProtocolLib.config.getIgnoreVersionCheck().equals(current.getVersion())) {
                if (current.compareTo(minimum) < 0) {
                    ProtocolLib.logger.warning("Version " + current + " is lower than the minimum " + minimum);
                }
                if (current.compareTo(maximum) > 0) {
                    ProtocolLib.logger.warning("Version " + current + " has not yet been tested! Proceed with caution.");
                }
            }
            return current;
        }
        catch (final Exception e) {
            ProtocolLib.reporter.reportWarning(this, Report.newBuilder(ProtocolLib.REPORT_CANNOT_PARSE_MINECRAFT_VERSION).error(e).messageParam(maximum));
            return maximum;
        }
    }
    
    private void scanForOtherProtocolLibJars() {
        try {
            final File loadedFile = this.getFile();
            final File pluginFolder = this.getDataFolder().getParentFile();
            final File[] candidates = pluginFolder.listFiles();
            if (candidates == null) {
                return;
            }
            final String ourName = loadedFile.getName();
            final List<String> others = new ArrayList<String>();
            for (final File candidate : candidates) {
                if (candidate.isFile()) {
                    final String jarName = candidate.getName();
                    if (!jarName.equals(ourName)) {
                        final String jarNameLower = candidate.getName().toLowerCase();
                        if (jarNameLower.startsWith("protocollib")) {
                            if (jarNameLower.endsWith(".jar")) {
                                others.add(jarName);
                            }
                        }
                    }
                }
            }
            if (!others.isEmpty()) {
                this.highlyVisibleError(" Detected multiple ProtocolLib JAR files in the plugin directory! ", " You should remove all but one of them or there will likely be undesired behavior. ", " This JAR: " + loadedFile.getName(), " Other detected JARs: " + String.join(",", others));
            }
        }
        catch (final Exception ex) {
            ProtocolLogger.debug("Failed to scan plugins directory for ProtocolLib jars", ex);
        }
    }
    
    private void registerCommand(final String name, final CommandExecutor executor) {
        try {
            if (executor == null) {
                return;
            }
            final PluginCommand command = this.getCommand(name);
            if (command == null) {
                throw new RuntimeException("plugin.yml might be corrupt.");
            }
            command.setExecutor(executor);
        }
        catch (final RuntimeException e) {
            ProtocolLib.reporter.reportWarning(this, Report.newBuilder(ProtocolLib.REPORT_CANNOT_REGISTER_COMMAND).messageParam(name, e.getMessage()).error(e));
        }
    }
    
    private void disablePlugin() {
        this.getServer().getPluginManager().disablePlugin((Plugin)this);
    }
    
    private void createPacketTask(final Server server) {
        try {
            if (this.packetTask != null) {
                throw new IllegalStateException("Packet task has already been created");
            }
            this.packetTask = this.scheduler.scheduleSyncRepeatingTask(() -> {
                final AsyncFilterManager manager = (AsyncFilterManager)ProtocolLib.protocolManager.getAsynchronousManager();
                manager.sendProcessedPackets(this.tickCounter++, true);
                this.updateConfiguration();
                if (!ProtocolLibrary.updatesDisabled() && this.tickCounter % 20 == 0) {
                    this.checkUpdates();
                }
            }, 1L, 1L);
        }
        catch (final OutOfMemoryError e) {
            throw e;
        }
        catch (final Throwable e2) {
            if (this.packetTask == null) {
                ProtocolLib.reporter.reportDetailed(this, Report.newBuilder(ProtocolLib.REPORT_CANNOT_CREATE_TIMEOUT_TASK).error(e2));
            }
        }
    }
    
    private void updateConfiguration() {
        if (ProtocolLib.config != null && ProtocolLib.config.getModificationCount() != this.configExpectedMod) {
            this.configExpectedMod = ProtocolLib.config.getModificationCount();
            ProtocolLib.protocolManager.setDebug(ProtocolLib.config.isDebug());
        }
    }
    
    private void checkUpdates() {
        final long currentTime = System.currentTimeMillis() / ProtocolLib.MILLI_PER_SECOND;
        try {
            final long updateTime = ProtocolLib.config.getAutoLastTime() + ProtocolLib.config.getAutoDelay();
            if (currentTime > updateTime && !this.updater.isChecking()) {
                if (ProtocolLib.config.isAutoDownload()) {
                    this.commandProtocol.updateVersion((CommandSender)this.getServer().getConsoleSender(), false);
                }
                else if (ProtocolLib.config.isAutoNotify()) {
                    this.commandProtocol.checkVersion((CommandSender)this.getServer().getConsoleSender(), false);
                }
                else {
                    this.commandProtocol.updateFinished();
                }
            }
        }
        catch (final Exception e) {
            ProtocolLib.reporter.reportDetailed(this, Report.newBuilder(ProtocolLib.REPORT_CANNOT_UPDATE_PLUGIN).error(e));
            ProtocolLibrary.disableUpdates();
        }
    }
    
    public void onDisable() {
        if (this.skipDisable) {
            return;
        }
        if (Util.isCurrentlyReloading()) {
            this.highlyVisibleError(" WARNING ", " RELOADING THE SERVER WHILE PROTOCOLLIB IS ENABLED MIGHT ", " LEAD TO UNEXPECTED ERRORS! ", " ", " Consider cleanly restarting your server if you encounter ", " any issues related to ProtocolLib before opening an issue ", " on GitHub! ");
        }
        if (this.packetTask != null) {
            this.packetTask.cancel();
            this.packetTask = null;
        }
        if (this.redirectHandler != null) {
            ProtocolLib.logger.removeHandler(this.redirectHandler);
        }
        if (ProtocolLib.protocolManager != null) {
            ProtocolLib.protocolManager.close();
            ProtocolLib.protocolManager = null;
            this.statistics = null;
            ProtocolLib.reporter = new BasicErrorReporter();
        }
    }
    
    public Statistics getStatistics() {
        return this.statistics;
    }
    
    public ProtocolConfig getProtocolConfig() {
        return ProtocolLib.config;
    }
    
    public ProtocolScheduler getScheduler() {
        return this.scheduler;
    }
    
    static {
        REPORT_CANNOT_DELETE_CONFIG = new ReportType("Cannot delete old ProtocolLib configuration.");
        REPORT_PLUGIN_LOAD_ERROR = new ReportType("Cannot load ProtocolLib.");
        REPORT_CANNOT_LOAD_CONFIG = new ReportType("Cannot load configuration");
        REPORT_PLUGIN_ENABLE_ERROR = new ReportType("Cannot enable ProtocolLib.");
        REPORT_METRICS_IO_ERROR = new ReportType("Unable to enable metrics due to network problems.");
        REPORT_METRICS_GENERIC_ERROR = new ReportType("Unable to enable metrics due to network problems.");
        REPORT_CANNOT_PARSE_MINECRAFT_VERSION = new ReportType("Unable to retrieve current Minecraft version. Assuming %s");
        REPORT_CANNOT_REGISTER_COMMAND = new ReportType("Cannot register command %s: %s");
        REPORT_CANNOT_CREATE_TIMEOUT_TASK = new ReportType("Unable to create packet timeout task.");
        REPORT_CANNOT_UPDATE_PLUGIN = new ReportType("Cannot perform automatic updates.");
        MILLI_PER_SECOND = TimeUnit.SECONDS.toMillis(1L);
        ProtocolLib.reporter = new BasicErrorReporter();
    }
    
    private enum ProtocolCommand
    {
        FILTER, 
        PACKET, 
        PROTOCOL, 
        LOGGING;
    }
}
