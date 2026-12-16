// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xconomy.data;

import java.util.List;
import me.yic.xconomy.data.sql.SQLCreateNewAccount;
import me.yic.xconomy.info.RecordInfo;
import java.math.BigDecimal;
import me.yic.xconomy.data.syncdata.PlayerData;
import me.yic.xconomy.AdapterManager;
import me.yic.xconomy.adapter.comp.CPlayer;
import me.yic.xconomy.data.sql.SQLLogin;
import java.util.UUID;
import java.io.File;
import me.yic.xconomy.data.redis.RedisThread;
import me.yic.xconomy.utils.RedisConnection;
import me.yic.xconomy.info.SyncChannalType;
import me.yic.xconomy.data.sql.SQLUpdateTable;
import me.yic.xconomy.data.sql.SQL;
import me.yic.xconomy.data.sql.SQLSetup;
import me.yic.xconomy.XConomy;
import me.yic.xconomy.XConomyLoad;

public class DataLink
{
    public static boolean create() {
        switch (XConomyLoad.DConfig.getStorageType()) {
            case 1: {
                XConomy.getInstance().logger("\u6570\u636e\u4fdd\u5b58\u65b9\u5f0f", 0, " - SQLite");
                SQLSetup.setupSqLiteAddress();
                final File dataFolder = XConomy.getInstance().getPDataFolder();
                if (!dataFolder.exists() && !dataFolder.mkdirs()) {
                    XConomy.getInstance().logger("\u6587\u4ef6\u5939\u521b\u5efa\u5f02\u5e38", 1, null);
                    return false;
                }
                break;
            }
            case 2: {
                XConomy.getInstance().logger("\u6570\u636e\u4fdd\u5b58\u65b9\u5f0f", 0, " - MySQL");
                SQLSetup.setupMySqlTable();
                break;
            }
        }
        if (SQL.con()) {
            if (XConomyLoad.DConfig.getStorageType() == 2) {
                SQL.getwaittimeout();
            }
            SQL.createTable();
            SQLUpdateTable.updataTable();
            SQLUpdateTable.updataTable_record();
            XConomyLoad.DConfig.loggersysmess("\u8fde\u63a5\u6b63\u5e38");
            if (XConomyLoad.Config.SYNCDATA_TYPE.equals(SyncChannalType.REDIS)) {
                if (!RedisConnection.connectredis()) {
                    return false;
                }
                final RedisThread rThread = new RedisThread();
                rThread.start();
            }
            ImportData.isExitsFile();
            XConomy.getInstance().logger("XConomy\u52a0\u8f7d\u6210\u529f", 0, null);
            return true;
        }
        XConomyLoad.DConfig.loggersysmess("\u8fde\u63a5\u5f02\u5e38");
        return false;
    }
    
    public static void updatelogininfo(final UUID uid) {
        if (XConomyLoad.DConfig.canasync) {
            XConomyLoad.runTaskAsynchronously(() -> SQLLogin.updatelogininfo(uid));
        }
        else {
            SQLLogin.updatelogininfo(uid);
        }
    }
    
    public static void selectlogininfo(final CPlayer pp) {
        if (XConomyLoad.DConfig.canasync) {
            AdapterManager.PLUGIN.runTaskLaterAsynchronously(() -> SQLLogin.getPlayerlogin(pp), 20L);
        }
        else {
            SQLLogin.getPlayerlogin(pp);
        }
    }
    
    public static void deletePlayerData(final UUID u) {
        SQL.deletePlayerData(u.toString());
    }
    
    public static void getBalNonPlayer(final String u) {
        SQL.getNonPlayerData(u);
    }
    
    public static void getTopBal() {
        SQL.getBaltop();
    }
    
    public static void setTopBalHide(final UUID u, final int type) {
        SQL.hidetop(u, type);
    }
    
    public static String getBalSum() {
        if (SQL.sumBal() == null) {
            return "0.0";
        }
        return SQL.sumBal();
    }
    
    public static void save(final PlayerData pd, final Boolean isAdd, final BigDecimal amount, final RecordInfo ri) {
        SQL.save(pd, isAdd, amount, ri);
    }
    
    public static void newPlayer(final CPlayer a) {
        SQLCreateNewAccount.newPlayer(a);
    }
    
    public static boolean newPlayer(final UUID uid, final String name) {
        return SQLCreateNewAccount.newPlayer(uid, name, null);
    }
    
    public static <T> void getPlayerData(final T key) {
        if (key instanceof UUID) {
            SQL.getPlayerData((UUID)key);
        }
        else if (key instanceof String) {
            SQL.getPlayerData((String)key);
        }
    }
    
    public static void saveall(final String targettype, final BigDecimal amount, final Boolean isAdd, final RecordInfo ri) {
        XConomyLoad.runTaskAsynchronously(() -> {
            if (targettype.equalsIgnoreCase("all")) {
                SQL.saveall(targettype, null, amount, isAdd, ri);
            }
            else if (targettype.equalsIgnoreCase("online")) {
                final List<UUID> ol = AdapterManager.PLUGIN.getOnlinePlayersUUIDs();
                SQL.saveall(targettype, ol, amount, isAdd, ri);
            }
        });
    }
    
    public static void saveNonPlayer(final String account, final BigDecimal amount, final BigDecimal newbalance, final Boolean isAdd, final RecordInfo ri) {
        SQL.saveNonPlayer(account, amount, newbalance, isAdd, ri);
    }
}
