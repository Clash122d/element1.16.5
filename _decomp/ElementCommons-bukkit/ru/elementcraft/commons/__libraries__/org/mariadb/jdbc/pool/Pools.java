// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.pool;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;
import java.util.Iterator;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.Configuration;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;

public final class Pools
{
    private static final AtomicInteger poolIndex;
    private static final Map<Configuration, Pool> poolMap;
    private static ScheduledThreadPoolExecutor poolExecutor;
    
    public static Pool retrievePool(final Configuration conf) {
        if (!Pools.poolMap.containsKey(conf)) {
            synchronized (Pools.poolMap) {
                if (!Pools.poolMap.containsKey(conf)) {
                    if (Pools.poolExecutor == null) {
                        Pools.poolExecutor = new ScheduledThreadPoolExecutor(1, new PoolThreadFactory("MariaDbPool-maxTimeoutIdle-checker"));
                    }
                    final Pool pool = new Pool(conf, Pools.poolIndex.incrementAndGet(), Pools.poolExecutor);
                    Pools.poolMap.put(conf, pool);
                    return pool;
                }
            }
        }
        return Pools.poolMap.get(conf);
    }
    
    public static void remove(final Pool pool) {
        if (Pools.poolMap.containsKey(pool.getConf())) {
            synchronized (Pools.poolMap) {
                if (Pools.poolMap.containsKey(pool.getConf())) {
                    Pools.poolMap.remove(pool.getConf());
                    if (Pools.poolMap.isEmpty()) {
                        shutdownExecutor();
                    }
                }
            }
        }
    }
    
    public static void close() {
        synchronized (Pools.poolMap) {
            for (final Pool pool : Pools.poolMap.values()) {
                try {
                    pool.close();
                }
                catch (final Exception ex) {}
            }
            shutdownExecutor();
            Pools.poolMap.clear();
        }
    }
    
    public static void close(final String poolName) {
        if (poolName == null) {
            return;
        }
        synchronized (Pools.poolMap) {
            for (final Pool pool : Pools.poolMap.values()) {
                if (poolName.equals(pool.getConf().poolName())) {
                    try {
                        pool.close();
                    }
                    catch (final Exception ex) {}
                }
            }
        }
    }
    
    private static void shutdownExecutor() {
        if (Pools.poolExecutor != null) {
            Pools.poolExecutor.shutdown();
            try {
                Pools.poolExecutor.awaitTermination(10L, TimeUnit.SECONDS);
            }
            catch (final InterruptedException ex) {}
            Pools.poolExecutor = null;
        }
    }
    
    static {
        poolIndex = new AtomicInteger();
        poolMap = new ConcurrentHashMap<Configuration, Pool>();
        Pools.poolExecutor = null;
    }
}
