// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.reactor.core.publisher;

import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscriber;
import java.util.Queue;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscription;
import java.util.function.BooleanSupplier;
import java.util.AbstractQueue;
import ru.elementcraft.commons.__libraries__.reactor.core.Scannable;
import ru.elementcraft.commons.__libraries__.reactor.core.CoreSubscriber;
import ru.elementcraft.commons.__libraries__.reactor.util.annotation.Nullable;
import java.util.function.Supplier;
import java.util.function.Function;

final class FluxMapSignal<T, R> extends InternalFluxOperator<T, R>
{
    final Function<? super T, ? extends R> mapperNext;
    final Function<? super Throwable, ? extends R> mapperError;
    final Supplier<? extends R> mapperComplete;
    
    FluxMapSignal(final Flux<? extends T> source, @Nullable final Function<? super T, ? extends R> mapperNext, @Nullable final Function<? super Throwable, ? extends R> mapperError, @Nullable final Supplier<? extends R> mapperComplete) {
        super(source);
        if (mapperNext == null && mapperError == null && mapperComplete == null) {
            throw new IllegalArgumentException("Map Signal needs at least one valid mapper");
        }
        this.mapperNext = mapperNext;
        this.mapperError = mapperError;
        this.mapperComplete = mapperComplete;
    }
    
    @Override
    public CoreSubscriber<? super T> subscribeOrReturn(final CoreSubscriber<? super R> actual) {
        return new FluxMapSignalSubscriber<Object, Object>(actual, this.mapperNext, this.mapperError, this.mapperComplete);
    }
    
    @Override
    public Object scanUnsafe(final Scannable.Attr key) {
        if (key == Scannable.Attr.RUN_STYLE) {
            return Scannable.Attr.RunStyle.SYNC;
        }
        return super.scanUnsafe(key);
    }
    
    static final class FluxMapSignalSubscriber<T, R> extends AbstractQueue<R> implements InnerOperator<T, R>, BooleanSupplier
    {
        final CoreSubscriber<? super R> actual;
        final Function<? super T, ? extends R> mapperNext;
        final Function<? super Throwable, ? extends R> mapperError;
        final Supplier<? extends R> mapperComplete;
        boolean done;
        Subscription s;
        R value;
        volatile long requested;
        static final AtomicLongFieldUpdater<FluxMapSignalSubscriber> REQUESTED;
        volatile boolean cancelled;
        long produced;
        
        FluxMapSignalSubscriber(final CoreSubscriber<? super R> actual, @Nullable final Function<? super T, ? extends R> mapperNext, @Nullable final Function<? super Throwable, ? extends R> mapperError, @Nullable final Supplier<? extends R> mapperComplete) {
            this.actual = actual;
            this.mapperNext = mapperNext;
            this.mapperError = mapperError;
            this.mapperComplete = mapperComplete;
        }
        
        @Override
        public void onSubscribe(final Subscription s) {
            if (Operators.validate(this.s, s)) {
                this.s = s;
                this.actual.onSubscribe(this);
                if (this.mapperNext == null) {
                    s.request(Long.MAX_VALUE);
                }
            }
        }
        
        @Override
        public void onNext(final T t) {
            if (this.done) {
                Operators.onNextDropped(t, this.actual.currentContext());
                return;
            }
            if (this.mapperNext == null) {
                return;
            }
            R v;
            try {
                v = (R)this.mapperNext.apply(t);
                if (v == null) {
                    throw new NullPointerException("The mapper [" + this.mapperNext.getClass().getName() + "] returned a null value.");
                }
            }
            catch (final Throwable e) {
                this.done = true;
                this.actual.onError(Operators.onOperatorError(this.s, e, t, this.actual.currentContext()));
                return;
            }
            ++this.produced;
            this.actual.onNext(v);
        }
        
        @Override
        public void onError(final Throwable t) {
            if (this.done) {
                Operators.onErrorDropped(t, this.actual.currentContext());
                return;
            }
            this.done = true;
            if (this.mapperError == null) {
                this.actual.onError(t);
                return;
            }
            R v;
            try {
                v = (R)this.mapperError.apply(t);
                if (v == null) {
                    throw new NullPointerException("The mapper [" + this.mapperError.getClass().getName() + "] returned a null value.");
                }
            }
            catch (final Throwable e) {
                this.done = true;
                this.actual.onError(Operators.onOperatorError(this.s, e, t, this.actual.currentContext()));
                return;
            }
            this.value = v;
            final long p = this.produced;
            if (p != 0L) {
                Operators.addCap(FluxMapSignalSubscriber.REQUESTED, this, -p);
            }
            DrainUtils.postComplete((CoreSubscriber<? super Object>)this.actual, (Queue<Object>)this, FluxMapSignalSubscriber.REQUESTED, this, this);
        }
        
        @Override
        public void onComplete() {
            if (this.done) {
                return;
            }
            this.done = true;
            if (this.mapperComplete == null) {
                this.actual.onComplete();
                return;
            }
            R v;
            try {
                v = (R)this.mapperComplete.get();
                if (v == null) {
                    throw new NullPointerException("The mapper [" + this.mapperComplete.getClass().getName() + "] returned a null value.");
                }
            }
            catch (final Throwable e) {
                this.done = true;
                this.actual.onError(Operators.onOperatorError(this.s, e, this.actual.currentContext()));
                return;
            }
            this.value = v;
            final long p = this.produced;
            if (p != 0L) {
                Operators.addCap(FluxMapSignalSubscriber.REQUESTED, this, -p);
            }
            DrainUtils.postComplete((CoreSubscriber<? super Object>)this.actual, (Queue<Object>)this, FluxMapSignalSubscriber.REQUESTED, this, this);
        }
        
        @Override
        public CoreSubscriber<? super R> actual() {
            return this.actual;
        }
        
        @Override
        public void request(final long n) {
            if (Operators.validate(n) && !DrainUtils.postCompleteRequest(n, (Subscriber<? super Object>)this.actual, (Queue<Object>)this, FluxMapSignalSubscriber.REQUESTED, this, this)) {
                this.s.request(n);
            }
        }
        
        @Override
        public boolean offer(final R e) {
            throw new UnsupportedOperationException();
        }
        
        @Nullable
        @Override
        public R poll() {
            final R v = this.value;
            if (v != null) {
                this.value = null;
                return v;
            }
            return null;
        }
        
        @Nullable
        @Override
        public Object scanUnsafe(final Scannable.Attr key) {
            if (key == Scannable.Attr.PARENT) {
                return this.s;
            }
            if (key == Scannable.Attr.TERMINATED) {
                return this.done;
            }
            if (key == Scannable.Attr.CANCELLED) {
                return this.getAsBoolean();
            }
            if (key == Scannable.Attr.REQUESTED_FROM_DOWNSTREAM) {
                return this.requested;
            }
            if (key == Scannable.Attr.BUFFERED) {
                return this.size();
            }
            if (key == Scannable.Attr.RUN_STYLE) {
                return Scannable.Attr.RunStyle.SYNC;
            }
            return super.scanUnsafe(key);
        }
        
        @Nullable
        @Override
        public R peek() {
            return this.value;
        }
        
        @Override
        public boolean getAsBoolean() {
            return this.cancelled;
        }
        
        @Override
        public void cancel() {
            this.cancelled = true;
            this.s.cancel();
        }
        
        @Override
        public Iterator<R> iterator() {
            throw new UnsupportedOperationException();
        }
        
        @Override
        public int size() {
            return (this.value != null) ? 1 : 0;
        }
        
        static {
            REQUESTED = AtomicLongFieldUpdater.newUpdater(FluxMapSignalSubscriber.class, "requested");
        }
    }
}
