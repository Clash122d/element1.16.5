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
import me.yic.xc_libs.redis.jedis.params.MigrateParams;
import me.yic.xc_libs.redis.jedis.args.FunctionRestorePolicy;
import me.yic.xc_libs.redis.jedis.resps.FunctionStats;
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
import me.yic.xc_libs.redis.jedis.args.SortedSetOption;
import me.yic.xc_libs.redis.jedis.params.ZParams;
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
import me.yic.xc_libs.redis.jedis.params.SortingParams;
import java.util.List;
import me.yic.xc_libs.redis.jedis.args.ExpiryOption;
import me.yic.xc_libs.redis.jedis.params.RestoreParams;
import me.yic.xc_libs.redis.jedis.util.IOUtils;
import me.yic.xc_libs.redis.jedis.executors.RetryableCommandExecutor;
import java.util.regex.Pattern;
import me.yic.xc_libs.redis.jedis.providers.ShardedConnectionProvider;
import me.yic.xc_libs.redis.jedis.executors.ClusterCommandExecutor;
import me.yic.xc_libs.pool2.pool2.impl.GenericObjectPoolConfig;
import java.time.Duration;
import me.yic.xc_libs.redis.jedis.providers.ClusterConnectionProvider;
import java.util.Set;
import me.yic.xc_libs.redis.jedis.executors.SimpleCommandExecutor;
import me.yic.xc_libs.redis.jedis.executors.DefaultCommandExecutor;
import me.yic.xc_libs.redis.jedis.graph.RedisGraphCommands;
import me.yic.xc_libs.redis.jedis.util.JedisURIHelper;
import java.net.URI;
import me.yic.xc_libs.redis.jedis.providers.PooledConnectionProvider;
import me.yic.xc_libs.redis.jedis.graph.GraphCommandObjects;
import me.yic.xc_libs.redis.jedis.executors.CommandExecutor;
import me.yic.xc_libs.redis.jedis.providers.ConnectionProvider;
import me.yic.xc_libs.redis.jedis.commands.RedisModuleCommands;
import me.yic.xc_libs.redis.jedis.commands.SampleBinaryKeyedCommands;
import me.yic.xc_libs.redis.jedis.commands.SampleKeyedCommands;
import me.yic.xc_libs.redis.jedis.commands.JedisBinaryCommands;
import me.yic.xc_libs.redis.jedis.commands.JedisCommands;

public class UnifiedJedis implements JedisCommands, JedisBinaryCommands, SampleKeyedCommands, SampleBinaryKeyedCommands, RedisModuleCommands, AutoCloseable
{
    protected final ConnectionProvider provider;
    protected final CommandExecutor executor;
    private final CommandObjects commandObjects;
    private final GraphCommandObjects graphCommandObjects;
    
    public UnifiedJedis() {
        this(new HostAndPort("127.0.0.1", 6379));
    }
    
    public UnifiedJedis(final HostAndPort hostAndPort) {
        this(new PooledConnectionProvider(hostAndPort));
    }
    
    public UnifiedJedis(final String url) {
        this(URI.create(url));
    }
    
    public UnifiedJedis(final URI uri) {
        this(JedisURIHelper.getHostAndPort(uri), DefaultJedisClientConfig.builder().user(JedisURIHelper.getUser(uri)).password(JedisURIHelper.getPassword(uri)).database(JedisURIHelper.getDBIndex(uri)).ssl(JedisURIHelper.isRedisSSLScheme(uri)).build());
    }
    
    public UnifiedJedis(final URI uri, final JedisClientConfig config) {
        this(JedisURIHelper.getHostAndPort(uri), DefaultJedisClientConfig.builder().connectionTimeoutMillis(config.getConnectionTimeoutMillis()).socketTimeoutMillis(config.getSocketTimeoutMillis()).blockingSocketTimeoutMillis(config.getBlockingSocketTimeoutMillis()).user(JedisURIHelper.getUser(uri)).password(JedisURIHelper.getPassword(uri)).database(JedisURIHelper.getDBIndex(uri)).clientName(config.getClientName()).ssl(JedisURIHelper.isRedisSSLScheme(uri)).sslSocketFactory(config.getSslSocketFactory()).sslParameters(config.getSslParameters()).hostnameVerifier(config.getHostnameVerifier()).build());
    }
    
    public UnifiedJedis(final HostAndPort hostAndPort, final JedisClientConfig clientConfig) {
        this(new PooledConnectionProvider(hostAndPort, clientConfig));
    }
    
    public UnifiedJedis(final ConnectionProvider provider) {
        this.graphCommandObjects = new GraphCommandObjects(this);
        this.provider = provider;
        this.executor = new DefaultCommandExecutor(provider);
        this.commandObjects = new CommandObjects();
    }
    
    public UnifiedJedis(final JedisSocketFactory socketFactory) {
        this(new Connection(socketFactory));
    }
    
    public UnifiedJedis(final Connection connection) {
        this.graphCommandObjects = new GraphCommandObjects(this);
        this.provider = null;
        this.executor = new SimpleCommandExecutor(connection);
        this.commandObjects = new CommandObjects();
    }
    
    public UnifiedJedis(final Set<HostAndPort> jedisClusterNodes, final JedisClientConfig clientConfig, final int maxAttempts) {
        this(new ClusterConnectionProvider(jedisClusterNodes, clientConfig), maxAttempts, Duration.ofMillis(maxAttempts * clientConfig.getSocketTimeoutMillis()));
    }
    
    public UnifiedJedis(final Set<HostAndPort> jedisClusterNodes, final JedisClientConfig clientConfig, final int maxAttempts, final Duration maxTotalRetriesDuration) {
        this(new ClusterConnectionProvider(jedisClusterNodes, clientConfig), maxAttempts, maxTotalRetriesDuration);
    }
    
    public UnifiedJedis(final Set<HostAndPort> jedisClusterNodes, final JedisClientConfig clientConfig, final GenericObjectPoolConfig<Connection> poolConfig, final int maxAttempts, final Duration maxTotalRetriesDuration) {
        this(new ClusterConnectionProvider(jedisClusterNodes, clientConfig, poolConfig), maxAttempts, maxTotalRetriesDuration);
    }
    
    public UnifiedJedis(final ClusterConnectionProvider provider, final int maxAttempts, final Duration maxTotalRetriesDuration) {
        this.graphCommandObjects = new GraphCommandObjects(this);
        this.provider = provider;
        this.executor = new ClusterCommandExecutor(provider, maxAttempts, maxTotalRetriesDuration);
        this.commandObjects = new ClusterCommandObjects();
    }
    
    public UnifiedJedis(final ShardedConnectionProvider provider) {
        this.graphCommandObjects = new GraphCommandObjects(this);
        this.provider = provider;
        this.executor = new DefaultCommandExecutor(provider);
        this.commandObjects = new ShardedCommandObjects(provider.getHashingAlgo());
    }
    
    public UnifiedJedis(final ShardedConnectionProvider provider, final Pattern tagPattern) {
        this.graphCommandObjects = new GraphCommandObjects(this);
        this.provider = provider;
        this.executor = new DefaultCommandExecutor(provider);
        this.commandObjects = new ShardedCommandObjects(provider.getHashingAlgo(), tagPattern);
    }
    
    public UnifiedJedis(final ConnectionProvider provider, final int maxAttempts, final Duration maxTotalRetriesDuration) {
        this.graphCommandObjects = new GraphCommandObjects(this);
        this.provider = provider;
        this.executor = new RetryableCommandExecutor(provider, maxAttempts, maxTotalRetriesDuration);
        this.commandObjects = new CommandObjects();
    }
    
    public UnifiedJedis(final CommandExecutor executor) {
        this.graphCommandObjects = new GraphCommandObjects(this);
        this.provider = null;
        this.executor = executor;
        this.commandObjects = new CommandObjects();
    }
    
    @Override
    public void close() {
        IOUtils.closeQuietly(this.executor);
    }
    
    public final <T> T executeCommand(final CommandObject<T> commandObject) {
        return this.executor.executeCommand(commandObject);
    }
    
    @Override
    public boolean exists(final String key) {
        return this.executeCommand(this.commandObjects.exists(key));
    }
    
    @Override
    public long exists(final String... keys) {
        return this.executeCommand(this.commandObjects.exists(keys));
    }
    
    @Override
    public long persist(final String key) {
        return this.executeCommand(this.commandObjects.persist(key));
    }
    
    @Override
    public String type(final String key) {
        return this.executeCommand(this.commandObjects.type(key));
    }
    
    @Override
    public boolean exists(final byte[] key) {
        return this.executeCommand(this.commandObjects.exists(key));
    }
    
    @Override
    public long exists(final byte[]... keys) {
        return this.executeCommand(this.commandObjects.exists(keys));
    }
    
    @Override
    public long persist(final byte[] key) {
        return this.executeCommand(this.commandObjects.persist(key));
    }
    
    @Override
    public String type(final byte[] key) {
        return this.executeCommand(this.commandObjects.type(key));
    }
    
    @Override
    public byte[] dump(final String key) {
        return this.executeCommand(this.commandObjects.dump(key));
    }
    
    @Override
    public String restore(final String key, final long ttl, final byte[] serializedValue) {
        return this.executeCommand(this.commandObjects.restore(key, ttl, serializedValue));
    }
    
    @Override
    public String restore(final String key, final long ttl, final byte[] serializedValue, final RestoreParams params) {
        return this.executeCommand(this.commandObjects.restore(key, ttl, serializedValue, params));
    }
    
    @Override
    public byte[] dump(final byte[] key) {
        return this.executeCommand(this.commandObjects.dump(key));
    }
    
    @Override
    public String restore(final byte[] key, final long ttl, final byte[] serializedValue) {
        return this.executeCommand(this.commandObjects.restore(key, ttl, serializedValue));
    }
    
    @Override
    public String restore(final byte[] key, final long ttl, final byte[] serializedValue, final RestoreParams params) {
        return this.executeCommand(this.commandObjects.restore(key, ttl, serializedValue, params));
    }
    
    @Override
    public long expire(final String key, final long seconds) {
        return this.executeCommand(this.commandObjects.expire(key, seconds));
    }
    
    @Override
    public long expire(final String key, final long seconds, final ExpiryOption expiryOption) {
        return this.executeCommand(this.commandObjects.expire(key, seconds, expiryOption));
    }
    
    @Override
    public long pexpire(final String key, final long milliseconds) {
        return this.executeCommand(this.commandObjects.pexpire(key, milliseconds));
    }
    
    @Override
    public long pexpire(final String key, final long milliseconds, final ExpiryOption expiryOption) {
        return this.executeCommand(this.commandObjects.pexpire(key, milliseconds, expiryOption));
    }
    
    @Override
    public long expireTime(final String key) {
        return this.executeCommand(this.commandObjects.expireTime(key));
    }
    
    @Override
    public long pexpireTime(final String key) {
        return this.executeCommand(this.commandObjects.pexpireTime(key));
    }
    
    @Override
    public long expireAt(final String key, final long unixTime) {
        return this.executeCommand(this.commandObjects.expireAt(key, unixTime));
    }
    
    @Override
    public long expireAt(final String key, final long unixTime, final ExpiryOption expiryOption) {
        return this.executeCommand(this.commandObjects.expireAt(key, unixTime, expiryOption));
    }
    
    @Override
    public long pexpireAt(final String key, final long millisecondsTimestamp) {
        return this.executeCommand(this.commandObjects.pexpireAt(key, millisecondsTimestamp));
    }
    
    @Override
    public long pexpireAt(final String key, final long millisecondsTimestamp, final ExpiryOption expiryOption) {
        return this.executeCommand(this.commandObjects.pexpireAt(key, millisecondsTimestamp, expiryOption));
    }
    
    @Override
    public long expire(final byte[] key, final long seconds) {
        return this.executeCommand(this.commandObjects.expire(key, seconds));
    }
    
    @Override
    public long expire(final byte[] key, final long seconds, final ExpiryOption expiryOption) {
        return this.executeCommand(this.commandObjects.expire(key, seconds, expiryOption));
    }
    
    @Override
    public long pexpire(final byte[] key, final long milliseconds) {
        return this.executeCommand(this.commandObjects.pexpire(key, milliseconds));
    }
    
    @Override
    public long pexpire(final byte[] key, final long milliseconds, final ExpiryOption expiryOption) {
        return this.executeCommand(this.commandObjects.pexpire(key, milliseconds, expiryOption));
    }
    
    @Override
    public long expireTime(final byte[] key) {
        return this.executeCommand(this.commandObjects.expireTime(key));
    }
    
    @Override
    public long pexpireTime(final byte[] key) {
        return this.executeCommand(this.commandObjects.pexpireTime(key));
    }
    
    @Override
    public long expireAt(final byte[] key, final long unixTime) {
        return this.executeCommand(this.commandObjects.expireAt(key, unixTime));
    }
    
    @Override
    public long expireAt(final byte[] key, final long unixTime, final ExpiryOption expiryOption) {
        return this.executeCommand(this.commandObjects.expireAt(key, unixTime, expiryOption));
    }
    
    @Override
    public long pexpireAt(final byte[] key, final long millisecondsTimestamp) {
        return this.executeCommand(this.commandObjects.pexpireAt(key, millisecondsTimestamp));
    }
    
    @Override
    public long pexpireAt(final byte[] key, final long millisecondsTimestamp, final ExpiryOption expiryOption) {
        return this.executeCommand(this.commandObjects.expireAt(key, millisecondsTimestamp, expiryOption));
    }
    
    @Override
    public long ttl(final String key) {
        return this.executeCommand(this.commandObjects.ttl(key));
    }
    
    @Override
    public long pttl(final String key) {
        return this.executeCommand(this.commandObjects.pttl(key));
    }
    
    @Override
    public long touch(final String key) {
        return this.executeCommand(this.commandObjects.touch(key));
    }
    
    @Override
    public long touch(final String... keys) {
        return this.executeCommand(this.commandObjects.touch(keys));
    }
    
    @Override
    public long ttl(final byte[] key) {
        return this.executeCommand(this.commandObjects.ttl(key));
    }
    
    @Override
    public long pttl(final byte[] key) {
        return this.executeCommand(this.commandObjects.pttl(key));
    }
    
    @Override
    public long touch(final byte[] key) {
        return this.executeCommand(this.commandObjects.touch(key));
    }
    
    @Override
    public long touch(final byte[]... keys) {
        return this.executeCommand(this.commandObjects.touch(keys));
    }
    
    @Override
    public List<String> sort(final String key) {
        return this.executeCommand(this.commandObjects.sort(key));
    }
    
    @Override
    public List<String> sort(final String key, final SortingParams sortingParams) {
        return this.executeCommand(this.commandObjects.sort(key, sortingParams));
    }
    
    @Override
    public long sort(final String key, final String dstkey) {
        return this.executeCommand(this.commandObjects.sort(key, dstkey));
    }
    
    @Override
    public long sort(final String key, final SortingParams sortingParams, final String dstkey) {
        return this.executeCommand(this.commandObjects.sort(key, sortingParams, dstkey));
    }
    
    @Override
    public List<String> sortReadonly(final String key, final SortingParams sortingParams) {
        return this.executeCommand(this.commandObjects.sortReadonly(key, sortingParams));
    }
    
    @Override
    public List<byte[]> sort(final byte[] key) {
        return this.executeCommand(this.commandObjects.sort(key));
    }
    
    @Override
    public List<byte[]> sort(final byte[] key, final SortingParams sortingParams) {
        return this.executeCommand(this.commandObjects.sort(key, sortingParams));
    }
    
    @Override
    public long sort(final byte[] key, final byte[] dstkey) {
        return this.executeCommand(this.commandObjects.sort(key, dstkey));
    }
    
    @Override
    public List<byte[]> sortReadonly(final byte[] key, final SortingParams sortingParams) {
        return this.executeCommand(this.commandObjects.sortReadonly(key, sortingParams));
    }
    
    @Override
    public long sort(final byte[] key, final SortingParams sortingParams, final byte[] dstkey) {
        return this.executeCommand(this.commandObjects.sort(key, sortingParams, dstkey));
    }
    
    @Override
    public long del(final String key) {
        return this.executeCommand(this.commandObjects.del(key));
    }
    
    @Override
    public long del(final String... keys) {
        return this.executeCommand(this.commandObjects.del(keys));
    }
    
    @Override
    public long unlink(final String key) {
        return this.executeCommand(this.commandObjects.unlink(key));
    }
    
    @Override
    public long unlink(final String... keys) {
        return this.executeCommand(this.commandObjects.unlink(keys));
    }
    
    @Override
    public long del(final byte[] key) {
        return this.executeCommand(this.commandObjects.del(key));
    }
    
    @Override
    public long del(final byte[]... keys) {
        return this.executeCommand(this.commandObjects.del(keys));
    }
    
    @Override
    public long unlink(final byte[] key) {
        return this.executeCommand(this.commandObjects.unlink(key));
    }
    
    @Override
    public long unlink(final byte[]... keys) {
        return this.executeCommand(this.commandObjects.unlink(keys));
    }
    
    @Override
    public Long memoryUsage(final String key) {
        return this.executeCommand(this.commandObjects.memoryUsage(key));
    }
    
    @Override
    public Long memoryUsage(final String key, final int samples) {
        return this.executeCommand(this.commandObjects.memoryUsage(key, samples));
    }
    
    @Override
    public Long memoryUsage(final byte[] key) {
        return this.executeCommand(this.commandObjects.memoryUsage(key));
    }
    
    @Override
    public Long memoryUsage(final byte[] key, final int samples) {
        return this.executeCommand(this.commandObjects.memoryUsage(key, samples));
    }
    
    @Override
    public boolean copy(final String srcKey, final String dstKey, final boolean replace) {
        return this.executeCommand(this.commandObjects.copy(srcKey, dstKey, replace));
    }
    
    @Override
    public String rename(final String oldkey, final String newkey) {
        return this.executeCommand(this.commandObjects.rename(oldkey, newkey));
    }
    
    @Override
    public long renamenx(final String oldkey, final String newkey) {
        return this.executeCommand(this.commandObjects.renamenx(oldkey, newkey));
    }
    
    @Override
    public boolean copy(final byte[] srcKey, final byte[] dstKey, final boolean replace) {
        return this.executeCommand(this.commandObjects.copy(srcKey, dstKey, replace));
    }
    
    @Override
    public String rename(final byte[] oldkey, final byte[] newkey) {
        return this.executeCommand(this.commandObjects.rename(oldkey, newkey));
    }
    
    @Override
    public long renamenx(final byte[] oldkey, final byte[] newkey) {
        return this.executeCommand(this.commandObjects.renamenx(oldkey, newkey));
    }
    
    public long dbSize() {
        return this.executeCommand(this.commandObjects.dbSize());
    }
    
    @Override
    public Set<String> keys(final String pattern) {
        return this.executeCommand(this.commandObjects.keys(pattern));
    }
    
    @Override
    public ScanResult<String> scan(final String cursor) {
        return this.executeCommand(this.commandObjects.scan(cursor));
    }
    
    @Override
    public ScanResult<String> scan(final String cursor, final ScanParams params) {
        return this.executeCommand(this.commandObjects.scan(cursor, params));
    }
    
    @Override
    public ScanResult<String> scan(final String cursor, final ScanParams params, final String type) {
        return this.executeCommand(this.commandObjects.scan(cursor, params, type));
    }
    
    @Override
    public Set<byte[]> keys(final byte[] pattern) {
        return this.executeCommand(this.commandObjects.keys(pattern));
    }
    
    @Override
    public ScanResult<byte[]> scan(final byte[] cursor) {
        return this.executeCommand(this.commandObjects.scan(cursor));
    }
    
    @Override
    public ScanResult<byte[]> scan(final byte[] cursor, final ScanParams params) {
        return this.executeCommand(this.commandObjects.scan(cursor, params));
    }
    
    @Override
    public ScanResult<byte[]> scan(final byte[] cursor, final ScanParams params, final byte[] type) {
        return this.executeCommand(this.commandObjects.scan(cursor, params, type));
    }
    
    @Override
    public String randomKey() {
        return this.executeCommand(this.commandObjects.randomKey());
    }
    
    @Override
    public byte[] randomBinaryKey() {
        return this.executeCommand(this.commandObjects.randomBinaryKey());
    }
    
    @Override
    public String set(final String key, final String value) {
        return this.executeCommand(this.commandObjects.set(key, value));
    }
    
    @Override
    public String set(final String key, final String value, final SetParams params) {
        return this.executeCommand(this.commandObjects.set(key, value, params));
    }
    
    @Override
    public String get(final String key) {
        return this.executeCommand(this.commandObjects.get(key));
    }
    
    @Override
    public String setGet(final String key, final String value, final SetParams params) {
        return this.executeCommand(this.commandObjects.setGet(key, value, params));
    }
    
    @Override
    public String getDel(final String key) {
        return this.executeCommand(this.commandObjects.getDel(key));
    }
    
    @Override
    public String getEx(final String key, final GetExParams params) {
        return this.executeCommand(this.commandObjects.getEx(key, params));
    }
    
    @Override
    public String set(final byte[] key, final byte[] value) {
        return this.executeCommand(this.commandObjects.set(key, value));
    }
    
    @Override
    public String set(final byte[] key, final byte[] value, final SetParams params) {
        return this.executeCommand(this.commandObjects.set(key, value, params));
    }
    
    @Override
    public byte[] get(final byte[] key) {
        return this.executeCommand(this.commandObjects.get(key));
    }
    
    @Override
    public byte[] setGet(final byte[] key, final byte[] value, final SetParams params) {
        return this.executeCommand(this.commandObjects.setGet(key, value, params));
    }
    
    @Override
    public byte[] getDel(final byte[] key) {
        return this.executeCommand(this.commandObjects.getDel(key));
    }
    
    @Override
    public byte[] getEx(final byte[] key, final GetExParams params) {
        return this.executeCommand(this.commandObjects.getEx(key, params));
    }
    
    @Override
    public boolean setbit(final String key, final long offset, final boolean value) {
        return this.executeCommand(this.commandObjects.setbit(key, offset, value));
    }
    
    @Override
    public boolean getbit(final String key, final long offset) {
        return this.executeCommand(this.commandObjects.getbit(key, offset));
    }
    
    @Override
    public long setrange(final String key, final long offset, final String value) {
        return this.executeCommand(this.commandObjects.setrange(key, offset, value));
    }
    
    @Override
    public String getrange(final String key, final long startOffset, final long endOffset) {
        return this.executeCommand(this.commandObjects.getrange(key, startOffset, endOffset));
    }
    
    @Override
    public boolean setbit(final byte[] key, final long offset, final boolean value) {
        return this.executeCommand(this.commandObjects.setbit(key, offset, value));
    }
    
    @Override
    public boolean getbit(final byte[] key, final long offset) {
        return this.executeCommand(this.commandObjects.getbit(key, offset));
    }
    
    @Override
    public long setrange(final byte[] key, final long offset, final byte[] value) {
        return this.executeCommand(this.commandObjects.setrange(key, offset, value));
    }
    
    @Override
    public byte[] getrange(final byte[] key, final long startOffset, final long endOffset) {
        return this.executeCommand(this.commandObjects.getrange(key, startOffset, endOffset));
    }
    
    @Override
    public String getSet(final String key, final String value) {
        return this.executeCommand(this.commandObjects.getSet(key, value));
    }
    
    @Override
    public long setnx(final String key, final String value) {
        return this.executeCommand(this.commandObjects.setnx(key, value));
    }
    
    @Override
    public String setex(final String key, final long seconds, final String value) {
        return this.executeCommand(this.commandObjects.setex(key, seconds, value));
    }
    
    @Override
    public String psetex(final String key, final long milliseconds, final String value) {
        return this.executeCommand(this.commandObjects.psetex(key, milliseconds, value));
    }
    
    @Override
    public byte[] getSet(final byte[] key, final byte[] value) {
        return this.executeCommand(this.commandObjects.getSet(key, value));
    }
    
    @Override
    public long setnx(final byte[] key, final byte[] value) {
        return this.executeCommand(this.commandObjects.setnx(key, value));
    }
    
    @Override
    public String setex(final byte[] key, final long seconds, final byte[] value) {
        return this.executeCommand(this.commandObjects.setex(key, seconds, value));
    }
    
    @Override
    public String psetex(final byte[] key, final long milliseconds, final byte[] value) {
        return this.executeCommand(this.commandObjects.psetex(key, milliseconds, value));
    }
    
    @Override
    public long incr(final String key) {
        return this.executeCommand(this.commandObjects.incr(key));
    }
    
    @Override
    public long incrBy(final String key, final long increment) {
        return this.executeCommand(this.commandObjects.incrBy(key, increment));
    }
    
    @Override
    public double incrByFloat(final String key, final double increment) {
        return this.executeCommand(this.commandObjects.incrByFloat(key, increment));
    }
    
    @Override
    public long decr(final String key) {
        return this.executeCommand(this.commandObjects.decr(key));
    }
    
    @Override
    public long decrBy(final String key, final long decrement) {
        return this.executeCommand(this.commandObjects.decrBy(key, decrement));
    }
    
    @Override
    public long incr(final byte[] key) {
        return this.executeCommand(this.commandObjects.incr(key));
    }
    
    @Override
    public long incrBy(final byte[] key, final long increment) {
        return this.executeCommand(this.commandObjects.incrBy(key, increment));
    }
    
    @Override
    public double incrByFloat(final byte[] key, final double increment) {
        return this.executeCommand(this.commandObjects.incrByFloat(key, increment));
    }
    
    @Override
    public long decr(final byte[] key) {
        return this.executeCommand(this.commandObjects.decr(key));
    }
    
    @Override
    public long decrBy(final byte[] key, final long decrement) {
        return this.executeCommand(this.commandObjects.decrBy(key, decrement));
    }
    
    @Override
    public List<String> mget(final String... keys) {
        return this.executeCommand(this.commandObjects.mget(keys));
    }
    
    @Override
    public String mset(final String... keysvalues) {
        return this.executeCommand(this.commandObjects.mset(keysvalues));
    }
    
    @Override
    public long msetnx(final String... keysvalues) {
        return this.executeCommand(this.commandObjects.msetnx(keysvalues));
    }
    
    @Override
    public List<byte[]> mget(final byte[]... keys) {
        return this.executeCommand(this.commandObjects.mget(keys));
    }
    
    @Override
    public String mset(final byte[]... keysvalues) {
        return this.executeCommand(this.commandObjects.mset(keysvalues));
    }
    
    @Override
    public long msetnx(final byte[]... keysvalues) {
        return this.executeCommand(this.commandObjects.msetnx(keysvalues));
    }
    
    @Override
    public long append(final String key, final String value) {
        return this.executeCommand(this.commandObjects.append(key, value));
    }
    
    @Override
    public String substr(final String key, final int start, final int end) {
        return this.executeCommand(this.commandObjects.substr(key, start, end));
    }
    
    @Override
    public long strlen(final String key) {
        return this.executeCommand(this.commandObjects.strlen(key));
    }
    
    @Override
    public long append(final byte[] key, final byte[] value) {
        return this.executeCommand(this.commandObjects.append(key, value));
    }
    
    @Override
    public byte[] substr(final byte[] key, final int start, final int end) {
        return this.executeCommand(this.commandObjects.substr(key, start, end));
    }
    
    @Override
    public long strlen(final byte[] key) {
        return this.executeCommand(this.commandObjects.strlen(key));
    }
    
    @Override
    public long bitcount(final String key) {
        return this.executeCommand(this.commandObjects.bitcount(key));
    }
    
    @Override
    public long bitcount(final String key, final long start, final long end) {
        return this.executeCommand(this.commandObjects.bitcount(key, start, end));
    }
    
    @Override
    public long bitcount(final String key, final long start, final long end, final BitCountOption option) {
        return this.executeCommand(this.commandObjects.bitcount(key, start, end, option));
    }
    
    @Override
    public long bitpos(final String key, final boolean value) {
        return this.executeCommand(this.commandObjects.bitpos(key, value));
    }
    
    @Override
    public long bitpos(final String key, final boolean value, final BitPosParams params) {
        return this.executeCommand(this.commandObjects.bitpos(key, value, params));
    }
    
    @Override
    public long bitcount(final byte[] key) {
        return this.executeCommand(this.commandObjects.bitcount(key));
    }
    
    @Override
    public long bitcount(final byte[] key, final long start, final long end) {
        return this.executeCommand(this.commandObjects.bitcount(key, start, end));
    }
    
    @Override
    public long bitcount(final byte[] key, final long start, final long end, final BitCountOption option) {
        return this.executeCommand(this.commandObjects.bitcount(key, start, end, option));
    }
    
    @Override
    public long bitpos(final byte[] key, final boolean value) {
        return this.executeCommand(this.commandObjects.bitpos(key, value));
    }
    
    @Override
    public long bitpos(final byte[] key, final boolean value, final BitPosParams params) {
        return this.executeCommand(this.commandObjects.bitpos(key, value, params));
    }
    
    @Override
    public List<Long> bitfield(final String key, final String... arguments) {
        return this.executeCommand(this.commandObjects.bitfield(key, arguments));
    }
    
    @Override
    public List<Long> bitfieldReadonly(final String key, final String... arguments) {
        return this.executeCommand(this.commandObjects.bitfieldReadonly(key, arguments));
    }
    
    @Override
    public List<Long> bitfield(final byte[] key, final byte[]... arguments) {
        return this.executeCommand(this.commandObjects.bitfield(key, arguments));
    }
    
    @Override
    public List<Long> bitfieldReadonly(final byte[] key, final byte[]... arguments) {
        return this.executeCommand(this.commandObjects.bitfieldReadonly(key, arguments));
    }
    
    @Override
    public long bitop(final BitOP op, final String destKey, final String... srcKeys) {
        return this.executeCommand(this.commandObjects.bitop(op, destKey, srcKeys));
    }
    
    @Override
    public long bitop(final BitOP op, final byte[] destKey, final byte[]... srcKeys) {
        return this.executeCommand(this.commandObjects.bitop(op, destKey, srcKeys));
    }
    
    @Override
    public LCSMatchResult strAlgoLCSKeys(final String keyA, final String keyB, final StrAlgoLCSParams params) {
        return this.executeCommand(this.commandObjects.strAlgoLCSKeys(keyA, keyB, params));
    }
    
    @Override
    public LCSMatchResult strAlgoLCSKeys(final byte[] keyA, final byte[] keyB, final StrAlgoLCSParams params) {
        return this.executeCommand(this.commandObjects.strAlgoLCSKeys(keyA, keyB, params));
    }
    
    @Override
    public LCSMatchResult lcs(final String keyA, final String keyB, final LCSParams params) {
        return this.executeCommand(this.commandObjects.lcs(keyA, keyB, params));
    }
    
    @Override
    public LCSMatchResult lcs(final byte[] keyA, final byte[] keyB, final LCSParams params) {
        return this.executeCommand(this.commandObjects.lcs(keyA, keyB, params));
    }
    
    @Override
    public long rpush(final String key, final String... string) {
        return this.executeCommand(this.commandObjects.rpush(key, string));
    }
    
    @Override
    public long lpush(final String key, final String... string) {
        return this.executeCommand(this.commandObjects.lpush(key, string));
    }
    
    @Override
    public long llen(final String key) {
        return this.executeCommand(this.commandObjects.llen(key));
    }
    
    @Override
    public List<String> lrange(final String key, final long start, final long stop) {
        return this.executeCommand(this.commandObjects.lrange(key, start, stop));
    }
    
    @Override
    public String ltrim(final String key, final long start, final long stop) {
        return this.executeCommand(this.commandObjects.ltrim(key, start, stop));
    }
    
    @Override
    public String lindex(final String key, final long index) {
        return this.executeCommand(this.commandObjects.lindex(key, index));
    }
    
    @Override
    public long rpush(final byte[] key, final byte[]... args) {
        return this.executeCommand(this.commandObjects.rpush(key, args));
    }
    
    @Override
    public long lpush(final byte[] key, final byte[]... args) {
        return this.executeCommand(this.commandObjects.lpush(key, args));
    }
    
    @Override
    public long llen(final byte[] key) {
        return this.executeCommand(this.commandObjects.llen(key));
    }
    
    @Override
    public List<byte[]> lrange(final byte[] key, final long start, final long stop) {
        return this.executeCommand(this.commandObjects.lrange(key, start, stop));
    }
    
    @Override
    public String ltrim(final byte[] key, final long start, final long stop) {
        return this.executeCommand(this.commandObjects.ltrim(key, start, stop));
    }
    
    @Override
    public byte[] lindex(final byte[] key, final long index) {
        return this.executeCommand(this.commandObjects.lindex(key, index));
    }
    
    @Override
    public String lset(final String key, final long index, final String value) {
        return this.executeCommand(this.commandObjects.lset(key, index, value));
    }
    
    @Override
    public long lrem(final String key, final long count, final String value) {
        return this.executeCommand(this.commandObjects.lrem(key, count, value));
    }
    
    @Override
    public String lpop(final String key) {
        return this.executeCommand(this.commandObjects.lpop(key));
    }
    
    @Override
    public List<String> lpop(final String key, final int count) {
        return this.executeCommand(this.commandObjects.lpop(key, count));
    }
    
    @Override
    public String lset(final byte[] key, final long index, final byte[] value) {
        return this.executeCommand(this.commandObjects.lset(key, index, value));
    }
    
    @Override
    public long lrem(final byte[] key, final long count, final byte[] value) {
        return this.executeCommand(this.commandObjects.lrem(key, count, value));
    }
    
    @Override
    public byte[] lpop(final byte[] key) {
        return this.executeCommand(this.commandObjects.lpop(key));
    }
    
    @Override
    public List<byte[]> lpop(final byte[] key, final int count) {
        return this.executeCommand(this.commandObjects.lpop(key, count));
    }
    
    @Override
    public Long lpos(final String key, final String element) {
        return this.executeCommand(this.commandObjects.lpos(key, element));
    }
    
    @Override
    public Long lpos(final String key, final String element, final LPosParams params) {
        return this.executeCommand(this.commandObjects.lpos(key, element, params));
    }
    
    @Override
    public List<Long> lpos(final String key, final String element, final LPosParams params, final long count) {
        return this.executeCommand(this.commandObjects.lpos(key, element, params, count));
    }
    
    @Override
    public Long lpos(final byte[] key, final byte[] element) {
        return this.executeCommand(this.commandObjects.lpos(key, element));
    }
    
    @Override
    public Long lpos(final byte[] key, final byte[] element, final LPosParams params) {
        return this.executeCommand(this.commandObjects.lpos(key, element, params));
    }
    
    @Override
    public List<Long> lpos(final byte[] key, final byte[] element, final LPosParams params, final long count) {
        return this.executeCommand(this.commandObjects.lpos(key, element, params, count));
    }
    
    @Override
    public String rpop(final String key) {
        return this.executeCommand(this.commandObjects.rpop(key));
    }
    
    @Override
    public List<String> rpop(final String key, final int count) {
        return this.executeCommand(this.commandObjects.rpop(key, count));
    }
    
    @Override
    public byte[] rpop(final byte[] key) {
        return this.executeCommand(this.commandObjects.rpop(key));
    }
    
    @Override
    public List<byte[]> rpop(final byte[] key, final int count) {
        return this.executeCommand(this.commandObjects.rpop(key, count));
    }
    
    @Override
    public long linsert(final String key, final ListPosition where, final String pivot, final String value) {
        return this.executeCommand(this.commandObjects.linsert(key, where, pivot, value));
    }
    
    @Override
    public long lpushx(final String key, final String... strings) {
        return this.executeCommand(this.commandObjects.lpushx(key, strings));
    }
    
    @Override
    public long rpushx(final String key, final String... strings) {
        return this.executeCommand(this.commandObjects.rpushx(key, strings));
    }
    
    @Override
    public long linsert(final byte[] key, final ListPosition where, final byte[] pivot, final byte[] value) {
        return this.executeCommand(this.commandObjects.linsert(key, where, pivot, value));
    }
    
    @Override
    public long lpushx(final byte[] key, final byte[]... args) {
        return this.executeCommand(this.commandObjects.lpushx(key, args));
    }
    
    @Override
    public long rpushx(final byte[] key, final byte[]... args) {
        return this.executeCommand(this.commandObjects.rpushx(key, args));
    }
    
    @Override
    public List<String> blpop(final int timeout, final String key) {
        return this.executeCommand(this.commandObjects.blpop(timeout, key));
    }
    
    @Override
    public KeyedListElement blpop(final double timeout, final String key) {
        return this.executeCommand(this.commandObjects.blpop(timeout, key));
    }
    
    @Override
    public List<String> brpop(final int timeout, final String key) {
        return this.executeCommand(this.commandObjects.brpop(timeout, key));
    }
    
    @Override
    public KeyedListElement brpop(final double timeout, final String key) {
        return this.executeCommand(this.commandObjects.brpop(timeout, key));
    }
    
    @Override
    public List<String> blpop(final int timeout, final String... keys) {
        return this.executeCommand(this.commandObjects.blpop(timeout, keys));
    }
    
    @Override
    public KeyedListElement blpop(final double timeout, final String... keys) {
        return this.executeCommand(this.commandObjects.blpop(timeout, keys));
    }
    
    @Override
    public List<String> brpop(final int timeout, final String... keys) {
        return this.executeCommand(this.commandObjects.brpop(timeout, keys));
    }
    
    @Override
    public KeyedListElement brpop(final double timeout, final String... keys) {
        return this.executeCommand(this.commandObjects.brpop(timeout, keys));
    }
    
    @Override
    public List<byte[]> blpop(final int timeout, final byte[]... keys) {
        return this.executeCommand(this.commandObjects.blpop(timeout, keys));
    }
    
    @Override
    public List<byte[]> blpop(final double timeout, final byte[]... keys) {
        return this.executeCommand(this.commandObjects.blpop(timeout, keys));
    }
    
    @Override
    public List<byte[]> brpop(final int timeout, final byte[]... keys) {
        return this.executeCommand(this.commandObjects.brpop(timeout, keys));
    }
    
    @Override
    public List<byte[]> brpop(final double timeout, final byte[]... keys) {
        return this.executeCommand(this.commandObjects.brpop(timeout, keys));
    }
    
    @Override
    public String rpoplpush(final String srckey, final String dstkey) {
        return this.executeCommand(this.commandObjects.rpoplpush(srckey, dstkey));
    }
    
    @Override
    public String brpoplpush(final String source, final String destination, final int timeout) {
        return this.executeCommand(this.commandObjects.brpoplpush(source, destination, timeout));
    }
    
    @Override
    public byte[] rpoplpush(final byte[] srckey, final byte[] dstkey) {
        return this.executeCommand(this.commandObjects.rpoplpush(srckey, dstkey));
    }
    
    @Override
    public byte[] brpoplpush(final byte[] source, final byte[] destination, final int timeout) {
        return this.executeCommand(this.commandObjects.brpoplpush(source, destination, timeout));
    }
    
    @Override
    public String lmove(final String srcKey, final String dstKey, final ListDirection from, final ListDirection to) {
        return this.executeCommand(this.commandObjects.lmove(srcKey, dstKey, from, to));
    }
    
    @Override
    public String blmove(final String srcKey, final String dstKey, final ListDirection from, final ListDirection to, final double timeout) {
        return this.executeCommand(this.commandObjects.blmove(srcKey, dstKey, from, to, timeout));
    }
    
    @Override
    public byte[] lmove(final byte[] srcKey, final byte[] dstKey, final ListDirection from, final ListDirection to) {
        return this.executeCommand(this.commandObjects.lmove(srcKey, dstKey, from, to));
    }
    
    @Override
    public byte[] blmove(final byte[] srcKey, final byte[] dstKey, final ListDirection from, final ListDirection to, final double timeout) {
        return this.executeCommand(this.commandObjects.blmove(srcKey, dstKey, from, to, timeout));
    }
    
    @Override
    public KeyValue<String, List<String>> lmpop(final ListDirection direction, final String... keys) {
        return this.executeCommand(this.commandObjects.lmpop(direction, keys));
    }
    
    @Override
    public KeyValue<String, List<String>> lmpop(final ListDirection direction, final int count, final String... keys) {
        return this.executeCommand(this.commandObjects.lmpop(direction, count, keys));
    }
    
    @Override
    public KeyValue<String, List<String>> blmpop(final long timeout, final ListDirection direction, final String... keys) {
        return this.executeCommand(this.commandObjects.blmpop(timeout, direction, keys));
    }
    
    @Override
    public KeyValue<String, List<String>> blmpop(final long timeout, final ListDirection direction, final int count, final String... keys) {
        return this.executeCommand(this.commandObjects.blmpop(timeout, direction, count, keys));
    }
    
    @Override
    public KeyValue<byte[], List<byte[]>> lmpop(final ListDirection direction, final byte[]... keys) {
        return this.executeCommand(this.commandObjects.lmpop(direction, keys));
    }
    
    @Override
    public KeyValue<byte[], List<byte[]>> lmpop(final ListDirection direction, final int count, final byte[]... keys) {
        return this.executeCommand(this.commandObjects.lmpop(direction, count, keys));
    }
    
    @Override
    public KeyValue<byte[], List<byte[]>> blmpop(final long timeout, final ListDirection direction, final byte[]... keys) {
        return this.executeCommand(this.commandObjects.blmpop(timeout, direction, keys));
    }
    
    @Override
    public KeyValue<byte[], List<byte[]>> blmpop(final long timeout, final ListDirection direction, final int count, final byte[]... keys) {
        return this.executeCommand(this.commandObjects.blmpop(timeout, direction, count, keys));
    }
    
    @Override
    public long hset(final String key, final String field, final String value) {
        return this.executeCommand(this.commandObjects.hset(key, field, value));
    }
    
    @Override
    public long hset(final String key, final Map<String, String> hash) {
        return this.executeCommand(this.commandObjects.hset(key, hash));
    }
    
    @Override
    public String hget(final String key, final String field) {
        return this.executeCommand(this.commandObjects.hget(key, field));
    }
    
    @Override
    public long hsetnx(final String key, final String field, final String value) {
        return this.executeCommand(this.commandObjects.hsetnx(key, field, value));
    }
    
    @Override
    public String hmset(final String key, final Map<String, String> hash) {
        return this.executeCommand(this.commandObjects.hmset(key, hash));
    }
    
    @Override
    public List<String> hmget(final String key, final String... fields) {
        return this.executeCommand(this.commandObjects.hmget(key, fields));
    }
    
    @Override
    public long hset(final byte[] key, final byte[] field, final byte[] value) {
        return this.executeCommand(this.commandObjects.hset(key, field, value));
    }
    
    @Override
    public long hset(final byte[] key, final Map<byte[], byte[]> hash) {
        return this.executeCommand(this.commandObjects.hset(key, hash));
    }
    
    @Override
    public byte[] hget(final byte[] key, final byte[] field) {
        return this.executeCommand(this.commandObjects.hget(key, field));
    }
    
    @Override
    public long hsetnx(final byte[] key, final byte[] field, final byte[] value) {
        return this.executeCommand(this.commandObjects.hsetnx(key, field, value));
    }
    
    @Override
    public String hmset(final byte[] key, final Map<byte[], byte[]> hash) {
        return this.executeCommand(this.commandObjects.hmset(key, hash));
    }
    
    @Override
    public List<byte[]> hmget(final byte[] key, final byte[]... fields) {
        return this.executeCommand(this.commandObjects.hmget(key, fields));
    }
    
    @Override
    public long hincrBy(final String key, final String field, final long value) {
        return this.executeCommand(this.commandObjects.hincrBy(key, field, value));
    }
    
    @Override
    public double hincrByFloat(final String key, final String field, final double value) {
        return this.executeCommand(this.commandObjects.hincrByFloat(key, field, value));
    }
    
    @Override
    public boolean hexists(final String key, final String field) {
        return this.executeCommand(this.commandObjects.hexists(key, field));
    }
    
    @Override
    public long hdel(final String key, final String... field) {
        return this.executeCommand(this.commandObjects.hdel(key, field));
    }
    
    @Override
    public long hlen(final String key) {
        return this.executeCommand(this.commandObjects.hlen(key));
    }
    
    @Override
    public long hincrBy(final byte[] key, final byte[] field, final long value) {
        return this.executeCommand(this.commandObjects.hincrBy(key, field, value));
    }
    
    @Override
    public double hincrByFloat(final byte[] key, final byte[] field, final double value) {
        return this.executeCommand(this.commandObjects.hincrByFloat(key, field, value));
    }
    
    @Override
    public boolean hexists(final byte[] key, final byte[] field) {
        return this.executeCommand(this.commandObjects.hexists(key, field));
    }
    
    @Override
    public long hdel(final byte[] key, final byte[]... field) {
        return this.executeCommand(this.commandObjects.hdel(key, field));
    }
    
    @Override
    public long hlen(final byte[] key) {
        return this.executeCommand(this.commandObjects.hlen(key));
    }
    
    @Override
    public Set<String> hkeys(final String key) {
        return this.executeCommand(this.commandObjects.hkeys(key));
    }
    
    @Override
    public List<String> hvals(final String key) {
        return this.executeCommand(this.commandObjects.hvals(key));
    }
    
    @Override
    public Map<String, String> hgetAll(final String key) {
        return this.executeCommand(this.commandObjects.hgetAll(key));
    }
    
    @Override
    public Set<byte[]> hkeys(final byte[] key) {
        return this.executeCommand(this.commandObjects.hkeys(key));
    }
    
    @Override
    public List<byte[]> hvals(final byte[] key) {
        return this.executeCommand(this.commandObjects.hvals(key));
    }
    
    @Override
    public Map<byte[], byte[]> hgetAll(final byte[] key) {
        return this.executeCommand(this.commandObjects.hgetAll(key));
    }
    
    @Override
    public String hrandfield(final String key) {
        return this.executeCommand(this.commandObjects.hrandfield(key));
    }
    
    @Override
    public List<String> hrandfield(final String key, final long count) {
        return this.executeCommand(this.commandObjects.hrandfield(key, count));
    }
    
    @Override
    public Map<String, String> hrandfieldWithValues(final String key, final long count) {
        return this.executeCommand(this.commandObjects.hrandfieldWithValues(key, count));
    }
    
    @Override
    public ScanResult<Map.Entry<String, String>> hscan(final String key, final String cursor, final ScanParams params) {
        return this.executeCommand(this.commandObjects.hscan(key, cursor, params));
    }
    
    @Override
    public long hstrlen(final String key, final String field) {
        return this.executeCommand(this.commandObjects.hstrlen(key, field));
    }
    
    @Override
    public byte[] hrandfield(final byte[] key) {
        return this.executeCommand(this.commandObjects.hrandfield(key));
    }
    
    @Override
    public List<byte[]> hrandfield(final byte[] key, final long count) {
        return this.executeCommand(this.commandObjects.hrandfield(key, count));
    }
    
    @Override
    public Map<byte[], byte[]> hrandfieldWithValues(final byte[] key, final long count) {
        return this.executeCommand(this.commandObjects.hrandfieldWithValues(key, count));
    }
    
    @Override
    public ScanResult<Map.Entry<byte[], byte[]>> hscan(final byte[] key, final byte[] cursor, final ScanParams params) {
        return this.executeCommand(this.commandObjects.hscan(key, cursor, params));
    }
    
    @Override
    public long hstrlen(final byte[] key, final byte[] field) {
        return this.executeCommand(this.commandObjects.hstrlen(key, field));
    }
    
    @Override
    public long sadd(final String key, final String... members) {
        return this.executeCommand(this.commandObjects.sadd(key, members));
    }
    
    @Override
    public Set<String> smembers(final String key) {
        return this.executeCommand(this.commandObjects.smembers(key));
    }
    
    @Override
    public long srem(final String key, final String... members) {
        return this.executeCommand(this.commandObjects.srem(key, members));
    }
    
    @Override
    public String spop(final String key) {
        return this.executeCommand(this.commandObjects.spop(key));
    }
    
    @Override
    public Set<String> spop(final String key, final long count) {
        return this.executeCommand(this.commandObjects.spop(key, count));
    }
    
    @Override
    public long scard(final String key) {
        return this.executeCommand(this.commandObjects.scard(key));
    }
    
    @Override
    public boolean sismember(final String key, final String member) {
        return this.executeCommand(this.commandObjects.sismember(key, member));
    }
    
    @Override
    public List<Boolean> smismember(final String key, final String... members) {
        return this.executeCommand(this.commandObjects.smismember(key, members));
    }
    
    @Override
    public long sadd(final byte[] key, final byte[]... members) {
        return this.executeCommand(this.commandObjects.sadd(key, members));
    }
    
    @Override
    public Set<byte[]> smembers(final byte[] key) {
        return this.executeCommand(this.commandObjects.smembers(key));
    }
    
    @Override
    public long srem(final byte[] key, final byte[]... members) {
        return this.executeCommand(this.commandObjects.srem(key, members));
    }
    
    @Override
    public byte[] spop(final byte[] key) {
        return this.executeCommand(this.commandObjects.spop(key));
    }
    
    @Override
    public Set<byte[]> spop(final byte[] key, final long count) {
        return this.executeCommand(this.commandObjects.spop(key, count));
    }
    
    @Override
    public long scard(final byte[] key) {
        return this.executeCommand(this.commandObjects.scard(key));
    }
    
    @Override
    public boolean sismember(final byte[] key, final byte[] member) {
        return this.executeCommand(this.commandObjects.sismember(key, member));
    }
    
    @Override
    public List<Boolean> smismember(final byte[] key, final byte[]... members) {
        return this.executeCommand(this.commandObjects.smismember(key, members));
    }
    
    @Override
    public String srandmember(final String key) {
        return this.executeCommand(this.commandObjects.srandmember(key));
    }
    
    @Override
    public List<String> srandmember(final String key, final int count) {
        return this.executeCommand(this.commandObjects.srandmember(key, count));
    }
    
    @Override
    public ScanResult<String> sscan(final String key, final String cursor, final ScanParams params) {
        return this.executeCommand(this.commandObjects.sscan(key, cursor, params));
    }
    
    @Override
    public byte[] srandmember(final byte[] key) {
        return this.executeCommand(this.commandObjects.srandmember(key));
    }
    
    @Override
    public List<byte[]> srandmember(final byte[] key, final int count) {
        return this.executeCommand(this.commandObjects.srandmember(key, count));
    }
    
    @Override
    public ScanResult<byte[]> sscan(final byte[] key, final byte[] cursor, final ScanParams params) {
        return this.executeCommand(this.commandObjects.sscan(key, cursor, params));
    }
    
    @Override
    public Set<String> sdiff(final String... keys) {
        return this.executeCommand(this.commandObjects.sdiff(keys));
    }
    
    @Override
    public long sdiffstore(final String dstkey, final String... keys) {
        return this.executeCommand(this.commandObjects.sdiffstore(dstkey, keys));
    }
    
    @Override
    public Set<String> sinter(final String... keys) {
        return this.executeCommand(this.commandObjects.sinter(keys));
    }
    
    @Override
    public long sinterstore(final String dstkey, final String... keys) {
        return this.executeCommand(this.commandObjects.sinterstore(dstkey, keys));
    }
    
    @Override
    public long sintercard(final String... keys) {
        return this.executeCommand(this.commandObjects.sintercard(keys));
    }
    
    @Override
    public long sintercard(final int limit, final String... keys) {
        return this.executeCommand(this.commandObjects.sintercard(limit, keys));
    }
    
    @Override
    public Set<String> sunion(final String... keys) {
        return this.executeCommand(this.commandObjects.sunion(keys));
    }
    
    @Override
    public long sunionstore(final String dstkey, final String... keys) {
        return this.executeCommand(this.commandObjects.sunionstore(dstkey, keys));
    }
    
    @Override
    public long smove(final String srckey, final String dstkey, final String member) {
        return this.executeCommand(this.commandObjects.smove(srckey, dstkey, member));
    }
    
    @Override
    public Set<byte[]> sdiff(final byte[]... keys) {
        return this.executeCommand(this.commandObjects.sdiff(keys));
    }
    
    @Override
    public long sdiffstore(final byte[] dstkey, final byte[]... keys) {
        return this.executeCommand(this.commandObjects.sdiffstore(dstkey, keys));
    }
    
    @Override
    public Set<byte[]> sinter(final byte[]... keys) {
        return this.executeCommand(this.commandObjects.sinter(keys));
    }
    
    @Override
    public long sinterstore(final byte[] dstkey, final byte[]... keys) {
        return this.executeCommand(this.commandObjects.sinterstore(dstkey, keys));
    }
    
    @Override
    public long sintercard(final byte[]... keys) {
        return this.executeCommand(this.commandObjects.sintercard(keys));
    }
    
    @Override
    public long sintercard(final int limit, final byte[]... keys) {
        return this.executeCommand(this.commandObjects.sintercard(limit, keys));
    }
    
    @Override
    public Set<byte[]> sunion(final byte[]... keys) {
        return this.executeCommand(this.commandObjects.sunion(keys));
    }
    
    @Override
    public long sunionstore(final byte[] dstkey, final byte[]... keys) {
        return this.executeCommand(this.commandObjects.sunionstore(dstkey, keys));
    }
    
    @Override
    public long smove(final byte[] srckey, final byte[] dstkey, final byte[] member) {
        return this.executeCommand(this.commandObjects.smove(srckey, dstkey, member));
    }
    
    @Override
    public long zadd(final String key, final double score, final String member) {
        return this.executeCommand(this.commandObjects.zadd(key, score, member));
    }
    
    @Override
    public long zadd(final String key, final double score, final String member, final ZAddParams params) {
        return this.executeCommand(this.commandObjects.zadd(key, score, member, params));
    }
    
    @Override
    public long zadd(final String key, final Map<String, Double> scoreMembers) {
        return this.executeCommand(this.commandObjects.zadd(key, scoreMembers));
    }
    
    @Override
    public long zadd(final String key, final Map<String, Double> scoreMembers, final ZAddParams params) {
        return this.executeCommand(this.commandObjects.zadd(key, scoreMembers, params));
    }
    
    @Override
    public Double zaddIncr(final String key, final double score, final String member, final ZAddParams params) {
        return this.executeCommand(this.commandObjects.zaddIncr(key, score, member, params));
    }
    
    @Override
    public long zadd(final byte[] key, final double score, final byte[] member) {
        return this.executeCommand(this.commandObjects.zadd(key, score, member));
    }
    
    @Override
    public long zadd(final byte[] key, final double score, final byte[] member, final ZAddParams params) {
        return this.executeCommand(this.commandObjects.zadd(key, score, member, params));
    }
    
    @Override
    public long zadd(final byte[] key, final Map<byte[], Double> scoreMembers) {
        return this.executeCommand(this.commandObjects.zadd(key, scoreMembers));
    }
    
    @Override
    public long zadd(final byte[] key, final Map<byte[], Double> scoreMembers, final ZAddParams params) {
        return this.executeCommand(this.commandObjects.zadd(key, scoreMembers, params));
    }
    
    @Override
    public Double zaddIncr(final byte[] key, final double score, final byte[] member, final ZAddParams params) {
        return this.executeCommand(this.commandObjects.zaddIncr(key, score, member, params));
    }
    
    @Override
    public long zrem(final String key, final String... members) {
        return this.executeCommand(this.commandObjects.zrem(key, members));
    }
    
    @Override
    public double zincrby(final String key, final double increment, final String member) {
        return this.executeCommand(this.commandObjects.zincrby(key, increment, member));
    }
    
    @Override
    public Double zincrby(final String key, final double increment, final String member, final ZIncrByParams params) {
        return this.executeCommand(this.commandObjects.zincrby(key, increment, member, params));
    }
    
    @Override
    public Long zrank(final String key, final String member) {
        return this.executeCommand(this.commandObjects.zrank(key, member));
    }
    
    @Override
    public Long zrevrank(final String key, final String member) {
        return this.executeCommand(this.commandObjects.zrevrank(key, member));
    }
    
    @Override
    public long zrem(final byte[] key, final byte[]... members) {
        return this.executeCommand(this.commandObjects.zrem(key, members));
    }
    
    @Override
    public double zincrby(final byte[] key, final double increment, final byte[] member) {
        return this.executeCommand(this.commandObjects.zincrby(key, increment, member));
    }
    
    @Override
    public Double zincrby(final byte[] key, final double increment, final byte[] member, final ZIncrByParams params) {
        return this.executeCommand(this.commandObjects.zincrby(key, increment, member, params));
    }
    
    @Override
    public Long zrank(final byte[] key, final byte[] member) {
        return this.executeCommand(this.commandObjects.zrank(key, member));
    }
    
    @Override
    public Long zrevrank(final byte[] key, final byte[] member) {
        return this.executeCommand(this.commandObjects.zrevrank(key, member));
    }
    
    @Override
    public String zrandmember(final String key) {
        return this.executeCommand(this.commandObjects.zrandmember(key));
    }
    
    @Override
    public List<String> zrandmember(final String key, final long count) {
        return this.executeCommand(this.commandObjects.zrandmember(key, count));
    }
    
    @Override
    public List<Tuple> zrandmemberWithScores(final String key, final long count) {
        return this.executeCommand(this.commandObjects.zrandmemberWithScores(key, count));
    }
    
    @Override
    public long zcard(final String key) {
        return this.executeCommand(this.commandObjects.zcard(key));
    }
    
    @Override
    public Double zscore(final String key, final String member) {
        return this.executeCommand(this.commandObjects.zscore(key, member));
    }
    
    @Override
    public List<Double> zmscore(final String key, final String... members) {
        return this.executeCommand(this.commandObjects.zmscore(key, members));
    }
    
    @Override
    public byte[] zrandmember(final byte[] key) {
        return this.executeCommand(this.commandObjects.zrandmember(key));
    }
    
    @Override
    public List<byte[]> zrandmember(final byte[] key, final long count) {
        return this.executeCommand(this.commandObjects.zrandmember(key, count));
    }
    
    @Override
    public List<Tuple> zrandmemberWithScores(final byte[] key, final long count) {
        return this.executeCommand(this.commandObjects.zrandmemberWithScores(key, count));
    }
    
    @Override
    public long zcard(final byte[] key) {
        return this.executeCommand(this.commandObjects.zcard(key));
    }
    
    @Override
    public Double zscore(final byte[] key, final byte[] member) {
        return this.executeCommand(this.commandObjects.zscore(key, member));
    }
    
    @Override
    public List<Double> zmscore(final byte[] key, final byte[]... members) {
        return this.executeCommand(this.commandObjects.zmscore(key, members));
    }
    
    @Override
    public Tuple zpopmax(final String key) {
        return this.executeCommand(this.commandObjects.zpopmax(key));
    }
    
    @Override
    public List<Tuple> zpopmax(final String key, final int count) {
        return this.executeCommand(this.commandObjects.zpopmax(key, count));
    }
    
    @Override
    public Tuple zpopmin(final String key) {
        return this.executeCommand(this.commandObjects.zpopmin(key));
    }
    
    @Override
    public List<Tuple> zpopmin(final String key, final int count) {
        return this.executeCommand(this.commandObjects.zpopmin(key, count));
    }
    
    @Override
    public long zcount(final String key, final double min, final double max) {
        return this.executeCommand(this.commandObjects.zcount(key, min, max));
    }
    
    @Override
    public long zcount(final String key, final String min, final String max) {
        return this.executeCommand(this.commandObjects.zcount(key, min, max));
    }
    
    @Override
    public Tuple zpopmax(final byte[] key) {
        return this.executeCommand(this.commandObjects.zpopmax(key));
    }
    
    @Override
    public List<Tuple> zpopmax(final byte[] key, final int count) {
        return this.executeCommand(this.commandObjects.zpopmax(key, count));
    }
    
    @Override
    public Tuple zpopmin(final byte[] key) {
        return this.executeCommand(this.commandObjects.zpopmin(key));
    }
    
    @Override
    public List<Tuple> zpopmin(final byte[] key, final int count) {
        return this.executeCommand(this.commandObjects.zpopmin(key, count));
    }
    
    @Override
    public long zcount(final byte[] key, final double min, final double max) {
        return this.executeCommand(this.commandObjects.zcount(key, min, max));
    }
    
    @Override
    public long zcount(final byte[] key, final byte[] min, final byte[] max) {
        return this.executeCommand(this.commandObjects.zcount(key, min, max));
    }
    
    @Override
    public List<String> zrange(final String key, final long start, final long stop) {
        return this.executeCommand(this.commandObjects.zrange(key, start, stop));
    }
    
    @Override
    public List<String> zrevrange(final String key, final long start, final long stop) {
        return this.executeCommand(this.commandObjects.zrevrange(key, start, stop));
    }
    
    @Override
    public List<Tuple> zrangeWithScores(final String key, final long start, final long stop) {
        return this.executeCommand(this.commandObjects.zrangeWithScores(key, start, stop));
    }
    
    @Override
    public List<Tuple> zrevrangeWithScores(final String key, final long start, final long stop) {
        return this.executeCommand(this.commandObjects.zrevrangeWithScores(key, start, stop));
    }
    
    @Override
    public List<String> zrange(final String key, final ZRangeParams zRangeParams) {
        return this.executeCommand(this.commandObjects.zrange(key, zRangeParams));
    }
    
    @Override
    public List<Tuple> zrangeWithScores(final String key, final ZRangeParams zRangeParams) {
        return this.executeCommand(this.commandObjects.zrangeWithScores(key, zRangeParams));
    }
    
    @Override
    public long zrangestore(final String dest, final String src, final ZRangeParams zRangeParams) {
        return this.executeCommand(this.commandObjects.zrangestore(dest, src, zRangeParams));
    }
    
    @Override
    public List<String> zrangeByScore(final String key, final double min, final double max) {
        return this.executeCommand(this.commandObjects.zrangeByScore(key, min, max));
    }
    
    @Override
    public List<String> zrangeByScore(final String key, final String min, final String max) {
        return this.executeCommand(this.commandObjects.zrangeByScore(key, min, max));
    }
    
    @Override
    public List<String> zrevrangeByScore(final String key, final double max, final double min) {
        return this.executeCommand(this.commandObjects.zrevrangeByScore(key, max, min));
    }
    
    @Override
    public List<String> zrangeByScore(final String key, final double min, final double max, final int offset, final int count) {
        return this.executeCommand(this.commandObjects.zrangeByScore(key, min, max, offset, count));
    }
    
    @Override
    public List<String> zrevrangeByScore(final String key, final String max, final String min) {
        return this.executeCommand(this.commandObjects.zrevrangeByScore(key, max, min));
    }
    
    @Override
    public List<String> zrangeByScore(final String key, final String min, final String max, final int offset, final int count) {
        return this.executeCommand(this.commandObjects.zrangeByScore(key, min, max, offset, count));
    }
    
    @Override
    public List<String> zrevrangeByScore(final String key, final double max, final double min, final int offset, final int count) {
        return this.executeCommand(this.commandObjects.zrevrangeByScore(key, max, min, offset, count));
    }
    
    @Override
    public List<Tuple> zrangeByScoreWithScores(final String key, final double min, final double max) {
        return this.executeCommand(this.commandObjects.zrangeByScoreWithScores(key, min, max));
    }
    
    @Override
    public List<Tuple> zrevrangeByScoreWithScores(final String key, final double max, final double min) {
        return this.executeCommand(this.commandObjects.zrevrangeByScoreWithScores(key, max, min));
    }
    
    @Override
    public List<Tuple> zrangeByScoreWithScores(final String key, final double min, final double max, final int offset, final int count) {
        return this.executeCommand(this.commandObjects.zrangeByScoreWithScores(key, min, max, offset, count));
    }
    
    @Override
    public List<String> zrevrangeByScore(final String key, final String max, final String min, final int offset, final int count) {
        return this.executeCommand(this.commandObjects.zrevrangeByScore(key, max, min, offset, count));
    }
    
    @Override
    public List<Tuple> zrangeByScoreWithScores(final String key, final String min, final String max) {
        return this.executeCommand(this.commandObjects.zrangeByScoreWithScores(key, min, max));
    }
    
    @Override
    public List<Tuple> zrevrangeByScoreWithScores(final String key, final String max, final String min) {
        return this.executeCommand(this.commandObjects.zrevrangeByScoreWithScores(key, max, min));
    }
    
    @Override
    public List<Tuple> zrangeByScoreWithScores(final String key, final String min, final String max, final int offset, final int count) {
        return this.executeCommand(this.commandObjects.zrangeByScoreWithScores(key, min, max, offset, count));
    }
    
    @Override
    public List<Tuple> zrevrangeByScoreWithScores(final String key, final double max, final double min, final int offset, final int count) {
        return this.executeCommand(this.commandObjects.zrevrangeByScoreWithScores(key, max, min, offset, count));
    }
    
    @Override
    public List<Tuple> zrevrangeByScoreWithScores(final String key, final String max, final String min, final int offset, final int count) {
        return this.executeCommand(this.commandObjects.zrevrangeByScoreWithScores(key, max, min, offset, count));
    }
    
    @Override
    public List<byte[]> zrange(final byte[] key, final long start, final long stop) {
        return this.executeCommand(this.commandObjects.zrange(key, start, stop));
    }
    
    @Override
    public List<byte[]> zrevrange(final byte[] key, final long start, final long stop) {
        return this.executeCommand(this.commandObjects.zrevrange(key, start, stop));
    }
    
    @Override
    public List<Tuple> zrangeWithScores(final byte[] key, final long start, final long stop) {
        return this.executeCommand(this.commandObjects.zrangeWithScores(key, start, stop));
    }
    
    @Override
    public List<Tuple> zrevrangeWithScores(final byte[] key, final long start, final long stop) {
        return this.executeCommand(this.commandObjects.zrevrangeWithScores(key, start, stop));
    }
    
    @Override
    public List<byte[]> zrange(final byte[] key, final ZRangeParams zRangeParams) {
        return this.executeCommand(this.commandObjects.zrange(key, zRangeParams));
    }
    
    @Override
    public List<Tuple> zrangeWithScores(final byte[] key, final ZRangeParams zRangeParams) {
        return this.executeCommand(this.commandObjects.zrangeWithScores(key, zRangeParams));
    }
    
    @Override
    public long zrangestore(final byte[] dest, final byte[] src, final ZRangeParams zRangeParams) {
        return this.executeCommand(this.commandObjects.zrangestore(dest, src, zRangeParams));
    }
    
    @Override
    public List<byte[]> zrangeByScore(final byte[] key, final double min, final double max) {
        return this.executeCommand(this.commandObjects.zrangeByScore(key, min, max));
    }
    
    @Override
    public List<byte[]> zrangeByScore(final byte[] key, final byte[] min, final byte[] max) {
        return this.executeCommand(this.commandObjects.zrangeByScore(key, min, max));
    }
    
    @Override
    public List<byte[]> zrevrangeByScore(final byte[] key, final double max, final double min) {
        return this.executeCommand(this.commandObjects.zrevrangeByScore(key, max, min));
    }
    
    @Override
    public List<byte[]> zrangeByScore(final byte[] key, final double min, final double max, final int offset, final int count) {
        return this.executeCommand(this.commandObjects.zrangeByScore(key, min, max, offset, count));
    }
    
    @Override
    public List<byte[]> zrevrangeByScore(final byte[] key, final byte[] max, final byte[] min) {
        return this.executeCommand(this.commandObjects.zrevrangeByScore(key, max, min));
    }
    
    @Override
    public List<byte[]> zrangeByScore(final byte[] key, final byte[] min, final byte[] max, final int offset, final int count) {
        return this.executeCommand(this.commandObjects.zrangeByScore(key, min, max, offset, count));
    }
    
    @Override
    public List<byte[]> zrevrangeByScore(final byte[] key, final double max, final double min, final int offset, final int count) {
        return this.executeCommand(this.commandObjects.zrevrangeByScore(key, max, min, offset, count));
    }
    
    @Override
    public List<Tuple> zrangeByScoreWithScores(final byte[] key, final double min, final double max) {
        return this.executeCommand(this.commandObjects.zrangeByScoreWithScores(key, min, max));
    }
    
    @Override
    public List<Tuple> zrevrangeByScoreWithScores(final byte[] key, final double max, final double min) {
        return this.executeCommand(this.commandObjects.zrevrangeByScoreWithScores(key, max, min));
    }
    
    @Override
    public List<Tuple> zrangeByScoreWithScores(final byte[] key, final double min, final double max, final int offset, final int count) {
        return this.executeCommand(this.commandObjects.zrangeByScoreWithScores(key, min, max, offset, count));
    }
    
    @Override
    public List<byte[]> zrevrangeByScore(final byte[] key, final byte[] max, final byte[] min, final int offset, final int count) {
        return this.executeCommand(this.commandObjects.zrevrangeByScore(key, max, min, offset, count));
    }
    
    @Override
    public List<Tuple> zrangeByScoreWithScores(final byte[] key, final byte[] min, final byte[] max) {
        return this.executeCommand(this.commandObjects.zrangeByScoreWithScores(key, min, max));
    }
    
    @Override
    public List<Tuple> zrevrangeByScoreWithScores(final byte[] key, final byte[] max, final byte[] min) {
        return this.executeCommand(this.commandObjects.zrevrangeByScoreWithScores(key, max, min));
    }
    
    @Override
    public List<Tuple> zrangeByScoreWithScores(final byte[] key, final byte[] min, final byte[] max, final int offset, final int count) {
        return this.executeCommand(this.commandObjects.zrangeByScoreWithScores(key, min, max, offset, count));
    }
    
    @Override
    public List<Tuple> zrevrangeByScoreWithScores(final byte[] key, final double max, final double min, final int offset, final int count) {
        return this.executeCommand(this.commandObjects.zrevrangeByScoreWithScores(key, max, min, offset, count));
    }
    
    @Override
    public List<Tuple> zrevrangeByScoreWithScores(final byte[] key, final byte[] max, final byte[] min, final int offset, final int count) {
        return this.executeCommand(this.commandObjects.zrevrangeByScoreWithScores(key, max, min, offset, count));
    }
    
    @Override
    public long zremrangeByRank(final String key, final long start, final long stop) {
        return this.executeCommand(this.commandObjects.zremrangeByRank(key, start, stop));
    }
    
    @Override
    public long zremrangeByScore(final String key, final double min, final double max) {
        return this.executeCommand(this.commandObjects.zremrangeByScore(key, min, max));
    }
    
    @Override
    public long zremrangeByScore(final String key, final String min, final String max) {
        return this.executeCommand(this.commandObjects.zremrangeByScore(key, min, max));
    }
    
    @Override
    public long zremrangeByRank(final byte[] key, final long start, final long stop) {
        return this.executeCommand(this.commandObjects.zremrangeByRank(key, start, stop));
    }
    
    @Override
    public long zremrangeByScore(final byte[] key, final double min, final double max) {
        return this.executeCommand(this.commandObjects.zremrangeByScore(key, min, max));
    }
    
    @Override
    public long zremrangeByScore(final byte[] key, final byte[] min, final byte[] max) {
        return this.executeCommand(this.commandObjects.zremrangeByScore(key, min, max));
    }
    
    @Override
    public long zlexcount(final String key, final String min, final String max) {
        return this.executeCommand(this.commandObjects.zlexcount(key, min, max));
    }
    
    @Override
    public List<String> zrangeByLex(final String key, final String min, final String max) {
        return this.executeCommand(this.commandObjects.zrangeByLex(key, min, max));
    }
    
    @Override
    public List<String> zrangeByLex(final String key, final String min, final String max, final int offset, final int count) {
        return this.executeCommand(this.commandObjects.zrangeByLex(key, min, max, offset, count));
    }
    
    @Override
    public List<String> zrevrangeByLex(final String key, final String max, final String min) {
        return this.executeCommand(this.commandObjects.zrevrangeByLex(key, max, min));
    }
    
    @Override
    public List<String> zrevrangeByLex(final String key, final String max, final String min, final int offset, final int count) {
        return this.executeCommand(this.commandObjects.zrevrangeByLex(key, max, min, offset, count));
    }
    
    @Override
    public long zremrangeByLex(final String key, final String min, final String max) {
        return this.executeCommand(this.commandObjects.zremrangeByLex(key, min, max));
    }
    
    @Override
    public long zlexcount(final byte[] key, final byte[] min, final byte[] max) {
        return this.executeCommand(this.commandObjects.zlexcount(key, min, max));
    }
    
    @Override
    public List<byte[]> zrangeByLex(final byte[] key, final byte[] min, final byte[] max) {
        return this.executeCommand(this.commandObjects.zrangeByLex(key, min, max));
    }
    
    @Override
    public List<byte[]> zrangeByLex(final byte[] key, final byte[] min, final byte[] max, final int offset, final int count) {
        return this.executeCommand(this.commandObjects.zrangeByLex(key, min, max, offset, count));
    }
    
    @Override
    public List<byte[]> zrevrangeByLex(final byte[] key, final byte[] max, final byte[] min) {
        return this.executeCommand(this.commandObjects.zrevrangeByLex(key, max, min));
    }
    
    @Override
    public List<byte[]> zrevrangeByLex(final byte[] key, final byte[] max, final byte[] min, final int offset, final int count) {
        return this.executeCommand(this.commandObjects.zrevrangeByLex(key, max, min, offset, count));
    }
    
    @Override
    public long zremrangeByLex(final byte[] key, final byte[] min, final byte[] max) {
        return this.executeCommand(this.commandObjects.zremrangeByLex(key, min, max));
    }
    
    @Override
    public ScanResult<Tuple> zscan(final String key, final String cursor, final ScanParams params) {
        return this.executeCommand(this.commandObjects.zscan(key, cursor, params));
    }
    
    @Override
    public ScanResult<Tuple> zscan(final byte[] key, final byte[] cursor, final ScanParams params) {
        return this.executeCommand(this.commandObjects.zscan(key, cursor, params));
    }
    
    @Override
    public KeyedZSetElement bzpopmax(final double timeout, final String... keys) {
        return this.executeCommand(this.commandObjects.bzpopmax(timeout, keys));
    }
    
    @Override
    public KeyedZSetElement bzpopmin(final double timeout, final String... keys) {
        return this.executeCommand(this.commandObjects.bzpopmin(timeout, keys));
    }
    
    @Override
    public List<byte[]> bzpopmax(final double timeout, final byte[]... keys) {
        return this.executeCommand(this.commandObjects.bzpopmax(timeout, keys));
    }
    
    @Override
    public List<byte[]> bzpopmin(final double timeout, final byte[]... keys) {
        return this.executeCommand(this.commandObjects.bzpopmin(timeout, keys));
    }
    
    @Override
    public Set<String> zdiff(final String... keys) {
        return this.executeCommand(this.commandObjects.zdiff(keys));
    }
    
    @Override
    public Set<Tuple> zdiffWithScores(final String... keys) {
        return this.executeCommand(this.commandObjects.zdiffWithScores(keys));
    }
    
    @Override
    public long zdiffStore(final String dstkey, final String... keys) {
        return this.executeCommand(this.commandObjects.zdiffStore(dstkey, keys));
    }
    
    @Override
    public Set<byte[]> zdiff(final byte[]... keys) {
        return this.executeCommand(this.commandObjects.zdiff(keys));
    }
    
    @Override
    public Set<Tuple> zdiffWithScores(final byte[]... keys) {
        return this.executeCommand(this.commandObjects.zdiffWithScores(keys));
    }
    
    @Override
    public long zdiffStore(final byte[] dstkey, final byte[]... keys) {
        return this.executeCommand(this.commandObjects.zdiffStore(dstkey, keys));
    }
    
    @Override
    public long zinterstore(final String dstkey, final String... sets) {
        return this.executeCommand(this.commandObjects.zinterstore(dstkey, sets));
    }
    
    @Override
    public long zinterstore(final String dstkey, final ZParams params, final String... sets) {
        return this.executeCommand(this.commandObjects.zinterstore(dstkey, params, sets));
    }
    
    @Override
    public Set<String> zinter(final ZParams params, final String... keys) {
        return this.executeCommand(this.commandObjects.zinter(params, keys));
    }
    
    @Override
    public Set<Tuple> zinterWithScores(final ZParams params, final String... keys) {
        return this.executeCommand(this.commandObjects.zinterWithScores(params, keys));
    }
    
    @Override
    public long zinterstore(final byte[] dstkey, final byte[]... sets) {
        return this.executeCommand(this.commandObjects.zinterstore(dstkey, sets));
    }
    
    @Override
    public long zinterstore(final byte[] dstkey, final ZParams params, final byte[]... sets) {
        return this.executeCommand(this.commandObjects.zinterstore(dstkey, params, sets));
    }
    
    @Override
    public long zintercard(final byte[]... keys) {
        return this.executeCommand(this.commandObjects.zintercard(keys));
    }
    
    @Override
    public long zintercard(final long limit, final byte[]... keys) {
        return this.executeCommand(this.commandObjects.zintercard(limit, keys));
    }
    
    @Override
    public long zintercard(final String... keys) {
        return this.executeCommand(this.commandObjects.zintercard(keys));
    }
    
    @Override
    public long zintercard(final long limit, final String... keys) {
        return this.executeCommand(this.commandObjects.zintercard(limit, keys));
    }
    
    @Override
    public Set<byte[]> zinter(final ZParams params, final byte[]... keys) {
        return this.executeCommand(this.commandObjects.zinter(params, keys));
    }
    
    @Override
    public Set<Tuple> zinterWithScores(final ZParams params, final byte[]... keys) {
        return this.executeCommand(this.commandObjects.zinterWithScores(params, keys));
    }
    
    @Override
    public Set<String> zunion(final ZParams params, final String... keys) {
        return this.executeCommand(this.commandObjects.zunion(params, keys));
    }
    
    @Override
    public Set<Tuple> zunionWithScores(final ZParams params, final String... keys) {
        return this.executeCommand(this.commandObjects.zunionWithScores(params, keys));
    }
    
    @Override
    public long zunionstore(final String dstkey, final String... sets) {
        return this.executeCommand(this.commandObjects.zunionstore(dstkey, sets));
    }
    
    @Override
    public long zunionstore(final String dstkey, final ZParams params, final String... sets) {
        return this.executeCommand(this.commandObjects.zunionstore(dstkey, params, sets));
    }
    
    @Override
    public Set<byte[]> zunion(final ZParams params, final byte[]... keys) {
        return this.executeCommand(this.commandObjects.zunion(params, keys));
    }
    
    @Override
    public Set<Tuple> zunionWithScores(final ZParams params, final byte[]... keys) {
        return this.executeCommand(this.commandObjects.zunionWithScores(params, keys));
    }
    
    @Override
    public long zunionstore(final byte[] dstkey, final byte[]... sets) {
        return this.executeCommand(this.commandObjects.zunionstore(dstkey, sets));
    }
    
    @Override
    public long zunionstore(final byte[] dstkey, final ZParams params, final byte[]... sets) {
        return this.executeCommand(this.commandObjects.zunionstore(dstkey, params, sets));
    }
    
    @Override
    public KeyValue<String, List<Tuple>> zmpop(final SortedSetOption option, final String... keys) {
        return this.executeCommand(this.commandObjects.zmpop(option, keys));
    }
    
    @Override
    public KeyValue<String, List<Tuple>> zmpop(final SortedSetOption option, final int count, final String... keys) {
        return this.executeCommand(this.commandObjects.zmpop(option, count, keys));
    }
    
    @Override
    public KeyValue<String, List<Tuple>> bzmpop(final long timeout, final SortedSetOption option, final String... keys) {
        return this.executeCommand(this.commandObjects.bzmpop(timeout, option, keys));
    }
    
    @Override
    public KeyValue<String, List<Tuple>> bzmpop(final long timeout, final SortedSetOption option, final int count, final String... keys) {
        return this.executeCommand(this.commandObjects.bzmpop(timeout, option, count, keys));
    }
    
    @Override
    public KeyValue<byte[], List<Tuple>> zmpop(final SortedSetOption option, final byte[]... keys) {
        return this.executeCommand(this.commandObjects.zmpop(option, keys));
    }
    
    @Override
    public KeyValue<byte[], List<Tuple>> zmpop(final SortedSetOption option, final int count, final byte[]... keys) {
        return this.executeCommand(this.commandObjects.zmpop(option, count, keys));
    }
    
    @Override
    public KeyValue<byte[], List<Tuple>> bzmpop(final long timeout, final SortedSetOption option, final byte[]... keys) {
        return this.executeCommand(this.commandObjects.bzmpop(timeout, option, keys));
    }
    
    @Override
    public KeyValue<byte[], List<Tuple>> bzmpop(final long timeout, final SortedSetOption option, final int count, final byte[]... keys) {
        return this.executeCommand(this.commandObjects.bzmpop(timeout, option, count, keys));
    }
    
    @Override
    public long geoadd(final String key, final double longitude, final double latitude, final String member) {
        return this.executeCommand(this.commandObjects.geoadd(key, longitude, latitude, member));
    }
    
    @Override
    public long geoadd(final String key, final Map<String, GeoCoordinate> memberCoordinateMap) {
        return this.executeCommand(this.commandObjects.geoadd(key, memberCoordinateMap));
    }
    
    @Override
    public long geoadd(final String key, final GeoAddParams params, final Map<String, GeoCoordinate> memberCoordinateMap) {
        return this.executeCommand(this.commandObjects.geoadd(key, params, memberCoordinateMap));
    }
    
    @Override
    public Double geodist(final String key, final String member1, final String member2) {
        return this.executeCommand(this.commandObjects.geodist(key, member1, member2));
    }
    
    @Override
    public Double geodist(final String key, final String member1, final String member2, final GeoUnit unit) {
        return this.executeCommand(this.commandObjects.geodist(key, member1, member2, unit));
    }
    
    @Override
    public List<String> geohash(final String key, final String... members) {
        return this.executeCommand(this.commandObjects.geohash(key, members));
    }
    
    @Override
    public List<GeoCoordinate> geopos(final String key, final String... members) {
        return this.executeCommand(this.commandObjects.geopos(key, members));
    }
    
    @Override
    public long geoadd(final byte[] key, final double longitude, final double latitude, final byte[] member) {
        return this.executeCommand(this.commandObjects.geoadd(key, longitude, latitude, member));
    }
    
    @Override
    public long geoadd(final byte[] key, final Map<byte[], GeoCoordinate> memberCoordinateMap) {
        return this.executeCommand(this.commandObjects.geoadd(key, memberCoordinateMap));
    }
    
    @Override
    public long geoadd(final byte[] key, final GeoAddParams params, final Map<byte[], GeoCoordinate> memberCoordinateMap) {
        return this.executeCommand(this.commandObjects.geoadd(key, params, memberCoordinateMap));
    }
    
    @Override
    public Double geodist(final byte[] key, final byte[] member1, final byte[] member2) {
        return this.executeCommand(this.commandObjects.geodist(key, member1, member2));
    }
    
    @Override
    public Double geodist(final byte[] key, final byte[] member1, final byte[] member2, final GeoUnit unit) {
        return this.executeCommand(this.commandObjects.geodist(key, member1, member2, unit));
    }
    
    @Override
    public List<byte[]> geohash(final byte[] key, final byte[]... members) {
        return this.executeCommand(this.commandObjects.geohash(key, members));
    }
    
    @Override
    public List<GeoCoordinate> geopos(final byte[] key, final byte[]... members) {
        return this.executeCommand(this.commandObjects.geopos(key, members));
    }
    
    @Override
    public List<GeoRadiusResponse> georadius(final String key, final double longitude, final double latitude, final double radius, final GeoUnit unit) {
        return this.executeCommand(this.commandObjects.georadius(key, longitude, latitude, radius, unit));
    }
    
    @Override
    public List<GeoRadiusResponse> georadiusReadonly(final String key, final double longitude, final double latitude, final double radius, final GeoUnit unit) {
        return this.executeCommand(this.commandObjects.georadiusReadonly(key, longitude, latitude, radius, unit));
    }
    
    @Override
    public List<GeoRadiusResponse> georadius(final String key, final double longitude, final double latitude, final double radius, final GeoUnit unit, final GeoRadiusParam param) {
        return this.executeCommand(this.commandObjects.georadius(key, longitude, latitude, radius, unit, param));
    }
    
    @Override
    public List<GeoRadiusResponse> georadiusReadonly(final String key, final double longitude, final double latitude, final double radius, final GeoUnit unit, final GeoRadiusParam param) {
        return this.executeCommand(this.commandObjects.georadiusReadonly(key, longitude, latitude, radius, unit, param));
    }
    
    @Override
    public List<GeoRadiusResponse> georadiusByMember(final String key, final String member, final double radius, final GeoUnit unit) {
        return this.executeCommand(this.commandObjects.georadiusByMember(key, member, radius, unit));
    }
    
    @Override
    public List<GeoRadiusResponse> georadiusByMemberReadonly(final String key, final String member, final double radius, final GeoUnit unit) {
        return this.executeCommand(this.commandObjects.georadiusByMemberReadonly(key, member, radius, unit));
    }
    
    @Override
    public List<GeoRadiusResponse> georadiusByMember(final String key, final String member, final double radius, final GeoUnit unit, final GeoRadiusParam param) {
        return this.executeCommand(this.commandObjects.georadiusByMember(key, member, radius, unit, param));
    }
    
    @Override
    public List<GeoRadiusResponse> georadiusByMemberReadonly(final String key, final String member, final double radius, final GeoUnit unit, final GeoRadiusParam param) {
        return this.executeCommand(this.commandObjects.georadiusByMemberReadonly(key, member, radius, unit, param));
    }
    
    @Override
    public long georadiusStore(final String key, final double longitude, final double latitude, final double radius, final GeoUnit unit, final GeoRadiusParam param, final GeoRadiusStoreParam storeParam) {
        return this.executeCommand(this.commandObjects.georadiusStore(key, longitude, latitude, radius, unit, param, storeParam));
    }
    
    @Override
    public long georadiusByMemberStore(final String key, final String member, final double radius, final GeoUnit unit, final GeoRadiusParam param, final GeoRadiusStoreParam storeParam) {
        return this.executeCommand(this.commandObjects.georadiusByMemberStore(key, member, radius, unit, param, storeParam));
    }
    
    @Override
    public List<GeoRadiusResponse> geosearch(final String key, final String member, final double radius, final GeoUnit unit) {
        return this.executeCommand(this.commandObjects.geosearch(key, member, radius, unit));
    }
    
    @Override
    public List<GeoRadiusResponse> geosearch(final String key, final GeoCoordinate coord, final double radius, final GeoUnit unit) {
        return this.executeCommand(this.commandObjects.geosearch(key, coord, radius, unit));
    }
    
    @Override
    public List<GeoRadiusResponse> geosearch(final String key, final String member, final double width, final double height, final GeoUnit unit) {
        return this.executeCommand(this.commandObjects.geosearch(key, member, width, height, unit));
    }
    
    @Override
    public List<GeoRadiusResponse> geosearch(final String key, final GeoCoordinate coord, final double width, final double height, final GeoUnit unit) {
        return this.executeCommand(this.commandObjects.geosearch(key, coord, width, height, unit));
    }
    
    @Override
    public List<GeoRadiusResponse> geosearch(final String key, final GeoSearchParam params) {
        return this.executeCommand(this.commandObjects.geosearch(key, params));
    }
    
    @Override
    public long geosearchStore(final String dest, final String src, final String member, final double radius, final GeoUnit unit) {
        return this.executeCommand(this.commandObjects.geosearchStore(dest, src, member, radius, unit));
    }
    
    @Override
    public long geosearchStore(final String dest, final String src, final GeoCoordinate coord, final double radius, final GeoUnit unit) {
        return this.executeCommand(this.commandObjects.geosearchStore(dest, src, coord, radius, unit));
    }
    
    @Override
    public long geosearchStore(final String dest, final String src, final String member, final double width, final double height, final GeoUnit unit) {
        return this.executeCommand(this.commandObjects.geosearchStore(dest, src, member, width, height, unit));
    }
    
    @Override
    public long geosearchStore(final String dest, final String src, final GeoCoordinate coord, final double width, final double height, final GeoUnit unit) {
        return this.executeCommand(this.commandObjects.geosearchStore(dest, src, coord, width, height, unit));
    }
    
    @Override
    public long geosearchStore(final String dest, final String src, final GeoSearchParam params) {
        return this.executeCommand(this.commandObjects.geosearchStore(dest, src, params));
    }
    
    @Override
    public long geosearchStoreStoreDist(final String dest, final String src, final GeoSearchParam params) {
        return this.executeCommand(this.commandObjects.geosearchStoreStoreDist(dest, src, params));
    }
    
    @Override
    public List<GeoRadiusResponse> georadius(final byte[] key, final double longitude, final double latitude, final double radius, final GeoUnit unit) {
        return this.executeCommand(this.commandObjects.georadius(key, longitude, latitude, radius, unit));
    }
    
    @Override
    public List<GeoRadiusResponse> georadiusReadonly(final byte[] key, final double longitude, final double latitude, final double radius, final GeoUnit unit) {
        return this.executeCommand(this.commandObjects.georadiusReadonly(key, longitude, latitude, radius, unit));
    }
    
    @Override
    public List<GeoRadiusResponse> georadius(final byte[] key, final double longitude, final double latitude, final double radius, final GeoUnit unit, final GeoRadiusParam param) {
        return this.executeCommand(this.commandObjects.georadius(key, longitude, latitude, radius, unit, param));
    }
    
    @Override
    public List<GeoRadiusResponse> georadiusReadonly(final byte[] key, final double longitude, final double latitude, final double radius, final GeoUnit unit, final GeoRadiusParam param) {
        return this.executeCommand(this.commandObjects.georadiusReadonly(key, longitude, latitude, radius, unit, param));
    }
    
    @Override
    public List<GeoRadiusResponse> georadiusByMember(final byte[] key, final byte[] member, final double radius, final GeoUnit unit) {
        return this.executeCommand(this.commandObjects.georadiusByMember(key, member, radius, unit));
    }
    
    @Override
    public List<GeoRadiusResponse> georadiusByMemberReadonly(final byte[] key, final byte[] member, final double radius, final GeoUnit unit) {
        return this.executeCommand(this.commandObjects.georadiusByMemberReadonly(key, member, radius, unit));
    }
    
    @Override
    public List<GeoRadiusResponse> georadiusByMember(final byte[] key, final byte[] member, final double radius, final GeoUnit unit, final GeoRadiusParam param) {
        return this.executeCommand(this.commandObjects.georadiusByMember(key, member, radius, unit, param));
    }
    
    @Override
    public List<GeoRadiusResponse> georadiusByMemberReadonly(final byte[] key, final byte[] member, final double radius, final GeoUnit unit, final GeoRadiusParam param) {
        return this.executeCommand(this.commandObjects.georadiusByMemberReadonly(key, member, radius, unit, param));
    }
    
    @Override
    public long georadiusStore(final byte[] key, final double longitude, final double latitude, final double radius, final GeoUnit unit, final GeoRadiusParam param, final GeoRadiusStoreParam storeParam) {
        return this.executeCommand(this.commandObjects.georadiusStore(key, longitude, latitude, radius, unit, param, storeParam));
    }
    
    @Override
    public long georadiusByMemberStore(final byte[] key, final byte[] member, final double radius, final GeoUnit unit, final GeoRadiusParam param, final GeoRadiusStoreParam storeParam) {
        return this.executeCommand(this.commandObjects.georadiusByMemberStore(key, member, radius, unit, param, storeParam));
    }
    
    @Override
    public List<GeoRadiusResponse> geosearch(final byte[] key, final byte[] member, final double radius, final GeoUnit unit) {
        return this.executeCommand(this.commandObjects.geosearch(key, member, radius, unit));
    }
    
    @Override
    public List<GeoRadiusResponse> geosearch(final byte[] key, final GeoCoordinate coord, final double radius, final GeoUnit unit) {
        return this.executeCommand(this.commandObjects.geosearch(key, coord, radius, unit));
    }
    
    @Override
    public List<GeoRadiusResponse> geosearch(final byte[] key, final byte[] member, final double width, final double height, final GeoUnit unit) {
        return this.executeCommand(this.commandObjects.geosearch(key, member, width, height, unit));
    }
    
    @Override
    public List<GeoRadiusResponse> geosearch(final byte[] key, final GeoCoordinate coord, final double width, final double height, final GeoUnit unit) {
        return this.executeCommand(this.commandObjects.geosearch(key, coord, width, height, unit));
    }
    
    @Override
    public List<GeoRadiusResponse> geosearch(final byte[] key, final GeoSearchParam params) {
        return this.executeCommand(this.commandObjects.geosearch(key, params));
    }
    
    @Override
    public long geosearchStore(final byte[] dest, final byte[] src, final byte[] member, final double radius, final GeoUnit unit) {
        return this.executeCommand(this.commandObjects.geosearchStore(dest, src, member, radius, unit));
    }
    
    @Override
    public long geosearchStore(final byte[] dest, final byte[] src, final GeoCoordinate coord, final double radius, final GeoUnit unit) {
        return this.executeCommand(this.commandObjects.geosearchStore(dest, src, coord, radius, unit));
    }
    
    @Override
    public long geosearchStore(final byte[] dest, final byte[] src, final byte[] member, final double width, final double height, final GeoUnit unit) {
        return this.executeCommand(this.commandObjects.geosearchStore(dest, src, member, width, height, unit));
    }
    
    @Override
    public long geosearchStore(final byte[] dest, final byte[] src, final GeoCoordinate coord, final double width, final double height, final GeoUnit unit) {
        return this.executeCommand(this.commandObjects.geosearchStore(dest, src, coord, width, height, unit));
    }
    
    @Override
    public long geosearchStore(final byte[] dest, final byte[] src, final GeoSearchParam params) {
        return this.executeCommand(this.commandObjects.geosearchStore(dest, src, params));
    }
    
    @Override
    public long geosearchStoreStoreDist(final byte[] dest, final byte[] src, final GeoSearchParam params) {
        return this.executeCommand(this.commandObjects.geosearchStoreStoreDist(dest, src, params));
    }
    
    @Override
    public long pfadd(final String key, final String... elements) {
        return this.executeCommand(this.commandObjects.pfadd(key, elements));
    }
    
    @Override
    public String pfmerge(final String destkey, final String... sourcekeys) {
        return this.executeCommand(this.commandObjects.pfmerge(destkey, sourcekeys));
    }
    
    @Override
    public long pfcount(final String key) {
        return this.executeCommand(this.commandObjects.pfcount(key));
    }
    
    @Override
    public long pfcount(final String... keys) {
        return this.executeCommand(this.commandObjects.pfcount(keys));
    }
    
    @Override
    public long pfadd(final byte[] key, final byte[]... elements) {
        return this.executeCommand(this.commandObjects.pfadd(key, elements));
    }
    
    @Override
    public String pfmerge(final byte[] destkey, final byte[]... sourcekeys) {
        return this.executeCommand(this.commandObjects.pfmerge(destkey, sourcekeys));
    }
    
    @Override
    public long pfcount(final byte[] key) {
        return this.executeCommand(this.commandObjects.pfcount(key));
    }
    
    @Override
    public long pfcount(final byte[]... keys) {
        return this.executeCommand(this.commandObjects.pfcount(keys));
    }
    
    @Override
    public StreamEntryID xadd(final String key, final StreamEntryID id, final Map<String, String> hash) {
        return this.executeCommand(this.commandObjects.xadd(key, id, hash));
    }
    
    @Override
    public StreamEntryID xadd(final String key, final XAddParams params, final Map<String, String> hash) {
        return this.executeCommand(this.commandObjects.xadd(key, params, hash));
    }
    
    @Override
    public long xlen(final String key) {
        return this.executeCommand(this.commandObjects.xlen(key));
    }
    
    @Override
    public List<StreamEntry> xrange(final String key, final StreamEntryID start, final StreamEntryID end) {
        return this.executeCommand(this.commandObjects.xrange(key, start, end));
    }
    
    @Override
    public List<StreamEntry> xrange(final String key, final StreamEntryID start, final StreamEntryID end, final int count) {
        return this.executeCommand(this.commandObjects.xrange(key, start, end, count));
    }
    
    @Override
    public List<StreamEntry> xrevrange(final String key, final StreamEntryID end, final StreamEntryID start) {
        return this.executeCommand(this.commandObjects.xrevrange(key, end, start));
    }
    
    @Override
    public List<StreamEntry> xrevrange(final String key, final StreamEntryID end, final StreamEntryID start, final int count) {
        return this.executeCommand(this.commandObjects.xrevrange(key, end, start, count));
    }
    
    @Override
    public List<StreamEntry> xrange(final String key, final String start, final String end) {
        return this.executeCommand(this.commandObjects.xrange(key, start, end));
    }
    
    @Override
    public List<StreamEntry> xrange(final String key, final String start, final String end, final int count) {
        return this.executeCommand(this.commandObjects.xrange(key, start, end, count));
    }
    
    @Override
    public List<StreamEntry> xrevrange(final String key, final String end, final String start) {
        return this.executeCommand(this.commandObjects.xrevrange(key, end, start));
    }
    
    @Override
    public List<StreamEntry> xrevrange(final String key, final String end, final String start, final int count) {
        return this.executeCommand(this.commandObjects.xrevrange(key, end, start, count));
    }
    
    @Override
    public long xack(final String key, final String group, final StreamEntryID... ids) {
        return this.executeCommand(this.commandObjects.xack(key, group, ids));
    }
    
    @Override
    public String xgroupCreate(final String key, final String groupName, final StreamEntryID id, final boolean makeStream) {
        return this.executeCommand(this.commandObjects.xgroupCreate(key, groupName, id, makeStream));
    }
    
    @Override
    public String xgroupSetID(final String key, final String groupName, final StreamEntryID id) {
        return this.executeCommand(this.commandObjects.xgroupSetID(key, groupName, id));
    }
    
    @Override
    public long xgroupDestroy(final String key, final String groupName) {
        return this.executeCommand(this.commandObjects.xgroupDestroy(key, groupName));
    }
    
    @Override
    public boolean xgroupCreateConsumer(final String key, final String groupName, final String consumerName) {
        return this.executeCommand(this.commandObjects.xgroupCreateConsumer(key, groupName, consumerName));
    }
    
    @Override
    public long xgroupDelConsumer(final String key, final String groupName, final String consumerName) {
        return this.executeCommand(this.commandObjects.xgroupDelConsumer(key, groupName, consumerName));
    }
    
    @Override
    public StreamPendingSummary xpending(final String key, final String groupName) {
        return this.executeCommand(this.commandObjects.xpending(key, groupName));
    }
    
    @Override
    public List<StreamPendingEntry> xpending(final String key, final String groupName, final StreamEntryID start, final StreamEntryID end, final int count, final String consumerName) {
        return this.executeCommand(this.commandObjects.xpending(key, groupName, start, end, count, consumerName));
    }
    
    @Override
    public List<StreamPendingEntry> xpending(final String key, final String groupName, final XPendingParams params) {
        return this.executeCommand(this.commandObjects.xpending(key, groupName, params));
    }
    
    @Override
    public long xdel(final String key, final StreamEntryID... ids) {
        return this.executeCommand(this.commandObjects.xdel(key, ids));
    }
    
    @Override
    public long xtrim(final String key, final long maxLen, final boolean approximate) {
        return this.executeCommand(this.commandObjects.xtrim(key, maxLen, approximate));
    }
    
    @Override
    public long xtrim(final String key, final XTrimParams params) {
        return this.executeCommand(this.commandObjects.xtrim(key, params));
    }
    
    @Override
    public List<StreamEntry> xclaim(final String key, final String group, final String consumerName, final long minIdleTime, final XClaimParams params, final StreamEntryID... ids) {
        return this.executeCommand(this.commandObjects.xclaim(key, group, consumerName, minIdleTime, params, ids));
    }
    
    @Override
    public List<StreamEntryID> xclaimJustId(final String key, final String group, final String consumerName, final long minIdleTime, final XClaimParams params, final StreamEntryID... ids) {
        return this.executeCommand(this.commandObjects.xclaimJustId(key, group, consumerName, minIdleTime, params, ids));
    }
    
    @Override
    public Map.Entry<StreamEntryID, List<StreamEntry>> xautoclaim(final String key, final String group, final String consumerName, final long minIdleTime, final StreamEntryID start, final XAutoClaimParams params) {
        return this.executeCommand(this.commandObjects.xautoclaim(key, group, consumerName, minIdleTime, start, params));
    }
    
    @Override
    public Map.Entry<StreamEntryID, List<StreamEntryID>> xautoclaimJustId(final String key, final String group, final String consumerName, final long minIdleTime, final StreamEntryID start, final XAutoClaimParams params) {
        return this.executeCommand(this.commandObjects.xautoclaimJustId(key, group, consumerName, minIdleTime, start, params));
    }
    
    @Override
    public StreamInfo xinfoStream(final String key) {
        return this.executeCommand(this.commandObjects.xinfoStream(key));
    }
    
    @Override
    public StreamFullInfo xinfoStreamFull(final String key) {
        return this.executeCommand(this.commandObjects.xinfoStreamFull(key));
    }
    
    @Override
    public StreamFullInfo xinfoStreamFull(final String key, final int count) {
        return this.executeCommand(this.commandObjects.xinfoStreamFull(key, count));
    }
    
    @Deprecated
    @Override
    public List<StreamGroupInfo> xinfoGroup(final String key) {
        return this.executeCommand(this.commandObjects.xinfoGroup(key));
    }
    
    @Override
    public List<StreamGroupInfo> xinfoGroups(final String key) {
        return this.executeCommand(this.commandObjects.xinfoGroups(key));
    }
    
    @Override
    public List<StreamConsumersInfo> xinfoConsumers(final String key, final String group) {
        return this.executeCommand(this.commandObjects.xinfoConsumers(key, group));
    }
    
    @Override
    public List<Map.Entry<String, List<StreamEntry>>> xread(final XReadParams xReadParams, final Map<String, StreamEntryID> streams) {
        return this.executeCommand(this.commandObjects.xread(xReadParams, streams));
    }
    
    @Override
    public List<Map.Entry<String, List<StreamEntry>>> xreadGroup(final String groupName, final String consumer, final XReadGroupParams xReadGroupParams, final Map<String, StreamEntryID> streams) {
        return this.executeCommand(this.commandObjects.xreadGroup(groupName, consumer, xReadGroupParams, streams));
    }
    
    @Override
    public byte[] xadd(final byte[] key, final XAddParams params, final Map<byte[], byte[]> hash) {
        return this.executeCommand(this.commandObjects.xadd(key, params, hash));
    }
    
    @Override
    public long xlen(final byte[] key) {
        return this.executeCommand(this.commandObjects.xlen(key));
    }
    
    @Override
    public List<byte[]> xrange(final byte[] key, final byte[] start, final byte[] end) {
        return this.executeCommand(this.commandObjects.xrange(key, start, end));
    }
    
    @Override
    public List<byte[]> xrange(final byte[] key, final byte[] start, final byte[] end, final int count) {
        return this.executeCommand(this.commandObjects.xrange(key, start, end, count));
    }
    
    @Override
    public List<byte[]> xrevrange(final byte[] key, final byte[] end, final byte[] start) {
        return this.executeCommand(this.commandObjects.xrevrange(key, end, start));
    }
    
    @Override
    public List<byte[]> xrevrange(final byte[] key, final byte[] end, final byte[] start, final int count) {
        return this.executeCommand(this.commandObjects.xrevrange(key, end, start, count));
    }
    
    @Override
    public long xack(final byte[] key, final byte[] group, final byte[]... ids) {
        return this.executeCommand(this.commandObjects.xack(key, group, ids));
    }
    
    @Override
    public String xgroupCreate(final byte[] key, final byte[] groupName, final byte[] id, final boolean makeStream) {
        return this.executeCommand(this.commandObjects.xgroupCreate(key, groupName, id, makeStream));
    }
    
    @Override
    public String xgroupSetID(final byte[] key, final byte[] groupName, final byte[] id) {
        return this.executeCommand(this.commandObjects.xgroupSetID(key, groupName, id));
    }
    
    @Override
    public long xgroupDestroy(final byte[] key, final byte[] groupName) {
        return this.executeCommand(this.commandObjects.xgroupDestroy(key, groupName));
    }
    
    @Override
    public boolean xgroupCreateConsumer(final byte[] key, final byte[] groupName, final byte[] consumerName) {
        return this.executeCommand(this.commandObjects.xgroupCreateConsumer(key, groupName, consumerName));
    }
    
    @Override
    public long xgroupDelConsumer(final byte[] key, final byte[] groupName, final byte[] consumerName) {
        return this.executeCommand(this.commandObjects.xgroupDelConsumer(key, groupName, consumerName));
    }
    
    @Override
    public long xdel(final byte[] key, final byte[]... ids) {
        return this.executeCommand(this.commandObjects.xdel(key, ids));
    }
    
    @Override
    public long xtrim(final byte[] key, final long maxLen, final boolean approximateLength) {
        return this.executeCommand(this.commandObjects.xtrim(key, maxLen, approximateLength));
    }
    
    @Override
    public long xtrim(final byte[] key, final XTrimParams params) {
        return this.executeCommand(this.commandObjects.xtrim(key, params));
    }
    
    @Override
    public Object xpending(final byte[] key, final byte[] groupName) {
        return this.executeCommand(this.commandObjects.xpending(key, groupName));
    }
    
    @Override
    public List<Object> xpending(final byte[] key, final byte[] groupName, final byte[] start, final byte[] end, final int count, final byte[] consumerName) {
        return this.executeCommand(this.commandObjects.xpending(key, groupName, start, end, count, consumerName));
    }
    
    @Override
    public List<Object> xpending(final byte[] key, final byte[] groupName, final XPendingParams params) {
        return this.executeCommand(this.commandObjects.xpending(key, groupName, params));
    }
    
    @Override
    public List<byte[]> xclaim(final byte[] key, final byte[] group, final byte[] consumerName, final long minIdleTime, final XClaimParams params, final byte[]... ids) {
        return this.executeCommand(this.commandObjects.xclaim(key, group, consumerName, minIdleTime, params, ids));
    }
    
    @Override
    public List<byte[]> xclaimJustId(final byte[] key, final byte[] group, final byte[] consumerName, final long minIdleTime, final XClaimParams params, final byte[]... ids) {
        return this.executeCommand(this.commandObjects.xclaimJustId(key, group, consumerName, minIdleTime, params, ids));
    }
    
    @Override
    public List<Object> xautoclaim(final byte[] key, final byte[] groupName, final byte[] consumerName, final long minIdleTime, final byte[] start, final XAutoClaimParams params) {
        return this.executeCommand(this.commandObjects.xautoclaim(key, groupName, consumerName, minIdleTime, start, params));
    }
    
    @Override
    public List<Object> xautoclaimJustId(final byte[] key, final byte[] groupName, final byte[] consumerName, final long minIdleTime, final byte[] start, final XAutoClaimParams params) {
        return this.executeCommand(this.commandObjects.xautoclaimJustId(key, groupName, consumerName, minIdleTime, start, params));
    }
    
    @Override
    public Object xinfoStream(final byte[] key) {
        return this.executeCommand(this.commandObjects.xinfoStream(key));
    }
    
    @Override
    public Object xinfoStreamFull(final byte[] key) {
        return this.executeCommand(this.commandObjects.xinfoStreamFull(key));
    }
    
    @Override
    public Object xinfoStreamFull(final byte[] key, final int count) {
        return this.executeCommand(this.commandObjects.xinfoStreamFull(key, count));
    }
    
    @Deprecated
    @Override
    public List<Object> xinfoGroup(final byte[] key) {
        return this.executeCommand(this.commandObjects.xinfoGroup(key));
    }
    
    @Override
    public List<Object> xinfoGroups(final byte[] key) {
        return this.executeCommand(this.commandObjects.xinfoGroups(key));
    }
    
    @Override
    public List<Object> xinfoConsumers(final byte[] key, final byte[] group) {
        return this.executeCommand(this.commandObjects.xinfoConsumers(key, group));
    }
    
    @Override
    public List<byte[]> xread(final XReadParams xReadParams, final Map.Entry<byte[], byte[]>... streams) {
        return this.executeCommand(this.commandObjects.xread(xReadParams, streams));
    }
    
    @Override
    public List<byte[]> xreadGroup(final byte[] groupName, final byte[] consumer, final XReadGroupParams xReadGroupParams, final Map.Entry<byte[], byte[]>... streams) {
        return this.executeCommand(this.commandObjects.xreadGroup(groupName, consumer, xReadGroupParams, streams));
    }
    
    @Override
    public Object eval(final String script) {
        return this.executeCommand(this.commandObjects.eval(script));
    }
    
    @Override
    public Object eval(final String script, final int keyCount, final String... params) {
        return this.executeCommand(this.commandObjects.eval(script, keyCount, params));
    }
    
    @Override
    public Object eval(final String script, final List<String> keys, final List<String> args) {
        return this.executeCommand(this.commandObjects.eval(script, keys, args));
    }
    
    @Override
    public Object evalReadonly(final String script, final List<String> keys, final List<String> args) {
        return this.executeCommand(this.commandObjects.evalReadonly(script, keys, args));
    }
    
    @Override
    public Object evalsha(final String sha1) {
        return this.executeCommand(this.commandObjects.evalsha(sha1));
    }
    
    @Override
    public Object evalsha(final String sha1, final int keyCount, final String... params) {
        return this.executeCommand(this.commandObjects.evalsha(sha1, keyCount, params));
    }
    
    @Override
    public Object evalsha(final String sha1, final List<String> keys, final List<String> args) {
        return this.executeCommand(this.commandObjects.evalsha(sha1, keys, args));
    }
    
    @Override
    public Object evalshaReadonly(final String sha1, final List<String> keys, final List<String> args) {
        return this.executeCommand(this.commandObjects.evalshaReadonly(sha1, keys, args));
    }
    
    @Override
    public Object eval(final byte[] script) {
        return this.executeCommand(this.commandObjects.eval(script));
    }
    
    @Override
    public Object eval(final byte[] script, final int keyCount, final byte[]... params) {
        return this.executeCommand(this.commandObjects.eval(script, keyCount, params));
    }
    
    @Override
    public Object eval(final byte[] script, final List<byte[]> keys, final List<byte[]> args) {
        return this.executeCommand(this.commandObjects.eval(script, keys, args));
    }
    
    @Override
    public Object evalReadonly(final byte[] script, final List<byte[]> keys, final List<byte[]> args) {
        return this.executeCommand(this.commandObjects.evalReadonly(script, keys, args));
    }
    
    @Override
    public Object evalsha(final byte[] sha1) {
        return this.executeCommand(this.commandObjects.evalsha(sha1));
    }
    
    @Override
    public Object evalsha(final byte[] sha1, final int keyCount, final byte[]... params) {
        return this.executeCommand(this.commandObjects.evalsha(sha1, keyCount, params));
    }
    
    @Override
    public Object evalsha(final byte[] sha1, final List<byte[]> keys, final List<byte[]> args) {
        return this.executeCommand(this.commandObjects.evalsha(sha1, keys, args));
    }
    
    @Override
    public Object evalshaReadonly(final byte[] sha1, final List<byte[]> keys, final List<byte[]> args) {
        return this.executeCommand(this.commandObjects.evalshaReadonly(sha1, keys, args));
    }
    
    @Override
    public Object fcall(final String name, final List<String> keys, final List<String> args) {
        return this.executeCommand(this.commandObjects.fcall(name, keys, args));
    }
    
    @Override
    public Object fcallReadonly(final String name, final List<String> keys, final List<String> args) {
        return this.executeCommand(this.commandObjects.fcallReadonly(name, keys, args));
    }
    
    @Override
    public String functionDelete(final String libraryName) {
        return this.executeCommand(this.commandObjects.functionDelete(libraryName));
    }
    
    @Override
    public String functionFlush() {
        return this.executeCommand(this.commandObjects.functionFlush());
    }
    
    @Override
    public String functionFlush(final FlushMode mode) {
        return this.executeCommand(this.commandObjects.functionFlush(mode));
    }
    
    @Override
    public String functionKill() {
        return this.executeCommand(this.commandObjects.functionKill());
    }
    
    @Override
    public List<LibraryInfo> functionList() {
        return this.executeCommand(this.commandObjects.functionList());
    }
    
    @Override
    public List<LibraryInfo> functionList(final String libraryNamePattern) {
        return this.executeCommand(this.commandObjects.functionList(libraryNamePattern));
    }
    
    @Override
    public List<LibraryInfo> functionListWithCode() {
        return this.executeCommand(this.commandObjects.functionListWithCode());
    }
    
    @Override
    public List<LibraryInfo> functionListWithCode(final String libraryNamePattern) {
        return this.executeCommand(this.commandObjects.functionListWithCode(libraryNamePattern));
    }
    
    @Override
    public String functionLoad(final String functionCode) {
        return this.executeCommand(this.commandObjects.functionLoad(functionCode));
    }
    
    @Override
    public String functionLoadReplace(final String functionCode) {
        return this.executeCommand(this.commandObjects.functionLoadReplace(functionCode));
    }
    
    @Override
    public FunctionStats functionStats() {
        return this.executeCommand(this.commandObjects.functionStats());
    }
    
    @Override
    public Object fcall(final byte[] name, final List<byte[]> keys, final List<byte[]> args) {
        return this.executeCommand(this.commandObjects.fcall(name, keys, args));
    }
    
    @Override
    public Object fcallReadonly(final byte[] name, final List<byte[]> keys, final List<byte[]> args) {
        return this.executeCommand(this.commandObjects.fcallReadonly(name, keys, args));
    }
    
    @Override
    public String functionDelete(final byte[] libraryName) {
        return this.executeCommand(this.commandObjects.functionDelete(libraryName));
    }
    
    @Override
    public byte[] functionDump() {
        return this.executeCommand(this.commandObjects.functionDump());
    }
    
    @Override
    public List<Object> functionListBinary() {
        return this.executeCommand(this.commandObjects.functionListBinary());
    }
    
    @Override
    public List<Object> functionList(final byte[] libraryNamePattern) {
        return this.executeCommand(this.commandObjects.functionList(libraryNamePattern));
    }
    
    @Override
    public List<Object> functionListWithCodeBinary() {
        return this.executeCommand(this.commandObjects.functionListWithCodeBinary());
    }
    
    @Override
    public List<Object> functionListWithCode(final byte[] libraryNamePattern) {
        return this.executeCommand(this.commandObjects.functionListWithCode(libraryNamePattern));
    }
    
    @Override
    public String functionLoad(final byte[] functionCode) {
        return this.executeCommand(this.commandObjects.functionLoad(functionCode));
    }
    
    @Override
    public String functionLoadReplace(final byte[] functionCode) {
        return this.executeCommand(this.commandObjects.functionLoadReplace(functionCode));
    }
    
    @Override
    public String functionRestore(final byte[] serializedValue) {
        return this.executeCommand(this.commandObjects.functionRestore(serializedValue));
    }
    
    @Override
    public String functionRestore(final byte[] serializedValue, final FunctionRestorePolicy policy) {
        return this.executeCommand(this.commandObjects.functionRestore(serializedValue, policy));
    }
    
    @Override
    public Object functionStatsBinary() {
        return this.executeCommand(this.commandObjects.functionStatsBinary());
    }
    
    @Override
    public Long objectRefcount(final String key) {
        return this.executeCommand(this.commandObjects.objectRefcount(key));
    }
    
    @Override
    public String objectEncoding(final String key) {
        return this.executeCommand(this.commandObjects.objectEncoding(key));
    }
    
    @Override
    public Long objectIdletime(final String key) {
        return this.executeCommand(this.commandObjects.objectIdletime(key));
    }
    
    @Override
    public Long objectFreq(final String key) {
        return this.executeCommand(this.commandObjects.objectFreq(key));
    }
    
    @Override
    public Long objectRefcount(final byte[] key) {
        return this.executeCommand(this.commandObjects.objectRefcount(key));
    }
    
    @Override
    public byte[] objectEncoding(final byte[] key) {
        return this.executeCommand(this.commandObjects.objectEncoding(key));
    }
    
    @Override
    public Long objectIdletime(final byte[] key) {
        return this.executeCommand(this.commandObjects.objectIdletime(key));
    }
    
    @Override
    public Long objectFreq(final byte[] key) {
        return this.executeCommand(this.commandObjects.objectFreq(key));
    }
    
    @Override
    public String migrate(final String host, final int port, final String key, final int timeout) {
        return this.executeCommand(this.commandObjects.migrate(host, port, key, timeout));
    }
    
    @Override
    public String migrate(final String host, final int port, final int timeout, final MigrateParams params, final String... keys) {
        return this.executeCommand(this.commandObjects.migrate(host, port, timeout, params, keys));
    }
    
    @Override
    public String migrate(final String host, final int port, final byte[] key, final int timeout) {
        return this.executeCommand(this.commandObjects.migrate(host, port, key, timeout));
    }
    
    @Override
    public String migrate(final String host, final int port, final int timeout, final MigrateParams params, final byte[]... keys) {
        return this.executeCommand(this.commandObjects.migrate(host, port, timeout, params, keys));
    }
    
    @Override
    public long waitReplicas(final String sampleKey, final int replicas, final long timeout) {
        return this.executeCommand(this.commandObjects.waitReplicas(sampleKey, replicas, timeout));
    }
    
    @Override
    public long waitReplicas(final byte[] sampleKey, final int replicas, final long timeout) {
        return this.executeCommand(this.commandObjects.waitReplicas(sampleKey, replicas, timeout));
    }
    
    @Override
    public Object eval(final String script, final String sampleKey) {
        return this.executeCommand(this.commandObjects.eval(script, sampleKey));
    }
    
    @Override
    public Object evalsha(final String sha1, final String sampleKey) {
        return this.executeCommand(this.commandObjects.evalsha(sha1, sampleKey));
    }
    
    @Override
    public Object eval(final byte[] script, final byte[] sampleKey) {
        return this.executeCommand(this.commandObjects.eval(script, sampleKey));
    }
    
    @Override
    public Object evalsha(final byte[] sha1, final byte[] sampleKey) {
        return this.executeCommand(this.commandObjects.evalsha(sha1, sampleKey));
    }
    
    @Override
    public Boolean scriptExists(final String sha1, final String sampleKey) {
        return this.scriptExists(sampleKey, new String[] { sha1 }).get(0);
    }
    
    @Override
    public List<Boolean> scriptExists(final String sampleKey, final String... sha1s) {
        return this.executeCommand(this.commandObjects.scriptExists(sampleKey, sha1s));
    }
    
    @Override
    public Boolean scriptExists(final byte[] sha1, final byte[] sampleKey) {
        return this.scriptExists(sampleKey, new byte[][] { sha1 }).get(0);
    }
    
    @Override
    public List<Boolean> scriptExists(final byte[] sampleKey, final byte[]... sha1s) {
        return this.executeCommand(this.commandObjects.scriptExists(sampleKey, sha1s));
    }
    
    @Override
    public String scriptLoad(final String script, final String sampleKey) {
        return this.executeCommand(this.commandObjects.scriptLoad(script, sampleKey));
    }
    
    @Override
    public String scriptFlush(final String sampleKey) {
        return this.executeCommand(this.commandObjects.scriptFlush(sampleKey));
    }
    
    @Override
    public String scriptFlush(final String sampleKey, final FlushMode flushMode) {
        return this.executeCommand(this.commandObjects.scriptFlush(sampleKey, flushMode));
    }
    
    @Override
    public String scriptKill(final String sampleKey) {
        return this.executeCommand(this.commandObjects.scriptKill(sampleKey));
    }
    
    @Override
    public byte[] scriptLoad(final byte[] script, final byte[] sampleKey) {
        return this.executeCommand(this.commandObjects.scriptLoad(script, sampleKey));
    }
    
    @Override
    public String scriptFlush(final byte[] sampleKey) {
        return this.executeCommand(this.commandObjects.scriptFlush(sampleKey));
    }
    
    @Override
    public String scriptFlush(final byte[] sampleKey, final FlushMode flushMode) {
        return this.executeCommand(this.commandObjects.scriptFlush(sampleKey, flushMode));
    }
    
    @Override
    public String scriptKill(final byte[] sampleKey) {
        return this.executeCommand(this.commandObjects.scriptKill(sampleKey));
    }
    
    public long publish(final String channel, final String message) {
        return this.executeCommand(this.commandObjects.publish(channel, message));
    }
    
    public long publish(final byte[] channel, final byte[] message) {
        return this.executeCommand(this.commandObjects.publish(channel, message));
    }
    
    public void subscribe(final JedisPubSub jedisPubSub, final String... channels) {
        try (final Connection connection = this.provider.getConnection()) {
            jedisPubSub.proceed(connection, channels);
        }
    }
    
    public void psubscribe(final JedisPubSub jedisPubSub, final String... patterns) {
        try (final Connection connection = this.provider.getConnection()) {
            jedisPubSub.proceedWithPatterns(connection, patterns);
        }
    }
    
    public void subscribe(final BinaryJedisPubSub jedisPubSub, final byte[]... channels) {
        try (final Connection connection = this.provider.getConnection()) {
            jedisPubSub.proceed(connection, channels);
        }
    }
    
    public void psubscribe(final BinaryJedisPubSub jedisPubSub, final byte[]... patterns) {
        try (final Connection connection = this.provider.getConnection()) {
            jedisPubSub.proceedWithPatterns(connection, patterns);
        }
    }
    
    public LCSMatchResult strAlgoLCSStrings(final String strA, final String strB, final StrAlgoLCSParams params) {
        return this.executeCommand(this.commandObjects.strAlgoLCSStrings(strA, strB, params));
    }
    
    public LCSMatchResult strAlgoLCSStrings(final byte[] strA, final byte[] strB, final StrAlgoLCSParams params) {
        return this.executeCommand(this.commandObjects.strAlgoLCSStrings(strA, strB, params));
    }
    
    @Override
    public String ftCreate(final String indexName, final IndexOptions indexOptions, final Schema schema) {
        return this.executeCommand(this.commandObjects.ftCreate(indexName, indexOptions, schema));
    }
    
    @Override
    public String ftCreate(final String indexName, final FTCreateParams createParams, final Iterable<SchemaField> schemaFields) {
        return this.executeCommand(this.commandObjects.ftCreate(indexName, createParams, schemaFields));
    }
    
    @Override
    public String ftAlter(final String indexName, final Schema schema) {
        return this.executeCommand(this.commandObjects.ftAlter(indexName, schema));
    }
    
    @Override
    public String ftAlter(final String indexName, final Iterable<SchemaField> schemaFields) {
        return this.executeCommand(this.commandObjects.ftAlter(indexName, schemaFields));
    }
    
    @Override
    public SearchResult ftSearch(final String indexName, final String query) {
        return this.executeCommand(this.commandObjects.ftSearch(indexName, query));
    }
    
    @Override
    public SearchResult ftSearch(final String indexName, final String query, final FTSearchParams params) {
        return this.executeCommand(this.commandObjects.ftSearch(indexName, query, params));
    }
    
    @Override
    public SearchResult ftSearch(final String indexName, final Query query) {
        return this.executeCommand(this.commandObjects.ftSearch(indexName, query));
    }
    
    @Override
    public SearchResult ftSearch(final byte[] indexName, final Query query) {
        return this.executeCommand(this.commandObjects.ftSearch(indexName, query));
    }
    
    @Override
    public String ftExplain(final String indexName, final Query query) {
        return this.executeCommand(this.commandObjects.ftExplain(indexName, query));
    }
    
    @Override
    public List<String> ftExplainCLI(final String indexName, final Query query) {
        return this.executeCommand(this.commandObjects.ftExplainCLI(indexName, query));
    }
    
    @Override
    public AggregationResult ftAggregate(final String indexName, final AggregationBuilder aggr) {
        return this.executeCommand(this.commandObjects.ftAggregate(indexName, aggr));
    }
    
    @Override
    public AggregationResult ftCursorRead(final String indexName, final long cursorId, final int count) {
        return this.executeCommand(this.commandObjects.ftCursorRead(indexName, cursorId, count));
    }
    
    @Override
    public String ftCursorDel(final String indexName, final long cursorId) {
        return this.executeCommand(this.commandObjects.ftCursorDel(indexName, cursorId));
    }
    
    @Override
    public String ftDropIndex(final String indexName) {
        return this.executeCommand(this.commandObjects.ftDropIndex(indexName));
    }
    
    @Override
    public String ftDropIndexDD(final String indexName) {
        return this.executeCommand(this.commandObjects.ftDropIndexDD(indexName));
    }
    
    @Override
    public String ftSynUpdate(final String indexName, final String synonymGroupId, final String... terms) {
        return this.executeCommand(this.commandObjects.ftSynUpdate(indexName, synonymGroupId, terms));
    }
    
    @Override
    public Map<String, List<String>> ftSynDump(final String indexName) {
        return this.executeCommand(this.commandObjects.ftSynDump(indexName));
    }
    
    @Override
    public long ftDictAdd(final String dictionary, final String... terms) {
        return this.executeCommand(this.commandObjects.ftDictAdd(dictionary, terms));
    }
    
    @Override
    public long ftDictDel(final String dictionary, final String... terms) {
        return this.executeCommand(this.commandObjects.ftDictDel(dictionary, terms));
    }
    
    @Override
    public Set<String> ftDictDump(final String dictionary) {
        return this.executeCommand(this.commandObjects.ftDictDump(dictionary));
    }
    
    @Override
    public long ftDictAddBySampleKey(final String indexName, final String dictionary, final String... terms) {
        return this.executeCommand(this.commandObjects.ftDictAddBySampleKey(indexName, dictionary, terms));
    }
    
    @Override
    public long ftDictDelBySampleKey(final String indexName, final String dictionary, final String... terms) {
        return this.executeCommand(this.commandObjects.ftDictDelBySampleKey(indexName, dictionary, terms));
    }
    
    @Override
    public Set<String> ftDictDumpBySampleKey(final String indexName, final String dictionary) {
        return this.executeCommand(this.commandObjects.ftDictDumpBySampleKey(indexName, dictionary));
    }
    
    @Override
    public Map<String, Object> ftInfo(final String indexName) {
        return this.executeCommand(this.commandObjects.ftInfo(indexName));
    }
    
    @Override
    public Set<String> ftTagVals(final String indexName, final String fieldName) {
        return this.executeCommand(this.commandObjects.ftTagVals(indexName, fieldName));
    }
    
    @Override
    public String ftAliasAdd(final String aliasName, final String indexName) {
        return this.executeCommand(this.commandObjects.ftAliasAdd(aliasName, indexName));
    }
    
    @Override
    public String ftAliasUpdate(final String aliasName, final String indexName) {
        return this.executeCommand(this.commandObjects.ftAliasUpdate(aliasName, indexName));
    }
    
    @Override
    public String ftAliasDel(final String aliasName) {
        return this.executeCommand(this.commandObjects.ftAliasDel(aliasName));
    }
    
    @Override
    public Map<String, String> ftConfigGet(final String option) {
        return this.executeCommand(this.commandObjects.ftConfigGet(option));
    }
    
    @Override
    public Map<String, String> ftConfigGet(final String indexName, final String option) {
        return this.executeCommand(this.commandObjects.ftConfigGet(indexName, option));
    }
    
    @Override
    public String ftConfigSet(final String option, final String value) {
        return this.executeCommand(this.commandObjects.ftConfigSet(option, value));
    }
    
    @Override
    public String ftConfigSet(final String indexName, final String option, final String value) {
        return this.executeCommand(this.commandObjects.ftConfigSet(indexName, option, value));
    }
    
    @Override
    public long ftSugAdd(final String key, final String string, final double score) {
        return this.executeCommand(this.commandObjects.ftSugAdd(key, string, score));
    }
    
    @Override
    public long ftSugAddIncr(final String key, final String string, final double score) {
        return this.executeCommand(this.commandObjects.ftSugAddIncr(key, string, score));
    }
    
    @Override
    public List<String> ftSugGet(final String key, final String prefix) {
        return this.executeCommand(this.commandObjects.ftSugGet(key, prefix));
    }
    
    @Override
    public List<String> ftSugGet(final String key, final String prefix, final boolean fuzzy, final int max) {
        return this.executeCommand(this.commandObjects.ftSugGet(key, prefix, fuzzy, max));
    }
    
    @Override
    public List<Tuple> ftSugGetWithScores(final String key, final String prefix) {
        return this.executeCommand(this.commandObjects.ftSugGetWithScores(key, prefix));
    }
    
    @Override
    public List<Tuple> ftSugGetWithScores(final String key, final String prefix, final boolean fuzzy, final int max) {
        return this.executeCommand(this.commandObjects.ftSugGetWithScores(key, prefix, fuzzy, max));
    }
    
    @Override
    public boolean ftSugDel(final String key, final String string) {
        return this.executeCommand(this.commandObjects.ftSugDel(key, string));
    }
    
    @Override
    public long ftSugLen(final String key) {
        return this.executeCommand(this.commandObjects.ftSugLen(key));
    }
    
    @Override
    public String jsonSet(final String key, final Path2 path, final Object object) {
        return this.executeCommand(this.commandObjects.jsonSet(key, path, object));
    }
    
    @Override
    public String jsonSetWithEscape(final String key, final Path2 path, final Object object) {
        return this.executeCommand(this.commandObjects.jsonSetWithEscape(key, path, object));
    }
    
    @Override
    public String jsonSet(final String key, final Path path, final Object pojo) {
        return this.executeCommand(this.commandObjects.jsonSet(key, path, pojo));
    }
    
    @Override
    public String jsonSetWithPlainString(final String key, final Path path, final String string) {
        return this.executeCommand(this.commandObjects.jsonSetWithPlainString(key, path, string));
    }
    
    @Override
    public String jsonSet(final String key, final Path2 path, final Object pojo, final JsonSetParams params) {
        return this.executeCommand(this.commandObjects.jsonSet(key, path, pojo, params));
    }
    
    @Override
    public String jsonSetWithEscape(final String key, final Path2 path, final Object pojo, final JsonSetParams params) {
        return this.executeCommand(this.commandObjects.jsonSetWithEscape(key, path, pojo, params));
    }
    
    @Override
    public String jsonSet(final String key, final Path path, final Object pojo, final JsonSetParams params) {
        return this.executeCommand(this.commandObjects.jsonSet(key, path, pojo, params));
    }
    
    @Override
    public Object jsonGet(final String key) {
        return this.executeCommand(this.commandObjects.jsonGet(key));
    }
    
    @Override
    public <T> T jsonGet(final String key, final Class<T> clazz) {
        return this.executeCommand((CommandObject<T>)this.commandObjects.jsonGet(key, (Class<T>)clazz));
    }
    
    @Override
    public Object jsonGet(final String key, final Path2... paths) {
        return this.executeCommand(this.commandObjects.jsonGet(key, paths));
    }
    
    @Override
    public Object jsonGet(final String key, final Path... paths) {
        return this.executeCommand(this.commandObjects.jsonGet(key, paths));
    }
    
    @Override
    public String jsonGetAsPlainString(final String key, final Path path) {
        return this.executeCommand(this.commandObjects.jsonGetAsPlainString(key, path));
    }
    
    @Override
    public <T> T jsonGet(final String key, final Class<T> clazz, final Path... paths) {
        return this.executeCommand((CommandObject<T>)this.commandObjects.jsonGet(key, (Class<T>)clazz, paths));
    }
    
    @Override
    public List<JSONArray> jsonMGet(final Path2 path, final String... keys) {
        return this.executeCommand(this.commandObjects.jsonMGet(path, keys));
    }
    
    @Override
    public <T> List<T> jsonMGet(final Path path, final Class<T> clazz, final String... keys) {
        return this.executeCommand(this.commandObjects.jsonMGet(path, clazz, keys));
    }
    
    @Override
    public long jsonDel(final String key) {
        return this.executeCommand(this.commandObjects.jsonDel(key));
    }
    
    @Override
    public long jsonDel(final String key, final Path2 path) {
        return this.executeCommand(this.commandObjects.jsonDel(key, path));
    }
    
    @Override
    public long jsonDel(final String key, final Path path) {
        return this.executeCommand(this.commandObjects.jsonDel(key, path));
    }
    
    @Override
    public long jsonClear(final String key) {
        return this.executeCommand(this.commandObjects.jsonClear(key));
    }
    
    @Override
    public long jsonClear(final String key, final Path2 path) {
        return this.executeCommand(this.commandObjects.jsonClear(key, path));
    }
    
    @Override
    public long jsonClear(final String key, final Path path) {
        return this.executeCommand(this.commandObjects.jsonClear(key, path));
    }
    
    @Override
    public List<Boolean> jsonToggle(final String key, final Path2 path) {
        return this.executeCommand(this.commandObjects.jsonToggle(key, path));
    }
    
    @Override
    public String jsonToggle(final String key, final Path path) {
        return this.executeCommand(this.commandObjects.jsonToggle(key, path));
    }
    
    @Override
    public Class<?> jsonType(final String key) {
        return this.executeCommand(this.commandObjects.jsonType(key));
    }
    
    @Override
    public List<Class<?>> jsonType(final String key, final Path2 path) {
        return this.executeCommand(this.commandObjects.jsonType(key, path));
    }
    
    @Override
    public Class<?> jsonType(final String key, final Path path) {
        return this.executeCommand(this.commandObjects.jsonType(key, path));
    }
    
    @Override
    public long jsonStrAppend(final String key, final Object string) {
        return this.executeCommand(this.commandObjects.jsonStrAppend(key, string));
    }
    
    @Override
    public List<Long> jsonStrAppend(final String key, final Path2 path, final Object string) {
        return this.executeCommand(this.commandObjects.jsonStrAppend(key, path, string));
    }
    
    @Override
    public long jsonStrAppend(final String key, final Path path, final Object string) {
        return this.executeCommand(this.commandObjects.jsonStrAppend(key, path, string));
    }
    
    @Override
    public Long jsonStrLen(final String key) {
        return this.executeCommand(this.commandObjects.jsonStrLen(key));
    }
    
    @Override
    public List<Long> jsonStrLen(final String key, final Path2 path) {
        return this.executeCommand(this.commandObjects.jsonStrLen(key, path));
    }
    
    @Override
    public Long jsonStrLen(final String key, final Path path) {
        return this.executeCommand(this.commandObjects.jsonStrLen(key, path));
    }
    
    @Override
    public JSONArray jsonNumIncrBy(final String key, final Path2 path, final double value) {
        return this.executeCommand(this.commandObjects.jsonNumIncrBy(key, path, value));
    }
    
    @Override
    public double jsonNumIncrBy(final String key, final Path path, final double value) {
        return this.executeCommand(this.commandObjects.jsonNumIncrBy(key, path, value));
    }
    
    @Override
    public List<Long> jsonArrAppend(final String key, final Path2 path, final Object... objects) {
        return this.executeCommand(this.commandObjects.jsonArrAppend(key, path, objects));
    }
    
    @Override
    public List<Long> jsonArrAppendWithEscape(final String key, final Path2 path, final Object... objects) {
        return this.executeCommand(this.commandObjects.jsonArrAppendWithEscape(key, path, objects));
    }
    
    @Override
    public Long jsonArrAppend(final String key, final Path path, final Object... pojos) {
        return this.executeCommand(this.commandObjects.jsonArrAppend(key, path, pojos));
    }
    
    @Override
    public List<Long> jsonArrIndex(final String key, final Path2 path, final Object scalar) {
        return this.executeCommand(this.commandObjects.jsonArrIndex(key, path, scalar));
    }
    
    @Override
    public List<Long> jsonArrIndexWithEscape(final String key, final Path2 path, final Object scalar) {
        return this.executeCommand(this.commandObjects.jsonArrIndexWithEscape(key, path, scalar));
    }
    
    @Override
    public long jsonArrIndex(final String key, final Path path, final Object scalar) {
        return this.executeCommand(this.commandObjects.jsonArrIndex(key, path, scalar));
    }
    
    @Override
    public List<Long> jsonArrInsert(final String key, final Path2 path, final int index, final Object... objects) {
        return this.executeCommand(this.commandObjects.jsonArrInsert(key, path, index, objects));
    }
    
    @Override
    public List<Long> jsonArrInsertWithEscape(final String key, final Path2 path, final int index, final Object... objects) {
        return this.executeCommand(this.commandObjects.jsonArrInsertWithEscape(key, path, index, objects));
    }
    
    @Override
    public long jsonArrInsert(final String key, final Path path, final int index, final Object... pojos) {
        return this.executeCommand(this.commandObjects.jsonArrInsert(key, path, index, pojos));
    }
    
    @Override
    public Object jsonArrPop(final String key) {
        return this.executeCommand(this.commandObjects.jsonArrPop(key));
    }
    
    @Override
    public <T> T jsonArrPop(final String key, final Class<T> clazz) {
        return this.executeCommand((CommandObject<T>)this.commandObjects.jsonArrPop(key, (Class<T>)clazz));
    }
    
    @Override
    public List<Object> jsonArrPop(final String key, final Path2 path) {
        return this.executeCommand(this.commandObjects.jsonArrPop(key, path));
    }
    
    @Override
    public Object jsonArrPop(final String key, final Path path) {
        return this.executeCommand(this.commandObjects.jsonArrPop(key, path));
    }
    
    @Override
    public <T> T jsonArrPop(final String key, final Class<T> clazz, final Path path) {
        return this.executeCommand((CommandObject<T>)this.commandObjects.jsonArrPop(key, (Class<T>)clazz, path));
    }
    
    @Override
    public List<Object> jsonArrPop(final String key, final Path2 path, final int index) {
        return this.executeCommand(this.commandObjects.jsonArrPop(key, path, index));
    }
    
    @Override
    public Object jsonArrPop(final String key, final Path path, final int index) {
        return this.executeCommand(this.commandObjects.jsonArrPop(key, path, index));
    }
    
    @Override
    public <T> T jsonArrPop(final String key, final Class<T> clazz, final Path path, final int index) {
        return this.executeCommand((CommandObject<T>)this.commandObjects.jsonArrPop(key, (Class<T>)clazz, path, index));
    }
    
    @Override
    public Long jsonArrLen(final String key) {
        return this.executeCommand(this.commandObjects.jsonArrLen(key));
    }
    
    @Override
    public List<Long> jsonArrLen(final String key, final Path2 path) {
        return this.executeCommand(this.commandObjects.jsonArrLen(key, path));
    }
    
    @Override
    public Long jsonArrLen(final String key, final Path path) {
        return this.executeCommand(this.commandObjects.jsonArrLen(key, path));
    }
    
    @Override
    public List<Long> jsonArrTrim(final String key, final Path2 path, final int start, final int stop) {
        return this.executeCommand(this.commandObjects.jsonArrTrim(key, path, start, stop));
    }
    
    @Override
    public Long jsonArrTrim(final String key, final Path path, final int start, final int stop) {
        return this.executeCommand(this.commandObjects.jsonArrTrim(key, path, start, stop));
    }
    
    @Override
    public Long jsonObjLen(final String key) {
        return this.executeCommand(this.commandObjects.jsonObjLen(key));
    }
    
    @Override
    public Long jsonObjLen(final String key, final Path path) {
        return this.executeCommand(this.commandObjects.jsonObjLen(key, path));
    }
    
    @Override
    public List<Long> jsonObjLen(final String key, final Path2 path) {
        return this.executeCommand(this.commandObjects.jsonObjLen(key, path));
    }
    
    @Override
    public List<String> jsonObjKeys(final String key) {
        return this.executeCommand(this.commandObjects.jsonObjKeys(key));
    }
    
    @Override
    public List<String> jsonObjKeys(final String key, final Path path) {
        return this.executeCommand(this.commandObjects.jsonObjKeys(key, path));
    }
    
    @Override
    public List<List<String>> jsonObjKeys(final String key, final Path2 path) {
        return this.executeCommand(this.commandObjects.jsonObjKeys(key, path));
    }
    
    @Override
    public long jsonDebugMemory(final String key) {
        return this.executeCommand(this.commandObjects.jsonDebugMemory(key));
    }
    
    @Override
    public long jsonDebugMemory(final String key, final Path path) {
        return this.executeCommand(this.commandObjects.jsonDebugMemory(key, path));
    }
    
    @Override
    public List<Long> jsonDebugMemory(final String key, final Path2 path) {
        return this.executeCommand(this.commandObjects.jsonDebugMemory(key, path));
    }
    
    @Override
    public List<Object> jsonResp(final String key) {
        return this.executeCommand(this.commandObjects.jsonResp(key));
    }
    
    @Override
    public List<Object> jsonResp(final String key, final Path path) {
        return this.executeCommand(this.commandObjects.jsonResp(key, path));
    }
    
    @Override
    public List<List<Object>> jsonResp(final String key, final Path2 path) {
        return this.executeCommand(this.commandObjects.jsonResp(key, path));
    }
    
    @Override
    public String tsCreate(final String key) {
        return this.executeCommand(this.commandObjects.tsCreate(key));
    }
    
    @Override
    public String tsCreate(final String key, final TSCreateParams createParams) {
        return this.executeCommand(this.commandObjects.tsCreate(key, createParams));
    }
    
    @Override
    public long tsDel(final String key, final long fromTimestamp, final long toTimestamp) {
        return this.executeCommand(this.commandObjects.tsDel(key, fromTimestamp, toTimestamp));
    }
    
    @Override
    public String tsAlter(final String key, final TSAlterParams alterParams) {
        return this.executeCommand(this.commandObjects.tsAlter(key, alterParams));
    }
    
    @Override
    public long tsAdd(final String key, final double value) {
        return this.executeCommand(this.commandObjects.tsAdd(key, value));
    }
    
    @Override
    public long tsAdd(final String key, final long timestamp, final double value) {
        return this.executeCommand(this.commandObjects.tsAdd(key, timestamp, value));
    }
    
    @Override
    public long tsAdd(final String key, final long timestamp, final double value, final TSCreateParams createParams) {
        return this.executeCommand(this.commandObjects.tsAdd(key, timestamp, value, createParams));
    }
    
    @Override
    public List<Long> tsMAdd(final Map.Entry<String, TSElement>... entries) {
        return this.executeCommand(this.commandObjects.tsMAdd(entries));
    }
    
    @Override
    public long tsIncrBy(final String key, final double value) {
        return this.executeCommand(this.commandObjects.tsIncrBy(key, value));
    }
    
    @Override
    public long tsIncrBy(final String key, final double value, final long timestamp) {
        return this.executeCommand(this.commandObjects.tsIncrBy(key, value, timestamp));
    }
    
    @Override
    public long tsDecrBy(final String key, final double value) {
        return this.executeCommand(this.commandObjects.tsDecrBy(key, value));
    }
    
    @Override
    public long tsDecrBy(final String key, final double value, final long timestamp) {
        return this.executeCommand(this.commandObjects.tsDecrBy(key, value, timestamp));
    }
    
    @Override
    public List<TSElement> tsRange(final String key, final long fromTimestamp, final long toTimestamp) {
        return this.executeCommand(this.commandObjects.tsRange(key, fromTimestamp, toTimestamp));
    }
    
    @Override
    public List<TSElement> tsRange(final String key, final TSRangeParams rangeParams) {
        return this.executeCommand(this.commandObjects.tsRange(key, rangeParams));
    }
    
    @Override
    public List<TSElement> tsRevRange(final String key, final long fromTimestamp, final long toTimestamp) {
        return this.executeCommand(this.commandObjects.tsRevRange(key, fromTimestamp, toTimestamp));
    }
    
    @Override
    public List<TSElement> tsRevRange(final String key, final TSRangeParams rangeParams) {
        return this.executeCommand(this.commandObjects.tsRevRange(key, rangeParams));
    }
    
    @Override
    public List<TSKeyedElements> tsMRange(final long fromTimestamp, final long toTimestamp, final String... filters) {
        return this.executeCommand(this.commandObjects.tsMRange(fromTimestamp, toTimestamp, filters));
    }
    
    @Override
    public List<TSKeyedElements> tsMRange(final TSMRangeParams multiRangeParams) {
        return this.executeCommand(this.commandObjects.tsMRange(multiRangeParams));
    }
    
    @Override
    public List<TSKeyedElements> tsMRevRange(final long fromTimestamp, final long toTimestamp, final String... filters) {
        return this.executeCommand(this.commandObjects.tsMRevRange(fromTimestamp, toTimestamp, filters));
    }
    
    @Override
    public List<TSKeyedElements> tsMRevRange(final TSMRangeParams multiRangeParams) {
        return this.executeCommand(this.commandObjects.tsMRevRange(multiRangeParams));
    }
    
    @Override
    public TSElement tsGet(final String key) {
        return this.executeCommand(this.commandObjects.tsGet(key));
    }
    
    @Override
    public TSElement tsGet(final String key, final TSGetParams getParams) {
        return this.executeCommand(this.commandObjects.tsGet(key, getParams));
    }
    
    @Override
    public List<TSKeyValue<TSElement>> tsMGet(final TSMGetParams multiGetParams, final String... filters) {
        return this.executeCommand(this.commandObjects.tsMGet(multiGetParams, filters));
    }
    
    @Override
    public String tsCreateRule(final String sourceKey, final String destKey, final AggregationType aggregationType, final long timeBucket) {
        return this.executeCommand(this.commandObjects.tsCreateRule(sourceKey, destKey, aggregationType, timeBucket));
    }
    
    @Override
    public String tsCreateRule(final String sourceKey, final String destKey, final AggregationType aggregationType, final long bucketDuration, final long alignTimestamp) {
        return this.executeCommand(this.commandObjects.tsCreateRule(sourceKey, destKey, aggregationType, bucketDuration, alignTimestamp));
    }
    
    @Override
    public String tsDeleteRule(final String sourceKey, final String destKey) {
        return this.executeCommand(this.commandObjects.tsDeleteRule(sourceKey, destKey));
    }
    
    @Override
    public List<String> tsQueryIndex(final String... filters) {
        return this.executeCommand(this.commandObjects.tsQueryIndex(filters));
    }
    
    @Override
    public TSInfo tsInfo(final String key) {
        return this.executor.executeCommand(this.commandObjects.tsInfo(key));
    }
    
    @Override
    public TSInfo tsInfoDebug(final String key) {
        return this.executeCommand(this.commandObjects.tsInfoDebug(key));
    }
    
    @Override
    public String bfReserve(final String key, final double errorRate, final long capacity) {
        return this.executeCommand(this.commandObjects.bfReserve(key, errorRate, capacity));
    }
    
    @Override
    public String bfReserve(final String key, final double errorRate, final long capacity, final BFReserveParams reserveParams) {
        return this.executeCommand(this.commandObjects.bfReserve(key, errorRate, capacity, reserveParams));
    }
    
    @Override
    public boolean bfAdd(final String key, final String item) {
        return this.executeCommand(this.commandObjects.bfAdd(key, item));
    }
    
    @Override
    public List<Boolean> bfMAdd(final String key, final String... items) {
        return this.executeCommand(this.commandObjects.bfMAdd(key, items));
    }
    
    @Override
    public List<Boolean> bfInsert(final String key, final String... items) {
        return this.executeCommand(this.commandObjects.bfInsert(key, items));
    }
    
    @Override
    public List<Boolean> bfInsert(final String key, final BFInsertParams insertParams, final String... items) {
        return this.executeCommand(this.commandObjects.bfInsert(key, insertParams, items));
    }
    
    @Override
    public boolean bfExists(final String key, final String item) {
        return this.executeCommand(this.commandObjects.bfExists(key, item));
    }
    
    @Override
    public List<Boolean> bfMExists(final String key, final String... items) {
        return this.executeCommand(this.commandObjects.bfMExists(key, items));
    }
    
    @Override
    public Map.Entry<Long, byte[]> bfScanDump(final String key, final long iterator) {
        return this.executeCommand(this.commandObjects.bfScanDump(key, iterator));
    }
    
    @Override
    public String bfLoadChunk(final String key, final long iterator, final byte[] data) {
        return this.executeCommand(this.commandObjects.bfLoadChunk(key, iterator, data));
    }
    
    @Override
    public Map<String, Object> bfInfo(final String key) {
        return this.executeCommand(this.commandObjects.bfInfo(key));
    }
    
    @Override
    public String cfReserve(final String key, final long capacity) {
        return this.executeCommand(this.commandObjects.cfReserve(key, capacity));
    }
    
    @Override
    public String cfReserve(final String key, final long capacity, final CFReserveParams reserveParams) {
        return this.executeCommand(this.commandObjects.cfReserve(key, capacity, reserveParams));
    }
    
    @Override
    public boolean cfAdd(final String key, final String item) {
        return this.executeCommand(this.commandObjects.cfAdd(key, item));
    }
    
    @Override
    public boolean cfAddNx(final String key, final String item) {
        return this.executeCommand(this.commandObjects.cfAddNx(key, item));
    }
    
    @Override
    public List<Boolean> cfInsert(final String key, final String... items) {
        return this.executeCommand(this.commandObjects.cfInsert(key, items));
    }
    
    @Override
    public List<Boolean> cfInsert(final String key, final CFInsertParams insertParams, final String... items) {
        return this.executeCommand(this.commandObjects.cfInsert(key, insertParams, items));
    }
    
    @Override
    public List<Boolean> cfInsertNx(final String key, final String... items) {
        return this.executeCommand(this.commandObjects.cfInsertNx(key, items));
    }
    
    @Override
    public List<Boolean> cfInsertNx(final String key, final CFInsertParams insertParams, final String... items) {
        return this.executeCommand(this.commandObjects.cfInsertNx(key, insertParams, items));
    }
    
    @Override
    public boolean cfExists(final String key, final String item) {
        return this.executeCommand(this.commandObjects.cfExists(key, item));
    }
    
    @Override
    public List<Boolean> cfMExists(final String key, final String... items) {
        return this.executeCommand(this.commandObjects.cfMExists(key, items));
    }
    
    @Override
    public boolean cfDel(final String key, final String item) {
        return this.executeCommand(this.commandObjects.cfDel(key, item));
    }
    
    @Override
    public long cfCount(final String key, final String item) {
        return this.executeCommand(this.commandObjects.cfCount(key, item));
    }
    
    @Override
    public Map.Entry<Long, byte[]> cfScanDump(final String key, final long iterator) {
        return this.executeCommand(this.commandObjects.cfScanDump(key, iterator));
    }
    
    @Override
    public String cfLoadChunk(final String key, final long iterator, final byte[] data) {
        return this.executeCommand(this.commandObjects.cfLoadChunk(key, iterator, data));
    }
    
    @Override
    public Map<String, Object> cfInfo(final String key) {
        return this.executeCommand(this.commandObjects.cfInfo(key));
    }
    
    @Override
    public String cmsInitByDim(final String key, final long width, final long depth) {
        return this.executeCommand(this.commandObjects.cmsInitByDim(key, width, depth));
    }
    
    @Override
    public String cmsInitByProb(final String key, final double error, final double probability) {
        return this.executeCommand(this.commandObjects.cmsInitByProb(key, error, probability));
    }
    
    @Override
    public List<Long> cmsIncrBy(final String key, final Map<String, Long> itemIncrements) {
        return this.executeCommand(this.commandObjects.cmsIncrBy(key, itemIncrements));
    }
    
    @Override
    public List<Long> cmsQuery(final String key, final String... items) {
        return this.executeCommand(this.commandObjects.cmsQuery(key, items));
    }
    
    @Override
    public String cmsMerge(final String destKey, final String... keys) {
        return this.executeCommand(this.commandObjects.cmsMerge(destKey, keys));
    }
    
    @Override
    public String cmsMerge(final String destKey, final Map<String, Long> keysAndWeights) {
        return this.executeCommand(this.commandObjects.cmsMerge(destKey, keysAndWeights));
    }
    
    @Override
    public Map<String, Object> cmsInfo(final String key) {
        return this.executeCommand(this.commandObjects.cmsInfo(key));
    }
    
    @Override
    public String topkReserve(final String key, final long topk) {
        return this.executeCommand(this.commandObjects.topkReserve(key, topk));
    }
    
    @Override
    public String topkReserve(final String key, final long topk, final long width, final long depth, final double decay) {
        return this.executeCommand(this.commandObjects.topkReserve(key, topk, width, depth, decay));
    }
    
    @Override
    public List<String> topkAdd(final String key, final String... items) {
        return this.executeCommand(this.commandObjects.topkAdd(key, items));
    }
    
    @Override
    public List<String> topkIncrBy(final String key, final Map<String, Long> itemIncrements) {
        return this.executeCommand(this.commandObjects.topkIncrBy(key, itemIncrements));
    }
    
    @Override
    public List<Boolean> topkQuery(final String key, final String... items) {
        return this.executeCommand(this.commandObjects.topkQuery(key, items));
    }
    
    @Deprecated
    @Override
    public List<Long> topkCount(final String key, final String... items) {
        return this.executeCommand(this.commandObjects.topkCount(key, items));
    }
    
    @Override
    public List<String> topkList(final String key) {
        return this.executeCommand(this.commandObjects.topkList(key));
    }
    
    @Override
    public Map<String, Object> topkInfo(final String key) {
        return this.executeCommand(this.commandObjects.topkInfo(key));
    }
    
    @Override
    public String tdigestCreate(final String key) {
        return this.executeCommand(this.commandObjects.tdigestCreate(key));
    }
    
    @Override
    public String tdigestCreate(final String key, final int compression) {
        return this.executeCommand(this.commandObjects.tdigestCreate(key, compression));
    }
    
    @Override
    public String tdigestReset(final String key) {
        return this.executeCommand(this.commandObjects.tdigestReset(key));
    }
    
    @Override
    public String tdigestMerge(final String destinationKey, final String... sourceKeys) {
        return this.executeCommand(this.commandObjects.tdigestMerge(destinationKey, sourceKeys));
    }
    
    @Override
    public String tdigestMerge(final TDigestMergeParams mergeParams, final String destinationKey, final String... sourceKeys) {
        return this.executeCommand(this.commandObjects.tdigestMerge(mergeParams, destinationKey, sourceKeys));
    }
    
    @Override
    public Map<String, Object> tdigestInfo(final String key) {
        return this.executeCommand(this.commandObjects.tdigestInfo(key));
    }
    
    @Override
    public String tdigestAdd(final String key, final double... values) {
        return this.executeCommand(this.commandObjects.tdigestAdd(key, values));
    }
    
    @Override
    public List<Double> tdigestCDF(final String key, final double... values) {
        return this.executeCommand(this.commandObjects.tdigestCDF(key, values));
    }
    
    @Override
    public List<Double> tdigestQuantile(final String key, final double... quantiles) {
        return this.executeCommand(this.commandObjects.tdigestQuantile(key, quantiles));
    }
    
    @Override
    public double tdigestMin(final String key) {
        return this.executeCommand(this.commandObjects.tdigestMin(key));
    }
    
    @Override
    public double tdigestMax(final String key) {
        return this.executeCommand(this.commandObjects.tdigestMax(key));
    }
    
    @Override
    public double tdigestTrimmedMean(final String key, final double lowCutQuantile, final double highCutQuantile) {
        return this.executeCommand(this.commandObjects.tdigestTrimmedMean(key, lowCutQuantile, highCutQuantile));
    }
    
    @Override
    public List<Long> tdigestRank(final String key, final double... values) {
        return this.executeCommand(this.commandObjects.tdigestRank(key, values));
    }
    
    @Override
    public List<Long> tdigestRevRank(final String key, final double... values) {
        return this.executeCommand(this.commandObjects.tdigestRevRank(key, values));
    }
    
    @Override
    public List<Double> tdigestByRank(final String key, final long... ranks) {
        return this.executeCommand(this.commandObjects.tdigestByRank(key, ranks));
    }
    
    @Override
    public List<Double> tdigestByRevRank(final String key, final long... ranks) {
        return this.executeCommand(this.commandObjects.tdigestByRevRank(key, ranks));
    }
    
    @Override
    public ResultSet graphQuery(final String name, final String query) {
        return this.executeCommand(this.graphCommandObjects.graphQuery(name, query));
    }
    
    @Override
    public ResultSet graphReadonlyQuery(final String name, final String query) {
        return this.executeCommand(this.graphCommandObjects.graphReadonlyQuery(name, query));
    }
    
    @Override
    public ResultSet graphQuery(final String name, final String query, final long timeout) {
        return this.executeCommand(this.graphCommandObjects.graphQuery(name, query, timeout));
    }
    
    @Override
    public ResultSet graphReadonlyQuery(final String name, final String query, final long timeout) {
        return this.executeCommand(this.graphCommandObjects.graphReadonlyQuery(name, query, timeout));
    }
    
    @Override
    public ResultSet graphQuery(final String name, final String query, final Map<String, Object> params) {
        return this.executeCommand(this.graphCommandObjects.graphQuery(name, query, params));
    }
    
    @Override
    public ResultSet graphReadonlyQuery(final String name, final String query, final Map<String, Object> params) {
        return this.executeCommand(this.graphCommandObjects.graphReadonlyQuery(name, query, params));
    }
    
    @Override
    public ResultSet graphQuery(final String name, final String query, final Map<String, Object> params, final long timeout) {
        return this.executeCommand(this.graphCommandObjects.graphQuery(name, query, params, timeout));
    }
    
    @Override
    public ResultSet graphReadonlyQuery(final String name, final String query, final Map<String, Object> params, final long timeout) {
        return this.executeCommand(this.graphCommandObjects.graphReadonlyQuery(name, query, params, timeout));
    }
    
    @Override
    public String graphDelete(final String name) {
        return this.executeCommand(this.graphCommandObjects.graphDelete(name));
    }
    
    @Override
    public List<String> graphList() {
        return this.executeCommand(this.commandObjects.graphList());
    }
    
    @Override
    public List<String> graphProfile(final String graphName, final String query) {
        return this.executeCommand(this.commandObjects.graphProfile(graphName, query));
    }
    
    @Override
    public List<String> graphExplain(final String graphName, final String query) {
        return this.executeCommand(this.commandObjects.graphExplain(graphName, query));
    }
    
    @Override
    public List<List<String>> graphSlowlog(final String graphName) {
        return this.executeCommand(this.commandObjects.graphSlowlog(graphName));
    }
    
    @Override
    public String graphConfigSet(final String configName, final Object value) {
        return this.executeCommand(this.commandObjects.graphConfigSet(configName, value));
    }
    
    @Override
    public Map<String, Object> graphConfigGet(final String configName) {
        return this.executeCommand(this.commandObjects.graphConfigGet(configName));
    }
    
    public Object sendCommand(final ProtocolCommand cmd) {
        return this.executeCommand(this.commandObjects.commandArguments(cmd));
    }
    
    public Object sendCommand(final ProtocolCommand cmd, final byte[]... args) {
        return this.executeCommand(this.commandObjects.commandArguments(cmd).addObjects((Object[])args));
    }
    
    public Object sendBlockingCommand(final ProtocolCommand cmd, final byte[]... args) {
        return this.executeCommand(this.commandObjects.commandArguments(cmd).addObjects((Object[])args).blocking());
    }
    
    public Object sendCommand(final ProtocolCommand cmd, final String... args) {
        return this.executeCommand(this.commandObjects.commandArguments(cmd).addObjects((Object[])args));
    }
    
    public Object sendBlockingCommand(final ProtocolCommand cmd, final String... args) {
        return this.executeCommand(this.commandObjects.commandArguments(cmd).addObjects((Object[])args).blocking());
    }
    
    public Object sendCommand(final byte[] sampleKey, final ProtocolCommand cmd, final byte[]... args) {
        return this.executeCommand(this.commandObjects.commandArguments(cmd).addObjects((Object[])args).processKey(sampleKey));
    }
    
    public Object sendBlockingCommand(final byte[] sampleKey, final ProtocolCommand cmd, final byte[]... args) {
        return this.executeCommand(this.commandObjects.commandArguments(cmd).addObjects((Object[])args).blocking().processKey(sampleKey));
    }
    
    public Object sendCommand(final String sampleKey, final ProtocolCommand cmd, final String... args) {
        return this.executeCommand(this.commandObjects.commandArguments(cmd).addObjects((Object[])args).processKey(sampleKey));
    }
    
    public Object sendBlockingCommand(final String sampleKey, final ProtocolCommand cmd, final String... args) {
        return this.executeCommand(this.commandObjects.commandArguments(cmd).addObjects((Object[])args).blocking().processKey(sampleKey));
    }
    
    public Object executeCommand(final CommandArguments args) {
        return this.executeCommand(new CommandObject<Object>(args, BuilderFactory.RAW_OBJECT));
    }
}
