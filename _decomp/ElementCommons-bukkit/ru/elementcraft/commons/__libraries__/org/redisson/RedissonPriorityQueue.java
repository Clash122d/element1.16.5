// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson;

import java.util.Collections;
import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.NoSuchElementException;
import java.util.concurrent.CompletionStage;
import ru.elementcraft.commons.__libraries__.org.redisson.misc.CompletableFutureWrapper;
import java.util.concurrent.CompletableFuture;
import java.util.function.Supplier;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RFuture;
import java.util.Iterator;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.RedisCommand;
import java.util.Arrays;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.RedisCommands;
import java.math.BigInteger;
import java.security.MessageDigest;
import java.io.OutputStream;
import java.io.ObjectOutputStream;
import java.io.ByteArrayOutputStream;
import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.Codec;
import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.StringCodec;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RedissonClient;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RBucket;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RLock;
import ru.elementcraft.commons.__libraries__.org.redisson.command.CommandAsyncExecutor;
import java.util.Comparator;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RPriorityQueue;

public class RedissonPriorityQueue<V> extends BaseRedissonList<V> implements RPriorityQueue<V>
{
    private Comparator comparator;
    CommandAsyncExecutor commandExecutor;
    RLock lock;
    private RBucket<String> comparatorHolder;
    
    public RedissonPriorityQueue(final CommandAsyncExecutor commandExecutor, final String name, final RedissonClient redisson) {
        super(commandExecutor, name, redisson);
        this.comparator = Comparator.naturalOrder();
        this.commandExecutor = commandExecutor;
        this.comparatorHolder = redisson.getBucket(this.getComparatorKeyName(), StringCodec.INSTANCE);
        this.lock = redisson.getLock(this.getLockName());
    }
    
    public RedissonPriorityQueue(final Codec codec, final CommandAsyncExecutor commandExecutor, final String name, final RedissonClient redisson) {
        super(codec, commandExecutor, name, redisson);
        this.comparator = Comparator.naturalOrder();
        this.commandExecutor = commandExecutor;
        this.comparatorHolder = redisson.getBucket(this.getComparatorKeyName(), StringCodec.INSTANCE);
        this.lock = redisson.getLock(this.getLockName());
    }
    
    private String getLockName() {
        return RedissonObject.prefixName("redisson_sortedset_lock", this.getName());
    }
    
    private void loadComparator() {
        try {
            final String comparatorSign = this.comparatorHolder.get();
            if (comparatorSign == null) {
                throw new IllegalStateException("Comparator is not set!");
            }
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
    public boolean offer(final V e) {
        return this.add(e);
    }
    
    @Override
    public boolean contains(final Object o) {
        this.checkComparator();
        return this.binarySearch(o).getIndex() >= 0;
    }
    
    @Override
    public boolean add(final V value) {
        this.lock.lock();
        try {
            this.checkComparator();
            final BinarySearchResult<V> res = this.binarySearch(value);
            int index = 0;
            if (res.getIndex() < 0) {
                index = -(res.getIndex() + 1);
            }
            else {
                index = res.getIndex() + 1;
            }
            this.get(this.commandExecutor.evalWriteNoRetryAsync(this.getRawName(), this.codec, RedisCommands.EVAL_VOID, "local len = redis.call('llen', KEYS[1]);if tonumber(ARGV[1]) < len then local pivot = redis.call('lindex', KEYS[1], ARGV[1]);redis.call('linsert', KEYS[1], 'before', pivot, ARGV[2]);return;end;redis.call('rpush', KEYS[1], ARGV[2]);", Arrays.asList(this.getRawName()), index, this.encode(value)));
            return true;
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
    public boolean remove(final Object value) {
        this.lock.lock();
        try {
            this.checkComparator();
            final BinarySearchResult<V> res = (BinarySearchResult<V>)this.binarySearch(value);
            if (res.getIndex() < 0) {
                return false;
            }
            this.remove(res.getIndex());
            return true;
        }
        finally {
            this.lock.unlock();
        }
    }
    
    @Override
    public boolean containsAll(final Collection<?> c) {
        this.checkComparator();
        for (final Object object : c) {
            if (this.binarySearch(object).getIndex() < 0) {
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
    public RFuture<V> pollAsync() {
        return this.wrapLockedAsync(RedisCommands.LPOP, this.getRawName());
    }
    
    protected final <T> RFuture<V> wrapLockedAsync(final RedisCommand<T> command, final Object... params) {
        return this.wrapLockedAsync(() -> this.commandExecutor.writeAsync(this.getRawName(), this.codec, (RedisCommand<Object>)command, params));
    }
    
    protected final <T, R> RFuture<R> wrapLockedAsync(final Supplier<RFuture<R>> callable) {
        final long randomId = this.getServiceManager().generateValue();
        final CompletionStage<R> f = this.lock.lockAsync(randomId).thenCompose(r -> {
            final RFuture<Object> callback = callable.get();
            return callback.handle((value, ex) -> {
                final CompletableFuture<Object> result = new CompletableFuture<Object>();
                this.lock.unlockAsync(randomId).whenComplete((r2, ex2) -> {
                    if (ex2 != null) {
                        if (ex != null) {
                            ex2.addSuppressed(ex);
                        }
                        result.completeExceptionally(ex2);
                        return;
                    }
                    else if (ex != null) {
                        result.completeExceptionally(ex);
                        return;
                    }
                    else {
                        result.complete(value);
                        return;
                    }
                });
                return result;
            }).thenCompose(ff -> ff);
        });
        return new CompletableFutureWrapper<R>(f);
    }
    
    public V getFirst() {
        final V value = this.getValue(0);
        if (value == null) {
            throw new NoSuchElementException();
        }
        return value;
    }
    
    @Override
    public V poll() {
        return this.get(this.pollAsync());
    }
    
    @Override
    public V element() {
        return this.getFirst();
    }
    
    @Override
    public RFuture<V> peekAsync() {
        return this.getAsync(0);
    }
    
    @Override
    public V peek() {
        return this.getValue(0);
    }
    
    private String getComparatorKeyName() {
        return RedissonObject.suffixName(this.getRawName(), "redisson_sortedset_comparator");
    }
    
    @Override
    public boolean trySetComparator(final Comparator<? super V> comparator) {
        if (comparator.getClass().isSynthetic()) {
            throw new IllegalArgumentException("Synthetic classes aren't allowed");
        }
        final String className = comparator.getClass().getName();
        final String comparatorSign = className + ":" + calcClassSign(className);
        final Boolean res = this.get(this.commandExecutor.writeAsync(this.getRawName(), StringCodec.INSTANCE, RedisCommands.SETNX, this.getComparatorKeyName(), comparatorSign));
        if (res) {
            this.comparator = comparator;
        }
        return res;
    }
    
    @Override
    public V remove() {
        return this.removeFirst();
    }
    
    public V removeFirst() {
        final V value = this.poll();
        if (value == null) {
            throw new NoSuchElementException();
        }
        return value;
    }
    
    public BinarySearchResult<V> binarySearch(final V value) {
        final int size = this.size();
        int upperIndex = size - 1;
        int lowerIndex = 0;
        while (lowerIndex <= upperIndex) {
            final int index = lowerIndex + (upperIndex - lowerIndex) / 2;
            final V res = this.getValue(index);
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
    public V pollLastAndOfferFirstTo(final String queueName) {
        return this.get(this.pollLastAndOfferFirstToAsync(queueName));
    }
    
    @Override
    public RFuture<V> pollLastAndOfferFirstToAsync(final String queueName) {
        return this.wrapLockedAsync(RedisCommands.RPOPLPUSH, this.getRawName(), queueName);
    }
    
    @Override
    public RFuture<Boolean> deleteAsync() {
        return this.deleteAsync(this.getRawName(), this.getComparatorKeyName());
    }
    
    public RFuture<Boolean> expireAsync(final long timeToLive, final TimeUnit timeUnit, final String param, final String... keys) {
        return super.expireAsync(timeToLive, timeUnit, param, this.getRawName(), this.getComparatorKeyName());
    }
    
    @Override
    protected RFuture<Boolean> expireAtAsync(final long timestamp, final String param, final String... keys) {
        return super.expireAtAsync(timestamp, param, this.getRawName(), this.getComparatorKeyName());
    }
    
    @Override
    public RFuture<Boolean> clearExpireAsync() {
        return this.clearExpireAsync(this.getRawName(), this.getComparatorKeyName());
    }
    
    @Override
    public List<V> poll(final int limit) {
        return this.get(this.pollAsync(limit));
    }
    
    @Override
    public RFuture<Boolean> offerAsync(final V e) {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public RFuture<Boolean> addAsync(final V e) {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public RFuture<List<V>> pollAsync(final int limit) {
        return this.wrapLockedAsync(() -> this.commandExecutor.evalWriteNoRetryAsync(this.getRawName(), this.codec, RedisCommands.EVAL_LIST, "local result = {};for i = 1, ARGV[1], 1 do local value = redis.call('lpop', KEYS[1]);if value ~= false then table.insert(result, value);else return result;end;end; return result;", (List<Object>)Collections.singletonList(this.getRawName()), limit));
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
        
        public void setIndex(final int index) {
            this.index = index;
        }
        
        public int getIndex() {
            return this.index;
        }
        
        public V getValue() {
            return this.value;
        }
    }
}
