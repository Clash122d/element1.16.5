// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.resource.transaction.backend.jta.internal;

import ru.elementcraft.commons.__libraries__.jakarta.transaction.SystemException;
import ru.elementcraft.commons.__libraries__.org.hibernate.TransactionException;
import ru.elementcraft.commons.__libraries__.org.hibernate.resource.transaction.spi.TransactionStatus;
import ru.elementcraft.commons.__libraries__.jakarta.transaction.UserTransaction;
import ru.elementcraft.commons.__libraries__.org.jboss.logging.Logger;

public class JtaTransactionAdapterUserTransactionImpl implements JtaTransactionAdapter
{
    private static final Logger log;
    private final UserTransaction userTransaction;
    private boolean initiator;
    
    public JtaTransactionAdapterUserTransactionImpl(final UserTransaction userTransaction) {
        this.userTransaction = userTransaction;
    }
    
    @Override
    public void begin() {
        try {
            if (this.getStatus() == TransactionStatus.NOT_ACTIVE) {
                JtaTransactionAdapterUserTransactionImpl.log.trace("Calling UserTransaction#begin");
                this.userTransaction.begin();
                this.initiator = true;
                JtaTransactionAdapterUserTransactionImpl.log.trace("Called UserTransaction#begin");
            }
            else {
                JtaTransactionAdapterUserTransactionImpl.log.trace("Skipping TransactionManager#begin due to already active transaction");
            }
        }
        catch (final Exception e) {
            throw new TransactionException("JTA UserTransaction#begin failed", e);
        }
    }
    
    @Override
    public void commit() {
        try {
            if (this.initiator) {
                this.initiator = false;
                JtaTransactionAdapterUserTransactionImpl.log.trace("Calling UserTransaction#commit");
                this.userTransaction.commit();
                JtaTransactionAdapterUserTransactionImpl.log.trace("Called UserTransaction#commit");
            }
            else {
                JtaTransactionAdapterUserTransactionImpl.log.trace("Skipping TransactionManager#commit due to not being initiator");
            }
        }
        catch (final Exception e) {
            throw new TransactionException("JTA UserTransaction#commit failed", e);
        }
    }
    
    @Override
    public void rollback() {
        try {
            if (this.initiator) {
                this.initiator = false;
                JtaTransactionAdapterUserTransactionImpl.log.trace("Calling UserTransaction#rollback");
                this.userTransaction.rollback();
                JtaTransactionAdapterUserTransactionImpl.log.trace("Called UserTransaction#rollback");
            }
            else {
                this.markRollbackOnly();
            }
        }
        catch (final Exception e) {
            throw new TransactionException("JTA UserTransaction#rollback failed", e);
        }
    }
    
    @Override
    public TransactionStatus getStatus() {
        try {
            return StatusTranslator.translate(this.userTransaction.getStatus());
        }
        catch (final SystemException e) {
            throw new TransactionException("JTA TransactionManager#getStatus failed", e);
        }
    }
    
    @Override
    public void markRollbackOnly() {
        try {
            this.userTransaction.setRollbackOnly();
        }
        catch (final SystemException e) {
            throw new TransactionException("Unable to mark transaction for rollback only", e);
        }
    }
    
    @Override
    public void setTimeOut(final int seconds) {
        if (seconds > 0) {
            try {
                this.userTransaction.setTransactionTimeout(seconds);
            }
            catch (final SystemException e) {
                throw new TransactionException("Unable to apply requested transaction timeout", e);
            }
        }
    }
    
    static {
        log = Logger.getLogger(JtaTransactionAdapterUserTransactionImpl.class);
    }
}
