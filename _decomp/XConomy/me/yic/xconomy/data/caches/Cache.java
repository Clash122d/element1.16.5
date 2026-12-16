// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xconomy.data.caches;

import java.util.ArrayList;
import me.yic.xconomy.data.GetUUID;
import me.yic.xconomy.utils.UUIDMode;
import me.yic.xconomy.XConomyLoad;
import java.util.List;
import java.math.BigDecimal;
import java.util.LinkedHashMap;
import me.yic.xconomy.data.syncdata.PlayerData;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

public class Cache
{
    public static final ConcurrentHashMap<UUID, PlayerData> pds;
    private static final ConcurrentHashMap<String, UUID> uuids;
    private static final ConcurrentHashMap<UUID, UUID> m_uuids;
    public static LinkedHashMap<String, BigDecimal> baltop;
    public static List<String> baltop_papi;
    public static BigDecimal sumbalance;
    
    public static void insertIntoCache(final UUID uuid, final PlayerData pd) {
        if (pd != null && pd.getName() != null && pd.getBalance() != null) {
            Cache.pds.put(uuid, pd);
            if (XConomyLoad.Config.USERNAME_IGNORE_CASE) {
                Cache.uuids.put(pd.getName().toLowerCase(), uuid);
            }
            else {
                Cache.uuids.put(pd.getName(), uuid);
            }
        }
    }
    
    public static void insertIntoMultiUUIDCache(final UUID uuid, final UUID luuid) {
        if (uuid != null && luuid != null && !uuid.toString().equals(luuid.toString())) {
            Cache.m_uuids.put(luuid, uuid);
        }
    }
    
    public static <T> boolean CacheContainsKey(final T key) {
        if (key instanceof UUID) {
            if (Cache.pds.containsKey(key)) {
                return true;
            }
            if (XConomyLoad.Config.UUIDMODE.equals(UUIDMode.SEMIONLINE)) {
                final UUID luuid = getMultiUUIDCache((UUID)key);
                return luuid != null && Cache.pds.containsKey(luuid);
            }
            return false;
        }
        else {
            if (XConomyLoad.Config.USERNAME_IGNORE_CASE) {
                return Cache.uuids.containsKey(((String)key).toLowerCase());
            }
            return Cache.uuids.containsKey(key);
        }
    }
    
    public static <T> PlayerData getDataFromCache(final T key) {
        UUID u;
        if (key instanceof UUID) {
            u = (UUID)key;
            if (XConomyLoad.Config.UUIDMODE.equals(UUIDMode.SEMIONLINE) && !Cache.pds.containsKey(key) && getMultiUUIDCache((UUID)key) != null) {
                u = getMultiUUIDCache((UUID)key);
            }
        }
        else if (XConomyLoad.Config.USERNAME_IGNORE_CASE) {
            u = Cache.uuids.get(((String)key).toLowerCase());
        }
        else {
            u = Cache.uuids.get(key);
        }
        return Cache.pds.get(u);
    }
    
    public static UUID getMultiUUIDCache(final UUID luuid) {
        if (Cache.m_uuids.containsKey(luuid)) {
            return Cache.m_uuids.get(luuid);
        }
        return null;
    }
    
    public static void updateIntoCache(final UUID uuid, final PlayerData pd, final BigDecimal newbalance) {
        pd.setBalance(newbalance);
        Cache.pds.put(uuid, pd);
    }
    
    public static void removefromCache(final UUID uuid) {
        if (Cache.pds.containsKey(uuid)) {
            final String name = Cache.pds.get(uuid).getName();
            Cache.pds.remove(uuid);
            Cache.uuids.remove(name);
        }
    }
    
    public static void syncOnlineUUIDCache(final String oldname, final String newname, final UUID uuid) {
        if (Cache.uuids.containsKey(newname)) {
            final UUID u = Cache.uuids.get(newname);
            Cache.pds.remove(u);
            Cache.uuids.remove(newname);
        }
        GetUUID.removeUUIDFromCache(oldname);
        GetUUID.removeUUIDFromCache(newname);
        removefromCache(uuid);
    }
    
    public static void clearCache() {
        Cache.pds.clear();
        Cache.uuids.clear();
        Cache.m_uuids.clear();
    }
    
    static {
        pds = new ConcurrentHashMap<UUID, PlayerData>();
        uuids = new ConcurrentHashMap<String, UUID>();
        m_uuids = new ConcurrentHashMap<UUID, UUID>();
        Cache.baltop = new LinkedHashMap<String, BigDecimal>();
        Cache.baltop_papi = new ArrayList<String>();
        Cache.sumbalance = BigDecimal.ZERO;
    }
}
