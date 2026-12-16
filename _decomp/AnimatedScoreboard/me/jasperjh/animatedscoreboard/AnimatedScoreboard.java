// 
// Decompiled by Procyon v0.6.0
// 

package me.jasperjh.animatedscoreboard;

import com.google.common.collect.Maps;
import org.bukkit.plugin.PluginManager;
import me.jasperjh.animatedscoreboard.listeners.UpdateListener;
import me.jasperjh.animatedscoreboard.listeners.TriggerListener;
import org.bukkit.event.Listener;
import me.jasperjh.animatedscoreboard.listeners.ScoreboardListener;
import me.jasperjh.animatedscoreboard.objects.trigger.PlayerScoreboardTriggerTemplate;
import java.io.File;
import me.jasperjh.animatedscoreboard.config.TriggerConfig;
import java.util.Iterator;
import me.jasperjh.animatedscoreboard.objects.PlayerScoreboardTemplateBuilder;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.function.Function;
import java.util.stream.Stream;
import me.jasperjh.animatedscoreboard.enums.StorageType;
import me.jasperjh.animatedscoreboard.shaded.bstats.charts.CustomChart;
import me.jasperjh.animatedscoreboard.shaded.bstats.charts.SimplePie;
import me.jasperjh.animatedscoreboard.shaded.bstats.bukkit.Metrics;
import org.bukkit.plugin.Plugin;
import org.bukkit.Bukkit;
import me.jasperjh.animatedscoreboard.objects.impl.PacketImplementation;
import me.jasperjh.animatedscoreboard.objects.impl.BukkitImplementation;
import me.jasperjh.animatedscoreboard.enums.MinecraftVersion;
import me.jasperjh.animatedscoreboard.objects.ServerVersion;
import java.util.logging.Level;
import me.jasperjh.animatedscoreboard.enums.ConfigSetting;
import me.jasperjh.animatedscoreboard.enums.Messages;
import java.util.Map;
import me.jasperjh.animatedscoreboard.update.UpdateChecker;
import me.jasperjh.animatedscoreboard.core.HookManager;
import me.jasperjh.animatedscoreboard.objects.ScoreboardImplementation;
import me.jasperjh.animatedscoreboard.core.PlaceholderHandler;
import me.jasperjh.animatedscoreboard.objects.trigger.PlayerTriggerHandler;
import me.jasperjh.animatedscoreboard.commands.AnimatedScoreboardCommand;
import me.jasperjh.animatedscoreboard.core.PlayerScoreboardHandler;
import me.jasperjh.animatedscoreboard.storage.PlayerStorage;
import me.jasperjh.animatedscoreboard.config.PluginConfig;
import org.bukkit.plugin.java.JavaPlugin;

public class AnimatedScoreboard extends JavaPlugin
{
    private static AnimatedScoreboard instance;
    private PluginConfig configFile;
    private PluginConfig messagesFile;
    private PlayerStorage playerStorage;
    private PlayerScoreboardHandler scoreboardHandler;
    private AnimatedScoreboardCommand animatedScoreboardCommand;
    private PlayerTriggerHandler triggerHandler;
    private PlaceholderHandler placeholderHandler;
    private ScoreboardImplementation scoreboardImplementation;
    private HookManager hookManager;
    private boolean debugMode;
    private UpdateChecker updateChecker;
    private boolean disabling;
    private static Map<JavaPlugin, AnimatedScoreboardAPI> plugins;
    
    public void onEnable() {
        AnimatedScoreboard.instance = this;
        this.disabling = false;
        this.configFile = new PluginConfig(this, "config");
        this.messagesFile = new PluginConfig(this, "messages");
        Messages.reloadMessages();
        this.debugMode = ConfigSetting.DEBUG_MODE.getValue();
        this.log(Level.INFO, "Plugin loaded in debug mode, check the console for any errors/messages!", new Object[0]);
        final ServerVersion serverVersion = ServerVersion.current();
        this.log(Level.INFO, "Detected server version: {0} (relocated: {1})", serverVersion.getVersionName(), serverVersion.isRelocated());
        if (!serverVersion.isLegacy() && ConfigSetting.FORCE_LEGACY.getValue()) {
            this.log(Level.INFO, "You are running the plugin in force-legacy mode meaning that you won't be able to use lines which are longer than 32 characters including all color codes.", new Object[0]);
        }
        try {
            if (!serverVersion.isFullySupported()) {
                this.log(Level.SEVERE, "This version of minecraft isn't confirmed working yet and thus the plugin might not work as expected. ASB will try to enable with the improved scoreboard implementation but might fall back to the old Bukkit implementation. You will not get any support when using AnimatedScoreboard on this server!", new Object[0]);
            }
            else {
                this.log(Level.INFO, "You are running on a supported version, starting up the Packet implementation!", new Object[0]);
            }
            if (!serverVersion.isNewerThanOrEqualTo(MinecraftVersion.v1_8)) {
                this.scoreboardImplementation = new BukkitImplementation();
            }
            else {
                this.scoreboardImplementation = new PacketImplementation();
            }
        }
        catch (final ClassNotFoundException | NoSuchFieldException | SecurityException | NoSuchMethodException | IllegalArgumentException | IllegalAccessException e) {
            this.log(Level.SEVERE, "Something went wrong while trying to load the Packet implementation so ASB is switching back to the old Bukkit implementation which is incompatible with other scoreboard plugins!", new Object[0]);
            if (this.debugMode) {
                e.printStackTrace();
            }
            this.scoreboardImplementation = new BukkitImplementation();
        }
        if (!this.setupStorage()) {
            this.log(Level.SEVERE, "Couldn't successfully set up the storage type requested! Please check the console for errors and fix the config.yml accordingly!", new Object[0]);
            Bukkit.getPluginManager().disablePlugin((Plugin)this);
            return;
        }
        final boolean placeholderapi = ConfigSetting.PLACEHOLDERS.getValue();
        if (placeholderapi) {
            this.log(Level.INFO, "Trying to start with placeholders enabled!", new Object[0]);
        }
        this.placeholderHandler = new PlaceholderHandler(placeholderapi);
        this.scoreboardHandler = new PlayerScoreboardHandler(this);
        (this.animatedScoreboardCommand = new AnimatedScoreboardCommand(this)).build();
        this.scoreboardHandler.loadOnlinePlayers();
        this.loadScoreboards();
        this.updateChecker = new UpdateChecker(this);
        if (ConfigSetting.CHECK_UPDATES.getValue()) {
            this.updateChecker.init();
        }
        final boolean triggersEnabled = ConfigSetting.TRIGGERS.getValue();
        this.triggerHandler = new PlayerTriggerHandler(this.scoreboardHandler, this, triggersEnabled);
        if (triggersEnabled) {
            this.loadTriggers();
        }
        (this.hookManager = new HookManager(this)).enable();
        final Metrics metrics = new Metrics(this, 1786);
        metrics.addCustomChart(new SimplePie("using_placeholderapi", () -> this.placeholderHandler.isPlaceholderEnabled() ? "yes" : "no"));
        metrics.addCustomChart(new SimplePie("using_event_triggers", () -> triggersEnabled ? "yes" : "no"));
        this.registerListeners();
    }
    
    public void onDisable() {
        this.disabling = true;
        if (ConfigSetting.TRIGGERS.getValue() && this.triggerHandler != null) {
            this.triggerHandler.unlisten();
        }
        this.scoreboardHandler.clearScoreboards();
        this.playerStorage.close();
    }
    
    public boolean setupStorage() {
        final String storageName = this.getConfigFile().getString("player-storage", "SQLITE");
        final StorageType storageType = StorageType.getStorage(storageName);
        if (storageType == null) {
            final String support = Stream.of(StorageType.values()).map((Function<? super StorageType, ?>)Enum::name).collect((Collector<? super Object, ?, String>)Collectors.joining(", "));
            this.log(Level.SEVERE, "Can't find storage type named {0}! We currently only support {1}!", storageName, support);
            return false;
        }
        this.playerStorage = storageType.getPlayerStorage();
        if (!this.playerStorage.isValid(this) || !this.playerStorage.setup(this)) {
            return false;
        }
        for (final StorageType type : StorageType.values()) {
            if (type != storageType) {
                final PlayerStorage typeStorage = type.getPlayerStorage();
                if (typeStorage.isValid(this)) {
                    if (typeStorage.exists(this)) {
                        this.playerStorage.importAll(typeStorage.clearAll(this));
                    }
                }
            }
        }
        return true;
    }
    
    public void loadScoreboards() {
        this.configFile.reloadConfig();
        if (!this.configFile.contains("worlds")) {
            this.log(Level.SEVERE, "Cannot find a worlds section in your config.yml, please add that section yourself as shown on the ASB overview page on SpigotMC or delete that file and restart the server!", new Object[0]);
            return;
        }
        if (!this.configFile.contains("permissions")) {
            this.log(Level.SEVERE, "Cannot find a permissions section in your config.yml, please add that section yourself as shown on the ASB overview page on SpigotMC or delete that file and restart the server!", new Object[0]);
            return;
        }
        this.scoreboardHandler.clearScoreboards();
        for (final String key : this.configFile.getConfigurationSection("worlds").getKeys(false)) {
            new PlayerScoreboardTemplateBuilder(key, this).build();
        }
        this.scoreboardHandler.init();
    }
    
    public void loadTriggers() {
        if (this.triggerHandler == null || !this.triggerHandler.isEnabled()) {
            return;
        }
        this.triggerHandler.clear();
        final TriggerConfig defaultTrigger = new TriggerConfig(this, "trigger");
        this.log(Level.INFO, "Refreshed the standard trigger file {0}!", defaultTrigger.getFileName());
        final File directory = new File(this.getDataFolder() + "/triggers");
        if (!directory.exists()) {
            return;
        }
        for (final File files : directory.listFiles()) {
            final TriggerConfig triggerConfig = new TriggerConfig(this, files.getName().replace(".yml", ""));
            if (triggerConfig.isDefaultFile()) {
                this.log(Level.WARNING, "Ignoring trigger.yml since it is the default file!", new Object[0]);
            }
            else {
                final String eventName = triggerConfig.getEvent();
                final PlayerScoreboardTriggerTemplate boardToTrigger = triggerConfig.getScoreboardToTrigger();
                final String condition = triggerConfig.getCondition();
                final long stayTime = triggerConfig.getStayTime();
                final String targetPlayer = triggerConfig.getPlayerMethod();
                final boolean resetOnTrigger = triggerConfig.resetOnTrigger();
                this.triggerHandler.addTrigger(eventName, boardToTrigger, condition, stayTime, targetPlayer, resetOnTrigger);
            }
        }
        this.triggerHandler.listen();
    }
    
    public void log(final Level level, final String message, final Object... params) {
        if (!this.debugMode && !level.equals(Level.SEVERE)) {
            return;
        }
        this.getLogger().log(level, message, params);
    }
    
    public static AnimatedScoreboardAPI loadAPI(final JavaPlugin plugin) {
        if (AnimatedScoreboard.plugins.containsKey(plugin)) {
            return AnimatedScoreboard.plugins.get(plugin);
        }
        final AnimatedScoreboard scoreboardPlugin = (AnimatedScoreboard)JavaPlugin.getPlugin((Class)AnimatedScoreboard.class);
        final AnimatedScoreboardAPI api = new AnimatedScoreboardAPI(scoreboardPlugin.scoreboardHandler, plugin);
        AnimatedScoreboard.plugins.put(plugin, api);
        return api;
    }
    
    private void registerListeners() {
        final PluginManager pluginManager = Bukkit.getPluginManager();
        pluginManager.registerEvents((Listener)new ScoreboardListener(this.scoreboardHandler), (Plugin)this);
        pluginManager.registerEvents((Listener)new TriggerListener(this.triggerHandler), (Plugin)this);
        pluginManager.registerEvents((Listener)new UpdateListener(this.updateChecker), (Plugin)this);
    }
    
    public PluginConfig getConfigFile() {
        return this.configFile;
    }
    
    public PluginConfig getMessagesFile() {
        return this.messagesFile;
    }
    
    public PlayerStorage getPlayerStorage() {
        return this.playerStorage;
    }
    
    public PlayerScoreboardHandler getScoreboardHandler() {
        return this.scoreboardHandler;
    }
    
    public AnimatedScoreboardCommand getAnimatedScoreboardCommand() {
        return this.animatedScoreboardCommand;
    }
    
    public PlayerTriggerHandler getTriggerHandler() {
        return this.triggerHandler;
    }
    
    public PlaceholderHandler getPlaceholderHandler() {
        return this.placeholderHandler;
    }
    
    public ScoreboardImplementation getScoreboardImplementation() {
        return this.scoreboardImplementation;
    }
    
    public HookManager getHookManager() {
        return this.hookManager;
    }
    
    public boolean isDebugMode() {
        return this.debugMode;
    }
    
    public UpdateChecker getUpdateChecker() {
        return this.updateChecker;
    }
    
    public boolean isDisabling() {
        return this.disabling;
    }
    
    public static AnimatedScoreboard getInstance() {
        return AnimatedScoreboard.instance;
    }
    
    static {
        AnimatedScoreboard.plugins = Maps.newHashMap();
    }
}
