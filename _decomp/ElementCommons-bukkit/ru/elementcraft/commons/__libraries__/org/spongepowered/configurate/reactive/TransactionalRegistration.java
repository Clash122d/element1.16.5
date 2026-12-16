// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.spongepowered.configurate.reactive;

import ru.elementcraft.commons.__libraries__.com.google.errorprone.annotations.concurrent.UnlockMethod;
import ru.elementcraft.commons.__libraries__.com.google.errorprone.annotations.concurrent.LockMethod;
import java.util.concurrent.locks.ReentrantLock;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.atomic.AtomicReference;

interface TransactionalRegistration<V> extends AbstractProcessor.Registration<V>
{
    TransactionalProcessorImpl<V> holder();
    
    default void dispose() {
        if (this.holder().registrations.remove(this)) {
            this.holder().subscriberCount.getAndDecrement();
        }
    }
    
    default void submit(final V value) {
        try {
            this.beginTransaction(value);
            this.commit();
        }
        catch (final TransactionFailedException ex) {
            this.rollback();
        }
    }
    
    void beginTransaction(final V value) throws TransactionFailedException;
    
    void commit();
    
    void rollback();
    
    public static class Wrapped<V> implements TransactionalRegistration<V>
    {
        private final AtomicReference<V> active;
        private final TransactionalProcessorImpl<V> holder;
        private final Subscriber<? super V> sub;
        
        Wrapped(final TransactionalProcessorImpl<V> holder, final Subscriber<? super V> sub) {
            this.active = new AtomicReference<V>();
            this.holder = holder;
            this.sub = sub;
        }
        
        @Override
        public TransactionalProcessorImpl<V> holder() {
            return this.holder;
        }
        
        @Override
        public void beginTransaction(final V value) {
            this.active.set(value);
        }
        
        @Override
        public void commit() {
            final V active = this.active.getAndSet(null);
            if (active != null) {
                this.sub.submit(active);
            }
        }
        
        @Override
        public void rollback() {
            this.active.set(null);
        }
        
        @Override
        public void onClose() {
            this.sub.onClose();
        }
        
        @Override
        public void onError(final Throwable e) {
            this.sub.onError(e);
        }
    }
    
    public static class Fully<V> implements TransactionalRegistration<V>
    {
        private final TransactionalProcessorImpl<V> holder;
        private final TransactionalSubscriber<? super V> sub;
        private final Lock lock;
        
        Fully(final TransactionalProcessorImpl<V> holder, final TransactionalSubscriber<? super V> sub) {
            this.lock = new ReentrantLock();
            this.holder = holder;
            this.sub = sub;
        }
        
        @Override
        public TransactionalProcessorImpl<V> holder() {
            return this.holder;
        }
        
        @LockMethod({ "lock" })
        @Override
        public void beginTransaction(final V value) throws TransactionFailedException {
            this.lock.lock();
            this.sub.beginTransaction(value);
        }
        
        @UnlockMethod({ "lock" })
        @Override
        public void commit() {
            try {
                this.sub.commit();
            }
            finally {
                try {
                    this.lock.unlock();
                }
                catch (final IllegalMonitorStateException ex) {}
            }
        }
        
        @UnlockMethod({ "lock" })
        @Override
        public void rollback() {
            try {
                this.sub.rollback();
            }
            finally {
                try {
                    this.lock.unlock();
                }
                catch (final IllegalMonitorStateException ex) {}
            }
        }
        
        @Override
        public void onClose() {
            this.sub.onClose();
        }
        
        @Override
        public void onError(final Throwable e) {
            this.sub.onError(e);
        }
    }
}
