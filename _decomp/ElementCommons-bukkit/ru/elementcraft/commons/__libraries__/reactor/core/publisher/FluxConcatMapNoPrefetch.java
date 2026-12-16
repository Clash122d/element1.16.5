// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.reactor.core.publisher;

import ru.elementcraft.commons.__libraries__.reactor.util.context.Context;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscriber;
import java.util.concurrent.Callable;
import ru.elementcraft.commons.__libraries__.reactor.util.annotation.Nullable;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscription;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import ru.elementcraft.commons.__libraries__.reactor.core.Scannable;
import ru.elementcraft.commons.__libraries__.reactor.core.CoreSubscriber;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Publisher;
import java.util.function.Function;

final class FluxConcatMapNoPrefetch<T, R> extends InternalFluxOperator<T, R>
{
    final Function<? super T, ? extends Publisher<? extends R>> mapper;
    final FluxConcatMap.ErrorMode errorMode;
    
    FluxConcatMapNoPrefetch(final Flux<? extends T> source, final Function<? super T, ? extends Publisher<? extends R>> mapper, final FluxConcatMap.ErrorMode errorMode) {
        super(source);
        this.mapper = Objects.requireNonNull(mapper, "mapper");
        this.errorMode = errorMode;
    }
    
    @Override
    public CoreSubscriber<? super T> subscribeOrReturn(final CoreSubscriber<? super R> actual) {
        if (FluxFlatMap.trySubscribeScalarMap((Publisher<?>)this.source, (CoreSubscriber<? super Object>)actual, (Function<? super Object, ? extends Publisher<?>>)this.mapper, false, true)) {
            return null;
        }
        return new FluxConcatMapNoPrefetchSubscriber<Object, Object>(actual, this.mapper, this.errorMode);
    }
    
    @Override
    public Object scanUnsafe(final Scannable.Attr key) {
        if (key == Scannable.Attr.RUN_STYLE) {
            return Scannable.Attr.RunStyle.SYNC;
        }
        return super.scanUnsafe(key);
    }
    
    @Override
    public int getPrefetch() {
        return 0;
    }
    
    static final class FluxConcatMapNoPrefetchSubscriber<T, R> implements FluxConcatMap.FluxConcatMapSupport<T, R>
    {
        volatile State state;
        static final AtomicReferenceFieldUpdater<FluxConcatMapNoPrefetchSubscriber, State> STATE;
        volatile Throwable error;
        static final AtomicReferenceFieldUpdater<FluxConcatMapNoPrefetchSubscriber, Throwable> ERROR;
        final CoreSubscriber<? super R> actual;
        final FluxConcatMap.ConcatMapInner<R> inner;
        final Function<? super T, ? extends Publisher<? extends R>> mapper;
        final FluxConcatMap.ErrorMode errorMode;
        Subscription upstream;
        
        FluxConcatMapNoPrefetchSubscriber(final CoreSubscriber<? super R> actual, final Function<? super T, ? extends Publisher<? extends R>> mapper, final FluxConcatMap.ErrorMode errorMode) {
            this.actual = actual;
            this.mapper = mapper;
            this.errorMode = errorMode;
            this.inner = new FluxConcatMap.ConcatMapInner<R>(this);
            FluxConcatMapNoPrefetchSubscriber.STATE.lazySet(this, State.INITIAL);
        }
        
        @Nullable
        @Override
        public Object scanUnsafe(final Scannable.Attr key) {
            if (key == Scannable.Attr.PARENT) {
                return this.upstream;
            }
            if (key == Scannable.Attr.TERMINATED) {
                return this.state == State.TERMINATED;
            }
            if (key == Scannable.Attr.CANCELLED) {
                return this.state == State.CANCELLED;
            }
            if (key == Scannable.Attr.DELAY_ERROR) {
                return this.errorMode != FluxConcatMap.ErrorMode.IMMEDIATE;
            }
            if (key == Scannable.Attr.RUN_STYLE) {
                return Scannable.Attr.RunStyle.SYNC;
            }
            return super.scanUnsafe(key);
        }
        
        @Override
        public CoreSubscriber<? super R> actual() {
            return this.actual;
        }
        
        @Override
        public void onSubscribe(final Subscription s) {
            if (Operators.validate(this.upstream, s)) {
                this.upstream = s;
                this.actual.onSubscribe(this);
            }
        }
        
        @Override
        public void onNext(final T t) {
            if (!FluxConcatMapNoPrefetchSubscriber.STATE.compareAndSet(this, State.REQUESTED, State.ACTIVE)) {
                switch (this.state) {
                    case CANCELLED: {
                        Operators.onDiscard(t, this.currentContext());
                        break;
                    }
                    case TERMINATED: {
                        Operators.onNextDropped(t, this.currentContext());
                        break;
                    }
                }
                return;
            }
            try {
                Publisher<? extends R> p = (Publisher<? extends R>)this.mapper.apply(t);
                Objects.requireNonNull(p, "The mapper returned a null Publisher");
                if (p instanceof Callable) {
                    final Callable<R> callable = (Callable)p;
                    final R result = callable.call();
                    if (result == null) {
                        this.innerComplete();
                        return;
                    }
                    if (this.inner.isUnbounded()) {
                        this.actual.onNext(result);
                        this.innerComplete();
                        return;
                    }
                    this.inner.set(new FluxConcatMap.WeakScalarSubscription<Object>(result, this.inner));
                }
                else {
                    p = Operators.toFluxOrMono(p);
                    p.subscribe((Subscriber<? super R>)this.inner);
                }
            }
            catch (final Throwable e) {
                final Context ctx = this.actual.currentContext();
                Operators.onDiscard(t, ctx);
                if (!this.maybeOnError(Operators.onNextError(t, e, ctx), ctx, this.upstream)) {
                    this.innerComplete();
                }
            }
        }
        
        @Override
        public void onError(final Throwable t) {
            final Context ctx = this.currentContext();
            if (!this.maybeOnError(t, ctx, this.inner)) {
                this.onComplete();
            }
        }
        
        @Override
        public void onComplete() {
            State previousState = this.state;
            while (true) {
                switch (previousState) {
                    case INITIAL:
                    case REQUESTED: {
                        if (!FluxConcatMapNoPrefetchSubscriber.STATE.compareAndSet(this, previousState, State.TERMINATED)) {
                            break;
                        }
                        final Throwable ex = this.error;
                        if (ex != null) {
                            this.actual.onError(ex);
                            return;
                        }
                        this.actual.onComplete();
                        return;
                    }
                    case ACTIVE: {
                        if (!FluxConcatMapNoPrefetchSubscriber.STATE.compareAndSet(this, previousState, State.LAST_ACTIVE)) {
                            break;
                        }
                        return;
                    }
                    default: {
                        return;
                    }
                }
                previousState = this.state;
            }
        }
        
        @Override
        public synchronized void innerNext(final R value) {
            switch (this.state) {
                case ACTIVE:
                case LAST_ACTIVE: {
                    this.actual.onNext(value);
                    break;
                }
                default: {
                    Operators.onDiscard(value, this.currentContext());
                    break;
                }
            }
        }
        
        @Override
        public void innerComplete() {
            State previousState = this.state;
            while (true) {
                switch (previousState) {
                    case ACTIVE: {
                        if (!FluxConcatMapNoPrefetchSubscriber.STATE.compareAndSet(this, previousState, State.REQUESTED)) {
                            break;
                        }
                        this.upstream.request(1L);
                        return;
                    }
                    case LAST_ACTIVE: {
                        if (!FluxConcatMapNoPrefetchSubscriber.STATE.compareAndSet(this, previousState, State.TERMINATED)) {
                            break;
                        }
                        final Throwable ex = this.error;
                        if (ex != null) {
                            this.actual.onError(ex);
                            return;
                        }
                        this.actual.onComplete();
                        return;
                    }
                    default: {
                        return;
                    }
                }
                previousState = this.state;
            }
        }
        
        @Override
        public void innerError(final Throwable e) {
            final Context ctx = this.currentContext();
            if (!this.maybeOnError(Operators.onNextInnerError(e, ctx, null), ctx, this.upstream)) {
                this.innerComplete();
            }
        }
        
        private boolean maybeOnError(@Nullable final Throwable e, final Context ctx, final Subscription subscriptionToCancel) {
            if (e == null) {
                return false;
            }
            if (!FluxConcatMapNoPrefetchSubscriber.ERROR.compareAndSet(this, null, e)) {
                Operators.onErrorDropped(e, ctx);
            }
            if (this.errorMode == FluxConcatMap.ErrorMode.END) {
                return false;
            }
            State previousState = this.state;
            while (true) {
                switch (previousState) {
                    case CANCELLED:
                    case TERMINATED: {
                        return true;
                    }
                    default: {
                        if (!FluxConcatMapNoPrefetchSubscriber.STATE.compareAndSet(this, previousState, State.TERMINATED)) {
                            previousState = this.state;
                            continue;
                        }
                        subscriptionToCancel.cancel();
                        synchronized (this) {
                            this.actual.onError(this.error);
                        }
                        return true;
                    }
                }
            }
        }
        
        @Override
        public void request(final long n) {
            if (FluxConcatMapNoPrefetchSubscriber.STATE.compareAndSet(this, State.INITIAL, State.REQUESTED)) {
                this.upstream.request(1L);
            }
            this.inner.request(n);
        }
        
        @Override
        public void cancel() {
            switch (FluxConcatMapNoPrefetchSubscriber.STATE.getAndSet(this, State.CANCELLED)) {
                case CANCELLED: {
                    break;
                }
                case TERMINATED: {
                    this.inner.cancel();
                    break;
                }
                default: {
                    this.inner.cancel();
                    this.upstream.cancel();
                    break;
                }
            }
        }
        
        static {
            STATE = AtomicReferenceFieldUpdater.newUpdater(FluxConcatMapNoPrefetchSubscriber.class, State.class, "state");
            ERROR = AtomicReferenceFieldUpdater.newUpdater(FluxConcatMapNoPrefetchSubscriber.class, Throwable.class, "error");
        }
        
        enum State
        {
            INITIAL, 
            REQUESTED, 
            ACTIVE, 
            LAST_ACTIVE, 
            TERMINATED, 
            CANCELLED;
        }
    }
}
