// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson;

import java.util.concurrent.TimeUnit;
import java.time.Instant;
import java.util.Date;
import java.time.Duration;
import java.util.function.Predicate;
import java.util.concurrent.CompletableFuture;
import ru.elementcraft.commons.__libraries__.org.redisson.api.listener.TrackingListener;
import ru.elementcraft.commons.__libraries__.org.redisson.api.listener.ListInsertListener;
import ru.elementcraft.commons.__libraries__.org.redisson.api.listener.ListSetListener;
import ru.elementcraft.commons.__libraries__.org.redisson.api.listener.ListTrimListener;
import ru.elementcraft.commons.__libraries__.org.redisson.api.listener.ListRemoveListener;
import ru.elementcraft.commons.__libraries__.org.redisson.api.listener.ListAddListener;
import ru.elementcraft.commons.__libraries__.org.redisson.api.ObjectListener;
import ru.elementcraft.commons.__libraries__.org.redisson.api.SortOrder;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RList;
import ru.elementcraft.commons.__libraries__.org.redisson.iterator.RedissonListIterator;
import java.util.ListIterator;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.convertor.IntegerReplayConvertor;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.convertor.Convertor;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.convertor.BooleanNumberReplayConvertor;
import java.util.concurrent.CompletionStage;
import java.util.concurrent.CompletionException;
import ru.elementcraft.commons.__libraries__.org.redisson.client.RedisException;
import java.util.Arrays;
import ru.elementcraft.commons.__libraries__.org.redisson.client.RedisClient;
import ru.elementcraft.commons.__libraries__.org.redisson.iterator.RedissonBaseIterator;
import java.util.ArrayList;
import java.util.Collections;
import ru.elementcraft.commons.__libraries__.org.redisson.misc.CompletableFutureWrapper;
import java.util.Collection;
import java.util.List;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.RedisCommand;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.RedisCommands;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RFuture;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RObject;
import ru.elementcraft.commons.__libraries__.org.redisson.mapreduce.RedissonCollectionMapReduce;
import ru.elementcraft.commons.__libraries__.org.redisson.api.mapreduce.RCollectionMapReduce;
import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.Codec;
import ru.elementcraft.commons.__libraries__.org.redisson.command.CommandAsyncExecutor;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RedissonClient;

public class BaseRedissonList<V> extends RedissonExpirable
{
    private RedissonClient redisson;
    
    BaseRedissonList(final CommandAsyncExecutor commandExecutor, final String name, final RedissonClient redisson) {
        super(commandExecutor, name);
        this.redisson = redisson;
    }
    
    BaseRedissonList(final Codec codec, final CommandAsyncExecutor commandExecutor, final String name, final RedissonClient redisson) {
        super(codec, commandExecutor, name);
        this.redisson = redisson;
    }
    
    public <KOut, VOut> RCollectionMapReduce<V, KOut, VOut> mapReduce() {
        return new RedissonCollectionMapReduce<V, KOut, VOut>(this, this.redisson, this.commandExecutor);
    }
    
    public int size() {
        return this.get(this.sizeAsync());
    }
    
    public RFuture<Integer> sizeAsync() {
        return this.commandExecutor.readAsync(this.getRawName(), this.codec, RedisCommands.LLEN_INT, this.getRawName());
    }
    
    public boolean isEmpty() {
        return this.size() == 0;
    }
    
    public boolean contains(final Object o) {
        return this.get(this.containsAsync(o));
    }
    
    public Iterator<V> iterator() {
        return this.listIterator();
    }
    
    public Object[] toArray() {
        final List<V> list = this.readAll();
        return list.toArray();
    }
    
    public List<V> readAll() {
        return this.get(this.readAllAsync());
    }
    
    public RFuture<List<V>> readAllAsync() {
        return this.commandExecutor.readAsync(this.getRawName(), this.codec, RedisCommands.LRANGE, this.getRawName(), 0, -1);
    }
    
    public <T> T[] toArray(final T[] a) {
        final List<V> list = this.readAll();
        return list.toArray(a);
    }
    
    public boolean add(final V e) {
        return this.get(this.addAsync(e));
    }
    
    public RFuture<Boolean> addAsync(final V e) {
        return this.addAsync(e, RedisCommands.RPUSH_BOOLEAN);
    }
    
    protected <T> RFuture<T> addAsync(final V e, final RedisCommand<T> command) {
        return this.commandExecutor.writeAsync(this.getRawName(), this.codec, command, this.getRawName(), this.encode(e));
    }
    
    public boolean remove(final Object o) {
        return this.get(this.removeAsync(o));
    }
    
    public RFuture<Boolean> removeAsync(final Object o) {
        return this.removeAsync(o, 1);
    }
    
    public RFuture<Boolean> removeAsync(final Object o, final int count) {
        return this.commandExecutor.writeAsync(this.getRawName(), this.codec, RedisCommands.LREM, this.getRawName(), count, this.encode(o));
    }
    
    public boolean remove(final Object o, final int count) {
        return this.get(this.removeAsync(o, count));
    }
    
    public RFuture<Boolean> containsAllAsync(final Collection<?> c) {
        if (c.isEmpty()) {
            return new CompletableFutureWrapper<Boolean>(true);
        }
        return this.commandExecutor.evalReadAsync(this.getRawName(), this.codec, RedisCommands.EVAL_BOOLEAN, "local items = redis.call('lrange', KEYS[1], 0, -1) for i=1, #items do for j = #ARGV, 1, -1 do if items[i] == ARGV[j] then table.remove(ARGV, j) end end end return #ARGV == 0 and 1 or 0", (List<Object>)Collections.singletonList(this.getRawName()), this.encode(c).toArray());
    }
    
    public boolean containsAll(final Collection<?> c) {
        return this.get(this.containsAllAsync(c));
    }
    
    public boolean addAll(final Collection<? extends V> c) {
        return this.get(this.addAllAsync(c));
    }
    
    public RFuture<Boolean> addAllAsync(final Collection<? extends V> c) {
        if (c.isEmpty()) {
            return new CompletableFutureWrapper<Boolean>(false);
        }
        final List<Object> args = new ArrayList<Object>(c.size() + 1);
        args.add(this.getRawName());
        this.encode(args, c);
        return this.commandExecutor.writeAsync(this.getRawName(), this.codec, RedisCommands.RPUSH_BOOLEAN, args.toArray());
    }
    
    public RFuture<Boolean> addAllAsync(final int index, final Collection<? extends V> coll) {
        if (index < 0) {
            throw new IndexOutOfBoundsException("index: " + index);
        }
        if (coll.isEmpty()) {
            return new CompletableFutureWrapper<Boolean>(false);
        }
        if (index == 0) {
            final List<Object> elements = new ArrayList<Object>();
            this.encode(elements, coll);
            Collections.reverse(elements);
            elements.add(0, this.getRawName());
            return this.commandExecutor.writeAsync(this.getRawName(), this.codec, RedisCommands.LPUSH_BOOLEAN, elements.toArray());
        }
        final List<Object> args = new ArrayList<Object>(coll.size() + 1);
        args.add(index);
        this.encode(args, coll);
        return this.commandExecutor.evalWriteNoRetryAsync(this.getRawName(), this.codec, RedisCommands.EVAL_BOOLEAN, "local ind = table.remove(ARGV, 1); local size = redis.call('llen', KEYS[1]); assert(tonumber(ind) <= size, 'index: ' .. ind .. ' but current size: ' .. size); local tail = redis.call('lrange', KEYS[1], ind, -1); redis.call('ltrim', KEYS[1], 0, ind - 1); for i=1, #ARGV, 5000 do redis.call('rpush', KEYS[1], unpack(ARGV, i, math.min(i+4999, #ARGV))); end if #tail > 0 then for i=1, #tail, 5000 do redis.call('rpush', KEYS[1], unpack(tail, i, math.min(i+4999, #tail))); end end;return 1;", (List<Object>)Collections.singletonList(this.getRawName()), args.toArray());
    }
    
    public boolean addAll(final int index, final Collection<? extends V> coll) {
        return this.get(this.addAllAsync(index, coll));
    }
    
    public RFuture<Boolean> removeAllAsync(final Collection<?> c) {
        if (c.isEmpty()) {
            return new CompletableFutureWrapper<Boolean>(false);
        }
        return this.commandExecutor.evalWriteAsync(this.getRawName(), this.codec, RedisCommands.EVAL_BOOLEAN, "local v = 0 for i = 1, #ARGV, 1 do if redis.call('lrem', KEYS[1], 0, ARGV[i]) == 1 then v = 1 end end return v ", (List<Object>)Collections.singletonList(this.getRawName()), this.encode(c).toArray());
    }
    
    public boolean removeAll(final Collection<?> c) {
        return this.get(this.removeAllAsync(c));
    }
    
    public boolean retainAll(final Collection<?> c) {
        return this.get(this.retainAllAsync(c));
    }
    
    public RFuture<Boolean> retainAllAsync(final Collection<?> c) {
        if (c.isEmpty()) {
            return this.deleteAsync();
        }
        return this.commandExecutor.evalWriteAsync(this.getRawName(), this.codec, RedisCommands.EVAL_BOOLEAN, "local changed = 0 local items = redis.call('lrange', KEYS[1], 0, -1) local i = 1 while i <= #items do local element = items[i] local isInAgrs = false for j = 1, #ARGV, 1 do if ARGV[j] == element then isInAgrs = true break end end if isInAgrs == false then redis.call('LREM', KEYS[1], 0, element) changed = 1 end i = i + 1 end return changed ", (List<Object>)Collections.singletonList(this.getRawName()), this.encode(c).toArray());
    }
    
    public void clear() {
        this.delete();
    }
    
    public RFuture<V> getAsync(final int index) {
        return this.commandExecutor.readAsync(this.getRawName(), this.codec, RedisCommands.LINDEX, this.getRawName(), index);
    }
    
    public List<V> get(final int... indexes) {
        return this.get(this.getAsync(indexes));
    }
    
    public Iterator<V> distributedIterator(final int count) {
        final String iteratorName = "__redisson_list_cursor_{" + this.getRawName() + "}";
        return this.distributedIterator(iteratorName, count);
    }
    
    public Iterator<V> distributedIterator(final String iteratorName, final int count) {
        return (Iterator<V>)new RedissonBaseIterator<V>() {
            @Override
            protected ScanResult<Object> iterator(final RedisClient client, final String nextIterPos) {
                return BaseRedissonList.this.distributedScanIterator(iteratorName, count);
            }
            
            @Override
            protected void remove(final Object value) {
                BaseRedissonList.this.remove(value);
            }
        };
    }
    
    private ScanResult<Object> distributedScanIterator(final String iteratorName, final int count) {
        return this.get(this.distributedScanIteratorAsync(iteratorName, count));
    }
    
    private RFuture<ScanResult<Object>> distributedScanIteratorAsync(final String iteratorName, final int count) {
        return this.commandExecutor.evalWriteAsync(this.getRawName(), this.codec, RedisCommands.EVAL_SCAN, "local start_index = redis.call('get', KEYS[2]); if start_index ~= false then start_index = tonumber(start_index); else start_index = 0;end;if start_index == -1 then return {'0', {}};end;local end_index = start_index + ARGV[1];local result; result = redis.call('lrange', KEYS[1], start_index, end_index - 1); if end_index > redis.call('llen', KEYS[1]) then end_index = -1;end; redis.call('setex', KEYS[2], 3600, end_index);return {tostring(end_index), result};", Arrays.asList(this.getRawName(), iteratorName), count);
    }
    
    public RFuture<List<V>> getAsync(final int... indexes) {
        final List<Integer> params = new ArrayList<Integer>();
        for (final Integer index : indexes) {
            params.add(index);
        }
        return this.commandExecutor.evalReadAsync(this.getRawName(), this.codec, RedisCommands.EVAL_LIST, "local result = {}; for i = 1, #ARGV, 1 do local value = redis.call('lindex', KEYS[1], ARGV[i]);table.insert(result, value);end; return result;", (List<Object>)Collections.singletonList(this.getRawName()), params.toArray());
    }
    
    public V get(final int index) {
        return this.getValue(index);
    }
    
    V getValue(final int index) {
        return this.get(this.getAsync(index));
    }
    
    public V set(final int index, final V element) {
        try {
            return this.get((RFuture<V>)this.setAsync(index, (V)element));
        }
        catch (final RedisException e) {
            if (e.getCause() instanceof IndexOutOfBoundsException) {
                throw (IndexOutOfBoundsException)e.getCause();
            }
            throw e;
        }
    }
    
    public RFuture<V> setAsync(final int index, final V element) {
        final RFuture<V> future = this.commandExecutor.evalWriteAsync(this.getRawName(), this.codec, RedisCommands.EVAL_OBJECT, "local v = redis.call('lindex', KEYS[1], ARGV[1]); redis.call('lset', KEYS[1], ARGV[1], ARGV[2]); return v", (List<Object>)Collections.singletonList(this.getRawName()), index, this.encode(element));
        final CompletionStage<V> f = future.handle((res, e) -> {
            if (e != null) {
                if (e.getMessage().contains("ERR index out of range")) {
                    new CompletionException(new IndexOutOfBoundsException("index out of range"));
                    throw;
                }
                else {
                    throw new CompletionException(e);
                }
            }
            else {
                return res;
            }
        });
        return new CompletableFutureWrapper<V>(f);
    }
    
    public void fastSet(final int index, final V element) {
        this.get(this.fastSetAsync(index, element));
    }
    
    public RFuture<Void> fastSetAsync(final int index, final V element) {
        return this.commandExecutor.writeAsync(this.getRawName(), this.codec, RedisCommands.LSET, this.getRawName(), index, this.encode(element));
    }
    
    public void add(final int index, final V element) {
        this.addAll(index, (Collection<? extends V>)Collections.singleton(element));
    }
    
    public RFuture<Boolean> addAsync(final int index, final V element) {
        return this.addAllAsync(index, (Collection<? extends V>)Collections.singleton(element));
    }
    
    public V remove(final int index) {
        return this.get(this.removeAsync(index));
    }
    
    public RFuture<V> removeAsync(final int index) {
        if (index == 0) {
            return this.commandExecutor.writeAsync(this.getRawName(), this.codec, RedisCommands.LPOP, this.getRawName());
        }
        return this.commandExecutor.evalWriteAsync(this.getRawName(), this.codec, RedisCommands.EVAL_OBJECT, "local v = redis.call('lindex', KEYS[1], ARGV[1]); redis.call('lset', KEYS[1], ARGV[1], 'DELETED_BY_REDISSON');redis.call('lrem', KEYS[1], 1, 'DELETED_BY_REDISSON');return v", (List<Object>)Collections.singletonList(this.getRawName()), index);
    }
    
    public void fastRemove(final int index) {
        this.get(this.fastRemoveAsync(index));
    }
    
    public RFuture<Void> fastRemoveAsync(final int index) {
        return this.commandExecutor.evalWriteAsync(this.getRawName(), this.codec, RedisCommands.EVAL_VOID, "redis.call('lset', KEYS[1], ARGV[1], 'DELETED_BY_REDISSON');redis.call('lrem', KEYS[1], 1, 'DELETED_BY_REDISSON');", (List<Object>)Collections.singletonList(this.getRawName()), index);
    }
    
    public int indexOf(final Object o) {
        return this.get(this.indexOfAsync(o));
    }
    
    public RFuture<Boolean> containsAsync(final Object o) {
        return this.indexOfAsync(o, (Convertor<Boolean>)new BooleanNumberReplayConvertor(-1L));
    }
    
    public <R> RFuture<R> indexOfAsync(final Object o, final Convertor<R> convertor) {
        return this.commandExecutor.evalReadAsync(this.getRawName(), this.codec, new RedisCommand<Object>("EVAL", (Convertor<Object>)convertor), "local key = KEYS[1] local obj = ARGV[1] local items = redis.call('lrange', key, 0, -1) for i=1,#items do if items[i] == obj then return i - 1 end end return -1", (List<Object>)Collections.singletonList(this.getRawName()), this.encode(o));
    }
    
    public RFuture<Integer> indexOfAsync(final Object o) {
        return this.indexOfAsync(o, (Convertor<Integer>)new IntegerReplayConvertor());
    }
    
    public int lastIndexOf(final Object o) {
        return this.get(this.lastIndexOfAsync(o));
    }
    
    public RFuture<Integer> lastIndexOfAsync(final Object o) {
        return this.commandExecutor.evalReadAsync(this.getRawName(), this.codec, RedisCommands.EVAL_INTEGER, "local key = KEYS[1] local obj = ARGV[1] local items = redis.call('lrange', key, 0, -1) for i = #items, 1, -1 do if items[i] == obj then return i - 1 end end return -1", (List<Object>)Collections.singletonList(this.getRawName()), this.encode(o));
    }
    
    public <R> RFuture<R> lastIndexOfAsync(final Object o, final Convertor<R> convertor) {
        return this.commandExecutor.evalReadAsync(this.getRawName(), this.codec, new RedisCommand<Object>("EVAL", (Convertor<Object>)convertor), "local key = KEYS[1] local obj = ARGV[1] local items = redis.call('lrange', key, 0, -1) for i = #items, 1, -1 do if items[i] == obj then return i - 1 end end return -1", (List<Object>)Collections.singletonList(this.getRawName()), this.encode(o));
    }
    
    public void trim(final int fromIndex, final int toIndex) {
        this.get(this.trimAsync(fromIndex, toIndex));
    }
    
    public RFuture<Void> trimAsync(final int fromIndex, final int toIndex) {
        return this.commandExecutor.writeAsync(this.getRawName(), this.codec, RedisCommands.LTRIM, this.getRawName(), fromIndex, toIndex);
    }
    
    public ListIterator<V> listIterator() {
        return this.listIterator(0);
    }
    
    public ListIterator<V> listIterator(final int ind) {
        return new RedissonListIterator<V>(ind) {
            @Override
            public V getValue(final int index) {
                return BaseRedissonList.this.getValue(index);
            }
            
            @Override
            public V remove(final int index) {
                return BaseRedissonList.this.remove(index);
            }
            
            @Override
            public void fastSet(final int index, final V value) {
                BaseRedissonList.this.fastSet(index, value);
            }
            
            @Override
            public void add(final int index, final V value) {
                BaseRedissonList.this.add(index, value);
            }
        };
    }
    
    public RList<V> subList(final int fromIndex, final int toIndex) {
        final int size = this.size();
        if (fromIndex < 0 || toIndex > size) {
            throw new IndexOutOfBoundsException("fromIndex: " + fromIndex + " toIndex: " + toIndex + " size: " + size);
        }
        if (fromIndex > toIndex) {
            throw new IllegalArgumentException("fromIndex: " + fromIndex + " toIndex: " + toIndex);
        }
        return new RedissonSubList<V>(this.codec, this.commandExecutor, this.getRawName(), fromIndex, toIndex);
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
    public boolean equals(final Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof List)) {
            return false;
        }
        final Iterator<V> e1 = this.iterator();
        final Iterator<?> e2 = ((List)o).iterator();
        while (e1.hasNext() && e2.hasNext()) {
            final V o2 = e1.next();
            final Object o3 = e2.next();
            if (o2 == null) {
                if (o3 == null) {
                    continue;
                }
                return false;
            }
            else {
                if (!o2.equals(o3)) {
                    return false;
                }
                continue;
            }
        }
        return !e1.hasNext() && !e2.hasNext();
    }
    
    @Override
    public int hashCode() {
        int hashCode = 1;
        final Iterable<V> ii = () -> this.iterator();
        for (final V e : ii) {
            hashCode = 31 * hashCode + ((e == null) ? 0 : e.hashCode());
        }
        return hashCode;
    }
    
    public RFuture<Integer> addAfterAsync(final V elementToFind, final V element) {
        return this.commandExecutor.writeAsync(this.getRawName(), this.codec, RedisCommands.LINSERT_INT, this.getRawName(), "AFTER", this.encode(elementToFind), this.encode(element));
    }
    
    public RFuture<Integer> addBeforeAsync(final V elementToFind, final V element) {
        return this.commandExecutor.writeAsync(this.getRawName(), this.codec, RedisCommands.LINSERT_INT, this.getRawName(), "BEFORE", this.encode(elementToFind), this.encode(element));
    }
    
    public int addAfter(final V elementToFind, final V element) {
        return this.get(this.addAfterAsync(elementToFind, element));
    }
    
    public int addBefore(final V elementToFind, final V element) {
        return this.get(this.addBeforeAsync(elementToFind, element));
    }
    
    public List<V> readSort(final SortOrder order) {
        return this.get(this.readSortAsync(order));
    }
    
    public RFuture<List<V>> readSortAsync(final SortOrder order) {
        return this.commandExecutor.readAsync(this.getRawName(), this.codec, RedisCommands.SORT_LIST, this.getRawName(), order);
    }
    
    public List<V> readSort(final SortOrder order, final int offset, final int count) {
        return this.get(this.readSortAsync(order, offset, count));
    }
    
    public RFuture<List<V>> readSortAsync(final SortOrder order, final int offset, final int count) {
        return this.commandExecutor.readAsync(this.getRawName(), this.codec, RedisCommands.SORT_LIST, this.getRawName(), "LIMIT", offset, count, order);
    }
    
    public List<V> readSort(final String byPattern, final SortOrder order) {
        return this.get(this.readSortAsync(byPattern, order));
    }
    
    public RFuture<List<V>> readSortAsync(final String byPattern, final SortOrder order) {
        return this.commandExecutor.readAsync(this.getRawName(), this.codec, RedisCommands.SORT_LIST, this.getRawName(), "BY", byPattern, order);
    }
    
    public List<V> readSort(final String byPattern, final SortOrder order, final int offset, final int count) {
        return this.get(this.readSortAsync(byPattern, order, offset, count));
    }
    
    public RFuture<List<V>> readSortAsync(final String byPattern, final SortOrder order, final int offset, final int count) {
        return this.commandExecutor.readAsync(this.getRawName(), this.codec, RedisCommands.SORT_LIST, this.getRawName(), "BY", byPattern, "LIMIT", offset, count, order);
    }
    
    public <T> Collection<T> readSort(final String byPattern, final List<String> getPatterns, final SortOrder order) {
        return this.get(this.readSortAsync(byPattern, getPatterns, order));
    }
    
    public <T> RFuture<Collection<T>> readSortAsync(final String byPattern, final List<String> getPatterns, final SortOrder order) {
        return this.readSortAsync(byPattern, getPatterns, order, -1, -1);
    }
    
    public <T> Collection<T> readSort(final String byPattern, final List<String> getPatterns, final SortOrder order, final int offset, final int count) {
        return this.get(this.readSortAsync(byPattern, getPatterns, order, offset, count));
    }
    
    public <T> RFuture<Collection<T>> readSortAsync(final String byPattern, final List<String> getPatterns, final SortOrder order, final int offset, final int count) {
        return this.readSortAsync(byPattern, getPatterns, order, offset, count, false);
    }
    
    public List<V> readSortAlpha(final SortOrder order) {
        return this.get(this.readSortAlphaAsync(order));
    }
    
    public RFuture<List<V>> readSortAlphaAsync(final SortOrder order) {
        return this.commandExecutor.readAsync(this.getRawName(), this.codec, RedisCommands.SORT_LIST, this.getRawName(), "ALPHA", order);
    }
    
    public List<V> readSortAlpha(final SortOrder order, final int offset, final int count) {
        return this.get(this.readSortAlphaAsync(order, offset, count));
    }
    
    public RFuture<List<V>> readSortAlphaAsync(final SortOrder order, final int offset, final int count) {
        return this.commandExecutor.readAsync(this.getRawName(), this.codec, RedisCommands.SORT_LIST, this.getRawName(), "LIMIT", offset, count, "ALPHA", order);
    }
    
    public List<V> readSortAlpha(final String byPattern, final SortOrder order) {
        return this.get(this.readSortAlphaAsync(byPattern, order));
    }
    
    public RFuture<List<V>> readSortAlphaAsync(final String byPattern, final SortOrder order) {
        return this.commandExecutor.readAsync(this.getRawName(), this.codec, RedisCommands.SORT_LIST, this.getRawName(), "BY", byPattern, "ALPHA", order);
    }
    
    public List<V> readSortAlpha(final String byPattern, final SortOrder order, final int offset, final int count) {
        return this.get(this.readSortAlphaAsync(byPattern, order, offset, count));
    }
    
    public RFuture<List<V>> readSortAlphaAsync(final String byPattern, final SortOrder order, final int offset, final int count) {
        return this.commandExecutor.readAsync(this.getRawName(), this.codec, RedisCommands.SORT_LIST, this.getRawName(), "BY", byPattern, "LIMIT", offset, count, "ALPHA", order);
    }
    
    public <T> Collection<T> readSortAlpha(final String byPattern, final List<String> getPatterns, final SortOrder order) {
        return this.get(this.readSortAlphaAsync(byPattern, getPatterns, order));
    }
    
    public <T> RFuture<Collection<T>> readSortAlphaAsync(final String byPattern, final List<String> getPatterns, final SortOrder order) {
        return this.readSortAlphaAsync(byPattern, getPatterns, order, -1, -1);
    }
    
    public <T> Collection<T> readSortAlpha(final String byPattern, final List<String> getPatterns, final SortOrder order, final int offset, final int count) {
        return this.get(this.readSortAlphaAsync(byPattern, getPatterns, order, offset, count));
    }
    
    public <T> RFuture<Collection<T>> readSortAlphaAsync(final String byPattern, final List<String> getPatterns, final SortOrder order, final int offset, final int count) {
        return this.readSortAsync(byPattern, getPatterns, order, offset, count, true);
    }
    
    public int sortTo(final String destName, final SortOrder order) {
        return this.get(this.sortToAsync(destName, order));
    }
    
    public RFuture<Integer> sortToAsync(final String destName, final SortOrder order) {
        return this.sortToAsync(destName, null, Collections.emptyList(), order, -1, -1);
    }
    
    public int sortTo(final String destName, final SortOrder order, final int offset, final int count) {
        return this.get(this.sortToAsync(destName, order, offset, count));
    }
    
    public RFuture<Integer> sortToAsync(final String destName, final SortOrder order, final int offset, final int count) {
        return this.sortToAsync(destName, null, Collections.emptyList(), order, offset, count);
    }
    
    public int sortTo(final String destName, final String byPattern, final SortOrder order, final int offset, final int count) {
        return this.get(this.sortToAsync(destName, byPattern, order, offset, count));
    }
    
    public int sortTo(final String destName, final String byPattern, final SortOrder order) {
        return this.get(this.sortToAsync(destName, byPattern, order));
    }
    
    public RFuture<Integer> sortToAsync(final String destName, final String byPattern, final SortOrder order) {
        return this.sortToAsync(destName, byPattern, Collections.emptyList(), order, -1, -1);
    }
    
    public RFuture<Integer> sortToAsync(final String destName, final String byPattern, final SortOrder order, final int offset, final int count) {
        return this.sortToAsync(destName, byPattern, Collections.emptyList(), order, offset, count);
    }
    
    public int sortTo(final String destName, final String byPattern, final List<String> getPatterns, final SortOrder order) {
        return this.get(this.sortToAsync(destName, byPattern, getPatterns, order));
    }
    
    public RFuture<Integer> sortToAsync(final String destName, final String byPattern, final List<String> getPatterns, final SortOrder order) {
        return this.sortToAsync(destName, byPattern, getPatterns, order, -1, -1);
    }
    
    public int sortTo(final String destName, final String byPattern, final List<String> getPatterns, final SortOrder order, final int offset, final int count) {
        return this.get(this.sortToAsync(destName, byPattern, getPatterns, order, offset, count));
    }
    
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
        return this.commandExecutor.readAsync(this.getRawName(), this.codec, RedisCommands.SORT_LIST, params.toArray());
    }
    
    public RFuture<List<V>> rangeAsync(final int toIndex) {
        return this.rangeAsync(0, toIndex);
    }
    
    public RFuture<List<V>> rangeAsync(final int fromIndex, final int toIndex) {
        return this.commandExecutor.readAsync(this.getRawName(), this.codec, RedisCommands.LRANGE, this.getRawName(), fromIndex, toIndex);
    }
    
    public List<V> range(final int toIndex) {
        return this.get(this.rangeAsync(toIndex));
    }
    
    public List<V> range(final int fromIndex, final int toIndex) {
        return this.get(this.rangeAsync(fromIndex, toIndex));
    }
    
    @Override
    public int addListener(final ObjectListener listener) {
        if (listener instanceof ListAddListener) {
            return this.addListener("__keyevent@*:rpush", (ListAddListener)listener, ListAddListener::onListAdd);
        }
        if (listener instanceof ListRemoveListener) {
            return this.addListener("__keyevent@*:lrem", (ListRemoveListener)listener, ListRemoveListener::onListRemove);
        }
        if (listener instanceof ListTrimListener) {
            return this.addListener("__keyevent@*:ltrim", (ListTrimListener)listener, ListTrimListener::onListTrim);
        }
        if (listener instanceof ListSetListener) {
            return this.addListener("__keyevent@*:lset", (ListSetListener)listener, ListSetListener::onListSet);
        }
        if (listener instanceof ListInsertListener) {
            return this.addListener("__keyevent@*:linsert", (ListInsertListener)listener, ListInsertListener::onListInsert);
        }
        if (listener instanceof TrackingListener) {
            return this.addTrackingListener((TrackingListener)listener);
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
        if (listener instanceof ListTrimListener) {
            return this.addListenerAsync("__keyevent@*:ltrim", (ListTrimListener)listener, ListTrimListener::onListTrim);
        }
        if (listener instanceof ListSetListener) {
            return this.addListenerAsync("__keyevent@*:lset", (ListSetListener)listener, ListSetListener::onListSet);
        }
        if (listener instanceof ListInsertListener) {
            return this.addListenerAsync("__keyevent@*:linsert", (ListInsertListener)listener, ListInsertListener::onListInsert);
        }
        if (listener instanceof TrackingListener) {
            return this.addTrackingListenerAsync((TrackingListener)listener);
        }
        return super.addListenerAsync(listener);
    }
    
    @Override
    public void removeListener(final int listenerId) {
        this.removeTrackingListener(listenerId);
        this.removeListener(listenerId, "__keyevent@*:rpush", "__keyevent@*:lrem", "__keyevent@*:ltrim", "__keyevent@*:lset", "__keyevent@*:linsert");
        super.removeListener(listenerId);
    }
    
    @Override
    public RFuture<Void> removeListenerAsync(final int listenerId) {
        final RFuture<Void> f1 = this.removeTrackingListenerAsync(listenerId);
        final RFuture<Void> f2 = this.removeListenerAsync(listenerId, "__keyevent@*:rpush", "__keyevent@*:lrem", "__keyevent@*:ltrim", "__keyevent@*:lset", "__keyevent@*:linsert");
        return new CompletableFutureWrapper<Void>(CompletableFuture.allOf(f1.toCompletableFuture(), f2.toCompletableFuture()));
    }
    
    public boolean removeIf(final Predicate<? super V> filter) {
        throw new UnsupportedOperationException();
    }
}
