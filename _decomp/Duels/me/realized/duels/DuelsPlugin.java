// 
// Decompiled by Procyon v0.6.0
// 

package me.realized.duels;

import org.bukkit.plugin.RegisteredListener;
import me.realized.duels.api.user.UserManager;
import me.realized.duels.api.arena.ArenaManager;
import me.realized.duels.api.kit.KitManager;
import me.realized.duels.api.spectate.SpectateManager;
import me.realized.duels.api.queue.DQueueManager;
import me.realized.duels.api.queue.sign.QueueSignManager;
import me.realized.duels.api.request.RequestManager;
import lombok.Generated;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import me.realized.duels.util.Reloadable;
import org.bukkit.scheduler.BukkitTask;
import org.bukkit.command.CommandSender;
import java.util.Objects;
import me.realized.duels.api.command.SubCommand;
import org.jetbrains.annotations.NotNull;
import ru.elementcraft.commons.__libraries__.com.google.common.collect.Lists;
import me.realized.duels.extension.ExtensionClassLoader;
import java.util.function.Consumer;
import org.bukkit.event.HandlerList;
import me.realized.duels.command.commands.DuelAutoCommand;
import me.realized.duels.command.commands.duels.DuelsCommand;
import me.realized.duels.command.commands.SpectateCommand;
import me.realized.duels.command.commands.queue.QueueCommand;
import me.realized.duels.command.commands.duel.DuelCommand;
import ru.elementcraft.commons.paper.configuration.configurate.type.ComponentWrapper;
import net.kyori.adventure.text.serializer.legacy.LegacyComponentSerializer;
import me.realized.duels.hook.hooks.custom.ProjectKorraHook;
import java.util.Iterator;
import org.bukkit.World;
import org.bukkit.entity.Player;
import org.bukkit.Bukkit;
import me.realized.duels.listeners.PlayerListener;
import org.bukkit.command.CommandExecutor;
import me.realized.duels.command.RatingCommandExecutor;
import me.realized.duels.listeners.CraftListener;
import me.realized.duels.listeners.LingerPotionListener;
import me.realized.duels.listeners.KitOptionsListener;
import me.realized.duels.listeners.EnderpearlListener;
import me.realized.duels.listeners.ProjectileHitListener;
import me.realized.duels.listeners.TeleportListener;
import me.realized.duels.listeners.PotionListener;
import me.realized.duels.listeners.DamageListener;
import me.realized.duels.listeners.KitItemListener;
import java.util.logging.Level;
import me.realized.duels.config.modern.duels.DuelsConfigurationWrapper;
import me.realized.duels.config.modern.rating.RatingConfigurationWrapper;
import java.io.IOException;
import org.bukkit.plugin.Plugin;
import me.realized.duels.util.json.DefaultBasedDeserializer;
import me.realized.duels.util.json.JsonUtil;
import me.realized.duels.data.ItemData;
import java.util.HashMap;
import java.util.ArrayList;
import me.realized.duels.menu.RatingMenuManager;
import me.realized.duels.menu.DuelMenuManager;
import me.realized.duels.repository.DuelsRepository;
import me.realized.duels.config.modern.duels.DuelsConfiguration;
import me.realized.duels.config.modern.rating.RatingConfiguration;
import ru.elementcraft.commons.universal.configuration.provider.ConfigurationProvider;
import me.realized.duels.extension.ExtensionManager;
import me.realized.duels.teleport.Teleport;
import me.realized.duels.hook.HookManager;
import me.realized.duels.queue.sign.QueueSignManagerImpl;
import me.realized.duels.queue.QueueManager;
import me.realized.duels.duel.DuelManager;
import me.realized.duels.inventories.InventoryManager;
import me.realized.duels.betting.BettingManager;
import me.realized.duels.spectate.SpectateManagerImpl;
import me.realized.duels.player.PlayerInfoManager;
import me.realized.duels.setting.SettingsManager;
import me.realized.duels.arena.ArenaManagerImpl;
import me.realized.duels.kit.KitManagerImpl;
import me.realized.duels.util.gui.GuiListener;
import me.realized.duels.request.RequestManagerImpl;
import me.realized.duels.data.UserManagerImpl;
import me.realized.duels.config.Lang;
import me.realized.duels.config.Config;
import me.realized.duels.logging.LogManager;
import org.bukkit.event.Listener;
import me.realized.duels.util.command.AbstractCommand;
import java.util.Map;
import me.realized.duels.util.Loadable;
import java.util.List;
import me.realized.duels.util.Log;
import me.realized.duels.api.Duels;
import org.bukkit.plugin.java.JavaPlugin;

public class DuelsPlugin extends JavaPlugin implements Duels, Log.LogSource
{
    private static final String SPIGOT_INSTALLATION_URL = "https://www.spigotmc.org/wiki/spigot-installation/";
    private static DuelsPlugin instance;
    private final List<Loadable> loadables;
    private final Map<String, AbstractCommand<DuelsPlugin>> commands;
    private final List<Listener> registeredListeners;
    private int lastLoad;
    private LogManager logManager;
    private Config configuration;
    private Lang lang;
    private UserManagerImpl userManager;
    private RequestManagerImpl requestManager;
    private GuiListener<DuelsPlugin> guiListener;
    private KitManagerImpl kitManager;
    private ArenaManagerImpl arenaManager;
    private SettingsManager settingManager;
    private PlayerInfoManager playerManager;
    private SpectateManagerImpl spectateManager;
    private BettingManager bettingManager;
    private InventoryManager inventoryManager;
    private DuelManager duelManager;
    private QueueManager queueManager;
    private QueueSignManagerImpl queueSignManager;
    private HookManager hookManager;
    private Teleport teleport;
    private ExtensionManager extensionManager;
    private ConfigurationProvider<RatingConfiguration> ratingConfigurationProvider;
    private ConfigurationProvider<DuelsConfiguration> duelsConfigurationProvider;
    private DuelsRepository duelsRepository;
    private DuelMenuManager duelMenuManager;
    private RatingMenuManager ratingMenuManager;
    
    public DuelsPlugin() {
        this.loadables = new ArrayList<Loadable>();
        this.commands = new HashMap<String, AbstractCommand<DuelsPlugin>>();
        this.registeredListeners = new ArrayList<Listener>();
    }
    
    public void onEnable() {
        Log.addSource(DuelsPlugin.instance = this);
        JsonUtil.registerDeserializer(ItemData.class, ItemData.ItemDataDeserializer.class);
        try {
            this.logManager = new LogManager(this);
        }
        catch (final IOException ex) {
            Log.error("Could not load LogManager. Please contact the developer.");
            ex.printStackTrace();
            this.getPluginLoader().disablePlugin((Plugin)this);
            return;
        }
        Log.addSource(this.logManager);
        this.logManager.debug("onEnable start -> " + System.currentTimeMillis());
        try {
            Class.forName("org.spigotmc.SpigotConfig");
        }
        catch (final ClassNotFoundException ex2) {
            Log.error("================= *** DUELS LOAD FAILURE *** =================");
            Log.error("Duels requires a spigot server to run, but this server was not running on spigot!");
            Log.error("To run your server on spigot, follow this guide: https://www.spigotmc.org/wiki/spigot-installation/");
            Log.error("Spigot is compatible with CraftBukkit/Bukkit plugins.");
            Log.error("================= *** DUELS LOAD FAILURE *** =================");
            this.getPluginLoader().disablePlugin((Plugin)this);
            return;
        }
        this.ratingConfigurationProvider = RatingConfigurationWrapper.create((Plugin)this);
        this.duelsConfigurationProvider = DuelsConfigurationWrapper.create((Plugin)this);
        this.duelsRepository = new DuelsRepository(this.ratingConfigurationProvider);
        try {
            this.duelsRepository.setup();
        }
        catch (final Exception e) {
            this.log(Level.SEVERE, "Failed to setup duels repository", e);
        }
        this.loadables.add(this.configuration = new Config(this));
        this.loadables.add(this.lang = new Lang(this));
        this.loadables.add(this.userManager = new UserManagerImpl(this));
        this.loadables.add(this.requestManager = new RequestManagerImpl(this));
        this.loadables.add(this.guiListener = new GuiListener<DuelsPlugin>(this));
        this.loadables.add(this.kitManager = new KitManagerImpl(this));
        this.loadables.add(this.arenaManager = new ArenaManagerImpl(this));
        this.loadables.add(this.settingManager = new SettingsManager(this));
        this.loadables.add(this.playerManager = new PlayerInfoManager(this));
        this.loadables.add(this.spectateManager = new SpectateManagerImpl(this));
        this.loadables.add(this.bettingManager = new BettingManager(this));
        this.loadables.add(this.inventoryManager = new InventoryManager(this));
        this.loadables.add(this.duelManager = new DuelManager(this));
        this.loadables.add(this.queueManager = new QueueManager(this));
        this.loadables.add(this.queueSignManager = new QueueSignManagerImpl(this));
        this.hookManager = new HookManager(this);
        this.loadables.add(this.teleport = new Teleport(this));
        this.loadables.add(this.extensionManager = new ExtensionManager(this));
        this.duelMenuManager = new DuelMenuManager(this, this.duelsConfigurationProvider);
        this.ratingMenuManager = new RatingMenuManager(this, this.ratingConfigurationProvider, this.duelsRepository);
        if (!this.load()) {
            this.getPluginLoader().disablePlugin((Plugin)this);
            return;
        }
        new KitItemListener(this);
        new DamageListener(this);
        new PotionListener(this);
        new TeleportListener(this);
        new ProjectileHitListener(this);
        new EnderpearlListener(this);
        new KitOptionsListener(this);
        new LingerPotionListener(this);
        new CraftListener(this);
        this.getCommand("rating").setExecutor((CommandExecutor)new RatingCommandExecutor(this.duelsRepository));
        this.getServer().getPluginManager().registerEvents((Listener)new PlayerListener(this.duelsRepository), (Plugin)this);
        Bukkit.getScheduler().runTaskTimer((Plugin)this, () -> {
            final World world = Bukkit.getWorld("pvp");
            if (world != null) {
                world.getPlayers().iterator();
                final Iterator iterator;
                while (iterator.hasNext()) {
                    final Player player = iterator.next();
                    if (player.getLocation().getY() < 1.0) {
                        player.teleportAsync(world.getSpawnLocation());
                    }
                }
            }
        }, 10L, 10L);
    }
    
    public void onDisable() {
        long last;
        final long start = last = System.currentTimeMillis();
        this.logManager.debug("onDisable start -> " + start);
        this.duelsRepository.destroy();
        this.unload();
        this.logManager.debug("unload done (took " + Math.abs(last - (last = System.currentTimeMillis())) + "ms)");
        Log.clearSources();
        this.logManager.debug("Log#clearSources done (took " + Math.abs(last - System.currentTimeMillis()) + "ms)");
        this.logManager.handleDisable();
        DuelsPlugin.instance = null;
        this.log(Level.INFO, "Disable process took " + (System.currentTimeMillis() - start) + "ms.");
    }
    
    private boolean load() {
        this.ratingConfigurationProvider.reload();
        this.duelsConfigurationProvider.reload();
        for (final ProjectKorraHook.DuelsCanBendType canBendResultType : ProjectKorraHook.DuelsCanBendType.values()) {
            canBendResultType.setReason(LegacyComponentSerializer.legacySection().serialize(((DuelsConfiguration)this.duelsConfigurationProvider.get()).getMessages().getCanBendTypes().get(canBendResultType).asComponent()));
        }
        this.registerCommands(new DuelCommand(this), new QueueCommand(this), new SpectateCommand(this), new DuelsCommand(this), new DuelAutoCommand(this));
        for (Loadable loadable : this.loadables) {
            final String name = loadable.getClass().getSimpleName();
            try {
                final long now = System.currentTimeMillis();
                this.logManager.debug("Starting load of " + name + " at " + now);
                loadable.handleLoad();
                this.logManager.debug(name + " has been loaded. (took " + (System.currentTimeMillis() - now) + "ms)");
                this.lastLoad = this.loadables.indexOf(loadable);
            }
            catch (final Exception ex) {
                if (loadable instanceof Log.LogSource) {
                    ex.printStackTrace();
                }
                Log.error("There was an error while loading " + name + "! If you believe this is an issue from the plugin, please contact the developer.", (Throwable)ex);
                return false;
            }
        }
        this.duelMenuManager.load();
        this.ratingMenuManager.load();
        return true;
    }
    
    private boolean unload() {
        this.registeredListeners.forEach(HandlerList::unregisterAll);
        this.registeredListeners.clear();
        HandlerList.getRegisteredListeners((Plugin)this).stream().filter(listener -> listener.getListener().getClass().getClassLoader().getClass().isAssignableFrom(ExtensionClassLoader.class)).forEach(listener -> HandlerList.unregisterAll(listener.getListener()));
        this.commands.clear();
        for (Loadable loadable : Lists.reverse((List)this.loadables)) {
            final String name = loadable.getClass().getSimpleName();
            try {
                if (this.loadables.indexOf(loadable) > this.lastLoad) {
                    continue;
                }
                final long now = System.currentTimeMillis();
                this.logManager.debug("Starting unload of " + name + " at " + now);
                loadable.handleUnload();
                this.logManager.debug(name + " has been unloaded. (took " + (System.currentTimeMillis() - now) + "ms)");
            }
            catch (final Exception ex) {
                Log.error("There was an error while unloading " + name + "! If you believe this is an issue from the plugin, please contact the developer.", (Throwable)ex);
                return false;
            }
        }
        return true;
    }
    
    @SafeVarargs
    private void registerCommands(final AbstractCommand<DuelsPlugin>... commands) {
        for (final AbstractCommand<DuelsPlugin> command : commands) {
            this.commands.put(command.getName().toLowerCase(), command);
            command.register();
        }
    }
    
    public boolean registerSubCommand(@NotNull final String command, @NotNull final SubCommand subCommand) {
        Objects.requireNonNull(command, "command");
        Objects.requireNonNull(subCommand, "subCommand");
        final AbstractCommand<DuelsPlugin> result = this.commands.get(command.toLowerCase());
        if (result == null || result.isChild(subCommand.getName().toLowerCase())) {
            return false;
        }
        result.child(new AbstractCommand<DuelsPlugin>(this, subCommand) {
            @Override
            protected void execute(final CommandSender sender, final String label, final String[] args) {
                subCommand.execute(sender, label, args);
            }
        });
        return true;
    }
    
    public void registerListener(@NotNull final Listener listener) {
        Objects.requireNonNull(listener, "listener");
        this.registeredListeners.add(listener);
        Bukkit.getPluginManager().registerEvents(listener, (Plugin)this);
    }
    
    public boolean reload() {
        if (!this.unload() || !this.load()) {
            this.getPluginLoader().disablePlugin((Plugin)this);
            return false;
        }
        return true;
    }
    
    public String getVersion() {
        return this.getDescription().getVersion();
    }
    
    public boolean reload(final Loadable loadable) {
        boolean unloaded = false;
        try {
            loadable.handleUnload();
            unloaded = true;
            loadable.handleLoad();
            return true;
        }
        catch (final Exception ex) {
            Log.error("There was an error while " + (unloaded ? "loading " : "unloading ") + loadable.getClass().getSimpleName() + "! If you believe this is an issue from the plugin, please contact the developer.", (Throwable)ex);
            return false;
        }
    }
    
    public BukkitTask doSync(@NotNull final Runnable task) {
        Objects.requireNonNull(task, "task");
        return Bukkit.getScheduler().runTask((Plugin)this, task);
    }
    
    public BukkitTask doSyncAfter(@NotNull final Runnable task, final long delay) {
        Objects.requireNonNull(task, "task");
        return Bukkit.getScheduler().runTaskLater((Plugin)this, task, delay);
    }
    
    public BukkitTask doSyncRepeat(@NotNull final Runnable task, final long delay, final long period) {
        Objects.requireNonNull(task, "task");
        return Bukkit.getScheduler().runTaskTimer((Plugin)this, task, delay, period);
    }
    
    public BukkitTask doAsync(@NotNull final Runnable task) {
        Objects.requireNonNull(task, "task");
        return Bukkit.getScheduler().runTaskAsynchronously((Plugin)this, task);
    }
    
    public BukkitTask doAsyncAfter(@NotNull final Runnable task, final long delay) {
        Objects.requireNonNull(task, "task");
        return Bukkit.getScheduler().runTaskLaterAsynchronously((Plugin)this, task, delay);
    }
    
    public BukkitTask doAsyncRepeat(@NotNull final Runnable task, final long delay, final long period) {
        Objects.requireNonNull(task, "task");
        return Bukkit.getScheduler().runTaskTimerAsynchronously((Plugin)this, task, delay, period);
    }
    
    public void cancelTask(@NotNull final BukkitTask task) {
        Objects.requireNonNull(task, "task");
        task.cancel();
    }
    
    public void cancelTask(final int id) {
        Bukkit.getScheduler().cancelTask(id);
    }
    
    public void info(@NotNull final String message) {
        Objects.requireNonNull(message, "message");
        Log.info(message);
    }
    
    public void warn(@NotNull final String message) {
        Objects.requireNonNull(message, "message");
        Log.warn(message);
    }
    
    public void error(@NotNull final String message) {
        Objects.requireNonNull(message, "message");
        Log.error(message);
    }
    
    public void error(@NotNull final String message, @NotNull final Throwable thrown) {
        Objects.requireNonNull(message, "message");
        Objects.requireNonNull(thrown, "thrown");
        Log.error(message, thrown);
    }
    
    public Loadable find(final String name) {
        return this.loadables.stream().filter(loadable -> loadable.getClass().getSimpleName().equalsIgnoreCase(name)).findFirst().orElse(null);
    }
    
    public List<String> getReloadables() {
        return this.loadables.stream().filter(loadable -> loadable instanceof Reloadable).map(loadable -> loadable.getClass().getSimpleName()).collect((Collector<? super Object, ?, List<String>>)Collectors.toList());
    }
    
    public void log(final Level level, final String s) {
        this.getLogger().log(level, s);
    }
    
    public void log(final Level level, final String s, final Throwable thrown) {
        this.getLogger().log(level, s, thrown);
    }
    
    @Generated
    public static DuelsPlugin getInstance() {
        return DuelsPlugin.instance;
    }
    
    @Generated
    public LogManager getLogManager() {
        return this.logManager;
    }
    
    @Generated
    public Config getConfiguration() {
        return this.configuration;
    }
    
    @Generated
    public Lang getLang() {
        return this.lang;
    }
    
    @Generated
    public UserManagerImpl getUserManager() {
        return this.userManager;
    }
    
    @Generated
    public RequestManagerImpl getRequestManager() {
        return this.requestManager;
    }
    
    @Generated
    public GuiListener<DuelsPlugin> getGuiListener() {
        return this.guiListener;
    }
    
    @Generated
    public KitManagerImpl getKitManager() {
        return this.kitManager;
    }
    
    @Generated
    public ArenaManagerImpl getArenaManager() {
        return this.arenaManager;
    }
    
    @Generated
    public SettingsManager getSettingManager() {
        return this.settingManager;
    }
    
    @Generated
    public PlayerInfoManager getPlayerManager() {
        return this.playerManager;
    }
    
    @Generated
    public SpectateManagerImpl getSpectateManager() {
        return this.spectateManager;
    }
    
    @Generated
    public BettingManager getBettingManager() {
        return this.bettingManager;
    }
    
    @Generated
    public InventoryManager getInventoryManager() {
        return this.inventoryManager;
    }
    
    @Generated
    public DuelManager getDuelManager() {
        return this.duelManager;
    }
    
    @Generated
    public QueueManager getQueueManager() {
        return this.queueManager;
    }
    
    @Generated
    public QueueSignManagerImpl getQueueSignManager() {
        return this.queueSignManager;
    }
    
    @Generated
    public HookManager getHookManager() {
        return this.hookManager;
    }
    
    @Generated
    public Teleport getTeleport() {
        return this.teleport;
    }
    
    @Generated
    public ExtensionManager getExtensionManager() {
        return this.extensionManager;
    }
    
    @Generated
    public ConfigurationProvider<RatingConfiguration> getRatingConfigurationProvider() {
        return this.ratingConfigurationProvider;
    }
    
    @Generated
    public ConfigurationProvider<DuelsConfiguration> getDuelsConfigurationProvider() {
        return this.duelsConfigurationProvider;
    }
    
    @Generated
    public DuelsRepository getDuelsRepository() {
        return this.duelsRepository;
    }
    
    @Generated
    public DuelMenuManager getDuelMenuManager() {
        return this.duelMenuManager;
    }
    
    @Generated
    public RatingMenuManager getRatingMenuManager() {
        return this.ratingMenuManager;
    }
}
