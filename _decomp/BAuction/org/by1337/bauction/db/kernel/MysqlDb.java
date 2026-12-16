// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.bauction.db.kernel;

import org.by1337.bauction.network.PacketType;
import org.bukkit.OfflinePlayer;
import org.by1337.bauction.db.action.ActionGiveMoney;
import java.util.Iterator;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
import org.by1337.bauction.network.impl.PacketRemoveSellItem;
import org.by1337.bauction.network.impl.PacketAddUnsoldItem;
import org.by1337.bauction.network.impl.PacketRemoveUnsoldItem;
import org.by1337.bauction.db.event.BuyItemCountEvent;
import org.by1337.bauction.db.event.BuyItemEvent;
import org.by1337.bauction.network.impl.PacketUpdateUser;
import org.by1337.bauction.api.util.UniqueName;
import org.by1337.bauction.network.Packet;
import org.by1337.bauction.network.impl.PacketAddSellItem;
import org.by1337.bauction.db.action.Action;
import org.by1337.bauction.db.action.ActionType;
import org.jetbrains.annotations.NotNull;
import org.bukkit.Bukkit;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import org.by1337.bauction.Main;
import org.bukkit.scheduler.BukkitRunnable;
import java.sql.DriverManager;
import org.by1337.bauction.util.config.DbCfg;
import org.by1337.bauction.util.auction.Sorting;
import org.by1337.bauction.util.auction.Category;
import org.by1337.blib.util.NameKey;
import java.util.Map;
import org.by1337.bauction.util.player.MoneyGiver;
import org.jetbrains.annotations.Nullable;
import org.bukkit.scheduler.BukkitTask;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.UUID;
import org.by1337.bauction.network.PacketConnection;
import java.sql.Connection;
import org.by1337.bauction.network.PacketListener;

public class MysqlDb extends FileDataBase implements PacketListener
{
    private final Connection connection;
    private final PacketConnection packetConnection;
    private final UUID server;
    private final ConcurrentLinkedQueue<String> sqlQueue;
    private final BukkitTask sqlExecuteTask;
    @Nullable
    private final BukkitTask logClearTask;
    private final BukkitTask updateTask;
    private final boolean isHead;
    private long lastLogCheck;
    private final MoneyGiver moneyGiver;
    
    public MysqlDb(final Map<NameKey, Category> categoryMap, final Map<NameKey, Sorting> sortingMap, final DbCfg dbCfg) throws SQLException {
        super(categoryMap, sortingMap);
        this.server = UUID.randomUUID();
        this.sqlQueue = new ConcurrentLinkedQueue<String>();
        this.isHead = dbCfg.isHead();
        this.packetConnection = new PacketConnection(this, dbCfg.redisConfig());
        this.moneyGiver = new MoneyGiver(this);
        this.connection = DriverManager.getConnection("jdbc:mysql://" + dbCfg.getHost() + ":" + dbCfg.getPort() + "/" + dbCfg.getDbName() + "?useUnicode=true&characterEncoding=utf8&autoReconnect=true", dbCfg.getUser(), dbCfg.getPassword());
        final String[] array;
        final String[] createTableStatements = array = new String[] { "CREATE TABLE IF NOT EXISTS give_money (server VARBINARY(36) NOT NULL, uuid VARCHAR(36) NOT NULL, count DOUBLE NOT NULL)\n", """
                                                                                                                                                                                                   CREATE TABLE IF NOT EXISTS unsold_items (
                                                                                                                                                                                                     uuid VARBINARY(36) NOT NULL PRIMARY KEY,
                                                                                                                                                                                                     seller_uuid VARCHAR(36) NOT NULL,
                                                                                                                                                                                                     item TEXT NOT NULL,
                                                                                                                                                                                                     delete_via BIGINT NOT NULL,
                                                                                                                                                                                                     expired BIGINT NOT NULL,
                                                                                                                                                                                                     compressed BOOLEAN NOT NULL
                                                                                                                                                                                                   )
                                                                                                                                                                                                   """, """
                                                                                                                                                                                                        CREATE TABLE IF NOT EXISTS sell_items (
                                                                                                                                                                                                          uuid VARBINARY(36) NOT NULL PRIMARY KEY,
                                                                                                                                                                                                          seller_uuid VARCHAR(36) NOT NULL,
                                                                                                                                                                                                          item TEXT NOT NULL,
                                                                                                                                                                                                          seller_name VARCHAR(50) NOT NULL,
                                                                                                                                                                                                          price DOUBLE NOT NULL,
                                                                                                                                                                                                          sale_by_the_piece BOOLEAN NOT NULL,
                                                                                                                                                                                                          tags TEXT NOT NULL,
                                                                                                                                                                                                          time_listed_for_sale BIGINT NOT NULL,
                                                                                                                                                                                                          removal_date BIGINT NOT NULL,
                                                                                                                                                                                                          material VARCHAR(50) NOT NULL,
                                                                                                                                                                                                          amount TINYINT NOT NULL,
                                                                                                                                                                                                          price_for_one DOUBLE NOT NULL,
                                                                                                                                                                                                          sell_for TEXT NOT NULL,
                                                                                                                                                                                                          server VARBINARY(36) NOT NULL,
                                                                                                                                                                                                          compressed BOOLEAN NOT NULL
                                                                                                                                                                                                        )
                                                                                                                                                                                                        """, """
                                                                                                                                                                                                             CREATE TABLE IF NOT EXISTS users (
                                                                                                                                                                                                               uuid VARBINARY(36) NOT NULL PRIMARY KEY,
                                                                                                                                                                                                               name VARCHAR(50) NOT NULL,
                                                                                                                                                                                                               deal_count INT NOT NULL,
                                                                                                                                                                                                               deal_sum DOUBLE NOT NULL
                                                                                                                                                                                                             )
                                                                                                                                                                                                             """, """
                                                                                                                                                                                                                  CREATE TABLE IF NOT EXISTS logs (
                                                                                                                                                                                                                    time BIGINT NOT NULL,
                                                                                                                                                                                                                    type VARCHAR(20) NOT NULL,
                                                                                                                                                                                                                    owner VARCHAR(36) NOT NULL,
                                                                                                                                                                                                                    server VARCHAR(36) NOT NULL,
                                                                                                                                                                                                                    uuid VARCHAR(36),
                                                                                                                                                                                                                    INDEX idx_time (time)
                                                                                                                                                                                                                  )
                                                                                                                                                                                                                  """ };
        for (final String sql : array) {
            try (final PreparedStatement stat = this.connection.prepareStatement(sql.replace("\n", ""))) {
                stat.execute();
            }
        }
        this.sqlExecuteTask = new BukkitRunnable() {
            public void run() {
                String sql = null;
                for (int i = 0; i < 200; ++i) {
                    sql = MysqlDb.this.sqlQueue.poll();
                    if (sql == null) {
                        break;
                    }
                    try (final PreparedStatement stat = MysqlDb.this.connection.prepareStatement(sql)) {
                        stat.execute();
                    }
                    catch (final SQLException e) {
                        Main.getMessage().error(sql, (Throwable)e);
                    }
                }
                if (sql != null) {
                    Main.getMessage().warning("the number of sql requests is more than 200!");
                }
            }
        }.runTaskTimerAsynchronously(Main.getInstance(), 10L, 1L);
        if (this.isHead) {
            this.logClearTask = Bukkit.getScheduler().runTaskTimerAsynchronously(Main.getInstance(), () -> this.sqlQueue.offer("DELETE FROM logs WHERE time < " + (System.currentTimeMillis() - 1800000L)), 500L, 1800000L);
        }
        else {
            this.logClearTask = null;
        }
        this.updateTask = Bukkit.getScheduler().runTaskTimerAsynchronously(Main.getInstance(), () -> this.update(), 40L, 40L);
    }
    
    @Override
    protected void unsoldItemRemover() {
        if (this.removeExpiredItems) {
            this.unsoldItemRemChecker = (() -> {
                final long time = System.currentTimeMillis();
                try {
                    long sleep = 250L;
                    int removed = 0;
                    while (this.getUnsoldItemsSize() > 0) {
                        final UnsoldItem unsoldItem = this.getFirstUnsoldItem();
                        if (unsoldItem.getDeleteVia() < time) {
                            if (this.isHead) {
                                this.removeUnsoldItem(unsoldItem.getUniqueName());
                            }
                            else {
                                super.removeUnsoldItem(unsoldItem.getUniqueName());
                            }
                            if (++removed >= 30) {
                                break;
                            }
                            else {
                                continue;
                            }
                        }
                        else {
                            sleep = Math.min(unsoldItem.getDeleteVia() - time + 50L, 5000L);
                            break;
                        }
                    }
                    if (!this.unsoldItemRemCheckerTask.isCancelled()) {
                        this.unsoldItemRemCheckerTask = Bukkit.getScheduler().runTaskLaterAsynchronously(Main.getInstance(), this.unsoldItemRemChecker, sleep / 50L);
                    }
                }
                catch (final Exception e) {
                    Main.getMessage().error((Throwable)e);
                }
                return;
            });
            this.unsoldItemRemCheckerTask = Bukkit.getScheduler().runTaskLaterAsynchronously(Main.getInstance(), this.unsoldItemRemChecker, 0L);
        }
    }
    
    @Override
    protected void expiredItem(final SellItem item) {
        if (this.isHead) {
            super.expiredItem(item);
        }
        else {
            super.removeSellItem(item.getUniqueName());
        }
    }
    
    @Override
    public void addSellItem(@NotNull final SellItem sellItem) {
        super.addSellItem(sellItem);
        this.execute(sellItem.toSql("sell_items"));
        this.log(new Action(ActionType.ADD_SELL_ITEM, sellItem.getSellerUuid(), sellItem.getUniqueName(), this.server));
        this.packetConnection.saveSend(new PacketAddSellItem(sellItem));
    }
    
    @Override
    protected void replaceUser(final User user) {
        super.replaceUser(user);
        this.execute(user.toSqlUpdate("users"));
        this.log(new Action(ActionType.UPDATE_USER, user.getUuid(), null, this.server));
        this.packetConnection.saveSend(new PacketUpdateUser(user));
    }
    
    @Override
    protected User addUser(final User user) {
        super.addUser(user);
        this.execute(user.toSql("users"));
        this.log(new Action(ActionType.UPDATE_USER, user.getUuid(), null, this.server));
        this.packetConnection.saveSend(new PacketUpdateUser(user));
        return user;
    }
    
    private void updateUsers(final UUID user, final UUID user1) {
        final User buyer = this.getUser(user);
        final User owner = this.getUser(user1);
        if (buyer != null) {
            this.execute(buyer.toSqlUpdate("users"));
            this.log(new Action(ActionType.UPDATE_USER, buyer.getUuid(), null, this.server));
            this.packetConnection.saveSend(new PacketUpdateUser(buyer));
        }
        if (owner != null) {
            this.execute(owner.toSqlUpdate("users"));
            this.log(new Action(ActionType.UPDATE_USER, owner.getUuid(), null, this.server));
            this.packetConnection.saveSend(new PacketUpdateUser(owner));
        }
    }
    
    @Override
    public void validateAndRemoveItem(final BuyItemEvent event) {
        super.validateAndRemoveItem(event);
        if (event.isValid()) {
            this.updateUsers(event.getUser().getUuid(), event.getSellItem().getSellerUuid());
        }
    }
    
    @Override
    public void validateAndRemoveItem(final BuyItemCountEvent event) {
        super.validateAndRemoveItem(event);
        if (event.isValid()) {
            this.updateUsers(event.getUser().getUuid(), event.getSellItem().getSellerUuid());
        }
    }
    
    @Override
    public UnsoldItem removeUnsoldItem(final UniqueName name) {
        final UnsoldItem unsoldItem = super.removeUnsoldItem(name);
        this.execute("DELETE FROM unsold_items WHERE uuid = '%s';", name.getKey());
        this.log(new Action(ActionType.REMOVE_UNSOLD_ITEM, unsoldItem.getSellerUuid(), name, this.server));
        this.packetConnection.saveSend(new PacketRemoveUnsoldItem(name));
        return unsoldItem;
    }
    
    @Override
    public void addUnsoldItem(final UnsoldItem unsoldItem) {
        super.addUnsoldItem(unsoldItem);
        this.execute(unsoldItem.toSql("unsold_items"));
        this.log(new Action(ActionType.ADD_UNSOLD_ITEM, unsoldItem.getSellerUuid(), unsoldItem.uniqueName, this.server));
        this.packetConnection.saveSend(new PacketAddUnsoldItem(unsoldItem));
    }
    
    @Override
    public SellItem removeSellItem(final UniqueName name) {
        final SellItem item = super.removeSellItem(name);
        this.execute("DELETE FROM sell_items WHERE uuid = '%s';", name.getKey());
        this.log(new Action(ActionType.REMOVE_SELL_ITEM, item.getSellerUuid(), item.getUniqueName(), this.server));
        this.packetConnection.saveSend(new PacketRemoveSellItem(name));
        return item;
    }
    
    protected void execute(final String sql) {
        this.sqlQueue.offer(sql);
    }
    
    protected void execute(final String sql, final Object... objects) {
        this.execute(String.format(sql, objects));
    }
    
    public void addSqlToQueue(final String sql) {
        this.execute(sql);
    }
    
    public void addSqlToQueue(final String sql, final Object... objects) {
        this.execute(sql, objects);
    }
    
    protected void log(final Action action) {
        this.sqlQueue.offer(action.toSql("logs"));
    }
    
    @Override
    public void load() {
        this.writeLock(() -> {
            final List<SellItem> items = this.parseSellItems();
            final List<User> users = this.parseUsers();
            final List<UnsoldItem> unsoldItems = this.parseUnsoldItems();
            this.lastLogCheck = System.currentTimeMillis();
            if (!items.isEmpty() || !users.isEmpty() || !unsoldItems.isEmpty()) {
                this.load(items, users, unsoldItems);
            }
        });
    }
    
    private List<SellItem> parseSellItems() {
        final List<SellItem> sellItems = new ArrayList<SellItem>();
        final String query = "SELECT * FROM sell_items";
        try (final PreparedStatement preparedStatement = this.connection.prepareStatement(query);
             final ResultSet resultSet = preparedStatement.executeQuery()) {
            while (resultSet.next()) {
                sellItems.add(SellItem.fromResultSet(resultSet));
            }
        }
        catch (final SQLException e) {
            Main.getMessage().error((Throwable)e);
        }
        return sellItems;
    }
    
    private List<User> parseUsers() {
        final List<User> userList = new ArrayList<User>();
        final String query = "SELECT * FROM users";
        try (final PreparedStatement preparedStatement = this.connection.prepareStatement(query);
             final ResultSet resultSet = preparedStatement.executeQuery()) {
            while (resultSet.next()) {
                userList.add(User.fromResultSet(resultSet));
            }
        }
        catch (final SQLException e) {
            Main.getMessage().error((Throwable)e);
        }
        return userList;
    }
    
    private List<UnsoldItem> parseUnsoldItems() {
        final List<UnsoldItem> userList = new ArrayList<UnsoldItem>();
        final String query = "SELECT * FROM unsold_items";
        try (final PreparedStatement preparedStatement = this.connection.prepareStatement(query);
             final ResultSet resultSet = preparedStatement.executeQuery()) {
            while (resultSet.next()) {
                userList.add(UnsoldItem.fromResultSet(resultSet));
            }
        }
        catch (final SQLException e) {
            Main.getMessage().error((Throwable)e);
        }
        return userList;
    }
    
    private List<Action> parseLogs() {
        final List<Action> actions = new ArrayList<Action>();
        final String query = String.format("SELECT type, owner, uuid FROM `logs` WHERE time > %s AND server != '%s'", this.lastLogCheck, this.server);
        try (final PreparedStatement preparedStatement = this.connection.prepareStatement(query);
             final ResultSet resultSet = preparedStatement.executeQuery()) {
            while (resultSet.next()) {
                actions.add(Action.fromResultSet(resultSet));
            }
        }
        catch (final SQLException e) {
            Main.getMessage().error((Throwable)e);
        }
        this.lastLogCheck = System.currentTimeMillis();
        return actions;
    }
    
    private void applyLogs(final List<Action> actions) {
        for (final Action action : actions) {
            try {
                switch (action.getType()) {
                    case ADD_SELL_ITEM: {
                        if (this.hasSellItem(action.getItem())) {
                            continue;
                        }
                        try (final PreparedStatement preparedStatement = this.connection.prepareStatement(String.format("SELECT * FROM sell_items WHERE uuid = '%s'", action.getItem().getKey()))) {
                            final ResultSet resultSet = preparedStatement.executeQuery();
                            try {
                                if (!resultSet.next()) {
                                    if (resultSet != null) {
                                        resultSet.close();
                                    }
                                    if (preparedStatement != null) {
                                        preparedStatement.close();
                                        continue;
                                    }
                                    continue;
                                }
                                else {
                                    final SellItem sellItem = SellItem.fromResultSet(resultSet);
                                    this.writeLock(() -> this.addSellItem0(sellItem));
                                    if (resultSet != null) {
                                        resultSet.close();
                                    }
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
                            if (preparedStatement == null) {
                                continue;
                            }
                        }
                        continue;
                    }
                    case UPDATE_USER: {
                        try (final PreparedStatement preparedStatement = this.connection.prepareStatement(String.format("SELECT * FROM users WHERE uuid = '%s'", action.getOwner()))) {
                            final ResultSet resultSet = preparedStatement.executeQuery();
                            try {
                                if (!resultSet.next()) {
                                    if (resultSet != null) {
                                        resultSet.close();
                                    }
                                    if (preparedStatement != null) {
                                        preparedStatement.close();
                                        continue;
                                    }
                                    continue;
                                }
                                else {
                                    final User user = User.fromResultSet(resultSet);
                                    if (this.hasUser(user.uuid)) {
                                        this.writeLock(() -> super.replaceUser(user));
                                    }
                                    else {
                                        this.writeLock(() -> super.addUser(user));
                                    }
                                    this.boostCheck(user.uuid);
                                    if (resultSet != null) {
                                        resultSet.close();
                                    }
                                }
                            }
                            catch (final Throwable t3) {
                                if (resultSet != null) {
                                    try {
                                        resultSet.close();
                                    }
                                    catch (final Throwable exception3) {
                                        t3.addSuppressed(exception3);
                                    }
                                }
                                throw t3;
                            }
                            if (preparedStatement == null) {
                                continue;
                            }
                        }
                        continue;
                    }
                    case ADD_UNSOLD_ITEM: {
                        if (this.hasUnsoldItem(action.getItem())) {
                            continue;
                        }
                        try (final PreparedStatement preparedStatement = this.connection.prepareStatement(String.format("SELECT * FROM unsold_items WHERE uuid = '%s'", action.getItem().getKey()))) {
                            final ResultSet resultSet = preparedStatement.executeQuery();
                            try {
                                if (!resultSet.next()) {
                                    if (resultSet != null) {
                                        resultSet.close();
                                    }
                                    if (preparedStatement != null) {
                                        preparedStatement.close();
                                        continue;
                                    }
                                    continue;
                                }
                                else {
                                    final UnsoldItem unsoldItem = UnsoldItem.fromResultSet(resultSet);
                                    this.writeLock(() -> this.addUnsoldItem0(unsoldItem));
                                    if (resultSet != null) {
                                        resultSet.close();
                                    }
                                }
                            }
                            catch (final Throwable t5) {
                                if (resultSet != null) {
                                    try {
                                        resultSet.close();
                                    }
                                    catch (final Throwable exception5) {
                                        t5.addSuppressed(exception5);
                                    }
                                }
                                throw t5;
                            }
                            if (preparedStatement == null) {
                                continue;
                            }
                        }
                        continue;
                    }
                    case REMOVE_SELL_ITEM: {
                        if (!this.hasSellItem(action.getItem())) {
                            continue;
                        }
                        super.removeSellItem(action.getItem());
                        continue;
                    }
                    case REMOVE_UNSOLD_ITEM: {
                        if (!this.hasUnsoldItem(action.getItem())) {
                            continue;
                        }
                        super.removeUnsoldItem(action.getItem());
                        continue;
                    }
                }
            }
            catch (final SQLException e) {
                Main.getMessage().error("failed to apply log '%s'", (Throwable)e, new Object[] { action });
            }
        }
    }
    
    @Override
    public void close() {
        super.close();
        try {
            this.connection.close();
        }
        catch (final SQLException e) {
            Main.getMessage().error((Throwable)e);
        }
        this.packetConnection.close();
        this.sqlExecuteTask.cancel();
        if (this.logClearTask != null) {
            this.logClearTask.cancel();
        }
        this.updateTask.cancel();
        this.moneyGiver.close();
    }
    
    @Override
    public void save() {
    }
    
    @Override
    protected void update() {
        if (System.currentTimeMillis() - this.lastLogCheck > 1500L) {
            this.applyLogs(this.parseLogs());
            this.applyGiveMoney();
        }
    }
    
    private void applyGiveMoney() {
        final List<ActionGiveMoney> actions = new ArrayList<ActionGiveMoney>();
        final String query = String.format("SELECT uuid, count FROM `give_money` WHERE server = '%s'", Main.getServerId());
        try (final PreparedStatement preparedStatement = this.connection.prepareStatement(query);
             final ResultSet resultSet = preparedStatement.executeQuery()) {
            while (resultSet.next()) {
                actions.add(ActionGiveMoney.fromResultSet(resultSet, false));
            }
            try (final PreparedStatement p = this.connection.prepareStatement(String.format("DELETE FROM give_money WHERE server = '%s'", Main.getServerId()))) {
                p.execute();
            }
        }
        catch (final SQLException e) {
            Main.getMessage().error((Throwable)e);
        }
        for (final ActionGiveMoney action : actions) {
            final OfflinePlayer player = Bukkit.getOfflinePlayer(action.getUuid());
            Main.getEcon().depositPlayer(player, action.getCount());
        }
    }
    
    @Override
    public void update(final Packet packetIn) {
        final int id = packetIn.getType().getId();
        if (id == PacketType.ADD_SELL_ITEM.getId()) {
            final SellItem sellItem = ((PacketAddSellItem)packetIn).getSellItem();
            if (this.hasSellItem(sellItem.getUniqueName())) {
                return;
            }
            this.writeLock(() -> this.addSellItem0(sellItem));
        }
        else if (id == PacketType.UPDATE_USER.getId()) {
            final User user = ((PacketUpdateUser)packetIn).getUser();
            if (this.hasUser(user.uuid)) {
                this.writeLock(() -> super.replaceUser(user));
            }
            else {
                this.writeLock(() -> super.addUser(user));
            }
            this.boostCheck(user.uuid);
        }
        else if (id == PacketType.ADD_UNSOLD_ITEM.getId()) {
            final UnsoldItem unsoldItem = ((PacketAddUnsoldItem)packetIn).getUnsoldItem();
            if (this.hasUnsoldItem(unsoldItem.uniqueName)) {
                return;
            }
            this.writeLock(() -> this.addUnsoldItem0(unsoldItem));
        }
        else if (id == PacketType.REMOVE_SELL_ITEM.getId()) {
            final UniqueName name = ((PacketRemoveSellItem)packetIn).getName();
            if (!this.hasSellItem(name)) {
                return;
            }
            super.removeSellItem(name);
        }
        else if (id == PacketType.REMOVE_UNSOLD_ITEM.getId()) {
            final UniqueName name = ((PacketRemoveUnsoldItem)packetIn).getName();
            if (!this.hasUnsoldItem(name)) {
                return;
            }
            super.removeUnsoldItem(name);
        }
    }
    
    @Override
    public void connectionLost() {
    }
    
    @Override
    public void connectionRestored() {
        Bukkit.getScheduler().runTaskLaterAsynchronously(Main.getInstance(), () -> this.applyLogs(this.parseLogs()), 0L);
    }
    
    public PacketConnection getPacketConnection() {
        return this.packetConnection;
    }
    
    public MoneyGiver getMoneyGiver() {
        return this.moneyGiver;
    }
}
