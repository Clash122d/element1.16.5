// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.spongepowered.configurate.reactive;

import java.util.function.Consumer;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;

abstract class AbstractProcessor<V, R extends Registration<V>> implements Processor.Iso<V>
{
    private static final int CLOSED_VALUE = -1073741824;
    final AtomicInteger subscriberCount;
    volatile Subscriber<V> fallbackHandler;
    protected final Set<R> registrations;
    protected final Executor executor;
    
    protected AbstractProcessor(final Executor executor) {
        this.subscriberCount = new AtomicInteger();
        this.registrations = (Set<R>)ConcurrentHashMap.newKeySet();
        this.executor = executor;
    }
    
    @Override
    public Executor executor() {
        return this.executor;
    }
    
    protected abstract R createRegistration(final Subscriber<? super V> sub);
    
    @Override
    public Disposable subscribe(final Subscriber<? super V> subscriber) {
        if (this.subscriberCount.get() < 0 || this.subscriberCount.incrementAndGet() <= 0) {
            subscriber.onError(new IllegalStateException("Processor " + this + " is already closed!"));
            this.subscriberCount.set(-1073741824);
            return NoOpDisposable.INSTANCE;
        }
        final R reg = this.createRegistration(subscriber);
        this.registrations.add(reg);
        return reg;
    }
    
    @Override
    public boolean hasSubscribers() {
        return this.subscriberCount.get() > 0;
    }
    
    @Override
    public void onError(final Throwable thrown) {
        super.onError(thrown);
        this.onClose();
    }
    
    @Override
    public void onClose() {
        this.executor.execute(() -> {
            this.subscriberCount.set(-1073741824);
            this.registrations.iterator();
            final Iterator iterator;
            while (iterator.hasNext()) {
                final Registration<V> reg = iterator.next();
                try {
                    reg.onClose();
                }
                catch (final Exception ex) {}
            }
            this.registrations.clear();
        });
    }
    
    protected void forEachOrRemove(final Consumer<R> processor) {
        final Iterator<R> it = this.registrations.iterator();
        while (it.hasNext()) {
            final R reg = it.next();
            try {
                processor.accept(reg);
            }
            catch (final Exception t) {
                it.remove();
                this.subscriberCount.getAndDecrement();
                try {
                    reg.onError(t);
                }
                catch (final Exception t2) {
                    super.onError(t2);
                }
            }
        }
    }
    
    @Override
    public void fallbackHandler(final Subscriber<V> subscriber) {
        this.fallbackHandler = subscriber;
    }
    
    @Override
    public boolean closeIfUnsubscribed() {
        this.executor.execute(() -> {
            if (this.subscriberCount.compareAndSet(0, -1073741824)) {
                this.registrations.iterator();
                final Iterator iterator;
                while (iterator.hasNext()) {
                    final Registration<V> reg = iterator.next();
                    reg.onClose();
                }
                this.registrations.clear();
            }
            return;
        });
        return this.subscriberCount.get() <= 0;
    }
    
    protected interface Registration<V> extends Disposable
    {
        void submit(final V value);
        
        void onClose();
        
        void onError(final Throwable e);
    }
}
