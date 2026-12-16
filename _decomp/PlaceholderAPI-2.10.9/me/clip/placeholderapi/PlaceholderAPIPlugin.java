// 
// Decompiled by Procyon v0.6.0
// 

package me.clip.placeholderapi;

import java.util.Map;
import me.clip.placeholderapi.listeners.ServerLoadEventListener;
import org.bukkit.event.Listener;
import java.util.Iterator;
import me.clip.placeholderapi.expansion.PlaceholderExpansion;
import java.util.HashMap;
import me.clip.placeholderapi.metrics.bukkit.Metrics;
import org.bukkit.command.PluginCommand;
import org.bukkit.command.TabCompleter;
import org.bukkit.command.CommandExecutor;
import me.clip.placeholderapi.commands.PlaceholderCommandRouter;
import org.bukkit.command.CommandSender;
import org.bukkit.Bukkit;
import org.bukkit.plugin.Plugin;
import org.bukkit.event.HandlerList;
import me.clip.placeholderapi.updatechecker.UpdateChecker;
import java.util.logging.Level;
import java.text.SimpleDateFormat;
import me.clip.placeholderapi.expansion.manager.CloudExpansionManager;
import me.clip.placeholderapi.expansion.manager.LocalExpansionManager;
import me.clip.placeholderapi.configuration.PlaceholderAPIConfig;
import org.jetbrains.annotations.NotNull;
import me.clip.placeholderapi.expansion.Version;
import org.bukkit.plugin.java.JavaPlugin;

public final class PlaceholderAPIPlugin extends JavaPlugin
{
    @NotNull
    private static final Version VERSION;
    private static PlaceholderAPIPlugin instance;
    @NotNull
    private final PlaceholderAPIConfig config;
    @NotNull
    private final LocalExpansionManager localExpansionManager;
    @NotNull
    private final CloudExpansionManager cloudExpansionManager;
    
    public PlaceholderAPIPlugin() {
        this.config = new PlaceholderAPIConfig(this);
        this.localExpansionManager = new LocalExpansionManager(this);
        this.cloudExpansionManager = new CloudExpansionManager(this);
    }
    
    @NotNull
    public static PlaceholderAPIPlugin getInstance() {
        return PlaceholderAPIPlugin.instance;
    }
    
    @NotNull
    public static String booleanTrue() {
        return getInstance().getPlaceholderAPIConfig().booleanTrue();
    }
    
    @NotNull
    public static String booleanFalse() {
        return getInstance().getPlaceholderAPIConfig().booleanFalse();
    }
    
    @NotNull
    public static SimpleDateFormat getDateFormat() {
        try {
            return new SimpleDateFormat(getInstance().getPlaceholderAPIConfig().dateFormat());
        }
        catch (final IllegalArgumentException ex) {
            getInstance().getLogger().log(Level.WARNING, "configured date format is invalid", ex);
            return new SimpleDateFormat("MM/dd/yy HH:mm:ss");
        }
    }
    
    public static Version getServerVersion() {
        return PlaceholderAPIPlugin.VERSION;
    }
    
    public void onLoad() {
        (PlaceholderAPIPlugin.instance = this).saveDefaultConfig();
    }
    
    public void onEnable() {
        this.setupCommand();
        this.setupMetrics();
        this.setupExpansions();
        if (this.config.isCloudEnabled()) {
            this.getCloudExpansionManager().load();
        }
        if (this.config.checkUpdates()) {
            new UpdateChecker(this).fetch();
        }
    }
    
    public void onDisable() {
        this.getCloudExpansionManager().kill();
        this.getLocalExpansionManager().kill();
        HandlerList.unregisterAll((Plugin)this);
        Bukkit.getScheduler().cancelTasks((Plugin)this);
        PlaceholderAPIPlugin.instance = null;
    }
    
    public void reloadConf(@NotNull final CommandSender sender) {
        this.getLocalExpansionManager().kill();
        this.reloadConfig();
        this.getLocalExpansionManager().load(sender);
        if (this.config.isCloudEnabled()) {
            this.getCloudExpansionManager().load();
        }
        else {
            this.getCloudExpansionManager().kill();
        }
    }
    
    @NotNull
    public LocalExpansionManager getLocalExpansionManager() {
        return this.localExpansionManager;
    }
    
    @NotNull
    public CloudExpansionManager getCloudExpansionManager() {
        return this.cloudExpansionManager;
    }
    
    @NotNull
    public PlaceholderAPIConfig getPlaceholderAPIConfig() {
        return this.config;
    }
    
    private void setupCommand() {
        final PluginCommand pluginCommand = this.getCommand("placeholderapi");
        if (pluginCommand == null) {
            return;
        }
        final PlaceholderCommandRouter router = new PlaceholderCommandRouter(this);
        pluginCommand.setExecutor((CommandExecutor)router);
        pluginCommand.setTabCompleter((TabCompleter)router);
    }
    
    private void setupMetrics() {
        final Metrics metrics = new Metrics((Plugin)this);
        metrics.addCustomChart(new Metrics.SimplePie("using_expansion_cloud", () -> this.getPlaceholderAPIConfig().isCloudEnabled() ? "yes" : "no"));
        metrics.addCustomChart(new Metrics.SimplePie("using_spigot", () -> getServerVersion().isSpigot() ? "yes" : "no"));
        metrics.addCustomChart(new Metrics.AdvancedPie("expansions_used", () -> {
            final HashMap<String, Integer> values = new HashMap<String, Integer>();
            this.getLocalExpansionManager().getExpansions().iterator();
            final Iterator iterator;
            while (iterator.hasNext()) {
                final PlaceholderExpansion expansion = iterator.next();
                values.put((expansion.getRequiredPlugin() == null) ? expansion.getIdentifier() : expansion.getRequiredPlugin(), 1);
            }
            return values;
        }));
    }
    
    private void setupExpansions() {
        Bukkit.getPluginManager().registerEvents((Listener)this.getLocalExpansionManager(), (Plugin)this);
        try {
            Class.forName("org.bukkit.event.server.ServerLoadEvent");
            new ServerLoadEventListener(this);
        }
        catch (final ExceptionInInitializerError | ClassNotFoundException ignored) {
            Bukkit.getScheduler().runTaskLater((Plugin)this, () -> this.getLocalExpansionManager().load((CommandSender)Bukkit.getConsoleSender()), 1L);
        }
    }
    
    static {
        final String version = Bukkit.getServer().getClass().getPackage().getName().split("\\.")[3];
        boolean isSpigot;
        try {
            Class.forName("org.spigotmc.SpigotConfig");
            isSpigot = true;
        }
        catch (final ExceptionInInitializerError | ClassNotFoundException ignored) {
            isSpigot = false;
        }
        VERSION = new Version(version, isSpigot);
    }
}
