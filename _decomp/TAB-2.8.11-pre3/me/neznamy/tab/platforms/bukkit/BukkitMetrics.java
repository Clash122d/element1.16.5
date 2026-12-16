// 
// Decompiled by Procyon v0.6.0
// 

package me.neznamy.tab.platforms.bukkit;

import java.util.logging.Level;
import java.lang.reflect.InvocationTargetException;
import org.bukkit.plugin.RegisteredServiceProvider;
import org.json.simple.JSONArray;
import org.json.simple.JSONObject;
import java.util.TimerTask;
import java.util.Timer;
import java.util.Iterator;
import me.neznamy.tab.shared.ProtocolVersion;
import me.neznamy.tab.shared.TAB;
import java.util.concurrent.Callable;
import org.bukkit.plugin.Plugin;
import org.bukkit.plugin.ServicePriority;
import org.bukkit.Bukkit;
import java.io.IOException;
import java.util.UUID;
import org.bukkit.configuration.file.YamlConfiguration;
import java.io.File;
import me.neznamy.tab.shared.features.Metrics;

public class BukkitMetrics extends Metrics
{
    private Main plugin;
    
    public BukkitMetrics(final Main plugin) {
        super("https://bStats.org/submitData/bukkit");
        if (plugin == null) {
            throw new IllegalArgumentException("Plugin cannot be null!");
        }
        this.plugin = plugin;
        final File bStatsFolder = new File(plugin.getDataFolder().getParentFile(), "bStats");
        final File configFile = new File(bStatsFolder, "config.yml");
        final YamlConfiguration config = YamlConfiguration.loadConfiguration(configFile);
        if (!config.isSet("serverUuid")) {
            config.addDefault("enabled", (Object)true);
            config.addDefault("serverUuid", (Object)UUID.randomUUID().toString());
            config.addDefault("logFailedRequests", (Object)false);
            config.addDefault("logSentData", (Object)false);
            config.addDefault("logResponseStatusText", (Object)false);
            config.options().header("bStats collects some data for plugin authors like how many servers are using their plugins.\nTo honor their work, you should not disable it.\nThis has nearly no effect on the server performance!\nCheck out https://bStats.org/ to learn more :)").copyDefaults(true);
            try {
                config.save(configFile);
            }
            catch (final IOException ex) {}
        }
        this.enabled = config.getBoolean("enabled", true);
        this.serverUUID = config.getString("serverUuid");
        this.logFailedRequests = config.getBoolean("logFailedRequests", false);
        this.logSentData = config.getBoolean("logSentData", false);
        this.logResponseStatusText = config.getBoolean("logResponseStatusText", false);
        if (this.enabled) {
            boolean found = false;
            for (final Class<?> service : Bukkit.getServicesManager().getKnownServices()) {
                try {
                    service.getField("B_STATS_VERSION");
                    found = true;
                }
                catch (final NoSuchFieldException ex2) {
                    continue;
                }
                break;
            }
            Bukkit.getServicesManager().register((Class)BukkitMetrics.class, (Object)this, (Plugin)plugin, ServicePriority.Normal);
            if (!found) {
                this.startSubmitting();
            }
        }
        this.addCustomChart(new SimplePie("unlimited_nametag_mode_enabled", new Callable<String>() {
            @Override
            public String call() {
                return TAB.getInstance().getFeatureManager().isFeatureEnabled("nametagx") ? "Yes" : "No";
            }
        }));
        this.addCustomChart(new SimplePie("placeholderapi", new Callable<String>() {
            @Override
            public String call() {
                return Bukkit.getPluginManager().isPluginEnabled("PlaceholderAPI") ? "Yes" : "No";
            }
        }));
        this.addCustomChart(new SimplePie("permission_system", new Callable<String>() {
            @Override
            public String call() {
                return TAB.getInstance().getPermissionPlugin().getName();
            }
        }));
        this.addCustomChart(new SimplePie("server_version", new Callable<String>() {
            @Override
            public String call() {
                return "1." + ProtocolVersion.SERVER_VERSION.getMinorVersion() + ".x";
            }
        }));
    }
    
    private void startSubmitting() {
        final Timer timer = new Timer(true);
        timer.scheduleAtFixedRate(new TimerTask() {
            @Override
            public void run() {
                if (!BukkitMetrics.this.plugin.isEnabled()) {
                    timer.cancel();
                    return;
                }
                Bukkit.getScheduler().runTask((Plugin)BukkitMetrics.this.plugin, () -> BukkitMetrics.this.submitData());
            }
        }, 300000L, 1800000L);
    }
    
    private JSONObject getServerData() {
        final int playerAmount = TAB.getInstance().getPlayers().size();
        final int onlineMode = Bukkit.getOnlineMode() ? 1 : 0;
        final String bukkitVersion = Bukkit.getVersion();
        final String javaVersion = System.getProperty("java.version");
        final String osName = System.getProperty("os.name");
        final String osArch = System.getProperty("os.arch");
        final String osVersion = System.getProperty("os.version");
        final int coreCount = Runtime.getRuntime().availableProcessors();
        final JSONObject data = new JSONObject();
        data.put("serverUUID", this.serverUUID);
        data.put("playerAmount", playerAmount);
        data.put("onlineMode", onlineMode);
        data.put("bukkitVersion", bukkitVersion);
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
        for (final Class<?> service : Bukkit.getServicesManager().getKnownServices()) {
            try {
                service.getField("B_STATS_VERSION");
                for (final RegisteredServiceProvider<?> provider : Bukkit.getServicesManager().getRegistrations((Class)service)) {
                    try {
                        pluginData.add(provider.getService().getMethod("getPluginData", (Class[])new Class[0]).invoke(provider.getProvider(), new Object[0]));
                    }
                    catch (final NullPointerException ex) {}
                    catch (final NoSuchMethodException ex2) {}
                    catch (final IllegalAccessException ex3) {}
                    catch (final InvocationTargetException ex4) {}
                }
            }
            catch (final NoSuchFieldException ex5) {}
        }
        data.put("plugins", pluginData);
        new Thread(new Runnable() {
            @Override
            public void run() {
                try {
                    BukkitMetrics.this.sendData(data, BukkitMetrics.this.logResponseStatusText);
                }
                catch (final Throwable e) {
                    if (BukkitMetrics.this.logFailedRequests) {
                        BukkitMetrics.this.plugin.getLogger().log(Level.WARNING, "Could not submit plugin stats of " + BukkitMetrics.this.plugin.getName(), e);
                    }
                }
            }
        }).start();
    }
}
