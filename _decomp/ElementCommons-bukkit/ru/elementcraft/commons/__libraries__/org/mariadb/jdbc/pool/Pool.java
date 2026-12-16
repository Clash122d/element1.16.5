// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.pool;

import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.util.log.Loggers;
import java.util.ArrayList;
import java.util.List;
import javax.management.MBeanServer;
import javax.management.ObjectName;
import java.lang.management.ManagementFactory;
import java.util.concurrent.ExecutorService;
import java.util.Collection;
import java.util.concurrent.LinkedBlockingQueue;
import java.text.NumberFormat;
import java.util.concurrent.Executor;
import java.util.function.Consumer;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.MariaDbPoolConnection;
import javax.sql.ConnectionEvent;
import javax.sql.ConnectionEventListener;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.Driver;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.Connection;
import java.util.Iterator;
import java.sql.ResultSet;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.Statement;
import java.sql.SQLException;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.LinkedBlockingDeque;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.Configuration;
import java.util.concurrent.atomic.AtomicInteger;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.util.log.Logger;

public class Pool implements AutoCloseable, PoolMBean
{
    private static final Logger logger;
    private static final int POOL_STATE_OK = 0;
    private static final int POOL_STATE_CLOSING = 1;
    private final AtomicInteger poolState;
    private final Configuration conf;
    private final AtomicInteger pendingRequestNumber;
    private final AtomicInteger totalConnection;
    private final LinkedBlockingDeque<MariaDbInnerPoolConnection> idleConnections;
    private final ThreadPoolExecutor connectionAppender;
    private final BlockingQueue<Runnable> connectionAppenderQueue;
    private final String poolTag;
    private final ScheduledThreadPoolExecutor poolExecutor;
    private final ScheduledFuture<?> scheduledFuture;
    private int waitTimeout;
    
    public Pool(final Configuration conf, final int poolIndex, final ScheduledThreadPoolExecutor poolExecutor) {
        this.poolState = new AtomicInteger();
        this.pendingRequestNumber = new AtomicInteger();
        this.totalConnection = new AtomicInteger();
        this.conf = conf;
        this.poolTag = this.generatePoolTag(poolIndex);
        this.connectionAppenderQueue = new ArrayBlockingQueue<Runnable>(conf.maxPoolSize());
        (this.connectionAppender = new ThreadPoolExecutor(1, 1, 10L, TimeUnit.SECONDS, this.connectionAppenderQueue, new PoolThreadFactory(this.poolTag + "-appender"))).allowCoreThreadTimeOut(true);
        this.connectionAppender.prestartCoreThread();
        this.idleConnections = new LinkedBlockingDeque<MariaDbInnerPoolConnection>();
        final int minDelay = Integer.parseInt(conf.nonMappedOptions().getProperty("testMinRemovalDelay", "30"));
        final int scheduleDelay = Math.min(minDelay, conf.maxIdleTime() / 2);
        this.poolExecutor = poolExecutor;
        this.scheduledFuture = poolExecutor.scheduleAtFixedRate(this::removeIdleTimeoutConnection, scheduleDelay, scheduleDelay, TimeUnit.SECONDS);
        if (conf.registerJmxPool()) {
            try {
                this.registerJmx();
            }
            catch (final Exception ex) {
                Pool.logger.error("pool " + this.poolTag + " not registered due to exception : " + ex.getMessage());
            }
        }
        try {
            for (int i = 0; i < Math.max(1, conf.minPoolSize()); ++i) {
                this.addConnection();
            }
            this.waitTimeout = 28800;
            if (!this.idleConnections.isEmpty()) {
                try (final Statement stmt = this.idleConnections.getFirst().getConnection().createStatement()) {
                    final ResultSet rs = stmt.executeQuery("SELECT @@wait_timeout");
                    if (rs.next()) {
                        this.waitTimeout = rs.getInt(1);
                    }
                }
            }
        }
        catch (final SQLException sqle) {
            Pool.logger.error("error initializing pool connection", sqle);
        }
    }
    
    private void addConnectionRequest() {
        if (this.totalConnection.get() < this.conf.maxPoolSize() && this.poolState.get() == 0) {
            this.connectionAppender.prestartCoreThread();
            this.connectionAppenderQueue.offer(() -> {
                if ((this.totalConnection.get() < this.conf.minPoolSize() || this.pendingRequestNumber.get() > 0) && this.totalConnection.get() < this.conf.maxPoolSize()) {
                    try {
                        this.addConnection();
                    }
                    catch (final SQLException sqle) {
                        Pool.logger.error("error adding connection to pool", sqle);
                    }
                }
            });
        }
    }
    
    private void removeIdleTimeoutConnection() {
        final Iterator<MariaDbInnerPoolConnection> iterator = this.idleConnections.descendingIterator();
        while (iterator.hasNext()) {
            final MariaDbInnerPoolConnection item = iterator.next();
            final long idleTime = System.nanoTime() - item.getLastUsed().get();
            final boolean timedOut = idleTime > TimeUnit.SECONDS.toNanos(this.conf.maxIdleTime());
            boolean shouldBeReleased = false;
            final Connection con = item.getConnection();
            if (this.waitTimeout > 0) {
                if (idleTime > TimeUnit.SECONDS.toNanos(this.waitTimeout - 45)) {
                    shouldBeReleased = true;
                }
                if (timedOut && this.totalConnection.get() > this.conf.minPoolSize()) {
                    shouldBeReleased = true;
                }
            }
            else if (timedOut) {
                shouldBeReleased = true;
            }
            if (shouldBeReleased && this.idleConnections.remove(item)) {
                this.totalConnection.decrementAndGet();
                this.silentCloseConnection(con);
                this.addConnectionRequest();
                if (!Pool.logger.isDebugEnabled()) {
                    continue;
                }
                Pool.logger.debug("pool {} connection {} removed due to inactivity (total:{}, active:{}, pending:{})", this.poolTag, con.getThreadId(), this.totalConnection.get(), this.getActiveConnections(), this.pendingRequestNumber.get());
            }
        }
    }
    
    private void addConnection() throws SQLException {
        final Connection connection = Driver.connect(this.conf);
        final MariaDbInnerPoolConnection item = new MariaDbInnerPoolConnection(connection);
        item.addConnectionEventListener(new ConnectionEventListener() {
            @Override
            public void connectionClosed(final ConnectionEvent event) {
                final MariaDbInnerPoolConnection item = (MariaDbInnerPoolConnection)event.getSource();
                if (Pool.this.poolState.get() == 0) {
                    try {
                        if (!Pool.this.idleConnections.contains(item)) {
                            item.getConnection().setPoolConnection(null);
                            item.getConnection().reset();
                            Pool.this.idleConnections.addFirst(item);
                            item.getConnection().setPoolConnection(item);
                        }
                    }
                    catch (final SQLException sqle) {
                        Pool.this.totalConnection.decrementAndGet();
                        Pool.this.silentCloseConnection(item.getConnection());
                        Pool.logger.debug("connection {} removed from pool {} due to error during reset (total:{}, active:{}, pending:{})", item.getConnection().getThreadId(), Pool.this.poolTag, Pool.this.totalConnection.get(), Pool.this.getActiveConnections(), Pool.this.pendingRequestNumber.get());
                    }
                }
                else {
                    try {
                        item.getConnection().close();
                    }
                    catch (final SQLException ex) {}
                    Pool.this.totalConnection.decrementAndGet();
                }
            }
            
            @Override
            public void connectionErrorOccurred(final ConnectionEvent event) {
                final MariaDbInnerPoolConnection item = (MariaDbInnerPoolConnection)event.getSource();
                Pool.this.totalConnection.decrementAndGet();
                Pool.this.idleConnections.remove(item);
                Pool.this.idleConnections.forEach(MariaDbInnerPoolConnection::ensureValidation);
                Pool.this.silentCloseConnection(item.getConnection());
                Pool.this.addConnectionRequest();
                Pool.logger.debug("connection {} removed from pool {} due to having throw a Connection exception (total:{}, active:{}, pending:{})", item.getConnection().getThreadId(), Pool.this.poolTag, Pool.this.totalConnection.get(), Pool.this.getActiveConnections(), Pool.this.pendingRequestNumber.get());
            }
        });
        if (this.poolState.get() == 0 && this.totalConnection.incrementAndGet() <= this.conf.maxPoolSize()) {
            this.idleConnections.addFirst(item);
            if (Pool.logger.isDebugEnabled()) {
                Pool.logger.debug("pool {} new physical connection {} created (total:{}, active:{}, pending:{})", this.poolTag, connection.getThreadId(), this.totalConnection.get(), this.getActiveConnections(), this.pendingRequestNumber.get());
            }
            return;
        }
        this.silentCloseConnection(connection);
    }
    
    private MariaDbInnerPoolConnection getIdleConnection(final long timeout, final TimeUnit timeUnit) throws InterruptedException {
        while (true) {
            final MariaDbInnerPoolConnection item = (timeout == 0L) ? this.idleConnections.pollFirst() : this.idleConnections.pollFirst(timeout, timeUnit);
            if (item == null) {
                break;
            }
            try {
                if (TimeUnit.NANOSECONDS.toMillis(System.nanoTime() - item.getLastUsed().get()) <= this.conf.poolValidMinDelay()) {
                    item.lastUsedToNow();
                    return item;
                }
                if (item.getConnection().isValid(10)) {
                    item.lastUsedToNow();
                    return item;
                }
            }
            catch (final SQLException ex) {}
            this.silentAbortConnection(item.getConnection());
            this.addConnectionRequest();
            if (!Pool.logger.isDebugEnabled()) {
                continue;
            }
            Pool.logger.debug("pool {} connection {} removed from pool due to failed validation (total:{}, active:{}, pending:{})", this.poolTag, item.getConnection().getThreadId(), this.totalConnection.get(), this.getActiveConnections(), this.pendingRequestNumber.get());
        }
        return null;
    }
    
    private void silentCloseConnection(final Connection con) {
        con.setPoolConnection(null);
        try {
            con.close();
        }
        catch (final SQLException ex) {}
    }
    
    private void silentAbortConnection(final Connection con) {
        con.setPoolConnection(null);
        try {
            con.abort(this.poolExecutor);
        }
        catch (final SQLException ex) {}
    }
    
    public MariaDbInnerPoolConnection getPoolConnection() throws SQLException {
        this.pendingRequestNumber.incrementAndGet();
        try {
            MariaDbInnerPoolConnection poolConnection;
            if ((poolConnection = this.getIdleConnection((this.totalConnection.get() > 4) ? 0L : 50L, TimeUnit.MICROSECONDS)) != null) {
                return poolConnection;
            }
            this.addConnectionRequest();
            if ((poolConnection = this.getIdleConnection(TimeUnit.MILLISECONDS.toNanos(this.conf.connectTimeout()), TimeUnit.NANOSECONDS)) != null) {
                return poolConnection;
            }
            throw new SQLException(String.format("No connection available within the specified time (option 'connectTimeout': %s ms)", NumberFormat.getInstance().format(this.conf.connectTimeout())));
        }
        catch (final InterruptedException interrupted) {
            throw new SQLException("Thread was interrupted", "70100", interrupted);
        }
        finally {
            this.pendingRequestNumber.decrementAndGet();
        }
    }
    
    public MariaDbInnerPoolConnection getPoolConnection(final String username, final String password) throws SQLException {
        Label_0074: {
            if (username == null) {
                if (this.conf.user() != null) {
                    break Label_0074;
                }
            }
            else if (username.equals(this.conf.user()) && (password == null || password.isEmpty())) {
                if (this.conf.password() != null) {
                    break Label_0074;
                }
            }
            else if (!password.equals(this.conf.password())) {
                break Label_0074;
            }
            return this.getPoolConnection();
        }
        final Configuration tmpConf = this.conf.clone(username, password);
        return new MariaDbInnerPoolConnection(Driver.connect(tmpConf));
    }
    
    private String generatePoolTag(final int poolIndex) {
        if (this.conf.poolName() == null) {
            return "MariaDB-pool";
        }
        return this.conf.poolName() + "-" + poolIndex;
    }
    
    public Configuration getConf() {
        return this.conf;
    }
    
    @Override
    public void close() {
        try {
            synchronized (this) {
                Pools.remove(this);
                this.poolState.set(1);
                this.pendingRequestNumber.set(0);
                this.scheduledFuture.cancel(false);
                this.connectionAppender.shutdown();
                try {
                    this.connectionAppender.awaitTermination(10L, TimeUnit.SECONDS);
                }
                catch (final InterruptedException ex) {}
                if (Pool.logger.isInfoEnabled()) {
                    Pool.logger.debug("closing pool {} (total:{}, active:{}, pending:{})", this.poolTag, this.totalConnection.get(), this.getActiveConnections(), this.pendingRequestNumber.get());
                }
                final ExecutorService connectionRemover = new ThreadPoolExecutor(this.totalConnection.get(), this.conf.maxPoolSize(), 10L, TimeUnit.SECONDS, new LinkedBlockingQueue<Runnable>(this.conf.maxPoolSize()), new PoolThreadFactory(this.poolTag + "-destroyer"));
                final long start = System.nanoTime();
                do {
                    this.closeAll(this.idleConnections);
                    if (this.totalConnection.get() > 0) {
                        Thread.sleep(0L, 1000);
                    }
                } while (this.totalConnection.get() > 0 && TimeUnit.NANOSECONDS.toSeconds(System.nanoTime() - start) < 10L);
                if (this.totalConnection.get() > 0 || this.idleConnections.isEmpty()) {
                    this.closeAll(this.idleConnections);
                }
                connectionRemover.shutdown();
                try {
                    this.unRegisterJmx();
                }
                catch (final Exception ex2) {}
                connectionRemover.awaitTermination(10L, TimeUnit.SECONDS);
            }
        }
        catch (final Exception ex3) {}
    }
    
    private void closeAll(final Collection<MariaDbInnerPoolConnection> collection) {
        synchronized (collection) {
            for (final MariaDbInnerPoolConnection item : collection) {
                collection.remove(item);
                this.totalConnection.decrementAndGet();
                this.silentAbortConnection(item.getConnection());
            }
        }
    }
    
    public String getPoolTag() {
        return this.poolTag;
    }
    
    @Override
    public long getActiveConnections() {
        return this.totalConnection.get() - this.idleConnections.size();
    }
    
    @Override
    public long getTotalConnections() {
        return this.totalConnection.get();
    }
    
    @Override
    public long getIdleConnections() {
        return this.idleConnections.size();
    }
    
    @Override
    public long getConnectionRequests() {
        return this.pendingRequestNumber.get();
    }
    
    private void registerJmx() throws Exception {
        final MBeanServer mbs = ManagementFactory.getPlatformMBeanServer();
        final String jmxName = this.poolTag.replace(":", "_");
        final ObjectName name = new ObjectName("ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.pool:type=" + jmxName);
        if (!mbs.isRegistered(name)) {
            mbs.registerMBean(this, name);
        }
    }
    
    private void unRegisterJmx() throws Exception {
        final MBeanServer mbs = ManagementFactory.getPlatformMBeanServer();
        final String jmxName = this.poolTag.replace(":", "_");
        final ObjectName name = new ObjectName("ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.pool:type=" + jmxName);
        if (mbs.isRegistered(name)) {
            mbs.unregisterMBean(name);
        }
    }
    
    public List<Long> testGetConnectionIdleThreadIds() {
        final List<Long> threadIds = new ArrayList<Long>();
        for (final MariaDbInnerPoolConnection pooledConnection : this.idleConnections) {
            threadIds.add(pooledConnection.getConnection().getThreadId());
        }
        return threadIds;
    }
    
    static {
        logger = Loggers.getLogger(Pool.class);
    }
}
