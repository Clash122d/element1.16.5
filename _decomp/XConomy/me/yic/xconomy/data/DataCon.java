// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xconomy.data;

import me.yic.xconomy.utils.SendPluginMessage;
import me.yic.xconomy.data.redis.RedisPublisher;
import me.yic.xconomy.XConomy;
import me.yic.xconomy.info.SyncChannalType;
import me.yic.xconomy.data.syncdata.SyncBalanceAll;
import me.yic.xconomy.adapter.comp.CallAPI;
import me.yic.xconomy.info.RecordInfo;
import java.util.Iterator;
import me.yic.xconomy.adapter.comp.CPlayer;
import me.yic.xconomy.info.MessageConfig;
import me.yic.xconomy.data.syncdata.SyncData;
import me.yic.xconomy.data.syncdata.SyncDelData;
import me.yic.xconomy.AdapterManager;
import me.yic.xconomy.data.caches.Cache;
import me.yic.xconomy.data.caches.CacheNonPlayer;
import me.yic.xconomy.XConomyLoad;
import java.math.BigDecimal;
import me.yic.xconomy.data.syncdata.PlayerData;
import java.util.UUID;

public class DataCon
{
    public static PlayerData getPlayerData(final UUID uuid) {
        return getPlayerDatai(uuid);
    }
    
    public static PlayerData getPlayerData(final String username) {
        return getPlayerDatai(username);
    }
    
    public static BigDecimal getAccountBalance(final String account) {
        if (XConomyLoad.Config.DISABLE_CACHE) {
            DataLink.getBalNonPlayer(account);
        }
        return CacheNonPlayer.getBalanceFromCacheOrDB(account);
    }
    
    private static <T> PlayerData getPlayerDatai(final T u) {
        PlayerData pd = null;
        if (XConomyLoad.Config.DISABLE_CACHE) {
            DataLink.getPlayerData(u);
        }
        if (Cache.CacheContainsKey(u)) {
            pd = Cache.getDataFromCache(u);
        }
        else {
            DataLink.getPlayerData(u);
            if (Cache.CacheContainsKey(u)) {
                pd = Cache.getDataFromCache(u);
            }
        }
        if (AdapterManager.PLUGIN.getOnlinePlayersisEmpty()) {
            Cache.clearCache();
        }
        return pd;
    }
    
    public static void deletePlayerData(final PlayerData pd) {
        DataLink.deletePlayerData(pd.getUniqueId());
        Cache.removefromCache(pd.getUniqueId());
        if (!(pd instanceof SyncDelData) && XConomyLoad.getSyncData_Enable()) {
            SendMessTask(new SyncDelData(pd));
        }
        final CPlayer cp = AdapterManager.PLUGIN.getplayer(pd);
        if (cp.isOnline()) {
            cp.kickPlayer("[XConomy] " + AdapterManager.translateColorCodes(MessageConfig.DELETE_DATA));
        }
    }
    
    public static boolean hasaccountdatacache(final String name) {
        return CacheNonPlayer.CacheContainsKey(name);
    }
    
    public static boolean containinfieldslist(final String name) {
        if (XConomyLoad.Config.NON_PLAYER_ACCOUNT_SUBSTRING != null) {
            for (final String field : XConomyLoad.Config.NON_PLAYER_ACCOUNT_SUBSTRING) {
                if (name.contains(field)) {
                    return true;
                }
            }
        }
        return false;
    }
    
    public static void changeplayerdata(final String type, final UUID uid, final BigDecimal amount, final Boolean isAdd, final String command, final Object comment) {
        final PlayerData pd = getPlayerData(uid);
        final UUID u = pd.getUniqueId();
        BigDecimal newvalue = amount;
        final BigDecimal bal = pd.getBalance();
        final RecordInfo ri = new RecordInfo(type, command, comment);
        CallAPI.CallPlayerAccountEvent(u, pd.getName(), bal, amount, isAdd, ri);
        if (isAdd != null) {
            if (isAdd) {
                newvalue = bal.add(amount);
            }
            else {
                newvalue = bal.subtract(amount);
            }
        }
        Cache.updateIntoCache(u, pd, newvalue);
        if (XConomyLoad.DConfig.canasync && Thread.currentThread().getName().equalsIgnoreCase("Server thread")) {
            XConomyLoad.runTaskAsynchronously(() -> {
                DataLink.save(pd, isAdd, amount, ri);
                if (XConomyLoad.getSyncData_Enable()) {
                    SendMessTask(pd);
                }
            });
        }
        else {
            DataLink.save(pd, isAdd, amount, ri);
            if (XConomyLoad.getSyncData_Enable()) {
                SendMessTask(pd);
            }
        }
    }
    
    public static void changeaccountdata(final String type, final String u, final BigDecimal amount, final Boolean isAdd, final String command) {
        BigDecimal newvalue = amount;
        final BigDecimal balance = CacheNonPlayer.getBalanceFromCacheOrDB(u);
        final RecordInfo ri = new RecordInfo(type, command, null);
        CallAPI.CallNonPlayerAccountEvent(u, balance, amount, isAdd, type);
        if (isAdd != null) {
            if (isAdd) {
                newvalue = balance.add(amount);
            }
            else {
                newvalue = balance.subtract(amount);
            }
        }
        CacheNonPlayer.insertIntoCache(u, newvalue);
        if (XConomyLoad.DConfig.canasync && Thread.currentThread().getName().equalsIgnoreCase("Server thread")) {
            final BigDecimal fnewvalue = newvalue;
            XConomyLoad.runTaskAsynchronously(() -> DataLink.saveNonPlayer(u, amount, fnewvalue, isAdd, ri));
        }
        else {
            DataLink.saveNonPlayer(u, amount, newvalue, isAdd, ri);
        }
    }
    
    public static void changeallplayerdata(final String targettype, final String type, final BigDecimal amount, final Boolean isAdd, final String command, final StringBuilder comment) {
        Cache.clearCache();
        final RecordInfo ri = new RecordInfo(type, command, comment);
        if (XConomyLoad.DConfig.canasync && Thread.currentThread().getName().equalsIgnoreCase("Server thread")) {
            XConomyLoad.runTaskAsynchronously(() -> DataLink.saveall(targettype, amount, isAdd, ri));
        }
        else {
            DataLink.saveall(targettype, amount, isAdd, ri);
        }
        final boolean isallbool = targettype.equals("all");
        if (XConomyLoad.getSyncData_Enable()) {
            SendMessTask(new SyncBalanceAll(isallbool, isAdd, amount));
        }
    }
    
    public static void baltop() {
        Cache.baltop.clear();
        Cache.baltop_papi.clear();
        sumbal();
        DataLink.getTopBal();
    }
    
    public static void sumbal() {
        Cache.sumbalance = DataFormat.formatString(DataLink.getBalSum());
    }
    
    public static void SendMessTask(final SyncData pd) {
        if (XConomyLoad.Config.SYNCDATA_TYPE.equals(SyncChannalType.REDIS)) {
            RedisPublisher.publishmessage(pd.toByteArray(XConomy.syncversion).toByteArray());
        }
        else if (XConomyLoad.Config.SYNCDATA_TYPE.equals(SyncChannalType.BUNGEECORD)) {
            SendPluginMessage.SendMessTask("xconomy:acb", pd);
        }
    }
}
