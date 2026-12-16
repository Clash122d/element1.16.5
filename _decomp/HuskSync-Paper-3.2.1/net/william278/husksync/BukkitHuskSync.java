// 
// Decompiled by Procyon v0.6.0
// 

package net.william278.husksync;

import net.william278.husksync.libraries.paperlib.commands.CommandRegistration;
import net.kyori.adventure.platform.AudienceProvider;
import net.william278.husksync.libraries.paperlib.scheduling.GracefulScheduling;
import net.william278.husksync.libraries.desertwell.util.Version;
import net.william278.husksync.libraries.bstats.bukkit.Metrics;
import java.util.HashMap;
import org.bukkit.entity.Player;
import java.util.Optional;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import net.william278.husksync.user.BukkitUser;
import org.bukkit.Bukkit;
import net.william278.husksync.user.OnlineUser;
import net.william278.husksync.libraries.annotations.NotNull;
import net.william278.husksync.listener.BukkitEventListener;
import java.util.logging.Level;
import net.william278.husksync.api.BukkitHuskSyncAPI;
import net.william278.husksync.hook.PlanHook;
import net.william278.husksync.command.BukkitCommand;
import net.william278.husksync.database.MySqlDatabase;
import net.william278.husksync.util.BukkitLegacyConverter;
import net.william278.husksync.migrator.MpdbMigrator;
import net.william278.husksync.migrator.LegacyMigrator;
import net.william278.husksync.data.BukkitSerializer;
import net.william278.husksync.adapter.GsonAdapter;
import net.william278.husksync.adapter.SnappyGsonAdapter;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentSkipListSet;
import java.util.LinkedHashMap;
import java.util.ArrayList;
import org.bukkit.plugin.Plugin;
import net.william278.husksync.libraries.gson.Gson;
import net.william278.husksync.libraries.paperlib.scheduling.RegionalScheduler;
import net.william278.husksync.libraries.paperlib.scheduling.AsynchronousScheduler;
import net.william278.husksync.libraries.paperlib.MorePaperLib;
import net.kyori.adventure.platform.bukkit.BukkitAudiences;
import org.bukkit.map.MapView;
import net.william278.husksync.util.LegacyConverter;
import net.william278.husksync.migrator.Migrator;
import java.util.List;
import net.william278.husksync.config.Server;
import net.william278.husksync.config.Locales;
import net.william278.husksync.config.Settings;
import net.william278.husksync.sync.DataSyncer;
import java.util.Set;
import java.util.UUID;
import net.william278.husksync.data.Data;
import net.william278.husksync.data.Serializer;
import net.william278.husksync.data.Identifier;
import java.util.Map;
import net.william278.husksync.adapter.DataAdapter;
import net.william278.husksync.listener.EventListener;
import net.william278.husksync.redis.RedisManager;
import net.william278.husksync.database.Database;
import net.william278.husksync.util.BukkitMapPersister;
import net.william278.husksync.event.BukkitEventDispatcher;
import net.william278.husksync.util.BukkitTask;
import org.bukkit.plugin.java.JavaPlugin;

public class BukkitHuskSync extends JavaPlugin implements HuskSync, BukkitTask.Supplier, BukkitEventDispatcher, BukkitMapPersister
{
    private static final int METRICS_ID = 13140;
    private static final String PLATFORM_TYPE_ID = "bukkit";
    private Database database;
    private RedisManager redisManager;
    private EventListener eventListener;
    private DataAdapter dataAdapter;
    private Map<Identifier, Serializer<? extends Data>> serializers;
    private Map<UUID, Map<Identifier, Data>> playerCustomDataStore;
    private Set<UUID> lockedPlayers;
    private DataSyncer dataSyncer;
    private Settings settings;
    private Locales locales;
    private Server server;
    private List<Migrator> availableMigrators;
    private LegacyConverter legacyConverter;
    private Map<Integer, MapView> mapViews;
    private BukkitAudiences audiences;
    private MorePaperLib paperLib;
    private AsynchronousScheduler asyncScheduler;
    private RegionalScheduler regionalScheduler;
    private Gson gson;
    private boolean disabling;
    
    public void onEnable() {
        this.disabling = false;
        this.gson = this.createGson();
        this.audiences = this.initializeAudience();
        this.paperLib = new MorePaperLib((Plugin)this);
        this.availableMigrators = new ArrayList<Migrator>();
        this.serializers = new LinkedHashMap<Identifier, Serializer<? extends Data>>();
        this.lockedPlayers = new ConcurrentSkipListSet<UUID>();
        this.playerCustomDataStore = new ConcurrentHashMap<UUID, Map<Identifier, Data>>();
        this.mapViews = new ConcurrentHashMap<Integer, MapView>();
        this.initialize("plugin config & locale files", plugin -> this.loadConfigs());
        this.initialize("data adapter", plugin -> {
            if (this.settings.doCompressData()) {
                this.dataAdapter = new SnappyGsonAdapter(this);
            }
            else {
                this.dataAdapter = new GsonAdapter(this);
            }
            return;
        });
        this.initialize("data serializers", plugin -> {
            this.registerSerializer(Identifier.INVENTORY, new BukkitSerializer.Inventory(this));
            this.registerSerializer(Identifier.ENDER_CHEST, new BukkitSerializer.EnderChest(this));
            this.registerSerializer(Identifier.ADVANCEMENTS, new BukkitSerializer.Advancements(this));
            this.registerSerializer(Identifier.LOCATION, new BukkitSerializer.Location(this));
            this.registerSerializer(Identifier.HEALTH, new BukkitSerializer.Health(this));
            this.registerSerializer(Identifier.HUNGER, new BukkitSerializer.Hunger(this));
            this.registerSerializer(Identifier.GAME_MODE, new BukkitSerializer.GameMode(this));
            this.registerSerializer(Identifier.POTION_EFFECTS, new BukkitSerializer.PotionEffects(this));
            this.registerSerializer(Identifier.STATISTICS, new BukkitSerializer.Statistics(this));
            this.registerSerializer(Identifier.EXPERIENCE, new BukkitSerializer.Experience(this));
            this.registerSerializer(Identifier.PERSISTENT_DATA, new BukkitSerializer.PersistentData(this));
            return;
        });
        this.initialize("data migrators/converters", plugin -> {
            this.availableMigrators.add(new LegacyMigrator(this));
            if (this.isDependencyLoaded("MySqlPlayerDataBridge")) {
                this.availableMigrators.add(new MpdbMigrator(this));
            }
            this.legacyConverter = new BukkitLegacyConverter(this);
            return;
        });
        this.initialize(this.getSettings().getDatabaseType().getDisplayName() + " database connection", plugin -> (this.database = new MySqlDatabase(this)).initialize());
        this.initialize("Redis server connection", plugin -> (this.redisManager = new RedisManager(this)).initialize());
        this.initialize("data syncer", plugin -> (this.dataSyncer = this.getSettings().getSyncMode().create(this)).initialize());
        this.initialize("events", plugin -> this.eventListener = this.createEventListener());
        this.initialize("commands", plugin -> BukkitCommand.Type.registerCommands(this));
        this.initialize("hooks", plugin -> {
            if (this.isDependencyLoaded("Plan") && this.getSettings().usePlanHook()) {
                new PlanHook(this).hookIntoPlan();
            }
            return;
        });
        this.initialize("api", plugin -> BukkitHuskSyncAPI.register(this));
        this.initialize("metrics", plugin -> this.registerMetrics(13140));
        this.checkForUpdates();
    }
    
    protected BukkitAudiences initializeAudience() {
        return BukkitAudiences.create((Plugin)this);
    }
    
    public void onDisable() {
        this.disabling = true;
        if (this.dataSyncer != null) {
            this.dataSyncer.terminate();
        }
        if (this.eventListener != null) {
            this.eventListener.handlePluginDisable();
        }
        BukkitHuskSyncAPI.unregister();
        this.cancelTasks();
        this.log(Level.INFO, "Successfully disabled HuskSync v" + String.valueOf(this.getPluginVersion()), new Throwable[0]);
    }
    
    @NotNull
    protected BukkitEventListener createEventListener() {
        return new BukkitEventListener(this);
    }
    
    @NotNull
    public Set<OnlineUser> getOnlineUsers() {
        return Bukkit.getOnlinePlayers().stream().map(player -> BukkitUser.adapt(player, this)).collect((Collector<? super Object, ?, Set<OnlineUser>>)Collectors.toSet());
    }
    
    @NotNull
    public Optional<OnlineUser> getOnlineUser(@NotNull final UUID uuid) {
        final Player player = Bukkit.getPlayer(uuid);
        if (player == null) {
            return Optional.empty();
        }
        return (Optional<OnlineUser>)Optional.of(BukkitUser.adapt(player, this));
    }
    
    @NotNull
    public Database getDatabase() {
        return this.database;
    }
    
    @NotNull
    public RedisManager getRedisManager() {
        return this.redisManager;
    }
    
    @NotNull
    public DataAdapter getDataAdapter() {
        return this.dataAdapter;
    }
    
    @NotNull
    public DataSyncer getDataSyncer() {
        return this.dataSyncer;
    }
    
    public void setDataSyncer(@NotNull final DataSyncer dataSyncer) {
        this.log(Level.INFO, String.format("Switching data syncer to %s", dataSyncer.getClass().getSimpleName()), new Throwable[0]);
        this.dataSyncer = dataSyncer;
    }
    
    @NotNull
    public Map<Identifier, Serializer<? extends Data>> getSerializers() {
        return this.serializers;
    }
    
    @NotNull
    public List<Migrator> getAvailableMigrators() {
        return this.availableMigrators;
    }
    
    @NotNull
    public Map<Identifier, Data> getPlayerCustomDataStore(@NotNull final OnlineUser user) {
        if (this.playerCustomDataStore.containsKey(user.getUuid())) {
            return this.playerCustomDataStore.get(user.getUuid());
        }
        final Map<Identifier, Data> data = new HashMap<Identifier, Data>();
        this.playerCustomDataStore.put(user.getUuid(), data);
        return data;
    }
    
    @NotNull
    public Settings getSettings() {
        return this.settings;
    }
    
    public void setSettings(@NotNull final Settings settings) {
        this.settings = settings;
    }
    
    @NotNull
    public String getServerName() {
        return this.server.getName();
    }
    
    public void setServer(@NotNull final Server server) {
        this.server = server;
    }
    
    @NotNull
    public Locales getLocales() {
        return this.locales;
    }
    
    public void setLocales(@NotNull final Locales locales) {
        this.locales = locales;
    }
    
    public boolean isDependencyLoaded(@NotNull final String name) {
        return Bukkit.getPluginManager().getPlugin(name) != null;
    }
    
    public void registerMetrics(final int metricsId) {
        if (!this.getPluginVersion().getMetadata().isBlank()) {
            return;
        }
        try {
            new Metrics(this, metricsId);
        }
        catch (final Throwable e) {
            this.log(Level.WARNING, "Failed to register bStats metrics (" + e.getMessage(), new Throwable[0]);
        }
    }
    
    public void log(@NotNull final Level level, @NotNull final String message, @NotNull final Throwable... throwable) {
        if (throwable.length > 0) {
            this.getLogger().log(level, message, throwable[0]);
        }
        else {
            this.getLogger().log(level, message);
        }
    }
    
    @NotNull
    public Version getPluginVersion() {
        return Version.fromString(this.getDescription().getVersion(), "-");
    }
    
    @NotNull
    public Version getMinecraftVersion() {
        return Version.fromString(Bukkit.getBukkitVersion());
    }
    
    @NotNull
    public String getPlatformType() {
        return "bukkit";
    }
    
    public Optional<LegacyConverter> getLegacyConverter() {
        return Optional.of(this.legacyConverter);
    }
    
    @NotNull
    public Set<UUID> getLockedPlayers() {
        return this.lockedPlayers;
    }
    
    @NotNull
    public Gson getGson() {
        return this.gson;
    }
    
    public boolean isDisabling() {
        return this.disabling;
    }
    
    @NotNull
    public Map<Integer, MapView> getMapViews() {
        return this.mapViews;
    }
    
    @NotNull
    public GracefulScheduling getScheduler() {
        return this.paperLib.scheduling();
    }
    
    @NotNull
    public AsynchronousScheduler getAsyncScheduler() {
        return (this.asyncScheduler == null) ? (this.asyncScheduler = this.getScheduler().asyncScheduler()) : this.asyncScheduler;
    }
    
    @NotNull
    public RegionalScheduler getRegionalScheduler() {
        return (this.regionalScheduler == null) ? (this.regionalScheduler = this.getScheduler().globalRegionalScheduler()) : this.regionalScheduler;
    }
    
    @NotNull
    public AudienceProvider getAudiences() {
        return this.audiences;
    }
    
    @NotNull
    public CommandRegistration getCommandRegistrar() {
        return this.paperLib.commandRegistration();
    }
    
    @NotNull
    public HuskSync getPlugin() {
        return this;
    }
}
