// 
// Decompiled by Procyon v0.6.0
// 

package net.william278.husksync.migrator;

import org.bukkit.inventory.Inventory;
import net.william278.husksync.data.Data;
import net.william278.husksync.data.BukkitData;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.InventoryHolder;
import org.bukkit.event.inventory.InventoryType;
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
import java.util.Objects;
import org.bukkit.Bukkit;
import org.bukkit.plugin.Plugin;
import net.william278.husksync.HuskSync;
import net.william278.husksync.libraries.annotations.NotNull;
import net.william278.husksync.BukkitHuskSync;
import net.william278.husksync.libraries.mpdbconverter.MPDBConverter;

public class MpdbMigrator extends Migrator
{
    private final MPDBConverter mpdbConverter;
    private String sourceHost;
    private int sourcePort;
    private String sourceUsername;
    private String sourcePassword;
    private String sourceDatabase;
    private String sourceInventoryTable;
    private String sourceEnderChestTable;
    private String sourceExperienceTable;
    
    public MpdbMigrator(@NotNull final BukkitHuskSync plugin) {
        super(plugin);
        this.mpdbConverter = MPDBConverter.getInstance(Objects.requireNonNull(Bukkit.getPluginManager().getPlugin("MySQLPlayerDataBridge"), "MySQLPlayerDataBridge dependency not found!"));
        this.sourceHost = plugin.getSettings().getMySqlHost();
        this.sourcePort = plugin.getSettings().getMySqlPort();
        this.sourceUsername = plugin.getSettings().getMySqlUsername();
        this.sourcePassword = plugin.getSettings().getMySqlPassword();
        this.sourceDatabase = plugin.getSettings().getMySqlDatabase();
        this.sourceInventoryTable = "mpdb_inventory";
        this.sourceEnderChestTable = "mpdb_enderchest";
        this.sourceExperienceTable = "mpdb_experience";
    }
    
    @Override
    public CompletableFuture<Boolean> start() {
        this.plugin.log(Level.INFO, "Starting migration from MySQLPlayerDataBridge to HuskSync...", new Throwable[0]);
        final long startTime = System.currentTimeMillis();
        return this.plugin.supplyAsync(() -> {
            this.plugin.log(Level.INFO, "Preparing existing database (wiping)...", new Throwable[0]);
            this.plugin.getDatabase().wipeDatabase();
            this.plugin.log(Level.INFO, "Successfully wiped user data database (took " + (System.currentTimeMillis() - startTime) + "ms)", new Throwable[0]);
            final String jdbcUrl = "jdbc:mysql://" + this.sourceHost + ":" + this.sourcePort + "/" + this.sourceDatabase;
            try {
                final HikariDataSource connectionPool = new HikariDataSource();
                try {
                    this.plugin.log(Level.INFO, "Establishing connection to MySQLPlayerDataBridge database...", new Throwable[0]);
                    connectionPool.setJdbcUrl(jdbcUrl);
                    connectionPool.setUsername(this.sourceUsername);
                    connectionPool.setPassword(this.sourcePassword);
                    connectionPool.setPoolName((this.getIdentifier() + "_migrator_pool").toUpperCase(Locale.ENGLISH));
                    this.plugin.log(Level.INFO, "Downloading raw data from the MySQLPlayerDataBridge database (this might take a while)...", new Throwable[0]);
                    final ArrayList dataToMigrate = new ArrayList<MpdbData>();
                    final Connection connection = connectionPool.getConnection();
                    try {
                        final PreparedStatement statement = connection.prepareStatement("""
                                                                                        SELECT `%source_inventory_table%`.`player_uuid`, `%source_inventory_table%`.`player_name`, `inventory`, `armor`, `enderchest`, `exp_lvl`, `exp`, `total_exp`
                                                                                        FROM `%source_inventory_table%`
                                                                                            INNER JOIN `%source_ender_chest_table%`
                                                                                                ON `%source_inventory_table%`.`player_uuid` = `%source_ender_chest_table%`.`player_uuid`
                                                                                            INNER JOIN `%source_xp_table%`
                                                                                                ON `%source_inventory_table%`.`player_uuid` = `%source_xp_table%`.`player_uuid`;
                                                                                        """.replaceAll(Pattern.quote("%source_inventory_table%"), this.sourceInventoryTable).replaceAll(Pattern.quote("%source_ender_chest_table%"), this.sourceEnderChestTable).replaceAll(Pattern.quote("%source_xp_table%"), this.sourceExperienceTable));
                        try {
                            final ResultSet resultSet = statement.executeQuery();
                            try {
                                int playersMigrated = 0;
                                while (resultSet.next()) {
                                    new MpdbData(new User(UUID.fromString(resultSet.getString("player_uuid")), resultSet.getString("player_name")), resultSet.getString("inventory"), resultSet.getString("armor"), resultSet.getString("enderchest"), resultSet.getInt("exp_lvl"), (float)resultSet.getInt("exp"), resultSet.getInt("total_exp"));
                                    final MpdbData mpdbData;
                                    final Object o;
                                    ((List<MpdbData>)o).add(mpdbData);
                                    if (++playersMigrated % 25 == 0) {
                                        this.plugin.log(Level.INFO, "Downloaded MySQLPlayerDataBridge data for " + playersMigrated + " players...", new Throwable[0]);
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
                    this.plugin.log(Level.INFO, "Completed download of " + dataToMigrate.size() + " entries from the MySQLPlayerDataBridge database!", new Throwable[0]);
                    this.plugin.log(Level.INFO, "Converting raw MySQLPlayerDataBridge data to HuskSync user data (this might take a while)...", new Throwable[0]);
                    final AtomicInteger playersConverted = new AtomicInteger();
                    dataToMigrate.forEach(data -> {
                        final DataSnapshot.Packed convertedData = data.toUserData(this.mpdbConverter, this.plugin);
                        this.plugin.getDatabase().ensureUser(data.user());
                        this.plugin.getDatabase().addSnapshot(data.user(), convertedData);
                        playersConverted.getAndIncrement();
                        if (playersConverted.get() % 50 == 0) {
                            this.plugin.log(Level.INFO, "Converted MySQLPlayerDataBridge data for " + String.valueOf(playersConverted) + " players...", new Throwable[0]);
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
                this.plugin.log(Level.SEVERE, "Error while migrating data: " + e.getMessage() + " - are your source database credentials correct?", new Throwable[0]);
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
                case -1027390677: {
                    if (lowerCase.equals("inventory_table")) {
                        n = 5;
                        break;
                    }
                    break;
                }
                case -1550139879: {
                    if (lowerCase.equals("ender_chest_table")) {
                        n = 6;
                        break;
                    }
                    break;
                }
                case 1359003833: {
                    if (lowerCase.equals("experience_table")) {
                        n = 7;
                        break;
                    }
                    break;
                }
            }
            Label_0401: {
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
                            break Label_0401;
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
                        this.sourceInventoryTable = args[1];
                        break;
                    }
                    case 6: {
                        this.sourceEnderChestTable = args[1];
                        break;
                    }
                    case 7: {
                        this.sourceExperienceTable = args[1];
                        break;
                    }
                    default: {
                        break Label_0401;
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
        return "mpdb";
    }
    
    @NotNull
    @Override
    public String getName() {
        return "MySQLPlayerDataBridge Migrator";
    }
    
    @NotNull
    @Override
    public String getHelpMenu() {
        return """
               === MySQLPlayerDataBridge Migration Wizard ==========
               NOTE: This migrator currently WORKS WITH MPDB version
               v4.9.2 and below!
               
               This will migrate inventories, ender chests and XP
               from the MySQLPlayerDataBridge plugin to HuskSync.
               
               To prevent excessive migration times, other non-vital
               data will not be transferred.
               
               [!] Existing data in the database will be wiped. [!]
               
               STEP 1] Please ensure no players are on any servers.
               
               STEP 2] HuskSync will need to connect to the database
               used to hold the source MySQLPlayerDataBridge data.
               Please check these database parameters are OK:
               - host: %source_host%
               - port: %source_port%
               - username: %source_username%
               - password: %source_password%
               - database: %source_database%
               - inventory_table: %source_inventory_table%
               - ender_chest_table: %source_ender_chest_table%
               - experience_table: %source_xp_table%
               If any of these are not correct, please correct them
               using the command:
               "husksync migrate mpdb set <parameter> <value>"
               (e.g.: "husksync migrate mpdb set host 1.2.3.4")
               
               STEP 3] HuskSync will migrate data into the database
               tables configures in the config.yml file of this
               server. Please make sure you're happy with this
               before proceeding.
               
               STEP 4] To start the migration, please run:
               "husksync migrate mpdb start"
               
               NOTE: This migrator currently WORKS WITH MPDB version
               v4.9.2 and below!
               """.replaceAll(Pattern.quote("%source_host%"), this.obfuscateDataString(this.sourceHost)).replaceAll(Pattern.quote("%source_port%"), Integer.toString(this.sourcePort)).replaceAll(Pattern.quote("%source_username%"), this.obfuscateDataString(this.sourceUsername)).replaceAll(Pattern.quote("%source_password%"), this.obfuscateDataString(this.sourcePassword)).replaceAll(Pattern.quote("%source_database%"), this.sourceDatabase).replaceAll(Pattern.quote("%source_inventory_table%"), this.sourceInventoryTable).replaceAll(Pattern.quote("%source_ender_chest_table%"), this.sourceEnderChestTable).replaceAll(Pattern.quote("%source_xp_table%"), this.sourceExperienceTable);
    }
    
    record MpdbData(@NotNull User user, @NotNull String serializedInventory, @NotNull String serializedArmor, @NotNull String serializedEnderChest, int expLevel, float expProgress, int totalExp) {
        @NotNull
        public DataSnapshot.Packed toUserData(@NotNull final MPDBConverter converter, @NotNull final HuskSync plugin) {
            final Inventory inventory = Bukkit.createInventory((InventoryHolder)null, InventoryType.PLAYER);
            inventory.setContents(converter.getItemStackFromSerializedData(this.serializedInventory));
            final ItemStack[] armor = converter.getItemStackFromSerializedData(this.serializedArmor).clone();
            for (int i = 36; i < 36 + armor.length; ++i) {
                inventory.setItem(i, armor[i - 36]);
            }
            final ItemStack[] enderChest = converter.getItemStackFromSerializedData(this.serializedEnderChest);
            return DataSnapshot.builder(plugin).inventory(BukkitData.Items.Inventory.from(inventory.getContents(), 0)).enderChest(BukkitData.Items.EnderChest.adapt(enderChest)).experience(BukkitData.Experience.from(this.totalExp, this.expLevel, this.expProgress)).gameMode(BukkitData.GameMode.from("SURVIVAL", false, false)).saveCause(DataSnapshot.SaveCause.MPDB_MIGRATION).buildAndPack();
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
        public String serializedArmor() {
            return this.serializedArmor;
        }
        
        @NotNull
        public String serializedEnderChest() {
            return this.serializedEnderChest;
        }
    }
}
