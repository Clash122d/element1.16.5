// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.internal.CoreLogging;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.connections.spi.JdbcConnectionAccess;
import java.sql.SQLException;
import ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.spi.SchemaManagementException;
import java.sql.Connection;
import ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.internal.exec.JdbcConnectionAccessProvidedConnectionImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.internal.exec.JdbcContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.CoreMessageLogger;
import ru.elementcraft.commons.__libraries__.org.hibernate.resource.transaction.spi.DdlTransactionIsolator;

class DdlTransactionIsolatorProvidedConnectionImpl implements DdlTransactionIsolator
{
    private static final CoreMessageLogger LOG;
    private final JdbcContext jdbcContext;
    
    public DdlTransactionIsolatorProvidedConnectionImpl(final JdbcContext jdbcContext) {
        assert jdbcContext.getJdbcConnectionAccess() instanceof JdbcConnectionAccessProvidedConnectionImpl;
        this.jdbcContext = jdbcContext;
    }
    
    @Override
    public JdbcContext getJdbcContext() {
        return this.jdbcContext;
    }
    
    @Override
    public Connection getIsolatedConnection() {
        return this.getIsolatedConnection(true);
    }
    
    @Override
    public Connection getIsolatedConnection(final boolean autocommit) {
        try {
            final Connection connection = this.jdbcContext.getJdbcConnectionAccess().obtainConnection();
            if (connection.getAutoCommit() != autocommit) {
                throw new SchemaManagementException("User-provided Connection via JdbcConnectionAccessProvidedConnectionImpl has wrong auto-commit mode");
            }
            return connection;
        }
        catch (final SQLException e) {
            throw new SchemaManagementException("Error accessing user-provided Connection via JdbcConnectionAccessProvidedConnectionImpl", e);
        }
    }
    
    @Override
    public void release() {
        final JdbcConnectionAccess connectionAccess = this.jdbcContext.getJdbcConnectionAccess();
        if (!(connectionAccess instanceof JdbcConnectionAccessProvidedConnectionImpl)) {
            throw new IllegalStateException("DdlTransactionIsolatorProvidedConnectionImpl should always use a JdbcConnectionAccessProvidedConnectionImpl");
        }
        try {
            connectionAccess.releaseConnection(null);
        }
        catch (final SQLException ignore) {
            DdlTransactionIsolatorProvidedConnectionImpl.LOG.unableToReleaseIsolatedConnection(ignore);
        }
    }
    
    static {
        LOG = CoreLogging.messageLogger(DdlTransactionIsolatorProvidedConnectionImpl.class);
    }
}
