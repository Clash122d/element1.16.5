// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.reactor.core.publisher;

import ru.elementcraft.commons.__libraries__.reactor.util.annotation.Nullable;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscription;
import ru.elementcraft.commons.__libraries__.reactor.util.context.Context;
import ru.elementcraft.commons.__libraries__.reactor.core.Scannable;
import ru.elementcraft.commons.__libraries__.reactor.core.CoreSubscriber;
import java.util.Objects;
import java.util.function.Consumer;

final class FluxOnBackpressureDrop<T> extends InternalFluxOperator<T, T>
{
    static final Consumer<Object> NOOP;
    final Consumer<? super T> onDrop;
    
    FluxOnBackpressureDrop(final Flux<? extends T> source) {
        super(source);
        this.onDrop = FluxOnBackpressureDrop.NOOP;
    }
    
    FluxOnBackpressureDrop(final Flux<? extends T> source, final Consumer<? super T> onDrop) {
        super(source);
        this.onDrop = Objects.requireNonNull(onDrop, "onDrop");
    }
    
    @Override
    public int getPrefetch() {
        return Integer.MAX_VALUE;
    }
    
    @Override
    public CoreSubscriber<? super T> subscribeOrReturn(final CoreSubscriber<? super T> actual) {
        return new DropSubscriber<Object>(actual, this.onDrop);
    }
    
    @Override
    public Object scanUnsafe(final Scannable.Attr key) {
        if (key == Scannable.Attr.RUN_STYLE) {
            return Scannable.Attr.RunStyle.SYNC;
        }
        return super.scanUnsafe(key);
    }
    
    static {
        NOOP = (t -> {});
    }
    
    static final class DropSubscriber<T> implements InnerOperator<T, T>
    {
        final CoreSubscriber<? super T> actual;
        final Context ctx;
        final Consumer<? super T> onDrop;
        Subscription s;
        volatile long requested;
        static final AtomicLongFieldUpdater<DropSubscriber> REQUESTED;
        boolean done;
        
        DropSubscriber(final CoreSubscriber<? super T> actual, final Consumer<? super T> onDrop) {
            this.actual = actual;
            this.ctx = actual.currentContext();
            this.onDrop = onDrop;
        }
        
        @Override
        public void request(final long n) {
            if (Operators.validate(n)) {
                Operators.addCap(DropSubscriber.REQUESTED, this, n);
            }
        }
        
        @Override
        public void cancel() {
            this.s.cancel();
        }
        
        @Override
        public void onSubscribe(final Subscription s) {
            if (Operators.validate(this.s, s)) {
                this.s = s;
                this.actual.onSubscribe(this);
                s.request(Long.MAX_VALUE);
            }
        }
        
        @Override
        public void onNext(final T t) {
            if (this.done) {
                try {
                    this.onDrop.accept(t);
                }
                catch (final Throwable e) {
                    Operators.onErrorDropped(e, this.ctx);
                }
                Operators.onDiscard(t, this.ctx);
                return;
            }
            final long r = this.requested;
            if (r != 0L) {
                this.actual.onNext(t);
                if (r != Long.MAX_VALUE) {
                    Operators.produced(DropSubscriber.REQUESTED, this, 1L);
                }
            }
            else {
                try {
                    this.onDrop.accept(t);
                }
                catch (final Throwable e2) {
                    this.onError(Operators.onOperatorError(this.s, e2, t, this.ctx));
                }
                Operators.onDiscard(t, this.ctx);
            }
        }
        
        @Override
        public void onError(final Throwable t) {
            if (this.done) {
                Operators.onErrorDropped(t, this.actual.currentContext());
                return;
            }
            this.done = true;
            this.actual.onError(t);
        }
        
        @Override
        public void onComplete() {
            if (this.done) {
                return;
            }
            this.done = true;
            this.actual.onComplete();
        }
        
        @Override
        public CoreSubscriber<? super T> actual() {
            return this.actual;
        }
        
        @Nullable
        @Override
        public Object scanUnsafe(final Scannable.Attr key) {
            if (key == Scannable.Attr.PARENT) {
                return this.s;
            }
            if (key == Scannable.Attr.REQUESTED_FROM_DOWNSTREAM) {
                return this.requested;
            }
            if (key == Scannable.Attr.TERMINATED) {
                return this.done;
            }
            if (key == Scannable.Attr.PREFETCH) {
                return Integer.MAX_VALUE;
            }
            if (key == Scannable.Attr.RUN_STYLE) {
                return Scannable.Attr.RunStyle.SYNC;
            }
            return super.scanUnsafe(key);
        }
        
        static {
            REQUESTED = AtomicLongFieldUpdater.newUpdater(DropSubscriber.class, "requested");
        }
    }
}
