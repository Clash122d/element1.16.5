// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.reactor.core.publisher;

import java.util.Collection;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscriber;
import ru.elementcraft.commons.__libraries__.reactor.core.Exceptions;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscription;
import ru.elementcraft.commons.__libraries__.reactor.util.context.Context;
import java.util.ArrayDeque;
import ru.elementcraft.commons.__libraries__.reactor.core.Scannable;
import ru.elementcraft.commons.__libraries__.reactor.core.CoreSubscriber;
import ru.elementcraft.commons.__libraries__.reactor.util.annotation.Nullable;
import java.util.function.Consumer;

final class FluxOnBackpressureBufferStrategy<O> extends InternalFluxOperator<O, O>
{
    final Consumer<? super O> onBufferOverflow;
    final int bufferSize;
    final boolean delayError;
    final BufferOverflowStrategy bufferOverflowStrategy;
    
    FluxOnBackpressureBufferStrategy(final Flux<? extends O> source, final int bufferSize, @Nullable final Consumer<? super O> onBufferOverflow, final BufferOverflowStrategy bufferOverflowStrategy) {
        super(source);
        if (bufferSize < 1) {
            throw new IllegalArgumentException("Buffer Size must be strictly positive");
        }
        this.bufferSize = bufferSize;
        this.onBufferOverflow = onBufferOverflow;
        this.bufferOverflowStrategy = bufferOverflowStrategy;
        this.delayError = (onBufferOverflow != null || bufferOverflowStrategy == BufferOverflowStrategy.ERROR);
    }
    
    @Override
    public CoreSubscriber<? super O> subscribeOrReturn(final CoreSubscriber<? super O> actual) {
        return new BackpressureBufferDropOldestSubscriber<Object>(actual, this.bufferSize, this.delayError, this.onBufferOverflow, this.bufferOverflowStrategy);
    }
    
    @Override
    public int getPrefetch() {
        return Integer.MAX_VALUE;
    }
    
    @Override
    public Object scanUnsafe(final Scannable.Attr key) {
        if (key == Scannable.Attr.RUN_STYLE) {
            return Scannable.Attr.RunStyle.SYNC;
        }
        return super.scanUnsafe(key);
    }
    
    static final class BackpressureBufferDropOldestSubscriber<T> extends ArrayDeque<T> implements InnerOperator<T, T>
    {
        final CoreSubscriber<? super T> actual;
        final Context ctx;
        final int bufferSize;
        final Consumer<? super T> onOverflow;
        final boolean delayError;
        final BufferOverflowStrategy overflowStrategy;
        Subscription s;
        volatile boolean cancelled;
        volatile boolean done;
        Throwable error;
        volatile int wip;
        static final AtomicIntegerFieldUpdater<BackpressureBufferDropOldestSubscriber> WIP;
        volatile long requested;
        static final AtomicLongFieldUpdater<BackpressureBufferDropOldestSubscriber> REQUESTED;
        
        BackpressureBufferDropOldestSubscriber(final CoreSubscriber<? super T> actual, final int bufferSize, final boolean delayError, @Nullable final Consumer<? super T> onOverflow, final BufferOverflowStrategy overflowStrategy) {
            this.actual = actual;
            this.ctx = actual.currentContext();
            this.delayError = delayError;
            this.onOverflow = onOverflow;
            this.overflowStrategy = overflowStrategy;
            this.bufferSize = bufferSize;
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
                return this.done && this.isEmpty();
            }
            if (key == Scannable.Attr.CANCELLED) {
                return this.cancelled;
            }
            if (key == Scannable.Attr.BUFFERED) {
                return this.size();
            }
            if (key == Scannable.Attr.ERROR) {
                return this.error;
            }
            if (key == Scannable.Attr.PREFETCH) {
                return Integer.MAX_VALUE;
            }
            if (key == Scannable.Attr.DELAY_ERROR) {
                return this.delayError;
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
                this.actual.onSubscribe(this);
                s.request(Long.MAX_VALUE);
            }
        }
        
        @Override
        public void onNext(final T t) {
            if (this.done) {
                Operators.onNextDropped(t, this.ctx);
                return;
            }
            boolean callOnOverflow = false;
            boolean callOnError = false;
            T overflowElement = t;
            synchronized (this) {
                if (this.size() == this.bufferSize) {
                    callOnOverflow = true;
                    switch (this.overflowStrategy) {
                        case DROP_OLDEST: {
                            overflowElement = this.pollFirst();
                            this.offer(t);
                            break;
                        }
                        case DROP_LATEST: {
                            break;
                        }
                        default: {
                            callOnError = true;
                            break;
                        }
                    }
                }
                else {
                    this.offer(t);
                }
            }
            if (callOnOverflow) {
                if (this.onOverflow != null) {
                    try {
                        this.onOverflow.accept(overflowElement);
                    }
                    catch (final Throwable e) {
                        final Throwable ex = Operators.onOperatorError(this.s, e, overflowElement, this.ctx);
                        this.onError(ex);
                        return;
                    }
                    finally {
                        Operators.onDiscard(overflowElement, this.ctx);
                    }
                }
                else {
                    Operators.onDiscard(overflowElement, this.ctx);
                }
            }
            if (callOnError) {
                final Throwable ex2 = Operators.onOperatorError(this.s, Exceptions.failWithOverflow(), overflowElement, this.ctx);
                this.onError(ex2);
            }
            if (!callOnError && !callOnOverflow) {
                this.drain();
            }
        }
        
        @Override
        public void onError(final Throwable t) {
            if (this.done) {
                Operators.onErrorDropped(t, this.ctx);
                return;
            }
            this.error = t;
            this.done = true;
            this.drain();
        }
        
        @Override
        public void onComplete() {
            if (this.done) {
                return;
            }
            this.done = true;
            this.drain();
        }
        
        void drain() {
            if (BackpressureBufferDropOldestSubscriber.WIP.getAndIncrement(this) != 0) {
                return;
            }
            int missed = 1;
            while (true) {
                final Subscriber<? super T> a = this.actual;
                if (a != null) {
                    this.innerDrain(a);
                    return;
                }
                missed = BackpressureBufferDropOldestSubscriber.WIP.addAndGet(this, -missed);
                if (missed == 0) {
                    return;
                }
            }
        }
        
        void innerDrain(final Subscriber<? super T> a) {
            int missed = 1;
            while (true) {
                long r;
                long e;
                for (r = this.requested, e = 0L; r != e; ++e) {
                    final boolean d = this.done;
                    final T t;
                    synchronized (this) {
                        t = this.poll();
                    }
                    final boolean empty = t == null;
                    if (this.checkTerminated(d, empty, a)) {
                        return;
                    }
                    if (empty) {
                        break;
                    }
                    a.onNext(t);
                }
                if (r == e) {
                    final boolean empty2;
                    synchronized (this) {
                        empty2 = this.isEmpty();
                    }
                    if (this.checkTerminated(this.done, empty2, a)) {
                        return;
                    }
                }
                if (e != 0L && r != Long.MAX_VALUE) {
                    Operators.produced(BackpressureBufferDropOldestSubscriber.REQUESTED, this, e);
                }
                missed = BackpressureBufferDropOldestSubscriber.WIP.addAndGet(this, -missed);
                if (missed == 0) {
                    return;
                }
            }
        }
        
        @Override
        public void request(final long n) {
            if (Operators.validate(n)) {
                Operators.addCap(BackpressureBufferDropOldestSubscriber.REQUESTED, this, n);
                this.drain();
            }
        }
        
        @Override
        public void cancel() {
            if (!this.cancelled) {
                this.cancelled = true;
                this.s.cancel();
                if (BackpressureBufferDropOldestSubscriber.WIP.getAndIncrement(this) == 0) {
                    synchronized (this) {
                        this.clear();
                    }
                }
            }
        }
        
        @Override
        public CoreSubscriber<? super T> actual() {
            return this.actual;
        }
        
        boolean checkTerminated(final boolean d, final boolean empty, final Subscriber<? super T> a) {
            if (this.cancelled) {
                this.s.cancel();
                synchronized (this) {
                    this.clear();
                }
                return true;
            }
            if (d) {
                if (this.delayError) {
                    if (empty) {
                        final Throwable e = this.error;
                        if (e != null) {
                            a.onError(e);
                        }
                        else {
                            a.onComplete();
                        }
                        return true;
                    }
                }
                else {
                    final Throwable e = this.error;
                    if (e != null) {
                        synchronized (this) {
                            this.clear();
                        }
                        a.onError(e);
                        return true;
                    }
                    if (empty) {
                        a.onComplete();
                        return true;
                    }
                }
            }
            return false;
        }
        
        @Override
        public void clear() {
            Operators.onDiscardMultiple(this, this.ctx);
            super.clear();
        }
        
        static {
            WIP = AtomicIntegerFieldUpdater.newUpdater(BackpressureBufferDropOldestSubscriber.class, "wip");
            REQUESTED = AtomicLongFieldUpdater.newUpdater(BackpressureBufferDropOldestSubscriber.class, "requested");
        }
    }
}
