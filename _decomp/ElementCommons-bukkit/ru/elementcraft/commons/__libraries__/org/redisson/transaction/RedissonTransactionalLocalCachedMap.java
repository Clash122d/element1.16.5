// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.transaction;

import java.util.Map;
import java.util.Collection;
import java.util.Set;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RFuture;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RMap;
import java.util.concurrent.atomic.AtomicBoolean;
import ru.elementcraft.commons.__libraries__.org.redisson.transaction.operation.TransactionalOperation;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.redisson.command.CommandAsyncExecutor;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RLocalCachedMap;

public class RedissonTransactionalLocalCachedMap<K, V> extends RedissonTransactionalMap<K, V> implements RLocalCachedMap<K, V>
{
    public RedissonTransactionalLocalCachedMap(final CommandAsyncExecutor commandExecutor, final List<TransactionalOperation> operations, final long timeout, final AtomicBoolean executed, final RLocalCachedMap<K, V> innerMap, final String transactionId) {
        super(commandExecutor, operations, timeout, executed, innerMap, transactionId);
    }
    
    @Override
    public void destroy() {
        throw new UnsupportedOperationException("destroy method is not supported in transaction");
    }
    
    @Override
    public void preloadCache() {
        throw new UnsupportedOperationException("preloadCache method is not supported in transaction");
    }
    
    @Override
    public void preloadCache(final int count) {
        throw new UnsupportedOperationException("preloadCache method is not supported in transaction");
    }
    
    @Override
    public RFuture<Void> clearLocalCacheAsync() {
        throw new UnsupportedOperationException("clearLocalCache method is not supported in transaction");
    }
    
    @Override
    public void clearLocalCache() {
        throw new UnsupportedOperationException("clearLocalCache method is not supported in transaction");
    }
    
    @Override
    public Set<K> cachedKeySet() {
        throw new UnsupportedOperationException("cachedKeySet method is not supported in transaction");
    }
    
    @Override
    public Collection<V> cachedValues() {
        throw new UnsupportedOperationException("cachedValues method is not supported in transaction");
    }
    
    @Override
    public Set<Map.Entry<K, V>> cachedEntrySet() {
        throw new UnsupportedOperationException("cachedEntrySet method is not supported in transaction");
    }
    
    @Override
    public Map<K, V> getCachedMap() {
        throw new UnsupportedOperationException("getCachedMap method is not supported in transaction");
    }
}
