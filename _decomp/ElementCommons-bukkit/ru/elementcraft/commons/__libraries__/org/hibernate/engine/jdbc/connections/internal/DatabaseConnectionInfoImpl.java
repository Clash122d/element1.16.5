// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.connections.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.NullnessHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.config.ConfigurationHelper;
import java.util.function.Supplier;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.SimpleDatabaseVersion;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.Dialect;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.StringHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.DatabaseVersion;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.connections.spi.DatabaseConnectionInfo;

public class DatabaseConnectionInfoImpl implements DatabaseConnectionInfo
{
    public static final String DEFAULT = "undefined/unknown";
    protected final String jdbcUrl;
    protected final String jdbcDriver;
    protected final DatabaseVersion dialectVersion;
    protected final String autoCommitMode;
    protected final String isolationLevel;
    protected final Integer poolMinSize;
    protected final Integer poolMaxSize;
    
    public DatabaseConnectionInfoImpl(final String jdbcUrl, final String jdbcDriver, final DatabaseVersion dialectVersion, final String autoCommitMode, final String isolationLevel, final Integer poolMinSize, final Integer poolMaxSize) {
        this.jdbcUrl = StringHelper.nullIfEmpty(jdbcUrl);
        this.jdbcDriver = StringHelper.nullIfEmpty(jdbcDriver);
        this.dialectVersion = dialectVersion;
        this.autoCommitMode = StringHelper.nullIfEmpty(autoCommitMode);
        this.isolationLevel = StringHelper.nullIfEmpty(isolationLevel);
        this.poolMinSize = poolMinSize;
        this.poolMaxSize = poolMaxSize;
    }
    
    public DatabaseConnectionInfoImpl(final Map<String, Object> settings, final Dialect dialect) {
        this(determineUrl(settings), determineDriver(settings), dialect.getVersion(), determineAutoCommitMode(settings), determineIsolationLevel(settings), null, determinePoolMaxSize(settings));
    }
    
    public DatabaseConnectionInfoImpl(final Dialect dialect) {
        this(null, null, dialect.getVersion(), null, null, null, null);
    }
    
    @Override
    public String getJdbcUrl() {
        return this.jdbcUrl;
    }
    
    @Override
    public String getJdbcDriver() {
        return this.jdbcDriver;
    }
    
    @Override
    public DatabaseVersion getDialectVersion() {
        return this.dialectVersion;
    }
    
    @Override
    public String getAutoCommitMode() {
        return this.autoCommitMode;
    }
    
    @Override
    public String getIsolationLevel() {
        return this.isolationLevel;
    }
    
    @Override
    public Integer getPoolMinSize() {
        return this.poolMinSize;
    }
    
    @Override
    public Integer getPoolMaxSize() {
        return this.poolMaxSize;
    }
    
    @Override
    public String toInfoString() {
        return "\tDatabase JDBC URL [" + handleEmpty(this.jdbcUrl) + "]\n\tDatabase driver: " + handleEmpty(this.jdbcDriver) + "\n\tDatabase version: " + handleEmpty(this.dialectVersion) + "\n\tAutocommit mode: " + handleEmpty(this.autoCommitMode) + "\n\tIsolation level: " + handleEmpty(this.isolationLevel) + "\n\tMinimum pool size: " + handleEmpty(this.poolMinSize) + "\n\tMaximum pool size: " + handleEmpty(this.poolMaxSize);
    }
    
    private static String handleEmpty(final String value) {
        return StringHelper.isNotEmpty(value) ? value : "undefined/unknown";
    }
    
    private static String handleEmpty(final DatabaseVersion dialectVersion) {
        return (dialectVersion != null) ? dialectVersion.toString() : SimpleDatabaseVersion.ZERO_VERSION.toString();
    }
    
    private static String handleEmpty(final Integer value) {
        return (value != null) ? value.toString() : "undefined/unknown";
    }
    
    private static String determineUrl(final Map<String, Object> settings) {
        return NullnessHelper.coalesceSuppliedValues(() -> ConfigurationHelper.getString("ru.elementcraft.commons.__libraries__.jakarta.persistence.jdbc.url", settings), () -> ConfigurationHelper.getString("hibernate.connection.url", settings), () -> ConfigurationHelper.getString("javax.persistence.jdbc.url", settings));
    }
    
    private static String determineDriver(final Map<String, Object> settings) {
        return NullnessHelper.coalesceSuppliedValues(() -> ConfigurationHelper.getString("ru.elementcraft.commons.__libraries__.jakarta.persistence.jdbc.driver", settings), () -> ConfigurationHelper.getString("hibernate.connection.driver_class", settings), () -> ConfigurationHelper.getString("javax.persistence.jdbc.driver", settings));
    }
    
    private static String determineAutoCommitMode(final Map<String, Object> settings) {
        return ConfigurationHelper.getString("hibernate.connection.autocommit", settings);
    }
    
    private static String determineIsolationLevel(final Map<String, Object> settings) {
        return ConnectionProviderInitiator.toIsolationNiceName(ConnectionProviderInitiator.interpretIsolation(settings.get("hibernate.connection.isolation")));
    }
    
    private static Integer determinePoolMaxSize(final Map<String, Object> settings) {
        return ConfigurationHelper.getInteger("hibernate.connection.pool_size", settings);
    }
}
