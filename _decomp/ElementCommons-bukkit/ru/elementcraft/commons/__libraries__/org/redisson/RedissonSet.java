// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson;

import java.util.concurrent.TimeUnit;
import java.time.Instant;
import java.util.Date;
import java.time.Duration;
import java.util.concurrent.CompletableFuture;
import ru.elementcraft.commons.__libraries__.org.redisson.api.listener.TrackingListener;
import ru.elementcraft.commons.__libraries__.org.redisson.api.listener.SetRemoveRandomListener;
import ru.elementcraft.commons.__libraries__.org.redisson.api.listener.SetRemoveListener;
import ru.elementcraft.commons.__libraries__.org.redisson.api.listener.SetAddListener;
import ru.elementcraft.commons.__libraries__.org.redisson.api.ObjectListener;
import java.util.stream.Stream;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RReadWriteLock;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RLock;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RCountDownLatch;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RSemaphore;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RPermitExpirableSemaphore;
import ru.elementcraft.commons.__libraries__.org.redisson.api.SortOrder;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.decoder.MultiDecoder;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.decoder.ContainsDecoder;
import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.LongCodec;
import java.util.Collections;
import ru.elementcraft.commons.__libraries__.org.redisson.misc.CompletableFutureWrapper;
import java.util.Collection;
import java.util.Set;
import java.util.List;
import java.util.Arrays;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.org.redisson.iterator.RedissonBaseIterator;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.redisson.client.RedisClient;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.RedisCommand;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.RedisCommands;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RFuture;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RObject;
import ru.elementcraft.commons.__libraries__.org.redisson.mapreduce.RedissonCollectionMapReduce;
import ru.elementcraft.commons.__libraries__.org.redisson.api.mapreduce.RCollectionMapReduce;
import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.Codec;
import ru.elementcraft.commons.__libraries__.org.redisson.command.CommandAsyncExecutor;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RedissonClient;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RSet;

public class RedissonSet<V> extends RedissonExpirable implements RSet<V>, ScanIterator
{
    RedissonClient redisson;
    
    public RedissonSet(final CommandAsyncExecutor commandExecutor, final String name, final RedissonClient redisson) {
        super(commandExecutor, name);
        this.redisson = redisson;
    }
    
    public RedissonSet(final Codec codec, final CommandAsyncExecutor commandExecutor, final String name, final RedissonClient redisson) {
        super(codec, commandExecutor, name);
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
        return this.commandExecutor.readAsync(this.getRawName(), this.codec, RedisCommands.SCARD_INT, this.getRawName());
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
        return this.commandExecutor.readAsync(name, this.codec, RedisCommands.SISMEMBER, name, this.encode(o));
    }
    
    @Override
    public ScanResult<Object> scanIterator(final String name, final RedisClient client, final String startPos, final String pattern, final int count) {
        return this.get(this.scanIteratorAsync(name, client, startPos, pattern, count));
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
                return RedissonSet.this.scanIterator(RedissonSet.this.getRawName(), client, nextIterPos, pattern, count);
            }
            
            @Override
            protected void remove(final Object value) {
                RedissonSet.this.remove(value);
            }
        };
    }
    
    @Override
    public Iterator<V> distributedIterator(final String pattern) {
        final String iteratorName = "__redisson_set_cursor_{" + this.getRawName() + "}";
        return this.distributedIterator(iteratorName, pattern, 10);
    }
    
    @Override
    public Iterator<V> distributedIterator(final int count) {
        final String iteratorName = "__redisson_set_cursor_{" + this.getRawName() + "}";
        return this.distributedIterator(iteratorName, null, count);
    }
    
    @Override
    public Iterator<V> distributedIterator(final String iteratorName, final String pattern, final int count) {
        return (Iterator<V>)new RedissonBaseIterator<V>() {
            @Override
            protected ScanResult<Object> iterator(final RedisClient client, final String nextIterPos) {
                return RedissonSet.this.distributedScanIterator(iteratorName, pattern, count);
            }
            
            @Override
            protected void remove(final Object value) {
                RedissonSet.this.remove(value);
            }
        };
    }
    
    private ScanResult<Object> distributedScanIterator(final String iteratorName, final String pattern, final int count) {
        return this.get(this.distributedScanIteratorAsync(iteratorName, pattern, count));
    }
    
    private RFuture<ScanResult<Object>> distributedScanIteratorAsync(final String iteratorName, final String pattern, final int count) {
        final List<Object> args = new ArrayList<Object>(2);
        if (pattern != null) {
            args.add(pattern);
        }
        args.add(count);
        return this.commandExecutor.evalWriteAsync(this.getRawName(), this.codec, RedisCommands.EVAL_SCAN, "local cursor = redis.call('get', KEYS[2]); if cursor ~= false then cursor = tonumber(cursor); else cursor = 0;end;if cursor == -1 then return {'0', {}}; end;local result; if (#ARGV == 2) then result = redis.call('sscan', KEYS[1], cursor, 'match', ARGV[1], 'count', ARGV[2]); else result = redis.call('sscan', KEYS[1], cursor, 'count', ARGV[1]); end;local next_cursor = result[1]if next_cursor ~= \"0\" then redis.call('setex', KEYS[2], 3600, next_cursor);else redis.call('setex', KEYS[2], 3600, -1);end; return result;", Arrays.asList(this.getRawName(), iteratorName), args.toArray());
    }
    
    @Override
    public Iterator<V> iterator() {
        return this.iterator(null);
    }
    
    @Override
    public RFuture<Set<V>> readAllAsync() {
        return this.commandExecutor.readAsync(this.getRawName(), this.codec, RedisCommands.SMEMBERS, this.getRawName());
    }
    
    @Override
    public Set<V> readAll() {
        return this.get(this.readAllAsync());
    }
    
    @Override
    public Object[] toArray() {
        final Set<Object> res = this.get(this.readAllAsync());
        return res.toArray();
    }
    
    @Override
    public <T> T[] toArray(final T[] a) {
        final Set<Object> res = this.get(this.readAllAsync());
        return res.toArray(a);
    }
    
    @Override
    public boolean add(final V e) {
        return this.get(this.addAsync(e));
    }
    
    @Override
    public RFuture<Boolean> addAsync(final V e) {
        final String name = this.getRawName(e);
        return this.commandExecutor.writeAsync(name, this.codec, RedisCommands.SADD_SINGLE, name, this.encode(e));
    }
    
    @Override
    public V removeRandom() {
        return this.get(this.removeRandomAsync());
    }
    
    @Override
    public RFuture<V> removeRandomAsync() {
        return this.commandExecutor.writeAsync(this.getRawName(), this.codec, RedisCommands.SPOP_SINGLE, this.getRawName());
    }
    
    @Override
    public Set<V> removeRandom(final int amount) {
        return this.get(this.removeRandomAsync(amount));
    }
    
    @Override
    public RFuture<Set<V>> removeRandomAsync(final int amount) {
        return this.commandExecutor.writeAsync(this.getRawName(), this.codec, RedisCommands.SPOP, this.getRawName(), amount);
    }
    
    @Override
    public V random() {
        return this.get(this.randomAsync());
    }
    
    @Override
    public RFuture<V> randomAsync() {
        return this.commandExecutor.readAsync(this.getRawName(), this.codec, RedisCommands.SRANDMEMBER_SINGLE, this.getRawName());
    }
    
    @Override
    public Set<V> random(final int count) {
        return this.get(this.randomAsync(count));
    }
    
    @Override
    public RFuture<Set<V>> randomAsync(final int count) {
        return this.commandExecutor.readAsync(this.getRawName(), this.codec, RedisCommands.SRANDMEMBER, this.getRawName(), count);
    }
    
    @Override
    public RFuture<Boolean> removeAsync(final Object o) {
        final String name = this.getRawName(o);
        return this.commandExecutor.writeAsync(name, this.codec, RedisCommands.SREM_SINGLE, name, this.encode(o));
    }
    
    @Override
    public boolean remove(final Object value) {
        return this.get(this.removeAsync(value));
    }
    
    @Override
    public RFuture<Boolean> moveAsync(final String destination, final V member) {
        final String name = this.getRawName(member);
        return this.commandExecutor.writeAsync(name, this.codec, RedisCommands.SMOVE, name, destination, this.encode(member));
    }
    
    @Override
    public boolean move(final String destination, final V member) {
        return this.get(this.moveAsync(destination, member));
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
        final String tempName = RedissonObject.suffixName(this.getRawName(), "redisson_temp");
        return this.commandExecutor.evalWriteAsync(this.getRawName(), this.codec, RedisCommands.EVAL_BOOLEAN, "for i=1, #ARGV, 5000 do redis.call('sadd', KEYS[2], unpack(ARGV, i, math.min(i+4999, #ARGV))); end; local size = redis.call('sdiff', KEYS[2], KEYS[1]);redis.call('del', KEYS[2]); return #size == 0 and 1 or 0; ", Arrays.asList(this.getRawName(), tempName), this.encode(c).toArray());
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
        final List<Object> args = new ArrayList<Object>(c.size() + 1);
        args.add(this.getRawName());
        this.encode(args, c);
        return this.commandExecutor.writeAsync(this.getRawName(), this.codec, RedisCommands.SADD_BOOL, args.toArray());
    }
    
    @Override
    public RFuture<Integer> addAllCountedAsync(final Collection<? extends V> c) {
        if (c.isEmpty()) {
            return new CompletableFutureWrapper<Integer>(0);
        }
        final List<Object> args = new ArrayList<Object>(c.size() + 1);
        args.add(this.getRawName());
        this.encode(args, c);
        return this.commandExecutor.writeAsync(this.getRawName(), this.codec, RedisCommands.SADD, args.toArray());
    }
    
    @Override
    public int addAllCounted(final Collection<? extends V> c) {
        return this.get(this.addAllCountedAsync(c));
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
        final String tempName = RedissonObject.suffixName(this.getRawName(), "redisson_temp");
        return this.commandExecutor.evalWriteAsync(this.getRawName(), this.codec, RedisCommands.EVAL_BOOLEAN, "for i=1, #ARGV, 5000 do redis.call('sadd', KEYS[2], unpack(ARGV, i, math.min(i+4999, #ARGV))); end; local prevSize = redis.call('scard', KEYS[1]); local size = redis.call('sinterstore', KEYS[1], KEYS[1], KEYS[2]);redis.call('del', KEYS[2]); return size ~= prevSize and 1 or 0; ", Arrays.asList(this.getRawName(), tempName), this.encode(c).toArray());
    }
    
    @Override
    public RFuture<Boolean> removeAllAsync(final Collection<?> c) {
        if (c.isEmpty()) {
            return new CompletableFutureWrapper<Boolean>(false);
        }
        final List<Object> args = new ArrayList<Object>(c.size() + 1);
        args.add(this.getRawName());
        this.encode(args, c);
        return this.commandExecutor.writeAsync(this.getRawName(), this.codec, RedisCommands.SREM_SINGLE, args.toArray());
    }
    
    @Override
    public int removeAllCounted(final Collection<? extends V> c) {
        return this.get(this.removeAllCountedAsync(c));
    }
    
    @Override
    public RFuture<Integer> removeAllCountedAsync(final Collection<? extends V> c) {
        if (c.isEmpty()) {
            return new CompletableFutureWrapper<Integer>(0);
        }
        final List<Object> args = new ArrayList<Object>(c.size() + 1);
        args.add(this.getRawName());
        this.encode(args, c);
        return this.commandExecutor.writeAsync(this.getRawName(), this.codec, RedisCommands.SREM, args.toArray());
    }
    
    @Override
    public RFuture<List<V>> containsEachAsync(final Collection<V> c) {
        if (c.isEmpty()) {
            return new CompletableFutureWrapper<List<V>>(Collections.emptyList());
        }
        final List<Object> args = new ArrayList<Object>(c.size() + 1);
        args.add(this.getRawName());
        this.encode(args, c);
        return this.commandExecutor.readAsync(this.getRawName(), LongCodec.INSTANCE, new RedisCommand<Object>("SMISMEMBER", (MultiDecoder<Object>)new ContainsDecoder((Collection<Object>)c)), args.toArray());
    }
    
    @Override
    public boolean removeAll(final Collection<?> c) {
        return this.get(this.removeAllAsync(c));
    }
    
    @Override
    public int union(final String... names) {
        return this.get(this.unionAsync(names));
    }
    
    @Override
    public RFuture<Integer> unionAsync(final String... names) {
        final List<Object> args = new ArrayList<Object>(names.length + 1);
        args.add(this.getRawName());
        args.addAll(this.map(names));
        return this.commandExecutor.writeAsync(this.getRawName(), this.codec, RedisCommands.SUNIONSTORE_INT, args.toArray());
    }
    
    @Override
    public Set<V> readUnion(final String... names) {
        return this.get(this.readUnionAsync(names));
    }
    
    @Override
    public RFuture<Set<V>> readUnionAsync(final String... names) {
        final List<Object> args = new ArrayList<Object>(names.length + 1);
        args.add(this.getRawName());
        args.addAll(this.map(names));
        return this.commandExecutor.readAsync(this.getRawName(), this.codec, RedisCommands.SUNION, args.toArray());
    }
    
    @Override
    public int diff(final String... names) {
        return this.get(this.diffAsync(names));
    }
    
    @Override
    public RFuture<Integer> diffAsync(final String... names) {
        final List<Object> args = new ArrayList<Object>(names.length + 1);
        args.add(this.getRawName());
        args.addAll(this.map(names));
        return this.commandExecutor.writeAsync(this.getRawName(), this.codec, RedisCommands.SDIFFSTORE_INT, args.toArray());
    }
    
    @Override
    public Set<V> readDiff(final String... names) {
        return this.get(this.readDiffAsync(names));
    }
    
    @Override
    public RFuture<Set<V>> readDiffAsync(final String... names) {
        final List<Object> args = new ArrayList<Object>(names.length + 1);
        args.add(this.getRawName());
        args.addAll(this.map(names));
        return this.commandExecutor.readAsync(this.getRawName(), this.codec, RedisCommands.SDIFF, args.toArray());
    }
    
    @Override
    public int intersection(final String... names) {
        return this.get(this.intersectionAsync(names));
    }
    
    @Override
    public RFuture<Integer> intersectionAsync(final String... names) {
        final List<Object> args = new ArrayList<Object>(names.length + 1);
        args.add(this.getRawName());
        args.addAll(this.map(names));
        return this.commandExecutor.writeAsync(this.getRawName(), this.codec, RedisCommands.SINTERSTORE_INT, args.toArray());
    }
    
    @Override
    public Set<V> readIntersection(final String... names) {
        return this.get(this.readIntersectionAsync(names));
    }
    
    @Override
    public RFuture<Set<V>> readIntersectionAsync(final String... names) {
        final List<Object> args = new ArrayList<Object>(names.length + 1);
        args.add(this.getRawName());
        args.addAll(this.map(names));
        return this.commandExecutor.readAsync(this.getRawName(), this.codec, RedisCommands.SINTER, args.toArray());
    }
    
    @Override
    public Integer countIntersection(final String... names) {
        return this.get(this.countIntersectionAsync(names));
    }
    
    @Override
    public RFuture<Integer> countIntersectionAsync(final String... names) {
        return this.countIntersectionAsync(0, names);
    }
    
    @Override
    public Integer countIntersection(final int limit, final String... names) {
        return this.get(this.countIntersectionAsync(limit, names));
    }
    
    @Override
    public RFuture<Integer> countIntersectionAsync(final int limit, final String... names) {
        final List<Object> args = new ArrayList<Object>(names.length + 1);
        args.add(names.length + 1);
        args.add(this.getRawName());
        args.addAll(this.map(names));
        if (limit > 0) {
            args.add("LIMIT");
            args.add(limit);
        }
        return this.commandExecutor.writeAsync(this.getRawName(), this.codec, RedisCommands.SINTERCARD_INT, args.toArray());
    }
    
    @Override
    public void clear() {
        this.delete();
    }
    
    @Override
    public String toString() {
        final Iterator<V> it = this.iterator();
        if (!it.hasNext()) {
            return "[]";
        }
        final StringBuilder sb = new StringBuilder();
        sb.append('[');
        while (true) {
            final V e = it.next();
            sb.append((e == this) ? "(this Collection)" : e);
            if (!it.hasNext()) {
                break;
            }
            sb.append(',').append(' ');
        }
        return sb.append(']').toString();
    }
    
    @Override
    public Set<V> readSort(final SortOrder order) {
        return this.get(this.readSortAsync(order));
    }
    
    @Override
    public RFuture<Set<V>> readSortAsync(final SortOrder order) {
        return this.commandExecutor.readAsync(this.getRawName(), this.codec, RedisCommands.SORT_SET, this.getRawName(), order);
    }
    
    @Override
    public Set<V> readSort(final SortOrder order, final int offset, final int count) {
        return this.get(this.readSortAsync(order, offset, count));
    }
    
    @Override
    public RFuture<Set<V>> readSortAsync(final SortOrder order, final int offset, final int count) {
        return this.commandExecutor.readAsync(this.getRawName(), this.codec, RedisCommands.SORT_SET, this.getRawName(), "LIMIT", offset, count, order);
    }
    
    @Override
    public Set<V> readSort(final String byPattern, final SortOrder order) {
        return this.get(this.readSortAsync(byPattern, order));
    }
    
    @Override
    public RFuture<Set<V>> readSortAsync(final String byPattern, final SortOrder order) {
        return this.commandExecutor.readAsync(this.getRawName(), this.codec, RedisCommands.SORT_SET, this.getRawName(), "BY", byPattern, order);
    }
    
    @Override
    public Set<V> readSort(final String byPattern, final SortOrder order, final int offset, final int count) {
        return this.get(this.readSortAsync(byPattern, order, offset, count));
    }
    
    @Override
    public RFuture<Set<V>> readSortAsync(final String byPattern, final SortOrder order, final int offset, final int count) {
        return this.commandExecutor.readAsync(this.getRawName(), this.codec, RedisCommands.SORT_SET, this.getRawName(), "BY", byPattern, "LIMIT", offset, count, order);
    }
    
    @Override
    public <T> Collection<T> readSort(final String byPattern, final List<String> getPatterns, final SortOrder order) {
        return this.get(this.readSortAsync(byPattern, getPatterns, order));
    }
    
    @Override
    public <T> RFuture<Collection<T>> readSortAsync(final String byPattern, final List<String> getPatterns, final SortOrder order) {
        return this.readSortAsync(byPattern, getPatterns, order, -1, -1);
    }
    
    @Override
    public <T> Collection<T> readSort(final String byPattern, final List<String> getPatterns, final SortOrder order, final int offset, final int count) {
        return this.get(this.readSortAsync(byPattern, getPatterns, order, offset, count));
    }
    
    @Override
    public <T> RFuture<Collection<T>> readSortAsync(final String byPattern, final List<String> getPatterns, final SortOrder order, final int offset, final int count) {
        return this.readSortAsync(byPattern, getPatterns, order, offset, count, false);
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
    public RFuture<Set<V>> readSortAlphaAsync(final SortOrder order) {
        return this.commandExecutor.readAsync(this.getRawName(), this.codec, RedisCommands.SORT_SET, this.getRawName(), "ALPHA", order);
    }
    
    @Override
    public RFuture<Set<V>> readSortAlphaAsync(final SortOrder order, final int offset, final int count) {
        return this.commandExecutor.readAsync(this.getRawName(), this.codec, RedisCommands.SORT_SET, this.getRawName(), "LIMIT", offset, count, "ALPHA", order);
    }
    
    @Override
    public RFuture<Set<V>> readSortAlphaAsync(final String byPattern, final SortOrder order) {
        return this.commandExecutor.readAsync(this.getRawName(), this.codec, RedisCommands.SORT_SET, this.getRawName(), "BY", byPattern, "ALPHA", order);
    }
    
    @Override
    public RFuture<Set<V>> readSortAlphaAsync(final String byPattern, final SortOrder order, final int offset, final int count) {
        return this.commandExecutor.readAsync(this.getRawName(), this.codec, RedisCommands.SORT_SET, this.getRawName(), "BY", byPattern, "LIMIT", offset, count, "ALPHA", order);
    }
    
    @Override
    public <T> RFuture<Collection<T>> readSortAlphaAsync(final String byPattern, final List<String> getPatterns, final SortOrder order) {
        return this.readSortAlphaAsync(byPattern, getPatterns, order, -1, -1);
    }
    
    @Override
    public <T> RFuture<Collection<T>> readSortAlphaAsync(final String byPattern, final List<String> getPatterns, final SortOrder order, final int offset, final int count) {
        return this.readSortAsync(byPattern, getPatterns, order, offset, count, true);
    }
    
    @Override
    public int sortTo(final String destName, final SortOrder order) {
        return this.get(this.sortToAsync(destName, order));
    }
    
    @Override
    public RFuture<Integer> sortToAsync(final String destName, final SortOrder order) {
        return this.sortToAsync(destName, null, Collections.emptyList(), order, -1, -1);
    }
    
    @Override
    public int sortTo(final String destName, final SortOrder order, final int offset, final int count) {
        return this.get(this.sortToAsync(destName, order, offset, count));
    }
    
    @Override
    public RFuture<Integer> sortToAsync(final String destName, final SortOrder order, final int offset, final int count) {
        return this.sortToAsync(destName, null, Collections.emptyList(), order, offset, count);
    }
    
    @Override
    public int sortTo(final String destName, final String byPattern, final SortOrder order, final int offset, final int count) {
        return this.get(this.sortToAsync(destName, byPattern, order, offset, count));
    }
    
    @Override
    public int sortTo(final String destName, final String byPattern, final SortOrder order) {
        return this.get(this.sortToAsync(destName, byPattern, order));
    }
    
    @Override
    public RFuture<Integer> sortToAsync(final String destName, final String byPattern, final SortOrder order) {
        return this.sortToAsync(destName, byPattern, Collections.emptyList(), order, -1, -1);
    }
    
    @Override
    public RFuture<Integer> sortToAsync(final String destName, final String byPattern, final SortOrder order, final int offset, final int count) {
        return this.sortToAsync(destName, byPattern, Collections.emptyList(), order, offset, count);
    }
    
    @Override
    public int sortTo(final String destName, final String byPattern, final List<String> getPatterns, final SortOrder order) {
        return this.get(this.sortToAsync(destName, byPattern, getPatterns, order));
    }
    
    @Override
    public RFuture<Integer> sortToAsync(final String destName, final String byPattern, final List<String> getPatterns, final SortOrder order) {
        return this.sortToAsync(destName, byPattern, getPatterns, order, -1, -1);
    }
    
    @Override
    public int sortTo(final String destName, final String byPattern, final List<String> getPatterns, final SortOrder order, final int offset, final int count) {
        return this.get(this.sortToAsync(destName, byPattern, getPatterns, order, offset, count));
    }
    
    @Override
    public RFuture<Integer> sortToAsync(final String destName, final String byPattern, final List<String> getPatterns, final SortOrder order, final int offset, final int count) {
        final List<Object> params = new ArrayList<Object>();
        params.add(this.getRawName());
        if (byPattern != null) {
            params.add("BY");
            params.add(byPattern);
        }
        if (offset != -1 && count != -1) {
            params.add("LIMIT");
        }
        if (offset != -1) {
            params.add(offset);
        }
        if (count != -1) {
            params.add(count);
        }
        for (final String pattern : getPatterns) {
            params.add("GET");
            params.add(pattern);
        }
        params.add(order);
        params.add("STORE");
        params.add(destName);
        return this.commandExecutor.writeAsync(this.getRawName(), this.codec, RedisCommands.SORT_TO, params.toArray());
    }
    
    @Override
    public boolean tryAdd(final V... values) {
        return this.get(this.tryAddAsync(values));
    }
    
    @Override
    public List<V> containsEach(final Collection<V> c) {
        return this.get(this.containsEachAsync(c));
    }
    
    @Override
    public RFuture<Boolean> tryAddAsync(final V... values) {
        return this.commandExecutor.evalWriteAsync(this.getRawName(), this.codec, RedisCommands.EVAL_BOOLEAN, "for i, v in ipairs(ARGV) do if redis.call('sismember', KEYS[1], v) == 1 then return 0; end; end; for i=1, #ARGV, 5000 do redis.call('sadd', KEYS[1], unpack(ARGV, i, math.min(i+4999, #ARGV))); end; return 1; ", Arrays.asList(this.getRawName()), this.encode(Arrays.asList(values)).toArray());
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
    public RFuture<ScanResult<Object>> scanIteratorAsync(final String name, final RedisClient client, final String startPos, final String pattern, final int count) {
        if (pattern == null) {
            return this.commandExecutor.readAsync(client, name, this.codec, RedisCommands.SSCAN, name, startPos, "COUNT", count);
        }
        return this.commandExecutor.readAsync(client, name, this.codec, RedisCommands.SSCAN, name, startPos, "MATCH", pattern, "COUNT", count);
    }
    
    private <T> RFuture<Collection<T>> readSortAsync(final String byPattern, final List<String> getPatterns, final SortOrder order, final int offset, final int count, final boolean alpha) {
        final List<Object> params = new ArrayList<Object>();
        params.add(this.getRawName());
        if (byPattern != null) {
            params.add("BY");
            params.add(byPattern);
        }
        if (offset != -1 && count != -1) {
            params.add("LIMIT");
        }
        if (offset != -1) {
            params.add(offset);
        }
        if (count != -1) {
            params.add(count);
        }
        if (getPatterns != null) {
            for (final String pattern : getPatterns) {
                params.add("GET");
                params.add(pattern);
            }
        }
        if (alpha) {
            params.add("ALPHA");
        }
        if (order != null) {
            params.add(order);
        }
        return this.commandExecutor.readAsync(this.getRawName(), this.codec, RedisCommands.SORT_SET, params.toArray());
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
    public int addListener(final ObjectListener listener) {
        if (listener instanceof SetAddListener) {
            return this.addListener("__keyevent@*:sadd", (SetAddListener)listener, SetAddListener::onAdd);
        }
        if (listener instanceof SetRemoveListener) {
            return this.addListener("__keyevent@*:srem", (SetRemoveListener)listener, SetRemoveListener::onRemove);
        }
        if (listener instanceof SetRemoveRandomListener) {
            return this.addListener("__keyevent@*:spop", (SetRemoveRandomListener)listener, SetRemoveRandomListener::onRandomRemove);
        }
        if (listener instanceof TrackingListener) {
            return this.addTrackingListener((TrackingListener)listener);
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
        if (listener instanceof SetRemoveRandomListener) {
            return this.addListenerAsync("__keyevent@*:spop", (SetRemoveRandomListener)listener, SetRemoveRandomListener::onRandomRemove);
        }
        if (listener instanceof TrackingListener) {
            return this.addTrackingListenerAsync((TrackingListener)listener);
        }
        return super.addListenerAsync(listener);
    }
    
    @Override
    public void removeListener(final int listenerId) {
        this.removeTrackingListener(listenerId);
        this.removeListener(listenerId, "__keyevent@*:sadd", "__keyevent@*:srem", "__keyevent@*:spop");
        super.removeListener(listenerId);
    }
    
    @Override
    public RFuture<Void> removeListenerAsync(final int listenerId) {
        final RFuture<Void> f1 = this.removeTrackingListenerAsync(listenerId);
        final RFuture<Void> f2 = this.removeListenerAsync(listenerId, "__keyevent@*:sadd", "__keyevent@*:srem", "__keyevent@*:spop");
        return new CompletableFutureWrapper<Void>(CompletableFuture.allOf(f1.toCompletableFuture(), f2.toCompletableFuture()));
    }
}
