// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.reactor.core.publisher;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import ru.elementcraft.commons.__libraries__.reactor.util.context.Context;
import java.util.Collection;
import java.util.Arrays;
import ru.elementcraft.commons.__libraries__.reactor.core.Exceptions;
import java.util.stream.Stream;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import ru.elementcraft.commons.__libraries__.reactor.core.Fuseable;
import ru.elementcraft.commons.__libraries__.reactor.core.Scannable;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscription;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Publisher;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscriber;
import ru.elementcraft.commons.__libraries__.reactor.core.CoreSubscriber;
import ru.elementcraft.commons.__libraries__.reactor.util.annotation.Nullable;
import java.util.Objects;
import java.util.function.BiFunction;
import java.util.function.Function;

final class MonoZip<T, R> extends Mono<R> implements SourceProducer<R>
{
    final boolean delayError;
    final Mono<?>[] sources;
    final Iterable<? extends Mono<?>> sourcesIterable;
    final Function<? super Object[], ? extends R> zipper;
    
     <U> MonoZip(final boolean delayError, final Mono<? extends T> p1, final Mono<? extends U> p2, final BiFunction<? super T, ? super U, ? extends R> zipper2) {
        this(delayError, (Function)new FluxZip.PairwiseZipper(new BiFunction[] { Objects.requireNonNull(zipper2, "zipper2") }), (Mono[])new Mono[] { Objects.requireNonNull(p1, "p1"), Objects.requireNonNull(p2, "p2") });
    }
    
    MonoZip(final boolean delayError, final Function<? super Object[], ? extends R> zipper, final Mono<?>... sources) {
        this.delayError = delayError;
        this.zipper = Objects.requireNonNull(zipper, "zipper");
        this.sources = Objects.requireNonNull(sources, "sources");
        this.sourcesIterable = null;
    }
    
    MonoZip(final boolean delayError, final Function<? super Object[], ? extends R> zipper, final Iterable<? extends Mono<?>> sourcesIterable) {
        this.delayError = delayError;
        this.zipper = Objects.requireNonNull(zipper, "zipper");
        this.sources = null;
        this.sourcesIterable = Objects.requireNonNull(sourcesIterable, "sourcesIterable");
    }
    
    @Nullable
    Mono<R> zipAdditionalSource(final Mono source, final BiFunction zipper) {
        final Mono[] oldSources = this.sources;
        if (oldSources != null && this.zipper instanceof FluxZip.PairwiseZipper) {
            final int oldLen = oldSources.length;
            final Mono<?>[] newSources = new Mono[oldLen + 1];
            System.arraycopy(oldSources, 0, newSources, 0, oldLen);
            newSources[oldLen] = source;
            final Function<Object[], R> z = ((FluxZip.PairwiseZipper)this.zipper).then(zipper);
            return new MonoZip<Object, R>(this.delayError, (Function<? super Object[], ? extends R>)z, newSources);
        }
        return null;
    }
    
    @Override
    public void subscribe(final CoreSubscriber<? super R> actual) {
        int n = 0;
        Mono<?>[] a;
        if (this.sources != null) {
            a = this.sources;
            n = a.length;
        }
        else {
            a = new Mono[8];
            for (final Mono<?> m : this.sourcesIterable) {
                if (n == a.length) {
                    final Mono<?>[] b = new Mono[n + (n >> 2)];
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
        for (int i = 0; i < n; ++i) {
            a[i] = Mono.fromDirect((Publisher<?>)a[i]);
        }
        actual.onSubscribe(new ZipCoordinator<Object>(a, actual, n, this.delayError, this.zipper));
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
    
    static final class ZipCoordinator<R> implements InnerProducer<R>, Fuseable, QueueSubscription<R>
    {
        final Mono<?>[] sources;
        final ZipInner<R>[] subscribers;
        final CoreSubscriber<? super R> actual;
        final boolean delayError;
        final Function<? super Object[], ? extends R> zipper;
        volatile long state;
        static final AtomicLongFieldUpdater<ZipCoordinator> STATE;
        static final long INTERRUPTED_FLAG = Long.MIN_VALUE;
        static final long REQUESTED_ONCE_FLAG = 4611686018427387904L;
        static final long MAX_SIGNALS_VALUE = 2147483647L;
        
        ZipCoordinator(final Mono<?>[] sources, final CoreSubscriber<? super R> subscriber, final int n, final boolean delayError, final Function<? super Object[], ? extends R> zipper) {
            this.sources = sources;
            this.actual = subscriber;
            this.delayError = delayError;
            this.zipper = zipper;
            final ZipInner<R>[] ss = new ZipInner[n];
            this.subscribers = ss;
            for (int i = 0; i < n; ++i) {
                ss[i] = new ZipInner<R>(this);
            }
        }
        
        @Override
        public CoreSubscriber<? super R> actual() {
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
        public int requestFusion(final int requestedMode) {
            return 0;
        }
        
        @Override
        public void request(final long n) {
            final long previousState = markRequestedOnce((ZipCoordinator<Object>)this);
            if (isRequestedOnce(previousState) || isInterrupted(previousState)) {
                return;
            }
            final Mono<?>[] monos = this.sources;
            final ZipInner<R>[] subs = this.subscribers;
            for (int i = 0; i < this.subscribers.length; ++i) {
                monos[i].subscribe(subs[i]);
            }
        }
        
        @Override
        public Stream<? extends Scannable> inners() {
            return Stream.of((Scannable[])this.subscribers);
        }
        
        boolean signal() {
            final ZipInner<R>[] a = this.subscribers;
            final int n = a.length;
            final long previousState = markDeliveredSignal((ZipCoordinator<Object>)this);
            final int deliveredSignals = deliveredSignals(previousState);
            if (isInterrupted(previousState) || deliveredSignals == n) {
                return false;
            }
            if (deliveredSignals + 1 != n) {
                return true;
            }
            final Object[] o = new Object[n];
            Throwable error = null;
            Throwable compositeError = null;
            boolean hasEmpty = false;
            for (int i = 0; i < a.length; ++i) {
                final ZipInner<R> m = a[i];
                final Object v = m.value;
                if (v != null) {
                    o[i] = v;
                }
                else {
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
                    else {
                        hasEmpty = true;
                    }
                }
            }
            if (compositeError != null) {
                this.actual.onError(compositeError);
            }
            else if (error != null) {
                this.actual.onError(error);
            }
            else if (hasEmpty) {
                this.actual.onComplete();
            }
            else {
                R r;
                try {
                    r = Objects.requireNonNull((R)this.zipper.apply(o), "zipper produced a null value");
                }
                catch (final Throwable t) {
                    Operators.onDiscardMultiple(Arrays.asList(o), this.actual.currentContext());
                    this.actual.onError(Operators.onOperatorError(null, t, o, this.actual.currentContext()));
                    return true;
                }
                this.actual.onNext(r);
                this.actual.onComplete();
            }
            return true;
        }
        
        @Override
        public void cancel() {
            final long previousState = markInterrupted((ZipCoordinator<Object>)this);
            if (isInterrupted(previousState) || !isRequestedOnce(previousState) || deliveredSignals(previousState) == this.subscribers.length) {
                return;
            }
            final Context context = this.actual.currentContext();
            for (final ZipInner<R> ms : this.subscribers) {
                if (ms.cancel()) {
                    Operators.onDiscard(ms.value, context);
                }
            }
        }
        
        void cancelExcept(final ZipInner<R> source) {
            final Context context = this.actual.currentContext();
            for (final ZipInner<R> ms : this.subscribers) {
                if (ms != source && ms.cancel()) {
                    Operators.onDiscard(ms.value, context);
                }
            }
        }
        
        @Override
        public R poll() {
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
        
        static <T> long markRequestedOnce(final ZipCoordinator<T> instance) {
            while (true) {
                final long state = instance.state;
                if (isInterrupted(state) || isRequestedOnce(state)) {
                    return state;
                }
                final long nextState = state | 0x4000000000000000L;
                if (ZipCoordinator.STATE.compareAndSet(instance, state, nextState)) {
                    return state;
                }
            }
        }
        
        static <T> long markDeliveredSignal(final ZipCoordinator<T> instance) {
            final int n = instance.subscribers.length;
            while (true) {
                final long state = instance.state;
                if (isInterrupted(state) || n == deliveredSignals(state)) {
                    return state;
                }
                final long nextState = state + 1L;
                if (ZipCoordinator.STATE.compareAndSet(instance, state, nextState)) {
                    return state;
                }
            }
        }
        
        static <T> long markForceTerminated(final ZipCoordinator<T> instance) {
            final int n = instance.subscribers.length;
            while (true) {
                final long state = instance.state;
                if (isInterrupted(state) || n == deliveredSignals(state)) {
                    return state;
                }
                final long nextState = (state & 0xFFFFFFFF80000000L) | (long)n | Long.MIN_VALUE;
                if (ZipCoordinator.STATE.compareAndSet(instance, state, nextState)) {
                    return state;
                }
            }
        }
        
        static <T> long markInterrupted(final ZipCoordinator<T> instance) {
            final int n = instance.subscribers.length;
            while (true) {
                final long state = instance.state;
                if (isInterrupted(state) || n == deliveredSignals(state)) {
                    return state;
                }
                final long nextState = state | Long.MIN_VALUE;
                if (ZipCoordinator.STATE.compareAndSet(instance, state, nextState)) {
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
            STATE = AtomicLongFieldUpdater.newUpdater(ZipCoordinator.class, "state");
        }
    }
    
    static final class ZipInner<R> implements InnerConsumer<Object>
    {
        final ZipCoordinator<R> parent;
        volatile Subscription s;
        static final AtomicReferenceFieldUpdater<ZipInner, Subscription> S;
        Object value;
        Throwable error;
        
        ZipInner(final ZipCoordinator<R> parent) {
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
            if (Operators.setOnce(ZipInner.S, this, s)) {
                s.request(Long.MAX_VALUE);
            }
        }
        
        @Override
        public void onNext(final Object t) {
            if (this.value == null) {
                this.value = t;
                this.parent.signal();
                final Subscription a = this.s;
                if (a != Operators.cancelledSubscription() && ZipInner.S.compareAndSet(this, a, Operators.cancelledSubscription())) {
                    return;
                }
                Operators.onDiscard(t, this.parent.actual.currentContext());
            }
        }
        
        @Override
        public void onError(final Throwable t) {
            if (this.value != null) {
                Operators.onErrorDropped(t, this.parent.actual.currentContext());
                return;
            }
            this.error = t;
            if (this.parent.delayError) {
                if (!this.parent.signal()) {
                    Operators.onErrorDropped(t, this.parent.actual.currentContext());
                }
            }
            else {
                final long previousState = ZipCoordinator.markForceTerminated(this.parent);
                if (ZipCoordinator.isInterrupted(previousState)) {
                    return;
                }
                this.parent.cancelExcept(this);
                this.parent.actual.onError(t);
            }
        }
        
        @Override
        public void onComplete() {
            if (this.value != null) {
                return;
            }
            if (this.parent.delayError) {
                this.parent.signal();
            }
            else {
                final long previousState = ZipCoordinator.markForceTerminated(this.parent);
                if (ZipCoordinator.isInterrupted(previousState)) {
                    return;
                }
                this.parent.cancelExcept(this);
                this.parent.actual.onComplete();
            }
        }
        
        boolean cancel() {
            return !Operators.terminate(ZipInner.S, this);
        }
        
        static {
            S = AtomicReferenceFieldUpdater.newUpdater(ZipInner.class, Subscription.class, "s");
        }
    }
}
