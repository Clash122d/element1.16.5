// 
// Decompiled by Procyon v0.6.0
// 

package org.black_ixx.playerpoints.manager;

import java.sql.SQLException;
import java.sql.Connection;
import java.util.Arrays;
import org.black_ixx.playerpoints.database.migrations._2_Add_Table_Username_Cache;
import org.black_ixx.playerpoints.database.migrations._1_Create_Tables;
import org.black_ixx.playerpoints.libs.rosegarden.database.DataMigration;
import java.util.function.Supplier;
import java.util.concurrent.atomic.AtomicReference;
import java.util.SortedSet;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.function.Function;
import org.bukkit.OfflinePlayer;
import java.util.ArrayList;
import org.black_ixx.playerpoints.models.SortedPlayer;
import java.util.List;
import java.sql.Statement;
import org.black_ixx.playerpoints.libs.rosegarden.database.SQLiteConnector;
import com.google.common.io.ByteArrayDataOutput;
import com.google.common.collect.Iterables;
import java.nio.charset.StandardCharsets;
import com.google.common.io.ByteStreams;
import java.util.concurrent.ConcurrentLinkedDeque;
import java.sql.ResultSet;
import java.sql.PreparedStatement;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.ExecutionException;
import org.bukkit.entity.Player;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.event.EventPriority;
import org.bukkit.event.EventHandler;
import org.bukkit.event.player.AsyncPlayerPreLoginEvent;
import java.util.Iterator;
import java.util.HashMap;
import com.google.common.cache.CacheLoader;
import org.black_ixx.playerpoints.config.SettingKey;
import java.util.concurrent.TimeUnit;
import com.google.common.cache.CacheBuilder;
import org.bukkit.plugin.Plugin;
import org.bukkit.Bukkit;
import java.util.concurrent.ConcurrentHashMap;
import org.black_ixx.playerpoints.libs.rosegarden.RosePlugin;
import org.black_ixx.playerpoints.models.PendingTransaction;
import java.util.Deque;
import java.util.Map;
import java.util.UUID;
import com.google.common.cache.LoadingCache;
import org.bukkit.event.Listener;
import org.black_ixx.playerpoints.libs.rosegarden.manager.AbstractDataManager;

public class DataManager extends AbstractDataManager implements Listener
{
    private LoadingCache<UUID, Integer> pointsCache;
    private final Map<UUID, Deque<PendingTransaction>> pendingTransactions;
    private final Map<UUID, String> pendingUsernameUpdates;
    
    public DataManager(final RosePlugin rosePlugin) {
        super(rosePlugin);
        this.pendingTransactions = new ConcurrentHashMap<UUID, Deque<PendingTransaction>>();
        this.pendingUsernameUpdates = new ConcurrentHashMap<UUID, String>();
        Bukkit.getPluginManager().registerEvents((Listener)this, (Plugin)rosePlugin);
        rosePlugin.getScheduler().runTaskTimerAsync(this::update, 10L, 10L);
    }
    
    @Override
    public void reload() {
        super.reload();
        this.pointsCache = (LoadingCache<UUID, Integer>)CacheBuilder.newBuilder().concurrencyLevel(2).expireAfterAccess(5L, TimeUnit.MINUTES).refreshAfterWrite((long)org.black_ixx.playerpoints.config.SettingKey.CACHE_DURATION.get(), TimeUnit.SECONDS).build((CacheLoader)new CacheLoader<UUID, Integer>() {
            public Integer load(final UUID uuid) throws Exception {
                return DataManager.this.getPoints(uuid);
            }
        });
    }
    
    @Override
    public void disable() {
        this.update();
        this.pointsCache.invalidateAll();
        this.pendingTransactions.clear();
        this.pendingUsernameUpdates.clear();
        super.disable();
    }
    
    private void update() {
        final Map<UUID, Integer> transactions = new HashMap<UUID, Integer>();
        final Map<UUID, Deque<PendingTransaction>> processingPendingTransactions;
        synchronized (this.pendingTransactions) {
            processingPendingTransactions = new HashMap<UUID, Deque<PendingTransaction>>(this.pendingTransactions);
            this.pendingTransactions.clear();
        }
        for (final Map.Entry<UUID, Deque<PendingTransaction>> entry : processingPendingTransactions.entrySet()) {
            final UUID uuid = entry.getKey();
            final int points = this.getEffectivePoints(uuid, entry.getValue());
            this.pointsCache.put((Object)uuid, (Object)points);
            transactions.put(uuid, points);
        }
        if (!transactions.isEmpty()) {
            this.updatePoints(transactions);
        }
        if (!this.pendingUsernameUpdates.isEmpty()) {
            this.updateCachedUsernames(this.pendingUsernameUpdates);
            this.pendingUsernameUpdates.clear();
        }
    }
    
    @EventHandler(priority = EventPriority.MONITOR)
    public void onPlayerPreLogin(final AsyncPlayerPreLoginEvent event) {
        if (event.getLoginResult() == AsyncPlayerPreLoginEvent.Result.ALLOWED) {
            this.pointsCache.put((Object)event.getUniqueId(), (Object)this.getPoints(event.getUniqueId()));
        }
    }
    
    @EventHandler(priority = EventPriority.MONITOR)
    public void onPlayerJoin(final PlayerJoinEvent event) {
        final Player player = event.getPlayer();
        this.pendingUsernameUpdates.put(player.getUniqueId(), player.getName());
    }
    
    public int getEffectivePoints(final UUID playerId) {
        return this.getEffectivePoints(playerId, this.pendingTransactions.get(playerId));
    }
    
    private int getEffectivePoints(final UUID playerId, final Deque<PendingTransaction> transactions) {
        int points;
        try {
            points = (int)this.pointsCache.get((Object)playerId);
        }
        catch (final ExecutionException e) {
            e.printStackTrace();
            points = 0;
        }
        if (transactions != null) {
            for (final PendingTransaction transaction : transactions) {
                switch (transaction.getType()) {
                    case SET: {
                        points = transaction.getAmount();
                        continue;
                    }
                    case OFFSET: {
                        points += transaction.getAmount();
                        continue;
                    }
                }
            }
        }
        return points;
    }
    
    public void refreshPoints(final UUID uuid) {
        this.pointsCache.invalidate((Object)uuid);
    }
    
    private int getPoints(final UUID playerId) {
        final AtomicInteger value = new AtomicInteger();
        final AtomicBoolean generate = new AtomicBoolean(false);
        this.databaseConnector.connect(connection -> {
            final String query = "SELECT points FROM " + this.getPointsTableName() + " WHERE " + this.getUuidColumnName() + " = ?";
            try (final PreparedStatement statement = connection.prepareStatement(query)) {
                statement.setString(1, playerId.toString());
                final ResultSet result = statement.executeQuery();
                if (result.next()) {
                    value.set(result.getInt(1));
                }
                else {
                    generate.set(true);
                }
            }
            return;
        });
        if (generate.get()) {
            final int startingBalance = org.black_ixx.playerpoints.config.SettingKey.STARTING_BALANCE.get();
            this.setPoints(playerId, startingBalance);
            value.set(startingBalance);
        }
        return value.get();
    }
    
    private Deque<PendingTransaction> getPendingTransactions(final UUID playerId) {
        return this.pendingTransactions.computeIfAbsent(playerId, x -> new ConcurrentLinkedDeque());
    }
    
    public boolean setPoints(final UUID playerId, final int amount) {
        if (amount < 0) {
            return false;
        }
        this.getPendingTransactions(playerId).add(new PendingTransaction(PendingTransaction.TransactionType.SET, amount));
        return true;
    }
    
    public boolean offsetPoints(final UUID playerId, final int amount) {
        final int points = this.getEffectivePoints(playerId);
        if (points + amount < 0) {
            return false;
        }
        this.getPendingTransactions(playerId).add(new PendingTransaction(PendingTransaction.TransactionType.OFFSET, amount));
        return true;
    }
    
    private void updatePoints(final Map<UUID, Integer> transactions) {
        this.databaseConnector.connect(connection -> {
            final String query = "REPLACE INTO " + this.getPointsTableName() + " (" + this.getUuidColumnName() + ", points) VALUES (?, ?)";
            try (final PreparedStatement statement = connection.prepareStatement(query)) {
                transactions.entrySet().iterator();
                final Iterator iterator;
                while (iterator.hasNext()) {
                    final Map.Entry<UUID, Integer> entry = iterator.next();
                    statement.setString(1, entry.getKey().toString());
                    statement.setInt(2, Math.max(0, entry.getValue()));
                    statement.addBatch();
                    this.pointsCache.put((Object)entry.getKey(), (Object)entry.getValue());
                    if (org.black_ixx.playerpoints.config.SettingKey.BUNGEECORD_SEND_UPDATES.get() && this.rosePlugin.isEnabled()) {
                        final ByteArrayDataOutput output = ByteStreams.newDataOutput();
                        output.writeUTF("Forward");
                        output.writeUTF("ONLINE");
                        output.writeUTF("playerpoints:refresh");
                        final byte[] bytes = entry.getKey().toString().getBytes(StandardCharsets.UTF_8);
                        output.writeShort(bytes.length);
                        output.write(bytes);
                        final Player attachedPlayer = (Player)Iterables.getFirst((Iterable)Bukkit.getOnlinePlayers(), (Object)null);
                        if (attachedPlayer != null) {
                            attachedPlayer.sendPluginMessage((Plugin)this.rosePlugin, "BungeeCord", output.toByteArray());
                        }
                        else {
                            continue;
                        }
                    }
                }
                statement.executeBatch();
            }
        });
    }
    
    public boolean offsetAllPoints(final int amount) {
        if (amount == 0) {
            return true;
        }
        this.databaseConnector.connect(connection -> {
            final String function = (this.databaseConnector instanceof SQLiteConnector) ? "MAX" : "GREATEST";
            final String query = "UPDATE " + this.getPointsTableName() + " SET points = " + function + "(0, points + ?)";
            try (final PreparedStatement statement = connection.prepareStatement(query)) {
                statement.setInt(1, amount);
                statement.executeUpdate();
            }
            return;
        });
        for (final Player player : Bukkit.getOnlinePlayers()) {
            this.offsetPoints(player.getUniqueId(), amount);
        }
        return true;
    }
    
    public boolean doesDataExist() {
        final AtomicInteger count = new AtomicInteger();
        this.databaseConnector.connect(connection -> {
            try (final Statement statement = connection.createStatement()) {
                final ResultSet result = statement.executeQuery("SELECT COUNT(*) FROM " + this.getPointsTableName());
                result.next();
                count.set(result.getInt(1));
            }
            return;
        });
        return count.get() > 0;
    }
    
    public List<SortedPlayer> getTopSortedPoints(final Integer limit) {
        final List<SortedPlayer> players = new ArrayList<SortedPlayer>();
        this.databaseConnector.connect(connection -> {
            new StringBuilder().append("SELECT t.").append(this.getUuidColumnName()).append(", username, points FROM ").append(this.getPointsTableName()).append(" t LEFT JOIN ").append(this.getTablePrefix()).append("username_cache c ON t.uuid = c.uuid ORDER BY points DESC");
            String string;
            if (limit != null) {
                string = " LIMIT " + limit;
            }
            else {
                string = "";
            }
            final StringBuilder sb;
            final String query = sb.append(string).toString();
            try (final Statement statement = connection.createStatement()) {
                final ResultSet result = statement.executeQuery(query);
                while (result.next()) {
                    final UUID uuid = UUID.fromString(result.getString(1));
                    final String username = result.getString(2);
                    Integer pointsValue = (Integer)this.pointsCache.getIfPresent((Object)uuid);
                    if (pointsValue == null) {
                        pointsValue = result.getInt(3);
                    }
                    if (username != null) {
                        players.add(new SortedPlayer(uuid, username, pointsValue));
                    }
                    else {
                        players.add(new SortedPlayer(uuid, pointsValue));
                    }
                }
            }
            return;
        });
        return players;
    }
    
    public Map<UUID, Long> getOnlineTopSortedPointPositions() {
        final Map<UUID, Long> players = new HashMap<UUID, Long>();
        if (Bukkit.getOnlinePlayers().isEmpty()) {
            return players;
        }
        final String uuidList = Bukkit.getOnlinePlayers().stream().map((Function<? super Object, ?>)OfflinePlayer::getUniqueId).map(x -> "'" + x + "'").collect((Collector<? super Object, ?, String>)Collectors.joining(", "));
        this.databaseConnector.connect(connection -> {
            final String tableName = this.getPointsTableName();
            final String query = "SELECT t." + this.getUuidColumnName() + ", (SELECT COUNT(*) FROM " + tableName + " x WHERE x.points >= t.points) AS position FROM " + tableName + " t WHERE t.uuid IN (" + uuidList + ")";
            try (final Statement statement = connection.createStatement()) {
                final ResultSet result = statement.executeQuery(query);
                while (result.next()) {
                    final UUID uuid = UUID.fromString(result.getString(1));
                    players.put(uuid, result.getLong(2));
                }
            }
            return;
        });
        return players;
    }
    
    public void importData(final SortedSet<SortedPlayer> data, final Map<UUID, String> cachedUsernames) {
        this.pointsCache.invalidateAll();
        this.pendingTransactions.clear();
        this.databaseConnector.connect(connection -> {
            final String purgeQuery = "DELETE FROM " + this.getPointsTableName();
            try (final Statement statement = connection.createStatement()) {
                statement.executeUpdate(purgeQuery);
            }
            final String batchInsert = "INSERT INTO " + this.getPointsTableName() + " (" + this.getUuidColumnName() + ", points) VALUES (?, ?)";
            try (final PreparedStatement statement2 = connection.prepareStatement(batchInsert)) {
                data.iterator();
                final Iterator iterator;
                while (iterator.hasNext()) {
                    final SortedPlayer playerData = iterator.next();
                    statement2.setString(1, playerData.getUniqueId().toString());
                    statement2.setInt(2, playerData.getPoints());
                    statement2.addBatch();
                }
                statement2.executeBatch();
            }
            if (!cachedUsernames.isEmpty()) {
                this.updateCachedUsernames(cachedUsernames);
            }
        });
    }
    
    public boolean importLegacyTable(final String tableName) {
        this.pointsCache.invalidateAll();
        this.pendingTransactions.clear();
        final AtomicBoolean value = new AtomicBoolean();
        this.databaseConnector.connect(connection -> {
            try {
                final String selectQuery = "SELECT playername, points FROM " + tableName;
                final HashMap<UUID, Integer> points = new HashMap<UUID, Integer>();
                try (final Statement statement = connection.createStatement()) {
                    final ResultSet result = statement.executeQuery(selectQuery);
                    while (result.next()) {
                        final UUID uuid = UUID.fromString(result.getString(1));
                        final int pointValue = result.getInt(2);
                        points.put(uuid, pointValue);
                    }
                }
                final boolean isSqlite = this.databaseConnector instanceof SQLiteConnector;
                String insertQuery;
                if (isSqlite) {
                    insertQuery = "REPLACE INTO " + this.getPointsTableName() + " (" + this.getUuidColumnName() + ", points) VALUES (?, ?)";
                }
                else {
                    insertQuery = "INSERT INTO " + this.getPointsTableName() + " (" + this.getUuidColumnName() + ", points) VALUES (?, ?) ON DUPLICATE KEY UPDATE points = ?";
                }
                try (final PreparedStatement statement2 = connection.prepareStatement(insertQuery)) {
                    points.entrySet().iterator();
                    final Iterator iterator;
                    while (iterator.hasNext()) {
                        final Map.Entry<UUID, Integer> entry = iterator.next();
                        statement2.setString(1, entry.getKey().toString());
                        statement2.setInt(2, entry.getValue());
                        if (!isSqlite) {
                            statement2.setInt(3, entry.getValue());
                        }
                        statement2.addBatch();
                    }
                    statement2.executeBatch();
                }
                value.set(true);
            }
            catch (final Exception e) {
                value.set(false);
                e.printStackTrace();
            }
            return;
        });
        return value.get();
    }
    
    public void updateCachedUsernames(final Map<UUID, String> cachedUsernames) {
        this.databaseConnector.connect(connection -> {
            final boolean isSqlite = this.databaseConnector instanceof SQLiteConnector;
            String query;
            if (isSqlite) {
                query = "REPLACE INTO " + this.getTablePrefix() + "username_cache (uuid, username) VALUES (?, ?)";
            }
            else {
                query = "INSERT INTO " + this.getTablePrefix() + "username_cache (uuid, username) VALUES (?, ?) ON DUPLICATE KEY UPDATE username = ?";
            }
            try (final PreparedStatement statement = connection.prepareStatement(query)) {
                cachedUsernames.entrySet().iterator();
                final Iterator iterator;
                while (iterator.hasNext()) {
                    final Map.Entry<UUID, String> entry = iterator.next();
                    statement.setString(1, entry.getKey().toString());
                    statement.setString(2, entry.getValue());
                    if (!isSqlite) {
                        statement.setString(3, entry.getValue());
                    }
                    statement.addBatch();
                }
                statement.executeBatch();
            }
        });
    }
    
    public String lookupCachedUsername(final UUID uuid) {
        final AtomicReference<String> value = new AtomicReference<String>();
        this.databaseConnector.connect(connection -> {
            final String query = "SELECT username FROM " + this.getTablePrefix() + "username_cache WHERE uuid = ?";
            try (final PreparedStatement statement = connection.prepareStatement(query)) {
                statement.setString(1, uuid.toString());
                final ResultSet result = statement.executeQuery();
                if (result.next()) {
                    value.set(result.getString(1));
                }
            }
            return;
        });
        final String name = value.get();
        if (name == null) {
            return "Unknown";
        }
        return name;
    }
    
    public UUID lookupCachedUUID(final String username) {
        final AtomicReference<UUID> value = new AtomicReference<UUID>();
        this.databaseConnector.connect(connection -> {
            final String query = "SELECT uuid FROM " + this.getTablePrefix() + "username_cache WHERE LOWER(username) = LOWER(?)";
            try (final PreparedStatement statement = connection.prepareStatement(query)) {
                statement.setString(1, username);
                final ResultSet result = statement.executeQuery();
                if (result.next()) {
                    value.set(UUID.fromString(result.getString(1)));
                }
            }
            return;
        });
        return value.get();
    }
    
    private String getPointsTableName() {
        if (org.black_ixx.playerpoints.config.SettingKey.LEGACY_DATABASE_MODE.get()) {
            return org.black_ixx.playerpoints.config.SettingKey.LEGACY_DATABASE_NAME.get();
        }
        return super.getTablePrefix() + "points";
    }
    
    private String getUuidColumnName() {
        if (org.black_ixx.playerpoints.config.SettingKey.LEGACY_DATABASE_MODE.get()) {
            return "playername";
        }
        return "uuid";
    }
    
    @Override
    public List<Supplier<? extends DataMigration>> getDataMigrations() {
        return (List<Supplier<? extends DataMigration>>)Arrays.asList(_1_Create_Tables::new, _2_Add_Table_Username_Cache::new);
    }
}
