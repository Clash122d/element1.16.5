// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.spring.transaction;

import org.springframework.transaction.TransactionSystemException;
import org.springframework.transaction.support.DefaultTransactionStatus;
import java.util.concurrent.TimeUnit;
import ru.elementcraft.commons.__libraries__.org.redisson.api.TransactionOptions;
import org.springframework.transaction.TransactionDefinition;
import org.springframework.transaction.TransactionException;
import org.springframework.transaction.NoTransactionException;
import org.springframework.transaction.support.TransactionSynchronizationManager;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RTransaction;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RedissonClient;
import org.springframework.transaction.support.ResourceTransactionManager;
import org.springframework.transaction.support.AbstractPlatformTransactionManager;

public class RedissonTransactionManager extends AbstractPlatformTransactionManager implements ResourceTransactionManager
{
    private static final long serialVersionUID = -6151310954082124041L;
    private RedissonClient redisson;
    
    public RedissonTransactionManager(final RedissonClient redisson) {
        this.redisson = redisson;
    }
    
    public RTransaction getCurrentTransaction() {
        final RedissonTransactionHolder to = (RedissonTransactionHolder)TransactionSynchronizationManager.getResource((Object)this.redisson);
        if (to == null) {
            throw new NoTransactionException("No transaction is available for the current thread");
        }
        return to.getTransaction();
    }
    
    protected Object doGetTransaction() throws TransactionException {
        final RedissonTransactionObject transactionObject = new RedissonTransactionObject();
        final RedissonTransactionHolder holder = (RedissonTransactionHolder)TransactionSynchronizationManager.getResource((Object)this.redisson);
        if (holder != null) {
            transactionObject.setTransactionHolder(holder);
        }
        return transactionObject;
    }
    
    protected boolean isExistingTransaction(final Object transaction) throws TransactionException {
        final RedissonTransactionObject transactionObject = (RedissonTransactionObject)transaction;
        return transactionObject.getTransactionHolder() != null;
    }
    
    protected void doBegin(final Object transaction, final TransactionDefinition definition) throws TransactionException {
        final RedissonTransactionObject tObject = (RedissonTransactionObject)transaction;
        if (tObject.getTransactionHolder() == null) {
            final int timeout = this.determineTimeout(definition);
            final TransactionOptions options = TransactionOptions.defaults();
            if (timeout != -1) {
                options.timeout(timeout, TimeUnit.SECONDS);
            }
            final RTransaction trans = this.redisson.createTransaction(options);
            final RedissonTransactionHolder holder = new RedissonTransactionHolder();
            holder.setTransaction(trans);
            tObject.setTransactionHolder(holder);
            TransactionSynchronizationManager.bindResource((Object)this.redisson, (Object)holder);
        }
    }
    
    protected void doCommit(final DefaultTransactionStatus status) throws TransactionException {
        final RedissonTransactionObject to = (RedissonTransactionObject)status.getTransaction();
        try {
            to.getTransactionHolder().getTransaction().commit();
        }
        catch (final ru.elementcraft.commons.__libraries__.org.redisson.transaction.TransactionException e) {
            throw new TransactionSystemException("Unable to commit transaction", (Throwable)e);
        }
    }
    
    protected void doRollback(final DefaultTransactionStatus status) throws TransactionException {
        final RedissonTransactionObject to = (RedissonTransactionObject)status.getTransaction();
        try {
            to.getTransactionHolder().getTransaction().rollback();
        }
        catch (final ru.elementcraft.commons.__libraries__.org.redisson.transaction.TransactionException e) {
            throw new TransactionSystemException("Unable to rollback transaction", (Throwable)e);
        }
    }
    
    protected void doSetRollbackOnly(final DefaultTransactionStatus status) throws TransactionException {
        final RedissonTransactionObject to = (RedissonTransactionObject)status.getTransaction();
        to.setRollbackOnly(true);
    }
    
    protected void doResume(final Object transaction, final Object suspendedResources) throws TransactionException {
        TransactionSynchronizationManager.bindResource((Object)this.redisson, suspendedResources);
    }
    
    protected Object doSuspend(final Object transaction) throws TransactionException {
        final RedissonTransactionObject to = (RedissonTransactionObject)transaction;
        to.setTransactionHolder(null);
        return TransactionSynchronizationManager.unbindResource((Object)this.redisson);
    }
    
    protected void doCleanupAfterCompletion(final Object transaction) {
        TransactionSynchronizationManager.unbindResourceIfPossible((Object)this.redisson);
        final RedissonTransactionObject to = (RedissonTransactionObject)transaction;
        to.getTransactionHolder().setTransaction(null);
    }
    
    public Object getResourceFactory() {
        return this.redisson;
    }
}
