// 
// Decompiled by Procyon v0.6.0
// 

package net.william278.husksync.config;

import java.util.function.Function;
import java.util.Arrays;
import java.util.Locale;
import net.william278.husksync.libraries.annotations.NotNull;
import net.william278.husksync.listener.EventListener;
import java.util.Collection;
import net.william278.husksync.data.Identifier;
import net.william278.husksync.data.DataSnapshot;
import java.util.ArrayList;
import net.william278.husksync.sync.DataSyncer;
import java.util.List;
import java.util.Map;
import net.william278.husksync.database.Database;
import net.william278.husksync.libraries.annotaml.YamlKey;
import net.william278.husksync.libraries.annotaml.YamlComment;
import net.william278.husksync.libraries.annotaml.YamlFile;

@YamlFile(header = """
                   \u250f\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2513
                   \u2503        HuskSync Config       \u2503
                   \u2503    Developed by William278   \u2503
                   \u2523\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u251b
                   \u2523\u2578 Information: https://william278.net/project/husksync
                   \u2523\u2578 Config Help: https://william278.net/docs/husksync/config-file/
                   \u2517\u2578 Documentation: https://william278.net/docs/husksync""")
public class Settings
{
    @YamlComment("Locale of the default language file to use. Docs: https://william278.net/docs/husksync/translations")
    @YamlKey("language")
    private String language;
    @YamlComment("Whether to automatically check for plugin updates on startup")
    @YamlKey("check_for_updates")
    private boolean checkForUpdates;
    @YamlComment("Specify a common ID for grouping servers running HuskSync. Don't modify this unless you know what you're doing!")
    @YamlKey("cluster_id")
    private String clusterId;
    @YamlComment("Enable development debug logging")
    @YamlKey("debug_logging")
    private boolean debugLogging;
    @YamlComment("Whether to provide modern, rich TAB suggestions for commands (if available)")
    @YamlKey("brigadier_tab_completion")
    private boolean brigadierTabCompletion;
    @YamlComment("Whether to enable the Player Analytics hook. Docs: https://william278.net/docs/husksync/plan-hook")
    @YamlKey("enable_plan_hook")
    private boolean enablePlanHook;
    @YamlComment("Type of database to use (MYSQL, MARIADB)")
    @YamlKey("database.type")
    private Database.Type databaseType;
    @YamlComment("Specify credentials here for your MYSQL or MARIADB database")
    @YamlKey("database.credentials.host")
    private String mySqlHost;
    @YamlKey("database.credentials.port")
    private int mySqlPort;
    @YamlKey("database.credentials.database")
    private String mySqlDatabase;
    @YamlKey("database.credentials.username")
    private String mySqlUsername;
    @YamlKey("database.credentials.password")
    private String mySqlPassword;
    @YamlKey("database.credentials.parameters")
    private String mySqlConnectionParameters;
    @YamlComment("MYSQL / MARIADB database Hikari connection pool properties. Don't modify this unless you know what you're doing!")
    @YamlKey("database.connection_pool.maximum_pool_size")
    private int mySqlConnectionPoolSize;
    @YamlKey("database.connection_pool.minimum_idle")
    private int mySqlConnectionPoolIdle;
    @YamlKey("database.connection_pool.maximum_lifetime")
    private long mySqlConnectionPoolLifetime;
    @YamlKey("database.connection_pool.keepalive_time")
    private long mySqlConnectionPoolKeepAlive;
    @YamlKey("database.connection_pool.connection_timeout")
    private long mySqlConnectionPoolTimeout;
    @YamlComment("Names of tables to use on your database. Don't modify this unless you know what you're doing!")
    @YamlKey("database.table_names")
    private Map<String, String> tableNames;
    @YamlComment("Specify the credentials of your Redis database here. Set \"password\" to '' if you don't have one")
    @YamlKey("redis.credentials.host")
    private String redisHost;
    @YamlKey("redis.credentials.port")
    private int redisPort;
    @YamlKey("redis.credentials.password")
    private String redisPassword;
    @YamlKey("redis.use_ssl")
    private boolean redisUseSsl;
    @YamlComment("If you're using Redis Sentinel, specify the master set name. If you don't know what this is, don't change anything here.")
    @YamlKey("redis.sentinel.master")
    private String redisSentinelMaster;
    @YamlComment("List of host:port pairs")
    @YamlKey("redis.sentinel.nodes")
    private List<String> redisSentinelNodes;
    @YamlKey("redis.sentinel.password")
    private String redisSentinelPassword;
    @YamlComment("The data synchronization mode to use (LOCKSTEP or DELAY). LOCKSTEP is recommended for most networks. Docs: https://william278.net/docs/husksync/sync-modes")
    @YamlKey("synchronization.mode")
    private DataSyncer.Mode syncMode;
    @YamlComment("The number of data snapshot backups that should be kept at once per user")
    @YamlKey("synchronization.max_user_data_snapshots")
    private int maxUserDataSnapshots;
    @YamlComment("Number of hours between new snapshots being saved as backups (Use \"0\" to backup all snapshots)")
    @YamlKey("synchronization.snapshot_backup_frequency")
    private int snapshotBackupFrequency;
    @YamlComment("List of save cause IDs for which a snapshot will be automatically pinned (so it won't be rotated). Docs: https://william278.net/docs/husksync/data-rotation#save-causes")
    @YamlKey("synchronization.auto_pinned_save_causes")
    private List<String> autoPinnedSaveCauses;
    @YamlComment("Whether to create a snapshot for users on a world when the server saves that world")
    @YamlKey("synchronization.save_on_world_save")
    private boolean saveOnWorldSave;
    @YamlComment("Whether to create a snapshot for users when they die (containing their death drops)")
    @YamlKey("synchronization.save_on_death.enabled")
    private boolean saveOnDeath;
    @YamlComment("What items to save in death snapshots? (DROPS or ITEMS_TO_KEEP).  Note that ITEMS_TO_KEEP (suggested for keepInventory servers) requires a Paper 1.19.4+ server.")
    @YamlKey("synchronization.save_on_death.items_to_save")
    private DeathItemsMode deathItemsMode;
    @YamlComment("Should a death snapshot still be created even if the items to save on the player's death are empty?")
    @YamlKey("synchronization.save_on_death.save_empty_items")
    private boolean saveEmptyDeathItems;
    @YamlComment("Whether dead players who log out and log in to a different server should have their items saved.")
    @YamlKey("synchronization.save_on_death.sync_dead_players_changing_server")
    private boolean synchronizeDeadPlayersChangingServer;
    @YamlComment("Whether to use the snappy data compression algorithm. Keep on unless you know what you're doing")
    @YamlKey("synchronization.compress_data")
    private boolean compressData;
    @YamlComment("Where to display sync notifications (ACTION_BAR, CHAT, TOAST or NONE)")
    @YamlKey("synchronization.notification_display_slot")
    private Locales.NotificationSlot notificationSlot;
    @YamlComment("(Experimental) Persist Cartography Table locked maps to let them be viewed on any server")
    @YamlKey("synchronization.persist_locked_maps")
    private boolean persistLockedMaps;
    @YamlComment("Whether to synchronize player max health (requires health syncing to be enabled)")
    @YamlKey("synchronization.synchronize_max_health")
    private boolean synchronizeMaxHealth;
    @YamlComment("If using the DELAY sync method, how long should this server listen for Redis key data updates before pulling data from the database instead (i.e., if the user did not change servers).")
    @YamlKey("synchronization.network_latency_milliseconds")
    private int networkLatencyMilliseconds;
    @YamlComment("Which data types to synchronize (Docs: https://william278.net/docs/husksync/sync-features)")
    @YamlKey("synchronization.features")
    private Map<String, Boolean> synchronizationFeatures;
    @YamlComment("Commands which should be blocked before a player has finished syncing (Use * to block all commands)")
    @YamlKey("synchronization.blacklisted_commands_while_locked")
    private List<String> blacklistedCommandsWhileLocked;
    @YamlComment("Event priorities for listeners (HIGHEST, NORMAL, LOWEST). Change if you encounter plugin conflicts")
    @YamlKey("synchronization.event_priorities")
    private Map<String, String> syncEventPriorities;
    
    public Settings() {
        this.language = "en-gb";
        this.checkForUpdates = true;
        this.clusterId = "";
        this.debugLogging = false;
        this.brigadierTabCompletion = false;
        this.enablePlanHook = true;
        this.databaseType = Database.Type.MYSQL;
        this.mySqlHost = "localhost";
        this.mySqlPort = 3306;
        this.mySqlDatabase = "HuskSync";
        this.mySqlUsername = "root";
        this.mySqlPassword = "pa55w0rd";
        this.mySqlConnectionParameters = "?autoReconnect=true&useSSL=false&useUnicode=true&characterEncoding=UTF-8";
        this.mySqlConnectionPoolSize = 10;
        this.mySqlConnectionPoolIdle = 10;
        this.mySqlConnectionPoolLifetime = 1800000L;
        this.mySqlConnectionPoolKeepAlive = 0L;
        this.mySqlConnectionPoolTimeout = 5000L;
        this.tableNames = TableName.getDefaults();
        this.redisHost = "localhost";
        this.redisPort = 6379;
        this.redisPassword = "";
        this.redisUseSsl = false;
        this.redisSentinelMaster = "";
        this.redisSentinelNodes = new ArrayList<String>();
        this.redisSentinelPassword = "";
        this.syncMode = DataSyncer.Mode.LOCKSTEP;
        this.maxUserDataSnapshots = 16;
        this.snapshotBackupFrequency = 4;
        this.autoPinnedSaveCauses = List.of(DataSnapshot.SaveCause.INVENTORY_COMMAND.name(), DataSnapshot.SaveCause.ENDERCHEST_COMMAND.name(), DataSnapshot.SaveCause.BACKUP_RESTORE.name(), DataSnapshot.SaveCause.LEGACY_MIGRATION.name(), DataSnapshot.SaveCause.MPDB_MIGRATION.name());
        this.saveOnWorldSave = true;
        this.saveOnDeath = false;
        this.deathItemsMode = DeathItemsMode.DROPS;
        this.saveEmptyDeathItems = true;
        this.synchronizeDeadPlayersChangingServer = true;
        this.compressData = true;
        this.notificationSlot = Locales.NotificationSlot.ACTION_BAR;
        this.persistLockedMaps = true;
        this.synchronizeMaxHealth = true;
        this.networkLatencyMilliseconds = 500;
        this.synchronizationFeatures = Identifier.getConfigMap();
        this.blacklistedCommandsWhileLocked = new ArrayList<String>(List.of("*"));
        this.syncEventPriorities = EventListener.ListenerType.getDefaults();
    }
    
    @NotNull
    public String getLanguage() {
        return this.language;
    }
    
    public boolean doCheckForUpdates() {
        return this.checkForUpdates;
    }
    
    @NotNull
    public String getClusterId() {
        return this.clusterId;
    }
    
    public boolean doDebugLogging() {
        return this.debugLogging;
    }
    
    public boolean doBrigadierTabCompletion() {
        return this.brigadierTabCompletion;
    }
    
    public boolean usePlanHook() {
        return this.enablePlanHook;
    }
    
    @NotNull
    public Database.Type getDatabaseType() {
        return this.databaseType;
    }
    
    @NotNull
    public String getMySqlHost() {
        return this.mySqlHost;
    }
    
    public int getMySqlPort() {
        return this.mySqlPort;
    }
    
    @NotNull
    public String getMySqlDatabase() {
        return this.mySqlDatabase;
    }
    
    @NotNull
    public String getMySqlUsername() {
        return this.mySqlUsername;
    }
    
    @NotNull
    public String getMySqlPassword() {
        return this.mySqlPassword;
    }
    
    @NotNull
    public String getMySqlConnectionParameters() {
        return this.mySqlConnectionParameters;
    }
    
    @NotNull
    public String getTableName(@NotNull final TableName tableName) {
        return this.tableNames.getOrDefault(tableName.name().toLowerCase(Locale.ENGLISH), tableName.defaultName);
    }
    
    public int getMySqlConnectionPoolSize() {
        return this.mySqlConnectionPoolSize;
    }
    
    public int getMySqlConnectionPoolIdle() {
        return this.mySqlConnectionPoolIdle;
    }
    
    public long getMySqlConnectionPoolLifetime() {
        return this.mySqlConnectionPoolLifetime;
    }
    
    public long getMySqlConnectionPoolKeepAlive() {
        return this.mySqlConnectionPoolKeepAlive;
    }
    
    public long getMySqlConnectionPoolTimeout() {
        return this.mySqlConnectionPoolTimeout;
    }
    
    @NotNull
    public String getRedisHost() {
        return this.redisHost;
    }
    
    public int getRedisPort() {
        return this.redisPort;
    }
    
    @NotNull
    public String getRedisPassword() {
        return this.redisPassword;
    }
    
    public boolean redisUseSsl() {
        return this.redisUseSsl;
    }
    
    @NotNull
    public String getRedisSentinelMaster() {
        return this.redisSentinelMaster;
    }
    
    @NotNull
    public List<String> getRedisSentinelNodes() {
        return this.redisSentinelNodes;
    }
    
    @NotNull
    public String getRedisSentinelPassword() {
        return this.redisSentinelPassword;
    }
    
    @NotNull
    public DataSyncer.Mode getSyncMode() {
        return this.syncMode;
    }
    
    public int getMaxUserDataSnapshots() {
        return this.maxUserDataSnapshots;
    }
    
    public int getBackupFrequency() {
        return this.snapshotBackupFrequency;
    }
    
    public boolean doSaveOnWorldSave() {
        return this.saveOnWorldSave;
    }
    
    public boolean doSaveOnDeath() {
        return this.saveOnDeath;
    }
    
    @NotNull
    public DeathItemsMode getDeathItemsMode() {
        return this.deathItemsMode;
    }
    
    public boolean doSaveEmptyDeathItems() {
        return this.saveEmptyDeathItems;
    }
    
    public boolean doCompressData() {
        return this.compressData;
    }
    
    public boolean doAutoPin(@NotNull final DataSnapshot.SaveCause cause) {
        return this.autoPinnedSaveCauses.contains(cause.name());
    }
    
    @NotNull
    public Locales.NotificationSlot getNotificationDisplaySlot() {
        return this.notificationSlot;
    }
    
    public boolean doPersistLockedMaps() {
        return this.persistLockedMaps;
    }
    
    public boolean doSynchronizeDeadPlayersChangingServer() {
        return this.synchronizeDeadPlayersChangingServer;
    }
    
    public boolean doSynchronizeMaxHealth() {
        return this.synchronizeMaxHealth;
    }
    
    public int getNetworkLatencyMilliseconds() {
        return this.networkLatencyMilliseconds;
    }
    
    @NotNull
    public Map<String, Boolean> getSynchronizationFeatures() {
        return this.synchronizationFeatures;
    }
    
    public boolean isSyncFeatureEnabled(@NotNull final Identifier id) {
        return id.isCustom() || this.getSynchronizationFeatures().getOrDefault(id.getKeyValue(), id.isEnabledByDefault());
    }
    
    @NotNull
    public List<String> getBlacklistedCommandsWhileLocked() {
        return this.blacklistedCommandsWhileLocked;
    }
    
    @NotNull
    public EventListener.Priority getEventPriority(@NotNull final EventListener.ListenerType type) {
        try {
            return EventListener.Priority.valueOf(this.syncEventPriorities.get(type.name().toLowerCase(Locale.ENGLISH)));
        }
        catch (final IllegalArgumentException e) {
            return EventListener.Priority.NORMAL;
        }
    }
    
    public enum DeathItemsMode
    {
        DROPS, 
        ITEMS_TO_KEEP;
    }
    
    public enum TableName
    {
        USERS("husksync_users"), 
        USER_DATA("husksync_user_data");
        
        private final String defaultName;
        
        private TableName(final String defaultName) {
            this.defaultName = defaultName;
        }
        
        @NotNull
        private Map.Entry<String, String> toEntry() {
            return Map.entry(this.name().toLowerCase(Locale.ENGLISH), this.defaultName);
        }
        
        @NotNull
        private static Map<String, String> getDefaults() {
            return Map.ofEntries((Map.Entry<? extends String, ? extends String>[])Arrays.stream(values()).map((Function<? super TableName, ?>)TableName::toEntry).toArray(Map.Entry[]::new));
        }
    }
}
