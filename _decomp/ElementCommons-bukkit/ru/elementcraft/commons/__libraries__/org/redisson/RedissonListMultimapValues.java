// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson;

import java.time.Instant;
import java.util.Date;
import java.time.Duration;
import ru.elementcraft.commons.__libraries__.org.redisson.api.SortOrder;
import java.util.NoSuchElementException;
import java.util.ListIterator;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.convertor.IntegerReplayConvertor;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.convertor.Convertor;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.convertor.BooleanNumberReplayConvertor;
import java.util.Collections;
import ru.elementcraft.commons.__libraries__.org.redisson.client.RedisClient;
import ru.elementcraft.commons.__libraries__.org.redisson.iterator.RedissonBaseIterator;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.RedisCommand;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.RedisCommands;
import java.util.List;
import java.util.Arrays;
import java.util.concurrent.TimeUnit;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RFuture;
import ru.elementcraft.commons.__libraries__.org.redisson.api.mapreduce.RCollectionMapReduce;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RedissonClient;
import ru.elementcraft.commons.__libraries__.org.redisson.command.CommandAsyncExecutor;
import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.Codec;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RList;

public class RedissonListMultimapValues<V> extends RedissonExpirable implements RList<V>
{
    private final RList<V> list;
    private final Object key;
    private final String timeoutSetName;
    
    public RedissonListMultimapValues(final Codec codec, final CommandAsyncExecutor commandExecutor, final String name, final String timeoutSetName, final Object key) {
        super(codec, commandExecutor, name);
        this.timeoutSetName = timeoutSetName;
        this.key = key;
        this.list = new RedissonList<V>(codec, commandExecutor, name, null);
    }
    
    @Override
    public <KOut, VOut> RCollectionMapReduce<V, KOut, VOut> mapReduce() {
        return null;
    }
    
    @Override
    public RFuture<Boolean> clearExpireAsync() {
        throw new UnsupportedOperationException("This operation is not supported for SetMultimap values Set");
    }
    
    @Override
    protected RFuture<Boolean> expireAsync(final long timeToLive, final TimeUnit timeUnit, final String param, final String... keys) {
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
    
    @Override
    public RFuture<Long> sizeInMemoryAsync() {
        final List<Object> keys = Arrays.asList(this.getRawName(), this.timeoutSetName);
        return super.sizeInMemoryAsync(keys);
    }
    
    @Override
    public RFuture<Boolean> deleteAsync() {
        return this.commandExecutor.evalWriteAsync(this.getRawName(), this.codec, RedisCommands.EVAL_BOOLEAN, "local expireDate = 92233720368547758; local expireDateScore = redis.call('zscore', KEYS[1], ARGV[2]); if expireDateScore ~= false then expireDate = tonumber(expireDateScore) end; if expireDate <= tonumber(ARGV[1]) then return 0;end; local res = redis.call('zrem', KEYS[1], ARGV[2]); if res > 0 then redis.call('del', KEYS[2]); end; return res; ", Arrays.asList(this.timeoutSetName, this.getRawName()), System.currentTimeMillis(), this.key);
    }
    
    public RFuture<Boolean> copyAsync(final List<Object> keys, final int database, final boolean replace) {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public int size() {
        return this.get(this.sizeAsync());
    }
    
    @Override
    public RFuture<Integer> sizeAsync() {
        return this.commandExecutor.evalReadAsync(this.getRawName(), this.codec, RedisCommands.EVAL_INTEGER, "local expireDate = 92233720368547758; local expireDateScore = redis.call('zscore', KEYS[1], ARGV[2]); if expireDateScore ~= false then expireDate = tonumber(expireDateScore) end; if expireDate <= tonumber(ARGV[1]) then return 0;end; return redis.call('llen', KEYS[2]);", Arrays.asList(this.timeoutSetName, this.getRawName()), System.currentTimeMillis(), this.encodeMapKey(this.key));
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
    public Iterator<V> iterator() {
        return this.listIterator();
    }
    
    @Override
    public Object[] toArray() {
        final List<V> list = this.readAll();
        return list.toArray();
    }
    
    @Override
    public List<V> readAll() {
        return this.get(this.readAllAsync());
    }
    
    @Override
    public RFuture<List<V>> readAllAsync() {
        return this.rangeAsync(0, -1);
    }
    
    @Override
    public <T> T[] toArray(final T[] a) {
        final List<V> list = this.readAll();
        return list.toArray(a);
    }
    
    @Override
    public boolean add(final V e) {
        return this.list.add(e);
    }
    
    @Override
    public RFuture<Boolean> addAsync(final V e) {
        return this.list.addAsync(e);
    }
    
    @Override
    public RFuture<Boolean> addAsync(final int index, final V element) {
        return this.list.addAsync(index, element);
    }
    
    @Override
    public boolean remove(final Object o) {
        return this.get(this.removeAsync(o));
    }
    
    @Override
    public RFuture<Boolean> removeAsync(final Object o) {
        return this.removeAsync(o, 1);
    }
    
    @Override
    public RFuture<Boolean> removeAsync(final Object o, final int count) {
        return this.commandExecutor.evalWriteAsync(this.getRawName(), this.codec, RedisCommands.EVAL_BOOLEAN, "local expireDate = 92233720368547758; local expireDateScore = redis.call('zscore', KEYS[1], ARGV[3]); if expireDateScore ~= false then expireDate = tonumber(expireDateScore) end; if expireDate <= tonumber(ARGV[1]) then return 0;end; return redis.call('lrem', KEYS[2], ARGV[2], ARGV[4]) > 0 and 1 or 0;", Arrays.asList(this.timeoutSetName, this.getRawName()), System.currentTimeMillis(), count, this.encodeMapKey(this.key), this.encodeMapValue(o));
    }
    
    @Override
    public boolean remove(final Object o, final int count) {
        return this.get(this.removeAsync(o, count));
    }
    
    @Override
    public RFuture<Boolean> containsAllAsync(final Collection<?> c) {
        final List<Object> args = new ArrayList<Object>(c.size() + 2);
        args.add(System.currentTimeMillis());
        args.add(this.encodeMapKey(this.key));
        this.encodeMapValues(args, c);
        return this.commandExecutor.evalReadAsync(this.getRawName(), this.codec, RedisCommands.EVAL_BOOLEAN, "local expireDate = 92233720368547758; local expireDateScore = redis.call('zscore', KEYS[1], ARGV[2]); if expireDateScore ~= false then expireDate = tonumber(expireDateScore) end; if expireDate <= tonumber(ARGV[1]) then return 0;end; local items = redis.call('lrange', KEYS[2], 0, -1);for i = 1, #items, 1 do for j = #ARGV, 3, -1 do if ARGV[j] == items[i] then table.remove(ARGV, j) end end; end;return #ARGV == 2 and 1 or 0; ", Arrays.asList(this.timeoutSetName, this.getRawName()), args.toArray());
    }
    
    @Override
    public boolean containsAll(final Collection<?> c) {
        return this.get(this.containsAllAsync(c));
    }
    
    @Override
    public boolean addAll(final Collection<? extends V> c) {
        return this.list.addAll((Collection<?>)c);
    }
    
    @Override
    public RFuture<Boolean> addAllAsync(final Collection<? extends V> c) {
        return this.list.addAllAsync((Collection<?>)c);
    }
    
    @Override
    public RFuture<Boolean> addAllAsync(final int index, final Collection<? extends V> coll) {
        return this.list.addAllAsync(index, (Collection<?>)coll);
    }
    
    @Override
    public boolean addAll(final int index, final Collection<? extends V> coll) {
        return this.list.addAll(index, (Collection<?>)coll);
    }
    
    @Override
    public RFuture<Boolean> removeAllAsync(final Collection<?> c) {
        final List<Object> args = new ArrayList<Object>(c.size() + 2);
        args.add(System.currentTimeMillis());
        args.add(this.encodeMapKey(this.key));
        this.encodeMapValues(args, c);
        return this.commandExecutor.evalWriteAsync(this.getRawName(), this.codec, RedisCommands.EVAL_BOOLEAN, "local expireDate = 92233720368547758; local expireDateScore = redis.call('zscore', KEYS[1], ARGV[2]); if expireDateScore ~= false then expireDate = tonumber(expireDateScore) end; if expireDate <= tonumber(ARGV[1]) then return 0;end; local v = 0 for i = 3, #ARGV, 1 do if redis.call('lrem', KEYS[2], 0, ARGV[i]) == 1 then v = 1 end end return v ", Arrays.asList(this.timeoutSetName, this.getRawName()), args.toArray());
    }
    
    @Override
    public boolean removeAll(final Collection<?> c) {
        return this.get(this.removeAllAsync(c));
    }
    
    @Override
    public boolean retainAll(final Collection<?> c) {
        return this.get(this.retainAllAsync(c));
    }
    
    @Override
    public RFuture<Boolean> retainAllAsync(final Collection<?> c) {
        final List<Object> args = new ArrayList<Object>(c.size() + 2);
        args.add(System.currentTimeMillis());
        args.add(this.encodeMapKey(this.key));
        this.encodeMapValues(args, c);
        return this.commandExecutor.evalWriteAsync(this.getRawName(), this.codec, RedisCommands.EVAL_BOOLEAN, "local expireDate = 92233720368547758; local expireDateScore = redis.call('zscore', KEYS[1], ARGV[2]); if expireDateScore ~= false then expireDate = tonumber(expireDateScore) end; if expireDate <= tonumber(ARGV[1]) then return 0;end; local changed = 0; local s = redis.call('lrange', KEYS[2], 0, -1); local i = 1; while i <= #s do local element = s[i]; local isInAgrs = false; for j = 3, #ARGV, 1 do if ARGV[j] == element then isInAgrs = true; break; end; end; if isInAgrs == false then redis.call('lrem', KEYS[2], 0, element); changed = 1; end; i = i + 1; end; return changed; ", Arrays.asList(this.timeoutSetName, this.getRawName()), args.toArray());
    }
    
    @Override
    public void clear() {
        this.delete();
    }
    
    @Override
    public List<V> get(final int... indexes) {
        return this.get(this.getAsync(indexes));
    }
    
    @Override
    public Iterator<V> distributedIterator(final int count) {
        final String iteratorName = "__redisson_set_cursor_{" + this.getRawName() + "}";
        return this.distributedIterator(iteratorName, count);
    }
    
    @Override
    public Iterator<V> distributedIterator(final String iteratorName, final int count) {
        return (Iterator<V>)new RedissonBaseIterator<V>() {
            @Override
            protected ScanResult<Object> iterator(final RedisClient client, final String nextIterPos) {
                return RedissonListMultimapValues.this.distributedScanIterator(iteratorName, count);
            }
            
            @Override
            protected void remove(final Object value) {
                RedissonListMultimapValues.this.remove(value);
            }
        };
    }
    
    private ScanResult<Object> distributedScanIterator(final String iteratorName, final int count) {
        return this.get(this.distributedScanIteratorAsync(iteratorName, count));
    }
    
    private RFuture<ScanResult<Object>> distributedScanIteratorAsync(final String iteratorName, final int count) {
        return this.commandExecutor.evalWriteAsync(this.getRawName(), this.codec, RedisCommands.EVAL_SCAN, "local cursor = redis.call('get', KEYS[3]); if cursor ~= false then cursor = tonumber(cursor); else cursor = 0;end;if start_index == -1 then return {0, {}}; end;local end_index = start_index + ARGV[1];local result; result = redis.call('lrange', KEYS[1], start_index, end_index - 1); if end_index > redis.call('llen', KEYS[1]) then end_index = -1;end; redis.call('setex', KEYS[2], 3600, end_index);local expireDate = 92233720368547758; local expirations = redis.call('zmscore', KEYS[1], result[2])for i = #expirations, 1, -1 do if expirations[i] ~= false then local expireDate = tonumber(expireDateScore) if expireDate <= tonumber(ARGV[1]) then table.remove(result[2], i);end; end; end; return {end_index, result[2]};", Arrays.asList(this.timeoutSetName, this.getRawName(), iteratorName), System.currentTimeMillis(), count);
    }
    
    @Override
    public RFuture<List<V>> getAsync(final int... indexes) {
        final List<Object> params = new ArrayList<Object>();
        params.add(System.currentTimeMillis());
        params.add(this.encodeMapKey(this.key));
        for (final Integer index : indexes) {
            params.add(index);
        }
        return this.commandExecutor.evalReadAsync(this.getRawName(), this.codec, RedisCommands.EVAL_LIST, "local expireDate = 92233720368547758; local expireDateScore = redis.call('zscore', KEYS[1], ARGV[2]); if expireDateScore ~= false then expireDate = tonumber(expireDateScore); end; if expireDate <= tonumber(ARGV[1]) then return nil;end; local result = {}; for i = 3, #ARGV, 1 do local value = redis.call('lindex', KEYS[1], ARGV[i]);table.insert(result, value);end; return result;", (List<Object>)Collections.singletonList(this.getRawName()), params.toArray());
    }
    
    @Override
    public RFuture<V> getAsync(final int index) {
        return this.commandExecutor.evalReadAsync(this.getRawName(), this.codec, RedisCommands.EVAL_MAP_VALUE, "local expireDate = 92233720368547758; local expireDateScore = redis.call('zscore', KEYS[1], ARGV[3]); if expireDateScore ~= false then expireDate = tonumber(expireDateScore); end; if expireDate <= tonumber(ARGV[1]) then return nil;end; return redis.call('lindex', KEYS[2], ARGV[2]);", Arrays.asList(this.timeoutSetName, this.getRawName()), System.currentTimeMillis(), index, this.encodeMapKey(this.key));
    }
    
    @Override
    public V get(final int index) {
        return this.getValue(index);
    }
    
    V getValue(final int index) {
        return this.get(this.getAsync(index));
    }
    
    @Override
    public V set(final int index, final V element) {
        return this.list.set(index, element);
    }
    
    @Override
    public RFuture<V> setAsync(final int index, final V element) {
        return this.list.setAsync(index, element);
    }
    
    @Override
    public void fastSet(final int index, final V element) {
        this.list.fastSet(index, element);
    }
    
    @Override
    public RFuture<Void> fastSetAsync(final int index, final V element) {
        return this.list.fastSetAsync(index, element);
    }
    
    @Override
    public void add(final int index, final V element) {
        this.addAll(index, (Collection<? extends V>)Collections.singleton(element));
    }
    
    @Override
    public V remove(final int index) {
        return this.list.remove(index);
    }
    
    @Override
    public RFuture<V> removeAsync(final int index) {
        return this.list.removeAsync(index);
    }
    
    @Override
    public void fastRemove(final int index) {
        this.list.fastRemove(index);
    }
    
    @Override
    public RFuture<Void> fastRemoveAsync(final int index) {
        return this.list.fastRemoveAsync(index);
    }
    
    @Override
    public int indexOf(final Object o) {
        return this.get(this.indexOfAsync(o));
    }
    
    @Override
    public RFuture<Boolean> containsAsync(final Object o) {
        return this.indexOfAsync(o, (Convertor<Boolean>)new BooleanNumberReplayConvertor(-1L));
    }
    
    private <R> RFuture<R> indexOfAsync(final Object o, final Convertor<R> convertor) {
        return this.commandExecutor.evalReadAsync(this.getRawName(), this.codec, new RedisCommand<Object>("EVAL", (Convertor<Object>)convertor), "local expireDate = 92233720368547758; local expireDateScore = redis.call('zscore', KEYS[1], ARGV[2]); if expireDateScore ~= false then expireDate = tonumber(expireDateScore); end; if expireDate <= tonumber(ARGV[1]) then return -1;end; local items = redis.call('lrange', KEYS[2], 0, -1); for i=1,#items do if items[i] == ARGV[3] then return i - 1; end; end; return -1;", Arrays.asList(this.timeoutSetName, this.getRawName()), System.currentTimeMillis(), this.encodeMapKey(this.key), this.encodeMapValue(o));
    }
    
    @Override
    public RFuture<Integer> indexOfAsync(final Object o) {
        return this.indexOfAsync(o, (Convertor<Integer>)new IntegerReplayConvertor());
    }
    
    @Override
    public int lastIndexOf(final Object o) {
        return this.get(this.lastIndexOfAsync(o));
    }
    
    @Override
    public RFuture<Integer> lastIndexOfAsync(final Object o) {
        return this.commandExecutor.evalReadAsync(this.getRawName(), this.codec, RedisCommands.EVAL_INTEGER, "local expireDate = 92233720368547758; local expireDateScore = redis.call('zscore', KEYS[1], ARGV[2]); if expireDateScore ~= false then expireDate = tonumber(expireDateScore); end; if expireDate <= tonumber(ARGV[1]) then return -1;end; local items = redis.call('lrange', KEYS[1], 0, -1) for i = #items, 1, -1 do if items[i] == ARGV[1] then return i - 1 end end return -1", Arrays.asList(this.timeoutSetName, this.getRawName()), System.currentTimeMillis(), this.encodeMapKey(this.key), this.encodeMapValue(o));
    }
    
    @Override
    public void trim(final int fromIndex, final int toIndex) {
        this.list.trim(fromIndex, toIndex);
    }
    
    @Override
    public RFuture<Void> trimAsync(final int fromIndex, final int toIndex) {
        return this.list.trimAsync(fromIndex, toIndex);
    }
    
    @Override
    public ListIterator<V> listIterator() {
        return this.listIterator(0);
    }
    
    @Override
    public ListIterator<V> listIterator(final int ind) {
        return new ListIterator<V>() {
            private V prevCurrentValue;
            private V nextCurrentValue;
            private V currentValueHasRead;
            private int currentIndex = ind - 1;
            private boolean hasBeenModified = true;
            
            @Override
            public boolean hasNext() {
                final V val = RedissonListMultimapValues.this.getValue(this.currentIndex + 1);
                if (val != null) {
                    this.nextCurrentValue = val;
                }
                return val != null;
            }
            
            @Override
            public V next() {
                if (this.nextCurrentValue == null && !this.hasNext()) {
                    throw new NoSuchElementException("No such element at index " + this.currentIndex);
                }
                ++this.currentIndex;
                this.currentValueHasRead = this.nextCurrentValue;
                this.nextCurrentValue = null;
                this.hasBeenModified = false;
                return this.currentValueHasRead;
            }
            
            @Override
            public void remove() {
                if (this.currentValueHasRead == null) {
                    throw new IllegalStateException("Neither next nor previous have been called");
                }
                if (this.hasBeenModified) {
                    throw new IllegalStateException("Element been already deleted");
                }
                RedissonListMultimapValues.this.remove(this.currentIndex);
                --this.currentIndex;
                this.hasBeenModified = true;
                this.currentValueHasRead = null;
            }
            
            @Override
            public boolean hasPrevious() {
                if (this.currentIndex < 0) {
                    return false;
                }
                final V val = RedissonListMultimapValues.this.getValue(this.currentIndex);
                if (val != null) {
                    this.prevCurrentValue = val;
                }
                return val != null;
            }
            
            @Override
            public V previous() {
                if (this.prevCurrentValue == null && !this.hasPrevious()) {
                    throw new NoSuchElementException("No such element at index " + this.currentIndex);
                }
                --this.currentIndex;
                this.hasBeenModified = false;
                this.currentValueHasRead = this.prevCurrentValue;
                this.prevCurrentValue = null;
                return this.currentValueHasRead;
            }
            
            @Override
            public int nextIndex() {
                return this.currentIndex + 1;
            }
            
            @Override
            public int previousIndex() {
                return this.currentIndex;
            }
            
            @Override
            public void set(final V e) {
                if (this.hasBeenModified) {
                    throw new IllegalStateException();
                }
                RedissonListMultimapValues.this.fastSet(this.currentIndex, e);
            }
            
            @Override
            public void add(final V e) {
                RedissonListMultimapValues.this.add(this.currentIndex + 1, e);
                ++this.currentIndex;
                this.hasBeenModified = true;
            }
        };
    }
    
    @Override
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
        for (final V e : this) {
            hashCode = 31 * hashCode + ((e == null) ? 0 : e.hashCode());
        }
        return hashCode;
    }
    
    @Override
    public RFuture<Integer> addAfterAsync(final V elementToFind, final V element) {
        return this.list.addAfterAsync(elementToFind, element);
    }
    
    @Override
    public RFuture<Integer> addBeforeAsync(final V elementToFind, final V element) {
        return this.list.addBeforeAsync(elementToFind, element);
    }
    
    @Override
    public int addAfter(final V elementToFind, final V element) {
        return this.list.addAfter(elementToFind, element);
    }
    
    @Override
    public int addBefore(final V elementToFind, final V element) {
        return this.list.addBefore(elementToFind, element);
    }
    
    @Override
    public RFuture<List<V>> readSortAsync(final SortOrder order) {
        return this.list.readSortAsync(order);
    }
    
    @Override
    public List<V> readSort(final SortOrder order) {
        return this.list.readSort(order);
    }
    
    @Override
    public RFuture<List<V>> readSortAsync(final SortOrder order, final int offset, final int count) {
        return this.list.readSortAsync(order, offset, count);
    }
    
    @Override
    public List<V> readSort(final SortOrder order, final int offset, final int count) {
        return this.list.readSort(order, offset, count);
    }
    
    @Override
    public List<V> readSort(final String byPattern, final SortOrder order, final int offset, final int count) {
        return this.list.readSort(byPattern, order, offset, count);
    }
    
    @Override
    public RFuture<List<V>> readSortAsync(final String byPattern, final SortOrder order, final int offset, final int count) {
        return this.list.readSortAsync(byPattern, order, offset, count);
    }
    
    @Override
    public <T> Collection<T> readSort(final String byPattern, final List<String> getPatterns, final SortOrder order, final int offset, final int count) {
        return this.list.readSort(byPattern, getPatterns, order, offset, count);
    }
    
    @Override
    public <T> RFuture<Collection<T>> readSortAsync(final String byPattern, final List<String> getPatterns, final SortOrder order, final int offset, final int count) {
        return this.list.readSortAsync(byPattern, getPatterns, order, offset, count);
    }
    
    @Override
    public List<V> readSortAlpha(final SortOrder order) {
        return this.list.readSortAlpha(order);
    }
    
    @Override
    public List<V> readSortAlpha(final SortOrder order, final int offset, final int count) {
        return this.list.readSortAlpha(order, offset, count);
    }
    
    @Override
    public List<V> readSortAlpha(final String byPattern, final SortOrder order) {
        return this.list.readSortAlpha(byPattern, order);
    }
    
    @Override
    public List<V> readSortAlpha(final String byPattern, final SortOrder order, final int offset, final int count) {
        return this.list.readSortAlpha(byPattern, order, offset, count);
    }
    
    @Override
    public <T> Collection<T> readSortAlpha(final String byPattern, final List<String> getPatterns, final SortOrder order) {
        return this.list.readSortAlpha(byPattern, getPatterns, order);
    }
    
    @Override
    public <T> Collection<T> readSortAlpha(final String byPattern, final List<String> getPatterns, final SortOrder order, final int offset, final int count) {
        return this.list.readSortAlpha(byPattern, getPatterns, order, offset, count);
    }
    
    @Override
    public RFuture<List<V>> readSortAlphaAsync(final SortOrder order) {
        return this.list.readSortAlphaAsync(order);
    }
    
    @Override
    public RFuture<List<V>> readSortAlphaAsync(final SortOrder order, final int offset, final int count) {
        return this.list.readSortAlphaAsync(order, offset, count);
    }
    
    @Override
    public RFuture<List<V>> readSortAlphaAsync(final String byPattern, final SortOrder order) {
        return this.list.readSortAlphaAsync(byPattern, order);
    }
    
    @Override
    public RFuture<List<V>> readSortAlphaAsync(final String byPattern, final SortOrder order, final int offset, final int count) {
        return this.list.readSortAlphaAsync(byPattern, order, offset, count);
    }
    
    @Override
    public <T> RFuture<Collection<T>> readSortAlphaAsync(final String byPattern, final List<String> getPatterns, final SortOrder order) {
        return this.list.readSortAlphaAsync(byPattern, getPatterns, order);
    }
    
    @Override
    public <T> RFuture<Collection<T>> readSortAlphaAsync(final String byPattern, final List<String> getPatterns, final SortOrder order, final int offset, final int count) {
        return this.list.readSortAlphaAsync(byPattern, getPatterns, order, offset, count);
    }
    
    @Override
    public int sortTo(final String destName, final SortOrder order) {
        return this.list.sortTo(destName, order);
    }
    
    @Override
    public RFuture<Integer> sortToAsync(final String destName, final SortOrder order) {
        return this.list.sortToAsync(destName, order);
    }
    
    @Override
    public List<V> readSort(final String byPattern, final SortOrder order) {
        return this.list.readSort(byPattern, order);
    }
    
    @Override
    public RFuture<List<V>> readSortAsync(final String byPattern, final SortOrder order) {
        return this.list.readSortAsync(byPattern, order);
    }
    
    @Override
    public <T> Collection<T> readSort(final String byPattern, final List<String> getPatterns, final SortOrder order) {
        return this.list.readSort(byPattern, getPatterns, order);
    }
    
    @Override
    public <T> RFuture<Collection<T>> readSortAsync(final String byPattern, final List<String> getPatterns, final SortOrder order) {
        return this.list.readSortAsync(byPattern, getPatterns, order);
    }
    
    @Override
    public int sortTo(final String destName, final SortOrder order, final int offset, final int count) {
        return this.list.sortTo(destName, order, offset, count);
    }
    
    @Override
    public int sortTo(final String destName, final String byPattern, final SortOrder order) {
        return this.list.sortTo(destName, byPattern, order);
    }
    
    @Override
    public RFuture<Integer> sortToAsync(final String destName, final SortOrder order, final int offset, final int count) {
        return this.list.sortToAsync(destName, order, offset, count);
    }
    
    @Override
    public int sortTo(final String destName, final String byPattern, final SortOrder order, final int offset, final int count) {
        return this.list.sortTo(destName, byPattern, order, offset, count);
    }
    
    @Override
    public RFuture<Integer> sortToAsync(final String destName, final String byPattern, final SortOrder order) {
        return this.list.sortToAsync(destName, byPattern, order);
    }
    
    @Override
    public int sortTo(final String destName, final String byPattern, final List<String> getPatterns, final SortOrder order) {
        return this.list.sortTo(destName, byPattern, getPatterns, order);
    }
    
    @Override
    public RFuture<Integer> sortToAsync(final String destName, final String byPattern, final SortOrder order, final int offset, final int count) {
        return this.list.sortToAsync(destName, byPattern, order, offset, count);
    }
    
    @Override
    public int sortTo(final String destName, final String byPattern, final List<String> getPatterns, final SortOrder order, final int offset, final int count) {
        return this.list.sortTo(destName, byPattern, getPatterns, order, offset, count);
    }
    
    @Override
    public RFuture<Integer> sortToAsync(final String destName, final String byPattern, final List<String> getPatterns, final SortOrder order) {
        return this.list.sortToAsync(destName, byPattern, getPatterns, order);
    }
    
    @Override
    public RFuture<Integer> sortToAsync(final String destName, final String byPattern, final List<String> getPatterns, final SortOrder order, final int offset, final int count) {
        return this.list.sortToAsync(destName, byPattern, getPatterns, order, offset, count);
    }
    
    @Override
    public RFuture<List<V>> rangeAsync(final int toIndex) {
        return this.rangeAsync(0, toIndex);
    }
    
    @Override
    public RFuture<List<V>> rangeAsync(final int fromIndex, final int toIndex) {
        return this.commandExecutor.evalReadAsync(this.getRawName(), this.codec, RedisCommands.EVAL_MAP_VALUE_LIST, "local expireDate = 92233720368547758; local expireDateScore = redis.call('zscore', KEYS[1], ARGV[2]); if expireDateScore ~= false then expireDate = tonumber(expireDateScore) end; if expireDate <= tonumber(ARGV[1]) then return {};end; return redis.call('lrange', KEYS[2], ARGV[3], ARGV[4]);", Arrays.asList(this.timeoutSetName, this.getRawName()), System.currentTimeMillis(), this.encodeMapKey(this.key), fromIndex, toIndex);
    }
    
    @Override
    public List<V> range(final int toIndex) {
        return this.get(this.rangeAsync(toIndex));
    }
    
    @Override
    public List<V> range(final int fromIndex, final int toIndex) {
        return this.get(this.rangeAsync(fromIndex, toIndex));
    }
}
