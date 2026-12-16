// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson;

import java.util.concurrent.TimeUnit;
import ru.elementcraft.commons.__libraries__.org.redisson.misc.CompletableFutureWrapper;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RedissonClient;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.convertor.BooleanReplayConvertor;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.convertor.Convertor;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.convertor.BooleanAmountReplayConvertor;
import ru.elementcraft.commons.__libraries__.org.redisson.api.listener.SetRemoveListener;
import ru.elementcraft.commons.__libraries__.org.redisson.api.listener.SetAddListener;
import ru.elementcraft.commons.__libraries__.org.redisson.api.ObjectListener;
import java.util.function.BiConsumer;
import java.util.Map;
import java.util.Set;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RSet;
import java.util.Iterator;
import io.netty.buffer.ByteBuf;
import java.util.List;
import java.util.Collection;
import java.util.ArrayList;
import java.util.Arrays;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.RedisCommands;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RFuture;
import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.Codec;
import ru.elementcraft.commons.__libraries__.org.redisson.command.CommandAsyncExecutor;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.RedisCommand;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.RedisStrictCommand;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RSetMultimap;

public class RedissonSetMultimap<K, V> extends RedissonMultimap<K, V> implements RSetMultimap<K, V>
{
    private static final RedisStrictCommand<Boolean> SCARD_VALUE;
    private static final RedisCommand<Boolean> SISMEMBER_VALUE;
    
    public RedissonSetMultimap(final CommandAsyncExecutor connectionManager, final String name) {
        super(connectionManager, name);
    }
    
    public RedissonSetMultimap(final Codec codec, final CommandAsyncExecutor connectionManager, final String name) {
        super(codec, connectionManager, name);
    }
    
    @Override
    public RFuture<Integer> sizeAsync() {
        return this.commandExecutor.evalReadAsync(this.getRawName(), this.codec, RedisCommands.EVAL_INTEGER, "local keys = redis.call('hgetall', KEYS[1]); local size = 0; for i, v in ipairs(keys) do if i % 2 == 0 then local name = ARGV[1] .. v; size = size + redis.call('scard', name); end;end; return size; ", Arrays.asList(this.getRawName()), this.prefix);
    }
    
    @Override
    public RFuture<Long> fastRemoveValueAsync(final V... values) {
        final List<Object> args = new ArrayList<Object>(values.length + 1);
        args.add(this.prefix);
        this.encodeMapValues(args, Arrays.asList(values));
        return this.commandExecutor.evalWriteAsync(this.getRawName(), this.codec, RedisCommands.EVAL_INTEGER, "local keys = redis.call('hgetall', KEYS[1]); local size = 0; for i, v in ipairs(keys) do if i % 2 == 0 then local name = ARGV[1] .. v; for j = 2, #ARGV, 1 do size = size + redis.call('srem', name, ARGV[j]); end; if redis.call('exists', name) == 0 then redis.call('hdel', KEYS[1], keys[i-1]); end; end;end; return 0; ", Arrays.asList(this.getRawName()), args.toArray());
    }
    
    @Override
    public RFuture<Boolean> containsKeyAsync(final Object key) {
        final String keyHash = this.keyHash(key);
        final String setName = this.getValuesName(keyHash);
        return this.commandExecutor.readAsync(this.getRawName(), this.codec, RedissonSetMultimap.SCARD_VALUE, setName);
    }
    
    @Override
    public RFuture<Boolean> containsValueAsync(final Object value) {
        final ByteBuf valueState = this.encodeMapValue(value);
        return this.commandExecutor.evalReadAsync(this.getRawName(), this.codec, RedisCommands.EVAL_BOOLEAN, "local keys = redis.call('hgetall', KEYS[1]); for i, v in ipairs(keys) do if i % 2 == 0 then local name = ARGV[2] .. v; if redis.call('sismember', name, ARGV[1]) == 1 then return 1; end;end;end; return 0; ", Arrays.asList(this.getRawName()), valueState, this.prefix);
    }
    
    @Override
    public RFuture<Boolean> containsEntryAsync(final Object key, final Object value) {
        final String keyHash = this.keyHash(key);
        final ByteBuf valueState = this.encodeMapValue(value);
        final String setName = this.getValuesName(keyHash);
        return this.commandExecutor.readAsync(this.getRawName(), this.codec, RedissonSetMultimap.SISMEMBER_VALUE, setName, valueState);
    }
    
    @Override
    public RFuture<Boolean> putAsync(final K key, final V value) {
        final ByteBuf keyState = this.encodeMapKey(key);
        final String keyHash = this.hash(keyState);
        final ByteBuf valueState = this.encodeMapValue(value);
        final String setName = this.getValuesName(keyHash);
        return this.commandExecutor.evalWriteAsync(this.getRawName(), this.codec, RedisCommands.EVAL_BOOLEAN, "redis.call('hsetnx', KEYS[1], ARGV[1], ARGV[2]); return redis.call('sadd', KEYS[2], ARGV[3]); ", Arrays.asList(this.getRawName(), setName), keyState, keyHash, valueState);
    }
    
    @Override
    public RFuture<Boolean> removeAsync(final Object key, final Object value) {
        final ByteBuf keyState = this.encodeMapKey(key);
        final String keyHash = this.hash(keyState);
        final ByteBuf valueState = this.encodeMapValue(value);
        final String setName = this.getValuesName(keyHash);
        return this.commandExecutor.evalWriteAsync(this.getRawName(), this.codec, RedisCommands.EVAL_BOOLEAN, "local res = redis.call('srem', KEYS[2], ARGV[2]); if res == 1 and redis.call('scard', KEYS[2]) == 0 then redis.call('hdel', KEYS[1], ARGV[1]); end; return res; ", Arrays.asList(this.getRawName(), setName), keyState, valueState);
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
        return this.commandExecutor.evalWriteAsync(this.getRawName(), this.codec, RedisCommands.EVAL_BOOLEAN_AMOUNT, "redis.call('hset', KEYS[1], ARGV[1], ARGV[2]); local n = 0; for i=3, #ARGV, 5000 do n = n + redis.call('sadd', KEYS[2], unpack(ARGV, i, math.min(i+4999, table.getn(ARGV)))) end; return n; ", Arrays.asList(this.getRawName(), setName), params.toArray());
    }
    
    @Override
    public RSet<V> get(final K key) {
        final String keyHash = this.keyHash(key);
        final String setName = this.getValuesName(keyHash);
        return new InnerSet(setName, key);
    }
    
    @Override
    public Set<V> getAll(final K key) {
        return (Set)super.getAll(key);
    }
    
    @Override
    public RFuture<Collection<V>> getAllAsync(final K key) {
        final String keyHash = this.keyHash(key);
        final String setName = this.getValuesName(keyHash);
        return this.commandExecutor.readAsync(this.getRawName(), this.codec, RedisCommands.SMEMBERS, setName);
    }
    
    @Override
    public Set<V> removeAll(final Object key) {
        return this.get((RFuture<Set<V>>)this.removeAllAsync(key));
    }
    
    @Override
    public RFuture<Collection<V>> removeAllAsync(final Object key) {
        final ByteBuf keyState = this.encodeMapKey(key);
        final String keyHash = this.hash(keyState);
        final String setName = this.getValuesName(keyHash);
        return this.commandExecutor.evalWriteAsync(this.getRawName(), this.codec, RedisCommands.EVAL_SET, "redis.call('hdel', KEYS[1], ARGV[1]); local members = redis.call('smembers', KEYS[2]); redis.call('del', KEYS[2]); return members; ", Arrays.asList(this.getRawName(), setName), keyState);
    }
    
    @Override
    public Set<Map.Entry<K, V>> entries() {
        return (Set)super.entries();
    }
    
    @Override
    public Set<V> replaceValues(final K key, final Iterable<? extends V> values) {
        return this.get((RFuture<Set<V>>)this.replaceValuesAsync(key, values));
    }
    
    @Override
    public void fastReplaceValues(final K key, final Iterable<? extends V> values) {
        this.get(this.fastReplaceValuesAsync(key, values));
    }
    
    @Override
    Iterator<V> valuesIterator() {
        return new RedissonSetMultimapIterator<K, V, V>(this, this.commandExecutor, this.codec) {
            @Override
            V getValue(final V entry) {
                return entry;
            }
        };
    }
    
    @Override
    RedissonSetMultimapIterator<K, V, Map.Entry<K, V>> entryIterator() {
        return new RedissonSetMultimapIterator<K, V, Map.Entry<K, V>>(this, this.commandExecutor, this.codec);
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
        return this.commandExecutor.evalWriteAsync(this.getRawName(), this.codec, RedisCommands.EVAL_SET, "redis.call('hset', KEYS[1], ARGV[1], ARGV[2]); local members = redis.call('smembers', KEYS[2]); redis.call('del', KEYS[2]); if #ARGV > 2 then for i=3, #ARGV, 5000 do redis.call('sadd', KEYS[2], unpack(ARGV, i, math.min(i+4999, table.getn(ARGV)))) end; end; return members; ", Arrays.asList(this.getRawName(), setName), params.toArray());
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
        return this.commandExecutor.evalWriteAsync(this.getRawName(), this.codec, RedisCommands.EVAL_VOID, "redis.call('hset', KEYS[1], ARGV[1], ARGV[2]); redis.call('del', KEYS[2]); if #ARGV > 2 then for i=3, #ARGV, 5000 do redis.call('sadd', KEYS[2], unpack(ARGV, i, math.min(i+4999, table.getn(ARGV)))) end; end; ", Arrays.asList(this.getRawName(), setName), params.toArray());
    }
    
    @Override
    protected <T extends ObjectListener> int addListener(final String name, final T listener, final BiConsumer<T, String> consumer) {
        if (listener instanceof SetAddListener || listener instanceof SetRemoveListener) {
            final String prefix = this.getValuesName("");
            return this.addListener(name, listener, consumer, m -> m.startsWith(prefix));
        }
        return super.addListener(name, listener, consumer);
    }
    
    @Override
    protected <T extends ObjectListener> RFuture<Integer> addListenerAsync(final String name, final T listener, final BiConsumer<T, String> consumer) {
        if (listener instanceof SetAddListener || listener instanceof SetRemoveListener) {
            final String prefix = this.getValuesName("");
            return this.addListenerAsync(name, listener, consumer, m -> m.startsWith(prefix));
        }
        return super.addListenerAsync(name, listener, consumer);
    }
    
    @Override
    public int addListener(final ObjectListener listener) {
        if (listener instanceof SetAddListener) {
            return this.addListener("__keyevent@*:sadd", (SetAddListener)listener, SetAddListener::onAdd);
        }
        if (listener instanceof SetRemoveListener) {
            return this.addListener("__keyevent@*:srem", (SetRemoveListener)listener, SetRemoveListener::onRemove);
        }
        return super.addListener(listener);
    }
    
    @Override
    public RFuture<Integer> addListenerAsync(final ObjectListener listener) {
        if (listener instanceof SetAddListener) {
            return this.addListenerAsync("__keyevent@*:sadd", (SetAddListener)listener, SetAddListener::onAdd);
        }
        if (listener instanceof SetRemoveListener) {
            return this.addListenerAsync("__keyevent@*:srem", (SetRemoveListener)listener, SetRemoveListener::onRemove);
        }
        return super.addListenerAsync(listener);
    }
    
    @Override
    public void removeListener(final int listenerId) {
        this.removeListener(listenerId, "__keyevent@*:sadd", "__keyevent@*:srem");
        super.removeListener(listenerId);
    }
    
    @Override
    public RFuture<Void> removeListenerAsync(final int listenerId) {
        return this.removeListenerAsync(listenerId, "__keyevent@*:sadd", "__keyevent@*:srem");
    }
    
    static {
        SCARD_VALUE = new RedisStrictCommand<Boolean>("SCARD", new BooleanAmountReplayConvertor());
        SISMEMBER_VALUE = new RedisCommand<Boolean>("SISMEMBER", new BooleanReplayConvertor());
    }
    
    protected class InnerSet extends RedissonSet<V>
    {
        private final String setName;
        private final K key;
        
        public InnerSet(final String setName, final K key) {
            super(RedissonSetMultimap.this.codec, RedissonSetMultimap.this.commandExecutor, setName, null);
            this.setName = setName;
            this.key = key;
        }
        
        @Override
        public RFuture<Boolean> addAsync(final V value) {
            return RedissonSetMultimap.this.putAsync(this.key, value);
        }
        
        @Override
        public RFuture<Boolean> addAllAsync(final Collection<? extends V> c) {
            return RedissonSetMultimap.this.putAllAsync(this.key, c);
        }
        
        @Override
        public RFuture<Boolean> removeAsync(final Object value) {
            return RedissonSetMultimap.this.removeAsync(this.key, value);
        }
        
        @Override
        public RFuture<Boolean> removeAllAsync(final Collection<?> c) {
            if (c.isEmpty()) {
                return new CompletableFutureWrapper<Boolean>(false);
            }
            final List<Object> args = new ArrayList<Object>(c.size() + 1);
            args.add(this.encodeMapKey(this.key));
            this.encode(args, c);
            return this.commandExecutor.evalWriteAsync(RedissonSetMultimap.this.getRawName(), this.codec, RedisCommands.EVAL_BOOLEAN_AMOUNT, "local count = 0;for i=2, #ARGV, 5000 do count = count + redis.call('srem', KEYS[2], unpack(ARGV, i, math.min(i+4999, table.getn(ARGV)))) end; if count > 0 then if redis.call('scard', KEYS[2]) == 0 then redis.call('hdel', KEYS[1], ARGV[1]); end; return 1;end;return 0; ", Arrays.asList(RedissonSetMultimap.this.getRawName(), this.setName), args.toArray());
        }
        
        @Override
        public RFuture<Boolean> deleteAsync() {
            final ByteBuf keyState = this.encodeMapKey(this.key);
            return RedissonSetMultimap.this.fastRemoveAsync(Arrays.asList(keyState), Arrays.asList(RedissonSetMultimap.this.getRawName(), this.setName), RedisCommands.EVAL_BOOLEAN_AMOUNT);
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
