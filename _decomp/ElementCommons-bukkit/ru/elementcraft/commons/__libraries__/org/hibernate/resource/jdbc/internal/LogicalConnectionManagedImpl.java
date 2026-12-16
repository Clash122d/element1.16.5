// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.resource.jdbc.internal;

import java.io.ObjectInputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;
import ru.elementcraft.commons.__libraries__.org.hibernate.ResourceClosedException;
import java.sql.SQLException;
import ru.elementcraft.commons.__libraries__.org.hibernate.ConnectionReleaseMode;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.spi.JdbcServices;
import ru.elementcraft.commons.__libraries__.org.hibernate.ConnectionAcquisitionMode;
import ru.elementcraft.commons.__libraries__.org.hibernate.resource.jdbc.ResourceRegistry;
import ru.elementcraft.commons.__libraries__.org.hibernate.resource.jdbc.spi.JdbcSessionContext;
import java.sql.Connection;
import ru.elementcraft.commons.__libraries__.org.hibernate.resource.jdbc.spi.PhysicalConnectionHandlingMode;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.spi.SqlExceptionHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.resource.jdbc.spi.JdbcObserver;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.connections.spi.JdbcConnectionAccess;
import ru.elementcraft.commons.__libraries__.org.jboss.logging.Logger;

public class LogicalConnectionManagedImpl extends AbstractLogicalConnectionImplementor
{
    private static final Logger log;
    private final transient JdbcConnectionAccess jdbcConnectionAccess;
    private final transient JdbcObserver observer;
    private final transient SqlExceptionHelper sqlExceptionHelper;
    private final transient PhysicalConnectionHandlingMode connectionHandlingMode;
    private transient Connection physicalConnection;
    private boolean closed;
    private final boolean providerDisablesAutoCommit;
    boolean initiallyAutoCommit;
    
    public LogicalConnectionManagedImpl(final JdbcConnectionAccess jdbcConnectionAccess, final JdbcSessionContext jdbcSessionContext, final SqlExceptionHelper sqlExceptionHelper, final ResourceRegistry resourceRegistry) {
        this.jdbcConnectionAccess = jdbcConnectionAccess;
        this.observer = jdbcSessionContext.getObserver();
        this.resourceRegistry = resourceRegistry;
        this.connectionHandlingMode = this.determineConnectionHandlingMode(jdbcSessionContext.getPhysicalConnectionHandlingMode(), jdbcConnectionAccess);
        this.sqlExceptionHelper = sqlExceptionHelper;
        if (this.connectionHandlingMode.getAcquisitionMode() == ConnectionAcquisitionMode.IMMEDIATELY) {
            this.acquireConnectionIfNeeded();
        }
        this.providerDisablesAutoCommit = jdbcSessionContext.doesConnectionProviderDisableAutoCommit();
        if (this.providerDisablesAutoCommit) {
            LogicalConnectionManagedImpl.log.debug("`hibernate.connection.provider_disables_autocommit` was enabled.  This setting should only be enabled when you are certain that the Connections given to Hibernate by the ConnectionProvider have auto-commit disabled.  Enabling this setting when the Connections do not have auto-commit disabled will lead to Hibernate executing SQL operations outside of any JDBC/SQL transaction.");
        }
    }
    
    public LogicalConnectionManagedImpl(final JdbcConnectionAccess jdbcConnectionAccess, final JdbcSessionContext jdbcSessionContext, final ResourceRegistry resourceRegistry, final JdbcServices jdbcServices) {
        this(jdbcConnectionAccess, jdbcSessionContext, jdbcServices.getSqlExceptionHelper(), resourceRegistry);
    }
    
    private PhysicalConnectionHandlingMode determineConnectionHandlingMode(final PhysicalConnectionHandlingMode connectionHandlingMode, final JdbcConnectionAccess jdbcConnectionAccess) {
        if (connectionHandlingMode.getReleaseMode() == ConnectionReleaseMode.AFTER_STATEMENT && !jdbcConnectionAccess.supportsAggressiveRelease()) {
            return PhysicalConnectionHandlingMode.DELAYED_ACQUISITION_AND_RELEASE_AFTER_TRANSACTION;
        }
        return connectionHandlingMode;
    }
    
    private LogicalConnectionManagedImpl(final JdbcConnectionAccess jdbcConnectionAccess, final JdbcSessionContext jdbcSessionContext, final boolean closed) {
        this(jdbcConnectionAccess, jdbcSessionContext, new ResourceRegistryStandardImpl(), jdbcSessionContext.getJdbcServices());
        this.closed = closed;
    }
    
    private Connection acquireConnectionIfNeeded() {
        if (this.physicalConnection == null) {
            try {
                this.physicalConnection = this.jdbcConnectionAccess.obtainConnection();
            }
            catch (final SQLException e) {
                throw this.sqlExceptionHelper.convert(e, "Unable to acquire JDBC Connection");
            }
            finally {
                this.observer.jdbcConnectionAcquisitionEnd(this.physicalConnection);
            }
        }
        return this.physicalConnection;
    }
    
    @Override
    public boolean isOpen() {
        return !this.closed;
    }
    
    @Override
    public PhysicalConnectionHandlingMode getConnectionHandlingMode() {
        return this.connectionHandlingMode;
    }
    
    @Override
    public boolean isPhysicallyConnected() {
        return this.physicalConnection != null;
    }
    
    @Override
    public Connection getPhysicalConnection() {
        this.errorIfClosed();
        return this.acquireConnectionIfNeeded();
    }
    
    @Override
    public void afterStatement() {
        super.afterStatement();
        if (this.connectionHandlingMode.getReleaseMode() == ConnectionReleaseMode.AFTER_STATEMENT) {
            if (this.getResourceRegistry().hasRegisteredResources()) {
                LogicalConnectionManagedImpl.log.debug("Skipping aggressive release of JDBC Connection after-statement due to held resources");
            }
            else {
                LogicalConnectionManagedImpl.log.debug("Initiating JDBC connection release from afterStatement");
                this.releaseConnection();
            }
        }
    }
    
    @Override
    public void beforeTransactionCompletion() {
        super.beforeTransactionCompletion();
        if (this.connectionHandlingMode.getReleaseMode() == ConnectionReleaseMode.BEFORE_TRANSACTION_COMPLETION) {
            LogicalConnectionManagedImpl.log.debug("Initiating JDBC connection release from beforeTransactionCompletion");
            this.releaseConnection();
        }
    }
    
    @Override
    public void afterTransaction() {
        super.afterTransaction();
        if (this.connectionHandlingMode.getReleaseMode() != ConnectionReleaseMode.ON_CLOSE) {
            LogicalConnectionManagedImpl.log.debug("Initiating JDBC connection release from afterTransaction");
            this.releaseConnection();
        }
    }
    
    @Override
    public Connection manualDisconnect() {
        if (this.closed) {
            throw new ResourceClosedException("Logical connection is closed");
        }
        final Connection c = this.physicalConnection;
        this.releaseConnection();
        return c;
    }
    
    @Override
    public void manualReconnect(final Connection suppliedConnection) {
        if (this.closed) {
            throw new ResourceClosedException("Logical connection is closed");
        }
        throw new IllegalStateException("Cannot manually reconnect unless Connection was originally supplied by user");
    }
    
    private void releaseConnection() {
        final Connection localVariableConnection = this.physicalConnection;
        if (localVariableConnection == null) {
            return;
        }
        this.physicalConnection = null;
        try {
            try {
                this.getResourceRegistry().releaseResources();
                if (!localVariableConnection.isClosed()) {
                    this.sqlExceptionHelper.logAndClearWarnings(localVariableConnection);
                }
            }
            finally {
                this.jdbcConnectionAccess.releaseConnection(localVariableConnection);
            }
        }
        catch (final SQLException e) {
            throw this.sqlExceptionHelper.convert(e, "Unable to release JDBC Connection");
        }
        finally {
            this.observer.jdbcConnectionReleaseEnd();
        }
    }
    
    @Override
    public void serialize(final ObjectOutputStream oos) throws IOException {
        oos.writeBoolean(this.closed);
    }
    
    public static LogicalConnectionManagedImpl deserialize(final ObjectInputStream ois, final JdbcConnectionAccess jdbcConnectionAccess, final JdbcSessionContext jdbcSessionContext) throws IOException {
        final boolean isClosed = ois.readBoolean();
        return new LogicalConnectionManagedImpl(jdbcConnectionAccess, jdbcSessionContext, isClosed);
    }
    
    @Override
    public Connection close() {
        if (this.closed) {
            return null;
        }
        this.getResourceRegistry().releaseResources();
        LogicalConnectionManagedImpl.log.trace("Closing logical connection");
        try {
            this.releaseConnection();
        }
        finally {
            this.closed = true;
            LogicalConnectionManagedImpl.log.trace("Logical connection closed");
        }
        return null;
    }
    
    @Override
    protected Connection getConnectionForTransactionManagement() {
        return this.getPhysicalConnection();
    }
    
    @Override
    public void begin() {
        this.initiallyAutoCommit = (!this.doConnectionsFromProviderHaveAutoCommitDisabled() && AbstractLogicalConnectionImplementor.determineInitialAutoCommitMode(this.getConnectionForTransactionManagement()));
        super.begin();
    }
    
    @Override
    protected void afterCompletion() {
        this.resetConnection(this.initiallyAutoCommit);
        this.initiallyAutoCommit = false;
        this.afterTransaction();
    }
    
    @Override
    protected boolean doConnectionsFromProviderHaveAutoCommitDisabled() {
        return this.providerDisablesAutoCommit;
    }
    
    static {
        log = Logger.getLogger(LogicalConnectionManagedImpl.class);
    }
}
