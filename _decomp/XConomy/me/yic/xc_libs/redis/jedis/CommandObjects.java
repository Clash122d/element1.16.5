// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xc_libs.redis.jedis;

import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.Iterator;
import me.yic.xc_libs.redis.jedis.graph.GraphProtocol;
import me.yic.xc_libs.redis.jedis.bloom.TDigestMergeParams;
import me.yic.xc_libs.redis.jedis.bloom.CFInsertParams;
import me.yic.xc_libs.redis.jedis.bloom.CFReserveParams;
import me.yic.xc_libs.redis.jedis.bloom.BFInsertParams;
import me.yic.xc_libs.redis.jedis.bloom.BFReserveParams;
import me.yic.xc_libs.redis.jedis.bloom.RedisBloomProtocol;
import me.yic.xc_libs.redis.jedis.timeseries.TSInfo;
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
import me.yic.xc_libs.redis.jedis.timeseries.TimeSeriesProtocol;
import org.json.JSONObject;
import org.json.JSONArray;
import me.yic.xc_libs.redis.jedis.json.JsonSetParams;
import me.yic.xc_libs.redis.jedis.json.Path;
import me.yic.xc_libs.redis.jedis.json.JsonProtocol;
import me.yic.xc_libs.redis.jedis.json.Path2;
import java.util.Collection;
import me.yic.xc_libs.redis.jedis.search.aggr.AggregationResult;
import me.yic.xc_libs.redis.jedis.search.aggr.AggregationBuilder;
import me.yic.xc_libs.redis.jedis.search.Query;
import me.yic.xc_libs.redis.jedis.search.FTSearchParams;
import me.yic.xc_libs.redis.jedis.search.SearchResult;
import me.yic.xc_libs.redis.jedis.search.schemafields.SchemaField;
import me.yic.xc_libs.redis.jedis.search.FTCreateParams;
import me.yic.xc_libs.redis.jedis.search.SearchProtocol;
import me.yic.xc_libs.redis.jedis.search.Schema;
import me.yic.xc_libs.redis.jedis.search.IndexOptions;
import me.yic.xc_libs.redis.jedis.params.MigrateParams;
import me.yic.xc_libs.redis.jedis.args.FunctionRestorePolicy;
import me.yic.xc_libs.redis.jedis.resps.FunctionStats;
import me.yic.xc_libs.redis.jedis.resps.LibraryInfo;
import me.yic.xc_libs.redis.jedis.args.FlushMode;
import java.util.Arrays;
import me.yic.xc_libs.redis.jedis.params.XReadGroupParams;
import me.yic.xc_libs.redis.jedis.params.XReadParams;
import me.yic.xc_libs.redis.jedis.resps.StreamConsumersInfo;
import me.yic.xc_libs.redis.jedis.resps.StreamGroupInfo;
import me.yic.xc_libs.redis.jedis.resps.StreamFullInfo;
import me.yic.xc_libs.redis.jedis.resps.StreamInfo;
import me.yic.xc_libs.redis.jedis.params.XAutoClaimParams;
import me.yic.xc_libs.redis.jedis.params.XClaimParams;
import me.yic.xc_libs.redis.jedis.params.XPendingParams;
import me.yic.xc_libs.redis.jedis.resps.StreamPendingEntry;
import me.yic.xc_libs.redis.jedis.resps.StreamPendingSummary;
import me.yic.xc_libs.redis.jedis.params.XTrimParams;
import me.yic.xc_libs.redis.jedis.resps.StreamEntry;
import me.yic.xc_libs.redis.jedis.params.XAddParams;
import me.yic.xc_libs.redis.jedis.params.GeoSearchParam;
import me.yic.xc_libs.redis.jedis.params.GeoRadiusStoreParam;
import me.yic.xc_libs.redis.jedis.params.GeoRadiusParam;
import me.yic.xc_libs.redis.jedis.resps.GeoRadiusResponse;
import me.yic.xc_libs.redis.jedis.args.GeoUnit;
import me.yic.xc_libs.redis.jedis.params.GeoAddParams;
import me.yic.xc_libs.redis.jedis.args.SortedSetOption;
import me.yic.xc_libs.redis.jedis.params.ZParams;
import me.yic.xc_libs.redis.jedis.params.ZRangeParams;
import me.yic.xc_libs.redis.jedis.resps.KeyedZSetElement;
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
import me.yic.xc_libs.redis.jedis.params.SortingParams;
import java.util.List;
import me.yic.xc_libs.redis.jedis.args.ExpiryOption;
import me.yic.xc_libs.redis.jedis.params.IParams;
import me.yic.xc_libs.redis.jedis.params.RestoreParams;
import me.yic.xc_libs.redis.jedis.commands.ProtocolCommand;
import com.google.gson.Gson;

public class CommandObjects
{
    private static final Gson GSON;
    
    protected CommandArguments commandArguments(final ProtocolCommand command) {
        return new CommandArguments(command);
    }
    
    public final CommandObject<Boolean> exists(final String key) {
        return new CommandObject<Boolean>(this.commandArguments(Protocol.Command.EXISTS).key(key), BuilderFactory.BOOLEAN);
    }
    
    public final CommandObject<Long> exists(final String... keys) {
        return new CommandObject<Long>(this.commandArguments(Protocol.Command.EXISTS).keys((Object[])keys), BuilderFactory.LONG);
    }
    
    public final CommandObject<Boolean> exists(final byte[] key) {
        return new CommandObject<Boolean>(this.commandArguments(Protocol.Command.EXISTS).key(key), BuilderFactory.BOOLEAN);
    }
    
    public final CommandObject<Long> exists(final byte[]... keys) {
        return new CommandObject<Long>(this.commandArguments(Protocol.Command.EXISTS).keys((Object[])keys), BuilderFactory.LONG);
    }
    
    public final CommandObject<Long> persist(final String key) {
        return new CommandObject<Long>(this.commandArguments(Protocol.Command.PERSIST).key(key), BuilderFactory.LONG);
    }
    
    public final CommandObject<Long> persist(final byte[] key) {
        return new CommandObject<Long>(this.commandArguments(Protocol.Command.PERSIST).key(key), BuilderFactory.LONG);
    }
    
    public final CommandObject<String> type(final String key) {
        return new CommandObject<String>(this.commandArguments(Protocol.Command.TYPE).key(key), BuilderFactory.STRING);
    }
    
    public final CommandObject<String> type(final byte[] key) {
        return new CommandObject<String>(this.commandArguments(Protocol.Command.TYPE).key(key), BuilderFactory.STRING);
    }
    
    public final CommandObject<byte[]> dump(final String key) {
        return new CommandObject<byte[]>(this.commandArguments(Protocol.Command.DUMP).key(key), BuilderFactory.BINARY);
    }
    
    public final CommandObject<byte[]> dump(final byte[] key) {
        return new CommandObject<byte[]>(this.commandArguments(Protocol.Command.DUMP).key(key), BuilderFactory.BINARY);
    }
    
    public final CommandObject<String> restore(final String key, final long ttl, final byte[] serializedValue) {
        return new CommandObject<String>(this.commandArguments(Protocol.Command.RESTORE).key(key).add(ttl).add(serializedValue), BuilderFactory.STRING);
    }
    
    public final CommandObject<String> restore(final String key, final long ttl, final byte[] serializedValue, final RestoreParams params) {
        return new CommandObject<String>(this.commandArguments(Protocol.Command.RESTORE).key(key).add(ttl).add(serializedValue).addParams(params), BuilderFactory.STRING);
    }
    
    public final CommandObject<String> restore(final byte[] key, final long ttl, final byte[] serializedValue) {
        return new CommandObject<String>(this.commandArguments(Protocol.Command.RESTORE).key(key).add(ttl).add(serializedValue), BuilderFactory.STRING);
    }
    
    public final CommandObject<String> restore(final byte[] key, final long ttl, final byte[] serializedValue, final RestoreParams params) {
        return new CommandObject<String>(this.commandArguments(Protocol.Command.RESTORE).key(key).add(ttl).add(serializedValue).addParams(params), BuilderFactory.STRING);
    }
    
    public final CommandObject<Long> expire(final String key, final long seconds) {
        return new CommandObject<Long>(this.commandArguments(Protocol.Command.EXPIRE).key(key).add(seconds), BuilderFactory.LONG);
    }
    
    public final CommandObject<Long> expire(final byte[] key, final long seconds) {
        return new CommandObject<Long>(this.commandArguments(Protocol.Command.EXPIRE).key(key).add(seconds), BuilderFactory.LONG);
    }
    
    public final CommandObject<Long> expire(final String key, final long seconds, final ExpiryOption expiryOption) {
        return new CommandObject<Long>(this.commandArguments(Protocol.Command.EXPIRE).key(key).add(seconds).add(expiryOption), BuilderFactory.LONG);
    }
    
    public final CommandObject<Long> expire(final byte[] key, final long seconds, final ExpiryOption expiryOption) {
        return new CommandObject<Long>(this.commandArguments(Protocol.Command.EXPIRE).key(key).add(seconds).add(expiryOption), BuilderFactory.LONG);
    }
    
    public final CommandObject<Long> pexpire(final String key, final long milliseconds) {
        return new CommandObject<Long>(this.commandArguments(Protocol.Command.PEXPIRE).key(key).add(milliseconds), BuilderFactory.LONG);
    }
    
    public final CommandObject<Long> pexpire(final byte[] key, final long milliseconds) {
        return new CommandObject<Long>(this.commandArguments(Protocol.Command.PEXPIRE).key(key).add(milliseconds), BuilderFactory.LONG);
    }
    
    public final CommandObject<Long> pexpire(final String key, final long milliseconds, final ExpiryOption expiryOption) {
        return new CommandObject<Long>(this.commandArguments(Protocol.Command.PEXPIRE).key(key).add(milliseconds).add(expiryOption), BuilderFactory.LONG);
    }
    
    public final CommandObject<Long> pexpire(final byte[] key, final long milliseconds, final ExpiryOption expiryOption) {
        return new CommandObject<Long>(this.commandArguments(Protocol.Command.PEXPIRE).key(key).add(milliseconds).add(expiryOption), BuilderFactory.LONG);
    }
    
    public final CommandObject<Long> expireTime(final String key) {
        return new CommandObject<Long>(this.commandArguments(Protocol.Command.EXPIRETIME).key(key), BuilderFactory.LONG);
    }
    
    public final CommandObject<Long> expireTime(final byte[] key) {
        return new CommandObject<Long>(this.commandArguments(Protocol.Command.EXPIRETIME).key(key), BuilderFactory.LONG);
    }
    
    public final CommandObject<Long> pexpireTime(final String key) {
        return new CommandObject<Long>(this.commandArguments(Protocol.Command.PEXPIRETIME).key(key), BuilderFactory.LONG);
    }
    
    public final CommandObject<Long> pexpireTime(final byte[] key) {
        return new CommandObject<Long>(this.commandArguments(Protocol.Command.PEXPIRETIME).key(key), BuilderFactory.LONG);
    }
    
    public final CommandObject<Long> expireAt(final String key, final long unixTime) {
        return new CommandObject<Long>(this.commandArguments(Protocol.Command.EXPIREAT).key(key).add(unixTime), BuilderFactory.LONG);
    }
    
    public final CommandObject<Long> expireAt(final byte[] key, final long unixTime) {
        return new CommandObject<Long>(this.commandArguments(Protocol.Command.EXPIREAT).key(key).add(unixTime), BuilderFactory.LONG);
    }
    
    public final CommandObject<Long> expireAt(final String key, final long unixTime, final ExpiryOption expiryOption) {
        return new CommandObject<Long>(this.commandArguments(Protocol.Command.EXPIREAT).key(key).add(unixTime).add(expiryOption), BuilderFactory.LONG);
    }
    
    public final CommandObject<Long> expireAt(final byte[] key, final long unixTime, final ExpiryOption expiryOption) {
        return new CommandObject<Long>(this.commandArguments(Protocol.Command.EXPIREAT).key(key).add(unixTime).add(expiryOption), BuilderFactory.LONG);
    }
    
    public final CommandObject<Long> pexpireAt(final String key, final long millisecondsTimestamp) {
        return new CommandObject<Long>(this.commandArguments(Protocol.Command.PEXPIREAT).key(key).add(millisecondsTimestamp), BuilderFactory.LONG);
    }
    
    public final CommandObject<Long> pexpireAt(final byte[] key, final long millisecondsTimestamp) {
        return new CommandObject<Long>(this.commandArguments(Protocol.Command.PEXPIREAT).key(key).add(millisecondsTimestamp), BuilderFactory.LONG);
    }
    
    public final CommandObject<Long> pexpireAt(final String key, final long millisecondsTimestamp, final ExpiryOption expiryOption) {
        return new CommandObject<Long>(this.commandArguments(Protocol.Command.PEXPIREAT).key(key).add(millisecondsTimestamp).add(expiryOption), BuilderFactory.LONG);
    }
    
    public final CommandObject<Long> pexpireAt(final byte[] key, final long millisecondsTimestamp, final ExpiryOption expiryOption) {
        return new CommandObject<Long>(this.commandArguments(Protocol.Command.PEXPIREAT).key(key).add(millisecondsTimestamp).add(expiryOption), BuilderFactory.LONG);
    }
    
    public final CommandObject<Long> ttl(final String key) {
        return new CommandObject<Long>(this.commandArguments(Protocol.Command.TTL).key(key), BuilderFactory.LONG);
    }
    
    public final CommandObject<Long> ttl(final byte[] key) {
        return new CommandObject<Long>(this.commandArguments(Protocol.Command.TTL).key(key), BuilderFactory.LONG);
    }
    
    public final CommandObject<Long> pttl(final String key) {
        return new CommandObject<Long>(this.commandArguments(Protocol.Command.PTTL).key(key), BuilderFactory.LONG);
    }
    
    public final CommandObject<Long> pttl(final byte[] key) {
        return new CommandObject<Long>(this.commandArguments(Protocol.Command.PTTL).key(key), BuilderFactory.LONG);
    }
    
    public final CommandObject<Long> touch(final String key) {
        return new CommandObject<Long>(this.commandArguments(Protocol.Command.TOUCH).key(key), BuilderFactory.LONG);
    }
    
    public final CommandObject<Long> touch(final String... keys) {
        return new CommandObject<Long>(this.commandArguments(Protocol.Command.TOUCH).keys((Object[])keys), BuilderFactory.LONG);
    }
    
    public final CommandObject<Long> touch(final byte[] key) {
        return new CommandObject<Long>(this.commandArguments(Protocol.Command.TOUCH).key(key), BuilderFactory.LONG);
    }
    
    public final CommandObject<Long> touch(final byte[]... keys) {
        return new CommandObject<Long>(this.commandArguments(Protocol.Command.TOUCH).keys((Object[])keys), BuilderFactory.LONG);
    }
    
    public final CommandObject<List<String>> sort(final String key) {
        return new CommandObject<List<String>>(this.commandArguments(Protocol.Command.SORT).key(key), BuilderFactory.STRING_LIST);
    }
    
    public final CommandObject<List<String>> sort(final String key, final SortingParams sortingParams) {
        return new CommandObject<List<String>>(this.commandArguments(Protocol.Command.SORT).key(key).addParams(sortingParams), BuilderFactory.STRING_LIST);
    }
    
    public final CommandObject<List<byte[]>> sort(final byte[] key) {
        return new CommandObject<List<byte[]>>(this.commandArguments(Protocol.Command.SORT).key(key), BuilderFactory.BINARY_LIST);
    }
    
    public final CommandObject<List<byte[]>> sort(final byte[] key, final SortingParams sortingParams) {
        return new CommandObject<List<byte[]>>(this.commandArguments(Protocol.Command.SORT).key(key).addParams(sortingParams), BuilderFactory.BINARY_LIST);
    }
    
    public final CommandObject<Long> sort(final String key, final String dstkey) {
        return new CommandObject<Long>(this.commandArguments(Protocol.Command.SORT).key(key).add(Protocol.Keyword.STORE).key(dstkey), BuilderFactory.LONG);
    }
    
    public final CommandObject<Long> sort(final String key, final SortingParams sortingParams, final String dstkey) {
        return new CommandObject<Long>(this.commandArguments(Protocol.Command.SORT).key(key).addParams(sortingParams).add(Protocol.Keyword.STORE).key(dstkey), BuilderFactory.LONG);
    }
    
    public final CommandObject<Long> sort(final byte[] key, final byte[] dstkey) {
        return new CommandObject<Long>(this.commandArguments(Protocol.Command.SORT).key(key).add(Protocol.Keyword.STORE).key(dstkey), BuilderFactory.LONG);
    }
    
    public final CommandObject<Long> sort(final byte[] key, final SortingParams sortingParams, final byte[] dstkey) {
        return new CommandObject<Long>(this.commandArguments(Protocol.Command.SORT).key(key).addParams(sortingParams).add(Protocol.Keyword.STORE).key(dstkey), BuilderFactory.LONG);
    }
    
    public final CommandObject<List<byte[]>> sortReadonly(final byte[] key, final SortingParams sortingParams) {
        return new CommandObject<List<byte[]>>(this.commandArguments(Protocol.Command.SORT_RO).key(key).addParams(sortingParams), BuilderFactory.BINARY_LIST);
    }
    
    public final CommandObject<List<String>> sortReadonly(final String key, final SortingParams sortingParams) {
        return new CommandObject<List<String>>(this.commandArguments(Protocol.Command.SORT_RO).key(key).addParams(sortingParams), BuilderFactory.STRING_LIST);
    }
    
    public final CommandObject<Long> del(final String key) {
        return new CommandObject<Long>(this.commandArguments(Protocol.Command.DEL).key(key), BuilderFactory.LONG);
    }
    
    public final CommandObject<Long> del(final String... keys) {
        return new CommandObject<Long>(this.commandArguments(Protocol.Command.DEL).keys((Object[])keys), BuilderFactory.LONG);
    }
    
    public final CommandObject<Long> del(final byte[] key) {
        return new CommandObject<Long>(this.commandArguments(Protocol.Command.DEL).key(key), BuilderFactory.LONG);
    }
    
    public final CommandObject<Long> del(final byte[]... keys) {
        return new CommandObject<Long>(this.commandArguments(Protocol.Command.DEL).keys((Object[])keys), BuilderFactory.LONG);
    }
    
    public final CommandObject<Long> unlink(final String key) {
        return new CommandObject<Long>(this.commandArguments(Protocol.Command.UNLINK).key(key), BuilderFactory.LONG);
    }
    
    public final CommandObject<Long> unlink(final String... keys) {
        return new CommandObject<Long>(this.commandArguments(Protocol.Command.UNLINK).keys((Object[])keys), BuilderFactory.LONG);
    }
    
    public final CommandObject<Long> unlink(final byte[] key) {
        return new CommandObject<Long>(this.commandArguments(Protocol.Command.UNLINK).key(key), BuilderFactory.LONG);
    }
    
    public final CommandObject<Long> unlink(final byte[]... keys) {
        return new CommandObject<Long>(this.commandArguments(Protocol.Command.UNLINK).keys((Object[])keys), BuilderFactory.LONG);
    }
    
    public final CommandObject<Boolean> copy(final String srcKey, final String dstKey, final boolean replace) {
        final CommandArguments args = this.commandArguments(Protocol.Command.COPY).key(srcKey).key(dstKey);
        if (replace) {
            args.add(Protocol.Keyword.REPLACE);
        }
        return new CommandObject<Boolean>(args, BuilderFactory.BOOLEAN);
    }
    
    public final CommandObject<Boolean> copy(final byte[] srcKey, final byte[] dstKey, final boolean replace) {
        final CommandArguments args = this.commandArguments(Protocol.Command.COPY).key(srcKey).key(dstKey);
        if (replace) {
            args.add(Protocol.Keyword.REPLACE);
        }
        return new CommandObject<Boolean>(args, BuilderFactory.BOOLEAN);
    }
    
    public final CommandObject<String> rename(final String oldkey, final String newkey) {
        return new CommandObject<String>(this.commandArguments(Protocol.Command.RENAME).key(oldkey).key(newkey), BuilderFactory.STRING);
    }
    
    public final CommandObject<Long> renamenx(final String oldkey, final String newkey) {
        return new CommandObject<Long>(this.commandArguments(Protocol.Command.RENAMENX).key(oldkey).key(newkey), BuilderFactory.LONG);
    }
    
    public final CommandObject<String> rename(final byte[] oldkey, final byte[] newkey) {
        return new CommandObject<String>(this.commandArguments(Protocol.Command.RENAME).key(oldkey).key(newkey), BuilderFactory.STRING);
    }
    
    public final CommandObject<Long> renamenx(final byte[] oldkey, final byte[] newkey) {
        return new CommandObject<Long>(this.commandArguments(Protocol.Command.RENAMENX).key(oldkey).key(newkey), BuilderFactory.LONG);
    }
    
    public CommandObject<Long> dbSize() {
        return new CommandObject<Long>(this.commandArguments(Protocol.Command.DBSIZE), BuilderFactory.LONG);
    }
    
    public CommandObject<Set<String>> keys(final String pattern) {
        final CommandArguments args = this.commandArguments(Protocol.Command.KEYS).key(pattern);
        return new CommandObject<Set<String>>(args, BuilderFactory.STRING_SET);
    }
    
    public CommandObject<Set<byte[]>> keys(final byte[] pattern) {
        final CommandArguments args = this.commandArguments(Protocol.Command.KEYS).key(pattern);
        return new CommandObject<Set<byte[]>>(args, BuilderFactory.BINARY_SET);
    }
    
    public CommandObject<ScanResult<String>> scan(final String cursor) {
        return new CommandObject<ScanResult<String>>(this.commandArguments(Protocol.Command.SCAN).add(cursor), BuilderFactory.SCAN_RESPONSE);
    }
    
    public CommandObject<ScanResult<String>> scan(final String cursor, final ScanParams params) {
        return new CommandObject<ScanResult<String>>(this.commandArguments(Protocol.Command.SCAN).add(cursor).addParams(params), BuilderFactory.SCAN_RESPONSE);
    }
    
    public CommandObject<ScanResult<String>> scan(final String cursor, final ScanParams params, final String type) {
        return new CommandObject<ScanResult<String>>(this.commandArguments(Protocol.Command.SCAN).add(cursor).addParams(params).add(Protocol.Keyword.TYPE).add(type), BuilderFactory.SCAN_RESPONSE);
    }
    
    public CommandObject<ScanResult<byte[]>> scan(final byte[] cursor) {
        return new CommandObject<ScanResult<byte[]>>(this.commandArguments(Protocol.Command.SCAN).add(cursor), BuilderFactory.SCAN_BINARY_RESPONSE);
    }
    
    public CommandObject<ScanResult<byte[]>> scan(final byte[] cursor, final ScanParams params) {
        return new CommandObject<ScanResult<byte[]>>(this.commandArguments(Protocol.Command.SCAN).add(cursor).addParams(params), BuilderFactory.SCAN_BINARY_RESPONSE);
    }
    
    public CommandObject<ScanResult<byte[]>> scan(final byte[] cursor, final ScanParams params, final byte[] type) {
        return new CommandObject<ScanResult<byte[]>>(this.commandArguments(Protocol.Command.SCAN).add(cursor).addParams(params).add(Protocol.Keyword.TYPE).add(type), BuilderFactory.SCAN_BINARY_RESPONSE);
    }
    
    public final CommandObject<String> randomKey() {
        return new CommandObject<String>(this.commandArguments(Protocol.Command.RANDOMKEY), BuilderFactory.STRING);
    }
    
    public final CommandObject<byte[]> randomBinaryKey() {
        return new CommandObject<byte[]>(this.commandArguments(Protocol.Command.RANDOMKEY), BuilderFactory.BINARY);
    }
    
    public final CommandObject<String> set(final String key, final String value) {
        return new CommandObject<String>(this.commandArguments(Protocol.Command.SET).key(key).add(value), BuilderFactory.STRING);
    }
    
    public final CommandObject<String> set(final String key, final String value, final SetParams params) {
        return new CommandObject<String>(this.commandArguments(Protocol.Command.SET).key(key).add(value).addParams(params), BuilderFactory.STRING);
    }
    
    public final CommandObject<String> set(final byte[] key, final byte[] value) {
        return new CommandObject<String>(this.commandArguments(Protocol.Command.SET).key(key).add(value), BuilderFactory.STRING);
    }
    
    public final CommandObject<String> set(final byte[] key, final byte[] value, final SetParams params) {
        return new CommandObject<String>(this.commandArguments(Protocol.Command.SET).key(key).add(value).addParams(params), BuilderFactory.STRING);
    }
    
    public final CommandObject<String> get(final String key) {
        return new CommandObject<String>(this.commandArguments(Protocol.Command.GET).key(key), BuilderFactory.STRING);
    }
    
    public final CommandObject<String> setGet(final String key, final String value, final SetParams params) {
        return new CommandObject<String>(this.commandArguments(Protocol.Command.SET).key(key).add(value).addParams(params).add(Protocol.Keyword.GET), BuilderFactory.STRING);
    }
    
    public final CommandObject<String> getDel(final String key) {
        return new CommandObject<String>(this.commandArguments(Protocol.Command.GETDEL).key(key), BuilderFactory.STRING);
    }
    
    public final CommandObject<String> getEx(final String key, final GetExParams params) {
        return new CommandObject<String>(this.commandArguments(Protocol.Command.GETEX).key(key).addParams(params), BuilderFactory.STRING);
    }
    
    public final CommandObject<byte[]> get(final byte[] key) {
        return new CommandObject<byte[]>(this.commandArguments(Protocol.Command.GET).key(key), BuilderFactory.BINARY);
    }
    
    public final CommandObject<byte[]> setGet(final byte[] key, final byte[] value, final SetParams params) {
        return new CommandObject<byte[]>(this.commandArguments(Protocol.Command.SET).key(key).add(value).addParams(params).add(Protocol.Keyword.GET), BuilderFactory.BINARY);
    }
    
    public final CommandObject<byte[]> getDel(final byte[] key) {
        return new CommandObject<byte[]>(this.commandArguments(Protocol.Command.GETDEL).key(key), BuilderFactory.BINARY);
    }
    
    public final CommandObject<byte[]> getEx(final byte[] key, final GetExParams params) {
        return new CommandObject<byte[]>(this.commandArguments(Protocol.Command.GETEX).key(key).addParams(params), BuilderFactory.BINARY);
    }
    
    public final CommandObject<String> getSet(final String key, final String value) {
        return new CommandObject<String>(this.commandArguments(Protocol.Command.GETSET).key(key).add(value), BuilderFactory.STRING);
    }
    
    public final CommandObject<byte[]> getSet(final byte[] key, final byte[] value) {
        return new CommandObject<byte[]>(this.commandArguments(Protocol.Command.GETSET).key(key).add(value), BuilderFactory.BINARY);
    }
    
    public final CommandObject<Long> setnx(final String key, final String value) {
        return new CommandObject<Long>(this.commandArguments(Protocol.Command.SETNX).key(key).add(value), BuilderFactory.LONG);
    }
    
    public final CommandObject<String> setex(final String key, final long seconds, final String value) {
        return new CommandObject<String>(this.commandArguments(Protocol.Command.SETEX).key(key).add(seconds).add(value), BuilderFactory.STRING);
    }
    
    public final CommandObject<String> psetex(final String key, final long milliseconds, final String value) {
        return new CommandObject<String>(this.commandArguments(Protocol.Command.PSETEX).key(key).add(milliseconds).add(value), BuilderFactory.STRING);
    }
    
    public final CommandObject<Long> setnx(final byte[] key, final byte[] value) {
        return new CommandObject<Long>(this.commandArguments(Protocol.Command.SETNX).key(key).add(value), BuilderFactory.LONG);
    }
    
    public final CommandObject<String> setex(final byte[] key, final long seconds, final byte[] value) {
        return new CommandObject<String>(this.commandArguments(Protocol.Command.SETEX).key(key).add(seconds).add(value), BuilderFactory.STRING);
    }
    
    public final CommandObject<String> psetex(final byte[] key, final long milliseconds, final byte[] value) {
        return new CommandObject<String>(this.commandArguments(Protocol.Command.PSETEX).key(key).add(milliseconds).add(value), BuilderFactory.STRING);
    }
    
    public final CommandObject<Boolean> setbit(final String key, final long offset, final boolean value) {
        return new CommandObject<Boolean>(this.commandArguments(Protocol.Command.SETBIT).key(key).add(offset).add(value), BuilderFactory.BOOLEAN);
    }
    
    public final CommandObject<Boolean> setbit(final byte[] key, final long offset, final boolean value) {
        return new CommandObject<Boolean>(this.commandArguments(Protocol.Command.SETBIT).key(key).add(offset).add(value), BuilderFactory.BOOLEAN);
    }
    
    public final CommandObject<Boolean> getbit(final String key, final long offset) {
        return new CommandObject<Boolean>(this.commandArguments(Protocol.Command.GETBIT).key(key).add(offset), BuilderFactory.BOOLEAN);
    }
    
    public final CommandObject<Boolean> getbit(final byte[] key, final long offset) {
        return new CommandObject<Boolean>(this.commandArguments(Protocol.Command.GETBIT).key(key).add(offset), BuilderFactory.BOOLEAN);
    }
    
    public final CommandObject<Long> setrange(final String key, final long offset, final String value) {
        return new CommandObject<Long>(this.commandArguments(Protocol.Command.SETRANGE).key(key).add(offset).add(value), BuilderFactory.LONG);
    }
    
    public final CommandObject<Long> setrange(final byte[] key, final long offset, final byte[] value) {
        return new CommandObject<Long>(this.commandArguments(Protocol.Command.SETRANGE).key(key).add(offset).add(value), BuilderFactory.LONG);
    }
    
    public final CommandObject<String> getrange(final String key, final long startOffset, final long endOffset) {
        return new CommandObject<String>(this.commandArguments(Protocol.Command.GETRANGE).key(key).add(startOffset).add(endOffset), BuilderFactory.STRING);
    }
    
    public final CommandObject<byte[]> getrange(final byte[] key, final long startOffset, final long endOffset) {
        return new CommandObject<byte[]>(this.commandArguments(Protocol.Command.GETRANGE).key(key).add(startOffset).add(endOffset), BuilderFactory.BINARY);
    }
    
    public final CommandObject<List<String>> mget(final String... keys) {
        return new CommandObject<List<String>>(this.commandArguments(Protocol.Command.MGET).keys((Object[])keys), BuilderFactory.STRING_LIST);
    }
    
    public final CommandObject<List<byte[]>> mget(final byte[]... keys) {
        return new CommandObject<List<byte[]>>(this.commandArguments(Protocol.Command.MGET).keys((Object[])keys), BuilderFactory.BINARY_LIST);
    }
    
    public final CommandObject<String> mset(final String... keysvalues) {
        return new CommandObject<String>(this.addFlatKeyValueArgs(this.commandArguments(Protocol.Command.MSET), keysvalues), BuilderFactory.STRING);
    }
    
    public final CommandObject<Long> msetnx(final String... keysvalues) {
        return new CommandObject<Long>(this.addFlatKeyValueArgs(this.commandArguments(Protocol.Command.MSETNX), keysvalues), BuilderFactory.LONG);
    }
    
    public final CommandObject<String> mset(final byte[]... keysvalues) {
        return new CommandObject<String>(this.addFlatKeyValueArgs(this.commandArguments(Protocol.Command.MSET), keysvalues), BuilderFactory.STRING);
    }
    
    public final CommandObject<Long> msetnx(final byte[]... keysvalues) {
        return new CommandObject<Long>(this.addFlatKeyValueArgs(this.commandArguments(Protocol.Command.MSETNX), keysvalues), BuilderFactory.LONG);
    }
    
    public final CommandObject<Long> incr(final String key) {
        return new CommandObject<Long>(this.commandArguments(Protocol.Command.INCR).key(key), BuilderFactory.LONG);
    }
    
    public final CommandObject<Long> incrBy(final String key, final long increment) {
        return new CommandObject<Long>(this.commandArguments(Protocol.Command.INCRBY).key(key).add(increment), BuilderFactory.LONG);
    }
    
    public final CommandObject<Double> incrByFloat(final String key, final double increment) {
        return new CommandObject<Double>(this.commandArguments(Protocol.Command.INCRBYFLOAT).key(key).add(increment), BuilderFactory.DOUBLE);
    }
    
    public final CommandObject<Long> incr(final byte[] key) {
        return new CommandObject<Long>(this.commandArguments(Protocol.Command.INCR).key(key), BuilderFactory.LONG);
    }
    
    public final CommandObject<Long> incrBy(final byte[] key, final long increment) {
        return new CommandObject<Long>(this.commandArguments(Protocol.Command.INCRBY).key(key).add(increment), BuilderFactory.LONG);
    }
    
    public final CommandObject<Double> incrByFloat(final byte[] key, final double increment) {
        return new CommandObject<Double>(this.commandArguments(Protocol.Command.INCRBYFLOAT).key(key).add(increment), BuilderFactory.DOUBLE);
    }
    
    public final CommandObject<Long> decr(final String key) {
        return new CommandObject<Long>(this.commandArguments(Protocol.Command.DECR).key(key), BuilderFactory.LONG);
    }
    
    public final CommandObject<Long> decrBy(final String key, final long decrement) {
        return new CommandObject<Long>(this.commandArguments(Protocol.Command.DECRBY).key(key).add(decrement), BuilderFactory.LONG);
    }
    
    public final CommandObject<Long> decr(final byte[] key) {
        return new CommandObject<Long>(this.commandArguments(Protocol.Command.DECR).key(key), BuilderFactory.LONG);
    }
    
    public final CommandObject<Long> decrBy(final byte[] key, final long decrement) {
        return new CommandObject<Long>(this.commandArguments(Protocol.Command.DECRBY).key(key).add(decrement), BuilderFactory.LONG);
    }
    
    public final CommandObject<Long> append(final String key, final String value) {
        return new CommandObject<Long>(this.commandArguments(Protocol.Command.APPEND).key(key).add(value), BuilderFactory.LONG);
    }
    
    public final CommandObject<Long> append(final byte[] key, final byte[] value) {
        return new CommandObject<Long>(this.commandArguments(Protocol.Command.APPEND).key(key).add(value), BuilderFactory.LONG);
    }
    
    public final CommandObject<String> substr(final String key, final int start, final int end) {
        return new CommandObject<String>(this.commandArguments(Protocol.Command.SUBSTR).key(key).add(start).add(end), BuilderFactory.STRING);
    }
    
    public final CommandObject<byte[]> substr(final byte[] key, final int start, final int end) {
        return new CommandObject<byte[]>(this.commandArguments(Protocol.Command.SUBSTR).key(key).add(start).add(end), BuilderFactory.BINARY);
    }
    
    public final CommandObject<Long> strlen(final String key) {
        return new CommandObject<Long>(this.commandArguments(Protocol.Command.STRLEN).key(key), BuilderFactory.LONG);
    }
    
    public final CommandObject<Long> strlen(final byte[] key) {
        return new CommandObject<Long>(this.commandArguments(Protocol.Command.STRLEN).key(key), BuilderFactory.LONG);
    }
    
    public final CommandObject<Long> bitcount(final String key) {
        return new CommandObject<Long>(this.commandArguments(Protocol.Command.BITCOUNT).key(key), BuilderFactory.LONG);
    }
    
    public final CommandObject<Long> bitcount(final String key, final long start, final long end) {
        return new CommandObject<Long>(this.commandArguments(Protocol.Command.BITCOUNT).key(key).add(start).add(end), BuilderFactory.LONG);
    }
    
    public final CommandObject<Long> bitcount(final String key, final long start, final long end, final BitCountOption option) {
        return new CommandObject<Long>(this.commandArguments(Protocol.Command.BITCOUNT).key(key).add(start).add(end).add(option), BuilderFactory.LONG);
    }
    
    public final CommandObject<Long> bitcount(final byte[] key) {
        return new CommandObject<Long>(this.commandArguments(Protocol.Command.BITCOUNT).key(key), BuilderFactory.LONG);
    }
    
    public final CommandObject<Long> bitcount(final byte[] key, final long start, final long end) {
        return new CommandObject<Long>(this.commandArguments(Protocol.Command.BITCOUNT).key(key).add(start).add(end), BuilderFactory.LONG);
    }
    
    public final CommandObject<Long> bitcount(final byte[] key, final long start, final long end, final BitCountOption option) {
        return new CommandObject<Long>(this.commandArguments(Protocol.Command.BITCOUNT).key(key).add(start).add(end).add(option), BuilderFactory.LONG);
    }
    
    public final CommandObject<Long> bitpos(final String key, final boolean value) {
        return new CommandObject<Long>(this.commandArguments(Protocol.Command.BITPOS).key(key).add((int)(value ? 1 : 0)), BuilderFactory.LONG);
    }
    
    public final CommandObject<Long> bitpos(final String key, final boolean value, final BitPosParams params) {
        return new CommandObject<Long>(this.commandArguments(Protocol.Command.BITPOS).key(key).add((int)(value ? 1 : 0)).addParams(params), BuilderFactory.LONG);
    }
    
    public final CommandObject<Long> bitpos(final byte[] key, final boolean value) {
        return new CommandObject<Long>(this.commandArguments(Protocol.Command.BITPOS).key(key).add((int)(value ? 1 : 0)), BuilderFactory.LONG);
    }
    
    public final CommandObject<Long> bitpos(final byte[] key, final boolean value, final BitPosParams params) {
        return new CommandObject<Long>(this.commandArguments(Protocol.Command.BITPOS).key(key).add((int)(value ? 1 : 0)).addParams(params), BuilderFactory.LONG);
    }
    
    public final CommandObject<List<Long>> bitfield(final String key, final String... arguments) {
        return new CommandObject<List<Long>>(this.commandArguments(Protocol.Command.BITFIELD).key(key).addObjects((Object[])arguments), BuilderFactory.LONG_LIST);
    }
    
    public final CommandObject<List<Long>> bitfieldReadonly(final String key, final String... arguments) {
        return new CommandObject<List<Long>>(this.commandArguments(Protocol.Command.BITFIELD_RO).key(key).addObjects((Object[])arguments), BuilderFactory.LONG_LIST);
    }
    
    public final CommandObject<List<Long>> bitfield(final byte[] key, final byte[]... arguments) {
        return new CommandObject<List<Long>>(this.commandArguments(Protocol.Command.BITFIELD).key(key).addObjects((Object[])arguments), BuilderFactory.LONG_LIST);
    }
    
    public final CommandObject<List<Long>> bitfieldReadonly(final byte[] key, final byte[]... arguments) {
        return new CommandObject<List<Long>>(this.commandArguments(Protocol.Command.BITFIELD_RO).key(key).addObjects((Object[])arguments), BuilderFactory.LONG_LIST);
    }
    
    public final CommandObject<Long> bitop(final BitOP op, final String destKey, final String... srcKeys) {
        return new CommandObject<Long>(this.commandArguments(Protocol.Command.BITOP).add(op).key(destKey).keys((Object[])srcKeys), BuilderFactory.LONG);
    }
    
    public final CommandObject<Long> bitop(final BitOP op, final byte[] destKey, final byte[]... srcKeys) {
        return new CommandObject<Long>(this.commandArguments(Protocol.Command.BITOP).add(op).key(destKey).keys((Object[])srcKeys), BuilderFactory.LONG);
    }
    
    @Deprecated
    public final CommandObject<LCSMatchResult> strAlgoLCSKeys(final String keyA, final String keyB, final StrAlgoLCSParams params) {
        return new CommandObject<LCSMatchResult>(this.commandArguments(Protocol.Command.STRALGO).add(Protocol.Keyword.LCS).add(Protocol.Keyword.KEYS).key(keyA).key(keyB).addParams(params), BuilderFactory.STR_ALGO_LCS_RESULT_BUILDER);
    }
    
    @Deprecated
    public final CommandObject<LCSMatchResult> strAlgoLCSKeys(final byte[] keyA, final byte[] keyB, final StrAlgoLCSParams params) {
        return new CommandObject<LCSMatchResult>(this.commandArguments(Protocol.Command.STRALGO).add(Protocol.Keyword.LCS).add(Protocol.Keyword.KEYS).key(keyA).key(keyB).addParams(params), BuilderFactory.STR_ALGO_LCS_RESULT_BUILDER);
    }
    
    public final CommandObject<LCSMatchResult> lcs(final String keyA, final String keyB, final LCSParams params) {
        return new CommandObject<LCSMatchResult>(this.commandArguments(Protocol.Command.LCS).key(keyA).key(keyB).addParams(params), BuilderFactory.STR_ALGO_LCS_RESULT_BUILDER);
    }
    
    public final CommandObject<LCSMatchResult> lcs(final byte[] keyA, final byte[] keyB, final LCSParams params) {
        return new CommandObject<LCSMatchResult>(this.commandArguments(Protocol.Command.LCS).key(keyA).key(keyB).addParams(params), BuilderFactory.STR_ALGO_LCS_RESULT_BUILDER);
    }
    
    public final CommandObject<Long> rpush(final String key, final String... strings) {
        return new CommandObject<Long>(this.commandArguments(Protocol.Command.RPUSH).key(key).addObjects((Object[])strings), BuilderFactory.LONG);
    }
    
    public final CommandObject<Long> rpush(final byte[] key, final byte[]... strings) {
        return new CommandObject<Long>(this.commandArguments(Protocol.Command.RPUSH).key(key).addObjects((Object[])strings), BuilderFactory.LONG);
    }
    
    public final CommandObject<Long> lpush(final String key, final String... strings) {
        return new CommandObject<Long>(this.commandArguments(Protocol.Command.LPUSH).key(key).addObjects((Object[])strings), BuilderFactory.LONG);
    }
    
    public final CommandObject<Long> lpush(final byte[] key, final byte[]... strings) {
        return new CommandObject<Long>(this.commandArguments(Protocol.Command.LPUSH).key(key).addObjects((Object[])strings), BuilderFactory.LONG);
    }
    
    public final CommandObject<Long> llen(final String key) {
        return new CommandObject<Long>(this.commandArguments(Protocol.Command.LLEN).key(key), BuilderFactory.LONG);
    }
    
    public final CommandObject<Long> llen(final byte[] key) {
        return new CommandObject<Long>(this.commandArguments(Protocol.Command.LLEN).key(key), BuilderFactory.LONG);
    }
    
    public final CommandObject<List<String>> lrange(final String key, final long start, final long stop) {
        return new CommandObject<List<String>>(this.commandArguments(Protocol.Command.LRANGE).key(key).add(start).add(stop), BuilderFactory.STRING_LIST);
    }
    
    public final CommandObject<List<byte[]>> lrange(final byte[] key, final long start, final long stop) {
        return new CommandObject<List<byte[]>>(this.commandArguments(Protocol.Command.LRANGE).key(key).add(start).add(stop), BuilderFactory.BINARY_LIST);
    }
    
    public final CommandObject<String> ltrim(final String key, final long start, final long stop) {
        return new CommandObject<String>(this.commandArguments(Protocol.Command.LTRIM).key(key).add(start).add(stop), BuilderFactory.STRING);
    }
    
    public final CommandObject<String> ltrim(final byte[] key, final long start, final long stop) {
        return new CommandObject<String>(this.commandArguments(Protocol.Command.LTRIM).key(key).add(start).add(stop), BuilderFactory.STRING);
    }
    
    public final CommandObject<String> lindex(final String key, final long index) {
        return new CommandObject<String>(this.commandArguments(Protocol.Command.LINDEX).key(key).add(index), BuilderFactory.STRING);
    }
    
    public final CommandObject<byte[]> lindex(final byte[] key, final long index) {
        return new CommandObject<byte[]>(this.commandArguments(Protocol.Command.LINDEX).key(key).add(index), BuilderFactory.BINARY);
    }
    
    public final CommandObject<String> lset(final String key, final long index, final String value) {
        return new CommandObject<String>(this.commandArguments(Protocol.Command.LSET).key(key).add(index).add(value), BuilderFactory.STRING);
    }
    
    public final CommandObject<String> lset(final byte[] key, final long index, final byte[] value) {
        return new CommandObject<String>(this.commandArguments(Protocol.Command.LSET).key(key).add(index).add(value), BuilderFactory.STRING);
    }
    
    public final CommandObject<Long> lrem(final String key, final long count, final String value) {
        return new CommandObject<Long>(this.commandArguments(Protocol.Command.LREM).key(key).add(count).add(value), BuilderFactory.LONG);
    }
    
    public final CommandObject<Long> lrem(final byte[] key, final long count, final byte[] value) {
        return new CommandObject<Long>(this.commandArguments(Protocol.Command.LREM).key(key).add(count).add(value), BuilderFactory.LONG);
    }
    
    public final CommandObject<String> lpop(final String key) {
        return new CommandObject<String>(this.commandArguments(Protocol.Command.LPOP).key(key), BuilderFactory.STRING);
    }
    
    public final CommandObject<List<String>> lpop(final String key, final int count) {
        return new CommandObject<List<String>>(this.commandArguments(Protocol.Command.LPOP).key(key).add(count), BuilderFactory.STRING_LIST);
    }
    
    public final CommandObject<byte[]> lpop(final byte[] key) {
        return new CommandObject<byte[]>(this.commandArguments(Protocol.Command.LPOP).key(key), BuilderFactory.BINARY);
    }
    
    public final CommandObject<List<byte[]>> lpop(final byte[] key, final int count) {
        return new CommandObject<List<byte[]>>(this.commandArguments(Protocol.Command.LPOP).key(key).add(count), BuilderFactory.BINARY_LIST);
    }
    
    public final CommandObject<String> rpop(final String key) {
        return new CommandObject<String>(this.commandArguments(Protocol.Command.RPOP).key(key), BuilderFactory.STRING);
    }
    
    public final CommandObject<List<String>> rpop(final String key, final int count) {
        return new CommandObject<List<String>>(this.commandArguments(Protocol.Command.RPOP).key(key).add(count), BuilderFactory.STRING_LIST);
    }
    
    public final CommandObject<byte[]> rpop(final byte[] key) {
        return new CommandObject<byte[]>(this.commandArguments(Protocol.Command.RPOP).key(key), BuilderFactory.BINARY);
    }
    
    public final CommandObject<List<byte[]>> rpop(final byte[] key, final int count) {
        return new CommandObject<List<byte[]>>(this.commandArguments(Protocol.Command.RPOP).key(key).add(count), BuilderFactory.BINARY_LIST);
    }
    
    public final CommandObject<Long> lpos(final String key, final String element) {
        return new CommandObject<Long>(this.commandArguments(Protocol.Command.LPOS).key(key).add(element), BuilderFactory.LONG);
    }
    
    public final CommandObject<Long> lpos(final String key, final String element, final LPosParams params) {
        return new CommandObject<Long>(this.commandArguments(Protocol.Command.LPOS).key(key).add(element).addParams(params), BuilderFactory.LONG);
    }
    
    public final CommandObject<List<Long>> lpos(final String key, final String element, final LPosParams params, final long count) {
        return new CommandObject<List<Long>>(this.commandArguments(Protocol.Command.LPOS).key(key).add(element).addParams(params).add(Protocol.Keyword.COUNT).add(count), BuilderFactory.LONG_LIST);
    }
    
    public final CommandObject<Long> lpos(final byte[] key, final byte[] element) {
        return new CommandObject<Long>(this.commandArguments(Protocol.Command.LPOS).key(key).add(element), BuilderFactory.LONG);
    }
    
    public final CommandObject<Long> lpos(final byte[] key, final byte[] element, final LPosParams params) {
        return new CommandObject<Long>(this.commandArguments(Protocol.Command.LPOS).key(key).add(element).addParams(params), BuilderFactory.LONG);
    }
    
    public final CommandObject<List<Long>> lpos(final byte[] key, final byte[] element, final LPosParams params, final long count) {
        return new CommandObject<List<Long>>(this.commandArguments(Protocol.Command.LPOS).key(key).add(element).addParams(params).add(Protocol.Keyword.COUNT).add(count), BuilderFactory.LONG_LIST);
    }
    
    public final CommandObject<Long> linsert(final String key, final ListPosition where, final String pivot, final String value) {
        return new CommandObject<Long>(this.commandArguments(Protocol.Command.LINSERT).key(key).add(where).add(pivot).add(value), BuilderFactory.LONG);
    }
    
    public final CommandObject<Long> linsert(final byte[] key, final ListPosition where, final byte[] pivot, final byte[] value) {
        return new CommandObject<Long>(this.commandArguments(Protocol.Command.LINSERT).key(key).add(where).add(pivot).add(value), BuilderFactory.LONG);
    }
    
    public final CommandObject<Long> lpushx(final String key, final String... strings) {
        return new CommandObject<Long>(this.commandArguments(Protocol.Command.LPUSHX).key(key).addObjects((Object[])strings), BuilderFactory.LONG);
    }
    
    public final CommandObject<Long> rpushx(final String key, final String... strings) {
        return new CommandObject<Long>(this.commandArguments(Protocol.Command.RPUSHX).key(key).addObjects((Object[])strings), BuilderFactory.LONG);
    }
    
    public final CommandObject<Long> lpushx(final byte[] key, final byte[]... args) {
        return new CommandObject<Long>(this.commandArguments(Protocol.Command.LPUSHX).key(key).addObjects((Object[])args), BuilderFactory.LONG);
    }
    
    public final CommandObject<Long> rpushx(final byte[] key, final byte[]... args) {
        return new CommandObject<Long>(this.commandArguments(Protocol.Command.RPUSHX).key(key).addObjects((Object[])args), BuilderFactory.LONG);
    }
    
    public final CommandObject<List<String>> blpop(final int timeout, final String key) {
        return new CommandObject<List<String>>(this.commandArguments(Protocol.Command.BLPOP).blocking().key(key).add(timeout), BuilderFactory.STRING_LIST);
    }
    
    public final CommandObject<List<String>> blpop(final int timeout, final String... keys) {
        return new CommandObject<List<String>>(this.commandArguments(Protocol.Command.BLPOP).blocking().keys((Object[])keys).add(timeout), BuilderFactory.STRING_LIST);
    }
    
    public final CommandObject<KeyedListElement> blpop(final double timeout, final String key) {
        return new CommandObject<KeyedListElement>(this.commandArguments(Protocol.Command.BLPOP).blocking().key(key).add(timeout), BuilderFactory.KEYED_LIST_ELEMENT);
    }
    
    public final CommandObject<KeyedListElement> blpop(final double timeout, final String... keys) {
        return new CommandObject<KeyedListElement>(this.commandArguments(Protocol.Command.BLPOP).blocking().keys((Object[])keys).add(timeout), BuilderFactory.KEYED_LIST_ELEMENT);
    }
    
    public final CommandObject<List<byte[]>> blpop(final int timeout, final byte[]... keys) {
        return new CommandObject<List<byte[]>>(this.commandArguments(Protocol.Command.BLPOP).blocking().keys((Object[])keys).add(timeout), BuilderFactory.BINARY_LIST);
    }
    
    public final CommandObject<List<byte[]>> blpop(final double timeout, final byte[]... keys) {
        return new CommandObject<List<byte[]>>(this.commandArguments(Protocol.Command.BLPOP).blocking().keys((Object[])keys).add(timeout), BuilderFactory.BINARY_LIST);
    }
    
    public final CommandObject<List<String>> brpop(final int timeout, final String key) {
        return new CommandObject<List<String>>(this.commandArguments(Protocol.Command.BRPOP).blocking().key(key).add(timeout), BuilderFactory.STRING_LIST);
    }
    
    public final CommandObject<List<String>> brpop(final int timeout, final String... keys) {
        return new CommandObject<List<String>>(this.commandArguments(Protocol.Command.BRPOP).blocking().keys((Object[])keys).add(timeout), BuilderFactory.STRING_LIST);
    }
    
    public final CommandObject<KeyedListElement> brpop(final double timeout, final String key) {
        return new CommandObject<KeyedListElement>(this.commandArguments(Protocol.Command.BRPOP).blocking().key(key).add(timeout), BuilderFactory.KEYED_LIST_ELEMENT);
    }
    
    public final CommandObject<KeyedListElement> brpop(final double timeout, final String... keys) {
        return new CommandObject<KeyedListElement>(this.commandArguments(Protocol.Command.BRPOP).blocking().keys((Object[])keys).add(timeout), BuilderFactory.KEYED_LIST_ELEMENT);
    }
    
    public final CommandObject<List<byte[]>> brpop(final int timeout, final byte[]... keys) {
        return new CommandObject<List<byte[]>>(this.commandArguments(Protocol.Command.BRPOP).blocking().keys((Object[])keys).add(timeout), BuilderFactory.BINARY_LIST);
    }
    
    public final CommandObject<List<byte[]>> brpop(final double timeout, final byte[]... keys) {
        return new CommandObject<List<byte[]>>(this.commandArguments(Protocol.Command.BRPOP).blocking().keys((Object[])keys).add(timeout), BuilderFactory.BINARY_LIST);
    }
    
    public final CommandObject<String> rpoplpush(final String srckey, final String dstkey) {
        return new CommandObject<String>(this.commandArguments(Protocol.Command.RPOPLPUSH).key(srckey).key(dstkey), BuilderFactory.STRING);
    }
    
    public final CommandObject<String> brpoplpush(final String source, final String destination, final int timeout) {
        return new CommandObject<String>(this.commandArguments(Protocol.Command.BRPOPLPUSH).blocking().key(source).key(destination).add(timeout), BuilderFactory.STRING);
    }
    
    public final CommandObject<byte[]> rpoplpush(final byte[] srckey, final byte[] dstkey) {
        return new CommandObject<byte[]>(this.commandArguments(Protocol.Command.RPOPLPUSH).key(srckey).key(dstkey), BuilderFactory.BINARY);
    }
    
    public final CommandObject<byte[]> brpoplpush(final byte[] source, final byte[] destination, final int timeout) {
        return new CommandObject<byte[]>(this.commandArguments(Protocol.Command.BRPOPLPUSH).blocking().key(source).key(destination).add(timeout), BuilderFactory.BINARY);
    }
    
    public final CommandObject<String> lmove(final String srcKey, final String dstKey, final ListDirection from, final ListDirection to) {
        return new CommandObject<String>(this.commandArguments(Protocol.Command.LMOVE).key(srcKey).key(dstKey).add(from).add(to), BuilderFactory.STRING);
    }
    
    public final CommandObject<String> blmove(final String srcKey, final String dstKey, final ListDirection from, final ListDirection to, final double timeout) {
        return new CommandObject<String>(this.commandArguments(Protocol.Command.BLMOVE).blocking().key(srcKey).key(dstKey).add(from).add(to).add(timeout), BuilderFactory.STRING);
    }
    
    public final CommandObject<byte[]> lmove(final byte[] srcKey, final byte[] dstKey, final ListDirection from, final ListDirection to) {
        return new CommandObject<byte[]>(this.commandArguments(Protocol.Command.LMOVE).key(srcKey).key(dstKey).add(from).add(to), BuilderFactory.BINARY);
    }
    
    public final CommandObject<byte[]> blmove(final byte[] srcKey, final byte[] dstKey, final ListDirection from, final ListDirection to, final double timeout) {
        return new CommandObject<byte[]>(this.commandArguments(Protocol.Command.BLMOVE).blocking().key(srcKey).key(dstKey).add(from).add(to).add(timeout), BuilderFactory.BINARY);
    }
    
    public final CommandObject<KeyValue<String, List<String>>> lmpop(final ListDirection direction, final String... keys) {
        return new CommandObject<KeyValue<String, List<String>>>(this.commandArguments(Protocol.Command.LMPOP).add(keys.length).keys((Object[])keys).add(direction), BuilderFactory.KEYED_STRING_LIST);
    }
    
    public final CommandObject<KeyValue<String, List<String>>> lmpop(final ListDirection direction, final int count, final String... keys) {
        return new CommandObject<KeyValue<String, List<String>>>(this.commandArguments(Protocol.Command.LMPOP).add(keys.length).keys((Object[])keys).add(direction).add(Protocol.Keyword.COUNT).add(count), BuilderFactory.KEYED_STRING_LIST);
    }
    
    public final CommandObject<KeyValue<String, List<String>>> blmpop(final long timeout, final ListDirection direction, final String... keys) {
        return new CommandObject<KeyValue<String, List<String>>>(this.commandArguments(Protocol.Command.BLMPOP).blocking().add(timeout).add(keys.length).keys((Object[])keys).add(direction), BuilderFactory.KEYED_STRING_LIST);
    }
    
    public final CommandObject<KeyValue<String, List<String>>> blmpop(final long timeout, final ListDirection direction, final int count, final String... keys) {
        return new CommandObject<KeyValue<String, List<String>>>(this.commandArguments(Protocol.Command.BLMPOP).blocking().add(timeout).add(keys.length).keys((Object[])keys).add(direction).add(Protocol.Keyword.COUNT).add(count), BuilderFactory.KEYED_STRING_LIST);
    }
    
    public final CommandObject<KeyValue<byte[], List<byte[]>>> lmpop(final ListDirection direction, final byte[]... keys) {
        return new CommandObject<KeyValue<byte[], List<byte[]>>>(this.commandArguments(Protocol.Command.LMPOP).add(keys.length).keys((Object[])keys).add(direction), BuilderFactory.KEYED_BINARY_LIST);
    }
    
    public final CommandObject<KeyValue<byte[], List<byte[]>>> lmpop(final ListDirection direction, final int count, final byte[]... keys) {
        return new CommandObject<KeyValue<byte[], List<byte[]>>>(this.commandArguments(Protocol.Command.LMPOP).add(keys.length).keys((Object[])keys).add(direction).add(Protocol.Keyword.COUNT).add(count), BuilderFactory.KEYED_BINARY_LIST);
    }
    
    public final CommandObject<KeyValue<byte[], List<byte[]>>> blmpop(final long timeout, final ListDirection direction, final byte[]... keys) {
        return new CommandObject<KeyValue<byte[], List<byte[]>>>(this.commandArguments(Protocol.Command.BLMPOP).blocking().add(timeout).add(keys.length).keys((Object[])keys).add(direction), BuilderFactory.KEYED_BINARY_LIST);
    }
    
    public final CommandObject<KeyValue<byte[], List<byte[]>>> blmpop(final long timeout, final ListDirection direction, final int count, final byte[]... keys) {
        return new CommandObject<KeyValue<byte[], List<byte[]>>>(this.commandArguments(Protocol.Command.BLMPOP).blocking().add(timeout).add(keys.length).keys((Object[])keys).add(direction).add(Protocol.Keyword.COUNT).add(count), BuilderFactory.KEYED_BINARY_LIST);
    }
    
    public final CommandObject<Long> hset(final String key, final String field, final String value) {
        return new CommandObject<Long>(this.commandArguments(Protocol.Command.HSET).key(key).add(field).add(value), BuilderFactory.LONG);
    }
    
    public final CommandObject<Long> hset(final String key, final Map<String, String> hash) {
        return new CommandObject<Long>(this.addFlatMapArgs(this.commandArguments(Protocol.Command.HSET).key(key), hash), BuilderFactory.LONG);
    }
    
    public final CommandObject<String> hget(final String key, final String field) {
        return new CommandObject<String>(this.commandArguments(Protocol.Command.HGET).key(key).add(field), BuilderFactory.STRING);
    }
    
    public final CommandObject<Long> hsetnx(final String key, final String field, final String value) {
        return new CommandObject<Long>(this.commandArguments(Protocol.Command.HSETNX).key(key).add(field).add(value), BuilderFactory.LONG);
    }
    
    public final CommandObject<String> hmset(final String key, final Map<String, String> hash) {
        return new CommandObject<String>(this.addFlatMapArgs(this.commandArguments(Protocol.Command.HMSET).key(key), hash), BuilderFactory.STRING);
    }
    
    public final CommandObject<List<String>> hmget(final String key, final String... fields) {
        return new CommandObject<List<String>>(this.commandArguments(Protocol.Command.HMGET).key(key).addObjects((Object[])fields), BuilderFactory.STRING_LIST);
    }
    
    public final CommandObject<Long> hset(final byte[] key, final byte[] field, final byte[] value) {
        return new CommandObject<Long>(this.commandArguments(Protocol.Command.HSET).key(key).add(field).add(value), BuilderFactory.LONG);
    }
    
    public final CommandObject<Long> hset(final byte[] key, final Map<byte[], byte[]> hash) {
        return new CommandObject<Long>(this.addFlatMapArgs(this.commandArguments(Protocol.Command.HSET).key(key), hash), BuilderFactory.LONG);
    }
    
    public final CommandObject<byte[]> hget(final byte[] key, final byte[] field) {
        return new CommandObject<byte[]>(this.commandArguments(Protocol.Command.HGET).key(key).add(field), BuilderFactory.BINARY);
    }
    
    public final CommandObject<Long> hsetnx(final byte[] key, final byte[] field, final byte[] value) {
        return new CommandObject<Long>(this.commandArguments(Protocol.Command.HSETNX).key(key).add(field).add(value), BuilderFactory.LONG);
    }
    
    public final CommandObject<String> hmset(final byte[] key, final Map<byte[], byte[]> hash) {
        return new CommandObject<String>(this.addFlatMapArgs(this.commandArguments(Protocol.Command.HMSET).key(key), hash), BuilderFactory.STRING);
    }
    
    public final CommandObject<List<byte[]>> hmget(final byte[] key, final byte[]... fields) {
        return new CommandObject<List<byte[]>>(this.commandArguments(Protocol.Command.HMGET).key(key).addObjects((Object[])fields), BuilderFactory.BINARY_LIST);
    }
    
    public final CommandObject<Long> hincrBy(final String key, final String field, final long value) {
        return new CommandObject<Long>(this.commandArguments(Protocol.Command.HINCRBY).key(key).add(field).add(value), BuilderFactory.LONG);
    }
    
    public final CommandObject<Double> hincrByFloat(final String key, final String field, final double value) {
        return new CommandObject<Double>(this.commandArguments(Protocol.Command.HINCRBYFLOAT).key(key).add(field).add(value), BuilderFactory.DOUBLE);
    }
    
    public final CommandObject<Boolean> hexists(final String key, final String field) {
        return new CommandObject<Boolean>(this.commandArguments(Protocol.Command.HEXISTS).key(key).add(field), BuilderFactory.BOOLEAN);
    }
    
    public final CommandObject<Long> hdel(final String key, final String... field) {
        return new CommandObject<Long>(this.commandArguments(Protocol.Command.HDEL).key(key).addObjects((Object[])field), BuilderFactory.LONG);
    }
    
    public final CommandObject<Long> hlen(final String key) {
        return new CommandObject<Long>(this.commandArguments(Protocol.Command.HLEN).key(key), BuilderFactory.LONG);
    }
    
    public final CommandObject<Long> hincrBy(final byte[] key, final byte[] field, final long value) {
        return new CommandObject<Long>(this.commandArguments(Protocol.Command.HINCRBY).key(key).add(field).add(value), BuilderFactory.LONG);
    }
    
    public final CommandObject<Double> hincrByFloat(final byte[] key, final byte[] field, final double value) {
        return new CommandObject<Double>(this.commandArguments(Protocol.Command.HINCRBYFLOAT).key(key).add(field).add(value), BuilderFactory.DOUBLE);
    }
    
    public final CommandObject<Boolean> hexists(final byte[] key, final byte[] field) {
        return new CommandObject<Boolean>(this.commandArguments(Protocol.Command.HEXISTS).key(key).add(field), BuilderFactory.BOOLEAN);
    }
    
    public final CommandObject<Long> hdel(final byte[] key, final byte[]... field) {
        return new CommandObject<Long>(this.commandArguments(Protocol.Command.HDEL).key(key).addObjects((Object[])field), BuilderFactory.LONG);
    }
    
    public final CommandObject<Long> hlen(final byte[] key) {
        return new CommandObject<Long>(this.commandArguments(Protocol.Command.HLEN).key(key), BuilderFactory.LONG);
    }
    
    public final CommandObject<Set<String>> hkeys(final String key) {
        return new CommandObject<Set<String>>(this.commandArguments(Protocol.Command.HKEYS).key(key), BuilderFactory.STRING_SET);
    }
    
    public final CommandObject<List<String>> hvals(final String key) {
        return new CommandObject<List<String>>(this.commandArguments(Protocol.Command.HVALS).key(key), BuilderFactory.STRING_LIST);
    }
    
    public final CommandObject<Set<byte[]>> hkeys(final byte[] key) {
        return new CommandObject<Set<byte[]>>(this.commandArguments(Protocol.Command.HKEYS).key(key), BuilderFactory.BINARY_SET);
    }
    
    public final CommandObject<List<byte[]>> hvals(final byte[] key) {
        return new CommandObject<List<byte[]>>(this.commandArguments(Protocol.Command.HVALS).key(key), BuilderFactory.BINARY_LIST);
    }
    
    public final CommandObject<Map<String, String>> hgetAll(final String key) {
        return new CommandObject<Map<String, String>>(this.commandArguments(Protocol.Command.HGETALL).key(key), BuilderFactory.STRING_MAP);
    }
    
    public final CommandObject<String> hrandfield(final String key) {
        return new CommandObject<String>(this.commandArguments(Protocol.Command.HRANDFIELD).key(key), BuilderFactory.STRING);
    }
    
    public final CommandObject<List<String>> hrandfield(final String key, final long count) {
        return new CommandObject<List<String>>(this.commandArguments(Protocol.Command.HRANDFIELD).key(key).add(count), BuilderFactory.STRING_LIST);
    }
    
    public final CommandObject<Map<String, String>> hrandfieldWithValues(final String key, final long count) {
        return new CommandObject<Map<String, String>>(this.commandArguments(Protocol.Command.HRANDFIELD).key(key).add(count).add(Protocol.Keyword.WITHVALUES), BuilderFactory.STRING_MAP);
    }
    
    public final CommandObject<Map<byte[], byte[]>> hgetAll(final byte[] key) {
        return new CommandObject<Map<byte[], byte[]>>(this.commandArguments(Protocol.Command.HGETALL).key(key), BuilderFactory.BINARY_MAP);
    }
    
    public final CommandObject<byte[]> hrandfield(final byte[] key) {
        return new CommandObject<byte[]>(this.commandArguments(Protocol.Command.HRANDFIELD).key(key), BuilderFactory.BINARY);
    }
    
    public final CommandObject<List<byte[]>> hrandfield(final byte[] key, final long count) {
        return new CommandObject<List<byte[]>>(this.commandArguments(Protocol.Command.HRANDFIELD).key(key).add(count), BuilderFactory.BINARY_LIST);
    }
    
    public final CommandObject<Map<byte[], byte[]>> hrandfieldWithValues(final byte[] key, final long count) {
        return new CommandObject<Map<byte[], byte[]>>(this.commandArguments(Protocol.Command.HRANDFIELD).key(key).add(count).add(Protocol.Keyword.WITHVALUES), BuilderFactory.BINARY_MAP);
    }
    
    public final CommandObject<ScanResult<Map.Entry<String, String>>> hscan(final String key, final String cursor, final ScanParams params) {
        return new CommandObject<ScanResult<Map.Entry<String, String>>>(this.commandArguments(Protocol.Command.HSCAN).key(key).add(cursor).addParams(params), BuilderFactory.HSCAN_RESPONSE);
    }
    
    public final CommandObject<Long> hstrlen(final String key, final String field) {
        return new CommandObject<Long>(this.commandArguments(Protocol.Command.HSTRLEN).key(key).add(field), BuilderFactory.LONG);
    }
    
    public final CommandObject<ScanResult<Map.Entry<byte[], byte[]>>> hscan(final byte[] key, final byte[] cursor, final ScanParams params) {
        return new CommandObject<ScanResult<Map.Entry<byte[], byte[]>>>(this.commandArguments(Protocol.Command.HSCAN).key(key).add(cursor).addParams(params), BuilderFactory.HSCAN_BINARY_RESPONSE);
    }
    
    public final CommandObject<Long> hstrlen(final byte[] key, final byte[] field) {
        return new CommandObject<Long>(this.commandArguments(Protocol.Command.HSTRLEN).key(key).add(field), BuilderFactory.LONG);
    }
    
    public final CommandObject<Long> sadd(final String key, final String... members) {
        return new CommandObject<Long>(this.commandArguments(Protocol.Command.SADD).key(key).addObjects((Object[])members), BuilderFactory.LONG);
    }
    
    public final CommandObject<Long> sadd(final byte[] key, final byte[]... members) {
        return new CommandObject<Long>(this.commandArguments(Protocol.Command.SADD).key(key).addObjects((Object[])members), BuilderFactory.LONG);
    }
    
    public final CommandObject<Set<String>> smembers(final String key) {
        return new CommandObject<Set<String>>(this.commandArguments(Protocol.Command.SMEMBERS).key(key), BuilderFactory.STRING_SET);
    }
    
    public final CommandObject<Set<byte[]>> smembers(final byte[] key) {
        return new CommandObject<Set<byte[]>>(this.commandArguments(Protocol.Command.SMEMBERS).key(key), BuilderFactory.BINARY_SET);
    }
    
    public final CommandObject<Long> srem(final String key, final String... members) {
        return new CommandObject<Long>(this.commandArguments(Protocol.Command.SREM).key(key).addObjects((Object[])members), BuilderFactory.LONG);
    }
    
    public final CommandObject<Long> srem(final byte[] key, final byte[]... members) {
        return new CommandObject<Long>(this.commandArguments(Protocol.Command.SREM).key(key).addObjects((Object[])members), BuilderFactory.LONG);
    }
    
    public final CommandObject<String> spop(final String key) {
        return new CommandObject<String>(this.commandArguments(Protocol.Command.SPOP).key(key), BuilderFactory.STRING);
    }
    
    public final CommandObject<byte[]> spop(final byte[] key) {
        return new CommandObject<byte[]>(this.commandArguments(Protocol.Command.SPOP).key(key), BuilderFactory.BINARY);
    }
    
    public final CommandObject<Set<String>> spop(final String key, final long count) {
        return new CommandObject<Set<String>>(this.commandArguments(Protocol.Command.SPOP).key(key).add(count), BuilderFactory.STRING_SET);
    }
    
    public final CommandObject<Set<byte[]>> spop(final byte[] key, final long count) {
        return new CommandObject<Set<byte[]>>(this.commandArguments(Protocol.Command.SPOP).key(key).add(count), BuilderFactory.BINARY_SET);
    }
    
    public final CommandObject<Long> scard(final String key) {
        return new CommandObject<Long>(this.commandArguments(Protocol.Command.SCARD).key(key), BuilderFactory.LONG);
    }
    
    public final CommandObject<Long> scard(final byte[] key) {
        return new CommandObject<Long>(this.commandArguments(Protocol.Command.SCARD).key(key), BuilderFactory.LONG);
    }
    
    public final CommandObject<Boolean> sismember(final String key, final String member) {
        return new CommandObject<Boolean>(this.commandArguments(Protocol.Command.SISMEMBER).key(key).add(member), BuilderFactory.BOOLEAN);
    }
    
    public final CommandObject<Boolean> sismember(final byte[] key, final byte[] member) {
        return new CommandObject<Boolean>(this.commandArguments(Protocol.Command.SISMEMBER).key(key).add(member), BuilderFactory.BOOLEAN);
    }
    
    public final CommandObject<List<Boolean>> smismember(final String key, final String... members) {
        return new CommandObject<List<Boolean>>(this.commandArguments(Protocol.Command.SMISMEMBER).key(key).addObjects((Object[])members), BuilderFactory.BOOLEAN_LIST);
    }
    
    public final CommandObject<List<Boolean>> smismember(final byte[] key, final byte[]... members) {
        return new CommandObject<List<Boolean>>(this.commandArguments(Protocol.Command.SMISMEMBER).key(key).addObjects((Object[])members), BuilderFactory.BOOLEAN_LIST);
    }
    
    public final CommandObject<String> srandmember(final String key) {
        return new CommandObject<String>(this.commandArguments(Protocol.Command.SRANDMEMBER).key(key), BuilderFactory.STRING);
    }
    
    public final CommandObject<byte[]> srandmember(final byte[] key) {
        return new CommandObject<byte[]>(this.commandArguments(Protocol.Command.SRANDMEMBER).key(key), BuilderFactory.BINARY);
    }
    
    public final CommandObject<List<String>> srandmember(final String key, final int count) {
        return new CommandObject<List<String>>(this.commandArguments(Protocol.Command.SRANDMEMBER).key(key).add(count), BuilderFactory.STRING_LIST);
    }
    
    public final CommandObject<List<byte[]>> srandmember(final byte[] key, final int count) {
        return new CommandObject<List<byte[]>>(this.commandArguments(Protocol.Command.SRANDMEMBER).key(key).add(count), BuilderFactory.BINARY_LIST);
    }
    
    public final CommandObject<ScanResult<String>> sscan(final String key, final String cursor, final ScanParams params) {
        return new CommandObject<ScanResult<String>>(this.commandArguments(Protocol.Command.SSCAN).key(key).add(cursor).addParams(params), BuilderFactory.SSCAN_RESPONSE);
    }
    
    public final CommandObject<ScanResult<byte[]>> sscan(final byte[] key, final byte[] cursor, final ScanParams params) {
        return new CommandObject<ScanResult<byte[]>>(this.commandArguments(Protocol.Command.SSCAN).key(key).add(cursor).addParams(params), BuilderFactory.SSCAN_BINARY_RESPONSE);
    }
    
    public final CommandObject<Set<String>> sdiff(final String... keys) {
        return new CommandObject<Set<String>>(this.commandArguments(Protocol.Command.SDIFF).keys((Object[])keys), BuilderFactory.STRING_SET);
    }
    
    public final CommandObject<Long> sdiffstore(final String dstkey, final String... keys) {
        return new CommandObject<Long>(this.commandArguments(Protocol.Command.SDIFFSTORE).key(dstkey).keys((Object[])keys), BuilderFactory.LONG);
    }
    
    public final CommandObject<Set<byte[]>> sdiff(final byte[]... keys) {
        return new CommandObject<Set<byte[]>>(this.commandArguments(Protocol.Command.SDIFF).keys((Object[])keys), BuilderFactory.BINARY_SET);
    }
    
    public final CommandObject<Long> sdiffstore(final byte[] dstkey, final byte[]... keys) {
        return new CommandObject<Long>(this.commandArguments(Protocol.Command.SDIFFSTORE).key(dstkey).keys((Object[])keys), BuilderFactory.LONG);
    }
    
    public final CommandObject<Set<String>> sinter(final String... keys) {
        return new CommandObject<Set<String>>(this.commandArguments(Protocol.Command.SINTER).keys((Object[])keys), BuilderFactory.STRING_SET);
    }
    
    public final CommandObject<Long> sinterstore(final String dstkey, final String... keys) {
        return new CommandObject<Long>(this.commandArguments(Protocol.Command.SINTERSTORE).key(dstkey).keys((Object[])keys), BuilderFactory.LONG);
    }
    
    public final CommandObject<Long> sintercard(final String... keys) {
        return new CommandObject<Long>(this.commandArguments(Protocol.Command.SINTERCARD).add(keys.length).keys((Object[])keys), BuilderFactory.LONG);
    }
    
    public final CommandObject<Long> sintercard(final int limit, final String... keys) {
        return new CommandObject<Long>(this.commandArguments(Protocol.Command.SINTERCARD).add(keys.length).keys((Object[])keys).add(Protocol.Keyword.LIMIT).add(limit), BuilderFactory.LONG);
    }
    
    public final CommandObject<Set<byte[]>> sinter(final byte[]... keys) {
        return new CommandObject<Set<byte[]>>(this.commandArguments(Protocol.Command.SINTER).keys((Object[])keys), BuilderFactory.BINARY_SET);
    }
    
    public final CommandObject<Long> sinterstore(final byte[] dstkey, final byte[]... keys) {
        return new CommandObject<Long>(this.commandArguments(Protocol.Command.SINTERSTORE).key(dstkey).keys((Object[])keys), BuilderFactory.LONG);
    }
    
    public final CommandObject<Long> sintercard(final byte[]... keys) {
        return new CommandObject<Long>(this.commandArguments(Protocol.Command.SINTERCARD).add(keys.length).keys((Object[])keys), BuilderFactory.LONG);
    }
    
    public final CommandObject<Long> sintercard(final int limit, final byte[]... keys) {
        return new CommandObject<Long>(this.commandArguments(Protocol.Command.SINTERCARD).add(keys.length).keys((Object[])keys).add(Protocol.Keyword.LIMIT).add(limit), BuilderFactory.LONG);
    }
    
    public final CommandObject<Set<String>> sunion(final String... keys) {
        return new CommandObject<Set<String>>(this.commandArguments(Protocol.Command.SUNION).keys((Object[])keys), BuilderFactory.STRING_SET);
    }
    
    public final CommandObject<Long> sunionstore(final String dstkey, final String... keys) {
        return new CommandObject<Long>(this.commandArguments(Protocol.Command.SUNIONSTORE).key(dstkey).keys((Object[])keys), BuilderFactory.LONG);
    }
    
    public final CommandObject<Set<byte[]>> sunion(final byte[]... keys) {
        return new CommandObject<Set<byte[]>>(this.commandArguments(Protocol.Command.SUNION).keys((Object[])keys), BuilderFactory.BINARY_SET);
    }
    
    public final CommandObject<Long> sunionstore(final byte[] dstkey, final byte[]... keys) {
        return new CommandObject<Long>(this.commandArguments(Protocol.Command.SUNIONSTORE).key(dstkey).keys((Object[])keys), BuilderFactory.LONG);
    }
    
    public final CommandObject<Long> smove(final String srckey, final String dstkey, final String member) {
        return new CommandObject<Long>(this.commandArguments(Protocol.Command.SMOVE).key(srckey).key(dstkey).add(member), BuilderFactory.LONG);
    }
    
    public final CommandObject<Long> smove(final byte[] srckey, final byte[] dstkey, final byte[] member) {
        return new CommandObject<Long>(this.commandArguments(Protocol.Command.SMOVE).key(srckey).key(dstkey).add(member), BuilderFactory.LONG);
    }
    
    public final CommandObject<Long> zadd(final String key, final double score, final String member) {
        return new CommandObject<Long>(this.commandArguments(Protocol.Command.ZADD).key(key).add(score).add(member), BuilderFactory.LONG);
    }
    
    public final CommandObject<Long> zadd(final String key, final double score, final String member, final ZAddParams params) {
        return new CommandObject<Long>(this.commandArguments(Protocol.Command.ZADD).key(key).addParams(params).add(score).add(member), BuilderFactory.LONG);
    }
    
    public final CommandObject<Long> zadd(final String key, final Map<String, Double> scoreMembers) {
        return new CommandObject<Long>(this.addSortedSetFlatMapArgs(this.commandArguments(Protocol.Command.ZADD).key(key), scoreMembers), BuilderFactory.LONG);
    }
    
    public final CommandObject<Long> zadd(final String key, final Map<String, Double> scoreMembers, final ZAddParams params) {
        return new CommandObject<Long>(this.addSortedSetFlatMapArgs(this.commandArguments(Protocol.Command.ZADD).key(key).addParams(params), scoreMembers), BuilderFactory.LONG);
    }
    
    public final CommandObject<Double> zaddIncr(final String key, final double score, final String member, final ZAddParams params) {
        return new CommandObject<Double>(this.commandArguments(Protocol.Command.ZADD).key(key).add(Protocol.Keyword.INCR).addParams(params).add(score).add(member), BuilderFactory.DOUBLE);
    }
    
    public final CommandObject<Long> zadd(final byte[] key, final double score, final byte[] member) {
        return new CommandObject<Long>(this.commandArguments(Protocol.Command.ZADD).key(key).add(score).add(member), BuilderFactory.LONG);
    }
    
    public final CommandObject<Long> zadd(final byte[] key, final double score, final byte[] member, final ZAddParams params) {
        return new CommandObject<Long>(this.commandArguments(Protocol.Command.ZADD).key(key).addParams(params).add(score).add(member), BuilderFactory.LONG);
    }
    
    public final CommandObject<Long> zadd(final byte[] key, final Map<byte[], Double> scoreMembers) {
        return new CommandObject<Long>(this.addSortedSetFlatMapArgs(this.commandArguments(Protocol.Command.ZADD).key(key), scoreMembers), BuilderFactory.LONG);
    }
    
    public final CommandObject<Long> zadd(final byte[] key, final Map<byte[], Double> scoreMembers, final ZAddParams params) {
        return new CommandObject<Long>(this.addSortedSetFlatMapArgs(this.commandArguments(Protocol.Command.ZADD).key(key).addParams(params), scoreMembers), BuilderFactory.LONG);
    }
    
    public final CommandObject<Double> zaddIncr(final byte[] key, final double score, final byte[] member, final ZAddParams params) {
        return new CommandObject<Double>(this.commandArguments(Protocol.Command.ZADD).key(key).add(Protocol.Keyword.INCR).addParams(params).add(score).add(member), BuilderFactory.DOUBLE);
    }
    
    public final CommandObject<Double> zincrby(final String key, final double increment, final String member) {
        return new CommandObject<Double>(this.commandArguments(Protocol.Command.ZINCRBY).key(key).add(increment).add(member), BuilderFactory.DOUBLE);
    }
    
    public final CommandObject<Double> zincrby(final String key, final double increment, final String member, final ZIncrByParams params) {
        return new CommandObject<Double>(this.commandArguments(Protocol.Command.ZADD).key(key).addParams(params).add(increment).add(member), BuilderFactory.DOUBLE);
    }
    
    public final CommandObject<Double> zincrby(final byte[] key, final double increment, final byte[] member) {
        return new CommandObject<Double>(this.commandArguments(Protocol.Command.ZINCRBY).key(key).add(increment).add(member), BuilderFactory.DOUBLE);
    }
    
    public final CommandObject<Double> zincrby(final byte[] key, final double increment, final byte[] member, final ZIncrByParams params) {
        return new CommandObject<Double>(this.commandArguments(Protocol.Command.ZADD).key(key).addParams(params).add(increment).add(member), BuilderFactory.DOUBLE);
    }
    
    public final CommandObject<Long> zrem(final String key, final String... members) {
        return new CommandObject<Long>(this.commandArguments(Protocol.Command.ZREM).key(key).addObjects((Object[])members), BuilderFactory.LONG);
    }
    
    public final CommandObject<Long> zrem(final byte[] key, final byte[]... members) {
        return new CommandObject<Long>(this.commandArguments(Protocol.Command.ZREM).key(key).addObjects((Object[])members), BuilderFactory.LONG);
    }
    
    public final CommandObject<Long> zrank(final String key, final String member) {
        return new CommandObject<Long>(this.commandArguments(Protocol.Command.ZRANK).key(key).add(member), BuilderFactory.LONG);
    }
    
    public final CommandObject<Long> zrevrank(final String key, final String member) {
        return new CommandObject<Long>(this.commandArguments(Protocol.Command.ZREVRANK).key(key).add(member), BuilderFactory.LONG);
    }
    
    public final CommandObject<Long> zrank(final byte[] key, final byte[] member) {
        return new CommandObject<Long>(this.commandArguments(Protocol.Command.ZRANK).key(key).add(member), BuilderFactory.LONG);
    }
    
    public final CommandObject<Long> zrevrank(final byte[] key, final byte[] member) {
        return new CommandObject<Long>(this.commandArguments(Protocol.Command.ZREVRANK).key(key).add(member), BuilderFactory.LONG);
    }
    
    public final CommandObject<String> zrandmember(final String key) {
        return new CommandObject<String>(this.commandArguments(Protocol.Command.ZRANDMEMBER).key(key), BuilderFactory.STRING);
    }
    
    public final CommandObject<List<String>> zrandmember(final String key, final long count) {
        return new CommandObject<List<String>>(this.commandArguments(Protocol.Command.ZRANDMEMBER).key(key).add(count), BuilderFactory.STRING_LIST);
    }
    
    public final CommandObject<List<Tuple>> zrandmemberWithScores(final String key, final long count) {
        return new CommandObject<List<Tuple>>(this.commandArguments(Protocol.Command.ZRANDMEMBER).key(key).add(count).add(Protocol.Keyword.WITHSCORES), BuilderFactory.TUPLE_LIST);
    }
    
    public final CommandObject<byte[]> zrandmember(final byte[] key) {
        return new CommandObject<byte[]>(this.commandArguments(Protocol.Command.ZRANDMEMBER).key(key), BuilderFactory.BINARY);
    }
    
    public final CommandObject<List<byte[]>> zrandmember(final byte[] key, final long count) {
        return new CommandObject<List<byte[]>>(this.commandArguments(Protocol.Command.ZRANDMEMBER).key(key).add(count), BuilderFactory.BINARY_LIST);
    }
    
    public final CommandObject<List<Tuple>> zrandmemberWithScores(final byte[] key, final long count) {
        return new CommandObject<List<Tuple>>(this.commandArguments(Protocol.Command.ZRANDMEMBER).key(key).add(count).add(Protocol.Keyword.WITHSCORES), BuilderFactory.TUPLE_LIST);
    }
    
    public final CommandObject<Long> zcard(final String key) {
        return new CommandObject<Long>(this.commandArguments(Protocol.Command.ZCARD).key(key), BuilderFactory.LONG);
    }
    
    public final CommandObject<Double> zscore(final String key, final String member) {
        return new CommandObject<Double>(this.commandArguments(Protocol.Command.ZSCORE).key(key).add(member), BuilderFactory.DOUBLE);
    }
    
    public final CommandObject<List<Double>> zmscore(final String key, final String... members) {
        return new CommandObject<List<Double>>(this.commandArguments(Protocol.Command.ZMSCORE).key(key).addObjects((Object[])members), BuilderFactory.DOUBLE_LIST);
    }
    
    public final CommandObject<Long> zcard(final byte[] key) {
        return new CommandObject<Long>(this.commandArguments(Protocol.Command.ZCARD).key(key), BuilderFactory.LONG);
    }
    
    public final CommandObject<Double> zscore(final byte[] key, final byte[] member) {
        return new CommandObject<Double>(this.commandArguments(Protocol.Command.ZSCORE).key(key).add(member), BuilderFactory.DOUBLE);
    }
    
    public final CommandObject<List<Double>> zmscore(final byte[] key, final byte[]... members) {
        return new CommandObject<List<Double>>(this.commandArguments(Protocol.Command.ZMSCORE).key(key).addObjects((Object[])members), BuilderFactory.DOUBLE_LIST);
    }
    
    public final CommandObject<Tuple> zpopmax(final String key) {
        return new CommandObject<Tuple>(this.commandArguments(Protocol.Command.ZPOPMAX).key(key), BuilderFactory.TUPLE);
    }
    
    public final CommandObject<List<Tuple>> zpopmax(final String key, final int count) {
        return new CommandObject<List<Tuple>>(this.commandArguments(Protocol.Command.ZPOPMAX).key(key).add(count), BuilderFactory.TUPLE_LIST);
    }
    
    public final CommandObject<Tuple> zpopmin(final String key) {
        return new CommandObject<Tuple>(this.commandArguments(Protocol.Command.ZPOPMIN).key(key), BuilderFactory.TUPLE);
    }
    
    public final CommandObject<List<Tuple>> zpopmin(final String key, final int count) {
        return new CommandObject<List<Tuple>>(this.commandArguments(Protocol.Command.ZPOPMIN).key(key).add(count), BuilderFactory.TUPLE_LIST);
    }
    
    public final CommandObject<Tuple> zpopmax(final byte[] key) {
        return new CommandObject<Tuple>(this.commandArguments(Protocol.Command.ZPOPMAX).key(key), BuilderFactory.TUPLE);
    }
    
    public final CommandObject<List<Tuple>> zpopmax(final byte[] key, final int count) {
        return new CommandObject<List<Tuple>>(this.commandArguments(Protocol.Command.ZPOPMAX).key(key).add(count), BuilderFactory.TUPLE_LIST);
    }
    
    public final CommandObject<Tuple> zpopmin(final byte[] key) {
        return new CommandObject<Tuple>(this.commandArguments(Protocol.Command.ZPOPMIN).key(key), BuilderFactory.TUPLE);
    }
    
    public final CommandObject<List<Tuple>> zpopmin(final byte[] key, final int count) {
        return new CommandObject<List<Tuple>>(this.commandArguments(Protocol.Command.ZPOPMIN).key(key).add(count), BuilderFactory.TUPLE_LIST);
    }
    
    public final CommandObject<KeyedZSetElement> bzpopmax(final double timeout, final String... keys) {
        return new CommandObject<KeyedZSetElement>(this.commandArguments(Protocol.Command.BZPOPMAX).blocking().keys((Object[])keys).add(timeout), BuilderFactory.KEYED_ZSET_ELEMENT);
    }
    
    public final CommandObject<KeyedZSetElement> bzpopmin(final double timeout, final String... keys) {
        return new CommandObject<KeyedZSetElement>(this.commandArguments(Protocol.Command.BZPOPMIN).blocking().keys((Object[])keys).add(timeout), BuilderFactory.KEYED_ZSET_ELEMENT);
    }
    
    public final CommandObject<List<byte[]>> bzpopmax(final double timeout, final byte[]... keys) {
        return new CommandObject<List<byte[]>>(this.commandArguments(Protocol.Command.BZPOPMAX).blocking().keys((Object[])keys).add(timeout), BuilderFactory.BINARY_LIST);
    }
    
    public final CommandObject<List<byte[]>> bzpopmin(final double timeout, final byte[]... keys) {
        return new CommandObject<List<byte[]>>(this.commandArguments(Protocol.Command.BZPOPMIN).blocking().keys((Object[])keys).add(timeout), BuilderFactory.BINARY_LIST);
    }
    
    public final CommandObject<Long> zcount(final String key, final double min, final double max) {
        return new CommandObject<Long>(this.commandArguments(Protocol.Command.ZCOUNT).key(key).add(min).add(max), BuilderFactory.LONG);
    }
    
    public final CommandObject<Long> zcount(final String key, final String min, final String max) {
        return new CommandObject<Long>(this.commandArguments(Protocol.Command.ZCOUNT).key(key).add(min).add(max), BuilderFactory.LONG);
    }
    
    public final CommandObject<Long> zcount(final byte[] key, final double min, final double max) {
        return new CommandObject<Long>(this.commandArguments(Protocol.Command.ZCOUNT).key(key).add(min).add(max), BuilderFactory.LONG);
    }
    
    public final CommandObject<Long> zcount(final byte[] key, final byte[] min, final byte[] max) {
        return new CommandObject<Long>(this.commandArguments(Protocol.Command.ZCOUNT).key(key).add(min).add(max), BuilderFactory.LONG);
    }
    
    public final CommandObject<List<String>> zrange(final String key, final long start, final long stop) {
        return new CommandObject<List<String>>(this.commandArguments(Protocol.Command.ZRANGE).key(key).add(start).add(stop), BuilderFactory.STRING_LIST);
    }
    
    public final CommandObject<List<String>> zrevrange(final String key, final long start, final long stop) {
        return new CommandObject<List<String>>(this.commandArguments(Protocol.Command.ZREVRANGE).key(key).add(start).add(stop), BuilderFactory.STRING_LIST);
    }
    
    public final CommandObject<List<Tuple>> zrangeWithScores(final String key, final long start, final long stop) {
        return new CommandObject<List<Tuple>>(this.commandArguments(Protocol.Command.ZRANGE).key(key).add(start).add(stop).add(Protocol.Keyword.WITHSCORES), BuilderFactory.TUPLE_LIST);
    }
    
    public final CommandObject<List<Tuple>> zrevrangeWithScores(final String key, final long start, final long stop) {
        return new CommandObject<List<Tuple>>(this.commandArguments(Protocol.Command.ZREVRANGE).key(key).add(start).add(stop).add(Protocol.Keyword.WITHSCORES), BuilderFactory.TUPLE_LIST);
    }
    
    public final CommandObject<List<String>> zrange(final String key, final ZRangeParams zRangeParams) {
        return new CommandObject<List<String>>(this.commandArguments(Protocol.Command.ZRANGE).key(key).addParams(zRangeParams), BuilderFactory.STRING_LIST);
    }
    
    public final CommandObject<List<Tuple>> zrangeWithScores(final String key, final ZRangeParams zRangeParams) {
        return new CommandObject<List<Tuple>>(this.commandArguments(Protocol.Command.ZRANGE).key(key).addParams(zRangeParams).add(Protocol.Keyword.WITHSCORES), BuilderFactory.TUPLE_LIST);
    }
    
    public final CommandObject<Long> zrangestore(final String dest, final String src, final ZRangeParams zRangeParams) {
        return new CommandObject<Long>(this.commandArguments(Protocol.Command.ZRANGESTORE).key(dest).add(src).addParams(zRangeParams), BuilderFactory.LONG);
    }
    
    public final CommandObject<List<String>> zrangeByScore(final String key, final double min, final double max) {
        return new CommandObject<List<String>>(this.commandArguments(Protocol.Command.ZRANGEBYSCORE).key(key).add(min).add(max), BuilderFactory.STRING_LIST);
    }
    
    public final CommandObject<List<String>> zrangeByScore(final String key, final String min, final String max) {
        return new CommandObject<List<String>>(this.commandArguments(Protocol.Command.ZRANGEBYSCORE).key(key).add(min).add(max), BuilderFactory.STRING_LIST);
    }
    
    public final CommandObject<List<String>> zrevrangeByScore(final String key, final double max, final double min) {
        return new CommandObject<List<String>>(this.commandArguments(Protocol.Command.ZREVRANGEBYSCORE).key(key).add(max).add(min), BuilderFactory.STRING_LIST);
    }
    
    public final CommandObject<List<String>> zrevrangeByScore(final String key, final String max, final String min) {
        return new CommandObject<List<String>>(this.commandArguments(Protocol.Command.ZREVRANGEBYSCORE).key(key).add(max).add(min), BuilderFactory.STRING_LIST);
    }
    
    public final CommandObject<List<String>> zrangeByScore(final String key, final double min, final double max, final int offset, final int count) {
        return new CommandObject<List<String>>(this.commandArguments(Protocol.Command.ZRANGEBYSCORE).key(key).add(min).add(max).add(Protocol.Keyword.LIMIT).add(offset).add(count), BuilderFactory.STRING_LIST);
    }
    
    public final CommandObject<List<String>> zrangeByScore(final String key, final String min, final String max, final int offset, final int count) {
        return new CommandObject<List<String>>(this.commandArguments(Protocol.Command.ZRANGEBYSCORE).key(key).add(min).add(max).add(Protocol.Keyword.LIMIT).add(offset).add(count), BuilderFactory.STRING_LIST);
    }
    
    public final CommandObject<List<String>> zrevrangeByScore(final String key, final double max, final double min, final int offset, final int count) {
        return new CommandObject<List<String>>(this.commandArguments(Protocol.Command.ZREVRANGEBYSCORE).key(key).add(max).add(min).add(Protocol.Keyword.LIMIT).add(offset).add(count), BuilderFactory.STRING_LIST);
    }
    
    public final CommandObject<List<String>> zrevrangeByScore(final String key, final String max, final String min, final int offset, final int count) {
        return new CommandObject<List<String>>(this.commandArguments(Protocol.Command.ZREVRANGEBYSCORE).key(key).add(max).add(min).add(Protocol.Keyword.LIMIT).add(offset).add(count), BuilderFactory.STRING_LIST);
    }
    
    public final CommandObject<List<Tuple>> zrangeByScoreWithScores(final String key, final double min, final double max) {
        return new CommandObject<List<Tuple>>(this.commandArguments(Protocol.Command.ZRANGEBYSCORE).key(key).add(min).add(max).add(Protocol.Keyword.WITHSCORES), BuilderFactory.TUPLE_LIST);
    }
    
    public final CommandObject<List<Tuple>> zrangeByScoreWithScores(final String key, final String min, final String max) {
        return new CommandObject<List<Tuple>>(this.commandArguments(Protocol.Command.ZRANGEBYSCORE).key(key).add(min).add(max).add(Protocol.Keyword.WITHSCORES), BuilderFactory.TUPLE_LIST);
    }
    
    public final CommandObject<List<Tuple>> zrevrangeByScoreWithScores(final String key, final double max, final double min) {
        return new CommandObject<List<Tuple>>(this.commandArguments(Protocol.Command.ZREVRANGEBYSCORE).key(key).add(max).add(min).add(Protocol.Keyword.WITHSCORES), BuilderFactory.TUPLE_LIST);
    }
    
    public final CommandObject<List<Tuple>> zrevrangeByScoreWithScores(final String key, final String max, final String min) {
        return new CommandObject<List<Tuple>>(this.commandArguments(Protocol.Command.ZREVRANGEBYSCORE).key(key).add(max).add(min).add(Protocol.Keyword.WITHSCORES), BuilderFactory.TUPLE_LIST);
    }
    
    public final CommandObject<List<Tuple>> zrangeByScoreWithScores(final String key, final double min, final double max, final int offset, final int count) {
        return new CommandObject<List<Tuple>>(this.commandArguments(Protocol.Command.ZRANGEBYSCORE).key(key).add(min).add(max).add(Protocol.Keyword.LIMIT).add(offset).add(count).add(Protocol.Keyword.WITHSCORES), BuilderFactory.TUPLE_LIST);
    }
    
    public final CommandObject<List<Tuple>> zrangeByScoreWithScores(final String key, final String min, final String max, final int offset, final int count) {
        return new CommandObject<List<Tuple>>(this.commandArguments(Protocol.Command.ZRANGEBYSCORE).key(key).add(min).add(max).add(Protocol.Keyword.LIMIT).add(offset).add(count).add(Protocol.Keyword.WITHSCORES), BuilderFactory.TUPLE_LIST);
    }
    
    public final CommandObject<List<Tuple>> zrevrangeByScoreWithScores(final String key, final double max, final double min, final int offset, final int count) {
        return new CommandObject<List<Tuple>>(this.commandArguments(Protocol.Command.ZREVRANGEBYSCORE).key(key).add(max).add(min).add(Protocol.Keyword.LIMIT).add(offset).add(count).add(Protocol.Keyword.WITHSCORES), BuilderFactory.TUPLE_LIST);
    }
    
    public final CommandObject<List<Tuple>> zrevrangeByScoreWithScores(final String key, final String max, final String min, final int offset, final int count) {
        return new CommandObject<List<Tuple>>(this.commandArguments(Protocol.Command.ZREVRANGEBYSCORE).key(key).add(max).add(min).add(Protocol.Keyword.LIMIT).add(offset).add(count).add(Protocol.Keyword.WITHSCORES), BuilderFactory.TUPLE_LIST);
    }
    
    public final CommandObject<List<byte[]>> zrange(final byte[] key, final long start, final long stop) {
        return new CommandObject<List<byte[]>>(this.commandArguments(Protocol.Command.ZRANGE).key(key).add(start).add(stop), BuilderFactory.BINARY_LIST);
    }
    
    public final CommandObject<List<byte[]>> zrevrange(final byte[] key, final long start, final long stop) {
        return new CommandObject<List<byte[]>>(this.commandArguments(Protocol.Command.ZREVRANGE).key(key).add(start).add(stop), BuilderFactory.BINARY_LIST);
    }
    
    public final CommandObject<List<Tuple>> zrangeWithScores(final byte[] key, final long start, final long stop) {
        return new CommandObject<List<Tuple>>(this.commandArguments(Protocol.Command.ZRANGE).key(key).add(start).add(stop).add(Protocol.Keyword.WITHSCORES), BuilderFactory.TUPLE_LIST);
    }
    
    public final CommandObject<List<Tuple>> zrevrangeWithScores(final byte[] key, final long start, final long stop) {
        return new CommandObject<List<Tuple>>(this.commandArguments(Protocol.Command.ZREVRANGE).key(key).add(start).add(stop).add(Protocol.Keyword.WITHSCORES), BuilderFactory.TUPLE_LIST);
    }
    
    public final CommandObject<List<byte[]>> zrange(final byte[] key, final ZRangeParams zRangeParams) {
        return new CommandObject<List<byte[]>>(this.commandArguments(Protocol.Command.ZRANGE).key(key).addParams(zRangeParams), BuilderFactory.BINARY_LIST);
    }
    
    public final CommandObject<List<Tuple>> zrangeWithScores(final byte[] key, final ZRangeParams zRangeParams) {
        return new CommandObject<List<Tuple>>(this.commandArguments(Protocol.Command.ZRANGE).key(key).addParams(zRangeParams).add(Protocol.Keyword.WITHSCORES), BuilderFactory.TUPLE_LIST);
    }
    
    public final CommandObject<Long> zrangestore(final byte[] dest, final byte[] src, final ZRangeParams zRangeParams) {
        return new CommandObject<Long>(this.commandArguments(Protocol.Command.ZRANGESTORE).key(dest).add(src).addParams(zRangeParams), BuilderFactory.LONG);
    }
    
    public final CommandObject<List<byte[]>> zrangeByScore(final byte[] key, final double min, final double max) {
        return new CommandObject<List<byte[]>>(this.commandArguments(Protocol.Command.ZRANGEBYSCORE).key(key).add(min).add(max), BuilderFactory.BINARY_LIST);
    }
    
    public final CommandObject<List<byte[]>> zrangeByScore(final byte[] key, final byte[] min, final byte[] max) {
        return new CommandObject<List<byte[]>>(this.commandArguments(Protocol.Command.ZRANGEBYSCORE).key(key).add(min).add(max), BuilderFactory.BINARY_LIST);
    }
    
    public final CommandObject<List<byte[]>> zrevrangeByScore(final byte[] key, final double max, final double min) {
        return new CommandObject<List<byte[]>>(this.commandArguments(Protocol.Command.ZREVRANGEBYSCORE).key(key).add(max).add(min), BuilderFactory.BINARY_LIST);
    }
    
    public final CommandObject<List<byte[]>> zrevrangeByScore(final byte[] key, final byte[] max, final byte[] min) {
        return new CommandObject<List<byte[]>>(this.commandArguments(Protocol.Command.ZREVRANGEBYSCORE).key(key).add(max).add(min), BuilderFactory.BINARY_LIST);
    }
    
    public final CommandObject<List<byte[]>> zrangeByScore(final byte[] key, final double min, final double max, final int offset, final int count) {
        return new CommandObject<List<byte[]>>(this.commandArguments(Protocol.Command.ZRANGEBYSCORE).key(key).add(min).add(max).add(Protocol.Keyword.LIMIT).add(offset).add(count), BuilderFactory.BINARY_LIST);
    }
    
    public final CommandObject<List<byte[]>> zrangeByScore(final byte[] key, final byte[] min, final byte[] max, final int offset, final int count) {
        return new CommandObject<List<byte[]>>(this.commandArguments(Protocol.Command.ZRANGEBYSCORE).key(key).add(min).add(max).add(Protocol.Keyword.LIMIT).add(offset).add(count), BuilderFactory.BINARY_LIST);
    }
    
    public final CommandObject<List<byte[]>> zrevrangeByScore(final byte[] key, final double max, final double min, final int offset, final int count) {
        return new CommandObject<List<byte[]>>(this.commandArguments(Protocol.Command.ZREVRANGEBYSCORE).key(key).add(max).add(min).add(Protocol.Keyword.LIMIT).add(offset).add(count), BuilderFactory.BINARY_LIST);
    }
    
    public final CommandObject<List<byte[]>> zrevrangeByScore(final byte[] key, final byte[] max, final byte[] min, final int offset, final int count) {
        return new CommandObject<List<byte[]>>(this.commandArguments(Protocol.Command.ZREVRANGEBYSCORE).key(key).add(max).add(min).add(Protocol.Keyword.LIMIT).add(offset).add(count), BuilderFactory.BINARY_LIST);
    }
    
    public final CommandObject<List<Tuple>> zrangeByScoreWithScores(final byte[] key, final double min, final double max) {
        return new CommandObject<List<Tuple>>(this.commandArguments(Protocol.Command.ZRANGEBYSCORE).key(key).add(min).add(max).add(Protocol.Keyword.WITHSCORES), BuilderFactory.TUPLE_LIST);
    }
    
    public final CommandObject<List<Tuple>> zrangeByScoreWithScores(final byte[] key, final byte[] min, final byte[] max) {
        return new CommandObject<List<Tuple>>(this.commandArguments(Protocol.Command.ZRANGEBYSCORE).key(key).add(min).add(max).add(Protocol.Keyword.WITHSCORES), BuilderFactory.TUPLE_LIST);
    }
    
    public final CommandObject<List<Tuple>> zrevrangeByScoreWithScores(final byte[] key, final double max, final double min) {
        return new CommandObject<List<Tuple>>(this.commandArguments(Protocol.Command.ZREVRANGEBYSCORE).key(key).add(max).add(min).add(Protocol.Keyword.WITHSCORES), BuilderFactory.TUPLE_LIST);
    }
    
    public final CommandObject<List<Tuple>> zrevrangeByScoreWithScores(final byte[] key, final byte[] max, final byte[] min) {
        return new CommandObject<List<Tuple>>(this.commandArguments(Protocol.Command.ZREVRANGEBYSCORE).key(key).add(max).add(min).add(Protocol.Keyword.WITHSCORES), BuilderFactory.TUPLE_LIST);
    }
    
    public final CommandObject<List<Tuple>> zrangeByScoreWithScores(final byte[] key, final double min, final double max, final int offset, final int count) {
        return new CommandObject<List<Tuple>>(this.commandArguments(Protocol.Command.ZRANGEBYSCORE).key(key).add(min).add(max).add(Protocol.Keyword.LIMIT).add(offset).add(count).add(Protocol.Keyword.WITHSCORES), BuilderFactory.TUPLE_LIST);
    }
    
    public final CommandObject<List<Tuple>> zrangeByScoreWithScores(final byte[] key, final byte[] min, final byte[] max, final int offset, final int count) {
        return new CommandObject<List<Tuple>>(this.commandArguments(Protocol.Command.ZRANGEBYSCORE).key(key).add(min).add(max).add(Protocol.Keyword.LIMIT).add(offset).add(count).add(Protocol.Keyword.WITHSCORES), BuilderFactory.TUPLE_LIST);
    }
    
    public final CommandObject<List<Tuple>> zrevrangeByScoreWithScores(final byte[] key, final double max, final double min, final int offset, final int count) {
        return new CommandObject<List<Tuple>>(this.commandArguments(Protocol.Command.ZREVRANGEBYSCORE).key(key).add(max).add(min).add(Protocol.Keyword.LIMIT).add(offset).add(count).add(Protocol.Keyword.WITHSCORES), BuilderFactory.TUPLE_LIST);
    }
    
    public final CommandObject<List<Tuple>> zrevrangeByScoreWithScores(final byte[] key, final byte[] max, final byte[] min, final int offset, final int count) {
        return new CommandObject<List<Tuple>>(this.commandArguments(Protocol.Command.ZREVRANGEBYSCORE).key(key).add(max).add(min).add(Protocol.Keyword.LIMIT).add(offset).add(count).add(Protocol.Keyword.WITHSCORES), BuilderFactory.TUPLE_LIST);
    }
    
    public final CommandObject<Long> zremrangeByRank(final String key, final long start, final long stop) {
        return new CommandObject<Long>(this.commandArguments(Protocol.Command.ZREMRANGEBYRANK).key(key).add(start).add(stop), BuilderFactory.LONG);
    }
    
    public final CommandObject<Long> zremrangeByScore(final String key, final double min, final double max) {
        return new CommandObject<Long>(this.commandArguments(Protocol.Command.ZREMRANGEBYSCORE).key(key).add(min).add(max), BuilderFactory.LONG);
    }
    
    public final CommandObject<Long> zremrangeByScore(final String key, final String min, final String max) {
        return new CommandObject<Long>(this.commandArguments(Protocol.Command.ZREMRANGEBYSCORE).key(key).add(min).add(max), BuilderFactory.LONG);
    }
    
    public final CommandObject<Long> zremrangeByRank(final byte[] key, final long start, final long stop) {
        return new CommandObject<Long>(this.commandArguments(Protocol.Command.ZREMRANGEBYRANK).key(key).add(start).add(stop), BuilderFactory.LONG);
    }
    
    public final CommandObject<Long> zremrangeByScore(final byte[] key, final double min, final double max) {
        return new CommandObject<Long>(this.commandArguments(Protocol.Command.ZREMRANGEBYSCORE).key(key).add(min).add(max), BuilderFactory.LONG);
    }
    
    public final CommandObject<Long> zremrangeByScore(final byte[] key, final byte[] min, final byte[] max) {
        return new CommandObject<Long>(this.commandArguments(Protocol.Command.ZREMRANGEBYSCORE).key(key).add(min).add(max), BuilderFactory.LONG);
    }
    
    public final CommandObject<Long> zlexcount(final String key, final String min, final String max) {
        return new CommandObject<Long>(this.commandArguments(Protocol.Command.ZLEXCOUNT).key(key).add(min).add(max), BuilderFactory.LONG);
    }
    
    public final CommandObject<List<String>> zrangeByLex(final String key, final String min, final String max) {
        return new CommandObject<List<String>>(this.commandArguments(Protocol.Command.ZRANGEBYLEX).key(key).add(min).add(max), BuilderFactory.STRING_LIST);
    }
    
    public final CommandObject<List<String>> zrangeByLex(final String key, final String min, final String max, final int offset, final int count) {
        return new CommandObject<List<String>>(this.commandArguments(Protocol.Command.ZRANGEBYLEX).key(key).add(min).add(max).add(Protocol.Keyword.LIMIT).add(offset).add(count), BuilderFactory.STRING_LIST);
    }
    
    public final CommandObject<List<String>> zrevrangeByLex(final String key, final String max, final String min) {
        return new CommandObject<List<String>>(this.commandArguments(Protocol.Command.ZREVRANGEBYLEX).key(key).add(max).add(min), BuilderFactory.STRING_LIST);
    }
    
    public final CommandObject<List<String>> zrevrangeByLex(final String key, final String max, final String min, final int offset, final int count) {
        return new CommandObject<List<String>>(this.commandArguments(Protocol.Command.ZREVRANGEBYLEX).key(key).add(max).add(min).add(Protocol.Keyword.LIMIT).add(offset).add(count), BuilderFactory.STRING_LIST);
    }
    
    public final CommandObject<Long> zremrangeByLex(final String key, final String min, final String max) {
        return new CommandObject<Long>(this.commandArguments(Protocol.Command.ZREMRANGEBYLEX).key(key).add(min).add(max), BuilderFactory.LONG);
    }
    
    public final CommandObject<Long> zlexcount(final byte[] key, final byte[] min, final byte[] max) {
        return new CommandObject<Long>(this.commandArguments(Protocol.Command.ZLEXCOUNT).key(key).add(min).add(max), BuilderFactory.LONG);
    }
    
    public final CommandObject<List<byte[]>> zrangeByLex(final byte[] key, final byte[] min, final byte[] max) {
        return new CommandObject<List<byte[]>>(this.commandArguments(Protocol.Command.ZRANGEBYLEX).key(key).add(min).add(max), BuilderFactory.BINARY_LIST);
    }
    
    public final CommandObject<List<byte[]>> zrangeByLex(final byte[] key, final byte[] min, final byte[] max, final int offset, final int count) {
        return new CommandObject<List<byte[]>>(this.commandArguments(Protocol.Command.ZRANGEBYLEX).key(key).add(min).add(max).add(Protocol.Keyword.LIMIT).add(offset).add(count), BuilderFactory.BINARY_LIST);
    }
    
    public final CommandObject<List<byte[]>> zrevrangeByLex(final byte[] key, final byte[] max, final byte[] min) {
        return new CommandObject<List<byte[]>>(this.commandArguments(Protocol.Command.ZREVRANGEBYLEX).key(key).add(max).add(min), BuilderFactory.BINARY_LIST);
    }
    
    public final CommandObject<List<byte[]>> zrevrangeByLex(final byte[] key, final byte[] max, final byte[] min, final int offset, final int count) {
        return new CommandObject<List<byte[]>>(this.commandArguments(Protocol.Command.ZREVRANGEBYLEX).key(key).add(max).add(min).add(Protocol.Keyword.LIMIT).add(offset).add(count), BuilderFactory.BINARY_LIST);
    }
    
    public final CommandObject<Long> zremrangeByLex(final byte[] key, final byte[] min, final byte[] max) {
        return new CommandObject<Long>(this.commandArguments(Protocol.Command.ZREMRANGEBYLEX).key(key).add(min).add(max), BuilderFactory.LONG);
    }
    
    public final CommandObject<ScanResult<Tuple>> zscan(final String key, final String cursor, final ScanParams params) {
        return new CommandObject<ScanResult<Tuple>>(this.commandArguments(Protocol.Command.ZSCAN).key(key).add(cursor).addParams(params), BuilderFactory.ZSCAN_RESPONSE);
    }
    
    public final CommandObject<ScanResult<Tuple>> zscan(final byte[] key, final byte[] cursor, final ScanParams params) {
        return new CommandObject<ScanResult<Tuple>>(this.commandArguments(Protocol.Command.ZSCAN).key(key).add(cursor).addParams(params), BuilderFactory.ZSCAN_RESPONSE);
    }
    
    public final CommandObject<Set<String>> zdiff(final String... keys) {
        return new CommandObject<Set<String>>(this.commandArguments(Protocol.Command.ZDIFF).add(keys.length).keys((Object[])keys), BuilderFactory.STRING_ORDERED_SET);
    }
    
    public final CommandObject<Set<Tuple>> zdiffWithScores(final String... keys) {
        return new CommandObject<Set<Tuple>>(this.commandArguments(Protocol.Command.ZDIFF).add(keys.length).keys((Object[])keys).add(Protocol.Keyword.WITHSCORES), BuilderFactory.TUPLE_ZSET);
    }
    
    public final CommandObject<Long> zdiffStore(final String dstkey, final String... keys) {
        return new CommandObject<Long>(this.commandArguments(Protocol.Command.ZDIFFSTORE).key(dstkey).add(keys.length).keys((Object[])keys), BuilderFactory.LONG);
    }
    
    public final CommandObject<Set<byte[]>> zdiff(final byte[]... keys) {
        return new CommandObject<Set<byte[]>>(this.commandArguments(Protocol.Command.ZDIFF).add(keys.length).keys((Object[])keys), BuilderFactory.BINARY_SET);
    }
    
    public final CommandObject<Set<Tuple>> zdiffWithScores(final byte[]... keys) {
        return new CommandObject<Set<Tuple>>(this.commandArguments(Protocol.Command.ZDIFF).add(keys.length).keys((Object[])keys).add(Protocol.Keyword.WITHSCORES), BuilderFactory.TUPLE_ZSET);
    }
    
    public final CommandObject<Long> zdiffStore(final byte[] dstkey, final byte[]... keys) {
        return new CommandObject<Long>(this.commandArguments(Protocol.Command.ZDIFFSTORE).key(dstkey).add(keys.length).keys((Object[])keys), BuilderFactory.LONG);
    }
    
    public final CommandObject<Long> zinterstore(final String dstkey, final String... sets) {
        return new CommandObject<Long>(this.commandArguments(Protocol.Command.ZINTERSTORE).key(dstkey).add(sets.length).keys((Object[])sets), BuilderFactory.LONG);
    }
    
    public final CommandObject<Long> zinterstore(final String dstkey, final ZParams params, final String... sets) {
        return new CommandObject<Long>(this.commandArguments(Protocol.Command.ZINTERSTORE).key(dstkey).add(sets.length).keys((Object[])sets).addParams(params), BuilderFactory.LONG);
    }
    
    public final CommandObject<Set<String>> zinter(final ZParams params, final String... keys) {
        return new CommandObject<Set<String>>(this.commandArguments(Protocol.Command.ZINTER).add(keys.length).keys((Object[])keys).addParams(params), BuilderFactory.STRING_ORDERED_SET);
    }
    
    public final CommandObject<Set<Tuple>> zinterWithScores(final ZParams params, final String... keys) {
        return new CommandObject<Set<Tuple>>(this.commandArguments(Protocol.Command.ZINTER).add(keys.length).keys((Object[])keys).addParams(params).add(Protocol.Keyword.WITHSCORES), BuilderFactory.TUPLE_ZSET);
    }
    
    public final CommandObject<Long> zintercard(final String... keys) {
        return new CommandObject<Long>(this.commandArguments(Protocol.Command.ZINTERCARD).add(keys.length).keys((Object[])keys), BuilderFactory.LONG);
    }
    
    public final CommandObject<Long> zintercard(final long limit, final String... keys) {
        return new CommandObject<Long>(this.commandArguments(Protocol.Command.ZINTERCARD).add(keys.length).keys((Object[])keys).add(Protocol.Keyword.LIMIT).add(limit), BuilderFactory.LONG);
    }
    
    public final CommandObject<Long> zinterstore(final byte[] dstkey, final byte[]... sets) {
        return new CommandObject<Long>(this.commandArguments(Protocol.Command.ZINTERSTORE).key(dstkey).add(sets.length).keys((Object[])sets), BuilderFactory.LONG);
    }
    
    public final CommandObject<Long> zinterstore(final byte[] dstkey, final ZParams params, final byte[]... sets) {
        return new CommandObject<Long>(this.commandArguments(Protocol.Command.ZINTERSTORE).key(dstkey).add(sets.length).keys((Object[])sets).addParams(params), BuilderFactory.LONG);
    }
    
    public final CommandObject<Long> zintercard(final byte[]... keys) {
        return new CommandObject<Long>(this.commandArguments(Protocol.Command.ZINTERCARD).add(keys.length).keys((Object[])keys), BuilderFactory.LONG);
    }
    
    public final CommandObject<Long> zintercard(final long limit, final byte[]... keys) {
        return new CommandObject<Long>(this.commandArguments(Protocol.Command.ZINTERCARD).add(keys.length).keys((Object[])keys).add(Protocol.Keyword.LIMIT).add(limit), BuilderFactory.LONG);
    }
    
    public final CommandObject<Set<byte[]>> zinter(final ZParams params, final byte[]... keys) {
        return new CommandObject<Set<byte[]>>(this.commandArguments(Protocol.Command.ZINTER).add(keys.length).keys((Object[])keys).addParams(params), BuilderFactory.BINARY_SET);
    }
    
    public final CommandObject<Set<Tuple>> zinterWithScores(final ZParams params, final byte[]... keys) {
        return new CommandObject<Set<Tuple>>(this.commandArguments(Protocol.Command.ZINTER).add(keys.length).keys((Object[])keys).addParams(params).add(Protocol.Keyword.WITHSCORES), BuilderFactory.TUPLE_ZSET);
    }
    
    public final CommandObject<Long> zunionstore(final String dstkey, final String... sets) {
        return new CommandObject<Long>(this.commandArguments(Protocol.Command.ZUNIONSTORE).key(dstkey).add(sets.length).keys((Object[])sets), BuilderFactory.LONG);
    }
    
    public final CommandObject<Long> zunionstore(final String dstkey, final ZParams params, final String... sets) {
        return new CommandObject<Long>(this.commandArguments(Protocol.Command.ZUNIONSTORE).key(dstkey).add(sets.length).keys((Object[])sets).addParams(params), BuilderFactory.LONG);
    }
    
    public final CommandObject<Set<String>> zunion(final ZParams params, final String... keys) {
        return new CommandObject<Set<String>>(this.commandArguments(Protocol.Command.ZUNION).add(keys.length).keys((Object[])keys).addParams(params), BuilderFactory.STRING_ORDERED_SET);
    }
    
    public final CommandObject<Set<Tuple>> zunionWithScores(final ZParams params, final String... keys) {
        return new CommandObject<Set<Tuple>>(this.commandArguments(Protocol.Command.ZUNION).add(keys.length).keys((Object[])keys).addParams(params).add(Protocol.Keyword.WITHSCORES), BuilderFactory.TUPLE_ZSET);
    }
    
    public final CommandObject<Long> zunionstore(final byte[] dstkey, final byte[]... sets) {
        return new CommandObject<Long>(this.commandArguments(Protocol.Command.ZUNIONSTORE).key(dstkey).add(sets.length).keys((Object[])sets), BuilderFactory.LONG);
    }
    
    public final CommandObject<Long> zunionstore(final byte[] dstkey, final ZParams params, final byte[]... sets) {
        return new CommandObject<Long>(this.commandArguments(Protocol.Command.ZUNIONSTORE).key(dstkey).add(sets.length).keys((Object[])sets).addParams(params), BuilderFactory.LONG);
    }
    
    public final CommandObject<Set<byte[]>> zunion(final ZParams params, final byte[]... keys) {
        return new CommandObject<Set<byte[]>>(this.commandArguments(Protocol.Command.ZUNION).add(keys.length).keys((Object[])keys).addParams(params), BuilderFactory.BINARY_SET);
    }
    
    public final CommandObject<Set<Tuple>> zunionWithScores(final ZParams params, final byte[]... keys) {
        return new CommandObject<Set<Tuple>>(this.commandArguments(Protocol.Command.ZUNION).add(keys.length).keys((Object[])keys).addParams(params).add(Protocol.Keyword.WITHSCORES), BuilderFactory.TUPLE_ZSET);
    }
    
    public final CommandObject<KeyValue<String, List<Tuple>>> zmpop(final SortedSetOption option, final String... keys) {
        return new CommandObject<KeyValue<String, List<Tuple>>>(this.commandArguments(Protocol.Command.ZMPOP).add(keys.length).keys((Object[])keys).add(option), BuilderFactory.KEYED_TUPLE_LIST);
    }
    
    public final CommandObject<KeyValue<String, List<Tuple>>> zmpop(final SortedSetOption option, final int count, final String... keys) {
        return new CommandObject<KeyValue<String, List<Tuple>>>(this.commandArguments(Protocol.Command.ZMPOP).add(keys.length).keys((Object[])keys).add(option).add(Protocol.Keyword.COUNT).add(count), BuilderFactory.KEYED_TUPLE_LIST);
    }
    
    public final CommandObject<KeyValue<String, List<Tuple>>> bzmpop(final long timeout, final SortedSetOption option, final String... keys) {
        return new CommandObject<KeyValue<String, List<Tuple>>>(this.commandArguments(Protocol.Command.BZMPOP).blocking().add(timeout).add(keys.length).keys((Object[])keys).add(option), BuilderFactory.KEYED_TUPLE_LIST);
    }
    
    public final CommandObject<KeyValue<String, List<Tuple>>> bzmpop(final long timeout, final SortedSetOption option, final int count, final String... keys) {
        return new CommandObject<KeyValue<String, List<Tuple>>>(this.commandArguments(Protocol.Command.BZMPOP).blocking().add(timeout).add(keys.length).keys((Object[])keys).add(option).add(Protocol.Keyword.COUNT).add(count), BuilderFactory.KEYED_TUPLE_LIST);
    }
    
    public final CommandObject<KeyValue<byte[], List<Tuple>>> zmpop(final SortedSetOption option, final byte[]... keys) {
        return new CommandObject<KeyValue<byte[], List<Tuple>>>(this.commandArguments(Protocol.Command.ZMPOP).add(keys.length).keys((Object[])keys).add(option), BuilderFactory.BINARY_KEYED_TUPLE_LIST);
    }
    
    public final CommandObject<KeyValue<byte[], List<Tuple>>> zmpop(final SortedSetOption option, final int count, final byte[]... keys) {
        return new CommandObject<KeyValue<byte[], List<Tuple>>>(this.commandArguments(Protocol.Command.ZMPOP).add(keys.length).keys((Object[])keys).add(option).add(Protocol.Keyword.COUNT).add(count), BuilderFactory.BINARY_KEYED_TUPLE_LIST);
    }
    
    public final CommandObject<KeyValue<byte[], List<Tuple>>> bzmpop(final long timeout, final SortedSetOption option, final byte[]... keys) {
        return new CommandObject<KeyValue<byte[], List<Tuple>>>(this.commandArguments(Protocol.Command.BZMPOP).blocking().add(timeout).add(keys.length).keys((Object[])keys).add(option), BuilderFactory.BINARY_KEYED_TUPLE_LIST);
    }
    
    public final CommandObject<KeyValue<byte[], List<Tuple>>> bzmpop(final long timeout, final SortedSetOption option, final int count, final byte[]... keys) {
        return new CommandObject<KeyValue<byte[], List<Tuple>>>(this.commandArguments(Protocol.Command.BZMPOP).blocking().add(timeout).add(keys.length).keys((Object[])keys).add(option).add(Protocol.Keyword.COUNT).add(count), BuilderFactory.BINARY_KEYED_TUPLE_LIST);
    }
    
    public final CommandObject<Long> geoadd(final String key, final double longitude, final double latitude, final String member) {
        return new CommandObject<Long>(this.commandArguments(Protocol.Command.GEOADD).key(key).add(longitude).add(latitude).add(member), BuilderFactory.LONG);
    }
    
    public final CommandObject<Long> geoadd(final String key, final Map<String, GeoCoordinate> memberCoordinateMap) {
        return new CommandObject<Long>(this.addGeoCoordinateFlatMapArgs(this.commandArguments(Protocol.Command.GEOADD).key(key), memberCoordinateMap), BuilderFactory.LONG);
    }
    
    public final CommandObject<Long> geoadd(final String key, final GeoAddParams params, final Map<String, GeoCoordinate> memberCoordinateMap) {
        return new CommandObject<Long>(this.addGeoCoordinateFlatMapArgs(this.commandArguments(Protocol.Command.GEOADD).key(key).addParams(params), memberCoordinateMap), BuilderFactory.LONG);
    }
    
    public final CommandObject<Double> geodist(final String key, final String member1, final String member2) {
        return new CommandObject<Double>(this.commandArguments(Protocol.Command.GEODIST).key(key).add(member1).add(member2), BuilderFactory.DOUBLE);
    }
    
    public final CommandObject<Double> geodist(final String key, final String member1, final String member2, final GeoUnit unit) {
        return new CommandObject<Double>(this.commandArguments(Protocol.Command.GEODIST).key(key).add(member1).add(member2).add(unit), BuilderFactory.DOUBLE);
    }
    
    public final CommandObject<List<String>> geohash(final String key, final String... members) {
        return new CommandObject<List<String>>(this.commandArguments(Protocol.Command.GEOHASH).key(key).addObjects((Object[])members), BuilderFactory.STRING_LIST);
    }
    
    public final CommandObject<List<GeoCoordinate>> geopos(final String key, final String... members) {
        return new CommandObject<List<GeoCoordinate>>(this.commandArguments(Protocol.Command.GEOPOS).key(key).addObjects((Object[])members), BuilderFactory.GEO_COORDINATE_LIST);
    }
    
    public final CommandObject<Long> geoadd(final byte[] key, final double longitude, final double latitude, final byte[] member) {
        return new CommandObject<Long>(this.commandArguments(Protocol.Command.GEOADD).key(key).add(longitude).add(latitude).add(member), BuilderFactory.LONG);
    }
    
    public final CommandObject<Long> geoadd(final byte[] key, final Map<byte[], GeoCoordinate> memberCoordinateMap) {
        return new CommandObject<Long>(this.addGeoCoordinateFlatMapArgs(this.commandArguments(Protocol.Command.GEOADD).key(key), memberCoordinateMap), BuilderFactory.LONG);
    }
    
    public final CommandObject<Long> geoadd(final byte[] key, final GeoAddParams params, final Map<byte[], GeoCoordinate> memberCoordinateMap) {
        return new CommandObject<Long>(this.addGeoCoordinateFlatMapArgs(this.commandArguments(Protocol.Command.GEOADD).key(key).addParams(params), memberCoordinateMap), BuilderFactory.LONG);
    }
    
    public final CommandObject<Double> geodist(final byte[] key, final byte[] member1, final byte[] member2) {
        return new CommandObject<Double>(this.commandArguments(Protocol.Command.GEODIST).key(key).add(member1).add(member2), BuilderFactory.DOUBLE);
    }
    
    public final CommandObject<Double> geodist(final byte[] key, final byte[] member1, final byte[] member2, final GeoUnit unit) {
        return new CommandObject<Double>(this.commandArguments(Protocol.Command.GEODIST).key(key).add(member1).add(member2).add(unit), BuilderFactory.DOUBLE);
    }
    
    public final CommandObject<List<byte[]>> geohash(final byte[] key, final byte[]... members) {
        return new CommandObject<List<byte[]>>(this.commandArguments(Protocol.Command.GEOHASH).key(key).addObjects((Object[])members), BuilderFactory.BINARY_LIST);
    }
    
    public final CommandObject<List<GeoCoordinate>> geopos(final byte[] key, final byte[]... members) {
        return new CommandObject<List<GeoCoordinate>>(this.commandArguments(Protocol.Command.GEOPOS).key(key).addObjects((Object[])members), BuilderFactory.GEO_COORDINATE_LIST);
    }
    
    public final CommandObject<List<GeoRadiusResponse>> georadius(final String key, final double longitude, final double latitude, final double radius, final GeoUnit unit) {
        return new CommandObject<List<GeoRadiusResponse>>(this.commandArguments(Protocol.Command.GEORADIUS).key(key).add(longitude).add(latitude).add(radius).add(unit), BuilderFactory.GEORADIUS_WITH_PARAMS_RESULT);
    }
    
    public final CommandObject<List<GeoRadiusResponse>> georadius(final String key, final double longitude, final double latitude, final double radius, final GeoUnit unit, final GeoRadiusParam param) {
        return new CommandObject<List<GeoRadiusResponse>>(this.commandArguments(Protocol.Command.GEORADIUS).key(key).add(longitude).add(latitude).add(radius).add(unit).addParams(param), BuilderFactory.GEORADIUS_WITH_PARAMS_RESULT);
    }
    
    public final CommandObject<List<GeoRadiusResponse>> georadiusReadonly(final String key, final double longitude, final double latitude, final double radius, final GeoUnit unit) {
        return new CommandObject<List<GeoRadiusResponse>>(this.commandArguments(Protocol.Command.GEORADIUS_RO).key(key).add(longitude).add(latitude).add(radius).add(unit), BuilderFactory.GEORADIUS_WITH_PARAMS_RESULT);
    }
    
    public final CommandObject<List<GeoRadiusResponse>> georadiusReadonly(final String key, final double longitude, final double latitude, final double radius, final GeoUnit unit, final GeoRadiusParam param) {
        return new CommandObject<List<GeoRadiusResponse>>(this.commandArguments(Protocol.Command.GEORADIUS_RO).key(key).add(longitude).add(latitude).add(radius).add(unit).addParams(param), BuilderFactory.GEORADIUS_WITH_PARAMS_RESULT);
    }
    
    public final CommandObject<Long> georadiusStore(final String key, final double longitude, final double latitude, final double radius, final GeoUnit unit, final GeoRadiusParam param, final GeoRadiusStoreParam storeParam) {
        return new CommandObject<Long>(this.commandArguments(Protocol.Command.GEORADIUS).key(key).add(longitude).add(latitude).add(radius).add(unit).addParams(param).addParams(storeParam), BuilderFactory.LONG);
    }
    
    public final CommandObject<List<GeoRadiusResponse>> georadiusByMember(final String key, final String member, final double radius, final GeoUnit unit) {
        return new CommandObject<List<GeoRadiusResponse>>(this.commandArguments(Protocol.Command.GEORADIUSBYMEMBER).key(key).add(member).add(radius).add(unit), BuilderFactory.GEORADIUS_WITH_PARAMS_RESULT);
    }
    
    public final CommandObject<List<GeoRadiusResponse>> georadiusByMember(final String key, final String member, final double radius, final GeoUnit unit, final GeoRadiusParam param) {
        return new CommandObject<List<GeoRadiusResponse>>(this.commandArguments(Protocol.Command.GEORADIUSBYMEMBER).key(key).add(member).add(radius).add(unit).addParams(param), BuilderFactory.GEORADIUS_WITH_PARAMS_RESULT);
    }
    
    public final CommandObject<List<GeoRadiusResponse>> georadiusByMemberReadonly(final String key, final String member, final double radius, final GeoUnit unit) {
        return new CommandObject<List<GeoRadiusResponse>>(this.commandArguments(Protocol.Command.GEORADIUSBYMEMBER_RO).key(key).add(member).add(radius).add(unit), BuilderFactory.GEORADIUS_WITH_PARAMS_RESULT);
    }
    
    public final CommandObject<List<GeoRadiusResponse>> georadiusByMemberReadonly(final String key, final String member, final double radius, final GeoUnit unit, final GeoRadiusParam param) {
        return new CommandObject<List<GeoRadiusResponse>>(this.commandArguments(Protocol.Command.GEORADIUSBYMEMBER_RO).key(key).add(member).add(radius).add(unit).addParams(param), BuilderFactory.GEORADIUS_WITH_PARAMS_RESULT);
    }
    
    public final CommandObject<Long> georadiusByMemberStore(final String key, final String member, final double radius, final GeoUnit unit, final GeoRadiusParam param, final GeoRadiusStoreParam storeParam) {
        return new CommandObject<Long>(this.commandArguments(Protocol.Command.GEORADIUSBYMEMBER).key(key).add(member).add(radius).add(unit).addParams(param).addParams(storeParam), BuilderFactory.LONG);
    }
    
    public final CommandObject<List<GeoRadiusResponse>> georadius(final byte[] key, final double longitude, final double latitude, final double radius, final GeoUnit unit) {
        return new CommandObject<List<GeoRadiusResponse>>(this.commandArguments(Protocol.Command.GEORADIUS).key(key).add(longitude).add(latitude).add(radius).add(unit), BuilderFactory.GEORADIUS_WITH_PARAMS_RESULT);
    }
    
    public final CommandObject<List<GeoRadiusResponse>> georadius(final byte[] key, final double longitude, final double latitude, final double radius, final GeoUnit unit, final GeoRadiusParam param) {
        return new CommandObject<List<GeoRadiusResponse>>(this.commandArguments(Protocol.Command.GEORADIUS).key(key).add(longitude).add(latitude).add(radius).add(unit).addParams(param), BuilderFactory.GEORADIUS_WITH_PARAMS_RESULT);
    }
    
    public final CommandObject<List<GeoRadiusResponse>> georadiusReadonly(final byte[] key, final double longitude, final double latitude, final double radius, final GeoUnit unit) {
        return new CommandObject<List<GeoRadiusResponse>>(this.commandArguments(Protocol.Command.GEORADIUS_RO).key(key).add(longitude).add(latitude).add(radius).add(unit), BuilderFactory.GEORADIUS_WITH_PARAMS_RESULT);
    }
    
    public final CommandObject<List<GeoRadiusResponse>> georadiusReadonly(final byte[] key, final double longitude, final double latitude, final double radius, final GeoUnit unit, final GeoRadiusParam param) {
        return new CommandObject<List<GeoRadiusResponse>>(this.commandArguments(Protocol.Command.GEORADIUS_RO).key(key).add(longitude).add(latitude).add(radius).add(unit).addParams(param), BuilderFactory.GEORADIUS_WITH_PARAMS_RESULT);
    }
    
    public final CommandObject<Long> georadiusStore(final byte[] key, final double longitude, final double latitude, final double radius, final GeoUnit unit, final GeoRadiusParam param, final GeoRadiusStoreParam storeParam) {
        return new CommandObject<Long>(this.commandArguments(Protocol.Command.GEORADIUS).key(key).add(longitude).add(latitude).add(radius).add(unit).addParams(param).addParams(storeParam), BuilderFactory.LONG);
    }
    
    public final CommandObject<List<GeoRadiusResponse>> georadiusByMember(final byte[] key, final byte[] member, final double radius, final GeoUnit unit) {
        return new CommandObject<List<GeoRadiusResponse>>(this.commandArguments(Protocol.Command.GEORADIUSBYMEMBER).key(key).add(member).add(radius).add(unit), BuilderFactory.GEORADIUS_WITH_PARAMS_RESULT);
    }
    
    public final CommandObject<List<GeoRadiusResponse>> georadiusByMember(final byte[] key, final byte[] member, final double radius, final GeoUnit unit, final GeoRadiusParam param) {
        return new CommandObject<List<GeoRadiusResponse>>(this.commandArguments(Protocol.Command.GEORADIUSBYMEMBER).key(key).add(member).add(radius).add(unit).addParams(param), BuilderFactory.GEORADIUS_WITH_PARAMS_RESULT);
    }
    
    public final CommandObject<List<GeoRadiusResponse>> georadiusByMemberReadonly(final byte[] key, final byte[] member, final double radius, final GeoUnit unit) {
        return new CommandObject<List<GeoRadiusResponse>>(this.commandArguments(Protocol.Command.GEORADIUSBYMEMBER_RO).key(key).add(member).add(radius).add(unit), BuilderFactory.GEORADIUS_WITH_PARAMS_RESULT);
    }
    
    public final CommandObject<List<GeoRadiusResponse>> georadiusByMemberReadonly(final byte[] key, final byte[] member, final double radius, final GeoUnit unit, final GeoRadiusParam param) {
        return new CommandObject<List<GeoRadiusResponse>>(this.commandArguments(Protocol.Command.GEORADIUSBYMEMBER_RO).key(key).add(member).add(radius).add(unit).addParams(param), BuilderFactory.GEORADIUS_WITH_PARAMS_RESULT);
    }
    
    public final CommandObject<Long> georadiusByMemberStore(final byte[] key, final byte[] member, final double radius, final GeoUnit unit, final GeoRadiusParam param, final GeoRadiusStoreParam storeParam) {
        return new CommandObject<Long>(this.commandArguments(Protocol.Command.GEORADIUSBYMEMBER).key(key).add(member).add(radius).add(unit).addParams(param).addParams(storeParam), BuilderFactory.LONG);
    }
    
    public final CommandObject<List<GeoRadiusResponse>> geosearch(final String key, final String member, final double radius, final GeoUnit unit) {
        return new CommandObject<List<GeoRadiusResponse>>(this.commandArguments(Protocol.Command.GEOSEARCH).key(key).add(Protocol.Keyword.FROMMEMBER).add(member).add(Protocol.Keyword.BYRADIUS).add(radius).add(unit), BuilderFactory.GEORADIUS_WITH_PARAMS_RESULT);
    }
    
    public final CommandObject<List<GeoRadiusResponse>> geosearch(final String key, final GeoCoordinate coord, final double radius, final GeoUnit unit) {
        return new CommandObject<List<GeoRadiusResponse>>(this.commandArguments(Protocol.Command.GEOSEARCH).key(key).add(Protocol.Keyword.FROMLONLAT).add(coord.getLongitude()).add(coord.getLatitude()).add(Protocol.Keyword.BYRADIUS).add(radius).add(unit), BuilderFactory.GEORADIUS_WITH_PARAMS_RESULT);
    }
    
    public final CommandObject<List<GeoRadiusResponse>> geosearch(final String key, final String member, final double width, final double height, final GeoUnit unit) {
        return new CommandObject<List<GeoRadiusResponse>>(this.commandArguments(Protocol.Command.GEOSEARCH).key(key).add(Protocol.Keyword.FROMMEMBER).add(member).add(Protocol.Keyword.BYBOX).add(width).add(height).add(unit), BuilderFactory.GEORADIUS_WITH_PARAMS_RESULT);
    }
    
    public final CommandObject<List<GeoRadiusResponse>> geosearch(final String key, final GeoCoordinate coord, final double width, final double height, final GeoUnit unit) {
        return new CommandObject<List<GeoRadiusResponse>>(this.commandArguments(Protocol.Command.GEOSEARCH).key(key).add(Protocol.Keyword.FROMLONLAT).add(coord.getLongitude()).add(coord.getLatitude()).add(Protocol.Keyword.BYBOX).add(width).add(height).add(unit), BuilderFactory.GEORADIUS_WITH_PARAMS_RESULT);
    }
    
    public final CommandObject<List<GeoRadiusResponse>> geosearch(final String key, final GeoSearchParam params) {
        return new CommandObject<List<GeoRadiusResponse>>(this.commandArguments(Protocol.Command.GEOSEARCH).key(key).addParams(params), BuilderFactory.GEORADIUS_WITH_PARAMS_RESULT);
    }
    
    public final CommandObject<Long> geosearchStore(final String dest, final String src, final String member, final double radius, final GeoUnit unit) {
        return new CommandObject<Long>(this.commandArguments(Protocol.Command.GEOSEARCHSTORE).key(dest).add(src).add(Protocol.Keyword.FROMMEMBER).add(member).add(Protocol.Keyword.BYRADIUS).add(radius).add(unit), BuilderFactory.LONG);
    }
    
    public final CommandObject<Long> geosearchStore(final String dest, final String src, final GeoCoordinate coord, final double radius, final GeoUnit unit) {
        return new CommandObject<Long>(this.commandArguments(Protocol.Command.GEOSEARCHSTORE).key(dest).add(src).add(Protocol.Keyword.FROMLONLAT).add(coord.getLongitude()).add(coord.getLatitude()).add(Protocol.Keyword.BYRADIUS).add(radius).add(unit), BuilderFactory.LONG);
    }
    
    public final CommandObject<Long> geosearchStore(final String dest, final String src, final String member, final double width, final double height, final GeoUnit unit) {
        return new CommandObject<Long>(this.commandArguments(Protocol.Command.GEOSEARCHSTORE).key(dest).add(src).add(Protocol.Keyword.FROMMEMBER).add(member).add(Protocol.Keyword.BYBOX).add(width).add(height).add(unit), BuilderFactory.LONG);
    }
    
    public final CommandObject<Long> geosearchStore(final String dest, final String src, final GeoCoordinate coord, final double width, final double height, final GeoUnit unit) {
        return new CommandObject<Long>(this.commandArguments(Protocol.Command.GEOSEARCHSTORE).key(dest).add(src).add(Protocol.Keyword.FROMLONLAT).add(coord.getLongitude()).add(coord.getLatitude()).add(Protocol.Keyword.BYBOX).add(width).add(height).add(unit), BuilderFactory.LONG);
    }
    
    public final CommandObject<Long> geosearchStore(final String dest, final String src, final GeoSearchParam params) {
        return new CommandObject<Long>(this.commandArguments(Protocol.Command.GEOSEARCHSTORE).key(dest).add(src).addParams(params), BuilderFactory.LONG);
    }
    
    public final CommandObject<Long> geosearchStoreStoreDist(final String dest, final String src, final GeoSearchParam params) {
        return new CommandObject<Long>(this.commandArguments(Protocol.Command.GEOSEARCHSTORE).key(dest).add(src).addParams(params).add(Protocol.Keyword.STOREDIST), BuilderFactory.LONG);
    }
    
    public final CommandObject<List<GeoRadiusResponse>> geosearch(final byte[] key, final byte[] member, final double radius, final GeoUnit unit) {
        return new CommandObject<List<GeoRadiusResponse>>(this.commandArguments(Protocol.Command.GEOSEARCH).key(key).add(Protocol.Keyword.FROMMEMBER).add(member).add(Protocol.Keyword.BYRADIUS).add(radius).add(unit), BuilderFactory.GEORADIUS_WITH_PARAMS_RESULT);
    }
    
    public final CommandObject<List<GeoRadiusResponse>> geosearch(final byte[] key, final GeoCoordinate coord, final double radius, final GeoUnit unit) {
        return new CommandObject<List<GeoRadiusResponse>>(this.commandArguments(Protocol.Command.GEOSEARCH).key(key).add(Protocol.Keyword.FROMLONLAT).add(coord.getLongitude()).add(coord.getLatitude()).add(Protocol.Keyword.BYRADIUS).add(radius).add(unit), BuilderFactory.GEORADIUS_WITH_PARAMS_RESULT);
    }
    
    public final CommandObject<List<GeoRadiusResponse>> geosearch(final byte[] key, final byte[] member, final double width, final double height, final GeoUnit unit) {
        return new CommandObject<List<GeoRadiusResponse>>(this.commandArguments(Protocol.Command.GEOSEARCH).key(key).add(Protocol.Keyword.FROMMEMBER).add(member).add(Protocol.Keyword.BYBOX).add(width).add(height).add(unit), BuilderFactory.GEORADIUS_WITH_PARAMS_RESULT);
    }
    
    public final CommandObject<List<GeoRadiusResponse>> geosearch(final byte[] key, final GeoCoordinate coord, final double width, final double height, final GeoUnit unit) {
        return new CommandObject<List<GeoRadiusResponse>>(this.commandArguments(Protocol.Command.GEOSEARCH).key(key).add(Protocol.Keyword.FROMLONLAT).add(coord.getLongitude()).add(coord.getLatitude()).add(Protocol.Keyword.BYBOX).add(width).add(height).add(unit), BuilderFactory.GEORADIUS_WITH_PARAMS_RESULT);
    }
    
    public final CommandObject<List<GeoRadiusResponse>> geosearch(final byte[] key, final GeoSearchParam params) {
        return new CommandObject<List<GeoRadiusResponse>>(this.commandArguments(Protocol.Command.GEOSEARCH).key(key).addParams(params), BuilderFactory.GEORADIUS_WITH_PARAMS_RESULT);
    }
    
    public final CommandObject<Long> geosearchStore(final byte[] dest, final byte[] src, final byte[] member, final double radius, final GeoUnit unit) {
        return new CommandObject<Long>(this.commandArguments(Protocol.Command.GEOSEARCHSTORE).key(dest).add(src).add(Protocol.Keyword.FROMMEMBER).add(member).add(Protocol.Keyword.BYRADIUS).add(radius).add(unit), BuilderFactory.LONG);
    }
    
    public final CommandObject<Long> geosearchStore(final byte[] dest, final byte[] src, final GeoCoordinate coord, final double radius, final GeoUnit unit) {
        return new CommandObject<Long>(this.commandArguments(Protocol.Command.GEOSEARCHSTORE).key(dest).add(src).add(Protocol.Keyword.FROMLONLAT).add(coord.getLongitude()).add(coord.getLatitude()).add(Protocol.Keyword.BYRADIUS).add(radius).add(unit), BuilderFactory.LONG);
    }
    
    public final CommandObject<Long> geosearchStore(final byte[] dest, final byte[] src, final byte[] member, final double width, final double height, final GeoUnit unit) {
        return new CommandObject<Long>(this.commandArguments(Protocol.Command.GEOSEARCHSTORE).key(dest).add(src).add(Protocol.Keyword.FROMMEMBER).add(member).add(Protocol.Keyword.BYBOX).add(width).add(height).add(unit), BuilderFactory.LONG);
    }
    
    public final CommandObject<Long> geosearchStore(final byte[] dest, final byte[] src, final GeoCoordinate coord, final double width, final double height, final GeoUnit unit) {
        return new CommandObject<Long>(this.commandArguments(Protocol.Command.GEOSEARCHSTORE).key(dest).add(src).add(Protocol.Keyword.FROMLONLAT).add(coord.getLongitude()).add(coord.getLatitude()).add(Protocol.Keyword.BYBOX).add(width).add(height).add(unit), BuilderFactory.LONG);
    }
    
    public final CommandObject<Long> geosearchStore(final byte[] dest, final byte[] src, final GeoSearchParam params) {
        return new CommandObject<Long>(this.commandArguments(Protocol.Command.GEOSEARCHSTORE).key(dest).add(src).addParams(params), BuilderFactory.LONG);
    }
    
    public final CommandObject<Long> geosearchStoreStoreDist(final byte[] dest, final byte[] src, final GeoSearchParam params) {
        return new CommandObject<Long>(this.commandArguments(Protocol.Command.GEOSEARCHSTORE).key(dest).add(src).addParams(params).add(Protocol.Keyword.STOREDIST), BuilderFactory.LONG);
    }
    
    public final CommandObject<Long> pfadd(final String key, final String... elements) {
        return new CommandObject<Long>(this.commandArguments(Protocol.Command.PFADD).key(key).addObjects((Object[])elements), BuilderFactory.LONG);
    }
    
    public final CommandObject<String> pfmerge(final String destkey, final String... sourcekeys) {
        return new CommandObject<String>(this.commandArguments(Protocol.Command.PFMERGE).key(destkey).keys((Object[])sourcekeys), BuilderFactory.STRING);
    }
    
    public final CommandObject<Long> pfadd(final byte[] key, final byte[]... elements) {
        return new CommandObject<Long>(this.commandArguments(Protocol.Command.PFADD).key(key).addObjects((Object[])elements), BuilderFactory.LONG);
    }
    
    public final CommandObject<String> pfmerge(final byte[] destkey, final byte[]... sourcekeys) {
        return new CommandObject<String>(this.commandArguments(Protocol.Command.PFMERGE).key(destkey).keys((Object[])sourcekeys), BuilderFactory.STRING);
    }
    
    public final CommandObject<Long> pfcount(final String key) {
        return new CommandObject<Long>(this.commandArguments(Protocol.Command.PFCOUNT).key(key), BuilderFactory.LONG);
    }
    
    public final CommandObject<Long> pfcount(final String... keys) {
        return new CommandObject<Long>(this.commandArguments(Protocol.Command.PFCOUNT).keys((Object[])keys), BuilderFactory.LONG);
    }
    
    public final CommandObject<Long> pfcount(final byte[] key) {
        return new CommandObject<Long>(this.commandArguments(Protocol.Command.PFCOUNT).key(key), BuilderFactory.LONG);
    }
    
    public final CommandObject<Long> pfcount(final byte[]... keys) {
        return new CommandObject<Long>(this.commandArguments(Protocol.Command.PFCOUNT).keys((Object[])keys), BuilderFactory.LONG);
    }
    
    public final CommandObject<StreamEntryID> xadd(final String key, final StreamEntryID id, final Map<String, String> hash) {
        return new CommandObject<StreamEntryID>(this.addFlatMapArgs(this.commandArguments(Protocol.Command.XADD).key(key).add((id == null) ? StreamEntryID.NEW_ENTRY : id), hash), BuilderFactory.STREAM_ENTRY_ID);
    }
    
    public final CommandObject<StreamEntryID> xadd(final String key, final XAddParams params, final Map<String, String> hash) {
        return new CommandObject<StreamEntryID>(this.addFlatMapArgs(this.commandArguments(Protocol.Command.XADD).key(key).addParams(params), hash), BuilderFactory.STREAM_ENTRY_ID);
    }
    
    public final CommandObject<Long> xlen(final String key) {
        return new CommandObject<Long>(this.commandArguments(Protocol.Command.XLEN).key(key), BuilderFactory.LONG);
    }
    
    public final CommandObject<byte[]> xadd(final byte[] key, final XAddParams params, final Map<byte[], byte[]> hash) {
        return new CommandObject<byte[]>(this.addFlatMapArgs(this.commandArguments(Protocol.Command.XADD).key(key).addParams(params), hash), BuilderFactory.BINARY);
    }
    
    public final CommandObject<Long> xlen(final byte[] key) {
        return new CommandObject<Long>(this.commandArguments(Protocol.Command.XLEN).key(key), BuilderFactory.LONG);
    }
    
    public final CommandObject<List<StreamEntry>> xrange(final String key, final StreamEntryID start, final StreamEntryID end) {
        return new CommandObject<List<StreamEntry>>(this.commandArguments(Protocol.Command.XRANGE).key(key).add((start == null) ? "-" : start).add((end == null) ? "+" : end), BuilderFactory.STREAM_ENTRY_LIST);
    }
    
    public final CommandObject<List<StreamEntry>> xrange(final String key, final StreamEntryID start, final StreamEntryID end, final int count) {
        return new CommandObject<List<StreamEntry>>(this.commandArguments(Protocol.Command.XRANGE).key(key).add((start == null) ? "-" : start).add((end == null) ? "+" : end).add(Protocol.Keyword.COUNT).add(count), BuilderFactory.STREAM_ENTRY_LIST);
    }
    
    public final CommandObject<List<StreamEntry>> xrevrange(final String key, final StreamEntryID end, final StreamEntryID start) {
        return new CommandObject<List<StreamEntry>>(this.commandArguments(Protocol.Command.XREVRANGE).key(key).add((end == null) ? "+" : end).add((start == null) ? "-" : start), BuilderFactory.STREAM_ENTRY_LIST);
    }
    
    public final CommandObject<List<StreamEntry>> xrevrange(final String key, final StreamEntryID end, final StreamEntryID start, final int count) {
        return new CommandObject<List<StreamEntry>>(this.commandArguments(Protocol.Command.XREVRANGE).key(key).add((end == null) ? "+" : end).add((start == null) ? "-" : start).add(Protocol.Keyword.COUNT).add(count), BuilderFactory.STREAM_ENTRY_LIST);
    }
    
    public final CommandObject<List<StreamEntry>> xrange(final String key, final String start, final String end) {
        return new CommandObject<List<StreamEntry>>(this.commandArguments(Protocol.Command.XRANGE).key(key).add(start).add(end), BuilderFactory.STREAM_ENTRY_LIST);
    }
    
    public final CommandObject<List<StreamEntry>> xrange(final String key, final String start, final String end, final int count) {
        return new CommandObject<List<StreamEntry>>(this.commandArguments(Protocol.Command.XRANGE).key(key).add(start).add(end).add(Protocol.Keyword.COUNT).add(count), BuilderFactory.STREAM_ENTRY_LIST);
    }
    
    public final CommandObject<List<StreamEntry>> xrevrange(final String key, final String end, final String start) {
        return new CommandObject<List<StreamEntry>>(this.commandArguments(Protocol.Command.XREVRANGE).key(key).add(end).add(start), BuilderFactory.STREAM_ENTRY_LIST);
    }
    
    public final CommandObject<List<StreamEntry>> xrevrange(final String key, final String end, final String start, final int count) {
        return new CommandObject<List<StreamEntry>>(this.commandArguments(Protocol.Command.XREVRANGE).key(key).add(end).add(start).add(Protocol.Keyword.COUNT).add(count), BuilderFactory.STREAM_ENTRY_LIST);
    }
    
    public final CommandObject<List<byte[]>> xrange(final byte[] key, final byte[] start, final byte[] end) {
        return new CommandObject<List<byte[]>>(this.commandArguments(Protocol.Command.XRANGE).key(key).add((start == null) ? "-" : start).add((end == null) ? "+" : end), BuilderFactory.BINARY_LIST);
    }
    
    public final CommandObject<List<byte[]>> xrange(final byte[] key, final byte[] start, final byte[] end, final int count) {
        return new CommandObject<List<byte[]>>(this.commandArguments(Protocol.Command.XRANGE).key(key).add((start == null) ? "-" : start).add((end == null) ? "+" : end).add(Protocol.Keyword.COUNT).add(count), BuilderFactory.BINARY_LIST);
    }
    
    public final CommandObject<List<byte[]>> xrevrange(final byte[] key, final byte[] end, final byte[] start) {
        return new CommandObject<List<byte[]>>(this.commandArguments(Protocol.Command.XREVRANGE).key(key).add((end == null) ? "+" : end).add((start == null) ? "-" : start), BuilderFactory.BINARY_LIST);
    }
    
    public final CommandObject<List<byte[]>> xrevrange(final byte[] key, final byte[] end, final byte[] start, final int count) {
        return new CommandObject<List<byte[]>>(this.commandArguments(Protocol.Command.XREVRANGE).key(key).add((end == null) ? "+" : end).add((start == null) ? "-" : start).add(Protocol.Keyword.COUNT).add(count), BuilderFactory.BINARY_LIST);
    }
    
    public final CommandObject<Long> xack(final String key, final String group, final StreamEntryID... ids) {
        return new CommandObject<Long>(this.commandArguments(Protocol.Command.XACK).key(key).add(group).addObjects((Object[])ids), BuilderFactory.LONG);
    }
    
    public final CommandObject<Long> xack(final byte[] key, final byte[] group, final byte[]... ids) {
        return new CommandObject<Long>(this.commandArguments(Protocol.Command.XACK).key(key).add(group).addObjects((Object[])ids), BuilderFactory.LONG);
    }
    
    public final CommandObject<String> xgroupCreate(final String key, final String groupName, final StreamEntryID id, final boolean makeStream) {
        final CommandArguments args = this.commandArguments(Protocol.Command.XGROUP).add(Protocol.Keyword.CREATE).key(key).add(groupName).add((id == null) ? "0-0" : id);
        if (makeStream) {
            args.add(Protocol.Keyword.MKSTREAM);
        }
        return new CommandObject<String>(args, BuilderFactory.STRING);
    }
    
    public final CommandObject<String> xgroupSetID(final String key, final String groupName, final StreamEntryID id) {
        return new CommandObject<String>(this.commandArguments(Protocol.Command.XGROUP).add(Protocol.Keyword.SETID).key(key).add(groupName).add(id), BuilderFactory.STRING);
    }
    
    public final CommandObject<Long> xgroupDestroy(final String key, final String groupName) {
        return new CommandObject<Long>(this.commandArguments(Protocol.Command.XGROUP).add(Protocol.Keyword.DESTROY).key(key).add(groupName), BuilderFactory.LONG);
    }
    
    public final CommandObject<Boolean> xgroupCreateConsumer(final String key, final String groupName, final String consumerName) {
        return new CommandObject<Boolean>(this.commandArguments(Protocol.Command.XGROUP).add(Protocol.Keyword.CREATECONSUMER).key(key).add(groupName).add(consumerName), BuilderFactory.BOOLEAN);
    }
    
    public final CommandObject<Long> xgroupDelConsumer(final String key, final String groupName, final String consumerName) {
        return new CommandObject<Long>(this.commandArguments(Protocol.Command.XGROUP).add(Protocol.Keyword.DELCONSUMER).key(key).add(groupName).add(consumerName), BuilderFactory.LONG);
    }
    
    public final CommandObject<String> xgroupCreate(final byte[] key, final byte[] groupName, final byte[] id, final boolean makeStream) {
        final CommandArguments args = this.commandArguments(Protocol.Command.XGROUP).add(Protocol.Keyword.CREATE).key(key).add(groupName).add(id);
        if (makeStream) {
            args.add(Protocol.Keyword.MKSTREAM);
        }
        return new CommandObject<String>(args, BuilderFactory.STRING);
    }
    
    public final CommandObject<String> xgroupSetID(final byte[] key, final byte[] groupName, final byte[] id) {
        return new CommandObject<String>(this.commandArguments(Protocol.Command.XGROUP).add(Protocol.Keyword.SETID).key(key).add(groupName).add(id), BuilderFactory.STRING);
    }
    
    public final CommandObject<Long> xgroupDestroy(final byte[] key, final byte[] groupName) {
        return new CommandObject<Long>(this.commandArguments(Protocol.Command.XGROUP).add(Protocol.Keyword.DESTROY).key(key).add(groupName), BuilderFactory.LONG);
    }
    
    public final CommandObject<Boolean> xgroupCreateConsumer(final byte[] key, final byte[] groupName, final byte[] consumerName) {
        return new CommandObject<Boolean>(this.commandArguments(Protocol.Command.XGROUP).add(Protocol.Keyword.CREATECONSUMER).key(key).add(groupName).add(consumerName), BuilderFactory.BOOLEAN);
    }
    
    public final CommandObject<Long> xgroupDelConsumer(final byte[] key, final byte[] groupName, final byte[] consumerName) {
        return new CommandObject<Long>(this.commandArguments(Protocol.Command.XGROUP).add(Protocol.Keyword.DELCONSUMER).key(key).add(groupName).add(consumerName), BuilderFactory.LONG);
    }
    
    public final CommandObject<Long> xdel(final String key, final StreamEntryID... ids) {
        return new CommandObject<Long>(this.commandArguments(Protocol.Command.XDEL).key(key).addObjects((Object[])ids), BuilderFactory.LONG);
    }
    
    public final CommandObject<Long> xtrim(final String key, final long maxLen, final boolean approximate) {
        final CommandArguments args = this.commandArguments(Protocol.Command.XTRIM).key(key).add(Protocol.Keyword.MAXLEN);
        if (approximate) {
            args.add(Protocol.BYTES_TILDE);
        }
        args.add(maxLen);
        return new CommandObject<Long>(args, BuilderFactory.LONG);
    }
    
    public final CommandObject<Long> xtrim(final String key, final XTrimParams params) {
        return new CommandObject<Long>(this.commandArguments(Protocol.Command.XTRIM).key(key).addParams(params), BuilderFactory.LONG);
    }
    
    public final CommandObject<Long> xdel(final byte[] key, final byte[]... ids) {
        return new CommandObject<Long>(this.commandArguments(Protocol.Command.XDEL).key(key).addObjects((Object[])ids), BuilderFactory.LONG);
    }
    
    public final CommandObject<Long> xtrim(final byte[] key, final long maxLen, final boolean approximateLength) {
        final CommandArguments args = this.commandArguments(Protocol.Command.XTRIM).key(key).add(Protocol.Keyword.MAXLEN);
        if (approximateLength) {
            args.add(Protocol.BYTES_TILDE);
        }
        args.add(maxLen);
        return new CommandObject<Long>(args, BuilderFactory.LONG);
    }
    
    public final CommandObject<Long> xtrim(final byte[] key, final XTrimParams params) {
        return new CommandObject<Long>(this.commandArguments(Protocol.Command.XTRIM).key(key).addParams(params), BuilderFactory.LONG);
    }
    
    public final CommandObject<StreamPendingSummary> xpending(final String key, final String groupName) {
        return new CommandObject<StreamPendingSummary>(this.commandArguments(Protocol.Command.XPENDING).key(key).add(groupName), BuilderFactory.STREAM_PENDING_SUMMARY);
    }
    
    @Deprecated
    public final CommandObject<List<StreamPendingEntry>> xpending(final String key, final String groupName, final StreamEntryID start, final StreamEntryID end, final int count, final String consumerName) {
        final CommandArguments args = this.commandArguments(Protocol.Command.XPENDING).key(key).add(groupName).add((start == null) ? "-" : start).add((end == null) ? "+" : end).add(count);
        if (consumerName != null) {
            args.add(consumerName);
        }
        return new CommandObject<List<StreamPendingEntry>>(args, BuilderFactory.STREAM_PENDING_ENTRY_LIST);
    }
    
    public final CommandObject<List<StreamPendingEntry>> xpending(final String key, final String groupName, final XPendingParams params) {
        return new CommandObject<List<StreamPendingEntry>>(this.commandArguments(Protocol.Command.XPENDING).key(key).add(groupName).addParams(params), BuilderFactory.STREAM_PENDING_ENTRY_LIST);
    }
    
    public final CommandObject<Object> xpending(final byte[] key, final byte[] groupName) {
        return new CommandObject<Object>(this.commandArguments(Protocol.Command.XPENDING).key(key).add(groupName), BuilderFactory.RAW_OBJECT);
    }
    
    @Deprecated
    public final CommandObject<List<Object>> xpending(final byte[] key, final byte[] groupName, final byte[] start, final byte[] end, final int count, final byte[] consumerName) {
        final CommandArguments args = this.commandArguments(Protocol.Command.XPENDING).key(key).add(groupName).add((start == null) ? "-" : start).add((end == null) ? "+" : end).add(count);
        if (consumerName != null) {
            args.add(consumerName);
        }
        return new CommandObject<List<Object>>(args, BuilderFactory.RAW_OBJECT_LIST);
    }
    
    public final CommandObject<List<Object>> xpending(final byte[] key, final byte[] groupName, final XPendingParams params) {
        return new CommandObject<List<Object>>(this.commandArguments(Protocol.Command.XPENDING).key(key).add(groupName).addParams(params), BuilderFactory.RAW_OBJECT_LIST);
    }
    
    public final CommandObject<List<StreamEntry>> xclaim(final String key, final String group, final String consumerName, final long minIdleTime, final XClaimParams params, final StreamEntryID... ids) {
        return new CommandObject<List<StreamEntry>>(this.commandArguments(Protocol.Command.XCLAIM).key(key).add(group).add(consumerName).add(minIdleTime).addObjects((Object[])ids).addParams(params), BuilderFactory.STREAM_ENTRY_LIST);
    }
    
    public final CommandObject<List<StreamEntryID>> xclaimJustId(final String key, final String group, final String consumerName, final long minIdleTime, final XClaimParams params, final StreamEntryID... ids) {
        return new CommandObject<List<StreamEntryID>>(this.commandArguments(Protocol.Command.XCLAIM).key(key).add(group).add(consumerName).add(minIdleTime).addObjects((Object[])ids).addParams(params).add(Protocol.Keyword.JUSTID), BuilderFactory.STREAM_ENTRY_ID_LIST);
    }
    
    public final CommandObject<Map.Entry<StreamEntryID, List<StreamEntry>>> xautoclaim(final String key, final String group, final String consumerName, final long minIdleTime, final StreamEntryID start, final XAutoClaimParams params) {
        return new CommandObject<Map.Entry<StreamEntryID, List<StreamEntry>>>(this.commandArguments(Protocol.Command.XAUTOCLAIM).key(key).add(group).add(consumerName).add(minIdleTime).add(start).addParams(params), BuilderFactory.STREAM_AUTO_CLAIM_RESPONSE);
    }
    
    public final CommandObject<Map.Entry<StreamEntryID, List<StreamEntryID>>> xautoclaimJustId(final String key, final String group, final String consumerName, final long minIdleTime, final StreamEntryID start, final XAutoClaimParams params) {
        return new CommandObject<Map.Entry<StreamEntryID, List<StreamEntryID>>>(this.commandArguments(Protocol.Command.XAUTOCLAIM).key(key).add(group).add(consumerName).add(minIdleTime).add(start).addParams(params).add(Protocol.Keyword.JUSTID), BuilderFactory.STREAM_AUTO_CLAIM_ID_RESPONSE);
    }
    
    public final CommandObject<List<byte[]>> xclaim(final byte[] key, final byte[] group, final byte[] consumerName, final long minIdleTime, final XClaimParams params, final byte[]... ids) {
        return new CommandObject<List<byte[]>>(this.commandArguments(Protocol.Command.XCLAIM).key(key).add(group).add(consumerName).add(minIdleTime).addObjects((Object[])ids).addParams(params), BuilderFactory.BINARY_LIST);
    }
    
    public final CommandObject<List<byte[]>> xclaimJustId(final byte[] key, final byte[] group, final byte[] consumerName, final long minIdleTime, final XClaimParams params, final byte[]... ids) {
        return new CommandObject<List<byte[]>>(this.commandArguments(Protocol.Command.XCLAIM).key(key).add(group).add(consumerName).add(minIdleTime).addObjects((Object[])ids).addParams(params).add(Protocol.Keyword.JUSTID), BuilderFactory.BINARY_LIST);
    }
    
    public final CommandObject<List<Object>> xautoclaim(final byte[] key, final byte[] groupName, final byte[] consumerName, final long minIdleTime, final byte[] start, final XAutoClaimParams params) {
        return new CommandObject<List<Object>>(this.commandArguments(Protocol.Command.XAUTOCLAIM).key(key).add(groupName).add(consumerName).add(minIdleTime).add(start).addParams(params), BuilderFactory.RAW_OBJECT_LIST);
    }
    
    public final CommandObject<List<Object>> xautoclaimJustId(final byte[] key, final byte[] groupName, final byte[] consumerName, final long minIdleTime, final byte[] start, final XAutoClaimParams params) {
        return new CommandObject<List<Object>>(this.commandArguments(Protocol.Command.XAUTOCLAIM).key(key).add(groupName).add(consumerName).add(minIdleTime).add(start).addParams(params).add(Protocol.Keyword.JUSTID), BuilderFactory.RAW_OBJECT_LIST);
    }
    
    public final CommandObject<StreamInfo> xinfoStream(final String key) {
        return new CommandObject<StreamInfo>(this.commandArguments(Protocol.Command.XINFO).add(Protocol.Keyword.STREAM).key(key), BuilderFactory.STREAM_INFO);
    }
    
    public final CommandObject<Object> xinfoStream(final byte[] key) {
        return new CommandObject<Object>(this.commandArguments(Protocol.Command.XINFO).add(Protocol.Keyword.STREAM).key(key), BuilderFactory.RAW_OBJECT);
    }
    
    public final CommandObject<StreamFullInfo> xinfoStreamFull(final String key) {
        return new CommandObject<StreamFullInfo>(this.commandArguments(Protocol.Command.XINFO).add(Protocol.Keyword.STREAM).key(key).add(Protocol.Keyword.FULL), BuilderFactory.STREAM_INFO_FULL);
    }
    
    public final CommandObject<StreamFullInfo> xinfoStreamFull(final String key, final int count) {
        return new CommandObject<StreamFullInfo>(this.commandArguments(Protocol.Command.XINFO).add(Protocol.Keyword.STREAM).key(key).add(Protocol.Keyword.FULL).add(Protocol.Keyword.COUNT).add(count), BuilderFactory.STREAM_INFO_FULL);
    }
    
    public final CommandObject<Object> xinfoStreamFull(final byte[] key, final int count) {
        return new CommandObject<Object>(this.commandArguments(Protocol.Command.XINFO).add(Protocol.Keyword.STREAM).key(key).add(Protocol.Keyword.FULL).add(Protocol.Keyword.COUNT).add(count), BuilderFactory.RAW_OBJECT);
    }
    
    public final CommandObject<Object> xinfoStreamFull(final byte[] key) {
        return new CommandObject<Object>(this.commandArguments(Protocol.Command.XINFO).add(Protocol.Keyword.STREAM).key(key).add(Protocol.Keyword.FULL), BuilderFactory.RAW_OBJECT);
    }
    
    @Deprecated
    public final CommandObject<List<StreamGroupInfo>> xinfoGroup(final String key) {
        return new CommandObject<List<StreamGroupInfo>>(this.commandArguments(Protocol.Command.XINFO).add(Protocol.Keyword.GROUPS).key(key), BuilderFactory.STREAM_GROUP_INFO_LIST);
    }
    
    public final CommandObject<List<StreamGroupInfo>> xinfoGroups(final String key) {
        return new CommandObject<List<StreamGroupInfo>>(this.commandArguments(Protocol.Command.XINFO).add(Protocol.Keyword.GROUPS).key(key), BuilderFactory.STREAM_GROUP_INFO_LIST);
    }
    
    @Deprecated
    public final CommandObject<List<Object>> xinfoGroup(final byte[] key) {
        return new CommandObject<List<Object>>(this.commandArguments(Protocol.Command.XINFO).add(Protocol.Keyword.GROUPS).key(key), BuilderFactory.RAW_OBJECT_LIST);
    }
    
    public final CommandObject<List<Object>> xinfoGroups(final byte[] key) {
        return new CommandObject<List<Object>>(this.commandArguments(Protocol.Command.XINFO).add(Protocol.Keyword.GROUPS).key(key), BuilderFactory.RAW_OBJECT_LIST);
    }
    
    public final CommandObject<List<StreamConsumersInfo>> xinfoConsumers(final String key, final String group) {
        return new CommandObject<List<StreamConsumersInfo>>(this.commandArguments(Protocol.Command.XINFO).add(Protocol.Keyword.CONSUMERS).key(key).add(group), BuilderFactory.STREAM_CONSUMERS_INFO_LIST);
    }
    
    public final CommandObject<List<Object>> xinfoConsumers(final byte[] key, final byte[] group) {
        return new CommandObject<List<Object>>(this.commandArguments(Protocol.Command.XINFO).add(Protocol.Keyword.CONSUMERS).key(key).add(group), BuilderFactory.RAW_OBJECT_LIST);
    }
    
    public final CommandObject<List<Map.Entry<String, List<StreamEntry>>>> xread(final XReadParams xReadParams, final Map<String, StreamEntryID> streams) {
        final CommandArguments args = this.commandArguments(Protocol.Command.XREAD).addParams(xReadParams).add(Protocol.Keyword.STREAMS);
        final Set<Map.Entry<String, StreamEntryID>> entrySet = streams.entrySet();
        entrySet.forEach(entry -> args.key(entry.getKey()));
        entrySet.forEach(entry -> args.add(entry.getValue()));
        return new CommandObject<List<Map.Entry<String, List<StreamEntry>>>>(args, BuilderFactory.STREAM_READ_RESPONSE);
    }
    
    public final CommandObject<List<Map.Entry<String, List<StreamEntry>>>> xreadGroup(final String groupName, final String consumer, final XReadGroupParams xReadGroupParams, final Map<String, StreamEntryID> streams) {
        final CommandArguments args = this.commandArguments(Protocol.Command.XREADGROUP).add(Protocol.Keyword.GROUP).add(groupName).add(consumer).addParams(xReadGroupParams).add(Protocol.Keyword.STREAMS);
        final Set<Map.Entry<String, StreamEntryID>> entrySet = streams.entrySet();
        entrySet.forEach(entry -> args.key(entry.getKey()));
        entrySet.forEach(entry -> args.add(entry.getValue()));
        return new CommandObject<List<Map.Entry<String, List<StreamEntry>>>>(args, BuilderFactory.STREAM_READ_RESPONSE);
    }
    
    public final CommandObject<List<byte[]>> xread(final XReadParams xReadParams, final Map.Entry<byte[], byte[]>... streams) {
        final CommandArguments args = this.commandArguments(Protocol.Command.XREAD).addParams(xReadParams).add(Protocol.Keyword.STREAMS);
        for (final Map.Entry<byte[], byte[]> entry : streams) {
            args.key(entry.getKey());
        }
        for (final Map.Entry<byte[], byte[]> entry : streams) {
            args.add(entry.getValue());
        }
        return new CommandObject<List<byte[]>>(args, BuilderFactory.BINARY_LIST);
    }
    
    public final CommandObject<List<byte[]>> xreadGroup(final byte[] groupName, final byte[] consumer, final XReadGroupParams xReadGroupParams, final Map.Entry<byte[], byte[]>... streams) {
        final CommandArguments args = this.commandArguments(Protocol.Command.XREADGROUP).add(Protocol.Keyword.GROUP).add(groupName).add(consumer).addParams(xReadGroupParams).add(Protocol.Keyword.STREAMS);
        for (final Map.Entry<byte[], byte[]> entry : streams) {
            args.key(entry.getKey());
        }
        for (final Map.Entry<byte[], byte[]> entry : streams) {
            args.add(entry.getValue());
        }
        return new CommandObject<List<byte[]>>(args, BuilderFactory.BINARY_LIST);
    }
    
    public final CommandObject<Object> eval(final String script) {
        return new CommandObject<Object>(this.commandArguments(Protocol.Command.EVAL).add(script).add(0), BuilderFactory.ENCODED_OBJECT);
    }
    
    public final CommandObject<Object> eval(final String script, final String sampleKey) {
        return new CommandObject<Object>(this.commandArguments(Protocol.Command.EVAL).add(script).add(0).processKey(sampleKey), BuilderFactory.ENCODED_OBJECT);
    }
    
    public final CommandObject<Object> eval(final String script, final int keyCount, final String... params) {
        return new CommandObject<Object>(this.commandArguments(Protocol.Command.EVAL).add(script).add(keyCount).addObjects((Object[])params).processKeys((String[])Arrays.copyOf(params, keyCount)), BuilderFactory.ENCODED_OBJECT);
    }
    
    public final CommandObject<Object> eval(final String script, final List<String> keys, final List<String> args) {
        final String[] keysArray = keys.toArray(new String[keys.size()]);
        final String[] argsArray = args.toArray(new String[args.size()]);
        return new CommandObject<Object>(this.commandArguments(Protocol.Command.EVAL).add(script).add(keysArray.length).keys((Object[])keysArray).addObjects((Object[])argsArray), BuilderFactory.ENCODED_OBJECT);
    }
    
    public final CommandObject<Object> evalReadonly(final String script, final List<String> keys, final List<String> args) {
        final String[] keysArray = keys.toArray(new String[keys.size()]);
        final String[] argsArray = args.toArray(new String[args.size()]);
        return new CommandObject<Object>(this.commandArguments(Protocol.Command.EVAL_RO).add(script).add(keysArray.length).keys((Object[])keysArray).addObjects((Object[])argsArray), BuilderFactory.ENCODED_OBJECT);
    }
    
    public final CommandObject<Object> eval(final byte[] script) {
        return new CommandObject<Object>(this.commandArguments(Protocol.Command.EVAL).add(script).add(0), BuilderFactory.RAW_OBJECT);
    }
    
    public final CommandObject<Object> eval(final byte[] script, final byte[] sampleKey) {
        return new CommandObject<Object>(this.commandArguments(Protocol.Command.EVAL).add(script).add(0).processKey(sampleKey), BuilderFactory.RAW_OBJECT);
    }
    
    public final CommandObject<Object> eval(final byte[] script, final int keyCount, final byte[]... params) {
        return new CommandObject<Object>(this.commandArguments(Protocol.Command.EVAL).add(script).add(keyCount).addObjects((Object[])params).processKeys((byte[][])Arrays.copyOf(params, keyCount)), BuilderFactory.RAW_OBJECT);
    }
    
    public final CommandObject<Object> eval(final byte[] script, final List<byte[]> keys, final List<byte[]> args) {
        final byte[][] keysArray = keys.toArray(new byte[keys.size()][]);
        final byte[][] argsArray = args.toArray(new byte[args.size()][]);
        return new CommandObject<Object>(this.commandArguments(Protocol.Command.EVAL).add(script).add(keysArray.length).keys((Object[])keysArray).addObjects((Object[])argsArray), BuilderFactory.RAW_OBJECT);
    }
    
    public final CommandObject<Object> evalReadonly(final byte[] script, final List<byte[]> keys, final List<byte[]> args) {
        final byte[][] keysArray = keys.toArray(new byte[keys.size()][]);
        final byte[][] argsArray = args.toArray(new byte[args.size()][]);
        return new CommandObject<Object>(this.commandArguments(Protocol.Command.EVAL_RO).add(script).add(keysArray.length).keys((Object[])keysArray).addObjects((Object[])argsArray), BuilderFactory.RAW_OBJECT);
    }
    
    public final CommandObject<Object> evalsha(final String sha1) {
        return new CommandObject<Object>(this.commandArguments(Protocol.Command.EVALSHA).add(sha1).add(0), BuilderFactory.ENCODED_OBJECT);
    }
    
    public final CommandObject<Object> evalsha(final String sha1, final String sampleKey) {
        return new CommandObject<Object>(this.commandArguments(Protocol.Command.EVALSHA).add(sha1).add(0).processKey(sampleKey), BuilderFactory.ENCODED_OBJECT);
    }
    
    public final CommandObject<Object> evalsha(final String sha1, final int keyCount, final String... params) {
        return new CommandObject<Object>(this.commandArguments(Protocol.Command.EVALSHA).add(sha1).add(keyCount).addObjects((Object[])params).processKeys((String[])Arrays.copyOf(params, keyCount)), BuilderFactory.ENCODED_OBJECT);
    }
    
    public final CommandObject<Object> evalsha(final String sha1, final List<String> keys, final List<String> args) {
        final String[] keysArray = keys.toArray(new String[keys.size()]);
        final String[] argsArray = args.toArray(new String[args.size()]);
        return new CommandObject<Object>(this.commandArguments(Protocol.Command.EVALSHA).add(sha1).add(keysArray.length).keys((Object[])keysArray).addObjects((Object[])argsArray), BuilderFactory.ENCODED_OBJECT);
    }
    
    public final CommandObject<Object> evalshaReadonly(final String sha1, final List<String> keys, final List<String> args) {
        final String[] keysArray = keys.toArray(new String[keys.size()]);
        final String[] argsArray = args.toArray(new String[args.size()]);
        return new CommandObject<Object>(this.commandArguments(Protocol.Command.EVALSHA_RO).add(sha1).add(keysArray.length).keys((Object[])keysArray).addObjects((Object[])argsArray), BuilderFactory.ENCODED_OBJECT);
    }
    
    public final CommandObject<Object> evalsha(final byte[] sha1) {
        return new CommandObject<Object>(this.commandArguments(Protocol.Command.EVALSHA).add(sha1).add(0), BuilderFactory.RAW_OBJECT);
    }
    
    public final CommandObject<Object> evalsha(final byte[] sha1, final byte[] sampleKey) {
        return new CommandObject<Object>(this.commandArguments(Protocol.Command.EVALSHA).add(sha1).add(0).processKey(sampleKey), BuilderFactory.RAW_OBJECT);
    }
    
    public final CommandObject<Object> evalsha(final byte[] sha1, final int keyCount, final byte[]... params) {
        return new CommandObject<Object>(this.commandArguments(Protocol.Command.EVALSHA).add(sha1).add(keyCount).addObjects((Object[])params).processKeys((byte[][])Arrays.copyOf(params, keyCount)), BuilderFactory.RAW_OBJECT);
    }
    
    public final CommandObject<Object> evalsha(final byte[] sha1, final List<byte[]> keys, final List<byte[]> args) {
        final byte[][] keysArray = keys.toArray(new byte[keys.size()][]);
        final byte[][] argsArray = args.toArray(new byte[args.size()][]);
        return new CommandObject<Object>(this.commandArguments(Protocol.Command.EVALSHA).add(sha1).add(keysArray.length).keys((Object[])keysArray).addObjects((Object[])argsArray), BuilderFactory.RAW_OBJECT);
    }
    
    public final CommandObject<Object> evalshaReadonly(final byte[] sha1, final List<byte[]> keys, final List<byte[]> args) {
        final byte[][] keysArray = keys.toArray(new byte[keys.size()][]);
        final byte[][] argsArray = args.toArray(new byte[args.size()][]);
        return new CommandObject<Object>(this.commandArguments(Protocol.Command.EVALSHA_RO).add(sha1).add(keysArray.length).keys((Object[])keysArray).addObjects((Object[])argsArray), BuilderFactory.RAW_OBJECT);
    }
    
    public final CommandObject<List<Boolean>> scriptExists(final String sampleKey, final String... sha1s) {
        return new CommandObject<List<Boolean>>(this.commandArguments(Protocol.Command.SCRIPT).add(Protocol.Keyword.EXISTS).addObjects((Object[])sha1s).processKey(sampleKey), BuilderFactory.BOOLEAN_LIST);
    }
    
    public final CommandObject<String> scriptLoad(final String script, final String sampleKey) {
        return new CommandObject<String>(this.commandArguments(Protocol.Command.SCRIPT).add(Protocol.Keyword.LOAD).add(script).processKey(sampleKey), BuilderFactory.STRING);
    }
    
    public final CommandObject<String> scriptFlush(final String sampleKey) {
        return new CommandObject<String>(this.commandArguments(Protocol.Command.SCRIPT).add(Protocol.Keyword.FLUSH).processKey(sampleKey), BuilderFactory.STRING);
    }
    
    public final CommandObject<String> scriptFlush(final String sampleKey, final FlushMode flushMode) {
        return new CommandObject<String>(this.commandArguments(Protocol.Command.SCRIPT).add(Protocol.Keyword.FLUSH).add(flushMode).processKey(sampleKey), BuilderFactory.STRING);
    }
    
    public final CommandObject<String> scriptKill(final String sampleKey) {
        return new CommandObject<String>(this.commandArguments(Protocol.Command.SCRIPT).add(Protocol.Keyword.KILL).processKey(sampleKey), BuilderFactory.STRING);
    }
    
    public final CommandObject<List<Boolean>> scriptExists(final byte[] sampleKey, final byte[]... sha1s) {
        return new CommandObject<List<Boolean>>(this.commandArguments(Protocol.Command.SCRIPT).add(Protocol.Keyword.EXISTS).addObjects((Object[])sha1s).processKey(sampleKey), BuilderFactory.BOOLEAN_LIST);
    }
    
    public final CommandObject<byte[]> scriptLoad(final byte[] script, final byte[] sampleKey) {
        return new CommandObject<byte[]>(this.commandArguments(Protocol.Command.SCRIPT).add(Protocol.Keyword.LOAD).add(script).processKey(sampleKey), BuilderFactory.BINARY);
    }
    
    public final CommandObject<String> scriptFlush(final byte[] sampleKey) {
        return new CommandObject<String>(this.commandArguments(Protocol.Command.SCRIPT).add(Protocol.Keyword.FLUSH).processKey(sampleKey), BuilderFactory.STRING);
    }
    
    public final CommandObject<String> scriptFlush(final byte[] sampleKey, final FlushMode flushMode) {
        return new CommandObject<String>(this.commandArguments(Protocol.Command.SCRIPT).add(Protocol.Keyword.FLUSH).add(flushMode).processKey(sampleKey), BuilderFactory.STRING);
    }
    
    public final CommandObject<String> scriptKill(final byte[] sampleKey) {
        return new CommandObject<String>(this.commandArguments(Protocol.Command.SCRIPT).add(Protocol.Keyword.KILL).processKey(sampleKey), BuilderFactory.STRING);
    }
    
    public final CommandObject<Object> fcall(final String name, final List<String> keys, final List<String> args) {
        final String[] keysArray = keys.toArray(new String[keys.size()]);
        final String[] argsArray = args.toArray(new String[args.size()]);
        return new CommandObject<Object>(this.commandArguments(Protocol.Command.FCALL).add(name).add(keysArray.length).keys((Object[])keysArray).addObjects((Object[])argsArray), BuilderFactory.ENCODED_OBJECT);
    }
    
    public final CommandObject<Object> fcallReadonly(final String name, final List<String> keys, final List<String> args) {
        final String[] keysArray = keys.toArray(new String[keys.size()]);
        final String[] argsArray = args.toArray(new String[args.size()]);
        return new CommandObject<Object>(this.commandArguments(Protocol.Command.FCALL_RO).add(name).add(keysArray.length).keys((Object[])keysArray).addObjects((Object[])argsArray), BuilderFactory.ENCODED_OBJECT);
    }
    
    public final CommandObject<String> functionDelete(final String libraryName) {
        return new CommandObject<String>(this.commandArguments(Protocol.Command.FUNCTION).add(Protocol.Keyword.DELETE).add(libraryName), BuilderFactory.STRING);
    }
    
    public final CommandObject<List<LibraryInfo>> functionList() {
        return new CommandObject<List<LibraryInfo>>(this.commandArguments(Protocol.Command.FUNCTION).add(Protocol.Keyword.LIST), BuilderFactory.LIBRARY_LIST);
    }
    
    public final CommandObject<List<LibraryInfo>> functionList(final String libraryNamePattern) {
        return new CommandObject<List<LibraryInfo>>(this.commandArguments(Protocol.Command.FUNCTION).add(Protocol.Keyword.LIST).add(Protocol.Keyword.LIBRARYNAME).add(libraryNamePattern), BuilderFactory.LIBRARY_LIST);
    }
    
    public final CommandObject<List<LibraryInfo>> functionListWithCode() {
        return new CommandObject<List<LibraryInfo>>(this.commandArguments(Protocol.Command.FUNCTION).add(Protocol.Keyword.LIST).add(Protocol.Keyword.WITHCODE), BuilderFactory.LIBRARY_LIST);
    }
    
    public final CommandObject<List<LibraryInfo>> functionListWithCode(final String libraryNamePattern) {
        return new CommandObject<List<LibraryInfo>>(this.commandArguments(Protocol.Command.FUNCTION).add(Protocol.Keyword.LIST).add(Protocol.Keyword.LIBRARYNAME).add(libraryNamePattern).add(Protocol.Keyword.WITHCODE), BuilderFactory.LIBRARY_LIST);
    }
    
    public final CommandObject<String> functionLoad(final String functionCode) {
        return new CommandObject<String>(this.commandArguments(Protocol.Command.FUNCTION).add(Protocol.Keyword.LOAD).add(functionCode), BuilderFactory.STRING);
    }
    
    public final CommandObject<String> functionLoadReplace(final String functionCode) {
        return new CommandObject<String>(this.commandArguments(Protocol.Command.FUNCTION).add(Protocol.Keyword.LOAD).add(Protocol.Keyword.REPLACE).add(functionCode), BuilderFactory.STRING);
    }
    
    public final CommandObject<FunctionStats> functionStats() {
        return new CommandObject<FunctionStats>(this.commandArguments(Protocol.Command.FUNCTION).add(Protocol.Keyword.STATS), FunctionStats.FUNCTION_STATS_BUILDER);
    }
    
    public final CommandObject<Object> functionStatsBinary() {
        return new CommandObject<Object>(this.commandArguments(Protocol.Command.FUNCTION).add(Protocol.Keyword.STATS), BuilderFactory.RAW_OBJECT);
    }
    
    public final CommandObject<String> functionFlush() {
        return new CommandObject<String>(this.commandArguments(Protocol.Command.FUNCTION).add(Protocol.Keyword.FLUSH), BuilderFactory.STRING);
    }
    
    public final CommandObject<String> functionFlush(final FlushMode mode) {
        return new CommandObject<String>(this.commandArguments(Protocol.Command.FUNCTION).add(Protocol.Keyword.FLUSH).add(mode), BuilderFactory.STRING);
    }
    
    public final CommandObject<String> functionKill() {
        return new CommandObject<String>(this.commandArguments(Protocol.Command.FUNCTION).add(Protocol.Keyword.KILL), BuilderFactory.STRING);
    }
    
    public final CommandObject<Object> fcall(final byte[] name, final List<byte[]> keys, final List<byte[]> args) {
        final byte[][] keysArray = keys.toArray(new byte[keys.size()][]);
        final byte[][] argsArray = args.toArray(new byte[args.size()][]);
        return new CommandObject<Object>(this.commandArguments(Protocol.Command.FCALL).add(name).add(keysArray.length).keys((Object[])keysArray).addObjects((Object[])argsArray), BuilderFactory.RAW_OBJECT);
    }
    
    public final CommandObject<Object> fcallReadonly(final byte[] name, final List<byte[]> keys, final List<byte[]> args) {
        final byte[][] keysArray = keys.toArray(new byte[keys.size()][]);
        final byte[][] argsArray = args.toArray(new byte[args.size()][]);
        return new CommandObject<Object>(this.commandArguments(Protocol.Command.FCALL_RO).add(name).add(keysArray.length).keys((Object[])keysArray).addObjects((Object[])argsArray), BuilderFactory.RAW_OBJECT);
    }
    
    public final CommandObject<String> functionDelete(final byte[] libraryName) {
        return new CommandObject<String>(this.commandArguments(Protocol.Command.FUNCTION).add(Protocol.Keyword.DELETE).add(libraryName), BuilderFactory.STRING);
    }
    
    public final CommandObject<byte[]> functionDump() {
        return new CommandObject<byte[]>(this.commandArguments(Protocol.Command.FUNCTION).add(Protocol.Keyword.DUMP), BuilderFactory.BINARY);
    }
    
    public final CommandObject<List<Object>> functionListBinary() {
        return new CommandObject<List<Object>>(this.commandArguments(Protocol.Command.FUNCTION).add(Protocol.Keyword.LIST), BuilderFactory.RAW_OBJECT_LIST);
    }
    
    public final CommandObject<List<Object>> functionList(final byte[] libraryNamePattern) {
        return new CommandObject<List<Object>>(this.commandArguments(Protocol.Command.FUNCTION).add(Protocol.Keyword.LIST).add(Protocol.Keyword.LIBRARYNAME).add(libraryNamePattern), BuilderFactory.RAW_OBJECT_LIST);
    }
    
    public final CommandObject<List<Object>> functionListWithCodeBinary() {
        return new CommandObject<List<Object>>(this.commandArguments(Protocol.Command.FUNCTION).add(Protocol.Keyword.LIST).add(Protocol.Keyword.WITHCODE), BuilderFactory.RAW_OBJECT_LIST);
    }
    
    public final CommandObject<List<Object>> functionListWithCode(final byte[] libraryNamePattern) {
        return new CommandObject<List<Object>>(this.commandArguments(Protocol.Command.FUNCTION).add(Protocol.Keyword.LIST).add(Protocol.Keyword.LIBRARYNAME).add(libraryNamePattern).add(Protocol.Keyword.WITHCODE), BuilderFactory.RAW_OBJECT_LIST);
    }
    
    public final CommandObject<String> functionLoad(final byte[] functionCode) {
        return new CommandObject<String>(this.commandArguments(Protocol.Command.FUNCTION).add(Protocol.Keyword.LOAD).add(functionCode), BuilderFactory.STRING);
    }
    
    public final CommandObject<String> functionLoadReplace(final byte[] functionCode) {
        return new CommandObject<String>(this.commandArguments(Protocol.Command.FUNCTION).add(Protocol.Keyword.LOAD).add(Protocol.Keyword.REPLACE).add(functionCode), BuilderFactory.STRING);
    }
    
    public final CommandObject<String> functionRestore(final byte[] serializedValue) {
        return new CommandObject<String>(this.commandArguments(Protocol.Command.FUNCTION).add(Protocol.Command.RESTORE).add(serializedValue), BuilderFactory.STRING);
    }
    
    public final CommandObject<String> functionRestore(final byte[] serializedValue, final FunctionRestorePolicy policy) {
        return new CommandObject<String>(this.commandArguments(Protocol.Command.FUNCTION).add(Protocol.Command.RESTORE).add(serializedValue).add(policy.getRaw()), BuilderFactory.STRING);
    }
    
    @Deprecated
    public final CommandObject<LCSMatchResult> strAlgoLCSStrings(final String strA, final String strB, final StrAlgoLCSParams params) {
        return new CommandObject<LCSMatchResult>(this.commandArguments(Protocol.Command.STRALGO).add(Protocol.Keyword.LCS).add(Protocol.Keyword.STRINGS).add(strA).add(strB).addParams(params), BuilderFactory.STR_ALGO_LCS_RESULT_BUILDER);
    }
    
    @Deprecated
    public final CommandObject<LCSMatchResult> strAlgoLCSStrings(final byte[] strA, final byte[] strB, final StrAlgoLCSParams params) {
        return new CommandObject<LCSMatchResult>(this.commandArguments(Protocol.Command.STRALGO).add(Protocol.Keyword.LCS).add(Protocol.Keyword.STRINGS).add(strA).add(strB).addParams(params), BuilderFactory.STR_ALGO_LCS_RESULT_BUILDER);
    }
    
    public final CommandObject<Boolean> copy(final String srcKey, final String dstKey, final int dstDB, final boolean replace) {
        final CommandArguments args = this.commandArguments(Protocol.Command.COPY).key(srcKey).key(dstKey).add(Protocol.Keyword.DB).add(dstDB);
        if (replace) {
            args.add(Protocol.Keyword.REPLACE);
        }
        return new CommandObject<Boolean>(args, BuilderFactory.BOOLEAN);
    }
    
    public final CommandObject<Boolean> copy(final byte[] srcKey, final byte[] dstKey, final int dstDB, final boolean replace) {
        final CommandArguments args = this.commandArguments(Protocol.Command.COPY).key(srcKey).key(dstKey).add(Protocol.Keyword.DB).add(dstDB);
        if (replace) {
            args.add(Protocol.Keyword.REPLACE);
        }
        return new CommandObject<Boolean>(args, BuilderFactory.BOOLEAN);
    }
    
    public final CommandObject<String> migrate(final String host, final int port, final String key, final int timeout) {
        return this.migrate(host, port, key, 0, timeout);
    }
    
    public final CommandObject<String> migrate(final String host, final int port, final String key, final int destinationDB, final int timeout) {
        return new CommandObject<String>(this.commandArguments(Protocol.Command.MIGRATE).add(host).add(port).key(key).add(destinationDB).add(timeout), BuilderFactory.STRING);
    }
    
    public final CommandObject<String> migrate(final String host, final int port, final int timeout, final MigrateParams params, final String... keys) {
        return this.migrate(host, port, 0, timeout, params, keys);
    }
    
    public final CommandObject<String> migrate(final String host, final int port, final int destinationDB, final int timeout, final MigrateParams params, final String... keys) {
        return new CommandObject<String>(this.commandArguments(Protocol.Command.MIGRATE).add(host).add(port).add(new byte[0]).add(destinationDB).add(timeout).addParams(params).add(Protocol.Keyword.KEYS).keys((Object[])keys), BuilderFactory.STRING);
    }
    
    public final CommandObject<String> migrate(final String host, final int port, final byte[] key, final int timeout) {
        return this.migrate(host, port, key, 0, timeout);
    }
    
    public final CommandObject<String> migrate(final String host, final int port, final byte[] key, final int destinationDB, final int timeout) {
        return new CommandObject<String>(this.commandArguments(Protocol.Command.MIGRATE).add(host).add(port).key(key).add(destinationDB).add(timeout), BuilderFactory.STRING);
    }
    
    public final CommandObject<String> migrate(final String host, final int port, final int timeout, final MigrateParams params, final byte[]... keys) {
        return this.migrate(host, port, 0, timeout, params, keys);
    }
    
    public final CommandObject<String> migrate(final String host, final int port, final int destinationDB, final int timeout, final MigrateParams params, final byte[]... keys) {
        return new CommandObject<String>(this.commandArguments(Protocol.Command.MIGRATE).add(host).add(port).add(new byte[0]).add(destinationDB).add(timeout).addParams(params).add(Protocol.Keyword.KEYS).keys((Object[])keys), BuilderFactory.STRING);
    }
    
    public final CommandObject<Long> memoryUsage(final String key) {
        return new CommandObject<Long>(this.commandArguments(Protocol.Command.MEMORY).add(Protocol.Keyword.USAGE).key(key), BuilderFactory.LONG);
    }
    
    public final CommandObject<Long> memoryUsage(final String key, final int samples) {
        return new CommandObject<Long>(this.commandArguments(Protocol.Command.MEMORY).add(Protocol.Keyword.USAGE).key(key).add(Protocol.Keyword.SAMPLES).add(samples), BuilderFactory.LONG);
    }
    
    public final CommandObject<Long> memoryUsage(final byte[] key) {
        return new CommandObject<Long>(this.commandArguments(Protocol.Command.MEMORY).add(Protocol.Keyword.USAGE).key(key), BuilderFactory.LONG);
    }
    
    public final CommandObject<Long> memoryUsage(final byte[] key, final int samples) {
        return new CommandObject<Long>(this.commandArguments(Protocol.Command.MEMORY).add(Protocol.Keyword.USAGE).key(key).add(Protocol.Keyword.SAMPLES).add(samples), BuilderFactory.LONG);
    }
    
    public final CommandObject<Long> objectRefcount(final String key) {
        return new CommandObject<Long>(this.commandArguments(Protocol.Command.OBJECT).add(Protocol.Keyword.REFCOUNT).key(key), BuilderFactory.LONG);
    }
    
    public final CommandObject<String> objectEncoding(final String key) {
        return new CommandObject<String>(this.commandArguments(Protocol.Command.OBJECT).add(Protocol.Keyword.ENCODING).key(key), BuilderFactory.STRING);
    }
    
    public final CommandObject<Long> objectIdletime(final String key) {
        return new CommandObject<Long>(this.commandArguments(Protocol.Command.OBJECT).add(Protocol.Keyword.IDLETIME).key(key), BuilderFactory.LONG);
    }
    
    public final CommandObject<Long> objectFreq(final String key) {
        return new CommandObject<Long>(this.commandArguments(Protocol.Command.OBJECT).add(Protocol.Keyword.FREQ).key(key), BuilderFactory.LONG);
    }
    
    public final CommandObject<Long> objectRefcount(final byte[] key) {
        return new CommandObject<Long>(this.commandArguments(Protocol.Command.OBJECT).add(Protocol.Keyword.REFCOUNT).key(key), BuilderFactory.LONG);
    }
    
    public final CommandObject<byte[]> objectEncoding(final byte[] key) {
        return new CommandObject<byte[]>(this.commandArguments(Protocol.Command.OBJECT).add(Protocol.Keyword.ENCODING).key(key), BuilderFactory.BINARY);
    }
    
    public final CommandObject<Long> objectIdletime(final byte[] key) {
        return new CommandObject<Long>(this.commandArguments(Protocol.Command.OBJECT).add(Protocol.Keyword.IDLETIME).key(key), BuilderFactory.LONG);
    }
    
    public final CommandObject<Long> objectFreq(final byte[] key) {
        return new CommandObject<Long>(this.commandArguments(Protocol.Command.OBJECT).add(Protocol.Keyword.FREQ).key(key), BuilderFactory.LONG);
    }
    
    public CommandObject<Long> waitReplicas(final int replicas, final long timeout) {
        return new CommandObject<Long>(this.commandArguments(Protocol.Command.WAIT).add(replicas).add(timeout), BuilderFactory.LONG);
    }
    
    public final CommandObject<Long> waitReplicas(final String sampleKey, final int replicas, final long timeout) {
        return new CommandObject<Long>(this.commandArguments(Protocol.Command.WAIT).add(replicas).add(timeout).processKey(sampleKey), BuilderFactory.LONG);
    }
    
    public final CommandObject<Long> waitReplicas(final byte[] sampleKey, final int replicas, final long timeout) {
        return new CommandObject<Long>(this.commandArguments(Protocol.Command.WAIT).add(replicas).add(timeout).processKey(sampleKey), BuilderFactory.LONG);
    }
    
    public final CommandObject<Long> publish(final String channel, final String message) {
        return new CommandObject<Long>(this.commandArguments(Protocol.Command.PUBLISH).add(channel).add(message), BuilderFactory.LONG);
    }
    
    public final CommandObject<Long> publish(final byte[] channel, final byte[] message) {
        return new CommandObject<Long>(this.commandArguments(Protocol.Command.PUBLISH).add(channel).add(message), BuilderFactory.LONG);
    }
    
    public CommandObject<String> ftCreate(final String indexName, final IndexOptions indexOptions, final Schema schema) {
        final CommandArguments args = this.commandArguments(SearchProtocol.SearchCommand.CREATE).add(indexName).addParams(indexOptions).add(SearchProtocol.SearchKeyword.SCHEMA);
        schema.fields.forEach(field -> args.addParams(field));
        return new CommandObject<String>(args, BuilderFactory.STRING);
    }
    
    public CommandObject<String> ftCreate(final String indexName, final FTCreateParams createParams, final Iterable<SchemaField> schemaFields) {
        final CommandArguments args = this.commandArguments(SearchProtocol.SearchCommand.CREATE).add(indexName).addParams(createParams).add(SearchProtocol.SearchKeyword.SCHEMA);
        schemaFields.forEach(field -> args.addParams(field));
        return new CommandObject<String>(args, BuilderFactory.STRING);
    }
    
    public CommandObject<String> ftAlter(final String indexName, final Schema schema) {
        final CommandArguments args = this.commandArguments(SearchProtocol.SearchCommand.ALTER).add(indexName).add(SearchProtocol.SearchKeyword.SCHEMA).add(SearchProtocol.SearchKeyword.ADD);
        schema.fields.forEach(field -> args.addParams(field));
        return new CommandObject<String>(args, BuilderFactory.STRING);
    }
    
    public CommandObject<String> ftAlter(final String indexName, final Iterable<SchemaField> schemaFields) {
        final CommandArguments args = this.commandArguments(SearchProtocol.SearchCommand.ALTER).add(indexName).add(SearchProtocol.SearchKeyword.SCHEMA).add(SearchProtocol.SearchKeyword.ADD);
        schemaFields.forEach(field -> args.addParams(field));
        return new CommandObject<String>(args, BuilderFactory.STRING);
    }
    
    public CommandObject<SearchResult> ftSearch(final String indexName, final String query) {
        return new CommandObject<SearchResult>(this.commandArguments(SearchProtocol.SearchCommand.SEARCH).add(indexName).add(query), new SearchResult.SearchResultBuilder(true, false, false, true));
    }
    
    public CommandObject<SearchResult> ftSearch(final String indexName, final String query, final FTSearchParams params) {
        return new CommandObject<SearchResult>(this.commandArguments(SearchProtocol.SearchCommand.SEARCH).add(indexName).add(query).addParams(params), new SearchResult.SearchResultBuilder(!params.getNoContent(), params.getWithScores(), false, true));
    }
    
    public CommandObject<SearchResult> ftSearch(final String indexName, final Query query) {
        return new CommandObject<SearchResult>(this.commandArguments(SearchProtocol.SearchCommand.SEARCH).add(indexName).addParams(query), new SearchResult.SearchResultBuilder(!query.getNoContent(), query.getWithScores(), query.getWithPayloads(), true));
    }
    
    public CommandObject<SearchResult> ftSearch(final byte[] indexName, final Query query) {
        return new CommandObject<SearchResult>(this.commandArguments(SearchProtocol.SearchCommand.SEARCH).add(indexName).addParams(query), new SearchResult.SearchResultBuilder(!query.getNoContent(), query.getWithScores(), query.getWithPayloads(), false));
    }
    
    public CommandObject<String> ftExplain(final String indexName, final Query query) {
        return new CommandObject<String>(this.commandArguments(SearchProtocol.SearchCommand.EXPLAIN).add(indexName).addParams(query), BuilderFactory.STRING);
    }
    
    public CommandObject<List<String>> ftExplainCLI(final String indexName, final Query query) {
        return new CommandObject<List<String>>(this.commandArguments(SearchProtocol.SearchCommand.EXPLAINCLI).add(indexName).addParams(query), BuilderFactory.STRING_LIST);
    }
    
    public CommandObject<AggregationResult> ftAggregate(final String indexName, final AggregationBuilder aggr) {
        return new CommandObject<AggregationResult>(this.commandArguments(SearchProtocol.SearchCommand.AGGREGATE).add(indexName).addObjects(aggr.getArgs()), aggr.isWithCursor() ? BuilderFactory.SEARCH_AGGREGATION_RESULT_WITH_CURSOR : BuilderFactory.SEARCH_AGGREGATION_RESULT);
    }
    
    public CommandObject<AggregationResult> ftCursorRead(final String indexName, final long cursorId, final int count) {
        return new CommandObject<AggregationResult>(this.commandArguments(SearchProtocol.SearchCommand.CURSOR).add(SearchProtocol.SearchKeyword.READ).add(indexName).add(cursorId).add(count), BuilderFactory.SEARCH_AGGREGATION_RESULT_WITH_CURSOR);
    }
    
    public CommandObject<String> ftCursorDel(final String indexName, final long cursorId) {
        return new CommandObject<String>(this.commandArguments(SearchProtocol.SearchCommand.CURSOR).add(SearchProtocol.SearchKeyword.DEL).add(indexName).add(cursorId), BuilderFactory.STRING);
    }
    
    public CommandObject<String> ftDropIndex(final String indexName) {
        return new CommandObject<String>(this.commandArguments(SearchProtocol.SearchCommand.DROPINDEX).add(indexName), BuilderFactory.STRING);
    }
    
    public CommandObject<String> ftDropIndexDD(final String indexName) {
        return new CommandObject<String>(this.commandArguments(SearchProtocol.SearchCommand.DROPINDEX).add(indexName).add(SearchProtocol.SearchKeyword.DD), BuilderFactory.STRING);
    }
    
    public CommandObject<String> ftSynUpdate(final String indexName, final String synonymGroupId, final String... terms) {
        return new CommandObject<String>(this.commandArguments(SearchProtocol.SearchCommand.SYNUPDATE).add(indexName).add(synonymGroupId).addObjects((Object[])terms), BuilderFactory.STRING);
    }
    
    public CommandObject<Map<String, List<String>>> ftSynDump(final String indexName) {
        return new CommandObject<Map<String, List<String>>>(this.commandArguments(SearchProtocol.SearchCommand.SYNDUMP).add(indexName), BuilderFactory.SEARCH_SYNONYM_GROUPS);
    }
    
    public final CommandObject<Long> ftDictAdd(final String dictionary, final String... terms) {
        return new CommandObject<Long>(this.commandArguments(SearchProtocol.SearchCommand.DICTADD).add(dictionary).addObjects((Object[])terms), BuilderFactory.LONG);
    }
    
    public final CommandObject<Long> ftDictDel(final String dictionary, final String... terms) {
        return new CommandObject<Long>(this.commandArguments(SearchProtocol.SearchCommand.DICTDEL).add(dictionary).addObjects((Object[])terms), BuilderFactory.LONG);
    }
    
    public final CommandObject<Set<String>> ftDictDump(final String dictionary) {
        return new CommandObject<Set<String>>(this.commandArguments(SearchProtocol.SearchCommand.DICTDUMP).add(dictionary), BuilderFactory.STRING_SET);
    }
    
    public final CommandObject<Long> ftDictAddBySampleKey(final String indexName, final String dictionary, final String... terms) {
        return this.addProcessKey(this.ftDictAdd(dictionary, terms), indexName);
    }
    
    public final CommandObject<Long> ftDictDelBySampleKey(final String indexName, final String dictionary, final String... terms) {
        return this.addProcessKey(this.ftDictDel(dictionary, terms), indexName);
    }
    
    public final CommandObject<Set<String>> ftDictDumpBySampleKey(final String indexName, final String dictionary) {
        return this.addProcessKey(this.ftDictDump(dictionary), indexName);
    }
    
    public CommandObject<Map<String, Object>> ftInfo(final String indexName) {
        return new CommandObject<Map<String, Object>>(this.commandArguments(SearchProtocol.SearchCommand.INFO).add(indexName), BuilderFactory.ENCODED_OBJECT_MAP);
    }
    
    public CommandObject<Set<String>> ftTagVals(final String indexName, final String fieldName) {
        return new CommandObject<Set<String>>(this.commandArguments(SearchProtocol.SearchCommand.TAGVALS).add(indexName).add(fieldName), BuilderFactory.STRING_SET);
    }
    
    public CommandObject<String> ftAliasAdd(final String aliasName, final String indexName) {
        return new CommandObject<String>(this.commandArguments(SearchProtocol.SearchCommand.ALIASADD).add(aliasName).add(indexName), BuilderFactory.STRING);
    }
    
    public CommandObject<String> ftAliasUpdate(final String aliasName, final String indexName) {
        return new CommandObject<String>(this.commandArguments(SearchProtocol.SearchCommand.ALIASUPDATE).add(aliasName).add(indexName), BuilderFactory.STRING);
    }
    
    public CommandObject<String> ftAliasDel(final String aliasName) {
        return new CommandObject<String>(this.commandArguments(SearchProtocol.SearchCommand.ALIASDEL).add(aliasName), BuilderFactory.STRING);
    }
    
    public final CommandObject<Map<String, String>> ftConfigGet(final String option) {
        return new CommandObject<Map<String, String>>(this.commandArguments(SearchProtocol.SearchCommand.CONFIG).add(SearchProtocol.SearchKeyword.GET).add(option), BuilderFactory.STRING_MAP_FROM_PAIRS);
    }
    
    public CommandObject<Map<String, String>> ftConfigGet(final String indexName, final String option) {
        return this.ftConfigGet(option);
    }
    
    public final CommandObject<String> ftConfigSet(final String option, final String value) {
        return new CommandObject<String>(this.commandArguments(SearchProtocol.SearchCommand.CONFIG).add(SearchProtocol.SearchKeyword.SET).add(option).add(value), BuilderFactory.STRING);
    }
    
    public CommandObject<String> ftConfigSet(final String indexName, final String option, final String value) {
        return this.ftConfigSet(option, value);
    }
    
    public final CommandObject<Long> ftSugAdd(final String key, final String string, final double score) {
        return new CommandObject<Long>(this.commandArguments(SearchProtocol.SearchCommand.SUGADD).key(key).add(string).add(score), BuilderFactory.LONG);
    }
    
    public final CommandObject<Long> ftSugAddIncr(final String key, final String string, final double score) {
        return new CommandObject<Long>(this.commandArguments(SearchProtocol.SearchCommand.SUGADD).key(key).add(string).add(score).add(SearchProtocol.SearchKeyword.INCR), BuilderFactory.LONG);
    }
    
    public final CommandObject<List<String>> ftSugGet(final String key, final String prefix) {
        return new CommandObject<List<String>>(this.commandArguments(SearchProtocol.SearchCommand.SUGGET).key(key).add(prefix), BuilderFactory.STRING_LIST);
    }
    
    public final CommandObject<List<String>> ftSugGet(final String key, final String prefix, final boolean fuzzy, final int max) {
        final CommandArguments args = this.commandArguments(SearchProtocol.SearchCommand.SUGGET).key(key).add(prefix);
        if (fuzzy) {
            args.add(SearchProtocol.SearchKeyword.FUZZY);
        }
        args.add(SearchProtocol.SearchKeyword.MAX).add(max);
        return new CommandObject<List<String>>(args, BuilderFactory.STRING_LIST);
    }
    
    public final CommandObject<List<Tuple>> ftSugGetWithScores(final String key, final String prefix) {
        return new CommandObject<List<Tuple>>(this.commandArguments(SearchProtocol.SearchCommand.SUGGET).key(key).add(prefix).add(SearchProtocol.SearchKeyword.WITHSCORES), BuilderFactory.TUPLE_LIST);
    }
    
    public final CommandObject<List<Tuple>> ftSugGetWithScores(final String key, final String prefix, final boolean fuzzy, final int max) {
        final CommandArguments args = this.commandArguments(SearchProtocol.SearchCommand.SUGGET).key(key).add(prefix);
        if (fuzzy) {
            args.add(SearchProtocol.SearchKeyword.FUZZY);
        }
        args.add(SearchProtocol.SearchKeyword.MAX).add(max);
        args.add(SearchProtocol.SearchKeyword.WITHSCORES);
        return new CommandObject<List<Tuple>>(args, BuilderFactory.TUPLE_LIST);
    }
    
    public final CommandObject<Boolean> ftSugDel(final String key, final String string) {
        return new CommandObject<Boolean>(this.commandArguments(SearchProtocol.SearchCommand.SUGDEL).key(key).add(string), BuilderFactory.BOOLEAN);
    }
    
    public final CommandObject<Long> ftSugLen(final String key) {
        return new CommandObject<Long>(this.commandArguments(SearchProtocol.SearchCommand.SUGLEN).key(key), BuilderFactory.LONG);
    }
    
    public final CommandObject<String> jsonSet(final String key, final Path2 path, final Object object) {
        return new CommandObject<String>(this.commandArguments(JsonProtocol.JsonCommand.SET).key(key).add(path).add(object), BuilderFactory.STRING);
    }
    
    public final CommandObject<String> jsonSetWithEscape(final String key, final Path2 path, final Object object) {
        return new CommandObject<String>(this.commandArguments(JsonProtocol.JsonCommand.SET).key(key).add(path).add(CommandObjects.GSON.toJson(object)), BuilderFactory.STRING);
    }
    
    public final CommandObject<String> jsonSet(final String key, final Path path, final Object pojo) {
        return new CommandObject<String>(this.commandArguments(JsonProtocol.JsonCommand.SET).key(key).add(path).add(CommandObjects.GSON.toJson(pojo)), BuilderFactory.STRING);
    }
    
    public final CommandObject<String> jsonSetWithPlainString(final String key, final Path path, final String string) {
        return new CommandObject<String>(this.commandArguments(JsonProtocol.JsonCommand.SET).key(key).add(path).add(string), BuilderFactory.STRING);
    }
    
    public final CommandObject<String> jsonSet(final String key, final Path2 path, final Object object, final JsonSetParams params) {
        return new CommandObject<String>(this.commandArguments(JsonProtocol.JsonCommand.SET).key(key).add(path).add(object).addParams(params), BuilderFactory.STRING);
    }
    
    public final CommandObject<String> jsonSetWithEscape(final String key, final Path2 path, final Object object, final JsonSetParams params) {
        return new CommandObject<String>(this.commandArguments(JsonProtocol.JsonCommand.SET).key(key).add(path).add(CommandObjects.GSON.toJson(object)).addParams(params), BuilderFactory.STRING);
    }
    
    public final CommandObject<String> jsonSet(final String key, final Path path, final Object pojo, final JsonSetParams params) {
        return new CommandObject<String>(this.commandArguments(JsonProtocol.JsonCommand.SET).key(key).add(path).add(CommandObjects.GSON.toJson(pojo)).addParams(params), BuilderFactory.STRING);
    }
    
    public final CommandObject<Object> jsonGet(final String key) {
        return new CommandObject<Object>(this.commandArguments(JsonProtocol.JsonCommand.GET).key(key), new GsonObjectBuilder<Object>(Object.class));
    }
    
    public final <T> CommandObject<T> jsonGet(final String key, final Class<T> clazz) {
        return new CommandObject<T>(this.commandArguments(JsonProtocol.JsonCommand.GET).key(key), new GsonObjectBuilder<T>(clazz));
    }
    
    public final CommandObject<Object> jsonGet(final String key, final Path2... paths) {
        return new CommandObject<Object>(this.commandArguments(JsonProtocol.JsonCommand.GET).key(key).addObjects((Object[])paths), BuilderFactory.JSON_OBJECT);
    }
    
    public final CommandObject<Object> jsonGet(final String key, final Path... paths) {
        return new CommandObject<Object>(this.commandArguments(JsonProtocol.JsonCommand.GET).key(key).addObjects((Object[])paths), new GsonObjectBuilder<Object>(Object.class));
    }
    
    public final CommandObject<String> jsonGetAsPlainString(final String key, final Path path) {
        return new CommandObject<String>(this.commandArguments(JsonProtocol.JsonCommand.GET).key(key).add(path), BuilderFactory.STRING);
    }
    
    public final <T> CommandObject<T> jsonGet(final String key, final Class<T> clazz, final Path... paths) {
        return new CommandObject<T>(this.commandArguments(JsonProtocol.JsonCommand.GET).key(key).addObjects((Object[])paths), new GsonObjectBuilder<T>(clazz));
    }
    
    public final CommandObject<List<JSONArray>> jsonMGet(final Path2 path, final String... keys) {
        return new CommandObject<List<JSONArray>>(this.commandArguments(JsonProtocol.JsonCommand.MGET).keys((Object[])keys).add(path), BuilderFactory.JSON_ARRAY_LIST);
    }
    
    public final <T> CommandObject<List<T>> jsonMGet(final Path path, final Class<T> clazz, final String... keys) {
        return new CommandObject<List<T>>(this.commandArguments(JsonProtocol.JsonCommand.MGET).keys((Object[])keys).add(path), (Builder<List<T>>)new GsonObjectListBuilder((Class<Object>)clazz));
    }
    
    public final CommandObject<Long> jsonDel(final String key) {
        return new CommandObject<Long>(this.commandArguments(JsonProtocol.JsonCommand.DEL).key(key), BuilderFactory.LONG);
    }
    
    public final CommandObject<Long> jsonDel(final String key, final Path2 path) {
        return new CommandObject<Long>(this.commandArguments(JsonProtocol.JsonCommand.DEL).key(key).add(path), BuilderFactory.LONG);
    }
    
    public final CommandObject<Long> jsonDel(final String key, final Path path) {
        return new CommandObject<Long>(this.commandArguments(JsonProtocol.JsonCommand.DEL).key(key).add(path), BuilderFactory.LONG);
    }
    
    public final CommandObject<Long> jsonClear(final String key) {
        return new CommandObject<Long>(this.commandArguments(JsonProtocol.JsonCommand.CLEAR).key(key), BuilderFactory.LONG);
    }
    
    public final CommandObject<Long> jsonClear(final String key, final Path2 path) {
        return new CommandObject<Long>(this.commandArguments(JsonProtocol.JsonCommand.CLEAR).key(key).add(path), BuilderFactory.LONG);
    }
    
    public final CommandObject<Long> jsonClear(final String key, final Path path) {
        return new CommandObject<Long>(this.commandArguments(JsonProtocol.JsonCommand.CLEAR).key(key).add(path), BuilderFactory.LONG);
    }
    
    public final CommandObject<List<Boolean>> jsonToggle(final String key, final Path2 path) {
        return new CommandObject<List<Boolean>>(this.commandArguments(JsonProtocol.JsonCommand.TOGGLE).key(key).add(path), BuilderFactory.BOOLEAN_LIST);
    }
    
    public final CommandObject<String> jsonToggle(final String key, final Path path) {
        return new CommandObject<String>(this.commandArguments(JsonProtocol.JsonCommand.TOGGLE).key(key).add(path), BuilderFactory.STRING);
    }
    
    public final CommandObject<Class<?>> jsonType(final String key) {
        return new CommandObject<Class<?>>(this.commandArguments(JsonProtocol.JsonCommand.TYPE).key(key), BuilderFactory.JSON_TYPE);
    }
    
    public final CommandObject<List<Class<?>>> jsonType(final String key, final Path2 path) {
        return new CommandObject<List<Class<?>>>(this.commandArguments(JsonProtocol.JsonCommand.TYPE).key(key).add(path), BuilderFactory.JSON_TYPE_LIST);
    }
    
    public final CommandObject<Class<?>> jsonType(final String key, final Path path) {
        return new CommandObject<Class<?>>(this.commandArguments(JsonProtocol.JsonCommand.TYPE).key(key).add(path), BuilderFactory.JSON_TYPE);
    }
    
    public final CommandObject<Long> jsonStrAppend(final String key, final Object string) {
        return new CommandObject<Long>(this.commandArguments(JsonProtocol.JsonCommand.STRAPPEND).key(key).add(CommandObjects.GSON.toJson(string)), BuilderFactory.LONG);
    }
    
    public final CommandObject<List<Long>> jsonStrAppend(final String key, final Path2 path, final Object string) {
        return new CommandObject<List<Long>>(this.commandArguments(JsonProtocol.JsonCommand.STRAPPEND).key(key).add(path).add(CommandObjects.GSON.toJson(string)), BuilderFactory.LONG_LIST);
    }
    
    public final CommandObject<Long> jsonStrAppend(final String key, final Path path, final Object string) {
        return new CommandObject<Long>(this.commandArguments(JsonProtocol.JsonCommand.STRAPPEND).key(key).add(path).add(CommandObjects.GSON.toJson(string)), BuilderFactory.LONG);
    }
    
    public final CommandObject<Long> jsonStrLen(final String key) {
        return new CommandObject<Long>(this.commandArguments(JsonProtocol.JsonCommand.STRLEN).key(key), BuilderFactory.LONG);
    }
    
    public final CommandObject<List<Long>> jsonStrLen(final String key, final Path2 path) {
        return new CommandObject<List<Long>>(this.commandArguments(JsonProtocol.JsonCommand.STRLEN).key(key).add(path), BuilderFactory.LONG_LIST);
    }
    
    public final CommandObject<Long> jsonStrLen(final String key, final Path path) {
        return new CommandObject<Long>(this.commandArguments(JsonProtocol.JsonCommand.STRLEN).key(key).add(path), BuilderFactory.LONG);
    }
    
    public final CommandObject<JSONArray> jsonNumIncrBy(final String key, final Path2 path, final double value) {
        return new CommandObject<JSONArray>(this.commandArguments(JsonProtocol.JsonCommand.NUMINCRBY).key(key).add(path).add(value), BuilderFactory.JSON_ARRAY);
    }
    
    public final CommandObject<Double> jsonNumIncrBy(final String key, final Path path, final double value) {
        return new CommandObject<Double>(this.commandArguments(JsonProtocol.JsonCommand.NUMINCRBY).key(key).add(path).add(value), BuilderFactory.DOUBLE);
    }
    
    public final CommandObject<Long> jsonArrAppend(final String key, final String path, final JSONObject... objects) {
        final CommandArguments args = this.commandArguments(JsonProtocol.JsonCommand.ARRAPPEND).key(key).add(path);
        for (final Object object : objects) {
            args.add(object);
        }
        return new CommandObject<Long>(args, BuilderFactory.LONG);
    }
    
    public final CommandObject<List<Long>> jsonArrAppend(final String key, final Path2 path, final Object... objects) {
        final CommandArguments args = this.commandArguments(JsonProtocol.JsonCommand.ARRAPPEND).key(key).add(path).addObjects(objects);
        return new CommandObject<List<Long>>(args, BuilderFactory.LONG_LIST);
    }
    
    public final CommandObject<List<Long>> jsonArrAppendWithEscape(final String key, final Path2 path, final Object... objects) {
        final CommandArguments args = this.commandArguments(JsonProtocol.JsonCommand.ARRAPPEND).key(key).add(path);
        for (final Object object : objects) {
            args.add(CommandObjects.GSON.toJson(object));
        }
        return new CommandObject<List<Long>>(args, BuilderFactory.LONG_LIST);
    }
    
    public final CommandObject<Long> jsonArrAppend(final String key, final Path path, final Object... pojos) {
        final CommandArguments args = this.commandArguments(JsonProtocol.JsonCommand.ARRAPPEND).key(key).add(path);
        for (final Object pojo : pojos) {
            args.add(CommandObjects.GSON.toJson(pojo));
        }
        return new CommandObject<Long>(args, BuilderFactory.LONG);
    }
    
    public final CommandObject<List<Long>> jsonArrIndex(final String key, final Path2 path, final Object scalar) {
        return new CommandObject<List<Long>>(this.commandArguments(JsonProtocol.JsonCommand.ARRINDEX).key(key).add(path).add(scalar), BuilderFactory.LONG_LIST);
    }
    
    public final CommandObject<List<Long>> jsonArrIndexWithEscape(final String key, final Path2 path, final Object scalar) {
        return new CommandObject<List<Long>>(this.commandArguments(JsonProtocol.JsonCommand.ARRINDEX).key(key).add(path).add(CommandObjects.GSON.toJson(scalar)), BuilderFactory.LONG_LIST);
    }
    
    public final CommandObject<Long> jsonArrIndex(final String key, final Path path, final Object scalar) {
        return new CommandObject<Long>(this.commandArguments(JsonProtocol.JsonCommand.ARRINDEX).key(key).add(path).add(CommandObjects.GSON.toJson(scalar)), BuilderFactory.LONG);
    }
    
    public final CommandObject<List<Long>> jsonArrInsert(final String key, final Path2 path, final int index, final Object... objects) {
        final CommandArguments args = this.commandArguments(JsonProtocol.JsonCommand.ARRINSERT).key(key).add(path).add(index).addObjects(objects);
        return new CommandObject<List<Long>>(args, BuilderFactory.LONG_LIST);
    }
    
    public final CommandObject<List<Long>> jsonArrInsertWithEscape(final String key, final Path2 path, final int index, final Object... objects) {
        final CommandArguments args = this.commandArguments(JsonProtocol.JsonCommand.ARRINSERT).key(key).add(path).add(index);
        for (final Object object : objects) {
            args.add(CommandObjects.GSON.toJson(object));
        }
        return new CommandObject<List<Long>>(args, BuilderFactory.LONG_LIST);
    }
    
    public final CommandObject<Long> jsonArrInsert(final String key, final Path path, final int index, final Object... pojos) {
        final CommandArguments args = this.commandArguments(JsonProtocol.JsonCommand.ARRINSERT).key(key).add(path).add(index);
        for (final Object pojo : pojos) {
            args.add(CommandObjects.GSON.toJson(pojo));
        }
        return new CommandObject<Long>(args, BuilderFactory.LONG);
    }
    
    public final CommandObject<Object> jsonArrPop(final String key) {
        return new CommandObject<Object>(this.commandArguments(JsonProtocol.JsonCommand.ARRPOP).key(key), new GsonObjectBuilder<Object>(Object.class));
    }
    
    public final <T> CommandObject<T> jsonArrPop(final String key, final Class<T> clazz) {
        return new CommandObject<T>(this.commandArguments(JsonProtocol.JsonCommand.ARRPOP).key(key), new GsonObjectBuilder<T>(clazz));
    }
    
    public final CommandObject<List<Object>> jsonArrPop(final String key, final Path2 path) {
        return new CommandObject<List<Object>>(this.commandArguments(JsonProtocol.JsonCommand.ARRPOP).key(key).add(path), (Builder<List<Object>>)new GsonObjectListBuilder(Object.class));
    }
    
    public final CommandObject<Object> jsonArrPop(final String key, final Path path) {
        return new CommandObject<Object>(this.commandArguments(JsonProtocol.JsonCommand.ARRPOP).key(key).add(path), new GsonObjectBuilder<Object>(Object.class));
    }
    
    public final <T> CommandObject<T> jsonArrPop(final String key, final Class<T> clazz, final Path path) {
        return new CommandObject<T>(this.commandArguments(JsonProtocol.JsonCommand.ARRPOP).key(key).add(path), new GsonObjectBuilder<T>(clazz));
    }
    
    public final CommandObject<List<Object>> jsonArrPop(final String key, final Path2 path, final int index) {
        return new CommandObject<List<Object>>(this.commandArguments(JsonProtocol.JsonCommand.ARRPOP).key(key).add(path).add(index), (Builder<List<Object>>)new GsonObjectListBuilder(Object.class));
    }
    
    public final CommandObject<Object> jsonArrPop(final String key, final Path path, final int index) {
        return new CommandObject<Object>(this.commandArguments(JsonProtocol.JsonCommand.ARRPOP).key(key).add(path).add(index), new GsonObjectBuilder<Object>(Object.class));
    }
    
    public final <T> CommandObject<T> jsonArrPop(final String key, final Class<T> clazz, final Path path, final int index) {
        return new CommandObject<T>(this.commandArguments(JsonProtocol.JsonCommand.ARRPOP).key(key).add(path).add(index), new GsonObjectBuilder<T>(clazz));
    }
    
    public final CommandObject<Long> jsonArrLen(final String key) {
        return new CommandObject<Long>(this.commandArguments(JsonProtocol.JsonCommand.ARRLEN).key(key), BuilderFactory.LONG);
    }
    
    public final CommandObject<List<Long>> jsonArrLen(final String key, final Path2 path) {
        return new CommandObject<List<Long>>(this.commandArguments(JsonProtocol.JsonCommand.ARRLEN).key(key).add(path), BuilderFactory.LONG_LIST);
    }
    
    public final CommandObject<Long> jsonArrLen(final String key, final Path path) {
        return new CommandObject<Long>(this.commandArguments(JsonProtocol.JsonCommand.ARRLEN).key(key).add(path), BuilderFactory.LONG);
    }
    
    public final CommandObject<List<Long>> jsonArrTrim(final String key, final Path2 path, final int start, final int stop) {
        return new CommandObject<List<Long>>(this.commandArguments(JsonProtocol.JsonCommand.ARRTRIM).key(key).add(path).add(start).add(stop), BuilderFactory.LONG_LIST);
    }
    
    public final CommandObject<Long> jsonArrTrim(final String key, final Path path, final int start, final int stop) {
        return new CommandObject<Long>(this.commandArguments(JsonProtocol.JsonCommand.ARRTRIM).key(key).add(path).add(start).add(stop), BuilderFactory.LONG);
    }
    
    public final CommandObject<Long> jsonObjLen(final String key) {
        return new CommandObject<Long>(this.commandArguments(JsonProtocol.JsonCommand.OBJLEN).key(key), BuilderFactory.LONG);
    }
    
    public final CommandObject<Long> jsonObjLen(final String key, final Path path) {
        return new CommandObject<Long>(this.commandArguments(JsonProtocol.JsonCommand.OBJLEN).key(key).add(path), BuilderFactory.LONG);
    }
    
    public final CommandObject<List<Long>> jsonObjLen(final String key, final Path2 path) {
        return new CommandObject<List<Long>>(this.commandArguments(JsonProtocol.JsonCommand.OBJLEN).key(key).add(path), BuilderFactory.LONG_LIST);
    }
    
    public final CommandObject<List<String>> jsonObjKeys(final String key) {
        return new CommandObject<List<String>>(this.commandArguments(JsonProtocol.JsonCommand.OBJKEYS).key(key), BuilderFactory.STRING_LIST);
    }
    
    public final CommandObject<List<String>> jsonObjKeys(final String key, final Path path) {
        return new CommandObject<List<String>>(this.commandArguments(JsonProtocol.JsonCommand.OBJKEYS).key(key).add(path), BuilderFactory.STRING_LIST);
    }
    
    public final CommandObject<List<List<String>>> jsonObjKeys(final String key, final Path2 path) {
        return new CommandObject<List<List<String>>>(this.commandArguments(JsonProtocol.JsonCommand.OBJKEYS).key(key).add(path), BuilderFactory.STRING_LIST_LIST);
    }
    
    public final CommandObject<Long> jsonDebugMemory(final String key) {
        return new CommandObject<Long>(this.commandArguments(JsonProtocol.JsonCommand.DEBUG).add("MEMORY").key(key), BuilderFactory.LONG);
    }
    
    public final CommandObject<Long> jsonDebugMemory(final String key, final Path path) {
        return new CommandObject<Long>(this.commandArguments(JsonProtocol.JsonCommand.DEBUG).add("MEMORY").key(key).add(path), BuilderFactory.LONG);
    }
    
    public final CommandObject<List<Long>> jsonDebugMemory(final String key, final Path2 path) {
        return new CommandObject<List<Long>>(this.commandArguments(JsonProtocol.JsonCommand.DEBUG).add("MEMORY").key(key).add(path), BuilderFactory.LONG_LIST);
    }
    
    public final CommandObject<List<Object>> jsonResp(final String key) {
        return new CommandObject<List<Object>>(this.commandArguments(JsonProtocol.JsonCommand.RESP).key(key), BuilderFactory.ENCODED_OBJECT_LIST);
    }
    
    public final CommandObject<List<Object>> jsonResp(final String key, final Path path) {
        return new CommandObject<List<Object>>(this.commandArguments(JsonProtocol.JsonCommand.RESP).key(key).add(path), BuilderFactory.ENCODED_OBJECT_LIST);
    }
    
    public final CommandObject<List<List<Object>>> jsonResp(final String key, final Path2 path) {
        return new CommandObject<List<List<Object>>>(this.commandArguments(JsonProtocol.JsonCommand.RESP).key(key).add(path), BuilderFactory.ENCODED_OBJECT_LIST_LIST);
    }
    
    public final CommandObject<String> tsCreate(final String key) {
        return new CommandObject<String>(this.commandArguments(TimeSeriesProtocol.TimeSeriesCommand.CREATE).key(key), BuilderFactory.STRING);
    }
    
    public final CommandObject<String> tsCreate(final String key, final TSCreateParams createParams) {
        return new CommandObject<String>(this.commandArguments(TimeSeriesProtocol.TimeSeriesCommand.CREATE).key(key).addParams(createParams), BuilderFactory.STRING);
    }
    
    public final CommandObject<Long> tsDel(final String key, final long fromTimestamp, final long toTimestamp) {
        return new CommandObject<Long>(this.commandArguments(TimeSeriesProtocol.TimeSeriesCommand.DEL).key(key).add(fromTimestamp).add(toTimestamp), BuilderFactory.LONG);
    }
    
    public final CommandObject<String> tsAlter(final String key, final TSAlterParams alterParams) {
        return new CommandObject<String>(this.commandArguments(TimeSeriesProtocol.TimeSeriesCommand.ALTER).key(key).addParams(alterParams), BuilderFactory.STRING);
    }
    
    public final CommandObject<Long> tsAdd(final String key, final double value) {
        return new CommandObject<Long>(this.commandArguments(TimeSeriesProtocol.TimeSeriesCommand.ADD).key(key).add(Protocol.BYTES_ASTERISK).add(value), BuilderFactory.LONG);
    }
    
    public final CommandObject<Long> tsAdd(final String key, final long timestamp, final double value) {
        return new CommandObject<Long>(this.commandArguments(TimeSeriesProtocol.TimeSeriesCommand.ADD).key(key).add(timestamp).add(value), BuilderFactory.LONG);
    }
    
    public final CommandObject<Long> tsAdd(final String key, final long timestamp, final double value, final TSCreateParams createParams) {
        return new CommandObject<Long>(this.commandArguments(TimeSeriesProtocol.TimeSeriesCommand.ADD).key(key).add(timestamp).add(value).addParams(createParams), BuilderFactory.LONG);
    }
    
    public final CommandObject<List<Long>> tsMAdd(final Map.Entry<String, TSElement>... entries) {
        final CommandArguments args = this.commandArguments(TimeSeriesProtocol.TimeSeriesCommand.MADD);
        for (final Map.Entry<String, TSElement> entry : entries) {
            args.key(entry.getKey()).add(entry.getValue().getTimestamp()).add(entry.getValue().getValue());
        }
        return new CommandObject<List<Long>>(args, BuilderFactory.LONG_LIST);
    }
    
    public final CommandObject<Long> tsIncrBy(final String key, final double value) {
        return new CommandObject<Long>(this.commandArguments(TimeSeriesProtocol.TimeSeriesCommand.INCRBY).key(key).add(value), BuilderFactory.LONG);
    }
    
    public final CommandObject<Long> tsIncrBy(final String key, final double value, final long timestamp) {
        return new CommandObject<Long>(this.commandArguments(TimeSeriesProtocol.TimeSeriesCommand.INCRBY).key(key).add(value).add(TimeSeriesProtocol.TimeSeriesKeyword.TIMESTAMP).add(timestamp), BuilderFactory.LONG);
    }
    
    public final CommandObject<Long> tsDecrBy(final String key, final double value) {
        return new CommandObject<Long>(this.commandArguments(TimeSeriesProtocol.TimeSeriesCommand.DECRBY).key(key).add(value), BuilderFactory.LONG);
    }
    
    public final CommandObject<Long> tsDecrBy(final String key, final double value, final long timestamp) {
        return new CommandObject<Long>(this.commandArguments(TimeSeriesProtocol.TimeSeriesCommand.DECRBY).key(key).add(value).add(TimeSeriesProtocol.TimeSeriesKeyword.TIMESTAMP).add(timestamp), BuilderFactory.LONG);
    }
    
    public final CommandObject<List<TSElement>> tsRange(final String key, final long fromTimestamp, final long toTimestamp) {
        return new CommandObject<List<TSElement>>(this.commandArguments(TimeSeriesProtocol.TimeSeriesCommand.RANGE).key(key).add(fromTimestamp).add(toTimestamp), BuilderFactory.TIMESERIES_ELEMENT_LIST);
    }
    
    public final CommandObject<List<TSElement>> tsRange(final String key, final TSRangeParams rangeParams) {
        return new CommandObject<List<TSElement>>(this.commandArguments(TimeSeriesProtocol.TimeSeriesCommand.RANGE).key(key).addParams(rangeParams), BuilderFactory.TIMESERIES_ELEMENT_LIST);
    }
    
    public final CommandObject<List<TSElement>> tsRevRange(final String key, final long fromTimestamp, final long toTimestamp) {
        return new CommandObject<List<TSElement>>(this.commandArguments(TimeSeriesProtocol.TimeSeriesCommand.REVRANGE).key(key).add(fromTimestamp).add(toTimestamp), BuilderFactory.TIMESERIES_ELEMENT_LIST);
    }
    
    public final CommandObject<List<TSElement>> tsRevRange(final String key, final TSRangeParams rangeParams) {
        return new CommandObject<List<TSElement>>(this.commandArguments(TimeSeriesProtocol.TimeSeriesCommand.REVRANGE).key(key).addParams(rangeParams), BuilderFactory.TIMESERIES_ELEMENT_LIST);
    }
    
    public final CommandObject<List<TSKeyedElements>> tsMRange(final long fromTimestamp, final long toTimestamp, final String... filters) {
        return new CommandObject<List<TSKeyedElements>>(this.commandArguments(TimeSeriesProtocol.TimeSeriesCommand.MRANGE).add(fromTimestamp).add(toTimestamp).add(TimeSeriesProtocol.TimeSeriesKeyword.FILTER).addObjects((Object[])filters), BuilderFactory.TIMESERIES_MRANGE_RESPONSE);
    }
    
    public final CommandObject<List<TSKeyedElements>> tsMRange(final TSMRangeParams multiRangeParams) {
        return new CommandObject<List<TSKeyedElements>>(this.commandArguments(TimeSeriesProtocol.TimeSeriesCommand.MRANGE).addParams(multiRangeParams), BuilderFactory.TIMESERIES_MRANGE_RESPONSE);
    }
    
    public final CommandObject<List<TSKeyedElements>> tsMRevRange(final long fromTimestamp, final long toTimestamp, final String... filters) {
        return new CommandObject<List<TSKeyedElements>>(this.commandArguments(TimeSeriesProtocol.TimeSeriesCommand.MREVRANGE).add(fromTimestamp).add(toTimestamp).add(TimeSeriesProtocol.TimeSeriesKeyword.FILTER).addObjects((Object[])filters), BuilderFactory.TIMESERIES_MRANGE_RESPONSE);
    }
    
    public final CommandObject<List<TSKeyedElements>> tsMRevRange(final TSMRangeParams multiRangeParams) {
        return new CommandObject<List<TSKeyedElements>>(this.commandArguments(TimeSeriesProtocol.TimeSeriesCommand.MREVRANGE).addParams(multiRangeParams), BuilderFactory.TIMESERIES_MRANGE_RESPONSE);
    }
    
    public final CommandObject<TSElement> tsGet(final String key) {
        return new CommandObject<TSElement>(this.commandArguments(TimeSeriesProtocol.TimeSeriesCommand.GET).key(key), BuilderFactory.TIMESERIES_ELEMENT);
    }
    
    public final CommandObject<TSElement> tsGet(final String key, final TSGetParams getParams) {
        return new CommandObject<TSElement>(this.commandArguments(TimeSeriesProtocol.TimeSeriesCommand.GET).key(key).addParams(getParams), BuilderFactory.TIMESERIES_ELEMENT);
    }
    
    public final CommandObject<List<TSKeyValue<TSElement>>> tsMGet(final TSMGetParams multiGetParams, final String... filters) {
        return new CommandObject<List<TSKeyValue<TSElement>>>(this.commandArguments(TimeSeriesProtocol.TimeSeriesCommand.MGET).addParams(multiGetParams).add(TimeSeriesProtocol.TimeSeriesKeyword.FILTER).addObjects((Object[])filters), BuilderFactory.TIMESERIES_MGET_RESPONSE);
    }
    
    public final CommandObject<String> tsCreateRule(final String sourceKey, final String destKey, final AggregationType aggregationType, final long timeBucket) {
        return new CommandObject<String>(this.commandArguments(TimeSeriesProtocol.TimeSeriesCommand.CREATERULE).key(sourceKey).key(destKey).add(TimeSeriesProtocol.TimeSeriesKeyword.AGGREGATION).add(aggregationType).add(timeBucket), BuilderFactory.STRING);
    }
    
    public final CommandObject<String> tsCreateRule(final String sourceKey, final String destKey, final AggregationType aggregationType, final long bucketDuration, final long alignTimestamp) {
        return new CommandObject<String>(this.commandArguments(TimeSeriesProtocol.TimeSeriesCommand.CREATERULE).key(sourceKey).key(destKey).add(TimeSeriesProtocol.TimeSeriesKeyword.AGGREGATION).add(aggregationType).add(bucketDuration).add(alignTimestamp), BuilderFactory.STRING);
    }
    
    public final CommandObject<String> tsDeleteRule(final String sourceKey, final String destKey) {
        return new CommandObject<String>(this.commandArguments(TimeSeriesProtocol.TimeSeriesCommand.DELETERULE).key(sourceKey).key(destKey), BuilderFactory.STRING);
    }
    
    public final CommandObject<List<String>> tsQueryIndex(final String... filters) {
        return new CommandObject<List<String>>(this.commandArguments(TimeSeriesProtocol.TimeSeriesCommand.QUERYINDEX).addObjects((Object[])filters), BuilderFactory.STRING_LIST);
    }
    
    public final CommandObject<TSInfo> tsInfo(final String key) {
        return new CommandObject<TSInfo>(this.commandArguments(TimeSeriesProtocol.TimeSeriesCommand.INFO).key(key), TSInfo.TIMESERIES_INFO);
    }
    
    public final CommandObject<TSInfo> tsInfoDebug(final String key) {
        return new CommandObject<TSInfo>(this.commandArguments(TimeSeriesProtocol.TimeSeriesCommand.INFO).key(key).add(TimeSeriesProtocol.TimeSeriesKeyword.DEBUG), TSInfo.TIMESERIES_INFO);
    }
    
    public final CommandObject<String> bfReserve(final String key, final double errorRate, final long capacity) {
        return new CommandObject<String>(this.commandArguments(RedisBloomProtocol.BloomFilterCommand.RESERVE).key(key).add(errorRate).add(capacity), BuilderFactory.STRING);
    }
    
    public final CommandObject<String> bfReserve(final String key, final double errorRate, final long capacity, final BFReserveParams reserveParams) {
        return new CommandObject<String>(this.commandArguments(RedisBloomProtocol.BloomFilterCommand.RESERVE).key(key).add(errorRate).add(capacity).addParams(reserveParams), BuilderFactory.STRING);
    }
    
    public final CommandObject<Boolean> bfAdd(final String key, final String item) {
        return new CommandObject<Boolean>(this.commandArguments(RedisBloomProtocol.BloomFilterCommand.ADD).key(key).add(item), BuilderFactory.BOOLEAN);
    }
    
    public final CommandObject<List<Boolean>> bfMAdd(final String key, final String... items) {
        return new CommandObject<List<Boolean>>(this.commandArguments(RedisBloomProtocol.BloomFilterCommand.MADD).key(key).addObjects((Object[])items), BuilderFactory.BOOLEAN_LIST);
    }
    
    public final CommandObject<List<Boolean>> bfInsert(final String key, final String... items) {
        return new CommandObject<List<Boolean>>(this.commandArguments(RedisBloomProtocol.BloomFilterCommand.INSERT).key(key).add(RedisBloomProtocol.RedisBloomKeyword.ITEMS).addObjects((Object[])items), BuilderFactory.BOOLEAN_WITH_ERROR_LIST);
    }
    
    public final CommandObject<List<Boolean>> bfInsert(final String key, final BFInsertParams insertParams, final String... items) {
        return new CommandObject<List<Boolean>>(this.commandArguments(RedisBloomProtocol.BloomFilterCommand.INSERT).key(key).addParams(insertParams).add(RedisBloomProtocol.RedisBloomKeyword.ITEMS).addObjects((Object[])items), BuilderFactory.BOOLEAN_WITH_ERROR_LIST);
    }
    
    public final CommandObject<Boolean> bfExists(final String key, final String item) {
        return new CommandObject<Boolean>(this.commandArguments(RedisBloomProtocol.BloomFilterCommand.EXISTS).key(key).add(item), BuilderFactory.BOOLEAN);
    }
    
    public final CommandObject<List<Boolean>> bfMExists(final String key, final String... items) {
        return new CommandObject<List<Boolean>>(this.commandArguments(RedisBloomProtocol.BloomFilterCommand.MEXISTS).key(key).addObjects((Object[])items), BuilderFactory.BOOLEAN_LIST);
    }
    
    public final CommandObject<Map.Entry<Long, byte[]>> bfScanDump(final String key, final long iterator) {
        return new CommandObject<Map.Entry<Long, byte[]>>(this.commandArguments(RedisBloomProtocol.BloomFilterCommand.SCANDUMP).key(key).add(iterator), BuilderFactory.BLOOM_SCANDUMP_RESPONSE);
    }
    
    public final CommandObject<String> bfLoadChunk(final String key, final long iterator, final byte[] data) {
        return new CommandObject<String>(this.commandArguments(RedisBloomProtocol.BloomFilterCommand.LOADCHUNK).key(key).add(iterator).add(data), BuilderFactory.STRING);
    }
    
    public final CommandObject<Map<String, Object>> bfInfo(final String key) {
        return new CommandObject<Map<String, Object>>(this.commandArguments(RedisBloomProtocol.BloomFilterCommand.INFO).key(key), BuilderFactory.ENCODED_OBJECT_MAP);
    }
    
    public final CommandObject<String> cfReserve(final String key, final long capacity) {
        return new CommandObject<String>(this.commandArguments(RedisBloomProtocol.CuckooFilterCommand.RESERVE).key(key).add(capacity), BuilderFactory.STRING);
    }
    
    public final CommandObject<String> cfReserve(final String key, final long capacity, final CFReserveParams reserveParams) {
        return new CommandObject<String>(this.commandArguments(RedisBloomProtocol.CuckooFilterCommand.RESERVE).key(key).add(capacity).addParams(reserveParams), BuilderFactory.STRING);
    }
    
    public final CommandObject<Boolean> cfAdd(final String key, final String item) {
        return new CommandObject<Boolean>(this.commandArguments(RedisBloomProtocol.CuckooFilterCommand.ADD).key(key).add(item), BuilderFactory.BOOLEAN);
    }
    
    public final CommandObject<Boolean> cfAddNx(final String key, final String item) {
        return new CommandObject<Boolean>(this.commandArguments(RedisBloomProtocol.CuckooFilterCommand.ADDNX).key(key).add(item), BuilderFactory.BOOLEAN);
    }
    
    public final CommandObject<List<Boolean>> cfInsert(final String key, final String... items) {
        return new CommandObject<List<Boolean>>(this.commandArguments(RedisBloomProtocol.CuckooFilterCommand.INSERT).key(key).add(RedisBloomProtocol.RedisBloomKeyword.ITEMS).addObjects((Object[])items), BuilderFactory.BOOLEAN_LIST);
    }
    
    public final CommandObject<List<Boolean>> cfInsert(final String key, final CFInsertParams insertParams, final String... items) {
        return new CommandObject<List<Boolean>>(this.commandArguments(RedisBloomProtocol.CuckooFilterCommand.INSERT).key(key).addParams(insertParams).add(RedisBloomProtocol.RedisBloomKeyword.ITEMS).addObjects((Object[])items), BuilderFactory.BOOLEAN_LIST);
    }
    
    public final CommandObject<List<Boolean>> cfInsertNx(final String key, final String... items) {
        return new CommandObject<List<Boolean>>(this.commandArguments(RedisBloomProtocol.CuckooFilterCommand.INSERTNX).key(key).add(RedisBloomProtocol.RedisBloomKeyword.ITEMS).addObjects((Object[])items), BuilderFactory.BOOLEAN_LIST);
    }
    
    public final CommandObject<List<Boolean>> cfInsertNx(final String key, final CFInsertParams insertParams, final String... items) {
        return new CommandObject<List<Boolean>>(this.commandArguments(RedisBloomProtocol.CuckooFilterCommand.INSERTNX).key(key).addParams(insertParams).add(RedisBloomProtocol.RedisBloomKeyword.ITEMS).addObjects((Object[])items), BuilderFactory.BOOLEAN_LIST);
    }
    
    public final CommandObject<Boolean> cfExists(final String key, final String item) {
        return new CommandObject<Boolean>(this.commandArguments(RedisBloomProtocol.CuckooFilterCommand.EXISTS).key(key).add(item), BuilderFactory.BOOLEAN);
    }
    
    public final CommandObject<List<Boolean>> cfMExists(final String key, final String... items) {
        return new CommandObject<List<Boolean>>(this.commandArguments(RedisBloomProtocol.CuckooFilterCommand.MEXISTS).key(key).addObjects((Object[])items), BuilderFactory.BOOLEAN_LIST);
    }
    
    public final CommandObject<Boolean> cfDel(final String key, final String item) {
        return new CommandObject<Boolean>(this.commandArguments(RedisBloomProtocol.CuckooFilterCommand.DEL).key(key).add(item), BuilderFactory.BOOLEAN);
    }
    
    public final CommandObject<Long> cfCount(final String key, final String item) {
        return new CommandObject<Long>(this.commandArguments(RedisBloomProtocol.CuckooFilterCommand.COUNT).key(key).add(item), BuilderFactory.LONG);
    }
    
    public final CommandObject<Map.Entry<Long, byte[]>> cfScanDump(final String key, final long iterator) {
        return new CommandObject<Map.Entry<Long, byte[]>>(this.commandArguments(RedisBloomProtocol.CuckooFilterCommand.SCANDUMP).key(key).add(iterator), BuilderFactory.BLOOM_SCANDUMP_RESPONSE);
    }
    
    public final CommandObject<String> cfLoadChunk(final String key, final long iterator, final byte[] data) {
        return new CommandObject<String>(this.commandArguments(RedisBloomProtocol.CuckooFilterCommand.LOADCHUNK).key(key).add(iterator).add(data), BuilderFactory.STRING);
    }
    
    public final CommandObject<Map<String, Object>> cfInfo(final String key) {
        return new CommandObject<Map<String, Object>>(this.commandArguments(RedisBloomProtocol.CuckooFilterCommand.INFO).key(key), BuilderFactory.ENCODED_OBJECT_MAP);
    }
    
    public final CommandObject<String> cmsInitByDim(final String key, final long width, final long depth) {
        return new CommandObject<String>(this.commandArguments(RedisBloomProtocol.CountMinSketchCommand.INITBYDIM).key(key).add(width).add(depth), BuilderFactory.STRING);
    }
    
    public final CommandObject<String> cmsInitByProb(final String key, final double error, final double probability) {
        return new CommandObject<String>(this.commandArguments(RedisBloomProtocol.CountMinSketchCommand.INITBYPROB).key(key).add(error).add(probability), BuilderFactory.STRING);
    }
    
    public final CommandObject<List<Long>> cmsIncrBy(final String key, final Map<String, Long> itemIncrements) {
        final CommandArguments args = this.commandArguments(RedisBloomProtocol.CountMinSketchCommand.INCRBY).key(key);
        itemIncrements.entrySet().forEach(entry -> args.add(entry.getKey()).add(entry.getValue()));
        return new CommandObject<List<Long>>(args, BuilderFactory.LONG_LIST);
    }
    
    public final CommandObject<List<Long>> cmsQuery(final String key, final String... items) {
        return new CommandObject<List<Long>>(this.commandArguments(RedisBloomProtocol.CountMinSketchCommand.QUERY).key(key).addObjects((Object[])items), BuilderFactory.LONG_LIST);
    }
    
    public final CommandObject<String> cmsMerge(final String destKey, final String... keys) {
        return new CommandObject<String>(this.commandArguments(RedisBloomProtocol.CountMinSketchCommand.MERGE).key(destKey).add(keys.length).keys((Object[])keys), BuilderFactory.STRING);
    }
    
    public final CommandObject<String> cmsMerge(final String destKey, final Map<String, Long> keysAndWeights) {
        final CommandArguments args = this.commandArguments(RedisBloomProtocol.CountMinSketchCommand.MERGE).key(destKey);
        args.add(keysAndWeights.size());
        keysAndWeights.entrySet().forEach(entry -> args.key(entry.getKey()));
        args.add(RedisBloomProtocol.RedisBloomKeyword.WEIGHTS);
        keysAndWeights.entrySet().forEach(entry -> args.add(entry.getValue()));
        return new CommandObject<String>(args, BuilderFactory.STRING);
    }
    
    public final CommandObject<Map<String, Object>> cmsInfo(final String key) {
        return new CommandObject<Map<String, Object>>(this.commandArguments(RedisBloomProtocol.CountMinSketchCommand.INFO).key(key), BuilderFactory.ENCODED_OBJECT_MAP);
    }
    
    public final CommandObject<String> topkReserve(final String key, final long topk) {
        return new CommandObject<String>(this.commandArguments(RedisBloomProtocol.TopKCommand.RESERVE).key(key).add(topk), BuilderFactory.STRING);
    }
    
    public final CommandObject<String> topkReserve(final String key, final long topk, final long width, final long depth, final double decay) {
        return new CommandObject<String>(this.commandArguments(RedisBloomProtocol.TopKCommand.RESERVE).key(key).add(topk).add(width).add(depth).add(decay), BuilderFactory.STRING);
    }
    
    public final CommandObject<List<String>> topkAdd(final String key, final String... items) {
        return new CommandObject<List<String>>(this.commandArguments(RedisBloomProtocol.TopKCommand.ADD).key(key).addObjects((Object[])items), BuilderFactory.STRING_LIST);
    }
    
    public final CommandObject<List<String>> topkIncrBy(final String key, final Map<String, Long> itemIncrements) {
        final CommandArguments args = this.commandArguments(RedisBloomProtocol.TopKCommand.INCRBY).key(key);
        itemIncrements.entrySet().forEach(entry -> args.add(entry.getKey()).add(entry.getValue()));
        return new CommandObject<List<String>>(args, BuilderFactory.STRING_LIST);
    }
    
    public final CommandObject<List<Boolean>> topkQuery(final String key, final String... items) {
        return new CommandObject<List<Boolean>>(this.commandArguments(RedisBloomProtocol.TopKCommand.QUERY).key(key).addObjects((Object[])items), BuilderFactory.BOOLEAN_LIST);
    }
    
    public final CommandObject<List<Long>> topkCount(final String key, final String... items) {
        return new CommandObject<List<Long>>(this.commandArguments(RedisBloomProtocol.TopKCommand.COUNT).key(key).addObjects((Object[])items), BuilderFactory.LONG_LIST);
    }
    
    public final CommandObject<List<String>> topkList(final String key) {
        return new CommandObject<List<String>>(this.commandArguments(RedisBloomProtocol.TopKCommand.LIST).key(key), BuilderFactory.STRING_LIST);
    }
    
    public final CommandObject<Map<String, Object>> topkInfo(final String key) {
        return new CommandObject<Map<String, Object>>(this.commandArguments(RedisBloomProtocol.TopKCommand.INFO).key(key), BuilderFactory.ENCODED_OBJECT_MAP);
    }
    
    public final CommandObject<String> tdigestCreate(final String key) {
        return new CommandObject<String>(this.commandArguments(RedisBloomProtocol.TDigestCommand.CREATE).key(key), BuilderFactory.STRING);
    }
    
    public final CommandObject<String> tdigestCreate(final String key, final int compression) {
        return new CommandObject<String>(this.commandArguments(RedisBloomProtocol.TDigestCommand.CREATE).key(key).add(RedisBloomProtocol.RedisBloomKeyword.COMPRESSION).add(compression), BuilderFactory.STRING);
    }
    
    public final CommandObject<String> tdigestReset(final String key) {
        return new CommandObject<String>(this.commandArguments(RedisBloomProtocol.TDigestCommand.RESET).key(key), BuilderFactory.STRING);
    }
    
    public final CommandObject<String> tdigestMerge(final String destinationKey, final String... sourceKeys) {
        return new CommandObject<String>(this.commandArguments(RedisBloomProtocol.TDigestCommand.MERGE).key(destinationKey).add(sourceKeys.length).keys((Object[])sourceKeys), BuilderFactory.STRING);
    }
    
    public final CommandObject<String> tdigestMerge(final TDigestMergeParams mergeParams, final String destinationKey, final String... sourceKeys) {
        return new CommandObject<String>(this.commandArguments(RedisBloomProtocol.TDigestCommand.MERGE).key(destinationKey).add(sourceKeys.length).keys((Object[])sourceKeys).addParams(mergeParams), BuilderFactory.STRING);
    }
    
    public final CommandObject<Map<String, Object>> tdigestInfo(final String key) {
        return new CommandObject<Map<String, Object>>(this.commandArguments(RedisBloomProtocol.TDigestCommand.INFO).key(key), BuilderFactory.ENCODED_OBJECT_MAP);
    }
    
    public final CommandObject<String> tdigestAdd(final String key, final double... values) {
        return new CommandObject<String>(this.addFlatArgs(this.commandArguments(RedisBloomProtocol.TDigestCommand.ADD).key(key), values), BuilderFactory.STRING);
    }
    
    public final CommandObject<List<Double>> tdigestCDF(final String key, final double... values) {
        return new CommandObject<List<Double>>(this.addFlatArgs(this.commandArguments(RedisBloomProtocol.TDigestCommand.CDF).key(key), values), BuilderFactory.DOUBLE_LIST);
    }
    
    public final CommandObject<List<Double>> tdigestQuantile(final String key, final double... quantiles) {
        return new CommandObject<List<Double>>(this.addFlatArgs(this.commandArguments(RedisBloomProtocol.TDigestCommand.QUANTILE).key(key), quantiles), BuilderFactory.DOUBLE_LIST);
    }
    
    public final CommandObject<Double> tdigestMin(final String key) {
        return new CommandObject<Double>(this.commandArguments(RedisBloomProtocol.TDigestCommand.MIN).key(key), BuilderFactory.DOUBLE);
    }
    
    public final CommandObject<Double> tdigestMax(final String key) {
        return new CommandObject<Double>(this.commandArguments(RedisBloomProtocol.TDigestCommand.MAX).key(key), BuilderFactory.DOUBLE);
    }
    
    public final CommandObject<Double> tdigestTrimmedMean(final String key, final double lowCutQuantile, final double highCutQuantile) {
        return new CommandObject<Double>(this.commandArguments(RedisBloomProtocol.TDigestCommand.TRIMMED_MEAN).key(key).add(lowCutQuantile).add(highCutQuantile), BuilderFactory.DOUBLE);
    }
    
    public final CommandObject<List<Long>> tdigestRank(final String key, final double... values) {
        return new CommandObject<List<Long>>(this.addFlatArgs(this.commandArguments(RedisBloomProtocol.TDigestCommand.RANK).key(key), values), BuilderFactory.LONG_LIST);
    }
    
    public final CommandObject<List<Long>> tdigestRevRank(final String key, final double... values) {
        return new CommandObject<List<Long>>(this.addFlatArgs(this.commandArguments(RedisBloomProtocol.TDigestCommand.REVRANK).key(key), values), BuilderFactory.LONG_LIST);
    }
    
    public final CommandObject<List<Double>> tdigestByRank(final String key, final long... ranks) {
        return new CommandObject<List<Double>>(this.addFlatArgs(this.commandArguments(RedisBloomProtocol.TDigestCommand.BYRANK).key(key), ranks), BuilderFactory.DOUBLE_LIST);
    }
    
    public final CommandObject<List<Double>> tdigestByRevRank(final String key, final long... ranks) {
        return new CommandObject<List<Double>>(this.addFlatArgs(this.commandArguments(RedisBloomProtocol.TDigestCommand.BYREVRANK).key(key), ranks), BuilderFactory.DOUBLE_LIST);
    }
    
    public final CommandObject<List<String>> graphList() {
        return new CommandObject<List<String>>(this.commandArguments(GraphProtocol.GraphCommand.LIST), BuilderFactory.STRING_LIST);
    }
    
    public final CommandObject<List<String>> graphProfile(final String graphName, final String query) {
        return new CommandObject<List<String>>(this.commandArguments(GraphProtocol.GraphCommand.PROFILE).key(graphName).add(query), BuilderFactory.STRING_LIST);
    }
    
    public final CommandObject<List<String>> graphExplain(final String graphName, final String query) {
        return new CommandObject<List<String>>(this.commandArguments(GraphProtocol.GraphCommand.EXPLAIN).key(graphName).add(query), BuilderFactory.STRING_LIST);
    }
    
    public final CommandObject<List<List<String>>> graphSlowlog(final String graphName) {
        return new CommandObject<List<List<String>>>(this.commandArguments(GraphProtocol.GraphCommand.SLOWLOG).key(graphName), BuilderFactory.STRING_LIST_LIST);
    }
    
    public final CommandObject<String> graphConfigSet(final String configName, final Object value) {
        return new CommandObject<String>(this.commandArguments(GraphProtocol.GraphCommand.CONFIG).add(GraphProtocol.GraphKeyword.SET).add(configName).add(value), BuilderFactory.STRING);
    }
    
    public final CommandObject<Map<String, Object>> graphConfigGet(final String configName) {
        return new CommandObject<Map<String, Object>>(this.commandArguments(GraphProtocol.GraphCommand.CONFIG).add(GraphProtocol.GraphKeyword.GET).add(configName), BuilderFactory.ENCODED_OBJECT_MAP);
    }
    
    private CommandArguments addFlatArgs(final CommandArguments args, final long... values) {
        for (final long value : values) {
            args.add(value);
        }
        return args;
    }
    
    private CommandArguments addFlatArgs(final CommandArguments args, final double... values) {
        for (final double value : values) {
            args.add(value);
        }
        return args;
    }
    
    private CommandArguments addFlatKeyValueArgs(final CommandArguments args, final String... keyvalues) {
        for (int i = 0; i < keyvalues.length; i += 2) {
            args.key(keyvalues[i]).add(keyvalues[i + 1]);
        }
        return args;
    }
    
    private CommandArguments addFlatKeyValueArgs(final CommandArguments args, final byte[]... keyvalues) {
        for (int i = 0; i < keyvalues.length; i += 2) {
            args.key(keyvalues[i]).add(keyvalues[i + 1]);
        }
        return args;
    }
    
    private CommandArguments addFlatMapArgs(final CommandArguments args, final Map<?, ?> map) {
        for (final Map.Entry<?, ?> entry : map.entrySet()) {
            args.add(entry.getKey());
            args.add(entry.getValue());
        }
        return args;
    }
    
    private CommandArguments addSortedSetFlatMapArgs(final CommandArguments args, final Map<?, Double> map) {
        for (final Map.Entry<?, Double> entry : map.entrySet()) {
            args.add(entry.getValue());
            args.add(entry.getKey());
        }
        return args;
    }
    
    private CommandArguments addGeoCoordinateFlatMapArgs(final CommandArguments args, final Map<?, GeoCoordinate> map) {
        for (final Map.Entry<?, GeoCoordinate> entry : map.entrySet()) {
            final GeoCoordinate ord = entry.getValue();
            args.add(ord.getLongitude());
            args.add(ord.getLatitude());
            args.add(entry.getKey());
        }
        return args;
    }
    
    private <T> CommandObject<T> addProcessKey(final CommandObject<T> object, final String sampleKey) {
        object.getArguments().processKey(sampleKey);
        return object;
    }
    
    static {
        GSON = new Gson();
    }
    
    private class GsonObjectBuilder<T> extends Builder<T>
    {
        private final Class<T> clazz;
        
        public GsonObjectBuilder(final Class<T> clazz) {
            this.clazz = clazz;
        }
        
        @Override
        public T build(final Object data) {
            return (T)CommandObjects.GSON.fromJson((String)BuilderFactory.STRING.build(data), (Class)this.clazz);
        }
    }
    
    private class GsonObjectListBuilder<T> extends Builder<List<T>>
    {
        private final Class<T> clazz;
        
        public GsonObjectListBuilder(final Class<T> clazz) {
            this.clazz = clazz;
        }
        
        @Override
        public List<T> build(final Object data) {
            if (data == null) {
                return null;
            }
            final List<String> list = BuilderFactory.STRING_LIST.build(data);
            return list.stream().map(s -> CommandObjects.GSON.fromJson(s, (Class)this.clazz)).collect((Collector<? super Object, ?, List<T>>)Collectors.toList());
        }
    }
}
