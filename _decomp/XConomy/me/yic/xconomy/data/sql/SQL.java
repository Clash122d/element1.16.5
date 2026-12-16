// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xconomy.data.sql;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import me.yic.xconomy.info.RecordInfo;
import me.yic.xconomy.data.ImportData;
import me.yic.xconomy.data.caches.CacheNonPlayer;
import me.yic.xconomy.adapter.comp.CPlayer;
import me.yic.xconomy.data.GetUUID;
import java.math.BigDecimal;
import me.yic.xconomy.data.syncdata.PlayerData;
import me.yic.xconomy.data.DataFormat;
import me.yic.xconomy.data.caches.Cache;
import java.util.UUID;
import java.sql.Statement;
import me.yic.xconomy.utils.UUIDMode;
import java.sql.ResultSet;
import java.sql.PreparedStatement;
import java.sql.Connection;
import java.sql.SQLException;
import me.yic.xconomy.XConomy;
import me.yic.xconomy.XConomyLoad;
import me.yic.xconomy.utils.DatabaseConnection;

public class SQL
{
    public static String tableName;
    public static String tableNonPlayerName;
    public static String tableRecordName;
    public static String tableUUIDName;
    public static String tableLoginName;
    public static final DatabaseConnection database;
    static final String encoding;
    public static boolean hasnonplayerplugin;
    
    public static boolean con() {
        return SQL.database.setGlobalConnection();
    }
    
    public static void close() {
        SQL.database.close();
    }
    
    public static void getwaittimeout() {
        if (XConomyLoad.DConfig.isMySQL()) {
            try {
                final Connection connection = SQL.database.getConnectionAndCheck();
                final String query = "show variables like 'wait_timeout'";
                final PreparedStatement statement = connection.prepareStatement(query);
                final ResultSet rs = statement.executeQuery();
                if (rs.next()) {
                    final int waittime = rs.getInt(2);
                    if (waittime > 50) {
                        SQL.database.waittimeout = waittime - 30;
                    }
                }
                rs.close();
                statement.close();
                SQL.database.closeHikariConnection(connection);
            }
            catch (final SQLException ignored) {
                XConomy.getInstance().logger("Get 'wait_timeout' error", 1, null);
            }
        }
        SQL.database.setHikariValidationTimeout();
    }
    
    public static void createTable() {
        try {
            final Connection connection = SQL.database.getConnectionAndCheck();
            final Statement statement = connection.createStatement();
            if (statement == null) {
                return;
            }
            final String query3 = "create table if not exists " + SQL.tableRecordName + "(id int(20) not null auto_increment, type varchar(50) not null, uid varchar(50) not null, player varchar(50) not null,balance double(20,2), amount double(20,2) not null, operation varchar(50) not null, command varchar(255) not null, comment varchar(255) not null, datetime datetime not null, primary key (id)) default charset = " + SQL.encoding + ";";
            final String query4 = "create table if not exists " + SQL.tableLoginName + "(UUID varchar(50) not null, last_time datetime not null, primary key (UUID)) default charset = " + SQL.encoding + ";";
            String query5;
            String query6;
            String query7;
            if (XConomyLoad.DConfig.isMySQL()) {
                query5 = "create table if not exists " + SQL.tableName + "(UID varchar(50) not null, player varchar(50) not null, balance double(20,2) not null, hidden int(5) not null, primary key (UID)) default charset = " + SQL.encoding + ";";
                query6 = "create table if not exists " + SQL.tableNonPlayerName + "(account varchar(50) not null, balance double(20,2) not null, primary key (account)) default charset = " + SQL.encoding + ";";
                query7 = "create table if not exists " + SQL.tableUUIDName + "(UUID varchar(50) not null, DUUID varchar(50) not null, primary key (UUID)) default charset = " + SQL.encoding + ";";
            }
            else {
                query5 = "create table if not exists " + SQL.tableName + "(UID varchar(50) not null, player varchar(50) not null, balance double(20,2) not null, hidden int(5) not null, primary key (UID));";
                query6 = "create table if not exists " + SQL.tableNonPlayerName + "(account varchar(50) not null, balance double(20,2) not null, primary key (account));";
                query7 = "create table if not exists " + SQL.tableUUIDName + "(UUID varchar(50) not null, DUUID varchar(50) not null, primary key (UUID));";
            }
            statement.executeUpdate(query5);
            if (SQL.hasnonplayerplugin || XConomyLoad.Config.NON_PLAYER_ACCOUNT) {
                statement.executeUpdate(query6);
            }
            if (XConomyLoad.Config.UUIDMODE.equals(UUIDMode.SEMIONLINE)) {
                statement.executeUpdate(query7);
            }
            if (XConomyLoad.DConfig.isMySQL() && XConomyLoad.Config.TRANSACTION_RECORD) {
                statement.executeUpdate(query3);
                if (XConomyLoad.Config.PAY_TIPS) {
                    statement.executeUpdate(query4);
                }
            }
            statement.close();
            SQL.database.closeHikariConnection(connection);
        }
        catch (final SQLException e) {
            e.printStackTrace();
        }
    }
    
    public static void getPlayerData(final UUID uuid) {
        try {
            final Connection connection = SQL.database.getConnectionAndCheck();
            String sql = "select * from " + SQL.tableName + " where UID = ?";
            if (XConomyLoad.Config.UUIDMODE.equals(UUIDMode.SEMIONLINE)) {
                sql = "select * from " + SQL.tableName + " where UID = ifnull((select DUUID from " + SQL.tableUUIDName + " where UUID = ?), ?)";
            }
            final PreparedStatement statement = connection.prepareStatement(sql);
            statement.setString(1, uuid.toString());
            if (XConomyLoad.Config.UUIDMODE.equals(UUIDMode.SEMIONLINE)) {
                statement.setString(2, uuid.toString());
            }
            final ResultSet rs = statement.executeQuery();
            if (rs.next()) {
                UUID fuuid = uuid;
                if (XConomyLoad.Config.UUIDMODE.equals(UUIDMode.SEMIONLINE)) {
                    fuuid = UUID.fromString(rs.getString(1));
                    Cache.insertIntoMultiUUIDCache(fuuid, uuid);
                }
                final BigDecimal cacheThisAmt = DataFormat.formatString(rs.getString(3));
                final PlayerData bd = new PlayerData(fuuid, rs.getString(2), cacheThisAmt);
                Cache.insertIntoCache(fuuid, bd);
            }
            rs.close();
            statement.close();
            SQL.database.closeHikariConnection(connection);
        }
        catch (final SQLException e) {
            e.printStackTrace();
        }
    }
    
    public static void getPlayerData(final String name) {
        try {
            final Connection connection = SQL.database.getConnectionAndCheck();
            String query;
            if (XConomyLoad.Config.USERNAME_IGNORE_CASE) {
                if (XConomyLoad.DConfig.isMySQL()) {
                    query = "select * from " + SQL.tableName + " where player = ?";
                }
                else {
                    query = "select * from " + SQL.tableName + " where player = ? COLLATE NOCASE";
                }
            }
            else if (XConomyLoad.DConfig.isMySQL()) {
                query = "select * from " + SQL.tableName + " where binary player = ?";
            }
            else {
                query = "select * from " + SQL.tableName + " where player = ?";
            }
            final PreparedStatement statement = connection.prepareStatement(query);
            statement.setString(1, name);
            final ResultSet rs = statement.executeQuery();
            while (rs.next()) {
                final UUID uuid = UUID.fromString(rs.getString(1));
                UUID puuid = null;
                if (XConomyLoad.Config.UUIDMODE.equals(UUIDMode.OFFLINE) || XConomyLoad.Config.UUIDMODE.equals(UUIDMode.ONLINE)) {
                    puuid = GetUUID.getUUID(null, name);
                }
                if (XConomyLoad.Config.UUIDMODE.equals(UUIDMode.DEFAULT) || XConomyLoad.Config.UUIDMODE.equals(UUIDMode.SEMIONLINE) || (puuid != null && uuid.toString().equalsIgnoreCase(puuid.toString()))) {
                    final String username = rs.getString(2);
                    final BigDecimal cacheThisAmt = DataFormat.formatString(rs.getString(3));
                    if (cacheThisAmt != null) {
                        final PlayerData bd = new PlayerData(uuid, username, cacheThisAmt);
                        Cache.insertIntoCache(uuid, bd);
                        break;
                    }
                    break;
                }
            }
            rs.close();
            statement.close();
            SQL.database.closeHikariConnection(connection);
        }
        catch (final SQLException e) {
            e.printStackTrace();
        }
    }
    
    public static void getNonPlayerData(final String playerName) {
        try {
            final Connection connection = SQL.database.getConnectionAndCheck();
            String query;
            if (XConomyLoad.DConfig.isMySQL()) {
                query = "select * from " + SQL.tableNonPlayerName + " where binary account = ?";
            }
            else {
                query = "select * from " + SQL.tableNonPlayerName + " where account = ?";
            }
            final PreparedStatement statement = connection.prepareStatement(query);
            statement.setString(1, playerName);
            final ResultSet rs = statement.executeQuery();
            if (rs.next()) {
                CacheNonPlayer.insertIntoCache(playerName, DataFormat.formatString(rs.getString(2)));
            }
            else {
                final BigDecimal bal = ImportData.getBalance(playerName, 0.0);
                SQLCreateNewAccount.createNonPlayerAccount(playerName, bal.doubleValue(), connection);
                CacheNonPlayer.insertIntoCache(playerName, bal);
            }
            rs.close();
            statement.close();
            SQL.database.closeHikariConnection(connection);
        }
        catch (final SQLException e) {
            e.printStackTrace();
        }
    }
    
    public static void save(final PlayerData pd, final Boolean isAdd, final BigDecimal amount, final RecordInfo ri) {
        final Connection connection = SQL.database.getConnectionAndCheck();
        try {
            String query = " set balance = ? where UID = ?";
            if (XConomyLoad.Config.DISABLE_CACHE && isAdd != null) {
                if (isAdd) {
                    query = " set balance = balance + ? where UID = ?";
                }
                else {
                    query = " set balance = balance - ? where UID = ?";
                }
            }
            final PreparedStatement statement = connection.prepareStatement("update " + SQL.tableName + query);
            if (!XConomyLoad.Config.DISABLE_CACHE) {
                statement.setDouble(1, pd.getBalance().doubleValue());
            }
            else {
                statement.setDouble(1, amount.doubleValue());
            }
            statement.setString(2, pd.getUniqueId().toString());
            statement.executeUpdate();
            statement.close();
        }
        catch (final SQLException e) {
            e.printStackTrace();
        }
        record(connection, pd, isAdd, amount, pd.getBalance(), ri);
        SQL.database.closeHikariConnection(connection);
    }
    
    public static void saveall(final String targettype, final List<UUID> players, final BigDecimal amount, final Boolean isAdd, final RecordInfo ri) {
        final Connection connection = SQL.database.getConnectionAndCheck();
        try {
            if (targettype.equalsIgnoreCase("all")) {
                String query;
                if (isAdd) {
                    query = " set balance = balance + " + amount.doubleValue();
                }
                else {
                    query = " set balance = balance - " + amount.doubleValue();
                }
                final PreparedStatement statement = connection.prepareStatement("update " + SQL.tableName + query);
                statement.executeUpdate();
                statement.close();
            }
            else if (targettype.equalsIgnoreCase("online")) {
                StringBuilder query2;
                if (isAdd) {
                    query2 = new StringBuilder(" set balance = balance + " + amount + " where");
                }
                else {
                    query2 = new StringBuilder(" set balance = balance - " + amount + " where");
                }
                final int jsm = players.size();
                int js = 1;
                for (final UUID u : players) {
                    if (js == jsm) {
                        query2.append(" UID = '").append(u.toString()).append("'");
                    }
                    else {
                        query2.append(" UID = '").append(u.toString()).append("' OR");
                        ++js;
                    }
                }
                final PreparedStatement statement2 = connection.prepareStatement("update " + SQL.tableName + (Object)query2);
                statement2.executeUpdate();
                statement2.close();
            }
        }
        catch (final SQLException e) {
            e.printStackTrace();
        }
        if (ri != null) {
            record(connection, null, isAdd, amount, BigDecimal.ZERO, ri);
        }
        SQL.database.closeHikariConnection(connection);
    }
    
    public static void saveNonPlayer(final String account, final BigDecimal amount, final BigDecimal newbalance, final Boolean isAdd, final RecordInfo ri) {
        final Connection connection = SQL.database.getConnectionAndCheck();
        try {
            String query = " set balance = ? where account = ?";
            if (XConomyLoad.Config.DISABLE_CACHE && isAdd != null) {
                if (isAdd) {
                    query = " set balance = balance + ? where account = ?";
                }
                else {
                    query = " set balance = balance - ? where account = ?";
                }
            }
            final PreparedStatement statement = connection.prepareStatement("update " + SQL.tableNonPlayerName + query);
            if (!XConomyLoad.Config.DISABLE_CACHE) {
                statement.setDouble(1, newbalance.doubleValue());
            }
            else {
                statement.setDouble(1, amount.doubleValue());
            }
            statement.setString(2, account);
            statement.executeUpdate();
            statement.close();
        }
        catch (final SQLException e) {
            e.printStackTrace();
        }
        record(connection, new PlayerData(null, account, null), isAdd, amount, newbalance, ri);
        SQL.database.closeHikariConnection(connection);
    }
    
    public static void deletePlayerData(final String UUID) {
        final Connection connection = SQL.database.getConnectionAndCheck();
        try {
            String query = "delete from " + SQL.tableName + " where UID = ?";
            PreparedStatement statement = connection.prepareStatement(query);
            statement.setString(1, UUID);
            statement.executeUpdate();
            statement.close();
            if (XConomyLoad.Config.UUIDMODE.equals(UUIDMode.SEMIONLINE)) {
                query = "delete from " + SQL.tableName + " where DUUID = ?";
                statement = connection.prepareStatement(query);
                statement.setString(1, UUID);
                statement.executeUpdate();
                statement.close();
            }
        }
        catch (final SQLException e) {
            e.printStackTrace();
        }
        SQL.database.closeHikariConnection(connection);
    }
    
    public static void getBaltop() {
        try {
            final Connection connection = SQL.database.getConnectionAndCheck();
            final PreparedStatement statement = connection.prepareStatement("select * from " + SQL.tableName + " where hidden != '1' order by balance desc limit " + XConomyLoad.Config.RANKING_SIZE);
            final ResultSet rs = statement.executeQuery();
            while (rs.next()) {
                Cache.baltop.put(rs.getString(2), DataFormat.formatString(rs.getString(3)));
                Cache.baltop_papi.add(rs.getString(2));
            }
            rs.close();
            statement.close();
            SQL.database.closeHikariConnection(connection);
        }
        catch (final SQLException e) {
            e.printStackTrace();
        }
    }
    
    public static String sumBal() {
        String bal = "0.0";
        try {
            final Connection connection = SQL.database.getConnectionAndCheck();
            final PreparedStatement statement = connection.prepareStatement("select SUM(balance) from " + SQL.tableName + " where hidden != '1'");
            final ResultSet rs = statement.executeQuery();
            if (rs.next()) {
                bal = rs.getString(1);
            }
            rs.close();
            statement.close();
            SQL.database.closeHikariConnection(connection);
        }
        catch (final SQLException e) {
            e.printStackTrace();
        }
        return bal;
    }
    
    public static void hidetop(final UUID u, final int type) {
        final Connection connection = SQL.database.getConnectionAndCheck();
        try {
            final String query = " set hidden = ? where UID = ?";
            final PreparedStatement statement = connection.prepareStatement("update " + SQL.tableName + query);
            statement.setInt(1, type);
            statement.setString(2, u.toString());
            statement.executeUpdate();
            statement.close();
        }
        catch (final SQLException e) {
            e.printStackTrace();
        }
        SQL.database.closeHikariConnection(connection);
    }
    
    public static void record(final Connection co, final PlayerData pd, final Boolean isAdd, final BigDecimal amount, final BigDecimal newbalance, final RecordInfo ri) {
        if (XConomyLoad.DConfig.isMySQL() && XConomyLoad.Config.TRANSACTION_RECORD) {
            String uid = "N/A";
            String name = "N/A";
            if (pd != null) {
                if (pd.getUniqueId() != null) {
                    uid = pd.getUniqueId().toString();
                }
                name = pd.getName();
            }
            String operation;
            if (isAdd != null) {
                if (isAdd) {
                    operation = "DEPOSIT";
                }
                else {
                    operation = "WITHDRAW";
                }
            }
            else {
                operation = "SET";
            }
            try {
                final Date dd = new Date();
                final String sd = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(dd);
                final String query = "INSERT INTO " + SQL.tableRecordName + "(type,uid,player,balance,amount,operation,command,comment,datetime) values(?,?,?,?,?,?,?,?,?)";
                final PreparedStatement statement = co.prepareStatement(query);
                statement.setString(1, ri.getType());
                statement.setString(2, uid);
                statement.setString(3, name);
                statement.setDouble(4, newbalance.doubleValue());
                statement.setDouble(5, amount.doubleValue());
                statement.setString(6, operation);
                statement.setString(7, ri.getCommand());
                statement.setString(8, ri.getComment());
                statement.setString(9, sd);
                statement.executeUpdate();
                statement.close();
            }
            catch (final SQLException e) {
                e.printStackTrace();
            }
        }
    }
    
    static {
        SQL.tableName = "xconomy";
        SQL.tableNonPlayerName = "xconomynon";
        SQL.tableRecordName = "xconomyrecord";
        SQL.tableUUIDName = "xconomyuuid";
        SQL.tableLoginName = "xconomylogin";
        database = new DatabaseConnection();
        encoding = XConomyLoad.DConfig.ENCODING;
        SQL.hasnonplayerplugin = false;
    }
}
