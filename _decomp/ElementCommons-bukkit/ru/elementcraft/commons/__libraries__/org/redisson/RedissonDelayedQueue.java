// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson;

import java.time.Instant;
import java.util.Date;
import java.time.Duration;
import ru.elementcraft.commons.__libraries__.org.redisson.misc.CompletableFutureWrapper;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.concurrent.TimeUnit;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RTopic;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.RedisCommand;
import java.util.Arrays;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.RedisCommands;
import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.LongCodec;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RFuture;
import ru.elementcraft.commons.__libraries__.org.redisson.connection.ServiceManager;
import ru.elementcraft.commons.__libraries__.org.redisson.command.CommandAsyncExecutor;
import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.Codec;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RDelayedQueue;

public class RedissonDelayedQueue<V> extends RedissonExpirable implements RDelayedQueue<V>
{
    private final String channelName;
    private final String queueName;
    private final String timeoutSetName;
    
    protected RedissonDelayedQueue(final Codec codec, final CommandAsyncExecutor commandExecutor, final String name) {
        super(codec, commandExecutor, name);
        this.channelName = RedissonObject.prefixName("redisson_delay_queue_channel", this.getRawName());
        this.queueName = RedissonObject.prefixName("redisson_delay_queue", this.getRawName());
        this.timeoutSetName = this.getTimeoutSetName(this.getRawName());
        final QueueTransferTask task = new QueueTransferTask(commandExecutor.getServiceManager()) {
            @Override
            protected RFuture<Long> pushTaskAsync() {
                return commandExecutor.evalWriteAsync(RedissonDelayedQueue.this.getRawName(), LongCodec.INSTANCE, RedisCommands.EVAL_LONG, "local expiredValues = redis.call('zrangebyscore', KEYS[2], 0, ARGV[1], 'limit', 0, ARGV[2]); if #expiredValues > 0 then for i, v in ipairs(expiredValues) do local randomId, value = struct.unpack('Bc0Lc0', v);redis.call('rpush', KEYS[1], value);redis.call('lrem', KEYS[3], 1, v);end; redis.call('zrem', KEYS[2], unpack(expiredValues));end; local v = redis.call('zrange', KEYS[2], 0, 0, 'WITHSCORES'); if v[1] ~= nil then return v[2]; end return nil;", Arrays.asList(RedissonDelayedQueue.this.getRawName(), RedissonDelayedQueue.this.timeoutSetName, RedissonDelayedQueue.this.queueName), System.currentTimeMillis(), 100);
            }
            
            @Override
            protected RTopic getTopic() {
                return RedissonTopic.createRaw(LongCodec.INSTANCE, commandExecutor, RedissonDelayedQueue.this.channelName);
            }
        };
        commandExecutor.getServiceManager().getQueueTransferService().schedule(this.queueName, task);
    }
    
    private String getTimeoutSetName(final String rawName) {
        return RedissonObject.prefixName("redisson_delay_queue_timeout", rawName);
    }
    
    @Override
    public void offer(final V e, final long delay, final TimeUnit timeUnit) {
        this.get(this.offerAsync(e, delay, timeUnit));
    }
    
    @Override
    public RFuture<Void> offerAsync(final V e, final long delay, final TimeUnit timeUnit) {
        if (delay < 0L) {
            throw new IllegalArgumentException("Delay can't be negative");
        }
        final long delayInMs = timeUnit.toMillis(delay);
        final long timeout = System.currentTimeMillis() + delayInMs;
        final byte[] random = this.getServiceManager().generateIdArray(8);
        return this.commandExecutor.evalWriteNoRetryAsync(this.getRawName(), this.codec, RedisCommands.EVAL_VOID, "local value = struct.pack('Bc0Lc0', string.len(ARGV[2]), ARGV[2], string.len(ARGV[3]), ARGV[3]);redis.call('zadd', KEYS[2], ARGV[1], value);redis.call('rpush', KEYS[3], value);local v = redis.call('zrange', KEYS[2], 0, 0); if v[1] == value then redis.call('publish', KEYS[4], ARGV[1]); end;", Arrays.asList(this.getRawName(), this.timeoutSetName, this.queueName, this.channelName), timeout, random, this.encode(e));
    }
    
    @Override
    public boolean add(final V e) {
        throw new UnsupportedOperationException("Use 'offer' method with timeout param");
    }
    
    @Override
    public boolean offer(final V e) {
        throw new UnsupportedOperationException("Use 'offer' method with timeout param");
    }
    
    @Override
    public V remove() {
        final V value = this.poll();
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
        final V value = this.peek();
        if (value == null) {
            throw new NoSuchElementException();
        }
        return value;
    }
    
    @Override
    public V peek() {
        return this.get(this.peekAsync());
    }
    
    @Override
    public int size() {
        return this.get(this.sizeAsync());
    }
    
    @Override
    public boolean isEmpty() {
        return this.size() == 0;
    }
    
    @Override
    public boolean contains(final Object o) {
        return this.get(this.containsAsync(o));
    }
    
    V getValue(final int index) {
        return this.get(this.commandExecutor.evalReadAsync(this.getRawName(), this.codec, RedisCommands.EVAL_OBJECT, "local v = redis.call('lindex', KEYS[1], ARGV[1]); if v ~= false then local randomId, value = struct.unpack('Bc0Lc0', v);return value; end return nil;", Arrays.asList(this.queueName), index));
    }
    
    void remove(final int index) {
        this.get(this.commandExecutor.evalWriteAsync(this.getRawName(), null, RedisCommands.EVAL_VOID, "local v = redis.call('lindex', KEYS[1], ARGV[1]);if v ~= false then local randomId, value = struct.unpack('Bc0Lc0', v);redis.call('lrem', KEYS[1], 1, v);redis.call('zrem', KEYS[2], v);end; ", Arrays.asList(this.queueName, this.timeoutSetName), index));
    }
    
    @Override
    public Iterator<V> iterator() {
        return new Iterator<V>() {
            private V nextCurrentValue;
            private V currentValueHasRead;
            private int currentIndex = -1;
            private boolean hasBeenModified = true;
            
            @Override
            public boolean hasNext() {
                final V val = RedissonDelayedQueue.this.getValue(this.currentIndex + 1);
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
                RedissonDelayedQueue.this.remove(this.currentIndex);
                --this.currentIndex;
                this.hasBeenModified = true;
                this.currentValueHasRead = null;
            }
        };
    }
    
    @Override
    public Object[] toArray() {
        final List<V> list = this.readAll();
        return list.toArray();
    }
    
    @Override
    public <T> T[] toArray(final T[] a) {
        final List<V> list = this.readAll();
        return list.toArray(a);
    }
    
    @Override
    public List<V> readAll() {
        return this.get(this.readAllAsync());
    }
    
    @Override
    public List<V> poll(final int limit) {
        return this.get(this.pollAsync(limit));
    }
    
    @Override
    public RFuture<List<V>> readAllAsync() {
        return this.commandExecutor.evalReadAsync(this.getRawName(), this.codec, RedisCommands.EVAL_LIST, "local result = {}; local items = redis.call('lrange', KEYS[1], 0, -1); for i, v in ipairs(items) do local randomId, value = struct.unpack('Bc0Lc0', v); table.insert(result, value);end; return result; ", (List<Object>)Collections.singletonList(this.queueName), new Object[0]);
    }
    
    @Override
    public RFuture<List<V>> pollAsync(final int limit) {
        return this.commandExecutor.evalWriteNoRetryAsync(this.getRawName(), this.codec, RedisCommands.EVAL_LIST, "local result = {};for i = 1, ARGV[1], 1 do local v = redis.call('lpop', KEYS[1]);if v ~= false then redis.call('zrem', KEYS[2], v); local randomId, value = struct.unpack('Bc0Lc0', v);table.insert(result, value);else return result;end;end; return result;", Arrays.asList(this.queueName, this.timeoutSetName), limit);
    }
    
    @Override
    public boolean remove(final Object o) {
        return this.get(this.removeAsync(o));
    }
    
    @Override
    public RFuture<Boolean> removeAsync(final Object o) {
        return this.removeAsync(o, 1);
    }
    
    protected RFuture<Boolean> removeAsync(final Object o, final int count) {
        return this.commandExecutor.evalWriteAsync(this.getRawName(), this.codec, RedisCommands.EVAL_BOOLEAN, "local s = redis.call('llen', KEYS[1]);for i = 0, s-1, 1 do local v = redis.call('lindex', KEYS[1], i);local randomId, value = struct.unpack('Bc0Lc0', v);if ARGV[1] == value then redis.call('zrem', KEYS[2], v);redis.call('lrem', KEYS[1], 1, v);return 1;end; end;return 0;", Arrays.asList(this.queueName, this.timeoutSetName), this.encode(o));
    }
    
    @Override
    public RFuture<Boolean> containsAllAsync(final Collection<?> c) {
        if (c.isEmpty()) {
            return new CompletableFutureWrapper<Boolean>(true);
        }
        return this.commandExecutor.evalReadAsync(this.getRawName(), this.codec, RedisCommands.EVAL_BOOLEAN, "local s = redis.call('llen', KEYS[1]);for i = 0, s-1, 1 do local v = redis.call('lindex', KEYS[1], i);local randomId, value = struct.unpack('Bc0Lc0', v);for j = #ARGV, 1, -1 do if value == ARGV[j] then table.remove(ARGV, j) end; end; end;return #ARGV == 0 and 1 or 0;", (List<Object>)Collections.singletonList(this.queueName), this.encode(c).toArray());
    }
    
    @Override
    public boolean containsAll(final Collection<?> c) {
        return this.get(this.containsAllAsync(c));
    }
    
    @Override
    public boolean addAll(final Collection<? extends V> c) {
        throw new UnsupportedOperationException("Use 'offer' method with timeout param");
    }
    
    @Override
    public RFuture<Boolean> removeAllAsync(final Collection<?> c) {
        if (c.isEmpty()) {
            return new CompletableFutureWrapper<Boolean>(false);
        }
        return this.commandExecutor.evalWriteAsync(this.getRawName(), this.codec, RedisCommands.EVAL_BOOLEAN, "local result = 0;local s = redis.call('llen', KEYS[1]);local i = 0;while i < s do local v = redis.call('lindex', KEYS[1], i);local randomId, value = struct.unpack('Bc0Lc0', v);for j = 1, #ARGV, 1 do if value == ARGV[j] then result = 1; i = i - 1; s = s - 1; redis.call('zrem', KEYS[2], v);redis.call('lrem', KEYS[1], 0, v); break; end; end; i = i + 1;end; return result;", Arrays.asList(this.queueName, this.timeoutSetName), this.encode(c).toArray());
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
        if (c.isEmpty()) {
            return this.deleteAsync();
        }
        return this.commandExecutor.evalWriteAsync(this.getRawName(), this.codec, RedisCommands.EVAL_BOOLEAN, "local changed = 0; local items = redis.call('lrange', KEYS[1], 0, -1); local i = 1; while i <= #items do local randomId, element = struct.unpack('Bc0Lc0', items[i]); local isInAgrs = false; for j = 1, #ARGV, 1 do if ARGV[j] == element then isInAgrs = true; break; end; end; if isInAgrs == false then redis.call('LREM', KEYS[1], 0, items[i]) changed = 1; end; i = i + 1; end; return changed; ", (List<Object>)Collections.singletonList(this.queueName), this.encode(c).toArray());
    }
    
    @Override
    public void clear() {
        this.delete();
    }
    
    @Override
    public RFuture<Boolean> deleteAsync() {
        return this.deleteAsync(this.queueName, this.timeoutSetName);
    }
    
    @Override
    public RFuture<Long> sizeInMemoryAsync() {
        final List<Object> keys = Arrays.asList(this.queueName, this.timeoutSetName);
        return super.sizeInMemoryAsync(keys);
    }
    
    public RFuture<Boolean> copyAsync(final List<Object> keys, final int database, final boolean replace) {
        final String newName = keys.get(1);
        final List<Object> kks = Arrays.asList(this.queueName, this.timeoutSetName, newName, this.getTimeoutSetName(newName));
        return super.copyAsync(kks, database, replace);
    }
    
    public RFuture<Boolean> expireAsync(final long timeToLive, final TimeUnit timeUnit, final String param, final String... keys) {
        return super.expireAsync(timeToLive, timeUnit, param, this.queueName, this.timeoutSetName);
    }
    
    @Override
    protected RFuture<Boolean> expireAtAsync(final long timestamp, final String param, final String... keys) {
        return super.expireAtAsync(timestamp, param, this.queueName, this.timeoutSetName);
    }
    
    @Override
    public RFuture<Boolean> clearExpireAsync() {
        return this.clearExpireAsync(this.queueName, this.timeoutSetName);
    }
    
    @Override
    public RFuture<V> peekAsync() {
        return this.commandExecutor.evalReadAsync(this.getRawName(), this.codec, RedisCommands.EVAL_OBJECT, "local v = redis.call('lindex', KEYS[1], 0); if v ~= false then local randomId, value = struct.unpack('Bc0Lc0', v);return value; end return nil;", Arrays.asList(this.queueName), new Object[0]);
    }
    
    @Override
    public RFuture<V> pollAsync() {
        return this.commandExecutor.evalWriteNoRetryAsync(this.getRawName(), this.codec, RedisCommands.EVAL_OBJECT, "local v = redis.call('lpop', KEYS[1]); if v ~= false then redis.call('zrem', KEYS[2], v); local randomId, value = struct.unpack('Bc0Lc0', v);return value; end return nil;", Arrays.asList(this.queueName, this.timeoutSetName), new Object[0]);
    }
    
    @Override
    public RFuture<Boolean> offerAsync(final V e) {
        throw new UnsupportedOperationException("Use 'offer' method with timeout param");
    }
    
    @Override
    public RFuture<V> pollLastAndOfferFirstToAsync(final String queueName) {
        return this.commandExecutor.evalWriteNoRetryAsync(this.getRawName(), this.codec, RedisCommands.EVAL_OBJECT, "local v = redis.call('rpop', KEYS[1]); if v ~= false then redis.call('zrem', KEYS[2], v); local randomId, value = struct.unpack('Bc0Lc0', v);redis.call('lpush', KEYS[3], value); return value; end return nil;", Arrays.asList(this.queueName, this.timeoutSetName, queueName), new Object[0]);
    }
    
    @Override
    public RFuture<Boolean> containsAsync(final Object o) {
        return this.commandExecutor.evalReadAsync(this.getRawName(), this.codec, RedisCommands.EVAL_BOOLEAN, "local s = redis.call('llen', KEYS[1]);for i = 0, s-1, 1 do local v = redis.call('lindex', KEYS[1], i);local randomId, value = struct.unpack('Bc0Lc0', v);if ARGV[1] == value then return 1;end; end;return 0;", (List<Object>)Collections.singletonList(this.queueName), this.encode(o));
    }
    
    @Override
    public RFuture<Integer> sizeAsync() {
        return this.commandExecutor.readAsync(this.getRawName(), this.codec, RedisCommands.LLEN_INT, this.queueName);
    }
    
    @Override
    public RFuture<Boolean> addAsync(final V e) {
        throw new UnsupportedOperationException("Use 'offer' method with timeout param");
    }
    
    @Override
    public RFuture<Boolean> addAllAsync(final Collection<? extends V> c) {
        throw new UnsupportedOperationException("Use 'offer' method with timeout param");
    }
    
    @Override
    public V pollLastAndOfferFirstTo(final String dequeName) {
        return this.get(this.pollLastAndOfferFirstToAsync(dequeName));
    }
    
    @Override
    public void destroy() {
        this.commandExecutor.getServiceManager().getQueueTransferService().remove(this.queueName);
        this.removeListeners();
    }
}
