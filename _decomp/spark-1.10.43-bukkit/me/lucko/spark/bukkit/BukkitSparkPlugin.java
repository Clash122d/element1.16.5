// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.spark.bukkit;

import org.bukkit.ChatColor;
import org.bukkit.plugin.ServicePriority;
import me.lucko.spark.api.Spark;
import me.lucko.spark.common.platform.PlatformInfo;
import me.lucko.spark.common.platform.world.WorldInfoProvider;
import me.lucko.spark.common.platform.serverconfig.ServerConfigProvider;
import me.lucko.spark.common.monitor.ping.PlayerPingProvider;
import java.util.Arrays;
import me.lucko.spark.common.sampler.source.SourceMetadata;
import java.util.Collection;
import me.lucko.spark.common.sampler.source.ClassSourceLookup;
import me.lucko.spark.common.tick.TickReporter;
import me.lucko.spark.common.tick.TickHook;
import java.util.logging.Level;
import java.util.stream.Stream;
import java.nio.file.Path;
import java.util.List;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import me.lucko.spark.bukkit.placeholder.SparkMVdWPlaceholders;
import me.lucko.spark.bukkit.placeholder.SparkPlaceholderApi;
import org.bukkit.plugin.Plugin;
import org.bukkit.command.CommandExecutor;
import me.lucko.spark.common.SparkPlatform;
import me.lucko.spark.common.sampler.ThreadDumper;
import me.lucko.spark.lib.adventure.platform.bukkit.BukkitAudiences;
import me.lucko.spark.common.SparkPlugin;
import org.bukkit.plugin.java.JavaPlugin;

public class BukkitSparkPlugin extends JavaPlugin implements SparkPlugin
{
    private BukkitAudiences audienceFactory;
    private ThreadDumper gameThreadDumper;
    private SparkPlatform platform;
    private CommandExecutor tpsCommand;
    
    public BukkitSparkPlugin() {
        this.tpsCommand = null;
    }
    
    public void onEnable() {
        this.audienceFactory = BukkitAudiences.create((Plugin)this);
        this.gameThreadDumper = new ThreadDumper.Specific(Thread.currentThread());
        (this.platform = new SparkPlatform(this)).enable();
        if (this.platform.getConfiguration().getBoolean("overrideTpsCommand", true)) {
            CommandMapUtil.registerCommand((Plugin)this, this.tpsCommand = ((sender, command, label, args) -> {
                if (!sender.hasPermission("spark") && !sender.hasPermission("spark.tps") && !sender.hasPermission("bukkit.command.tps")) {
                    sender.sendMessage(ChatColor.RED + "You do not have permission to use this command.");
                    return true;
                }
                final BukkitCommandSender s = new BukkitCommandSender(sender, this.audienceFactory) {
                    @Override
                    public boolean hasPermission(final String permission) {
                        return true;
                    }
                };
                this.platform.executeCommand(s, new String[] { "tps" });
                return true;
            }), "tps");
        }
        if (this.getServer().getPluginManager().isPluginEnabled("PlaceholderAPI")) {
            new SparkPlaceholderApi(this, this.platform);
            this.getLogger().info("Registered PlaceholderAPI placeholders");
        }
        if (this.getServer().getPluginManager().isPluginEnabled("MVdWPlaceholderAPI")) {
            new SparkMVdWPlaceholders(this, this.platform);
            this.getLogger().info("Registered MVdWPlaceholderAPI placeholders");
        }
    }
    
    public void onDisable() {
        this.platform.disable();
        if (this.tpsCommand != null) {
            CommandMapUtil.unregisterCommand(this.tpsCommand);
        }
    }
    
    public boolean onCommand(final CommandSender sender, final Command command, final String label, final String[] args) {
        this.platform.executeCommand(new BukkitCommandSender(sender, this.audienceFactory), args);
        return true;
    }
    
    public List<String> onTabComplete(final CommandSender sender, final Command command, final String alias, final String[] args) {
        return this.platform.tabCompleteCommand(new BukkitCommandSender(sender, this.audienceFactory), args);
    }
    
    public String getVersion() {
        return this.getDescription().getVersion();
    }
    
    public Path getPluginDirectory() {
        return this.getDataFolder().toPath();
    }
    
    public String getCommandName() {
        return "spark";
    }
    
    public Stream<BukkitCommandSender> getCommandSenders() {
        return Stream.concat(this.getServer().getOnlinePlayers().stream(), (Stream<?>)Stream.of(this.getServer().getConsoleSender())).map(sender -> new BukkitCommandSender(sender, this.audienceFactory));
    }
    
    public void executeAsync(final Runnable task) {
        this.getServer().getScheduler().runTaskAsynchronously((Plugin)this, task);
    }
    
    public void executeSync(final Runnable task) {
        this.getServer().getScheduler().runTask((Plugin)this, task);
    }
    
    public void log(final Level level, final String msg) {
        this.getLogger().log(level, msg);
    }
    
    public ThreadDumper getDefaultThreadDumper() {
        return this.gameThreadDumper;
    }
    
    public TickHook createTickHook() {
        if (classExists("com.destroystokyo.paper.event.server.ServerTickStartEvent")) {
            this.getLogger().info("Using Paper ServerTickStartEvent for tick monitoring");
            return new PaperTickHook((Plugin)this);
        }
        this.getLogger().info("Using Bukkit scheduler for tick monitoring");
        return new BukkitTickHook((Plugin)this);
    }
    
    public TickReporter createTickReporter() {
        if (classExists("com.destroystokyo.paper.event.server.ServerTickStartEvent")) {
            return new PaperTickReporter((Plugin)this);
        }
        return null;
    }
    
    public ClassSourceLookup createClassSourceLookup() {
        return new BukkitClassSourceLookup();
    }
    
    public Collection<SourceMetadata> getKnownSources() {
        return SourceMetadata.gather(Arrays.asList(this.getServer().getPluginManager().getPlugins()), Plugin::getName, plugin -> plugin.getDescription().getVersion(), plugin -> String.join(", ", plugin.getDescription().getAuthors()));
    }
    
    public PlayerPingProvider createPlayerPingProvider() {
        if (BukkitPlayerPingProvider.isSupported()) {
            return new BukkitPlayerPingProvider(this.getServer());
        }
        return null;
    }
    
    public ServerConfigProvider createServerConfigProvider() {
        return new BukkitServerConfigProvider();
    }
    
    public WorldInfoProvider createWorldInfoProvider() {
        return new BukkitWorldInfoProvider(this.getServer());
    }
    
    public PlatformInfo getPlatformInfo() {
        return new BukkitPlatformInfo(this.getServer());
    }
    
    public void registerApi(final Spark api) {
        this.getServer().getServicesManager().register((Class)Spark.class, (Object)api, (Plugin)this, ServicePriority.Normal);
    }
    
    private static boolean classExists(final String className) {
        try {
            Class.forName(className);
            return true;
        }
        catch (final ClassNotFoundException e) {
            return false;
        }
    }
}
