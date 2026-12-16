// 
// Decompiled by Procyon v0.6.0
// 

package net.william278.husksync.migrator;

import org.bukkit.entity.EntityType;
import org.bukkit.Material;
import java.util.Iterator;
import java.util.Map;
import org.bukkit.Statistic;
import java.util.HashMap;
import me.william278.husksync.bukkit.data.DataSerializer;
import net.william278.husksync.data.Data;
import net.william278.husksync.data.BukkitData;
import net.william278.husksync.util.BukkitLegacyConverter;
import java.util.List;
import java.sql.ResultSet;
import java.sql.PreparedStatement;
import java.sql.Connection;
import net.william278.husksync.data.DataSnapshot;
import java.util.concurrent.atomic.AtomicInteger;
import net.william278.husksync.user.User;
import java.util.UUID;
import java.util.regex.Pattern;
import java.util.ArrayList;
import java.util.Locale;
import net.william278.husksync.libraries.hikari.HikariDataSource;
import java.util.logging.Level;
import java.util.concurrent.CompletableFuture;
import net.william278.husksync.libraries.annotations.NotNull;
import net.william278.husksync.HuskSync;
import net.william278.husksync.libraries.hslconverter.HSLConverter;

public class LegacyMigrator extends Migrator
{
    private final HSLConverter hslConverter;
    private String sourceHost;
    private int sourcePort;
    private String sourceUsername;
    private String sourcePassword;
    private String sourceDatabase;
    private String sourcePlayersTable;
    private String sourceDataTable;
    
    public LegacyMigrator(@NotNull final HuskSync plugin) {
        super(plugin);
        this.hslConverter = HSLConverter.getInstance();
        this.sourceHost = plugin.getSettings().getMySqlHost();
        this.sourcePort = plugin.getSettings().getMySqlPort();
        this.sourceUsername = plugin.getSettings().getMySqlUsername();
        this.sourcePassword = plugin.getSettings().getMySqlPassword();
        this.sourceDatabase = plugin.getSettings().getMySqlDatabase();
        this.sourcePlayersTable = "husksync_players";
        this.sourceDataTable = "husksync_data";
    }
    
    @Override
    public CompletableFuture<Boolean> start() {
        this.plugin.log(Level.INFO, "Starting migration of legacy HuskSync v1.x data...", new Throwable[0]);
        final long startTime = System.currentTimeMillis();
        return this.plugin.supplyAsync(() -> {
            this.plugin.log(Level.INFO, "Preparing existing database (wiping)...", new Throwable[0]);
            this.plugin.getDatabase().wipeDatabase();
            this.plugin.log(Level.INFO, "Successfully wiped user data database (took " + (System.currentTimeMillis() - startTime) + "ms)", new Throwable[0]);
            final String jdbcUrl = "jdbc:mysql://" + this.sourceHost + ":" + this.sourcePort + "/" + this.sourceDatabase;
            try {
                final HikariDataSource connectionPool = new HikariDataSource();
                try {
                    this.plugin.log(Level.INFO, "Establishing connection to legacy database...", new Throwable[0]);
                    connectionPool.setJdbcUrl(jdbcUrl);
                    connectionPool.setUsername(this.sourceUsername);
                    connectionPool.setPassword(this.sourcePassword);
                    connectionPool.setPoolName((this.getIdentifier() + "_migrator_pool").toUpperCase(Locale.ENGLISH));
                    this.plugin.log(Level.INFO, "Downloading raw data from the legacy database (this might take a while)...", new Throwable[0]);
                    final ArrayList dataToMigrate = new ArrayList<LegacyData>();
                    final Connection connection = connectionPool.getConnection();
                    try {
                        final PreparedStatement statement = connection.prepareStatement("""
                                                                                        SELECT `uuid`, `username`, `inventory`, `ender_chest`, `health`, `max_health`, `health_scale`, `hunger`, `saturation`, `saturation_exhaustion`, `selected_slot`, `status_effects`, `total_experience`, `exp_level`, `exp_progress`, `game_mode`, `statistics`, `is_flying`, `advancements`, `location`
                                                                                        FROM `%source_players_table%`
                                                                                        INNER JOIN `%source_data_table%`
                                                                                        ON `%source_players_table%`.`id` = `%source_data_table%`.`player_id`
                                                                                        WHERE `username` IS NOT NULL;
                                                                                        """.replaceAll(Pattern.quote("%source_players_table%"), this.sourcePlayersTable).replaceAll(Pattern.quote("%source_data_table%"), this.sourceDataTable));
                        try {
                            final ResultSet resultSet = statement.executeQuery();
                            try {
                                int playersMigrated = 0;
                                while (resultSet.next()) {
                                    new LegacyData(new User(UUID.fromString(resultSet.getString("uuid")), resultSet.getString("username")), resultSet.getString("inventory"), resultSet.getString("ender_chest"), resultSet.getDouble("health"), resultSet.getDouble("max_health"), resultSet.getDouble("health_scale"), resultSet.getInt("hunger"), resultSet.getFloat("saturation"), resultSet.getFloat("saturation_exhaustion"), resultSet.getInt("selected_slot"), resultSet.getString("status_effects"), resultSet.getInt("total_experience"), resultSet.getInt("exp_level"), resultSet.getFloat("exp_progress"), resultSet.getString("game_mode"), resultSet.getString("statistics"), resultSet.getBoolean("is_flying"), resultSet.getString("advancements"), resultSet.getString("location"));
                                    final LegacyData legacyData;
                                    final Object o;
                                    ((List<LegacyData>)o).add(legacyData);
                                    if (++playersMigrated % 50 == 0) {
                                        this.plugin.log(Level.INFO, "Downloaded legacy data for " + playersMigrated + " players...", new Throwable[0]);
                                    }
                                }
                                if (resultSet != null) {
                                    resultSet.close();
                                }
                            }
                            catch (final Throwable t) {
                                if (resultSet != null) {
                                    try {
                                        resultSet.close();
                                    }
                                    catch (final Throwable exception) {
                                        t.addSuppressed(exception);
                                    }
                                }
                                throw t;
                            }
                            if (statement != null) {
                                statement.close();
                            }
                        }
                        catch (final Throwable t2) {
                            if (statement != null) {
                                try {
                                    statement.close();
                                }
                                catch (final Throwable exception2) {
                                    t2.addSuppressed(exception2);
                                }
                            }
                            throw t2;
                        }
                        if (connection != null) {
                            connection.close();
                        }
                    }
                    catch (final Throwable t3) {
                        if (connection != null) {
                            try {
                                connection.close();
                            }
                            catch (final Throwable exception3) {
                                t3.addSuppressed(exception3);
                            }
                        }
                        throw t3;
                    }
                    this.plugin.log(Level.INFO, "Completed download of " + dataToMigrate.size() + " entries from the legacy database!", new Throwable[0]);
                    this.plugin.log(Level.INFO, "Converting HuskSync 1.x data to the new user data format (this might take a while)...", new Throwable[0]);
                    final AtomicInteger playersConverted = new AtomicInteger();
                    dataToMigrate.forEach(data -> {
                        final DataSnapshot.Packed convertedData = data.toUserData(this.hslConverter, this.plugin);
                        this.plugin.getDatabase().ensureUser(data.user());
                        try {
                            this.plugin.getDatabase().addSnapshot(data.user(), convertedData);
                        }
                        catch (final Throwable e2) {
                            this.plugin.log(Level.SEVERE, "Failed to migrate legacy data for " + data.user().getUsername() + ": " + e2.getMessage(), new Throwable[0]);
                            return;
                        }
                        playersConverted.getAndIncrement();
                        if (playersConverted.get() % 50 == 0) {
                            this.plugin.log(Level.INFO, "Converted legacy data for " + String.valueOf(playersConverted) + " players...", new Throwable[0]);
                        }
                        return;
                    });
                    this.plugin.log(Level.INFO, "Migration complete for " + dataToMigrate.size() + " users in " + (System.currentTimeMillis() - startTime) / 1000L + " seconds!", new Throwable[0]);
                    true;
                    connectionPool.close();
                    return;
                }
                catch (final Throwable t4) {
                    try {
                        connectionPool.close();
                    }
                    catch (final Throwable exception4) {
                        t4.addSuppressed(exception4);
                    }
                    throw t4;
                }
            }
            catch (final Throwable e) {
                this.plugin.log(Level.SEVERE, "Error while migrating legacy data: " + e.getMessage() + " - are your source database credentials correct?", e);
                return Boolean.valueOf(false);
            }
        });
    }
    
    @Override
    public void handleConfigurationCommand(@NotNull final String[] args) {
        if (args.length == 2) {
            final String lowerCase = args[0].toLowerCase(Locale.ENGLISH);
            int n = -1;
            switch (lowerCase.hashCode()) {
                case 3208616: {
                    if (lowerCase.equals("host")) {
                        n = 0;
                        break;
                    }
                    break;
                }
                case 3446913: {
                    if (lowerCase.equals("port")) {
                        n = 1;
                        break;
                    }
                    break;
                }
                case -265713450: {
                    if (lowerCase.equals("username")) {
                        n = 2;
                        break;
                    }
                    break;
                }
                case 1216985755: {
                    if (lowerCase.equals("password")) {
                        n = 3;
                        break;
                    }
                    break;
                }
                case 1789464955: {
                    if (lowerCase.equals("database")) {
                        n = 4;
                        break;
                    }
                    break;
                }
                case -1493052671: {
                    if (lowerCase.equals("players_table")) {
                        n = 5;
                        break;
                    }
                    break;
                }
                case 1620027129: {
                    if (lowerCase.equals("data_table")) {
                        n = 6;
                        break;
                    }
                    break;
                }
            }
            Label_0363: {
                switch (n) {
                    case 0: {
                        this.sourceHost = args[1];
                        break;
                    }
                    case 1: {
                        try {
                            this.sourcePort = Integer.parseInt(args[1]);
                            break;
                        }
                        catch (final NumberFormatException e) {
                            break Label_0363;
                        }
                    }
                    case 2: {
                        this.sourceUsername = args[1];
                        break;
                    }
                    case 3: {
                        this.sourcePassword = args[1];
                        break;
                    }
                    case 4: {
                        this.sourceDatabase = args[1];
                        break;
                    }
                    case 5: {
                        this.sourcePlayersTable = args[1];
                        break;
                    }
                    case 6: {
                        this.sourceDataTable = args[1];
                        break;
                    }
                    default: {
                        break Label_0363;
                    }
                }
                this.plugin.log(Level.INFO, this.getHelpMenu(), new Throwable[0]);
                this.plugin.log(Level.INFO, "Successfully set " + args[0] + " to " + this.obfuscateDataString(args[1]), new Throwable[0]);
                return;
            }
            this.plugin.log(Level.INFO, "Invalid operation, could not set " + args[0] + " to " + this.obfuscateDataString(args[1]) + " (is it a valid option?)", new Throwable[0]);
        }
        else {
            this.plugin.log(Level.INFO, this.getHelpMenu(), new Throwable[0]);
        }
    }
    
    @NotNull
    @Override
    public String getIdentifier() {
        return "legacy";
    }
    
    @NotNull
    @Override
    public String getName() {
        return "HuskSync v1.x --> v3.x Migrator";
    }
    
    @NotNull
    @Override
    public String getHelpMenu() {
        return """
               === HuskSync v1.x --> v3.x Migration Wizard =========
               This will migrate all user data from HuskSync v1.x to
               HuskSync v3.x's new format. To perform the migration,
               please follow the steps below carefully.
               
               [!] Existing data in the database will be wiped. [!]
               
               STEP 1] Please ensure no players are on any servers.
               
               STEP 2] HuskSync will need to connect to the database
               used to hold the existing, legacy HuskSync data.
               If this is the same database as the one you are
               currently using, you probably don't need to change
               anything.
               Please check that the credentials below are the
               correct credentials of the source legacy HuskSync
               database.
               - host: %source_host%
               - port: %source_port%
               - username: %source_username%
               - password: %source_password%
               - database: %source_database%
               - players_table: %source_players_table%
               - data_table: %source_data_table%
               If any of these are not correct, please correct them
               using the command:
               "husksync migrate legacy set <parameter> <value>"
               (e.g.: "husksync migrate legacy set host 1.2.3.4")
               
               STEP 3] HuskSync will migrate data into the database
               tables configures in the config.yml file of this
               server. Please make sure you're happy with this
               before proceeding.
               
               STEP 4] To start the migration, please run:
               "husksync migrate legacy start"
               """.replaceAll(Pattern.quote("%source_host%"), this.obfuscateDataString(this.sourceHost)).replaceAll(Pattern.quote("%source_port%"), Integer.toString(this.sourcePort)).replaceAll(Pattern.quote("%source_username%"), this.obfuscateDataString(this.sourceUsername)).replaceAll(Pattern.quote("%source_password%"), this.obfuscateDataString(this.sourcePassword)).replaceAll(Pattern.quote("%source_database%"), this.sourceDatabase).replaceAll(Pattern.quote("%source_players_table%"), this.sourcePlayersTable).replaceAll(Pattern.quote("%source_data_table%"), this.sourceDataTable);
    }
    
    record LegacyData(@NotNull User user, @NotNull String serializedInventory, @NotNull String serializedEnderChest, double health, double maxHealth, double healthScale, int hunger, float saturation, float saturationExhaustion, int selectedSlot, @NotNull String serializedPotionEffects, int totalExp, int expLevel, float expProgress, @NotNull String gameMode, @NotNull String serializedStatistics, boolean isFlying, @NotNull String serializedAdvancements, @NotNull String serializedLocation) {
        @NotNull
        public DataSnapshot.Packed toUserData(@NotNull final HSLConverter converter, @NotNull final HuskSync plugin) {
            try {
                final DataSerializer.StatisticData stats = converter.deserializeStatisticData(this.serializedStatistics);
                final DataSerializer.PlayerLocation loc = converter.deserializePlayerLocationData(this.serializedLocation);
                final BukkitLegacyConverter adapter = plugin.getLegacyConverter().orElseThrow(() -> new IllegalStateException("Legacy converter not present"));
                return DataSnapshot.builder(plugin).inventory(BukkitData.Items.Inventory.from(adapter.deserializeLegacyItemStacks(this.serializedInventory), this.selectedSlot)).enderChest(BukkitData.Items.EnderChest.adapt(adapter.deserializeLegacyItemStacks(this.serializedEnderChest))).location(BukkitData.Location.from((loc == null) ? 0.0 : loc.x(), (loc == null) ? 64.0 : loc.y(), (loc == null) ? 0.0 : loc.z(), (loc == null) ? 90.0f : loc.yaw(), (loc == null) ? 180.0f : loc.pitch(), new Data.Location.World((loc == null) ? "world" : loc.worldName(), UUID.randomUUID(), "NORMAL"))).advancements(BukkitData.Advancements.from(converter.deserializeAdvancementData(this.serializedAdvancements).stream().map(data -> Data.Advancements.Advancement.adapt(data.key(), data.criteriaMap())).toList())).statistics(BukkitData.Statistics.from(BukkitData.Statistics.createStatisticsMap(this.convertStatisticMap(stats.untypedStatisticValues()), this.convertMaterialStatisticMap(stats.blockStatisticValues()), this.convertMaterialStatisticMap(stats.itemStatisticValues()), this.convertEntityStatisticMap(stats.entityStatisticValues())))).health(BukkitData.Health.from(this.health, this.maxHealth, this.healthScale)).hunger(BukkitData.Hunger.from(this.hunger, this.saturation, this.saturationExhaustion)).experience(BukkitData.Experience.from(this.totalExp, this.expLevel, this.expProgress)).gameMode(BukkitData.GameMode.from(this.gameMode, this.isFlying, this.isFlying)).saveCause(DataSnapshot.SaveCause.LEGACY_MIGRATION).buildAndPack();
            }
            catch (final Throwable e) {
                throw new IllegalStateException(e);
            }
        }
        
        private Map<String, Integer> convertStatisticMap(@NotNull final HashMap<Statistic, Integer> rawMap) {
            final HashMap<String, Integer> convertedMap = new HashMap<String, Integer>();
            for (final Map.Entry<Statistic, Integer> entry : rawMap.entrySet()) {
                convertedMap.put(entry.getKey().getKey().toString(), entry.getValue());
            }
            return convertedMap;
        }
        
        private Map<String, Map<String, Integer>> convertMaterialStatisticMap(@NotNull final HashMap<Statistic, HashMap<Material, Integer>> rawMap) {
            final Map<String, Map<String, Integer>> convertedMap = new HashMap<String, Map<String, Integer>>();
            for (final Map.Entry<Statistic, HashMap<Material, Integer>> entry : rawMap.entrySet()) {
                for (final Map.Entry<Material, Integer> materialEntry : entry.getValue().entrySet()) {
                    convertedMap.computeIfAbsent(entry.getKey().getKey().toString(), k -> new HashMap()).put(materialEntry.getKey().getKey().toString(), materialEntry.getValue());
                }
            }
            return convertedMap;
        }
        
        private Map<String, Map<String, Integer>> convertEntityStatisticMap(@NotNull final HashMap<Statistic, HashMap<EntityType, Integer>> rawMap) {
            final Map<String, Map<String, Integer>> convertedMap = new HashMap<String, Map<String, Integer>>();
            for (final Map.Entry<Statistic, HashMap<EntityType, Integer>> entry : rawMap.entrySet()) {
                for (final Map.Entry<EntityType, Integer> materialEntry : entry.getValue().entrySet()) {
                    convertedMap.computeIfAbsent(entry.getKey().getKey().toString(), k -> new HashMap()).put(materialEntry.getKey().getKey().toString(), materialEntry.getValue());
                }
            }
            return convertedMap;
        }
        
        @NotNull
        public User user() {
            return this.user;
        }
        
        @NotNull
        public String serializedInventory() {
            return this.serializedInventory;
        }
        
        @NotNull
        public String serializedEnderChest() {
            return this.serializedEnderChest;
        }
        
        @NotNull
        public String serializedPotionEffects() {
            return this.serializedPotionEffects;
        }
        
        @NotNull
        public String gameMode() {
            return this.gameMode;
        }
        
        @NotNull
        public String serializedStatistics() {
            return this.serializedStatistics;
        }
        
        @NotNull
        public String serializedAdvancements() {
            return this.serializedAdvancements;
        }
        
        @NotNull
        public String serializedLocation() {
            return this.serializedLocation;
        }
    }
}
