// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.reactor.core.publisher;

import ru.elementcraft.commons.__libraries__.reactor.util.context.Context;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import ru.elementcraft.commons.__libraries__.reactor.core.Exceptions;
import java.util.stream.Stream;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import ru.elementcraft.commons.__libraries__.reactor.core.Fuseable;
import ru.elementcraft.commons.__libraries__.reactor.core.Scannable;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscription;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscriber;
import ru.elementcraft.commons.__libraries__.reactor.core.CoreSubscriber;
import ru.elementcraft.commons.__libraries__.reactor.util.annotation.Nullable;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Publisher;

final class MonoWhen extends Mono<Void> implements SourceProducer<Void>
{
    final boolean delayError;
    final Publisher<?>[] sources;
    final Iterable<? extends Publisher<?>> sourcesIterable;
    
    MonoWhen(final boolean delayError, final Publisher<?>... sources) {
        this.delayError = delayError;
        this.sources = Objects.requireNonNull(sources, "sources");
        this.sourcesIterable = null;
    }
    
    MonoWhen(final boolean delayError, final Iterable<? extends Publisher<?>> sourcesIterable) {
        this.delayError = delayError;
        this.sources = null;
        this.sourcesIterable = Objects.requireNonNull(sourcesIterable, "sourcesIterable");
    }
    
    @Nullable
    Mono<Void> whenAdditionalSource(final Publisher<?> source) {
        final Publisher[] oldSources = this.sources;
        if (oldSources != null) {
            final int oldLen = oldSources.length;
            final Publisher<?>[] newSources = new Publisher[oldLen + 1];
            System.arraycopy(oldSources, 0, newSources, 0, oldLen);
            newSources[oldLen] = source;
            return new MonoWhen(this.delayError, newSources);
        }
        return null;
    }
    
    @Override
    public void subscribe(final CoreSubscriber<? super Void> actual) {
        int n = 0;
        Publisher<?>[] a;
        if (this.sources != null) {
            a = this.sources;
            n = a.length;
        }
        else {
            a = new Publisher[8];
            for (final Publisher<?> m : this.sourcesIterable) {
                if (n == a.length) {
                    final Publisher<?>[] b = new Publisher[n + (n >> 2)];
                    System.arraycopy(a, 0, b, 0, n);
                    a = b;
                }
                a[n++] = m;
            }
        }
        if (n == 0) {
            Operators.complete(actual);
            return;
        }
        Operators.toFluxOrMono(a);
        final WhenCoordinator parent = new WhenCoordinator(a, actual, n, this.delayError);
        actual.onSubscribe(parent);
    }
    
    @Override
    public Object scanUnsafe(final Scannable.Attr key) {
        if (key == Scannable.Attr.DELAY_ERROR) {
            return this.delayError;
        }
        if (key == Scannable.Attr.RUN_STYLE) {
            return Scannable.Attr.RunStyle.SYNC;
        }
        return super.scanUnsafe(key);
    }
    
    static final class WhenCoordinator implements InnerProducer<Void>, Fuseable, QueueSubscription<Void>
    {
        final CoreSubscriber<? super Void> actual;
        final Publisher<?>[] sources;
        final WhenInner[] subscribers;
        final boolean delayError;
        volatile long state;
        static final AtomicLongFieldUpdater<WhenCoordinator> STATE;
        static final long INTERRUPTED_FLAG = Long.MIN_VALUE;
        static final long REQUESTED_ONCE_FLAG = 4611686018427387904L;
        static final long MAX_SIGNALS_VALUE = 2147483647L;
        
        WhenCoordinator(final Publisher<?>[] sources, final CoreSubscriber<? super Void> actual, final int n, final boolean delayError) {
            this.sources = sources;
            this.actual = actual;
            this.delayError = delayError;
            this.subscribers = new WhenInner[n];
            for (int i = 0; i < n; ++i) {
                this.subscribers[i] = new WhenInner(this);
            }
        }
        
        @Override
        public CoreSubscriber<? super Void> actual() {
            return this.actual;
        }
        
        @Nullable
        @Override
        public Object scanUnsafe(final Scannable.Attr key) {
            if (key == Scannable.Attr.TERMINATED) {
                return deliveredSignals(this.state) == this.subscribers.length;
            }
            if (key == Scannable.Attr.BUFFERED) {
                return this.subscribers.length;
            }
            if (key == Scannable.Attr.DELAY_ERROR) {
                return this.delayError;
            }
            if (key == Scannable.Attr.RUN_STYLE) {
                return Scannable.Attr.RunStyle.SYNC;
            }
            if (key == Scannable.Attr.CANCELLED) {
                final long state = this.state;
                return isInterrupted(state) && deliveredSignals(state) != this.subscribers.length;
            }
            return super.scanUnsafe(key);
        }
        
        @Override
        public Stream<? extends Scannable> inners() {
            return Stream.of((Scannable[])this.subscribers);
        }
        
        boolean signal() {
            final WhenInner[] a = this.subscribers;
            final int n = a.length;
            final long previousState = markDeliveredSignal(this);
            final int deliveredSignals = deliveredSignals(previousState);
            if (isInterrupted(previousState) || deliveredSignals == n) {
                return false;
            }
            if (deliveredSignals + 1 != n) {
                return true;
            }
            Throwable error = null;
            Throwable compositeError = null;
            for (int i = 0; i < a.length; ++i) {
                final WhenInner m = a[i];
                final Throwable e = m.error;
                if (e != null) {
                    if (compositeError != null) {
                        compositeError.addSuppressed(e);
                    }
                    else if (error != null) {
                        compositeError = Exceptions.multiple(error, e);
                    }
                    else {
                        error = e;
                    }
                }
            }
            if (compositeError != null) {
                this.actual.onError(compositeError);
            }
            else if (error != null) {
                this.actual.onError(error);
            }
            else {
                this.actual.onComplete();
            }
            return true;
        }
        
        @Override
        public void request(final long n) {
            final long previousState = markRequestedOnce(this);
            if (isRequestedOnce(previousState) || isInterrupted(previousState)) {
                return;
            }
            final Publisher<?>[] sources = this.sources;
            final WhenInner[] subs = this.subscribers;
            for (int i = 0; i < this.subscribers.length; ++i) {
                sources[i].subscribe(subs[i]);
            }
        }
        
        @Override
        public void cancel() {
            final long previousState = markInterrupted(this);
            if (isInterrupted(previousState) || !isRequestedOnce(previousState) || deliveredSignals(previousState) == this.subscribers.length) {
                return;
            }
            for (final WhenInner ms : this.subscribers) {
                ms.cancel();
            }
        }
        
        void cancelExcept(final WhenInner source) {
            for (final WhenInner ms : this.subscribers) {
                if (ms != source) {
                    ms.cancel();
                }
            }
        }
        
        @Override
        public int requestFusion(final int requestedMode) {
            return 0;
        }
        
        @Override
        public Void poll() {
            return null;
        }
        
        @Override
        public int size() {
            return 0;
        }
        
        @Override
        public boolean isEmpty() {
            return true;
        }
        
        @Override
        public void clear() {
        }
        
        static long markRequestedOnce(final WhenCoordinator instance) {
            while (true) {
                final long state = instance.state;
                if (isInterrupted(state) || isRequestedOnce(state)) {
                    return state;
                }
                final long nextState = state | 0x4000000000000000L;
                if (WhenCoordinator.STATE.compareAndSet(instance, state, nextState)) {
                    return state;
                }
            }
        }
        
        static long markDeliveredSignal(final WhenCoordinator instance) {
            final int n = instance.subscribers.length;
            while (true) {
                final long state = instance.state;
                if (isInterrupted(state) || n == deliveredSignals(state)) {
                    return state;
                }
                final long nextState = state + 1L;
                if (WhenCoordinator.STATE.compareAndSet(instance, state, nextState)) {
                    return state;
                }
            }
        }
        
        static long markForceTerminated(final WhenCoordinator instance) {
            final int n = instance.subscribers.length;
            while (true) {
                final long state = instance.state;
                if (isInterrupted(state) || n == deliveredSignals(state)) {
                    return state;
                }
                final long nextState = (state & 0xFFFFFFFF80000000L) | (long)n | Long.MIN_VALUE;
                if (WhenCoordinator.STATE.compareAndSet(instance, state, nextState)) {
                    return state;
                }
            }
        }
        
        static long markInterrupted(final WhenCoordinator instance) {
            final int n = instance.subscribers.length;
            while (true) {
                final long state = instance.state;
                if (isInterrupted(state) || n == deliveredSignals(state)) {
                    return state;
                }
                final long nextState = state | Long.MIN_VALUE;
                if (WhenCoordinator.STATE.compareAndSet(instance, state, nextState)) {
                    return state;
                }
            }
        }
        
        static boolean isRequestedOnce(final long state) {
            return (state & 0x4000000000000000L) == 0x4000000000000000L;
        }
        
        static int deliveredSignals(final long state) {
            return (int)(state & 0x7FFFFFFFL);
        }
        
        static boolean isInterrupted(final long state) {
            return (state & Long.MIN_VALUE) == Long.MIN_VALUE;
        }
        
        static {
            STATE = AtomicLongFieldUpdater.newUpdater(WhenCoordinator.class, "state");
        }
    }
    
    static final class WhenInner implements InnerConsumer<Object>
    {
        final WhenCoordinator parent;
        volatile Subscription s;
        static final AtomicReferenceFieldUpdater<WhenInner, Subscription> S;
        Throwable error;
        
        WhenInner(final WhenCoordinator parent) {
            this.parent = parent;
        }
        
        @Nullable
        @Override
        public Object scanUnsafe(final Scannable.Attr key) {
            if (key == Scannable.Attr.CANCELLED) {
                return this.s == Operators.cancelledSubscription();
            }
            if (key == Scannable.Attr.PARENT) {
                return this.s;
            }
            if (key == Scannable.Attr.ACTUAL) {
                return this.parent;
            }
            if (key == Scannable.Attr.ERROR) {
                return this.error;
            }
            if (key == Scannable.Attr.RUN_STYLE) {
                return Scannable.Attr.RunStyle.SYNC;
            }
            return null;
        }
        
        @Override
        public Context currentContext() {
            return this.parent.actual.currentContext();
        }
        
        @Override
        public void onSubscribe(final Subscription s) {
            if (Operators.setOnce(WhenInner.S, this, s)) {
                s.request(Long.MAX_VALUE);
            }
        }
        
        @Override
        public void onNext(final Object t) {
            Operators.onDiscard(t, this.currentContext());
        }
        
        @Override
        public void onError(final Throwable t) {
            this.error = t;
            if (this.parent.delayError) {
                if (!this.parent.signal()) {
                    Operators.onErrorDropped(t, this.parent.actual.currentContext());
                }
            }
            else {
                final long previousState = WhenCoordinator.markForceTerminated(this.parent);
                if (WhenCoordinator.isInterrupted(previousState)) {
                    return;
                }
                this.parent.cancelExcept(this);
                this.parent.actual.onError(t);
            }
        }
        
        @Override
        public void onComplete() {
            this.parent.signal();
        }
        
        void cancel() {
            Operators.terminate(WhenInner.S, this);
        }
        
        static {
            S = AtomicReferenceFieldUpdater.newUpdater(WhenInner.class, Subscription.class, "s");
        }
    }
}
