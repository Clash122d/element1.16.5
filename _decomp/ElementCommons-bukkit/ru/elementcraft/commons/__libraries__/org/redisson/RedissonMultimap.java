// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson;

import java.util.AbstractCollection;
import ru.elementcraft.commons.__libraries__.org.redisson.iterator.RedissonBaseMapIterator;
import java.util.AbstractSet;
import java.time.Instant;
import java.util.Date;
import java.time.Duration;
import ru.elementcraft.commons.__libraries__.org.redisson.api.listener.MapRemoveListener;
import ru.elementcraft.commons.__libraries__.org.redisson.api.listener.MapPutListener;
import ru.elementcraft.commons.__libraries__.org.redisson.api.ObjectListener;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.redisson.codec.CompositeCodec;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.decoder.MapScanResult;
import ru.elementcraft.commons.__libraries__.org.redisson.client.RedisClient;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.CompletionStage;
import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.LongCodec;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.org.redisson.misc.CompletableFutureWrapper;
import java.util.Map;
import java.util.Collection;
import java.util.Set;
import ru.elementcraft.commons.__libraries__.org.redisson.misc.Hash;
import io.netty.buffer.ByteBuf;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RReadWriteLock;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RSemaphore;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RCountDownLatch;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RPermitExpirableSemaphore;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RLock;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.RedisCommand;
import java.util.Arrays;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.RedisCommands;
import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.StringCodec;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RFuture;
import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.Codec;
import ru.elementcraft.commons.__libraries__.org.redisson.command.CommandAsyncExecutor;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RMultimap;

public abstract class RedissonMultimap<K, V> extends RedissonExpirable implements RMultimap<K, V>
{
    final String prefix;
    
    RedissonMultimap(final CommandAsyncExecutor commandAsyncExecutor, final String name) {
        super(commandAsyncExecutor, name);
        this.prefix = RedissonObject.suffixName(this.getRawName(), "");
    }
    
    RedissonMultimap(final Codec codec, final CommandAsyncExecutor commandAsyncExecutor, final String name) {
        super(codec, commandAsyncExecutor, name);
        this.prefix = RedissonObject.suffixName(this.getRawName(), "");
    }
    
    @Override
    public RFuture<Long> sizeInMemoryAsync() {
        return this.commandExecutor.evalWriteAsync(this.getRawName(), StringCodec.INSTANCE, RedisCommands.EVAL_LONG, "local keys = redis.call('hgetall', KEYS[1]); local size = 0; for i, v in ipairs(keys) do if i % 2 == 0 then local name = ARGV[1] .. v; size = size + redis.call('memory', 'usage', name); end;end; return size; ", Arrays.asList(this.getRawName()), this.prefix);
    }
    
    public RFuture<Boolean> copyAsync(final List<Object> keys, final int database, final boolean replace) {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public RLock getFairLock(final K key) {
        final String lockName = this.getLockByMapKey(key, "fairlock");
        return new RedissonFairLock(this.commandExecutor, lockName);
    }
    
    @Override
    public RPermitExpirableSemaphore getPermitExpirableSemaphore(final K key) {
        final String lockName = this.getLockByMapKey(key, "permitexpirablesemaphore");
        return new RedissonPermitExpirableSemaphore(this.commandExecutor, lockName);
    }
    
    @Override
    public RCountDownLatch getCountDownLatch(final K key) {
        final String lockName = this.getLockByMapKey(key, "countdownlatch");
        return new RedissonCountDownLatch(this.commandExecutor, lockName);
    }
    
    @Override
    public RSemaphore getSemaphore(final K key) {
        final String lockName = this.getLockByMapKey(key, "semaphore");
        return new RedissonSemaphore(this.commandExecutor, lockName);
    }
    
    @Override
    public RLock getLock(final K key) {
        final String lockName = this.getLockByMapKey(key, "lock");
        return new RedissonLock(this.commandExecutor, lockName);
    }
    
    @Override
    public RReadWriteLock getReadWriteLock(final K key) {
        final String lockName = this.getLockByMapKey(key, "rw_lock");
        return new RedissonReadWriteLock(this.commandExecutor, lockName);
    }
    
    String hash(final ByteBuf objectState) {
        return Hash.hash128toBase64(objectState);
    }
    
    protected String keyHash(final Object key) {
        final ByteBuf objectState = this.encodeMapKey(key);
        try {
            return Hash.hash128toBase64(objectState);
        }
        finally {
            objectState.release();
        }
    }
    
    @Override
    public int size() {
        return this.get(this.sizeAsync());
    }
    
    @Override
    public long fastRemoveValue(final V... values) {
        return this.get(this.fastRemoveValueAsync(values));
    }
    
    @Override
    public int keySize() {
        return this.get(this.keySizeAsync());
    }
    
    @Override
    public boolean isEmpty() {
        return this.size() == 0;
    }
    
    @Override
    public boolean containsKey(final Object key) {
        return this.get(this.containsKeyAsync(key));
    }
    
    @Override
    public boolean containsValue(final Object value) {
        return this.get(this.containsValueAsync(value));
    }
    
    @Override
    public boolean containsEntry(final Object key, final Object value) {
        return this.get(this.containsEntryAsync(key, value));
    }
    
    @Override
    public boolean put(final K key, final V value) {
        return this.get(this.putAsync(key, value));
    }
    
    String getValuesName(final String hash) {
        return RedissonObject.suffixName(this.getRawName(), hash);
    }
    
    @Override
    public boolean remove(final Object key, final Object value) {
        return this.get(this.removeAsync(key, value));
    }
    
    @Override
    public boolean putAll(final K key, final Iterable<? extends V> values) {
        return this.get(this.putAllAsync(key, (Iterable<?>)values));
    }
    
    @Override
    public void clear() {
        this.delete();
    }
    
    @Override
    public Set<K> keySet() {
        return new KeySet();
    }
    
    @Override
    public Collection<V> values() {
        return new Values();
    }
    
    @Override
    public Collection<V> getAll(final K key) {
        return this.get(this.getAllAsync(key));
    }
    
    @Override
    public Collection<V> removeAll(final Object key) {
        return this.get(this.removeAllAsync(key));
    }
    
    @Override
    public Collection<V> replaceValues(final K key, final Iterable<? extends V> values) {
        return this.get(this.replaceValuesAsync(key, values));
    }
    
    @Override
    public Collection<Map.Entry<K, V>> entries() {
        return new EntrySet();
    }
    
    @Override
    public Set<K> readAllKeySet() {
        return this.get(this.readAllKeySetAsync());
    }
    
    @Override
    public RFuture<Set<K>> readAllKeySetAsync() {
        return this.commandExecutor.readAsync(this.getRawName(), this.codec, RedisCommands.HKEYS, this.getRawName());
    }
    
    @Override
    public long fastRemove(final K... keys) {
        return this.get(this.fastRemoveAsync(keys));
    }
    
    @Override
    public RFuture<Long> fastRemoveAsync(final K... keys) {
        if (keys == null || keys.length == 0) {
            return new CompletableFutureWrapper<Long>(0L);
        }
        final List<Object> mapKeys = new ArrayList<Object>(keys.length);
        final List<Object> listKeys = new ArrayList<Object>(keys.length + 1);
        listKeys.add(this.getRawName());
        for (final K key : keys) {
            final ByteBuf keyState = this.encodeMapKey(key);
            mapKeys.add(keyState);
            final String keyHash = this.hash(keyState);
            final String name = this.getValuesName(keyHash);
            listKeys.add(name);
        }
        return this.fastRemoveAsync(mapKeys, listKeys, RedisCommands.EVAL_LONG);
    }
    
    protected <T> RFuture<T> fastRemoveAsync(final List<Object> mapKeys, final List<Object> listKeys, final RedisCommand<T> evalCommandType) {
        return this.commandExecutor.evalWriteAsync(this.getRawName(), this.codec, evalCommandType, "local res = redis.call('hdel', KEYS[1], unpack(ARGV)); if res > 0 then redis.call('del', unpack(KEYS, 2, #KEYS)); end; return res; ", listKeys, mapKeys.toArray());
    }
    
    @Override
    public RFuture<Boolean> deleteAsync() {
        return this.commandExecutor.evalWriteAsync(this.getRawName(), LongCodec.INSTANCE, RedisCommands.EVAL_BOOLEAN_AMOUNT, "local entries = redis.call('hgetall', KEYS[1]); local keys = {KEYS[1]}; for i, v in ipairs(entries) do if i % 2 == 0 then local name = ARGV[1] .. v; table.insert(keys, name); end;end; local n = 0 for i=1, #keys,5000 do n = n + redis.call('del', unpack(keys, i, math.min(i+4999, table.getn(keys)))) end; return n;", Arrays.asList(this.getRawName()), this.prefix);
    }
    
    @Override
    public RFuture<Void> renameAsync(final String newName) {
        final String newPrefix = RedissonObject.suffixName(newName, "");
        final RFuture<Void> future = this.commandExecutor.evalWriteAsync(this.getRawName(), LongCodec.INSTANCE, RedisCommands.EVAL_VOID, "local entries = redis.call('hgetall', KEYS[1]); local keys = {}; for i, v in ipairs(entries) do if i % 2 == 0 then table.insert(keys, v); end;end; redis.call('rename', KEYS[1], ARGV[3]); for i=1, #keys, 1 do redis.call('rename', ARGV[1] .. keys[i], ARGV[2] .. keys[i]); end; ", Arrays.asList(this.getRawName()), this.prefix, newPrefix, newName);
        final CompletionStage<Void> f = future.thenAccept(r -> this.setName(newName));
        return new CompletableFutureWrapper<Void>(f);
    }
    
    @Override
    public RFuture<Boolean> renamenxAsync(final String newName) {
        final String newPrefix = RedissonObject.suffixName(newName, "");
        final RFuture<Boolean> future = this.commandExecutor.evalWriteAsync(this.getRawName(), StringCodec.INSTANCE, RedisCommands.EVAL_BOOLEAN, "local entries = redis.call('hgetall', KEYS[1]); local keys = {}; for i, v in ipairs(entries) do if i % 2 == 0 then table.insert(keys, v); end;end; local r = redis.call('exists', ARGV[3]);if r == 1 then return 0;end; for i=1, #keys, 1 do local r = redis.call('exists', ARGV[2] .. keys[i]);if r == 1 then return 0;end; end; redis.call('rename', KEYS[1], ARGV[3]); for i=1, #keys, 1 do redis.call('rename', ARGV[1] .. keys[i], ARGV[2] .. keys[i]); end; return 1; ", Arrays.asList(this.getRawName()), this.prefix, newPrefix, newName);
        final CompletionStage<Boolean> f = future.thenApply(value -> {
            if (value) {
                this.setName(newName);
            }
            return value;
        });
        return new CompletableFutureWrapper<Boolean>(f);
    }
    
    public RFuture<Boolean> expireAsync(final long timeToLive, final TimeUnit timeUnit, final String param, final String... keys) {
        return this.commandExecutor.evalWriteAsync(this.getRawName(), LongCodec.INSTANCE, RedisCommands.EVAL_BOOLEAN, "local entries = redis.call('hgetall', KEYS[1]); for i, v in ipairs(entries) do if i % 2 == 0 then local name = ARGV[2] .. v; if ARGV[3] ~= '' then redis.call('pexpire', name, ARGV[1], ARGV[3]); else redis.call('pexpire', name, ARGV[1]); end; end;end; if ARGV[3] ~= '' then return redis.call('pexpire', KEYS[1], ARGV[1], ARGV[3]); end; return redis.call('pexpire', KEYS[1], ARGV[1]); ", Arrays.asList(this.getRawName()), timeUnit.toMillis(timeToLive), this.prefix, param);
    }
    
    @Override
    protected RFuture<Boolean> expireAtAsync(final long timestamp, final String param, final String... keys) {
        return this.commandExecutor.evalWriteAsync(this.getRawName(), LongCodec.INSTANCE, RedisCommands.EVAL_BOOLEAN, "local entries = redis.call('hgetall', KEYS[1]); for i, v in ipairs(entries) do if i % 2 == 0 then local name = ARGV[2] .. v; if ARGV[3] ~= '' then redis.call('pexpireat', name, ARGV[1], ARGV[3]); else redis.call('pexpireat', name, ARGV[1]); end; end;end; if ARGV[3] ~= '' then return redis.call('pexpireat', KEYS[1], ARGV[1], ARGV[3]); end; return redis.call('pexpireat', KEYS[1], ARGV[1]); ", Arrays.asList(this.getRawName()), timestamp, this.prefix, param);
    }
    
    @Override
    public RFuture<Boolean> clearExpireAsync() {
        return this.commandExecutor.evalWriteAsync(this.getRawName(), LongCodec.INSTANCE, RedisCommands.EVAL_BOOLEAN, "local entries = redis.call('hgetall', KEYS[1]); for i, v in ipairs(entries) do if i % 2 == 0 then local name = ARGV[1] .. v; redis.call('persist', name); end;end; return redis.call('persist', KEYS[1]); ", Arrays.asList(this.getRawName()), this.prefix);
    }
    
    @Override
    public RFuture<Integer> keySizeAsync() {
        return this.commandExecutor.readAsync(this.getRawName(), LongCodec.INSTANCE, RedisCommands.HLEN, this.getRawName());
    }
    
    MapScanResult<Object, Object> scanIterator(final RedisClient client, final String startPos) {
        final RFuture<MapScanResult<Object, Object>> f = this.commandExecutor.readAsync(client, this.getRawName(), new CompositeCodec(this.codec, StringCodec.INSTANCE, this.codec), RedisCommands.HSCAN, this.getRawName(), startPos);
        return this.get(f);
    }
    
    abstract Iterator<V> valuesIterator();
    
    abstract RedissonMultiMapIterator<K, V, Map.Entry<K, V>> entryIterator();
    
    @Override
    public int addListener(final ObjectListener listener) {
        if (listener instanceof MapPutListener) {
            return this.addListener("__keyevent@*:hset", (MapPutListener)listener, MapPutListener::onPut);
        }
        if (listener instanceof MapRemoveListener) {
            return this.addListener("__keyevent@*:hdel", (MapRemoveListener)listener, MapRemoveListener::onRemove);
        }
        return super.addListener(listener);
    }
    
    @Override
    public RFuture<Integer> addListenerAsync(final ObjectListener listener) {
        if (listener instanceof MapPutListener) {
            return this.addListenerAsync("__keyevent@*:hset", (MapPutListener)listener, MapPutListener::onPut);
        }
        if (listener instanceof MapRemoveListener) {
            return this.addListenerAsync("__keyevent@*:hdel", (MapRemoveListener)listener, MapRemoveListener::onRemove);
        }
        return super.addListenerAsync(listener);
    }
    
    @Override
    public void removeListener(final int listenerId) {
        this.removeListener(listenerId, "__keyevent@*:hset", "__keyevent@*:hdel");
        super.removeListener(listenerId);
    }
    
    @Override
    public RFuture<Void> removeListenerAsync(final int listenerId) {
        return this.removeListenerAsync(listenerId, "__keyevent@*:hset", "__keyevent@*:hdel");
    }
    
    final class KeySet extends AbstractSet<K>
    {
        @Override
        public Iterator<K> iterator() {
            return (Iterator<K>)new RedissonBaseMapIterator<K>() {
                @Override
                protected K getValue(final Map.Entry<Object, Object> entry) {
                    return (K)entry.getKey();
                }
                
                @Override
                protected Object put(final Map.Entry<Object, Object> entry, final Object value) {
                    return RedissonMultimap.this.put(entry.getKey(), value);
                }
                
                @Override
                protected ScanResult<Map.Entry<Object, Object>> iterator(final RedisClient client, final String nextIterPos) {
                    return RedissonMultimap.this.scanIterator(client, nextIterPos);
                }
                
                @Override
                protected void remove(final Map.Entry<Object, Object> value) {
                    RedissonMultimap.this.fastRemove(value.getKey());
                }
            };
        }
        
        @Override
        public boolean contains(final Object o) {
            return RedissonMultimap.this.containsKey(o);
        }
        
        @Override
        public boolean remove(final Object o) {
            return RedissonMultimap.this.fastRemove(o) == 1L;
        }
        
        @Override
        public int size() {
            return RedissonMultimap.this.keySize();
        }
        
        @Override
        public void clear() {
            RedissonMultimap.this.clear();
        }
    }
    
    final class Values extends AbstractCollection<V>
    {
        @Override
        public Iterator<V> iterator() {
            return RedissonMultimap.this.valuesIterator();
        }
        
        @Override
        public boolean contains(final Object o) {
            return RedissonMultimap.this.containsValue(o);
        }
        
        @Override
        public int size() {
            return RedissonMultimap.this.size();
        }
        
        @Override
        public void clear() {
            RedissonMultimap.this.clear();
        }
    }
    
    final class EntrySet extends AbstractSet<Map.Entry<K, V>>
    {
        @Override
        public Iterator<Map.Entry<K, V>> iterator() {
            return RedissonMultimap.this.entryIterator();
        }
        
        @Override
        public boolean contains(final Object o) {
            if (!(o instanceof Map.Entry)) {
                return false;
            }
            final Map.Entry<?, ?> e = (Map.Entry<?, ?>)o;
            return RedissonMultimap.this.containsEntry(e.getKey(), e.getValue());
        }
        
        @Override
        public boolean remove(final Object o) {
            if (o instanceof Map.Entry) {
                final Map.Entry<?, ?> e = (Map.Entry<?, ?>)o;
                final Object key = e.getKey();
                final Object value = e.getValue();
                return RedissonMultimap.this.remove(key, value);
            }
            return false;
        }
        
        @Override
        public int size() {
            return RedissonMultimap.this.size();
        }
        
        @Override
        public void clear() {
            RedissonMultimap.this.clear();
        }
    }
}
