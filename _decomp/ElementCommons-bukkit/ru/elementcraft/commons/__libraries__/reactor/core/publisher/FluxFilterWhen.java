// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.reactor.core.publisher;

import java.util.stream.Stream;
import ru.elementcraft.commons.__libraries__.reactor.util.annotation.Nullable;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscriber;
import java.util.concurrent.Callable;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.reactor.core.Exceptions;
import ru.elementcraft.commons.__libraries__.reactor.util.concurrent.Queues;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscription;
import ru.elementcraft.commons.__libraries__.reactor.util.context.Context;
import java.util.concurrent.atomic.AtomicReferenceArray;
import ru.elementcraft.commons.__libraries__.reactor.core.Scannable;
import ru.elementcraft.commons.__libraries__.reactor.core.CoreSubscriber;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Publisher;
import java.util.function.Function;

class FluxFilterWhen<T> extends InternalFluxOperator<T, T>
{
    final Function<? super T, ? extends Publisher<Boolean>> asyncPredicate;
    final int bufferSize;
    
    FluxFilterWhen(final Flux<T> source, final Function<? super T, ? extends Publisher<Boolean>> asyncPredicate, final int bufferSize) {
        super(source);
        this.asyncPredicate = asyncPredicate;
        this.bufferSize = bufferSize;
    }
    
    @Override
    public CoreSubscriber<? super T> subscribeOrReturn(final CoreSubscriber<? super T> actual) {
        return new FluxFilterWhenSubscriber<Object>(actual, this.asyncPredicate, this.bufferSize);
    }
    
    @Override
    public Object scanUnsafe(final Scannable.Attr key) {
        if (key == Scannable.Attr.RUN_STYLE) {
            return Scannable.Attr.RunStyle.SYNC;
        }
        return super.scanUnsafe(key);
    }
    
    static final class FluxFilterWhenSubscriber<T> implements InnerOperator<T, T>
    {
        final Function<? super T, ? extends Publisher<Boolean>> asyncPredicate;
        final int bufferSize;
        final AtomicReferenceArray<T> toFilter;
        final CoreSubscriber<? super T> actual;
        final Context ctx;
        int consumed;
        long consumerIndex;
        long emitted;
        Boolean innerResult;
        long producerIndex;
        Subscription upstream;
        volatile boolean cancelled;
        volatile FilterWhenInner current;
        volatile boolean done;
        volatile Throwable error;
        volatile long requested;
        volatile int state;
        volatile int wip;
        static final AtomicReferenceFieldUpdater<FluxFilterWhenSubscriber, Throwable> ERROR;
        static final AtomicLongFieldUpdater<FluxFilterWhenSubscriber> REQUESTED;
        static final AtomicIntegerFieldUpdater<FluxFilterWhenSubscriber> WIP;
        static final AtomicReferenceFieldUpdater<FluxFilterWhenSubscriber, FilterWhenInner> CURRENT;
        static final FilterWhenInner INNER_CANCELLED;
        static final int STATE_FRESH = 0;
        static final int STATE_RUNNING = 1;
        static final int STATE_RESULT = 2;
        
        FluxFilterWhenSubscriber(final CoreSubscriber<? super T> actual, final Function<? super T, ? extends Publisher<Boolean>> asyncPredicate, final int bufferSize) {
            this.actual = actual;
            this.ctx = actual.currentContext();
            this.toFilter = new AtomicReferenceArray<T>(Queues.ceilingNextPowerOfTwo(bufferSize));
            this.asyncPredicate = asyncPredicate;
            this.bufferSize = bufferSize;
        }
        
        @Override
        public final CoreSubscriber<? super T> actual() {
            return this.actual;
        }
        
        @Override
        public void onNext(final T t) {
            final long pi = this.producerIndex;
            final int m = this.toFilter.length() - 1;
            final int offset = (int)pi & m;
            this.toFilter.lazySet(offset, t);
            this.producerIndex = pi + 1L;
            this.drain();
        }
        
        @Override
        public void onError(final Throwable t) {
            FluxFilterWhenSubscriber.ERROR.set(this, t);
            this.done = true;
            this.drain();
        }
        
        @Override
        public void onComplete() {
            this.done = true;
            this.drain();
        }
        
        @Override
        public void request(final long n) {
            if (Operators.validate(n)) {
                Operators.addCap(FluxFilterWhenSubscriber.REQUESTED, this, n);
                this.drain();
            }
        }
        
        @Override
        public void cancel() {
            if (!this.cancelled) {
                this.cancelled = true;
                this.upstream.cancel();
                this.cancelInner();
                if (FluxFilterWhenSubscriber.WIP.getAndIncrement(this) == 0) {
                    this.clear();
                }
            }
        }
        
        void cancelInner() {
            FilterWhenInner a = FluxFilterWhenSubscriber.CURRENT.get(this);
            if (a != FluxFilterWhenSubscriber.INNER_CANCELLED) {
                a = FluxFilterWhenSubscriber.CURRENT.getAndSet(this, FluxFilterWhenSubscriber.INNER_CANCELLED);
                if (a != null && a != FluxFilterWhenSubscriber.INNER_CANCELLED) {
                    a.cancel();
                }
            }
        }
        
        void clear() {
            for (int n = this.toFilter.length(), i = 0; i < n; ++i) {
                final T old = this.toFilter.getAndSet(i, null);
                Operators.onDiscard(old, this.ctx);
            }
            this.innerResult = null;
        }
        
        @Override
        public void onSubscribe(final Subscription s) {
            if (Operators.validate(this.upstream, s)) {
                this.upstream = s;
                this.actual.onSubscribe(this);
                s.request(this.bufferSize);
            }
        }
        
        void drain() {
            if (FluxFilterWhenSubscriber.WIP.getAndIncrement(this) != 0) {
                return;
            }
            int missed = 1;
            final int limit = Operators.unboundedOrLimit(this.bufferSize);
            long e = this.emitted;
            long ci = this.consumerIndex;
            int f = this.consumed;
            final int m = this.toFilter.length() - 1;
            final Subscriber<? super T> a = this.actual;
            while (true) {
                final long r = this.requested;
                while (e != r) {
                    if (this.cancelled) {
                        this.clear();
                        return;
                    }
                    final boolean d = this.done;
                    final int offset = (int)ci & m;
                    final T t = this.toFilter.get(offset);
                    final boolean empty = t == null;
                    if (d && empty) {
                        final Throwable ex = Exceptions.terminate(FluxFilterWhenSubscriber.ERROR, this);
                        if (ex == null) {
                            a.onComplete();
                        }
                        else {
                            a.onError(ex);
                        }
                        return;
                    }
                    if (empty) {
                        break;
                    }
                    final int s = this.state;
                    if (s == 0) {
                        Publisher<Boolean> p;
                        try {
                            p = Objects.requireNonNull((Publisher<Boolean>)this.asyncPredicate.apply(t), "The asyncPredicate returned a null value");
                        }
                        catch (final Throwable ex2) {
                            Exceptions.throwIfFatal(ex2);
                            Exceptions.addThrowable(FluxFilterWhenSubscriber.ERROR, this, ex2);
                            p = null;
                        }
                        if (p != null) {
                            if (p instanceof Callable) {
                                Boolean u;
                                try {
                                    u = ((Callable)p).call();
                                }
                                catch (final Throwable ex3) {
                                    Exceptions.throwIfFatal(ex3);
                                    Exceptions.addThrowable(FluxFilterWhenSubscriber.ERROR, this, ex3);
                                    u = null;
                                }
                                if (u != null && u) {
                                    a.onNext(t);
                                    ++e;
                                }
                                else {
                                    Operators.onDiscard(t, this.ctx);
                                }
                            }
                            else {
                                final FilterWhenInner inner = new FilterWhenInner(this, !(p instanceof Mono));
                                if (FluxFilterWhenSubscriber.CURRENT.compareAndSet(this, null, inner)) {
                                    this.state = 1;
                                    p = Operators.toFluxOrMono(p);
                                    p.subscribe(inner);
                                    break;
                                }
                            }
                        }
                        final T old = this.toFilter.getAndSet(offset, null);
                        Operators.onDiscard(old, this.ctx);
                        ++ci;
                        if (++f != limit) {
                            continue;
                        }
                        f = 0;
                        this.upstream.request(limit);
                    }
                    else {
                        if (s != 2) {
                            break;
                        }
                        final Boolean u2 = this.innerResult;
                        this.innerResult = null;
                        if (u2 != null && u2) {
                            a.onNext(t);
                            ++e;
                        }
                        else {
                            Operators.onDiscard(t, this.ctx);
                        }
                        this.toFilter.lazySet(offset, null);
                        ++ci;
                        if (++f == limit) {
                            f = 0;
                            this.upstream.request(limit);
                        }
                        this.state = 0;
                    }
                }
                if (e == r) {
                    if (this.cancelled) {
                        this.clear();
                        return;
                    }
                    final boolean d = this.done;
                    final int offset = (int)ci & m;
                    final T t = this.toFilter.get(offset);
                    final boolean empty = t == null;
                    if (d && empty) {
                        final Throwable ex = Exceptions.terminate(FluxFilterWhenSubscriber.ERROR, this);
                        if (ex == null) {
                            a.onComplete();
                        }
                        else {
                            a.onError(ex);
                        }
                        return;
                    }
                }
                final int w = this.wip;
                if (missed == w) {
                    this.consumed = f;
                    this.consumerIndex = ci;
                    this.emitted = e;
                    missed = FluxFilterWhenSubscriber.WIP.addAndGet(this, -missed);
                    if (missed == 0) {
                        return;
                    }
                    continue;
                }
                else {
                    missed = w;
                }
            }
        }
        
        void clearCurrent() {
            final FilterWhenInner c = this.current;
            if (c != FluxFilterWhenSubscriber.INNER_CANCELLED) {
                FluxFilterWhenSubscriber.CURRENT.compareAndSet(this, c, null);
            }
        }
        
        void innerResult(final Boolean item) {
            this.innerResult = item;
            this.state = 2;
            this.clearCurrent();
            this.drain();
        }
        
        void innerError(final Throwable ex) {
            Exceptions.addThrowable(FluxFilterWhenSubscriber.ERROR, this, ex);
            this.state = 2;
            this.clearCurrent();
            this.drain();
        }
        
        void innerComplete() {
            this.state = 2;
            this.clearCurrent();
            this.drain();
        }
        
        @Nullable
        @Override
        public Object scanUnsafe(final Scannable.Attr key) {
            if (key == Scannable.Attr.PARENT) {
                return this.upstream;
            }
            if (key == Scannable.Attr.TERMINATED) {
                return this.done;
            }
            if (key == Scannable.Attr.CANCELLED) {
                return this.cancelled;
            }
            if (key == Scannable.Attr.ERROR) {
                return this.error;
            }
            if (key == Scannable.Attr.REQUESTED_FROM_DOWNSTREAM) {
                return this.requested;
            }
            if (key == Scannable.Attr.CAPACITY) {
                return this.toFilter.length();
            }
            if (key == Scannable.Attr.LARGE_BUFFERED) {
                return this.producerIndex - this.consumerIndex;
            }
            if (key == Scannable.Attr.BUFFERED) {
                final long realBuffered = this.producerIndex - this.consumerIndex;
                if (realBuffered <= 2147483647L) {
                    return (int)realBuffered;
                }
                return Integer.MIN_VALUE;
            }
            else {
                if (key == Scannable.Attr.PREFETCH) {
                    return this.bufferSize;
                }
                if (key == Scannable.Attr.RUN_STYLE) {
                    return Scannable.Attr.RunStyle.SYNC;
                }
                return super.scanUnsafe(key);
            }
        }
        
        @Override
        public Stream<? extends Scannable> inners() {
            final FilterWhenInner c = this.current;
            return (c == null) ? Stream.empty() : Stream.of(c);
        }
        
        static {
            ERROR = AtomicReferenceFieldUpdater.newUpdater(FluxFilterWhenSubscriber.class, Throwable.class, "error");
            REQUESTED = AtomicLongFieldUpdater.newUpdater(FluxFilterWhenSubscriber.class, "requested");
            WIP = AtomicIntegerFieldUpdater.newUpdater(FluxFilterWhenSubscriber.class, "wip");
            CURRENT = AtomicReferenceFieldUpdater.newUpdater(FluxFilterWhenSubscriber.class, FilterWhenInner.class, "current");
            INNER_CANCELLED = new FilterWhenInner(null, false);
        }
    }
    
    static final class FilterWhenInner implements InnerConsumer<Boolean>
    {
        final FluxFilterWhenSubscriber<?> parent;
        final boolean cancelOnNext;
        boolean done;
        volatile Subscription sub;
        static final AtomicReferenceFieldUpdater<FilterWhenInner, Subscription> SUB;
        
        FilterWhenInner(final FluxFilterWhenSubscriber<?> parent, final boolean cancelOnNext) {
            this.parent = parent;
            this.cancelOnNext = cancelOnNext;
        }
        
        @Override
        public Context currentContext() {
            return this.parent.currentContext();
        }
        
        @Override
        public void onSubscribe(final Subscription s) {
            if (Operators.setOnce(FilterWhenInner.SUB, this, s)) {
                s.request(Long.MAX_VALUE);
            }
        }
        
        @Override
        public void onNext(final Boolean t) {
            if (!this.done) {
                if (this.cancelOnNext) {
                    this.sub.cancel();
                }
                this.done = true;
                this.parent.innerResult(t);
            }
        }
        
        @Override
        public void onError(final Throwable t) {
            if (!this.done) {
                this.done = true;
                this.parent.innerError(t);
            }
            else {
                Operators.onErrorDropped(t, this.parent.currentContext());
            }
        }
        
        @Override
        public void onComplete() {
            if (!this.done) {
                this.done = true;
                this.parent.innerComplete();
            }
        }
        
        void cancel() {
            Operators.terminate(FilterWhenInner.SUB, this);
        }
        
        @Nullable
        @Override
        public Object scanUnsafe(final Scannable.Attr key) {
            if (key == Scannable.Attr.PARENT) {
                return this.parent;
            }
            if (key == Scannable.Attr.ACTUAL) {
                return this.sub;
            }
            if (key == Scannable.Attr.CANCELLED) {
                return this.sub == Operators.cancelledSubscription();
            }
            if (key == Scannable.Attr.TERMINATED) {
                return this.done;
            }
            if (key == Scannable.Attr.PREFETCH) {
                return Integer.MAX_VALUE;
            }
            if (key == Scannable.Attr.REQUESTED_FROM_DOWNSTREAM) {
                return this.done ? 0 : 1;
            }
            if (key == Scannable.Attr.RUN_STYLE) {
                return Scannable.Attr.RunStyle.SYNC;
            }
            return null;
        }
        
        static {
            SUB = AtomicReferenceFieldUpdater.newUpdater(FilterWhenInner.class, Subscription.class, "sub");
        }
    }
}
