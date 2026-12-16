// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.transaction.operation.map;

import ru.elementcraft.commons.__libraries__.org.redisson.transaction.RedissonTransactionalLock;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RLock;
import ru.elementcraft.commons.__libraries__.org.redisson.api.MapOptions;
import ru.elementcraft.commons.__libraries__.org.redisson.RedissonMap;
import ru.elementcraft.commons.__libraries__.org.redisson.WriteBehindService;
import ru.elementcraft.commons.__libraries__.org.redisson.api.MapCacheOptions;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RedissonClient;
import ru.elementcraft.commons.__libraries__.org.redisson.eviction.EvictionScheduler;
import ru.elementcraft.commons.__libraries__.org.redisson.RedissonMapCache;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RMapCache;
import ru.elementcraft.commons.__libraries__.org.redisson.command.CommandAsyncExecutor;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RMap;
import ru.elementcraft.commons.__libraries__.org.redisson.transaction.operation.TransactionalOperation;

public abstract class MapOperation extends TransactionalOperation
{
    Object key;
    Object value;
    Object oldValue;
    RMap<?, ?> map;
    String transactionId;
    
    public MapOperation() {
    }
    
    public MapOperation(final RMap<?, ?> map, final Object key, final Object value, final String transactionId, final long threadId) {
        this(map, key, value, null, transactionId, threadId);
    }
    
    public MapOperation(final RMap<?, ?> map, final Object key, final Object value, final Object oldValue, final String transactionId, final long threadId) {
        super(map.getName(), map.getCodec(), threadId);
        this.map = map;
        this.key = key;
        this.value = value;
        this.oldValue = oldValue;
        this.transactionId = transactionId;
    }
    
    public Object getKey() {
        return this.key;
    }
    
    public RMap<?, ?> getMap() {
        return this.map;
    }
    
    @Override
    public final void commit(final CommandAsyncExecutor commandExecutor) {
        final RMap<Object, Object> map = this.getMap(commandExecutor);
        this.commit(map);
        this.getLock(map, commandExecutor, this.key).unlockAsync(this.threadId);
    }
    
    protected RMap<Object, Object> getMap(final CommandAsyncExecutor commandExecutor) {
        if (this.map instanceof RMapCache) {
            return new RedissonMapCache<Object, Object>(this.codec, null, commandExecutor, this.name, null, null, null);
        }
        return new RedissonMap<Object, Object>(this.codec, commandExecutor, this.name, null, null, null);
    }
    
    @Override
    public void rollback(final CommandAsyncExecutor commandExecutor) {
        final RMap<Object, Object> map = this.getMap(commandExecutor);
        this.getLock(map, commandExecutor, this.key).unlockAsync(this.threadId);
    }
    
    protected RLock getLock(final RMap<?, ?> map, final CommandAsyncExecutor commandExecutor, final Object key) {
        final String lockName = ((RedissonMap)map).getLockByMapKey(key, "lock");
        return new RedissonTransactionalLock(commandExecutor, lockName, this.transactionId);
    }
    
    protected abstract void commit(final RMap<Object, Object> p0);
    
    public Object getValue() {
        return this.value;
    }
    
    public Object getOldValue() {
        return this.oldValue;
    }
}
