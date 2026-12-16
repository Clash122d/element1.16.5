// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson;

import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.decoder.TimeSeriesSingleEntryReplayDecoder;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.decoder.TimeSeriesEntryReplayDecoder;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.decoder.MultiDecoder;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.decoder.TimeSeriesFirstEntryReplayDecoder;
import java.time.Instant;
import java.util.Date;
import java.util.concurrent.CompletableFuture;
import ru.elementcraft.commons.__libraries__.org.redisson.api.listener.TrackingListener;
import ru.elementcraft.commons.__libraries__.org.redisson.api.listener.ScoredSortedSetRemoveListener;
import ru.elementcraft.commons.__libraries__.org.redisson.api.listener.ScoredSortedSetAddListener;
import ru.elementcraft.commons.__libraries__.org.redisson.api.ObjectListener;
import java.util.stream.Stream;
import ru.elementcraft.commons.__libraries__.org.redisson.iterator.RedissonBaseIterator;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.decoder.ListScanResult;
import ru.elementcraft.commons.__libraries__.org.redisson.client.RedisClient;
import ru.elementcraft.commons.__libraries__.org.redisson.misc.CompletableFutureWrapper;
import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.LongCodec;
import java.util.Iterator;
import java.util.Arrays;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.RedisCommands;
import java.util.ArrayList;
import java.time.Duration;
import java.util.concurrent.TimeUnit;
import java.util.Map;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RFuture;
import java.util.Collections;
import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.Codec;
import ru.elementcraft.commons.__libraries__.org.redisson.command.CommandAsyncExecutor;
import ru.elementcraft.commons.__libraries__.org.redisson.api.TimeSeriesEntry;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.RedisCommand;
import ru.elementcraft.commons.__libraries__.org.redisson.eviction.EvictionScheduler;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RTimeSeries;

public class RedissonTimeSeries<V, L> extends RedissonExpirable implements RTimeSeries<V, L>
{
    private final EvictionScheduler evictionScheduler;
    private String timeoutSetName;
    private static final RedisCommand<Object> EVAL_FIRST_ENTRY;
    private static final RedisCommand<List<TimeSeriesEntry<Object, Object>>> EVAL_ENTRIES;
    private static final RedisCommand<List<TimeSeriesEntry<Object, Object>>> EVAL_ENTRIES_REVERSE;
    private static final RedisCommand<TimeSeriesEntry<Object, Object>> EVAL_ENTRY;
    
    public RedissonTimeSeries(final EvictionScheduler evictionScheduler, final CommandAsyncExecutor connectionManager, final String name) {
        super(connectionManager, name);
        this.evictionScheduler = evictionScheduler;
        this.timeoutSetName = this.getTimeoutSetName(this.getRawName());
        if (evictionScheduler != null) {
            evictionScheduler.scheduleTimeSeries(this.getRawName(), this.timeoutSetName);
        }
    }
    
    public RedissonTimeSeries(final Codec codec, final EvictionScheduler evictionScheduler, final CommandAsyncExecutor connectionManager, final String name) {
        super(codec, connectionManager, name);
        this.evictionScheduler = evictionScheduler;
        this.timeoutSetName = this.getTimeoutSetName(this.getRawName());
        if (evictionScheduler != null) {
            evictionScheduler.scheduleTimeSeries(this.getRawName(), this.timeoutSetName);
        }
    }
    
    String getTimeoutSetName(final String name) {
        return RedissonObject.prefixName("redisson__ts_ttl", name);
    }
    
    @Override
    public void add(final long timestamp, final V value) {
        this.addAll(Collections.singletonMap(timestamp, value));
    }
    
    @Override
    public RFuture<Void> addAsync(final long timestamp, final V object) {
        return this.addAllAsync(Collections.singletonMap(timestamp, object));
    }
    
    @Override
    public void add(final long timestamp, final V object, final L label) {
        this.addAll((Collection<TimeSeriesEntry<V, L>>)Collections.singletonList(new TimeSeriesEntry(timestamp, object, label)));
    }
    
    @Override
    public RFuture<Void> addAsync(final long timestamp, final V object, final L label) {
        return this.addAllAsync((Collection<TimeSeriesEntry<V, L>>)Collections.singletonList(new TimeSeriesEntry(timestamp, object, label)));
    }
    
    @Override
    public void addAll(final Map<Long, V> objects) {
        this.addAll(objects, 0L, TimeUnit.MILLISECONDS);
    }
    
    @Override
    public void add(final long timestamp, final V value, final long timeToLive, final TimeUnit timeUnit) {
        this.addAll(Collections.singletonMap(timestamp, value), timeToLive, timeUnit);
    }
    
    @Override
    public RFuture<Void> addAsync(final long timestamp, final V object, final long timeToLive, final TimeUnit timeUnit) {
        return this.addAllAsync(Collections.singletonMap(timestamp, object), timeToLive, timeUnit);
    }
    
    @Override
    public void add(final long timestamp, final V object, final Duration timeToLive) {
        this.get(this.addAsync(timestamp, object, timeToLive));
    }
    
    @Override
    public RFuture<Void> addAsync(final long timestamp, final V object, final Duration timeToLive) {
        return this.addAllAsync(Collections.singletonMap(timestamp, object), timeToLive);
    }
    
    @Override
    public void add(final long timestamp, final V object, final L label, final Duration timeToLive) {
        this.addAll((Collection<TimeSeriesEntry<V, L>>)Collections.singletonList(new TimeSeriesEntry(timestamp, object, label)), timeToLive);
    }
    
    @Override
    public RFuture<Void> addAsync(final long timestamp, final V object, final L label, final Duration timeToLive) {
        return this.addAllAsync((Collection<TimeSeriesEntry<V, L>>)Collections.singletonList(new TimeSeriesEntry(timestamp, object, label)), timeToLive);
    }
    
    @Override
    public void addAll(final Map<Long, V> objects, final long timeToLive, final TimeUnit timeUnit) {
        this.get(this.addAllAsync(objects, timeToLive, timeUnit));
    }
    
    @Override
    public RFuture<Void> addAllAsync(final Map<Long, V> objects) {
        return this.addAllAsync(objects, 0L, TimeUnit.MILLISECONDS);
    }
    
    @Override
    public RFuture<Void> addAllAsync(final Map<Long, V> objects, final long timeToLive, final TimeUnit timeUnit) {
        return this.addAllAsync(objects, Duration.ofMillis(timeUnit.toMillis(timeToLive)));
    }
    
    @Override
    public void addAll(final Map<Long, V> objects, final Duration timeToLive) {
        this.get(this.addAllAsync(objects, timeToLive));
    }
    
    @Override
    public RFuture<Void> addAllAsync(final Map<Long, V> objects, final Duration timeToLive) {
        long expirationTime = System.currentTimeMillis();
        if (timeToLive != null && !timeToLive.isZero()) {
            expirationTime += timeToLive.toMillis();
        }
        else {
            expirationTime += TimeUnit.DAYS.toMillis(36500L);
        }
        final List<Object> params = new ArrayList<Object>();
        params.add(expirationTime);
        for (final Map.Entry<Long, V> entry : objects.entrySet()) {
            params.add(entry.getKey());
            final byte[] random = this.getServiceManager().generateIdArray();
            params.add(random);
            this.encode(params, entry.getValue());
        }
        if (timeToLive != null && !timeToLive.isZero()) {
            return this.commandExecutor.evalWriteAsync(this.getRawName(), this.codec, RedisCommands.EVAL_VOID, "for i = 2, #ARGV, 3 do local val = struct.pack('BBc0Lc0Lc0', 2, string.len(ARGV[i+1]), ARGV[i+1], string.len(ARGV[i+2]), ARGV[i+2], 0, ''); redis.call('zadd', KEYS[1], ARGV[i], val); redis.call('zadd', KEYS[2], ARGV[1], val); end; ", Arrays.asList(this.getRawName(), this.timeoutSetName), params.toArray());
        }
        return this.commandExecutor.evalWriteAsync(this.getRawName(), this.codec, RedisCommands.EVAL_VOID, "local expirationTime = ARGV[1]; local lastValues = redis.call('zrange', KEYS[2], -1, -1, 'withscores'); if (#lastValues > 0 and tonumber(lastValues[2]) > tonumber(ARGV[1])) then expirationTime = tonumber(lastValues[2]); end; for i = 2, #ARGV, 3 do local val = struct.pack('BBc0Lc0Lc0', 2, string.len(ARGV[i+1]), ARGV[i+1], string.len(ARGV[i+2]), ARGV[i+2], 0, ''); redis.call('zadd', KEYS[1], ARGV[i], val); redis.call('zadd', KEYS[2], expirationTime + 1, val); end; ", Arrays.asList(this.getRawName(), this.timeoutSetName), params.toArray());
    }
    
    @Override
    public void addAll(final Collection<TimeSeriesEntry<V, L>> entries) {
        this.addAll(entries, null);
    }
    
    @Override
    public RFuture<Void> addAllAsync(final Collection<TimeSeriesEntry<V, L>> entries) {
        return this.addAllAsync(entries, null);
    }
    
    @Override
    public void addAll(final Collection<TimeSeriesEntry<V, L>> entries, final Duration timeToLive) {
        this.get(this.addAllAsync(entries, timeToLive));
    }
    
    @Override
    public RFuture<Void> addAllAsync(final Collection<TimeSeriesEntry<V, L>> entries, final Duration timeToLive) {
        long expirationTime = System.currentTimeMillis();
        if (timeToLive != null) {
            expirationTime += timeToLive.toMillis();
        }
        else {
            expirationTime += TimeUnit.DAYS.toMillis(36500L);
        }
        final List<Object> params = new ArrayList<Object>();
        params.add(expirationTime);
        for (final TimeSeriesEntry<V, L> entry : entries) {
            params.add(entry.getTimestamp());
            final byte[] random = this.getServiceManager().generateIdArray();
            if (entry.getLabel() == null) {
                params.add(2);
            }
            else {
                params.add(3);
            }
            params.add(random);
            this.encode(params, entry.getValue());
            if (entry.getLabel() == null) {
                params.add("");
            }
            else {
                this.encode(params, entry.getLabel());
            }
        }
        if (timeToLive != null) {
            return this.commandExecutor.evalWriteAsync(this.getRawName(), this.codec, RedisCommands.EVAL_VOID, "for i = 2, #ARGV, 5 do local val = struct.pack('BBc0Lc0Lc0', ARGV[i+1], string.len(ARGV[i+2]), ARGV[i+2], string.len(ARGV[i+3]), ARGV[i+3], string.len(ARGV[i+4]), ARGV[i+4]); redis.call('zadd', KEYS[1], ARGV[i], val); redis.call('zadd', KEYS[2], ARGV[1], val); end; ", Arrays.asList(this.getRawName(), this.timeoutSetName), params.toArray());
        }
        return this.commandExecutor.evalWriteAsync(this.getRawName(), this.codec, RedisCommands.EVAL_VOID, "local expirationTime = ARGV[1]; local lastValues = redis.call('zrange', KEYS[2], -1, -1, 'withscores'); if (#lastValues > 0 and tonumber(lastValues[2]) > tonumber(ARGV[1])) then expirationTime = tonumber(lastValues[2]); end; for i = 2, #ARGV, 5 do local val = struct.pack('BBc0Lc0Lc0', ARGV[i+1],string.len(ARGV[i+2]), ARGV[i+2], string.len(ARGV[i+3]), ARGV[i+3], string.len(ARGV[i+4]), ARGV[i+4]); redis.call('zadd', KEYS[1], ARGV[i], val); redis.call('zadd', KEYS[2], expirationTime + 1, val); end; ", Arrays.asList(this.getRawName(), this.timeoutSetName), params.toArray());
    }
    
    @Override
    public int size() {
        return this.get(this.sizeAsync());
    }
    
    @Override
    public RFuture<Integer> sizeAsync() {
        return this.commandExecutor.evalReadAsync(this.getRawName(), LongCodec.INSTANCE, RedisCommands.EVAL_INTEGER, "local values = redis.call('zrangebyscore', KEYS[2], 0, ARGV[1]);return redis.call('zcard', KEYS[1]) - #values;", Arrays.asList(this.getRawName(), this.timeoutSetName), System.currentTimeMillis());
    }
    
    @Override
    public V get(final long timestamp) {
        return this.get(this.getAsync(timestamp));
    }
    
    @Override
    public RFuture<V> getAsync(final long timestamp) {
        return this.commandExecutor.evalReadAsync(this.getRawName(), this.codec, RedisCommands.EVAL_OBJECT, "local values = redis.call('zrangebyscore', KEYS[1], ARGV[2], ARGV[2]);if #values == 0 then return nil;end;local expirationDate = redis.call('zscore', KEYS[2], values[1]); if expirationDate ~= false and tonumber(expirationDate) <= tonumber(ARGV[1]) then return nil;end;local n, t, val, label = struct.unpack('BBc0Lc0Lc0', values[1]); return val;", Arrays.asList(this.getRawName(), this.timeoutSetName), System.currentTimeMillis(), timestamp);
    }
    
    @Override
    public TimeSeriesEntry<V, L> getEntry(final long timestamp) {
        return this.get(this.getEntryAsync(timestamp));
    }
    
    @Override
    public RFuture<TimeSeriesEntry<V, L>> getEntryAsync(final long timestamp) {
        return this.commandExecutor.evalReadAsync(this.getRawName(), this.codec, RedissonTimeSeries.EVAL_ENTRY, "local values = redis.call('zrangebyscore', KEYS[1], ARGV[2], ARGV[2]);if #values == 0 then return nil;end;local expirationDate = redis.call('zscore', KEYS[2], values[1]); if expirationDate ~= false and tonumber(expirationDate) <= tonumber(ARGV[1]) then return nil;end;local n, t, val, label = struct.unpack('BBc0Lc0Lc0', values[1]); if n == 2 then return {n, ARGV[2], val};end;return {n, ARGV[2], val, label};", Arrays.asList(this.getRawName(), this.timeoutSetName), System.currentTimeMillis(), timestamp);
    }
    
    @Override
    public boolean remove(final long timestamp) {
        return this.get(this.removeAsync(timestamp));
    }
    
    @Override
    public RFuture<Boolean> removeAsync(final long timestamp) {
        return this.commandExecutor.evalWriteAsync(this.getRawName(), this.codec, RedisCommands.EVAL_BOOLEAN, "local values = redis.call('zrangebyscore', KEYS[1], ARGV[2], ARGV[2]);if #values == 0 then return 0;end;local expirationDate = redis.call('zscore', KEYS[2], values[1]); if expirationDate ~= false and tonumber(expirationDate) <= tonumber(ARGV[1]) then return 0;end;redis.call('zrem', KEYS[2], values[1]); redis.call('zrem', KEYS[1], values[1]); return 1;", Arrays.asList(this.getRawName(), this.timeoutSetName), System.currentTimeMillis(), timestamp);
    }
    
    @Override
    public V getAndRemove(final long timestamp) {
        return this.get(this.getAndRemoveAsync(timestamp));
    }
    
    @Override
    public RFuture<V> getAndRemoveAsync(final long timestamp) {
        return this.commandExecutor.evalWriteAsync(this.getRawName(), this.codec, RedisCommands.EVAL_OBJECT, "local values = redis.call('zrangebyscore', KEYS[1], ARGV[2], ARGV[2]);if #values == 0 then return nil;end;local expirationDate = redis.call('zscore', KEYS[2], values[1]); if expirationDate ~= false and tonumber(expirationDate) <= tonumber(ARGV[1]) then return nil;end;redis.call('zrem', KEYS[2], values[1]); redis.call('zrem', KEYS[1], values[1]); local n, t, val, label = struct.unpack('BBc0Lc0Lc0', values[1]); return val;", Arrays.asList(this.getRawName(), this.timeoutSetName), System.currentTimeMillis(), timestamp);
    }
    
    @Override
    public TimeSeriesEntry<V, L> getAndRemoveEntry(final long timestamp) {
        return this.get(this.getAndRemoveEntryAsync(timestamp));
    }
    
    @Override
    public RFuture<TimeSeriesEntry<V, L>> getAndRemoveEntryAsync(final long timestamp) {
        return this.commandExecutor.evalWriteAsync(this.getRawName(), this.codec, RedissonTimeSeries.EVAL_ENTRY, "local values = redis.call('zrangebyscore', KEYS[1], ARGV[2], ARGV[2]);if #values == 0 then return nil;end;local expirationDate = redis.call('zscore', KEYS[2], values[1]); if expirationDate ~= false and tonumber(expirationDate) <= tonumber(ARGV[1]) then return nil;end;redis.call('zrem', KEYS[2], values[1]); redis.call('zrem', KEYS[1], values[1]); local n, t, val, label = struct.unpack('BBc0Lc0Lc0', values[1]); if n == 2 then return {n, ARGV[2], val};end;return {n, ARGV[2], val, label};", Arrays.asList(this.getRawName(), this.timeoutSetName), System.currentTimeMillis(), timestamp);
    }
    
    @Override
    public V last() {
        return this.get(this.lastAsync());
    }
    
    @Override
    public RFuture<V> lastAsync() {
        return this.listAsync(-1, 1, RedisCommands.EVAL_FIRST_LIST);
    }
    
    @Override
    public TimeSeriesEntry<V, L> lastEntry() {
        return this.get(this.lastEntryAsync());
    }
    
    @Override
    public RFuture<TimeSeriesEntry<V, L>> lastEntryAsync() {
        return this.listEntriesAsync(-1, 1, RedissonTimeSeries.EVAL_FIRST_ENTRY);
    }
    
    @Override
    public RFuture<Collection<V>> lastAsync(final int count) {
        return this.listAsync(-1, count, RedisCommands.EVAL_LIST_REVERSE);
    }
    
    @Override
    public V first() {
        return this.get(this.firstAsync());
    }
    
    @Override
    public RFuture<V> firstAsync() {
        return this.listAsync(0, 1, RedisCommands.EVAL_FIRST_LIST);
    }
    
    @Override
    public TimeSeriesEntry<V, L> firstEntry() {
        return this.get(this.firstEntryAsync());
    }
    
    @Override
    public RFuture<TimeSeriesEntry<V, L>> firstEntryAsync() {
        return this.listEntriesAsync(0, 1, RedissonTimeSeries.EVAL_FIRST_ENTRY);
    }
    
    @Override
    public RFuture<Collection<V>> firstAsync(final int count) {
        return this.listAsync(0, count, RedisCommands.EVAL_LIST);
    }
    
    @Override
    public Collection<V> first(final int count) {
        return this.get(this.listAsync(0, count, RedisCommands.EVAL_LIST));
    }
    
    @Override
    public Collection<TimeSeriesEntry<V, L>> firstEntries(final int count) {
        return this.get(this.firstEntriesAsync(count));
    }
    
    @Override
    public RFuture<Collection<TimeSeriesEntry<V, L>>> firstEntriesAsync(final int count) {
        return this.listEntriesAsync(0, count, RedissonTimeSeries.EVAL_ENTRIES);
    }
    
    @Override
    public Collection<V> last(final int count) {
        return this.get(this.lastAsync(count));
    }
    
    @Override
    public Collection<TimeSeriesEntry<V, L>> lastEntries(final int count) {
        return this.get(this.lastEntriesAsync(count));
    }
    
    @Override
    public RFuture<Collection<TimeSeriesEntry<V, L>>> lastEntriesAsync(final int count) {
        return this.listEntriesAsync(-2, count, RedissonTimeSeries.EVAL_ENTRIES_REVERSE);
    }
    
    @Override
    public Long firstTimestamp() {
        return this.get(this.firstTimestampAsync());
    }
    
    @Override
    public RFuture<Long> firstTimestampAsync() {
        return this.listTimestampAsync(0, 1, RedisCommands.EVAL_FIRST_LIST);
    }
    
    @Override
    public Long lastTimestamp() {
        return this.get(this.lastTimestampAsync());
    }
    
    @Override
    public RFuture<Long> lastTimestampAsync() {
        return this.listTimestampAsync(-1, 1, RedisCommands.EVAL_FIRST_LIST);
    }
    
    private RFuture<Long> listTimestampAsync(final int startScore, final int limit, final RedisCommand<?> evalCommandType) {
        return this.commandExecutor.evalReadAsync(this.getRawName(), LongCodec.INSTANCE, evalCommandType, "local values;if ARGV[2] == '0' then values = redis.call('zrangebyscore', KEYS[2], ARGV[1], '+inf', 'limit', 0, ARGV[3]);else values = redis.call('zrevrangebyscore', KEYS[2], '+inf', ARGV[1], 'limit', 0, ARGV[3]);end; local result = {}; for i, v in ipairs(values) do local t = redis.call('zscore', KEYS[1], v); table.insert(result, t);end;return result;", Arrays.asList(this.getRawName(), this.timeoutSetName), System.currentTimeMillis(), startScore, limit);
    }
    
    private <T> RFuture<T> listAsync(final int startScore, final int limit, final RedisCommand<?> evalCommandType) {
        return this.commandExecutor.evalReadAsync(this.getRawName(), this.codec, evalCommandType, "local values;if ARGV[2] == '0' then values = redis.call('zrangebyscore', KEYS[2], ARGV[1], '+inf', 'limit', 0, ARGV[3]);else values = redis.call('zrevrangebyscore', KEYS[2], '+inf', ARGV[1], 'limit', 0, ARGV[3]);end; local result = {}; for i, v in ipairs(values) do local n, t, val, label = struct.unpack('BBc0Lc0Lc0', v); table.insert(result, val);end;return result;", Arrays.asList(this.getRawName(), this.timeoutSetName), System.currentTimeMillis(), startScore, limit);
    }
    
    private <T> RFuture<T> listEntriesAsync(final int startScore, final int limit, final RedisCommand<?> evalCommandType) {
        return this.commandExecutor.evalReadAsync(this.getRawName(), this.codec, evalCommandType, "local values;if ARGV[2] == '0' then values = redis.call('zrangebyscore', KEYS[2], ARGV[1], '+inf', 'withscores', 'limit', 0, ARGV[3]);else values = redis.call('zrevrangebyscore', KEYS[2], '+inf', ARGV[1], 'withscores', 'limit', 0, ARGV[3]);end; local result = {}; for i=1, #values, 2 do local score = redis.call('zscore', KEYS[1], values[i]); local n, t, val, label = struct.unpack('BBc0Lc0Lc0', values[i]); table.insert(result, val);if n == 2 then label = 0; end; table.insert(result, label);table.insert(result, n);table.insert(result, score);end;return result;", Arrays.asList(this.getRawName(), this.timeoutSetName), System.currentTimeMillis(), startScore, limit);
    }
    
    @Override
    public int removeRange(final long startTimestamp, final long endTimestamp) {
        return this.get(this.removeRangeAsync(startTimestamp, endTimestamp));
    }
    
    @Override
    public RFuture<Integer> removeRangeAsync(final long startTimestamp, final long endTimestamp) {
        return this.commandExecutor.evalWriteAsync(this.getRawName(), LongCodec.INSTANCE, RedisCommands.EVAL_INTEGER, "local values = redis.call('zrangebyscore', KEYS[1], ARGV[2], ARGV[3]);local counter = 0; for i, v in ipairs(values) do local expirationDate = redis.call('zscore', KEYS[2], v); if tonumber(expirationDate) > tonumber(ARGV[1]) then counter = counter + 1; redis.call('zrem', KEYS[2], v); redis.call('zrem', KEYS[1], v); end;end;return counter;", Arrays.asList(this.getRawName(), this.timeoutSetName), System.currentTimeMillis(), startTimestamp, endTimestamp);
    }
    
    @Override
    public Collection<V> range(final long startTimestamp, final long endTimestamp, final int limit) {
        return this.get(this.rangeAsync(startTimestamp, endTimestamp, limit));
    }
    
    @Override
    public Collection<V> range(final long startTimestamp, final long endTimestamp) {
        return this.get(this.rangeAsync(startTimestamp, endTimestamp));
    }
    
    @Override
    public Collection<TimeSeriesEntry<V, L>> entryRange(final long startTimestamp, final long endTimestamp) {
        return this.get(this.entryRangeAsync(false, startTimestamp, endTimestamp, 0));
    }
    
    @Override
    public Collection<TimeSeriesEntry<V, L>> entryRangeReversed(final long startTimestamp, final long endTimestamp) {
        return this.get(this.entryRangeAsync(true, startTimestamp, endTimestamp, 0));
    }
    
    @Override
    public RFuture<Collection<TimeSeriesEntry<V, L>>> entryRangeReversedAsync(final long startTimestamp, final long endTimestamp) {
        return this.entryRangeAsync(true, startTimestamp, endTimestamp, 0);
    }
    
    @Override
    public RFuture<Collection<TimeSeriesEntry<V, L>>> entryRangeAsync(final long startTimestamp, final long endTimestamp) {
        return this.entryRangeAsync(false, startTimestamp, endTimestamp, 0);
    }
    
    private RFuture<Collection<TimeSeriesEntry<V, L>>> entryRangeAsync(final boolean reverse, final long startTimestamp, final long endTimestamp, final int limit) {
        return this.commandExecutor.evalReadAsync(this.getRawName(), this.codec, RedissonTimeSeries.EVAL_ENTRIES, "local result = {}; local from = ARGV[2]; local to = ARGV[3]; local limit = tonumber(ARGV[4]); local cmd = 'zrangebyscore'; if ARGV[5] ~= '0' then from = ARGV[3]; to = ARGV[2]; cmd = 'zrevrangebyscore';end; while true do local values;if ARGV[4] ~= '0' then values = redis.call(cmd, KEYS[1], from, to, 'withscores', 'limit', 0, limit);else values = redis.call(cmd, KEYS[1], from, to, 'withscores');end; for i=1, #values, 2 do local expirationDate = redis.call('zscore', KEYS[2], values[i]);if tonumber(expirationDate) > tonumber(ARGV[1]) then local n, t, val, label = struct.unpack('BBc0Lc0Lc0', values[i]); table.insert(result, val);if n == 2 then label = 0; end; table.insert(result, label);table.insert(result, n);table.insert(result, values[i+1]);end;end;if limit == 0 or #result/4 == tonumber(ARGV[4]) or #values/2 < limit then return result;end;from = '(' .. values[#values];limit = tonumber(ARGV[4]) - #result/4;end;", Arrays.asList(this.getRawName(), this.timeoutSetName), System.currentTimeMillis(), startTimestamp, endTimestamp, limit, Boolean.compare(reverse, false), this.encode((Object)null));
    }
    
    @Override
    public Collection<V> rangeReversed(final long startTimestamp, final long endTimestamp, final int limit) {
        return this.get(this.rangeReversedAsync(startTimestamp, endTimestamp, limit));
    }
    
    @Override
    public RFuture<Collection<V>> rangeAsync(final long startTimestamp, final long endTimestamp) {
        return this.rangeAsync(startTimestamp, endTimestamp, 0);
    }
    
    @Override
    public RFuture<Collection<V>> rangeAsync(final long startTimestamp, final long endTimestamp, final int limit) {
        return this.rangeAsync(false, startTimestamp, endTimestamp, limit);
    }
    
    @Override
    public Collection<V> rangeReversed(final long startTimestamp, final long endTimestamp) {
        return this.get(this.rangeReversedAsync(startTimestamp, endTimestamp));
    }
    
    @Override
    public RFuture<Collection<V>> rangeReversedAsync(final long startTimestamp, final long endTimestamp) {
        return this.rangeReversedAsync(startTimestamp, endTimestamp, 0);
    }
    
    @Override
    public RFuture<Collection<V>> rangeReversedAsync(final long startTimestamp, final long endTimestamp, final int limit) {
        return this.rangeAsync(true, startTimestamp, endTimestamp, limit);
    }
    
    private RFuture<Collection<V>> rangeAsync(final boolean reverse, final long startTimestamp, final long endTimestamp, final int limit) {
        return this.commandExecutor.evalReadAsync(this.getRawName(), this.codec, RedisCommands.EVAL_LIST, "local result = {}; local from = ARGV[2]; local to = ARGV[3]; local limit = tonumber(ARGV[4]); local cmd = 'zrangebyscore'; if ARGV[5] ~= '0' then from = ARGV[3]; to = ARGV[2]; cmd = 'zrevrangebyscore';end; while true do local values;if ARGV[4] ~= '0' then values = redis.call(cmd, KEYS[1], from, to, 'withscores', 'limit', 0, limit);else values = redis.call(cmd, KEYS[1], from, to, 'withscores');end; for i=1, #values, 2 do local expirationDate = redis.call('zscore', KEYS[2], values[i]);if tonumber(expirationDate) > tonumber(ARGV[1]) then local n, t, val, label = struct.unpack('BBc0Lc0Lc0', values[i]); table.insert(result, val);end;end;if limit == 0 or #result == tonumber(ARGV[4]) or #values/2 < tonumber(limit) then return result;end;from = '(' .. values[#values];limit = tonumber(ARGV[4]) - #result;end;", Arrays.asList(this.getRawName(), this.timeoutSetName), System.currentTimeMillis(), startTimestamp, endTimestamp, limit, Boolean.compare(reverse, false));
    }
    
    @Override
    public Collection<TimeSeriesEntry<V, L>> entryRange(final long startTimestamp, final long endTimestamp, final int limit) {
        return this.get(this.entryRangeAsync(startTimestamp, endTimestamp, limit));
    }
    
    @Override
    public RFuture<Collection<TimeSeriesEntry<V, L>>> entryRangeAsync(final long startTimestamp, final long endTimestamp, final int limit) {
        return this.entryRangeAsync(false, startTimestamp, endTimestamp, limit);
    }
    
    @Override
    public Collection<TimeSeriesEntry<V, L>> entryRangeReversed(final long startTimestamp, final long endTimestamp, final int limit) {
        return this.get(this.entryRangeReversedAsync(startTimestamp, endTimestamp, limit));
    }
    
    @Override
    public RFuture<Collection<TimeSeriesEntry<V, L>>> entryRangeReversedAsync(final long startTimestamp, final long endTimestamp, final int limit) {
        return this.entryRangeAsync(true, startTimestamp, endTimestamp, limit);
    }
    
    @Override
    public Collection<V> pollFirst(final int count) {
        return this.get(this.pollFirstAsync(count));
    }
    
    @Override
    public Collection<V> pollLast(final int count) {
        return this.get(this.pollLastAsync(count));
    }
    
    @Override
    public RFuture<Collection<V>> pollFirstAsync(final int count) {
        if (count <= 0) {
            return new CompletableFutureWrapper<Collection<V>>((Collection<V>)Collections.emptyList());
        }
        return this.pollAsync(0, count, RedisCommands.EVAL_LIST);
    }
    
    @Override
    public RFuture<Collection<V>> pollLastAsync(final int count) {
        if (count <= 0) {
            return new CompletableFutureWrapper<Collection<V>>((Collection<V>)Collections.emptyList());
        }
        return this.pollAsync(-1, count, RedisCommands.EVAL_LIST_REVERSE);
    }
    
    @Override
    public Collection<TimeSeriesEntry<V, L>> pollFirstEntries(final int count) {
        return this.get(this.pollFirstEntriesAsync(count));
    }
    
    @Override
    public RFuture<Collection<TimeSeriesEntry<V, L>>> pollFirstEntriesAsync(final int count) {
        if (count <= 0) {
            return new CompletableFutureWrapper<Collection<TimeSeriesEntry<V, L>>>((Collection<TimeSeriesEntry<V, L>>)Collections.emptyList());
        }
        return this.pollEntriesAsync(0, count, RedissonTimeSeries.EVAL_ENTRIES);
    }
    
    @Override
    public Collection<TimeSeriesEntry<V, L>> pollLastEntries(final int count) {
        return this.get(this.pollLastEntriesAsync(count));
    }
    
    @Override
    public RFuture<Collection<TimeSeriesEntry<V, L>>> pollLastEntriesAsync(final int count) {
        if (count <= 0) {
            return new CompletableFutureWrapper<Collection<TimeSeriesEntry<V, L>>>((Collection<TimeSeriesEntry<V, L>>)Collections.emptyList());
        }
        return this.pollEntriesAsync(-1, count, RedissonTimeSeries.EVAL_ENTRIES_REVERSE);
    }
    
    @Override
    public V pollFirst() {
        return this.get(this.pollFirstAsync());
    }
    
    @Override
    public V pollLast() {
        return this.get(this.pollLastAsync());
    }
    
    @Override
    public RFuture<V> pollFirstAsync() {
        return this.pollAsync(0, 1, RedisCommands.EVAL_FIRST_LIST);
    }
    
    @Override
    public RFuture<V> pollLastAsync() {
        return this.pollAsync(-1, 1, RedisCommands.EVAL_FIRST_LIST);
    }
    
    @Override
    public TimeSeriesEntry<V, L> pollFirstEntry() {
        return this.get(this.pollFirstEntryAsync());
    }
    
    @Override
    public RFuture<TimeSeriesEntry<V, L>> pollFirstEntryAsync() {
        return this.pollEntriesAsync(0, 1, RedissonTimeSeries.EVAL_FIRST_ENTRY);
    }
    
    @Override
    public TimeSeriesEntry<V, L> pollLastEntry() {
        return this.get(this.pollLastEntryAsync());
    }
    
    @Override
    public RFuture<TimeSeriesEntry<V, L>> pollLastEntryAsync() {
        return this.pollEntriesAsync(-1, 1, RedissonTimeSeries.EVAL_FIRST_ENTRY);
    }
    
    private <T> RFuture<T> pollAsync(final int startScore, final int limit, final RedisCommand<?> command) {
        return this.commandExecutor.evalWriteAsync(this.getRawName(), this.codec, command, "local values;if ARGV[2] == '0' then values = redis.call('zrangebyscore', KEYS[2], ARGV[1], '+inf', 'limit', 0, ARGV[3]);else values = redis.call('zrevrangebyscore', KEYS[2], '+inf', ARGV[1], 'limit', 0, ARGV[3]);end; local result = {}; for i, v in ipairs(values) do redis.call('zrem', KEYS[2], v); redis.call('zrem', KEYS[1], v); local n, t, val, label = struct.unpack('BBc0Lc0Lc0', v); table.insert(result, val);end;return result;", Arrays.asList(this.getRawName(), this.timeoutSetName), System.currentTimeMillis(), startScore, limit);
    }
    
    private <T> RFuture<T> pollEntriesAsync(final int startScore, final int limit, final RedisCommand<?> command) {
        return this.commandExecutor.evalWriteAsync(this.getRawName(), this.codec, command, "local values;if ARGV[2] == '0' then values = redis.call('zrangebyscore', KEYS[2], ARGV[1], '+inf', 'withscores', 'limit', 0, ARGV[3]);else values = redis.call('zrevrangebyscore', KEYS[2], '+inf', ARGV[1], 'withscores', 'limit', 0, ARGV[3]);end; local result = {}; for i=1, #values, 2 do local score = redis.call('zscore', KEYS[1], values[i]); redis.call('zrem', KEYS[2], values[i]); redis.call('zrem', KEYS[1], values[i]); local n, t, val, label = struct.unpack('BBc0Lc0Lc0', values[i]); table.insert(result, val);if n == 2 then label = 0; end; table.insert(result, label);table.insert(result, n);table.insert(result, score);end;return result;", Arrays.asList(this.getRawName(), this.timeoutSetName), System.currentTimeMillis(), startScore, limit);
    }
    
    public ListScanResult<Object> scanIterator(final String name, final RedisClient client, final String startPos, final int count) {
        final RFuture<ListScanResult<Object>> f = this.scanIteratorAsync(name, client, startPos, count);
        return this.get(f);
    }
    
    public RFuture<ListScanResult<Object>> scanIteratorAsync(final String name, final RedisClient client, final String startPos, final int count) {
        final List<Object> params = new ArrayList<Object>();
        params.add(startPos);
        params.add(System.currentTimeMillis());
        params.add(count);
        return this.commandExecutor.evalReadAsync(client, name, this.codec, RedisCommands.EVAL_SCAN, "local result = {}; local res = redis.call('zrange', KEYS[1], ARGV[1], tonumber(ARGV[1]) + tonumber(ARGV[3]) - 1); for i, value in ipairs(res) do local expirationDate = redis.call('zscore', KEYS[2], value); if tonumber(expirationDate) > tonumber(ARGV[2]) then local n, t, val, label = struct.unpack('BBc0Lc0Lc0', value); table.insert(result, val);end;end;local nextPos = tonumber(ARGV[1]) + tonumber(ARGV[3]); if #res < tonumber(ARGV[3]) then nextPos = 0;end;return {tostring(nextPos), result};", Arrays.asList(name, this.timeoutSetName), params.toArray());
    }
    
    @Override
    public Iterator<V> iterator(final int count) {
        return (Iterator<V>)new RedissonBaseIterator<V>() {
            @Override
            protected ListScanResult<Object> iterator(final RedisClient client, final String nextIterPos) {
                return RedissonTimeSeries.this.scanIterator(RedissonTimeSeries.this.getRawName(), client, nextIterPos, count);
            }
            
            @Override
            protected void remove(final Object value) {
                throw new UnsupportedOperationException();
            }
        };
    }
    
    @Override
    public Iterator<V> iterator() {
        return this.iterator(10);
    }
    
    @Override
    public Stream<V> stream() {
        return this.toStream(this.iterator());
    }
    
    @Override
    public Stream<V> stream(final int count) {
        return this.toStream(this.iterator(count));
    }
    
    @Override
    public void destroy() {
        if (this.evictionScheduler != null) {
            this.evictionScheduler.remove(this.getRawName());
        }
        this.removeListeners();
    }
    
    @Override
    public RFuture<Boolean> deleteAsync() {
        return this.deleteAsync(this.getRawName(), this.timeoutSetName);
    }
    
    public RFuture<Boolean> expireAsync(final long timeToLive, final TimeUnit timeUnit, final String param, final String... keys) {
        return super.expireAsync(timeToLive, timeUnit, param, this.getRawName(), this.timeoutSetName);
    }
    
    @Override
    protected RFuture<Boolean> expireAtAsync(final long timestamp, final String param, final String... keys) {
        return super.expireAtAsync(timestamp, this.getRawName(), this.timeoutSetName);
    }
    
    @Override
    public RFuture<Boolean> clearExpireAsync() {
        return this.clearExpireAsync(this.getRawName(), this.timeoutSetName);
    }
    
    @Override
    public RFuture<Long> sizeInMemoryAsync() {
        final List<Object> keys = Arrays.asList(this.getRawName(), this.timeoutSetName);
        return super.sizeInMemoryAsync(keys);
    }
    
    public RFuture<Boolean> copyAsync(final List<Object> keys, final int database, final boolean replace) {
        final String newName = keys.get(1);
        final List<Object> kks = Arrays.asList(this.getRawName(), this.timeoutSetName, newName, this.getTimeoutSetName(newName));
        return super.copyAsync(kks, database, replace);
    }
    
    @Override
    public RFuture<Void> renameAsync(final String nn) {
        final String newName = this.mapName(nn);
        final List<Object> kks = Arrays.asList(this.getRawName(), this.timeoutSetName, newName, this.getTimeoutSetName(newName));
        return this.renameAsync(this.commandExecutor, kks, () -> {
            this.setName(nn);
            this.timeoutSetName = this.getTimeoutSetName(newName);
        });
    }
    
    @Override
    public RFuture<Boolean> renamenxAsync(final String nn) {
        final String newName = this.mapName(nn);
        final List<Object> kks = Arrays.asList(this.getRawName(), this.timeoutSetName, newName, this.getTimeoutSetName(newName));
        return this.renamenxAsync(this.commandExecutor, kks, value -> {
            if (value) {
                this.setName(nn);
                this.timeoutSetName = this.getTimeoutSetName(newName);
            }
        });
    }
    
    @Override
    public int addListener(final ObjectListener listener) {
        if (listener instanceof ScoredSortedSetAddListener) {
            return this.addListener("__keyevent@*:zadd", (ScoredSortedSetAddListener)listener, ScoredSortedSetAddListener::onAdd);
        }
        if (listener instanceof ScoredSortedSetRemoveListener) {
            return this.addListener("__keyevent@*:zrem", (ScoredSortedSetRemoveListener)listener, ScoredSortedSetRemoveListener::onRemove);
        }
        if (listener instanceof TrackingListener) {
            return this.addTrackingListener((TrackingListener)listener);
        }
        return super.addListener(listener);
    }
    
    @Override
    public RFuture<Integer> addListenerAsync(final ObjectListener listener) {
        if (listener instanceof ScoredSortedSetAddListener) {
            return this.addListenerAsync("__keyevent@*:zadd", (ScoredSortedSetAddListener)listener, ScoredSortedSetAddListener::onAdd);
        }
        if (listener instanceof ScoredSortedSetRemoveListener) {
            return this.addListenerAsync("__keyevent@*:zrem", (ScoredSortedSetRemoveListener)listener, ScoredSortedSetRemoveListener::onRemove);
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
    
    static {
        EVAL_FIRST_ENTRY = new RedisCommand<Object>("EVAL", new TimeSeriesFirstEntryReplayDecoder() {});
        EVAL_ENTRIES = new RedisCommand<List<TimeSeriesEntry<Object, Object>>>("EVAL", new TimeSeriesEntryReplayDecoder());
        EVAL_ENTRIES_REVERSE = new RedisCommand<List<TimeSeriesEntry<Object, Object>>>("EVAL", new TimeSeriesEntryReplayDecoder(true));
        EVAL_ENTRY = new RedisCommand<TimeSeriesEntry<Object, Object>>("EVAL", new TimeSeriesSingleEntryReplayDecoder());
    }
}
