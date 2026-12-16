// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xc_libs.redis.jedis;

import java.util.Arrays;
import java.util.concurrent.atomic.AtomicBoolean;
import org.slf4j.LoggerFactory;
import java.util.List;
import me.yic.xc_libs.redis.jedis.exceptions.JedisConnectionException;
import me.yic.xc_libs.redis.jedis.exceptions.JedisException;
import java.util.Iterator;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.function.Function;
import java.util.ArrayList;
import me.yic.xc_libs.pool2.pool2.PooledObjectFactory;
import me.yic.xc_libs.pool2.pool2.impl.GenericObjectPoolConfig;
import java.util.Set;
import java.util.Collection;
import org.slf4j.Logger;
import me.yic.xc_libs.redis.jedis.util.Pool;

public class JedisSentinelPool extends Pool<Jedis>
{
    private static final Logger LOG;
    private final JedisFactory factory;
    private final JedisClientConfig sentinelClientConfig;
    protected final Collection<MasterListener> masterListeners;
    private volatile HostAndPort currentHostMaster;
    private final Object initPoolLock;
    
    public JedisSentinelPool(final String masterName, final Set<String> sentinels, final GenericObjectPoolConfig<Jedis> poolConfig) {
        this(masterName, sentinels, poolConfig, 2000, null, 0);
    }
    
    public JedisSentinelPool(final String masterName, final Set<String> sentinels) {
        this(masterName, sentinels, new GenericObjectPoolConfig<Jedis>(), 2000, null, 0);
    }
    
    public JedisSentinelPool(final String masterName, final Set<String> sentinels, final String password) {
        this(masterName, sentinels, new GenericObjectPoolConfig<Jedis>(), 2000, password);
    }
    
    public JedisSentinelPool(final String masterName, final Set<String> sentinels, final String password, final String sentinelPassword) {
        this(masterName, sentinels, new GenericObjectPoolConfig<Jedis>(), 2000, 2000, password, 0, null, 2000, 2000, sentinelPassword, null);
    }
    
    public JedisSentinelPool(final String masterName, final Set<String> sentinels, final GenericObjectPoolConfig<Jedis> poolConfig, final int timeout, final String password) {
        this(masterName, sentinels, poolConfig, timeout, password, 0);
    }
    
    public JedisSentinelPool(final String masterName, final Set<String> sentinels, final GenericObjectPoolConfig<Jedis> poolConfig, final int timeout) {
        this(masterName, sentinels, poolConfig, timeout, null, 0);
    }
    
    public JedisSentinelPool(final String masterName, final Set<String> sentinels, final GenericObjectPoolConfig<Jedis> poolConfig, final String password) {
        this(masterName, sentinels, poolConfig, 2000, password);
    }
    
    public JedisSentinelPool(final String masterName, final Set<String> sentinels, final GenericObjectPoolConfig<Jedis> poolConfig, final int timeout, final String password, final int database) {
        this(masterName, sentinels, poolConfig, timeout, timeout, null, password, database);
    }
    
    public JedisSentinelPool(final String masterName, final Set<String> sentinels, final GenericObjectPoolConfig<Jedis> poolConfig, final int timeout, final String user, final String password, final int database) {
        this(masterName, sentinels, poolConfig, timeout, timeout, user, password, database);
    }
    
    public JedisSentinelPool(final String masterName, final Set<String> sentinels, final GenericObjectPoolConfig<Jedis> poolConfig, final int timeout, final String password, final int database, final String clientName) {
        this(masterName, sentinels, poolConfig, timeout, timeout, password, database, clientName);
    }
    
    public JedisSentinelPool(final String masterName, final Set<String> sentinels, final GenericObjectPoolConfig<Jedis> poolConfig, final int timeout, final String user, final String password, final int database, final String clientName) {
        this(masterName, sentinels, poolConfig, timeout, timeout, user, password, database, clientName);
    }
    
    public JedisSentinelPool(final String masterName, final Set<String> sentinels, final GenericObjectPoolConfig<Jedis> poolConfig, final int connectionTimeout, final int soTimeout, final String password, final int database) {
        this(masterName, sentinels, poolConfig, connectionTimeout, soTimeout, null, password, database, null);
    }
    
    public JedisSentinelPool(final String masterName, final Set<String> sentinels, final GenericObjectPoolConfig<Jedis> poolConfig, final int connectionTimeout, final int soTimeout, final String user, final String password, final int database) {
        this(masterName, sentinels, poolConfig, connectionTimeout, soTimeout, user, password, database, null);
    }
    
    public JedisSentinelPool(final String masterName, final Set<String> sentinels, final GenericObjectPoolConfig<Jedis> poolConfig, final int connectionTimeout, final int soTimeout, final String password, final int database, final String clientName) {
        this(masterName, sentinels, poolConfig, connectionTimeout, soTimeout, null, password, database, clientName);
    }
    
    public JedisSentinelPool(final String masterName, final Set<String> sentinels, final GenericObjectPoolConfig<Jedis> poolConfig, final int connectionTimeout, final int soTimeout, final String user, final String password, final int database, final String clientName) {
        this(masterName, sentinels, poolConfig, connectionTimeout, soTimeout, user, password, database, clientName, 2000, 2000, null, null, null);
    }
    
    public JedisSentinelPool(final String masterName, final Set<String> sentinels, final GenericObjectPoolConfig<Jedis> poolConfig, final int connectionTimeout, final int soTimeout, final int infiniteSoTimeout, final String user, final String password, final int database, final String clientName) {
        this(masterName, sentinels, poolConfig, connectionTimeout, soTimeout, infiniteSoTimeout, user, password, database, clientName, 2000, 2000, null, null, null);
    }
    
    public JedisSentinelPool(final String masterName, final Set<String> sentinels, final GenericObjectPoolConfig<Jedis> poolConfig, final int connectionTimeout, final int soTimeout, final String password, final int database, final String clientName, final int sentinelConnectionTimeout, final int sentinelSoTimeout, final String sentinelPassword, final String sentinelClientName) {
        this(masterName, sentinels, poolConfig, connectionTimeout, soTimeout, null, password, database, clientName, sentinelConnectionTimeout, sentinelSoTimeout, null, sentinelPassword, sentinelClientName);
    }
    
    public JedisSentinelPool(final String masterName, final Set<String> sentinels, final GenericObjectPoolConfig<Jedis> poolConfig, final int connectionTimeout, final int soTimeout, final String user, final String password, final int database, final String clientName, final int sentinelConnectionTimeout, final int sentinelSoTimeout, final String sentinelUser, final String sentinelPassword, final String sentinelClientName) {
        this(masterName, sentinels, poolConfig, connectionTimeout, soTimeout, 0, user, password, database, clientName, sentinelConnectionTimeout, sentinelSoTimeout, sentinelUser, sentinelPassword, sentinelClientName);
    }
    
    public JedisSentinelPool(final String masterName, final Set<String> sentinels, final GenericObjectPoolConfig<Jedis> poolConfig, final int connectionTimeout, final int soTimeout, final int infiniteSoTimeout, final String user, final String password, final int database, final String clientName, final int sentinelConnectionTimeout, final int sentinelSoTimeout, final String sentinelUser, final String sentinelPassword, final String sentinelClientName) {
        this(masterName, parseHostAndPorts(sentinels), poolConfig, DefaultJedisClientConfig.builder().connectionTimeoutMillis(connectionTimeout).socketTimeoutMillis(soTimeout).blockingSocketTimeoutMillis(infiniteSoTimeout).user(user).password(password).database(database).clientName(clientName).build(), DefaultJedisClientConfig.builder().connectionTimeoutMillis(sentinelConnectionTimeout).socketTimeoutMillis(sentinelSoTimeout).user(sentinelUser).password(sentinelPassword).clientName(sentinelClientName).build());
    }
    
    public JedisSentinelPool(final String masterName, final Set<String> sentinels, final GenericObjectPoolConfig<Jedis> poolConfig, final JedisFactory factory) {
        this(masterName, parseHostAndPorts(sentinels), poolConfig, factory, DefaultJedisClientConfig.builder().build());
    }
    
    public JedisSentinelPool(final String masterName, final Set<HostAndPort> sentinels, final JedisClientConfig masteClientConfig, final JedisClientConfig sentinelClientConfig) {
        this(masterName, sentinels, new GenericObjectPoolConfig<Jedis>(), masteClientConfig, sentinelClientConfig);
    }
    
    public JedisSentinelPool(final String masterName, final Set<HostAndPort> sentinels, final GenericObjectPoolConfig<Jedis> poolConfig, final JedisClientConfig masteClientConfig, final JedisClientConfig sentinelClientConfig) {
        this(masterName, sentinels, poolConfig, new JedisFactory(masteClientConfig), sentinelClientConfig);
    }
    
    public JedisSentinelPool(final String masterName, final Set<HostAndPort> sentinels, final GenericObjectPoolConfig<Jedis> poolConfig, final JedisFactory factory, final JedisClientConfig sentinelClientConfig) {
        super(poolConfig, factory);
        this.masterListeners = new ArrayList<MasterListener>();
        this.initPoolLock = new Object();
        this.factory = factory;
        this.sentinelClientConfig = sentinelClientConfig;
        final HostAndPort master = this.initSentinels(sentinels, masterName);
        this.initMaster(master);
    }
    
    private static Set<HostAndPort> parseHostAndPorts(final Set<String> strings) {
        return strings.stream().map((Function<? super Object, ?>)HostAndPort::from).collect((Collector<? super Object, ?, Set<HostAndPort>>)Collectors.toSet());
    }
    
    @Override
    public void destroy() {
        for (final MasterListener m : this.masterListeners) {
            m.shutdown();
        }
        super.destroy();
    }
    
    public HostAndPort getCurrentHostMaster() {
        return this.currentHostMaster;
    }
    
    private void initMaster(final HostAndPort master) {
        synchronized (this.initPoolLock) {
            if (!master.equals(this.currentHostMaster)) {
                this.currentHostMaster = master;
                this.factory.setHostAndPort(this.currentHostMaster);
                super.clear();
                JedisSentinelPool.LOG.info("Created JedisSentinelPool to master at {}", (Object)master);
            }
        }
    }
    
    private HostAndPort initSentinels(final Set<HostAndPort> sentinels, final String masterName) {
        HostAndPort master = null;
        boolean sentinelAvailable = false;
        JedisSentinelPool.LOG.info("Trying to find master from available Sentinels...");
        for (final HostAndPort sentinel : sentinels) {
            JedisSentinelPool.LOG.debug("Connecting to Sentinel {}", (Object)sentinel);
            try (final Jedis jedis = new Jedis(sentinel, this.sentinelClientConfig)) {
                final List<String> masterAddr = jedis.sentinelGetMasterAddrByName(masterName);
                sentinelAvailable = true;
                if (masterAddr == null || masterAddr.size() != 2) {
                    JedisSentinelPool.LOG.warn("Can not get master addr, master name: {}. Sentinel: {}", (Object)masterName, (Object)sentinel);
                    continue;
                }
                master = this.toHostAndPort(masterAddr);
                JedisSentinelPool.LOG.debug("Found Redis master at {}", (Object)master);
                break;
            }
            catch (final JedisException e) {
                JedisSentinelPool.LOG.warn("Cannot get master address from sentinel running @ {}. Reason: {}. Trying next one.", (Object)sentinel, (Object)e);
                continue;
            }
            break;
        }
        if (master != null) {
            JedisSentinelPool.LOG.info("Redis master running at {}, starting Sentinel listeners...", (Object)master);
            for (final HostAndPort sentinel : sentinels) {
                final MasterListener masterListener = new MasterListener(masterName, sentinel.getHost(), sentinel.getPort());
                masterListener.setDaemon(true);
                this.masterListeners.add(masterListener);
                masterListener.start();
            }
            return master;
        }
        if (sentinelAvailable) {
            throw new JedisException("Can connect to sentinel, but " + masterName + " seems to be not monitored...");
        }
        throw new JedisConnectionException("All sentinels down, cannot determine where is " + masterName + " master is running...");
    }
    
    private HostAndPort toHostAndPort(final List<String> getMasterAddrByNameResult) {
        final String host = getMasterAddrByNameResult.get(0);
        final int port = Integer.parseInt(getMasterAddrByNameResult.get(1));
        return new HostAndPort(host, port);
    }
    
    @Override
    public Jedis getResource() {
        Jedis jedis;
        while (true) {
            jedis = super.getResource();
            jedis.setDataSource(this);
            final HostAndPort master = this.currentHostMaster;
            final HostAndPort connection = jedis.getClient().getHostAndPort();
            if (master.equals(connection)) {
                break;
            }
            this.returnBrokenResource(jedis);
        }
        return jedis;
    }
    
    @Override
    public void returnResource(final Jedis resource) {
        if (resource != null) {
            try {
                resource.resetState();
                super.returnResource(resource);
            }
            catch (final RuntimeException e) {
                this.returnBrokenResource(resource);
                JedisSentinelPool.LOG.debug("Resource is returned to the pool as broken", (Throwable)e);
            }
        }
    }
    
    static {
        LOG = LoggerFactory.getLogger((Class)JedisSentinelPool.class);
    }
    
    protected class MasterListener extends Thread
    {
        protected String masterName;
        protected String host;
        protected int port;
        protected long subscribeRetryWaitTimeMillis;
        protected volatile Jedis j;
        protected AtomicBoolean running;
        
        protected MasterListener() {
            this.subscribeRetryWaitTimeMillis = 5000L;
            this.running = new AtomicBoolean(false);
        }
        
        public MasterListener(final String masterName, final String host, final int port) {
            super(String.format("MasterListener-%s-[%s:%d]", masterName, host, port));
            this.subscribeRetryWaitTimeMillis = 5000L;
            this.running = new AtomicBoolean(false);
            this.masterName = masterName;
            this.host = host;
            this.port = port;
        }
        
        public MasterListener(final JedisSentinelPool this$0, final String masterName, final String host, final int port, final long subscribeRetryWaitTimeMillis) {
            this(this$0, masterName, host, port);
            this.subscribeRetryWaitTimeMillis = subscribeRetryWaitTimeMillis;
        }
        
        @Override
        public void run() {
            this.running.set(true);
            while (this.running.get()) {
                try {
                    if (!this.running.get()) {
                        break;
                    }
                    final HostAndPort hostPort = new HostAndPort(this.host, this.port);
                    this.j = new Jedis(hostPort, JedisSentinelPool.this.sentinelClientConfig);
                    final List<String> masterAddr = this.j.sentinelGetMasterAddrByName(this.masterName);
                    if (masterAddr == null || masterAddr.size() != 2) {
                        JedisSentinelPool.LOG.warn("Can not get master addr, master name: {}. Sentinel: {}.", (Object)this.masterName, (Object)hostPort);
                    }
                    else {
                        JedisSentinelPool.this.initMaster(JedisSentinelPool.this.toHostAndPort(masterAddr));
                    }
                    this.j.subscribe(new JedisPubSub() {
                        @Override
                        public void onMessage(final String channel, final String message) {
                            JedisSentinelPool.LOG.debug("Sentinel {} published: {}.", (Object)hostPort, (Object)message);
                            final String[] switchMasterMsg = message.split(" ");
                            if (switchMasterMsg.length > 3) {
                                if (MasterListener.this.masterName.equals(switchMasterMsg[0])) {
                                    JedisSentinelPool.this.initMaster(JedisSentinelPool.this.toHostAndPort(Arrays.asList(switchMasterMsg[3], switchMasterMsg[4])));
                                }
                                else {
                                    JedisSentinelPool.LOG.debug("Ignoring message on +switch-master for master name {}, our master name is {}", (Object)switchMasterMsg[0], (Object)MasterListener.this.masterName);
                                }
                            }
                            else {
                                JedisSentinelPool.LOG.error("Invalid message received on Sentinel {} on channel +switch-master: {}", (Object)hostPort, (Object)message);
                            }
                        }
                    }, "+switch-master");
                }
                catch (final JedisException e) {
                    if (this.running.get()) {
                        JedisSentinelPool.LOG.error("Lost connection to Sentinel at {}:{}. Sleeping 5000ms and retrying.", new Object[] { this.host, this.port, e });
                        try {
                            Thread.sleep(this.subscribeRetryWaitTimeMillis);
                        }
                        catch (final InterruptedException e2) {
                            JedisSentinelPool.LOG.error("Sleep interrupted: ", (Throwable)e2);
                        }
                    }
                    else {
                        JedisSentinelPool.LOG.debug("Unsubscribing from Sentinel at {}:{}", (Object)this.host, (Object)this.port);
                    }
                }
                finally {
                    if (this.j != null) {
                        this.j.close();
                    }
                }
            }
        }
        
        public void shutdown() {
            try {
                JedisSentinelPool.LOG.debug("Shutting down listener on {}:{}", (Object)this.host, (Object)this.port);
                this.running.set(false);
                if (this.j != null) {
                    this.j.close();
                }
            }
            catch (final RuntimeException e) {
                JedisSentinelPool.LOG.error("Caught exception while shutting down: ", (Throwable)e);
            }
        }
    }
}
