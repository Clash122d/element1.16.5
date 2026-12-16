// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.transaction.operation.map;

import ru.elementcraft.commons.__libraries__.org.redisson.api.RMapCache;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RMap;
import java.util.concurrent.TimeUnit;

public class MapCachePutOperation extends MapOperation
{
    private long ttlTimeout;
    private TimeUnit ttlUnit;
    private long maxIdleTimeout;
    private TimeUnit maxIdleUnit;
    
    public MapCachePutOperation() {
    }
    
    public MapCachePutOperation(final RMap<?, ?> map, final Object key, final Object value, final long ttlTimeout, final TimeUnit ttlUnit, final long maxIdleTimeout, final TimeUnit maxIdleUnit, final String transactionId, final long threadId) {
        super(map, key, value, transactionId, threadId);
        this.ttlTimeout = ttlTimeout;
        this.ttlUnit = ttlUnit;
        this.maxIdleTimeout = maxIdleTimeout;
        this.maxIdleUnit = maxIdleUnit;
    }
    
    public void commit(final RMap<Object, Object> map) {
        ((RMapCache)map).putAsync(this.key, this.value, this.ttlTimeout, this.ttlUnit, this.maxIdleTimeout, this.maxIdleUnit);
    }
    
    public long getTTL() {
        return this.ttlTimeout;
    }
    
    public TimeUnit getTTLUnit() {
        return this.ttlUnit;
    }
    
    public long getMaxIdleTimeout() {
        return this.maxIdleTimeout;
    }
    
    public TimeUnit getMaxIdleUnit() {
        return this.maxIdleUnit;
    }
}
