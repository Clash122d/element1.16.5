// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.env.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.batch.spi.BatchBuilder;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.resource.jdbc.spi.JdbcObserver;
import ru.elementcraft.commons.__libraries__.org.hibernate.stat.spi.StatisticsImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.resource.jdbc.spi.StatementInspector;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.spi.EventManager;
import ru.elementcraft.commons.__libraries__.org.hibernate.jpa.internal.MutableJpaComplianceImpl;
import java.util.Collections;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.config.spi.StandardConverters;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.config.spi.ConfigurationService;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.internal.EmptyEventManager;
import ru.elementcraft.commons.__libraries__.org.hibernate.resource.transaction.spi.TransactionCoordinator;
import ru.elementcraft.commons.__libraries__.org.hibernate.jpa.spi.JpaCompliance;
import ru.elementcraft.commons.__libraries__.org.hibernate.resource.jdbc.spi.PhysicalConnectionHandlingMode;
import ru.elementcraft.commons.__libraries__.org.hibernate.resource.jdbc.spi.JdbcSessionContext;
import ru.elementcraft.commons.__libraries__.org.jboss.logging.Logger;
import ru.elementcraft.commons.__libraries__.org.hibernate.service.Service;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.StringHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.jdbc.WorkExecutorVisitable;
import java.util.StringTokenizer;
import java.sql.SQLException;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.connections.spi.JdbcConnectionAccess;
import ru.elementcraft.commons.__libraries__.org.hibernate.jdbc.AbstractReturningWork;
import ru.elementcraft.commons.__libraries__.org.hibernate.resource.transaction.spi.TransactionCoordinatorOwner;
import ru.elementcraft.commons.__libraries__.org.hibernate.resource.jdbc.spi.JdbcSessionOwner;
import java.sql.Connection;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.internal.JdbcCoordinatorImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.resource.transaction.spi.TransactionCoordinatorBuilder;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.spi.JdbcServices;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.spi.SqlExceptionHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.internal.JdbcServicesImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.NullnessHelper;
import java.util.function.Supplier;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.log.DeprecationLogger;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.config.ConfigurationHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.dialect.spi.DialectResolutionInfo;
import java.sql.DatabaseMetaData;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.dialect.spi.DialectResolutionInfoSource;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.connections.internal.DatabaseConnectionInfoImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.connections.spi.MultiTenantConnectionProvider;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.connections.spi.ConnectionProvider;
import ru.elementcraft.commons.__libraries__.org.hibernate.service.ServiceRegistry;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.Dialect;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.connections.spi.DatabaseConnectionInfo;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.log.ConnectionInfoLogger;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.dialect.spi.DialectFactory;
import ru.elementcraft.commons.__libraries__.org.hibernate.service.spi.ServiceRegistryImplementor;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.CoreMessageLogger;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.env.spi.JdbcEnvironment;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.registry.StandardServiceInitiator;

public class JdbcEnvironmentInitiator implements StandardServiceInitiator<JdbcEnvironment>
{
    private static final CoreMessageLogger log;
    public static final JdbcEnvironmentInitiator INSTANCE;
    @Deprecated(since = "6", forRemoval = true)
    private static final String USE_JDBC_METADATA_DEFAULTS = "hibernate.temp.use_jdbc_metadata_defaults";
    
    @Override
    public Class<JdbcEnvironment> getServiceInitiated() {
        return JdbcEnvironment.class;
    }
    
    @Override
    public JdbcEnvironment initiateService(final Map<String, Object> configurationValues, final ServiceRegistryImplementor registry) {
        final DialectFactory dialectFactory = registry.requireService(DialectFactory.class);
        final String explicitDatabaseName = getExplicitDatabaseName(configurationValues);
        Integer explicitDatabaseMajorVersion = getExplicitDatabaseMajorVersion(configurationValues);
        Integer explicitDatabaseMinorVersion = getExplicitDatabaseMinorVersion(configurationValues);
        final String explicitDatabaseVersion = getExplicitDatabaseVersion(configurationValues, explicitDatabaseMajorVersion, explicitDatabaseMinorVersion);
        if (explicitDatabaseMajorVersion == null && explicitDatabaseMinorVersion == null && explicitDatabaseVersion != null) {
            final String[] parts = explicitDatabaseVersion.split("\\.");
            try {
                final int potentialMajor = Integer.parseInt(parts[0]);
                if (parts.length > 1) {
                    explicitDatabaseMinorVersion = Integer.parseInt(parts[1]);
                }
                explicitDatabaseMajorVersion = potentialMajor;
            }
            catch (final NumberFormatException ex) {}
        }
        JdbcEnvironment jdbcEnvironment;
        DatabaseConnectionInfo databaseConnectionInfo;
        if (allowJdbcMetadataAccess(configurationValues)) {
            jdbcEnvironment = this.getJdbcEnvironmentUsingJdbcMetadata(configurationValues, registry, dialectFactory, explicitDatabaseName, explicitDatabaseMajorVersion, explicitDatabaseMinorVersion, explicitDatabaseVersion);
            databaseConnectionInfo = this.buildDbInfo(registry, jdbcEnvironment.getDialect());
        }
        else if (explicitDialectConfiguration(explicitDatabaseName, configurationValues)) {
            jdbcEnvironment = getJdbcEnvironmentWithExplicitConfiguration(configurationValues, registry, dialectFactory, explicitDatabaseName, explicitDatabaseMajorVersion, explicitDatabaseMinorVersion, explicitDatabaseVersion);
            databaseConnectionInfo = this.buildDbInfo(configurationValues, jdbcEnvironment.getDialect());
        }
        else {
            jdbcEnvironment = getJdbcEnvironmentWithDefaults(configurationValues, registry, dialectFactory);
            databaseConnectionInfo = this.buildDbInfo(configurationValues, jdbcEnvironment.getDialect());
        }
        ConnectionInfoLogger.INSTANCE.logConnectionInfoDetails(databaseConnectionInfo.toInfoString());
        return jdbcEnvironment;
    }
    
    private DatabaseConnectionInfo buildDbInfo(final ServiceRegistryImplementor registry, final Dialect dialect) {
        if (!JdbcEnvironmentImpl.isMultiTenancyEnabled(registry)) {
            final ConnectionProvider cp = registry.requireService(ConnectionProvider.class);
            return cp.getDatabaseConnectionInfo(dialect);
        }
        final MultiTenantConnectionProvider<?> mcp = registry.requireService(MultiTenantConnectionProvider.class);
        return mcp.getDatabaseConnectionInfo(dialect);
    }
    
    private DatabaseConnectionInfo buildDbInfo(final Map<String, Object> configurationValues, final Dialect dialect) {
        return new DatabaseConnectionInfoImpl(configurationValues, dialect);
    }
    
    private static JdbcEnvironmentImpl getJdbcEnvironmentWithDefaults(final Map<String, Object> configurationValues, final ServiceRegistryImplementor registry, final DialectFactory dialectFactory) {
        final Dialect dialect = dialectFactory.buildDialect(configurationValues, null);
        return new JdbcEnvironmentImpl(registry, dialect);
    }
    
    private static JdbcEnvironmentImpl getJdbcEnvironmentWithExplicitConfiguration(final Map<String, Object> configurationValues, final ServiceRegistryImplementor registry, final DialectFactory dialectFactory, final String explicitDatabaseName, final Integer explicitDatabaseMajorVersion, final Integer explicitDatabaseMinorVersion, final String explicitDatabaseVersion) {
        final DialectResolutionInfo dialectResolutionInfo = new DialectResolutionInfoImpl(null, explicitDatabaseName, explicitDatabaseVersion, (explicitDatabaseMajorVersion != null) ? explicitDatabaseMajorVersion : -9999, (explicitDatabaseMinorVersion != null) ? explicitDatabaseMinorVersion : -9999, -9999, null, -9999, -9999, null, configurationValues);
        final Dialect dialect = dialectFactory.buildDialect(configurationValues, () -> dialectResolutionInfo);
        return new JdbcEnvironmentImpl(registry, dialect);
    }
    
    public static boolean allowJdbcMetadataAccess(final Map<String, Object> configurationValues) {
        final Boolean allow = ConfigurationHelper.getBooleanWrapper("hibernate.boot.allow_jdbc_metadata_access", configurationValues, null);
        if (allow != null) {
            return allow;
        }
        final Boolean use = ConfigurationHelper.getBooleanWrapper("hibernate.temp.use_jdbc_metadata_defaults", configurationValues, null);
        if (use != null) {
            DeprecationLogger.DEPRECATION_LOGGER.deprecatedSetting("hibernate.temp.use_jdbc_metadata_defaults", "hibernate.boot.allow_jdbc_metadata_access");
            return use;
        }
        return true;
    }
    
    private static String getExplicitDatabaseVersion(final Map<String, Object> configurationValues, final Integer configuredDatabaseMajorVersion, final Integer configuredDatabaseMinorVersion) {
        return NullnessHelper.coalesceSuppliedValues(() -> configurationValues.get("ru.elementcraft.commons.__libraries__.jakarta.persistence.database-product-version"), () -> {
            final Object value = configurationValues.get("javax.persistence.database-product-version");
            if (value != null) {
                DeprecationLogger.DEPRECATION_LOGGER.deprecatedSetting("javax.persistence.database-product-version", "ru.elementcraft.commons.__libraries__.jakarta.persistence.database-product-version");
            }
            return (Object)value;
        }, () -> {
            if (configuredDatabaseMajorVersion != null) {
                return (configuredDatabaseMinorVersion == null) ? configuredDatabaseMajorVersion.toString() : (configuredDatabaseMajorVersion + "." + configuredDatabaseMinorVersion);
            }
            else {
                return null;
            }
        });
    }
    
    private static Integer getExplicitDatabaseMinorVersion(final Map<String, Object> configurationValues) {
        return NullnessHelper.coalesceSuppliedValues(() -> ConfigurationHelper.getInteger("ru.elementcraft.commons.__libraries__.jakarta.persistence.database-minor-version", configurationValues), () -> {
            final Integer value = ConfigurationHelper.getInteger("javax.persistence.database-minor-version", configurationValues);
            if (value != null) {
                DeprecationLogger.DEPRECATION_LOGGER.deprecatedSetting("javax.persistence.database-minor-version", "ru.elementcraft.commons.__libraries__.jakarta.persistence.database-minor-version");
            }
            return value;
        });
    }
    
    private static Integer getExplicitDatabaseMajorVersion(final Map<String, Object> configurationValues) {
        return NullnessHelper.coalesceSuppliedValues(() -> ConfigurationHelper.getInteger("ru.elementcraft.commons.__libraries__.jakarta.persistence.database-major-version", configurationValues), () -> {
            final Integer value = ConfigurationHelper.getInteger("javax.persistence.database-major-version", configurationValues);
            if (value != null) {
                DeprecationLogger.DEPRECATION_LOGGER.deprecatedSetting("javax.persistence.database-major-version", "ru.elementcraft.commons.__libraries__.jakarta.persistence.database-major-version");
            }
            return value;
        });
    }
    
    private static String getExplicitDatabaseName(final Map<String, Object> configurationValues) {
        return NullnessHelper.coalesceSuppliedValues(() -> configurationValues.get("ru.elementcraft.commons.__libraries__.jakarta.persistence.database-product-name"), () -> {
            final Object value = configurationValues.get("javax.persistence.database-product-name");
            if (value != null) {
                DeprecationLogger.DEPRECATION_LOGGER.deprecatedSetting("javax.persistence.database-product-name", "ru.elementcraft.commons.__libraries__.jakarta.persistence.database-product-name");
            }
            return (Object)value;
        });
    }
    
    private JdbcEnvironmentImpl getJdbcEnvironmentUsingJdbcMetadata(final Map<String, Object> configurationValues, final ServiceRegistryImplementor registry, final DialectFactory dialectFactory, final String explicitDatabaseName, final Integer explicitDatabaseMajorVersion, final Integer explicitDatabaseMinorVersion, final String explicitDatabaseVersion) {
        final JdbcConnectionAccess jdbcConnectionAccess = this.buildJdbcConnectionAccess(registry);
        final JdbcServicesImpl jdbcServices = new JdbcServicesImpl(registry);
        final TemporaryJdbcSessionOwner temporaryJdbcSessionOwner = new TemporaryJdbcSessionOwner(jdbcConnectionAccess, jdbcServices, new SqlExceptionHelper(false), registry);
        temporaryJdbcSessionOwner.transactionCoordinator = registry.requireService(TransactionCoordinatorBuilder.class).buildTransactionCoordinator(new JdbcCoordinatorImpl(null, temporaryJdbcSessionOwner, jdbcServices), () -> false);
        try {
            return temporaryJdbcSessionOwner.transactionCoordinator.createIsolationDelegate().delegateWork((WorkExecutorVisitable<JdbcEnvironmentImpl>)new AbstractReturningWork<JdbcEnvironmentImpl>() {
                @Override
                public JdbcEnvironmentImpl execute(final Connection connection) {
                    try {
                        final DatabaseMetaData metadata = connection.getMetaData();
                        JdbcEnvironmentInitiator.logDatabaseAndDriver(metadata);
                        final DialectResolutionInfo dialectResolutionInfo = new DialectResolutionInfoImpl(metadata, (explicitDatabaseName == null) ? metadata.getDatabaseProductName() : explicitDatabaseName, (explicitDatabaseVersion == null) ? metadata.getDatabaseProductVersion() : explicitDatabaseVersion, (explicitDatabaseMajorVersion == null) ? metadata.getDatabaseMajorVersion() : explicitDatabaseMajorVersion, (explicitDatabaseMinorVersion == null) ? metadata.getDatabaseMinorVersion() : explicitDatabaseMinorVersion, (explicitDatabaseMinorVersion == null) ? this.databaseMicroVersion(metadata) : 0, metadata.getDriverName(), metadata.getDriverMajorVersion(), metadata.getDriverMinorVersion(), metadata.getSQLKeywords(), configurationValues);
                        return new JdbcEnvironmentImpl(registry, dialectFactory.buildDialect(configurationValues, () -> dialectResolutionInfo), metadata, jdbcConnectionAccess);
                    }
                    catch (final SQLException e) {
                        JdbcEnvironmentInitiator.log.unableToObtainConnectionMetadata(e);
                        return JdbcEnvironmentInitiator.getJdbcEnvironmentWithDefaults(configurationValues, registry, dialectFactory);
                    }
                }
                
                private int databaseMicroVersion(final DatabaseMetaData metadata) throws SQLException {
                    final String version = metadata.getDatabaseProductVersion();
                    final String prefix = metadata.getDatabaseMajorVersion() + "." + metadata.getDatabaseMinorVersion();
                    if (version.startsWith(prefix)) {
                        try {
                            final String substring = version.substring(prefix.length());
                            final String micro = new StringTokenizer(substring, " .,-:;/()[]").nextToken();
                            return Integer.parseInt(micro);
                        }
                        catch (final NumberFormatException nfe) {
                            return 0;
                        }
                    }
                    return 0;
                }
            }, false);
        }
        catch (final Exception e) {
            JdbcEnvironmentInitiator.log.unableToObtainConnectionToQueryMetadata(e);
            return getJdbcEnvironmentWithDefaults(configurationValues, registry, dialectFactory);
        }
    }
    
    private static void logDatabaseAndDriver(final DatabaseMetaData dbmd) throws SQLException {
        if (JdbcEnvironmentInitiator.log.isDebugEnabled()) {
            JdbcEnvironmentInitiator.log.debugf("Database ->\n\t   name : %s\n\tversion : %s\n\t  major : %s\n\t  minor : %s", dbmd.getDatabaseProductName(), dbmd.getDatabaseProductVersion(), dbmd.getDatabaseMajorVersion(), dbmd.getDatabaseMinorVersion());
            JdbcEnvironmentInitiator.log.debugf("Driver ->\n\t   name : %s\n\tversion : %s\n\t  major : %s\n\t  minor : %s", dbmd.getDriverName(), dbmd.getDriverVersion(), dbmd.getDriverMajorVersion(), dbmd.getDriverMinorVersion());
            JdbcEnvironmentInitiator.log.debugf("JDBC version : %s.%s", dbmd.getJDBCMajorVersion(), dbmd.getJDBCMinorVersion());
        }
    }
    
    private static boolean explicitDialectConfiguration(final String explicitDatabaseName, final Map<String, Object> configurationValues) {
        return StringHelper.isNotEmpty(explicitDatabaseName) || isNotNullAndNotEmpty(configurationValues.get("hibernate.dialect"));
    }
    
    private static boolean isNotNullAndNotEmpty(final Object o) {
        return o != null && (!(o instanceof String) || !((String)o).isEmpty());
    }
    
    private JdbcConnectionAccess buildJdbcConnectionAccess(final ServiceRegistryImplementor registry) {
        if (!JdbcEnvironmentImpl.isMultiTenancyEnabled(registry)) {
            return new ConnectionProviderJdbcConnectionAccess(registry.requireService(ConnectionProvider.class));
        }
        final MultiTenantConnectionProvider<?> multiTenantConnectionProvider = registry.getService(MultiTenantConnectionProvider.class);
        return new MultiTenantConnectionProviderJdbcConnectionAccess(multiTenantConnectionProvider);
    }
    
    public static JdbcConnectionAccess buildBootstrapJdbcConnectionAccess(final ServiceRegistryImplementor registry) {
        if (!JdbcEnvironmentImpl.isMultiTenancyEnabled(registry)) {
            return new ConnectionProviderJdbcConnectionAccess(registry.requireService(ConnectionProvider.class));
        }
        final MultiTenantConnectionProvider<?> multiTenantConnectionProvider = registry.getService(MultiTenantConnectionProvider.class);
        return new MultiTenantConnectionProviderJdbcConnectionAccess(multiTenantConnectionProvider);
    }
    
    static {
        log = Logger.getMessageLogger(CoreMessageLogger.class, JdbcEnvironmentInitiator.class.getName());
        INSTANCE = new JdbcEnvironmentInitiator();
    }
    
    public static class ConnectionProviderJdbcConnectionAccess implements JdbcConnectionAccess
    {
        private final ConnectionProvider connectionProvider;
        
        public ConnectionProviderJdbcConnectionAccess(final ConnectionProvider connectionProvider) {
            this.connectionProvider = connectionProvider;
        }
        
        public ConnectionProvider getConnectionProvider() {
            return this.connectionProvider;
        }
        
        @Override
        public Connection obtainConnection() throws SQLException {
            return this.connectionProvider.getConnection();
        }
        
        @Override
        public void releaseConnection(final Connection connection) throws SQLException {
            this.connectionProvider.closeConnection(connection);
        }
        
        @Override
        public boolean supportsAggressiveRelease() {
            return this.connectionProvider.supportsAggressiveRelease();
        }
    }
    
    public static class MultiTenantConnectionProviderJdbcConnectionAccess implements JdbcConnectionAccess
    {
        private final MultiTenantConnectionProvider<?> connectionProvider;
        
        public MultiTenantConnectionProviderJdbcConnectionAccess(final MultiTenantConnectionProvider<?> connectionProvider) {
            this.connectionProvider = connectionProvider;
        }
        
        public MultiTenantConnectionProvider<?> getConnectionProvider() {
            return this.connectionProvider;
        }
        
        @Override
        public Connection obtainConnection() throws SQLException {
            return this.connectionProvider.getAnyConnection();
        }
        
        @Override
        public void releaseConnection(final Connection connection) throws SQLException {
            this.connectionProvider.releaseAnyConnection(connection);
        }
        
        @Override
        public boolean supportsAggressiveRelease() {
            return this.connectionProvider.supportsAggressiveRelease();
        }
    }
    
    private static class DialectResolutionInfoImpl implements DialectResolutionInfo
    {
        private final DatabaseMetaData databaseMetadata;
        private final String databaseName;
        private final String databaseVersion;
        private final int databaseMajorVersion;
        private final int databaseMinorVersion;
        private final int databaseMicroVersion;
        private final String driverName;
        private final int driverMajorVersion;
        private final int driverMinorVersion;
        private final String sqlKeywords;
        private final Map<String, Object> configurationValues;
        
        public DialectResolutionInfoImpl(final DatabaseMetaData databaseMetadata, final String databaseName, final String databaseVersion, final int databaseMajorVersion, final int databaseMinorVersion, final int databaseMicroVersion, final String driverName, final int driverMajorVersion, final int driverMinorVersion, final String sqlKeywords, final Map<String, Object> configurationValues) {
            this.databaseMetadata = databaseMetadata;
            this.databaseName = databaseName;
            this.databaseVersion = databaseVersion;
            this.databaseMajorVersion = databaseMajorVersion;
            this.databaseMinorVersion = databaseMinorVersion;
            this.databaseMicroVersion = databaseMicroVersion;
            this.driverName = driverName;
            this.driverMajorVersion = driverMajorVersion;
            this.driverMinorVersion = driverMinorVersion;
            this.sqlKeywords = sqlKeywords;
            this.configurationValues = configurationValues;
        }
        
        @Override
        public String getSQLKeywords() {
            return this.sqlKeywords;
        }
        
        @Override
        public String getDatabaseName() {
            return this.databaseName;
        }
        
        @Override
        public String getDatabaseVersion() {
            return this.databaseVersion;
        }
        
        @Override
        public int getDatabaseMajorVersion() {
            return this.databaseMajorVersion;
        }
        
        @Override
        public int getDatabaseMinorVersion() {
            return this.databaseMinorVersion;
        }
        
        @Override
        public int getDatabaseMicroVersion() {
            return this.databaseMicroVersion;
        }
        
        @Override
        public String getDriverName() {
            return this.driverName;
        }
        
        @Override
        public int getDriverMajorVersion() {
            return this.driverMajorVersion;
        }
        
        @Override
        public int getDriverMinorVersion() {
            return this.driverMinorVersion;
        }
        
        @Override
        public DatabaseMetaData getDatabaseMetadata() {
            return this.databaseMetadata;
        }
        
        @Override
        public String toString() {
            return this.getMajor() + "." + this.getMinor();
        }
        
        @Override
        public Map<String, Object> getConfigurationValues() {
            return this.configurationValues;
        }
    }
    
    private static class TemporaryJdbcSessionOwner implements JdbcSessionOwner, JdbcSessionContext
    {
        private final JdbcConnectionAccess jdbcConnectionAccess;
        private final JdbcServices jdbcServices;
        private final ServiceRegistryImplementor serviceRegistry;
        private final boolean jtaTrackByThread;
        private final boolean preferUserTransaction;
        private final boolean connectionProviderDisablesAutoCommit;
        private final PhysicalConnectionHandlingMode connectionHandlingMode;
        private final JpaCompliance jpaCompliance;
        private final SqlExceptionHelper sqlExceptionHelper;
        private static final EmptyJdbcObserver EMPTY_JDBC_OBSERVER;
        TransactionCoordinator transactionCoordinator;
        private final EmptyEventManager eventManager;
        
        public TemporaryJdbcSessionOwner(final JdbcConnectionAccess jdbcConnectionAccess, final JdbcServices jdbcServices, final SqlExceptionHelper sqlExceptionHelper, final ServiceRegistryImplementor serviceRegistry) {
            this.jdbcConnectionAccess = jdbcConnectionAccess;
            this.jdbcServices = jdbcServices;
            this.sqlExceptionHelper = sqlExceptionHelper;
            this.serviceRegistry = serviceRegistry;
            final ConfigurationService configuration = serviceRegistry.requireService(ConfigurationService.class);
            this.jtaTrackByThread = configuration.getSetting("hibernate.jta.track_by_thread", StandardConverters.BOOLEAN, true);
            this.preferUserTransaction = ConfigurationHelper.getBoolean("hibernate.jta.prefer_user_transaction", configuration.getSettings());
            this.connectionProviderDisablesAutoCommit = ConfigurationHelper.getBoolean("hibernate.connection.provider_disables_autocommit", configuration.getSettings());
            final PhysicalConnectionHandlingMode specifiedHandlingMode = PhysicalConnectionHandlingMode.interpret(configuration.getSettings().get("hibernate.connection.handling_mode"));
            this.connectionHandlingMode = ((specifiedHandlingMode != null) ? specifiedHandlingMode : serviceRegistry.requireService(TransactionCoordinatorBuilder.class).getDefaultConnectionHandlingMode());
            this.jpaCompliance = new MutableJpaComplianceImpl(Collections.emptyMap(), false);
            this.eventManager = new EmptyEventManager();
        }
        
        @Override
        public JdbcSessionContext getJdbcSessionContext() {
            return this;
        }
        
        @Override
        public JdbcConnectionAccess getJdbcConnectionAccess() {
            return this.jdbcConnectionAccess;
        }
        
        @Override
        public TransactionCoordinator getTransactionCoordinator() {
            return this.transactionCoordinator;
        }
        
        @Override
        public void startTransactionBoundary() {
        }
        
        @Override
        public void afterTransactionBegin() {
        }
        
        @Override
        public void beforeTransactionCompletion() {
        }
        
        @Override
        public void afterTransactionCompletion(final boolean successful, final boolean delayed) {
        }
        
        @Override
        public void flushBeforeTransactionCompletion() {
        }
        
        @Override
        public Integer getJdbcBatchSize() {
            return null;
        }
        
        @Override
        public EventManager getEventManager() {
            return this.eventManager;
        }
        
        @Override
        public boolean isScrollableResultSetsEnabled() {
            return false;
        }
        
        @Override
        public boolean isGetGeneratedKeysEnabled() {
            return false;
        }
        
        @Override
        public Integer getFetchSizeOrNull() {
            return null;
        }
        
        @Deprecated
        @Override
        public int getFetchSize() {
            return 0;
        }
        
        @Override
        public boolean doesConnectionProviderDisableAutoCommit() {
            return this.connectionProviderDisablesAutoCommit;
        }
        
        @Override
        public boolean isPreferUserTransaction() {
            return this.preferUserTransaction;
        }
        
        @Override
        public boolean isJtaTrackByThread() {
            return this.jtaTrackByThread;
        }
        
        @Override
        public PhysicalConnectionHandlingMode getPhysicalConnectionHandlingMode() {
            return this.connectionHandlingMode;
        }
        
        @Override
        public StatementInspector getStatementInspector() {
            return null;
        }
        
        @Override
        public JpaCompliance getJpaCompliance() {
            return this.jpaCompliance;
        }
        
        @Override
        public StatisticsImplementor getStatistics() {
            return null;
        }
        
        @Deprecated
        @Override
        public JdbcObserver getObserver() {
            return TemporaryJdbcSessionOwner.EMPTY_JDBC_OBSERVER;
        }
        
        @Override
        public SessionFactoryImplementor getSessionFactory() {
            return null;
        }
        
        @Override
        public ServiceRegistry getServiceRegistry() {
            return this.serviceRegistry;
        }
        
        @Override
        public JdbcServices getJdbcServices() {
            return this.jdbcServices;
        }
        
        @Override
        public BatchBuilder getBatchBuilder() {
            return null;
        }
        
        @Override
        public boolean isActive() {
            return true;
        }
        
        @Override
        public SqlExceptionHelper getSqlExceptionHelper() {
            return this.sqlExceptionHelper;
        }
        
        static {
            EMPTY_JDBC_OBSERVER = EmptyJdbcObserver.INSTANCE;
        }
        
        private static class EmptyJdbcObserver implements JdbcObserver
        {
            public static final EmptyJdbcObserver INSTANCE;
            
            @Override
            public void jdbcConnectionAcquisitionStart() {
            }
            
            @Override
            public void jdbcConnectionAcquisitionEnd(final Connection connection) {
            }
            
            @Override
            public void jdbcConnectionReleaseStart() {
            }
            
            @Override
            public void jdbcConnectionReleaseEnd() {
            }
            
            @Override
            public void jdbcPrepareStatementStart() {
            }
            
            @Override
            public void jdbcPrepareStatementEnd() {
            }
            
            @Override
            public void jdbcExecuteStatementStart() {
            }
            
            @Override
            public void jdbcExecuteStatementEnd() {
            }
            
            @Override
            public void jdbcExecuteBatchStart() {
            }
            
            @Override
            public void jdbcExecuteBatchEnd() {
            }
            
            static {
                INSTANCE = new EmptyJdbcObserver();
            }
        }
    }
}
