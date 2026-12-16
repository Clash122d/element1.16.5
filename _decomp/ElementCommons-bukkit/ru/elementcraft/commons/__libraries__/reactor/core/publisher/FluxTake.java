// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.reactor.core.publisher;

import ru.elementcraft.commons.__libraries__.reactor.util.annotation.Nullable;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscriber;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscription;
import ru.elementcraft.commons.__libraries__.reactor.core.Scannable;
import ru.elementcraft.commons.__libraries__.reactor.core.Fuseable;
import ru.elementcraft.commons.__libraries__.reactor.core.CoreSubscriber;

final class FluxTake<T> extends InternalFluxOperator<T, T>
{
    final long n;
    
    FluxTake(final Flux<? extends T> source, final long n) {
        super(source);
        if (n < 0L) {
            throw new IllegalArgumentException("n >= 0 required but it was " + n);
        }
        this.n = n;
    }
    
    @Override
    public CoreSubscriber<? super T> subscribeOrReturn(final CoreSubscriber<? super T> actual) {
        if (actual instanceof Fuseable.ConditionalSubscriber) {
            return new TakeConditionalSubscriber<Object>((Fuseable.ConditionalSubscriber)actual, this.n);
        }
        return new TakeSubscriber<Object>(actual, this.n);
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
    
    static final class TakeSubscriber<T> implements InnerOperator<T, T>
    {
        final CoreSubscriber<? super T> actual;
        final long n;
        long remaining;
        Subscription s;
        boolean done;
        volatile int wip;
        static final AtomicIntegerFieldUpdater<TakeSubscriber> WIP;
        
        public TakeSubscriber(final CoreSubscriber<? super T> actual, final long n) {
            this.actual = actual;
            this.n = n;
            this.remaining = n;
        }
        
        @Override
        public void onSubscribe(final Subscription s) {
            if (Operators.validate(this.s, s)) {
                if (this.n == 0L) {
                    s.cancel();
                    this.done = true;
                    Operators.complete(this.actual);
                }
                else {
                    this.s = s;
                    this.actual.onSubscribe(this);
                }
            }
        }
        
        @Override
        public void onNext(final T t) {
            if (this.done) {
                Operators.onNextDropped(t, this.actual.currentContext());
                return;
            }
            long r = this.remaining;
            if (r == 0L) {
                this.s.cancel();
                this.onComplete();
                return;
            }
            r = (this.remaining = r - 1L);
            final boolean stop = r == 0L;
            this.actual.onNext(t);
            if (stop) {
                this.s.cancel();
                this.onComplete();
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
        public void request(final long n) {
            if (this.wip == 0 && TakeSubscriber.WIP.compareAndSet(this, 0, 1)) {
                if (n >= this.n) {
                    this.s.request(Long.MAX_VALUE);
                }
                else {
                    this.s.request(n);
                }
                return;
            }
            this.s.request(n);
        }
        
        @Override
        public void cancel() {
            this.s.cancel();
        }
        
        @Nullable
        @Override
        public Object scanUnsafe(final Scannable.Attr key) {
            if (key == Scannable.Attr.TERMINATED) {
                return this.done;
            }
            if (key == Scannable.Attr.PARENT) {
                return this.s;
            }
            if (key == Scannable.Attr.RUN_STYLE) {
                return Scannable.Attr.RunStyle.SYNC;
            }
            return super.scanUnsafe(key);
        }
        
        @Override
        public CoreSubscriber<? super T> actual() {
            return this.actual;
        }
        
        static {
            WIP = AtomicIntegerFieldUpdater.newUpdater(TakeSubscriber.class, "wip");
        }
    }
    
    static final class TakeConditionalSubscriber<T> implements Fuseable.ConditionalSubscriber<T>, InnerOperator<T, T>
    {
        final Fuseable.ConditionalSubscriber<? super T> actual;
        final long n;
        long remaining;
        Subscription s;
        boolean done;
        volatile int wip;
        static final AtomicIntegerFieldUpdater<TakeConditionalSubscriber> WIP;
        
        TakeConditionalSubscriber(final Fuseable.ConditionalSubscriber<? super T> actual, final long n) {
            this.actual = actual;
            this.n = n;
            this.remaining = n;
        }
        
        @Override
        public void onSubscribe(final Subscription s) {
            if (Operators.validate(this.s, s)) {
                if (this.n == 0L) {
                    s.cancel();
                    this.done = true;
                    Operators.complete(this.actual);
                }
                else {
                    this.s = s;
                    this.actual.onSubscribe(this);
                }
            }
        }
        
        @Override
        public void onNext(final T t) {
            if (this.done) {
                Operators.onNextDropped(t, this.actual.currentContext());
                return;
            }
            long r = this.remaining;
            if (r == 0L) {
                this.s.cancel();
                this.onComplete();
                return;
            }
            r = (this.remaining = r - 1L);
            final boolean stop = r == 0L;
            this.actual.onNext(t);
            if (stop) {
                this.s.cancel();
                this.onComplete();
            }
        }
        
        @Override
        public boolean tryOnNext(final T t) {
            if (this.done) {
                Operators.onNextDropped(t, this.actual.currentContext());
                return true;
            }
            long r = this.remaining;
            if (r == 0L) {
                this.s.cancel();
                this.onComplete();
                return true;
            }
            r = (this.remaining = r - 1L);
            final boolean stop = r == 0L;
            final boolean b = this.actual.tryOnNext(t);
            if (stop) {
                this.s.cancel();
                this.onComplete();
            }
            return b;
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
        public void request(final long n) {
            if (this.wip == 0 && TakeConditionalSubscriber.WIP.compareAndSet(this, 0, 1)) {
                if (n >= this.n) {
                    this.s.request(Long.MAX_VALUE);
                }
                else {
                    this.s.request(n);
                }
                return;
            }
            this.s.request(n);
        }
        
        @Override
        public void cancel() {
            this.s.cancel();
        }
        
        @Nullable
        @Override
        public Object scanUnsafe(final Scannable.Attr key) {
            if (key == Scannable.Attr.TERMINATED) {
                return this.done;
            }
            if (key == Scannable.Attr.PARENT) {
                return this.s;
            }
            if (key == Scannable.Attr.RUN_STYLE) {
                return Scannable.Attr.RunStyle.SYNC;
            }
            return super.scanUnsafe(key);
        }
        
        @Override
        public CoreSubscriber<? super T> actual() {
            return this.actual;
        }
        
        static {
            WIP = AtomicIntegerFieldUpdater.newUpdater(TakeConditionalSubscriber.class, "wip");
        }
    }
    
    static final class TakeFuseableSubscriber<T> implements Fuseable.QueueSubscription<T>, InnerOperator<T, T>
    {
        final CoreSubscriber<? super T> actual;
        final long n;
        long remaining;
        Fuseable.QueueSubscription<T> qs;
        boolean done;
        volatile int wip;
        static final AtomicIntegerFieldUpdater<TakeFuseableSubscriber> WIP;
        int inputMode;
        
        TakeFuseableSubscriber(final CoreSubscriber<? super T> actual, final long n) {
            this.actual = actual;
            this.n = n;
            this.remaining = n;
        }
        
        @Override
        public void onSubscribe(final Subscription s) {
            if (Operators.validate(this.qs, s)) {
                if (this.n == 0L) {
                    s.cancel();
                    this.done = true;
                    Operators.complete(this.actual);
                }
                else {
                    this.qs = (Fuseable.QueueSubscription)s;
                    this.actual.onSubscribe(this);
                }
            }
        }
        
        @Override
        public void onNext(final T t) {
            if (this.inputMode == 2) {
                this.actual.onNext(null);
                return;
            }
            if (this.done) {
                Operators.onNextDropped(t, this.actual.currentContext());
                return;
            }
            long r = this.remaining;
            if (r == 0L) {
                this.qs.cancel();
                this.onComplete();
                return;
            }
            r = (this.remaining = r - 1L);
            final boolean stop = r == 0L;
            this.actual.onNext(t);
            if (stop) {
                this.qs.cancel();
                this.onComplete();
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
        public void request(final long n) {
            if (this.wip == 0 && TakeFuseableSubscriber.WIP.compareAndSet(this, 0, 1)) {
                if (n >= this.n) {
                    this.qs.request(Long.MAX_VALUE);
                }
                else {
                    this.qs.request(n);
                }
                return;
            }
            this.qs.request(n);
        }
        
        @Override
        public void cancel() {
            this.qs.cancel();
        }
        
        @Nullable
        @Override
        public Object scanUnsafe(final Scannable.Attr key) {
            if (key == Scannable.Attr.TERMINATED) {
                return this.done;
            }
            if (key == Scannable.Attr.PARENT) {
                return this.qs;
            }
            if (key == Scannable.Attr.RUN_STYLE) {
                return Scannable.Attr.RunStyle.SYNC;
            }
            return super.scanUnsafe(key);
        }
        
        @Override
        public CoreSubscriber<? super T> actual() {
            return this.actual;
        }
        
        @Override
        public int requestFusion(final int requestedMode) {
            final int m = this.qs.requestFusion(requestedMode);
            return this.inputMode = m;
        }
        
        @Nullable
        @Override
        public T poll() {
            if (this.done) {
                return null;
            }
            long r = this.remaining;
            final T v = this.qs.poll();
            if (r == 0L) {
                this.done = true;
                if (this.inputMode == 2) {
                    this.qs.cancel();
                    this.actual.onComplete();
                }
                return null;
            }
            if (v != null) {
                r = (this.remaining = r - 1L);
                if (r == 0L && !this.done) {
                    this.done = true;
                    if (this.inputMode == 2) {
                        this.qs.cancel();
                        this.actual.onComplete();
                    }
                }
            }
            return v;
        }
        
        @Override
        public boolean isEmpty() {
            return this.remaining == 0L || this.qs.isEmpty();
        }
        
        @Override
        public void clear() {
            this.qs.clear();
        }
        
        @Override
        public int size() {
            return this.qs.size();
        }
        
        static {
            WIP = AtomicIntegerFieldUpdater.newUpdater(TakeFuseableSubscriber.class, "wip");
        }
    }
}
