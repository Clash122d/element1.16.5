// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.connections.internal;

import java.security.AccessController;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.securitymanager.SystemSecurityManager;
import java.security.PrivilegedAction;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.Executors;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.locks.ReadWriteLock;
import java.util.Iterator;
import java.util.concurrent.ConcurrentLinkedQueue;
import ru.elementcraft.commons.__libraries__.org.hibernate.Internal;
import ru.elementcraft.commons.__libraries__.org.hibernate.service.UnknownUnwrapTypeException;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.Dialect;
import java.sql.SQLException;
import java.sql.Connection;
import ru.elementcraft.commons.__libraries__.org.hibernate.service.spi.ServiceException;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.registry.classloading.spi.ClassLoaderService;
import java.util.Properties;
import java.util.Enumeration;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.DatabaseVersion;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.SimpleDatabaseVersion;
import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;
import java.sql.Driver;
import java.sql.DriverManager;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.Database;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.config.ConfigurationHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.log.ConnectionInfoLogger;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.hibernate.service.spi.ServiceRegistryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.connections.spi.DatabaseConnectionInfo;
import ru.elementcraft.commons.__libraries__.org.hibernate.service.spi.ServiceRegistryAwareService;
import ru.elementcraft.commons.__libraries__.org.hibernate.service.spi.Stoppable;
import ru.elementcraft.commons.__libraries__.org.hibernate.service.spi.Configurable;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.connections.spi.ConnectionProvider;

public class DriverManagerConnectionProviderImpl implements ConnectionProvider, Configurable, Stoppable, ServiceRegistryAwareService, ConnectionValidator
{
    public static final String MIN_SIZE = "hibernate.connection.min_pool_size";
    public static final String INITIAL_SIZE = "hibernate.connection.initial_pool_size";
    public static final String VALIDATION_INTERVAL = "hibernate.connection.pool_validation_interval";
    public static final String INIT_SQL = "hibernate.connection.init_sql";
    public static final String CONNECTION_CREATOR_FACTORY = "hibernate.connection.creator_factory_class";
    private volatile PoolState state;
    private static DatabaseConnectionInfo dbInfo;
    private volatile ServiceRegistryImplementor serviceRegistry;
    
    @Override
    public void injectServices(final ServiceRegistryImplementor serviceRegistry) {
        this.serviceRegistry = serviceRegistry;
    }
    
    @Override
    public void configure(final Map<String, Object> configurationValues) {
        ConnectionInfoLogger.INSTANCE.usingHibernateBuiltInConnectionPool();
        final PooledConnections pool = this.buildPool(configurationValues, this.serviceRegistry);
        final long validationInterval = ConfigurationHelper.getLong("hibernate.connection.pool_validation_interval", configurationValues, 30);
        this.state = new PoolState(pool, validationInterval);
    }
    
    private PooledConnections buildPool(final Map<String, Object> configurationValues, final ServiceRegistryImplementor serviceRegistry) {
        final boolean autoCommit = ConfigurationHelper.getBoolean("hibernate.connection.autocommit", configurationValues);
        final int minSize = ConfigurationHelper.getInt("hibernate.connection.min_pool_size", configurationValues, 1);
        final int maxSize = ConfigurationHelper.getInt("hibernate.connection.pool_size", configurationValues, 20);
        final int initialSize = ConfigurationHelper.getInt("hibernate.connection.initial_pool_size", configurationValues, minSize);
        final ConnectionCreator connectionCreator = buildCreator(configurationValues, serviceRegistry);
        final PooledConnections.Builder pooledConnectionBuilder = new PooledConnections.Builder(connectionCreator, autoCommit);
        pooledConnectionBuilder.initialSize(initialSize);
        pooledConnectionBuilder.minSize(minSize);
        pooledConnectionBuilder.maxSize(maxSize);
        pooledConnectionBuilder.validator(this);
        return pooledConnectionBuilder.build();
    }
    
    private static ConnectionCreator buildCreator(final Map<String, Object> configurationValues, final ServiceRegistryImplementor serviceRegistry) {
        final String url = configurationValues.get("hibernate.connection.url");
        String driverClassName = configurationValues.get("hibernate.connection.driver_class");
        boolean success = false;
        Driver driver = null;
        if (driverClassName != null) {
            driver = loadDriverIfPossible(driverClassName, serviceRegistry);
            success = true;
        }
        else if (url != null) {
            for (final Database database : Database.values()) {
                if (database.matchesUrl(url)) {
                    driverClassName = database.getDriverClassName(url);
                    if (driverClassName != null) {
                        try {
                            loadDriverIfPossible(driverClassName, serviceRegistry);
                            success = true;
                        }
                        catch (final Exception ex) {}
                        break;
                    }
                }
            }
        }
        final StringBuilder list = new StringBuilder();
        if (!success) {
            ConnectionInfoLogger.INSTANCE.jdbcDriverNotSpecified();
            final Enumeration<Driver> drivers = DriverManager.getDrivers();
            while (drivers.hasMoreElements()) {
                if (list.length() != 0) {
                    list.append(", ");
                }
                list.append(drivers.nextElement().getClass().getName());
            }
        }
        if (url == null) {
            throw new HibernateException("No JDBC URL specified by property jakarta.persistence.jdbc.url");
        }
        final Properties connectionProps = ConnectionProviderInitiator.getConnectionProperties(configurationValues);
        final boolean autoCommit = ConfigurationHelper.getBoolean("hibernate.connection.autocommit", configurationValues);
        final Integer isolation = ConnectionProviderInitiator.extractIsolation(configurationValues);
        final String initSql = configurationValues.get("hibernate.connection.init_sql");
        final Object connectionCreatorFactory = configurationValues.get("hibernate.connection.creator_factory_class");
        ConnectionCreatorFactory factory = null;
        if (connectionCreatorFactory instanceof ConnectionCreatorFactory) {
            factory = (ConnectionCreatorFactory)connectionCreatorFactory;
        }
        else if (connectionCreatorFactory != null) {
            factory = loadConnectionCreatorFactory(connectionCreatorFactory.toString(), serviceRegistry);
        }
        if (factory == null) {
            factory = ConnectionCreatorFactoryImpl.INSTANCE;
        }
        DriverManagerConnectionProviderImpl.dbInfo = new DatabaseConnectionInfoImpl(url, success ? driverClassName : list.toString(), SimpleDatabaseVersion.ZERO_VERSION, Boolean.toString(autoCommit), (isolation != null) ? ConnectionProviderInitiator.toIsolationNiceName(isolation) : null, ConfigurationHelper.getInt("hibernate.connection.min_pool_size", configurationValues, 1), ConfigurationHelper.getInt("hibernate.connection.pool_size", configurationValues, 20));
        return factory.create(driver, serviceRegistry, url, connectionProps, autoCommit, isolation, initSql, configurationValues);
    }
    
    private static Driver loadDriverIfPossible(final String driverClassName, final ServiceRegistryImplementor serviceRegistry) {
        if (driverClassName == null) {
            ConnectionInfoLogger.INSTANCE.debug("No driver class specified");
            return null;
        }
        if (serviceRegistry != null) {
            final ClassLoaderService classLoaderService = serviceRegistry.requireService(ClassLoaderService.class);
            final Class<Driver> driverClass = classLoaderService.classForName(driverClassName);
            try {
                return driverClass.newInstance();
            }
            catch (final Exception e) {
                throw new ServiceException("Specified JDBC Driver " + driverClassName + " could not be loaded", (Throwable)e);
            }
        }
        try {
            return (Driver)Class.forName(driverClassName).newInstance();
        }
        catch (final Exception e2) {
            throw new ServiceException("Specified JDBC Driver " + driverClassName + " could not be loaded", (Throwable)e2);
        }
    }
    
    private static ConnectionCreatorFactory loadConnectionCreatorFactory(final String connectionCreatorFactoryClassName, final ServiceRegistryImplementor serviceRegistry) {
        if (connectionCreatorFactoryClassName == null) {
            ConnectionInfoLogger.INSTANCE.debug("No connection creator factory class specified");
            return null;
        }
        if (serviceRegistry != null) {
            final ClassLoaderService classLoaderService = serviceRegistry.requireService(ClassLoaderService.class);
            final Class<ConnectionCreatorFactory> factoryClass = classLoaderService.classForName(connectionCreatorFactoryClassName);
            try {
                return factoryClass.newInstance();
            }
            catch (final Exception e) {
                throw new ServiceException("Specified ConnectionCreatorFactory " + connectionCreatorFactoryClassName + " could not be loaded", (Throwable)e);
            }
        }
        try {
            return (ConnectionCreatorFactory)Class.forName(connectionCreatorFactoryClassName).newInstance();
        }
        catch (final Exception e2) {
            throw new ServiceException("Specified ConnectionCreatorFactory " + connectionCreatorFactoryClassName + " could not be loaded", (Throwable)e2);
        }
    }
    
    @Override
    public Connection getConnection() throws SQLException {
        if (this.state == null) {
            throw new IllegalStateException("Cannot get a connection as the driver manager is not properly initialized");
        }
        return this.state.getConnection();
    }
    
    @Override
    public void closeConnection(final Connection connection) throws SQLException {
        if (this.state == null) {
            throw new IllegalStateException("Cannot close a connection as the driver manager is not properly initialized");
        }
        this.state.closeConnection(connection);
    }
    
    @Override
    public boolean supportsAggressiveRelease() {
        return false;
    }
    
    @Override
    public DatabaseConnectionInfo getDatabaseConnectionInfo(final Dialect dialect) {
        return new DatabaseConnectionInfoImpl(DriverManagerConnectionProviderImpl.dbInfo.getJdbcUrl(), DriverManagerConnectionProviderImpl.dbInfo.getJdbcDriver(), dialect.getVersion(), DriverManagerConnectionProviderImpl.dbInfo.getAutoCommitMode(), DriverManagerConnectionProviderImpl.dbInfo.getIsolationLevel(), DriverManagerConnectionProviderImpl.dbInfo.getPoolMinSize(), DriverManagerConnectionProviderImpl.dbInfo.getPoolMaxSize());
    }
    
    @Override
    public boolean isUnwrappableAs(final Class<?> unwrapType) {
        return ConnectionProvider.class.equals(unwrapType) || DriverManagerConnectionProviderImpl.class.isAssignableFrom(unwrapType);
    }
    
    @Override
    public <T> T unwrap(final Class<T> unwrapType) {
        if (ConnectionProvider.class.equals(unwrapType) || DriverManagerConnectionProviderImpl.class.isAssignableFrom(unwrapType)) {
            return (T)this;
        }
        throw new UnknownUnwrapTypeException(unwrapType);
    }
    
    protected int getOpenConnections() {
        return this.state.pool.allConnections.size() - this.state.pool.availableConnections.size();
    }
    
    protected void validateConnectionsReturned() {
        final int allocationCount = this.getOpenConnections();
        if (allocationCount != 0) {
            ConnectionInfoLogger.INSTANCE.error("Connection leak detected: there are " + allocationCount + " unclosed connections");
        }
    }
    
    protected void validateConnections(final ConnectionValidator validator) {
        this.state.validateConnections(validator);
    }
    
    @Override
    public void stop() {
        if (this.state != null) {
            this.state.stop();
            this.validateConnectionsReturned();
        }
    }
    
    @Override
    protected void finalize() throws Throwable {
        if (this.state != null) {
            this.state.stop();
        }
        super.finalize();
    }
    
    public Properties getConnectionProperties() {
        final BasicConnectionCreator connectionCreator = (BasicConnectionCreator)this.state.pool.connectionCreator;
        return connectionCreator.getConnectionProperties();
    }
    
    @Override
    public boolean isValid(final Connection connection) throws SQLException {
        return true;
    }
    
    @Internal
    public void releasePooledConnections() {
        this.state.pool.releasePooledConnections();
    }
    
    public static class PooledConnections
    {
        private final ConcurrentLinkedQueue<Connection> allConnections;
        private final ConcurrentLinkedQueue<Connection> availableConnections;
        private final ConnectionCreator connectionCreator;
        private final ConnectionValidator connectionValidator;
        private final boolean autoCommit;
        private final int minSize;
        private final int maxSize;
        private volatile boolean primed;
        
        private PooledConnections(final Builder builder) {
            this.allConnections = new ConcurrentLinkedQueue<Connection>();
            this.availableConnections = new ConcurrentLinkedQueue<Connection>();
            ConnectionInfoLogger.INSTANCE.debugf("Initializing Connection pool with %s Connections", builder.initialSize);
            this.connectionCreator = builder.connectionCreator;
            this.connectionValidator = ((builder.connectionValidator == null) ? ConnectionValidator.ALWAYS_VALID : builder.connectionValidator);
            this.autoCommit = builder.autoCommit;
            this.maxSize = builder.maxSize;
            this.minSize = builder.minSize;
            this.addConnections(builder.initialSize);
        }
        
        public void validate() {
            final int size = this.size();
            if (!this.primed && size >= this.minSize) {
                ConnectionInfoLogger.INSTANCE.debug("Connection pool now considered primed; min-size will be maintained");
                this.primed = true;
            }
            if (size < this.minSize && this.primed) {
                final int numberToBeAdded = this.minSize - size;
                ConnectionInfoLogger.INSTANCE.debugf("Adding %s Connections to the pool", numberToBeAdded);
                this.addConnections(numberToBeAdded);
            }
            else if (size > this.maxSize) {
                final int numberToBeRemoved = size - this.maxSize;
                ConnectionInfoLogger.INSTANCE.debugf("Removing %s Connections from the pool", numberToBeRemoved);
                this.removeConnections(numberToBeRemoved);
            }
        }
        
        public void add(final Connection conn) throws SQLException {
            final Connection connection = this.releaseConnection(conn);
            if (connection != null) {
                this.availableConnections.offer(connection);
            }
        }
        
        protected Connection releaseConnection(final Connection conn) {
            Exception t = null;
            try {
                conn.setAutoCommit(true);
                conn.clearWarnings();
                if (this.connectionValidator.isValid(conn)) {
                    return conn;
                }
            }
            catch (final SQLException ex) {
                t = ex;
            }
            this.closeConnection(conn, t);
            ConnectionInfoLogger.INSTANCE.debug("Connection release failed. Closing pooled connection", t);
            return null;
        }
        
        public Connection poll() throws SQLException {
            Connection conn;
            do {
                conn = this.availableConnections.poll();
                if (conn == null) {
                    synchronized (this.allConnections) {
                        if (this.allConnections.size() < this.maxSize) {
                            this.addConnections(1);
                            return this.poll();
                        }
                    }
                    throw new HibernateException("The internal connection pool has reached its maximum size and no connection is currently available");
                }
                conn = this.prepareConnection(conn);
            } while (conn == null);
            return conn;
        }
        
        protected Connection prepareConnection(final Connection conn) {
            Exception t = null;
            try {
                conn.setAutoCommit(this.autoCommit);
                if (this.connectionValidator.isValid(conn)) {
                    return conn;
                }
            }
            catch (final SQLException ex) {
                t = ex;
            }
            this.closeConnection(conn, t);
            ConnectionInfoLogger.INSTANCE.debug("Connection preparation failed. Closing pooled connection", t);
            return null;
        }
        
        protected void closeConnection(final Connection conn, final Throwable t) {
            try {
                conn.close();
            }
            catch (final SQLException ex) {
                ConnectionInfoLogger.INSTANCE.unableToClosePooledConnection(ex);
                if (t != null) {
                    t.addSuppressed(ex);
                }
            }
            finally {
                this.allConnections.remove(conn);
            }
        }
        
        public void close() throws SQLException {
            try {
                final int allocationCount = this.allConnections.size() - this.availableConnections.size();
                if (allocationCount > 0) {
                    ConnectionInfoLogger.INSTANCE.error("Connection leak detected: there are " + allocationCount + " unclosed connections upon shutting down pool " + this.getUrl());
                }
            }
            finally {
                this.removeConnections(Integer.MAX_VALUE);
            }
        }
        
        public int size() {
            return this.allConnections.size();
        }
        
        protected void removeConnections(final int numberToBeRemoved) {
            for (int i = 0; i < numberToBeRemoved; ++i) {
                final Connection connection = this.availableConnections.poll();
                if (connection == null) {
                    break;
                }
                this.closeConnection(connection, null);
            }
        }
        
        protected void addConnections(final int numberOfConnections) {
            for (int i = 0; i < numberOfConnections; ++i) {
                final Connection connection = this.connectionCreator.createConnection();
                this.allConnections.add(connection);
                this.availableConnections.add(connection);
            }
        }
        
        public String getUrl() {
            return this.connectionCreator.getUrl();
        }
        
        @Internal
        public void releasePooledConnections() {
            for (final Connection connection : this.allConnections) {
                this.closeConnection(connection, null);
            }
        }
        
        public static class Builder
        {
            private final ConnectionCreator connectionCreator;
            private ConnectionValidator connectionValidator;
            private final boolean autoCommit;
            private int initialSize;
            private int minSize;
            private int maxSize;
            
            public Builder(final ConnectionCreator connectionCreator, final boolean autoCommit) {
                this.initialSize = 1;
                this.minSize = 1;
                this.maxSize = 20;
                this.connectionCreator = connectionCreator;
                this.autoCommit = autoCommit;
            }
            
            public Builder initialSize(final int initialSize) {
                this.initialSize = initialSize;
                return this;
            }
            
            public Builder minSize(final int minSize) {
                this.minSize = minSize;
                return this;
            }
            
            public Builder maxSize(final int maxSize) {
                this.maxSize = maxSize;
                return this;
            }
            
            public Builder validator(final ConnectionValidator connectionValidator) {
                this.connectionValidator = connectionValidator;
                return this;
            }
            
            public PooledConnections build() {
                return new PooledConnections(this);
            }
        }
    }
    
    private static class PoolState implements Runnable
    {
        private final ReadWriteLock statelock;
        private volatile boolean active;
        private ScheduledExecutorService executorService;
        private final PooledConnections pool;
        private final long validationInterval;
        
        public PoolState(final PooledConnections pool, final long validationInterval) {
            this.statelock = new ReentrantReadWriteLock();
            this.active = false;
            this.pool = pool;
            this.validationInterval = validationInterval;
        }
        
        private void startIfNeeded() {
            if (this.active) {
                return;
            }
            this.statelock.writeLock().lock();
            try {
                if (this.active) {
                    return;
                }
                (this.executorService = Executors.newSingleThreadScheduledExecutor(new ValidationThreadFactory())).scheduleWithFixedDelay(this, this.validationInterval, this.validationInterval, TimeUnit.SECONDS);
                this.active = true;
            }
            finally {
                this.statelock.writeLock().unlock();
            }
        }
        
        @Override
        public void run() {
            if (this.active) {
                this.pool.validate();
            }
        }
        
        public void stop() {
            this.statelock.writeLock().lock();
            try {
                if (!this.active) {
                    return;
                }
                ConnectionInfoLogger.INSTANCE.cleaningUpConnectionPool(this.pool.getUrl());
                this.active = false;
                if (this.executorService != null) {
                    final PrivilegedAction delegateToPrivilegedAction = new PrivilegedAction() {
                        @Override
                        public Object run() {
                            PoolState.this.executorService.shutdown();
                            return null;
                        }
                    };
                    if (SystemSecurityManager.isSecurityManagerEnabled()) {
                        AccessController.doPrivileged((PrivilegedAction<Object>)delegateToPrivilegedAction);
                    }
                    else {
                        delegateToPrivilegedAction.run();
                    }
                }
                this.executorService = null;
                try {
                    this.pool.close();
                }
                catch (final SQLException e) {
                    ConnectionInfoLogger.INSTANCE.unableToDestroyConnectionPool(e);
                }
            }
            finally {
                this.statelock.writeLock().unlock();
            }
        }
        
        public Connection getConnection() throws SQLException {
            this.startIfNeeded();
            this.statelock.readLock().lock();
            try {
                return this.pool.poll();
            }
            finally {
                this.statelock.readLock().unlock();
            }
        }
        
        public void closeConnection(final Connection conn) throws SQLException {
            if (conn == null) {
                return;
            }
            this.startIfNeeded();
            this.statelock.readLock().lock();
            try {
                this.pool.add(conn);
            }
            finally {
                this.statelock.readLock().unlock();
            }
        }
        
        public void validateConnections(final ConnectionValidator validator) {
            if (!this.active) {
                return;
            }
            this.statelock.writeLock().lock();
            try {
                RuntimeException ex = null;
                for (final Connection connection : this.pool.allConnections) {
                    SQLException e = null;
                    boolean isValid = false;
                    try {
                        isValid = validator.isValid(connection);
                    }
                    catch (final SQLException sqlException) {
                        e = sqlException;
                    }
                    if (!isValid) {
                        this.pool.closeConnection(connection, e);
                        if (ex == null) {
                            ex = new RuntimeException(e);
                        }
                        else {
                            if (e == null) {
                                continue;
                            }
                            ex.addSuppressed(e);
                        }
                    }
                }
                if (ex != null) {
                    throw ex;
                }
            }
            finally {
                this.statelock.writeLock().unlock();
            }
        }
    }
    
    private static class ValidationThreadFactory implements ThreadFactory
    {
        @Override
        public Thread newThread(final Runnable runnable) {
            final Thread thread = new Thread(runnable);
            thread.setDaemon(true);
            thread.setName("Hibernate Connection Pool Validation Thread");
            return thread;
        }
    }
}
