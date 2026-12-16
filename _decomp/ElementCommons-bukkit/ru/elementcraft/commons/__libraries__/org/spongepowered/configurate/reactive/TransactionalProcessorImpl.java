// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.spongepowered.configurate.reactive;

import java.util.Iterator;
import java.util.concurrent.Executor;

class TransactionalProcessorImpl<V> extends AbstractProcessor<V, TransactionalRegistration<V>> implements Processor.TransactionalIso<V>
{
    protected TransactionalProcessorImpl(final Executor executor) {
        super(executor);
    }
    
    @Override
    public void submit(final V item) {
        this.executor.execute(() -> super.submit((V)item));
    }
    
    @Override
    public void beginTransaction(final V newValue) throws TransactionFailedException {
        if (this.subscriberCount.get() >= 0) {
            boolean handled = false;
            final Iterator<TransactionalRegistration<V>> it = (Iterator<TransactionalRegistration<V>>)this.registrations.iterator();
            while (it.hasNext()) {
                final TransactionalRegistration<V> reg = it.next();
                try {
                    handled = true;
                    reg.beginTransaction(newValue);
                }
                catch (final TransactionFailedException ex) {
                    throw ex;
                }
                catch (final Exception t) {
                    it.remove();
                    this.subscriberCount.getAndDecrement();
                    reg.onError(t);
                }
            }
            if (!handled) {
                final Subscriber<V> fallback = (Subscriber<V>)this.fallbackHandler;
                if (fallback != null) {
                    fallback.submit(newValue);
                }
            }
        }
    }
    
    @Override
    public void commit() {
        this.forEachOrRemove(TransactionalRegistration::commit);
    }
    
    @Override
    public void rollback() {
        this.forEachOrRemove(TransactionalRegistration::rollback);
    }
    
    @Override
    protected TransactionalRegistration<V> createRegistration(final Subscriber<? super V> sub) {
        if (sub instanceof TransactionalSubscriber) {
            return new TransactionalRegistration.Fully<V>(this, (TransactionalSubscriber)sub);
        }
        return new TransactionalRegistration.Wrapped<V>(this, sub);
    }
}
