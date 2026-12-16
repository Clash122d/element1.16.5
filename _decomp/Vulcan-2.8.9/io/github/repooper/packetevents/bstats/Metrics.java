// 
// Decompiled by Procyon v0.6.0
// 

package io.github.repooper.packetevents.bstats;

import me.frep.vulcan.spigot.Vulcan_a;
import java.lang.invoke.MethodHandles;
import java.util.logging.Level;
import java.lang.reflect.Method;
import org.bukkit.entity.Player;
import java.util.Collection;
import org.bukkit.Bukkit;
import java.util.function.BiConsumer;
import java.util.function.Supplier;
import java.util.function.Consumer;
import java.io.IOException;
import java.util.UUID;
import org.bukkit.configuration.file.YamlConfiguration;
import java.io.File;
import org.bukkit.plugin.java.JavaPlugin;
import org.bukkit.plugin.Plugin;

public class Metrics
{
    private final Plugin plugin;
    private final Metrics$MetricsBase metricsBase;
    private static final long a;
    
    public Metrics(final JavaPlugin plugin, final int n) {
        this.plugin = (Plugin)plugin;
        final File file = new File(new File(plugin.getDataFolder().getParentFile(), "bStats"), "config.yml");
        final YamlConfiguration loadConfiguration = YamlConfiguration.loadConfiguration(file);
        Label_0143: {
            try {
                if (!loadConfiguration.isSet("serverUuid")) {
                    loadConfiguration.addDefault("enabled", (Object)true);
                    loadConfiguration.addDefault("serverUuid", (Object)UUID.randomUUID().toString());
                    loadConfiguration.addDefault("logFailedRequests", (Object)false);
                    loadConfiguration.addDefault("logSentData", (Object)false);
                    loadConfiguration.addDefault("logResponseStatusText", (Object)false);
                    loadConfiguration.options().header("bStats (https://bStats.org) collects some basic information for plugin authors, like how\nmany people use their plugin and their total player count. It's recommended to keep bStats\nenabled, but if you're not comfortable with this, you can turn this setting off. There is no\nperformance penalty associated with having metrics enabled, and data sent to bStats is fully\nanonymous.").copyDefaults(true);
                    final YamlConfiguration yamlConfiguration = loadConfiguration;
                    final File file2 = file;
                    yamlConfiguration.save(file2);
                }
                break Label_0143;
            }
            catch (final RuntimeException ex) {
                throw a(ex);
            }
            try {
                final YamlConfiguration yamlConfiguration = loadConfiguration;
                final File file2 = file;
                yamlConfiguration.save(file2);
            }
            catch (final IOException ex2) {}
        }
        this.metricsBase = new Metrics$MetricsBase("bukkit", loadConfiguration.getString("serverUuid"), n, loadConfiguration.getBoolean("enabled", true), this::appendPlatformData, this::appendServiceData, Metrics::lambda$new$0, plugin::isEnabled, this::lambda$new$1, this::lambda$new$2, loadConfiguration.getBoolean("logFailedRequests", false), loadConfiguration.getBoolean("logSentData", false), loadConfiguration.getBoolean("logResponseStatusText", false));
    }
    
    public void addCustomChart(final Metrics$CustomChart metrics$CustomChart) {
        this.metricsBase.Vulcan_g(new Object[] { metrics$CustomChart });
    }
    
    private void appendPlatformData(final Metrics$JsonObjectBuilder metrics$JsonObjectBuilder) {
        final long n = Metrics.a ^ 0x254AE526F225L;
        final long n2 = n ^ 0x6CC52645EB57L;
        final long l = n ^ 0x425F9C9D8817L;
        String s = null;
        int i = 0;
        Label_0081: {
            try {
                metrics$JsonObjectBuilder.Vulcan_N(new Object[] { "playerAmount", this.getPlayerAmount(), l });
                s = "onlineMode";
                if (Bukkit.getOnlineMode()) {
                    i = 1;
                    break Label_0081;
                }
            }
            catch (final RuntimeException ex) {
                throw a(ex);
            }
            i = 0;
        }
        metrics$JsonObjectBuilder.Vulcan_N(new Object[] { s, i, l });
        metrics$JsonObjectBuilder.Vulcan_K(new Object[] { "bukkitVersion", Bukkit.getVersion(), n2 });
        metrics$JsonObjectBuilder.Vulcan_K(new Object[] { "bukkitName", Bukkit.getName(), n2 });
        metrics$JsonObjectBuilder.Vulcan_K(new Object[] { "javaVersion", System.getProperty("java.version"), n2 });
        metrics$JsonObjectBuilder.Vulcan_K(new Object[] { "osName", System.getProperty("os.name"), n2 });
        metrics$JsonObjectBuilder.Vulcan_K(new Object[] { "osArch", System.getProperty("os.arch"), n2 });
        metrics$JsonObjectBuilder.Vulcan_K(new Object[] { "osVersion", System.getProperty("os.version"), n2 });
        metrics$JsonObjectBuilder.Vulcan_N(new Object[] { "coreCount", Runtime.getRuntime().availableProcessors(), l });
    }
    
    private void appendServiceData(final Metrics$JsonObjectBuilder metrics$JsonObjectBuilder) {
        metrics$JsonObjectBuilder.Vulcan_K(new Object[] { "pluginVersion", this.plugin.getDescription().getVersion(), Metrics.a ^ 0x223CBF27F5A2L ^ 0x6BB37C44ECD0L });
    }
    
    private int getPlayerAmount() {
        try {
            final Method method = Class.forName("org.bukkit.Server").getMethod("getOnlinePlayers", (Class<?>[])new Class[0]);
            try {
                if (method.getReturnType().equals(Collection.class)) {
                    return ((Collection)method.invoke(Bukkit.getServer(), new Object[0])).size();
                }
            }
            catch (final Exception ex) {
                throw a(ex);
            }
            return ((Player[])method.invoke(Bukkit.getServer(), new Object[0])).length;
        }
        catch (final Exception ex2) {
            return Bukkit.getOnlinePlayers().size();
        }
    }
    
    private void lambda$new$2(final String msg) {
        this.plugin.getLogger().log(Level.INFO, msg);
    }
    
    private void lambda$new$1(final String msg, final Throwable thrown) {
        this.plugin.getLogger().log(Level.WARNING, msg, thrown);
    }
    
    private static void lambda$new$0(final JavaPlugin javaPlugin, final Runnable runnable) {
        Bukkit.getScheduler().runTask((Plugin)javaPlugin, runnable);
    }
    
    static {
        a = Vulcan_a.a(1833042687020832925L, -1425490270550953414L, MethodHandles.lookup().lookupClass()).a(263759896902151L);
    }
    
    private static Exception a(final Exception ex) {
        return ex;
    }
}
