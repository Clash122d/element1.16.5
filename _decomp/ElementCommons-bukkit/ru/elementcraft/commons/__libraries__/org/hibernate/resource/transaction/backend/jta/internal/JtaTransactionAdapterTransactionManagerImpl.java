// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.resource.transaction.backend.jta.internal;

import ru.elementcraft.commons.__libraries__.jakarta.transaction.SystemException;
import ru.elementcraft.commons.__libraries__.org.hibernate.TransactionException;
import ru.elementcraft.commons.__libraries__.org.hibernate.resource.transaction.spi.TransactionStatus;
import ru.elementcraft.commons.__libraries__.jakarta.transaction.TransactionManager;
import ru.elementcraft.commons.__libraries__.org.jboss.logging.Logger;

public class JtaTransactionAdapterTransactionManagerImpl implements JtaTransactionAdapter
{
    private static final Logger log;
    private final TransactionManager transactionManager;
    private boolean initiator;
    
    public JtaTransactionAdapterTransactionManagerImpl(final TransactionManager transactionManager) {
        this.transactionManager = transactionManager;
    }
    
    @Override
    public void begin() {
        try {
            if (this.getStatus() == TransactionStatus.NOT_ACTIVE) {
                JtaTransactionAdapterTransactionManagerImpl.log.trace("Calling TransactionManager#begin");
                this.transactionManager.begin();
                this.initiator = true;
                JtaTransactionAdapterTransactionManagerImpl.log.trace("Called TransactionManager#begin");
            }
            else {
                JtaTransactionAdapterTransactionManagerImpl.log.trace("Skipping TransactionManager#begin due to already active transaction");
            }
        }
        catch (final Exception e) {
            throw new TransactionException("JTA TransactionManager#begin failed", e);
        }
    }
    
    @Override
    public void commit() {
        try {
            if (this.initiator) {
                this.initiator = false;
                JtaTransactionAdapterTransactionManagerImpl.log.trace("Calling TransactionManager#commit");
                this.transactionManager.commit();
                JtaTransactionAdapterTransactionManagerImpl.log.trace("Called TransactionManager#commit");
            }
            else {
                JtaTransactionAdapterTransactionManagerImpl.log.trace("Skipping TransactionManager#commit due to not being initiator");
            }
        }
        catch (final Exception e) {
            throw new TransactionException("JTA TransactionManager#commit failed", e);
        }
    }
    
    @Override
    public void rollback() {
        try {
            if (this.initiator) {
                this.initiator = false;
                JtaTransactionAdapterTransactionManagerImpl.log.trace("Calling TransactionManager#rollback");
                this.transactionManager.rollback();
                JtaTransactionAdapterTransactionManagerImpl.log.trace("Called TransactionManager#rollback");
            }
            else {
                this.markRollbackOnly();
            }
        }
        catch (final Exception e) {
            throw new TransactionException("JTA TransactionManager#rollback failed", e);
        }
    }
    
    @Override
    public TransactionStatus getStatus() {
        try {
            return StatusTranslator.translate(this.transactionManager.getStatus());
        }
        catch (final SystemException e) {
            throw new TransactionException("JTA TransactionManager#getStatus failed", e);
        }
    }
    
    @Override
    public void markRollbackOnly() {
        try {
            this.transactionManager.setRollbackOnly();
        }
        catch (final SystemException e) {
            throw new TransactionException("Could not set transaction to rollback only", e);
        }
    }
    
    @Override
    public void setTimeOut(final int seconds) {
        if (seconds > 0) {
            try {
                this.transactionManager.setTransactionTimeout(seconds);
            }
            catch (final SystemException e) {
                throw new TransactionException("Unable to apply requested transaction timeout", e);
            }
        }
    }
    
    static {
        log = Logger.getLogger(JtaTransactionAdapterTransactionManagerImpl.class);
    }
}
