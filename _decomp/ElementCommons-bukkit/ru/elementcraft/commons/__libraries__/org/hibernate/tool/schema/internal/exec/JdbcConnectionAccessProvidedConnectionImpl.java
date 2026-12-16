// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.internal.exec;

import java.sql.SQLException;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.PersistenceException;
import java.sql.Connection;
import ru.elementcraft.commons.__libraries__.org.jboss.logging.Logger;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.connections.spi.JdbcConnectionAccess;

public class JdbcConnectionAccessProvidedConnectionImpl implements JdbcConnectionAccess
{
    private static final Logger log;
    private final Connection jdbcConnection;
    private final boolean wasInitiallyAutoCommit;
    
    public JdbcConnectionAccessProvidedConnectionImpl(final Connection jdbcConnection) {
        this.jdbcConnection = jdbcConnection;
        boolean wasInitiallyAutoCommit;
        try {
            wasInitiallyAutoCommit = jdbcConnection.getAutoCommit();
            if (!wasInitiallyAutoCommit) {
                try {
                    jdbcConnection.setAutoCommit(true);
                }
                catch (final SQLException e) {
                    throw new PersistenceException(String.format("Could not set provided connection [%s] to auto-commit mode (needed for schema generation)", jdbcConnection), e);
                }
            }
        }
        catch (final SQLException ignore) {
            wasInitiallyAutoCommit = false;
        }
        JdbcConnectionAccessProvidedConnectionImpl.log.debugf("wasInitiallyAutoCommit=%s", (Object)wasInitiallyAutoCommit);
        this.wasInitiallyAutoCommit = wasInitiallyAutoCommit;
    }
    
    @Override
    public Connection obtainConnection() throws SQLException {
        return this.jdbcConnection;
    }
    
    @Override
    public void releaseConnection(final Connection connection) throws SQLException {
        if (!this.wasInitiallyAutoCommit) {
            try {
                if (this.jdbcConnection.getAutoCommit()) {
                    this.jdbcConnection.setAutoCommit(false);
                }
            }
            catch (final SQLException e) {
                JdbcConnectionAccessProvidedConnectionImpl.log.info("Was unable to reset JDBC connection to no longer be in auto-commit mode");
            }
        }
    }
    
    @Override
    public boolean supportsAggressiveRelease() {
        return false;
    }
    
    static {
        log = Logger.getLogger(JdbcConnectionAccessProvidedConnectionImpl.class);
    }
}
