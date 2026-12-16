// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.transaction.operation.map;

import ru.elementcraft.commons.__libraries__.org.redisson.api.RMapCache;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RMap;
import java.util.concurrent.TimeUnit;

public class MapCachePutIfAbsentOperation extends MapOperation
{
    private long ttl;
    private TimeUnit unit;
    private long maxIdleTime;
    private TimeUnit maxIdleUnit;
    
    public MapCachePutIfAbsentOperation() {
    }
    
    public MapCachePutIfAbsentOperation(final RMap<?, ?> map, final Object key, final Object value, final long ttl, final TimeUnit unit, final long maxIdleTime, final TimeUnit maxIdleUnit, final String transactionId, final long threadId) {
        this(map, key, value, transactionId, threadId);
        this.ttl = ttl;
        this.unit = unit;
        this.maxIdleTime = maxIdleTime;
        this.maxIdleUnit = maxIdleUnit;
    }
    
    public MapCachePutIfAbsentOperation(final RMap<?, ?> map, final Object key, final Object value, final String transactionId, final long threadId) {
        super(map, key, value, transactionId, threadId);
    }
    
    public void commit(final RMap<Object, Object> map) {
        ((RMapCache)map).putIfAbsentAsync(this.key, this.value, this.ttl, this.unit, this.maxIdleTime, this.maxIdleUnit);
    }
    
    public long getTTL() {
        return this.ttl;
    }
    
    public TimeUnit getTTLUnit() {
        return this.unit;
    }
    
    public long getMaxIdleTime() {
        return this.maxIdleTime;
    }
    
    public TimeUnit getMaxIdleUnit() {
        return this.maxIdleUnit;
    }
}
