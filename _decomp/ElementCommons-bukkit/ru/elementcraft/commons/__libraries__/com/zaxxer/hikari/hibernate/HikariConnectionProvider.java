// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.zaxxer.hikari.hibernate;

import org.slf4j.LoggerFactory;
import ru.elementcraft.commons.__libraries__.org.hibernate.service.UnknownUnwrapTypeException;
import javax.sql.DataSource;
import java.sql.SQLException;
import java.sql.Connection;
import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.hibernate.Version;
import ru.elementcraft.commons.__libraries__.com.zaxxer.hikari.HikariDataSource;
import ru.elementcraft.commons.__libraries__.com.zaxxer.hikari.HikariConfig;
import org.slf4j.Logger;
import ru.elementcraft.commons.__libraries__.org.hibernate.service.spi.Stoppable;
import ru.elementcraft.commons.__libraries__.org.hibernate.service.spi.Configurable;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.connections.spi.ConnectionProvider;

public class HikariConnectionProvider implements ConnectionProvider, Configurable, Stoppable
{
    private static final long serialVersionUID = -9131625057941275711L;
    private static final Logger LOGGER;
    private HikariConfig hcfg;
    private HikariDataSource hds;
    
    public HikariConnectionProvider() {
        this.hcfg = null;
        this.hds = null;
        if (Version.getVersionString().substring(0, 5).compareTo("4.3.6") >= 1) {
            HikariConnectionProvider.LOGGER.warn("ru.elementcraft.commons.__libraries__.com.zaxxer.hikari.hibernate.HikariConnectionProvider has been deprecated for versions of Hibernate 4.3.6 and newer.  Please switch to org.hibernate.hikaricp.internal.HikariCPConnectionProvider.");
        }
    }
    
    @Override
    public void configure(final Map props) throws HibernateException {
        try {
            HikariConnectionProvider.LOGGER.debug("Configuring HikariCP");
            this.hcfg = HikariConfigurationUtil.loadConfiguration(props);
            this.hds = new HikariDataSource(this.hcfg);
        }
        catch (final Exception e) {
            throw new HibernateException(e);
        }
        HikariConnectionProvider.LOGGER.debug("HikariCP Configured");
    }
    
    @Override
    public Connection getConnection() throws SQLException {
        Connection conn = null;
        if (this.hds != null) {
            conn = this.hds.getConnection();
        }
        return conn;
    }
    
    @Override
    public void closeConnection(final Connection conn) throws SQLException {
        conn.close();
    }
    
    @Override
    public boolean supportsAggressiveRelease() {
        return false;
    }
    
    @Override
    public boolean isUnwrappableAs(final Class unwrapType) {
        return ConnectionProvider.class.equals(unwrapType) || HikariConnectionProvider.class.isAssignableFrom(unwrapType);
    }
    
    @Override
    public <T> T unwrap(final Class<T> unwrapType) {
        if (ConnectionProvider.class.equals(unwrapType) || HikariConnectionProvider.class.isAssignableFrom(unwrapType)) {
            return (T)this;
        }
        if (DataSource.class.isAssignableFrom(unwrapType)) {
            return (T)this.hds;
        }
        throw new UnknownUnwrapTypeException(unwrapType);
    }
    
    @Override
    public void stop() {
        this.hds.close();
    }
    
    static {
        LOGGER = LoggerFactory.getLogger((Class)HikariConnectionProvider.class);
    }
}
