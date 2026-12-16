// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.resource.jdbc.internal;

import java.sql.SQLException;
import ru.elementcraft.commons.__libraries__.org.hibernate.TransactionException;
import java.sql.Connection;
import ru.elementcraft.commons.__libraries__.org.hibernate.resource.jdbc.ResourceRegistry;
import ru.elementcraft.commons.__libraries__.org.hibernate.resource.transaction.spi.TransactionStatus;
import ru.elementcraft.commons.__libraries__.org.jboss.logging.Logger;
import ru.elementcraft.commons.__libraries__.org.hibernate.resource.jdbc.spi.PhysicalJdbcTransaction;
import ru.elementcraft.commons.__libraries__.org.hibernate.resource.jdbc.spi.LogicalConnectionImplementor;

public abstract class AbstractLogicalConnectionImplementor implements LogicalConnectionImplementor, PhysicalJdbcTransaction
{
    private static final Logger log;
    private TransactionStatus status;
    protected ResourceRegistry resourceRegistry;
    
    public AbstractLogicalConnectionImplementor() {
        this.status = TransactionStatus.NOT_ACTIVE;
    }
    
    @Override
    public PhysicalJdbcTransaction getPhysicalJdbcTransaction() {
        this.errorIfClosed();
        return this;
    }
    
    protected void errorIfClosed() {
        if (!this.isOpen()) {
            throw new IllegalStateException(this.toString() + " is closed");
        }
    }
    
    @Override
    public ResourceRegistry getResourceRegistry() {
        return this.resourceRegistry;
    }
    
    @Override
    public void afterStatement() {
        AbstractLogicalConnectionImplementor.log.trace("LogicalConnection#afterStatement");
    }
    
    @Override
    public void beforeTransactionCompletion() {
        AbstractLogicalConnectionImplementor.log.trace("LogicalConnection#beforeTransactionCompletion");
    }
    
    @Override
    public void afterTransaction() {
        AbstractLogicalConnectionImplementor.log.trace("LogicalConnection#afterTransaction");
        this.resourceRegistry.releaseResources();
    }
    
    protected abstract Connection getConnectionForTransactionManagement();
    
    @Override
    public void begin() {
        try {
            if (!this.doConnectionsFromProviderHaveAutoCommitDisabled()) {
                AbstractLogicalConnectionImplementor.log.trace("Preparing to begin transaction via JDBC Connection.setAutoCommit(false)");
                this.getConnectionForTransactionManagement().setAutoCommit(false);
                AbstractLogicalConnectionImplementor.log.trace("Transaction begun via JDBC Connection.setAutoCommit(false)");
            }
            this.status = TransactionStatus.ACTIVE;
        }
        catch (final SQLException e) {
            throw new TransactionException("JDBC begin transaction failed: ", e);
        }
    }
    
    @Override
    public void commit() {
        try {
            AbstractLogicalConnectionImplementor.log.trace("Preparing to commit transaction via JDBC Connection.commit()");
            if (this.isPhysicallyConnected()) {
                this.getConnectionForTransactionManagement().commit();
            }
            else {
                this.errorIfClosed();
            }
            this.status = TransactionStatus.COMMITTED;
            AbstractLogicalConnectionImplementor.log.trace("Transaction committed via JDBC Connection.commit()");
        }
        catch (final SQLException e) {
            this.status = TransactionStatus.FAILED_COMMIT;
            throw new TransactionException("Unable to commit against JDBC Connection", e);
        }
        this.afterCompletion();
    }
    
    protected void afterCompletion() {
    }
    
    protected void resetConnection(final boolean initiallyAutoCommit) {
        try {
            if (initiallyAutoCommit) {
                AbstractLogicalConnectionImplementor.log.trace("re-enabling auto-commit on JDBC Connection after completion of JDBC-based transaction");
                this.getConnectionForTransactionManagement().setAutoCommit(true);
                this.status = TransactionStatus.NOT_ACTIVE;
            }
        }
        catch (final Exception e) {
            AbstractLogicalConnectionImplementor.log.debug("Could not re-enable auto-commit on JDBC Connection after completion of JDBC-based transaction : " + e);
        }
    }
    
    @Override
    public void rollback() {
        try {
            AbstractLogicalConnectionImplementor.log.trace("Preparing to rollback transaction via JDBC Connection.rollback()");
            if (this.isPhysicallyConnected()) {
                this.getConnectionForTransactionManagement().rollback();
            }
            else {
                this.errorIfClosed();
            }
            this.status = TransactionStatus.ROLLED_BACK;
            AbstractLogicalConnectionImplementor.log.trace("Transaction rolled-back via JDBC Connection.rollback()");
        }
        catch (final SQLException e) {
            this.status = TransactionStatus.FAILED_ROLLBACK;
            throw new TransactionException("Unable to rollback against JDBC Connection", e);
        }
        this.afterCompletion();
    }
    
    protected static boolean determineInitialAutoCommitMode(final Connection providedConnection) {
        try {
            return providedConnection.getAutoCommit();
        }
        catch (final SQLException e) {
            AbstractLogicalConnectionImplementor.log.debug("Unable to ascertain initial auto-commit state of provided connection; assuming auto-commit");
            return true;
        }
    }
    
    @Override
    public TransactionStatus getStatus() {
        return this.status;
    }
    
    protected boolean doConnectionsFromProviderHaveAutoCommitDisabled() {
        return false;
    }
    
    static {
        log = Logger.getLogger(AbstractLogicalConnectionImplementor.class);
    }
}
