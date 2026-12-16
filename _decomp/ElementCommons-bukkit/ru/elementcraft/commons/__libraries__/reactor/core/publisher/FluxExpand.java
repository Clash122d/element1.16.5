// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.reactor.core.publisher;

import ru.elementcraft.commons.__libraries__.reactor.util.context.Context;
import java.util.ArrayDeque;
import ru.elementcraft.commons.__libraries__.reactor.core.CorePublisher;
import java.util.Deque;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import ru.elementcraft.commons.__libraries__.reactor.util.annotation.Nullable;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscriber;
import ru.elementcraft.commons.__libraries__.reactor.core.Exceptions;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.reactor.util.concurrent.Queues;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.Queue;
import ru.elementcraft.commons.__libraries__.reactor.core.Scannable;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscription;
import ru.elementcraft.commons.__libraries__.reactor.core.CoreSubscriber;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Publisher;
import java.util.function.Function;

final class FluxExpand<T> extends InternalFluxOperator<T, T>
{
    final boolean breadthFirst;
    final Function<? super T, ? extends Publisher<? extends T>> expander;
    final int capacityHint;
    
    FluxExpand(final Flux<T> source, final Function<? super T, ? extends Publisher<? extends T>> expander, final boolean breadthFirst, final int capacityHint) {
        super(source);
        this.expander = expander;
        this.breadthFirst = breadthFirst;
        this.capacityHint = capacityHint;
    }
    
    @Override
    public CoreSubscriber<? super T> subscribeOrReturn(final CoreSubscriber<? super T> s) {
        if (this.breadthFirst) {
            final ExpandBreathSubscriber<T> parent = new ExpandBreathSubscriber<T>(s, this.expander, this.capacityHint);
            parent.queue.offer((Publisher<? extends T>)this.source);
            s.onSubscribe(parent);
            parent.drainQueue();
        }
        else {
            final ExpandDepthSubscription<T> parent2 = new ExpandDepthSubscription<T>(s, this.expander, this.capacityHint);
            parent2.source = (CorePublisher<? extends T>)this.source;
            s.onSubscribe(parent2);
        }
        return null;
    }
    
    @Override
    public Object scanUnsafe(final Scannable.Attr key) {
        if (key == Scannable.Attr.RUN_STYLE) {
            return Scannable.Attr.RunStyle.SYNC;
        }
        return super.scanUnsafe(key);
    }
    
    static final class ExpandBreathSubscriber<T> extends Operators.MultiSubscriptionSubscriber<T, T>
    {
        final Function<? super T, ? extends Publisher<? extends T>> expander;
        final Queue<Publisher<? extends T>> queue;
        volatile boolean active;
        volatile int wip;
        static final AtomicIntegerFieldUpdater<ExpandBreathSubscriber> WIP;
        long produced;
        
        ExpandBreathSubscriber(final CoreSubscriber<? super T> actual, final Function<? super T, ? extends Publisher<? extends T>> expander, final int capacityHint) {
            super(actual);
            this.expander = expander;
            this.queue = (Queue)Queues.unbounded(capacityHint).get();
        }
        
        @Override
        public void onSubscribe(final Subscription s) {
            this.set(s);
        }
        
        @Override
        public void onNext(final T t) {
            ++this.produced;
            this.actual.onNext((Object)t);
            Publisher<? extends T> p;
            try {
                p = (Publisher<? extends T>)Operators.toFluxOrMono((Publisher<Object>)Objects.requireNonNull((Publisher<T>)this.expander.apply(t), "The expander returned a null Publisher"));
            }
            catch (final Throwable ex) {
                Exceptions.throwIfFatal(ex);
                super.cancel();
                this.actual.onError(ex);
                this.drainQueue();
                return;
            }
            this.queue.offer(p);
        }
        
        @Override
        public void onError(final Throwable t) {
            this.set(Operators.cancelledSubscription());
            super.cancel();
            this.actual.onError(t);
            this.drainQueue();
        }
        
        @Override
        public void onComplete() {
            this.active = false;
            this.drainQueue();
        }
        
        @Override
        public void cancel() {
            super.cancel();
            this.drainQueue();
        }
        
        void drainQueue() {
            if (ExpandBreathSubscriber.WIP.getAndIncrement(this) == 0) {
                do {
                    final Queue<Publisher<? extends T>> q = this.queue;
                    if (this.isCancelled()) {
                        q.clear();
                    }
                    else {
                        if (this.active) {
                            continue;
                        }
                        if (q.isEmpty()) {
                            this.set(Operators.cancelledSubscription());
                            super.cancel();
                            this.actual.onComplete();
                        }
                        else {
                            final Publisher<? extends T> p = q.poll();
                            final long c = this.produced;
                            if (c != 0L) {
                                this.produced = 0L;
                                this.produced(c);
                            }
                            this.active = true;
                            p.subscribe(this);
                        }
                    }
                } while (ExpandBreathSubscriber.WIP.decrementAndGet(this) != 0);
            }
        }
        
        @Nullable
        @Override
        public Object scanUnsafe(final Scannable.Attr key) {
            if (key == Scannable.Attr.BUFFERED) {
                return (this.queue != null) ? this.queue.size() : 0;
            }
            if (key == Scannable.Attr.RUN_STYLE) {
                return Scannable.Attr.RunStyle.SYNC;
            }
            return super.scanUnsafe(key);
        }
        
        static {
            WIP = AtomicIntegerFieldUpdater.newUpdater(ExpandBreathSubscriber.class, "wip");
        }
    }
    
    static final class ExpandDepthSubscription<T> implements InnerProducer<T>
    {
        final CoreSubscriber<? super T> actual;
        final Function<? super T, ? extends Publisher<? extends T>> expander;
        volatile Throwable error;
        static final AtomicReferenceFieldUpdater<ExpandDepthSubscription, Throwable> ERROR;
        volatile int active;
        static final AtomicIntegerFieldUpdater<ExpandDepthSubscription> ACTIVE;
        volatile long requested;
        static final AtomicLongFieldUpdater<ExpandDepthSubscription> REQUESTED;
        volatile Object current;
        static final AtomicReferenceFieldUpdater<ExpandDepthSubscription, Object> CURRENT;
        volatile int wip;
        static final AtomicIntegerFieldUpdater<ExpandDepthSubscription> WIP;
        Deque<ExpandDepthSubscriber<T>> subscriptionStack;
        volatile boolean cancelled;
        CorePublisher<? extends T> source;
        long consumed;
        
        ExpandDepthSubscription(final CoreSubscriber<? super T> actual, final Function<? super T, ? extends Publisher<? extends T>> expander, final int capacityHint) {
            this.actual = actual;
            this.expander = expander;
            this.subscriptionStack = new ArrayDeque<ExpandDepthSubscriber<T>>(capacityHint);
        }
        
        @Override
        public CoreSubscriber<? super T> actual() {
            return this.actual;
        }
        
        @Override
        public void request(final long n) {
            if (Operators.validate(n)) {
                Operators.addCap(ExpandDepthSubscription.REQUESTED, this, n);
                this.drainQueue();
            }
        }
        
        @Override
        public void cancel() {
            if (!this.cancelled) {
                this.cancelled = true;
                final Deque<ExpandDepthSubscriber<T>> q;
                synchronized (this) {
                    q = this.subscriptionStack;
                    this.subscriptionStack = null;
                }
                if (q != null) {
                    while (!q.isEmpty()) {
                        q.poll().dispose();
                    }
                }
                final Object o = ExpandDepthSubscription.CURRENT.getAndSet(this, this);
                if (o != this && o != null) {
                    ((ExpandDepthSubscriber)o).dispose();
                }
            }
        }
        
        @Nullable
        ExpandDepthSubscriber<T> pop() {
            synchronized (this) {
                final Deque<ExpandDepthSubscriber<T>> q = this.subscriptionStack;
                return (q != null) ? q.pollFirst() : null;
            }
        }
        
        boolean push(final ExpandDepthSubscriber<T> subscriber) {
            synchronized (this) {
                final Deque<ExpandDepthSubscriber<T>> q = this.subscriptionStack;
                if (q != null) {
                    q.offerFirst(subscriber);
                    return true;
                }
                return false;
            }
        }
        
        boolean setCurrent(final ExpandDepthSubscriber<T> inner) {
            while (true) {
                final Object o = ExpandDepthSubscription.CURRENT.get(this);
                if (o == this) {
                    inner.dispose();
                    return false;
                }
                if (ExpandDepthSubscription.CURRENT.compareAndSet(this, o, inner)) {
                    return true;
                }
            }
        }
        
        void drainQueue() {
            if (ExpandDepthSubscription.WIP.getAndIncrement(this) != 0) {
                return;
            }
            int missed = 1;
            final Subscriber<? super T> a = this.actual;
            long e = this.consumed;
            while (true) {
                final Object o = this.current;
                if (this.cancelled || o == this) {
                    this.source = null;
                    return;
                }
                ExpandDepthSubscriber<T> curr = (ExpandDepthSubscriber<T>)o;
                Publisher<? extends T> p = this.source;
                if (curr == null && p != null) {
                    this.source = null;
                    ExpandDepthSubscription.ACTIVE.getAndIncrement(this);
                    final ExpandDepthSubscriber<T> eds = new ExpandDepthSubscriber<T>(this);
                    if (!this.setCurrent(eds)) {
                        return;
                    }
                    p.subscribe(eds);
                }
                else {
                    if (curr == null) {
                        return;
                    }
                    boolean currentDone = curr.done;
                    T v = curr.value;
                    boolean newSource = false;
                    if (v != null && e != this.requested) {
                        curr.value = null;
                        a.onNext(v);
                        ++e;
                        try {
                            p = Objects.requireNonNull((Publisher<? extends T>)this.expander.apply(v), "The expander returned a null Publisher");
                        }
                        catch (final Throwable ex) {
                            Exceptions.throwIfFatal(ex);
                            p = null;
                            curr.dispose();
                            curr.done = true;
                            currentDone = true;
                            v = null;
                            Exceptions.addThrowable(ExpandDepthSubscription.ERROR, this, ex);
                        }
                        if (p != null && this.push(curr)) {
                            ExpandDepthSubscription.ACTIVE.getAndIncrement(this);
                            curr = new ExpandDepthSubscriber<T>(this);
                            if (!this.setCurrent(curr)) {
                                return;
                            }
                            p.subscribe(curr);
                            newSource = true;
                        }
                    }
                    if (!newSource && currentDone && v == null) {
                        if (ExpandDepthSubscription.ACTIVE.decrementAndGet(this) == 0) {
                            final Throwable ex = Exceptions.terminate(ExpandDepthSubscription.ERROR, this);
                            if (ex != null) {
                                a.onError(ex);
                            }
                            else {
                                a.onComplete();
                            }
                            return;
                        }
                        curr = this.pop();
                        if (curr != null && this.setCurrent(curr)) {
                            curr.requestOne();
                            continue;
                        }
                        return;
                    }
                }
                final int w = this.wip;
                if (missed == w) {
                    this.consumed = e;
                    missed = ExpandDepthSubscription.WIP.addAndGet(this, -missed);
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
        
        void innerNext() {
            this.drainQueue();
        }
        
        void innerError(final ExpandDepthSubscriber inner, final Throwable t) {
            Exceptions.addThrowable(ExpandDepthSubscription.ERROR, this, t);
            inner.done = true;
            this.drainQueue();
        }
        
        void innerComplete(final ExpandDepthSubscriber inner) {
            inner.done = true;
            this.drainQueue();
        }
        
        @Nullable
        @Override
        public Object scanUnsafe(final Scannable.Attr key) {
            if (key == Scannable.Attr.CANCELLED) {
                return this.cancelled;
            }
            if (key == Scannable.Attr.REQUESTED_FROM_DOWNSTREAM) {
                return this.requested;
            }
            if (key == Scannable.Attr.ERROR) {
                return this.error;
            }
            return super.scanUnsafe(key);
        }
        
        static {
            ERROR = AtomicReferenceFieldUpdater.newUpdater(ExpandDepthSubscription.class, Throwable.class, "error");
            ACTIVE = AtomicIntegerFieldUpdater.newUpdater(ExpandDepthSubscription.class, "active");
            REQUESTED = AtomicLongFieldUpdater.newUpdater(ExpandDepthSubscription.class, "requested");
            CURRENT = AtomicReferenceFieldUpdater.newUpdater(ExpandDepthSubscription.class, Object.class, "current");
            WIP = AtomicIntegerFieldUpdater.newUpdater(ExpandDepthSubscription.class, "wip");
        }
    }
    
    static final class ExpandDepthSubscriber<T> implements InnerConsumer<T>
    {
        ExpandDepthSubscription<T> parent;
        volatile boolean done;
        volatile T value;
        volatile Subscription s;
        static final AtomicReferenceFieldUpdater<ExpandDepthSubscriber, Subscription> S;
        
        ExpandDepthSubscriber(final ExpandDepthSubscription<T> parent) {
            this.parent = parent;
        }
        
        @Override
        public void onSubscribe(final Subscription s) {
            if (Operators.setOnce(ExpandDepthSubscriber.S, this, s)) {
                s.request(1L);
            }
        }
        
        @Override
        public void onNext(final T t) {
            if (this.s != Operators.cancelledSubscription()) {
                this.value = t;
                this.parent.innerNext();
            }
        }
        
        @Override
        public void onError(final Throwable t) {
            if (this.s != Operators.cancelledSubscription()) {
                this.parent.innerError(this, t);
            }
        }
        
        @Override
        public void onComplete() {
            if (this.s != Operators.cancelledSubscription()) {
                this.parent.innerComplete(this);
            }
        }
        
        void requestOne() {
            this.s.request(1L);
        }
        
        void dispose() {
            Operators.terminate(ExpandDepthSubscriber.S, this);
        }
        
        @Nullable
        @Override
        public Object scanUnsafe(final Scannable.Attr key) {
            if (key == Scannable.Attr.PARENT) {
                return this.s;
            }
            if (key == Scannable.Attr.ACTUAL) {
                return this.parent.actual;
            }
            if (key == Scannable.Attr.TERMINATED) {
                return this.done;
            }
            if (key == Scannable.Attr.RUN_STYLE) {
                return Scannable.Attr.RunStyle.SYNC;
            }
            return null;
        }
        
        @Override
        public Context currentContext() {
            return this.parent.actual().currentContext();
        }
        
        static {
            S = AtomicReferenceFieldUpdater.newUpdater(ExpandDepthSubscriber.class, Subscription.class, "s");
        }
    }
}
