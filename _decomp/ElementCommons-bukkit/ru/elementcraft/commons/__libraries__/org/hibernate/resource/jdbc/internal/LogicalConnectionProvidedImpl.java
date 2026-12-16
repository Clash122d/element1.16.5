// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.resource.jdbc.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.resource.jdbc.LogicalConnection;
import java.io.ObjectInputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;
import ru.elementcraft.commons.__libraries__.org.hibernate.resource.jdbc.spi.PhysicalConnectionHandlingMode;
import ru.elementcraft.commons.__libraries__.org.hibernate.resource.jdbc.ResourceRegistry;
import java.sql.Connection;
import ru.elementcraft.commons.__libraries__.org.jboss.logging.Logger;

public class LogicalConnectionProvidedImpl extends AbstractLogicalConnectionImplementor
{
    private static final Logger log;
    private transient Connection providedConnection;
    private final boolean initiallyAutoCommit;
    private boolean closed;
    
    public LogicalConnectionProvidedImpl(final Connection providedConnection, final ResourceRegistry resourceRegistry) {
        this.resourceRegistry = resourceRegistry;
        if (providedConnection == null) {
            throw new IllegalArgumentException("Provided Connection cannot be null");
        }
        this.providedConnection = providedConnection;
        this.initiallyAutoCommit = AbstractLogicalConnectionImplementor.determineInitialAutoCommitMode(providedConnection);
    }
    
    private LogicalConnectionProvidedImpl(final boolean closed, final boolean initiallyAutoCommit) {
        this.resourceRegistry = new ResourceRegistryStandardImpl();
        this.closed = closed;
        this.initiallyAutoCommit = initiallyAutoCommit;
    }
    
    @Override
    public PhysicalConnectionHandlingMode getConnectionHandlingMode() {
        return PhysicalConnectionHandlingMode.IMMEDIATE_ACQUISITION_AND_HOLD;
    }
    
    @Override
    public boolean isOpen() {
        return !this.closed;
    }
    
    @Override
    public Connection close() {
        LogicalConnectionProvidedImpl.log.trace("Closing logical connection");
        this.getResourceRegistry().releaseResources();
        try {
            return this.providedConnection;
        }
        finally {
            this.providedConnection = null;
            this.closed = true;
            LogicalConnectionProvidedImpl.log.trace("Logical connection closed");
        }
    }
    
    @Override
    public boolean isPhysicallyConnected() {
        return this.providedConnection != null;
    }
    
    @Override
    public Connection getPhysicalConnection() {
        this.errorIfClosed();
        return this.providedConnection;
    }
    
    @Override
    public void serialize(final ObjectOutputStream oos) throws IOException {
        oos.writeBoolean(this.closed);
        oos.writeBoolean(this.initiallyAutoCommit);
    }
    
    public static LogicalConnectionProvidedImpl deserialize(final ObjectInputStream ois) throws IOException, ClassNotFoundException {
        final boolean isClosed = ois.readBoolean();
        final boolean initiallyAutoCommit = ois.readBoolean();
        return new LogicalConnectionProvidedImpl(isClosed, initiallyAutoCommit);
    }
    
    @Override
    public Connection manualDisconnect() {
        this.errorIfClosed();
        try {
            this.resourceRegistry.releaseResources();
            return this.providedConnection;
        }
        finally {
            this.providedConnection = null;
        }
    }
    
    @Override
    public void manualReconnect(final Connection connection) {
        this.errorIfClosed();
        if (connection == null) {
            throw new IllegalArgumentException("cannot reconnect using a null connection");
        }
        if (connection == this.providedConnection) {
            LogicalConnectionProvidedImpl.log.debug("reconnecting the same connection that is already connected; should this connection have been disconnected?");
        }
        else if (this.providedConnection != null) {
            throw new IllegalArgumentException("cannot reconnect to a new user-supplied connection because currently connected; must disconnect before reconnecting.");
        }
        this.providedConnection = connection;
        LogicalConnectionProvidedImpl.log.debug("Manually reconnected logical connection");
    }
    
    @Override
    protected Connection getConnectionForTransactionManagement() {
        return this.providedConnection;
    }
    
    @Override
    protected void afterCompletion() {
        this.afterTransaction();
        this.resetConnection(this.initiallyAutoCommit);
    }
    
    static {
        log = Logger.getLogger(LogicalConnection.class);
    }
}
