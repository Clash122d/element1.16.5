// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson;

import java.time.Instant;
import java.util.Date;
import java.util.concurrent.CompletableFuture;
import ru.elementcraft.commons.__libraries__.org.redisson.api.listener.TrackingListener;
import ru.elementcraft.commons.__libraries__.org.redisson.api.listener.ScoredSortedSetRemoveListener;
import ru.elementcraft.commons.__libraries__.org.redisson.api.listener.ScoredSortedSetAddListener;
import ru.elementcraft.commons.__libraries__.org.redisson.api.ObjectListener;
import java.util.stream.Stream;
import java.util.function.Function;
import java.util.concurrent.CompletionStage;
import java.util.function.Supplier;
import java.util.function.Consumer;
import java.util.Set;
import ru.elementcraft.commons.__libraries__.org.redisson.api.SortOrder;
import java.util.Arrays;
import ru.elementcraft.commons.__libraries__.org.redisson.iterator.RedissonBaseIterator;
import ru.elementcraft.commons.__libraries__.org.redisson.client.RedisClient;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.RankedEntry;
import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.DoubleCodec;
import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.StringCodec;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.IntegerCodec;
import java.math.BigDecimal;
import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.LongCodec;
import java.util.Map;
import java.util.ArrayList;
import java.util.concurrent.TimeUnit;
import java.time.Duration;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.ScoredEntry;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.RedisCommand;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.RedisCommands;
import ru.elementcraft.commons.__libraries__.org.redisson.misc.CompletableFutureWrapper;
import java.util.Collections;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RFuture;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RObject;
import ru.elementcraft.commons.__libraries__.org.redisson.mapreduce.RedissonCollectionMapReduce;
import ru.elementcraft.commons.__libraries__.org.redisson.api.mapreduce.RCollectionMapReduce;
import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.Codec;
import ru.elementcraft.commons.__libraries__.org.redisson.command.CommandAsyncExecutor;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RedissonClient;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RScoredSortedSet;

public class RedissonScoredSortedSet<V> extends RedissonExpirable implements RScoredSortedSet<V>
{
    private RedissonClient redisson;
    
    public RedissonScoredSortedSet(final CommandAsyncExecutor commandExecutor, final String name, final RedissonClient redisson) {
        super(commandExecutor, name);
        this.redisson = redisson;
    }
    
    public RedissonScoredSortedSet(final Codec codec, final CommandAsyncExecutor commandExecutor, final String name, final RedissonClient redisson) {
        super(codec, commandExecutor, name);
        this.redisson = redisson;
    }
    
    @Override
    public <KOut, VOut> RCollectionMapReduce<V, KOut, VOut> mapReduce() {
        return new RedissonCollectionMapReduce<V, KOut, VOut>(this, this.redisson, this.commandExecutor);
    }
    
    @Override
    public Collection<V> readAll() {
        return this.get(this.readAllAsync());
    }
    
    @Override
    public RFuture<Collection<V>> readAllAsync() {
        return this.valueRangeAsync(0, -1);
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
        return this.poll(0, count - 1, RedisCommands.EVAL_LIST);
    }
    
    @Override
    public RFuture<Collection<V>> pollLastAsync(final int count) {
        if (count <= 0) {
            return new CompletableFutureWrapper<Collection<V>>((Collection<V>)Collections.emptyList());
        }
        return this.poll(-count, -1, RedisCommands.EVAL_LIST);
    }
    
    @Override
    public RFuture<V> pollFirstAsync() {
        return this.poll(0, 0, RedisCommands.EVAL_FIRST_LIST);
    }
    
    @Override
    public RFuture<V> pollLastAsync() {
        return this.poll(-1, -1, RedisCommands.EVAL_FIRST_LIST);
    }
    
    private <T> RFuture<T> poll(final int from, final int to, final RedisCommand<?> command) {
        return this.commandExecutor.evalWriteAsync(this.getRawName(), this.codec, command, "local v = redis.call('zrange', KEYS[1], ARGV[1], ARGV[2]); if #v > 0 then redis.call('zremrangebyrank', KEYS[1], ARGV[1], ARGV[2]); return v; end return v;", (List<Object>)Collections.singletonList(this.name), from, to);
    }
    
    private <T> RFuture<T> pollEntries(final int from, final int to, final RedisCommand<?> command) {
        return this.commandExecutor.evalWriteAsync(this.getRawName(), this.codec, command, "local v = redis.call('zrange', KEYS[1], ARGV[1], ARGV[2], 'WITHSCORES'); if #v > 0 then redis.call('zremrangebyrank', KEYS[1], ARGV[1], ARGV[2]); return v; end return v;", (List<Object>)Collections.singletonList(this.name), from, to);
    }
    
    @Override
    public ScoredEntry<V> pollFirstEntry() {
        return this.get(this.pollFirstEntryAsync());
    }
    
    @Override
    public ScoredEntry<V> pollLastEntry() {
        return this.get(this.pollLastEntryAsync());
    }
    
    @Override
    public RFuture<ScoredEntry<V>> pollFirstEntryAsync() {
        return this.pollEntry(0, 0, RedisCommands.EVAL_FIRST_LIST_ENTRY);
    }
    
    @Override
    public RFuture<ScoredEntry<V>> pollLastEntryAsync() {
        return this.pollEntry(-1, -1, RedisCommands.EVAL_FIRST_LIST_ENTRY);
    }
    
    @Override
    public List<ScoredEntry<V>> pollFirstEntries(final int count) {
        return this.get(this.pollFirstEntriesAsync(count));
    }
    
    @Override
    public List<ScoredEntry<V>> pollLastEntries(final int count) {
        return this.get(this.pollLastEntriesAsync(count));
    }
    
    @Override
    public RFuture<List<ScoredEntry<V>>> pollFirstEntriesAsync(final int count) {
        if (count <= 0) {
            return new CompletableFutureWrapper<List<ScoredEntry<V>>>(Collections.emptyList());
        }
        return this.pollEntries(0, count - 1, RedisCommands.EVAL_LIST_ENTRY);
    }
    
    @Override
    public RFuture<List<ScoredEntry<V>>> pollLastEntriesAsync(final int count) {
        if (count <= 0) {
            return new CompletableFutureWrapper<List<ScoredEntry<V>>>(Collections.emptyList());
        }
        return this.pollEntries(-count, -1, RedisCommands.EVAL_LIST_ENTRY);
    }
    
    private <T> RFuture<T> pollEntry(final int from, final int to, final RedisCommand<?> command) {
        return this.commandExecutor.evalWriteAsync(this.getRawName(), this.codec, command, "local v = redis.call('zrange', KEYS[1], ARGV[1], ARGV[2], 'withscores'); if #v > 0 then redis.call('zremrangebyrank', KEYS[1], ARGV[1], ARGV[2]); return v; end return v;", (List<Object>)Collections.singletonList(this.getRawName()), from, to);
    }
    
    @Override
    public List<ScoredEntry<V>> pollFirstEntries(final Duration duration, final int count) {
        return this.get(this.pollFirstEntriesAsync(duration, count));
    }
    
    @Override
    public List<ScoredEntry<V>> pollLastEntries(final Duration duration, final int count) {
        return this.get(this.pollLastEntriesAsync(duration, count));
    }
    
    @Override
    public RFuture<List<ScoredEntry<V>>> pollFirstEntriesAsync(final Duration duration, final int count) {
        return this.commandExecutor.writeAsync(this.getRawName(), this.codec, RedisCommands.BZMPOP_ENTRIES, duration.getSeconds(), 1, this.getRawName(), "MIN", "COUNT", count);
    }
    
    @Override
    public RFuture<List<ScoredEntry<V>>> pollLastEntriesAsync(final Duration duration, final int count) {
        return this.commandExecutor.writeAsync(this.getRawName(), this.codec, RedisCommands.BZMPOP_ENTRIES, duration.getSeconds(), 1, this.getRawName(), "MAX", "COUNT", count);
    }
    
    @Override
    public V pollFirst(final long timeout, final TimeUnit unit) {
        return this.get(this.pollFirstAsync(timeout, unit));
    }
    
    @Override
    public RFuture<V> pollFirstAsync(final long timeout, final TimeUnit unit) {
        return this.commandExecutor.writeAsync(this.getRawName(), this.codec, RedisCommands.BZPOPMIN_VALUE, this.getRawName(), this.toSeconds(timeout, unit));
    }
    
    @Override
    public V pollFirstFromAny(final long timeout, final TimeUnit unit, final String... queueNames) {
        return this.get(this.pollFirstFromAnyAsync(timeout, unit, queueNames));
    }
    
    @Override
    public RFuture<V> pollFirstFromAnyAsync(final long timeout, final TimeUnit unit, final String... queueNames) {
        return this.commandExecutor.pollFromAnyAsync(this.getRawName(), this.codec, RedisCommands.BZPOPMIN_VALUE, this.toSeconds(timeout, unit), queueNames);
    }
    
    @Override
    public List<V> pollFirstFromAny(final Duration duration, final int count, final String... queueNames) {
        return this.get(this.pollFirstFromAnyAsync(duration, count, queueNames));
    }
    
    @Override
    public RFuture<List<V>> pollFirstFromAnyAsync(final Duration duration, final int count, final String... queueNames) {
        final List<Object> params = new ArrayList<Object>();
        params.add(duration.getSeconds());
        params.add(queueNames.length + 1);
        params.add(this.getRawName());
        params.addAll(this.map(queueNames));
        params.add("MIN");
        params.add("COUNT");
        params.add(count);
        return this.commandExecutor.writeAsync(this.getRawName(), this.codec, RedisCommands.BZMPOP_SINGLE_LIST, params.toArray());
    }
    
    @Override
    public List<V> pollFirstFromAny(final int count, final String... queueNames) {
        return this.get(this.pollFirstFromAnyAsync(count, queueNames));
    }
    
    @Override
    public RFuture<List<V>> pollFirstFromAnyAsync(final int count, final String... queueNames) {
        final List<Object> params = new ArrayList<Object>();
        params.add(queueNames.length + 1);
        params.add(this.getRawName());
        params.addAll(this.map(queueNames));
        params.add("MIN");
        params.add("COUNT");
        params.add(count);
        return this.commandExecutor.writeAsync(this.getRawName(), this.codec, RedisCommands.ZMPOP_VALUES, params.toArray());
    }
    
    @Override
    public Map<String, Map<V, Double>> pollFirstEntriesFromAny(final int count, final String... queueNames) {
        return this.get(this.pollFirstEntriesFromAnyAsync(count, queueNames));
    }
    
    @Override
    public RFuture<Map<String, Map<V, Double>>> pollFirstEntriesFromAnyAsync(final int count, final String... queueNames) {
        final List<Object> params = new ArrayList<Object>();
        params.add(queueNames.length + 1);
        params.add(this.getRawName());
        params.addAll(this.map(queueNames));
        params.add("MIN");
        params.add("COUNT");
        params.add(count);
        return this.commandExecutor.writeAsync(this.getRawName(), this.codec, RedisCommands.ZMPOP, params.toArray());
    }
    
    @Override
    public Map<String, Map<V, Double>> pollFirstEntriesFromAny(final Duration duration, final int count, final String... queueNames) {
        return this.get(this.pollFirstEntriesFromAnyAsync(duration, count, queueNames));
    }
    
    @Override
    public RFuture<Map<String, Map<V, Double>>> pollFirstEntriesFromAnyAsync(final Duration duration, final int count, final String... queueNames) {
        final List<Object> params = new ArrayList<Object>();
        params.add(duration.getSeconds());
        params.add(queueNames.length + 1);
        params.add(this.getRawName());
        params.addAll(this.map(queueNames));
        params.add("MIN");
        params.add("COUNT");
        params.add(count);
        return this.commandExecutor.writeAsync(this.getRawName(), this.codec, RedisCommands.BZMPOP, params.toArray());
    }
    
    @Override
    public V pollLastFromAny(final long timeout, final TimeUnit unit, final String... queueNames) {
        return this.get(this.pollLastFromAnyAsync(timeout, unit, queueNames));
    }
    
    @Override
    public RFuture<V> pollLastFromAnyAsync(final long timeout, final TimeUnit unit, final String... queueNames) {
        return this.commandExecutor.pollFromAnyAsync(this.getRawName(), this.codec, RedisCommands.BZPOPMAX_VALUE, this.toSeconds(timeout, unit), queueNames);
    }
    
    @Override
    public List<V> pollLastFromAny(final Duration duration, final int count, final String... queueNames) {
        return this.get(this.pollLastFromAnyAsync(duration, count, queueNames));
    }
    
    @Override
    public RFuture<List<V>> pollLastFromAnyAsync(final Duration duration, final int count, final String... queueNames) {
        final List<Object> params = new ArrayList<Object>();
        params.add(duration.getSeconds());
        params.add(queueNames.length + 1);
        params.add(this.getRawName());
        params.addAll(this.map(queueNames));
        params.add("MAX");
        params.add("COUNT");
        params.add(count);
        return this.commandExecutor.writeAsync(this.getRawName(), this.codec, RedisCommands.BZMPOP_SINGLE_LIST, params.toArray());
    }
    
    @Override
    public List<V> pollLastFromAny(final int count, final String... queueNames) {
        return this.get(this.pollFirstFromAnyAsync(count, queueNames));
    }
    
    @Override
    public RFuture<List<V>> pollLastFromAnyAsync(final int count, final String... queueNames) {
        final List<Object> params = new ArrayList<Object>();
        params.add(queueNames.length + 1);
        params.add(this.getRawName());
        params.addAll(this.map(queueNames));
        params.add("MAX");
        params.add("COUNT");
        params.add(count);
        return this.commandExecutor.writeAsync(this.getRawName(), this.codec, RedisCommands.ZMPOP_VALUES, params.toArray());
    }
    
    @Override
    public Map<String, Map<V, Double>> pollLastEntriesFromAny(final int count, final String... queueNames) {
        return this.get(this.pollLastEntriesFromAnyAsync(count, queueNames));
    }
    
    @Override
    public RFuture<Map<String, Map<V, Double>>> pollLastEntriesFromAnyAsync(final int count, final String... queueNames) {
        final List<Object> params = new ArrayList<Object>();
        params.add(queueNames.length + 1);
        params.add(this.getRawName());
        params.addAll(this.map(queueNames));
        params.add("MAX");
        params.add("COUNT");
        params.add(count);
        return this.commandExecutor.writeAsync(this.getRawName(), this.codec, RedisCommands.ZMPOP, params.toArray());
    }
    
    @Override
    public Map<String, Map<V, Double>> pollLastEntriesFromAny(final Duration duration, final int count, final String... queueNames) {
        return this.get(this.pollLastEntriesFromAnyAsync(duration, count, queueNames));
    }
    
    @Override
    public RFuture<Map<String, Map<V, Double>>> pollLastEntriesFromAnyAsync(final Duration duration, final int count, final String... queueNames) {
        final List<Object> params = new ArrayList<Object>();
        params.add(duration.getSeconds());
        params.add(queueNames.length + 1);
        params.add(this.getRawName());
        params.addAll(this.map(queueNames));
        params.add("MAX");
        params.add("COUNT");
        params.add(count);
        return this.commandExecutor.writeAsync(this.getRawName(), this.codec, RedisCommands.BZMPOP, params.toArray());
    }
    
    @Override
    public V pollLast(final long timeout, final TimeUnit unit) {
        return this.get(this.pollLastAsync(timeout, unit));
    }
    
    @Override
    public RFuture<V> pollLastAsync(final long timeout, final TimeUnit unit) {
        return this.commandExecutor.writeAsync(this.getRawName(), this.codec, RedisCommands.BZPOPMAX_VALUE, this.getRawName(), this.toSeconds(timeout, unit));
    }
    
    @Override
    public List<V> pollFirst(final Duration duration, final int count) {
        return this.get(this.pollFirstAsync(duration, count));
    }
    
    @Override
    public RFuture<List<V>> pollFirstAsync(final Duration duration, final int count) {
        return this.commandExecutor.writeAsync(this.getRawName(), this.codec, RedisCommands.BZMPOP_SINGLE_LIST, duration.getSeconds(), 1, this.getRawName(), "MIN", "COUNT", count);
    }
    
    @Override
    public List<V> pollLast(final Duration duration, final int count) {
        return this.get(this.pollLastAsync(duration, count));
    }
    
    @Override
    public RFuture<List<V>> pollLastAsync(final Duration duration, final int count) {
        return this.commandExecutor.writeAsync(this.getRawName(), this.codec, RedisCommands.BZMPOP_SINGLE_LIST, duration.getSeconds(), 1, this.getRawName(), "MAX", "COUNT", count);
    }
    
    @Override
    public V random() {
        return this.get(this.randomAsync());
    }
    
    @Override
    public Collection<V> random(final int count) {
        return this.get(this.randomAsync(count));
    }
    
    @Override
    public RFuture<V> randomAsync() {
        return this.commandExecutor.writeAsync(this.getRawName(), this.codec, RedisCommands.ZRANDMEMBER_SINGLE, this.getRawName());
    }
    
    @Override
    public RFuture<Collection<V>> randomAsync(final int count) {
        return this.commandExecutor.writeAsync(this.getRawName(), this.codec, RedisCommands.ZRANDMEMBER, this.getRawName(), count);
    }
    
    @Override
    public Map<V, Double> randomEntries(final int count) {
        return this.get(this.randomEntriesAsync(count));
    }
    
    @Override
    public RFuture<Map<V, Double>> randomEntriesAsync(final int count) {
        return this.commandExecutor.writeAsync(this.getRawName(), this.codec, RedisCommands.ZRANDMEMBER_ENTRIES, this.getRawName(), count, "WITHSCORES");
    }
    
    @Override
    public boolean add(final double score, final V object) {
        return this.get(this.addAsync(score, object));
    }
    
    @Override
    public Integer addAndGetRank(final double score, final V object) {
        return this.get(this.addAndGetRankAsync(score, object));
    }
    
    @Override
    public RFuture<Integer> addAndGetRankAsync(final double score, final V object) {
        final String name = this.getRawName(object);
        return this.commandExecutor.evalWriteAsync(name, LongCodec.INSTANCE, RedisCommands.EVAL_INTEGER, "redis.call('zadd', KEYS[1], ARGV[1], ARGV[2]);return redis.call('zrank', KEYS[1], ARGV[2]); ", (List<Object>)Collections.singletonList(name), new BigDecimal(score).toPlainString(), this.encode(object));
    }
    
    @Override
    public Integer addAndGetRevRank(final double score, final V object) {
        return this.get(this.addAndGetRevRankAsync(score, object));
    }
    
    @Override
    public List<Integer> addAndGetRevRank(final Map<? extends V, Double> map) {
        return this.get(this.addAndGetRevRankAsync(map));
    }
    
    @Override
    public RFuture<Integer> addAndGetRevRankAsync(final double score, final V object) {
        final String name = this.getRawName(object);
        return this.commandExecutor.evalWriteAsync(name, LongCodec.INSTANCE, RedisCommands.EVAL_INTEGER, "redis.call('zadd', KEYS[1], ARGV[1], ARGV[2]);return redis.call('zrevrank', KEYS[1], ARGV[2]); ", (List<Object>)Collections.singletonList(name), new BigDecimal(score).toPlainString(), this.encode(object));
    }
    
    @Override
    public RFuture<List<Integer>> addAndGetRevRankAsync(final Map<? extends V, Double> map) {
        final List<Object> params = new ArrayList<Object>(map.size() * 2);
        for (final Map.Entry<? extends V, Double> t : map.entrySet()) {
            if (t.getKey() == null) {
                throw new NullPointerException("map key can't be null");
            }
            if (t.getValue() == null) {
                throw new NullPointerException("map value can't be null");
            }
            this.encode(params, t.getKey());
            params.add(BigDecimal.valueOf(t.getValue()).toPlainString());
        }
        return this.commandExecutor.evalWriteAsync((String)null, IntegerCodec.INSTANCE, RedisCommands.EVAL_INT_LIST, "local r = {} for i, v in ipairs(ARGV) do if i % 2 == 0 then redis.call('zadd', KEYS[1], ARGV[i], ARGV[i-1]); end; end;for i, v in ipairs(ARGV) do if i % 2 == 0 then r[#r+1] = redis.call('zrevrank', KEYS[1], ARGV[i-1]); end; end;return r;", (List<Object>)Collections.singletonList(this.getRawName()), params.toArray());
    }
    
    @Override
    public boolean tryAdd(final double score, final V object) {
        return this.get(this.tryAddAsync(score, object));
    }
    
    @Override
    public boolean addIfExists(final double score, final V object) {
        return this.get(this.addIfExistsAsync(score, object));
    }
    
    @Override
    public RFuture<Boolean> addIfExistsAsync(final double score, final V object) {
        final String name = this.getRawName(object);
        return this.commandExecutor.writeAsync(name, this.codec, RedisCommands.ZADD_BOOL, name, "XX", "CH", BigDecimal.valueOf(score).toPlainString(), this.encode(object));
    }
    
    @Override
    public boolean addIfLess(final double score, final V object) {
        return this.get(this.addIfLessAsync(score, object));
    }
    
    @Override
    public boolean addIfGreater(final double score, final V object) {
        return this.get(this.addIfGreaterAsync(score, object));
    }
    
    @Override
    public RFuture<Boolean> addIfLessAsync(final double score, final V object) {
        final String name = this.getRawName(object);
        return this.commandExecutor.writeAsync(name, this.codec, RedisCommands.ZADD_BOOL, name, "LT", "CH", BigDecimal.valueOf(score).toPlainString(), this.encode(object));
    }
    
    @Override
    public RFuture<Boolean> addIfGreaterAsync(final double score, final V object) {
        final String name = this.getRawName(object);
        return this.commandExecutor.writeAsync(name, this.codec, RedisCommands.ZADD_BOOL, name, "GT", "CH", BigDecimal.valueOf(score).toPlainString(), this.encode(object));
    }
    
    @Override
    public V first() {
        return this.get(this.firstAsync());
    }
    
    @Override
    public RFuture<V> firstAsync() {
        return this.commandExecutor.readAsync(this.getRawName(), this.codec, RedisCommands.ZRANGE_SINGLE, this.getRawName(), 0, 0);
    }
    
    @Override
    public ScoredEntry<V> firstEntry() {
        return this.get(this.firstEntryAsync());
    }
    
    @Override
    public RFuture<ScoredEntry<V>> firstEntryAsync() {
        if (this.getServiceManager().isResp3()) {
            return this.commandExecutor.readAsync(this.getRawName(), this.codec, RedisCommands.ZRANGE_SINGLE_ENTRY_V2, this.getRawName(), 0, 0, "WITHSCORES");
        }
        return this.commandExecutor.readAsync(this.getRawName(), this.codec, RedisCommands.ZRANGE_SINGLE_ENTRY, this.getRawName(), 0, 0, "WITHSCORES");
    }
    
    @Override
    public V last() {
        return this.get(this.lastAsync());
    }
    
    @Override
    public RFuture<V> lastAsync() {
        return this.commandExecutor.readAsync(this.getRawName(), this.codec, RedisCommands.ZRANGE_SINGLE, this.getRawName(), -1, -1);
    }
    
    @Override
    public ScoredEntry<V> lastEntry() {
        return this.get(this.lastEntryAsync());
    }
    
    @Override
    public RFuture<ScoredEntry<V>> lastEntryAsync() {
        if (this.getServiceManager().isResp3()) {
            return this.commandExecutor.readAsync(this.getRawName(), this.codec, RedisCommands.ZRANGE_SINGLE_ENTRY_V2, this.getRawName(), -1, -1, "WITHSCORES");
        }
        return this.commandExecutor.readAsync(this.getRawName(), this.codec, RedisCommands.ZRANGE_SINGLE_ENTRY, this.getRawName(), -1, -1, "WITHSCORES");
    }
    
    @Override
    public Double firstScore() {
        return this.get(this.firstScoreAsync());
    }
    
    @Override
    public RFuture<Double> firstScoreAsync() {
        return this.commandExecutor.readAsync(this.getRawName(), this.codec, RedisCommands.ZRANGE_SINGLE_SCORE, this.getRawName(), 0, 0, "WITHSCORES");
    }
    
    @Override
    public Double lastScore() {
        return this.get(this.lastScoreAsync());
    }
    
    @Override
    public RFuture<Double> lastScoreAsync() {
        return this.commandExecutor.readAsync(this.getRawName(), this.codec, RedisCommands.ZRANGE_SINGLE_SCORE, this.getRawName(), -1, -1, "WITHSCORES");
    }
    
    @Override
    public RFuture<Boolean> addAsync(final double score, final V object) {
        final String name = this.getRawName(object);
        return this.commandExecutor.writeAsync(name, this.codec, RedisCommands.ZADD_BOOL, name, BigDecimal.valueOf(score).toPlainString(), this.encode(object));
    }
    
    @Override
    public int addAll(final Map<V, Double> objects) {
        return this.get(this.addAllAsync(objects));
    }
    
    @Override
    public RFuture<Integer> addAllAsync(final Map<V, Double> objects) {
        if (objects.isEmpty()) {
            return new CompletableFutureWrapper<Integer>(0);
        }
        final List<Object> params = new ArrayList<Object>(objects.size() * 2 + 1);
        params.add(this.getRawName());
        for (final Map.Entry<V, Double> entry : objects.entrySet()) {
            params.add(BigDecimal.valueOf(entry.getValue()).toPlainString());
            this.encode(params, entry.getKey());
        }
        return this.commandExecutor.writeAsync(this.getRawName(), this.codec, RedisCommands.ZADD_INT, params.toArray());
    }
    
    @Override
    public int addAllIfAbsent(final Map<V, Double> objects) {
        return this.get(this.addAllIfAbsentAsync(objects));
    }
    
    @Override
    public RFuture<Integer> addAllIfAbsentAsync(final Map<V, Double> objects) {
        if (objects.isEmpty()) {
            return new CompletableFutureWrapper<Integer>(0);
        }
        final List<Object> params = new ArrayList<Object>(objects.size() * 2 + 1);
        params.add(this.getRawName());
        params.add("NX");
        for (final Map.Entry<V, Double> entry : objects.entrySet()) {
            params.add(BigDecimal.valueOf(entry.getValue()).toPlainString());
            this.encode(params, entry.getKey());
        }
        return this.commandExecutor.writeAsync(this.getRawName(), this.codec, RedisCommands.ZADD_INT, params.toArray());
    }
    
    @Override
    public int addAllIfExist(final Map<V, Double> objects) {
        return this.get(this.addAllIfExistAsync(objects));
    }
    
    @Override
    public RFuture<Integer> addAllIfExistAsync(final Map<V, Double> objects) {
        if (objects.isEmpty()) {
            return new CompletableFutureWrapper<Integer>(0);
        }
        final List<Object> params = new ArrayList<Object>(objects.size() * 2 + 3);
        params.add(this.getRawName());
        params.add("XX");
        params.add("CH");
        for (final Map.Entry<V, Double> entry : objects.entrySet()) {
            params.add(BigDecimal.valueOf(entry.getValue()).toPlainString());
            this.encode(params, entry.getKey());
        }
        return this.commandExecutor.writeAsync(this.getRawName(), this.codec, RedisCommands.ZADD_INT, params.toArray());
    }
    
    @Override
    public int addAllIfGreater(final Map<V, Double> objects) {
        return this.get(this.addAllIfGreaterAsync(objects));
    }
    
    @Override
    public RFuture<Integer> addAllIfGreaterAsync(final Map<V, Double> objects) {
        if (objects.isEmpty()) {
            return new CompletableFutureWrapper<Integer>(0);
        }
        final List<Object> params = new ArrayList<Object>(objects.size() * 2 + 1);
        params.add(this.getRawName());
        params.add("GT");
        params.add("CH");
        for (final Map.Entry<V, Double> entry : objects.entrySet()) {
            params.add(BigDecimal.valueOf(entry.getValue()).toPlainString());
            this.encode(params, entry.getKey());
        }
        return this.commandExecutor.writeAsync(this.getRawName(), this.codec, RedisCommands.ZADD_INT, params.toArray());
    }
    
    @Override
    public int addAllIfLess(final Map<V, Double> objects) {
        return this.get(this.addAllIfLessAsync(objects));
    }
    
    @Override
    public RFuture<Integer> addAllIfLessAsync(final Map<V, Double> objects) {
        if (objects.isEmpty()) {
            return new CompletableFutureWrapper<Integer>(0);
        }
        final List<Object> params = new ArrayList<Object>(objects.size() * 2 + 1);
        params.add(this.getRawName());
        params.add("LT");
        params.add("CH");
        for (final Map.Entry<V, Double> entry : objects.entrySet()) {
            params.add(BigDecimal.valueOf(entry.getValue()).toPlainString());
            this.encode(params, entry.getKey());
        }
        return this.commandExecutor.writeAsync(this.getRawName(), this.codec, RedisCommands.ZADD_INT, params.toArray());
    }
    
    @Override
    public RFuture<Boolean> tryAddAsync(final double score, final V object) {
        final String name = this.getRawName(object);
        return this.commandExecutor.writeAsync(name, this.codec, RedisCommands.ZADD_BOOL, name, "NX", BigDecimal.valueOf(score).toPlainString(), this.encode(object));
    }
    
    @Override
    public boolean addIfAbsent(final double score, final V object) {
        return this.get(this.addIfAbsentAsync(score, object));
    }
    
    @Override
    public RFuture<Boolean> addIfAbsentAsync(final double score, final V object) {
        final String name = this.getRawName(object);
        return this.commandExecutor.writeAsync(name, this.codec, RedisCommands.ZADD_BOOL, name, "NX", BigDecimal.valueOf(score).toPlainString(), this.encode(object));
    }
    
    @Override
    public boolean remove(final Object object) {
        return this.get(this.removeAsync(object));
    }
    
    @Override
    public int removeRangeByRank(final int startIndex, final int endIndex) {
        return this.get(this.removeRangeByRankAsync(startIndex, endIndex));
    }
    
    @Override
    public RFuture<Integer> removeRangeByRankAsync(final int startIndex, final int endIndex) {
        return this.commandExecutor.writeAsync(this.getRawName(), this.codec, RedisCommands.ZREMRANGEBYRANK, this.getRawName(), startIndex, endIndex);
    }
    
    @Override
    public int removeRangeByScore(final double startScore, final boolean startScoreInclusive, final double endScore, final boolean endScoreInclusive) {
        return this.get(this.removeRangeByScoreAsync(startScore, startScoreInclusive, endScore, endScoreInclusive));
    }
    
    @Override
    public RFuture<Integer> removeRangeByScoreAsync(final double startScore, final boolean startScoreInclusive, final double endScore, final boolean endScoreInclusive) {
        final String startValue = this.value(startScore, startScoreInclusive);
        final String endValue = this.value(endScore, endScoreInclusive);
        return this.commandExecutor.writeAsync(this.getRawName(), this.codec, RedisCommands.ZREMRANGEBYSCORE, this.getRawName(), startValue, endValue);
    }
    
    protected final String value(final double score, final boolean inclusive) {
        final StringBuilder element = new StringBuilder();
        if (!inclusive) {
            element.append("(");
        }
        if (Double.isInfinite(score)) {
            if (score > 0.0) {
                element.append("+inf");
            }
            else {
                element.append("-inf");
            }
        }
        else {
            element.append(BigDecimal.valueOf(score).toPlainString());
        }
        return element.toString();
    }
    
    @Override
    public void clear() {
        this.delete();
    }
    
    @Override
    public RFuture<Boolean> removeAsync(final Object object) {
        final String name = this.getRawName(object);
        return this.commandExecutor.writeAsync(name, this.codec, RedisCommands.ZREM, name, this.encode(object));
    }
    
    @Override
    public boolean replace(final V oldValue, final V newValue) {
        return this.get(this.replaceAsync(oldValue, newValue));
    }
    
    @Override
    public RFuture<Boolean> replaceAsync(final V oldObject, final V newObject) {
        return this.commandExecutor.evalWriteAsync(this.getRawName(), LongCodec.INSTANCE, RedisCommands.EVAL_BOOLEAN, "local score = redis.call('zscore', KEYS[1], ARGV[1]);if score ~= false then redis.call('zrem', KEYS[1], ARGV[1]);redis.call('zadd', KEYS[1], score, ARGV[2]);return 1;end;return 0;", (List<Object>)Collections.singletonList(this.getRawName()), this.encode(oldObject), this.encode(newObject));
    }
    
    @Override
    public boolean isEmpty() {
        return this.size() == 0;
    }
    
    @Override
    public int size() {
        return this.get(this.sizeAsync());
    }
    
    @Override
    public RFuture<Integer> sizeAsync() {
        return this.commandExecutor.readAsync(this.getRawName(), this.codec, RedisCommands.ZCARD_INT, this.getRawName());
    }
    
    @Override
    public boolean contains(final Object object) {
        return this.get(this.containsAsync(object));
    }
    
    @Override
    public RFuture<Boolean> containsAsync(final Object o) {
        final String name = this.getRawName(o);
        return this.commandExecutor.readAsync(name, StringCodec.INSTANCE, RedisCommands.ZSCORE_CONTAINS, name, this.encode(o));
    }
    
    @Override
    public Double getScore(final V o) {
        return this.get(this.getScoreAsync(o));
    }
    
    @Override
    public List<Double> getScore(final List<V> keys) {
        return this.get(this.getScoreAsync(keys));
    }
    
    @Override
    public RFuture<Double> getScoreAsync(final V o) {
        final String name = this.getRawName(o);
        return this.commandExecutor.readAsync(name, StringCodec.INSTANCE, RedisCommands.ZSCORE, name, this.encode(o));
    }
    
    @Override
    public RFuture<List<Double>> getScoreAsync(final Collection<V> elements) {
        return this.commandExecutor.evalReadAsync((String)null, DoubleCodec.INSTANCE, RedisCommands.EVAL_LIST, "local r = {} for i, v in ipairs(ARGV) do r[#r+1] = redis.call('ZSCORE', KEYS[1], ARGV[i]); end;return r;", (List<Object>)Collections.singletonList(this.getRawName()), this.encode(elements).toArray());
    }
    
    @Override
    public Integer rank(final V o) {
        return this.get(this.rankAsync(o));
    }
    
    @Override
    public RFuture<Integer> rankAsync(final V o) {
        final String name = this.getRawName(o);
        return this.commandExecutor.readAsync(name, this.codec, RedisCommands.ZRANK_INT, name, this.encode(o));
    }
    
    @Override
    public RankedEntry<V> rankEntry(final V o) {
        return this.get(this.rankEntryAsync(o));
    }
    
    @Override
    public RFuture<RankedEntry<V>> rankEntryAsync(final V o) {
        final String name = this.getRawName(o);
        return this.commandExecutor.readAsync(name, this.codec, RedisCommands.ZRANK_ENTRY, name, this.encode(o), "WITHSCORE");
    }
    
    private ScanResult<Object> scanIterator(final RedisClient client, final String startPos, final String pattern, final int count) {
        final RFuture<ScanResult<Object>> f = this.scanIteratorAsync(client, startPos, pattern, count);
        return this.get(f);
    }
    
    public RFuture<ScanResult<Object>> scanIteratorAsync(final RedisClient client, final String startPos, final String pattern, final int count) {
        if (pattern == null) {
            final RFuture<ScanResult<Object>> f = this.commandExecutor.readAsync(client, this.getRawName(), this.codec, RedisCommands.ZSCAN, this.getRawName(), startPos, "COUNT", count);
            return f;
        }
        final RFuture<ScanResult<Object>> f = this.commandExecutor.readAsync(client, this.getRawName(), this.codec, RedisCommands.ZSCAN, this.getRawName(), startPos, "MATCH", pattern, "COUNT", count);
        return f;
    }
    
    @Override
    public Iterator<V> iterator() {
        return this.iterator(null, 10);
    }
    
    @Override
    public Iterator<V> iterator(final String pattern) {
        return this.iterator(pattern, 10);
    }
    
    @Override
    public Iterator<V> iterator(final int count) {
        return this.iterator(null, count);
    }
    
    @Override
    public Iterator<V> iterator(final String pattern, final int count) {
        return (Iterator<V>)new RedissonBaseIterator<V>() {
            @Override
            protected ScanResult<Object> iterator(final RedisClient client, final String nextIterPos) {
                return RedissonScoredSortedSet.this.scanIterator(client, nextIterPos, pattern, count);
            }
            
            @Override
            protected void remove(final Object value) {
                RedissonScoredSortedSet.this.remove(value);
            }
        };
    }
    
    @Override
    public Iterator<ScoredEntry<V>> entryIterator() {
        return this.entryIterator(null, 10);
    }
    
    @Override
    public Iterator<ScoredEntry<V>> entryIterator(final String pattern) {
        return this.entryIterator(pattern, 10);
    }
    
    @Override
    public Iterator<ScoredEntry<V>> entryIterator(final int count) {
        return this.entryIterator(null, count);
    }
    
    @Override
    public Iterator<ScoredEntry<V>> entryIterator(final String pattern, final int count) {
        return (Iterator<ScoredEntry<V>>)new RedissonBaseIterator<ScoredEntry<V>>() {
            @Override
            protected ScanResult<Object> iterator(final RedisClient client, final String nextIterPos) {
                return RedissonScoredSortedSet.this.entryScanIterator(client, nextIterPos, pattern, count);
            }
            
            @Override
            protected void remove(final Object value) {
                RedissonScoredSortedSet.this.remove(value);
            }
        };
    }
    
    private ScanResult<Object> entryScanIterator(final RedisClient client, final String startPos, final String pattern, final int count) {
        final RFuture<ScanResult<Object>> f = this.entryScanIteratorAsync(client, startPos, pattern, count);
        return this.get(f);
    }
    
    public RFuture<ScanResult<Object>> entryScanIteratorAsync(final RedisClient client, final String startPos, final String pattern, final int count) {
        if (pattern == null) {
            final RFuture<ScanResult<Object>> f = this.commandExecutor.readAsync(client, this.getRawName(), this.codec, RedisCommands.ZSCAN_ENTRY, this.getRawName(), startPos, "COUNT", count);
            return f;
        }
        final RFuture<ScanResult<Object>> f = this.commandExecutor.readAsync(client, this.getRawName(), this.codec, RedisCommands.ZSCAN_ENTRY, this.getRawName(), startPos, "MATCH", pattern, "COUNT", count);
        return f;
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
                return RedissonScoredSortedSet.this.distributedScanIterator(iteratorName, pattern, count);
            }
            
            @Override
            protected void remove(final Object value) {
                RedissonScoredSortedSet.this.remove(value);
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
        return this.commandExecutor.evalWriteAsync(this.getRawName(), this.codec, RedisCommands.EVAL_SCAN, "local cursor = redis.call('get', KEYS[2]); if cursor ~= false then cursor = tonumber(cursor); else cursor = 0;end;if cursor == -1 then return {'0', {}}; end;local result; if (#ARGV == 2) then result = redis.call('zscan', KEYS[1], cursor, 'match', ARGV[1], 'count', ARGV[2]); else result = redis.call('zscan', KEYS[1], cursor, 'count', ARGV[1]); end;local next_cursor = result[1]if next_cursor ~= \"0\" then redis.call('setex', KEYS[2], 3600, next_cursor);else redis.call('setex', KEYS[2], 3600, -1);end; local res = {};for i, value in ipairs(result[2]) do if i % 2 == 0 then table.insert(res, result[2][i-1]); end; end;return {tostring(result[1]), res};", Arrays.asList(this.getRawName(), iteratorName), args.toArray());
    }
    
    @Override
    public Object[] toArray() {
        final List<Object> res = this.get((RFuture<List<Object>>)this.valueRangeAsync(0, -1));
        return res.toArray();
    }
    
    @Override
    public <T> T[] toArray(final T[] a) {
        final List<Object> res = this.get((RFuture<List<Object>>)this.valueRangeAsync(0, -1));
        return res.toArray(a);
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
        return this.commandExecutor.evalReadAsync(this.getRawName(), this.codec, RedisCommands.EVAL_BOOLEAN, "for j = 1, #ARGV, 1 do local expireDateScore = redis.call('zscore', KEYS[1], ARGV[j]) if expireDateScore == false then return 0;end; end; return 1; ", (List<Object>)Collections.singletonList(this.getRawName()), this.encode(c).toArray());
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
    public boolean retainAll(final Collection<?> c) {
        return this.get(this.retainAllAsync(c));
    }
    
    @Override
    public RFuture<Boolean> retainAllAsync(final Collection<?> c) {
        if (c.isEmpty()) {
            return this.deleteAsync();
        }
        final List<Object> params = new ArrayList<Object>(c.size() * 2);
        for (final Object object : c) {
            params.add(0);
            this.encode(params, object);
        }
        return this.commandExecutor.evalWriteAsync(this.getRawName(), this.codec, RedisCommands.EVAL_BOOLEAN, "redis.call('zadd', KEYS[2], unpack(ARGV)); local prevSize = redis.call('zcard', KEYS[1]); local size = redis.call('zinterstore', KEYS[1], 2, KEYS[1], KEYS[2], 'aggregate', 'sum');redis.call('del', KEYS[2]); return size ~= prevSize and 1 or 0; ", Arrays.asList(this.getRawName(), "redisson_temp__{" + this.getRawName() + "}"), params.toArray());
    }
    
    @Override
    public Double addScore(final V object, final Number value) {
        return this.get(this.addScoreAsync(object, value));
    }
    
    @Override
    public RFuture<Double> addScoreAsync(final V object, final Number value) {
        final String name = this.getRawName(object);
        return this.commandExecutor.writeAsync(name, DoubleCodec.INSTANCE, RedisCommands.ZINCRBY, name, new BigDecimal(value.toString()).toPlainString(), this.encode(object));
    }
    
    @Override
    public Integer addScoreAndGetRank(final V object, final Number value) {
        return this.get(this.addScoreAndGetRankAsync(object, value));
    }
    
    @Override
    public RFuture<Integer> addScoreAndGetRankAsync(final V object, final Number value) {
        final String name = this.getRawName(object);
        return this.commandExecutor.evalWriteAsync(name, LongCodec.INSTANCE, RedisCommands.EVAL_INTEGER, "redis.call('zincrby', KEYS[1], ARGV[1], ARGV[2]); return redis.call('zrank', KEYS[1], ARGV[2]); ", (List<Object>)Collections.singletonList(name), new BigDecimal(value.toString()).toPlainString(), this.encode(object));
    }
    
    @Override
    public Integer addScoreAndGetRevRank(final V object, final Number value) {
        return this.get(this.addScoreAndGetRevRankAsync(object, value));
    }
    
    @Override
    public RFuture<Integer> addScoreAndGetRevRankAsync(final V object, final Number value) {
        final String name = this.getRawName(object);
        return this.commandExecutor.evalWriteAsync(name, LongCodec.INSTANCE, RedisCommands.EVAL_INTEGER, "redis.call('zincrby', KEYS[1], ARGV[1], ARGV[2]); return redis.call('zrevrank', KEYS[1], ARGV[2]); ", (List<Object>)Collections.singletonList(name), new BigDecimal(value.toString()).toPlainString(), this.encode(object));
    }
    
    @Override
    public Collection<V> valueRange(final int startIndex, final int endIndex) {
        return this.get(this.valueRangeAsync(startIndex, endIndex));
    }
    
    @Override
    public RFuture<Collection<V>> valueRangeAsync(final int startIndex, final int endIndex) {
        return this.commandExecutor.readAsync(this.getRawName(), this.codec, RedisCommands.ZRANGE, this.getRawName(), startIndex, endIndex);
    }
    
    @Override
    public Collection<V> valueRangeReversed(final int startIndex, final int endIndex) {
        return this.get(this.valueRangeReversedAsync(startIndex, endIndex));
    }
    
    @Override
    public RFuture<Collection<V>> valueRangeReversedAsync(final int startIndex, final int endIndex) {
        return this.commandExecutor.readAsync(this.getRawName(), this.codec, RedisCommands.ZREVRANGE, this.getRawName(), startIndex, endIndex);
    }
    
    @Override
    public Collection<ScoredEntry<V>> entryRange(final int startIndex, final int endIndex) {
        return this.get(this.entryRangeAsync(startIndex, endIndex));
    }
    
    @Override
    public RFuture<Collection<ScoredEntry<V>>> entryRangeAsync(final int startIndex, final int endIndex) {
        if (this.getServiceManager().isResp3()) {
            return this.commandExecutor.readAsync(this.getRawName(), this.codec, RedisCommands.ZRANGE_ENTRY_V2, this.getRawName(), startIndex, endIndex, "WITHSCORES");
        }
        return this.commandExecutor.readAsync(this.getRawName(), this.codec, RedisCommands.ZRANGE_ENTRY, this.getRawName(), startIndex, endIndex, "WITHSCORES");
    }
    
    @Override
    public Collection<ScoredEntry<V>> entryRangeReversed(final int startIndex, final int endIndex) {
        return this.get(this.entryRangeReversedAsync(startIndex, endIndex));
    }
    
    @Override
    public RFuture<Collection<ScoredEntry<V>>> entryRangeReversedAsync(final int startIndex, final int endIndex) {
        if (this.getServiceManager().isResp3()) {
            return this.commandExecutor.readAsync(this.getRawName(), this.codec, RedisCommands.ZREVRANGE_ENTRY_V2, this.getRawName(), startIndex, endIndex, "WITHSCORES");
        }
        return this.commandExecutor.readAsync(this.getRawName(), this.codec, RedisCommands.ZREVRANGE_ENTRY, this.getRawName(), startIndex, endIndex, "WITHSCORES");
    }
    
    @Override
    public Collection<V> valueRange(final double startScore, final boolean startScoreInclusive, final double endScore, final boolean endScoreInclusive) {
        return this.get(this.valueRangeAsync(startScore, startScoreInclusive, endScore, endScoreInclusive));
    }
    
    @Override
    public RFuture<Collection<V>> valueRangeAsync(final double startScore, final boolean startScoreInclusive, final double endScore, final boolean endScoreInclusive) {
        final String startValue = this.value(startScore, startScoreInclusive);
        final String endValue = this.value(endScore, endScoreInclusive);
        return this.commandExecutor.readAsync(this.getRawName(), this.codec, RedisCommands.ZRANGEBYSCORE_LIST, this.getRawName(), startValue, endValue);
    }
    
    @Override
    public Collection<V> valueRangeReversed(final double startScore, final boolean startScoreInclusive, final double endScore, final boolean endScoreInclusive) {
        return this.get(this.valueRangeReversedAsync(startScore, startScoreInclusive, endScore, endScoreInclusive));
    }
    
    @Override
    public RFuture<Collection<V>> valueRangeReversedAsync(final double startScore, final boolean startScoreInclusive, final double endScore, final boolean endScoreInclusive) {
        final String startValue = this.value(startScore, startScoreInclusive);
        final String endValue = this.value(endScore, endScoreInclusive);
        return this.commandExecutor.readAsync(this.getRawName(), this.codec, RedisCommands.ZREVRANGEBYSCORE, this.getRawName(), endValue, startValue);
    }
    
    @Override
    public Collection<ScoredEntry<V>> entryRange(final double startScore, final boolean startScoreInclusive, final double endScore, final boolean endScoreInclusive) {
        return this.get(this.entryRangeAsync(startScore, startScoreInclusive, endScore, endScoreInclusive));
    }
    
    @Override
    public RFuture<Collection<ScoredEntry<V>>> entryRangeAsync(final double startScore, final boolean startScoreInclusive, final double endScore, final boolean endScoreInclusive) {
        final String startValue = this.value(startScore, startScoreInclusive);
        final String endValue = this.value(endScore, endScoreInclusive);
        return this.commandExecutor.readAsync(this.getRawName(), this.codec, RedisCommands.ZRANGEBYSCORE_ENTRY, this.getRawName(), startValue, endValue, "WITHSCORES");
    }
    
    @Override
    public Collection<V> valueRange(final double startScore, final boolean startScoreInclusive, final double endScore, final boolean endScoreInclusive, final int offset, final int count) {
        return this.get(this.valueRangeAsync(startScore, startScoreInclusive, endScore, endScoreInclusive, offset, count));
    }
    
    @Override
    public RFuture<Collection<V>> valueRangeAsync(final double startScore, final boolean startScoreInclusive, final double endScore, final boolean endScoreInclusive, final int offset, final int count) {
        final String startValue = this.value(startScore, startScoreInclusive);
        final String endValue = this.value(endScore, endScoreInclusive);
        return this.commandExecutor.readAsync(this.getRawName(), this.codec, RedisCommands.ZRANGEBYSCORE_LIST, this.getRawName(), startValue, endValue, "LIMIT", offset, count);
    }
    
    @Override
    public Collection<V> valueRangeReversed(final double startScore, final boolean startScoreInclusive, final double endScore, final boolean endScoreInclusive, final int offset, final int count) {
        return this.get(this.valueRangeReversedAsync(startScore, startScoreInclusive, endScore, endScoreInclusive, offset, count));
    }
    
    @Override
    public RFuture<Collection<V>> valueRangeReversedAsync(final double startScore, final boolean startScoreInclusive, final double endScore, final boolean endScoreInclusive, final int offset, final int count) {
        final String startValue = this.value(startScore, startScoreInclusive);
        final String endValue = this.value(endScore, endScoreInclusive);
        return this.commandExecutor.readAsync(this.getRawName(), this.codec, RedisCommands.ZREVRANGEBYSCORE, this.getRawName(), endValue, startValue, "LIMIT", offset, count);
    }
    
    @Override
    public Collection<ScoredEntry<V>> entryRange(final double startScore, final boolean startScoreInclusive, final double endScore, final boolean endScoreInclusive, final int offset, final int count) {
        return this.get(this.entryRangeAsync(startScore, startScoreInclusive, endScore, endScoreInclusive, offset, count));
    }
    
    @Override
    public Collection<ScoredEntry<V>> entryRangeReversed(final double startScore, final boolean startScoreInclusive, final double endScore, final boolean endScoreInclusive, final int offset, final int count) {
        return this.get(this.entryRangeReversedAsync(startScore, startScoreInclusive, endScore, endScoreInclusive, offset, count));
    }
    
    @Override
    public RFuture<Collection<ScoredEntry<V>>> entryRangeAsync(final double startScore, final boolean startScoreInclusive, final double endScore, final boolean endScoreInclusive, final int offset, final int count) {
        final String startValue = this.value(startScore, startScoreInclusive);
        final String endValue = this.value(endScore, endScoreInclusive);
        if (this.getServiceManager().isResp3()) {
            return this.commandExecutor.readAsync(this.getRawName(), this.codec, RedisCommands.ZRANGEBYSCORE_ENTRY_V2, this.getRawName(), startValue, endValue, "WITHSCORES", "LIMIT", offset, count);
        }
        return this.commandExecutor.readAsync(this.getRawName(), this.codec, RedisCommands.ZRANGEBYSCORE_ENTRY, this.getRawName(), startValue, endValue, "WITHSCORES", "LIMIT", offset, count);
    }
    
    @Override
    public Collection<ScoredEntry<V>> entryRangeReversed(final double startScore, final boolean startScoreInclusive, final double endScore, final boolean endScoreInclusive) {
        return this.get(this.entryRangeReversedAsync(startScore, startScoreInclusive, endScore, endScoreInclusive));
    }
    
    @Override
    public RFuture<Collection<ScoredEntry<V>>> entryRangeReversedAsync(final double startScore, final boolean startScoreInclusive, final double endScore, final boolean endScoreInclusive) {
        final String startValue = this.value(startScore, startScoreInclusive);
        final String endValue = this.value(endScore, endScoreInclusive);
        if (this.getServiceManager().isResp3()) {
            return this.commandExecutor.readAsync(this.getRawName(), this.codec, RedisCommands.ZREVRANGEBYSCORE_ENTRY_V2, this.getRawName(), endValue, startValue, "WITHSCORES");
        }
        return this.commandExecutor.readAsync(this.getRawName(), this.codec, RedisCommands.ZREVRANGEBYSCORE_ENTRY, this.getRawName(), endValue, startValue, "WITHSCORES");
    }
    
    @Override
    public RFuture<Collection<ScoredEntry<V>>> entryRangeReversedAsync(final double startScore, final boolean startScoreInclusive, final double endScore, final boolean endScoreInclusive, final int offset, final int count) {
        final String startValue = this.value(startScore, startScoreInclusive);
        final String endValue = this.value(endScore, endScoreInclusive);
        if (this.getServiceManager().isResp3()) {
            return this.commandExecutor.readAsync(this.getRawName(), this.codec, RedisCommands.ZREVRANGEBYSCORE_ENTRY_V2, this.getRawName(), endValue, startValue, "WITHSCORES", "LIMIT", offset, count);
        }
        return this.commandExecutor.readAsync(this.getRawName(), this.codec, RedisCommands.ZREVRANGEBYSCORE_ENTRY, this.getRawName(), endValue, startValue, "WITHSCORES", "LIMIT", offset, count);
    }
    
    @Override
    public RFuture<Integer> revRankAsync(final V o) {
        final String name = this.getRawName(o);
        return this.commandExecutor.readAsync(name, this.codec, RedisCommands.ZREVRANK_INT, name, this.encode(o));
    }
    
    @Override
    public RankedEntry<V> revRankEntry(final V o) {
        return this.get(this.revRankEntryAsync(o));
    }
    
    @Override
    public RFuture<RankedEntry<V>> revRankEntryAsync(final V o) {
        final String name = this.getRawName(o);
        return this.commandExecutor.readAsync(name, this.codec, RedisCommands.ZREVRANK_ENTRY, name, this.encode(o), "WITHSCORE");
    }
    
    @Override
    public Integer revRank(final V o) {
        return this.get(this.revRankAsync(o));
    }
    
    @Override
    public RFuture<List<Integer>> revRankAsync(final Collection<V> elements) {
        return this.commandExecutor.evalReadAsync((String)null, IntegerCodec.INSTANCE, RedisCommands.EVAL_INT_LIST, "local r = {} for i, v in ipairs(ARGV) do r[#r+1] = redis.call('zrevrank', KEYS[1], ARGV[i]); end;return r;", (List<Object>)Collections.singletonList(this.getRawName()), this.encode(elements).toArray());
    }
    
    @Override
    public List<Integer> revRank(final Collection<V> elements) {
        return this.get(this.revRankAsync(elements));
    }
    
    @Override
    public int count(final double startScore, final boolean startScoreInclusive, final double endScore, final boolean endScoreInclusive) {
        return this.get(this.countAsync(startScore, startScoreInclusive, endScore, endScoreInclusive));
    }
    
    @Override
    public RFuture<Integer> countAsync(final double startScore, final boolean startScoreInclusive, final double endScore, final boolean endScoreInclusive) {
        final String startValue = this.value(startScore, startScoreInclusive);
        final String endValue = this.value(endScore, endScoreInclusive);
        return this.commandExecutor.readAsync(this.getRawName(), this.codec, RedisCommands.ZCOUNT, this.getRawName(), startValue, endValue);
    }
    
    @Override
    public int intersection(final String... names) {
        return this.get(this.intersectionAsync(names));
    }
    
    @Override
    public RFuture<Integer> intersectionAsync(final String... names) {
        return this.intersectionAsync(Aggregate.SUM, names);
    }
    
    @Override
    public int intersection(final Aggregate aggregate, final String... names) {
        return this.get(this.intersectionAsync(aggregate, names));
    }
    
    @Override
    public RFuture<Integer> intersectionAsync(final Aggregate aggregate, final String... names) {
        final List<Object> args = new ArrayList<Object>(names.length + 4);
        args.add(this.getRawName());
        args.add(names.length);
        args.addAll(this.map(names));
        args.add("AGGREGATE");
        args.add(aggregate.name());
        return this.commandExecutor.writeAsync(this.getRawName(), LongCodec.INSTANCE, RedisCommands.ZINTERSTORE_INT, args.toArray());
    }
    
    @Override
    public int intersection(final Map<String, Double> nameWithWeight) {
        return this.get(this.intersectionAsync(nameWithWeight));
    }
    
    @Override
    public RFuture<Integer> intersectionAsync(final Map<String, Double> nameWithWeight) {
        return this.intersectionAsync(Aggregate.SUM, nameWithWeight);
    }
    
    @Override
    public int intersection(final Aggregate aggregate, final Map<String, Double> nameWithWeight) {
        return this.get(this.intersectionAsync(aggregate, nameWithWeight));
    }
    
    @Override
    public RFuture<Integer> intersectionAsync(final Aggregate aggregate, final Map<String, Double> nameWithWeight) {
        final List<Object> args = new ArrayList<Object>(nameWithWeight.size() * 2 + 5);
        args.add(this.getRawName());
        args.add(nameWithWeight.size());
        args.addAll(nameWithWeight.keySet());
        args.add("WEIGHTS");
        final List<String> weights = new ArrayList<String>();
        for (final Double weight : nameWithWeight.values()) {
            weights.add(BigDecimal.valueOf(weight).toPlainString());
        }
        args.addAll(weights);
        args.add("AGGREGATE");
        args.add(aggregate.name());
        return this.commandExecutor.writeAsync(this.getRawName(), LongCodec.INSTANCE, RedisCommands.ZINTERSTORE_INT, args.toArray());
    }
    
    @Override
    public Collection<V> readIntersection(final String... names) {
        return this.get(this.readIntersectionAsync(names));
    }
    
    @Override
    public RFuture<Collection<V>> readIntersectionAsync(final String... names) {
        return this.readIntersectionAsync(Aggregate.SUM, names);
    }
    
    @Override
    public Collection<V> readIntersection(final Aggregate aggregate, final String... names) {
        return this.get(this.readIntersectionAsync(aggregate, names));
    }
    
    @Override
    public RFuture<Collection<V>> readIntersectionAsync(final Aggregate aggregate, final String... names) {
        final List<Object> args = new ArrayList<Object>(names.length + 4);
        args.add(names.length + 1);
        args.add(this.getRawName());
        args.addAll(this.map(names));
        args.add("AGGREGATE");
        args.add(aggregate.name());
        return this.commandExecutor.writeAsync(this.getRawName(), this.codec, RedisCommands.ZINTER, args.toArray());
    }
    
    @Override
    public Collection<V> readIntersection(final Map<String, Double> nameWithWeight) {
        return this.get(this.readIntersectionAsync(nameWithWeight));
    }
    
    @Override
    public RFuture<Collection<V>> readIntersectionAsync(final Map<String, Double> nameWithWeight) {
        return this.readIntersectionAsync(Aggregate.SUM, nameWithWeight);
    }
    
    @Override
    public Collection<V> readIntersection(final Aggregate aggregate, final Map<String, Double> nameWithWeight) {
        return this.get(this.readIntersectionAsync(aggregate, nameWithWeight));
    }
    
    @Override
    public RFuture<Collection<V>> readIntersectionAsync(final Aggregate aggregate, final Map<String, Double> nameWithWeight) {
        final List<Object> args = new ArrayList<Object>(nameWithWeight.size() * 2 + 5);
        args.add(nameWithWeight.size() + 1);
        args.add(this.getRawName());
        args.addAll(nameWithWeight.keySet());
        args.add("WEIGHTS");
        final List<String> weights = new ArrayList<String>();
        for (final Double weight : nameWithWeight.values()) {
            weights.add(BigDecimal.valueOf(weight).toPlainString());
        }
        args.addAll(weights);
        args.add("AGGREGATE");
        args.add(aggregate.name());
        return this.commandExecutor.writeAsync(this.getRawName(), this.codec, RedisCommands.ZINTER, args.toArray());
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
    public RFuture<Integer> countIntersectionAsync(final String... names) {
        return this.countIntersectionAsync(0, names);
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
        return this.commandExecutor.writeAsync(this.getRawName(), this.codec, RedisCommands.ZINTERCARD_INT, args.toArray());
    }
    
    @Override
    public int union(final String... names) {
        return this.get(this.unionAsync(names));
    }
    
    @Override
    public RFuture<Integer> unionAsync(final String... names) {
        return this.unionAsync(Aggregate.SUM, names);
    }
    
    @Override
    public int union(final Aggregate aggregate, final String... names) {
        return this.get(this.unionAsync(aggregate, names));
    }
    
    @Override
    public RFuture<Integer> unionAsync(final Aggregate aggregate, final String... names) {
        final List<Object> args = new ArrayList<Object>(names.length + 4);
        args.add(this.getRawName());
        args.add(names.length);
        args.addAll(this.map(names));
        args.add("AGGREGATE");
        args.add(aggregate.name());
        return this.commandExecutor.writeAsync(this.getRawName(), LongCodec.INSTANCE, RedisCommands.ZUNIONSTORE_INT, args.toArray());
    }
    
    @Override
    public int union(final Map<String, Double> nameWithWeight) {
        return this.get(this.unionAsync(nameWithWeight));
    }
    
    @Override
    public RFuture<Integer> unionAsync(final Map<String, Double> nameWithWeight) {
        return this.unionAsync(Aggregate.SUM, nameWithWeight);
    }
    
    @Override
    public int union(final Aggregate aggregate, final Map<String, Double> nameWithWeight) {
        return this.get(this.unionAsync(aggregate, nameWithWeight));
    }
    
    @Override
    public RFuture<Integer> unionAsync(final Aggregate aggregate, final Map<String, Double> nameWithWeight) {
        final List<Object> args = new ArrayList<Object>(nameWithWeight.size() * 2 + 5);
        args.add(this.getRawName());
        args.add(nameWithWeight.size());
        args.addAll(nameWithWeight.keySet());
        args.add("WEIGHTS");
        final List<String> weights = new ArrayList<String>();
        for (final Double weight : nameWithWeight.values()) {
            weights.add(BigDecimal.valueOf(weight).toPlainString());
        }
        args.addAll(weights);
        args.add("AGGREGATE");
        args.add(aggregate.name());
        return this.commandExecutor.writeAsync(this.getRawName(), LongCodec.INSTANCE, RedisCommands.ZUNIONSTORE_INT, args.toArray());
    }
    
    @Override
    public Collection<V> readUnion(final String... names) {
        return this.get(this.readUnionAsync(names));
    }
    
    @Override
    public RFuture<Collection<V>> readUnionAsync(final String... names) {
        return this.readUnionAsync(Aggregate.SUM, names);
    }
    
    @Override
    public Collection<V> readUnion(final Aggregate aggregate, final String... names) {
        return this.get(this.readUnionAsync(aggregate, names));
    }
    
    @Override
    public RFuture<Collection<V>> readUnionAsync(final Aggregate aggregate, final String... names) {
        final List<Object> args = new ArrayList<Object>(names.length + 4);
        args.add(names.length + 1);
        args.add(this.getRawName());
        args.addAll(this.map(names));
        args.add("AGGREGATE");
        args.add(aggregate.name());
        return this.commandExecutor.writeAsync(this.getRawName(), this.codec, RedisCommands.ZUNION, args.toArray());
    }
    
    @Override
    public Collection<V> readUnion(final Map<String, Double> nameWithWeight) {
        return this.get(this.readUnionAsync(nameWithWeight));
    }
    
    @Override
    public RFuture<Collection<V>> readUnionAsync(final Map<String, Double> nameWithWeight) {
        return this.readUnionAsync(Aggregate.SUM, nameWithWeight);
    }
    
    @Override
    public Collection<V> readUnion(final Aggregate aggregate, final Map<String, Double> nameWithWeight) {
        return this.get(this.readUnionAsync(aggregate, nameWithWeight));
    }
    
    @Override
    public RFuture<Collection<V>> readUnionAsync(final Aggregate aggregate, final Map<String, Double> nameWithWeight) {
        final List<Object> args = new ArrayList<Object>(nameWithWeight.size() * 2 + 5);
        args.add(nameWithWeight.size() + 1);
        args.add(this.getRawName());
        args.addAll(nameWithWeight.keySet());
        args.add("WEIGHTS");
        final List<String> weights = new ArrayList<String>();
        for (final Double weight : nameWithWeight.values()) {
            weights.add(BigDecimal.valueOf(weight).toPlainString());
        }
        args.addAll(weights);
        args.add("AGGREGATE");
        args.add(aggregate.name());
        return this.commandExecutor.writeAsync(this.getRawName(), this.codec, RedisCommands.ZUNION, args.toArray());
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
    public Collection<V> readDiff(final String... names) {
        return this.get(this.readDiffAsync(names));
    }
    
    @Override
    public RFuture<Collection<V>> readDiffAsync(final String... names) {
        final List<Object> args = new ArrayList<Object>(names.length + 2);
        args.add(names.length + 1);
        args.add(this.getRawName());
        args.addAll(this.map(names));
        return this.commandExecutor.readAsync(this.getRawName(), this.codec, RedisCommands.ZDIFF, args.toArray());
    }
    
    @Override
    public int diff(final String... names) {
        return this.get(this.diffAsync(names));
    }
    
    @Override
    public RFuture<Integer> diffAsync(final String... names) {
        final List<Object> args = new ArrayList<Object>(names.length + 2);
        args.add(this.getRawName());
        args.add(names.length);
        args.addAll(this.map(names));
        return this.commandExecutor.writeAsync(this.getRawName(), this.codec, RedisCommands.ZDIFFSTORE_INT, args.toArray());
    }
    
    @Override
    public int rangeTo(final String destName, final int startIndex, final int endIndex) {
        return this.get(this.rangeToAsync(destName, startIndex, endIndex));
    }
    
    @Override
    public int rangeTo(final String destName, final double startScore, final boolean startScoreInclusive, final double endScore, final boolean endScoreInclusive) {
        return this.get(this.rangeToAsync(destName, startScore, startScoreInclusive, endScore, endScoreInclusive));
    }
    
    @Override
    public int rangeTo(final String destName, final double startScore, final boolean startScoreInclusive, final double endScore, final boolean endScoreInclusive, final int offset, final int count) {
        return this.get(this.rangeToAsync(destName, startScore, startScoreInclusive, endScore, endScoreInclusive, offset, count));
    }
    
    @Override
    public int revRangeTo(final String destName, final int startIndex, final int endIndex) {
        return this.get(this.revRangeToAsync(destName, startIndex, endIndex));
    }
    
    @Override
    public int revRangeTo(final String destName, final double startScore, final boolean startScoreInclusive, final double endScore, final boolean endScoreInclusive) {
        return this.get(this.revRangeToAsync(destName, startScore, startScoreInclusive, endScore, endScoreInclusive));
    }
    
    @Override
    public int revRangeTo(final String destName, final double startScore, final boolean startScoreInclusive, final double endScore, final boolean endScoreInclusive, final int offset, final int count) {
        return this.get(this.revRangeToAsync(destName, startScore, startScoreInclusive, endScore, endScoreInclusive, offset, count));
    }
    
    @Override
    public RFuture<Integer> revRangeToAsync(final String destName, final int startIndex, final int endIndex) {
        return this.commandExecutor.writeAsync(this.getRawName(), this.codec, RedisCommands.ZRANGESTORE, destName, this.getRawName(), startIndex, endIndex, "REV");
    }
    
    @Override
    public RFuture<Integer> revRangeToAsync(final String destName, final double startScore, final boolean startScoreInclusive, final double endScore, final boolean endScoreInclusive) {
        final String startValue = this.value(startScore, startScoreInclusive);
        final String endValue = this.value(endScore, endScoreInclusive);
        return this.commandExecutor.writeAsync(this.getRawName(), this.codec, RedisCommands.ZRANGESTORE, destName, this.getRawName(), startValue, endValue, "BYSCORE", "REV");
    }
    
    @Override
    public RFuture<Integer> revRangeToAsync(final String destName, final double startScore, final boolean startScoreInclusive, final double endScore, final boolean endScoreInclusive, final int offset, final int count) {
        final String startValue = this.value(startScore, startScoreInclusive);
        final String endValue = this.value(endScore, endScoreInclusive);
        return this.commandExecutor.writeAsync(this.getRawName(), this.codec, RedisCommands.ZRANGESTORE, destName, this.getRawName(), startValue, endValue, "BYSCORE", "REV", "LIMIT", offset, count);
    }
    
    @Override
    public RFuture<Integer> rangeToAsync(final String destName, final int startIndex, final int endIndex) {
        return this.commandExecutor.writeAsync(this.getRawName(), this.codec, RedisCommands.ZRANGESTORE, destName, this.getRawName(), startIndex, endIndex);
    }
    
    @Override
    public RFuture<Integer> rangeToAsync(final String destName, final double startScore, final boolean startScoreInclusive, final double endScore, final boolean endScoreInclusive) {
        final String startValue = this.value(startScore, startScoreInclusive);
        final String endValue = this.value(endScore, endScoreInclusive);
        return this.commandExecutor.writeAsync(this.getRawName(), this.codec, RedisCommands.ZRANGESTORE, destName, this.getRawName(), startValue, endValue, "BYSCORE");
    }
    
    @Override
    public RFuture<Integer> rangeToAsync(final String destName, final double startScore, final boolean startScoreInclusive, final double endScore, final boolean endScoreInclusive, final int offset, final int count) {
        final String startValue = this.value(startScore, startScoreInclusive);
        final String endValue = this.value(endScore, endScoreInclusive);
        return this.commandExecutor.writeAsync(this.getRawName(), this.codec, RedisCommands.ZRANGESTORE, destName, this.getRawName(), startValue, endValue, "BYSCORE", "LIMIT", offset, count);
    }
    
    @Override
    public RFuture<V> takeFirstAsync() {
        return this.pollFirstAsync(0L, TimeUnit.SECONDS);
    }
    
    @Override
    public RFuture<V> takeLastAsync() {
        return this.pollLastAsync(0L, TimeUnit.SECONDS);
    }
    
    @Override
    public V takeFirst() {
        return this.get(this.takeFirstAsync());
    }
    
    @Override
    public V takeLast() {
        return this.get(this.takeLastAsync());
    }
    
    @Override
    public int subscribeOnFirstElements(final Consumer<V> consumer) {
        return this.getServiceManager().getElementsSubscribeService().subscribeOnElements((Supplier<CompletionStage<V>>)this::takeFirstAsync, consumer);
    }
    
    @Override
    public int subscribeOnLastElements(final Consumer<V> consumer) {
        return this.getServiceManager().getElementsSubscribeService().subscribeOnElements((Supplier<CompletionStage<V>>)this::takeLastAsync, consumer);
    }
    
    @Override
    public int subscribeOnFirstElements(final Function<V, CompletionStage<Void>> consumer) {
        return this.getServiceManager().getElementsSubscribeService().subscribeOnElements((Supplier<CompletionStage<V>>)this::takeFirstAsync, consumer);
    }
    
    @Override
    public int subscribeOnLastElements(final Function<V, CompletionStage<Void>> consumer) {
        return this.getServiceManager().getElementsSubscribeService().subscribeOnElements((Supplier<CompletionStage<V>>)this::takeLastAsync, consumer);
    }
    
    @Override
    public void unsubscribe(final int listenerId) {
        this.getServiceManager().getElementsSubscribeService().unsubscribe(listenerId);
    }
    
    @Override
    public Stream<V> stream() {
        return this.toStream(this.iterator());
    }
    
    @Override
    public Stream<V> stream(final String pattern) {
        return this.toStream(this.iterator(pattern));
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
}
