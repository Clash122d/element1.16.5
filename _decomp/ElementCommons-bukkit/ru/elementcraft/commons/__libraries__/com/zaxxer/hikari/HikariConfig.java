// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.zaxxer.hikari;

import org.slf4j.LoggerFactory;
import javax.naming.NamingException;
import javax.naming.InitialContext;
import java.security.AccessControlException;
import java.util.concurrent.ThreadLocalRandom;
import java.io.FileNotFoundException;
import java.io.FileInputStream;
import java.io.File;
import java.io.InputStream;
import java.io.IOException;
import java.util.Iterator;
import java.util.Collection;
import java.util.TreeSet;
import java.util.concurrent.TimeUnit;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import com.codahale.metrics.health.HealthCheckRegistry;
import ru.elementcraft.commons.__libraries__.com.zaxxer.hikari.util.UtilityElf;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.com.zaxxer.hikari.util.PropertyElf;
import ru.elementcraft.commons.__libraries__.com.zaxxer.hikari.metrics.MetricsTrackerFactory;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ThreadFactory;
import java.util.Properties;
import javax.sql.DataSource;
import ru.elementcraft.commons.__libraries__.com.zaxxer.hikari.util.Credentials;
import java.util.concurrent.atomic.AtomicReference;
import org.slf4j.Logger;

public class HikariConfig implements HikariConfigMXBean
{
    private static final Logger LOGGER;
    private static final char[] ID_CHARACTERS;
    private static final long CONNECTION_TIMEOUT;
    private static final long VALIDATION_TIMEOUT;
    private static final long SOFT_TIMEOUT_FLOOR;
    private static final long IDLE_TIMEOUT;
    private static final long MAX_LIFETIME;
    private static final long DEFAULT_KEEPALIVE_TIME;
    private static final int DEFAULT_POOL_SIZE = 10;
    private static boolean unitTest;
    private volatile String catalog;
    private volatile long connectionTimeout;
    private volatile long validationTimeout;
    private volatile long idleTimeout;
    private volatile long leakDetectionThreshold;
    private volatile long maxLifetime;
    private volatile int maxPoolSize;
    private volatile int minIdle;
    private final AtomicReference<Credentials> credentials;
    private long initializationFailTimeout;
    private String connectionInitSql;
    private String connectionTestQuery;
    private String dataSourceClassName;
    private String dataSourceJndiName;
    private String driverClassName;
    private String exceptionOverrideClassName;
    private SQLExceptionOverride exceptionOverride;
    private String jdbcUrl;
    private String poolName;
    private String schema;
    private String transactionIsolationName;
    private boolean isAutoCommit;
    private boolean isReadOnly;
    private boolean isIsolateInternalQueries;
    private boolean isRegisterMbeans;
    private boolean isAllowPoolSuspension;
    private DataSource dataSource;
    private Properties dataSourceProperties;
    private ThreadFactory threadFactory;
    private ScheduledExecutorService scheduledExecutor;
    private MetricsTrackerFactory metricsTrackerFactory;
    private Object metricRegistry;
    private Object healthCheckRegistry;
    private Properties healthCheckProperties;
    private long keepaliveTime;
    private volatile boolean sealed;
    
    public HikariConfig() {
        this.credentials = new AtomicReference<Credentials>(Credentials.of(null, null));
        this.dataSourceProperties = new Properties();
        this.healthCheckProperties = new Properties();
        this.minIdle = -1;
        this.maxPoolSize = -1;
        this.maxLifetime = HikariConfig.MAX_LIFETIME;
        this.connectionTimeout = HikariConfig.CONNECTION_TIMEOUT;
        this.validationTimeout = HikariConfig.VALIDATION_TIMEOUT;
        this.idleTimeout = HikariConfig.IDLE_TIMEOUT;
        this.initializationFailTimeout = 1L;
        this.isAutoCommit = true;
        this.keepaliveTime = HikariConfig.DEFAULT_KEEPALIVE_TIME;
        final String systemProp = System.getProperty("hikaricp.configurationFile");
        if (systemProp != null) {
            this.loadProperties(systemProp);
        }
    }
    
    public HikariConfig(final Properties properties) {
        this();
        PropertyElf.setTargetFromProperties(this, properties);
    }
    
    public HikariConfig(final String propertyFileName) {
        this();
        this.loadProperties(propertyFileName);
    }
    
    @Override
    public String getCatalog() {
        return this.catalog;
    }
    
    @Override
    public void setCatalog(final String catalog) {
        this.catalog = catalog;
    }
    
    @Override
    public long getConnectionTimeout() {
        return this.connectionTimeout;
    }
    
    @Override
    public void setConnectionTimeout(final long connectionTimeoutMs) {
        if (connectionTimeoutMs == 0L) {
            this.connectionTimeout = 2147483647L;
        }
        else {
            if (connectionTimeoutMs < HikariConfig.SOFT_TIMEOUT_FLOOR) {
                throw new IllegalArgumentException("connectionTimeout cannot be less than " + HikariConfig.SOFT_TIMEOUT_FLOOR + "ms");
            }
            this.connectionTimeout = connectionTimeoutMs;
        }
    }
    
    @Override
    public long getIdleTimeout() {
        return this.idleTimeout;
    }
    
    @Override
    public void setIdleTimeout(final long idleTimeoutMs) {
        if (idleTimeoutMs < 0L) {
            throw new IllegalArgumentException("idleTimeout cannot be negative");
        }
        this.idleTimeout = idleTimeoutMs;
    }
    
    @Override
    public long getLeakDetectionThreshold() {
        return this.leakDetectionThreshold;
    }
    
    @Override
    public void setLeakDetectionThreshold(final long leakDetectionThresholdMs) {
        this.leakDetectionThreshold = leakDetectionThresholdMs;
    }
    
    @Override
    public long getMaxLifetime() {
        return this.maxLifetime;
    }
    
    @Override
    public void setMaxLifetime(final long maxLifetimeMs) {
        this.maxLifetime = maxLifetimeMs;
    }
    
    @Override
    public int getMaximumPoolSize() {
        return this.maxPoolSize;
    }
    
    @Override
    public void setMaximumPoolSize(final int maxPoolSize) {
        if (maxPoolSize < 1) {
            throw new IllegalArgumentException("maxPoolSize cannot be less than 1");
        }
        this.maxPoolSize = maxPoolSize;
    }
    
    @Override
    public int getMinimumIdle() {
        return this.minIdle;
    }
    
    @Override
    public void setMinimumIdle(final int minIdle) {
        if (minIdle < 0) {
            throw new IllegalArgumentException("minimumIdle cannot be negative");
        }
        this.minIdle = minIdle;
    }
    
    public String getPassword() {
        return this.credentials.get().getPassword();
    }
    
    @Override
    public void setPassword(final String password) {
        this.credentials.updateAndGet(current -> Credentials.of(current.getUsername(), password));
    }
    
    public String getUsername() {
        return this.credentials.get().getUsername();
    }
    
    @Override
    public void setUsername(final String username) {
        this.credentials.updateAndGet(current -> Credentials.of(username, current.getPassword()));
    }
    
    @Override
    public void setCredentials(final Credentials credentials) {
        this.credentials.set(credentials);
    }
    
    public Credentials getCredentials() {
        return this.credentials.get();
    }
    
    @Override
    public long getValidationTimeout() {
        return this.validationTimeout;
    }
    
    @Override
    public void setValidationTimeout(final long validationTimeoutMs) {
        if (validationTimeoutMs < HikariConfig.SOFT_TIMEOUT_FLOOR) {
            throw new IllegalArgumentException("validationTimeout cannot be less than " + HikariConfig.SOFT_TIMEOUT_FLOOR + "ms");
        }
        this.validationTimeout = validationTimeoutMs;
    }
    
    public String getConnectionTestQuery() {
        return this.connectionTestQuery;
    }
    
    public void setConnectionTestQuery(final String connectionTestQuery) {
        this.checkIfSealed();
        this.connectionTestQuery = connectionTestQuery;
    }
    
    public String getConnectionInitSql() {
        return this.connectionInitSql;
    }
    
    public void setConnectionInitSql(final String connectionInitSql) {
        this.checkIfSealed();
        this.connectionInitSql = connectionInitSql;
    }
    
    public DataSource getDataSource() {
        return this.dataSource;
    }
    
    public void setDataSource(final DataSource dataSource) {
        this.checkIfSealed();
        this.dataSource = dataSource;
    }
    
    public String getDataSourceClassName() {
        return this.dataSourceClassName;
    }
    
    public void setDataSourceClassName(final String className) {
        this.checkIfSealed();
        this.dataSourceClassName = className;
    }
    
    public void addDataSourceProperty(final String propertyName, final Object value) {
        this.checkIfSealed();
        this.dataSourceProperties.put(propertyName, value);
    }
    
    public String getDataSourceJNDI() {
        return this.dataSourceJndiName;
    }
    
    public void setDataSourceJNDI(final String jndiDataSource) {
        this.checkIfSealed();
        this.dataSourceJndiName = jndiDataSource;
    }
    
    public Properties getDataSourceProperties() {
        return this.dataSourceProperties;
    }
    
    public void setDataSourceProperties(final Properties dsProperties) {
        this.checkIfSealed();
        this.dataSourceProperties.putAll(dsProperties);
    }
    
    public String getDriverClassName() {
        return this.driverClassName;
    }
    
    public void setDriverClassName(final String driverClassName) {
        this.checkIfSealed();
        Class<?> driverClass = this.attemptFromContextLoader(driverClassName);
        try {
            if (driverClass == null) {
                driverClass = this.getClass().getClassLoader().loadClass(driverClassName);
                HikariConfig.LOGGER.debug("Driver class {} found in the HikariConfig class classloader {}", (Object)driverClassName, (Object)this.getClass().getClassLoader());
            }
        }
        catch (final ClassNotFoundException e) {
            HikariConfig.LOGGER.error("Failed to load driver class {} from HikariConfig class classloader {}", (Object)driverClassName, (Object)this.getClass().getClassLoader());
        }
        if (driverClass == null) {
            throw new RuntimeException("Failed to load driver class " + driverClassName + " in either of HikariConfig class loader or Thread context classloader");
        }
        try {
            driverClass.getConstructor((Class<?>[])new Class[0]).newInstance(new Object[0]);
            this.driverClassName = driverClassName;
        }
        catch (final Exception e2) {
            throw new RuntimeException("Failed to instantiate class " + driverClassName, (Throwable)e2);
        }
    }
    
    public String getJdbcUrl() {
        return this.jdbcUrl;
    }
    
    public void setJdbcUrl(final String jdbcUrl) {
        this.checkIfSealed();
        this.jdbcUrl = jdbcUrl;
    }
    
    public boolean isAutoCommit() {
        return this.isAutoCommit;
    }
    
    public void setAutoCommit(final boolean isAutoCommit) {
        this.checkIfSealed();
        this.isAutoCommit = isAutoCommit;
    }
    
    public boolean isAllowPoolSuspension() {
        return this.isAllowPoolSuspension;
    }
    
    public void setAllowPoolSuspension(final boolean isAllowPoolSuspension) {
        this.checkIfSealed();
        this.isAllowPoolSuspension = isAllowPoolSuspension;
    }
    
    public long getInitializationFailTimeout() {
        return this.initializationFailTimeout;
    }
    
    public void setInitializationFailTimeout(final long initializationFailTimeout) {
        this.checkIfSealed();
        this.initializationFailTimeout = initializationFailTimeout;
    }
    
    public boolean isIsolateInternalQueries() {
        return this.isIsolateInternalQueries;
    }
    
    public void setIsolateInternalQueries(final boolean isolate) {
        this.checkIfSealed();
        this.isIsolateInternalQueries = isolate;
    }
    
    public MetricsTrackerFactory getMetricsTrackerFactory() {
        return this.metricsTrackerFactory;
    }
    
    public void setMetricsTrackerFactory(final MetricsTrackerFactory metricsTrackerFactory) {
        if (this.metricRegistry != null) {
            throw new IllegalStateException("cannot use setMetricsTrackerFactory() and setMetricRegistry() together");
        }
        this.metricsTrackerFactory = metricsTrackerFactory;
    }
    
    public Object getMetricRegistry() {
        return this.metricRegistry;
    }
    
    public void setMetricRegistry(Object metricRegistry) {
        if (this.metricsTrackerFactory != null) {
            throw new IllegalStateException("cannot use setMetricRegistry() and setMetricsTrackerFactory() together");
        }
        if (metricRegistry != null) {
            metricRegistry = this.getObjectOrPerformJndiLookup(metricRegistry);
            if (!UtilityElf.safeIsAssignableFrom(metricRegistry, "com.codahale.metrics.MetricRegistry") && !UtilityElf.safeIsAssignableFrom(metricRegistry, "io.dropwizard.metrics5.MetricRegistry") && !UtilityElf.safeIsAssignableFrom(metricRegistry, "io.micrometer.core.instrument.MeterRegistry")) {
                throw new IllegalArgumentException("Class must be instance of com.codahale.metrics.MetricRegistry, io.dropwizard.metrics5.MetricRegistry, or io.micrometer.core.instrument.MeterRegistry");
            }
        }
        this.metricRegistry = metricRegistry;
    }
    
    public Object getHealthCheckRegistry() {
        return this.healthCheckRegistry;
    }
    
    public void setHealthCheckRegistry(Object healthCheckRegistry) {
        this.checkIfSealed();
        if (healthCheckRegistry != null) {
            healthCheckRegistry = this.getObjectOrPerformJndiLookup(healthCheckRegistry);
            if (!(healthCheckRegistry instanceof HealthCheckRegistry)) {
                throw new IllegalArgumentException("Class must be an instance of com.codahale.metrics.health.HealthCheckRegistry");
            }
        }
        this.healthCheckRegistry = healthCheckRegistry;
    }
    
    public Properties getHealthCheckProperties() {
        return this.healthCheckProperties;
    }
    
    public void setHealthCheckProperties(final Properties healthCheckProperties) {
        this.checkIfSealed();
        this.healthCheckProperties.putAll(healthCheckProperties);
    }
    
    public void addHealthCheckProperty(final String key, final String value) {
        this.checkIfSealed();
        this.healthCheckProperties.setProperty(key, value);
    }
    
    public long getKeepaliveTime() {
        return this.keepaliveTime;
    }
    
    public void setKeepaliveTime(final long keepaliveTimeMs) {
        this.keepaliveTime = keepaliveTimeMs;
    }
    
    public boolean isReadOnly() {
        return this.isReadOnly;
    }
    
    public void setReadOnly(final boolean readOnly) {
        this.checkIfSealed();
        this.isReadOnly = readOnly;
    }
    
    public boolean isRegisterMbeans() {
        return this.isRegisterMbeans;
    }
    
    public void setRegisterMbeans(final boolean register) {
        this.checkIfSealed();
        this.isRegisterMbeans = register;
    }
    
    @Override
    public String getPoolName() {
        return this.poolName;
    }
    
    public void setPoolName(final String poolName) {
        this.checkIfSealed();
        this.poolName = poolName;
    }
    
    public ScheduledExecutorService getScheduledExecutor() {
        return this.scheduledExecutor;
    }
    
    public void setScheduledExecutor(final ScheduledExecutorService executor) {
        this.checkIfSealed();
        this.scheduledExecutor = executor;
    }
    
    public String getTransactionIsolation() {
        return this.transactionIsolationName;
    }
    
    public String getSchema() {
        return this.schema;
    }
    
    public void setSchema(final String schema) {
        this.checkIfSealed();
        this.schema = schema;
    }
    
    public String getExceptionOverrideClassName() {
        return this.exceptionOverrideClassName;
    }
    
    public void setExceptionOverrideClassName(final String exceptionOverrideClassName) {
        this.checkIfSealed();
        Class<?> overrideClass = this.attemptFromContextLoader(exceptionOverrideClassName);
        try {
            if (overrideClass == null) {
                overrideClass = this.getClass().getClassLoader().loadClass(exceptionOverrideClassName);
                HikariConfig.LOGGER.debug("SQLExceptionOverride class {} found in the HikariConfig class classloader {}", (Object)exceptionOverrideClassName, (Object)this.getClass().getClassLoader());
            }
        }
        catch (final ClassNotFoundException e) {
            HikariConfig.LOGGER.error("Failed to load SQLExceptionOverride class {} from HikariConfig class classloader {}", (Object)exceptionOverrideClassName, (Object)this.getClass().getClassLoader());
        }
        if (overrideClass == null) {
            throw new RuntimeException("Failed to load SQLExceptionOverride class " + exceptionOverrideClassName + " in either of HikariConfig class loader or Thread context classloader");
        }
        if (!SQLExceptionOverride.class.isAssignableFrom(overrideClass)) {
            throw new RuntimeException("Loaded SQLExceptionOverride class " + exceptionOverrideClassName + " does not implement " + SQLExceptionOverride.class.getName());
        }
        try {
            this.exceptionOverride = (SQLExceptionOverride)overrideClass.getConstructor((Class<?>[])new Class[0]).newInstance(new Object[0]);
            this.exceptionOverrideClassName = exceptionOverrideClassName;
        }
        catch (final Exception e2) {
            throw new RuntimeException("Failed to instantiate class " + exceptionOverrideClassName, (Throwable)e2);
        }
    }
    
    public SQLExceptionOverride getExceptionOverride() {
        return this.exceptionOverride;
    }
    
    public void setExceptionOverride(final SQLExceptionOverride exceptionOverride) {
        this.checkIfSealed();
        this.exceptionOverride = exceptionOverride;
    }
    
    public void setTransactionIsolation(final String isolationLevel) {
        this.checkIfSealed();
        this.transactionIsolationName = isolationLevel;
    }
    
    public ThreadFactory getThreadFactory() {
        return this.threadFactory;
    }
    
    public void setThreadFactory(final ThreadFactory threadFactory) {
        this.checkIfSealed();
        this.threadFactory = threadFactory;
    }
    
    void seal() {
        this.sealed = true;
    }
    
    public void copyStateTo(final HikariConfig other) {
        for (final Field field : HikariConfig.class.getDeclaredFields()) {
            try {
                if (!Modifier.isFinal(field.getModifiers())) {
                    field.setAccessible(true);
                    field.set(other, field.get(this));
                }
                else if (field.getType().isAssignableFrom(AtomicReference.class)) {
                    ((AtomicReference)field.get(other)).set(((AtomicReference)field.get(this)).get());
                }
            }
            catch (final Exception e) {
                throw new RuntimeException("Failed to copy HikariConfig state: " + e.getMessage(), (Throwable)e);
            }
        }
        other.sealed = false;
    }
    
    private Class<?> attemptFromContextLoader(final String className) {
        final ClassLoader threadContextClassLoader = Thread.currentThread().getContextClassLoader();
        if (threadContextClassLoader != null) {
            try {
                final Class<?> driverClass = threadContextClassLoader.loadClass(className);
                HikariConfig.LOGGER.debug("Class {} found in Thread context class loader {}", (Object)className, (Object)threadContextClassLoader);
                return driverClass;
            }
            catch (final ClassNotFoundException e) {
                HikariConfig.LOGGER.debug("Class {} not found in Thread context class loader {}, trying classloader {}", new Object[] { this.driverClassName, threadContextClassLoader, this.getClass().getClassLoader() });
            }
        }
        return null;
    }
    
    public void validate() {
        if (this.poolName == null) {
            this.poolName = this.generatePoolName();
        }
        else if (this.isRegisterMbeans && this.poolName.contains(":")) {
            throw new IllegalArgumentException("poolName cannot contain ':' when used with JMX");
        }
        this.catalog = UtilityElf.getNullIfEmpty(this.catalog);
        this.connectionInitSql = UtilityElf.getNullIfEmpty(this.connectionInitSql);
        this.connectionTestQuery = UtilityElf.getNullIfEmpty(this.connectionTestQuery);
        this.transactionIsolationName = UtilityElf.getNullIfEmpty(this.transactionIsolationName);
        this.dataSourceClassName = UtilityElf.getNullIfEmpty(this.dataSourceClassName);
        this.dataSourceJndiName = UtilityElf.getNullIfEmpty(this.dataSourceJndiName);
        this.driverClassName = UtilityElf.getNullIfEmpty(this.driverClassName);
        this.jdbcUrl = UtilityElf.getNullIfEmpty(this.jdbcUrl);
        if (this.dataSource != null) {
            if (this.dataSourceClassName != null) {
                HikariConfig.LOGGER.warn("{} - using dataSource and ignoring dataSourceClassName.", (Object)this.poolName);
            }
        }
        else if (this.dataSourceClassName != null) {
            if (this.driverClassName != null) {
                HikariConfig.LOGGER.error("{} - cannot use driverClassName and dataSourceClassName together.", (Object)this.poolName);
                throw new IllegalStateException("cannot use driverClassName and dataSourceClassName together.");
            }
            if (this.jdbcUrl != null) {
                HikariConfig.LOGGER.warn("{} - using dataSourceClassName and ignoring jdbcUrl.", (Object)this.poolName);
            }
        }
        else if (this.jdbcUrl == null) {
            if (this.dataSourceJndiName == null) {
                if (this.driverClassName != null) {
                    HikariConfig.LOGGER.error("{} - jdbcUrl is required with driverClassName.", (Object)this.poolName);
                    throw new IllegalArgumentException("jdbcUrl is required with driverClassName.");
                }
                HikariConfig.LOGGER.error("{} - dataSource or dataSourceClassName or jdbcUrl is required.", (Object)this.poolName);
                throw new IllegalArgumentException("dataSource or dataSourceClassName or jdbcUrl is required.");
            }
        }
        this.validateNumerics();
        if (HikariConfig.LOGGER.isDebugEnabled() || HikariConfig.unitTest) {
            this.logConfiguration();
        }
    }
    
    private void validateNumerics() {
        if (this.maxLifetime != 0L && this.maxLifetime < TimeUnit.SECONDS.toMillis(30L)) {
            HikariConfig.LOGGER.warn("{} - maxLifetime is less than 30000ms, setting to default {}ms.", (Object)this.poolName, (Object)HikariConfig.MAX_LIFETIME);
            this.maxLifetime = HikariConfig.MAX_LIFETIME;
        }
        if (this.keepaliveTime != 0L && this.keepaliveTime < TimeUnit.SECONDS.toMillis(30L)) {
            HikariConfig.LOGGER.warn("{} - keepaliveTime is less than 30000ms, disabling it.", (Object)this.poolName);
            this.keepaliveTime = 0L;
        }
        if (this.keepaliveTime != 0L && this.maxLifetime != 0L && this.keepaliveTime >= this.maxLifetime) {
            HikariConfig.LOGGER.warn("{} - keepaliveTime is greater than or equal to maxLifetime, disabling it.", (Object)this.poolName);
            this.keepaliveTime = 0L;
        }
        if (this.leakDetectionThreshold > 0L && !HikariConfig.unitTest && (this.leakDetectionThreshold < TimeUnit.SECONDS.toMillis(2L) || (this.leakDetectionThreshold > this.maxLifetime && this.maxLifetime > 0L))) {
            HikariConfig.LOGGER.warn("{} - leakDetectionThreshold is less than 2000ms or more than maxLifetime, disabling it.", (Object)this.poolName);
            this.leakDetectionThreshold = 0L;
        }
        if (this.connectionTimeout < HikariConfig.SOFT_TIMEOUT_FLOOR) {
            HikariConfig.LOGGER.warn("{} - connectionTimeout is less than {}ms, setting to {}ms.", new Object[] { this.poolName, HikariConfig.SOFT_TIMEOUT_FLOOR, HikariConfig.CONNECTION_TIMEOUT });
            this.connectionTimeout = HikariConfig.CONNECTION_TIMEOUT;
        }
        if (this.validationTimeout < HikariConfig.SOFT_TIMEOUT_FLOOR) {
            HikariConfig.LOGGER.warn("{} - validationTimeout is less than {}ms, setting to {}ms.", new Object[] { this.poolName, HikariConfig.SOFT_TIMEOUT_FLOOR, HikariConfig.VALIDATION_TIMEOUT });
            this.validationTimeout = HikariConfig.VALIDATION_TIMEOUT;
        }
        if (this.maxPoolSize < 1) {
            this.maxPoolSize = 10;
        }
        if (this.minIdle < 0 || this.minIdle > this.maxPoolSize) {
            this.minIdle = this.maxPoolSize;
        }
        if (this.idleTimeout + TimeUnit.SECONDS.toMillis(1L) > this.maxLifetime && this.maxLifetime > 0L && this.minIdle < this.maxPoolSize) {
            HikariConfig.LOGGER.warn("{} - idleTimeout is close to or more than maxLifetime, disabling it.", (Object)this.poolName);
            this.idleTimeout = 0L;
        }
        else if (this.idleTimeout != 0L && this.idleTimeout < TimeUnit.SECONDS.toMillis(10L) && this.minIdle < this.maxPoolSize) {
            HikariConfig.LOGGER.warn("{} - idleTimeout is less than 10000ms, setting to default {}ms.", (Object)this.poolName, (Object)HikariConfig.IDLE_TIMEOUT);
            this.idleTimeout = HikariConfig.IDLE_TIMEOUT;
        }
        else if (this.idleTimeout != HikariConfig.IDLE_TIMEOUT && this.idleTimeout != 0L && this.minIdle == this.maxPoolSize) {
            HikariConfig.LOGGER.warn("{} - idleTimeout has been set but has no effect because the pool is operating as a fixed size pool.", (Object)this.poolName);
        }
    }
    
    private void checkIfSealed() {
        if (this.sealed) {
            throw new IllegalStateException("The configuration of the pool is sealed once started. Use HikariConfigMXBean for runtime changes.");
        }
    }
    
    private void logConfiguration() {
        HikariConfig.LOGGER.debug("{} - configuration:", (Object)this.poolName);
        final TreeSet<String> propertyNames = new TreeSet<String>(PropertyElf.getPropertyNames(HikariConfig.class));
        for (String prop : propertyNames) {
            try {
                Object value = PropertyElf.getProperty(prop, this);
                if ("dataSourceProperties".equals(prop)) {
                    final Properties dsProps = PropertyElf.copyProperties(this.dataSourceProperties);
                    dsProps.setProperty("password", "<masked>");
                    value = dsProps;
                }
                if ("initializationFailTimeout".equals(prop) && this.initializationFailTimeout == Long.MAX_VALUE) {
                    value = "infinite";
                }
                else if ("transactionIsolation".equals(prop) && this.transactionIsolationName == null) {
                    value = "default";
                }
                else if (prop.matches("scheduledExecutorService|threadFactory") && value == null) {
                    value = "internal";
                }
                else if (prop.contains("jdbcUrl") && value instanceof String) {
                    value = UtilityElf.maskPasswordInJdbcUrl((String)value);
                }
                else if (prop.contains("password")) {
                    value = "<masked>";
                }
                else if (value instanceof String) {
                    value = "\"" + value;
                }
                else if (value == null) {
                    value = "none";
                }
                HikariConfig.LOGGER.debug("{}{}", (Object)(prop + "................................................").substring(0, 32), value);
            }
            catch (final Exception ex) {}
        }
    }
    
    private void loadProperties(final String propertyFileName) {
        try (final InputStream is = this.openPropertiesInputStream(propertyFileName)) {
            if (is == null) {
                throw new IllegalArgumentException("Cannot find property file: " + propertyFileName);
            }
            final Properties props = new Properties();
            props.load(is);
            PropertyElf.setTargetFromProperties(this, props);
        }
        catch (final IOException io) {
            throw new RuntimeException("Failed to read property file", io);
        }
    }
    
    private InputStream openPropertiesInputStream(final String propertyFileName) throws FileNotFoundException {
        final File propFile = new File(propertyFileName);
        if (propFile.isFile()) {
            return new FileInputStream(propFile);
        }
        InputStream propertiesInputStream = this.getClass().getResourceAsStream(propertyFileName);
        if (propertiesInputStream == null) {
            propertiesInputStream = this.getClass().getClassLoader().getResourceAsStream(propertyFileName);
        }
        return propertiesInputStream;
    }
    
    private String generatePoolName() {
        final String prefix = "HikariPool-";
        try {
            synchronized (System.getProperties()) {
                final String next = String.valueOf(Integer.getInteger("ru.elementcraft.commons.__libraries__.com.zaxxer.hikari.pool_number", 0) + 1);
                System.setProperty("ru.elementcraft.commons.__libraries__.com.zaxxer.hikari.pool_number", next);
                return "HikariPool-" + next;
            }
        }
        catch (final AccessControlException e) {
            final ThreadLocalRandom random = ThreadLocalRandom.current();
            final StringBuilder buf = new StringBuilder("HikariPool-");
            for (int i = 0; i < 4; ++i) {
                buf.append(HikariConfig.ID_CHARACTERS[random.nextInt(62)]);
            }
            HikariConfig.LOGGER.info("assigned random pool name '{}' (security manager prevented access to system properties)", (Object)buf);
            return buf.toString();
        }
    }
    
    private Object getObjectOrPerformJndiLookup(final Object object) {
        if (object instanceof String) {
            try {
                final InitialContext initCtx = new InitialContext();
                return initCtx.lookup((String)object);
            }
            catch (final NamingException e) {
                throw new IllegalArgumentException(e);
            }
        }
        return object;
    }
    
    static {
        LOGGER = LoggerFactory.getLogger((Class)HikariConfig.class);
        ID_CHARACTERS = "0123456789abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ".toCharArray();
        CONNECTION_TIMEOUT = TimeUnit.SECONDS.toMillis(30L);
        VALIDATION_TIMEOUT = TimeUnit.SECONDS.toMillis(5L);
        SOFT_TIMEOUT_FLOOR = Long.getLong("ru.elementcraft.commons.__libraries__.com.zaxxer.hikari.timeoutMs.floor", 250L);
        IDLE_TIMEOUT = TimeUnit.MINUTES.toMillis(10L);
        MAX_LIFETIME = TimeUnit.MINUTES.toMillis(30L);
        DEFAULT_KEEPALIVE_TIME = TimeUnit.MINUTES.toMillis(2L);
        HikariConfig.unitTest = false;
    }
}
