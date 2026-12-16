// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.reactor.core.publisher;

import ru.elementcraft.commons.__libraries__.reactor.util.annotation.Nullable;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import ru.elementcraft.commons.__libraries__.reactor.core.Scannable;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscription;
import ru.elementcraft.commons.__libraries__.reactor.core.CoreSubscriber;
import java.util.Objects;

final class FluxErrorOnRequest<T> extends Flux<T> implements SourceProducer<T>
{
    final Throwable error;
    
    FluxErrorOnRequest(final Throwable error) {
        this.error = Objects.requireNonNull(error);
    }
    
    @Override
    public void subscribe(final CoreSubscriber<? super T> actual) {
        actual.onSubscribe(new ErrorSubscription(actual, this.error));
    }
    
    @Override
    public Object scanUnsafe(final Scannable.Attr key) {
        if (key == Scannable.Attr.RUN_STYLE) {
            return Scannable.Attr.RunStyle.SYNC;
        }
        return super.scanUnsafe(key);
    }
    
    static final class ErrorSubscription implements InnerProducer
    {
        final CoreSubscriber<?> actual;
        final Throwable error;
        volatile int once;
        static final AtomicIntegerFieldUpdater<ErrorSubscription> ONCE;
        
        ErrorSubscription(final CoreSubscriber<?> actual, final Throwable error) {
            this.actual = actual;
            this.error = error;
        }
        
        @Override
        public void request(final long n) {
            if (Operators.validate(n) && ErrorSubscription.ONCE.compareAndSet(this, 0, 1)) {
                this.actual.onError(this.error);
            }
        }
        
        @Override
        public void cancel() {
            this.once = 1;
        }
        
        @Override
        public CoreSubscriber actual() {
            return this.actual;
        }
        
        @Nullable
        @Override
        public Object scanUnsafe(final Scannable.Attr key) {
            if (key == Scannable.Attr.ERROR) {
                return this.error;
            }
            if (key == Scannable.Attr.CANCELLED || key == Scannable.Attr.TERMINATED) {
                return this.once == 1;
            }
            if (key == Scannable.Attr.RUN_STYLE) {
                return Scannable.Attr.RunStyle.SYNC;
            }
            return super.scanUnsafe(key);
        }
        
        static {
            ONCE = AtomicIntegerFieldUpdater.newUpdater(ErrorSubscription.class, "once");
        }
    }
}
