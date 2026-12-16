// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson;

import java.util.concurrent.TimeUnit;
import ru.elementcraft.commons.__libraries__.org.redisson.misc.CompletableFutureWrapper;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RedissonClient;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.convertor.Convertor;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.convertor.BooleanAmountReplayConvertor;
import ru.elementcraft.commons.__libraries__.org.redisson.api.listener.ListRemoveListener;
import ru.elementcraft.commons.__libraries__.org.redisson.api.listener.ListAddListener;
import ru.elementcraft.commons.__libraries__.org.redisson.api.ObjectListener;
import java.util.function.BiConsumer;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RList;
import java.util.Iterator;
import java.util.Collections;
import io.netty.buffer.ByteBuf;
import java.util.List;
import java.util.Collection;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.RedisCommand;
import java.util.Arrays;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.RedisCommands;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RFuture;
import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.Codec;
import ru.elementcraft.commons.__libraries__.org.redisson.command.CommandAsyncExecutor;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.RedisStrictCommand;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RListMultimap;

public class RedissonListMultimap<K, V> extends RedissonMultimap<K, V> implements RListMultimap<K, V>
{
    private static final RedisStrictCommand<Boolean> LLEN_VALUE;
    
    public RedissonListMultimap(final CommandAsyncExecutor connectionManager, final String name) {
        super(connectionManager, name);
    }
    
    public RedissonListMultimap(final Codec codec, final CommandAsyncExecutor connectionManager, final String name) {
        super(codec, connectionManager, name);
    }
    
    @Override
    public RFuture<Integer> sizeAsync() {
        return this.commandExecutor.evalReadAsync(this.getRawName(), this.codec, RedisCommands.EVAL_INTEGER, "local keys = redis.call('hgetall', KEYS[1]); local size = 0; for i, v in ipairs(keys) do if i % 2 == 0 then local name = ARGV[1] .. v; size = size + redis.call('llen', name); end;end; return size; ", Arrays.asList(this.getRawName()), this.prefix);
    }
    
    @Override
    public RFuture<Long> fastRemoveValueAsync(final V... values) {
        final List<Object> args = new ArrayList<Object>(values.length + 1);
        args.add(this.prefix);
        this.encodeMapValues(args, Arrays.asList(values));
        return this.commandExecutor.evalWriteAsync(this.getRawName(), this.codec, RedisCommands.EVAL_INTEGER, "local keys = redis.call('hgetall', KEYS[1]); local size = 0; for i, v in ipairs(keys) do if i % 2 == 0 then local name = ARGV[1] .. v; for j = 2, #ARGV, 1 do size = size + redis.call('lrem', name, 1, ARGV[j]); end; end;end; return size; ", Arrays.asList(this.getRawName()), args.toArray());
    }
    
    @Override
    public RFuture<Boolean> containsKeyAsync(final Object key) {
        final String keyHash = this.keyHash(key);
        final String setName = this.getValuesName(keyHash);
        return this.commandExecutor.readAsync(this.getRawName(), this.codec, RedissonListMultimap.LLEN_VALUE, setName);
    }
    
    @Override
    public RFuture<Boolean> containsValueAsync(final Object value) {
        final ByteBuf valueState = this.encodeMapValue(value);
        return this.commandExecutor.evalReadAsync(this.getRawName(), this.codec, RedisCommands.EVAL_BOOLEAN, "local keys = redis.call('hgetall', KEYS[1]); for i, v in ipairs(keys) do if i % 2 == 0 then local name = ARGV[2] .. v; local items = redis.call('lrange', name, 0, -1) for i=1,#items do if items[i] == ARGV[1] then return 1; end; end; end;end; return 0; ", Arrays.asList(this.getRawName()), valueState, this.prefix);
    }
    
    @Override
    public boolean containsEntry(final Object key, final Object value) {
        return this.get(this.containsEntryAsync(key, value));
    }
    
    @Override
    public RFuture<Boolean> containsEntryAsync(final Object key, final Object value) {
        final ByteBuf valueState = this.encodeMapValue(value);
        final String keyHash = this.keyHash(key);
        final String setName = this.getValuesName(keyHash);
        return this.commandExecutor.evalReadAsync(this.getRawName(), this.codec, RedisCommands.EVAL_BOOLEAN, "local items = redis.call('lrange', KEYS[1], 0, -1) for i=1,#items do if items[i] == ARGV[1] then return 1; end; end; return 0; ", (List<Object>)Collections.singletonList(setName), valueState);
    }
    
    @Override
    public boolean put(final K key, final V value) {
        return this.get(this.putAsync(key, value));
    }
    
    @Override
    public RFuture<Boolean> putAsync(final K key, final V value) {
        final ByteBuf keyState = this.encodeMapKey(key);
        final String keyHash = this.hash(keyState);
        final ByteBuf valueState = this.encodeMapValue(value);
        final String setName = this.getValuesName(keyHash);
        return this.commandExecutor.evalWriteNoRetryAsync(this.getRawName(), this.codec, RedisCommands.EVAL_BOOLEAN, "redis.call('hsetnx', KEYS[1], ARGV[1], ARGV[2]); redis.call('rpush', KEYS[2], ARGV[3]); return 1; ", Arrays.asList(this.getRawName(), setName), keyState, keyHash, valueState);
    }
    
    @Override
    public RFuture<Boolean> removeAsync(final Object key, final Object value) {
        final ByteBuf keyState = this.encodeMapKey(key);
        final String keyHash = this.hash(keyState);
        final ByteBuf valueState = this.encodeMapValue(value);
        final String setName = this.getValuesName(keyHash);
        return this.commandExecutor.evalWriteAsync(this.getRawName(), this.codec, RedisCommands.EVAL_BOOLEAN, "local res = redis.call('lrem', KEYS[2], 1, ARGV[2]); if res == 1 and redis.call('llen', KEYS[2]) == 0 then redis.call('hdel', KEYS[1], ARGV[1]); end; return res; ", Arrays.asList(this.getRawName(), setName), keyState, valueState);
    }
    
    @Override
    public RFuture<Boolean> putAllAsync(final K key, final Iterable<? extends V> values) {
        final List<Object> params = new ArrayList<Object>();
        final ByteBuf keyState = this.encodeMapKey(key);
        params.add(keyState);
        final String keyHash = this.hash(keyState);
        params.add(keyHash);
        for (final Object value : values) {
            final ByteBuf valueState = this.encodeMapValue(value);
            params.add(valueState);
        }
        final String setName = this.getValuesName(keyHash);
        return this.commandExecutor.evalWriteNoRetryAsync(this.getRawName(), this.codec, RedisCommands.EVAL_BOOLEAN_AMOUNT, "redis.call('hset', KEYS[1], ARGV[1], ARGV[2]); local n = 0; for i=3, #ARGV, 5000 do n = n + redis.call('rpush', KEYS[2], unpack(ARGV, i, math.min(i+4999, table.getn(ARGV)))) end; return n; ", Arrays.asList(this.getRawName(), setName), params.toArray());
    }
    
    @Override
    public RList<V> get(final K key) {
        final String keyHash = this.keyHash(key);
        final String setName = this.getValuesName(keyHash);
        return new InnerList(setName, key);
    }
    
    @Override
    public List<V> getAll(final K key) {
        return this.get((RFuture<List<V>>)this.getAllAsync(key));
    }
    
    @Override
    public RFuture<Collection<V>> getAllAsync(final K key) {
        final String keyHash = this.keyHash(key);
        final String setName = this.getValuesName(keyHash);
        return this.commandExecutor.readAsync(this.getRawName(), this.codec, RedisCommands.LRANGE, setName, 0, -1);
    }
    
    @Override
    public List<V> removeAll(final Object key) {
        return this.get((RFuture<List<V>>)this.removeAllAsync(key));
    }
    
    @Override
    public RFuture<Collection<V>> removeAllAsync(final Object key) {
        final ByteBuf keyState = this.encodeMapKey(key);
        final String keyHash = this.hash(keyState);
        final String setName = this.getValuesName(keyHash);
        return this.commandExecutor.evalWriteAsync(this.getRawName(), this.codec, RedisCommands.EVAL_LIST, "redis.call('hdel', KEYS[1], ARGV[1]); local members = redis.call('lrange', KEYS[2], 0, -1); redis.call('del', KEYS[2]); return members; ", Arrays.asList(this.getRawName(), setName), keyState);
    }
    
    @Override
    public List<V> replaceValues(final K key, final Iterable<? extends V> values) {
        return this.get((RFuture<List<V>>)this.replaceValuesAsync(key, values));
    }
    
    @Override
    public void fastReplaceValues(final K key, final Iterable<? extends V> values) {
        this.get(this.fastReplaceValuesAsync(key, values));
    }
    
    @Override
    public RFuture<Collection<V>> replaceValuesAsync(final K key, final Iterable<? extends V> values) {
        final List<Object> params = new ArrayList<Object>();
        final ByteBuf keyState = this.encodeMapKey(key);
        params.add(keyState);
        final String keyHash = this.hash(keyState);
        params.add(keyHash);
        for (final Object value : values) {
            final ByteBuf valueState = this.encodeMapValue(value);
            params.add(valueState);
        }
        final String setName = this.getValuesName(keyHash);
        return this.commandExecutor.evalWriteNoRetryAsync(this.getRawName(), this.codec, RedisCommands.EVAL_LIST, "redis.call('hset', KEYS[1], ARGV[1], ARGV[2]); local members = redis.call('lrange', KEYS[2], 0, -1); redis.call('del', KEYS[2]); if #ARGV > 2 then for i=3, #ARGV, 5000 do redis.call('rpush', KEYS[2], unpack(ARGV, i, math.min(i+4999, table.getn(ARGV)))) end; end; return members; ", Arrays.asList(this.getRawName(), setName), params.toArray());
    }
    
    @Override
    public RFuture<Void> fastReplaceValuesAsync(final K key, final Iterable<? extends V> values) {
        final List<Object> params = new ArrayList<Object>();
        final ByteBuf keyState = this.encodeMapKey(key);
        params.add(keyState);
        final String keyHash = this.hash(keyState);
        params.add(keyHash);
        for (final Object value : values) {
            final ByteBuf valueState = this.encodeMapValue(value);
            params.add(valueState);
        }
        final String setName = this.getValuesName(keyHash);
        return this.commandExecutor.evalWriteNoRetryAsync(this.getRawName(), this.codec, RedisCommands.EVAL_VOID, "redis.call('hset', KEYS[1], ARGV[1], ARGV[2]); redis.call('del', KEYS[2]); if #ARGV > 2 then for i=3, #ARGV, 5000 do redis.call('rpush', KEYS[2], unpack(ARGV, i, math.min(i+4999, table.getn(ARGV)))) end; end; ", Arrays.asList(this.getRawName(), setName), params.toArray());
    }
    
    @Override
    Iterator<V> valuesIterator() {
        return new RedissonListMultimapIterator<K, V, V>(this, this.commandExecutor, this.codec) {
            @Override
            V getValue(final V entry) {
                return entry;
            }
        };
    }
    
    @Override
    RedissonMultiMapIterator<K, V, Map.Entry<K, V>> entryIterator() {
        return new RedissonListMultimapIterator<K, V, Map.Entry<K, V>>(this, this.commandExecutor, this.codec);
    }
    
    @Override
    protected <T extends ObjectListener> int addListener(final String name, final T listener, final BiConsumer<T, String> consumer) {
        if (listener instanceof ListAddListener || listener instanceof ListRemoveListener) {
            final String prefix = this.getValuesName("");
            return this.addListener(name, listener, consumer, m -> m.startsWith(prefix));
        }
        return super.addListener(name, listener, consumer);
    }
    
    @Override
    protected <T extends ObjectListener> RFuture<Integer> addListenerAsync(final String name, final T listener, final BiConsumer<T, String> consumer) {
        if (listener instanceof ListAddListener || listener instanceof ListRemoveListener) {
            final String prefix = this.getValuesName("");
            return this.addListenerAsync(name, listener, consumer, m -> m.startsWith(prefix));
        }
        return super.addListenerAsync(name, listener, consumer);
    }
    
    @Override
    public int addListener(final ObjectListener listener) {
        if (listener instanceof ListAddListener) {
            return this.addListener("__keyevent@*:rpush", (ListAddListener)listener, ListAddListener::onListAdd);
        }
        if (listener instanceof ListRemoveListener) {
            return this.addListener("__keyevent@*:lrem", (ListRemoveListener)listener, ListRemoveListener::onListRemove);
        }
        return super.addListener(listener);
    }
    
    @Override
    public RFuture<Integer> addListenerAsync(final ObjectListener listener) {
        if (listener instanceof ListAddListener) {
            return this.addListenerAsync("__keyevent@*:rpush", (ListAddListener)listener, ListAddListener::onListAdd);
        }
        if (listener instanceof ListRemoveListener) {
            return this.addListenerAsync("__keyevent@*:lrem", (ListRemoveListener)listener, ListRemoveListener::onListRemove);
        }
        return super.addListenerAsync(listener);
    }
    
    @Override
    public void removeListener(final int listenerId) {
        this.removeListener(listenerId, "__keyevent@*:rpush", "__keyevent@*:lrem");
        super.removeListener(listenerId);
    }
    
    @Override
    public RFuture<Void> removeListenerAsync(final int listenerId) {
        return this.removeListenerAsync(listenerId, "__keyevent@*:rpush", "__keyevent@*:lrem");
    }
    
    static {
        LLEN_VALUE = new RedisStrictCommand<Boolean>("LLEN", new BooleanAmountReplayConvertor());
    }
    
    protected class InnerList extends RedissonList<V>
    {
        private final String setName;
        private final K key;
        
        public InnerList(final String setName, final K key) {
            super(RedissonListMultimap.this.codec, RedissonListMultimap.this.commandExecutor, setName, null);
            this.setName = setName;
            this.key = key;
        }
        
        @Override
        public RFuture<Boolean> addAsync(final V value) {
            return RedissonListMultimap.this.putAsync(this.key, value);
        }
        
        @Override
        public RFuture<Boolean> addAllAsync(final Collection<? extends V> c) {
            return RedissonListMultimap.this.putAllAsync(this.key, c);
        }
        
        @Override
        public RFuture<Boolean> removeAsync(final Object value) {
            return RedissonListMultimap.this.removeAsync(this.key, value);
        }
        
        @Override
        public RFuture<Boolean> removeAllAsync(final Collection<?> c) {
            if (c.isEmpty()) {
                return new CompletableFutureWrapper<Boolean>(false);
            }
            final List<Object> args = new ArrayList<Object>(c.size() + 1);
            args.add(this.encodeMapKey(this.key));
            this.encode(args, c);
            return this.commandExecutor.evalWriteAsync(RedissonListMultimap.this.getRawName(), this.codec, RedisCommands.EVAL_BOOLEAN, "local v = 0 for i = 2, #ARGV, 1 do if redis.call('lrem', KEYS[2], 0, ARGV[i]) == 1 then v = 1; end end if v == 1 and redis.call('exists', KEYS[2]) == 0 then redis.call('hdel', KEYS[1], ARGV[1]); end return v", Arrays.asList(RedissonListMultimap.this.getRawName(), this.setName), args.toArray());
        }
        
        @Override
        public RFuture<Boolean> deleteAsync() {
            final ByteBuf keyState = this.encodeMapKey(this.key);
            return RedissonListMultimap.this.fastRemoveAsync(Arrays.asList(keyState), Arrays.asList(RedissonListMultimap.this.getRawName(), this.setName), RedisCommands.EVAL_BOOLEAN_AMOUNT);
        }
        
        @Override
        public RFuture<Boolean> clearExpireAsync() {
            throw new UnsupportedOperationException("This operation is not supported for SetMultimap values Set");
        }
        
        public RFuture<Boolean> expireAsync(final long timeToLive, final TimeUnit timeUnit, final String param, final String... keys) {
            throw new UnsupportedOperationException("This operation is not supported for SetMultimap values Set");
        }
        
        @Override
        protected RFuture<Boolean> expireAtAsync(final long timestamp, final String param, final String... keys) {
            throw new UnsupportedOperationException("This operation is not supported for SetMultimap values Set");
        }
        
        @Override
        public RFuture<Long> remainTimeToLiveAsync() {
            throw new UnsupportedOperationException("This operation is not supported for SetMultimap values Set");
        }
        
        @Override
        public RFuture<Void> renameAsync(final String newName) {
            throw new UnsupportedOperationException("This operation is not supported for SetMultimap values Set");
        }
        
        @Override
        public RFuture<Boolean> renamenxAsync(final String newName) {
            throw new UnsupportedOperationException("This operation is not supported for SetMultimap values Set");
        }
    }
}
