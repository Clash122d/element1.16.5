// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.transaction.operation.map;

import ru.elementcraft.commons.__libraries__.org.redisson.api.RMapCache;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RMap;
import java.util.concurrent.TimeUnit;

public class MapCacheFastPutOperation extends MapOperation
{
    private long ttl;
    private TimeUnit ttlUnit;
    private long maxIdleTime;
    private TimeUnit maxIdleUnit;
    
    public MapCacheFastPutOperation() {
    }
    
    public MapCacheFastPutOperation(final RMap<?, ?> map, final Object key, final Object value, final long ttl, final TimeUnit ttlUnit, final long maxIdleTime, final TimeUnit maxIdleUnit, final String transactionId, final long threadId) {
        super(map, key, value, transactionId, threadId);
        this.ttl = ttl;
        this.ttlUnit = ttlUnit;
        this.maxIdleTime = maxIdleTime;
        this.maxIdleUnit = maxIdleUnit;
    }
    
    public void commit(final RMap<Object, Object> map) {
        ((RMapCache)map).fastPutAsync(this.key, this.value, this.ttl, this.ttlUnit, this.maxIdleTime, this.maxIdleUnit);
    }
    
    public long getTTL() {
        return this.ttl;
    }
    
    public TimeUnit getTTLUnit() {
        return this.ttlUnit;
    }
    
    public TimeUnit getMaxIdleUnit() {
        return this.maxIdleUnit;
    }
    
    public long getMaxIdleTime() {
        return this.maxIdleTime;
    }
}
