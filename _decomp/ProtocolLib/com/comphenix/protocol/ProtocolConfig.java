// 
// Decompiled by Procyon v0.6.0
// 

package com.comphenix.protocol;

import java.util.ArrayList;
import java.util.Collection;
import com.google.common.collect.ImmutableList;
import java.io.File;
import java.io.IOException;
import com.google.common.io.Files;
import java.nio.charset.StandardCharsets;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.configuration.Configuration;
import org.bukkit.plugin.Plugin;

public class ProtocolConfig
{
    private static final String LAST_UPDATE_FILE = "lastupdate";
    private static final String SECTION_GLOBAL = "global";
    private static final String SECTION_AUTOUPDATER = "auto updater";
    private static final String METRICS_ENABLED = "metrics";
    private static final String IGNORE_VERSION_CHECK = "ignore version check";
    private static final String DEBUG_MODE_ENABLED = "debug";
    private static final String DETAILED_ERROR = "detailed error";
    private static final String CHAT_WARNINGS = "chat warnings";
    private static final String SCRIPT_ENGINE_NAME = "script engine";
    private static final String SUPPRESSED_REPORTS = "suppressed reports";
    private static final String UPDATER_NOTIFY = "notify";
    private static final String UPDATER_DOWNLAD = "download";
    private static final String UPDATER_DELAY = "delay";
    private static final long DEFAULT_UPDATER_DELAY = 43200L;
    private Plugin plugin;
    private Configuration config;
    private boolean loadingSections;
    private ConfigurationSection global;
    private ConfigurationSection updater;
    private long lastUpdateTime;
    private boolean configChanged;
    private boolean valuesChanged;
    private int modCount;
    
    public ProtocolConfig(final Plugin plugin) {
        this.plugin = plugin;
        this.reloadConfig();
    }
    
    public void reloadConfig() {
        this.configChanged = false;
        this.valuesChanged = false;
        ++this.modCount;
        this.config = (Configuration)this.plugin.getConfig();
        this.lastUpdateTime = this.loadLastUpdate();
        this.loadSections(!this.loadingSections);
    }
    
    private long loadLastUpdate() {
        final File dataFile = this.getLastUpdateFile();
        if (dataFile.exists()) {
            try {
                return Long.parseLong(Files.toString(dataFile, StandardCharsets.UTF_8));
            }
            catch (final NumberFormatException e) {
                this.plugin.getLogger().warning("Cannot parse " + dataFile + " as a number.");
            }
            catch (final IOException e2) {
                this.plugin.getLogger().warning("Cannot read " + dataFile);
            }
        }
        return 0L;
    }
    
    private void saveLastUpdate(final long value) {
        final File dataFile = this.getLastUpdateFile();
        dataFile.getParentFile().mkdirs();
        if (dataFile.exists()) {
            dataFile.delete();
        }
        try {
            Files.write((CharSequence)Long.toString(value), dataFile, StandardCharsets.UTF_8);
        }
        catch (final IOException e) {
            throw new RuntimeException("Cannot write " + dataFile, e);
        }
    }
    
    private File getLastUpdateFile() {
        return new File(this.plugin.getDataFolder(), "lastupdate");
    }
    
    private void loadSections(final boolean copyDefaults) {
        if (this.config != null) {
            this.global = this.config.getConfigurationSection("global");
        }
        if (this.global != null) {
            this.updater = this.global.getConfigurationSection("auto updater");
            if (this.updater.getValues(true).isEmpty()) {
                this.plugin.getLogger().warning("Updater section is missing, regenerate your config!");
            }
        }
        if (copyDefaults && (!this.getFile().exists() || this.global == null || this.updater == null)) {
            this.loadingSections = true;
            if (this.config != null) {
                this.config.options().copyDefaults(true);
            }
            this.plugin.saveDefaultConfig();
            this.plugin.reloadConfig();
            this.loadingSections = false;
            this.plugin.getLogger().info("Created default configuration.");
        }
    }
    
    private void setConfig(final ConfigurationSection section, final String path, final Object value) {
        this.configChanged = true;
        section.set(path, value);
    }
    
    private <T> T getGlobalValue(final String path, final T def) {
        try {
            return (T)this.global.get(path, (Object)def);
        }
        catch (final Throwable ex) {
            return def;
        }
    }
    
    private <T> T getUpdaterValue(final String path, final T def) {
        try {
            return (T)this.updater.get(path, (Object)def);
        }
        catch (final Throwable ex) {
            return def;
        }
    }
    
    public File getFile() {
        return new File(this.plugin.getDataFolder(), "config.yml");
    }
    
    public boolean isDetailedErrorReporting() {
        return this.getGlobalValue("detailed error", false);
    }
    
    public boolean isChatWarnings() {
        return this.getGlobalValue("chat warnings", true);
    }
    
    public boolean isAutoNotify() {
        return this.getUpdaterValue("notify", true);
    }
    
    public boolean isAutoDownload() {
        return this.updater != null && this.getUpdaterValue("download", false);
    }
    
    public boolean isDebug() {
        return this.getGlobalValue("debug", false);
    }
    
    public void setDebug(final boolean value) {
        this.setConfig(this.global, "debug", value);
        ++this.modCount;
    }
    
    public ImmutableList<String> getSuppressedReports() {
        return (ImmutableList<String>)ImmutableList.copyOf((Collection)this.getGlobalValue("suppressed reports", new ArrayList()));
    }
    
    public long getAutoDelay() {
        return Math.max(this.getUpdaterValue("delay", 0), 43200L);
    }
    
    public String getIgnoreVersionCheck() {
        return this.getGlobalValue("ignore version check", "");
    }
    
    public boolean isMetricsEnabled() {
        return this.getGlobalValue("metrics", true);
    }
    
    public long getAutoLastTime() {
        return this.lastUpdateTime;
    }
    
    public void setAutoLastTime(final long lastTimeSeconds) {
        this.valuesChanged = true;
        this.lastUpdateTime = lastTimeSeconds;
    }
    
    public String getScriptEngineName() {
        return this.getGlobalValue("script engine", "JavaScript");
    }
    
    public void setScriptEngineName(final String name) {
        this.setConfig(this.global, "script engine", name);
        ++this.modCount;
    }
    
    public int getModificationCount() {
        return this.modCount;
    }
    
    public void saveAll() {
        if (this.valuesChanged) {
            this.saveLastUpdate(this.lastUpdateTime);
        }
        if (this.configChanged) {
            this.plugin.saveConfig();
        }
        this.valuesChanged = false;
        this.configChanged = false;
    }
}
