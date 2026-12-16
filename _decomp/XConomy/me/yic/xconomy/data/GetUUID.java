// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xconomy.data;

import java.util.concurrent.ConcurrentHashMap;
import java.nio.charset.StandardCharsets;
import me.yic.xconomy.XConomyLoad;
import me.yic.xconomy.XConomy;
import me.yic.xconomy.adapter.comp.CConfig;
import java.net.URL;
import me.yic.xconomy.adapter.comp.CPlayer;
import java.util.UUID;
import java.util.Map;

public class GetUUID
{
    private static final Map<String, UUID> cache;
    
    private static String doGetUUID(final CPlayer pp, final String name) {
        final String url = "https://api.mojang.com/users/profiles/minecraft/" + name;
        final StringBuilder uuid = new StringBuilder();
        try {
            final CConfig pro = new CConfig(new URL(url));
            final String u = pro.getString("id");
            for (int i = 0; i <= 31; ++i) {
                uuid.append(u.charAt(i));
                if (i == 7 || i == 11 || i == 15 || i == 19) {
                    uuid.append("-");
                }
            }
        }
        catch (final Exception e) {
            kickplayer(pp);
            XConomy.getInstance().logger(null, 1, "Failed to connect to the authentication server");
        }
        return uuid.toString();
    }
    
    private static void kickplayer(final CPlayer pp) {
        if (pp != null && pp.isOnline()) {
            pp.kickPlayer("Failed to Get profile");
        }
    }
    
    public static UUID getUUID(final CPlayer pp, final String name) {
        UUID u = null;
        switch (XConomyLoad.Config.UUIDMODE) {
            case ONLINE: {
                if (CacheContainsKey(name) && (pp == null || pp.getUniqueId().toString().equalsIgnoreCase(getUUIDFromCache(name).toString()))) {
                    return getUUIDFromCache(name);
                }
                try {
                    u = UUID.fromString(doGetUUID(pp, name));
                }
                catch (final IllegalArgumentException ex) {}
                if (u != null) {
                    insertIntoCache(name, u);
                    break;
                }
                break;
            }
            case OFFLINE: {
                u = getOfflineUUID(name);
                break;
            }
        }
        return u;
    }
    
    private static UUID getOfflineUUID(final String name) {
        return UUID.nameUUIDFromBytes(("OfflinePlayer:" + name).getBytes(StandardCharsets.UTF_8));
    }
    
    private static void insertIntoCache(final String name, final UUID uuid) {
        if (XConomyLoad.Config.USERNAME_IGNORE_CASE) {
            GetUUID.cache.put(name.toLowerCase(), uuid);
        }
        else {
            GetUUID.cache.put(name, uuid);
        }
    }
    
    private static boolean CacheContainsKey(final String name) {
        if (XConomyLoad.Config.USERNAME_IGNORE_CASE) {
            return GetUUID.cache.containsKey(name.toLowerCase());
        }
        return GetUUID.cache.containsKey(name);
    }
    
    private static UUID getUUIDFromCache(final String name) {
        if (XConomyLoad.Config.USERNAME_IGNORE_CASE) {
            return GetUUID.cache.get(name.toLowerCase());
        }
        return GetUUID.cache.get(name);
    }
    
    public static void removeUUIDFromCache(final String name) {
        if (CacheContainsKey(name)) {
            if (XConomyLoad.Config.USERNAME_IGNORE_CASE) {
                GetUUID.cache.remove(name.toLowerCase());
            }
            else {
                GetUUID.cache.remove(name);
            }
        }
    }
    
    static {
        cache = new ConcurrentHashMap<String, UUID>();
    }
}
