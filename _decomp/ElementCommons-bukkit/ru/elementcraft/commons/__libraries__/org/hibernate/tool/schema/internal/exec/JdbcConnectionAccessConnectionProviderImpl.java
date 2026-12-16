// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.internal.exec;

import java.sql.SQLException;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.PersistenceException;
import java.sql.Connection;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.connections.spi.ConnectionProvider;
import ru.elementcraft.commons.__libraries__.org.jboss.logging.Logger;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.connections.spi.JdbcConnectionAccess;

public class JdbcConnectionAccessConnectionProviderImpl implements JdbcConnectionAccess
{
    private static final Logger log;
    private final ConnectionProvider connectionProvider;
    private final Connection jdbcConnection;
    private final boolean wasInitiallyAutoCommit;
    
    public JdbcConnectionAccessConnectionProviderImpl(final ConnectionProvider connectionProvider) {
        this.connectionProvider = connectionProvider;
        try {
            this.jdbcConnection = connectionProvider.getConnection();
        }
        catch (final SQLException e) {
            throw new PersistenceException("Unable to obtain JDBC Connection", e);
        }
        boolean wasInitiallyAutoCommit;
        try {
            wasInitiallyAutoCommit = this.jdbcConnection.getAutoCommit();
            if (!wasInitiallyAutoCommit) {
                try {
                    this.jdbcConnection.setAutoCommit(true);
                }
                catch (final SQLException e2) {
                    throw new PersistenceException(String.format("Could not set provided connection [%s] to auto-commit mode (needed for schema generation)", this.jdbcConnection), e2);
                }
            }
        }
        catch (final SQLException ignore) {
            wasInitiallyAutoCommit = false;
        }
        JdbcConnectionAccessConnectionProviderImpl.log.debugf("wasInitiallyAutoCommit=%s", (Object)wasInitiallyAutoCommit);
        this.wasInitiallyAutoCommit = wasInitiallyAutoCommit;
    }
    
    @Override
    public Connection obtainConnection() throws SQLException {
        return this.jdbcConnection;
    }
    
    @Override
    public void releaseConnection(final Connection connection) throws SQLException {
        if (connection != this.jdbcConnection) {
            throw new PersistenceException(String.format("Connection [%s] passed back to %s was not the one obtained [%s] from it", connection, JdbcConnectionAccessConnectionProviderImpl.class.getName(), this.jdbcConnection));
        }
        if (!this.wasInitiallyAutoCommit) {
            try {
                if (this.jdbcConnection.getAutoCommit()) {
                    this.jdbcConnection.setAutoCommit(false);
                }
            }
            catch (final SQLException e) {
                JdbcConnectionAccessConnectionProviderImpl.log.info("Was unable to reset JDBC connection to no longer be in auto-commit mode");
            }
        }
        this.connectionProvider.closeConnection(this.jdbcConnection);
    }
    
    @Override
    public boolean supportsAggressiveRelease() {
        return false;
    }
    
    static {
        log = Logger.getLogger(JdbcConnectionAccessConnectionProviderImpl.class);
    }
}
