// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.reactor.core.publisher;

import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscriber;
import java.util.concurrent.Callable;
import java.util.stream.Stream;
import ru.elementcraft.commons.__libraries__.reactor.core.Fuseable;
import ru.elementcraft.commons.__libraries__.reactor.util.annotation.Nullable;
import ru.elementcraft.commons.__libraries__.reactor.core.Exceptions;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscription;
import ru.elementcraft.commons.__libraries__.reactor.util.context.Context;
import ru.elementcraft.commons.__libraries__.reactor.core.Scannable;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.reactor.core.CoreSubscriber;
import java.util.Queue;
import java.util.function.Supplier;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Publisher;
import java.util.function.Function;

final class FluxConcatMap<T, R> extends InternalFluxOperator<T, R>
{
    final Function<? super T, ? extends Publisher<? extends R>> mapper;
    final Supplier<? extends Queue<T>> queueSupplier;
    final int prefetch;
    final ErrorMode errorMode;
    
    static <T, R> CoreSubscriber<T> subscriber(final CoreSubscriber<? super R> s, final Function<? super T, ? extends Publisher<? extends R>> mapper, final Supplier<? extends Queue<T>> queueSupplier, final int prefetch, final ErrorMode errorMode) {
        switch (errorMode) {
            case BOUNDARY: {
                return new ConcatMapDelayed<T, Object>(s, mapper, queueSupplier, prefetch, false);
            }
            case END: {
                return new ConcatMapDelayed<T, Object>(s, mapper, queueSupplier, prefetch, true);
            }
            default: {
                return new ConcatMapImmediate<T, Object>(s, mapper, queueSupplier, prefetch);
            }
        }
    }
    
    FluxConcatMap(final Flux<? extends T> source, final Function<? super T, ? extends Publisher<? extends R>> mapper, final Supplier<? extends Queue<T>> queueSupplier, final int prefetch, final ErrorMode errorMode) {
        super(source);
        if (prefetch <= 0) {
            throw new IllegalArgumentException("prefetch > 0 required but it was " + prefetch);
        }
        this.mapper = Objects.requireNonNull(mapper, "mapper");
        this.queueSupplier = Objects.requireNonNull(queueSupplier, "queueSupplier");
        this.prefetch = prefetch;
        this.errorMode = Objects.requireNonNull(errorMode, "errorMode");
    }
    
    @Override
    public int getPrefetch() {
        return this.prefetch;
    }
    
    @Override
    public CoreSubscriber<? super T> subscribeOrReturn(final CoreSubscriber<? super R> actual) {
        if (FluxFlatMap.trySubscribeScalarMap((Publisher<?>)this.source, (CoreSubscriber<? super Object>)actual, (Function<? super Object, ? extends Publisher<?>>)this.mapper, false, true)) {
            return null;
        }
        return subscriber((CoreSubscriber<? super Object>)actual, (Function<? super T, ? extends Publisher<?>>)this.mapper, (Supplier<? extends Queue<? super T>>)this.queueSupplier, this.prefetch, this.errorMode);
    }
    
    @Override
    public Object scanUnsafe(final Scannable.Attr key) {
        if (key == Scannable.Attr.RUN_STYLE) {
            return Scannable.Attr.RunStyle.SYNC;
        }
        return super.scanUnsafe(key);
    }
    
    enum ErrorMode
    {
        IMMEDIATE, 
        BOUNDARY, 
        END;
    }
    
    static final class ConcatMapImmediate<T, R> implements FluxConcatMapSupport<T, R>
    {
        final CoreSubscriber<? super R> actual;
        final Context ctx;
        final ConcatMapInner<R> inner;
        final Function<? super T, ? extends Publisher<? extends R>> mapper;
        final Supplier<? extends Queue<T>> queueSupplier;
        final int prefetch;
        final int limit;
        Subscription s;
        int consumed;
        volatile Queue<T> queue;
        volatile boolean done;
        volatile boolean cancelled;
        volatile Throwable error;
        static final AtomicReferenceFieldUpdater<ConcatMapImmediate, Throwable> ERROR;
        volatile boolean active;
        volatile int wip;
        static final AtomicIntegerFieldUpdater<ConcatMapImmediate> WIP;
        volatile int guard;
        static final AtomicIntegerFieldUpdater<ConcatMapImmediate> GUARD;
        int sourceMode;
        
        ConcatMapImmediate(final CoreSubscriber<? super R> actual, final Function<? super T, ? extends Publisher<? extends R>> mapper, final Supplier<? extends Queue<T>> queueSupplier, final int prefetch) {
            this.actual = actual;
            this.ctx = actual.currentContext();
            this.mapper = mapper;
            this.queueSupplier = queueSupplier;
            this.prefetch = prefetch;
            this.limit = Operators.unboundedOrLimit(prefetch);
            this.inner = new ConcatMapInner<R>(this);
        }
        
        @Nullable
        @Override
        public Object scanUnsafe(final Scannable.Attr key) {
            if (key == Scannable.Attr.PARENT) {
                return this.s;
            }
            if (key == Scannable.Attr.TERMINATED) {
                return this.done || this.error == Exceptions.TERMINATED;
            }
            if (key == Scannable.Attr.CANCELLED) {
                return this.cancelled;
            }
            if (key == Scannable.Attr.PREFETCH) {
                return this.prefetch;
            }
            if (key == Scannable.Attr.BUFFERED) {
                return (this.queue != null) ? this.queue.size() : 0;
            }
            if (key == Scannable.Attr.ERROR) {
                return this.error;
            }
            if (key == Scannable.Attr.RUN_STYLE) {
                return Scannable.Attr.RunStyle.SYNC;
            }
            return super.scanUnsafe(key);
        }
        
        @Override
        public void onSubscribe(final Subscription s) {
            if (Operators.validate(this.s, s)) {
                this.s = s;
                if (s instanceof Fuseable.QueueSubscription) {
                    final Fuseable.QueueSubscription<T> f = (Fuseable.QueueSubscription<T>)s;
                    final int m = f.requestFusion(7);
                    if (m == 1) {
                        this.sourceMode = 1;
                        this.queue = f;
                        this.done = true;
                        this.actual.onSubscribe(this);
                        this.drain();
                        return;
                    }
                    if (m == 2) {
                        this.sourceMode = 2;
                        this.queue = f;
                    }
                    else {
                        this.queue = (Queue)this.queueSupplier.get();
                    }
                }
                else {
                    this.queue = (Queue)this.queueSupplier.get();
                }
                this.actual.onSubscribe(this);
                s.request(Operators.unboundedOrPrefetch(this.prefetch));
            }
        }
        
        @Override
        public void onNext(final T t) {
            if (this.sourceMode == 2) {
                this.drain();
            }
            else if (!this.queue.offer(t)) {
                this.onError(Operators.onOperatorError(this.s, Exceptions.failWithOverflow("Queue is full: Reactive Streams source doesn't respect backpressure"), t, this.ctx));
                Operators.onDiscard(t, this.ctx);
            }
            else {
                this.drain();
            }
        }
        
        @Override
        public void onError(Throwable t) {
            if (Exceptions.addThrowable(ConcatMapImmediate.ERROR, this, t)) {
                this.inner.cancel();
                if (ConcatMapImmediate.GUARD.getAndIncrement(this) == 0) {
                    t = Exceptions.terminate(ConcatMapImmediate.ERROR, this);
                    if (t != Exceptions.TERMINATED) {
                        this.actual.onError(t);
                        Operators.onDiscardQueueWithClear(this.queue, this.ctx, null);
                    }
                }
            }
            else {
                Operators.onErrorDropped(t, this.ctx);
            }
        }
        
        @Override
        public void onComplete() {
            this.done = true;
            this.drain();
        }
        
        @Override
        public void innerNext(final R value) {
            if (this.guard == 0 && ConcatMapImmediate.GUARD.compareAndSet(this, 0, 1)) {
                this.actual.onNext(value);
                if (ConcatMapImmediate.GUARD.compareAndSet(this, 1, 0)) {
                    return;
                }
                final Throwable e = Exceptions.terminate(ConcatMapImmediate.ERROR, this);
                if (e != Exceptions.TERMINATED) {
                    this.actual.onError(e);
                }
            }
        }
        
        @Override
        public void innerComplete() {
            this.active = false;
            this.drain();
        }
        
        @Override
        public void innerError(Throwable e) {
            e = Operators.onNextInnerError(e, this.currentContext(), this.s);
            if (e != null) {
                if (Exceptions.addThrowable(ConcatMapImmediate.ERROR, this, e)) {
                    this.s.cancel();
                    if (ConcatMapImmediate.GUARD.getAndIncrement(this) == 0) {
                        e = Exceptions.terminate(ConcatMapImmediate.ERROR, this);
                        if (e != Exceptions.TERMINATED) {
                            this.actual.onError(e);
                            Operators.onDiscardQueueWithClear(this.queue, this.ctx, null);
                        }
                    }
                }
                else {
                    Operators.onErrorDropped(e, this.ctx);
                }
            }
            else {
                this.active = false;
                this.drain();
            }
        }
        
        @Override
        public CoreSubscriber<? super R> actual() {
            return this.actual;
        }
        
        @Override
        public void request(final long n) {
            this.inner.request(n);
        }
        
        @Override
        public void cancel() {
            if (!this.cancelled) {
                this.cancelled = true;
                this.inner.cancel();
                this.s.cancel();
                Operators.onDiscardQueueWithClear(this.queue, this.ctx, null);
            }
        }
        
        void drain() {
            if (ConcatMapImmediate.WIP.getAndIncrement(this) == 0) {
                while (!this.cancelled) {
                    if (!this.active) {
                        final boolean d = this.done;
                        T v;
                        try {
                            v = this.queue.poll();
                        }
                        catch (final Throwable e) {
                            this.actual.onError(Operators.onOperatorError(this.s, e, this.ctx));
                            return;
                        }
                        final boolean empty = v == null;
                        if (d && empty) {
                            this.actual.onComplete();
                            return;
                        }
                        if (!empty) {
                            Publisher<? extends R> p;
                            try {
                                p = Objects.requireNonNull((Publisher<? extends R>)this.mapper.apply(v), "The mapper returned a null Publisher");
                            }
                            catch (final Throwable e2) {
                                Operators.onDiscard(v, this.ctx);
                                final Throwable e_ = Operators.onNextError(v, e2, this.ctx, this.s);
                                if (e_ != null) {
                                    this.actual.onError(Operators.onOperatorError(this.s, e2, v, this.ctx));
                                    return;
                                }
                                continue;
                            }
                            if (this.sourceMode != 1) {
                                final int c = this.consumed + 1;
                                if (c == this.limit) {
                                    this.consumed = 0;
                                    this.s.request(c);
                                }
                                else {
                                    this.consumed = c;
                                }
                            }
                            if (p instanceof Callable) {
                                final Callable<R> callable = (Callable)p;
                                R vr;
                                try {
                                    vr = callable.call();
                                }
                                catch (final Throwable e3) {
                                    final Throwable e_2 = Operators.onNextError(v, e3, this.ctx, this.s);
                                    if (e_2 != null) {
                                        this.actual.onError(Operators.onOperatorError(this.s, e3, v, this.ctx));
                                        Operators.onDiscardQueueWithClear(this.queue, this.ctx, null);
                                        return;
                                    }
                                    continue;
                                }
                                if (vr == null) {
                                    continue;
                                }
                                if (this.inner.isUnbounded()) {
                                    if (this.guard != 0 || !ConcatMapImmediate.GUARD.compareAndSet(this, 0, 1)) {
                                        continue;
                                    }
                                    this.actual.onNext(vr);
                                    if (!ConcatMapImmediate.GUARD.compareAndSet(this, 1, 0)) {
                                        final Throwable e3 = Exceptions.terminate(ConcatMapImmediate.ERROR, this);
                                        if (e3 != Exceptions.TERMINATED) {
                                            this.actual.onError(e3);
                                        }
                                        return;
                                    }
                                    continue;
                                }
                                else {
                                    this.active = true;
                                    this.inner.set(new WeakScalarSubscription<Object>(vr, this.inner));
                                }
                            }
                            else {
                                this.active = true;
                                p = Operators.toFluxOrMono(p);
                                p.subscribe((Subscriber<? super R>)this.inner);
                            }
                        }
                    }
                    if (ConcatMapImmediate.WIP.decrementAndGet(this) == 0) {
                        return;
                    }
                }
            }
        }
        
        static {
            ERROR = AtomicReferenceFieldUpdater.newUpdater(ConcatMapImmediate.class, Throwable.class, "error");
            WIP = AtomicIntegerFieldUpdater.newUpdater(ConcatMapImmediate.class, "wip");
            GUARD = AtomicIntegerFieldUpdater.newUpdater(ConcatMapImmediate.class, "guard");
        }
    }
    
    static final class WeakScalarSubscription<T> implements Subscription
    {
        final CoreSubscriber<? super T> actual;
        final T value;
        boolean once;
        
        WeakScalarSubscription(final T value, final CoreSubscriber<? super T> actual) {
            this.value = value;
            this.actual = actual;
        }
        
        @Override
        public void request(final long n) {
            if (n > 0L && !this.once) {
                this.once = true;
                final Subscriber<? super T> a = this.actual;
                a.onNext(this.value);
                a.onComplete();
            }
        }
        
        @Override
        public void cancel() {
            Operators.onDiscard(this.value, this.actual.currentContext());
        }
    }
    
    static final class ConcatMapDelayed<T, R> implements FluxConcatMapSupport<T, R>
    {
        final CoreSubscriber<? super R> actual;
        final ConcatMapInner<R> inner;
        final Function<? super T, ? extends Publisher<? extends R>> mapper;
        final Supplier<? extends Queue<T>> queueSupplier;
        final int prefetch;
        final int limit;
        final boolean veryEnd;
        Subscription s;
        int consumed;
        volatile Queue<T> queue;
        volatile boolean done;
        volatile boolean cancelled;
        volatile Throwable error;
        static final AtomicReferenceFieldUpdater<ConcatMapDelayed, Throwable> ERROR;
        volatile boolean active;
        volatile int wip;
        static final AtomicIntegerFieldUpdater<ConcatMapDelayed> WIP;
        int sourceMode;
        
        ConcatMapDelayed(final CoreSubscriber<? super R> actual, final Function<? super T, ? extends Publisher<? extends R>> mapper, final Supplier<? extends Queue<T>> queueSupplier, final int prefetch, final boolean veryEnd) {
            this.actual = actual;
            this.mapper = mapper;
            this.queueSupplier = queueSupplier;
            this.prefetch = prefetch;
            this.limit = Operators.unboundedOrLimit(prefetch);
            this.veryEnd = veryEnd;
            this.inner = new ConcatMapInner<R>(this);
        }
        
        @Override
        public CoreSubscriber<? super R> actual() {
            return this.actual;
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
                return this.cancelled;
            }
            if (key == Scannable.Attr.PREFETCH) {
                return this.prefetch;
            }
            if (key == Scannable.Attr.BUFFERED) {
                return (this.queue != null) ? this.queue.size() : 0;
            }
            if (key == Scannable.Attr.ERROR) {
                return this.error;
            }
            if (key == Scannable.Attr.DELAY_ERROR) {
                return true;
            }
            if (key == Scannable.Attr.RUN_STYLE) {
                return Scannable.Attr.RunStyle.SYNC;
            }
            return super.scanUnsafe(key);
        }
        
        @Override
        public void onSubscribe(final Subscription s) {
            if (Operators.validate(this.s, s)) {
                this.s = s;
                if (s instanceof Fuseable.QueueSubscription) {
                    final Fuseable.QueueSubscription<T> f = (Fuseable.QueueSubscription<T>)s;
                    final int m = f.requestFusion(7);
                    if (m == 1) {
                        this.sourceMode = 1;
                        this.queue = f;
                        this.done = true;
                        this.actual.onSubscribe(this);
                        this.drain();
                        return;
                    }
                    if (m == 2) {
                        this.sourceMode = 2;
                        this.queue = f;
                    }
                    else {
                        this.queue = (Queue)this.queueSupplier.get();
                    }
                }
                else {
                    this.queue = (Queue)this.queueSupplier.get();
                }
                this.actual.onSubscribe(this);
                s.request(Operators.unboundedOrPrefetch(this.prefetch));
            }
        }
        
        @Override
        public void onNext(final T t) {
            if (this.sourceMode == 2) {
                this.drain();
            }
            else if (!this.queue.offer(t)) {
                final Context ctx = this.actual.currentContext();
                this.onError(Operators.onOperatorError(this.s, Exceptions.failWithOverflow("Queue is full: Reactive Streams source doesn't respect backpressure"), t, ctx));
                Operators.onDiscard(t, ctx);
            }
            else {
                this.drain();
            }
        }
        
        @Override
        public void onError(final Throwable t) {
            if (Exceptions.addThrowable(ConcatMapDelayed.ERROR, this, t)) {
                this.done = true;
                this.drain();
            }
            else {
                Operators.onErrorDropped(t, this.actual.currentContext());
            }
        }
        
        @Override
        public void onComplete() {
            this.done = true;
            this.drain();
        }
        
        @Override
        public void innerNext(final R value) {
            this.actual.onNext(value);
        }
        
        @Override
        public void innerComplete() {
            this.active = false;
            this.drain();
        }
        
        @Override
        public void innerError(Throwable e) {
            e = Operators.onNextInnerError(e, this.currentContext(), this.s);
            if (e != null) {
                if (Exceptions.addThrowable(ConcatMapDelayed.ERROR, this, e)) {
                    if (!this.veryEnd) {
                        this.s.cancel();
                        this.done = true;
                    }
                    this.active = false;
                    this.drain();
                }
                else {
                    Operators.onErrorDropped(e, this.actual.currentContext());
                }
            }
            else {
                this.active = false;
            }
        }
        
        @Override
        public void request(final long n) {
            this.inner.request(n);
        }
        
        @Override
        public void cancel() {
            if (!this.cancelled) {
                this.cancelled = true;
                this.inner.cancel();
                this.s.cancel();
                Operators.onDiscardQueueWithClear(this.queue, this.actual.currentContext(), null);
            }
        }
        
        void drain() {
            if (ConcatMapDelayed.WIP.getAndIncrement(this) == 0) {
                Context ctx = null;
                while (!this.cancelled) {
                    if (!this.active) {
                        final boolean d = this.done;
                        if (d && !this.veryEnd) {
                            Throwable ex = this.error;
                            if (ex != null) {
                                ex = Exceptions.terminate(ConcatMapDelayed.ERROR, this);
                                if (ex != Exceptions.TERMINATED) {
                                    this.actual.onError(ex);
                                }
                                return;
                            }
                        }
                        T v;
                        try {
                            v = this.queue.poll();
                        }
                        catch (final Throwable e) {
                            this.actual.onError(Operators.onOperatorError(this.s, e, this.actual.currentContext()));
                            return;
                        }
                        final boolean empty = v == null;
                        if (d && empty) {
                            final Throwable ex2 = Exceptions.terminate(ConcatMapDelayed.ERROR, this);
                            if (ex2 != null && ex2 != Exceptions.TERMINATED) {
                                this.actual.onError(ex2);
                            }
                            else {
                                this.actual.onComplete();
                            }
                            return;
                        }
                        if (!empty) {
                            Publisher<? extends R> p;
                            try {
                                p = Objects.requireNonNull((Publisher<? extends R>)this.mapper.apply(v), "The mapper returned a null Publisher");
                            }
                            catch (final Throwable e2) {
                                if (ctx == null) {
                                    ctx = this.actual.currentContext();
                                }
                                Operators.onDiscard(v, ctx);
                                final Throwable e_ = Operators.onNextError(v, e2, ctx, this.s);
                                if (e_ != null) {
                                    this.actual.onError(Operators.onOperatorError(this.s, e2, v, ctx));
                                    return;
                                }
                                continue;
                            }
                            if (this.sourceMode != 1) {
                                final int c = this.consumed + 1;
                                if (c == this.limit) {
                                    this.consumed = 0;
                                    this.s.request(c);
                                }
                                else {
                                    this.consumed = c;
                                }
                            }
                            if (p instanceof Callable) {
                                final Callable<R> supplier = (Callable)p;
                                R vr;
                                try {
                                    vr = supplier.call();
                                }
                                catch (final Throwable e3) {
                                    if (ctx == null) {
                                        ctx = this.actual.currentContext();
                                    }
                                    final Throwable e_2 = Operators.onNextError(v, e3, ctx);
                                    if (e_2 == null) {
                                        continue;
                                    }
                                    if (this.veryEnd && Exceptions.addThrowable(ConcatMapDelayed.ERROR, this, e_2)) {
                                        continue;
                                    }
                                    this.actual.onError(Operators.onOperatorError(this.s, e_2, v, ctx));
                                    return;
                                }
                                if (vr == null) {
                                    continue;
                                }
                                if (this.inner.isUnbounded()) {
                                    this.actual.onNext(vr);
                                    continue;
                                }
                                this.active = true;
                                this.inner.set(new WeakScalarSubscription<Object>(vr, this.inner));
                            }
                            else {
                                this.active = true;
                                p = Operators.toFluxOrMono(p);
                                p.subscribe((Subscriber<? super R>)this.inner);
                            }
                        }
                    }
                    if (ConcatMapDelayed.WIP.decrementAndGet(this) == 0) {
                        return;
                    }
                }
            }
        }
        
        static {
            ERROR = AtomicReferenceFieldUpdater.newUpdater(ConcatMapDelayed.class, Throwable.class, "error");
            WIP = AtomicIntegerFieldUpdater.newUpdater(ConcatMapDelayed.class, "wip");
        }
    }
    
    static final class ConcatMapInner<R> extends Operators.MultiSubscriptionSubscriber<R, R>
    {
        final FluxConcatMapSupport<?, R> parent;
        long produced;
        
        ConcatMapInner(final FluxConcatMapSupport<?, R> parent) {
            super(Operators.emptySubscriber());
            this.parent = parent;
        }
        
        @Override
        public Context currentContext() {
            return this.parent.currentContext();
        }
        
        @Nullable
        @Override
        public Object scanUnsafe(final Scannable.Attr key) {
            if (key == Scannable.Attr.ACTUAL) {
                return this.parent;
            }
            if (key == Scannable.Attr.RUN_STYLE) {
                return Scannable.Attr.RunStyle.SYNC;
            }
            return super.scanUnsafe(key);
        }
        
        @Override
        public void onNext(final R t) {
            ++this.produced;
            this.parent.innerNext(t);
        }
        
        @Override
        public void onError(final Throwable t) {
            final long p = this.produced;
            if (p != 0L) {
                this.produced = 0L;
                this.produced(p);
            }
            this.parent.innerError(t);
        }
        
        @Override
        public void onComplete() {
            final long p = this.produced;
            if (p != 0L) {
                this.produced = 0L;
                this.produced(p);
            }
            this.parent.innerComplete();
        }
    }
    
    interface FluxConcatMapSupport<I, T> extends InnerOperator<I, T>
    {
        void innerNext(final T p0);
        
        void innerComplete();
        
        void innerError(final Throwable p0);
    }
}
