// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xconomy.data.caches;

import java.util.concurrent.ConcurrentHashMap;
import me.yic.xconomy.data.DataLink;
import java.math.BigDecimal;
import java.util.Map;

public class CacheNonPlayer
{
    public static Map<String, BigDecimal> bal;
    
    public static void insertIntoCache(final String playerName, final BigDecimal value) {
        if (value != null) {
            CacheNonPlayer.bal.put(playerName, value);
        }
    }
    
    public static boolean CacheContainsKey(final String key) {
        return CacheNonPlayer.bal.containsKey(key);
    }
    
    public static BigDecimal getBalanceFromCacheOrDB(final String u) {
        if (!CacheNonPlayer.bal.containsKey(u)) {
            DataLink.getBalNonPlayer(u);
        }
        return CacheNonPlayer.bal.get(u);
    }
    
    static {
        CacheNonPlayer.bal = new ConcurrentHashMap<String, BigDecimal>();
    }
}
