// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xc_libs.redis.jedis;

import me.yic.xc_libs.redis.jedis.commands.ProtocolCommand;
import me.yic.xc_libs.redis.jedis.graph.ResultSet;
import me.yic.xc_libs.redis.jedis.bloom.TDigestMergeParams;
import me.yic.xc_libs.redis.jedis.bloom.CFInsertParams;
import me.yic.xc_libs.redis.jedis.bloom.CFReserveParams;
import me.yic.xc_libs.redis.jedis.bloom.BFInsertParams;
import me.yic.xc_libs.redis.jedis.bloom.BFReserveParams;
import me.yic.xc_libs.redis.jedis.timeseries.AggregationType;
import me.yic.xc_libs.redis.jedis.timeseries.TSKeyValue;
import me.yic.xc_libs.redis.jedis.timeseries.TSMGetParams;
import me.yic.xc_libs.redis.jedis.timeseries.TSGetParams;
import me.yic.xc_libs.redis.jedis.timeseries.TSMRangeParams;
import me.yic.xc_libs.redis.jedis.timeseries.TSKeyedElements;
import me.yic.xc_libs.redis.jedis.timeseries.TSRangeParams;
import me.yic.xc_libs.redis.jedis.timeseries.TSElement;
import me.yic.xc_libs.redis.jedis.timeseries.TSAlterParams;
import me.yic.xc_libs.redis.jedis.timeseries.TSCreateParams;
import org.json.JSONArray;
import me.yic.xc_libs.redis.jedis.json.JsonSetParams;
import me.yic.xc_libs.redis.jedis.json.Path;
import me.yic.xc_libs.redis.jedis.json.Path2;
import me.yic.xc_libs.redis.jedis.search.aggr.AggregationResult;
import me.yic.xc_libs.redis.jedis.search.aggr.AggregationBuilder;
import me.yic.xc_libs.redis.jedis.search.Query;
import me.yic.xc_libs.redis.jedis.search.FTSearchParams;
import me.yic.xc_libs.redis.jedis.search.SearchResult;
import me.yic.xc_libs.redis.jedis.search.schemafields.SchemaField;
import me.yic.xc_libs.redis.jedis.search.FTCreateParams;
import me.yic.xc_libs.redis.jedis.search.Schema;
import me.yic.xc_libs.redis.jedis.search.IndexOptions;
import me.yic.xc_libs.redis.jedis.resps.FunctionStats;
import me.yic.xc_libs.redis.jedis.args.FunctionRestorePolicy;
import me.yic.xc_libs.redis.jedis.resps.LibraryInfo;
import me.yic.xc_libs.redis.jedis.args.FlushMode;
import me.yic.xc_libs.redis.jedis.params.XReadGroupParams;
import me.yic.xc_libs.redis.jedis.params.XReadParams;
import me.yic.xc_libs.redis.jedis.resps.StreamConsumersInfo;
import me.yic.xc_libs.redis.jedis.resps.StreamGroupInfo;
import me.yic.xc_libs.redis.jedis.resps.StreamFullInfo;
import me.yic.xc_libs.redis.jedis.resps.StreamInfo;
import me.yic.xc_libs.redis.jedis.params.XAutoClaimParams;
import me.yic.xc_libs.redis.jedis.params.XClaimParams;
import me.yic.xc_libs.redis.jedis.params.XTrimParams;
import me.yic.xc_libs.redis.jedis.params.XPendingParams;
import me.yic.xc_libs.redis.jedis.resps.StreamPendingEntry;
import me.yic.xc_libs.redis.jedis.resps.StreamPendingSummary;
import me.yic.xc_libs.redis.jedis.resps.StreamEntry;
import me.yic.xc_libs.redis.jedis.params.XAddParams;
import me.yic.xc_libs.redis.jedis.params.GeoSearchParam;
import me.yic.xc_libs.redis.jedis.params.GeoRadiusStoreParam;
import me.yic.xc_libs.redis.jedis.params.GeoRadiusParam;
import me.yic.xc_libs.redis.jedis.resps.GeoRadiusResponse;
import me.yic.xc_libs.redis.jedis.args.GeoUnit;
import me.yic.xc_libs.redis.jedis.params.GeoAddParams;
import me.yic.xc_libs.redis.jedis.params.ZParams;
import me.yic.xc_libs.redis.jedis.args.SortedSetOption;
import me.yic.xc_libs.redis.jedis.resps.KeyedZSetElement;
import me.yic.xc_libs.redis.jedis.params.ZRangeParams;
import me.yic.xc_libs.redis.jedis.resps.Tuple;
import me.yic.xc_libs.redis.jedis.params.ZIncrByParams;
import me.yic.xc_libs.redis.jedis.params.ZAddParams;
import java.util.Map;
import me.yic.xc_libs.redis.jedis.util.KeyValue;
import me.yic.xc_libs.redis.jedis.args.ListDirection;
import me.yic.xc_libs.redis.jedis.resps.KeyedListElement;
import me.yic.xc_libs.redis.jedis.args.ListPosition;
import me.yic.xc_libs.redis.jedis.params.LPosParams;
import me.yic.xc_libs.redis.jedis.params.LCSParams;
import me.yic.xc_libs.redis.jedis.resps.LCSMatchResult;
import me.yic.xc_libs.redis.jedis.params.StrAlgoLCSParams;
import me.yic.xc_libs.redis.jedis.args.BitOP;
import me.yic.xc_libs.redis.jedis.params.BitPosParams;
import me.yic.xc_libs.redis.jedis.args.BitCountOption;
import me.yic.xc_libs.redis.jedis.params.GetExParams;
import me.yic.xc_libs.redis.jedis.params.SetParams;
import me.yic.xc_libs.redis.jedis.params.ScanParams;
import me.yic.xc_libs.redis.jedis.resps.ScanResult;
import java.util.Set;
import me.yic.xc_libs.redis.jedis.params.MigrateParams;
import me.yic.xc_libs.redis.jedis.params.SortingParams;
import me.yic.xc_libs.redis.jedis.args.ExpiryOption;
import me.yic.xc_libs.redis.jedis.params.RestoreParams;
import java.util.Collections;
import me.yic.xc_libs.redis.jedis.exceptions.JedisDataException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import me.yic.xc_libs.redis.jedis.graph.GraphCommandObjects;
import java.io.Closeable;
import me.yic.xc_libs.redis.jedis.commands.RedisModulePipelineCommands;
import me.yic.xc_libs.redis.jedis.commands.DatabasePipelineCommands;
import me.yic.xc_libs.redis.jedis.commands.PipelineBinaryCommands;
import me.yic.xc_libs.redis.jedis.commands.PipelineCommands;

public class Pipeline extends Queable implements PipelineCommands, PipelineBinaryCommands, DatabasePipelineCommands, RedisModulePipelineCommands, Closeable
{
    protected final Connection connection;
    private final CommandObjects commandObjects;
    private final GraphCommandObjects graphCommandObjects;
    
    public Pipeline(final Connection connection) {
        this.connection = connection;
        this.commandObjects = new CommandObjects();
        this.graphCommandObjects = new GraphCommandObjects(this.connection);
    }
    
    public Pipeline(final Jedis jedis) {
        this.connection = jedis.getConnection();
        this.commandObjects = new CommandObjects();
        this.graphCommandObjects = new GraphCommandObjects(this.connection);
    }
    
    public final <T> Response<T> appendCommand(final CommandObject<T> commandObject) {
        this.connection.sendCommand(commandObject.getArguments());
        return this.enqueResponse(commandObject.getBuilder());
    }
    
    @Override
    public void close() {
        this.sync();
    }
    
    public void sync() {
        if (!this.hasPipelinedResponse()) {
            return;
        }
        final List<Object> unformatted = this.connection.getMany(this.getPipelinedResponseLength());
        for (final Object o : unformatted) {
            this.generateResponse(o);
        }
    }
    
    public List<Object> syncAndReturnAll() {
        if (this.hasPipelinedResponse()) {
            final List<Object> unformatted = this.connection.getMany(this.getPipelinedResponseLength());
            final List<Object> formatted = new ArrayList<Object>();
            for (final Object o : unformatted) {
                try {
                    formatted.add(this.generateResponse(o).get());
                }
                catch (final JedisDataException e) {
                    formatted.add(e);
                }
            }
            return formatted;
        }
        return Collections.emptyList();
    }
    
    public final boolean hasPipelinedResponse() {
        return this.getPipelinedResponseLength() > 0;
    }
    
    @Override
    public Response<Boolean> exists(final String key) {
        return this.appendCommand(this.commandObjects.exists(key));
    }
    
    @Override
    public Response<Long> exists(final String... keys) {
        return this.appendCommand(this.commandObjects.exists(keys));
    }
    
    @Override
    public Response<Long> persist(final String key) {
        return this.appendCommand(this.commandObjects.persist(key));
    }
    
    @Override
    public Response<String> type(final String key) {
        return this.appendCommand(this.commandObjects.type(key));
    }
    
    @Override
    public Response<byte[]> dump(final String key) {
        return this.appendCommand(this.commandObjects.dump(key));
    }
    
    @Override
    public Response<String> restore(final String key, final long ttl, final byte[] serializedValue) {
        return this.appendCommand(this.commandObjects.restore(key, ttl, serializedValue));
    }
    
    @Override
    public Response<String> restore(final String key, final long ttl, final byte[] serializedValue, final RestoreParams params) {
        return this.appendCommand(this.commandObjects.restore(key, ttl, serializedValue, params));
    }
    
    @Override
    public Response<Long> expire(final String key, final long seconds) {
        return this.appendCommand(this.commandObjects.expire(key, seconds));
    }
    
    @Override
    public Response<Long> expire(final String key, final long seconds, final ExpiryOption expiryOption) {
        return this.appendCommand(this.commandObjects.expire(key, seconds, expiryOption));
    }
    
    @Override
    public Response<Long> pexpire(final String key, final long milliseconds) {
        return this.appendCommand(this.commandObjects.pexpire(key, milliseconds));
    }
    
    @Override
    public Response<Long> pexpire(final String key, final long milliseconds, final ExpiryOption expiryOption) {
        return this.appendCommand(this.commandObjects.pexpire(key, milliseconds, expiryOption));
    }
    
    @Override
    public Response<Long> expireTime(final String key) {
        return this.appendCommand(this.commandObjects.expireTime(key));
    }
    
    @Override
    public Response<Long> pexpireTime(final String key) {
        return this.appendCommand(this.commandObjects.pexpireTime(key));
    }
    
    @Override
    public Response<Long> expireAt(final String key, final long unixTime) {
        return this.appendCommand(this.commandObjects.expireAt(key, unixTime));
    }
    
    @Override
    public Response<Long> expireAt(final String key, final long unixTime, final ExpiryOption expiryOption) {
        return this.appendCommand(this.commandObjects.expireAt(key, unixTime, expiryOption));
    }
    
    @Override
    public Response<Long> pexpireAt(final String key, final long millisecondsTimestamp) {
        return this.appendCommand(this.commandObjects.pexpireAt(key, millisecondsTimestamp));
    }
    
    @Override
    public Response<Long> pexpireAt(final String key, final long millisecondsTimestamp, final ExpiryOption expiryOption) {
        return this.appendCommand(this.commandObjects.pexpireAt(key, millisecondsTimestamp, expiryOption));
    }
    
    @Override
    public Response<Long> ttl(final String key) {
        return this.appendCommand(this.commandObjects.ttl(key));
    }
    
    @Override
    public Response<Long> pttl(final String key) {
        return this.appendCommand(this.commandObjects.pttl(key));
    }
    
    @Override
    public Response<Long> touch(final String key) {
        return this.appendCommand(this.commandObjects.touch(key));
    }
    
    @Override
    public Response<Long> touch(final String... keys) {
        return this.appendCommand(this.commandObjects.touch(keys));
    }
    
    @Override
    public Response<List<String>> sort(final String key) {
        return this.appendCommand(this.commandObjects.sort(key));
    }
    
    @Override
    public Response<Long> sort(final String key, final String dstKey) {
        return this.appendCommand(this.commandObjects.sort(key, dstKey));
    }
    
    @Override
    public Response<List<String>> sort(final String key, final SortingParams sortingParams) {
        return this.appendCommand(this.commandObjects.sort(key, sortingParams));
    }
    
    @Override
    public Response<Long> sort(final String key, final SortingParams sortingParams, final String dstKey) {
        return this.appendCommand(this.commandObjects.sort(key, sortingParams, dstKey));
    }
    
    @Override
    public Response<List<String>> sortReadonly(final String key, final SortingParams sortingParams) {
        return this.appendCommand(this.commandObjects.sortReadonly(key, sortingParams));
    }
    
    @Override
    public Response<Long> del(final String key) {
        return this.appendCommand(this.commandObjects.del(key));
    }
    
    @Override
    public Response<Long> del(final String... keys) {
        return this.appendCommand(this.commandObjects.del(keys));
    }
    
    @Override
    public Response<Long> unlink(final String key) {
        return this.appendCommand(this.commandObjects.unlink(key));
    }
    
    @Override
    public Response<Long> unlink(final String... keys) {
        return this.appendCommand(this.commandObjects.unlink(keys));
    }
    
    @Override
    public Response<Boolean> copy(final String srcKey, final String dstKey, final boolean replace) {
        return this.appendCommand(this.commandObjects.copy(srcKey, dstKey, replace));
    }
    
    @Override
    public Response<String> rename(final String oldkey, final String newkey) {
        return this.appendCommand(this.commandObjects.rename(oldkey, newkey));
    }
    
    @Override
    public Response<Long> renamenx(final String oldkey, final String newkey) {
        return this.appendCommand(this.commandObjects.renamenx(oldkey, newkey));
    }
    
    @Override
    public Response<Long> memoryUsage(final String key) {
        return this.appendCommand(this.commandObjects.memoryUsage(key));
    }
    
    @Override
    public Response<Long> memoryUsage(final String key, final int samples) {
        return this.appendCommand(this.commandObjects.memoryUsage(key, samples));
    }
    
    @Override
    public Response<Long> objectRefcount(final String key) {
        return this.appendCommand(this.commandObjects.objectRefcount(key));
    }
    
    @Override
    public Response<String> objectEncoding(final String key) {
        return this.appendCommand(this.commandObjects.objectEncoding(key));
    }
    
    @Override
    public Response<Long> objectIdletime(final String key) {
        return this.appendCommand(this.commandObjects.objectIdletime(key));
    }
    
    @Override
    public Response<Long> objectFreq(final String key) {
        return this.appendCommand(this.commandObjects.objectFreq(key));
    }
    
    @Override
    public Response<String> migrate(final String host, final int port, final String key, final int timeout) {
        return this.appendCommand(this.commandObjects.migrate(host, port, key, timeout));
    }
    
    @Override
    public Response<String> migrate(final String host, final int port, final int timeout, final MigrateParams params, final String... keys) {
        return this.appendCommand(this.commandObjects.migrate(host, port, timeout, params, keys));
    }
    
    @Override
    public Response<Set<String>> keys(final String pattern) {
        return this.appendCommand(this.commandObjects.keys(pattern));
    }
    
    @Override
    public Response<ScanResult<String>> scan(final String cursor) {
        return this.appendCommand(this.commandObjects.scan(cursor));
    }
    
    @Override
    public Response<ScanResult<String>> scan(final String cursor, final ScanParams params) {
        return this.appendCommand(this.commandObjects.scan(cursor, params));
    }
    
    @Override
    public Response<ScanResult<String>> scan(final String cursor, final ScanParams params, final String type) {
        return this.appendCommand(this.commandObjects.scan(cursor, params, type));
    }
    
    @Override
    public Response<String> randomKey() {
        return this.appendCommand(this.commandObjects.randomKey());
    }
    
    @Override
    public Response<String> get(final String key) {
        return this.appendCommand(this.commandObjects.get(key));
    }
    
    @Override
    public Response<String> setGet(final String key, final String value, final SetParams params) {
        return this.appendCommand(this.commandObjects.setGet(key, value, params));
    }
    
    @Override
    public Response<String> getDel(final String key) {
        return this.appendCommand(this.commandObjects.getDel(key));
    }
    
    @Override
    public Response<String> getEx(final String key, final GetExParams params) {
        return this.appendCommand(this.commandObjects.getEx(key, params));
    }
    
    @Override
    public Response<Boolean> setbit(final String key, final long offset, final boolean value) {
        return this.appendCommand(this.commandObjects.setbit(key, offset, value));
    }
    
    @Override
    public Response<Boolean> getbit(final String key, final long offset) {
        return this.appendCommand(this.commandObjects.getbit(key, offset));
    }
    
    @Override
    public Response<Long> setrange(final String key, final long offset, final String value) {
        return this.appendCommand(this.commandObjects.setrange(key, offset, value));
    }
    
    @Override
    public Response<String> getrange(final String key, final long startOffset, final long endOffset) {
        return this.appendCommand(this.commandObjects.getrange(key, startOffset, endOffset));
    }
    
    @Override
    public Response<String> getSet(final String key, final String value) {
        return this.appendCommand(this.commandObjects.getSet(key, value));
    }
    
    @Override
    public Response<Long> setnx(final String key, final String value) {
        return this.appendCommand(this.commandObjects.setnx(key, value));
    }
    
    @Override
    public Response<String> setex(final String key, final long seconds, final String value) {
        return this.appendCommand(this.commandObjects.setex(key, seconds, value));
    }
    
    @Override
    public Response<String> psetex(final String key, final long milliseconds, final String value) {
        return this.appendCommand(this.commandObjects.psetex(key, milliseconds, value));
    }
    
    @Override
    public Response<List<String>> mget(final String... keys) {
        return this.appendCommand(this.commandObjects.mget(keys));
    }
    
    @Override
    public Response<String> mset(final String... keysvalues) {
        return this.appendCommand(this.commandObjects.mset(keysvalues));
    }
    
    @Override
    public Response<Long> msetnx(final String... keysvalues) {
        return this.appendCommand(this.commandObjects.msetnx(keysvalues));
    }
    
    @Override
    public Response<Long> incr(final String key) {
        return this.appendCommand(this.commandObjects.incr(key));
    }
    
    @Override
    public Response<Long> incrBy(final String key, final long increment) {
        return this.appendCommand(this.commandObjects.incrBy(key, increment));
    }
    
    @Override
    public Response<Double> incrByFloat(final String key, final double increment) {
        return this.appendCommand(this.commandObjects.incrByFloat(key, increment));
    }
    
    @Override
    public Response<Long> decr(final String key) {
        return this.appendCommand(this.commandObjects.decr(key));
    }
    
    @Override
    public Response<Long> decrBy(final String key, final long decrement) {
        return this.appendCommand(this.commandObjects.decrBy(key, decrement));
    }
    
    @Override
    public Response<Long> append(final String key, final String value) {
        return this.appendCommand(this.commandObjects.append(key, value));
    }
    
    @Override
    public Response<String> substr(final String key, final int start, final int end) {
        return this.appendCommand(this.commandObjects.substr(key, start, end));
    }
    
    @Override
    public Response<Long> strlen(final String key) {
        return this.appendCommand(this.commandObjects.strlen(key));
    }
    
    @Override
    public Response<Long> bitcount(final String key) {
        return this.appendCommand(this.commandObjects.bitcount(key));
    }
    
    @Override
    public Response<Long> bitcount(final String key, final long start, final long end) {
        return this.appendCommand(this.commandObjects.bitcount(key, start, end));
    }
    
    @Override
    public Response<Long> bitcount(final String key, final long start, final long end, final BitCountOption option) {
        return this.appendCommand(this.commandObjects.bitcount(key, start, end, option));
    }
    
    @Override
    public Response<Long> bitpos(final String key, final boolean value) {
        return this.appendCommand(this.commandObjects.bitpos(key, value));
    }
    
    @Override
    public Response<Long> bitpos(final String key, final boolean value, final BitPosParams params) {
        return this.appendCommand(this.commandObjects.bitpos(key, value, params));
    }
    
    @Override
    public Response<List<Long>> bitfield(final String key, final String... arguments) {
        return this.appendCommand(this.commandObjects.bitfield(key, arguments));
    }
    
    @Override
    public Response<List<Long>> bitfieldReadonly(final String key, final String... arguments) {
        return this.appendCommand(this.commandObjects.bitfieldReadonly(key, arguments));
    }
    
    @Override
    public Response<Long> bitop(final BitOP op, final String destKey, final String... srcKeys) {
        return this.appendCommand(this.commandObjects.bitop(op, destKey, srcKeys));
    }
    
    @Override
    public Response<LCSMatchResult> strAlgoLCSKeys(final String keyA, final String keyB, final StrAlgoLCSParams params) {
        return this.appendCommand(this.commandObjects.strAlgoLCSKeys(keyA, keyB, params));
    }
    
    @Override
    public Response<LCSMatchResult> lcs(final String keyA, final String keyB, final LCSParams params) {
        return this.appendCommand(this.commandObjects.lcs(keyA, keyB, params));
    }
    
    @Override
    public Response<String> set(final String key, final String value) {
        return this.appendCommand(this.commandObjects.set(key, value));
    }
    
    @Override
    public Response<String> set(final String key, final String value, final SetParams params) {
        return this.appendCommand(this.commandObjects.set(key, value, params));
    }
    
    @Override
    public Response<Long> rpush(final String key, final String... string) {
        return this.appendCommand(this.commandObjects.rpush(key, string));
    }
    
    @Override
    public Response<Long> lpush(final String key, final String... string) {
        return this.appendCommand(this.commandObjects.lpush(key, string));
    }
    
    @Override
    public Response<Long> llen(final String key) {
        return this.appendCommand(this.commandObjects.llen(key));
    }
    
    @Override
    public Response<List<String>> lrange(final String key, final long start, final long stop) {
        return this.appendCommand(this.commandObjects.lrange(key, start, stop));
    }
    
    @Override
    public Response<String> ltrim(final String key, final long start, final long stop) {
        return this.appendCommand(this.commandObjects.ltrim(key, start, stop));
    }
    
    @Override
    public Response<String> lindex(final String key, final long index) {
        return this.appendCommand(this.commandObjects.lindex(key, index));
    }
    
    @Override
    public Response<String> lset(final String key, final long index, final String value) {
        return this.appendCommand(this.commandObjects.lset(key, index, value));
    }
    
    @Override
    public Response<Long> lrem(final String key, final long count, final String value) {
        return this.appendCommand(this.commandObjects.lrem(key, count, value));
    }
    
    @Override
    public Response<String> lpop(final String key) {
        return this.appendCommand(this.commandObjects.lpop(key));
    }
    
    @Override
    public Response<List<String>> lpop(final String key, final int count) {
        return this.appendCommand(this.commandObjects.lpop(key, count));
    }
    
    @Override
    public Response<Long> lpos(final String key, final String element) {
        return this.appendCommand(this.commandObjects.lpos(key, element));
    }
    
    @Override
    public Response<Long> lpos(final String key, final String element, final LPosParams params) {
        return this.appendCommand(this.commandObjects.lpos(key, element, params));
    }
    
    @Override
    public Response<List<Long>> lpos(final String key, final String element, final LPosParams params, final long count) {
        return this.appendCommand(this.commandObjects.lpos(key, element, params, count));
    }
    
    @Override
    public Response<String> rpop(final String key) {
        return this.appendCommand(this.commandObjects.rpop(key));
    }
    
    @Override
    public Response<List<String>> rpop(final String key, final int count) {
        return this.appendCommand(this.commandObjects.rpop(key, count));
    }
    
    @Override
    public Response<Long> linsert(final String key, final ListPosition where, final String pivot, final String value) {
        return this.appendCommand(this.commandObjects.linsert(key, where, pivot, value));
    }
    
    @Override
    public Response<Long> lpushx(final String key, final String... strings) {
        return this.appendCommand(this.commandObjects.lpushx(key, strings));
    }
    
    @Override
    public Response<Long> rpushx(final String key, final String... strings) {
        return this.appendCommand(this.commandObjects.rpushx(key, strings));
    }
    
    @Override
    public Response<List<String>> blpop(final int timeout, final String key) {
        return this.appendCommand(this.commandObjects.blpop(timeout, key));
    }
    
    @Override
    public Response<KeyedListElement> blpop(final double timeout, final String key) {
        return this.appendCommand(this.commandObjects.blpop(timeout, key));
    }
    
    @Override
    public Response<List<String>> brpop(final int timeout, final String key) {
        return this.appendCommand(this.commandObjects.brpop(timeout, key));
    }
    
    @Override
    public Response<KeyedListElement> brpop(final double timeout, final String key) {
        return this.appendCommand(this.commandObjects.brpop(timeout, key));
    }
    
    @Override
    public Response<List<String>> blpop(final int timeout, final String... keys) {
        return this.appendCommand(this.commandObjects.blpop(timeout, keys));
    }
    
    @Override
    public Response<KeyedListElement> blpop(final double timeout, final String... keys) {
        return this.appendCommand(this.commandObjects.blpop(timeout, keys));
    }
    
    @Override
    public Response<List<String>> brpop(final int timeout, final String... keys) {
        return this.appendCommand(this.commandObjects.brpop(timeout, keys));
    }
    
    @Override
    public Response<KeyedListElement> brpop(final double timeout, final String... keys) {
        return this.appendCommand(this.commandObjects.brpop(timeout, keys));
    }
    
    @Override
    public Response<String> rpoplpush(final String srcKey, final String dstKey) {
        return this.appendCommand(this.commandObjects.rpoplpush(srcKey, dstKey));
    }
    
    @Override
    public Response<String> brpoplpush(final String source, final String destination, final int timeout) {
        return this.appendCommand(this.commandObjects.brpoplpush(source, destination, timeout));
    }
    
    @Override
    public Response<String> lmove(final String srcKey, final String dstKey, final ListDirection from, final ListDirection to) {
        return this.appendCommand(this.commandObjects.lmove(srcKey, dstKey, from, to));
    }
    
    @Override
    public Response<String> blmove(final String srcKey, final String dstKey, final ListDirection from, final ListDirection to, final double timeout) {
        return this.appendCommand(this.commandObjects.blmove(srcKey, dstKey, from, to, timeout));
    }
    
    @Override
    public Response<KeyValue<String, List<String>>> lmpop(final ListDirection direction, final String... keys) {
        return this.appendCommand(this.commandObjects.lmpop(direction, keys));
    }
    
    @Override
    public Response<KeyValue<String, List<String>>> lmpop(final ListDirection direction, final int count, final String... keys) {
        return this.appendCommand(this.commandObjects.lmpop(direction, count, keys));
    }
    
    @Override
    public Response<KeyValue<String, List<String>>> blmpop(final long timeout, final ListDirection direction, final String... keys) {
        return this.appendCommand(this.commandObjects.blmpop(timeout, direction, keys));
    }
    
    @Override
    public Response<KeyValue<String, List<String>>> blmpop(final long timeout, final ListDirection direction, final int count, final String... keys) {
        return this.appendCommand(this.commandObjects.blmpop(timeout, direction, count, keys));
    }
    
    @Override
    public Response<Long> hset(final String key, final String field, final String value) {
        return this.appendCommand(this.commandObjects.hset(key, field, value));
    }
    
    @Override
    public Response<Long> hset(final String key, final Map<String, String> hash) {
        return this.appendCommand(this.commandObjects.hset(key, hash));
    }
    
    @Override
    public Response<String> hget(final String key, final String field) {
        return this.appendCommand(this.commandObjects.hget(key, field));
    }
    
    @Override
    public Response<Long> hsetnx(final String key, final String field, final String value) {
        return this.appendCommand(this.commandObjects.hsetnx(key, field, value));
    }
    
    @Override
    public Response<String> hmset(final String key, final Map<String, String> hash) {
        return this.appendCommand(this.commandObjects.hmset(key, hash));
    }
    
    @Override
    public Response<List<String>> hmget(final String key, final String... fields) {
        return this.appendCommand(this.commandObjects.hmget(key, fields));
    }
    
    @Override
    public Response<Long> hincrBy(final String key, final String field, final long value) {
        return this.appendCommand(this.commandObjects.hincrBy(key, field, value));
    }
    
    @Override
    public Response<Double> hincrByFloat(final String key, final String field, final double value) {
        return this.appendCommand(this.commandObjects.hincrByFloat(key, field, value));
    }
    
    @Override
    public Response<Boolean> hexists(final String key, final String field) {
        return this.appendCommand(this.commandObjects.hexists(key, field));
    }
    
    @Override
    public Response<Long> hdel(final String key, final String... field) {
        return this.appendCommand(this.commandObjects.hdel(key, field));
    }
    
    @Override
    public Response<Long> hlen(final String key) {
        return this.appendCommand(this.commandObjects.hlen(key));
    }
    
    @Override
    public Response<Set<String>> hkeys(final String key) {
        return this.appendCommand(this.commandObjects.hkeys(key));
    }
    
    @Override
    public Response<List<String>> hvals(final String key) {
        return this.appendCommand(this.commandObjects.hvals(key));
    }
    
    @Override
    public Response<Map<String, String>> hgetAll(final String key) {
        return this.appendCommand(this.commandObjects.hgetAll(key));
    }
    
    @Override
    public Response<String> hrandfield(final String key) {
        return this.appendCommand(this.commandObjects.hrandfield(key));
    }
    
    @Override
    public Response<List<String>> hrandfield(final String key, final long count) {
        return this.appendCommand(this.commandObjects.hrandfield(key, count));
    }
    
    @Override
    public Response<Map<String, String>> hrandfieldWithValues(final String key, final long count) {
        return this.appendCommand(this.commandObjects.hrandfieldWithValues(key, count));
    }
    
    @Override
    public Response<ScanResult<Map.Entry<String, String>>> hscan(final String key, final String cursor, final ScanParams params) {
        return this.appendCommand(this.commandObjects.hscan(key, cursor, params));
    }
    
    @Override
    public Response<Long> hstrlen(final String key, final String field) {
        return this.appendCommand(this.commandObjects.hstrlen(key, field));
    }
    
    @Override
    public Response<Long> sadd(final String key, final String... members) {
        return this.appendCommand(this.commandObjects.sadd(key, members));
    }
    
    @Override
    public Response<Set<String>> smembers(final String key) {
        return this.appendCommand(this.commandObjects.smembers(key));
    }
    
    @Override
    public Response<Long> srem(final String key, final String... members) {
        return this.appendCommand(this.commandObjects.srem(key, members));
    }
    
    @Override
    public Response<String> spop(final String key) {
        return this.appendCommand(this.commandObjects.spop(key));
    }
    
    @Override
    public Response<Set<String>> spop(final String key, final long count) {
        return this.appendCommand(this.commandObjects.spop(key, count));
    }
    
    @Override
    public Response<Long> scard(final String key) {
        return this.appendCommand(this.commandObjects.scard(key));
    }
    
    @Override
    public Response<Boolean> sismember(final String key, final String member) {
        return this.appendCommand(this.commandObjects.sismember(key, member));
    }
    
    @Override
    public Response<List<Boolean>> smismember(final String key, final String... members) {
        return this.appendCommand(this.commandObjects.smismember(key, members));
    }
    
    @Override
    public Response<String> srandmember(final String key) {
        return this.appendCommand(this.commandObjects.srandmember(key));
    }
    
    @Override
    public Response<List<String>> srandmember(final String key, final int count) {
        return this.appendCommand(this.commandObjects.srandmember(key, count));
    }
    
    @Override
    public Response<ScanResult<String>> sscan(final String key, final String cursor, final ScanParams params) {
        return this.appendCommand(this.commandObjects.sscan(key, cursor, params));
    }
    
    @Override
    public Response<Set<String>> sdiff(final String... keys) {
        return this.appendCommand(this.commandObjects.sdiff(keys));
    }
    
    @Override
    public Response<Long> sdiffstore(final String dstKey, final String... keys) {
        return this.appendCommand(this.commandObjects.sdiffstore(dstKey, keys));
    }
    
    @Override
    public Response<Set<String>> sinter(final String... keys) {
        return this.appendCommand(this.commandObjects.sinter(keys));
    }
    
    @Override
    public Response<Long> sinterstore(final String dstKey, final String... keys) {
        return this.appendCommand(this.commandObjects.sinterstore(dstKey, keys));
    }
    
    @Override
    public Response<Long> sintercard(final String... keys) {
        return this.appendCommand(this.commandObjects.sintercard(keys));
    }
    
    @Override
    public Response<Long> sintercard(final int limit, final String... keys) {
        return this.appendCommand(this.commandObjects.sintercard(limit, keys));
    }
    
    @Override
    public Response<Set<String>> sunion(final String... keys) {
        return this.appendCommand(this.commandObjects.sunion(keys));
    }
    
    @Override
    public Response<Long> sunionstore(final String dstKey, final String... keys) {
        return this.appendCommand(this.commandObjects.sunionstore(dstKey, keys));
    }
    
    @Override
    public Response<Long> smove(final String srcKey, final String dstKey, final String member) {
        return this.appendCommand(this.commandObjects.smove(srcKey, dstKey, member));
    }
    
    @Override
    public Response<Long> zadd(final String key, final double score, final String member) {
        return this.appendCommand(this.commandObjects.zadd(key, score, member));
    }
    
    @Override
    public Response<Long> zadd(final String key, final double score, final String member, final ZAddParams params) {
        return this.appendCommand(this.commandObjects.zadd(key, score, member, params));
    }
    
    @Override
    public Response<Long> zadd(final String key, final Map<String, Double> scoreMembers) {
        return this.appendCommand(this.commandObjects.zadd(key, scoreMembers));
    }
    
    @Override
    public Response<Long> zadd(final String key, final Map<String, Double> scoreMembers, final ZAddParams params) {
        return this.appendCommand(this.commandObjects.zadd(key, scoreMembers, params));
    }
    
    @Override
    public Response<Double> zaddIncr(final String key, final double score, final String member, final ZAddParams params) {
        return this.appendCommand(this.commandObjects.zaddIncr(key, score, member, params));
    }
    
    @Override
    public Response<Long> zrem(final String key, final String... members) {
        return this.appendCommand(this.commandObjects.zrem(key, members));
    }
    
    @Override
    public Response<Double> zincrby(final String key, final double increment, final String member) {
        return this.appendCommand(this.commandObjects.zincrby(key, increment, member));
    }
    
    @Override
    public Response<Double> zincrby(final String key, final double increment, final String member, final ZIncrByParams params) {
        return this.appendCommand(this.commandObjects.zincrby(key, increment, member, params));
    }
    
    @Override
    public Response<Long> zrank(final String key, final String member) {
        return this.appendCommand(this.commandObjects.zrank(key, member));
    }
    
    @Override
    public Response<Long> zrevrank(final String key, final String member) {
        return this.appendCommand(this.commandObjects.zrevrank(key, member));
    }
    
    @Override
    public Response<List<String>> zrange(final String key, final long start, final long stop) {
        return this.appendCommand(this.commandObjects.zrange(key, start, stop));
    }
    
    @Override
    public Response<List<String>> zrevrange(final String key, final long start, final long stop) {
        return this.appendCommand(this.commandObjects.zrevrange(key, start, stop));
    }
    
    @Override
    public Response<List<Tuple>> zrangeWithScores(final String key, final long start, final long stop) {
        return this.appendCommand(this.commandObjects.zrangeWithScores(key, start, stop));
    }
    
    @Override
    public Response<List<Tuple>> zrevrangeWithScores(final String key, final long start, final long stop) {
        return this.appendCommand(this.commandObjects.zrevrangeWithScores(key, start, stop));
    }
    
    @Override
    public Response<String> zrandmember(final String key) {
        return this.appendCommand(this.commandObjects.zrandmember(key));
    }
    
    @Override
    public Response<List<String>> zrandmember(final String key, final long count) {
        return this.appendCommand(this.commandObjects.zrandmember(key, count));
    }
    
    @Override
    public Response<List<Tuple>> zrandmemberWithScores(final String key, final long count) {
        return this.appendCommand(this.commandObjects.zrandmemberWithScores(key, count));
    }
    
    @Override
    public Response<Long> zcard(final String key) {
        return this.appendCommand(this.commandObjects.zcard(key));
    }
    
    @Override
    public Response<Double> zscore(final String key, final String member) {
        return this.appendCommand(this.commandObjects.zscore(key, member));
    }
    
    @Override
    public Response<List<Double>> zmscore(final String key, final String... members) {
        return this.appendCommand(this.commandObjects.zmscore(key, members));
    }
    
    @Override
    public Response<Tuple> zpopmax(final String key) {
        return this.appendCommand(this.commandObjects.zpopmax(key));
    }
    
    @Override
    public Response<List<Tuple>> zpopmax(final String key, final int count) {
        return this.appendCommand(this.commandObjects.zpopmax(key, count));
    }
    
    @Override
    public Response<Tuple> zpopmin(final String key) {
        return this.appendCommand(this.commandObjects.zpopmin(key));
    }
    
    @Override
    public Response<List<Tuple>> zpopmin(final String key, final int count) {
        return this.appendCommand(this.commandObjects.zpopmin(key, count));
    }
    
    @Override
    public Response<Long> zcount(final String key, final double min, final double max) {
        return this.appendCommand(this.commandObjects.zcount(key, min, max));
    }
    
    @Override
    public Response<Long> zcount(final String key, final String min, final String max) {
        return this.appendCommand(this.commandObjects.zcount(key, min, max));
    }
    
    @Override
    public Response<List<String>> zrangeByScore(final String key, final double min, final double max) {
        return this.appendCommand(this.commandObjects.zrangeByScore(key, min, max));
    }
    
    @Override
    public Response<List<String>> zrangeByScore(final String key, final String min, final String max) {
        return this.appendCommand(this.commandObjects.zrangeByScore(key, min, max));
    }
    
    @Override
    public Response<List<String>> zrevrangeByScore(final String key, final double max, final double min) {
        return this.appendCommand(this.commandObjects.zrevrangeByScore(key, max, min));
    }
    
    @Override
    public Response<List<String>> zrangeByScore(final String key, final double min, final double max, final int offset, final int count) {
        return this.appendCommand(this.commandObjects.zrangeByScore(key, min, max, offset, count));
    }
    
    @Override
    public Response<List<String>> zrevrangeByScore(final String key, final String max, final String min) {
        return this.appendCommand(this.commandObjects.zrevrangeByScore(key, max, min));
    }
    
    @Override
    public Response<List<String>> zrangeByScore(final String key, final String min, final String max, final int offset, final int count) {
        return this.appendCommand(this.commandObjects.zrangeByScore(key, min, max, offset, count));
    }
    
    @Override
    public Response<List<String>> zrevrangeByScore(final String key, final double max, final double min, final int offset, final int count) {
        return this.appendCommand(this.commandObjects.zrevrangeByScore(key, max, min, offset, count));
    }
    
    @Override
    public Response<List<Tuple>> zrangeByScoreWithScores(final String key, final double min, final double max) {
        return this.appendCommand(this.commandObjects.zrangeByScoreWithScores(key, min, max));
    }
    
    @Override
    public Response<List<Tuple>> zrevrangeByScoreWithScores(final String key, final double max, final double min) {
        return this.appendCommand(this.commandObjects.zrevrangeByScoreWithScores(key, max, min));
    }
    
    @Override
    public Response<List<Tuple>> zrangeByScoreWithScores(final String key, final double min, final double max, final int offset, final int count) {
        return this.appendCommand(this.commandObjects.zrangeByScoreWithScores(key, min, max, offset, count));
    }
    
    @Override
    public Response<List<String>> zrevrangeByScore(final String key, final String max, final String min, final int offset, final int count) {
        return this.appendCommand(this.commandObjects.zrevrangeByScore(key, max, min, offset, count));
    }
    
    @Override
    public Response<List<Tuple>> zrangeByScoreWithScores(final String key, final String min, final String max) {
        return this.appendCommand(this.commandObjects.zrangeByScoreWithScores(key, min, max));
    }
    
    @Override
    public Response<List<Tuple>> zrevrangeByScoreWithScores(final String key, final String max, final String min) {
        return this.appendCommand(this.commandObjects.zrevrangeByScoreWithScores(key, max, min));
    }
    
    @Override
    public Response<List<Tuple>> zrangeByScoreWithScores(final String key, final String min, final String max, final int offset, final int count) {
        return this.appendCommand(this.commandObjects.zrangeByScoreWithScores(key, min, max, offset, count));
    }
    
    @Override
    public Response<List<Tuple>> zrevrangeByScoreWithScores(final String key, final double max, final double min, final int offset, final int count) {
        return this.appendCommand(this.commandObjects.zrevrangeByScoreWithScores(key, max, min, offset, count));
    }
    
    @Override
    public Response<List<Tuple>> zrevrangeByScoreWithScores(final String key, final String max, final String min, final int offset, final int count) {
        return this.appendCommand(this.commandObjects.zrevrangeByScoreWithScores(key, max, min, offset, count));
    }
    
    @Override
    public Response<List<String>> zrange(final String key, final ZRangeParams zRangeParams) {
        return this.appendCommand(this.commandObjects.zrange(key, zRangeParams));
    }
    
    @Override
    public Response<List<Tuple>> zrangeWithScores(final String key, final ZRangeParams zRangeParams) {
        return this.appendCommand(this.commandObjects.zrangeWithScores(key, zRangeParams));
    }
    
    @Override
    public Response<Long> zrangestore(final String dest, final String src, final ZRangeParams zRangeParams) {
        return this.appendCommand(this.commandObjects.zrangestore(dest, src, zRangeParams));
    }
    
    @Override
    public Response<Long> zremrangeByRank(final String key, final long start, final long stop) {
        return this.appendCommand(this.commandObjects.zremrangeByRank(key, start, stop));
    }
    
    @Override
    public Response<Long> zremrangeByScore(final String key, final double min, final double max) {
        return this.appendCommand(this.commandObjects.zremrangeByScore(key, min, max));
    }
    
    @Override
    public Response<Long> zremrangeByScore(final String key, final String min, final String max) {
        return this.appendCommand(this.commandObjects.zremrangeByScore(key, min, max));
    }
    
    @Override
    public Response<Long> zlexcount(final String key, final String min, final String max) {
        return this.appendCommand(this.commandObjects.zlexcount(key, min, max));
    }
    
    @Override
    public Response<List<String>> zrangeByLex(final String key, final String min, final String max) {
        return this.appendCommand(this.commandObjects.zrangeByLex(key, min, max));
    }
    
    @Override
    public Response<List<String>> zrangeByLex(final String key, final String min, final String max, final int offset, final int count) {
        return this.appendCommand(this.commandObjects.zrangeByLex(key, min, max, offset, count));
    }
    
    @Override
    public Response<List<String>> zrevrangeByLex(final String key, final String max, final String min) {
        return this.appendCommand(this.commandObjects.zrevrangeByLex(key, max, min));
    }
    
    @Override
    public Response<List<String>> zrevrangeByLex(final String key, final String max, final String min, final int offset, final int count) {
        return this.appendCommand(this.commandObjects.zrevrangeByLex(key, max, min, offset, count));
    }
    
    @Override
    public Response<Long> zremrangeByLex(final String key, final String min, final String max) {
        return this.appendCommand(this.commandObjects.zremrangeByLex(key, min, max));
    }
    
    @Override
    public Response<ScanResult<Tuple>> zscan(final String key, final String cursor, final ScanParams params) {
        return this.appendCommand(this.commandObjects.zscan(key, cursor, params));
    }
    
    @Override
    public Response<KeyedZSetElement> bzpopmax(final double timeout, final String... keys) {
        return this.appendCommand(this.commandObjects.bzpopmax(timeout, keys));
    }
    
    @Override
    public Response<KeyedZSetElement> bzpopmin(final double timeout, final String... keys) {
        return this.appendCommand(this.commandObjects.bzpopmin(timeout, keys));
    }
    
    @Override
    public Response<KeyValue<String, List<Tuple>>> zmpop(final SortedSetOption option, final String... keys) {
        return this.appendCommand(this.commandObjects.zmpop(option, keys));
    }
    
    @Override
    public Response<KeyValue<String, List<Tuple>>> zmpop(final SortedSetOption option, final int count, final String... keys) {
        return this.appendCommand(this.commandObjects.zmpop(option, count, keys));
    }
    
    @Override
    public Response<KeyValue<String, List<Tuple>>> bzmpop(final long timeout, final SortedSetOption option, final String... keys) {
        return this.appendCommand(this.commandObjects.bzmpop(timeout, option, keys));
    }
    
    @Override
    public Response<KeyValue<String, List<Tuple>>> bzmpop(final long timeout, final SortedSetOption option, final int count, final String... keys) {
        return this.appendCommand(this.commandObjects.bzmpop(timeout, option, count, keys));
    }
    
    @Override
    public Response<Set<String>> zdiff(final String... keys) {
        return this.appendCommand(this.commandObjects.zdiff(keys));
    }
    
    @Override
    public Response<Set<Tuple>> zdiffWithScores(final String... keys) {
        return this.appendCommand(this.commandObjects.zdiffWithScores(keys));
    }
    
    @Override
    public Response<Long> zdiffStore(final String dstKey, final String... keys) {
        return this.appendCommand(this.commandObjects.zdiffStore(dstKey, keys));
    }
    
    @Override
    public Response<Long> zinterstore(final String dstKey, final String... sets) {
        return this.appendCommand(this.commandObjects.zinterstore(dstKey, sets));
    }
    
    @Override
    public Response<Long> zinterstore(final String dstKey, final ZParams params, final String... sets) {
        return this.appendCommand(this.commandObjects.zinterstore(dstKey, params, sets));
    }
    
    @Override
    public Response<Set<String>> zinter(final ZParams params, final String... keys) {
        return this.appendCommand(this.commandObjects.zinter(params, keys));
    }
    
    @Override
    public Response<Set<Tuple>> zinterWithScores(final ZParams params, final String... keys) {
        return this.appendCommand(this.commandObjects.zinterWithScores(params, keys));
    }
    
    @Override
    public Response<Long> zintercard(final String... keys) {
        return this.appendCommand(this.commandObjects.zintercard(keys));
    }
    
    @Override
    public Response<Long> zintercard(final long limit, final String... keys) {
        return this.appendCommand(this.commandObjects.zintercard(limit, keys));
    }
    
    @Override
    public Response<Set<String>> zunion(final ZParams params, final String... keys) {
        return this.appendCommand(this.commandObjects.zunion(params, keys));
    }
    
    @Override
    public Response<Set<Tuple>> zunionWithScores(final ZParams params, final String... keys) {
        return this.appendCommand(this.commandObjects.zunionWithScores(params, keys));
    }
    
    @Override
    public Response<Long> zunionstore(final String dstKey, final String... sets) {
        return this.appendCommand(this.commandObjects.zunionstore(dstKey, sets));
    }
    
    @Override
    public Response<Long> zunionstore(final String dstKey, final ZParams params, final String... sets) {
        return this.appendCommand(this.commandObjects.zunionstore(dstKey, params, sets));
    }
    
    @Override
    public Response<Long> geoadd(final String key, final double longitude, final double latitude, final String member) {
        return this.appendCommand(this.commandObjects.geoadd(key, longitude, latitude, member));
    }
    
    @Override
    public Response<Long> geoadd(final String key, final Map<String, GeoCoordinate> memberCoordinateMap) {
        return this.appendCommand(this.commandObjects.geoadd(key, memberCoordinateMap));
    }
    
    @Override
    public Response<Long> geoadd(final String key, final GeoAddParams params, final Map<String, GeoCoordinate> memberCoordinateMap) {
        return this.appendCommand(this.commandObjects.geoadd(key, params, memberCoordinateMap));
    }
    
    @Override
    public Response<Double> geodist(final String key, final String member1, final String member2) {
        return this.appendCommand(this.commandObjects.geodist(key, member1, member2));
    }
    
    @Override
    public Response<Double> geodist(final String key, final String member1, final String member2, final GeoUnit unit) {
        return this.appendCommand(this.commandObjects.geodist(key, member1, member2, unit));
    }
    
    @Override
    public Response<List<String>> geohash(final String key, final String... members) {
        return this.appendCommand(this.commandObjects.geohash(key, members));
    }
    
    @Override
    public Response<List<GeoCoordinate>> geopos(final String key, final String... members) {
        return this.appendCommand(this.commandObjects.geopos(key, members));
    }
    
    @Override
    public Response<List<GeoRadiusResponse>> georadius(final String key, final double longitude, final double latitude, final double radius, final GeoUnit unit) {
        return this.appendCommand(this.commandObjects.georadius(key, longitude, latitude, radius, unit));
    }
    
    @Override
    public Response<List<GeoRadiusResponse>> georadiusReadonly(final String key, final double longitude, final double latitude, final double radius, final GeoUnit unit) {
        return this.appendCommand(this.commandObjects.georadiusReadonly(key, longitude, latitude, radius, unit));
    }
    
    @Override
    public Response<List<GeoRadiusResponse>> georadius(final String key, final double longitude, final double latitude, final double radius, final GeoUnit unit, final GeoRadiusParam param) {
        return this.appendCommand(this.commandObjects.georadius(key, longitude, latitude, radius, unit, param));
    }
    
    @Override
    public Response<List<GeoRadiusResponse>> georadiusReadonly(final String key, final double longitude, final double latitude, final double radius, final GeoUnit unit, final GeoRadiusParam param) {
        return this.appendCommand(this.commandObjects.georadiusReadonly(key, longitude, latitude, radius, unit, param));
    }
    
    @Override
    public Response<List<GeoRadiusResponse>> georadiusByMember(final String key, final String member, final double radius, final GeoUnit unit) {
        return this.appendCommand(this.commandObjects.georadiusByMember(key, member, radius, unit));
    }
    
    @Override
    public Response<List<GeoRadiusResponse>> georadiusByMemberReadonly(final String key, final String member, final double radius, final GeoUnit unit) {
        return this.appendCommand(this.commandObjects.georadiusByMemberReadonly(key, member, radius, unit));
    }
    
    @Override
    public Response<List<GeoRadiusResponse>> georadiusByMember(final String key, final String member, final double radius, final GeoUnit unit, final GeoRadiusParam param) {
        return this.appendCommand(this.commandObjects.georadiusByMember(key, member, radius, unit, param));
    }
    
    @Override
    public Response<List<GeoRadiusResponse>> georadiusByMemberReadonly(final String key, final String member, final double radius, final GeoUnit unit, final GeoRadiusParam param) {
        return this.appendCommand(this.commandObjects.georadiusByMemberReadonly(key, member, radius, unit, param));
    }
    
    @Override
    public Response<Long> georadiusStore(final String key, final double longitude, final double latitude, final double radius, final GeoUnit unit, final GeoRadiusParam param, final GeoRadiusStoreParam storeParam) {
        return this.appendCommand(this.commandObjects.georadiusStore(key, longitude, latitude, radius, unit, param, storeParam));
    }
    
    @Override
    public Response<Long> georadiusByMemberStore(final String key, final String member, final double radius, final GeoUnit unit, final GeoRadiusParam param, final GeoRadiusStoreParam storeParam) {
        return this.appendCommand(this.commandObjects.georadiusByMemberStore(key, member, radius, unit, param, storeParam));
    }
    
    @Override
    public Response<List<GeoRadiusResponse>> geosearch(final String key, final String member, final double radius, final GeoUnit unit) {
        return this.appendCommand(this.commandObjects.geosearch(key, member, radius, unit));
    }
    
    @Override
    public Response<List<GeoRadiusResponse>> geosearch(final String key, final GeoCoordinate coord, final double radius, final GeoUnit unit) {
        return this.appendCommand(this.commandObjects.geosearch(key, coord, radius, unit));
    }
    
    @Override
    public Response<List<GeoRadiusResponse>> geosearch(final String key, final String member, final double width, final double height, final GeoUnit unit) {
        return this.appendCommand(this.commandObjects.geosearch(key, member, width, height, unit));
    }
    
    @Override
    public Response<List<GeoRadiusResponse>> geosearch(final String key, final GeoCoordinate coord, final double width, final double height, final GeoUnit unit) {
        return this.appendCommand(this.commandObjects.geosearch(key, coord, width, height, unit));
    }
    
    @Override
    public Response<List<GeoRadiusResponse>> geosearch(final String key, final GeoSearchParam params) {
        return this.appendCommand(this.commandObjects.geosearch(key, params));
    }
    
    @Override
    public Response<Long> geosearchStore(final String dest, final String src, final String member, final double radius, final GeoUnit unit) {
        return this.appendCommand(this.commandObjects.geosearchStore(dest, src, member, radius, unit));
    }
    
    @Override
    public Response<Long> geosearchStore(final String dest, final String src, final GeoCoordinate coord, final double radius, final GeoUnit unit) {
        return this.appendCommand(this.commandObjects.geosearchStore(dest, src, coord, radius, unit));
    }
    
    @Override
    public Response<Long> geosearchStore(final String dest, final String src, final String member, final double width, final double height, final GeoUnit unit) {
        return this.appendCommand(this.commandObjects.geosearchStore(dest, src, member, width, height, unit));
    }
    
    @Override
    public Response<Long> geosearchStore(final String dest, final String src, final GeoCoordinate coord, final double width, final double height, final GeoUnit unit) {
        return this.appendCommand(this.commandObjects.geosearchStore(dest, src, coord, width, height, unit));
    }
    
    @Override
    public Response<Long> geosearchStore(final String dest, final String src, final GeoSearchParam params) {
        return this.appendCommand(this.commandObjects.geosearchStore(dest, src, params));
    }
    
    @Override
    public Response<Long> geosearchStoreStoreDist(final String dest, final String src, final GeoSearchParam params) {
        return this.appendCommand(this.commandObjects.geosearchStoreStoreDist(dest, src, params));
    }
    
    @Override
    public Response<Long> pfadd(final String key, final String... elements) {
        return this.appendCommand(this.commandObjects.pfadd(key, elements));
    }
    
    @Override
    public Response<String> pfmerge(final String destkey, final String... sourcekeys) {
        return this.appendCommand(this.commandObjects.pfmerge(destkey, sourcekeys));
    }
    
    @Override
    public Response<Long> pfcount(final String key) {
        return this.appendCommand(this.commandObjects.pfcount(key));
    }
    
    @Override
    public Response<Long> pfcount(final String... keys) {
        return this.appendCommand(this.commandObjects.pfcount(keys));
    }
    
    @Override
    public Response<StreamEntryID> xadd(final String key, final StreamEntryID id, final Map<String, String> hash) {
        return this.appendCommand(this.commandObjects.xadd(key, id, hash));
    }
    
    @Override
    public Response<StreamEntryID> xadd(final String key, final XAddParams params, final Map<String, String> hash) {
        return this.appendCommand(this.commandObjects.xadd(key, params, hash));
    }
    
    @Override
    public Response<Long> xlen(final String key) {
        return this.appendCommand(this.commandObjects.xlen(key));
    }
    
    @Override
    public Response<List<StreamEntry>> xrange(final String key, final StreamEntryID start, final StreamEntryID end) {
        return this.appendCommand(this.commandObjects.xrange(key, start, end));
    }
    
    @Override
    public Response<List<StreamEntry>> xrange(final String key, final StreamEntryID start, final StreamEntryID end, final int count) {
        return this.appendCommand(this.commandObjects.xrange(key, start, end, count));
    }
    
    @Override
    public Response<List<StreamEntry>> xrevrange(final String key, final StreamEntryID end, final StreamEntryID start) {
        return this.appendCommand(this.commandObjects.xrevrange(key, end, start));
    }
    
    @Override
    public Response<List<StreamEntry>> xrevrange(final String key, final StreamEntryID end, final StreamEntryID start, final int count) {
        return this.appendCommand(this.commandObjects.xrevrange(key, end, start, count));
    }
    
    @Override
    public Response<List<StreamEntry>> xrange(final String key, final String start, final String end) {
        return this.appendCommand(this.commandObjects.xrange(key, start, end));
    }
    
    @Override
    public Response<List<StreamEntry>> xrange(final String key, final String start, final String end, final int count) {
        return this.appendCommand(this.commandObjects.xrange(key, start, end, count));
    }
    
    @Override
    public Response<List<StreamEntry>> xrevrange(final String key, final String end, final String start) {
        return this.appendCommand(this.commandObjects.xrevrange(key, end, start));
    }
    
    @Override
    public Response<List<StreamEntry>> xrevrange(final String key, final String end, final String start, final int count) {
        return this.appendCommand(this.commandObjects.xrevrange(key, end, start, count));
    }
    
    @Override
    public Response<Long> xack(final String key, final String group, final StreamEntryID... ids) {
        return this.appendCommand(this.commandObjects.xack(key, group, ids));
    }
    
    @Override
    public Response<String> xgroupCreate(final String key, final String groupName, final StreamEntryID id, final boolean makeStream) {
        return this.appendCommand(this.commandObjects.xgroupCreate(key, groupName, id, makeStream));
    }
    
    @Override
    public Response<String> xgroupSetID(final String key, final String groupName, final StreamEntryID id) {
        return this.appendCommand(this.commandObjects.xgroupSetID(key, groupName, id));
    }
    
    @Override
    public Response<Long> xgroupDestroy(final String key, final String groupName) {
        return this.appendCommand(this.commandObjects.xgroupDestroy(key, groupName));
    }
    
    @Override
    public Response<Boolean> xgroupCreateConsumer(final String key, final String groupName, final String consumerName) {
        return this.appendCommand(this.commandObjects.xgroupCreateConsumer(key, groupName, consumerName));
    }
    
    @Override
    public Response<Long> xgroupDelConsumer(final String key, final String groupName, final String consumerName) {
        return this.appendCommand(this.commandObjects.xgroupDelConsumer(key, groupName, consumerName));
    }
    
    @Override
    public Response<StreamPendingSummary> xpending(final String key, final String groupName) {
        return this.appendCommand(this.commandObjects.xpending(key, groupName));
    }
    
    @Override
    public Response<List<StreamPendingEntry>> xpending(final String key, final String groupName, final StreamEntryID start, final StreamEntryID end, final int count, final String consumerName) {
        return this.appendCommand(this.commandObjects.xpending(key, groupName, start, end, count, consumerName));
    }
    
    @Override
    public Response<List<StreamPendingEntry>> xpending(final String key, final String groupName, final XPendingParams params) {
        return this.appendCommand(this.commandObjects.xpending(key, groupName, params));
    }
    
    @Override
    public Response<Long> xdel(final String key, final StreamEntryID... ids) {
        return this.appendCommand(this.commandObjects.xdel(key, ids));
    }
    
    @Override
    public Response<Long> xtrim(final String key, final long maxLen, final boolean approximate) {
        return this.appendCommand(this.commandObjects.xtrim(key, maxLen, approximate));
    }
    
    @Override
    public Response<Long> xtrim(final String key, final XTrimParams params) {
        return this.appendCommand(this.commandObjects.xtrim(key, params));
    }
    
    @Override
    public Response<List<StreamEntry>> xclaim(final String key, final String group, final String consumerName, final long minIdleTime, final XClaimParams params, final StreamEntryID... ids) {
        return this.appendCommand(this.commandObjects.xclaim(key, group, consumerName, minIdleTime, params, ids));
    }
    
    @Override
    public Response<List<StreamEntryID>> xclaimJustId(final String key, final String group, final String consumerName, final long minIdleTime, final XClaimParams params, final StreamEntryID... ids) {
        return this.appendCommand(this.commandObjects.xclaimJustId(key, group, consumerName, minIdleTime, params, ids));
    }
    
    @Override
    public Response<Map.Entry<StreamEntryID, List<StreamEntry>>> xautoclaim(final String key, final String group, final String consumerName, final long minIdleTime, final StreamEntryID start, final XAutoClaimParams params) {
        return this.appendCommand(this.commandObjects.xautoclaim(key, group, consumerName, minIdleTime, start, params));
    }
    
    @Override
    public Response<Map.Entry<StreamEntryID, List<StreamEntryID>>> xautoclaimJustId(final String key, final String group, final String consumerName, final long minIdleTime, final StreamEntryID start, final XAutoClaimParams params) {
        return this.appendCommand(this.commandObjects.xautoclaimJustId(key, group, consumerName, minIdleTime, start, params));
    }
    
    @Override
    public Response<StreamInfo> xinfoStream(final String key) {
        return this.appendCommand(this.commandObjects.xinfoStream(key));
    }
    
    @Override
    public Response<StreamFullInfo> xinfoStreamFull(final String key) {
        return this.appendCommand(this.commandObjects.xinfoStreamFull(key));
    }
    
    @Override
    public Response<StreamFullInfo> xinfoStreamFull(final String key, final int count) {
        return this.appendCommand(this.commandObjects.xinfoStreamFull(key, count));
    }
    
    @Deprecated
    @Override
    public Response<List<StreamGroupInfo>> xinfoGroup(final String key) {
        return this.appendCommand(this.commandObjects.xinfoGroup(key));
    }
    
    @Override
    public Response<List<StreamGroupInfo>> xinfoGroups(final String key) {
        return this.appendCommand(this.commandObjects.xinfoGroups(key));
    }
    
    @Override
    public Response<List<StreamConsumersInfo>> xinfoConsumers(final String key, final String group) {
        return this.appendCommand(this.commandObjects.xinfoConsumers(key, group));
    }
    
    @Override
    public Response<List<Map.Entry<String, List<StreamEntry>>>> xread(final XReadParams xReadParams, final Map<String, StreamEntryID> streams) {
        return this.appendCommand(this.commandObjects.xread(xReadParams, streams));
    }
    
    @Override
    public Response<List<Map.Entry<String, List<StreamEntry>>>> xreadGroup(final String groupName, final String consumer, final XReadGroupParams xReadGroupParams, final Map<String, StreamEntryID> streams) {
        return this.appendCommand(this.commandObjects.xreadGroup(groupName, consumer, xReadGroupParams, streams));
    }
    
    @Override
    public Response<Object> eval(final String script) {
        return this.appendCommand(this.commandObjects.eval(script));
    }
    
    @Override
    public Response<Object> eval(final String script, final int keyCount, final String... params) {
        return this.appendCommand(this.commandObjects.eval(script, keyCount, params));
    }
    
    @Override
    public Response<Object> eval(final String script, final List<String> keys, final List<String> args) {
        return this.appendCommand(this.commandObjects.eval(script, keys, args));
    }
    
    @Override
    public Response<Object> evalReadonly(final String script, final List<String> keys, final List<String> args) {
        return this.appendCommand(this.commandObjects.evalReadonly(script, keys, args));
    }
    
    @Override
    public Response<Object> evalsha(final String sha1) {
        return this.appendCommand(this.commandObjects.evalsha(sha1));
    }
    
    @Override
    public Response<Object> evalsha(final String sha1, final int keyCount, final String... params) {
        return this.appendCommand(this.commandObjects.evalsha(sha1, keyCount, params));
    }
    
    @Override
    public Response<Object> evalsha(final String sha1, final List<String> keys, final List<String> args) {
        return this.appendCommand(this.commandObjects.evalsha(sha1, keys, args));
    }
    
    @Override
    public Response<Object> evalshaReadonly(final String sha1, final List<String> keys, final List<String> args) {
        return this.appendCommand(this.commandObjects.evalshaReadonly(sha1, keys, args));
    }
    
    @Override
    public Response<Long> waitReplicas(final String sampleKey, final int replicas, final long timeout) {
        return this.appendCommand(this.commandObjects.waitReplicas(sampleKey, replicas, timeout));
    }
    
    @Override
    public Response<Object> eval(final String script, final String sampleKey) {
        return this.appendCommand(this.commandObjects.eval(script, sampleKey));
    }
    
    @Override
    public Response<Object> evalsha(final String sha1, final String sampleKey) {
        return this.appendCommand(this.commandObjects.evalsha(sha1, sampleKey));
    }
    
    @Override
    public Response<List<Boolean>> scriptExists(final String sampleKey, final String... sha1) {
        return this.appendCommand(this.commandObjects.scriptExists(sampleKey, sha1));
    }
    
    @Override
    public Response<String> scriptLoad(final String script, final String sampleKey) {
        return this.appendCommand(this.commandObjects.scriptLoad(script, sampleKey));
    }
    
    @Override
    public Response<String> scriptFlush(final String sampleKey) {
        return this.appendCommand(this.commandObjects.scriptFlush(sampleKey));
    }
    
    @Override
    public Response<String> scriptFlush(final String sampleKey, final FlushMode flushMode) {
        return this.appendCommand(this.commandObjects.scriptFlush(sampleKey, flushMode));
    }
    
    @Override
    public Response<String> scriptKill(final String sampleKey) {
        return this.appendCommand(this.commandObjects.scriptKill(sampleKey));
    }
    
    @Override
    public Response<Object> fcall(final byte[] name, final List<byte[]> keys, final List<byte[]> args) {
        return this.appendCommand(this.commandObjects.fcall(name, keys, args));
    }
    
    @Override
    public Response<Object> fcall(final String name, final List<String> keys, final List<String> args) {
        return this.appendCommand(this.commandObjects.fcall(name, keys, args));
    }
    
    @Override
    public Response<Object> fcallReadonly(final byte[] name, final List<byte[]> keys, final List<byte[]> args) {
        return this.appendCommand(this.commandObjects.fcallReadonly(name, keys, args));
    }
    
    @Override
    public Response<Object> fcallReadonly(final String name, final List<String> keys, final List<String> args) {
        return this.appendCommand(this.commandObjects.fcallReadonly(name, keys, args));
    }
    
    @Override
    public Response<String> functionDelete(final byte[] libraryName) {
        return this.appendCommand(this.commandObjects.functionDelete(libraryName));
    }
    
    @Override
    public Response<String> functionDelete(final String libraryName) {
        return this.appendCommand(this.commandObjects.functionDelete(libraryName));
    }
    
    @Override
    public Response<byte[]> functionDump() {
        return this.appendCommand(this.commandObjects.functionDump());
    }
    
    @Override
    public Response<List<LibraryInfo>> functionList(final String libraryNamePattern) {
        return this.appendCommand(this.commandObjects.functionList(libraryNamePattern));
    }
    
    @Override
    public Response<List<LibraryInfo>> functionList() {
        return this.appendCommand(this.commandObjects.functionList());
    }
    
    @Override
    public Response<List<LibraryInfo>> functionListWithCode(final String libraryNamePattern) {
        return this.appendCommand(this.commandObjects.functionListWithCode(libraryNamePattern));
    }
    
    @Override
    public Response<List<LibraryInfo>> functionListWithCode() {
        return this.appendCommand(this.commandObjects.functionListWithCode());
    }
    
    @Override
    public Response<List<Object>> functionListBinary() {
        return this.appendCommand(this.commandObjects.functionListBinary());
    }
    
    @Override
    public Response<List<Object>> functionList(final byte[] libraryNamePattern) {
        return this.appendCommand(this.commandObjects.functionList(libraryNamePattern));
    }
    
    @Override
    public Response<List<Object>> functionListWithCodeBinary() {
        return this.appendCommand(this.commandObjects.functionListWithCodeBinary());
    }
    
    @Override
    public Response<List<Object>> functionListWithCode(final byte[] libraryNamePattern) {
        return this.appendCommand(this.commandObjects.functionListWithCode(libraryNamePattern));
    }
    
    @Override
    public Response<String> functionLoad(final byte[] functionCode) {
        return this.appendCommand(this.commandObjects.functionLoad(functionCode));
    }
    
    @Override
    public Response<String> functionLoad(final String functionCode) {
        return this.appendCommand(this.commandObjects.functionLoad(functionCode));
    }
    
    @Override
    public Response<String> functionLoadReplace(final byte[] functionCode) {
        return this.appendCommand(this.commandObjects.functionLoadReplace(functionCode));
    }
    
    @Override
    public Response<String> functionLoadReplace(final String functionCode) {
        return this.appendCommand(this.commandObjects.functionLoadReplace(functionCode));
    }
    
    @Override
    public Response<String> functionRestore(final byte[] serializedValue) {
        return this.appendCommand(this.commandObjects.functionRestore(serializedValue));
    }
    
    @Override
    public Response<String> functionRestore(final byte[] serializedValue, final FunctionRestorePolicy policy) {
        return this.appendCommand(this.commandObjects.functionRestore(serializedValue, policy));
    }
    
    @Override
    public Response<String> functionFlush() {
        return this.appendCommand(this.commandObjects.functionFlush());
    }
    
    @Override
    public Response<String> functionFlush(final FlushMode mode) {
        return this.appendCommand(this.commandObjects.functionFlush(mode));
    }
    
    @Override
    public Response<String> functionKill() {
        return this.appendCommand(this.commandObjects.functionKill());
    }
    
    @Override
    public Response<FunctionStats> functionStats() {
        return this.appendCommand(this.commandObjects.functionStats());
    }
    
    @Override
    public Response<Object> functionStatsBinary() {
        return this.appendCommand(this.commandObjects.functionStatsBinary());
    }
    
    public Response<Long> publish(final String channel, final String message) {
        return this.appendCommand(this.commandObjects.publish(channel, message));
    }
    
    public Response<LCSMatchResult> strAlgoLCSStrings(final String strA, final String strB, final StrAlgoLCSParams params) {
        return this.appendCommand(this.commandObjects.strAlgoLCSStrings(strA, strB, params));
    }
    
    @Override
    public Response<Long> geoadd(final byte[] key, final double longitude, final double latitude, final byte[] member) {
        return this.appendCommand(this.commandObjects.geoadd(key, longitude, latitude, member));
    }
    
    @Override
    public Response<Long> geoadd(final byte[] key, final Map<byte[], GeoCoordinate> memberCoordinateMap) {
        return this.appendCommand(this.commandObjects.geoadd(key, memberCoordinateMap));
    }
    
    @Override
    public Response<Long> geoadd(final byte[] key, final GeoAddParams params, final Map<byte[], GeoCoordinate> memberCoordinateMap) {
        return this.appendCommand(this.commandObjects.geoadd(key, params, memberCoordinateMap));
    }
    
    @Override
    public Response<Double> geodist(final byte[] key, final byte[] member1, final byte[] member2) {
        return this.appendCommand(this.commandObjects.geodist(key, member1, member2));
    }
    
    @Override
    public Response<Double> geodist(final byte[] key, final byte[] member1, final byte[] member2, final GeoUnit unit) {
        return this.appendCommand(this.commandObjects.geodist(key, member1, member2, unit));
    }
    
    @Override
    public Response<List<byte[]>> geohash(final byte[] key, final byte[]... members) {
        return this.appendCommand(this.commandObjects.geohash(key, members));
    }
    
    @Override
    public Response<List<GeoCoordinate>> geopos(final byte[] key, final byte[]... members) {
        return this.appendCommand(this.commandObjects.geopos(key, members));
    }
    
    @Override
    public Response<List<GeoRadiusResponse>> georadius(final byte[] key, final double longitude, final double latitude, final double radius, final GeoUnit unit) {
        return this.appendCommand(this.commandObjects.georadius(key, longitude, latitude, radius, unit));
    }
    
    @Override
    public Response<List<GeoRadiusResponse>> georadiusReadonly(final byte[] key, final double longitude, final double latitude, final double radius, final GeoUnit unit) {
        return this.appendCommand(this.commandObjects.georadiusReadonly(key, longitude, latitude, radius, unit));
    }
    
    @Override
    public Response<List<GeoRadiusResponse>> georadius(final byte[] key, final double longitude, final double latitude, final double radius, final GeoUnit unit, final GeoRadiusParam param) {
        return this.appendCommand(this.commandObjects.georadius(key, longitude, latitude, radius, unit, param));
    }
    
    @Override
    public Response<List<GeoRadiusResponse>> georadiusReadonly(final byte[] key, final double longitude, final double latitude, final double radius, final GeoUnit unit, final GeoRadiusParam param) {
        return this.appendCommand(this.commandObjects.georadiusReadonly(key, longitude, latitude, radius, unit, param));
    }
    
    @Override
    public Response<List<GeoRadiusResponse>> georadiusByMember(final byte[] key, final byte[] member, final double radius, final GeoUnit unit) {
        return this.appendCommand(this.commandObjects.georadiusByMember(key, member, radius, unit));
    }
    
    @Override
    public Response<List<GeoRadiusResponse>> georadiusByMemberReadonly(final byte[] key, final byte[] member, final double radius, final GeoUnit unit) {
        return this.appendCommand(this.commandObjects.georadiusByMemberReadonly(key, member, radius, unit));
    }
    
    @Override
    public Response<List<GeoRadiusResponse>> georadiusByMember(final byte[] key, final byte[] member, final double radius, final GeoUnit unit, final GeoRadiusParam param) {
        return this.appendCommand(this.commandObjects.georadiusByMember(key, member, radius, unit, param));
    }
    
    @Override
    public Response<List<GeoRadiusResponse>> georadiusByMemberReadonly(final byte[] key, final byte[] member, final double radius, final GeoUnit unit, final GeoRadiusParam param) {
        return this.appendCommand(this.commandObjects.georadiusByMemberReadonly(key, member, radius, unit, param));
    }
    
    @Override
    public Response<Long> georadiusStore(final byte[] key, final double longitude, final double latitude, final double radius, final GeoUnit unit, final GeoRadiusParam param, final GeoRadiusStoreParam storeParam) {
        return this.appendCommand(this.commandObjects.georadiusStore(key, longitude, latitude, radius, unit, param, storeParam));
    }
    
    @Override
    public Response<Long> georadiusByMemberStore(final byte[] key, final byte[] member, final double radius, final GeoUnit unit, final GeoRadiusParam param, final GeoRadiusStoreParam storeParam) {
        return this.appendCommand(this.commandObjects.georadiusByMemberStore(key, member, radius, unit, param, storeParam));
    }
    
    @Override
    public Response<List<GeoRadiusResponse>> geosearch(final byte[] key, final byte[] member, final double radius, final GeoUnit unit) {
        return this.appendCommand(this.commandObjects.geosearch(key, member, radius, unit));
    }
    
    @Override
    public Response<List<GeoRadiusResponse>> geosearch(final byte[] key, final GeoCoordinate coord, final double radius, final GeoUnit unit) {
        return this.appendCommand(this.commandObjects.geosearch(key, coord, radius, unit));
    }
    
    @Override
    public Response<List<GeoRadiusResponse>> geosearch(final byte[] key, final byte[] member, final double width, final double height, final GeoUnit unit) {
        return this.appendCommand(this.commandObjects.geosearch(key, member, width, height, unit));
    }
    
    @Override
    public Response<List<GeoRadiusResponse>> geosearch(final byte[] key, final GeoCoordinate coord, final double width, final double height, final GeoUnit unit) {
        return this.appendCommand(this.commandObjects.geosearch(key, coord, width, height, unit));
    }
    
    @Override
    public Response<List<GeoRadiusResponse>> geosearch(final byte[] key, final GeoSearchParam params) {
        return this.appendCommand(this.commandObjects.geosearch(key, params));
    }
    
    @Override
    public Response<Long> geosearchStore(final byte[] dest, final byte[] src, final byte[] member, final double radius, final GeoUnit unit) {
        return this.appendCommand(this.commandObjects.geosearchStore(dest, src, member, radius, unit));
    }
    
    @Override
    public Response<Long> geosearchStore(final byte[] dest, final byte[] src, final GeoCoordinate coord, final double radius, final GeoUnit unit) {
        return this.appendCommand(this.commandObjects.geosearchStore(dest, src, coord, radius, unit));
    }
    
    @Override
    public Response<Long> geosearchStore(final byte[] dest, final byte[] src, final byte[] member, final double width, final double height, final GeoUnit unit) {
        return this.appendCommand(this.commandObjects.geosearchStore(dest, src, member, width, height, unit));
    }
    
    @Override
    public Response<Long> geosearchStore(final byte[] dest, final byte[] src, final GeoCoordinate coord, final double width, final double height, final GeoUnit unit) {
        return this.appendCommand(this.commandObjects.geosearchStore(dest, src, coord, width, height, unit));
    }
    
    @Override
    public Response<Long> geosearchStore(final byte[] dest, final byte[] src, final GeoSearchParam params) {
        return this.appendCommand(this.commandObjects.geosearchStore(dest, src, params));
    }
    
    @Override
    public Response<Long> geosearchStoreStoreDist(final byte[] dest, final byte[] src, final GeoSearchParam params) {
        return this.appendCommand(this.commandObjects.geosearchStoreStoreDist(dest, src, params));
    }
    
    @Override
    public Response<Long> hset(final byte[] key, final byte[] field, final byte[] value) {
        return this.appendCommand(this.commandObjects.hset(key, field, value));
    }
    
    @Override
    public Response<Long> hset(final byte[] key, final Map<byte[], byte[]> hash) {
        return this.appendCommand(this.commandObjects.hset(key, hash));
    }
    
    @Override
    public Response<byte[]> hget(final byte[] key, final byte[] field) {
        return this.appendCommand(this.commandObjects.hget(key, field));
    }
    
    @Override
    public Response<Long> hsetnx(final byte[] key, final byte[] field, final byte[] value) {
        return this.appendCommand(this.commandObjects.hsetnx(key, field, value));
    }
    
    @Override
    public Response<String> hmset(final byte[] key, final Map<byte[], byte[]> hash) {
        return this.appendCommand(this.commandObjects.hmset(key, hash));
    }
    
    @Override
    public Response<List<byte[]>> hmget(final byte[] key, final byte[]... fields) {
        return this.appendCommand(this.commandObjects.hmget(key, fields));
    }
    
    @Override
    public Response<Long> hincrBy(final byte[] key, final byte[] field, final long value) {
        return this.appendCommand(this.commandObjects.hincrBy(key, field, value));
    }
    
    @Override
    public Response<Double> hincrByFloat(final byte[] key, final byte[] field, final double value) {
        return this.appendCommand(this.commandObjects.hincrByFloat(key, field, value));
    }
    
    @Override
    public Response<Boolean> hexists(final byte[] key, final byte[] field) {
        return this.appendCommand(this.commandObjects.hexists(key, field));
    }
    
    @Override
    public Response<Long> hdel(final byte[] key, final byte[]... field) {
        return this.appendCommand(this.commandObjects.hdel(key, field));
    }
    
    @Override
    public Response<Long> hlen(final byte[] key) {
        return this.appendCommand(this.commandObjects.hlen(key));
    }
    
    @Override
    public Response<Set<byte[]>> hkeys(final byte[] key) {
        return this.appendCommand(this.commandObjects.hkeys(key));
    }
    
    @Override
    public Response<List<byte[]>> hvals(final byte[] key) {
        return this.appendCommand(this.commandObjects.hvals(key));
    }
    
    @Override
    public Response<Map<byte[], byte[]>> hgetAll(final byte[] key) {
        return this.appendCommand(this.commandObjects.hgetAll(key));
    }
    
    @Override
    public Response<byte[]> hrandfield(final byte[] key) {
        return this.appendCommand(this.commandObjects.hrandfield(key));
    }
    
    @Override
    public Response<List<byte[]>> hrandfield(final byte[] key, final long count) {
        return this.appendCommand(this.commandObjects.hrandfield(key, count));
    }
    
    @Override
    public Response<Map<byte[], byte[]>> hrandfieldWithValues(final byte[] key, final long count) {
        return this.appendCommand(this.commandObjects.hrandfieldWithValues(key, count));
    }
    
    @Override
    public Response<ScanResult<Map.Entry<byte[], byte[]>>> hscan(final byte[] key, final byte[] cursor, final ScanParams params) {
        return this.appendCommand(this.commandObjects.hscan(key, cursor, params));
    }
    
    @Override
    public Response<Long> hstrlen(final byte[] key, final byte[] field) {
        return this.appendCommand(this.commandObjects.hstrlen(key, field));
    }
    
    @Override
    public Response<Long> pfadd(final byte[] key, final byte[]... elements) {
        return this.appendCommand(this.commandObjects.pfadd(key, elements));
    }
    
    @Override
    public Response<String> pfmerge(final byte[] destkey, final byte[]... sourcekeys) {
        return this.appendCommand(this.commandObjects.pfmerge(destkey, sourcekeys));
    }
    
    @Override
    public Response<Long> pfcount(final byte[] key) {
        return this.appendCommand(this.commandObjects.pfcount(key));
    }
    
    @Override
    public Response<Long> pfcount(final byte[]... keys) {
        return this.appendCommand(this.commandObjects.pfcount(keys));
    }
    
    @Override
    public Response<Boolean> exists(final byte[] key) {
        return this.appendCommand(this.commandObjects.exists(key));
    }
    
    @Override
    public Response<Long> exists(final byte[]... keys) {
        return this.appendCommand(this.commandObjects.exists(keys));
    }
    
    @Override
    public Response<Long> persist(final byte[] key) {
        return this.appendCommand(this.commandObjects.persist(key));
    }
    
    @Override
    public Response<String> type(final byte[] key) {
        return this.appendCommand(this.commandObjects.type(key));
    }
    
    @Override
    public Response<byte[]> dump(final byte[] key) {
        return this.appendCommand(this.commandObjects.dump(key));
    }
    
    @Override
    public Response<String> restore(final byte[] key, final long ttl, final byte[] serializedValue) {
        return this.appendCommand(this.commandObjects.restore(key, ttl, serializedValue));
    }
    
    @Override
    public Response<String> restore(final byte[] key, final long ttl, final byte[] serializedValue, final RestoreParams params) {
        return this.appendCommand(this.commandObjects.restore(key, ttl, serializedValue, params));
    }
    
    @Override
    public Response<Long> expire(final byte[] key, final long seconds) {
        return this.appendCommand(this.commandObjects.expire(key, seconds));
    }
    
    @Override
    public Response<Long> expire(final byte[] key, final long seconds, final ExpiryOption expiryOption) {
        return this.appendCommand(this.commandObjects.expire(key, seconds, expiryOption));
    }
    
    @Override
    public Response<Long> pexpire(final byte[] key, final long milliseconds) {
        return this.appendCommand(this.commandObjects.pexpire(key, milliseconds));
    }
    
    @Override
    public Response<Long> pexpire(final byte[] key, final long milliseconds, final ExpiryOption expiryOption) {
        return this.appendCommand(this.commandObjects.pexpire(key, milliseconds, expiryOption));
    }
    
    @Override
    public Response<Long> expireTime(final byte[] key) {
        return this.appendCommand(this.commandObjects.expireTime(key));
    }
    
    @Override
    public Response<Long> pexpireTime(final byte[] key) {
        return this.appendCommand(this.commandObjects.pexpireTime(key));
    }
    
    @Override
    public Response<Long> expireAt(final byte[] key, final long unixTime) {
        return this.appendCommand(this.commandObjects.expireAt(key, unixTime));
    }
    
    @Override
    public Response<Long> expireAt(final byte[] key, final long unixTime, final ExpiryOption expiryOption) {
        return this.appendCommand(this.commandObjects.expireAt(key, unixTime));
    }
    
    @Override
    public Response<Long> pexpireAt(final byte[] key, final long millisecondsTimestamp) {
        return this.appendCommand(this.commandObjects.pexpireAt(key, millisecondsTimestamp));
    }
    
    @Override
    public Response<Long> pexpireAt(final byte[] key, final long millisecondsTimestamp, final ExpiryOption expiryOption) {
        return this.appendCommand(this.commandObjects.pexpireAt(key, millisecondsTimestamp, expiryOption));
    }
    
    @Override
    public Response<Long> ttl(final byte[] key) {
        return this.appendCommand(this.commandObjects.ttl(key));
    }
    
    @Override
    public Response<Long> pttl(final byte[] key) {
        return this.appendCommand(this.commandObjects.pttl(key));
    }
    
    @Override
    public Response<Long> touch(final byte[] key) {
        return this.appendCommand(this.commandObjects.touch(key));
    }
    
    @Override
    public Response<Long> touch(final byte[]... keys) {
        return this.appendCommand(this.commandObjects.touch(keys));
    }
    
    @Override
    public Response<List<byte[]>> sort(final byte[] key) {
        return this.appendCommand(this.commandObjects.sort(key));
    }
    
    @Override
    public Response<List<byte[]>> sort(final byte[] key, final SortingParams sortingParams) {
        return this.appendCommand(this.commandObjects.sort(key, sortingParams));
    }
    
    @Override
    public Response<List<byte[]>> sortReadonly(final byte[] key, final SortingParams sortingParams) {
        return this.appendCommand(this.commandObjects.sortReadonly(key, sortingParams));
    }
    
    @Override
    public Response<Long> del(final byte[] key) {
        return this.appendCommand(this.commandObjects.del(key));
    }
    
    @Override
    public Response<Long> del(final byte[]... keys) {
        return this.appendCommand(this.commandObjects.del(keys));
    }
    
    @Override
    public Response<Long> unlink(final byte[] key) {
        return this.appendCommand(this.commandObjects.unlink(key));
    }
    
    @Override
    public Response<Long> unlink(final byte[]... keys) {
        return this.appendCommand(this.commandObjects.unlink(keys));
    }
    
    @Override
    public Response<Boolean> copy(final byte[] srcKey, final byte[] dstKey, final boolean replace) {
        return this.appendCommand(this.commandObjects.copy(srcKey, dstKey, replace));
    }
    
    @Override
    public Response<String> rename(final byte[] oldkey, final byte[] newkey) {
        return this.appendCommand(this.commandObjects.rename(oldkey, newkey));
    }
    
    @Override
    public Response<Long> renamenx(final byte[] oldkey, final byte[] newkey) {
        return this.appendCommand(this.commandObjects.renamenx(oldkey, newkey));
    }
    
    @Override
    public Response<Long> sort(final byte[] key, final SortingParams sortingParams, final byte[] dstkey) {
        return this.appendCommand(this.commandObjects.sort(key, sortingParams, dstkey));
    }
    
    @Override
    public Response<Long> sort(final byte[] key, final byte[] dstkey) {
        return this.appendCommand(this.commandObjects.sort(key, dstkey));
    }
    
    @Override
    public Response<Long> memoryUsage(final byte[] key) {
        return this.appendCommand(this.commandObjects.memoryUsage(key));
    }
    
    @Override
    public Response<Long> memoryUsage(final byte[] key, final int samples) {
        return this.appendCommand(this.commandObjects.memoryUsage(key, samples));
    }
    
    @Override
    public Response<Long> objectRefcount(final byte[] key) {
        return this.appendCommand(this.commandObjects.objectRefcount(key));
    }
    
    @Override
    public Response<byte[]> objectEncoding(final byte[] key) {
        return this.appendCommand(this.commandObjects.objectEncoding(key));
    }
    
    @Override
    public Response<Long> objectIdletime(final byte[] key) {
        return this.appendCommand(this.commandObjects.objectIdletime(key));
    }
    
    @Override
    public Response<Long> objectFreq(final byte[] key) {
        return this.appendCommand(this.commandObjects.objectFreq(key));
    }
    
    @Override
    public Response<String> migrate(final String host, final int port, final byte[] key, final int timeout) {
        return this.appendCommand(this.commandObjects.migrate(host, port, key, timeout));
    }
    
    @Override
    public Response<String> migrate(final String host, final int port, final int timeout, final MigrateParams params, final byte[]... keys) {
        return this.appendCommand(this.commandObjects.migrate(host, port, timeout, params, keys));
    }
    
    @Override
    public Response<Set<byte[]>> keys(final byte[] pattern) {
        return this.appendCommand(this.commandObjects.keys(pattern));
    }
    
    @Override
    public Response<ScanResult<byte[]>> scan(final byte[] cursor) {
        return this.appendCommand(this.commandObjects.scan(cursor));
    }
    
    @Override
    public Response<ScanResult<byte[]>> scan(final byte[] cursor, final ScanParams params) {
        return this.appendCommand(this.commandObjects.scan(cursor, params));
    }
    
    @Override
    public Response<ScanResult<byte[]>> scan(final byte[] cursor, final ScanParams params, final byte[] type) {
        return this.appendCommand(this.commandObjects.scan(cursor, params, type));
    }
    
    @Override
    public Response<byte[]> randomBinaryKey() {
        return this.appendCommand(this.commandObjects.randomBinaryKey());
    }
    
    @Override
    public Response<Long> rpush(final byte[] key, final byte[]... args) {
        return this.appendCommand(this.commandObjects.rpush(key, args));
    }
    
    @Override
    public Response<Long> lpush(final byte[] key, final byte[]... args) {
        return this.appendCommand(this.commandObjects.lpush(key, args));
    }
    
    @Override
    public Response<Long> llen(final byte[] key) {
        return this.appendCommand(this.commandObjects.llen(key));
    }
    
    @Override
    public Response<List<byte[]>> lrange(final byte[] key, final long start, final long stop) {
        return this.appendCommand(this.commandObjects.lrange(key, start, stop));
    }
    
    @Override
    public Response<String> ltrim(final byte[] key, final long start, final long stop) {
        return this.appendCommand(this.commandObjects.ltrim(key, start, stop));
    }
    
    @Override
    public Response<byte[]> lindex(final byte[] key, final long index) {
        return this.appendCommand(this.commandObjects.lindex(key, index));
    }
    
    @Override
    public Response<String> lset(final byte[] key, final long index, final byte[] value) {
        return this.appendCommand(this.commandObjects.lset(key, index, value));
    }
    
    @Override
    public Response<Long> lrem(final byte[] key, final long count, final byte[] value) {
        return this.appendCommand(this.commandObjects.lrem(key, count, value));
    }
    
    @Override
    public Response<byte[]> lpop(final byte[] key) {
        return this.appendCommand(this.commandObjects.lpop(key));
    }
    
    @Override
    public Response<List<byte[]>> lpop(final byte[] key, final int count) {
        return this.appendCommand(this.commandObjects.lpop(key, count));
    }
    
    @Override
    public Response<Long> lpos(final byte[] key, final byte[] element) {
        return this.appendCommand(this.commandObjects.lpos(key, element));
    }
    
    @Override
    public Response<Long> lpos(final byte[] key, final byte[] element, final LPosParams params) {
        return this.appendCommand(this.commandObjects.lpos(key, element, params));
    }
    
    @Override
    public Response<List<Long>> lpos(final byte[] key, final byte[] element, final LPosParams params, final long count) {
        return this.appendCommand(this.commandObjects.lpos(key, element, params, count));
    }
    
    @Override
    public Response<byte[]> rpop(final byte[] key) {
        return this.appendCommand(this.commandObjects.rpop(key));
    }
    
    @Override
    public Response<List<byte[]>> rpop(final byte[] key, final int count) {
        return this.appendCommand(this.commandObjects.rpop(key, count));
    }
    
    @Override
    public Response<Long> linsert(final byte[] key, final ListPosition where, final byte[] pivot, final byte[] value) {
        return this.appendCommand(this.commandObjects.linsert(key, where, pivot, value));
    }
    
    @Override
    public Response<Long> lpushx(final byte[] key, final byte[]... args) {
        return this.appendCommand(this.commandObjects.lpushx(key, args));
    }
    
    @Override
    public Response<Long> rpushx(final byte[] key, final byte[]... args) {
        return this.appendCommand(this.commandObjects.rpushx(key, args));
    }
    
    @Override
    public Response<List<byte[]>> blpop(final int timeout, final byte[]... keys) {
        return this.appendCommand(this.commandObjects.blpop(timeout, keys));
    }
    
    @Override
    public Response<List<byte[]>> blpop(final double timeout, final byte[]... keys) {
        return this.appendCommand(this.commandObjects.blpop(timeout, keys));
    }
    
    @Override
    public Response<List<byte[]>> brpop(final int timeout, final byte[]... keys) {
        return this.appendCommand(this.commandObjects.brpop(timeout, keys));
    }
    
    @Override
    public Response<List<byte[]>> brpop(final double timeout, final byte[]... keys) {
        return this.appendCommand(this.commandObjects.brpop(timeout, keys));
    }
    
    @Override
    public Response<byte[]> rpoplpush(final byte[] srckey, final byte[] dstkey) {
        return this.appendCommand(this.commandObjects.rpoplpush(srckey, dstkey));
    }
    
    @Override
    public Response<byte[]> brpoplpush(final byte[] source, final byte[] destination, final int timeout) {
        return this.appendCommand(this.commandObjects.brpoplpush(source, destination, timeout));
    }
    
    @Override
    public Response<byte[]> lmove(final byte[] srcKey, final byte[] dstKey, final ListDirection from, final ListDirection to) {
        return this.appendCommand(this.commandObjects.lmove(srcKey, dstKey, from, to));
    }
    
    @Override
    public Response<byte[]> blmove(final byte[] srcKey, final byte[] dstKey, final ListDirection from, final ListDirection to, final double timeout) {
        return this.appendCommand(this.commandObjects.blmove(srcKey, dstKey, from, to, timeout));
    }
    
    @Override
    public Response<KeyValue<byte[], List<byte[]>>> lmpop(final ListDirection direction, final byte[]... keys) {
        return this.appendCommand(this.commandObjects.lmpop(direction, keys));
    }
    
    @Override
    public Response<KeyValue<byte[], List<byte[]>>> lmpop(final ListDirection direction, final int count, final byte[]... keys) {
        return this.appendCommand(this.commandObjects.lmpop(direction, count, keys));
    }
    
    @Override
    public Response<KeyValue<byte[], List<byte[]>>> blmpop(final long timeout, final ListDirection direction, final byte[]... keys) {
        return this.appendCommand(this.commandObjects.blmpop(timeout, direction, keys));
    }
    
    @Override
    public Response<KeyValue<byte[], List<byte[]>>> blmpop(final long timeout, final ListDirection direction, final int count, final byte[]... keys) {
        return this.appendCommand(this.commandObjects.blmpop(timeout, direction, count, keys));
    }
    
    public Response<Long> publish(final byte[] channel, final byte[] message) {
        return this.appendCommand(this.commandObjects.publish(channel, message));
    }
    
    public Response<LCSMatchResult> strAlgoLCSStrings(final byte[] strA, final byte[] strB, final StrAlgoLCSParams params) {
        return this.appendCommand(this.commandObjects.strAlgoLCSStrings(strA, strB, params));
    }
    
    @Override
    public Response<Long> waitReplicas(final byte[] sampleKey, final int replicas, final long timeout) {
        return this.appendCommand(this.commandObjects.waitReplicas(sampleKey, replicas, timeout));
    }
    
    @Override
    public Response<Object> eval(final byte[] script, final byte[] sampleKey) {
        return this.appendCommand(this.commandObjects.eval(script, sampleKey));
    }
    
    @Override
    public Response<Object> evalsha(final byte[] sha1, final byte[] sampleKey) {
        return this.appendCommand(this.commandObjects.evalsha(sha1, sampleKey));
    }
    
    @Override
    public Response<List<Boolean>> scriptExists(final byte[] sampleKey, final byte[]... sha1s) {
        return this.appendCommand(this.commandObjects.scriptExists(sampleKey, sha1s));
    }
    
    @Override
    public Response<byte[]> scriptLoad(final byte[] script, final byte[] sampleKey) {
        return this.appendCommand(this.commandObjects.scriptLoad(script, sampleKey));
    }
    
    @Override
    public Response<String> scriptFlush(final byte[] sampleKey) {
        return this.appendCommand(this.commandObjects.scriptFlush(sampleKey));
    }
    
    @Override
    public Response<String> scriptFlush(final byte[] sampleKey, final FlushMode flushMode) {
        return this.appendCommand(this.commandObjects.scriptFlush(sampleKey, flushMode));
    }
    
    @Override
    public Response<String> scriptKill(final byte[] sampleKey) {
        return this.appendCommand(this.commandObjects.scriptKill(sampleKey));
    }
    
    @Override
    public Response<Object> eval(final byte[] script) {
        return this.appendCommand(this.commandObjects.eval(script));
    }
    
    @Override
    public Response<Object> eval(final byte[] script, final int keyCount, final byte[]... params) {
        return this.appendCommand(this.commandObjects.eval(script, keyCount, params));
    }
    
    @Override
    public Response<Object> eval(final byte[] script, final List<byte[]> keys, final List<byte[]> args) {
        return this.appendCommand(this.commandObjects.eval(script, keys, args));
    }
    
    @Override
    public Response<Object> evalReadonly(final byte[] script, final List<byte[]> keys, final List<byte[]> args) {
        return this.appendCommand(this.commandObjects.evalReadonly(script, keys, args));
    }
    
    @Override
    public Response<Object> evalsha(final byte[] sha1) {
        return this.appendCommand(this.commandObjects.evalsha(sha1));
    }
    
    @Override
    public Response<Object> evalsha(final byte[] sha1, final int keyCount, final byte[]... params) {
        return this.appendCommand(this.commandObjects.evalsha(sha1, keyCount, params));
    }
    
    @Override
    public Response<Object> evalsha(final byte[] sha1, final List<byte[]> keys, final List<byte[]> args) {
        return this.appendCommand(this.commandObjects.evalsha(sha1, keys, args));
    }
    
    @Override
    public Response<Object> evalshaReadonly(final byte[] sha1, final List<byte[]> keys, final List<byte[]> args) {
        return this.appendCommand(this.commandObjects.evalshaReadonly(sha1, keys, args));
    }
    
    @Override
    public Response<Long> sadd(final byte[] key, final byte[]... members) {
        return this.appendCommand(this.commandObjects.sadd(key, members));
    }
    
    @Override
    public Response<Set<byte[]>> smembers(final byte[] key) {
        return this.appendCommand(this.commandObjects.smembers(key));
    }
    
    @Override
    public Response<Long> srem(final byte[] key, final byte[]... members) {
        return this.appendCommand(this.commandObjects.srem(key, members));
    }
    
    @Override
    public Response<byte[]> spop(final byte[] key) {
        return this.appendCommand(this.commandObjects.spop(key));
    }
    
    @Override
    public Response<Set<byte[]>> spop(final byte[] key, final long count) {
        return this.appendCommand(this.commandObjects.spop(key, count));
    }
    
    @Override
    public Response<Long> scard(final byte[] key) {
        return this.appendCommand(this.commandObjects.scard(key));
    }
    
    @Override
    public Response<Boolean> sismember(final byte[] key, final byte[] member) {
        return this.appendCommand(this.commandObjects.sismember(key, member));
    }
    
    @Override
    public Response<List<Boolean>> smismember(final byte[] key, final byte[]... members) {
        return this.appendCommand(this.commandObjects.smismember(key, members));
    }
    
    @Override
    public Response<byte[]> srandmember(final byte[] key) {
        return this.appendCommand(this.commandObjects.srandmember(key));
    }
    
    @Override
    public Response<List<byte[]>> srandmember(final byte[] key, final int count) {
        return this.appendCommand(this.commandObjects.srandmember(key, count));
    }
    
    @Override
    public Response<ScanResult<byte[]>> sscan(final byte[] key, final byte[] cursor, final ScanParams params) {
        return this.appendCommand(this.commandObjects.sscan(key, cursor, params));
    }
    
    @Override
    public Response<Set<byte[]>> sdiff(final byte[]... keys) {
        return this.appendCommand(this.commandObjects.sdiff(keys));
    }
    
    @Override
    public Response<Long> sdiffstore(final byte[] dstkey, final byte[]... keys) {
        return this.appendCommand(this.commandObjects.sdiffstore(dstkey, keys));
    }
    
    @Override
    public Response<Set<byte[]>> sinter(final byte[]... keys) {
        return this.appendCommand(this.commandObjects.sinter(keys));
    }
    
    @Override
    public Response<Long> sinterstore(final byte[] dstkey, final byte[]... keys) {
        return this.appendCommand(this.commandObjects.sinterstore(dstkey, keys));
    }
    
    @Override
    public Response<Long> sintercard(final byte[]... keys) {
        return this.appendCommand(this.commandObjects.sintercard(keys));
    }
    
    @Override
    public Response<Long> sintercard(final int limit, final byte[]... keys) {
        return this.appendCommand(this.commandObjects.sintercard(limit, keys));
    }
    
    @Override
    public Response<Set<byte[]>> sunion(final byte[]... keys) {
        return this.appendCommand(this.commandObjects.sunion(keys));
    }
    
    @Override
    public Response<Long> sunionstore(final byte[] dstkey, final byte[]... keys) {
        return this.appendCommand(this.commandObjects.sunionstore(dstkey, keys));
    }
    
    @Override
    public Response<Long> smove(final byte[] srckey, final byte[] dstkey, final byte[] member) {
        return this.appendCommand(this.commandObjects.smove(srckey, dstkey, member));
    }
    
    @Override
    public Response<Long> zadd(final byte[] key, final double score, final byte[] member) {
        return this.appendCommand(this.commandObjects.zadd(key, score, member));
    }
    
    @Override
    public Response<Long> zadd(final byte[] key, final double score, final byte[] member, final ZAddParams params) {
        return this.appendCommand(this.commandObjects.zadd(key, score, member, params));
    }
    
    @Override
    public Response<Long> zadd(final byte[] key, final Map<byte[], Double> scoreMembers) {
        return this.appendCommand(this.commandObjects.zadd(key, scoreMembers));
    }
    
    @Override
    public Response<Long> zadd(final byte[] key, final Map<byte[], Double> scoreMembers, final ZAddParams params) {
        return this.appendCommand(this.commandObjects.zadd(key, scoreMembers, params));
    }
    
    @Override
    public Response<Double> zaddIncr(final byte[] key, final double score, final byte[] member, final ZAddParams params) {
        return this.appendCommand(this.commandObjects.zaddIncr(key, score, member, params));
    }
    
    @Override
    public Response<Long> zrem(final byte[] key, final byte[]... members) {
        return this.appendCommand(this.commandObjects.zrem(key, members));
    }
    
    @Override
    public Response<Double> zincrby(final byte[] key, final double increment, final byte[] member) {
        return this.appendCommand(this.commandObjects.zincrby(key, increment, member));
    }
    
    @Override
    public Response<Double> zincrby(final byte[] key, final double increment, final byte[] member, final ZIncrByParams params) {
        return this.appendCommand(this.commandObjects.zincrby(key, increment, member, params));
    }
    
    @Override
    public Response<Long> zrank(final byte[] key, final byte[] member) {
        return this.appendCommand(this.commandObjects.zrank(key, member));
    }
    
    @Override
    public Response<Long> zrevrank(final byte[] key, final byte[] member) {
        return this.appendCommand(this.commandObjects.zrevrank(key, member));
    }
    
    @Override
    public Response<List<byte[]>> zrange(final byte[] key, final long start, final long stop) {
        return this.appendCommand(this.commandObjects.zrange(key, start, stop));
    }
    
    @Override
    public Response<List<byte[]>> zrevrange(final byte[] key, final long start, final long stop) {
        return this.appendCommand(this.commandObjects.zrevrange(key, start, stop));
    }
    
    @Override
    public Response<List<Tuple>> zrangeWithScores(final byte[] key, final long start, final long stop) {
        return this.appendCommand(this.commandObjects.zrangeWithScores(key, start, stop));
    }
    
    @Override
    public Response<List<Tuple>> zrevrangeWithScores(final byte[] key, final long start, final long stop) {
        return this.appendCommand(this.commandObjects.zrevrangeWithScores(key, start, stop));
    }
    
    @Override
    public Response<byte[]> zrandmember(final byte[] key) {
        return this.appendCommand(this.commandObjects.zrandmember(key));
    }
    
    @Override
    public Response<List<byte[]>> zrandmember(final byte[] key, final long count) {
        return this.appendCommand(this.commandObjects.zrandmember(key, count));
    }
    
    @Override
    public Response<List<Tuple>> zrandmemberWithScores(final byte[] key, final long count) {
        return this.appendCommand(this.commandObjects.zrandmemberWithScores(key, count));
    }
    
    @Override
    public Response<Long> zcard(final byte[] key) {
        return this.appendCommand(this.commandObjects.zcard(key));
    }
    
    @Override
    public Response<Double> zscore(final byte[] key, final byte[] member) {
        return this.appendCommand(this.commandObjects.zscore(key, member));
    }
    
    @Override
    public Response<List<Double>> zmscore(final byte[] key, final byte[]... members) {
        return this.appendCommand(this.commandObjects.zmscore(key, members));
    }
    
    @Override
    public Response<Tuple> zpopmax(final byte[] key) {
        return this.appendCommand(this.commandObjects.zpopmax(key));
    }
    
    @Override
    public Response<List<Tuple>> zpopmax(final byte[] key, final int count) {
        return this.appendCommand(this.commandObjects.zpopmax(key, count));
    }
    
    @Override
    public Response<Tuple> zpopmin(final byte[] key) {
        return this.appendCommand(this.commandObjects.zpopmin(key));
    }
    
    @Override
    public Response<List<Tuple>> zpopmin(final byte[] key, final int count) {
        return this.appendCommand(this.commandObjects.zpopmin(key, count));
    }
    
    @Override
    public Response<Long> zcount(final byte[] key, final double min, final double max) {
        return this.appendCommand(this.commandObjects.zcount(key, min, max));
    }
    
    @Override
    public Response<Long> zcount(final byte[] key, final byte[] min, final byte[] max) {
        return this.appendCommand(this.commandObjects.zcount(key, min, max));
    }
    
    @Override
    public Response<List<byte[]>> zrangeByScore(final byte[] key, final double min, final double max) {
        return this.appendCommand(this.commandObjects.zrangeByScore(key, min, max));
    }
    
    @Override
    public Response<List<byte[]>> zrangeByScore(final byte[] key, final byte[] min, final byte[] max) {
        return this.appendCommand(this.commandObjects.zrangeByScore(key, min, max));
    }
    
    @Override
    public Response<List<byte[]>> zrevrangeByScore(final byte[] key, final double max, final double min) {
        return this.appendCommand(this.commandObjects.zrevrangeByScore(key, max, min));
    }
    
    @Override
    public Response<List<byte[]>> zrangeByScore(final byte[] key, final double min, final double max, final int offset, final int count) {
        return this.appendCommand(this.commandObjects.zrangeByScore(key, min, max, offset, count));
    }
    
    @Override
    public Response<List<byte[]>> zrevrangeByScore(final byte[] key, final byte[] max, final byte[] min) {
        return this.appendCommand(this.commandObjects.zrevrangeByScore(key, max, min));
    }
    
    @Override
    public Response<List<byte[]>> zrangeByScore(final byte[] key, final byte[] min, final byte[] max, final int offset, final int count) {
        return this.appendCommand(this.commandObjects.zrangeByScore(key, min, max, offset, count));
    }
    
    @Override
    public Response<List<byte[]>> zrevrangeByScore(final byte[] key, final double max, final double min, final int offset, final int count) {
        return this.appendCommand(this.commandObjects.zrevrangeByScore(key, max, min, offset, count));
    }
    
    @Override
    public Response<List<Tuple>> zrangeByScoreWithScores(final byte[] key, final double min, final double max) {
        return this.appendCommand(this.commandObjects.zrangeByScoreWithScores(key, min, max));
    }
    
    @Override
    public Response<List<Tuple>> zrevrangeByScoreWithScores(final byte[] key, final double max, final double min) {
        return this.appendCommand(this.commandObjects.zrevrangeByScoreWithScores(key, max, min));
    }
    
    @Override
    public Response<List<Tuple>> zrangeByScoreWithScores(final byte[] key, final double min, final double max, final int offset, final int count) {
        return this.appendCommand(this.commandObjects.zrangeByScoreWithScores(key, min, max, offset, count));
    }
    
    @Override
    public Response<List<byte[]>> zrevrangeByScore(final byte[] key, final byte[] max, final byte[] min, final int offset, final int count) {
        return this.appendCommand(this.commandObjects.zrevrangeByScore(key, max, min, offset, count));
    }
    
    @Override
    public Response<List<Tuple>> zrangeByScoreWithScores(final byte[] key, final byte[] min, final byte[] max) {
        return this.appendCommand(this.commandObjects.zrangeByScoreWithScores(key, min, max));
    }
    
    @Override
    public Response<List<Tuple>> zrevrangeByScoreWithScores(final byte[] key, final byte[] max, final byte[] min) {
        return this.appendCommand(this.commandObjects.zrevrangeByScoreWithScores(key, max, min));
    }
    
    @Override
    public Response<List<Tuple>> zrangeByScoreWithScores(final byte[] key, final byte[] min, final byte[] max, final int offset, final int count) {
        return this.appendCommand(this.commandObjects.zrangeByScoreWithScores(key, min, max, offset, count));
    }
    
    @Override
    public Response<List<Tuple>> zrevrangeByScoreWithScores(final byte[] key, final double max, final double min, final int offset, final int count) {
        return this.appendCommand(this.commandObjects.zrevrangeByScoreWithScores(key, max, min, offset, count));
    }
    
    @Override
    public Response<List<Tuple>> zrevrangeByScoreWithScores(final byte[] key, final byte[] max, final byte[] min, final int offset, final int count) {
        return this.appendCommand(this.commandObjects.zrevrangeByScoreWithScores(key, max, min, offset, count));
    }
    
    @Override
    public Response<Long> zremrangeByRank(final byte[] key, final long start, final long stop) {
        return this.appendCommand(this.commandObjects.zremrangeByRank(key, start, stop));
    }
    
    @Override
    public Response<Long> zremrangeByScore(final byte[] key, final double min, final double max) {
        return this.appendCommand(this.commandObjects.zremrangeByScore(key, min, max));
    }
    
    @Override
    public Response<Long> zremrangeByScore(final byte[] key, final byte[] min, final byte[] max) {
        return this.appendCommand(this.commandObjects.zremrangeByScore(key, min, max));
    }
    
    @Override
    public Response<Long> zlexcount(final byte[] key, final byte[] min, final byte[] max) {
        return this.appendCommand(this.commandObjects.zlexcount(key, min, max));
    }
    
    @Override
    public Response<List<byte[]>> zrangeByLex(final byte[] key, final byte[] min, final byte[] max) {
        return this.appendCommand(this.commandObjects.zrangeByLex(key, min, max));
    }
    
    @Override
    public Response<List<byte[]>> zrangeByLex(final byte[] key, final byte[] min, final byte[] max, final int offset, final int count) {
        return this.appendCommand(this.commandObjects.zrangeByLex(key, min, max, offset, count));
    }
    
    @Override
    public Response<List<byte[]>> zrevrangeByLex(final byte[] key, final byte[] max, final byte[] min) {
        return this.appendCommand(this.commandObjects.zrevrangeByLex(key, max, min));
    }
    
    @Override
    public Response<List<byte[]>> zrevrangeByLex(final byte[] key, final byte[] max, final byte[] min, final int offset, final int count) {
        return this.appendCommand(this.commandObjects.zrevrangeByLex(key, max, min, offset, count));
    }
    
    @Override
    public Response<List<byte[]>> zrange(final byte[] key, final ZRangeParams zRangeParams) {
        return this.appendCommand(this.commandObjects.zrange(key, zRangeParams));
    }
    
    @Override
    public Response<List<Tuple>> zrangeWithScores(final byte[] key, final ZRangeParams zRangeParams) {
        return this.appendCommand(this.commandObjects.zrangeWithScores(key, zRangeParams));
    }
    
    @Override
    public Response<Long> zrangestore(final byte[] dest, final byte[] src, final ZRangeParams zRangeParams) {
        return this.appendCommand(this.commandObjects.zrangestore(dest, src, zRangeParams));
    }
    
    @Override
    public Response<Long> zremrangeByLex(final byte[] key, final byte[] min, final byte[] max) {
        return this.appendCommand(this.commandObjects.zremrangeByLex(key, min, max));
    }
    
    @Override
    public Response<ScanResult<Tuple>> zscan(final byte[] key, final byte[] cursor, final ScanParams params) {
        return this.appendCommand(this.commandObjects.zscan(key, cursor, params));
    }
    
    @Override
    public Response<List<byte[]>> bzpopmax(final double timeout, final byte[]... keys) {
        return this.appendCommand(this.commandObjects.bzpopmax(timeout, keys));
    }
    
    @Override
    public Response<List<byte[]>> bzpopmin(final double timeout, final byte[]... keys) {
        return this.appendCommand(this.commandObjects.bzpopmin(timeout, keys));
    }
    
    @Override
    public Response<KeyValue<byte[], List<Tuple>>> zmpop(final SortedSetOption option, final byte[]... keys) {
        return this.appendCommand(this.commandObjects.zmpop(option, keys));
    }
    
    @Override
    public Response<KeyValue<byte[], List<Tuple>>> zmpop(final SortedSetOption option, final int count, final byte[]... keys) {
        return this.appendCommand(this.commandObjects.zmpop(option, count, keys));
    }
    
    @Override
    public Response<KeyValue<byte[], List<Tuple>>> bzmpop(final long timeout, final SortedSetOption option, final byte[]... keys) {
        return this.appendCommand(this.commandObjects.bzmpop(timeout, option, keys));
    }
    
    @Override
    public Response<KeyValue<byte[], List<Tuple>>> bzmpop(final long timeout, final SortedSetOption option, final int count, final byte[]... keys) {
        return this.appendCommand(this.commandObjects.bzmpop(timeout, option, count, keys));
    }
    
    @Override
    public Response<Set<byte[]>> zdiff(final byte[]... keys) {
        return this.appendCommand(this.commandObjects.zdiff(keys));
    }
    
    @Override
    public Response<Set<Tuple>> zdiffWithScores(final byte[]... keys) {
        return this.appendCommand(this.commandObjects.zdiffWithScores(keys));
    }
    
    @Override
    public Response<Long> zdiffStore(final byte[] dstkey, final byte[]... keys) {
        return this.appendCommand(this.commandObjects.zdiffStore(dstkey, keys));
    }
    
    @Override
    public Response<Set<byte[]>> zinter(final ZParams params, final byte[]... keys) {
        return this.appendCommand(this.commandObjects.zinter(params, keys));
    }
    
    @Override
    public Response<Set<Tuple>> zinterWithScores(final ZParams params, final byte[]... keys) {
        return this.appendCommand(this.commandObjects.zinterWithScores(params, keys));
    }
    
    @Override
    public Response<Long> zinterstore(final byte[] dstkey, final byte[]... sets) {
        return this.appendCommand(this.commandObjects.zinterstore(dstkey, sets));
    }
    
    @Override
    public Response<Long> zinterstore(final byte[] dstkey, final ZParams params, final byte[]... sets) {
        return this.appendCommand(this.commandObjects.zinterstore(dstkey, params, sets));
    }
    
    @Override
    public Response<Long> zintercard(final byte[]... keys) {
        return this.appendCommand(this.commandObjects.zintercard(keys));
    }
    
    @Override
    public Response<Long> zintercard(final long limit, final byte[]... keys) {
        return this.appendCommand(this.commandObjects.zintercard(limit, keys));
    }
    
    @Override
    public Response<Set<byte[]>> zunion(final ZParams params, final byte[]... keys) {
        return this.appendCommand(this.commandObjects.zunion(params, keys));
    }
    
    @Override
    public Response<Set<Tuple>> zunionWithScores(final ZParams params, final byte[]... keys) {
        return this.appendCommand(this.commandObjects.zunionWithScores(params, keys));
    }
    
    @Override
    public Response<Long> zunionstore(final byte[] dstkey, final byte[]... sets) {
        return this.appendCommand(this.commandObjects.zunionstore(dstkey, sets));
    }
    
    @Override
    public Response<Long> zunionstore(final byte[] dstkey, final ZParams params, final byte[]... sets) {
        return this.appendCommand(this.commandObjects.zunionstore(dstkey, params, sets));
    }
    
    @Override
    public Response<byte[]> xadd(final byte[] key, final XAddParams params, final Map<byte[], byte[]> hash) {
        return this.appendCommand(this.commandObjects.xadd(key, params, hash));
    }
    
    @Override
    public Response<Long> xlen(final byte[] key) {
        return this.appendCommand(this.commandObjects.xlen(key));
    }
    
    @Override
    public Response<List<byte[]>> xrange(final byte[] key, final byte[] start, final byte[] end) {
        return this.appendCommand(this.commandObjects.xrange(key, start, end));
    }
    
    @Override
    public Response<List<byte[]>> xrange(final byte[] key, final byte[] start, final byte[] end, final int count) {
        return this.appendCommand(this.commandObjects.xrange(key, start, end, count));
    }
    
    @Override
    public Response<List<byte[]>> xrevrange(final byte[] key, final byte[] end, final byte[] start) {
        return this.appendCommand(this.commandObjects.xrevrange(key, end, start));
    }
    
    @Override
    public Response<List<byte[]>> xrevrange(final byte[] key, final byte[] end, final byte[] start, final int count) {
        return this.appendCommand(this.commandObjects.xrevrange(key, end, start, count));
    }
    
    @Override
    public Response<Long> xack(final byte[] key, final byte[] group, final byte[]... ids) {
        return this.appendCommand(this.commandObjects.xack(key, group, ids));
    }
    
    @Override
    public Response<String> xgroupCreate(final byte[] key, final byte[] groupName, final byte[] id, final boolean makeStream) {
        return this.appendCommand(this.commandObjects.xgroupCreate(key, groupName, id, makeStream));
    }
    
    @Override
    public Response<String> xgroupSetID(final byte[] key, final byte[] groupName, final byte[] id) {
        return this.appendCommand(this.commandObjects.xgroupSetID(key, groupName, id));
    }
    
    @Override
    public Response<Long> xgroupDestroy(final byte[] key, final byte[] groupName) {
        return this.appendCommand(this.commandObjects.xgroupDestroy(key, groupName));
    }
    
    @Override
    public Response<Boolean> xgroupCreateConsumer(final byte[] key, final byte[] groupName, final byte[] consumerName) {
        return this.appendCommand(this.commandObjects.xgroupCreateConsumer(key, groupName, consumerName));
    }
    
    @Override
    public Response<Long> xgroupDelConsumer(final byte[] key, final byte[] groupName, final byte[] consumerName) {
        return this.appendCommand(this.commandObjects.xgroupDelConsumer(key, groupName, consumerName));
    }
    
    @Override
    public Response<Long> xdel(final byte[] key, final byte[]... ids) {
        return this.appendCommand(this.commandObjects.xdel(key, ids));
    }
    
    @Override
    public Response<Long> xtrim(final byte[] key, final long maxLen, final boolean approximateLength) {
        return this.appendCommand(this.commandObjects.xtrim(key, maxLen, approximateLength));
    }
    
    @Override
    public Response<Long> xtrim(final byte[] key, final XTrimParams params) {
        return this.appendCommand(this.commandObjects.xtrim(key, params));
    }
    
    @Override
    public Response<Object> xpending(final byte[] key, final byte[] groupName) {
        return this.appendCommand(this.commandObjects.xpending(key, groupName));
    }
    
    @Override
    public Response<List<Object>> xpending(final byte[] key, final byte[] groupName, final byte[] start, final byte[] end, final int count, final byte[] consumerName) {
        return this.appendCommand(this.commandObjects.xpending(key, groupName, start, end, count, consumerName));
    }
    
    @Override
    public Response<List<Object>> xpending(final byte[] key, final byte[] groupName, final XPendingParams params) {
        return this.appendCommand(this.commandObjects.xpending(key, groupName, params));
    }
    
    @Override
    public Response<List<byte[]>> xclaim(final byte[] key, final byte[] group, final byte[] consumerName, final long minIdleTime, final XClaimParams params, final byte[]... ids) {
        return this.appendCommand(this.commandObjects.xclaim(key, group, consumerName, minIdleTime, params, ids));
    }
    
    @Override
    public Response<List<byte[]>> xclaimJustId(final byte[] key, final byte[] group, final byte[] consumerName, final long minIdleTime, final XClaimParams params, final byte[]... ids) {
        return this.appendCommand(this.commandObjects.xclaimJustId(key, group, consumerName, minIdleTime, params, ids));
    }
    
    @Override
    public Response<List<Object>> xautoclaim(final byte[] key, final byte[] groupName, final byte[] consumerName, final long minIdleTime, final byte[] start, final XAutoClaimParams params) {
        return this.appendCommand(this.commandObjects.xautoclaim(key, groupName, consumerName, minIdleTime, start, params));
    }
    
    @Override
    public Response<List<Object>> xautoclaimJustId(final byte[] key, final byte[] groupName, final byte[] consumerName, final long minIdleTime, final byte[] start, final XAutoClaimParams params) {
        return this.appendCommand(this.commandObjects.xautoclaimJustId(key, groupName, consumerName, minIdleTime, start, params));
    }
    
    @Override
    public Response<Object> xinfoStream(final byte[] key) {
        return this.appendCommand(this.commandObjects.xinfoStream(key));
    }
    
    @Override
    public Response<Object> xinfoStreamFull(final byte[] key) {
        return this.appendCommand(this.commandObjects.xinfoStreamFull(key));
    }
    
    @Override
    public Response<Object> xinfoStreamFull(final byte[] key, final int count) {
        return this.appendCommand(this.commandObjects.xinfoStreamFull(key, count));
    }
    
    @Deprecated
    @Override
    public Response<List<Object>> xinfoGroup(final byte[] key) {
        return this.appendCommand(this.commandObjects.xinfoGroup(key));
    }
    
    @Override
    public Response<List<Object>> xinfoGroups(final byte[] key) {
        return this.appendCommand(this.commandObjects.xinfoGroups(key));
    }
    
    @Override
    public Response<List<Object>> xinfoConsumers(final byte[] key, final byte[] group) {
        return this.appendCommand(this.commandObjects.xinfoConsumers(key, group));
    }
    
    @Override
    public Response<List<byte[]>> xread(final XReadParams xReadParams, final Map.Entry<byte[], byte[]>... streams) {
        return this.appendCommand(this.commandObjects.xread(xReadParams, streams));
    }
    
    @Override
    public Response<List<byte[]>> xreadGroup(final byte[] groupName, final byte[] consumer, final XReadGroupParams xReadGroupParams, final Map.Entry<byte[], byte[]>... streams) {
        return this.appendCommand(this.commandObjects.xreadGroup(groupName, consumer, xReadGroupParams, streams));
    }
    
    @Override
    public Response<String> set(final byte[] key, final byte[] value) {
        return this.appendCommand(this.commandObjects.set(key, value));
    }
    
    @Override
    public Response<String> set(final byte[] key, final byte[] value, final SetParams params) {
        return this.appendCommand(this.commandObjects.set(key, value, params));
    }
    
    @Override
    public Response<byte[]> get(final byte[] key) {
        return this.appendCommand(this.commandObjects.get(key));
    }
    
    @Override
    public Response<byte[]> setGet(final byte[] key, final byte[] value, final SetParams params) {
        return this.appendCommand(this.commandObjects.setGet(key, value, params));
    }
    
    @Override
    public Response<byte[]> getDel(final byte[] key) {
        return this.appendCommand(this.commandObjects.getDel(key));
    }
    
    @Override
    public Response<byte[]> getEx(final byte[] key, final GetExParams params) {
        return this.appendCommand(this.commandObjects.getEx(key, params));
    }
    
    @Override
    public Response<Boolean> setbit(final byte[] key, final long offset, final boolean value) {
        return this.appendCommand(this.commandObjects.setbit(key, offset, value));
    }
    
    @Override
    public Response<Boolean> getbit(final byte[] key, final long offset) {
        return this.appendCommand(this.commandObjects.getbit(key, offset));
    }
    
    @Override
    public Response<Long> setrange(final byte[] key, final long offset, final byte[] value) {
        return this.appendCommand(this.commandObjects.setrange(key, offset, value));
    }
    
    @Override
    public Response<byte[]> getrange(final byte[] key, final long startOffset, final long endOffset) {
        return this.appendCommand(this.commandObjects.getrange(key, startOffset, endOffset));
    }
    
    @Override
    public Response<byte[]> getSet(final byte[] key, final byte[] value) {
        return this.appendCommand(this.commandObjects.getSet(key, value));
    }
    
    @Override
    public Response<Long> setnx(final byte[] key, final byte[] value) {
        return this.appendCommand(this.commandObjects.setnx(key, value));
    }
    
    @Override
    public Response<String> setex(final byte[] key, final long seconds, final byte[] value) {
        return this.appendCommand(this.commandObjects.setex(key, seconds, value));
    }
    
    @Override
    public Response<String> psetex(final byte[] key, final long milliseconds, final byte[] value) {
        return this.appendCommand(this.commandObjects.psetex(key, milliseconds, value));
    }
    
    @Override
    public Response<List<byte[]>> mget(final byte[]... keys) {
        return this.appendCommand(this.commandObjects.mget(keys));
    }
    
    @Override
    public Response<String> mset(final byte[]... keysvalues) {
        return this.appendCommand(this.commandObjects.mset(keysvalues));
    }
    
    @Override
    public Response<Long> msetnx(final byte[]... keysvalues) {
        return this.appendCommand(this.commandObjects.msetnx(keysvalues));
    }
    
    @Override
    public Response<Long> incr(final byte[] key) {
        return this.appendCommand(this.commandObjects.incr(key));
    }
    
    @Override
    public Response<Long> incrBy(final byte[] key, final long increment) {
        return this.appendCommand(this.commandObjects.incrBy(key, increment));
    }
    
    @Override
    public Response<Double> incrByFloat(final byte[] key, final double increment) {
        return this.appendCommand(this.commandObjects.incrByFloat(key, increment));
    }
    
    @Override
    public Response<Long> decr(final byte[] key) {
        return this.appendCommand(this.commandObjects.decr(key));
    }
    
    @Override
    public Response<Long> decrBy(final byte[] key, final long decrement) {
        return this.appendCommand(this.commandObjects.decrBy(key, decrement));
    }
    
    @Override
    public Response<Long> append(final byte[] key, final byte[] value) {
        return this.appendCommand(this.commandObjects.append(key, value));
    }
    
    @Override
    public Response<byte[]> substr(final byte[] key, final int start, final int end) {
        return this.appendCommand(this.commandObjects.substr(key, start, end));
    }
    
    @Override
    public Response<Long> strlen(final byte[] key) {
        return this.appendCommand(this.commandObjects.strlen(key));
    }
    
    @Override
    public Response<Long> bitcount(final byte[] key) {
        return this.appendCommand(this.commandObjects.bitcount(key));
    }
    
    @Override
    public Response<Long> bitcount(final byte[] key, final long start, final long end) {
        return this.appendCommand(this.commandObjects.bitcount(key, start, end));
    }
    
    @Override
    public Response<Long> bitcount(final byte[] key, final long start, final long end, final BitCountOption option) {
        return this.appendCommand(this.commandObjects.bitcount(key, start, end, option));
    }
    
    @Override
    public Response<Long> bitpos(final byte[] key, final boolean value) {
        return this.appendCommand(this.commandObjects.bitpos(key, value));
    }
    
    @Override
    public Response<Long> bitpos(final byte[] key, final boolean value, final BitPosParams params) {
        return this.appendCommand(this.commandObjects.bitpos(key, value, params));
    }
    
    @Override
    public Response<List<Long>> bitfield(final byte[] key, final byte[]... arguments) {
        return this.appendCommand(this.commandObjects.bitfield(key, arguments));
    }
    
    @Override
    public Response<List<Long>> bitfieldReadonly(final byte[] key, final byte[]... arguments) {
        return this.appendCommand(this.commandObjects.bitfieldReadonly(key, arguments));
    }
    
    @Override
    public Response<Long> bitop(final BitOP op, final byte[] destKey, final byte[]... srcKeys) {
        return this.appendCommand(this.commandObjects.bitop(op, destKey, srcKeys));
    }
    
    @Override
    public Response<LCSMatchResult> strAlgoLCSKeys(final byte[] keyA, final byte[] keyB, final StrAlgoLCSParams params) {
        return this.appendCommand(this.commandObjects.strAlgoLCSKeys(keyA, keyB, params));
    }
    
    @Override
    public Response<String> ftCreate(final String indexName, final IndexOptions indexOptions, final Schema schema) {
        return this.appendCommand(this.commandObjects.ftCreate(indexName, indexOptions, schema));
    }
    
    @Override
    public Response<String> ftCreate(final String indexName, final FTCreateParams createParams, final Iterable<SchemaField> schemaFields) {
        return this.appendCommand(this.commandObjects.ftCreate(indexName, createParams, schemaFields));
    }
    
    @Override
    public Response<String> ftAlter(final String indexName, final Schema schema) {
        return this.appendCommand(this.commandObjects.ftAlter(indexName, schema));
    }
    
    @Override
    public Response<String> ftAlter(final String indexName, final Iterable<SchemaField> schemaFields) {
        return this.appendCommand(this.commandObjects.ftAlter(indexName, schemaFields));
    }
    
    @Override
    public Response<SearchResult> ftSearch(final String indexName, final String query) {
        return this.appendCommand(this.commandObjects.ftSearch(indexName, query));
    }
    
    @Override
    public Response<SearchResult> ftSearch(final String indexName, final String query, final FTSearchParams searchParams) {
        return this.appendCommand(this.commandObjects.ftSearch(indexName, query, searchParams));
    }
    
    @Override
    public Response<SearchResult> ftSearch(final String indexName, final Query query) {
        return this.appendCommand(this.commandObjects.ftSearch(indexName, query));
    }
    
    @Override
    public Response<SearchResult> ftSearch(final byte[] indexName, final Query query) {
        return this.appendCommand(this.commandObjects.ftSearch(indexName, query));
    }
    
    @Override
    public Response<String> ftExplain(final String indexName, final Query query) {
        return this.appendCommand(this.commandObjects.ftExplain(indexName, query));
    }
    
    @Override
    public Response<List<String>> ftExplainCLI(final String indexName, final Query query) {
        return this.appendCommand(this.commandObjects.ftExplainCLI(indexName, query));
    }
    
    @Override
    public Response<AggregationResult> ftAggregate(final String indexName, final AggregationBuilder aggr) {
        return this.appendCommand(this.commandObjects.ftAggregate(indexName, aggr));
    }
    
    @Override
    public Response<AggregationResult> ftCursorRead(final String indexName, final long cursorId, final int count) {
        return this.appendCommand(this.commandObjects.ftCursorRead(indexName, cursorId, count));
    }
    
    @Override
    public Response<String> ftCursorDel(final String indexName, final long cursorId) {
        return this.appendCommand(this.commandObjects.ftCursorDel(indexName, cursorId));
    }
    
    @Override
    public Response<String> ftDropIndex(final String indexName) {
        return this.appendCommand(this.commandObjects.ftDropIndex(indexName));
    }
    
    @Override
    public Response<String> ftDropIndexDD(final String indexName) {
        return this.appendCommand(this.commandObjects.ftDropIndexDD(indexName));
    }
    
    @Override
    public Response<String> ftSynUpdate(final String indexName, final String synonymGroupId, final String... terms) {
        return this.appendCommand(this.commandObjects.ftSynUpdate(indexName, synonymGroupId, terms));
    }
    
    @Override
    public Response<Map<String, List<String>>> ftSynDump(final String indexName) {
        return this.appendCommand(this.commandObjects.ftSynDump(indexName));
    }
    
    @Override
    public Response<Long> ftDictAdd(final String dictionary, final String... terms) {
        return this.appendCommand(this.commandObjects.ftDictAdd(dictionary, terms));
    }
    
    @Override
    public Response<Long> ftDictDel(final String dictionary, final String... terms) {
        return this.appendCommand(this.commandObjects.ftDictDel(dictionary, terms));
    }
    
    @Override
    public Response<Set<String>> ftDictDump(final String dictionary) {
        return this.appendCommand(this.commandObjects.ftDictDump(dictionary));
    }
    
    @Override
    public Response<Long> ftDictAddBySampleKey(final String indexName, final String dictionary, final String... terms) {
        return this.appendCommand(this.commandObjects.ftDictAddBySampleKey(indexName, dictionary, terms));
    }
    
    @Override
    public Response<Long> ftDictDelBySampleKey(final String indexName, final String dictionary, final String... terms) {
        return this.appendCommand(this.commandObjects.ftDictDelBySampleKey(indexName, dictionary, terms));
    }
    
    @Override
    public Response<Set<String>> ftDictDumpBySampleKey(final String indexName, final String dictionary) {
        return this.appendCommand(this.commandObjects.ftDictDumpBySampleKey(indexName, dictionary));
    }
    
    @Override
    public Response<Map<String, Object>> ftInfo(final String indexName) {
        return this.appendCommand(this.commandObjects.ftInfo(indexName));
    }
    
    @Override
    public Response<Set<String>> ftTagVals(final String indexName, final String fieldName) {
        return this.appendCommand(this.commandObjects.ftTagVals(indexName, fieldName));
    }
    
    @Override
    public Response<String> ftAliasAdd(final String aliasName, final String indexName) {
        return this.appendCommand(this.commandObjects.ftAliasAdd(aliasName, indexName));
    }
    
    @Override
    public Response<String> ftAliasUpdate(final String aliasName, final String indexName) {
        return this.appendCommand(this.commandObjects.ftAliasUpdate(aliasName, indexName));
    }
    
    @Override
    public Response<String> ftAliasDel(final String aliasName) {
        return this.appendCommand(this.commandObjects.ftAliasDel(aliasName));
    }
    
    @Override
    public Response<Map<String, String>> ftConfigGet(final String option) {
        return this.appendCommand(this.commandObjects.ftConfigGet(option));
    }
    
    @Override
    public Response<Map<String, String>> ftConfigGet(final String indexName, final String option) {
        return this.appendCommand(this.commandObjects.ftConfigGet(indexName, option));
    }
    
    @Override
    public Response<String> ftConfigSet(final String option, final String value) {
        return this.appendCommand(this.commandObjects.ftConfigSet(option, value));
    }
    
    @Override
    public Response<String> ftConfigSet(final String indexName, final String option, final String value) {
        return this.appendCommand(this.commandObjects.ftConfigSet(indexName, option, value));
    }
    
    @Override
    public Response<Long> ftSugAdd(final String key, final String string, final double score) {
        return this.appendCommand(this.commandObjects.ftSugAdd(key, string, score));
    }
    
    @Override
    public Response<Long> ftSugAddIncr(final String key, final String string, final double score) {
        return this.appendCommand(this.commandObjects.ftSugAddIncr(key, string, score));
    }
    
    @Override
    public Response<List<String>> ftSugGet(final String key, final String prefix) {
        return this.appendCommand(this.commandObjects.ftSugGet(key, prefix));
    }
    
    @Override
    public Response<List<String>> ftSugGet(final String key, final String prefix, final boolean fuzzy, final int max) {
        return this.appendCommand(this.commandObjects.ftSugGet(key, prefix, fuzzy, max));
    }
    
    @Override
    public Response<List<Tuple>> ftSugGetWithScores(final String key, final String prefix) {
        return this.appendCommand(this.commandObjects.ftSugGetWithScores(key, prefix));
    }
    
    @Override
    public Response<List<Tuple>> ftSugGetWithScores(final String key, final String prefix, final boolean fuzzy, final int max) {
        return this.appendCommand(this.commandObjects.ftSugGetWithScores(key, prefix, fuzzy, max));
    }
    
    @Override
    public Response<Boolean> ftSugDel(final String key, final String string) {
        return this.appendCommand(this.commandObjects.ftSugDel(key, string));
    }
    
    @Override
    public Response<Long> ftSugLen(final String key) {
        return this.appendCommand(this.commandObjects.ftSugLen(key));
    }
    
    @Override
    public Response<LCSMatchResult> lcs(final byte[] keyA, final byte[] keyB, final LCSParams params) {
        return this.appendCommand(this.commandObjects.lcs(keyA, keyB, params));
    }
    
    @Override
    public Response<String> jsonSet(final String key, final Path2 path, final Object object) {
        return this.appendCommand(this.commandObjects.jsonSet(key, path, object));
    }
    
    @Override
    public Response<String> jsonSetWithEscape(final String key, final Path2 path, final Object object) {
        return this.appendCommand(this.commandObjects.jsonSetWithEscape(key, path, object));
    }
    
    @Override
    public Response<String> jsonSet(final String key, final Path path, final Object object) {
        return this.appendCommand(this.commandObjects.jsonSet(key, path, object));
    }
    
    @Override
    public Response<String> jsonSet(final String key, final Path2 path, final Object object, final JsonSetParams params) {
        return this.appendCommand(this.commandObjects.jsonSet(key, path, object, params));
    }
    
    @Override
    public Response<String> jsonSetWithEscape(final String key, final Path2 path, final Object object, final JsonSetParams params) {
        return this.appendCommand(this.commandObjects.jsonSetWithEscape(key, path, object, params));
    }
    
    @Override
    public Response<String> jsonSet(final String key, final Path path, final Object object, final JsonSetParams params) {
        return this.appendCommand(this.commandObjects.jsonSet(key, path, object, params));
    }
    
    @Override
    public Response<Object> jsonGet(final String key) {
        return this.appendCommand(this.commandObjects.jsonGet(key));
    }
    
    @Override
    public <T> Response<T> jsonGet(final String key, final Class<T> clazz) {
        return this.appendCommand((CommandObject<T>)this.commandObjects.jsonGet(key, (Class<T>)clazz));
    }
    
    @Override
    public Response<Object> jsonGet(final String key, final Path2... paths) {
        return this.appendCommand(this.commandObjects.jsonGet(key, paths));
    }
    
    @Override
    public Response<Object> jsonGet(final String key, final Path... paths) {
        return this.appendCommand(this.commandObjects.jsonGet(key, paths));
    }
    
    @Override
    public <T> Response<T> jsonGet(final String key, final Class<T> clazz, final Path... paths) {
        return this.appendCommand((CommandObject<T>)this.commandObjects.jsonGet(key, (Class<T>)clazz, paths));
    }
    
    @Override
    public Response<List<JSONArray>> jsonMGet(final Path2 path, final String... keys) {
        return this.appendCommand(this.commandObjects.jsonMGet(path, keys));
    }
    
    @Override
    public <T> Response<List<T>> jsonMGet(final Path path, final Class<T> clazz, final String... keys) {
        return this.appendCommand(this.commandObjects.jsonMGet(path, clazz, keys));
    }
    
    @Override
    public Response<Long> jsonDel(final String key) {
        return this.appendCommand(this.commandObjects.jsonDel(key));
    }
    
    @Override
    public Response<Long> jsonDel(final String key, final Path2 path) {
        return this.appendCommand(this.commandObjects.jsonDel(key, path));
    }
    
    @Override
    public Response<Long> jsonDel(final String key, final Path path) {
        return this.appendCommand(this.commandObjects.jsonDel(key, path));
    }
    
    @Override
    public Response<Long> jsonClear(final String key) {
        return this.appendCommand(this.commandObjects.jsonClear(key));
    }
    
    @Override
    public Response<Long> jsonClear(final String key, final Path2 path) {
        return this.appendCommand(this.commandObjects.jsonClear(key, path));
    }
    
    @Override
    public Response<Long> jsonClear(final String key, final Path path) {
        return this.appendCommand(this.commandObjects.jsonClear(key, path));
    }
    
    @Override
    public Response<List<Boolean>> jsonToggle(final String key, final Path2 path) {
        return this.appendCommand(this.commandObjects.jsonToggle(key, path));
    }
    
    @Override
    public Response<String> jsonToggle(final String key, final Path path) {
        return this.appendCommand(this.commandObjects.jsonToggle(key, path));
    }
    
    @Override
    public Response<Class<?>> jsonType(final String key) {
        return this.appendCommand(this.commandObjects.jsonType(key));
    }
    
    @Override
    public Response<List<Class<?>>> jsonType(final String key, final Path2 path) {
        return this.appendCommand(this.commandObjects.jsonType(key, path));
    }
    
    @Override
    public Response<Class<?>> jsonType(final String key, final Path path) {
        return this.appendCommand(this.commandObjects.jsonType(key, path));
    }
    
    @Override
    public Response<Long> jsonStrAppend(final String key, final Object string) {
        return this.appendCommand(this.commandObjects.jsonStrAppend(key, string));
    }
    
    @Override
    public Response<List<Long>> jsonStrAppend(final String key, final Path2 path, final Object string) {
        return this.appendCommand(this.commandObjects.jsonStrAppend(key, path, string));
    }
    
    @Override
    public Response<Long> jsonStrAppend(final String key, final Path path, final Object string) {
        return this.appendCommand(this.commandObjects.jsonStrAppend(key, path, string));
    }
    
    @Override
    public Response<Long> jsonStrLen(final String key) {
        return this.appendCommand(this.commandObjects.jsonStrLen(key));
    }
    
    @Override
    public Response<List<Long>> jsonStrLen(final String key, final Path2 path) {
        return this.appendCommand(this.commandObjects.jsonStrLen(key, path));
    }
    
    @Override
    public Response<Long> jsonStrLen(final String key, final Path path) {
        return this.appendCommand(this.commandObjects.jsonStrLen(key, path));
    }
    
    @Override
    public Response<JSONArray> jsonNumIncrBy(final String key, final Path2 path, final double value) {
        return this.appendCommand(this.commandObjects.jsonNumIncrBy(key, path, value));
    }
    
    @Override
    public Response<Double> jsonNumIncrBy(final String key, final Path path, final double value) {
        return this.appendCommand(this.commandObjects.jsonNumIncrBy(key, path, value));
    }
    
    @Override
    public Response<List<Long>> jsonArrAppend(final String key, final Path2 path, final Object... objects) {
        return this.appendCommand(this.commandObjects.jsonArrAppend(key, path, objects));
    }
    
    @Override
    public Response<List<Long>> jsonArrAppendWithEscape(final String key, final Path2 path, final Object... objects) {
        return this.appendCommand(this.commandObjects.jsonArrAppendWithEscape(key, path, objects));
    }
    
    @Override
    public Response<Long> jsonArrAppend(final String key, final Path path, final Object... objects) {
        return this.appendCommand(this.commandObjects.jsonArrAppend(key, path, objects));
    }
    
    @Override
    public Response<List<Long>> jsonArrIndex(final String key, final Path2 path, final Object scalar) {
        return this.appendCommand(this.commandObjects.jsonArrIndex(key, path, scalar));
    }
    
    @Override
    public Response<List<Long>> jsonArrIndexWithEscape(final String key, final Path2 path, final Object scalar) {
        return this.appendCommand(this.commandObjects.jsonArrIndexWithEscape(key, path, scalar));
    }
    
    @Override
    public Response<Long> jsonArrIndex(final String key, final Path path, final Object scalar) {
        return this.appendCommand(this.commandObjects.jsonArrIndex(key, path, scalar));
    }
    
    @Override
    public Response<List<Long>> jsonArrInsert(final String key, final Path2 path, final int index, final Object... objects) {
        return this.appendCommand(this.commandObjects.jsonArrInsert(key, path, index, objects));
    }
    
    @Override
    public Response<List<Long>> jsonArrInsertWithEscape(final String key, final Path2 path, final int index, final Object... objects) {
        return this.appendCommand(this.commandObjects.jsonArrInsertWithEscape(key, path, index, objects));
    }
    
    @Override
    public Response<Long> jsonArrInsert(final String key, final Path path, final int index, final Object... pojos) {
        return this.appendCommand(this.commandObjects.jsonArrInsert(key, path, index, pojos));
    }
    
    @Override
    public Response<Object> jsonArrPop(final String key) {
        return this.appendCommand(this.commandObjects.jsonArrPop(key));
    }
    
    @Override
    public Response<Long> jsonArrLen(final String key, final Path path) {
        return this.appendCommand(this.commandObjects.jsonArrLen(key, path));
    }
    
    @Override
    public Response<List<Long>> jsonArrTrim(final String key, final Path2 path, final int start, final int stop) {
        return this.appendCommand(this.commandObjects.jsonArrTrim(key, path, start, stop));
    }
    
    @Override
    public Response<Long> jsonArrTrim(final String key, final Path path, final int start, final int stop) {
        return this.appendCommand(this.commandObjects.jsonArrTrim(key, path, start, stop));
    }
    
    @Override
    public <T> Response<T> jsonArrPop(final String key, final Class<T> clazz, final Path path) {
        return this.appendCommand((CommandObject<T>)this.commandObjects.jsonArrPop(key, (Class<T>)clazz, path));
    }
    
    @Override
    public Response<List<Object>> jsonArrPop(final String key, final Path2 path, final int index) {
        return this.appendCommand(this.commandObjects.jsonArrPop(key, path, index));
    }
    
    @Override
    public Response<Object> jsonArrPop(final String key, final Path path, final int index) {
        return this.appendCommand(this.commandObjects.jsonArrPop(key, path, index));
    }
    
    @Override
    public <T> Response<T> jsonArrPop(final String key, final Class<T> clazz, final Path path, final int index) {
        return this.appendCommand((CommandObject<T>)this.commandObjects.jsonArrPop(key, (Class<T>)clazz, path, index));
    }
    
    @Override
    public Response<Long> jsonArrLen(final String key) {
        return this.appendCommand(this.commandObjects.jsonArrLen(key));
    }
    
    @Override
    public Response<List<Long>> jsonArrLen(final String key, final Path2 path) {
        return this.appendCommand(this.commandObjects.jsonArrLen(key, path));
    }
    
    @Override
    public <T> Response<T> jsonArrPop(final String key, final Class<T> clazz) {
        return this.appendCommand((CommandObject<T>)this.commandObjects.jsonArrPop(key, (Class<T>)clazz));
    }
    
    @Override
    public Response<List<Object>> jsonArrPop(final String key, final Path2 path) {
        return this.appendCommand(this.commandObjects.jsonArrPop(key, path));
    }
    
    @Override
    public Response<Object> jsonArrPop(final String key, final Path path) {
        return this.appendCommand(this.commandObjects.jsonArrPop(key, path));
    }
    
    @Override
    public Response<String> tsCreate(final String key) {
        return this.appendCommand(this.commandObjects.tsCreate(key));
    }
    
    @Override
    public Response<String> tsCreate(final String key, final TSCreateParams createParams) {
        return this.appendCommand(this.commandObjects.tsCreate(key, createParams));
    }
    
    @Override
    public Response<Long> tsDel(final String key, final long fromTimestamp, final long toTimestamp) {
        return this.appendCommand(this.commandObjects.tsDel(key, fromTimestamp, toTimestamp));
    }
    
    @Override
    public Response<String> tsAlter(final String key, final TSAlterParams alterParams) {
        return this.appendCommand(this.commandObjects.tsAlter(key, alterParams));
    }
    
    @Override
    public Response<Long> tsAdd(final String key, final double value) {
        return this.appendCommand(this.commandObjects.tsAdd(key, value));
    }
    
    @Override
    public Response<Long> tsAdd(final String key, final long timestamp, final double value) {
        return this.appendCommand(this.commandObjects.tsAdd(key, timestamp, value));
    }
    
    @Override
    public Response<Long> tsAdd(final String key, final long timestamp, final double value, final TSCreateParams createParams) {
        return this.appendCommand(this.commandObjects.tsAdd(key, timestamp, value, createParams));
    }
    
    @Override
    public Response<List<Long>> tsMAdd(final Map.Entry<String, TSElement>... entries) {
        return this.appendCommand(this.commandObjects.tsMAdd(entries));
    }
    
    @Override
    public Response<Long> tsIncrBy(final String key, final double value) {
        return this.appendCommand(this.commandObjects.tsIncrBy(key, value));
    }
    
    @Override
    public Response<Long> tsIncrBy(final String key, final double value, final long timestamp) {
        return this.appendCommand(this.commandObjects.tsIncrBy(key, value, timestamp));
    }
    
    @Override
    public Response<Long> tsDecrBy(final String key, final double value) {
        return this.appendCommand(this.commandObjects.tsDecrBy(key, value));
    }
    
    @Override
    public Response<Long> tsDecrBy(final String key, final double value, final long timestamp) {
        return this.appendCommand(this.commandObjects.tsDecrBy(key, value, timestamp));
    }
    
    @Override
    public Response<List<TSElement>> tsRange(final String key, final long fromTimestamp, final long toTimestamp) {
        return this.appendCommand(this.commandObjects.tsRange(key, fromTimestamp, toTimestamp));
    }
    
    @Override
    public Response<List<TSElement>> tsRange(final String key, final TSRangeParams rangeParams) {
        return this.appendCommand(this.commandObjects.tsRange(key, rangeParams));
    }
    
    @Override
    public Response<List<TSElement>> tsRevRange(final String key, final long fromTimestamp, final long toTimestamp) {
        return this.appendCommand(this.commandObjects.tsRevRange(key, fromTimestamp, toTimestamp));
    }
    
    @Override
    public Response<List<TSElement>> tsRevRange(final String key, final TSRangeParams rangeParams) {
        return this.appendCommand(this.commandObjects.tsRevRange(key, rangeParams));
    }
    
    @Override
    public Response<List<TSKeyedElements>> tsMRange(final long fromTimestamp, final long toTimestamp, final String... filters) {
        return this.appendCommand(this.commandObjects.tsMRange(fromTimestamp, toTimestamp, filters));
    }
    
    @Override
    public Response<List<TSKeyedElements>> tsMRange(final TSMRangeParams multiRangeParams) {
        return this.appendCommand(this.commandObjects.tsMRange(multiRangeParams));
    }
    
    @Override
    public Response<List<TSKeyedElements>> tsMRevRange(final long fromTimestamp, final long toTimestamp, final String... filters) {
        return this.appendCommand(this.commandObjects.tsMRevRange(fromTimestamp, toTimestamp, filters));
    }
    
    @Override
    public Response<List<TSKeyedElements>> tsMRevRange(final TSMRangeParams multiRangeParams) {
        return this.appendCommand(this.commandObjects.tsMRevRange(multiRangeParams));
    }
    
    @Override
    public Response<TSElement> tsGet(final String key) {
        return this.appendCommand(this.commandObjects.tsGet(key));
    }
    
    @Override
    public Response<TSElement> tsGet(final String key, final TSGetParams getParams) {
        return this.appendCommand(this.commandObjects.tsGet(key, getParams));
    }
    
    @Override
    public Response<List<TSKeyValue<TSElement>>> tsMGet(final TSMGetParams multiGetParams, final String... filters) {
        return this.appendCommand(this.commandObjects.tsMGet(multiGetParams, filters));
    }
    
    @Override
    public Response<String> tsCreateRule(final String sourceKey, final String destKey, final AggregationType aggregationType, final long timeBucket) {
        return this.appendCommand(this.commandObjects.tsCreateRule(sourceKey, destKey, aggregationType, timeBucket));
    }
    
    @Override
    public Response<String> tsCreateRule(final String sourceKey, final String destKey, final AggregationType aggregationType, final long bucketDuration, final long alignTimestamp) {
        return this.appendCommand(this.commandObjects.tsCreateRule(sourceKey, destKey, aggregationType, bucketDuration, alignTimestamp));
    }
    
    @Override
    public Response<String> tsDeleteRule(final String sourceKey, final String destKey) {
        return this.appendCommand(this.commandObjects.tsDeleteRule(sourceKey, destKey));
    }
    
    @Override
    public Response<List<String>> tsQueryIndex(final String... filters) {
        return this.appendCommand(this.commandObjects.tsQueryIndex(filters));
    }
    
    @Override
    public Response<String> bfReserve(final String key, final double errorRate, final long capacity) {
        return this.appendCommand(this.commandObjects.bfReserve(key, errorRate, capacity));
    }
    
    @Override
    public Response<String> bfReserve(final String key, final double errorRate, final long capacity, final BFReserveParams reserveParams) {
        return this.appendCommand(this.commandObjects.bfReserve(key, errorRate, capacity, reserveParams));
    }
    
    @Override
    public Response<Boolean> bfAdd(final String key, final String item) {
        return this.appendCommand(this.commandObjects.bfAdd(key, item));
    }
    
    @Override
    public Response<List<Boolean>> bfMAdd(final String key, final String... items) {
        return this.appendCommand(this.commandObjects.bfMAdd(key, items));
    }
    
    @Override
    public Response<List<Boolean>> bfInsert(final String key, final String... items) {
        return this.appendCommand(this.commandObjects.bfInsert(key, items));
    }
    
    @Override
    public Response<List<Boolean>> bfInsert(final String key, final BFInsertParams insertParams, final String... items) {
        return this.appendCommand(this.commandObjects.bfInsert(key, insertParams, items));
    }
    
    @Override
    public Response<Boolean> bfExists(final String key, final String item) {
        return this.appendCommand(this.commandObjects.bfExists(key, item));
    }
    
    @Override
    public Response<List<Boolean>> bfMExists(final String key, final String... items) {
        return this.appendCommand(this.commandObjects.bfMExists(key, items));
    }
    
    @Override
    public Response<Map.Entry<Long, byte[]>> bfScanDump(final String key, final long iterator) {
        return this.appendCommand(this.commandObjects.bfScanDump(key, iterator));
    }
    
    @Override
    public Response<String> bfLoadChunk(final String key, final long iterator, final byte[] data) {
        return this.appendCommand(this.commandObjects.bfLoadChunk(key, iterator, data));
    }
    
    @Override
    public Response<Map<String, Object>> bfInfo(final String key) {
        return this.appendCommand(this.commandObjects.bfInfo(key));
    }
    
    @Override
    public Response<String> cfReserve(final String key, final long capacity) {
        return this.appendCommand(this.commandObjects.cfReserve(key, capacity));
    }
    
    @Override
    public Response<String> cfReserve(final String key, final long capacity, final CFReserveParams reserveParams) {
        return this.appendCommand(this.commandObjects.cfReserve(key, capacity, reserveParams));
    }
    
    @Override
    public Response<Boolean> cfAdd(final String key, final String item) {
        return this.appendCommand(this.commandObjects.cfAdd(key, item));
    }
    
    @Override
    public Response<Boolean> cfAddNx(final String key, final String item) {
        return this.appendCommand(this.commandObjects.cfAddNx(key, item));
    }
    
    @Override
    public Response<List<Boolean>> cfInsert(final String key, final String... items) {
        return this.appendCommand(this.commandObjects.cfInsert(key, items));
    }
    
    @Override
    public Response<List<Boolean>> cfInsert(final String key, final CFInsertParams insertParams, final String... items) {
        return this.appendCommand(this.commandObjects.cfInsert(key, insertParams, items));
    }
    
    @Override
    public Response<List<Boolean>> cfInsertNx(final String key, final String... items) {
        return this.appendCommand(this.commandObjects.cfInsertNx(key, items));
    }
    
    @Override
    public Response<List<Boolean>> cfInsertNx(final String key, final CFInsertParams insertParams, final String... items) {
        return this.appendCommand(this.commandObjects.cfInsertNx(key, insertParams, items));
    }
    
    @Override
    public Response<Boolean> cfExists(final String key, final String item) {
        return this.appendCommand(this.commandObjects.cfExists(key, item));
    }
    
    @Override
    public Response<Boolean> cfDel(final String key, final String item) {
        return this.appendCommand(this.commandObjects.cfDel(key, item));
    }
    
    @Override
    public Response<Long> cfCount(final String key, final String item) {
        return this.appendCommand(this.commandObjects.cfCount(key, item));
    }
    
    @Override
    public Response<Map.Entry<Long, byte[]>> cfScanDump(final String key, final long iterator) {
        return this.appendCommand(this.commandObjects.cfScanDump(key, iterator));
    }
    
    @Override
    public Response<String> cfLoadChunk(final String key, final long iterator, final byte[] data) {
        return this.appendCommand(this.commandObjects.cfLoadChunk(key, iterator, data));
    }
    
    @Override
    public Response<Map<String, Object>> cfInfo(final String key) {
        return this.appendCommand(this.commandObjects.cfInfo(key));
    }
    
    @Override
    public Response<String> cmsInitByDim(final String key, final long width, final long depth) {
        return this.appendCommand(this.commandObjects.cmsInitByDim(key, width, depth));
    }
    
    @Override
    public Response<String> cmsInitByProb(final String key, final double error, final double probability) {
        return this.appendCommand(this.commandObjects.cmsInitByProb(key, error, probability));
    }
    
    @Override
    public Response<List<Long>> cmsIncrBy(final String key, final Map<String, Long> itemIncrements) {
        return this.appendCommand(this.commandObjects.cmsIncrBy(key, itemIncrements));
    }
    
    @Override
    public Response<List<Long>> cmsQuery(final String key, final String... items) {
        return this.appendCommand(this.commandObjects.cmsQuery(key, items));
    }
    
    @Override
    public Response<String> cmsMerge(final String destKey, final String... keys) {
        return this.appendCommand(this.commandObjects.cmsMerge(destKey, keys));
    }
    
    @Override
    public Response<String> cmsMerge(final String destKey, final Map<String, Long> keysAndWeights) {
        return this.appendCommand(this.commandObjects.cmsMerge(destKey, keysAndWeights));
    }
    
    @Override
    public Response<Map<String, Object>> cmsInfo(final String key) {
        return this.appendCommand(this.commandObjects.cmsInfo(key));
    }
    
    @Override
    public Response<String> topkReserve(final String key, final long topk) {
        return this.appendCommand(this.commandObjects.topkReserve(key, topk));
    }
    
    @Override
    public Response<String> topkReserve(final String key, final long topk, final long width, final long depth, final double decay) {
        return this.appendCommand(this.commandObjects.topkReserve(key, topk, width, depth, decay));
    }
    
    @Override
    public Response<List<String>> topkAdd(final String key, final String... items) {
        return this.appendCommand(this.commandObjects.topkAdd(key, items));
    }
    
    @Override
    public Response<List<String>> topkIncrBy(final String key, final Map<String, Long> itemIncrements) {
        return this.appendCommand(this.commandObjects.topkIncrBy(key, itemIncrements));
    }
    
    @Override
    public Response<List<Boolean>> topkQuery(final String key, final String... items) {
        return this.appendCommand(this.commandObjects.topkQuery(key, items));
    }
    
    @Override
    public Response<List<Long>> topkCount(final String key, final String... items) {
        return this.appendCommand(this.commandObjects.topkCount(key, items));
    }
    
    @Override
    public Response<List<String>> topkList(final String key) {
        return this.appendCommand(this.commandObjects.topkList(key));
    }
    
    @Override
    public Response<Map<String, Object>> topkInfo(final String key) {
        return this.appendCommand(this.commandObjects.topkInfo(key));
    }
    
    @Override
    public Response<String> tdigestCreate(final String key) {
        return this.appendCommand(this.commandObjects.tdigestCreate(key));
    }
    
    @Override
    public Response<String> tdigestCreate(final String key, final int compression) {
        return this.appendCommand(this.commandObjects.tdigestCreate(key, compression));
    }
    
    @Override
    public Response<String> tdigestReset(final String key) {
        return this.appendCommand(this.commandObjects.tdigestReset(key));
    }
    
    @Override
    public Response<String> tdigestMerge(final String destinationKey, final String... sourceKeys) {
        return this.appendCommand(this.commandObjects.tdigestMerge(destinationKey, sourceKeys));
    }
    
    @Override
    public Response<String> tdigestMerge(final TDigestMergeParams mergeParams, final String destinationKey, final String... sourceKeys) {
        return this.appendCommand(this.commandObjects.tdigestMerge(mergeParams, destinationKey, sourceKeys));
    }
    
    @Override
    public Response<Map<String, Object>> tdigestInfo(final String key) {
        return this.appendCommand(this.commandObjects.tdigestInfo(key));
    }
    
    @Override
    public Response<String> tdigestAdd(final String key, final double... values) {
        return this.appendCommand(this.commandObjects.tdigestAdd(key, values));
    }
    
    @Override
    public Response<List<Double>> tdigestCDF(final String key, final double... values) {
        return this.appendCommand(this.commandObjects.tdigestCDF(key, values));
    }
    
    @Override
    public Response<List<Double>> tdigestQuantile(final String key, final double... quantiles) {
        return this.appendCommand(this.commandObjects.tdigestQuantile(key, quantiles));
    }
    
    @Override
    public Response<Double> tdigestMin(final String key) {
        return this.appendCommand(this.commandObjects.tdigestMin(key));
    }
    
    @Override
    public Response<Double> tdigestMax(final String key) {
        return this.appendCommand(this.commandObjects.tdigestMax(key));
    }
    
    @Override
    public Response<Double> tdigestTrimmedMean(final String key, final double lowCutQuantile, final double highCutQuantile) {
        return this.appendCommand(this.commandObjects.tdigestTrimmedMean(key, lowCutQuantile, highCutQuantile));
    }
    
    @Override
    public Response<List<Long>> tdigestRank(final String key, final double... values) {
        return this.appendCommand(this.commandObjects.tdigestRank(key, values));
    }
    
    @Override
    public Response<List<Long>> tdigestRevRank(final String key, final double... values) {
        return this.appendCommand(this.commandObjects.tdigestRevRank(key, values));
    }
    
    @Override
    public Response<List<Double>> tdigestByRank(final String key, final long... ranks) {
        return this.appendCommand(this.commandObjects.tdigestByRank(key, ranks));
    }
    
    @Override
    public Response<List<Double>> tdigestByRevRank(final String key, final long... ranks) {
        return this.appendCommand(this.commandObjects.tdigestByRevRank(key, ranks));
    }
    
    @Override
    public Response<ResultSet> graphQuery(final String name, final String query) {
        return this.appendCommand(this.graphCommandObjects.graphQuery(name, query));
    }
    
    @Override
    public Response<ResultSet> graphReadonlyQuery(final String name, final String query) {
        return this.appendCommand(this.graphCommandObjects.graphReadonlyQuery(name, query));
    }
    
    @Override
    public Response<ResultSet> graphQuery(final String name, final String query, final long timeout) {
        return this.appendCommand(this.graphCommandObjects.graphQuery(name, query, timeout));
    }
    
    @Override
    public Response<ResultSet> graphReadonlyQuery(final String name, final String query, final long timeout) {
        return this.appendCommand(this.graphCommandObjects.graphReadonlyQuery(name, query, timeout));
    }
    
    @Override
    public Response<ResultSet> graphQuery(final String name, final String query, final Map<String, Object> params) {
        return this.appendCommand(this.graphCommandObjects.graphQuery(name, query, params));
    }
    
    @Override
    public Response<ResultSet> graphReadonlyQuery(final String name, final String query, final Map<String, Object> params) {
        return this.appendCommand(this.graphCommandObjects.graphReadonlyQuery(name, query, params));
    }
    
    @Override
    public Response<ResultSet> graphQuery(final String name, final String query, final Map<String, Object> params, final long timeout) {
        return this.appendCommand(this.graphCommandObjects.graphQuery(name, query, params, timeout));
    }
    
    @Override
    public Response<ResultSet> graphReadonlyQuery(final String name, final String query, final Map<String, Object> params, final long timeout) {
        return this.appendCommand(this.graphCommandObjects.graphReadonlyQuery(name, query, params, timeout));
    }
    
    @Override
    public Response<String> graphDelete(final String name) {
        return this.appendCommand(this.graphCommandObjects.graphDelete(name));
    }
    
    @Override
    public Response<List<String>> graphProfile(final String graphName, final String query) {
        return this.appendCommand(this.commandObjects.graphProfile(graphName, query));
    }
    
    public Response<Long> waitReplicas(final int replicas, final long timeout) {
        return this.appendCommand(this.commandObjects.waitReplicas(replicas, timeout));
    }
    
    public Response<List<String>> time() {
        return this.appendCommand(new CommandObject<List<String>>(this.commandObjects.commandArguments(Protocol.Command.TIME), BuilderFactory.STRING_LIST));
    }
    
    @Override
    public Response<String> select(final int index) {
        return this.appendCommand(new CommandObject<String>(this.commandObjects.commandArguments(Protocol.Command.SELECT), BuilderFactory.STRING));
    }
    
    @Override
    public Response<Long> dbSize() {
        return this.appendCommand(new CommandObject<Long>(this.commandObjects.commandArguments(Protocol.Command.DBSIZE), BuilderFactory.LONG));
    }
    
    @Override
    public Response<String> swapDB(final int index1, final int index2) {
        return this.appendCommand(new CommandObject<String>(this.commandObjects.commandArguments(Protocol.Command.SWAPDB).add(index1).add(index2), BuilderFactory.STRING));
    }
    
    @Override
    public Response<Long> move(final String key, final int dbIndex) {
        return this.appendCommand(new CommandObject<Long>(this.commandObjects.commandArguments(Protocol.Command.MOVE).key(key).add(dbIndex), BuilderFactory.LONG));
    }
    
    @Override
    public Response<Long> move(final byte[] key, final int dbIndex) {
        return this.appendCommand(new CommandObject<Long>(this.commandObjects.commandArguments(Protocol.Command.MOVE).key(key).add(dbIndex), BuilderFactory.LONG));
    }
    
    @Override
    public Response<Boolean> copy(final String srcKey, final String dstKey, final int db, final boolean replace) {
        return this.appendCommand(this.commandObjects.copy(srcKey, dstKey, db, replace));
    }
    
    @Override
    public Response<Boolean> copy(final byte[] srcKey, final byte[] dstKey, final int db, final boolean replace) {
        return this.appendCommand(this.commandObjects.copy(srcKey, dstKey, db, replace));
    }
    
    @Override
    public Response<String> migrate(final String host, final int port, final byte[] key, final int destinationDB, final int timeout) {
        return this.appendCommand(this.commandObjects.migrate(host, port, key, destinationDB, timeout));
    }
    
    @Override
    public Response<String> migrate(final String host, final int port, final String key, final int destinationDB, final int timeout) {
        return this.appendCommand(this.commandObjects.migrate(host, port, key, destinationDB, timeout));
    }
    
    @Override
    public Response<String> migrate(final String host, final int port, final int destinationDB, final int timeout, final MigrateParams params, final byte[]... keys) {
        return this.appendCommand(this.commandObjects.migrate(host, port, destinationDB, timeout, params, keys));
    }
    
    @Override
    public Response<String> migrate(final String host, final int port, final int destinationDB, final int timeout, final MigrateParams params, final String... keys) {
        return this.appendCommand(this.commandObjects.migrate(host, port, destinationDB, timeout, params, keys));
    }
    
    public Response<Object> sendCommand(final ProtocolCommand cmd, final String... args) {
        return this.sendCommand(new CommandArguments(cmd).addObjects((Object[])args));
    }
    
    public Response<Object> sendCommand(final ProtocolCommand cmd, final byte[]... args) {
        return this.sendCommand(new CommandArguments(cmd).addObjects((Object[])args));
    }
    
    public Response<Object> sendCommand(final CommandArguments args) {
        return this.executeCommand(new CommandObject<Object>(args, BuilderFactory.RAW_OBJECT));
    }
    
    public <T> Response<T> executeCommand(final CommandObject<T> command) {
        return (Response<T>)this.appendCommand((CommandObject<Object>)command);
    }
}
