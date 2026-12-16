// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.spring.transaction;

import org.springframework.transaction.TransactionSystemException;
import org.springframework.transaction.reactive.GenericReactiveTransaction;
import java.util.concurrent.TimeUnit;
import ru.elementcraft.commons.__libraries__.org.redisson.api.TransactionOptions;
import org.springframework.transaction.TransactionDefinition;
import org.springframework.transaction.TransactionException;
import org.springframework.transaction.NoTransactionException;
import org.springframework.transaction.reactive.TransactionSynchronizationManager;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RTransactionReactive;
import ru.elementcraft.commons.__libraries__.reactor.core.publisher.Mono;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RedissonReactiveClient;
import org.springframework.transaction.reactive.AbstractReactiveTransactionManager;

public class ReactiveRedissonTransactionManager extends AbstractReactiveTransactionManager
{
    private final RedissonReactiveClient redissonClient;
    
    public ReactiveRedissonTransactionManager(final RedissonReactiveClient redissonClient) {
        this.redissonClient = redissonClient;
    }
    
    public Mono<RTransactionReactive> getCurrentTransaction() {
        return TransactionSynchronizationManager.forCurrentTransaction().map(manager -> {
            final ReactiveRedissonResourceHolder holder = (ReactiveRedissonResourceHolder)manager.getResource((Object)this.redissonClient);
            if (holder == null) {
                throw new NoTransactionException("No transaction is available for the current thread");
            }
            else {
                return holder.getTransaction();
            }
        });
    }
    
    protected Object doGetTransaction(final TransactionSynchronizationManager synchronizationManager) throws TransactionException {
        final ReactiveRedissonTransactionObject transactionObject = new ReactiveRedissonTransactionObject();
        final ReactiveRedissonResourceHolder holder = (ReactiveRedissonResourceHolder)synchronizationManager.getResource((Object)this.redissonClient);
        transactionObject.setResourceHolder(holder);
        return transactionObject;
    }
    
    protected Mono<Void> doBegin(final TransactionSynchronizationManager synchronizationManager, final Object transaction, final TransactionDefinition definition) throws TransactionException {
        final ReactiveRedissonTransactionObject tObject = (ReactiveRedissonTransactionObject)transaction;
        final TransactionOptions options = TransactionOptions.defaults();
        if (definition.getTimeout() != -1) {
            options.timeout(definition.getTimeout(), TimeUnit.SECONDS);
        }
        final RTransactionReactive trans = this.redissonClient.createTransaction(options);
        final ReactiveRedissonResourceHolder holder = new ReactiveRedissonResourceHolder();
        holder.setTransaction(trans);
        tObject.setResourceHolder(holder);
        synchronizationManager.bindResource((Object)this.redissonClient, (Object)holder);
        return Mono.empty();
    }
    
    protected Mono<Void> doCommit(final TransactionSynchronizationManager synchronizationManager, final GenericReactiveTransaction status) throws TransactionException {
        final ReactiveRedissonTransactionObject to = (ReactiveRedissonTransactionObject)status.getTransaction();
        return to.getResourceHolder().getTransaction().commit().onErrorMap(ex -> {
            new TransactionSystemException("Unable to commit transaction " + to.getResourceHolder().getTransaction(), ex);
            return;
        });
    }
    
    protected Mono<Void> doRollback(final TransactionSynchronizationManager synchronizationManager, final GenericReactiveTransaction status) throws TransactionException {
        final ReactiveRedissonTransactionObject to = (ReactiveRedissonTransactionObject)status.getTransaction();
        return to.getResourceHolder().getTransaction().rollback().onErrorMap(ex -> new TransactionSystemException("Unable to rollback transaction", ex));
    }
    
    protected Mono<Object> doSuspend(final TransactionSynchronizationManager synchronizationManager, final Object transaction) throws TransactionException {
        return Mono.fromSupplier(() -> {
            final ReactiveRedissonTransactionObject to = (ReactiveRedissonTransactionObject)transaction;
            to.setResourceHolder(null);
            return synchronizationManager.unbindResource((Object)this.redissonClient);
        });
    }
    
    protected Mono<Void> doResume(final TransactionSynchronizationManager synchronizationManager, final Object transaction, final Object suspendedResources) throws TransactionException {
        return Mono.fromRunnable(() -> synchronizationManager.bindResource((Object)this.redissonClient, suspendedResources));
    }
    
    protected Mono<Void> doSetRollbackOnly(final TransactionSynchronizationManager synchronizationManager, final GenericReactiveTransaction status) throws TransactionException {
        return Mono.fromRunnable(() -> {
            final ReactiveRedissonTransactionObject to = (ReactiveRedissonTransactionObject)status.getTransaction();
            to.getResourceHolder().setRollbackOnly();
        });
    }
    
    protected Mono<Void> doCleanupAfterCompletion(final TransactionSynchronizationManager synchronizationManager, final Object transaction) {
        return Mono.fromRunnable(() -> {
            synchronizationManager.unbindResource((Object)this.redissonClient);
            final ReactiveRedissonTransactionObject to = (ReactiveRedissonTransactionObject)transaction;
            to.getResourceHolder().setTransaction(null);
        });
    }
    
    protected boolean isExistingTransaction(final Object transaction) throws TransactionException {
        final ReactiveRedissonTransactionObject transactionObject = (ReactiveRedissonTransactionObject)transaction;
        return transactionObject.getResourceHolder() != null;
    }
}
