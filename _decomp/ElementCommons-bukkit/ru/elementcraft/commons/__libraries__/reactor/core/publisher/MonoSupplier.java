// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.reactor.core.publisher;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import ru.elementcraft.commons.__libraries__.reactor.core.Scannable;
import ru.elementcraft.commons.__libraries__.reactor.util.annotation.Nullable;
import java.time.Duration;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscription;
import ru.elementcraft.commons.__libraries__.reactor.core.CoreSubscriber;
import java.util.Objects;
import java.util.function.Supplier;
import ru.elementcraft.commons.__libraries__.reactor.core.Fuseable;
import java.util.concurrent.Callable;

final class MonoSupplier<T> extends Mono<T> implements Callable<T>, Fuseable, SourceProducer<T>
{
    final Supplier<? extends T> supplier;
    
    MonoSupplier(final Supplier<? extends T> callable) {
        this.supplier = Objects.requireNonNull(callable, "callable");
    }
    
    @Override
    public void subscribe(final CoreSubscriber<? super T> actual) {
        actual.onSubscribe(new MonoSupplierSubscription<Object>(actual, this.supplier));
    }
    
    @Nullable
    @Override
    public T block(final Duration m) {
        return (T)this.supplier.get();
    }
    
    @Nullable
    @Override
    public T block() {
        return this.block(Duration.ZERO);
    }
    
    @Nullable
    @Override
    public T call() throws Exception {
        return (T)this.supplier.get();
    }
    
    @Override
    public Object scanUnsafe(final Scannable.Attr key) {
        if (key == Scannable.Attr.RUN_STYLE) {
            return Scannable.Attr.RunStyle.SYNC;
        }
        return super.scanUnsafe(key);
    }
    
    static class MonoSupplierSubscription<T> implements InnerProducer<T>, Fuseable, QueueSubscription<T>
    {
        final CoreSubscriber<? super T> actual;
        final Supplier<? extends T> supplier;
        boolean done;
        volatile int requestedOnce;
        static final AtomicIntegerFieldUpdater<MonoSupplierSubscription> REQUESTED_ONCE;
        volatile boolean cancelled;
        
        MonoSupplierSubscription(final CoreSubscriber<? super T> actual, final Supplier<? extends T> callable) {
            this.actual = actual;
            this.supplier = callable;
        }
        
        @Override
        public CoreSubscriber<? super T> actual() {
            return this.actual;
        }
        
        @Override
        public T poll() {
            if (this.done) {
                return null;
            }
            this.done = true;
            return (T)this.supplier.get();
        }
        
        @Override
        public void request(final long n) {
            if (this.cancelled) {
                return;
            }
            if (this.requestedOnce == 1 || !MonoSupplierSubscription.REQUESTED_ONCE.compareAndSet(this, 0, 1)) {
                return;
            }
            final CoreSubscriber<? super T> s = this.actual;
            T value;
            try {
                value = (T)this.supplier.get();
            }
            catch (final Exception e) {
                if (this.cancelled) {
                    Operators.onErrorDropped(e, s.currentContext());
                    return;
                }
                s.onError(e);
                return;
            }
            if (this.cancelled) {
                Operators.onDiscard(value, s.currentContext());
                return;
            }
            if (value != null) {
                s.onNext(value);
            }
            s.onComplete();
        }
        
        @Override
        public void cancel() {
            this.cancelled = true;
        }
        
        @Override
        public int requestFusion(final int requestedMode) {
            return requestedMode & 0x1;
        }
        
        @Override
        public int size() {
            return this.done ? 0 : 1;
        }
        
        @Override
        public boolean isEmpty() {
            return this.done;
        }
        
        @Override
        public void clear() {
            this.done = true;
        }
        
        static {
            REQUESTED_ONCE = AtomicIntegerFieldUpdater.newUpdater(MonoSupplierSubscription.class, "requestedOnce");
        }
    }
}
