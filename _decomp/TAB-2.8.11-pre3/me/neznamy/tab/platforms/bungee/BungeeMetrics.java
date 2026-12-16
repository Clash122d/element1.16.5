// 
// Decompiled by Procyon v0.6.0
// 

package me.neznamy.tab.platforms.bungee;

import java.util.ArrayList;
import java.io.Writer;
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.Reader;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import net.md_5.bungee.config.Configuration;
import java.nio.file.Path;
import net.md_5.bungee.config.ConfigurationProvider;
import net.md_5.bungee.config.YamlConfiguration;
import java.util.UUID;
import java.io.File;
import java.util.Iterator;
import org.json.simple.JSONArray;
import org.json.simple.JSONObject;
import java.util.concurrent.TimeUnit;
import me.neznamy.tab.shared.TAB;
import java.util.concurrent.Callable;
import java.util.logging.Level;
import java.util.List;
import net.md_5.bungee.api.plugin.Plugin;
import me.neznamy.tab.shared.features.Metrics;

public class BungeeMetrics extends Metrics
{
    private Plugin plugin;
    private static final List<Object> knownMetricsInstances;
    
    public BungeeMetrics(final Plugin plugin) {
        super("https://bStats.org/submitData/bungeecord");
        this.plugin = plugin;
        try {
            this.loadConfig();
        }
        catch (final Throwable e) {
            plugin.getLogger().log(Level.WARNING, "Failed to load bStats config!", e);
            return;
        }
        if (!this.enabled) {
            return;
        }
        final Class<?> usedMetricsClass = this.getFirstBStatsClass();
        if (usedMetricsClass == null) {
            return;
        }
        if (usedMetricsClass == this.getClass()) {
            linkMetrics(this);
            this.startSubmitting();
        }
        else {
            try {
                usedMetricsClass.getMethod("linkMetrics", Object.class).invoke(null, this);
            }
            catch (final Throwable e2) {
                if (this.logFailedRequests) {
                    plugin.getLogger().log(Level.WARNING, "Failed to link to first metrics class " + usedMetricsClass.getName() + "!", e2);
                }
            }
        }
        this.addCustomChart(new SimplePie("permission_system", new Callable<String>() {
            @Override
            public String call() {
                return TAB.getInstance().getPermissionPlugin().getName();
            }
        }));
        this.addCustomChart(new SimplePie("global_playerlist_enabled", new Callable<String>() {
            @Override
            public String call() {
                return TAB.getInstance().getFeatureManager().isFeatureEnabled("globalplayerlist") ? "Yes" : "No";
            }
        }));
    }
    
    public static void linkMetrics(final Object metrics) {
        BungeeMetrics.knownMetricsInstances.add(metrics);
    }
    
    private void startSubmitting() {
        this.plugin.getProxy().getScheduler().schedule(this.plugin, () -> this.submitData(), 2L, 30L, TimeUnit.MINUTES);
    }
    
    private JSONObject getServerData() {
        int playerAmount = this.plugin.getProxy().getOnlineCount();
        playerAmount = ((playerAmount > 500) ? 500 : playerAmount);
        final int onlineMode = this.plugin.getProxy().getConfig().isOnlineMode() ? 1 : 0;
        final String bungeecordVersion = this.plugin.getProxy().getVersion();
        final int managedServers = this.plugin.getProxy().getServers().size();
        final String javaVersion = System.getProperty("java.version");
        final String osName = System.getProperty("os.name");
        final String osArch = System.getProperty("os.arch");
        final String osVersion = System.getProperty("os.version");
        final int coreCount = Runtime.getRuntime().availableProcessors();
        final JSONObject data = new JSONObject();
        data.put("serverUUID", this.serverUUID);
        data.put("playerAmount", playerAmount);
        data.put("managedServers", managedServers);
        data.put("onlineMode", onlineMode);
        data.put("bungeecordVersion", bungeecordVersion);
        data.put("javaVersion", javaVersion);
        data.put("osName", osName);
        data.put("osArch", osArch);
        data.put("osVersion", osVersion);
        data.put("coreCount", coreCount);
        return data;
    }
    
    private void submitData() {
        final JSONObject data = this.getServerData();
        final JSONArray pluginData = new JSONArray();
        for (final Object metrics : BungeeMetrics.knownMetricsInstances) {
            try {
                final Object plugin = metrics.getClass().getMethod("getPluginData", (Class<?>[])new Class[0]).invoke(metrics, new Object[0]);
                if (!(plugin instanceof JSONObject)) {
                    continue;
                }
                pluginData.add((JSONObject)plugin);
            }
            catch (final Exception ex) {}
        }
        data.put("plugins", pluginData);
        try {
            this.sendData(data, this.logResponseStatusText);
        }
        catch (final Throwable e) {
            if (this.logFailedRequests) {
                this.plugin.getLogger().log(Level.WARNING, "Could not submit plugin stats!", e);
            }
        }
    }
    
    private void loadConfig() throws IOException {
        final Path configPath = this.plugin.getDataFolder().toPath().getParent().resolve("bStats");
        configPath.toFile().mkdirs();
        final File configFile = new File(configPath.toFile(), "config.yml");
        if (!configFile.exists()) {
            this.writeFile(configFile, "#bStats collects some data for plugin authors like how many servers are using their plugins.", "#To honor their work, you should not disable it.", "#This has nearly no effect on the server performance!", "#Check out https://bStats.org/ to learn more :)", "enabled: true", "serverUuid: \"" + UUID.randomUUID().toString() + "\"", "logFailedRequests: false", "logSentData: false", "logResponseStatusText: false");
        }
        final Configuration configuration = ConfigurationProvider.getProvider((Class)YamlConfiguration.class).load(configFile);
        this.enabled = configuration.getBoolean("enabled", true);
        this.serverUUID = configuration.getString("serverUuid");
        this.logFailedRequests = configuration.getBoolean("logFailedRequests", false);
        this.logSentData = configuration.getBoolean("logSentData", false);
        this.logResponseStatusText = configuration.getBoolean("logResponseStatusText", false);
    }
    
    private Class<?> getFirstBStatsClass() {
        final Path configPath = this.plugin.getDataFolder().toPath().getParent().resolve("bStats");
        configPath.toFile().mkdirs();
        final File tempFile = new File(configPath.toFile(), "temp.txt");
        try {
            final String className = this.readFile(tempFile);
            if (className != null) {
                try {
                    return Class.forName(className);
                }
                catch (final ClassNotFoundException ex) {}
            }
            this.writeFile(tempFile, this.getClass().getName());
            return this.getClass();
        }
        catch (final Throwable e) {
            if (this.logFailedRequests) {
                this.plugin.getLogger().log(Level.WARNING, "Failed to get first bStats class!", e);
            }
            return null;
        }
    }
    
    private String readFile(final File file) throws IOException {
        if (!file.exists()) {
            return null;
        }
        BufferedReader bufferedReader = null;
        try {
            final FileReader fileReader = new FileReader(file);
            bufferedReader = new BufferedReader(fileReader);
            return bufferedReader.readLine();
        }
        catch (final Throwable e) {
            return null;
        }
        finally {
            if (bufferedReader != null) {
                bufferedReader.close();
            }
        }
    }
    
    private void writeFile(final File file, final String... lines) throws IOException {
        if (!file.exists()) {
            file.createNewFile();
        }
        try {
            final FileWriter fileWriter = new FileWriter(file);
            final BufferedWriter bufferedWriter = new BufferedWriter(fileWriter);
            for (final String line : lines) {
                bufferedWriter.write(line);
                bufferedWriter.newLine();
            }
            bufferedWriter.close();
        }
        catch (final Throwable t) {}
    }
    
    static {
        knownMetricsInstances = new ArrayList<Object>();
    }
}
