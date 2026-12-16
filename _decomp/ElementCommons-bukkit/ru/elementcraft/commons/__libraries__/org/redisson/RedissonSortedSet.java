// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson;

import java.time.Instant;
import java.util.Date;
import java.time.Duration;
import java.util.concurrent.TimeUnit;
import ru.elementcraft.commons.__libraries__.org.redisson.client.RedisClient;
import ru.elementcraft.commons.__libraries__.org.redisson.iterator.RedissonBaseIterator;
import java.util.NoSuchElementException;
import java.util.SortedSet;
import ru.elementcraft.commons.__libraries__.org.redisson.misc.CompletableFutureWrapper;
import java.util.concurrent.Executor;
import java.util.concurrent.CompletableFuture;
import io.netty.buffer.ByteBuf;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.RedisCommand;
import java.util.Arrays;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.RedisCommands;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RFuture;
import java.util.Collection;
import java.math.BigInteger;
import java.security.MessageDigest;
import java.io.OutputStream;
import java.io.ObjectOutputStream;
import java.io.ByteArrayOutputStream;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RObject;
import ru.elementcraft.commons.__libraries__.org.redisson.mapreduce.RedissonCollectionMapReduce;
import ru.elementcraft.commons.__libraries__.org.redisson.api.mapreduce.RCollectionMapReduce;
import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.Codec;
import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.StringCodec;
import ru.elementcraft.commons.__libraries__.org.redisson.command.CommandAsyncExecutor;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RedissonClient;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RBucket;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RLock;
import java.util.Comparator;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RSortedSet;

public class RedissonSortedSet<V> extends RedissonExpirable implements RSortedSet<V>
{
    private Comparator comparator;
    private RLock lock;
    private RedissonList<V> list;
    private RBucket<String> comparatorHolder;
    private RedissonClient redisson;
    
    protected RedissonSortedSet(final CommandAsyncExecutor commandExecutor, final String name, final RedissonClient redisson) {
        super(commandExecutor, name);
        this.comparator = Comparator.naturalOrder();
        this.redisson = redisson;
        this.comparatorHolder = new RedissonBucket<String>(this.getComparatorKeyName(), StringCodec.INSTANCE, commandExecutor);
        this.lock = new RedissonLock(this.getLockName(), commandExecutor);
        this.list = (RedissonList)redisson.getList(this.getName(), this.codec);
    }
    
    public RedissonSortedSet(final Codec codec, final CommandAsyncExecutor commandExecutor, final String name, final Redisson redisson) {
        super(codec, commandExecutor, name);
        this.comparator = Comparator.naturalOrder();
        this.comparatorHolder = new RedissonBucket<String>(this.getComparatorKeyName(), StringCodec.INSTANCE, commandExecutor);
        this.lock = new RedissonLock(this.getLockName(), commandExecutor);
        this.list = (RedissonList)redisson.getList(this.getName(), codec);
    }
    
    @Override
    public <KOut, VOut> RCollectionMapReduce<V, KOut, VOut> mapReduce() {
        return new RedissonCollectionMapReduce<V, KOut, VOut>(this, this.redisson, this.commandExecutor);
    }
    
    private void loadComparator() {
        try {
            final String comparatorSign = this.comparatorHolder.get();
            if (comparatorSign != null) {
                final String[] parts = comparatorSign.split(":");
                final String className = parts[0];
                final String sign = parts[1];
                final String result = calcClassSign(className);
                if (!result.equals(sign)) {
                    throw new IllegalStateException("Local class signature of " + className + " differs from used by this SortedSet!");
                }
                final Class<?> clazz = Class.forName(className);
                this.comparator = (Comparator)clazz.newInstance();
            }
        }
        catch (final IllegalStateException e) {
            throw e;
        }
        catch (final Exception e2) {
            throw new IllegalStateException(e2);
        }
    }
    
    private static String calcClassSign(final String name) {
        try {
            final Class<?> clazz = Class.forName(name);
            final ByteArrayOutputStream result = new ByteArrayOutputStream();
            final ObjectOutputStream outputStream = new ObjectOutputStream(result);
            outputStream.writeObject(clazz);
            outputStream.close();
            final MessageDigest crypt = MessageDigest.getInstance("SHA-1");
            crypt.reset();
            crypt.update(result.toByteArray());
            return new BigInteger(1, crypt.digest()).toString(16);
        }
        catch (final Exception e) {
            throw new IllegalStateException("Can't calculate sign of " + name, e);
        }
    }
    
    @Override
    public Collection<V> readAll() {
        return this.get(this.readAllAsync());
    }
    
    @Override
    public RFuture<Collection<V>> readAllAsync() {
        return (RFuture)this.list.readAllAsync();
    }
    
    @Override
    public int size() {
        return this.list.size();
    }
    
    @Override
    public boolean isEmpty() {
        return this.list.isEmpty();
    }
    
    @Override
    public boolean contains(final Object o) {
        return this.binarySearch(o, this.codec).getIndex() >= 0;
    }
    
    @Override
    public Iterator<V> iterator() {
        return this.list.iterator();
    }
    
    @Override
    public Object[] toArray() {
        return this.list.toArray();
    }
    
    @Override
    public <T> T[] toArray(final T[] a) {
        return this.list.toArray(a);
    }
    
    @Override
    public boolean add(final V value) {
        this.lock.lock();
        try {
            this.checkComparator();
            final BinarySearchResult<V> res = this.binarySearch(value, this.codec);
            if (res.getIndex() < 0) {
                final int index = -(res.getIndex() + 1);
                final ByteBuf encodedValue = this.encode(value);
                this.commandExecutor.get(this.commandExecutor.evalWriteNoRetryAsync(this.list.getRawName(), this.codec, RedisCommands.EVAL_VOID, "local len = redis.call('llen', KEYS[1]);if tonumber(ARGV[1]) < len then local pivot = redis.call('lindex', KEYS[1], ARGV[1]);redis.call('linsert', KEYS[1], 'before', pivot, ARGV[2]);return;end;redis.call('rpush', KEYS[1], ARGV[2]);", Arrays.asList(this.list.getRawName()), index, encodedValue));
                return true;
            }
            return false;
        }
        finally {
            this.lock.unlock();
        }
    }
    
    private void checkComparator() {
        final String comparatorSign = this.comparatorHolder.get();
        if (comparatorSign != null) {
            final String[] vals = comparatorSign.split(":");
            final String className = vals[0];
            if (!this.comparator.getClass().getName().equals(className)) {
                this.loadComparator();
            }
        }
    }
    
    @Override
    public RFuture<Boolean> addAsync(final V value) {
        final CompletableFuture<Boolean> f = CompletableFuture.supplyAsync(() -> this.add(value), this.getServiceManager().getExecutor());
        return new CompletableFutureWrapper<Boolean>(f);
    }
    
    @Override
    public RFuture<Boolean> removeAsync(final Object value) {
        final CompletableFuture<Boolean> f = CompletableFuture.supplyAsync(() -> this.remove(value), this.getServiceManager().getExecutor());
        return new CompletableFutureWrapper<Boolean>(f);
    }
    
    @Override
    public boolean remove(final Object value) {
        this.lock.lock();
        try {
            this.checkComparator();
            final BinarySearchResult<V> res = (BinarySearchResult<V>)this.binarySearch(value, this.codec);
            if (res.getIndex() < 0) {
                return false;
            }
            this.list.remove((int)res.getIndex());
            return true;
        }
        finally {
            this.lock.unlock();
        }
    }
    
    @Override
    public boolean containsAll(final Collection<?> c) {
        for (final Object object : c) {
            if (!this.contains(object)) {
                return false;
            }
        }
        return true;
    }
    
    @Override
    public boolean addAll(final Collection<? extends V> c) {
        boolean changed = false;
        for (final V v : c) {
            if (this.add(v)) {
                changed = true;
            }
        }
        return changed;
    }
    
    @Override
    public boolean retainAll(final Collection<?> c) {
        boolean changed = false;
        final Iterator<?> iterator = this.iterator();
        while (iterator.hasNext()) {
            final Object object = iterator.next();
            if (!c.contains(object)) {
                iterator.remove();
                changed = true;
            }
        }
        return changed;
    }
    
    @Override
    public boolean removeAll(final Collection<?> c) {
        boolean changed = false;
        for (final Object obj : c) {
            if (this.remove(obj)) {
                changed = true;
            }
        }
        return changed;
    }
    
    @Override
    public void clear() {
        this.delete();
    }
    
    @Override
    public Comparator<? super V> comparator() {
        return this.comparator;
    }
    
    @Override
    public SortedSet<V> subSet(final V fromElement, final V toElement) {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public SortedSet<V> headSet(final V toElement) {
        return this.subSet(null, toElement);
    }
    
    @Override
    public SortedSet<V> tailSet(final V fromElement) {
        return this.subSet(fromElement, null);
    }
    
    @Override
    public V first() {
        final V res = this.list.getValue(0);
        if (res == null) {
            throw new NoSuchElementException();
        }
        return res;
    }
    
    @Override
    public V last() {
        final V res = this.list.getValue(-1);
        if (res == null) {
            throw new NoSuchElementException();
        }
        return res;
    }
    
    private String getLockName() {
        return RedissonObject.prefixName("redisson_sortedset_lock", this.getRawName());
    }
    
    private String getComparatorKeyName() {
        return RedissonObject.prefixName("redisson_sortedset_comparator", this.getRawName());
    }
    
    @Override
    public boolean trySetComparator(final Comparator<? super V> comparator) {
        final String className = comparator.getClass().getName();
        final String comparatorSign = className + ":" + calcClassSign(className);
        final Boolean res = this.commandExecutor.get(this.commandExecutor.evalWriteAsync(this.list.getRawName(), StringCodec.INSTANCE, RedisCommands.EVAL_BOOLEAN, "if redis.call('llen', KEYS[1]) == 0 then redis.call('set', KEYS[2], ARGV[1]); return 1; else return 0; end", Arrays.asList(this.list.getRawName(), this.getComparatorKeyName()), comparatorSign));
        if (res) {
            this.comparator = comparator;
        }
        return res;
    }
    
    @Override
    public Iterator<V> distributedIterator(final int count) {
        final String iteratorName = "__redisson_sorted_set_cursor_{" + this.getRawName() + "}";
        return this.distributedIterator(iteratorName, count);
    }
    
    @Override
    public Iterator<V> distributedIterator(final String iteratorName, final int count) {
        return (Iterator<V>)new RedissonBaseIterator<V>() {
            @Override
            protected ScanResult<Object> iterator(final RedisClient client, final String nextIterPos) {
                return RedissonSortedSet.this.distributedScanIterator(iteratorName, count);
            }
            
            @Override
            protected void remove(final Object value) {
                RedissonSortedSet.this.remove(value);
            }
        };
    }
    
    private ScanResult<Object> distributedScanIterator(final String iteratorName, final int count) {
        return this.get(this.distributedScanIteratorAsync(iteratorName, count));
    }
    
    private RFuture<ScanResult<Object>> distributedScanIteratorAsync(final String iteratorName, final int count) {
        return this.commandExecutor.evalWriteAsync(this.list.getRawName(), this.codec, RedisCommands.EVAL_SCAN, "local start_index = redis.call('get', KEYS[2]); if start_index ~= false then start_index = tonumber(start_index); else start_index = 0;end;if start_index == -1 then return {'0', {}}; end;local end_index = start_index + ARGV[1];local result; result = redis.call('lrange', KEYS[1], start_index, end_index - 1); if end_index > redis.call('llen', KEYS[1]) then end_index = -1;end; redis.call('setex', KEYS[2], 3600, end_index);return {tostring(end_index), result};", Arrays.asList(this.list.getRawName(), iteratorName), count);
    }
    
    public BinarySearchResult<V> binarySearch(final V value, final Codec codec) {
        final int size = this.list.size();
        int upperIndex = size - 1;
        int lowerIndex = 0;
        while (lowerIndex <= upperIndex) {
            final int index = lowerIndex + (upperIndex - lowerIndex) / 2;
            final V res = this.list.getValue(index);
            if (res == null) {
                return new BinarySearchResult<V>();
            }
            final int cmp = this.comparator.compare(value, res);
            if (cmp == 0) {
                final BinarySearchResult<V> indexRes = new BinarySearchResult<V>();
                indexRes.setIndex(index);
                return indexRes;
            }
            if (cmp < 0) {
                upperIndex = index - 1;
            }
            else {
                lowerIndex = index + 1;
            }
        }
        final BinarySearchResult<V> indexRes2 = new BinarySearchResult<V>();
        indexRes2.setIndex(-(lowerIndex + 1));
        return indexRes2;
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
    public RFuture<Boolean> deleteAsync() {
        return this.deleteAsync(this.getRawName(), this.getComparatorKeyName(), this.getLockName());
    }
    
    public RFuture<Boolean> expireAsync(final long timeToLive, final TimeUnit timeUnit, final String param, final String... keys) {
        return super.expireAsync(timeToLive, timeUnit, param, this.getRawName(), this.getComparatorKeyName(), this.getLockName());
    }
    
    @Override
    protected RFuture<Boolean> expireAtAsync(final long timestamp, final String param, final String... keys) {
        return super.expireAtAsync(timestamp, param, this.getRawName(), this.getComparatorKeyName(), this.getLockName());
    }
    
    @Override
    public RFuture<Boolean> clearExpireAsync() {
        return this.clearExpireAsync(this.getRawName(), this.getComparatorKeyName(), this.getLockName());
    }
    
    public static class BinarySearchResult<V>
    {
        private V value;
        private int index;
        
        public BinarySearchResult(final V value) {
            this.index = -1;
            this.value = value;
        }
        
        public BinarySearchResult() {
            this.index = -1;
        }
        
        public void setIndex(final Integer index) {
            this.index = index;
        }
        
        public Integer getIndex() {
            return this.index;
        }
        
        public V getValue() {
            return this.value;
        }
    }
}
