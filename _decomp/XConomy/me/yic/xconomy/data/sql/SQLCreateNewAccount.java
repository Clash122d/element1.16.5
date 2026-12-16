// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xconomy.data.sql;

import me.yic.xconomy.data.syncdata.SyncData;
import me.yic.xconomy.utils.SendPluginMessage;
import me.yic.xconomy.data.syncdata.SyncUUID;
import java.math.BigDecimal;
import me.yic.xconomy.data.caches.Cache;
import me.yic.xconomy.data.syncdata.PlayerData;
import me.yic.xconomy.data.DataFormat;
import me.yic.xconomy.data.ImportData;
import me.yic.xconomy.utils.UUIDMode;
import java.sql.ResultSet;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import me.yic.xconomy.XConomy;
import java.sql.Connection;
import me.yic.xconomy.data.GetUUID;
import me.yic.xconomy.XConomyLoad;
import me.yic.xconomy.data.DataCon;
import me.yic.xconomy.adapter.comp.CPlayer;
import java.util.UUID;

public class SQLCreateNewAccount extends SQL
{
    public static boolean newPlayer(final UUID uid, final String name, final CPlayer player) {
        if (DataCon.containinfieldslist(name)) {
            kickplayer(player, 2, "");
            return false;
        }
        final Connection connection = SQLCreateNewAccount.database.getConnectionAndCheck();
        switch (XConomyLoad.Config.UUIDMODE) {
            case ONLINE:
            case OFFLINE: {
                final UUID oouid = GetUUID.getUUID(player, name);
                if (oouid == null) {
                    return false;
                }
                final String ouid = oouid.toString();
                if (ouid.equalsIgnoreCase(uid.toString())) {
                    checkUserOnline(ouid, name, connection);
                    break;
                }
                kickplayer(player, 1, ouid);
                SQLCreateNewAccount.database.closeHikariConnection(connection);
                return false;
            }
            default: {
                final boolean doubledata = checkUser(uid, name, player, connection);
                if (!doubledata) {
                    selectUser(uid, name, connection);
                    break;
                }
                break;
            }
        }
        SQLCreateNewAccount.database.closeHikariConnection(connection);
        return true;
    }
    
    public static void newPlayer(final CPlayer player) {
        newPlayer(player.getUniqueId(), player.getName(), player);
    }
    
    private static void kickplayer(final CPlayer player, final int x, final String DUID) {
        if (player != null && player.isOnline()) {
            String reason = "[XConomy] The same data exists in the server without different UUID\nUsername - " + player.getName() + "\nUUID[C] - " + player.getUniqueId() + "\nUUID[D] - " + DUID;
            if (x == 1) {
                reason = "[XConomy] UUID mismatch\nUsername - " + player.getName() + "\nUUID[C] - " + player.getUniqueId() + "\nUUID[O] - " + DUID;
            }
            else if (x == 2) {
                reason = "[XConomy] Username does not mismatch requirements";
            }
            if (player.isOnline()) {
                player.kickPlayer(reason);
            }
        }
    }
    
    private static void checkUserOnline(final String uid, final String name, final Connection connection) {
        try {
            final PreparedStatement statement = connection.prepareStatement("select * from " + SQLCreateNewAccount.tableName + " where UID = ?");
            statement.setString(1, uid);
            final ResultSet rs = statement.executeQuery();
            if (rs.next()) {
                final String oldname = rs.getString(2);
                if (!name.equals(oldname)) {
                    updateUser(uid, name, connection);
                    syncOnlineUUID(oldname, name, UUID.fromString(uid));
                    XConomy.getInstance().logger(" \u540d\u79f0\u5df2\u66f4\u6539!", 0, "<#>" + name);
                }
            }
            else {
                createAccount(uid, name, connection);
            }
            rs.close();
            statement.close();
        }
        catch (final SQLException e) {
            e.printStackTrace();
        }
    }
    
    private static boolean checkUser(final UUID uuid, final String name, final CPlayer player, final Connection connection) {
        boolean doubledata = false;
        try {
            String query;
            if (XConomyLoad.Config.USERNAME_IGNORE_CASE) {
                if (XConomyLoad.DConfig.isMySQL()) {
                    query = "select * from " + SQLCreateNewAccount.tableName + " where player = ?";
                }
                else {
                    query = "select * from " + SQLCreateNewAccount.tableName + " where player = ? COLLATE NOCASE";
                }
            }
            else if (XConomyLoad.DConfig.isMySQL()) {
                query = "select * from " + SQLCreateNewAccount.tableName + " where binary player = ?";
            }
            else {
                query = "select * from " + SQLCreateNewAccount.tableName + " where player = ?";
            }
            final PreparedStatement statement = connection.prepareStatement(query);
            statement.setString(1, name);
            final ResultSet rs = statement.executeQuery();
            if (rs.next()) {
                final String uid = rs.getString(1);
                if (!uuid.toString().equals(uid)) {
                    doubledata = true;
                    if (!XConomyLoad.Config.UUIDMODE.equals(UUIDMode.SEMIONLINE)) {
                        kickplayer(player, 0, uid);
                    }
                    else {
                        createDUUIDLink(uuid.toString(), uid, connection);
                    }
                }
            }
            rs.close();
            statement.close();
        }
        catch (final SQLException e) {
            e.printStackTrace();
        }
        return doubledata;
    }
    
    private static void createAccount(final String UID, final String user, final Connection co_a) {
        try {
            final String query = "INSERT INTO " + SQLCreateNewAccount.tableName + "(UID,player,balance,hidden) values(?,?,?,?)";
            final PreparedStatement statement = co_a.prepareStatement(query);
            statement.setString(1, UID);
            statement.setString(2, user);
            statement.setDouble(3, ImportData.getBalance(user, XConomyLoad.Config.INITIAL_BAL).doubleValue());
            statement.setInt(4, 0);
            statement.executeUpdate();
            statement.close();
        }
        catch (final SQLException e) {
            e.printStackTrace();
        }
    }
    
    public static void createNonPlayerAccount(final String account, final double bal, final Connection co) {
        try {
            final String query = "INSERT INTO " + SQLCreateNewAccount.tableNonPlayerName + "(account,balance) values(?,?)";
            final PreparedStatement statement = co.prepareStatement(query);
            statement.setString(1, account);
            statement.setDouble(2, bal);
            statement.executeUpdate();
            statement.close();
        }
        catch (final SQLException e) {
            e.printStackTrace();
        }
    }
    
    public static void createDUUIDLink(final String UUID, final String DUUID, final Connection co_a) {
        try {
            String query;
            if (XConomyLoad.DConfig.isMySQL()) {
                query = "INSERT INTO " + SQLCreateNewAccount.tableUUIDName + "(UUID,DUUID) values(?,?) ON DUPLICATE KEY UPDATE DUUID = ?";
            }
            else {
                query = "INSERT INTO " + SQLCreateNewAccount.tableUUIDName + "(UUID,DUUID) values(?,?)";
            }
            final PreparedStatement statement = co_a.prepareStatement(query);
            statement.setString(1, UUID);
            statement.setString(2, DUUID);
            if (XConomyLoad.DConfig.isMySQL()) {
                statement.setString(3, DUUID);
            }
            statement.executeUpdate();
            statement.close();
        }
        catch (final SQLException e) {
            e.printStackTrace();
        }
    }
    
    private static void updateUser(final String UID, final String user, final Connection co_a) {
        try {
            final PreparedStatement statement = co_a.prepareStatement("update " + SQLCreateNewAccount.tableName + " set player = ? where UID = ?");
            statement.setString(1, user);
            statement.setString(2, UID);
            statement.executeUpdate();
            statement.close();
        }
        catch (final SQLException e) {
            e.printStackTrace();
        }
    }
    
    private static void selectUser(final UUID UID, final String name, final Connection connection) {
        String user = "#";
        try {
            final PreparedStatement statement = connection.prepareStatement("select * from " + SQLCreateNewAccount.tableName + " where UID = ?");
            statement.setString(1, UID.toString());
            final ResultSet rs = statement.executeQuery();
            if (rs.next()) {
                final String u = rs.getString(1);
                user = rs.getString(2);
                final BigDecimal cacheThisAmt = DataFormat.formatString(rs.getString(3));
                if (cacheThisAmt != null && !XConomyLoad.Config.UUIDMODE.equals(UUIDMode.SEMIONLINE)) {
                    final PlayerData bd = new PlayerData(UUID.fromString(u), user, cacheThisAmt);
                    Cache.insertIntoCache(UID, bd);
                }
            }
            else {
                user = name;
                createAccount(UID.toString(), user, connection);
            }
            rs.close();
            statement.close();
        }
        catch (final SQLException e) {
            e.printStackTrace();
        }
        if (!user.equals(name) && !user.equals("#")) {
            updateUser(UID.toString(), name, connection);
            syncOnlineUUID(user, name, UID);
            XConomy.getInstance().logger(" \u540d\u79f0\u5df2\u66f4\u6539!", 0, "<#>" + name);
        }
    }
    
    private static void syncOnlineUUID(final String oldname, final String newname, final UUID newUUID) {
        Cache.syncOnlineUUIDCache(oldname, newname, newUUID);
        if (XConomyLoad.getSyncData_Enable()) {
            final SyncUUID su = new SyncUUID(newUUID, newname, oldname);
            SendPluginMessage.SendMessTask("xconomy:acb", su);
        }
    }
}
