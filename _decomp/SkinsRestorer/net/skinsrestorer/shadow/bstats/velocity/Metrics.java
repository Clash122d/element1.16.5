// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shadow.bstats.velocity;

import com.google.inject.Inject;
import com.velocitypowered.api.plugin.annotation.DataDirectory;
import net.skinsrestorer.shadow.bstats.charts.CustomChart;
import java.util.function.BiConsumer;
import java.util.function.Supplier;
import net.skinsrestorer.shadow.bstats.json.JsonObjectBuilder;
import java.io.File;
import java.util.function.Consumer;
import java.util.Objects;
import java.io.IOException;
import net.skinsrestorer.shadow.bstats.config.MetricsConfig;
import java.nio.file.Path;
import org.slf4j.Logger;
import net.skinsrestorer.shadow.bstats.MetricsBase;
import com.velocitypowered.api.proxy.ProxyServer;
import com.velocitypowered.api.plugin.PluginContainer;

public class Metrics
{
    private final PluginContainer pluginContainer;
    private final ProxyServer server;
    private MetricsBase metricsBase;
    
    private Metrics(final Object plugin, final ProxyServer server, final Logger logger, final Path dataDirectory, final int serviceId) {
        this.pluginContainer = server.getPluginManager().fromInstance(plugin).orElseThrow(() -> new IllegalArgumentException("The provided instance is not a plugin"));
        this.server = server;
        final File configFile = dataDirectory.getParent().resolve("bStats").resolve("config.txt").toFile();
        MetricsConfig config;
        try {
            config = new MetricsConfig(configFile, true);
        }
        catch (final IOException e) {
            logger.error("Failed to create bStats config", (Throwable)e);
            return;
        }
        final String platform = "velocity";
        final String serverUUID = config.getServerUUID();
        final boolean enabled = config.isEnabled();
        final Consumer<JsonObjectBuilder> appendPlatformDataConsumer = this::appendPlatformData;
        final Consumer<JsonObjectBuilder> appendServiceDataConsumer = this::appendServiceData;
        final Consumer submitTaskConsumer = task -> server.getScheduler().buildTask(plugin, task).schedule();
        final Supplier<Boolean> checkServiceEnabledSupplier = () -> true;
        Objects.requireNonNull(logger);
        final BiConsumer<String, Throwable> errorLogger = logger::warn;
        Objects.requireNonNull(logger);
        this.metricsBase = new MetricsBase(platform, serverUUID, serviceId, enabled, appendPlatformDataConsumer, appendServiceDataConsumer, submitTaskConsumer, checkServiceEnabledSupplier, errorLogger, logger::info, config.isLogErrorsEnabled(), config.isLogSentDataEnabled(), config.isLogResponseStatusTextEnabled());
        if (!config.didExistBefore()) {
            logger.info("Velocity and some of its plugins collect metrics and send them to bStats (https://bStats.org).");
            logger.info("bStats collects some basic information for plugin authors, like how many people use");
            logger.info("their plugin and their total player count. It's recommend to keep bStats enabled, but");
            logger.info("if you're not comfortable with this, you can opt-out by editing the config.txt file in");
            logger.info("the '/plugins/bStats/' folder and setting enabled to false.");
        }
    }
    
    public void shutdown() {
        this.metricsBase.shutdown();
    }
    
    public void addCustomChart(final CustomChart chart) {
        if (this.metricsBase != null) {
            this.metricsBase.addCustomChart(chart);
        }
    }
    
    private void appendPlatformData(final JsonObjectBuilder builder) {
        builder.appendField("playerAmount", this.server.getPlayerCount());
        builder.appendField("managedServers", this.server.getAllServers().size());
        builder.appendField("onlineMode", this.server.getConfiguration().isOnlineMode() ? 1 : 0);
        builder.appendField("velocityVersionVersion", this.server.getVersion().getVersion());
        builder.appendField("velocityVersionName", this.server.getVersion().getName());
        builder.appendField("velocityVersionVendor", this.server.getVersion().getVendor());
        builder.appendField("javaVersion", System.getProperty("java.version"));
        builder.appendField("osName", System.getProperty("os.name"));
        builder.appendField("osArch", System.getProperty("os.arch"));
        builder.appendField("osVersion", System.getProperty("os.version"));
        builder.appendField("coreCount", Runtime.getRuntime().availableProcessors());
    }
    
    private void appendServiceData(final JsonObjectBuilder builder) {
        builder.appendField("pluginVersion", this.pluginContainer.getDescription().getVersion().orElse("unknown"));
    }
    
    public static class Factory
    {
        private final ProxyServer server;
        private final Logger logger;
        private final Path dataDirectory;
        
        @Inject
        private Factory(final ProxyServer server, final Logger logger, @DataDirectory final Path dataDirectory) {
            this.server = server;
            this.logger = logger;
            this.dataDirectory = dataDirectory;
        }
        
        public Metrics make(final Object plugin, final int serviceId) {
            return new Metrics(plugin, this.server, this.logger, this.dataDirectory, serviceId, null);
        }
    }
}
