// 
// Decompiled by Procyon v0.6.0
// 

package org.black_ixx.playerpoints.libs.rosegarden.lib.bstats.bukkit;

import java.lang.reflect.Method;
import org.bukkit.entity.Player;
import java.util.Collection;
import org.black_ixx.playerpoints.libs.rosegarden.lib.bstats.charts.CustomChart;
import org.black_ixx.playerpoints.libs.rosegarden.lib.bstats.json.JsonObjectBuilder;
import java.util.function.Consumer;
import java.util.logging.Level;
import java.util.Objects;
import org.bukkit.Bukkit;
import java.io.IOException;
import java.util.UUID;
import org.bukkit.configuration.file.YamlConfiguration;
import java.io.File;
import org.bukkit.plugin.java.JavaPlugin;
import org.black_ixx.playerpoints.libs.rosegarden.lib.bstats.MetricsBase;
import org.bukkit.plugin.Plugin;

public class Metrics
{
    private final Plugin plugin;
    private final MetricsBase metricsBase;
    
    public Metrics(final JavaPlugin plugin, final int serviceId) {
        this.plugin = (Plugin)plugin;
        final File bStatsFolder = new File(plugin.getDataFolder().getParentFile(), "bStats");
        final File configFile = new File(bStatsFolder, "config.yml");
        final YamlConfiguration config = YamlConfiguration.loadConfiguration(configFile);
        if (!config.isSet("serverUuid")) {
            config.addDefault("enabled", (Object)true);
            config.addDefault("serverUuid", (Object)UUID.randomUUID().toString());
            config.addDefault("logFailedRequests", (Object)false);
            config.addDefault("logSentData", (Object)false);
            config.addDefault("logResponseStatusText", (Object)false);
            config.options().header("bStats (https://bStats.org) collects some basic information for plugin authors, like how\nmany people use their plugin and their total player count. It's recommended to keep bStats\nenabled, but if you're not comfortable with this, you can turn this setting off. There is no\nperformance penalty associated with having metrics enabled, and data sent to bStats is fully\nanonymous.").copyDefaults(true);
            try {
                config.save(configFile);
            }
            catch (final IOException ex) {}
        }
        final boolean enabled = config.getBoolean("enabled", true);
        final String serverUUID = config.getString("serverUuid");
        final boolean logErrors = config.getBoolean("logFailedRequests", false);
        final boolean logSentData = config.getBoolean("logSentData", false);
        final boolean logResponseStatusText = config.getBoolean("logResponseStatusText", false);
        final String platform = "bukkit";
        final String serverUuid = serverUUID;
        final boolean enabled2 = enabled;
        final Consumer<JsonObjectBuilder> appendPlatformDataConsumer = this::appendPlatformData;
        final Consumer<JsonObjectBuilder> appendServiceDataConsumer = this::appendServiceData;
        final Consumer submitTaskConsumer = submitDataTask -> Bukkit.getScheduler().runTask((Plugin)plugin, submitDataTask);
        Objects.requireNonNull(plugin);
        this.metricsBase = new MetricsBase(platform, serverUuid, serviceId, enabled2, appendPlatformDataConsumer, appendServiceDataConsumer, submitTaskConsumer, plugin::isEnabled, (message, error) -> this.plugin.getLogger().log(Level.WARNING, message, error), message -> this.plugin.getLogger().log(Level.INFO, message), logErrors, logSentData, logResponseStatusText);
    }
    
    public void shutdown() {
        this.metricsBase.shutdown();
    }
    
    public void addCustomChart(final CustomChart chart) {
        this.metricsBase.addCustomChart(chart);
    }
    
    private void appendPlatformData(final JsonObjectBuilder builder) {
        builder.appendField("playerAmount", this.getPlayerAmount());
        builder.appendField("onlineMode", Bukkit.getOnlineMode() ? 1 : 0);
        builder.appendField("bukkitVersion", Bukkit.getVersion());
        builder.appendField("bukkitName", Bukkit.getName());
        builder.appendField("javaVersion", System.getProperty("java.version"));
        builder.appendField("osName", System.getProperty("os.name"));
        builder.appendField("osArch", System.getProperty("os.arch"));
        builder.appendField("osVersion", System.getProperty("os.version"));
        builder.appendField("coreCount", Runtime.getRuntime().availableProcessors());
    }
    
    private void appendServiceData(final JsonObjectBuilder builder) {
        builder.appendField("pluginVersion", this.plugin.getDescription().getVersion());
    }
    
    private int getPlayerAmount() {
        try {
            final Method onlinePlayersMethod = Class.forName("org.bukkit.Server").getMethod("getOnlinePlayers", (Class<?>[])new Class[0]);
            return onlinePlayersMethod.getReturnType().equals(Collection.class) ? ((Collection)onlinePlayersMethod.invoke(Bukkit.getServer(), new Object[0])).size() : ((Player[])onlinePlayersMethod.invoke(Bukkit.getServer(), new Object[0])).length;
        }
        catch (final Exception e) {
            return Bukkit.getOnlinePlayers().size();
        }
    }
}
