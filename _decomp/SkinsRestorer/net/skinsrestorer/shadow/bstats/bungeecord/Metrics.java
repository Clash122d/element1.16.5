// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shadow.bstats.bungeecord;

import net.skinsrestorer.shadow.bstats.json.JsonObjectBuilder;
import net.skinsrestorer.shadow.bstats.charts.CustomChart;
import java.io.Writer;
import java.io.BufferedWriter;
import java.io.FileWriter;
import net.md_5.bungee.config.Configuration;
import net.md_5.bungee.config.ConfigurationProvider;
import net.md_5.bungee.config.YamlConfiguration;
import java.util.UUID;
import java.io.File;
import java.util.function.Consumer;
import java.io.IOException;
import java.util.logging.Level;
import net.skinsrestorer.shadow.bstats.MetricsBase;
import net.md_5.bungee.api.plugin.Plugin;

public class Metrics
{
    private final Plugin plugin;
    private final MetricsBase metricsBase;
    private boolean enabled;
    private String serverUUID;
    private boolean logErrors;
    private boolean logSentData;
    private boolean logResponseStatusText;
    
    public Metrics(final Plugin plugin, final int serviceId) {
        this.logErrors = false;
        this.plugin = plugin;
        try {
            this.loadConfig();
        }
        catch (final IOException e) {
            plugin.getLogger().log(Level.WARNING, "Failed to load bStats config!", e);
            this.metricsBase = null;
            return;
        }
        this.metricsBase = new MetricsBase("bungeecord", this.serverUUID, serviceId, this.enabled, this::appendPlatformData, this::appendServiceData, null, () -> true, (message, error) -> this.plugin.getLogger().log(Level.WARNING, message, error), message -> this.plugin.getLogger().log(Level.INFO, message), this.logErrors, this.logSentData, this.logResponseStatusText);
    }
    
    private void loadConfig() throws IOException {
        final File bStatsFolder = new File(this.plugin.getDataFolder().getParentFile(), "bStats");
        bStatsFolder.mkdirs();
        final File configFile = new File(bStatsFolder, "config.yml");
        if (!configFile.exists()) {
            this.writeFile(configFile, "# bStats (https://bStats.org) collects some basic information for plugin authors, like how", "# many people use their plugin and their total player count. It's recommended to keep bStats", "# enabled, but if you're not comfortable with this, you can turn this setting off. There is no", "# performance penalty associated with having metrics enabled, and data sent to bStats is fully", "# anonymous.", "enabled: true", "serverUuid: \"" + UUID.randomUUID() + "\"", "logFailedRequests: false", "logSentData: false", "logResponseStatusText: false");
        }
        final Configuration configuration = ConfigurationProvider.getProvider((Class)YamlConfiguration.class).load(configFile);
        this.enabled = configuration.getBoolean("enabled", true);
        this.serverUUID = configuration.getString("serverUuid");
        this.logErrors = configuration.getBoolean("logFailedRequests", false);
        this.logSentData = configuration.getBoolean("logSentData", false);
        this.logResponseStatusText = configuration.getBoolean("logResponseStatusText", false);
    }
    
    private void writeFile(final File file, final String... lines) throws IOException {
        try (final BufferedWriter bufferedWriter = new BufferedWriter(new FileWriter(file))) {
            for (final String line : lines) {
                bufferedWriter.write(line);
                bufferedWriter.newLine();
            }
        }
    }
    
    public void shutdown() {
        this.metricsBase.shutdown();
    }
    
    public void addCustomChart(final CustomChart chart) {
        this.metricsBase.addCustomChart(chart);
    }
    
    private void appendPlatformData(final JsonObjectBuilder builder) {
        builder.appendField("playerAmount", this.plugin.getProxy().getOnlineCount());
        builder.appendField("managedServers", this.plugin.getProxy().getServers().size());
        builder.appendField("onlineMode", this.plugin.getProxy().getConfig().isOnlineMode() ? 1 : 0);
        builder.appendField("bungeecordVersion", this.plugin.getProxy().getVersion());
        builder.appendField("bungeecordName", this.plugin.getProxy().getName());
        builder.appendField("javaVersion", System.getProperty("java.version"));
        builder.appendField("osName", System.getProperty("os.name"));
        builder.appendField("osArch", System.getProperty("os.arch"));
        builder.appendField("osVersion", System.getProperty("os.version"));
        builder.appendField("coreCount", Runtime.getRuntime().availableProcessors());
    }
    
    private void appendServiceData(final JsonObjectBuilder builder) {
        builder.appendField("pluginVersion", this.plugin.getDescription().getVersion());
    }
}
