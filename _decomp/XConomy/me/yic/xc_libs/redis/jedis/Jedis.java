// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xc_libs.redis.jedis;

import me.yic.xc_libs.redis.jedis.args.FunctionRestorePolicy;
import me.yic.xc_libs.redis.jedis.resps.StreamConsumersInfo;
import me.yic.xc_libs.redis.jedis.resps.StreamGroupInfo;
import me.yic.xc_libs.redis.jedis.resps.StreamFullInfo;
import me.yic.xc_libs.redis.jedis.resps.StreamInfo;
import me.yic.xc_libs.redis.jedis.resps.StreamPendingEntry;
import me.yic.xc_libs.redis.jedis.resps.StreamPendingSummary;
import me.yic.xc_libs.redis.jedis.resps.StreamEntry;
import me.yic.xc_libs.redis.jedis.params.LolwutParams;
import me.yic.xc_libs.redis.jedis.resps.LibraryInfo;
import me.yic.xc_libs.redis.jedis.resps.FunctionStats;
import me.yic.xc_libs.redis.jedis.args.ClusterFailoverOption;
import me.yic.xc_libs.redis.jedis.args.ClusterResetType;
import java.util.Iterator;
import me.yic.xc_libs.redis.jedis.resps.AccessControlLogEntry;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.function.Function;
import me.yic.xc_libs.redis.jedis.params.CommandListFilterByParams;
import me.yic.xc_libs.redis.jedis.resps.CommandInfo;
import me.yic.xc_libs.redis.jedis.resps.CommandDocument;
import me.yic.xc_libs.redis.jedis.resps.Slowlog;
import me.yic.xc_libs.redis.jedis.resps.KeyedZSetElement;
import me.yic.xc_libs.redis.jedis.resps.KeyedListElement;
import me.yic.xc_libs.redis.jedis.params.XAutoClaimParams;
import me.yic.xc_libs.redis.jedis.params.XClaimParams;
import me.yic.xc_libs.redis.jedis.params.XPendingParams;
import me.yic.xc_libs.redis.jedis.params.XTrimParams;
import me.yic.xc_libs.redis.jedis.params.XAddParams;
import me.yic.xc_libs.redis.jedis.params.XReadGroupParams;
import me.yic.xc_libs.redis.jedis.params.XReadParams;
import me.yic.xc_libs.redis.jedis.params.GeoSearchParam;
import me.yic.xc_libs.redis.jedis.params.GeoRadiusStoreParam;
import me.yic.xc_libs.redis.jedis.params.GeoRadiusParam;
import me.yic.xc_libs.redis.jedis.resps.GeoRadiusResponse;
import me.yic.xc_libs.redis.jedis.args.GeoUnit;
import me.yic.xc_libs.redis.jedis.params.GeoAddParams;
import me.yic.xc_libs.redis.jedis.params.ScanParams;
import me.yic.xc_libs.redis.jedis.resps.ScanResult;
import me.yic.xc_libs.redis.jedis.params.MigrateParams;
import me.yic.xc_libs.redis.jedis.args.ClientPauseMode;
import me.yic.xc_libs.redis.jedis.args.UnblockType;
import me.yic.xc_libs.redis.jedis.args.ClientType;
import me.yic.xc_libs.redis.jedis.params.ClientKillParams;
import me.yic.xc_libs.redis.jedis.resps.AccessControlUser;
import me.yic.xc_libs.redis.jedis.params.FailoverParams;
import me.yic.xc_libs.redis.jedis.params.RestoreParams;
import me.yic.xc_libs.redis.jedis.args.BitOP;
import me.yic.xc_libs.redis.jedis.args.BitCountOption;
import me.yic.xc_libs.redis.jedis.params.BitPosParams;
import me.yic.xc_libs.redis.jedis.args.ListPosition;
import me.yic.xc_libs.redis.jedis.params.LCSParams;
import me.yic.xc_libs.redis.jedis.resps.LCSMatchResult;
import me.yic.xc_libs.redis.jedis.params.StrAlgoLCSParams;
import me.yic.xc_libs.redis.jedis.util.SafeEncoder;
import me.yic.xc_libs.redis.jedis.params.IParams;
import me.yic.xc_libs.redis.jedis.params.ShutdownParams;
import me.yic.xc_libs.redis.jedis.args.SaveMode;
import me.yic.xc_libs.redis.jedis.exceptions.JedisConnectionException;
import me.yic.xc_libs.redis.jedis.exceptions.JedisException;
import me.yic.xc_libs.redis.jedis.args.Rawable;
import me.yic.xc_libs.redis.jedis.args.SortedSetOption;
import me.yic.xc_libs.redis.jedis.params.ZParams;
import me.yic.xc_libs.redis.jedis.util.KeyValue;
import me.yic.xc_libs.redis.jedis.args.ListDirection;
import me.yic.xc_libs.redis.jedis.params.SortingParams;
import me.yic.xc_libs.redis.jedis.params.ZRangeParams;
import me.yic.xc_libs.redis.jedis.resps.Tuple;
import me.yic.xc_libs.redis.jedis.params.ZIncrByParams;
import me.yic.xc_libs.redis.jedis.params.ZAddParams;
import me.yic.xc_libs.redis.jedis.params.LPosParams;
import java.util.Map;
import java.util.List;
import me.yic.xc_libs.redis.jedis.args.ExpiryOption;
import java.util.Set;
import me.yic.xc_libs.redis.jedis.args.FlushMode;
import me.yic.xc_libs.redis.jedis.params.GetExParams;
import me.yic.xc_libs.redis.jedis.params.SetParams;
import me.yic.xc_libs.redis.jedis.commands.ProtocolCommand;
import me.yic.xc_libs.redis.jedis.exceptions.InvalidURIException;
import me.yic.xc_libs.redis.jedis.util.JedisURIHelper;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLParameters;
import javax.net.ssl.SSLSocketFactory;
import java.net.URI;
import me.yic.xc_libs.redis.jedis.util.Pool;
import java.io.Closeable;
import me.yic.xc_libs.redis.jedis.commands.SentinelCommands;
import me.yic.xc_libs.redis.jedis.commands.GenericControlCommands;
import me.yic.xc_libs.redis.jedis.commands.ModuleCommands;
import me.yic.xc_libs.redis.jedis.commands.ClusterCommands;
import me.yic.xc_libs.redis.jedis.commands.ControlBinaryCommands;
import me.yic.xc_libs.redis.jedis.commands.ControlCommands;
import me.yic.xc_libs.redis.jedis.commands.JedisBinaryCommands;
import me.yic.xc_libs.redis.jedis.commands.JedisCommands;
import me.yic.xc_libs.redis.jedis.commands.DatabaseCommands;
import me.yic.xc_libs.redis.jedis.commands.ServerCommands;

public class Jedis implements ServerCommands, DatabaseCommands, JedisCommands, JedisBinaryCommands, ControlCommands, ControlBinaryCommands, ClusterCommands, ModuleCommands, GenericControlCommands, SentinelCommands, Closeable
{
    protected final Connection connection;
    private final CommandObjects commandObjects;
    private int db;
    private Transaction transaction;
    private boolean isInMulti;
    private boolean isInWatch;
    private Pipeline pipeline;
    protected static final byte[][] DUMMY_ARRAY;
    private Pool<Jedis> dataSource;
    
    public Jedis() {
        this.commandObjects = new CommandObjects();
        this.db = 0;
        this.transaction = null;
        this.isInMulti = false;
        this.isInWatch = false;
        this.pipeline = null;
        this.dataSource = null;
        this.connection = new Connection();
    }
    
    public Jedis(final String url) {
        this(URI.create(url));
    }
    
    public Jedis(final HostAndPort hp) {
        this.commandObjects = new CommandObjects();
        this.db = 0;
        this.transaction = null;
        this.isInMulti = false;
        this.isInWatch = false;
        this.pipeline = null;
        this.dataSource = null;
        this.connection = new Connection(hp);
    }
    
    public Jedis(final String host, final int port) {
        this.commandObjects = new CommandObjects();
        this.db = 0;
        this.transaction = null;
        this.isInMulti = false;
        this.isInWatch = false;
        this.pipeline = null;
        this.dataSource = null;
        this.connection = new Connection(host, port);
    }
    
    public Jedis(final String host, final int port, final JedisClientConfig config) {
        this(new HostAndPort(host, port), config);
    }
    
    public Jedis(final HostAndPort hostPort, final JedisClientConfig config) {
        this.commandObjects = new CommandObjects();
        this.db = 0;
        this.transaction = null;
        this.isInMulti = false;
        this.isInWatch = false;
        this.pipeline = null;
        this.dataSource = null;
        this.connection = new Connection(hostPort, config);
    }
    
    public Jedis(final String host, final int port, final boolean ssl) {
        this(host, port, DefaultJedisClientConfig.builder().ssl(ssl).build());
    }
    
    public Jedis(final String host, final int port, final boolean ssl, final SSLSocketFactory sslSocketFactory, final SSLParameters sslParameters, final HostnameVerifier hostnameVerifier) {
        this(host, port, DefaultJedisClientConfig.builder().ssl(ssl).sslSocketFactory(sslSocketFactory).sslParameters(sslParameters).hostnameVerifier(hostnameVerifier).build());
    }
    
    public Jedis(final String host, final int port, final int timeout) {
        this(host, port, timeout, timeout);
    }
    
    public Jedis(final String host, final int port, final int timeout, final boolean ssl) {
        this(host, port, timeout, timeout, ssl);
    }
    
    public Jedis(final String host, final int port, final int timeout, final boolean ssl, final SSLSocketFactory sslSocketFactory, final SSLParameters sslParameters, final HostnameVerifier hostnameVerifier) {
        this(host, port, timeout, timeout, ssl, sslSocketFactory, sslParameters, hostnameVerifier);
    }
    
    public Jedis(final String host, final int port, final int connectionTimeout, final int soTimeout) {
        this(host, port, DefaultJedisClientConfig.builder().connectionTimeoutMillis(connectionTimeout).socketTimeoutMillis(soTimeout).build());
    }
    
    public Jedis(final String host, final int port, final int connectionTimeout, final int soTimeout, final int infiniteSoTimeout) {
        this(host, port, DefaultJedisClientConfig.builder().connectionTimeoutMillis(connectionTimeout).socketTimeoutMillis(soTimeout).blockingSocketTimeoutMillis(infiniteSoTimeout).build());
    }
    
    public Jedis(final String host, final int port, final int connectionTimeout, final int soTimeout, final boolean ssl) {
        this(host, port, DefaultJedisClientConfig.builder().connectionTimeoutMillis(connectionTimeout).socketTimeoutMillis(soTimeout).ssl(ssl).build());
    }
    
    public Jedis(final String host, final int port, final int connectionTimeout, final int soTimeout, final boolean ssl, final SSLSocketFactory sslSocketFactory, final SSLParameters sslParameters, final HostnameVerifier hostnameVerifier) {
        this(host, port, DefaultJedisClientConfig.builder().connectionTimeoutMillis(connectionTimeout).socketTimeoutMillis(soTimeout).ssl(ssl).sslSocketFactory(sslSocketFactory).sslParameters(sslParameters).hostnameVerifier(hostnameVerifier).build());
    }
    
    public Jedis(final String host, final int port, final int connectionTimeout, final int soTimeout, final int infiniteSoTimeout, final boolean ssl, final SSLSocketFactory sslSocketFactory, final SSLParameters sslParameters, final HostnameVerifier hostnameVerifier) {
        this(host, port, DefaultJedisClientConfig.builder().connectionTimeoutMillis(connectionTimeout).socketTimeoutMillis(soTimeout).blockingSocketTimeoutMillis(infiniteSoTimeout).ssl(ssl).sslSocketFactory(sslSocketFactory).sslParameters(sslParameters).hostnameVerifier(hostnameVerifier).build());
    }
    
    public Jedis(final URI uri) {
        this.commandObjects = new CommandObjects();
        this.db = 0;
        this.transaction = null;
        this.isInMulti = false;
        this.isInWatch = false;
        this.pipeline = null;
        this.dataSource = null;
        if (!JedisURIHelper.isValid(uri)) {
            throw new InvalidURIException(String.format("Cannot open Redis connection due invalid URI \"%s\".", uri.toString()));
        }
        this.connection = new Connection(new HostAndPort(uri.getHost(), uri.getPort()), DefaultJedisClientConfig.builder().user(JedisURIHelper.getUser(uri)).password(JedisURIHelper.getPassword(uri)).database(JedisURIHelper.getDBIndex(uri)).ssl(JedisURIHelper.isRedisSSLScheme(uri)).build());
    }
    
    public Jedis(final URI uri, final SSLSocketFactory sslSocketFactory, final SSLParameters sslParameters, final HostnameVerifier hostnameVerifier) {
        this(uri, DefaultJedisClientConfig.builder().sslSocketFactory(sslSocketFactory).sslParameters(sslParameters).hostnameVerifier(hostnameVerifier).build());
    }
    
    public Jedis(final URI uri, final int timeout) {
        this(uri, timeout, timeout);
    }
    
    public Jedis(final URI uri, final int timeout, final SSLSocketFactory sslSocketFactory, final SSLParameters sslParameters, final HostnameVerifier hostnameVerifier) {
        this(uri, timeout, timeout, sslSocketFactory, sslParameters, hostnameVerifier);
    }
    
    public Jedis(final URI uri, final int connectionTimeout, final int soTimeout) {
        this(uri, DefaultJedisClientConfig.builder().connectionTimeoutMillis(connectionTimeout).socketTimeoutMillis(soTimeout).build());
    }
    
    public Jedis(final URI uri, final int connectionTimeout, final int soTimeout, final SSLSocketFactory sslSocketFactory, final SSLParameters sslParameters, final HostnameVerifier hostnameVerifier) {
        this(uri, DefaultJedisClientConfig.builder().connectionTimeoutMillis(connectionTimeout).socketTimeoutMillis(soTimeout).sslSocketFactory(sslSocketFactory).sslParameters(sslParameters).hostnameVerifier(hostnameVerifier).build());
    }
    
    public Jedis(final URI uri, final int connectionTimeout, final int soTimeout, final int infiniteSoTimeout, final SSLSocketFactory sslSocketFactory, final SSLParameters sslParameters, final HostnameVerifier hostnameVerifier) {
        this(uri, DefaultJedisClientConfig.builder().connectionTimeoutMillis(connectionTimeout).socketTimeoutMillis(soTimeout).blockingSocketTimeoutMillis(infiniteSoTimeout).sslSocketFactory(sslSocketFactory).sslParameters(sslParameters).hostnameVerifier(hostnameVerifier).build());
    }
    
    public Jedis(final URI uri, final JedisClientConfig config) {
        this.commandObjects = new CommandObjects();
        this.db = 0;
        this.transaction = null;
        this.isInMulti = false;
        this.isInWatch = false;
        this.pipeline = null;
        this.dataSource = null;
        if (!JedisURIHelper.isValid(uri)) {
            throw new InvalidURIException(String.format("Cannot open Redis connection due invalid URI \"%s\".", uri.toString()));
        }
        this.connection = new Connection(new HostAndPort(uri.getHost(), uri.getPort()), DefaultJedisClientConfig.builder().connectionTimeoutMillis(config.getConnectionTimeoutMillis()).socketTimeoutMillis(config.getSocketTimeoutMillis()).blockingSocketTimeoutMillis(config.getBlockingSocketTimeoutMillis()).user(JedisURIHelper.getUser(uri)).password(JedisURIHelper.getPassword(uri)).database(JedisURIHelper.getDBIndex(uri)).clientName(config.getClientName()).ssl(JedisURIHelper.isRedisSSLScheme(uri)).sslSocketFactory(config.getSslSocketFactory()).sslParameters(config.getSslParameters()).hostnameVerifier(config.getHostnameVerifier()).build());
    }
    
    public Jedis(final JedisSocketFactory jedisSocketFactory) {
        this.commandObjects = new CommandObjects();
        this.db = 0;
        this.transaction = null;
        this.isInMulti = false;
        this.isInWatch = false;
        this.pipeline = null;
        this.dataSource = null;
        this.connection = new Connection(jedisSocketFactory);
    }
    
    public Jedis(final JedisSocketFactory jedisSocketFactory, final JedisClientConfig clientConfig) {
        this.commandObjects = new CommandObjects();
        this.db = 0;
        this.transaction = null;
        this.isInMulti = false;
        this.isInWatch = false;
        this.pipeline = null;
        this.dataSource = null;
        this.connection = new Connection(jedisSocketFactory, clientConfig);
    }
    
    public Jedis(final Connection connection) {
        this.commandObjects = new CommandObjects();
        this.db = 0;
        this.transaction = null;
        this.isInMulti = false;
        this.isInWatch = false;
        this.pipeline = null;
        this.dataSource = null;
        this.connection = connection;
    }
    
    @Override
    public String toString() {
        return "Jedis{" + this.connection + '}';
    }
    
    public Connection getClient() {
        return this.getConnection();
    }
    
    public Connection getConnection() {
        return this.connection;
    }
    
    public void connect() {
        this.connection.connect();
    }
    
    public void disconnect() {
        this.connection.disconnect();
    }
    
    public boolean isConnected() {
        return this.connection.isConnected();
    }
    
    public boolean isBroken() {
        return this.connection.isBroken();
    }
    
    public void resetState() {
        if (this.isConnected()) {
            if (this.transaction != null) {
                this.transaction.close();
            }
            if (this.pipeline != null) {
                this.pipeline.close();
            }
            if (this.isInWatch) {
                this.connection.sendCommand(Protocol.Command.UNWATCH);
                this.connection.getStatusCodeReply();
                this.isInWatch = false;
            }
        }
        this.transaction = null;
        this.pipeline = null;
    }
    
    protected void setDataSource(final Pool<Jedis> jedisPool) {
        this.dataSource = jedisPool;
    }
    
    @Override
    public void close() {
        if (this.dataSource != null) {
            final Pool<Jedis> pool = this.dataSource;
            this.dataSource = null;
            if (this.isBroken()) {
                pool.returnBrokenResource(this);
            }
            else {
                pool.returnResource(this);
            }
        }
        else {
            this.connection.close();
        }
    }
    
    public Transaction multi() {
        return this.transaction = new Transaction(this);
    }
    
    public Pipeline pipelined() {
        return this.pipeline = new Pipeline(this);
    }
    
    protected void checkIsInMultiOrPipeline() {
        if (this.transaction != null) {
            throw new IllegalStateException("Cannot use Jedis when in Multi. Please use Transaction or reset jedis state.");
        }
        if (this.pipeline != null && this.pipeline.hasPipelinedResponse()) {
            throw new IllegalStateException("Cannot use Jedis when in Pipeline. Please use Pipeline or reset jedis state.");
        }
    }
    
    public int getDB() {
        return this.db;
    }
    
    @Override
    public boolean copy(final byte[] srcKey, final byte[] dstKey, final int db, final boolean replace) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.copy(srcKey, dstKey, db, replace));
    }
    
    @Override
    public boolean copy(final byte[] srcKey, final byte[] dstKey, final boolean replace) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.copy(srcKey, dstKey, replace));
    }
    
    @Override
    public String ping() {
        this.checkIsInMultiOrPipeline();
        this.connection.sendCommand(Protocol.Command.PING);
        return this.connection.getStatusCodeReply();
    }
    
    public byte[] ping(final byte[] message) {
        this.checkIsInMultiOrPipeline();
        this.connection.sendCommand(Protocol.Command.PING, new byte[][] { message });
        return this.connection.getBinaryBulkReply();
    }
    
    @Override
    public String set(final byte[] key, final byte[] value) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.set(key, value));
    }
    
    @Override
    public String set(final byte[] key, final byte[] value, final SetParams params) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.set(key, value, params));
    }
    
    @Override
    public byte[] get(final byte[] key) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.get(key));
    }
    
    @Override
    public byte[] setGet(final byte[] key, final byte[] value, final SetParams params) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.setGet(key, value, params));
    }
    
    @Override
    public byte[] getDel(final byte[] key) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.getDel(key));
    }
    
    @Override
    public byte[] getEx(final byte[] key, final GetExParams params) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.getEx(key, params));
    }
    
    @Override
    public String quit() {
        this.checkIsInMultiOrPipeline();
        return this.connection.quit();
    }
    
    @Override
    public long exists(final byte[]... keys) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.exists(keys));
    }
    
    @Override
    public boolean exists(final byte[] key) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.exists(key));
    }
    
    @Override
    public long del(final byte[]... keys) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.del(keys));
    }
    
    @Override
    public long del(final byte[] key) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.del(key));
    }
    
    @Override
    public long unlink(final byte[]... keys) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.unlink(keys));
    }
    
    @Override
    public long unlink(final byte[] key) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.unlink(key));
    }
    
    @Override
    public String type(final byte[] key) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.type(key));
    }
    
    @Override
    public String flushDB() {
        this.checkIsInMultiOrPipeline();
        this.connection.sendCommand(Protocol.Command.FLUSHDB);
        return this.connection.getStatusCodeReply();
    }
    
    @Override
    public String flushDB(final FlushMode flushMode) {
        this.checkIsInMultiOrPipeline();
        this.connection.sendCommand(Protocol.Command.FLUSHDB, new byte[][] { flushMode.getRaw() });
        return this.connection.getStatusCodeReply();
    }
    
    @Override
    public Set<byte[]> keys(final byte[] pattern) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.keys(pattern));
    }
    
    @Override
    public byte[] randomBinaryKey() {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.randomBinaryKey());
    }
    
    @Override
    public String rename(final byte[] oldkey, final byte[] newkey) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.rename(oldkey, newkey));
    }
    
    @Override
    public long renamenx(final byte[] oldkey, final byte[] newkey) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.renamenx(oldkey, newkey));
    }
    
    @Override
    public long dbSize() {
        this.checkIsInMultiOrPipeline();
        this.connection.sendCommand(Protocol.Command.DBSIZE);
        return this.connection.getIntegerReply();
    }
    
    @Override
    public long expire(final byte[] key, final long seconds) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.expire(key, seconds));
    }
    
    @Override
    public long expire(final byte[] key, final long seconds, final ExpiryOption expiryOption) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.expire(key, seconds, expiryOption));
    }
    
    @Override
    public long pexpire(final byte[] key, final long milliseconds) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.pexpire(key, milliseconds));
    }
    
    @Override
    public long pexpire(final byte[] key, final long milliseconds, final ExpiryOption expiryOption) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.pexpire(key, milliseconds, expiryOption));
    }
    
    @Override
    public long expireTime(final byte[] key) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.expireTime(key));
    }
    
    @Override
    public long pexpireTime(final byte[] key) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.pexpireTime(key));
    }
    
    @Override
    public long expireAt(final byte[] key, final long unixTime) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.expireAt(key, unixTime));
    }
    
    @Override
    public long expireAt(final byte[] key, final long unixTime, final ExpiryOption expiryOption) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.expireAt(key, unixTime, expiryOption));
    }
    
    @Override
    public long pexpireAt(final byte[] key, final long millisecondsTimestamp) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.pexpireAt(key, millisecondsTimestamp));
    }
    
    @Override
    public long pexpireAt(final byte[] key, final long millisecondsTimestamp, final ExpiryOption expiryOption) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.pexpireAt(key, millisecondsTimestamp, expiryOption));
    }
    
    @Override
    public long ttl(final byte[] key) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.ttl(key));
    }
    
    @Override
    public long touch(final byte[]... keys) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.touch(keys));
    }
    
    @Override
    public long touch(final byte[] key) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.touch(key));
    }
    
    @Override
    public String select(final int index) {
        this.checkIsInMultiOrPipeline();
        this.connection.sendCommand(Protocol.Command.SELECT, new byte[][] { Protocol.toByteArray(index) });
        final String statusCodeReply = this.connection.getStatusCodeReply();
        this.db = index;
        return statusCodeReply;
    }
    
    @Override
    public String swapDB(final int index1, final int index2) {
        this.checkIsInMultiOrPipeline();
        this.connection.sendCommand(Protocol.Command.SWAPDB, new byte[][] { Protocol.toByteArray(index1), Protocol.toByteArray(index2) });
        return this.connection.getStatusCodeReply();
    }
    
    @Override
    public long move(final byte[] key, final int dbIndex) {
        this.checkIsInMultiOrPipeline();
        this.connection.sendCommand(Protocol.Command.MOVE, new byte[][] { key, Protocol.toByteArray(dbIndex) });
        return this.connection.getIntegerReply();
    }
    
    @Override
    public String flushAll() {
        this.checkIsInMultiOrPipeline();
        this.connection.sendCommand(Protocol.Command.FLUSHALL);
        return this.connection.getStatusCodeReply();
    }
    
    @Override
    public String flushAll(final FlushMode flushMode) {
        this.checkIsInMultiOrPipeline();
        this.connection.sendCommand(Protocol.Command.FLUSHALL, new byte[][] { flushMode.getRaw() });
        return this.connection.getStatusCodeReply();
    }
    
    @Override
    public byte[] getSet(final byte[] key, final byte[] value) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.getSet(key, value));
    }
    
    @Override
    public List<byte[]> mget(final byte[]... keys) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.mget(keys));
    }
    
    @Override
    public long setnx(final byte[] key, final byte[] value) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.setnx(key, value));
    }
    
    @Override
    public String setex(final byte[] key, final long seconds, final byte[] value) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.setex(key, seconds, value));
    }
    
    @Override
    public String mset(final byte[]... keysvalues) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.mset(keysvalues));
    }
    
    @Override
    public long msetnx(final byte[]... keysvalues) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.msetnx(keysvalues));
    }
    
    @Override
    public long decrBy(final byte[] key, final long decrement) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.decrBy(key, decrement));
    }
    
    @Override
    public long decr(final byte[] key) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.decr(key));
    }
    
    @Override
    public long incrBy(final byte[] key, final long increment) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.incrBy(key, increment));
    }
    
    @Override
    public double incrByFloat(final byte[] key, final double increment) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.incrByFloat(key, increment));
    }
    
    @Override
    public long incr(final byte[] key) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.incr(key));
    }
    
    @Override
    public long append(final byte[] key, final byte[] value) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.append(key, value));
    }
    
    @Override
    public byte[] substr(final byte[] key, final int start, final int end) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.substr(key, start, end));
    }
    
    @Override
    public long hset(final byte[] key, final byte[] field, final byte[] value) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.hset(key, field, value));
    }
    
    @Override
    public long hset(final byte[] key, final Map<byte[], byte[]> hash) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.hset(key, hash));
    }
    
    @Override
    public byte[] hget(final byte[] key, final byte[] field) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.hget(key, field));
    }
    
    @Override
    public long hsetnx(final byte[] key, final byte[] field, final byte[] value) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.hsetnx(key, field, value));
    }
    
    @Override
    public String hmset(final byte[] key, final Map<byte[], byte[]> hash) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.hmset(key, hash));
    }
    
    @Override
    public List<byte[]> hmget(final byte[] key, final byte[]... fields) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.hmget(key, fields));
    }
    
    @Override
    public long hincrBy(final byte[] key, final byte[] field, final long value) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.hincrBy(key, field, value));
    }
    
    @Override
    public double hincrByFloat(final byte[] key, final byte[] field, final double value) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.hincrByFloat(key, field, value));
    }
    
    @Override
    public boolean hexists(final byte[] key, final byte[] field) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.hexists(key, field));
    }
    
    @Override
    public long hdel(final byte[] key, final byte[]... fields) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.hdel(key, fields));
    }
    
    @Override
    public long hlen(final byte[] key) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.hlen(key));
    }
    
    @Override
    public Set<byte[]> hkeys(final byte[] key) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.hkeys(key));
    }
    
    @Override
    public List<byte[]> hvals(final byte[] key) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.hvals(key));
    }
    
    @Override
    public Map<byte[], byte[]> hgetAll(final byte[] key) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.hgetAll(key));
    }
    
    @Override
    public byte[] hrandfield(final byte[] key) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.hrandfield(key));
    }
    
    @Override
    public List<byte[]> hrandfield(final byte[] key, final long count) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.hrandfield(key, count));
    }
    
    @Override
    public Map<byte[], byte[]> hrandfieldWithValues(final byte[] key, final long count) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.hrandfieldWithValues(key, count));
    }
    
    @Override
    public long rpush(final byte[] key, final byte[]... strings) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.rpush(key, strings));
    }
    
    @Override
    public long lpush(final byte[] key, final byte[]... strings) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.lpush(key, strings));
    }
    
    @Override
    public long llen(final byte[] key) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.llen(key));
    }
    
    @Override
    public List<byte[]> lrange(final byte[] key, final long start, final long stop) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.lrange(key, start, stop));
    }
    
    @Override
    public String ltrim(final byte[] key, final long start, final long stop) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.ltrim(key, start, stop));
    }
    
    @Override
    public byte[] lindex(final byte[] key, final long index) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.lindex(key, index));
    }
    
    @Override
    public String lset(final byte[] key, final long index, final byte[] value) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.lset(key, index, value));
    }
    
    @Override
    public long lrem(final byte[] key, final long count, final byte[] value) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.lrem(key, count, value));
    }
    
    @Override
    public byte[] lpop(final byte[] key) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.lpop(key));
    }
    
    @Override
    public List<byte[]> lpop(final byte[] key, final int count) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.lpop(key, count));
    }
    
    @Override
    public Long lpos(final byte[] key, final byte[] element) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.lpos(key, element));
    }
    
    @Override
    public Long lpos(final byte[] key, final byte[] element, final LPosParams params) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.lpos(key, element, params));
    }
    
    @Override
    public List<Long> lpos(final byte[] key, final byte[] element, final LPosParams params, final long count) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.lpos(key, element, params, count));
    }
    
    @Override
    public byte[] rpop(final byte[] key) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.rpop(key));
    }
    
    @Override
    public List<byte[]> rpop(final byte[] key, final int count) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.rpop(key, count));
    }
    
    @Override
    public byte[] rpoplpush(final byte[] srckey, final byte[] dstkey) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.rpoplpush(srckey, dstkey));
    }
    
    @Override
    public long sadd(final byte[] key, final byte[]... members) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.sadd(key, members));
    }
    
    @Override
    public Set<byte[]> smembers(final byte[] key) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.smembers(key));
    }
    
    @Override
    public long srem(final byte[] key, final byte[]... members) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.srem(key, members));
    }
    
    @Override
    public byte[] spop(final byte[] key) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.spop(key));
    }
    
    @Override
    public Set<byte[]> spop(final byte[] key, final long count) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.spop(key, count));
    }
    
    @Override
    public long smove(final byte[] srckey, final byte[] dstkey, final byte[] member) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.smove(srckey, dstkey, member));
    }
    
    @Override
    public long scard(final byte[] key) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.scard(key));
    }
    
    @Override
    public boolean sismember(final byte[] key, final byte[] member) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.sismember(key, member));
    }
    
    @Override
    public List<Boolean> smismember(final byte[] key, final byte[]... members) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.smismember(key, members));
    }
    
    @Override
    public Set<byte[]> sinter(final byte[]... keys) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.sinter(keys));
    }
    
    @Override
    public long sinterstore(final byte[] dstkey, final byte[]... keys) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.sinterstore(dstkey, keys));
    }
    
    @Override
    public long sintercard(final byte[]... keys) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.sintercard(keys));
    }
    
    @Override
    public long sintercard(final int limit, final byte[]... keys) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.sintercard(limit, keys));
    }
    
    @Override
    public Set<byte[]> sunion(final byte[]... keys) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.sunion(keys));
    }
    
    @Override
    public long sunionstore(final byte[] dstkey, final byte[]... keys) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.sunionstore(dstkey, keys));
    }
    
    @Override
    public Set<byte[]> sdiff(final byte[]... keys) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.sdiff(keys));
    }
    
    @Override
    public long sdiffstore(final byte[] dstkey, final byte[]... keys) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.sdiffstore(dstkey, keys));
    }
    
    @Override
    public byte[] srandmember(final byte[] key) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.srandmember(key));
    }
    
    @Override
    public List<byte[]> srandmember(final byte[] key, final int count) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.srandmember(key, count));
    }
    
    @Override
    public long zadd(final byte[] key, final double score, final byte[] member) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.zadd(key, score, member));
    }
    
    @Override
    public long zadd(final byte[] key, final double score, final byte[] member, final ZAddParams params) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.zadd(key, score, member, params));
    }
    
    @Override
    public long zadd(final byte[] key, final Map<byte[], Double> scoreMembers) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.zadd(key, scoreMembers));
    }
    
    @Override
    public long zadd(final byte[] key, final Map<byte[], Double> scoreMembers, final ZAddParams params) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.zadd(key, scoreMembers, params));
    }
    
    @Override
    public Double zaddIncr(final byte[] key, final double score, final byte[] member, final ZAddParams params) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.zaddIncr(key, score, member, params));
    }
    
    @Override
    public List<byte[]> zrange(final byte[] key, final long start, final long stop) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.zrange(key, start, stop));
    }
    
    @Override
    public long zrem(final byte[] key, final byte[]... members) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.zrem(key, members));
    }
    
    @Override
    public double zincrby(final byte[] key, final double increment, final byte[] member) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.zincrby(key, increment, member));
    }
    
    @Override
    public Double zincrby(final byte[] key, final double increment, final byte[] member, final ZIncrByParams params) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.zincrby(key, increment, member, params));
    }
    
    @Override
    public Long zrank(final byte[] key, final byte[] member) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.zrank(key, member));
    }
    
    @Override
    public Long zrevrank(final byte[] key, final byte[] member) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.zrevrank(key, member));
    }
    
    @Override
    public List<byte[]> zrevrange(final byte[] key, final long start, final long stop) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.zrevrange(key, start, stop));
    }
    
    @Override
    public List<Tuple> zrangeWithScores(final byte[] key, final long start, final long stop) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.zrangeWithScores(key, start, stop));
    }
    
    @Override
    public List<Tuple> zrevrangeWithScores(final byte[] key, final long start, final long stop) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.zrevrangeWithScores(key, start, stop));
    }
    
    @Override
    public List<byte[]> zrange(final byte[] key, final ZRangeParams zRangeParams) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.zrange(key, zRangeParams));
    }
    
    @Override
    public List<Tuple> zrangeWithScores(final byte[] key, final ZRangeParams zRangeParams) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.zrangeWithScores(key, zRangeParams));
    }
    
    @Override
    public long zrangestore(final byte[] dest, final byte[] src, final ZRangeParams zRangeParams) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.zrangestore(dest, src, zRangeParams));
    }
    
    @Override
    public byte[] zrandmember(final byte[] key) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.zrandmember(key));
    }
    
    @Override
    public List<byte[]> zrandmember(final byte[] key, final long count) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.zrandmember(key, count));
    }
    
    @Override
    public List<Tuple> zrandmemberWithScores(final byte[] key, final long count) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.zrandmemberWithScores(key, count));
    }
    
    @Override
    public long zcard(final byte[] key) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.zcard(key));
    }
    
    @Override
    public Double zscore(final byte[] key, final byte[] member) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.zscore(key, member));
    }
    
    @Override
    public List<Double> zmscore(final byte[] key, final byte[]... members) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.zmscore(key, members));
    }
    
    @Override
    public Tuple zpopmax(final byte[] key) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.zpopmax(key));
    }
    
    @Override
    public List<Tuple> zpopmax(final byte[] key, final int count) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.zpopmax(key, count));
    }
    
    @Override
    public Tuple zpopmin(final byte[] key) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.zpopmin(key));
    }
    
    @Override
    public List<Tuple> zpopmin(final byte[] key, final int count) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.zpopmin(key, count));
    }
    
    public String watch(final byte[]... keys) {
        this.checkIsInMultiOrPipeline();
        this.connection.sendCommand(Protocol.Command.WATCH, keys);
        final String status = this.connection.getStatusCodeReply();
        this.isInWatch = true;
        return status;
    }
    
    public String unwatch() {
        this.checkIsInMultiOrPipeline();
        this.connection.sendCommand(Protocol.Command.UNWATCH);
        return this.connection.getStatusCodeReply();
    }
    
    @Override
    public List<byte[]> sort(final byte[] key) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.sort(key));
    }
    
    @Override
    public List<byte[]> sort(final byte[] key, final SortingParams sortingParams) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.sort(key, sortingParams));
    }
    
    @Override
    public long sort(final byte[] key, final SortingParams sortingParams, final byte[] dstkey) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.sort(key, sortingParams, dstkey));
    }
    
    @Override
    public long sort(final byte[] key, final byte[] dstkey) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.sort(key, dstkey));
    }
    
    @Override
    public List<byte[]> sortReadonly(final byte[] key, final SortingParams sortingParams) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.sortReadonly(key, sortingParams));
    }
    
    @Override
    public byte[] lmove(final byte[] srcKey, final byte[] dstKey, final ListDirection from, final ListDirection to) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.lmove(srcKey, dstKey, from, to));
    }
    
    @Override
    public byte[] blmove(final byte[] srcKey, final byte[] dstKey, final ListDirection from, final ListDirection to, final double timeout) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.blmove(srcKey, dstKey, from, to, timeout));
    }
    
    @Override
    public List<byte[]> blpop(final int timeout, final byte[]... keys) {
        return this.connection.executeCommand(this.commandObjects.blpop(timeout, keys));
    }
    
    @Override
    public List<byte[]> blpop(final double timeout, final byte[]... keys) {
        return this.connection.executeCommand(this.commandObjects.blpop(timeout, keys));
    }
    
    @Override
    public List<byte[]> brpop(final int timeout, final byte[]... keys) {
        return this.connection.executeCommand(this.commandObjects.brpop(timeout, keys));
    }
    
    @Override
    public List<byte[]> brpop(final double timeout, final byte[]... keys) {
        return this.connection.executeCommand(this.commandObjects.brpop(timeout, keys));
    }
    
    @Override
    public KeyValue<byte[], List<byte[]>> lmpop(final ListDirection direction, final byte[]... keys) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.lmpop(direction, keys));
    }
    
    @Override
    public KeyValue<byte[], List<byte[]>> lmpop(final ListDirection direction, final int count, final byte[]... keys) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.lmpop(direction, count, keys));
    }
    
    @Override
    public KeyValue<byte[], List<byte[]>> blmpop(final long timeout, final ListDirection direction, final byte[]... keys) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.blmpop(timeout, direction, keys));
    }
    
    @Override
    public KeyValue<byte[], List<byte[]>> blmpop(final long timeout, final ListDirection direction, final int count, final byte[]... keys) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.blmpop(timeout, direction, count, keys));
    }
    
    @Override
    public List<byte[]> bzpopmax(final double timeout, final byte[]... keys) {
        return this.connection.executeCommand(this.commandObjects.bzpopmax(timeout, keys));
    }
    
    @Override
    public List<byte[]> bzpopmin(final double timeout, final byte[]... keys) {
        return this.connection.executeCommand(this.commandObjects.bzpopmin(timeout, keys));
    }
    
    @Override
    public String auth(final String password) {
        this.checkIsInMultiOrPipeline();
        this.connection.sendCommand(Protocol.Command.AUTH, password);
        return this.connection.getStatusCodeReply();
    }
    
    @Override
    public String auth(final String user, final String password) {
        this.checkIsInMultiOrPipeline();
        this.connection.sendCommand(Protocol.Command.AUTH, user, password);
        return this.connection.getStatusCodeReply();
    }
    
    @Override
    public long zcount(final byte[] key, final double min, final double max) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.zcount(key, min, max));
    }
    
    @Override
    public long zcount(final byte[] key, final byte[] min, final byte[] max) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.zcount(key, min, max));
    }
    
    @Override
    public Set<byte[]> zdiff(final byte[]... keys) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.zdiff(keys));
    }
    
    @Override
    public Set<Tuple> zdiffWithScores(final byte[]... keys) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.zdiffWithScores(keys));
    }
    
    @Override
    public long zdiffStore(final byte[] dstkey, final byte[]... keys) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.zdiffStore(dstkey, keys));
    }
    
    @Override
    public List<byte[]> zrangeByScore(final byte[] key, final double min, final double max) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.zrangeByScore(key, min, max));
    }
    
    @Override
    public List<byte[]> zrangeByScore(final byte[] key, final byte[] min, final byte[] max) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.zrangeByScore(key, min, max));
    }
    
    @Override
    public List<byte[]> zrangeByScore(final byte[] key, final double min, final double max, final int offset, final int count) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.zrangeByScore(key, min, max, offset, count));
    }
    
    @Override
    public List<byte[]> zrangeByScore(final byte[] key, final byte[] min, final byte[] max, final int offset, final int count) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.zrangeByScore(key, min, max, offset, count));
    }
    
    @Override
    public List<Tuple> zrangeByScoreWithScores(final byte[] key, final double min, final double max) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.zrangeByScoreWithScores(key, min, max));
    }
    
    @Override
    public List<Tuple> zrangeByScoreWithScores(final byte[] key, final byte[] min, final byte[] max) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.zrangeByScoreWithScores(key, min, max));
    }
    
    @Override
    public List<Tuple> zrangeByScoreWithScores(final byte[] key, final double min, final double max, final int offset, final int count) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.zrangeByScoreWithScores(key, min, max, offset, count));
    }
    
    @Override
    public List<Tuple> zrangeByScoreWithScores(final byte[] key, final byte[] min, final byte[] max, final int offset, final int count) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.zrangeByScoreWithScores(key, min, max, offset, count));
    }
    
    @Override
    public List<byte[]> zrevrangeByScore(final byte[] key, final double max, final double min) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.zrevrangeByScore(key, max, min));
    }
    
    @Override
    public List<byte[]> zrevrangeByScore(final byte[] key, final byte[] max, final byte[] min) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.zrevrangeByScore(key, max, min));
    }
    
    @Override
    public List<byte[]> zrevrangeByScore(final byte[] key, final double max, final double min, final int offset, final int count) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.zrevrangeByScore(key, max, min, offset, count));
    }
    
    @Override
    public List<byte[]> zrevrangeByScore(final byte[] key, final byte[] max, final byte[] min, final int offset, final int count) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.zrevrangeByScore(key, max, min, offset, count));
    }
    
    @Override
    public List<Tuple> zrevrangeByScoreWithScores(final byte[] key, final double max, final double min) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.zrevrangeByScoreWithScores(key, max, min));
    }
    
    @Override
    public List<Tuple> zrevrangeByScoreWithScores(final byte[] key, final double max, final double min, final int offset, final int count) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.zrevrangeByScoreWithScores(key, max, min, offset, count));
    }
    
    @Override
    public List<Tuple> zrevrangeByScoreWithScores(final byte[] key, final byte[] max, final byte[] min) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.zrevrangeByScoreWithScores(key, max, min));
    }
    
    @Override
    public List<Tuple> zrevrangeByScoreWithScores(final byte[] key, final byte[] max, final byte[] min, final int offset, final int count) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.zrevrangeByScoreWithScores(key, max, min, offset, count));
    }
    
    @Override
    public long zremrangeByRank(final byte[] key, final long start, final long stop) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.zremrangeByRank(key, start, stop));
    }
    
    @Override
    public long zremrangeByScore(final byte[] key, final double min, final double max) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.zremrangeByScore(key, min, max));
    }
    
    @Override
    public long zremrangeByScore(final byte[] key, final byte[] min, final byte[] max) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.zremrangeByScore(key, min, max));
    }
    
    @Override
    public Set<byte[]> zunion(final ZParams params, final byte[]... keys) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.zunion(params, keys));
    }
    
    @Override
    public Set<Tuple> zunionWithScores(final ZParams params, final byte[]... keys) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.zunionWithScores(params, keys));
    }
    
    @Override
    public long zunionstore(final byte[] dstkey, final byte[]... sets) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.zunionstore(dstkey, sets));
    }
    
    @Override
    public long zunionstore(final byte[] dstkey, final ZParams params, final byte[]... sets) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.zunionstore(dstkey, params, sets));
    }
    
    @Override
    public Set<byte[]> zinter(final ZParams params, final byte[]... keys) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.zinter(params, keys));
    }
    
    @Override
    public Set<Tuple> zinterWithScores(final ZParams params, final byte[]... keys) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.zinterWithScores(params, keys));
    }
    
    @Override
    public long zinterstore(final byte[] dstkey, final byte[]... sets) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.zinterstore(dstkey, sets));
    }
    
    @Override
    public long zinterstore(final byte[] dstkey, final ZParams params, final byte[]... sets) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.zinterstore(dstkey, params, sets));
    }
    
    @Override
    public long zintercard(final byte[]... keys) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.zintercard(keys));
    }
    
    @Override
    public long zintercard(final long limit, final byte[]... keys) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.zintercard(limit, keys));
    }
    
    @Override
    public long zlexcount(final byte[] key, final byte[] min, final byte[] max) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.zlexcount(key, min, max));
    }
    
    @Override
    public List<byte[]> zrangeByLex(final byte[] key, final byte[] min, final byte[] max) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.zrangeByLex(key, min, max));
    }
    
    @Override
    public List<byte[]> zrangeByLex(final byte[] key, final byte[] min, final byte[] max, final int offset, final int count) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.zrangeByLex(key, min, max, offset, count));
    }
    
    @Override
    public List<byte[]> zrevrangeByLex(final byte[] key, final byte[] max, final byte[] min) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.zrevrangeByLex(key, max, min));
    }
    
    @Override
    public List<byte[]> zrevrangeByLex(final byte[] key, final byte[] max, final byte[] min, final int offset, final int count) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.zrevrangeByLex(key, max, min, offset, count));
    }
    
    @Override
    public long zremrangeByLex(final byte[] key, final byte[] min, final byte[] max) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.zremrangeByLex(key, min, max));
    }
    
    @Override
    public KeyValue<byte[], List<Tuple>> zmpop(final SortedSetOption option, final byte[]... keys) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.zmpop(option, keys));
    }
    
    @Override
    public KeyValue<byte[], List<Tuple>> zmpop(final SortedSetOption option, final int count, final byte[]... keys) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.zmpop(option, count, keys));
    }
    
    @Override
    public KeyValue<byte[], List<Tuple>> bzmpop(final long timeout, final SortedSetOption option, final byte[]... keys) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.bzmpop(timeout, option, keys));
    }
    
    @Override
    public KeyValue<byte[], List<Tuple>> bzmpop(final long timeout, final SortedSetOption option, final int count, final byte[]... keys) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.bzmpop(timeout, option, count, keys));
    }
    
    @Override
    public String save() {
        this.connection.sendCommand(Protocol.Command.SAVE);
        return this.connection.getStatusCodeReply();
    }
    
    @Override
    public String bgsave() {
        this.connection.sendCommand(Protocol.Command.BGSAVE);
        return this.connection.getStatusCodeReply();
    }
    
    @Override
    public String bgsaveSchedule() {
        this.connection.sendCommand(Protocol.Command.BGSAVE, Protocol.Keyword.SCHEDULE);
        return this.connection.getStatusCodeReply();
    }
    
    @Override
    public String bgrewriteaof() {
        this.connection.sendCommand(Protocol.Command.BGREWRITEAOF);
        return this.connection.getStatusCodeReply();
    }
    
    @Override
    public long lastsave() {
        this.connection.sendCommand(Protocol.Command.LASTSAVE);
        return this.connection.getIntegerReply();
    }
    
    @Override
    public void shutdown() throws JedisException {
        this.connection.sendCommand(Protocol.Command.SHUTDOWN);
        try {
            throw new JedisException(this.connection.getStatusCodeReply());
        }
        catch (final JedisConnectionException jce) {
            this.connection.setBroken();
        }
    }
    
    @Deprecated
    @Override
    public void shutdown(final SaveMode saveMode) throws JedisException {
        this.connection.sendCommand(Protocol.Command.SHUTDOWN, new byte[][] { saveMode.getRaw() });
        try {
            throw new JedisException(this.connection.getStatusCodeReply());
        }
        catch (final JedisConnectionException jce) {
            this.connection.setBroken();
        }
    }
    
    @Override
    public void shutdown(final ShutdownParams shutdownParams) throws JedisException {
        this.connection.sendCommand(new CommandArguments(Protocol.Command.SHUTDOWN).addParams(shutdownParams));
        try {
            throw new JedisException(this.connection.getStatusCodeReply());
        }
        catch (final JedisConnectionException jce) {
            this.connection.setBroken();
        }
    }
    
    @Override
    public String shutdownAbort() {
        this.connection.sendCommand(Protocol.Command.SHUTDOWN, Protocol.Keyword.ABORT);
        return this.connection.getStatusCodeReply();
    }
    
    @Override
    public String info() {
        this.connection.sendCommand(Protocol.Command.INFO);
        return this.connection.getBulkReply();
    }
    
    @Override
    public String info(final String section) {
        this.connection.sendCommand(Protocol.Command.INFO, section);
        return this.connection.getBulkReply();
    }
    
    public void monitor(final JedisMonitor jedisMonitor) {
        this.connection.sendCommand(Protocol.Command.MONITOR);
        this.connection.getStatusCodeReply();
        jedisMonitor.proceed(this.connection);
    }
    
    @Deprecated
    @Override
    public String slaveof(final String host, final int port) {
        this.connection.sendCommand(Protocol.Command.SLAVEOF, new byte[][] { SafeEncoder.encode(host), Protocol.toByteArray(port) });
        return this.connection.getStatusCodeReply();
    }
    
    @Deprecated
    @Override
    public String slaveofNoOne() {
        this.connection.sendCommand(Protocol.Command.SLAVEOF, new byte[][] { Protocol.Keyword.NO.getRaw(), Protocol.Keyword.ONE.getRaw() });
        return this.connection.getStatusCodeReply();
    }
    
    @Override
    public String replicaof(final String host, final int port) {
        this.connection.sendCommand(Protocol.Command.REPLICAOF, new byte[][] { SafeEncoder.encode(host), Protocol.toByteArray(port) });
        return this.connection.getStatusCodeReply();
    }
    
    @Override
    public String replicaofNoOne() {
        this.connection.sendCommand(Protocol.Command.REPLICAOF, new byte[][] { Protocol.Keyword.NO.getRaw(), Protocol.Keyword.ONE.getRaw() });
        return this.connection.getStatusCodeReply();
    }
    
    @Override
    public List<Object> roleBinary() {
        this.checkIsInMultiOrPipeline();
        this.connection.sendCommand(Protocol.Command.ROLE);
        return BuilderFactory.RAW_OBJECT_LIST.build(this.connection.getOne());
    }
    
    @Override
    public List<byte[]> configGet(final byte[] pattern) {
        this.checkIsInMultiOrPipeline();
        this.connection.sendCommand(Protocol.Command.CONFIG, new byte[][] { Protocol.Keyword.GET.getRaw(), pattern });
        return this.connection.getBinaryMultiBulkReply();
    }
    
    @Override
    public List<byte[]> configGet(final byte[]... patterns) {
        this.checkIsInMultiOrPipeline();
        this.connection.sendCommand(Protocol.Command.CONFIG, joinParameters(Protocol.Keyword.GET.getRaw(), patterns));
        return this.connection.getBinaryMultiBulkReply();
    }
    
    @Override
    public String configResetStat() {
        this.checkIsInMultiOrPipeline();
        this.connection.sendCommand(Protocol.Command.CONFIG, Protocol.Keyword.RESETSTAT);
        return this.connection.getStatusCodeReply();
    }
    
    @Override
    public String configRewrite() {
        this.checkIsInMultiOrPipeline();
        this.connection.sendCommand(Protocol.Command.CONFIG, Protocol.Keyword.REWRITE);
        return this.connection.getStatusCodeReply();
    }
    
    @Override
    public String configSet(final byte[] parameter, final byte[] value) {
        this.checkIsInMultiOrPipeline();
        this.connection.sendCommand(Protocol.Command.CONFIG, new byte[][] { Protocol.Keyword.SET.getRaw(), parameter, value });
        return this.connection.getStatusCodeReply();
    }
    
    @Override
    public String configSet(final byte[]... parameterValues) {
        this.checkIsInMultiOrPipeline();
        this.connection.sendCommand(Protocol.Command.CONFIG, joinParameters(Protocol.Keyword.SET.getRaw(), parameterValues));
        return this.connection.getStatusCodeReply();
    }
    
    @Override
    public long strlen(final byte[] key) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.strlen(key));
    }
    
    @Deprecated
    @Override
    public LCSMatchResult strAlgoLCSKeys(final byte[] keyA, final byte[] keyB, final StrAlgoLCSParams params) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.strAlgoLCSKeys(keyA, keyB, params));
    }
    
    @Deprecated
    public LCSMatchResult strAlgoLCSStrings(final byte[] strA, final byte[] strB, final StrAlgoLCSParams params) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.strAlgoLCSStrings(strA, strB, params));
    }
    
    @Override
    public LCSMatchResult lcs(final byte[] keyA, final byte[] keyB, final LCSParams params) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.lcs(keyA, keyB, params));
    }
    
    @Override
    public long lpushx(final byte[] key, final byte[]... strings) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.lpushx(key, strings));
    }
    
    @Override
    public long persist(final byte[] key) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.persist(key));
    }
    
    @Override
    public long rpushx(final byte[] key, final byte[]... strings) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.rpushx(key, strings));
    }
    
    @Override
    public byte[] echo(final byte[] string) {
        this.checkIsInMultiOrPipeline();
        this.connection.sendCommand(Protocol.Command.ECHO, new byte[][] { string });
        return this.connection.getBinaryBulkReply();
    }
    
    @Override
    public long linsert(final byte[] key, final ListPosition where, final byte[] pivot, final byte[] value) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.linsert(key, where, pivot, value));
    }
    
    @Override
    public byte[] brpoplpush(final byte[] source, final byte[] destination, final int timeout) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.brpoplpush(source, destination, timeout));
    }
    
    @Override
    public boolean setbit(final byte[] key, final long offset, final boolean value) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.setbit(key, offset, value));
    }
    
    @Override
    public boolean getbit(final byte[] key, final long offset) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.getbit(key, offset));
    }
    
    @Override
    public long bitpos(final byte[] key, final boolean value) {
        return this.bitpos(key, value, new BitPosParams());
    }
    
    @Override
    public long bitpos(final byte[] key, final boolean value, final BitPosParams params) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.bitpos(key, value, params));
    }
    
    @Override
    public long setrange(final byte[] key, final long offset, final byte[] value) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.setrange(key, offset, value));
    }
    
    @Override
    public byte[] getrange(final byte[] key, final long startOffset, final long endOffset) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.getrange(key, startOffset, endOffset));
    }
    
    public long publish(final byte[] channel, final byte[] message) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.publish(channel, message));
    }
    
    public void subscribe(final BinaryJedisPubSub jedisPubSub, final byte[]... channels) {
        jedisPubSub.proceed(this.connection, channels);
    }
    
    public void psubscribe(final BinaryJedisPubSub jedisPubSub, final byte[]... patterns) {
        jedisPubSub.proceedWithPatterns(this.connection, patterns);
    }
    
    @Override
    public Object eval(final byte[] script, final List<byte[]> keys, final List<byte[]> args) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.eval(script, keys, args));
    }
    
    @Override
    public Object evalReadonly(final byte[] script, final List<byte[]> keys, final List<byte[]> args) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.evalReadonly(script, keys, args));
    }
    
    protected static byte[][] getParamsWithBinary(final List<byte[]> keys, final List<byte[]> args) {
        final int keyCount = keys.size();
        final int argCount = args.size();
        final byte[][] params = new byte[keyCount + argCount][];
        for (int i = 0; i < keyCount; ++i) {
            params[i] = keys.get(i);
        }
        for (int i = 0; i < argCount; ++i) {
            params[keyCount + i] = args.get(i);
        }
        return params;
    }
    
    @Override
    public Object eval(final byte[] script, final int keyCount, final byte[]... params) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.eval(script, keyCount, params));
    }
    
    @Override
    public Object eval(final byte[] script) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.eval(script));
    }
    
    @Override
    public Object evalsha(final byte[] sha1) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.evalsha(sha1));
    }
    
    @Override
    public Object evalsha(final byte[] sha1, final List<byte[]> keys, final List<byte[]> args) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.evalsha(sha1, keys, args));
    }
    
    @Override
    public Object evalshaReadonly(final byte[] sha1, final List<byte[]> keys, final List<byte[]> args) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.evalshaReadonly(sha1, keys, args));
    }
    
    @Override
    public Object evalsha(final byte[] sha1, final int keyCount, final byte[]... params) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.evalsha(sha1, keyCount, params));
    }
    
    @Override
    public String scriptFlush() {
        this.connection.sendCommand(Protocol.Command.SCRIPT, Protocol.Keyword.FLUSH);
        return this.connection.getStatusCodeReply();
    }
    
    @Override
    public String scriptFlush(final FlushMode flushMode) {
        this.connection.sendCommand(Protocol.Command.SCRIPT, new byte[][] { Protocol.Keyword.FLUSH.getRaw(), flushMode.getRaw() });
        return this.connection.getStatusCodeReply();
    }
    
    @Override
    public Boolean scriptExists(final byte[] sha1) {
        final byte[][] a = { sha1 };
        return this.scriptExists(a).get(0);
    }
    
    @Override
    public List<Boolean> scriptExists(final byte[]... sha1) {
        this.connection.sendCommand(Protocol.Command.SCRIPT, joinParameters(Protocol.Keyword.EXISTS.getRaw(), sha1));
        return BuilderFactory.BOOLEAN_LIST.build(this.connection.getOne());
    }
    
    @Override
    public byte[] scriptLoad(final byte[] script) {
        this.connection.sendCommand(Protocol.Command.SCRIPT, new byte[][] { Protocol.Keyword.LOAD.getRaw(), script });
        return this.connection.getBinaryBulkReply();
    }
    
    @Override
    public String scriptKill() {
        this.connection.sendCommand(Protocol.Command.SCRIPT, Protocol.Keyword.KILL);
        return this.connection.getStatusCodeReply();
    }
    
    @Override
    public String slowlogReset() {
        this.connection.sendCommand(Protocol.Command.SLOWLOG, Protocol.Keyword.RESET);
        return this.connection.getBulkReply();
    }
    
    @Override
    public long slowlogLen() {
        this.connection.sendCommand(Protocol.Command.SLOWLOG, Protocol.Keyword.LEN);
        return this.connection.getIntegerReply();
    }
    
    @Override
    public List<Object> slowlogGetBinary() {
        this.connection.sendCommand(Protocol.Command.SLOWLOG, Protocol.Keyword.GET);
        return this.connection.getObjectMultiBulkReply();
    }
    
    @Override
    public List<Object> slowlogGetBinary(final long entries) {
        this.connection.sendCommand(Protocol.Command.SLOWLOG, new byte[][] { Protocol.Keyword.GET.getRaw(), Protocol.toByteArray(entries) });
        return this.connection.getObjectMultiBulkReply();
    }
    
    @Override
    public Long objectRefcount(final byte[] key) {
        this.connection.sendCommand(Protocol.Command.OBJECT, new byte[][] { Protocol.Keyword.REFCOUNT.getRaw(), key });
        return this.connection.getIntegerReply();
    }
    
    @Override
    public byte[] objectEncoding(final byte[] key) {
        this.connection.sendCommand(Protocol.Command.OBJECT, new byte[][] { Protocol.Keyword.ENCODING.getRaw(), key });
        return this.connection.getBinaryBulkReply();
    }
    
    @Override
    public Long objectIdletime(final byte[] key) {
        this.connection.sendCommand(Protocol.Command.OBJECT, new byte[][] { Protocol.Keyword.IDLETIME.getRaw(), key });
        return this.connection.getIntegerReply();
    }
    
    @Override
    public List<byte[]> objectHelpBinary() {
        this.connection.sendCommand(Protocol.Command.OBJECT, Protocol.Keyword.HELP);
        return this.connection.getBinaryMultiBulkReply();
    }
    
    @Override
    public Long objectFreq(final byte[] key) {
        this.connection.sendCommand(Protocol.Command.OBJECT, new byte[][] { Protocol.Keyword.FREQ.getRaw(), key });
        return this.connection.getIntegerReply();
    }
    
    @Override
    public long bitcount(final byte[] key) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.bitcount(key));
    }
    
    @Override
    public long bitcount(final byte[] key, final long start, final long end) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.bitcount(key, start, end));
    }
    
    @Override
    public long bitcount(final byte[] key, final long start, final long end, final BitCountOption option) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.bitcount(key, start, end, option));
    }
    
    @Override
    public long bitop(final BitOP op, final byte[] destKey, final byte[]... srcKeys) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.bitop(op, destKey, srcKeys));
    }
    
    @Override
    public byte[] dump(final byte[] key) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.dump(key));
    }
    
    @Override
    public String restore(final byte[] key, final long ttl, final byte[] serializedValue) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.restore(key, ttl, serializedValue));
    }
    
    @Override
    public String restore(final byte[] key, final long ttl, final byte[] serializedValue, final RestoreParams params) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.restore(key, ttl, serializedValue, params));
    }
    
    @Override
    public long pttl(final byte[] key) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.pttl(key));
    }
    
    @Override
    public String psetex(final byte[] key, final long milliseconds, final byte[] value) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.psetex(key, milliseconds, value));
    }
    
    @Override
    public byte[] memoryDoctorBinary() {
        this.checkIsInMultiOrPipeline();
        this.connection.sendCommand(Protocol.Command.MEMORY, Protocol.Keyword.DOCTOR);
        return this.connection.getBinaryBulkReply();
    }
    
    @Override
    public Long memoryUsage(final byte[] key) {
        this.checkIsInMultiOrPipeline();
        this.connection.sendCommand(Protocol.Command.MEMORY, new byte[][] { Protocol.Keyword.USAGE.getRaw(), key });
        return this.connection.getIntegerReply();
    }
    
    @Override
    public Long memoryUsage(final byte[] key, final int samples) {
        this.checkIsInMultiOrPipeline();
        this.connection.sendCommand(Protocol.Command.MEMORY, new byte[][] { Protocol.Keyword.USAGE.getRaw(), key, Protocol.Keyword.SAMPLES.getRaw(), Protocol.toByteArray(samples) });
        return this.connection.getIntegerReply();
    }
    
    @Override
    public String failover() {
        this.checkIsInMultiOrPipeline();
        this.connection.sendCommand(Protocol.Command.FAILOVER);
        this.connection.setTimeoutInfinite();
        try {
            return this.connection.getStatusCodeReply();
        }
        finally {
            this.connection.rollbackTimeout();
        }
    }
    
    @Override
    public String failover(final FailoverParams failoverParams) {
        this.checkIsInMultiOrPipeline();
        final CommandArguments args = new ClusterCommandArguments(Protocol.Command.FAILOVER).addParams(failoverParams);
        this.connection.sendCommand(args);
        this.connection.setTimeoutInfinite();
        try {
            return this.connection.getStatusCodeReply();
        }
        finally {
            this.connection.rollbackTimeout();
        }
    }
    
    @Override
    public String failoverAbort() {
        this.checkIsInMultiOrPipeline();
        this.connection.sendCommand(Protocol.Command.FAILOVER, Protocol.Keyword.ABORT);
        return this.connection.getStatusCodeReply();
    }
    
    @Override
    public byte[] aclWhoAmIBinary() {
        this.checkIsInMultiOrPipeline();
        this.connection.sendCommand(Protocol.Command.ACL, Protocol.Keyword.WHOAMI);
        return this.connection.getBinaryBulkReply();
    }
    
    @Override
    public byte[] aclGenPassBinary() {
        this.checkIsInMultiOrPipeline();
        this.connection.sendCommand(Protocol.Command.ACL, Protocol.Keyword.GENPASS);
        return this.connection.getBinaryBulkReply();
    }
    
    @Override
    public byte[] aclGenPassBinary(final int bits) {
        this.checkIsInMultiOrPipeline();
        this.connection.sendCommand(Protocol.Command.ACL, new byte[][] { Protocol.Keyword.GENPASS.getRaw(), Protocol.toByteArray(bits) });
        return this.connection.getBinaryBulkReply();
    }
    
    @Override
    public List<byte[]> aclListBinary() {
        this.checkIsInMultiOrPipeline();
        this.connection.sendCommand(Protocol.Command.ACL, Protocol.Keyword.LIST);
        return this.connection.getBinaryMultiBulkReply();
    }
    
    @Override
    public List<byte[]> aclUsersBinary() {
        this.checkIsInMultiOrPipeline();
        this.connection.sendCommand(Protocol.Command.ACL, Protocol.Keyword.USERS);
        return this.connection.getBinaryMultiBulkReply();
    }
    
    @Override
    public AccessControlUser aclGetUser(final byte[] name) {
        this.checkIsInMultiOrPipeline();
        this.connection.sendCommand(Protocol.Command.ACL, new byte[][] { Protocol.Keyword.GETUSER.getRaw(), name });
        return BuilderFactory.ACCESS_CONTROL_USER.build(this.connection.getObjectMultiBulkReply());
    }
    
    @Override
    public String aclSetUser(final byte[] name) {
        this.checkIsInMultiOrPipeline();
        this.connection.sendCommand(Protocol.Command.ACL, new byte[][] { Protocol.Keyword.SETUSER.getRaw(), name });
        return this.connection.getStatusCodeReply();
    }
    
    @Override
    public String aclSetUser(final byte[] name, final byte[]... keys) {
        this.checkIsInMultiOrPipeline();
        this.connection.sendCommand(Protocol.Command.ACL, joinParameters(Protocol.Keyword.SETUSER.getRaw(), name, keys));
        return this.connection.getStatusCodeReply();
    }
    
    @Override
    public long aclDelUser(final byte[] name) {
        this.checkIsInMultiOrPipeline();
        this.connection.sendCommand(Protocol.Command.ACL, new byte[][] { Protocol.Keyword.DELUSER.getRaw(), name });
        return this.connection.getIntegerReply();
    }
    
    @Override
    public long aclDelUser(final byte[] name, final byte[]... names) {
        this.checkIsInMultiOrPipeline();
        this.connection.sendCommand(Protocol.Command.ACL, joinParameters(Protocol.Keyword.DELUSER.getRaw(), name, names));
        return this.connection.getIntegerReply();
    }
    
    @Override
    public List<byte[]> aclCatBinary() {
        this.checkIsInMultiOrPipeline();
        this.connection.sendCommand(Protocol.Command.ACL, Protocol.Keyword.CAT);
        return this.connection.getBinaryMultiBulkReply();
    }
    
    @Override
    public List<byte[]> aclCat(final byte[] category) {
        this.checkIsInMultiOrPipeline();
        this.connection.sendCommand(Protocol.Command.ACL, new byte[][] { Protocol.Keyword.CAT.getRaw(), category });
        return this.connection.getBinaryMultiBulkReply();
    }
    
    @Override
    public List<byte[]> aclLogBinary() {
        this.checkIsInMultiOrPipeline();
        this.connection.sendCommand(Protocol.Command.ACL, Protocol.Keyword.LOG);
        return this.connection.getBinaryMultiBulkReply();
    }
    
    @Override
    public List<byte[]> aclLogBinary(final int limit) {
        this.checkIsInMultiOrPipeline();
        this.connection.sendCommand(Protocol.Command.ACL, new byte[][] { Protocol.Keyword.LOG.getRaw(), Protocol.toByteArray(limit) });
        return this.connection.getBinaryMultiBulkReply();
    }
    
    @Override
    public String aclLogReset() {
        this.checkIsInMultiOrPipeline();
        this.connection.sendCommand(Protocol.Command.ACL, new byte[][] { Protocol.Keyword.LOG.getRaw(), Protocol.Keyword.RESET.getRaw() });
        return this.connection.getStatusCodeReply();
    }
    
    @Override
    public String clientKill(final byte[] ipPort) {
        this.checkIsInMultiOrPipeline();
        this.connection.sendCommand(Protocol.Command.CLIENT, new byte[][] { Protocol.Keyword.KILL.getRaw(), ipPort });
        return this.connection.getStatusCodeReply();
    }
    
    @Override
    public String clientKill(final String ip, final int port) {
        return this.clientKill(ip + ':' + port);
    }
    
    @Override
    public long clientKill(final ClientKillParams params) {
        this.checkIsInMultiOrPipeline();
        this.connection.sendCommand(Protocol.Command.CLIENT, joinParameters(Protocol.Keyword.KILL.getRaw(), params.getByteParams()));
        return this.connection.getIntegerReply();
    }
    
    @Override
    public byte[] clientGetnameBinary() {
        this.checkIsInMultiOrPipeline();
        this.connection.sendCommand(Protocol.Command.CLIENT, Protocol.Keyword.GETNAME);
        return this.connection.getBinaryBulkReply();
    }
    
    @Override
    public byte[] clientListBinary() {
        this.checkIsInMultiOrPipeline();
        this.connection.sendCommand(Protocol.Command.CLIENT, Protocol.Keyword.LIST);
        return this.connection.getBinaryBulkReply();
    }
    
    @Override
    public byte[] clientListBinary(final ClientType type) {
        this.checkIsInMultiOrPipeline();
        this.connection.sendCommand(Protocol.Command.CLIENT, new byte[][] { Protocol.Keyword.LIST.getRaw(), type.getRaw() });
        return this.connection.getBinaryBulkReply();
    }
    
    @Override
    public byte[] clientListBinary(final long... clientIds) {
        this.checkIsInMultiOrPipeline();
        this.connection.sendCommand(Protocol.Command.CLIENT, this.clientListParams(clientIds));
        return this.connection.getBinaryBulkReply();
    }
    
    private byte[][] clientListParams(final long... clientIds) {
        final byte[][] params = new byte[2 + clientIds.length][];
        int index = 0;
        params[index++] = Protocol.Keyword.LIST.getRaw();
        params[index++] = Protocol.Keyword.ID.getRaw();
        for (final long clientId : clientIds) {
            params[index++] = Protocol.toByteArray(clientId);
        }
        return params;
    }
    
    @Override
    public byte[] clientInfoBinary() {
        this.checkIsInMultiOrPipeline();
        this.connection.sendCommand(Protocol.Command.CLIENT, Protocol.Keyword.INFO);
        return this.connection.getBinaryBulkReply();
    }
    
    @Override
    public String clientSetname(final byte[] name) {
        this.checkIsInMultiOrPipeline();
        this.connection.sendCommand(Protocol.Command.CLIENT, new byte[][] { Protocol.Keyword.SETNAME.getRaw(), name });
        return this.connection.getBulkReply();
    }
    
    @Override
    public long clientId() {
        this.checkIsInMultiOrPipeline();
        this.connection.sendCommand(Protocol.Command.CLIENT, Protocol.Keyword.ID);
        return this.connection.getIntegerReply();
    }
    
    @Override
    public long clientUnblock(final long clientId) {
        this.checkIsInMultiOrPipeline();
        this.connection.sendCommand(Protocol.Command.CLIENT, new byte[][] { Protocol.Keyword.UNBLOCK.getRaw(), Protocol.toByteArray(clientId) });
        return this.connection.getIntegerReply();
    }
    
    @Override
    public long clientUnblock(final long clientId, final UnblockType unblockType) {
        this.checkIsInMultiOrPipeline();
        this.connection.sendCommand(Protocol.Command.CLIENT, new byte[][] { Protocol.Keyword.UNBLOCK.getRaw(), Protocol.toByteArray(clientId), unblockType.getRaw() });
        return this.connection.getIntegerReply();
    }
    
    @Override
    public String clientPause(final long timeout) {
        this.checkIsInMultiOrPipeline();
        this.connection.sendCommand(Protocol.Command.CLIENT, new byte[][] { Protocol.Keyword.PAUSE.getRaw(), Protocol.toByteArray(timeout) });
        return this.connection.getBulkReply();
    }
    
    @Override
    public String clientPause(final long timeout, final ClientPauseMode mode) {
        this.checkIsInMultiOrPipeline();
        this.connection.sendCommand(Protocol.Command.CLIENT, new byte[][] { Protocol.Keyword.PAUSE.getRaw(), Protocol.toByteArray(timeout), mode.getRaw() });
        return this.connection.getBulkReply();
    }
    
    @Override
    public String clientNoEvictOn() {
        this.checkIsInMultiOrPipeline();
        this.connection.sendCommand(Protocol.Command.CLIENT, "NO-EVICT", "ON");
        return this.connection.getBulkReply();
    }
    
    @Override
    public String clientNoEvictOff() {
        this.checkIsInMultiOrPipeline();
        this.connection.sendCommand(Protocol.Command.CLIENT, "NO-EVICT", "OFF");
        return this.connection.getBulkReply();
    }
    
    public List<String> time() {
        this.checkIsInMultiOrPipeline();
        this.connection.sendCommand(Protocol.Command.TIME);
        return this.connection.getMultiBulkReply();
    }
    
    @Override
    public String migrate(final String host, final int port, final byte[] key, final int destinationDb, final int timeout) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.migrate(host, port, key, destinationDb, timeout));
    }
    
    @Override
    public String migrate(final String host, final int port, final int destinationDB, final int timeout, final MigrateParams params, final byte[]... keys) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.migrate(host, port, destinationDB, timeout, params, keys));
    }
    
    @Override
    public String migrate(final String host, final int port, final byte[] key, final int timeout) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.migrate(host, port, key, timeout));
    }
    
    @Override
    public String migrate(final String host, final int port, final int timeout, final MigrateParams params, final byte[]... keys) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.migrate(host, port, timeout, params, keys));
    }
    
    @Override
    public long waitReplicas(final int replicas, final long timeout) {
        this.checkIsInMultiOrPipeline();
        this.connection.sendCommand(Protocol.Command.WAIT, new byte[][] { Protocol.toByteArray(replicas), Protocol.toByteArray(timeout) });
        return this.connection.getIntegerReply();
    }
    
    @Override
    public long pfadd(final byte[] key, final byte[]... elements) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.pfadd(key, elements));
    }
    
    @Override
    public long pfcount(final byte[] key) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.pfcount(key));
    }
    
    @Override
    public String pfmerge(final byte[] destkey, final byte[]... sourcekeys) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.pfmerge(destkey, sourcekeys));
    }
    
    @Override
    public long pfcount(final byte[]... keys) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.pfcount(keys));
    }
    
    @Override
    public ScanResult<byte[]> scan(final byte[] cursor) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.scan(cursor));
    }
    
    @Override
    public ScanResult<byte[]> scan(final byte[] cursor, final ScanParams params) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.scan(cursor, params));
    }
    
    @Override
    public ScanResult<byte[]> scan(final byte[] cursor, final ScanParams params, final byte[] type) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.scan(cursor, params, type));
    }
    
    @Override
    public ScanResult<Map.Entry<byte[], byte[]>> hscan(final byte[] key, final byte[] cursor) {
        return this.hscan(key, cursor, new ScanParams());
    }
    
    @Override
    public ScanResult<Map.Entry<byte[], byte[]>> hscan(final byte[] key, final byte[] cursor, final ScanParams params) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.hscan(key, cursor, params));
    }
    
    @Override
    public ScanResult<byte[]> sscan(final byte[] key, final byte[] cursor) {
        return this.sscan(key, cursor, new ScanParams());
    }
    
    @Override
    public ScanResult<byte[]> sscan(final byte[] key, final byte[] cursor, final ScanParams params) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.sscan(key, cursor, params));
    }
    
    @Override
    public ScanResult<Tuple> zscan(final byte[] key, final byte[] cursor) {
        return this.zscan(key, cursor, new ScanParams());
    }
    
    @Override
    public ScanResult<Tuple> zscan(final byte[] key, final byte[] cursor, final ScanParams params) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.zscan(key, cursor, params));
    }
    
    @Override
    public long geoadd(final byte[] key, final double longitude, final double latitude, final byte[] member) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.geoadd(key, longitude, latitude, member));
    }
    
    @Override
    public long geoadd(final byte[] key, final Map<byte[], GeoCoordinate> memberCoordinateMap) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.geoadd(key, memberCoordinateMap));
    }
    
    @Override
    public long geoadd(final byte[] key, final GeoAddParams params, final Map<byte[], GeoCoordinate> memberCoordinateMap) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.geoadd(key, params, memberCoordinateMap));
    }
    
    @Override
    public Double geodist(final byte[] key, final byte[] member1, final byte[] member2) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.geodist(key, member1, member2));
    }
    
    @Override
    public Double geodist(final byte[] key, final byte[] member1, final byte[] member2, final GeoUnit unit) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.geodist(key, member1, member2, unit));
    }
    
    @Override
    public List<byte[]> geohash(final byte[] key, final byte[]... members) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.geohash(key, members));
    }
    
    @Override
    public List<GeoCoordinate> geopos(final byte[] key, final byte[]... members) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.geopos(key, members));
    }
    
    @Override
    public List<GeoRadiusResponse> georadius(final byte[] key, final double longitude, final double latitude, final double radius, final GeoUnit unit) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.georadius(key, longitude, latitude, radius, unit));
    }
    
    @Override
    public List<GeoRadiusResponse> georadiusReadonly(final byte[] key, final double longitude, final double latitude, final double radius, final GeoUnit unit) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.georadiusReadonly(key, longitude, latitude, radius, unit));
    }
    
    @Override
    public List<GeoRadiusResponse> georadius(final byte[] key, final double longitude, final double latitude, final double radius, final GeoUnit unit, final GeoRadiusParam param) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.georadius(key, longitude, latitude, radius, unit, param));
    }
    
    @Override
    public long georadiusStore(final byte[] key, final double longitude, final double latitude, final double radius, final GeoUnit unit, final GeoRadiusParam param, final GeoRadiusStoreParam storeParam) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.georadiusStore(key, longitude, latitude, radius, unit, param, storeParam));
    }
    
    @Override
    public List<GeoRadiusResponse> georadiusReadonly(final byte[] key, final double longitude, final double latitude, final double radius, final GeoUnit unit, final GeoRadiusParam param) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.georadiusReadonly(key, longitude, latitude, radius, unit, param));
    }
    
    @Override
    public List<GeoRadiusResponse> georadiusByMember(final byte[] key, final byte[] member, final double radius, final GeoUnit unit) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.georadiusByMember(key, member, radius, unit));
    }
    
    @Override
    public List<GeoRadiusResponse> georadiusByMemberReadonly(final byte[] key, final byte[] member, final double radius, final GeoUnit unit) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.georadiusByMemberReadonly(key, member, radius, unit));
    }
    
    @Override
    public List<GeoRadiusResponse> georadiusByMember(final byte[] key, final byte[] member, final double radius, final GeoUnit unit, final GeoRadiusParam param) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.georadiusByMember(key, member, radius, unit, param));
    }
    
    @Override
    public long georadiusByMemberStore(final byte[] key, final byte[] member, final double radius, final GeoUnit unit, final GeoRadiusParam param, final GeoRadiusStoreParam storeParam) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.georadiusByMemberStore(key, member, radius, unit, param, storeParam));
    }
    
    @Override
    public List<GeoRadiusResponse> geosearch(final byte[] key, final byte[] member, final double radius, final GeoUnit unit) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.geosearch(key, member, radius, unit));
    }
    
    @Override
    public List<GeoRadiusResponse> geosearch(final byte[] key, final GeoCoordinate coord, final double radius, final GeoUnit unit) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.geosearch(key, coord, radius, unit));
    }
    
    @Override
    public List<GeoRadiusResponse> geosearch(final byte[] key, final byte[] member, final double width, final double height, final GeoUnit unit) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.geosearch(key, member, width, height, unit));
    }
    
    @Override
    public List<GeoRadiusResponse> geosearch(final byte[] key, final GeoCoordinate coord, final double width, final double height, final GeoUnit unit) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.geosearch(key, coord, width, height, unit));
    }
    
    @Override
    public List<GeoRadiusResponse> geosearch(final byte[] key, final GeoSearchParam params) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.geosearch(key, params));
    }
    
    @Override
    public long geosearchStore(final byte[] dest, final byte[] src, final byte[] member, final double radius, final GeoUnit unit) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.geosearchStore(dest, src, member, radius, unit));
    }
    
    @Override
    public long geosearchStore(final byte[] dest, final byte[] src, final GeoCoordinate coord, final double radius, final GeoUnit unit) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.geosearchStore(dest, src, coord, radius, unit));
    }
    
    @Override
    public long geosearchStore(final byte[] dest, final byte[] src, final byte[] member, final double width, final double height, final GeoUnit unit) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.geosearchStore(dest, src, member, width, height, unit));
    }
    
    @Override
    public long geosearchStore(final byte[] dest, final byte[] src, final GeoCoordinate coord, final double width, final double height, final GeoUnit unit) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.geosearchStore(dest, src, coord, width, height, unit));
    }
    
    @Override
    public long geosearchStore(final byte[] dest, final byte[] src, final GeoSearchParam params) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.geosearchStore(dest, src, params));
    }
    
    @Override
    public long geosearchStoreStoreDist(final byte[] dest, final byte[] src, final GeoSearchParam params) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.geosearchStoreStoreDist(dest, src, params));
    }
    
    @Override
    public List<GeoRadiusResponse> georadiusByMemberReadonly(final byte[] key, final byte[] member, final double radius, final GeoUnit unit, final GeoRadiusParam param) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.georadiusByMemberReadonly(key, member, radius, unit, param));
    }
    
    @Override
    public List<Long> bitfield(final byte[] key, final byte[]... arguments) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.bitfield(key, arguments));
    }
    
    @Override
    public List<Long> bitfieldReadonly(final byte[] key, final byte[]... arguments) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.bitfieldReadonly(key, arguments));
    }
    
    @Override
    public long hstrlen(final byte[] key, final byte[] field) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.hstrlen(key, field));
    }
    
    @Override
    public List<byte[]> xread(final XReadParams xReadParams, final Map.Entry<byte[], byte[]>... streams) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.xread(xReadParams, streams));
    }
    
    @Override
    public List<byte[]> xreadGroup(final byte[] groupName, final byte[] consumer, final XReadGroupParams xReadGroupParams, final Map.Entry<byte[], byte[]>... streams) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.xreadGroup(groupName, consumer, xReadGroupParams, streams));
    }
    
    @Override
    public byte[] xadd(final byte[] key, final XAddParams params, final Map<byte[], byte[]> hash) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.xadd(key, params, hash));
    }
    
    @Override
    public long xlen(final byte[] key) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.xlen(key));
    }
    
    @Override
    public List<byte[]> xrange(final byte[] key, final byte[] start, final byte[] end) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.xrange(key, start, end));
    }
    
    @Override
    public List<byte[]> xrange(final byte[] key, final byte[] start, final byte[] end, final int count) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.xrange(key, start, end, count));
    }
    
    @Override
    public List<byte[]> xrevrange(final byte[] key, final byte[] end, final byte[] start) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.xrevrange(key, end, start));
    }
    
    @Override
    public List<byte[]> xrevrange(final byte[] key, final byte[] end, final byte[] start, final int count) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.xrevrange(key, end, start, count));
    }
    
    @Override
    public long xack(final byte[] key, final byte[] group, final byte[]... ids) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.xack(key, group, ids));
    }
    
    @Override
    public String xgroupCreate(final byte[] key, final byte[] consumer, final byte[] id, final boolean makeStream) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.xgroupCreate(key, consumer, id, makeStream));
    }
    
    @Override
    public String xgroupSetID(final byte[] key, final byte[] consumer, final byte[] id) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.xgroupSetID(key, consumer, id));
    }
    
    @Override
    public long xgroupDestroy(final byte[] key, final byte[] consumer) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.xgroupDestroy(key, consumer));
    }
    
    @Override
    public boolean xgroupCreateConsumer(final byte[] key, final byte[] groupName, final byte[] consumerName) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.xgroupCreateConsumer(key, groupName, consumerName));
    }
    
    @Override
    public long xgroupDelConsumer(final byte[] key, final byte[] groupName, final byte[] consumerName) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.xgroupDelConsumer(key, groupName, consumerName));
    }
    
    @Override
    public long xdel(final byte[] key, final byte[]... ids) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.xdel(key, ids));
    }
    
    @Override
    public long xtrim(final byte[] key, final long maxLen, final boolean approximateLength) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.xtrim(key, maxLen, approximateLength));
    }
    
    @Override
    public long xtrim(final byte[] key, final XTrimParams params) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.xtrim(key, params));
    }
    
    @Deprecated
    @Override
    public List<Object> xpending(final byte[] key, final byte[] groupName, final byte[] start, final byte[] end, final int count, final byte[] consumerName) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.xpending(key, groupName, start, end, count, consumerName));
    }
    
    @Override
    public Object xpending(final byte[] key, final byte[] groupName) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.xpending(key, groupName));
    }
    
    @Override
    public List<Object> xpending(final byte[] key, final byte[] groupName, final XPendingParams params) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.xpending(key, groupName, params));
    }
    
    @Override
    public List<byte[]> xclaim(final byte[] key, final byte[] group, final byte[] consumerName, final long minIdleTime, final XClaimParams params, final byte[]... ids) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.xclaim(key, group, consumerName, minIdleTime, params, ids));
    }
    
    @Override
    public List<byte[]> xclaimJustId(final byte[] key, final byte[] group, final byte[] consumerName, final long minIdleTime, final XClaimParams params, final byte[]... ids) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.xclaimJustId(key, group, consumerName, minIdleTime, params, ids));
    }
    
    @Override
    public List<Object> xautoclaim(final byte[] key, final byte[] groupName, final byte[] consumerName, final long minIdleTime, final byte[] start, final XAutoClaimParams params) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.xautoclaim(key, groupName, consumerName, minIdleTime, start, params));
    }
    
    @Override
    public List<Object> xautoclaimJustId(final byte[] key, final byte[] groupName, final byte[] consumerName, final long minIdleTime, final byte[] start, final XAutoClaimParams params) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.xautoclaimJustId(key, groupName, consumerName, minIdleTime, start, params));
    }
    
    @Override
    public Object xinfoStream(final byte[] key) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.xinfoStream(key));
    }
    
    @Override
    public Object xinfoStreamFull(final byte[] key) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.xinfoStreamFull(key));
    }
    
    @Override
    public Object xinfoStreamFull(final byte[] key, final int count) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.xinfoStreamFull(key, count));
    }
    
    @Deprecated
    @Override
    public List<Object> xinfoGroup(final byte[] key) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.xinfoGroup(key));
    }
    
    @Override
    public List<Object> xinfoGroups(final byte[] key) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.xinfoGroups(key));
    }
    
    @Override
    public List<Object> xinfoConsumers(final byte[] key, final byte[] group) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.xinfoConsumers(key, group));
    }
    
    public Object sendCommand(final ProtocolCommand cmd, final byte[]... args) {
        this.checkIsInMultiOrPipeline();
        this.connection.sendCommand(cmd, args);
        return this.connection.getOne();
    }
    
    public Object sendBlockingCommand(final ProtocolCommand cmd, final byte[]... args) {
        this.checkIsInMultiOrPipeline();
        this.connection.sendCommand(cmd, args);
        this.connection.setTimeoutInfinite();
        try {
            return this.connection.getOne();
        }
        finally {
            this.connection.rollbackTimeout();
        }
    }
    
    public Object sendCommand(final ProtocolCommand cmd) {
        return this.sendCommand(cmd, Jedis.DUMMY_ARRAY);
    }
    
    @Override
    public boolean copy(final String srcKey, final String dstKey, final int db, final boolean replace) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.copy(srcKey, dstKey, db, replace));
    }
    
    @Override
    public boolean copy(final String srcKey, final String dstKey, final boolean replace) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.copy(srcKey, dstKey, replace));
    }
    
    @Override
    public String ping(final String message) {
        this.checkIsInMultiOrPipeline();
        this.connection.sendCommand(Protocol.Command.PING, message);
        return this.connection.getBulkReply();
    }
    
    @Override
    public String set(final String key, final String value) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.set(key, value));
    }
    
    @Override
    public String set(final String key, final String value, final SetParams params) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.set(key, value, params));
    }
    
    @Override
    public String get(final String key) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.get(key));
    }
    
    @Override
    public String setGet(final String key, final String value, final SetParams params) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.setGet(key, value, params));
    }
    
    @Override
    public String getDel(final String key) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.getDel(key));
    }
    
    @Override
    public String getEx(final String key, final GetExParams params) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.getEx(key, params));
    }
    
    @Override
    public long exists(final String... keys) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.exists(keys));
    }
    
    @Override
    public boolean exists(final String key) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.exists(key));
    }
    
    @Override
    public long del(final String... keys) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.del(keys));
    }
    
    @Override
    public long del(final String key) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.del(key));
    }
    
    @Override
    public long unlink(final String... keys) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.unlink(keys));
    }
    
    @Override
    public long unlink(final String key) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.unlink(key));
    }
    
    @Override
    public String type(final String key) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.type(key));
    }
    
    @Override
    public Set<String> keys(final String pattern) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.keys(pattern));
    }
    
    @Override
    public String randomKey() {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.randomKey());
    }
    
    @Override
    public String rename(final String oldkey, final String newkey) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.rename(oldkey, newkey));
    }
    
    @Override
    public long renamenx(final String oldkey, final String newkey) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.renamenx(oldkey, newkey));
    }
    
    @Override
    public long expire(final String key, final long seconds) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.expire(key, seconds));
    }
    
    @Override
    public long expire(final String key, final long seconds, final ExpiryOption expiryOption) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.expire(key, seconds, expiryOption));
    }
    
    @Override
    public long pexpire(final String key, final long milliseconds) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.pexpire(key, milliseconds));
    }
    
    @Override
    public long pexpire(final String key, final long milliseconds, final ExpiryOption expiryOption) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.pexpire(key, milliseconds, expiryOption));
    }
    
    @Override
    public long expireTime(final String key) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.expireTime(key));
    }
    
    @Override
    public long pexpireTime(final String key) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.pexpireTime(key));
    }
    
    @Override
    public long expireAt(final String key, final long unixTime) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.expireAt(key, unixTime));
    }
    
    @Override
    public long expireAt(final String key, final long unixTime, final ExpiryOption expiryOption) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.expireAt(key, unixTime, expiryOption));
    }
    
    @Override
    public long pexpireAt(final String key, final long millisecondsTimestamp) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.pexpireAt(key, millisecondsTimestamp));
    }
    
    @Override
    public long pexpireAt(final String key, final long millisecondsTimestamp, final ExpiryOption expiryOption) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.pexpireAt(key, millisecondsTimestamp, expiryOption));
    }
    
    @Override
    public long ttl(final String key) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.ttl(key));
    }
    
    @Override
    public long touch(final String... keys) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.touch(keys));
    }
    
    @Override
    public long touch(final String key) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.touch(key));
    }
    
    @Override
    public long move(final String key, final int dbIndex) {
        this.checkIsInMultiOrPipeline();
        this.connection.sendCommand(Protocol.Command.MOVE, new byte[][] { SafeEncoder.encode(key), Protocol.toByteArray(dbIndex) });
        return this.connection.getIntegerReply();
    }
    
    @Override
    public String getSet(final String key, final String value) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.getSet(key, value));
    }
    
    @Override
    public List<String> mget(final String... keys) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.mget(keys));
    }
    
    @Override
    public long setnx(final String key, final String value) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.setnx(key, value));
    }
    
    @Override
    public String setex(final String key, final long seconds, final String value) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.setex(key, seconds, value));
    }
    
    @Override
    public String mset(final String... keysvalues) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.mset(keysvalues));
    }
    
    @Override
    public long msetnx(final String... keysvalues) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.msetnx(keysvalues));
    }
    
    @Override
    public long decrBy(final String key, final long decrement) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.decrBy(key, decrement));
    }
    
    @Override
    public long decr(final String key) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.decr(key));
    }
    
    @Override
    public long incrBy(final String key, final long increment) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.incrBy(key, increment));
    }
    
    @Override
    public double incrByFloat(final String key, final double increment) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.incrByFloat(key, increment));
    }
    
    @Override
    public long incr(final String key) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.incr(key));
    }
    
    @Override
    public long append(final String key, final String value) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.append(key, value));
    }
    
    @Override
    public String substr(final String key, final int start, final int end) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.substr(key, start, end));
    }
    
    @Override
    public long hset(final String key, final String field, final String value) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.hset(key, field, value));
    }
    
    @Override
    public long hset(final String key, final Map<String, String> hash) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.hset(key, hash));
    }
    
    @Override
    public String hget(final String key, final String field) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.hget(key, field));
    }
    
    @Override
    public long hsetnx(final String key, final String field, final String value) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.hsetnx(key, field, value));
    }
    
    @Override
    public String hmset(final String key, final Map<String, String> hash) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.hmset(key, hash));
    }
    
    @Override
    public List<String> hmget(final String key, final String... fields) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.hmget(key, fields));
    }
    
    @Override
    public long hincrBy(final String key, final String field, final long value) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.hincrBy(key, field, value));
    }
    
    @Override
    public double hincrByFloat(final String key, final String field, final double value) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.hincrByFloat(key, field, value));
    }
    
    @Override
    public boolean hexists(final String key, final String field) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.hexists(key, field));
    }
    
    @Override
    public long hdel(final String key, final String... fields) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.hdel(key, fields));
    }
    
    @Override
    public long hlen(final String key) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.hlen(key));
    }
    
    @Override
    public Set<String> hkeys(final String key) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.hkeys(key));
    }
    
    @Override
    public List<String> hvals(final String key) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.hvals(key));
    }
    
    @Override
    public Map<String, String> hgetAll(final String key) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.hgetAll(key));
    }
    
    @Override
    public String hrandfield(final String key) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.hrandfield(key));
    }
    
    @Override
    public List<String> hrandfield(final String key, final long count) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.hrandfield(key, count));
    }
    
    @Override
    public Map<String, String> hrandfieldWithValues(final String key, final long count) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.hrandfieldWithValues(key, count));
    }
    
    @Override
    public long rpush(final String key, final String... strings) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.rpush(key, strings));
    }
    
    @Override
    public long lpush(final String key, final String... strings) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.lpush(key, strings));
    }
    
    @Override
    public long llen(final String key) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.llen(key));
    }
    
    @Override
    public List<String> lrange(final String key, final long start, final long stop) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.lrange(key, start, stop));
    }
    
    @Override
    public String ltrim(final String key, final long start, final long stop) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.ltrim(key, start, stop));
    }
    
    @Override
    public String lindex(final String key, final long index) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.lindex(key, index));
    }
    
    @Override
    public String lset(final String key, final long index, final String value) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.lset(key, index, value));
    }
    
    @Override
    public long lrem(final String key, final long count, final String value) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.lrem(key, count, value));
    }
    
    @Override
    public String lpop(final String key) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.lpop(key));
    }
    
    @Override
    public List<String> lpop(final String key, final int count) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.lpop(key, count));
    }
    
    @Override
    public Long lpos(final String key, final String element) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.lpos(key, element));
    }
    
    @Override
    public Long lpos(final String key, final String element, final LPosParams params) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.lpos(key, element, params));
    }
    
    @Override
    public List<Long> lpos(final String key, final String element, final LPosParams params, final long count) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.lpos(key, element, params, count));
    }
    
    @Override
    public String rpop(final String key) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.rpop(key));
    }
    
    @Override
    public List<String> rpop(final String key, final int count) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.rpop(key, count));
    }
    
    @Override
    public String rpoplpush(final String srckey, final String dstkey) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.rpoplpush(srckey, dstkey));
    }
    
    @Override
    public long sadd(final String key, final String... members) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.sadd(key, members));
    }
    
    @Override
    public Set<String> smembers(final String key) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.smembers(key));
    }
    
    @Override
    public long srem(final String key, final String... members) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.srem(key, members));
    }
    
    @Override
    public String spop(final String key) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.spop(key));
    }
    
    @Override
    public Set<String> spop(final String key, final long count) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.spop(key, count));
    }
    
    @Override
    public long smove(final String srckey, final String dstkey, final String member) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.smove(srckey, dstkey, member));
    }
    
    @Override
    public long scard(final String key) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.scard(key));
    }
    
    @Override
    public boolean sismember(final String key, final String member) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.sismember(key, member));
    }
    
    @Override
    public List<Boolean> smismember(final String key, final String... members) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.smismember(key, members));
    }
    
    @Override
    public Set<String> sinter(final String... keys) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.sinter(keys));
    }
    
    @Override
    public long sinterstore(final String dstkey, final String... keys) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.sinterstore(dstkey, keys));
    }
    
    @Override
    public long sintercard(final String... keys) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.sintercard(keys));
    }
    
    @Override
    public long sintercard(final int limit, final String... keys) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.sintercard(limit, keys));
    }
    
    @Override
    public Set<String> sunion(final String... keys) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.sunion(keys));
    }
    
    @Override
    public long sunionstore(final String dstkey, final String... keys) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.sunionstore(dstkey, keys));
    }
    
    @Override
    public Set<String> sdiff(final String... keys) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.sdiff(keys));
    }
    
    @Override
    public long sdiffstore(final String dstkey, final String... keys) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.sdiffstore(dstkey, keys));
    }
    
    @Override
    public String srandmember(final String key) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.srandmember(key));
    }
    
    @Override
    public List<String> srandmember(final String key, final int count) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.srandmember(key, count));
    }
    
    @Override
    public long zadd(final String key, final double score, final String member) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.zadd(key, score, member));
    }
    
    @Override
    public long zadd(final String key, final double score, final String member, final ZAddParams params) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.zadd(key, score, member, params));
    }
    
    @Override
    public long zadd(final String key, final Map<String, Double> scoreMembers) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.zadd(key, scoreMembers));
    }
    
    @Override
    public long zadd(final String key, final Map<String, Double> scoreMembers, final ZAddParams params) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.zadd(key, scoreMembers, params));
    }
    
    @Override
    public Double zaddIncr(final String key, final double score, final String member, final ZAddParams params) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.zaddIncr(key, score, member, params));
    }
    
    @Override
    public Set<String> zdiff(final String... keys) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.zdiff(keys));
    }
    
    @Override
    public Set<Tuple> zdiffWithScores(final String... keys) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.zdiffWithScores(keys));
    }
    
    @Override
    public long zdiffStore(final String dstkey, final String... keys) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.zdiffStore(dstkey, keys));
    }
    
    @Override
    public List<String> zrange(final String key, final long start, final long stop) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.zrange(key, start, stop));
    }
    
    @Override
    public long zrem(final String key, final String... members) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.zrem(key, members));
    }
    
    @Override
    public double zincrby(final String key, final double increment, final String member) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.zincrby(key, increment, member));
    }
    
    @Override
    public Double zincrby(final String key, final double increment, final String member, final ZIncrByParams params) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.zincrby(key, increment, member, params));
    }
    
    @Override
    public Long zrank(final String key, final String member) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.zrank(key, member));
    }
    
    @Override
    public Long zrevrank(final String key, final String member) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.zrevrank(key, member));
    }
    
    @Override
    public List<String> zrevrange(final String key, final long start, final long stop) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.zrevrange(key, start, stop));
    }
    
    @Override
    public List<Tuple> zrangeWithScores(final String key, final long start, final long stop) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.zrangeWithScores(key, start, stop));
    }
    
    @Override
    public List<Tuple> zrevrangeWithScores(final String key, final long start, final long stop) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.zrevrangeWithScores(key, start, stop));
    }
    
    @Override
    public List<String> zrange(final String key, final ZRangeParams zRangeParams) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.zrange(key, zRangeParams));
    }
    
    @Override
    public List<Tuple> zrangeWithScores(final String key, final ZRangeParams zRangeParams) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.zrangeWithScores(key, zRangeParams));
    }
    
    @Override
    public long zrangestore(final String dest, final String src, final ZRangeParams zRangeParams) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.zrangestore(dest, src, zRangeParams));
    }
    
    @Override
    public String zrandmember(final String key) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.zrandmember(key));
    }
    
    @Override
    public List<String> zrandmember(final String key, final long count) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.zrandmember(key, count));
    }
    
    @Override
    public List<Tuple> zrandmemberWithScores(final String key, final long count) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.zrandmemberWithScores(key, count));
    }
    
    @Override
    public long zcard(final String key) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.zcard(key));
    }
    
    @Override
    public Double zscore(final String key, final String member) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.zscore(key, member));
    }
    
    @Override
    public List<Double> zmscore(final String key, final String... members) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.zmscore(key, members));
    }
    
    @Override
    public Tuple zpopmax(final String key) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.zpopmax(key));
    }
    
    @Override
    public List<Tuple> zpopmax(final String key, final int count) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.zpopmax(key, count));
    }
    
    @Override
    public Tuple zpopmin(final String key) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.zpopmin(key));
    }
    
    @Override
    public List<Tuple> zpopmin(final String key, final int count) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.zpopmin(key, count));
    }
    
    public String watch(final String... keys) {
        this.checkIsInMultiOrPipeline();
        this.connection.sendCommand(Protocol.Command.WATCH, keys);
        final String status = this.connection.getStatusCodeReply();
        this.isInWatch = true;
        return status;
    }
    
    @Override
    public List<String> sort(final String key) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.sort(key));
    }
    
    @Override
    public List<String> sort(final String key, final SortingParams sortingParams) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.sort(key, sortingParams));
    }
    
    @Override
    public long sort(final String key, final SortingParams sortingParams, final String dstkey) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.sort(key, sortingParams, dstkey));
    }
    
    @Override
    public List<String> sortReadonly(final String key, final SortingParams sortingParams) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.sortReadonly(key, sortingParams));
    }
    
    @Override
    public long sort(final String key, final String dstkey) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.sort(key, dstkey));
    }
    
    @Override
    public String lmove(final String srcKey, final String dstKey, final ListDirection from, final ListDirection to) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.lmove(srcKey, dstKey, from, to));
    }
    
    @Override
    public String blmove(final String srcKey, final String dstKey, final ListDirection from, final ListDirection to, final double timeout) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.blmove(srcKey, dstKey, from, to, timeout));
    }
    
    @Override
    public List<String> blpop(final int timeout, final String... keys) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.blpop(timeout, keys));
    }
    
    @Override
    public KeyedListElement blpop(final double timeout, final String... keys) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.blpop(timeout, keys));
    }
    
    @Override
    public List<String> brpop(final int timeout, final String... keys) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.brpop(timeout, keys));
    }
    
    @Override
    public KeyedListElement brpop(final double timeout, final String... keys) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.brpop(timeout, keys));
    }
    
    @Override
    public KeyValue<String, List<String>> lmpop(final ListDirection direction, final String... keys) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.lmpop(direction, keys));
    }
    
    @Override
    public KeyValue<String, List<String>> lmpop(final ListDirection direction, final int count, final String... keys) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.lmpop(direction, count, keys));
    }
    
    @Override
    public KeyValue<String, List<String>> blmpop(final long timeout, final ListDirection direction, final String... keys) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.blmpop(timeout, direction, keys));
    }
    
    @Override
    public KeyValue<String, List<String>> blmpop(final long timeout, final ListDirection direction, final int count, final String... keys) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.blmpop(timeout, direction, count, keys));
    }
    
    @Override
    public KeyedZSetElement bzpopmax(final double timeout, final String... keys) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.bzpopmax(timeout, keys));
    }
    
    @Override
    public KeyedZSetElement bzpopmin(final double timeout, final String... keys) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.bzpopmin(timeout, keys));
    }
    
    @Override
    public List<String> blpop(final int timeout, final String key) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.blpop(timeout, key));
    }
    
    @Override
    public KeyedListElement blpop(final double timeout, final String key) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.blpop(timeout, key));
    }
    
    @Override
    public List<String> brpop(final int timeout, final String key) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.brpop(timeout, key));
    }
    
    @Override
    public KeyedListElement brpop(final double timeout, final String key) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.brpop(timeout, key));
    }
    
    @Override
    public long zcount(final String key, final double min, final double max) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.zcount(key, min, max));
    }
    
    @Override
    public long zcount(final String key, final String min, final String max) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.zcount(key, min, max));
    }
    
    @Override
    public List<String> zrangeByScore(final String key, final double min, final double max) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.zrangeByScore(key, min, max));
    }
    
    @Override
    public List<String> zrangeByScore(final String key, final String min, final String max) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.zrangeByScore(key, min, max));
    }
    
    @Override
    public List<String> zrangeByScore(final String key, final double min, final double max, final int offset, final int count) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.zrangeByScore(key, min, max, offset, count));
    }
    
    @Override
    public List<String> zrangeByScore(final String key, final String min, final String max, final int offset, final int count) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.zrangeByScore(key, min, max, offset, count));
    }
    
    @Override
    public List<Tuple> zrangeByScoreWithScores(final String key, final double min, final double max) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.zrangeByScoreWithScores(key, min, max));
    }
    
    @Override
    public List<Tuple> zrangeByScoreWithScores(final String key, final String min, final String max) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.zrangeByScoreWithScores(key, min, max));
    }
    
    @Override
    public List<Tuple> zrangeByScoreWithScores(final String key, final double min, final double max, final int offset, final int count) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.zrangeByScoreWithScores(key, min, max, offset, count));
    }
    
    @Override
    public List<Tuple> zrangeByScoreWithScores(final String key, final String min, final String max, final int offset, final int count) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.zrangeByScoreWithScores(key, min, max, offset, count));
    }
    
    @Override
    public List<String> zrevrangeByScore(final String key, final double max, final double min) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.zrevrangeByScore(key, max, min));
    }
    
    @Override
    public List<String> zrevrangeByScore(final String key, final String max, final String min) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.zrevrangeByScore(key, max, min));
    }
    
    @Override
    public List<String> zrevrangeByScore(final String key, final double max, final double min, final int offset, final int count) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.zrevrangeByScore(key, max, min, offset, count));
    }
    
    @Override
    public List<Tuple> zrevrangeByScoreWithScores(final String key, final double max, final double min) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.zrevrangeByScoreWithScores(key, max, min));
    }
    
    @Override
    public List<Tuple> zrevrangeByScoreWithScores(final String key, final double max, final double min, final int offset, final int count) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.zrevrangeByScoreWithScores(key, max, min, offset, count));
    }
    
    @Override
    public List<Tuple> zrevrangeByScoreWithScores(final String key, final String max, final String min, final int offset, final int count) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.zrevrangeByScoreWithScores(key, max, min, offset, count));
    }
    
    @Override
    public List<String> zrevrangeByScore(final String key, final String max, final String min, final int offset, final int count) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.zrevrangeByScore(key, max, min, offset, count));
    }
    
    @Override
    public List<Tuple> zrevrangeByScoreWithScores(final String key, final String max, final String min) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.zrevrangeByScoreWithScores(key, max, min));
    }
    
    @Override
    public long zremrangeByRank(final String key, final long start, final long stop) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.zremrangeByRank(key, start, stop));
    }
    
    @Override
    public long zremrangeByScore(final String key, final double min, final double max) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.zremrangeByScore(key, min, max));
    }
    
    @Override
    public long zremrangeByScore(final String key, final String min, final String max) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.zremrangeByScore(key, min, max));
    }
    
    @Override
    public Set<String> zunion(final ZParams params, final String... keys) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.zunion(params, keys));
    }
    
    @Override
    public Set<Tuple> zunionWithScores(final ZParams params, final String... keys) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.zunionWithScores(params, keys));
    }
    
    @Override
    public long zunionstore(final String dstkey, final String... sets) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.zunionstore(dstkey, sets));
    }
    
    @Override
    public long zunionstore(final String dstkey, final ZParams params, final String... sets) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.zunionstore(dstkey, params, sets));
    }
    
    @Override
    public Set<String> zinter(final ZParams params, final String... keys) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.zinter(params, keys));
    }
    
    @Override
    public Set<Tuple> zinterWithScores(final ZParams params, final String... keys) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.zinterWithScores(params, keys));
    }
    
    @Override
    public long zintercard(final String... keys) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.zintercard(keys));
    }
    
    @Override
    public long zintercard(final long limit, final String... keys) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.zintercard(limit, keys));
    }
    
    @Override
    public long zinterstore(final String dstkey, final String... sets) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.zinterstore(dstkey, sets));
    }
    
    @Override
    public long zinterstore(final String dstkey, final ZParams params, final String... sets) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.zinterstore(dstkey, params, sets));
    }
    
    @Override
    public long zlexcount(final String key, final String min, final String max) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.zlexcount(key, min, max));
    }
    
    @Override
    public List<String> zrangeByLex(final String key, final String min, final String max) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.zrangeByLex(key, min, max));
    }
    
    @Override
    public List<String> zrangeByLex(final String key, final String min, final String max, final int offset, final int count) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.zrangeByLex(key, min, max, offset, count));
    }
    
    @Override
    public List<String> zrevrangeByLex(final String key, final String max, final String min) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.zrevrangeByLex(key, max, min));
    }
    
    @Override
    public List<String> zrevrangeByLex(final String key, final String max, final String min, final int offset, final int count) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.zrevrangeByLex(key, max, min, offset, count));
    }
    
    @Override
    public long zremrangeByLex(final String key, final String min, final String max) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.zremrangeByLex(key, min, max));
    }
    
    @Override
    public KeyValue<String, List<Tuple>> zmpop(final SortedSetOption option, final String... keys) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.zmpop(option, keys));
    }
    
    @Override
    public KeyValue<String, List<Tuple>> zmpop(final SortedSetOption option, final int count, final String... keys) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.zmpop(option, count, keys));
    }
    
    @Override
    public KeyValue<String, List<Tuple>> bzmpop(final long timeout, final SortedSetOption option, final String... keys) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.bzmpop(timeout, option, keys));
    }
    
    @Override
    public KeyValue<String, List<Tuple>> bzmpop(final long timeout, final SortedSetOption option, final int count, final String... keys) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.bzmpop(timeout, option, count, keys));
    }
    
    @Override
    public long strlen(final String key) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.strlen(key));
    }
    
    @Deprecated
    @Override
    public LCSMatchResult strAlgoLCSKeys(final String keyA, final String keyB, final StrAlgoLCSParams params) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.strAlgoLCSKeys(keyA, keyB, params));
    }
    
    @Deprecated
    public LCSMatchResult strAlgoLCSStrings(final String strA, final String strB, final StrAlgoLCSParams params) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.strAlgoLCSStrings(strA, strB, params));
    }
    
    @Override
    public LCSMatchResult lcs(final String keyA, final String keyB, final LCSParams params) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.lcs(keyA, keyB, params));
    }
    
    @Override
    public long lpushx(final String key, final String... strings) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.lpushx(key, strings));
    }
    
    @Override
    public long persist(final String key) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.persist(key));
    }
    
    @Override
    public long rpushx(final String key, final String... strings) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.rpushx(key, strings));
    }
    
    @Override
    public String echo(final String string) {
        this.checkIsInMultiOrPipeline();
        this.connection.sendCommand(Protocol.Command.ECHO, string);
        return this.connection.getBulkReply();
    }
    
    @Override
    public long linsert(final String key, final ListPosition where, final String pivot, final String value) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.linsert(key, where, pivot, value));
    }
    
    @Override
    public String brpoplpush(final String source, final String destination, final int timeout) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.brpoplpush(source, destination, timeout));
    }
    
    @Override
    public boolean setbit(final String key, final long offset, final boolean value) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.setbit(key, offset, value));
    }
    
    @Override
    public boolean getbit(final String key, final long offset) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.getbit(key, offset));
    }
    
    @Override
    public long setrange(final String key, final long offset, final String value) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.setrange(key, offset, value));
    }
    
    @Override
    public String getrange(final String key, final long startOffset, final long endOffset) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.getrange(key, startOffset, endOffset));
    }
    
    @Override
    public long bitpos(final String key, final boolean value) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.bitpos(key, value));
    }
    
    @Override
    public long bitpos(final String key, final boolean value, final BitPosParams params) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.bitpos(key, value, params));
    }
    
    @Override
    public List<Object> role() {
        this.checkIsInMultiOrPipeline();
        this.connection.sendCommand(Protocol.Command.ROLE);
        return BuilderFactory.ENCODED_OBJECT_LIST.build(this.connection.getOne());
    }
    
    @Override
    public List<String> configGet(final String pattern) {
        this.checkIsInMultiOrPipeline();
        this.connection.sendCommand(Protocol.Command.CONFIG, Protocol.Keyword.GET.name(), pattern);
        return this.connection.getMultiBulkReply();
    }
    
    @Override
    public List<String> configGet(final String... patterns) {
        this.checkIsInMultiOrPipeline();
        this.connection.sendCommand(Protocol.Command.CONFIG, joinParameters(Protocol.Keyword.GET.name(), patterns));
        return this.connection.getMultiBulkReply();
    }
    
    @Override
    public String configSet(final String parameter, final String value) {
        this.checkIsInMultiOrPipeline();
        this.connection.sendCommand(Protocol.Command.CONFIG, Protocol.Keyword.SET.name(), parameter, value);
        return this.connection.getStatusCodeReply();
    }
    
    @Override
    public String configSet(final String... parameterValues) {
        this.checkIsInMultiOrPipeline();
        this.connection.sendCommand(Protocol.Command.CONFIG, joinParameters(Protocol.Keyword.SET.name(), parameterValues));
        return this.connection.getStatusCodeReply();
    }
    
    public long publish(final String channel, final String message) {
        this.checkIsInMultiOrPipeline();
        this.connection.sendCommand(Protocol.Command.PUBLISH, channel, message);
        return this.connection.getIntegerReply();
    }
    
    public void subscribe(final JedisPubSub jedisPubSub, final String... channels) {
        jedisPubSub.proceed(this.connection, channels);
    }
    
    public void psubscribe(final JedisPubSub jedisPubSub, final String... patterns) {
        jedisPubSub.proceedWithPatterns(this.connection, patterns);
    }
    
    public List<String> pubsubChannels() {
        this.checkIsInMultiOrPipeline();
        this.connection.sendCommand(Protocol.Command.PUBSUB, Protocol.Keyword.CHANNELS);
        return this.connection.getMultiBulkReply();
    }
    
    public List<String> pubsubChannels(final String pattern) {
        this.checkIsInMultiOrPipeline();
        this.connection.sendCommand(Protocol.Command.PUBSUB, Protocol.Keyword.CHANNELS.name(), pattern);
        return this.connection.getMultiBulkReply();
    }
    
    public Long pubsubNumPat() {
        this.checkIsInMultiOrPipeline();
        this.connection.sendCommand(Protocol.Command.PUBSUB, Protocol.Keyword.NUMPAT);
        return this.connection.getIntegerReply();
    }
    
    public Map<String, Long> pubsubNumSub(final String... channels) {
        this.checkIsInMultiOrPipeline();
        this.connection.sendCommand(Protocol.Command.PUBSUB, joinParameters(Protocol.Keyword.NUMSUB.name(), channels));
        return BuilderFactory.PUBSUB_NUMSUB_MAP.build(this.connection.getOne());
    }
    
    @Override
    public Object eval(final String script, final int keyCount, final String... params) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.eval(script, keyCount, params));
    }
    
    @Override
    public Object eval(final String script, final List<String> keys, final List<String> args) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.eval(script, keys, args));
    }
    
    @Override
    public Object evalReadonly(final String script, final List<String> keys, final List<String> args) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.evalReadonly(script, keys, args));
    }
    
    @Override
    public Object eval(final String script) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.eval(script));
    }
    
    @Override
    public Object evalsha(final String sha1) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.evalsha(sha1));
    }
    
    @Override
    public Object evalsha(final String sha1, final List<String> keys, final List<String> args) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.evalsha(sha1, keys, args));
    }
    
    @Override
    public Object evalshaReadonly(final String sha1, final List<String> keys, final List<String> args) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.evalshaReadonly(sha1, keys, args));
    }
    
    @Override
    public Object evalsha(final String sha1, final int keyCount, final String... params) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.evalsha(sha1, keyCount, params));
    }
    
    @Override
    public Boolean scriptExists(final String sha1) {
        final String[] a = { sha1 };
        return this.scriptExists(a).get(0);
    }
    
    @Override
    public List<Boolean> scriptExists(final String... sha1) {
        this.connection.sendCommand(Protocol.Command.SCRIPT, joinParameters(Protocol.Keyword.EXISTS.name(), sha1));
        return BuilderFactory.BOOLEAN_LIST.build(this.connection.getOne());
    }
    
    @Override
    public String scriptLoad(final String script) {
        this.connection.sendCommand(Protocol.Command.SCRIPT, Protocol.Keyword.LOAD.name(), script);
        return this.connection.getBulkReply();
    }
    
    @Override
    public List<Slowlog> slowlogGet() {
        this.connection.sendCommand(Protocol.Command.SLOWLOG, Protocol.Keyword.GET);
        return Slowlog.from(this.connection.getObjectMultiBulkReply());
    }
    
    @Override
    public List<Slowlog> slowlogGet(final long entries) {
        this.connection.sendCommand(Protocol.Command.SLOWLOG, new byte[][] { Protocol.Keyword.GET.getRaw(), Protocol.toByteArray(entries) });
        return Slowlog.from(this.connection.getObjectMultiBulkReply());
    }
    
    @Override
    public Long objectRefcount(final String key) {
        this.connection.sendCommand(Protocol.Command.OBJECT, Protocol.Keyword.REFCOUNT.name(), key);
        return this.connection.getIntegerReply();
    }
    
    @Override
    public String objectEncoding(final String key) {
        this.connection.sendCommand(Protocol.Command.OBJECT, Protocol.Keyword.ENCODING.name(), key);
        return this.connection.getBulkReply();
    }
    
    @Override
    public Long objectIdletime(final String key) {
        this.connection.sendCommand(Protocol.Command.OBJECT, Protocol.Keyword.IDLETIME.name(), key);
        return this.connection.getIntegerReply();
    }
    
    @Override
    public List<String> objectHelp() {
        this.connection.sendCommand(Protocol.Command.OBJECT, Protocol.Keyword.HELP);
        return this.connection.getMultiBulkReply();
    }
    
    @Override
    public Long objectFreq(final String key) {
        this.connection.sendCommand(Protocol.Command.OBJECT, Protocol.Keyword.FREQ.name(), key);
        return this.connection.getIntegerReply();
    }
    
    @Override
    public long bitcount(final String key) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.bitcount(key));
    }
    
    @Override
    public long bitcount(final String key, final long start, final long end) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.bitcount(key, start, end));
    }
    
    @Override
    public long bitcount(final String key, final long start, final long end, final BitCountOption option) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.bitcount(key, start, end, option));
    }
    
    @Override
    public long bitop(final BitOP op, final String destKey, final String... srcKeys) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.bitop(op, destKey, srcKeys));
    }
    
    public long commandCount() {
        this.checkIsInMultiOrPipeline();
        this.connection.sendCommand(Protocol.Command.COMMAND, Protocol.Keyword.COUNT);
        return this.connection.getIntegerReply();
    }
    
    public Map<String, CommandDocument> commandDocs(final String... commands) {
        this.checkIsInMultiOrPipeline();
        this.connection.sendCommand(Protocol.Command.COMMAND, joinParameters(Protocol.Keyword.DOCS.name(), commands));
        return BuilderFactory.COMMAND_DOCS_RESPONSE.build(this.connection.getOne());
    }
    
    public List<String> commandGetKeys(final String... command) {
        this.checkIsInMultiOrPipeline();
        this.connection.sendCommand(Protocol.Command.COMMAND, joinParameters(Protocol.Keyword.GETKEYS.name(), command));
        return BuilderFactory.STRING_LIST.build(this.connection.getOne());
    }
    
    public List<KeyValue<String, List<String>>> commandGetKeysAndFlags(final String... command) {
        this.checkIsInMultiOrPipeline();
        this.connection.sendCommand(Protocol.Command.COMMAND, joinParameters(Protocol.Keyword.GETKEYSANDFLAGS.name(), command));
        return BuilderFactory.KEYED_STRING_LIST_LIST.build(this.connection.getOne());
    }
    
    public Map<String, CommandInfo> commandInfo(final String... commands) {
        this.checkIsInMultiOrPipeline();
        this.connection.sendCommand(Protocol.Command.COMMAND, joinParameters(Protocol.Keyword.INFO.name(), commands));
        return BuilderFactory.COMMAND_INFO_RESPONSE.build(this.connection.getOne());
    }
    
    public List<String> commandList() {
        this.checkIsInMultiOrPipeline();
        this.connection.sendCommand(Protocol.Command.COMMAND, Protocol.Keyword.LIST);
        return BuilderFactory.STRING_LIST.build(this.connection.getOne());
    }
    
    public List<String> commandListFilterBy(final CommandListFilterByParams filterByParams) {
        this.checkIsInMultiOrPipeline();
        final CommandArguments args = new CommandArguments(Protocol.Command.COMMAND).add(Protocol.Keyword.LIST).addParams(filterByParams);
        this.connection.sendCommand(args);
        return BuilderFactory.STRING_LIST.build(this.connection.getOne());
    }
    
    @Override
    public String sentinelMyId() {
        this.connection.sendCommand(Protocol.Command.SENTINEL, Protocol.SentinelKeyword.MYID);
        return this.connection.getBulkReply();
    }
    
    @Override
    public List<Map<String, String>> sentinelMasters() {
        this.connection.sendCommand(Protocol.Command.SENTINEL, Protocol.SentinelKeyword.MASTERS);
        return this.connection.getObjectMultiBulkReply().stream().map((Function<? super Object, ?>)BuilderFactory.STRING_MAP::build).collect((Collector<? super Object, ?, List<Map<String, String>>>)Collectors.toList());
    }
    
    @Override
    public Map<String, String> sentinelMaster(final String masterName) {
        this.connection.sendCommand(Protocol.Command.SENTINEL, Protocol.SentinelKeyword.MASTER.name(), masterName);
        return BuilderFactory.STRING_MAP.build(this.connection.getOne());
    }
    
    @Override
    public List<Map<String, String>> sentinelSentinels(final String masterName) {
        this.connection.sendCommand(Protocol.Command.SENTINEL, Protocol.SentinelKeyword.SENTINELS.name(), masterName);
        return this.connection.getObjectMultiBulkReply().stream().map((Function<? super Object, ?>)BuilderFactory.STRING_MAP::build).collect((Collector<? super Object, ?, List<Map<String, String>>>)Collectors.toList());
    }
    
    @Override
    public List<String> sentinelGetMasterAddrByName(final String masterName) {
        this.connection.sendCommand(Protocol.Command.SENTINEL, new byte[][] { Protocol.SentinelKeyword.GET_MASTER_ADDR_BY_NAME.getRaw(), SafeEncoder.encode(masterName) });
        return this.connection.getMultiBulkReply();
    }
    
    @Override
    public Long sentinelReset(final String pattern) {
        this.connection.sendCommand(Protocol.Command.SENTINEL, Protocol.SentinelKeyword.RESET.name(), pattern);
        return this.connection.getIntegerReply();
    }
    
    @Deprecated
    @Override
    public List<Map<String, String>> sentinelSlaves(final String masterName) {
        this.connection.sendCommand(Protocol.Command.SENTINEL, Protocol.SentinelKeyword.SLAVES.name(), masterName);
        return this.connection.getObjectMultiBulkReply().stream().map((Function<? super Object, ?>)BuilderFactory.STRING_MAP::build).collect((Collector<? super Object, ?, List<Map<String, String>>>)Collectors.toList());
    }
    
    @Override
    public List<Map<String, String>> sentinelReplicas(final String masterName) {
        this.connection.sendCommand(Protocol.Command.SENTINEL, Protocol.SentinelKeyword.REPLICAS.name(), masterName);
        return this.connection.getObjectMultiBulkReply().stream().map((Function<? super Object, ?>)BuilderFactory.STRING_MAP::build).collect((Collector<? super Object, ?, List<Map<String, String>>>)Collectors.toList());
    }
    
    @Override
    public String sentinelFailover(final String masterName) {
        this.connection.sendCommand(Protocol.Command.SENTINEL, Protocol.SentinelKeyword.FAILOVER.name(), masterName);
        return this.connection.getStatusCodeReply();
    }
    
    @Override
    public String sentinelMonitor(final String masterName, final String ip, final int port, final int quorum) {
        final CommandArguments args = new CommandArguments(Protocol.Command.SENTINEL).add(Protocol.SentinelKeyword.MONITOR).add(masterName).add(ip).add(port).add(quorum);
        this.connection.sendCommand(args);
        return this.connection.getStatusCodeReply();
    }
    
    @Override
    public String sentinelRemove(final String masterName) {
        this.connection.sendCommand(Protocol.Command.SENTINEL, Protocol.SentinelKeyword.REMOVE.name(), masterName);
        return this.connection.getStatusCodeReply();
    }
    
    @Override
    public String sentinelSet(final String masterName, final Map<String, String> parameterMap) {
        final CommandArguments args = new CommandArguments(Protocol.Command.SENTINEL).add(Protocol.SentinelKeyword.SET).add(masterName);
        parameterMap.entrySet().forEach(entry -> args.add(entry.getKey()).add(entry.getValue()));
        this.connection.sendCommand(args);
        return this.connection.getStatusCodeReply();
    }
    
    @Override
    public byte[] dump(final String key) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.dump(key));
    }
    
    @Override
    public String restore(final String key, final long ttl, final byte[] serializedValue) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.restore(key, ttl, serializedValue));
    }
    
    @Override
    public String restore(final String key, final long ttl, final byte[] serializedValue, final RestoreParams params) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.restore(key, ttl, serializedValue, params));
    }
    
    @Override
    public long pttl(final String key) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.pttl(key));
    }
    
    @Override
    public String psetex(final String key, final long milliseconds, final String value) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.psetex(key, milliseconds, value));
    }
    
    @Override
    public String aclSetUser(final String name) {
        this.checkIsInMultiOrPipeline();
        this.connection.sendCommand(Protocol.Command.ACL, Protocol.Keyword.SETUSER.name(), name);
        return this.connection.getStatusCodeReply();
    }
    
    @Override
    public String aclSetUser(final String name, final String... params) {
        this.checkIsInMultiOrPipeline();
        this.connection.sendCommand(Protocol.Command.ACL, joinParameters(Protocol.Keyword.SETUSER.name(), name, params));
        return this.connection.getStatusCodeReply();
    }
    
    @Override
    public long aclDelUser(final String name) {
        this.checkIsInMultiOrPipeline();
        this.connection.sendCommand(Protocol.Command.ACL, Protocol.Keyword.DELUSER.name(), name);
        return this.connection.getIntegerReply();
    }
    
    @Override
    public long aclDelUser(final String name, final String... names) {
        this.checkIsInMultiOrPipeline();
        this.connection.sendCommand(Protocol.Command.ACL, joinParameters(Protocol.Keyword.DELUSER.name(), name, names));
        return this.connection.getIntegerReply();
    }
    
    @Override
    public AccessControlUser aclGetUser(final String name) {
        this.checkIsInMultiOrPipeline();
        this.connection.sendCommand(Protocol.Command.ACL, Protocol.Keyword.GETUSER.name(), name);
        return BuilderFactory.ACCESS_CONTROL_USER.build(this.connection.getObjectMultiBulkReply());
    }
    
    @Override
    public List<String> aclUsers() {
        this.checkIsInMultiOrPipeline();
        this.connection.sendCommand(Protocol.Command.ACL, Protocol.Keyword.USERS);
        return BuilderFactory.STRING_LIST.build(this.connection.getObjectMultiBulkReply());
    }
    
    @Override
    public List<String> aclList() {
        this.checkIsInMultiOrPipeline();
        this.connection.sendCommand(Protocol.Command.ACL, Protocol.Keyword.LIST);
        return this.connection.getMultiBulkReply();
    }
    
    @Override
    public String aclWhoAmI() {
        this.checkIsInMultiOrPipeline();
        this.connection.sendCommand(Protocol.Command.ACL, Protocol.Keyword.WHOAMI);
        return this.connection.getStatusCodeReply();
    }
    
    @Override
    public List<String> aclCat() {
        this.checkIsInMultiOrPipeline();
        this.connection.sendCommand(Protocol.Command.ACL, Protocol.Keyword.CAT);
        return BuilderFactory.STRING_LIST.build(this.connection.getObjectMultiBulkReply());
    }
    
    @Override
    public List<String> aclCat(final String category) {
        this.checkIsInMultiOrPipeline();
        this.connection.sendCommand(Protocol.Command.ACL, Protocol.Keyword.CAT.name(), category);
        return BuilderFactory.STRING_LIST.build(this.connection.getObjectMultiBulkReply());
    }
    
    @Override
    public List<AccessControlLogEntry> aclLog() {
        this.checkIsInMultiOrPipeline();
        this.connection.sendCommand(Protocol.Command.ACL, Protocol.Keyword.LOG);
        return BuilderFactory.ACCESS_CONTROL_LOG_ENTRY_LIST.build(this.connection.getObjectMultiBulkReply());
    }
    
    @Override
    public List<AccessControlLogEntry> aclLog(final int limit) {
        this.checkIsInMultiOrPipeline();
        this.connection.sendCommand(Protocol.Command.ACL, new byte[][] { Protocol.Keyword.LOG.getRaw(), Protocol.toByteArray(limit) });
        return BuilderFactory.ACCESS_CONTROL_LOG_ENTRY_LIST.build(this.connection.getObjectMultiBulkReply());
    }
    
    @Override
    public String aclLoad() {
        this.checkIsInMultiOrPipeline();
        this.connection.sendCommand(Protocol.Command.ACL, Protocol.Keyword.LOAD);
        return this.connection.getStatusCodeReply();
    }
    
    @Override
    public String aclSave() {
        this.checkIsInMultiOrPipeline();
        this.connection.sendCommand(Protocol.Command.ACL, Protocol.Keyword.SAVE);
        return this.connection.getStatusCodeReply();
    }
    
    @Override
    public String aclGenPass() {
        this.connection.sendCommand(Protocol.Command.ACL, Protocol.Keyword.GENPASS);
        return this.connection.getBulkReply();
    }
    
    @Override
    public String aclGenPass(final int bits) {
        this.checkIsInMultiOrPipeline();
        this.connection.sendCommand(Protocol.Command.ACL, new byte[][] { Protocol.Keyword.GENPASS.getRaw(), Protocol.toByteArray(bits) });
        return this.connection.getBulkReply();
    }
    
    @Override
    public String aclDryRun(final String username, final String command, final String... args) {
        this.checkIsInMultiOrPipeline();
        final String[] allArgs = new String[3 + args.length];
        allArgs[0] = Protocol.Keyword.DRYRUN.name();
        allArgs[1] = username;
        allArgs[2] = command;
        System.arraycopy(args, 0, allArgs, 3, args.length);
        this.connection.sendCommand(Protocol.Command.ACL, allArgs);
        return this.connection.getBulkReply();
    }
    
    @Override
    public String aclDryRun(final String username, final CommandArguments commandArgs) {
        this.checkIsInMultiOrPipeline();
        final CommandArguments allArgs = new CommandArguments(Protocol.Command.ACL).add(Protocol.Keyword.DRYRUN).add(username);
        final Iterator<Rawable> it = commandArgs.iterator();
        while (it.hasNext()) {
            allArgs.add(it.next());
        }
        this.connection.sendCommand(allArgs);
        return this.connection.getBulkReply();
    }
    
    @Override
    public byte[] aclDryRunBinary(final byte[] username, final byte[] command, final byte[]... args) {
        this.checkIsInMultiOrPipeline();
        final byte[][] allArgs = new byte[3 + args.length][];
        allArgs[0] = Protocol.Keyword.DRYRUN.getRaw();
        allArgs[1] = username;
        allArgs[2] = command;
        System.arraycopy(args, 0, allArgs, 3, args.length);
        this.connection.sendCommand(Protocol.Command.ACL, allArgs);
        return this.connection.getBinaryBulkReply();
    }
    
    @Override
    public byte[] aclDryRunBinary(final byte[] username, final CommandArguments commandArgs) {
        this.checkIsInMultiOrPipeline();
        final CommandArguments allArgs = new CommandArguments(Protocol.Command.ACL).add(Protocol.Keyword.DRYRUN).add(username);
        final Iterator<Rawable> it = commandArgs.iterator();
        while (it.hasNext()) {
            allArgs.add(it.next());
        }
        this.connection.sendCommand(allArgs);
        return this.connection.getBinaryBulkReply();
    }
    
    @Override
    public String clientKill(final String ipPort) {
        this.checkIsInMultiOrPipeline();
        this.connection.sendCommand(Protocol.Command.CLIENT, Protocol.Keyword.KILL.name(), ipPort);
        return this.connection.getStatusCodeReply();
    }
    
    @Override
    public String clientGetname() {
        this.checkIsInMultiOrPipeline();
        this.connection.sendCommand(Protocol.Command.CLIENT, Protocol.Keyword.GETNAME);
        return this.connection.getBulkReply();
    }
    
    @Override
    public String clientList() {
        this.checkIsInMultiOrPipeline();
        this.connection.sendCommand(Protocol.Command.CLIENT, Protocol.Keyword.LIST);
        return this.connection.getBulkReply();
    }
    
    @Override
    public String clientList(final ClientType type) {
        this.checkIsInMultiOrPipeline();
        this.connection.sendCommand(Protocol.Command.CLIENT, new byte[][] { Protocol.Keyword.LIST.getRaw(), Protocol.Keyword.TYPE.getRaw(), type.getRaw() });
        return this.connection.getBulkReply();
    }
    
    @Override
    public String clientList(final long... clientIds) {
        this.checkIsInMultiOrPipeline();
        this.connection.sendCommand(Protocol.Command.CLIENT, this.clientListParams(clientIds));
        return this.connection.getBulkReply();
    }
    
    @Override
    public String clientInfo() {
        this.checkIsInMultiOrPipeline();
        this.connection.sendCommand(Protocol.Command.CLIENT, Protocol.Keyword.INFO);
        return this.connection.getBulkReply();
    }
    
    @Override
    public String clientSetname(final String name) {
        this.checkIsInMultiOrPipeline();
        this.connection.sendCommand(Protocol.Command.CLIENT, Protocol.Keyword.SETNAME.name(), name);
        return this.connection.getStatusCodeReply();
    }
    
    @Override
    public String migrate(final String host, final int port, final String key, final int destinationDb, final int timeout) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.migrate(host, port, key, destinationDb, timeout));
    }
    
    @Override
    public String migrate(final String host, final int port, final int destinationDB, final int timeout, final MigrateParams params, final String... keys) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.migrate(host, port, destinationDB, timeout, params, keys));
    }
    
    @Override
    public String migrate(final String host, final int port, final String key, final int timeout) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.migrate(host, port, key, timeout));
    }
    
    @Override
    public String migrate(final String host, final int port, final int timeout, final MigrateParams params, final String... keys) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.migrate(host, port, timeout, params, keys));
    }
    
    @Override
    public ScanResult<String> scan(final String cursor) {
        return this.connection.executeCommand(this.commandObjects.scan(cursor));
    }
    
    @Override
    public ScanResult<String> scan(final String cursor, final ScanParams params) {
        return this.connection.executeCommand(this.commandObjects.scan(cursor, params));
    }
    
    @Override
    public ScanResult<String> scan(final String cursor, final ScanParams params, final String type) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.scan(cursor, params, type));
    }
    
    @Override
    public ScanResult<Map.Entry<String, String>> hscan(final String key, final String cursor, final ScanParams params) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.hscan(key, cursor, params));
    }
    
    @Override
    public ScanResult<String> sscan(final String key, final String cursor, final ScanParams params) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.sscan(key, cursor, params));
    }
    
    @Override
    public ScanResult<Tuple> zscan(final String key, final String cursor, final ScanParams params) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.zscan(key, cursor, params));
    }
    
    @Override
    public String readonly() {
        this.checkIsInMultiOrPipeline();
        this.connection.sendCommand(Protocol.Command.READONLY);
        return this.connection.getStatusCodeReply();
    }
    
    @Override
    public String readwrite() {
        this.checkIsInMultiOrPipeline();
        this.connection.sendCommand(Protocol.Command.READWRITE);
        return this.connection.getStatusCodeReply();
    }
    
    @Override
    public String clusterNodes() {
        this.checkIsInMultiOrPipeline();
        this.connection.sendCommand(Protocol.Command.CLUSTER, Protocol.ClusterKeyword.NODES);
        return this.connection.getBulkReply();
    }
    
    @Override
    public String clusterMeet(final String ip, final int port) {
        this.checkIsInMultiOrPipeline();
        this.connection.sendCommand(Protocol.Command.CLUSTER, Protocol.ClusterKeyword.MEET.name(), ip, Integer.toString(port));
        return this.connection.getStatusCodeReply();
    }
    
    @Override
    public String clusterReset() {
        this.checkIsInMultiOrPipeline();
        this.connection.sendCommand(Protocol.Command.CLUSTER, Protocol.ClusterKeyword.RESET);
        return this.connection.getStatusCodeReply();
    }
    
    @Override
    public String clusterReset(final ClusterResetType resetType) {
        this.checkIsInMultiOrPipeline();
        this.connection.sendCommand(Protocol.Command.CLUSTER, new byte[][] { Protocol.ClusterKeyword.RESET.getRaw(), resetType.getRaw() });
        return this.connection.getStatusCodeReply();
    }
    
    @Override
    public String clusterAddSlots(final int... slots) {
        this.checkIsInMultiOrPipeline();
        this.connection.sendCommand(Protocol.Command.CLUSTER, joinParameters(Protocol.ClusterKeyword.ADDSLOTS.getRaw(), joinParameters(slots)));
        return this.connection.getStatusCodeReply();
    }
    
    @Override
    public String clusterDelSlots(final int... slots) {
        this.checkIsInMultiOrPipeline();
        this.connection.sendCommand(Protocol.Command.CLUSTER, joinParameters(Protocol.ClusterKeyword.DELSLOTS.getRaw(), joinParameters(slots)));
        return this.connection.getStatusCodeReply();
    }
    
    @Override
    public String clusterInfo() {
        this.checkIsInMultiOrPipeline();
        this.connection.sendCommand(Protocol.Command.CLUSTER, Protocol.ClusterKeyword.INFO);
        return this.connection.getStatusCodeReply();
    }
    
    @Override
    public List<String> clusterGetKeysInSlot(final int slot, final int count) {
        this.checkIsInMultiOrPipeline();
        this.connection.sendCommand(Protocol.Command.CLUSTER, new byte[][] { Protocol.ClusterKeyword.GETKEYSINSLOT.getRaw(), Protocol.toByteArray(slot), Protocol.toByteArray(count) });
        return this.connection.getMultiBulkReply();
    }
    
    @Override
    public List<byte[]> clusterGetKeysInSlotBinary(final int slot, final int count) {
        this.checkIsInMultiOrPipeline();
        this.connection.sendCommand(Protocol.Command.CLUSTER, new byte[][] { Protocol.ClusterKeyword.GETKEYSINSLOT.getRaw(), Protocol.toByteArray(slot), Protocol.toByteArray(count) });
        return this.connection.getBinaryMultiBulkReply();
    }
    
    @Override
    public String clusterSetSlotNode(final int slot, final String nodeId) {
        this.checkIsInMultiOrPipeline();
        this.connection.sendCommand(Protocol.Command.CLUSTER, new byte[][] { Protocol.ClusterKeyword.SETSLOT.getRaw(), Protocol.toByteArray(slot), Protocol.ClusterKeyword.NODE.getRaw(), SafeEncoder.encode(nodeId) });
        return this.connection.getStatusCodeReply();
    }
    
    @Override
    public String clusterSetSlotMigrating(final int slot, final String nodeId) {
        this.checkIsInMultiOrPipeline();
        this.connection.sendCommand(Protocol.Command.CLUSTER, new byte[][] { Protocol.ClusterKeyword.SETSLOT.getRaw(), Protocol.toByteArray(slot), Protocol.ClusterKeyword.MIGRATING.getRaw(), SafeEncoder.encode(nodeId) });
        return this.connection.getStatusCodeReply();
    }
    
    @Override
    public String clusterSetSlotImporting(final int slot, final String nodeId) {
        this.checkIsInMultiOrPipeline();
        this.connection.sendCommand(Protocol.Command.CLUSTER, new byte[][] { Protocol.ClusterKeyword.SETSLOT.getRaw(), Protocol.toByteArray(slot), Protocol.ClusterKeyword.IMPORTING.getRaw(), SafeEncoder.encode(nodeId) });
        return this.connection.getStatusCodeReply();
    }
    
    @Override
    public String clusterSetSlotStable(final int slot) {
        this.checkIsInMultiOrPipeline();
        this.connection.sendCommand(Protocol.Command.CLUSTER, new byte[][] { Protocol.ClusterKeyword.SETSLOT.getRaw(), Protocol.toByteArray(slot), Protocol.ClusterKeyword.STABLE.getRaw() });
        return this.connection.getStatusCodeReply();
    }
    
    @Override
    public String clusterForget(final String nodeId) {
        this.checkIsInMultiOrPipeline();
        this.connection.sendCommand(Protocol.Command.CLUSTER, Protocol.ClusterKeyword.FORGET.name(), nodeId);
        return this.connection.getStatusCodeReply();
    }
    
    @Override
    public String clusterFlushSlots() {
        this.checkIsInMultiOrPipeline();
        this.connection.sendCommand(Protocol.Command.CLUSTER, Protocol.ClusterKeyword.FLUSHSLOTS);
        return this.connection.getStatusCodeReply();
    }
    
    @Override
    public long clusterKeySlot(final String key) {
        this.checkIsInMultiOrPipeline();
        this.connection.sendCommand(Protocol.Command.CLUSTER, Protocol.ClusterKeyword.KEYSLOT.name(), key);
        return this.connection.getIntegerReply();
    }
    
    @Override
    public long clusterCountFailureReports(final String nodeId) {
        this.checkIsInMultiOrPipeline();
        this.connection.sendCommand(Protocol.Command.CLUSTER, "COUNT-FAILURE-REPORTS", nodeId);
        return this.connection.getIntegerReply();
    }
    
    @Override
    public long clusterCountKeysInSlot(final int slot) {
        this.checkIsInMultiOrPipeline();
        this.connection.sendCommand(Protocol.Command.CLUSTER, new byte[][] { Protocol.ClusterKeyword.COUNTKEYSINSLOT.getRaw(), Protocol.toByteArray(slot) });
        return this.connection.getIntegerReply();
    }
    
    @Override
    public String clusterSaveConfig() {
        this.checkIsInMultiOrPipeline();
        this.connection.sendCommand(Protocol.Command.CLUSTER, Protocol.ClusterKeyword.SAVECONFIG);
        return this.connection.getStatusCodeReply();
    }
    
    @Override
    public String clusterSetConfigEpoch(final long configEpoch) {
        this.checkIsInMultiOrPipeline();
        this.connection.sendCommand(Protocol.Command.CLUSTER, "SET-CONFIG-EPOCH", Long.toString(configEpoch));
        return this.connection.getStatusCodeReply();
    }
    
    @Override
    public String clusterBumpEpoch() {
        this.checkIsInMultiOrPipeline();
        this.connection.sendCommand(Protocol.Command.CLUSTER, Protocol.ClusterKeyword.BUMPEPOCH);
        return this.connection.getStatusCodeReply();
    }
    
    @Override
    public String clusterReplicate(final String nodeId) {
        this.checkIsInMultiOrPipeline();
        this.connection.sendCommand(Protocol.Command.CLUSTER, Protocol.ClusterKeyword.REPLICATE.name(), nodeId);
        return this.connection.getStatusCodeReply();
    }
    
    @Deprecated
    @Override
    public List<String> clusterSlaves(final String nodeId) {
        this.checkIsInMultiOrPipeline();
        this.connection.sendCommand(Protocol.Command.CLUSTER, Protocol.ClusterKeyword.SLAVES.name(), nodeId);
        return this.connection.getMultiBulkReply();
    }
    
    @Override
    public List<String> clusterReplicas(final String nodeId) {
        this.checkIsInMultiOrPipeline();
        this.connection.sendCommand(Protocol.Command.CLUSTER, Protocol.ClusterKeyword.REPLICAS.name(), nodeId);
        return this.connection.getMultiBulkReply();
    }
    
    @Override
    public String clusterFailover() {
        this.checkIsInMultiOrPipeline();
        this.connection.sendCommand(Protocol.Command.CLUSTER, Protocol.ClusterKeyword.FAILOVER);
        return this.connection.getStatusCodeReply();
    }
    
    @Override
    public String clusterFailover(final ClusterFailoverOption failoverOption) {
        this.checkIsInMultiOrPipeline();
        this.connection.sendCommand(Protocol.Command.CLUSTER, new byte[][] { Protocol.ClusterKeyword.FAILOVER.getRaw(), failoverOption.getRaw() });
        return this.connection.getStatusCodeReply();
    }
    
    @Override
    public List<Object> clusterSlots() {
        this.checkIsInMultiOrPipeline();
        this.connection.sendCommand(Protocol.Command.CLUSTER, Protocol.ClusterKeyword.SLOTS);
        return this.connection.getObjectMultiBulkReply();
    }
    
    @Override
    public String clusterMyId() {
        this.checkIsInMultiOrPipeline();
        this.connection.sendCommand(Protocol.Command.CLUSTER, Protocol.ClusterKeyword.MYID);
        return this.connection.getBulkReply();
    }
    
    @Override
    public List<Map<String, Object>> clusterLinks() {
        this.checkIsInMultiOrPipeline();
        this.connection.sendCommand(Protocol.Command.CLUSTER, Protocol.ClusterKeyword.LINKS);
        return this.connection.getObjectMultiBulkReply().stream().map((Function<? super Object, ?>)BuilderFactory.ENCODED_OBJECT_MAP::build).collect((Collector<? super Object, ?, List<Map<String, Object>>>)Collectors.toList());
    }
    
    @Override
    public String clusterAddSlotsRange(final int... ranges) {
        this.checkIsInMultiOrPipeline();
        this.connection.sendCommand(Protocol.Command.CLUSTER, joinParameters(Protocol.ClusterKeyword.ADDSLOTSRANGE.getRaw(), joinParameters(ranges)));
        return this.connection.getStatusCodeReply();
    }
    
    @Override
    public String clusterDelSlotsRange(final int... ranges) {
        this.checkIsInMultiOrPipeline();
        this.connection.sendCommand(Protocol.Command.CLUSTER, joinParameters(Protocol.ClusterKeyword.DELSLOTSRANGE.getRaw(), joinParameters(ranges)));
        return this.connection.getStatusCodeReply();
    }
    
    @Override
    public String asking() {
        this.checkIsInMultiOrPipeline();
        this.connection.sendCommand(Protocol.Command.ASKING);
        return this.connection.getStatusCodeReply();
    }
    
    @Override
    public long pfadd(final String key, final String... elements) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.pfadd(key, elements));
    }
    
    @Override
    public long pfcount(final String key) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.pfcount(key));
    }
    
    @Override
    public long pfcount(final String... keys) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.pfcount(keys));
    }
    
    @Override
    public String pfmerge(final String destkey, final String... sourcekeys) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.pfmerge(destkey, sourcekeys));
    }
    
    @Override
    public Object fcall(final String name, final List<String> keys, final List<String> args) {
        return this.connection.executeCommand(this.commandObjects.fcall(name, keys, args));
    }
    
    @Override
    public Object fcallReadonly(final String name, final List<String> keys, final List<String> args) {
        return this.connection.executeCommand(this.commandObjects.fcallReadonly(name, keys, args));
    }
    
    @Override
    public String functionDelete(final String libraryName) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.functionDelete(libraryName));
    }
    
    @Override
    public String functionLoad(final String functionCode) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.functionLoad(functionCode));
    }
    
    @Override
    public String functionLoadReplace(final String functionCode) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.functionLoadReplace(functionCode));
    }
    
    @Override
    public FunctionStats functionStats() {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.functionStats());
    }
    
    @Override
    public String functionFlush() {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.functionFlush());
    }
    
    @Override
    public String functionFlush(final FlushMode mode) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.functionFlush(mode));
    }
    
    @Override
    public String functionKill() {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.functionKill());
    }
    
    @Override
    public List<LibraryInfo> functionList() {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.functionList());
    }
    
    @Override
    public List<LibraryInfo> functionList(final String libraryNamePattern) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.functionList(libraryNamePattern));
    }
    
    @Override
    public List<LibraryInfo> functionListWithCode() {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.functionListWithCode());
    }
    
    @Override
    public List<LibraryInfo> functionListWithCode(final String libraryNamePattern) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.functionListWithCode(libraryNamePattern));
    }
    
    @Override
    public long geoadd(final String key, final double longitude, final double latitude, final String member) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.geoadd(key, longitude, latitude, member));
    }
    
    @Override
    public long geoadd(final String key, final Map<String, GeoCoordinate> memberCoordinateMap) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.geoadd(key, memberCoordinateMap));
    }
    
    @Override
    public long geoadd(final String key, final GeoAddParams params, final Map<String, GeoCoordinate> memberCoordinateMap) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.geoadd(key, params, memberCoordinateMap));
    }
    
    @Override
    public Double geodist(final String key, final String member1, final String member2) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.geodist(key, member1, member2));
    }
    
    @Override
    public Double geodist(final String key, final String member1, final String member2, final GeoUnit unit) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.geodist(key, member1, member2, unit));
    }
    
    @Override
    public List<String> geohash(final String key, final String... members) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.geohash(key, members));
    }
    
    @Override
    public List<GeoCoordinate> geopos(final String key, final String... members) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.geopos(key, members));
    }
    
    @Override
    public List<GeoRadiusResponse> georadius(final String key, final double longitude, final double latitude, final double radius, final GeoUnit unit) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.georadius(key, longitude, latitude, radius, unit));
    }
    
    @Override
    public List<GeoRadiusResponse> georadiusReadonly(final String key, final double longitude, final double latitude, final double radius, final GeoUnit unit) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.georadiusReadonly(key, longitude, latitude, radius, unit));
    }
    
    @Override
    public List<GeoRadiusResponse> georadius(final String key, final double longitude, final double latitude, final double radius, final GeoUnit unit, final GeoRadiusParam param) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.georadius(key, longitude, latitude, radius, unit, param));
    }
    
    @Override
    public long georadiusStore(final String key, final double longitude, final double latitude, final double radius, final GeoUnit unit, final GeoRadiusParam param, final GeoRadiusStoreParam storeParam) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.georadiusStore(key, longitude, latitude, radius, unit, param, storeParam));
    }
    
    @Override
    public List<GeoRadiusResponse> georadiusReadonly(final String key, final double longitude, final double latitude, final double radius, final GeoUnit unit, final GeoRadiusParam param) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.georadiusReadonly(key, longitude, latitude, radius, unit, param));
    }
    
    @Override
    public List<GeoRadiusResponse> georadiusByMember(final String key, final String member, final double radius, final GeoUnit unit) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.georadiusByMember(key, member, radius, unit));
    }
    
    @Override
    public List<GeoRadiusResponse> georadiusByMemberReadonly(final String key, final String member, final double radius, final GeoUnit unit) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.georadiusByMemberReadonly(key, member, radius, unit));
    }
    
    @Override
    public List<GeoRadiusResponse> georadiusByMember(final String key, final String member, final double radius, final GeoUnit unit, final GeoRadiusParam param) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.georadiusByMember(key, member, radius, unit, param));
    }
    
    @Override
    public long georadiusByMemberStore(final String key, final String member, final double radius, final GeoUnit unit, final GeoRadiusParam param, final GeoRadiusStoreParam storeParam) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.georadiusByMemberStore(key, member, radius, unit, param, storeParam));
    }
    
    @Override
    public List<GeoRadiusResponse> georadiusByMemberReadonly(final String key, final String member, final double radius, final GeoUnit unit, final GeoRadiusParam param) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.georadiusByMemberReadonly(key, member, radius, unit, param));
    }
    
    @Override
    public List<GeoRadiusResponse> geosearch(final String key, final String member, final double radius, final GeoUnit unit) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.geosearch(key, member, radius, unit));
    }
    
    @Override
    public List<GeoRadiusResponse> geosearch(final String key, final GeoCoordinate coord, final double radius, final GeoUnit unit) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.geosearch(key, coord, radius, unit));
    }
    
    @Override
    public List<GeoRadiusResponse> geosearch(final String key, final String member, final double width, final double height, final GeoUnit unit) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.geosearch(key, member, width, height, unit));
    }
    
    @Override
    public List<GeoRadiusResponse> geosearch(final String key, final GeoCoordinate coord, final double width, final double height, final GeoUnit unit) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.geosearch(key, coord, width, height, unit));
    }
    
    @Override
    public List<GeoRadiusResponse> geosearch(final String key, final GeoSearchParam params) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.geosearch(key, params));
    }
    
    @Override
    public long geosearchStore(final String dest, final String src, final String member, final double radius, final GeoUnit unit) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.geosearchStore(dest, src, member, radius, unit));
    }
    
    @Override
    public long geosearchStore(final String dest, final String src, final GeoCoordinate coord, final double radius, final GeoUnit unit) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.geosearchStore(dest, src, coord, radius, unit));
    }
    
    @Override
    public long geosearchStore(final String dest, final String src, final String member, final double width, final double height, final GeoUnit unit) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.geosearchStore(dest, src, member, width, height, unit));
    }
    
    @Override
    public long geosearchStore(final String dest, final String src, final GeoCoordinate coord, final double width, final double height, final GeoUnit unit) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.geosearchStore(dest, src, coord, width, height, unit));
    }
    
    @Override
    public long geosearchStore(final String dest, final String src, final GeoSearchParam params) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.geosearchStore(dest, src, params));
    }
    
    @Override
    public long geosearchStoreStoreDist(final String dest, final String src, final GeoSearchParam params) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.geosearchStoreStoreDist(dest, src, params));
    }
    
    @Override
    public String moduleLoad(final String path) {
        this.checkIsInMultiOrPipeline();
        this.connection.sendCommand(Protocol.Command.MODULE, Protocol.Keyword.LOAD.name(), path);
        return this.connection.getStatusCodeReply();
    }
    
    @Override
    public String moduleLoad(final String path, final String... args) {
        this.checkIsInMultiOrPipeline();
        this.connection.sendCommand(Protocol.Command.MODULE, joinParameters(Protocol.Keyword.LOAD.name(), path, args));
        return this.connection.getStatusCodeReply();
    }
    
    @Override
    public String moduleUnload(final String name) {
        this.checkIsInMultiOrPipeline();
        this.connection.sendCommand(Protocol.Command.MODULE, Protocol.Keyword.UNLOAD.name(), name);
        return this.connection.getStatusCodeReply();
    }
    
    @Override
    public List<Module> moduleList() {
        this.checkIsInMultiOrPipeline();
        this.connection.sendCommand(Protocol.Command.MODULE, Protocol.Keyword.LIST);
        return BuilderFactory.MODULE_LIST.build(this.connection.getObjectMultiBulkReply());
    }
    
    @Override
    public List<Long> bitfield(final String key, final String... arguments) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.bitfield(key, arguments));
    }
    
    @Override
    public List<Long> bitfieldReadonly(final String key, final String... arguments) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.bitfieldReadonly(key, arguments));
    }
    
    @Override
    public long hstrlen(final String key, final String field) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.hstrlen(key, field));
    }
    
    @Override
    public String memoryDoctor() {
        this.checkIsInMultiOrPipeline();
        this.connection.sendCommand(Protocol.Command.MEMORY, Protocol.Keyword.DOCTOR);
        return this.connection.getBulkReply();
    }
    
    @Override
    public Long memoryUsage(final String key) {
        this.checkIsInMultiOrPipeline();
        this.connection.sendCommand(Protocol.Command.MEMORY, Protocol.Keyword.USAGE.name(), key);
        return this.connection.getIntegerReply();
    }
    
    @Override
    public Long memoryUsage(final String key, final int samples) {
        this.checkIsInMultiOrPipeline();
        this.connection.sendCommand(Protocol.Command.MEMORY, new byte[][] { Protocol.Keyword.USAGE.getRaw(), SafeEncoder.encode(key), Protocol.Keyword.SAMPLES.getRaw(), Protocol.toByteArray(samples) });
        return this.connection.getIntegerReply();
    }
    
    @Override
    public String memoryPurge() {
        this.checkIsInMultiOrPipeline();
        this.connection.sendCommand(Protocol.Command.MEMORY, Protocol.Keyword.PURGE);
        return this.connection.getBulkReply();
    }
    
    @Override
    public Map<String, Object> memoryStats() {
        this.checkIsInMultiOrPipeline();
        this.connection.sendCommand(Protocol.Command.MEMORY, Protocol.Keyword.STATS);
        return BuilderFactory.ENCODED_OBJECT_MAP.build(this.connection.getOne());
    }
    
    @Override
    public String lolwut() {
        this.checkIsInMultiOrPipeline();
        this.connection.sendCommand(Protocol.Command.LOLWUT);
        return this.connection.getBulkReply();
    }
    
    @Override
    public String lolwut(final LolwutParams lolwutParams) {
        this.checkIsInMultiOrPipeline();
        this.connection.sendCommand(new CommandArguments(Protocol.Command.LOLWUT).addParams(lolwutParams));
        return this.connection.getBulkReply();
    }
    
    @Override
    public StreamEntryID xadd(final String key, final StreamEntryID id, final Map<String, String> hash) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.xadd(key, id, hash));
    }
    
    @Override
    public StreamEntryID xadd(final String key, final XAddParams params, final Map<String, String> hash) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.xadd(key, params, hash));
    }
    
    @Override
    public long xlen(final String key) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.xlen(key));
    }
    
    @Override
    public List<StreamEntry> xrange(final String key, final StreamEntryID start, final StreamEntryID end) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.xrange(key, start, end));
    }
    
    @Override
    public List<StreamEntry> xrange(final String key, final StreamEntryID start, final StreamEntryID end, final int count) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.xrange(key, start, end, count));
    }
    
    @Override
    public List<StreamEntry> xrevrange(final String key, final StreamEntryID end, final StreamEntryID start) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.xrevrange(key, end, start));
    }
    
    @Override
    public List<StreamEntry> xrevrange(final String key, final StreamEntryID end, final StreamEntryID start, final int count) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.xrevrange(key, end, start, count));
    }
    
    @Override
    public List<StreamEntry> xrange(final String key, final String start, final String end) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.xrange(key, start, end));
    }
    
    @Override
    public List<StreamEntry> xrange(final String key, final String start, final String end, final int count) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.xrange(key, start, end, count));
    }
    
    @Override
    public List<StreamEntry> xrevrange(final String key, final String end, final String start) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.xrevrange(key, end, start));
    }
    
    @Override
    public List<StreamEntry> xrevrange(final String key, final String end, final String start, final int count) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.xrevrange(key, end, start, count));
    }
    
    @Override
    public List<Map.Entry<String, List<StreamEntry>>> xread(final XReadParams xReadParams, final Map<String, StreamEntryID> streams) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.xread(xReadParams, streams));
    }
    
    @Override
    public long xack(final String key, final String group, final StreamEntryID... ids) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.xack(key, group, ids));
    }
    
    @Override
    public String xgroupCreate(final String key, final String groupName, final StreamEntryID id, final boolean makeStream) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.xgroupCreate(key, groupName, id, makeStream));
    }
    
    @Override
    public String xgroupSetID(final String key, final String groupName, final StreamEntryID id) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.xgroupSetID(key, groupName, id));
    }
    
    @Override
    public long xgroupDestroy(final String key, final String groupName) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.xgroupDestroy(key, groupName));
    }
    
    @Override
    public boolean xgroupCreateConsumer(final String key, final String groupName, final String consumerName) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.xgroupCreateConsumer(key, groupName, consumerName));
    }
    
    @Override
    public long xgroupDelConsumer(final String key, final String groupName, final String consumerName) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.xgroupDelConsumer(key, groupName, consumerName));
    }
    
    @Override
    public long xdel(final String key, final StreamEntryID... ids) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.xdel(key, ids));
    }
    
    @Override
    public long xtrim(final String key, final long maxLen, final boolean approximateLength) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.xtrim(key, maxLen, approximateLength));
    }
    
    @Override
    public long xtrim(final String key, final XTrimParams params) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.xtrim(key, params));
    }
    
    @Override
    public List<Map.Entry<String, List<StreamEntry>>> xreadGroup(final String groupName, final String consumer, final XReadGroupParams xReadGroupParams, final Map<String, StreamEntryID> streams) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.xreadGroup(groupName, consumer, xReadGroupParams, streams));
    }
    
    @Override
    public StreamPendingSummary xpending(final String key, final String groupName) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.xpending(key, groupName));
    }
    
    @Deprecated
    @Override
    public List<StreamPendingEntry> xpending(final String key, final String groupName, final StreamEntryID start, final StreamEntryID end, final int count, final String consumerName) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.xpending(key, groupName, start, end, count, consumerName));
    }
    
    @Override
    public List<StreamPendingEntry> xpending(final String key, final String groupName, final XPendingParams params) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.xpending(key, groupName, params));
    }
    
    @Override
    public List<StreamEntry> xclaim(final String key, final String group, final String consumerName, final long minIdleTime, final XClaimParams params, final StreamEntryID... ids) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.xclaim(key, group, consumerName, minIdleTime, params, ids));
    }
    
    @Override
    public List<StreamEntryID> xclaimJustId(final String key, final String group, final String consumerName, final long minIdleTime, final XClaimParams params, final StreamEntryID... ids) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.xclaimJustId(key, group, consumerName, minIdleTime, params, ids));
    }
    
    @Override
    public Map.Entry<StreamEntryID, List<StreamEntry>> xautoclaim(final String key, final String group, final String consumerName, final long minIdleTime, final StreamEntryID start, final XAutoClaimParams params) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.xautoclaim(key, group, consumerName, minIdleTime, start, params));
    }
    
    @Override
    public Map.Entry<StreamEntryID, List<StreamEntryID>> xautoclaimJustId(final String key, final String group, final String consumerName, final long minIdleTime, final StreamEntryID start, final XAutoClaimParams params) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.xautoclaimJustId(key, group, consumerName, minIdleTime, start, params));
    }
    
    @Override
    public StreamInfo xinfoStream(final String key) {
        return this.connection.executeCommand(this.commandObjects.xinfoStream(key));
    }
    
    @Override
    public StreamFullInfo xinfoStreamFull(final String key) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.xinfoStreamFull(key));
    }
    
    @Override
    public StreamFullInfo xinfoStreamFull(final String key, final int count) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.xinfoStreamFull(key, count));
    }
    
    @Deprecated
    @Override
    public List<StreamGroupInfo> xinfoGroup(final String key) {
        return this.connection.executeCommand(this.commandObjects.xinfoGroup(key));
    }
    
    @Override
    public List<StreamGroupInfo> xinfoGroups(final String key) {
        return this.connection.executeCommand(this.commandObjects.xinfoGroups(key));
    }
    
    @Override
    public List<StreamConsumersInfo> xinfoConsumers(final String key, final String group) {
        return this.connection.executeCommand(this.commandObjects.xinfoConsumers(key, group));
    }
    
    @Override
    public Object fcall(final byte[] name, final List<byte[]> keys, final List<byte[]> args) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.fcall(name, keys, args));
    }
    
    @Override
    public Object fcallReadonly(final byte[] name, final List<byte[]> keys, final List<byte[]> args) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.fcallReadonly(name, keys, args));
    }
    
    @Override
    public String functionDelete(final byte[] libraryName) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.functionDelete(libraryName));
    }
    
    @Override
    public byte[] functionDump() {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.functionDump());
    }
    
    @Override
    public List<Object> functionListBinary() {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.functionListBinary());
    }
    
    @Override
    public List<Object> functionList(final byte[] libraryNamePattern) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.functionList(libraryNamePattern));
    }
    
    @Override
    public List<Object> functionListWithCodeBinary() {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.functionListWithCodeBinary());
    }
    
    @Override
    public List<Object> functionListWithCode(final byte[] libraryNamePattern) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.functionListWithCode(libraryNamePattern));
    }
    
    @Override
    public String functionLoad(final byte[] functionCode) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.functionLoad(functionCode));
    }
    
    @Override
    public String functionLoadReplace(final byte[] functionCode) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.functionLoadReplace(functionCode));
    }
    
    @Override
    public String functionRestore(final byte[] serializedValue) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.functionRestore(serializedValue));
    }
    
    @Override
    public String functionRestore(final byte[] serializedValue, final FunctionRestorePolicy policy) {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.functionRestore(serializedValue, policy));
    }
    
    @Override
    public Object functionStatsBinary() {
        this.checkIsInMultiOrPipeline();
        return this.connection.executeCommand(this.commandObjects.functionStatsBinary());
    }
    
    public Object sendCommand(final ProtocolCommand cmd, final String... args) {
        this.checkIsInMultiOrPipeline();
        this.connection.sendCommand(cmd, args);
        return this.connection.getOne();
    }
    
    public Object sendBlockingCommand(final ProtocolCommand cmd, final String... args) {
        this.checkIsInMultiOrPipeline();
        this.connection.sendCommand(cmd, args);
        this.connection.setTimeoutInfinite();
        try {
            return this.connection.getOne();
        }
        finally {
            this.connection.rollbackTimeout();
        }
    }
    
    private static byte[][] joinParameters(final int... params) {
        final byte[][] result = new byte[params.length][];
        for (int i = 0; i < params.length; ++i) {
            result[i] = Protocol.toByteArray(params[i]);
        }
        return result;
    }
    
    private static byte[][] joinParameters(final byte[] first, final byte[][] rest) {
        final byte[][] result = new byte[rest.length + 1][];
        result[0] = first;
        System.arraycopy(rest, 0, result, 1, rest.length);
        return result;
    }
    
    private static byte[][] joinParameters(final byte[] first, final byte[] second, final byte[][] rest) {
        final byte[][] result = new byte[rest.length + 2][];
        result[0] = first;
        result[1] = second;
        System.arraycopy(rest, 0, result, 2, rest.length);
        return result;
    }
    
    private static String[] joinParameters(final String first, final String[] rest) {
        final String[] result = new String[rest.length + 1];
        result[0] = first;
        System.arraycopy(rest, 0, result, 1, rest.length);
        return result;
    }
    
    private static String[] joinParameters(final String first, final String second, final String[] rest) {
        final String[] result = new String[rest.length + 2];
        result[0] = first;
        result[1] = second;
        System.arraycopy(rest, 0, result, 2, rest.length);
        return result;
    }
    
    static {
        DUMMY_ARRAY = new byte[0][];
    }
}
