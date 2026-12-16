// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson;

import java.time.Instant;
import java.util.Date;
import java.util.concurrent.CompletableFuture;
import ru.elementcraft.commons.__libraries__.org.redisson.api.listener.TrackingListener;
import ru.elementcraft.commons.__libraries__.org.redisson.api.listener.SetRemoveListener;
import ru.elementcraft.commons.__libraries__.org.redisson.api.listener.SetAddListener;
import ru.elementcraft.commons.__libraries__.org.redisson.api.ObjectListener;
import java.util.Map;
import java.time.Duration;
import ru.elementcraft.commons.__libraries__.org.redisson.api.SortOrder;
import io.netty.util.ReferenceCountUtil;
import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.IntegerCodec;
import java.util.LinkedList;
import java.util.stream.Stream;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RReadWriteLock;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RLock;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RCountDownLatch;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RSemaphore;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RPermitExpirableSemaphore;
import java.util.Collections;
import ru.elementcraft.commons.__libraries__.org.redisson.misc.CompletableFutureWrapper;
import java.util.Collection;
import io.netty.buffer.ByteBuf;
import java.util.concurrent.TimeUnit;
import java.util.Set;
import ru.elementcraft.commons.__libraries__.org.redisson.iterator.RedissonBaseIterator;
import java.util.Iterator;
import java.util.List;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.org.redisson.client.RedisClient;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.RedisCommand;
import java.util.Arrays;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.RedisCommands;
import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.LongCodec;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RFuture;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RObject;
import ru.elementcraft.commons.__libraries__.org.redisson.mapreduce.RedissonCollectionMapReduce;
import ru.elementcraft.commons.__libraries__.org.redisson.api.mapreduce.RCollectionMapReduce;
import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.Codec;
import ru.elementcraft.commons.__libraries__.org.redisson.command.CommandAsyncExecutor;
import ru.elementcraft.commons.__libraries__.org.redisson.eviction.EvictionScheduler;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RedissonClient;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RSetCache;

public class RedissonSetCache<V> extends RedissonExpirable implements RSetCache<V>, ScanIterator
{
    final RedissonClient redisson;
    final EvictionScheduler evictionScheduler;
    
    public RedissonSetCache(final EvictionScheduler evictionScheduler, final CommandAsyncExecutor commandExecutor, final String name, final RedissonClient redisson) {
        super(commandExecutor, name);
        if (evictionScheduler != null) {
            evictionScheduler.schedule(this.getRawName(), 0L);
        }
        this.evictionScheduler = evictionScheduler;
        this.redisson = redisson;
    }
    
    public RedissonSetCache(final Codec codec, final EvictionScheduler evictionScheduler, final CommandAsyncExecutor commandExecutor, final String name, final RedissonClient redisson) {
        super(codec, commandExecutor, name);
        if (evictionScheduler != null) {
            evictionScheduler.schedule(this.getRawName(), 0L);
        }
        this.evictionScheduler = evictionScheduler;
        this.redisson = redisson;
    }
    
    @Override
    public <KOut, VOut> RCollectionMapReduce<V, KOut, VOut> mapReduce() {
        return new RedissonCollectionMapReduce<V, KOut, VOut>(this, this.redisson, this.commandExecutor);
    }
    
    @Override
    public int size() {
        return this.get(this.sizeAsync());
    }
    
    @Override
    public RFuture<Integer> sizeAsync() {
        return this.commandExecutor.evalReadAsync(this.getRawName(), LongCodec.INSTANCE, RedisCommands.EVAL_INTEGER, "local values = redis.call('zrangebyscore', KEYS[1], ARGV[1], ARGV[2]);return #values;", Arrays.asList(this.getRawName()), System.currentTimeMillis(), 92233720368547758L);
    }
    
    @Override
    public boolean isEmpty() {
        return this.size() == 0;
    }
    
    @Override
    public boolean contains(final Object o) {
        return this.get(this.containsAsync(o));
    }
    
    @Override
    public RFuture<Boolean> containsAsync(final Object o) {
        final String name = this.getRawName(o);
        return this.commandExecutor.evalReadAsync(name, this.codec, RedisCommands.EVAL_BOOLEAN, "local expireDateScore = redis.call('zscore', KEYS[1], ARGV[2]); if expireDateScore ~= false then if tonumber(expireDateScore) <= tonumber(ARGV[1]) then return 0;end;return 1;end; return 0;", Arrays.asList(name), System.currentTimeMillis(), this.encode(o));
    }
    
    @Override
    public ScanResult<Object> scanIterator(final String name, final RedisClient client, final String startPos, final String pattern, final int count) {
        final RFuture<ScanResult<Object>> f = this.scanIteratorAsync(name, client, startPos, pattern, count);
        return this.get(f);
    }
    
    @Override
    public RFuture<ScanResult<Object>> scanIteratorAsync(final String name, final RedisClient client, final String startPos, final String pattern, final int count) {
        final List<Object> params = new ArrayList<Object>();
        params.add(startPos);
        params.add(System.currentTimeMillis());
        if (pattern != null) {
            params.add(pattern);
        }
        params.add(count);
        return this.commandExecutor.evalReadAsync(client, name, this.codec, RedisCommands.EVAL_SCAN, "local result = {}; local res; if (#ARGV == 4) then  res = redis.call('zscan', KEYS[1], ARGV[1], 'match', ARGV[3], 'count', ARGV[4]); else  res = redis.call('zscan', KEYS[1], ARGV[1], 'count', ARGV[3]); end;for i, value in ipairs(res[2]) do if i % 2 == 0 then local expireDate = value; if tonumber(expireDate) > tonumber(ARGV[2]) then table.insert(result, res[2][i-1]); end; end;end;return {res[1], result};", Arrays.asList(name), params.toArray());
    }
    
    @Override
    public Iterator<V> iterator(final int count) {
        return this.iterator(null, count);
    }
    
    @Override
    public Iterator<V> iterator(final String pattern) {
        return this.iterator(pattern, 10);
    }
    
    @Override
    public Iterator<V> iterator(final String pattern, final int count) {
        return (Iterator<V>)new RedissonBaseIterator<V>() {
            @Override
            protected ScanResult<Object> iterator(final RedisClient client, final String nextIterPos) {
                return RedissonSetCache.this.scanIterator(RedissonSetCache.this.getRawName(), client, nextIterPos, pattern, count);
            }
            
            @Override
            protected void remove(final Object value) {
                RedissonSetCache.this.remove(value);
            }
        };
    }
    
    @Override
    public Iterator<V> iterator() {
        return this.iterator(null);
    }
    
    @Override
    public Set<V> readAll() {
        return this.get(this.readAllAsync());
    }
    
    @Override
    public RFuture<Set<V>> readAllAsync() {
        return this.commandExecutor.readAsync(this.getRawName(), this.codec, RedisCommands.ZRANGEBYSCORE, this.getRawName(), System.currentTimeMillis(), 92233720368547758L);
    }
    
    @Override
    public Object[] toArray() {
        final Set<V> res = this.get(this.readAllAsync());
        return res.toArray();
    }
    
    @Override
    public <T> T[] toArray(final T[] a) {
        final Set<V> res = this.get(this.readAllAsync());
        return res.toArray(a);
    }
    
    @Override
    public boolean add(final V e) {
        return this.get(this.addAsync(e));
    }
    
    @Override
    public boolean add(final V value, final long ttl, final TimeUnit unit) {
        return this.get(this.addAsync(value, ttl, unit));
    }
    
    @Override
    public RFuture<Boolean> addAsync(final V value, final long ttl, final TimeUnit unit) {
        if (ttl < 0L) {
            throw new IllegalArgumentException("TTL can't be negative");
        }
        if (ttl == 0L) {
            return this.addAsync(value);
        }
        if (unit == null) {
            throw new NullPointerException("TimeUnit param can't be null");
        }
        final ByteBuf objectState = this.encode(value);
        final long timeoutDate = System.currentTimeMillis() + unit.toMillis(ttl);
        final String name = this.getRawName(value);
        return this.commandExecutor.evalWriteAsync(name, this.codec, RedisCommands.EVAL_BOOLEAN, "local expireDateScore = redis.call('zscore', KEYS[1], ARGV[3]); redis.call('zadd', KEYS[1], ARGV[2], ARGV[3]); if expireDateScore ~= false and tonumber(expireDateScore) > tonumber(ARGV[1]) then return 0;end; return 1; ", Arrays.asList(name), System.currentTimeMillis(), timeoutDate, objectState);
    }
    
    @Override
    public boolean tryAdd(final V... values) {
        return this.get(this.tryAddAsync(values));
    }
    
    @Override
    public RFuture<Boolean> tryAddAsync(final V... values) {
        return this.tryAddAsync(92233720368547758L - System.currentTimeMillis(), TimeUnit.MILLISECONDS, values);
    }
    
    @Override
    public boolean tryAdd(final long ttl, final TimeUnit unit, final V... values) {
        return this.get(this.tryAddAsync(ttl, unit, values));
    }
    
    @Override
    public RFuture<Boolean> tryAddAsync(final long ttl, final TimeUnit unit, final V... values) {
        long timeoutDate = System.currentTimeMillis() + unit.toMillis(ttl);
        if (ttl == 0L) {
            timeoutDate = 92233720368547758L - System.currentTimeMillis();
        }
        final List<Object> params = new ArrayList<Object>();
        params.add(System.currentTimeMillis());
        params.add(timeoutDate);
        params.addAll(this.encode(Arrays.asList(values)));
        return this.commandExecutor.evalWriteAsync(this.getRawName(), this.codec, RedisCommands.EVAL_BOOLEAN, "for i, v in ipairs(ARGV) do local expireDateScore = redis.call('zscore', KEYS[1], v); if expireDateScore ~= false and tonumber(expireDateScore) > tonumber(ARGV[1]) then return 0; end; end; for i=3, #ARGV, 1 do redis.call('zadd', KEYS[1], ARGV[2], ARGV[i]); end; return 1; ", Arrays.asList(this.getRawName()), params.toArray());
    }
    
    @Override
    public RFuture<Boolean> addAsync(final V value) {
        return this.addAsync(value, 92233720368547758L - System.currentTimeMillis(), TimeUnit.MILLISECONDS);
    }
    
    @Override
    public RFuture<Boolean> removeAsync(final Object o) {
        final String name = this.getRawName(o);
        return this.commandExecutor.writeAsync(name, this.codec, RedisCommands.ZREM, name, this.encode(o));
    }
    
    @Override
    public boolean remove(final Object value) {
        return this.get(this.removeAsync(value));
    }
    
    @Override
    public boolean containsAll(final Collection<?> c) {
        return this.get(this.containsAllAsync(c));
    }
    
    @Override
    public RFuture<Boolean> containsAllAsync(final Collection<?> c) {
        if (c.isEmpty()) {
            return new CompletableFutureWrapper<Boolean>(true);
        }
        final List<Object> params = new ArrayList<Object>(c.size() + 1);
        params.add(System.currentTimeMillis());
        this.encode(params, c);
        return this.commandExecutor.evalReadAsync(this.getRawName(), this.codec, RedisCommands.EVAL_BOOLEAN, "for j = 2, #ARGV, 1 do local expireDateScore = redis.call('zscore', KEYS[1], ARGV[j]) if expireDateScore ~= false then if tonumber(expireDateScore) <= tonumber(ARGV[1]) then return 0;end; else return 0;end; end; return 1; ", (List<Object>)Collections.singletonList(this.getRawName()), params.toArray());
    }
    
    @Override
    public boolean addAll(final Collection<? extends V> c) {
        return this.get(this.addAllAsync(c));
    }
    
    @Override
    public RFuture<Boolean> addAllAsync(final Collection<? extends V> c) {
        if (c.isEmpty()) {
            return new CompletableFutureWrapper<Boolean>(false);
        }
        final long score = 92233720368547758L - System.currentTimeMillis();
        final List<Object> params = new ArrayList<Object>(c.size() * 2 + 1);
        params.add(this.getRawName());
        for (final V value : c) {
            final ByteBuf objectState = this.encode(value);
            params.add(score);
            params.add(objectState);
        }
        return this.commandExecutor.writeAsync(this.getRawName(), this.codec, RedisCommands.ZADD_BOOL_RAW, params.toArray());
    }
    
    @Override
    public boolean retainAll(final Collection<?> c) {
        return this.get(this.retainAllAsync(c));
    }
    
    @Override
    public RFuture<Boolean> retainAllAsync(final Collection<?> c) {
        if (c.isEmpty()) {
            return this.deleteAsync();
        }
        final long score = 92233720368547758L - System.currentTimeMillis();
        final List<Object> params = new ArrayList<Object>(c.size() * 2);
        for (final Object object : c) {
            params.add(score);
            this.encode(params, object);
        }
        return this.commandExecutor.evalWriteAsync(this.getRawName(), this.codec, RedisCommands.EVAL_BOOLEAN, "redis.call('zadd', KEYS[2], unpack(ARGV)); local prevSize = redis.call('zcard', KEYS[1]); local size = redis.call('zinterstore', KEYS[1], #ARGV/2, KEYS[1], KEYS[2], 'aggregate', 'min');redis.call('del', KEYS[2]); return size ~= prevSize and 1 or 0; ", Arrays.asList(this.getRawName(), "redisson_temp__{" + this.getRawName() + "}"), params.toArray());
    }
    
    @Override
    public RFuture<Boolean> removeAllAsync(final Collection<?> c) {
        if (c.isEmpty()) {
            return new CompletableFutureWrapper<Boolean>(false);
        }
        final List<Object> params = new ArrayList<Object>(c.size() + 1);
        params.add(this.getRawName());
        this.encode(params, c);
        return this.commandExecutor.writeAsync(this.getRawName(), this.codec, RedisCommands.ZREM, params.toArray());
    }
    
    @Override
    public boolean removeAll(final Collection<?> c) {
        return this.get(this.removeAllAsync(c));
    }
    
    @Override
    public void clear() {
        this.delete();
    }
    
    @Override
    public RPermitExpirableSemaphore getPermitExpirableSemaphore(final V value) {
        final String lockName = this.getLockByValue(value, "permitexpirablesemaphore");
        return new RedissonPermitExpirableSemaphore(this.commandExecutor, lockName);
    }
    
    @Override
    public RSemaphore getSemaphore(final V value) {
        final String lockName = this.getLockByValue(value, "semaphore");
        return new RedissonSemaphore(this.commandExecutor, lockName);
    }
    
    @Override
    public RCountDownLatch getCountDownLatch(final V value) {
        final String lockName = this.getLockByValue(value, "countdownlatch");
        return new RedissonCountDownLatch(this.commandExecutor, lockName);
    }
    
    @Override
    public RLock getFairLock(final V value) {
        final String lockName = this.getLockByValue(value, "fairlock");
        return new RedissonFairLock(this.commandExecutor, lockName);
    }
    
    @Override
    public RLock getLock(final V value) {
        final String lockName = this.getLockByValue(value, "lock");
        return new RedissonLock(this.commandExecutor, lockName);
    }
    
    @Override
    public RReadWriteLock getReadWriteLock(final V value) {
        final String lockName = this.getLockByValue(value, "rw_lock");
        return new RedissonReadWriteLock(this.commandExecutor, lockName);
    }
    
    @Override
    public void destroy() {
        if (this.evictionScheduler != null) {
            this.evictionScheduler.remove(this.getRawName());
        }
        this.removeListeners();
    }
    
    @Override
    public Stream<V> stream(final int count) {
        return this.toStream(this.iterator(count));
    }
    
    @Override
    public Stream<V> stream(final String pattern, final int count) {
        return this.toStream(this.iterator(pattern, count));
    }
    
    @Override
    public Stream<V> stream(final String pattern) {
        return this.toStream(this.iterator(pattern));
    }
    
    @Override
    public int addAllCounted(final Collection<? extends V> c) {
        return this.get(this.addAllCountedAsync(c));
    }
    
    @Override
    public int removeAllCounted(final Collection<? extends V> c) {
        return this.get(this.removeAllCountedAsync(c));
    }
    
    @Override
    public Iterator<V> distributedIterator(final String pattern) {
        final String iteratorName = "__redisson_scored_sorted_set_cursor_{" + this.getRawName() + "}";
        return this.distributedIterator(iteratorName, pattern, 10);
    }
    
    @Override
    public Iterator<V> distributedIterator(final int count) {
        final String iteratorName = "__redisson_scored_sorted_set_cursor_{" + this.getRawName() + "}";
        return this.distributedIterator(iteratorName, null, count);
    }
    
    @Override
    public Iterator<V> distributedIterator(final String iteratorName, final String pattern, final int count) {
        return (Iterator<V>)new RedissonBaseIterator<V>() {
            @Override
            protected ScanResult<Object> iterator(final RedisClient client, final String nextIterPos) {
                return RedissonSetCache.this.distributedScanIterator(iteratorName, pattern, count);
            }
            
            @Override
            protected void remove(final Object value) {
                RedissonSetCache.this.remove(value);
            }
        };
    }
    
    private ScanResult<Object> distributedScanIterator(final String iteratorName, final String pattern, final int count) {
        return this.get(this.distributedScanIteratorAsync(iteratorName, pattern, count));
    }
    
    private RFuture<ScanResult<Object>> distributedScanIteratorAsync(final String iteratorName, final String pattern, final int count) {
        final List<Object> args = new ArrayList<Object>(2);
        args.add(System.currentTimeMillis());
        if (pattern != null) {
            args.add(pattern);
        }
        args.add(count);
        return this.commandExecutor.evalWriteAsync(this.getRawName(), this.codec, RedisCommands.EVAL_SCAN, "local cursor = redis.call('get', KEYS[2]); if cursor ~= false then cursor = tonumber(cursor); else cursor = 0;end;if cursor == -1 then return {0, {}}; end;local result; if (#ARGV == 3) then result = redis.call('zscan', KEYS[1], cursor, 'match', ARGV[2], 'count', ARGV[3]); else result = redis.call('zscan', KEYS[1], cursor, 'count', ARGV[2]); end;local next_cursor = result[1]if next_cursor ~= \"0\" then redis.call('setex', KEYS[2], 3600, next_cursor);else redis.call('setex', KEYS[2], 3600, -1);end; local res = {};for i, value in ipairs(result[2]) do if i % 2 == 0 then local expireDate = value; if tonumber(expireDate) > tonumber(ARGV[1]) then table.insert(res, result[2][i-1]); end; end; end;return {result[1], res};", Arrays.asList(this.getRawName(), iteratorName), args.toArray());
    }
    
    @Override
    public Set<V> removeRandom(final int amount) {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public V removeRandom() {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public V random() {
        return this.get(this.randomAsync());
    }
    
    @Override
    public Set<V> random(final int count) {
        return this.get(this.randomAsync(count));
    }
    
    @Override
    public boolean move(final String destination, final V member) {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public int union(final String... names) {
        return this.get(this.unionAsync(names));
    }
    
    @Override
    public Set<V> readUnion(final String... names) {
        return this.get(this.readUnionAsync(names));
    }
    
    @Override
    public int diff(final String... names) {
        return this.get(this.diffAsync(names));
    }
    
    @Override
    public Set<V> readDiff(final String... names) {
        return this.get(this.readDiffAsync(names));
    }
    
    @Override
    public int intersection(final String... names) {
        return this.get(this.intersectionAsync(names));
    }
    
    @Override
    public Set<V> readIntersection(final String... names) {
        return this.get(this.readIntersectionAsync(names));
    }
    
    @Override
    public Integer countIntersection(final String... names) {
        return this.get(this.countIntersectionAsync(names));
    }
    
    @Override
    public Integer countIntersection(final int limit, final String... names) {
        return this.get(this.countIntersectionAsync(limit, names));
    }
    
    @Override
    public List<V> containsEach(final Collection<V> c) {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public RFuture<Set<V>> removeRandomAsync(final int amount) {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public RFuture<V> removeRandomAsync() {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public RFuture<V> randomAsync() {
        final String tempName = RedissonObject.prefixName("__redisson_cache_temp", this.getRawName());
        return this.commandExecutor.evalWriteAsync(this.getRawName(), LongCodec.INSTANCE, RedisCommands.EVAL_OBJECT, "local values = redis.call('zrangebyscore', KEYS[1], ARGV[1], ARGV[2], 'WITHSCORES');for i = 1, #values, 2 do redis.call('zadd', KEYS[2], values[i], values[i+1]); end;local res = redis.call('zrandmember', KEYS[2]); redis.call('del', KEYS[2]); return res;", Arrays.asList(this.getRawName(), tempName), System.currentTimeMillis(), 92233720368547758L);
    }
    
    @Override
    public RFuture<Set<V>> randomAsync(final int count) {
        final String tempName = RedissonObject.prefixName("__redisson_cache_temp", this.getRawName());
        return this.commandExecutor.evalWriteAsync(this.getRawName(), this.codec, RedisCommands.EVAL_SET, "local values = redis.call('zrangebyscore', KEYS[1], ARGV[1], ARGV[2], 'WITHSCORES');for i = 1, #values, 2 do redis.call('zadd', KEYS[2], values[i], values[i+1]); end;local res = redis.call('zrandmember', KEYS[2], ARGV[3]); redis.call('del', KEYS[2]); return res;", Arrays.asList(this.getRawName(), tempName), System.currentTimeMillis(), 92233720368547758L, count);
    }
    
    @Override
    public RFuture<Boolean> moveAsync(final String destination, final V member) {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public RFuture<Integer> unionAsync(final String... names) {
        final List<Object> keys = new LinkedList<Object>();
        keys.add(this.getRawName());
        keys.addAll(Arrays.asList(names));
        for (final Object key : names) {
            final String tempName = RedissonObject.prefixName("__redisson_cache_temp", key.toString());
            keys.add(tempName);
        }
        return this.commandExecutor.evalWriteAsync(this.getRawName(), LongCodec.INSTANCE, RedisCommands.EVAL_INTEGER, "local args = {KEYS[1], (#KEYS-1)/2};for i = 2, (#KEYS-1)/2 + 1, 1 do local values = redis.call('zrangebyscore', KEYS[i], ARGV[1], ARGV[2], 'WITHSCORES');local k = (#KEYS-1)/2 + i; table.insert(args, KEYS[k]); for j = 1, #values, 2 do redis.call('zadd', KEYS[k], values[j+1], values[j]); end;end; table.insert(args, 'AGGREGATE'); table.insert(args, 'SUM'); local res = redis.call('zunionstore', unpack(args));redis.call('del', unpack(KEYS, (#KEYS-1)/2+2, #KEYS)); return res;", keys, System.currentTimeMillis(), 92233720368547758L, names.length + 1);
    }
    
    @Override
    public RFuture<Set<V>> readUnionAsync(final String... names) {
        final List<Object> keys = new LinkedList<Object>();
        keys.add(this.getRawName());
        keys.addAll(Arrays.asList(names));
        for (final Object key : new ArrayList(keys)) {
            final String tempName = RedissonObject.prefixName("__redisson_cache_temp", key.toString());
            keys.add(tempName);
        }
        return this.commandExecutor.evalWriteAsync(this.getRawName(), this.codec, RedisCommands.EVAL_SET, "for i = 1, #KEYS, 1 do local values = redis.call('zrangebyscore', KEYS[ARGV[3] + i], ARGV[1], ARGV[2], 'WITHSCORES');for j = 1, #values, 2 do redis.call('zadd', KEYS[ARGV[3] + i], values[j], values[j+1]); end;end; local values = redis.call('zunion', ARGV[3], unpack(KEYS, ARGV[3], #ARGV), 'AGGREGATE', 'SUM');redis.call('del', unpack(KEYS, ARGV[3], #KEYS)); return values;", keys, System.currentTimeMillis(), 92233720368547758L, names.length + 1);
    }
    
    @Override
    public RFuture<Integer> diffAsync(final String... names) {
        final List<Object> keys = new LinkedList<Object>();
        keys.add(this.getRawName());
        keys.addAll(Arrays.asList(names));
        for (final Object key : names) {
            final String tempName = RedissonObject.prefixName("__redisson_cache_temp", key.toString());
            keys.add(tempName);
        }
        return this.commandExecutor.evalWriteAsync(this.getRawName(), LongCodec.INSTANCE, RedisCommands.EVAL_INTEGER, "local args = {KEYS[1], (#KEYS-1)/2};for i = 2, (#KEYS-1)/2 + 1, 1 do local values = redis.call('zrangebyscore', KEYS[i], ARGV[1], ARGV[2], 'WITHSCORES');local k = (#KEYS-1)/2 + i; table.insert(args, KEYS[k]); for j = 1, #values, 2 do redis.call('zadd', KEYS[k], values[j+1], values[j]); end;end; local res = redis.call('zdiffstore', unpack(args));redis.call('del', unpack(KEYS, (#KEYS-1)/2+2, #KEYS)); return res;", keys, System.currentTimeMillis(), 92233720368547758L, names.length + 1);
    }
    
    @Override
    public RFuture<Set<V>> readDiffAsync(final String... names) {
        final List<Object> keys = new LinkedList<Object>();
        keys.add(this.getRawName());
        keys.addAll(Arrays.asList(names));
        for (final Object key : new ArrayList(keys)) {
            final String tempName = RedissonObject.prefixName("__redisson_cache_temp", key.toString());
            keys.add(tempName);
        }
        return this.commandExecutor.evalWriteAsync(this.getRawName(), this.codec, RedisCommands.EVAL_SET, "for i = 1, #KEYS, 1 do local values = redis.call('zrangebyscore', KEYS[ARGV[3] + i], ARGV[1], ARGV[2], 'WITHSCORES');for j = 1, #values, 2 do redis.call('zadd', KEYS[ARGV[3] + i], values[j], values[j+1]); end;end; local values = redis.call('zdiff', ARGV[3], unpack(KEYS, ARGV[3], #ARGV));redis.call('del', unpack(KEYS, ARGV[3], #KEYS)); return values;", keys, System.currentTimeMillis(), 92233720368547758L, names.length + 1);
    }
    
    @Override
    public RFuture<Integer> intersectionAsync(final String... names) {
        final List<Object> keys = new LinkedList<Object>();
        keys.add(this.getRawName());
        keys.addAll(Arrays.asList(names));
        for (final Object key : names) {
            final String tempName = RedissonObject.prefixName("__redisson_cache_temp", key.toString());
            keys.add(tempName);
        }
        return this.commandExecutor.evalWriteAsync(this.getRawName(), LongCodec.INSTANCE, RedisCommands.EVAL_INTEGER, "local args = {KEYS[1], (#KEYS-1)/2};for i = 2, (#KEYS-1)/2 + 1, 1 do local values = redis.call('zrangebyscore', KEYS[i], ARGV[1], ARGV[2], 'WITHSCORES');local k = (#KEYS-1)/2 + i; table.insert(args, KEYS[k]); for j = 1, #values, 2 do redis.call('zadd', KEYS[k], values[j+1], values[j]); end;end; table.insert(args, 'AGGREGATE'); table.insert(args, 'SUM'); local res = redis.call('zinterstore', unpack(args));redis.call('del', unpack(KEYS, (#KEYS-1)/2+2, #KEYS)); return res;", keys, System.currentTimeMillis(), 92233720368547758L, names.length + 1);
    }
    
    @Override
    public RFuture<Set<V>> readIntersectionAsync(final String... names) {
        final List<Object> keys = new LinkedList<Object>();
        keys.add(this.getRawName());
        keys.addAll(Arrays.asList(names));
        for (final Object key : new ArrayList(keys)) {
            final String tempName = RedissonObject.prefixName("__redisson_cache_temp", key.toString());
            keys.add(tempName);
        }
        return this.commandExecutor.evalWriteAsync(this.getRawName(), this.codec, RedisCommands.EVAL_SET, "for i = 1, #KEYS, 1 do local values = redis.call('zrangebyscore', KEYS[ARGV[3] + i], ARGV[1], ARGV[2], 'WITHSCORES');for j = 1, #values, 2 do redis.call('zadd', KEYS[ARGV[3] + i], values[j], values[j+1]); end;end; local values = redis.call('zinter', ARGV[3], unpack(KEYS, ARGV[3], #ARGV), 'AGGREGATE', 'SUM');redis.call('del', unpack(KEYS, ARGV[3], #KEYS)); return values;", keys, System.currentTimeMillis(), 92233720368547758L, names.length + 1);
    }
    
    @Override
    public RFuture<Integer> countIntersectionAsync(final String... names) {
        return this.countIntersectionAsync(0, names);
    }
    
    @Override
    public RFuture<Integer> countIntersectionAsync(final int limit, final String... names) {
        final List<Object> keys = new LinkedList<Object>();
        keys.add(this.getRawName());
        keys.addAll(Arrays.asList(names));
        for (final Object key : new ArrayList(keys)) {
            final String tempName = RedissonObject.prefixName("__redisson_cache_temp", key.toString());
            keys.add(tempName);
        }
        return this.commandExecutor.evalWriteAsync(this.getRawName(), IntegerCodec.INSTANCE, RedisCommands.EVAL_INTEGER, "local args = {ARGV[3]};for i = 1, ARGV[3], 1 do local values = redis.call('zrangebyscore', KEYS[i], ARGV[1], ARGV[2], 'WITHSCORES');local k = tonumber(ARGV[3]) + i; table.insert(args, KEYS[k]); for j = 1, #values, 2 do redis.call('zadd', KEYS[k], values[j+1], values[j]); end;end; table.insert(args, 'LIMIT'); table.insert(args, ARGV[4]); local res = redis.call('zintercard', unpack(args));redis.call('del', unpack(KEYS, ARGV[3]+1, #KEYS)); return res;", keys, System.currentTimeMillis(), 92233720368547758L, names.length + 1, limit);
    }
    
    @Override
    public RFuture<Integer> addAllCountedAsync(final Collection<? extends V> c) {
        if (c.isEmpty()) {
            return new CompletableFutureWrapper<Integer>(0);
        }
        final List<Object> args = new ArrayList<Object>(c.size() + 1);
        args.add(this.getRawName());
        for (final V v : c) {
            args.add(92233720368547758L);
            try {
                args.add(v);
            }
            catch (final Exception e) {
                args.forEach(vv -> ReferenceCountUtil.safeRelease(vv));
                throw e;
            }
        }
        return this.commandExecutor.writeAsync(this.getRawName(), this.codec, RedisCommands.ZADD_INT, args.toArray());
    }
    
    @Override
    public RFuture<Integer> removeAllCountedAsync(final Collection<? extends V> c) {
        if (c.isEmpty()) {
            return new CompletableFutureWrapper<Integer>(0);
        }
        final List<Object> args = new ArrayList<Object>(c.size() + 1);
        args.add(this.getRawName());
        this.encode(args, c);
        return this.commandExecutor.writeAsync(this.getRawName(), this.codec, RedisCommands.ZREM_INT, args.toArray());
    }
    
    @Override
    public RFuture<List<V>> containsEachAsync(final Collection<V> c) {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public Set<V> readSort(final SortOrder order) {
        return this.get(this.readSortAsync(order));
    }
    
    @Override
    public Set<V> readSort(final SortOrder order, final int offset, final int count) {
        return this.get(this.readSortAsync(order, offset, count));
    }
    
    @Override
    public Set<V> readSort(final String byPattern, final SortOrder order) {
        return this.get(this.readSortAsync(byPattern, order));
    }
    
    @Override
    public Set<V> readSort(final String byPattern, final SortOrder order, final int offset, final int count) {
        return this.get(this.readSortAsync(byPattern, order, offset, count));
    }
    
    @Override
    public <T> Collection<T> readSort(final String byPattern, final List<String> getPatterns, final SortOrder order) {
        return this.get(this.readSortAsync(byPattern, getPatterns, order));
    }
    
    @Override
    public <T> Collection<T> readSort(final String byPattern, final List<String> getPatterns, final SortOrder order, final int offset, final int count) {
        return this.get(this.readSortAsync(byPattern, getPatterns, order, offset, count));
    }
    
    @Override
    public Set<V> readSortAlpha(final SortOrder order) {
        return this.get(this.readSortAlphaAsync(order));
    }
    
    @Override
    public Set<V> readSortAlpha(final SortOrder order, final int offset, final int count) {
        return this.get(this.readSortAlphaAsync(order, offset, count));
    }
    
    @Override
    public Set<V> readSortAlpha(final String byPattern, final SortOrder order) {
        return this.get(this.readSortAlphaAsync(byPattern, order));
    }
    
    @Override
    public Set<V> readSortAlpha(final String byPattern, final SortOrder order, final int offset, final int count) {
        return this.get(this.readSortAlphaAsync(byPattern, order, offset, count));
    }
    
    @Override
    public <T> Collection<T> readSortAlpha(final String byPattern, final List<String> getPatterns, final SortOrder order) {
        return this.get(this.readSortAlphaAsync(byPattern, getPatterns, order));
    }
    
    @Override
    public <T> Collection<T> readSortAlpha(final String byPattern, final List<String> getPatterns, final SortOrder order, final int offset, final int count) {
        return this.get(this.readSortAlphaAsync(byPattern, getPatterns, order, offset, count));
    }
    
    @Override
    public int sortTo(final String destName, final SortOrder order) {
        return this.get(this.sortToAsync(destName, order));
    }
    
    @Override
    public int sortTo(final String destName, final SortOrder order, final int offset, final int count) {
        return this.get(this.sortToAsync(destName, order, offset, count));
    }
    
    @Override
    public int sortTo(final String destName, final String byPattern, final SortOrder order) {
        return this.get(this.sortToAsync(destName, byPattern, order));
    }
    
    @Override
    public int sortTo(final String destName, final String byPattern, final SortOrder order, final int offset, final int count) {
        return this.get(this.sortToAsync(destName, byPattern, order, offset, count));
    }
    
    @Override
    public int sortTo(final String destName, final String byPattern, final List<String> getPatterns, final SortOrder order) {
        return this.get(this.sortToAsync(destName, byPattern, getPatterns, order));
    }
    
    @Override
    public int sortTo(final String destName, final String byPattern, final List<String> getPatterns, final SortOrder order, final int offset, final int count) {
        return this.get(this.sortToAsync(destName, byPattern, getPatterns, order, offset, count));
    }
    
    @Override
    public RFuture<Set<V>> readSortAsync(final SortOrder order) {
        return this.readSortAsync(null, null, order, -1, -1, false);
    }
    
    @Override
    public RFuture<Set<V>> readSortAsync(final SortOrder order, final int offset, final int count) {
        return this.readSortAsync(null, null, order, offset, count, false);
    }
    
    @Override
    public RFuture<Set<V>> readSortAsync(final String byPattern, final SortOrder order) {
        return this.readSortAsync(byPattern, null, order, -1, -1, false);
    }
    
    @Override
    public RFuture<Set<V>> readSortAsync(final String byPattern, final SortOrder order, final int offset, final int count) {
        return this.readSortAsync(byPattern, null, order, offset, count, false);
    }
    
    @Override
    public <T> RFuture<Collection<T>> readSortAsync(final String byPattern, final List<String> getPatterns, final SortOrder order) {
        return this.readSortAsync(byPattern, getPatterns, order, -1, -1);
    }
    
    @Override
    public <T> RFuture<Collection<T>> readSortAsync(final String byPattern, final List<String> getPatterns, final SortOrder order, final int offset, final int count) {
        return this.readSortAsync(byPattern, getPatterns, order, offset, count, false);
    }
    
    private <T> RFuture<T> readSortAsync(final String byPattern, final List<String> getPatterns, final SortOrder order, final int offset, final int count, final boolean alpha) {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public RFuture<Set<V>> readSortAlphaAsync(final SortOrder order) {
        return this.readSortAsync(null, null, order, -1, -1, true);
    }
    
    @Override
    public RFuture<Set<V>> readSortAlphaAsync(final SortOrder order, final int offset, final int count) {
        return this.readSortAsync(null, null, order, offset, count, true);
    }
    
    @Override
    public RFuture<Set<V>> readSortAlphaAsync(final String byPattern, final SortOrder order) {
        return this.readSortAsync(byPattern, null, order, -1, -1, true);
    }
    
    @Override
    public RFuture<Set<V>> readSortAlphaAsync(final String byPattern, final SortOrder order, final int offset, final int count) {
        return this.readSortAsync(byPattern, null, order, offset, count, true);
    }
    
    @Override
    public <T> RFuture<Collection<T>> readSortAlphaAsync(final String byPattern, final List<String> getPatterns, final SortOrder order) {
        return this.readSortAsync(byPattern, getPatterns, order, -1, -1, true);
    }
    
    @Override
    public <T> RFuture<Collection<T>> readSortAlphaAsync(final String byPattern, final List<String> getPatterns, final SortOrder order, final int offset, final int count) {
        return this.readSortAsync(byPattern, getPatterns, order, offset, count, true);
    }
    
    @Override
    public RFuture<Integer> sortToAsync(final String destName, final SortOrder order) {
        return this.sortToAsync(destName, null, null, order, -1, -1);
    }
    
    @Override
    public RFuture<Integer> sortToAsync(final String destName, final SortOrder order, final int offset, final int count) {
        return this.sortToAsync(destName, null, null, order, offset, count);
    }
    
    @Override
    public RFuture<Integer> sortToAsync(final String destName, final String byPattern, final SortOrder order) {
        return this.sortToAsync(destName, byPattern, null, order, -1, -1);
    }
    
    @Override
    public RFuture<Integer> sortToAsync(final String destName, final String byPattern, final SortOrder order, final int offset, final int count) {
        return this.sortToAsync(destName, byPattern, null, order, offset, count);
    }
    
    @Override
    public RFuture<Integer> sortToAsync(final String destName, final String byPattern, final List<String> getPatterns, final SortOrder order) {
        return this.sortToAsync(destName, byPattern, getPatterns, order, -1, -1);
    }
    
    @Override
    public RFuture<Integer> sortToAsync(final String destName, final String byPattern, final List<String> getPatterns, final SortOrder order, final int offset, final int count) {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public boolean addIfAbsent(final Duration ttl, final V object) {
        return this.get(this.addIfAbsentAsync(ttl, object));
    }
    
    @Override
    public boolean addIfExists(final Duration ttl, final V object) {
        return this.get(this.addIfExistsAsync(ttl, object));
    }
    
    @Override
    public boolean addIfLess(final Duration ttl, final V object) {
        return this.get(this.addIfLessAsync(ttl, object));
    }
    
    @Override
    public boolean addIfGreater(final Duration ttl, final V object) {
        return this.get(this.addIfGreaterAsync(ttl, object));
    }
    
    @Override
    public RFuture<Boolean> addIfAbsentAsync(final Duration ttl, final V object) {
        long timeoutDate = System.currentTimeMillis() + ttl.toMillis();
        if (ttl.isZero()) {
            timeoutDate = 92233720368547758L - System.currentTimeMillis();
        }
        return this.commandExecutor.evalWriteAsync(this.getRawName(), this.codec, RedisCommands.EVAL_BOOLEAN, "local expireDateScore = redis.call('zscore', KEYS[1], ARGV[3]); if expireDateScore ~= false and tonumber(expireDateScore) > tonumber(ARGV[1]) then return 0; end; redis.call('zadd', KEYS[1], ARGV[2], ARGV[3]); return 1; ", Arrays.asList(this.getRawName()), System.currentTimeMillis(), timeoutDate, this.encode(object));
    }
    
    @Override
    public RFuture<Boolean> addIfExistsAsync(final Duration ttl, final V object) {
        long timeoutDate = System.currentTimeMillis() + ttl.toMillis();
        if (ttl.isZero()) {
            timeoutDate = 92233720368547758L - System.currentTimeMillis();
        }
        return this.commandExecutor.evalWriteAsync(this.getRawName(), this.codec, RedisCommands.EVAL_BOOLEAN, "local expireDateScore = redis.call('zscore', KEYS[1], ARGV[3]); if expireDateScore ~= false then if tonumber(expireDateScore) < tonumber(ARGV[1]) then return 0; end; redis.call('zadd', KEYS[1], ARGV[2], ARGV[3]); return 1; end; return 0; ", Arrays.asList(this.getRawName()), System.currentTimeMillis(), timeoutDate, this.encode(object));
    }
    
    @Override
    public RFuture<Boolean> addIfLessAsync(final Duration ttl, final V object) {
        long timeoutDate = System.currentTimeMillis() + ttl.toMillis();
        if (ttl.isZero()) {
            timeoutDate = 92233720368547758L - System.currentTimeMillis();
        }
        return this.commandExecutor.evalWriteAsync(this.getRawName(), this.codec, RedisCommands.EVAL_BOOLEAN, "local expireDateScore = redis.call('zscore', KEYS[1], ARGV[3]); if expireDateScore ~= false then if tonumber(expireDateScore) < tonumber(ARGV[1]) or tonumber(ARGV[2]) >= tonumber(expireDateScore) then return 0; end; redis.call('zadd', KEYS[1], ARGV[2], ARGV[3]); return 1; end; return 0; ", Arrays.asList(this.getRawName()), System.currentTimeMillis(), timeoutDate, this.encode(object));
    }
    
    @Override
    public RFuture<Boolean> addIfGreaterAsync(final Duration ttl, final V object) {
        long timeoutDate = System.currentTimeMillis() + ttl.toMillis();
        if (ttl.isZero()) {
            timeoutDate = 92233720368547758L - System.currentTimeMillis();
        }
        return this.commandExecutor.evalWriteAsync(this.getRawName(), this.codec, RedisCommands.EVAL_BOOLEAN, "local expireDateScore = redis.call('zscore', KEYS[1], ARGV[3]); if expireDateScore ~= false then if tonumber(expireDateScore) < tonumber(ARGV[1]) or tonumber(ARGV[2]) <= tonumber(expireDateScore) then return 0; end; redis.call('zadd', KEYS[1], ARGV[2], ARGV[3]); return 1; end; return 0; ", Arrays.asList(this.getRawName()), System.currentTimeMillis(), timeoutDate, this.encode(object));
    }
    
    @Override
    public int addAllIfAbsent(final Map<V, Duration> objects) {
        return this.get(this.addAllIfAbsentAsync(objects));
    }
    
    @Override
    public boolean addIfAbsent(final Map<V, Duration> objects) {
        return this.get(this.addIfAbsentAsync(objects));
    }
    
    @Override
    public int addAllIfExist(final Map<V, Duration> objects) {
        return this.get(this.addAllIfExistAsync(objects));
    }
    
    @Override
    public int addAllIfGreater(final Map<V, Duration> objects) {
        return this.get(this.addAllIfGreaterAsync(objects));
    }
    
    @Override
    public int addAllIfLess(final Map<V, Duration> objects) {
        return this.get(this.addAllIfLessAsync(objects));
    }
    
    @Override
    public RFuture<Integer> addAllIfAbsentAsync(final Map<V, Duration> objects) {
        final List<Object> params = new ArrayList<Object>();
        final long currentTime = System.currentTimeMillis();
        params.add(currentTime);
        for (final Map.Entry<V, Duration> entry : objects.entrySet()) {
            long timeoutDate = currentTime + entry.getValue().toMillis();
            if (entry.getValue().isZero()) {
                timeoutDate = 92233720368547758L - currentTime;
            }
            params.add(timeoutDate);
            this.encode(params, entry.getKey());
        }
        return this.commandExecutor.evalWriteAsync(this.getRawName(), this.codec, RedisCommands.EVAL_INTEGER, "local result = 0; for i=2, #ARGV, 2 do local expireDateScore = redis.call('zscore', KEYS[1], ARGV[i+1]); if expireDateScore == false or tonumber(expireDateScore) <= tonumber(ARGV[1]) then result = result + 1; redis.call('zadd', KEYS[1], ARGV[i], ARGV[i+1]); end; end; return result; ", Arrays.asList(this.getRawName()), params.toArray());
    }
    
    @Override
    public RFuture<Boolean> addIfAbsentAsync(final Map<V, Duration> objects) {
        final List<Object> params = new ArrayList<Object>();
        final long currentTime = System.currentTimeMillis();
        params.add(currentTime);
        for (final Map.Entry<V, Duration> entry : objects.entrySet()) {
            long timeoutDate = currentTime + entry.getValue().toMillis();
            if (entry.getValue().isZero()) {
                timeoutDate = 92233720368547758L - currentTime;
            }
            params.add(timeoutDate);
            this.encode(params, entry.getKey());
        }
        return this.commandExecutor.evalWriteAsync(this.getRawName(), this.codec, RedisCommands.EVAL_BOOLEAN, "for i=2, #ARGV, 2 do local expireDateScore = redis.call('zscore', KEYS[1], ARGV[i+1]); if expireDateScore ~= false and tonumber(expireDateScore) > tonumber(ARGV[1]) then return 0; end; end; for i=2, #ARGV, 2 do redis.call('zadd', KEYS[1], ARGV[i], ARGV[i+1]); end; return 1; ", (List<Object>)Collections.singletonList(this.getRawName()), params.toArray());
    }
    
    @Override
    public RFuture<Integer> addAllIfExistAsync(final Map<V, Duration> objects) {
        final List<Object> params = new ArrayList<Object>();
        final long currentTime = System.currentTimeMillis();
        params.add(currentTime);
        for (final Map.Entry<V, Duration> entry : objects.entrySet()) {
            long timeoutDate = currentTime + entry.getValue().toMillis();
            if (entry.getValue().isZero()) {
                timeoutDate = 92233720368547758L - currentTime;
            }
            params.add(timeoutDate);
            this.encode(params, entry.getKey());
        }
        return this.commandExecutor.evalWriteAsync(this.getRawName(), this.codec, RedisCommands.EVAL_INTEGER, "local result = 0; for i=2, #ARGV, 2 do local expireDateScore = redis.call('zscore', KEYS[1], ARGV[i+1]); if expireDateScore ~= false and tonumber(expireDateScore) > tonumber(ARGV[1]) then result = result + 1; redis.call('zadd', KEYS[1], ARGV[i], ARGV[i+1]); end; end; return result; ", Arrays.asList(this.getRawName()), params.toArray());
    }
    
    @Override
    public RFuture<Integer> addAllIfGreaterAsync(final Map<V, Duration> objects) {
        final List<Object> params = new ArrayList<Object>();
        final long currentTime = System.currentTimeMillis();
        params.add(currentTime);
        for (final Map.Entry<V, Duration> entry : objects.entrySet()) {
            long timeoutDate = currentTime + entry.getValue().toMillis();
            if (entry.getValue().isZero()) {
                timeoutDate = 92233720368547758L - currentTime;
            }
            params.add(timeoutDate);
            this.encode(params, entry.getKey());
        }
        return this.commandExecutor.evalWriteAsync(this.getRawName(), this.codec, RedisCommands.EVAL_INTEGER, "local result = 0; for i=2, #ARGV, 2 do local expireDateScore = redis.call('zscore', KEYS[1], ARGV[i+1]); if expireDateScore ~= false and tonumber(expireDateScore) > tonumber(ARGV[1]) and tonumber(ARGV[i]) > tonumber(expireDateScore) then result = result + 1; redis.call('zadd', KEYS[1], ARGV[i], ARGV[i+1]); end; end; return result; ", Arrays.asList(this.getRawName()), params.toArray());
    }
    
    @Override
    public RFuture<Integer> addAllIfLessAsync(final Map<V, Duration> objects) {
        final List<Object> params = new ArrayList<Object>();
        final long currentTime = System.currentTimeMillis();
        params.add(currentTime);
        for (final Map.Entry<V, Duration> entry : objects.entrySet()) {
            long timeoutDate = currentTime + entry.getValue().toMillis();
            if (entry.getValue().isZero()) {
                timeoutDate = 92233720368547758L - currentTime;
            }
            params.add(timeoutDate);
            this.encode(params, entry.getKey());
        }
        return this.commandExecutor.evalWriteAsync(this.getRawName(), this.codec, RedisCommands.EVAL_INTEGER, "local result = 0; for i=2, #ARGV, 2 do local expireDateScore = redis.call('zscore', KEYS[1], ARGV[i+1]); if expireDateScore ~= false and tonumber(expireDateScore) > tonumber(ARGV[1]) and tonumber(ARGV[i]) < tonumber(expireDateScore) then result = result + 1; redis.call('zadd', KEYS[1], ARGV[i], ARGV[i+1]); end; end; return result; ", Arrays.asList(this.getRawName()), params.toArray());
    }
    
    @Override
    public int addAll(final Map<V, Duration> objects) {
        return this.get(this.addAllAsync(objects));
    }
    
    @Override
    public RFuture<Integer> addAllAsync(final Map<V, Duration> objects) {
        final List<Object> params = new ArrayList<Object>();
        final long currentTime = System.currentTimeMillis();
        params.add(currentTime);
        for (final Map.Entry<V, Duration> entry : objects.entrySet()) {
            long timeoutDate = currentTime + entry.getValue().toMillis();
            if (entry.getValue().isZero()) {
                timeoutDate = 92233720368547758L - currentTime;
            }
            params.add(timeoutDate);
            this.encode(params, entry.getKey());
        }
        return this.commandExecutor.evalWriteAsync(this.getRawName(), this.codec, RedisCommands.EVAL_INTEGER, "local result = 0; for i=2, #ARGV, 2 do local expireDateScore = redis.call('zscore', KEYS[1], ARGV[i+1]); if not (expireDateScore ~= false and tonumber(expireDateScore) > tonumber(ARGV[1])) then result = result + 1; end; redis.call('zadd', KEYS[1], ARGV[i], ARGV[i+1]); end; return result; ", Arrays.asList(this.getRawName()), params.toArray());
    }
    
    @Override
    public int addListener(final ObjectListener listener) {
        if (listener instanceof SetAddListener) {
            return this.addListener("__keyevent@*:zadd", (SetAddListener)listener, SetAddListener::onAdd);
        }
        if (listener instanceof SetRemoveListener) {
            return this.addListener("__keyevent@*:zrem", (SetRemoveListener)listener, SetRemoveListener::onRemove);
        }
        if (listener instanceof TrackingListener) {
            return this.addTrackingListener((TrackingListener)listener);
        }
        return super.addListener(listener);
    }
    
    @Override
    public RFuture<Integer> addListenerAsync(final ObjectListener listener) {
        if (listener instanceof SetAddListener) {
            return this.addListenerAsync("__keyevent@*:zadd", (SetAddListener)listener, SetAddListener::onAdd);
        }
        if (listener instanceof SetRemoveListener) {
            return this.addListenerAsync("__keyevent@*:zrem", (SetRemoveListener)listener, SetRemoveListener::onRemove);
        }
        if (listener instanceof TrackingListener) {
            return this.addTrackingListenerAsync((TrackingListener)listener);
        }
        return super.addListenerAsync(listener);
    }
    
    @Override
    public void removeListener(final int listenerId) {
        this.removeTrackingListener(listenerId);
        this.removeListener(listenerId, "__keyevent@*:zadd", "__keyevent@*:zrem");
        super.removeListener(listenerId);
    }
    
    @Override
    public RFuture<Void> removeListenerAsync(final int listenerId) {
        final RFuture<Void> f1 = this.removeTrackingListenerAsync(listenerId);
        final RFuture<Void> f2 = this.removeListenerAsync(listenerId, "__keyevent@*:zadd", "__keyevent@*:zrem");
        return new CompletableFutureWrapper<Void>(CompletableFuture.allOf(f1.toCompletableFuture(), f2.toCompletableFuture()));
    }
}
