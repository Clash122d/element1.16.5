// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.zaxxer.hikari.pool;

import ru.elementcraft.commons.__libraries__.com.zaxxer.hikari.metrics.IMetricsTracker;
import java.util.StringJoiner;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.Executors;
import java.sql.SQLTransientConnectionException;
import java.util.UUID;
import ru.elementcraft.commons.__libraries__.com.zaxxer.hikari.util.ClockSource;
import java.util.Properties;
import ru.elementcraft.commons.__libraries__.com.zaxxer.hikari.util.Credentials;
import javax.naming.NamingException;
import javax.naming.InitialContext;
import ru.elementcraft.commons.__libraries__.com.zaxxer.hikari.util.DriverDataSource;
import ru.elementcraft.commons.__libraries__.com.zaxxer.hikari.util.PropertyElf;
import javax.management.MBeanServer;
import javax.management.ObjectName;
import java.lang.management.ManagementFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.sql.Statement;
import java.sql.SQLException;
import java.util.concurrent.TimeUnit;
import java.sql.Connection;
import ru.elementcraft.commons.__libraries__.com.zaxxer.hikari.util.UtilityElf;
import org.slf4j.LoggerFactory;
import javax.sql.DataSource;
import java.util.concurrent.Executor;
import ru.elementcraft.commons.__libraries__.com.zaxxer.hikari.SQLExceptionOverride;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import ru.elementcraft.commons.__libraries__.com.zaxxer.hikari.HikariConfig;
import org.slf4j.Logger;

abstract class PoolBase
{
    private final Logger logger;
    public final HikariConfig config;
    IMetricsTrackerDelegate metricsTracker;
    protected final String poolName;
    volatile String catalog;
    final AtomicReference<Exception> lastConnectionFailure;
    final AtomicLong connectionFailureTimestamp;
    long connectionTimeout;
    long validationTimeout;
    SQLExceptionOverride exceptionOverride;
    private static final String[] RESET_STATES;
    private static final int UNINITIALIZED = -1;
    private static final int TRUE = 1;
    private static final int FALSE = 0;
    private static final int MINIMUM_LOGIN_TIMEOUT;
    private int networkTimeout;
    private volatile int isNetworkTimeoutSupported;
    private int isQueryTimeoutSupported;
    private int defaultTransactionIsolation;
    private int transactionIsolation;
    private Executor netTimeoutExecutor;
    private DataSource dataSource;
    private final String schema;
    private final boolean isReadOnly;
    private final boolean isAutoCommit;
    private final boolean isUseJdbc4Validation;
    private final boolean isIsolateInternalQueries;
    private volatile boolean isValidChecked;
    
    PoolBase(final HikariConfig config) {
        this.logger = LoggerFactory.getLogger((Class)PoolBase.class);
        this.config = config;
        this.networkTimeout = -1;
        this.catalog = config.getCatalog();
        this.schema = config.getSchema();
        this.isReadOnly = config.isReadOnly();
        this.isAutoCommit = config.isAutoCommit();
        this.exceptionOverride = config.getExceptionOverride();
        this.transactionIsolation = UtilityElf.getTransactionIsolation(config.getTransactionIsolation());
        this.isQueryTimeoutSupported = -1;
        this.isNetworkTimeoutSupported = -1;
        this.isUseJdbc4Validation = (config.getConnectionTestQuery() == null);
        this.isIsolateInternalQueries = config.isIsolateInternalQueries();
        this.poolName = config.getPoolName();
        this.connectionTimeout = config.getConnectionTimeout();
        this.validationTimeout = config.getValidationTimeout();
        this.lastConnectionFailure = new AtomicReference<Exception>();
        this.connectionFailureTimestamp = new AtomicLong();
        this.initializeDataSource();
    }
    
    @Override
    public String toString() {
        return this.poolName;
    }
    
    abstract void recycle(final PoolEntry p0);
    
    void quietlyCloseConnection(final Connection connection, final String closureReason) {
        if (connection != null) {
            try {
                this.logger.debug("{} - Closing connection {}: {}", new Object[] { this.poolName, connection, closureReason });
                try (connection) {
                    if (!connection.isClosed()) {
                        this.setNetworkTimeout(connection, TimeUnit.SECONDS.toMillis(15L));
                    }
                }
                catch (final SQLException ex) {}
            }
            catch (final Exception e) {
                this.logger.debug("{} - Closing connection {} failed", new Object[] { this.poolName, connection, e });
            }
        }
    }
    
    boolean isConnectionDead(final Connection connection) {
        try {
            this.setNetworkTimeout(connection, this.validationTimeout);
            try {
                final int validationSeconds = (int)Math.max(1000L, this.validationTimeout) / 1000;
                if (this.isUseJdbc4Validation) {
                    return !connection.isValid(validationSeconds);
                }
                try (final Statement statement = connection.createStatement()) {
                    if (this.isNetworkTimeoutSupported != 1) {
                        this.setQueryTimeout(statement, validationSeconds);
                    }
                    statement.execute(this.config.getConnectionTestQuery());
                }
            }
            finally {
                this.setNetworkTimeout(connection, this.networkTimeout);
                if (this.isIsolateInternalQueries && !this.isAutoCommit) {
                    connection.rollback();
                }
            }
            return false;
        }
        catch (final Exception e) {
            this.lastConnectionFailure.set(e);
            this.logger.warn("{} - Failed to validate connection {} ({}). Possibly consider using a shorter maxLifetime value.", new Object[] { this.poolName, connection, e.getMessage() });
            return true;
        }
    }
    
    Exception getLastConnectionFailure() {
        return this.lastConnectionFailure.get();
    }
    
    public DataSource getUnwrappedDataSource() {
        return this.dataSource;
    }
    
    PoolEntry newPoolEntry(final boolean isEmptyPool) throws Exception {
        return new PoolEntry(this.newConnection(isEmptyPool), this, this.isReadOnly, this.isAutoCommit);
    }
    
    void resetConnectionState(final Connection connection, final ProxyConnection proxyConnection, final int dirtyBits) throws SQLException {
        int resetBits = 0;
        if ((dirtyBits & 0x1) != 0x0 && proxyConnection.getReadOnlyState() != this.isReadOnly) {
            connection.setReadOnly(this.isReadOnly);
            resetBits |= 0x1;
        }
        if ((dirtyBits & 0x2) != 0x0 && proxyConnection.getAutoCommitState() != this.isAutoCommit) {
            connection.setAutoCommit(this.isAutoCommit);
            resetBits |= 0x2;
        }
        if ((dirtyBits & 0x4) != 0x0 && proxyConnection.getTransactionIsolationState() != this.transactionIsolation) {
            connection.setTransactionIsolation(this.transactionIsolation);
            resetBits |= 0x4;
        }
        if ((dirtyBits & 0x8) != 0x0 && this.catalog != null && !this.catalog.equals(proxyConnection.getCatalogState())) {
            connection.setCatalog(this.catalog);
            resetBits |= 0x8;
        }
        if ((dirtyBits & 0x10) != 0x0 && proxyConnection.getNetworkTimeoutState() != this.networkTimeout) {
            this.setNetworkTimeout(connection, this.networkTimeout);
            resetBits |= 0x10;
        }
        if ((dirtyBits & 0x20) != 0x0 && this.schema != null && !this.schema.equals(proxyConnection.getSchemaState())) {
            connection.setSchema(this.schema);
            resetBits |= 0x20;
        }
        if (resetBits != 0 && this.logger.isDebugEnabled()) {
            this.logger.debug("{} - Reset ({}) on connection {}", new Object[] { this.poolName, this.stringFromResetBits(resetBits), connection });
        }
    }
    
    void shutdownNetworkTimeoutExecutor() {
        this.isNetworkTimeoutSupported = -1;
        if (this.netTimeoutExecutor instanceof ThreadPoolExecutor) {
            ((ThreadPoolExecutor)this.netTimeoutExecutor).shutdownNow();
        }
    }
    
    long getLoginTimeout() {
        try {
            return (this.dataSource != null) ? this.dataSource.getLoginTimeout() : TimeUnit.SECONDS.toSeconds(5L);
        }
        catch (final SQLException e) {
            return TimeUnit.SECONDS.toSeconds(5L);
        }
    }
    
    void handleMBeans(final HikariPool hikariPool, final boolean register) {
        if (!this.config.isRegisterMbeans()) {
            return;
        }
        try {
            final MBeanServer mBeanServer = ManagementFactory.getPlatformMBeanServer();
            ObjectName beanConfigName;
            ObjectName beanPoolName;
            if ("true".equals(System.getProperty("hikaricp.jmx.register2.0"))) {
                beanConfigName = new ObjectName("ru.elementcraft.commons.__libraries__.com.zaxxer.hikari:type=PoolConfig,name=" + this.poolName);
                beanPoolName = new ObjectName("ru.elementcraft.commons.__libraries__.com.zaxxer.hikari:type=Pool,name=" + this.poolName);
            }
            else {
                beanConfigName = new ObjectName("ru.elementcraft.commons.__libraries__.com.zaxxer.hikari:type=PoolConfig (" + this.poolName);
                beanPoolName = new ObjectName("ru.elementcraft.commons.__libraries__.com.zaxxer.hikari:type=Pool (" + this.poolName);
            }
            if (register) {
                if (!mBeanServer.isRegistered(beanConfigName)) {
                    mBeanServer.registerMBean(this.config, beanConfigName);
                    mBeanServer.registerMBean(hikariPool, beanPoolName);
                }
                else {
                    this.logger.error("{} - JMX name ({}) is already registered.", (Object)this.poolName, (Object)this.poolName);
                }
            }
            else if (mBeanServer.isRegistered(beanConfigName)) {
                mBeanServer.unregisterMBean(beanConfigName);
                mBeanServer.unregisterMBean(beanPoolName);
            }
        }
        catch (final Exception e) {
            this.logger.warn("{} - Failed to {} management beans.", new Object[] { this.poolName, register ? "register" : "unregister", e });
        }
    }
    
    private void initializeDataSource() {
        final String jdbcUrl = this.config.getJdbcUrl();
        final Credentials credentials = this.config.getCredentials();
        final String dsClassName = this.config.getDataSourceClassName();
        final String driverClassName = this.config.getDriverClassName();
        final String dataSourceJNDI = this.config.getDataSourceJNDI();
        final Properties dataSourceProperties = this.config.getDataSourceProperties();
        DataSource ds = this.config.getDataSource();
        if (dsClassName != null && ds == null) {
            ds = UtilityElf.createInstance(dsClassName, DataSource.class, new Object[0]);
            PropertyElf.setTargetFromProperties(ds, dataSourceProperties);
        }
        else if (jdbcUrl != null && ds == null) {
            ds = new DriverDataSource(jdbcUrl, driverClassName, dataSourceProperties, credentials.getUsername(), credentials.getPassword());
        }
        else if (dataSourceJNDI != null && ds == null) {
            try {
                final InitialContext ic = new InitialContext();
                ds = (DataSource)ic.lookup(dataSourceJNDI);
            }
            catch (final NamingException e) {
                throw new HikariPool.PoolInitializationException(e);
            }
        }
        if (ds != null) {
            this.setLoginTimeout(ds);
            this.createNetworkTimeoutExecutor(ds, dsClassName, jdbcUrl);
        }
        this.dataSource = ds;
    }
    
    private Connection newConnection(final boolean isEmptyPool) throws Exception {
        final long start = ClockSource.currentTime();
        final UUID id = UUID.randomUUID();
        Connection connection = null;
        try {
            final Credentials credentials = this.config.getCredentials();
            final String username = credentials.getUsername();
            final String password = credentials.getPassword();
            this.logger.debug("{} - Attempting to create/setup new connection ({})", (Object)this.poolName, (Object)id);
            connection = ((username == null) ? this.dataSource.getConnection() : this.dataSource.getConnection(username, password));
            if (connection == null) {
                throw new SQLTransientConnectionException("DataSource returned null unexpectedly");
            }
            this.setupConnection(connection);
            this.lastConnectionFailure.set(null);
            this.connectionFailureTimestamp.set(0L);
            this.logger.debug("{} - Established new connection ({})", (Object)this.poolName, (Object)id);
            return connection;
        }
        catch (final Exception e) {
            this.logger.debug("{} - Failed to create/setup connection ({}): {}", new Object[] { this.poolName, id, e.getMessage() });
            this.connectionFailureTimestamp.compareAndSet(0L, start);
            if (isEmptyPool && ClockSource.elapsedMillis(this.connectionFailureTimestamp.get()) > TimeUnit.MINUTES.toMillis(1L)) {
                this.logger.warn("{} - Pool is empty, failed to create/setup connection ({})", new Object[] { this.poolName, id, e });
                this.connectionFailureTimestamp.set(0L);
            }
            if (connection != null) {
                this.quietlyCloseConnection(connection, "(Failed to create/setup connection (".concat(id.toString()).concat(")"));
            }
            this.lastConnectionFailure.set(e);
            throw e;
        }
        finally {
            if (this.metricsTracker != null) {
                this.metricsTracker.recordConnectionCreated(ClockSource.elapsedMillis(start));
            }
        }
    }
    
    private void setupConnection(final Connection connection) throws ConnectionSetupException {
        try {
            if (this.networkTimeout == -1) {
                this.networkTimeout = this.getAndSetNetworkTimeout(connection, this.validationTimeout);
            }
            else {
                this.setNetworkTimeout(connection, this.validationTimeout);
            }
            if (connection.isReadOnly() != this.isReadOnly) {
                connection.setReadOnly(this.isReadOnly);
            }
            if (connection.getAutoCommit() != this.isAutoCommit) {
                connection.setAutoCommit(this.isAutoCommit);
            }
            this.checkDriverSupport(connection);
            if (this.transactionIsolation != this.defaultTransactionIsolation) {
                connection.setTransactionIsolation(this.transactionIsolation);
            }
            if (this.catalog != null) {
                connection.setCatalog(this.catalog);
            }
            if (this.schema != null) {
                connection.setSchema(this.schema);
            }
            this.executeSql(connection, this.config.getConnectionInitSql(), true);
            this.setNetworkTimeout(connection, this.networkTimeout);
        }
        catch (final SQLException e) {
            throw new ConnectionSetupException(e);
        }
    }
    
    private void checkDriverSupport(final Connection connection) throws SQLException {
        if (!this.isValidChecked) {
            this.checkValidationSupport(connection);
            this.checkDefaultIsolation(connection);
            this.isValidChecked = true;
        }
    }
    
    private void checkValidationSupport(final Connection connection) throws SQLException {
        try {
            if (this.isUseJdbc4Validation) {
                connection.isValid(1);
            }
            else {
                this.executeSql(connection, this.config.getConnectionTestQuery(), false);
            }
        }
        catch (final Exception | AbstractMethodError e) {
            this.logger.error("{} - Failed to execute{} connection test query ({}).", new Object[] { this.poolName, this.isUseJdbc4Validation ? " isValid() for connection, configure" : "", e.getMessage() });
            throw e;
        }
    }
    
    private void checkDefaultIsolation(final Connection connection) throws SQLException {
        try {
            this.defaultTransactionIsolation = connection.getTransactionIsolation();
            if (this.transactionIsolation == -1) {
                this.transactionIsolation = this.defaultTransactionIsolation;
            }
        }
        catch (final SQLException e) {
            this.logger.warn("{} - Default transaction isolation level detection failed ({}).", (Object)this.poolName, (Object)e.getMessage());
            if (e.getSQLState() != null && !e.getSQLState().startsWith("08")) {
                throw e;
            }
        }
    }
    
    private void setQueryTimeout(final Statement statement, final int timeoutSec) {
        if (this.isQueryTimeoutSupported != 0) {
            try {
                statement.setQueryTimeout(timeoutSec);
                this.isQueryTimeoutSupported = 1;
            }
            catch (final Exception e) {
                if (this.isQueryTimeoutSupported == -1) {
                    this.isQueryTimeoutSupported = 0;
                    this.logger.info("{} - Failed to set query timeout for statement. ({})", (Object)this.poolName, (Object)e.getMessage());
                }
            }
        }
    }
    
    private int getAndSetNetworkTimeout(final Connection connection, final long timeoutMs) {
        if (this.isNetworkTimeoutSupported != 0) {
            try {
                final int originalTimeout = connection.getNetworkTimeout();
                connection.setNetworkTimeout(this.netTimeoutExecutor, (int)timeoutMs);
                this.isNetworkTimeoutSupported = 1;
                return originalTimeout;
            }
            catch (final Exception | AbstractMethodError e) {
                if (this.isNetworkTimeoutSupported == -1) {
                    this.isNetworkTimeoutSupported = 0;
                    this.logger.info("{} - Driver does not support get/set network timeout for connections. ({})", (Object)this.poolName, (Object)e.getMessage());
                    if (this.validationTimeout < TimeUnit.SECONDS.toMillis(1L)) {
                        this.logger.warn("{} - A validationTimeout of less than 1 second cannot be honored on drivers without setNetworkTimeout() support.", (Object)this.poolName);
                    }
                    else if (this.validationTimeout % TimeUnit.SECONDS.toMillis(1L) != 0L) {
                        this.logger.warn("{} - A validationTimeout with fractional second granularity cannot be honored on drivers without setNetworkTimeout() support.", (Object)this.poolName);
                    }
                }
            }
        }
        return 0;
    }
    
    private void setNetworkTimeout(final Connection connection, final long timeoutMs) throws SQLException {
        if (this.isNetworkTimeoutSupported == 1) {
            connection.setNetworkTimeout(this.netTimeoutExecutor, (int)timeoutMs);
        }
    }
    
    private void executeSql(final Connection connection, final String sql, final boolean isCommit) throws SQLException {
        if (sql != null) {
            try (final Statement statement = connection.createStatement()) {
                statement.execute(sql);
            }
            if (this.isIsolateInternalQueries && !this.isAutoCommit) {
                if (isCommit) {
                    connection.commit();
                }
                else {
                    connection.rollback();
                }
            }
        }
    }
    
    private void createNetworkTimeoutExecutor(final DataSource dataSource, final String dsClassName, final String jdbcUrl) {
        if ((dsClassName != null && dsClassName.contains("Mysql")) || (jdbcUrl != null && jdbcUrl.contains("mysql")) || (dataSource != null && dataSource.getClass().getName().contains("Mysql"))) {
            this.netTimeoutExecutor = new SynchronousExecutor();
        }
        else {
            ThreadFactory threadFactory = this.config.getThreadFactory();
            threadFactory = ((threadFactory != null) ? threadFactory : new UtilityElf.DefaultThreadFactory(this.poolName + ":network-timeout-executor"));
            final ThreadPoolExecutor executor = (ThreadPoolExecutor)Executors.newCachedThreadPool(threadFactory);
            executor.setKeepAliveTime(15L, TimeUnit.SECONDS);
            executor.allowCoreThreadTimeOut(true);
            this.netTimeoutExecutor = executor;
        }
    }
    
    private void setLoginTimeout(final DataSource dataSource) {
        if (this.connectionTimeout != 2147483647L) {
            try {
                dataSource.setLoginTimeout(Math.max(PoolBase.MINIMUM_LOGIN_TIMEOUT, (int)TimeUnit.MILLISECONDS.toSeconds(500L + this.connectionTimeout)));
            }
            catch (final Exception e) {
                this.logger.info("{} - Failed to set login timeout for data source. ({})", (Object)this.poolName, (Object)e.getMessage());
            }
        }
    }
    
    private String stringFromResetBits(final int bits) {
        final StringJoiner sb = new StringJoiner(", ");
        for (int ndx = 0; ndx < PoolBase.RESET_STATES.length; ++ndx) {
            if ((bits & 1 << ndx) != 0x0) {
                sb.add(PoolBase.RESET_STATES[ndx]);
            }
        }
        return sb.toString();
    }
    
    static {
        RESET_STATES = new String[] { "readOnly", "autoCommit", "isolation", "catalog", "netTimeout", "schema" };
        MINIMUM_LOGIN_TIMEOUT = Integer.getInteger("ru.elementcraft.commons.__libraries__.com.zaxxer.hikari.minimumLoginTimeoutSecs", 1);
    }
    
    static class ConnectionSetupException extends Exception
    {
        private static final long serialVersionUID = 929872118275916521L;
        
        ConnectionSetupException(final Throwable t) {
            super(t);
        }
    }
    
    private static class SynchronousExecutor implements Executor
    {
        @Override
        public void execute(final Runnable command) {
            try {
                command.run();
            }
            catch (final Exception t) {
                LoggerFactory.getLogger((Class)PoolBase.class).debug("Failed to execute: {}", (Object)command, (Object)t);
            }
        }
    }
    
    interface IMetricsTrackerDelegate extends AutoCloseable
    {
        default void recordConnectionUsage(final PoolEntry poolEntry) {
        }
        
        default void recordConnectionCreated(final long connectionCreatedMillis) {
        }
        
        default void recordBorrowTimeoutStats(final long startTime) {
        }
        
        default void recordBorrowStats(final PoolEntry poolEntry, final long startTime) {
        }
        
        default void recordConnectionTimeout() {
        }
        
        default void close() {
        }
    }
    
    static class MetricsTrackerDelegate implements IMetricsTrackerDelegate
    {
        final IMetricsTracker tracker;
        
        MetricsTrackerDelegate(final IMetricsTracker tracker) {
            this.tracker = tracker;
        }
        
        @Override
        public void recordConnectionUsage(final PoolEntry poolEntry) {
            this.tracker.recordConnectionUsageMillis(poolEntry.getMillisSinceBorrowed());
        }
        
        @Override
        public void recordConnectionCreated(final long connectionCreatedMillis) {
            this.tracker.recordConnectionCreatedMillis(connectionCreatedMillis);
        }
        
        @Override
        public void recordBorrowTimeoutStats(final long startTime) {
            this.tracker.recordConnectionAcquiredNanos(ClockSource.elapsedNanos(startTime));
        }
        
        @Override
        public void recordBorrowStats(final PoolEntry poolEntry, final long startTime) {
            final long now = ClockSource.currentTime();
            poolEntry.lastBorrowed = now;
            this.tracker.recordConnectionAcquiredNanos(ClockSource.elapsedNanos(startTime, now));
        }
        
        @Override
        public void recordConnectionTimeout() {
            this.tracker.recordConnectionTimeout();
        }
        
        @Override
        public void close() {
            this.tracker.close();
        }
    }
    
    static final class NopMetricsTrackerDelegate implements IMetricsTrackerDelegate
    {
    }
}
