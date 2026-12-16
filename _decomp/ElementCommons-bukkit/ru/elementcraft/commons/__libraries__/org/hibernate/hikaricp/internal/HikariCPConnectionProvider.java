// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.hikaricp.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.service.UnknownUnwrapTypeException;
import javax.sql.DataSource;
import java.sql.DatabaseMetaData;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.connections.internal.DatabaseConnectionInfoImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.StringHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.connections.spi.DatabaseConnectionInfo;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.Dialect;
import java.sql.SQLException;
import java.sql.Connection;
import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.log.ConnectionInfoLogger;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.env.internal.JdbcEnvironmentInitiator;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.com.zaxxer.hikari.HikariDataSource;
import ru.elementcraft.commons.__libraries__.com.zaxxer.hikari.HikariConfig;
import ru.elementcraft.commons.__libraries__.org.hibernate.service.spi.Stoppable;
import ru.elementcraft.commons.__libraries__.org.hibernate.service.spi.Configurable;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.connections.spi.ConnectionProvider;

public class HikariCPConnectionProvider implements ConnectionProvider, Configurable, Stoppable
{
    private static final long serialVersionUID = -9131625057941275711L;
    private boolean isMetadataAccessAllowed;
    private HikariConfig hcfg;
    private HikariDataSource hds;
    
    public HikariCPConnectionProvider() {
        this.isMetadataAccessAllowed = true;
        this.hcfg = null;
        this.hds = null;
    }
    
    @Override
    public void configure(final Map<String, Object> props) throws HibernateException {
        try {
            this.isMetadataAccessAllowed = JdbcEnvironmentInitiator.allowJdbcMetadataAccess(props);
            ConnectionInfoLogger.INSTANCE.configureConnectionPool("HikariCP");
            this.hcfg = HikariConfigurationUtil.loadConfiguration(props);
            this.hds = new HikariDataSource(this.hcfg);
        }
        catch (final Exception e) {
            ConnectionInfoLogger.INSTANCE.unableToInstantiateConnectionPool(e);
            throw new HibernateException(e);
        }
    }
    
    @Override
    public Connection getConnection() throws SQLException {
        return (this.hds != null) ? this.hds.getConnection() : null;
    }
    
    @Override
    public void closeConnection(final Connection connection) throws SQLException {
        connection.close();
    }
    
    @Override
    public boolean supportsAggressiveRelease() {
        return false;
    }
    
    @Override
    public DatabaseConnectionInfo getDatabaseConnectionInfo(final Dialect dialect) {
        return new DatabaseConnectionInfoImpl(this.hcfg.getJdbcUrl(), StringHelper.isBlank(this.hcfg.getDriverClassName()) ? this.extractDriverNameFromMetadata() : this.hcfg.getDriverClassName(), dialect.getVersion(), Boolean.toString(this.hcfg.isAutoCommit()), this.hcfg.getTransactionIsolation(), this.hcfg.getMinimumIdle(), this.hcfg.getMaximumPoolSize());
    }
    
    private String extractDriverNameFromMetadata() {
        if (this.isMetadataAccessAllowed) {
            try (final Connection conn = this.getConnection()) {
                final DatabaseMetaData dbmd = conn.getMetaData();
                return dbmd.getDriverName();
            }
            catch (final SQLException ex) {}
        }
        return null;
    }
    
    @Override
    public boolean isUnwrappableAs(final Class<?> unwrapType) {
        return ConnectionProvider.class.equals(unwrapType) || HikariCPConnectionProvider.class.isAssignableFrom(unwrapType) || DataSource.class.isAssignableFrom(unwrapType);
    }
    
    @Override
    public <T> T unwrap(final Class<T> unwrapType) {
        if (ConnectionProvider.class.equals(unwrapType) || HikariCPConnectionProvider.class.isAssignableFrom(unwrapType)) {
            return (T)this;
        }
        if (DataSource.class.isAssignableFrom(unwrapType)) {
            return (T)this.hds;
        }
        throw new UnknownUnwrapTypeException(unwrapType);
    }
    
    @Override
    public void stop() {
        if (this.hds != null) {
            ConnectionInfoLogger.INSTANCE.cleaningUpConnectionPool("HikariCP");
            this.hds.close();
        }
    }
}
