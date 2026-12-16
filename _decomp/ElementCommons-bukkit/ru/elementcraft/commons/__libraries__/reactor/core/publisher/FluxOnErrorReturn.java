// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.reactor.core.publisher;

import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscription;
import ru.elementcraft.commons.__libraries__.reactor.core.Scannable;
import ru.elementcraft.commons.__libraries__.reactor.core.CoreSubscriber;
import ru.elementcraft.commons.__libraries__.reactor.util.annotation.Nullable;
import java.util.function.Predicate;

final class FluxOnErrorReturn<T> extends InternalFluxOperator<T, T>
{
    @Nullable
    final Predicate<? super Throwable> resumableErrorPredicate;
    @Nullable
    final T fallbackValue;
    
    FluxOnErrorReturn(final Flux<? extends T> source, @Nullable final Predicate<? super Throwable> predicate, @Nullable final T value) {
        super(source);
        this.resumableErrorPredicate = predicate;
        this.fallbackValue = value;
    }
    
    @Override
    public CoreSubscriber<? super T> subscribeOrReturn(final CoreSubscriber<? super T> actual) {
        return new ReturnSubscriber<Object>(actual, this.resumableErrorPredicate, this.fallbackValue, false);
    }
    
    @Override
    public Object scanUnsafe(final Scannable.Attr key) {
        if (key == Scannable.Attr.RUN_STYLE) {
            return Scannable.Attr.RunStyle.SYNC;
        }
        return super.scanUnsafe(key);
    }
    
    static final class ReturnSubscriber<T> implements InnerOperator<T, T>
    {
        private static final byte STATE_CANCELLED = -3;
        private static final byte STATE_TERMINATED = -2;
        private static final byte STATE_PENDING_FALLBACK = -1;
        final CoreSubscriber<? super T> actual;
        final boolean trackRequestWhenFallbackDeferred;
        Subscription s;
        @Nullable
        final Predicate<? super Throwable> resumableErrorPredicate;
        @Nullable
        final T fallbackValue;
        volatile long requested;
        static final AtomicLongFieldUpdater<ReturnSubscriber> REQUESTED;
        
        ReturnSubscriber(final CoreSubscriber<? super T> actual, @Nullable final Predicate<? super Throwable> predicate, @Nullable final T value, final boolean trackRequestWhenFallbackDeferred) {
            this.actual = actual;
            this.resumableErrorPredicate = predicate;
            this.fallbackValue = value;
            this.trackRequestWhenFallbackDeferred = trackRequestWhenFallbackDeferred;
        }
        
        @Override
        public void onSubscribe(final Subscription s) {
            if (Operators.validate(this.s, s)) {
                this.s = s;
                this.actual.onSubscribe(this);
            }
        }
        
        @Override
        public CoreSubscriber<? super T> actual() {
            return this.actual;
        }
        
        void producedOne() {
            long r;
            do {
                r = ReturnSubscriber.REQUESTED.get(this);
                if (r == Long.MAX_VALUE || r <= 0L) {
                    return;
                }
            } while (!ReturnSubscriber.REQUESTED.compareAndSet(this, r, r - 1L));
        }
        
        @Override
        public void cancel() {
            if (ReturnSubscriber.REQUESTED.getAndSet(this, -3L) != -3L) {
                this.s.cancel();
            }
        }
        
        @Override
        public void request(final long n) {
            while (true) {
                final long r = ReturnSubscriber.REQUESTED.get(this);
                if (r == Long.MAX_VALUE || r < -1L) {
                    return;
                }
                if (r == -1L) {
                    if (ReturnSubscriber.REQUESTED.compareAndSet(this, r, -2L)) {
                        if (this.fallbackValue != null) {
                            this.actual.onNext(this.fallbackValue);
                        }
                        this.actual.onComplete();
                        if (this.trackRequestWhenFallbackDeferred) {
                            this.s.request(n);
                            this.s.cancel();
                        }
                    }
                    return;
                }
                final long u = Operators.addCap(r, n);
                if (ReturnSubscriber.REQUESTED.compareAndSet(this, r, u)) {
                    this.s.request(n);
                }
            }
        }
        
        @Override
        public void onNext(final T t) {
            this.producedOne();
            this.actual.onNext(t);
        }
        
        @Override
        public void onComplete() {
            if (this.requested != -3L) {
                ReturnSubscriber.REQUESTED.set(this, -2L);
                this.actual.onComplete();
            }
        }
        
        @Override
        public void onError(final Throwable t) {
            final boolean shouldResume = this.resumableErrorPredicate == null || this.resumableErrorPredicate.test(t);
            if (!shouldResume) {
                if (this.requested != -3L) {
                    ReturnSubscriber.REQUESTED.set(this, -2L);
                    this.actual.onError(t);
                }
                return;
            }
            if (this.fallbackValue == null) {
                if (this.requested != -3L) {
                    ReturnSubscriber.REQUESTED.set(this, -2L);
                    this.actual.onComplete();
                }
                return;
            }
            long r = this.requested;
            if (r > 0L) {
                ReturnSubscriber.REQUESTED.set(this, -2L);
                this.actual.onNext(this.fallbackValue);
                this.actual.onComplete();
                return;
            }
            if (!ReturnSubscriber.REQUESTED.compareAndSet(this, 0L, -1L)) {
                r = this.requested;
                if (r > 0L) {
                    ReturnSubscriber.REQUESTED.set(this, -2L);
                    this.actual.onNext(this.fallbackValue);
                    this.actual.onComplete();
                }
            }
        }
        
        @Override
        public Object scanUnsafe(final Scannable.Attr key) {
            if (key == Scannable.Attr.RUN_STYLE) {
                return Scannable.Attr.RunStyle.SYNC;
            }
            if (key == Scannable.Attr.PARENT) {
                return this.s;
            }
            final long r = this.requested;
            if (key == Scannable.Attr.CANCELLED) {
                return r == -3L;
            }
            if (key == Scannable.Attr.TERMINATED) {
                return r == -2L;
            }
            if (key == Scannable.Attr.REQUESTED_FROM_DOWNSTREAM) {
                return (r > 0L) ? r : 0L;
            }
            return super.scanUnsafe(key);
        }
        
        static {
            REQUESTED = AtomicLongFieldUpdater.newUpdater(ReturnSubscriber.class, "requested");
        }
    }
}
