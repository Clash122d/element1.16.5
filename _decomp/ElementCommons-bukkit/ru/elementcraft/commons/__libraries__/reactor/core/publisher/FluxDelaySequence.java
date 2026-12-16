// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.reactor.core.publisher;

import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscription;
import java.util.concurrent.TimeUnit;
import ru.elementcraft.commons.__libraries__.reactor.core.Scannable;
import ru.elementcraft.commons.__libraries__.reactor.core.CoreSubscriber;
import ru.elementcraft.commons.__libraries__.reactor.core.scheduler.Scheduler;
import java.time.Duration;

final class FluxDelaySequence<T> extends InternalFluxOperator<T, T>
{
    final Duration delay;
    final Scheduler scheduler;
    
    FluxDelaySequence(final Flux<T> source, final Duration delay, final Scheduler scheduler) {
        super(source);
        this.delay = delay;
        this.scheduler = scheduler;
    }
    
    @Override
    public CoreSubscriber<? super T> subscribeOrReturn(final CoreSubscriber<? super T> actual) {
        final Scheduler.Worker w = this.scheduler.createWorker();
        return new DelaySubscriber<Object>(actual, this.delay, w);
    }
    
    @Override
    public Object scanUnsafe(final Scannable.Attr key) {
        if (key == Scannable.Attr.RUN_ON) {
            return this.scheduler;
        }
        if (key == Scannable.Attr.RUN_STYLE) {
            return Scannable.Attr.RunStyle.ASYNC;
        }
        return super.scanUnsafe(key);
    }
    
    static final class DelaySubscriber<T> implements InnerOperator<T, T>
    {
        final CoreSubscriber<? super T> actual;
        final long delay;
        final TimeUnit timeUnit;
        final Scheduler.Worker w;
        Subscription s;
        volatile boolean done;
        volatile long delayed;
        static final AtomicLongFieldUpdater<DelaySubscriber> DELAYED;
        
        DelaySubscriber(final CoreSubscriber<? super T> actual, final Duration delay, final Scheduler.Worker w) {
            this.actual = Operators.serialize(actual);
            this.w = w;
            this.delay = delay.toNanos();
            this.timeUnit = TimeUnit.NANOSECONDS;
        }
        
        @Override
        public CoreSubscriber<? super T> actual() {
            return this.actual;
        }
        
        @Override
        public void onSubscribe(final Subscription s) {
            if (Operators.validate(this.s, s)) {
                this.s = s;
                this.actual.onSubscribe(this);
            }
        }
        
        @Override
        public void onNext(final T t) {
            if (this.done || this.delayed < 0L) {
                Operators.onNextDropped(t, this.currentContext());
                return;
            }
            DelaySubscriber.DELAYED.incrementAndGet(this);
            this.w.schedule(() -> this.delayedNext(t), this.delay, this.timeUnit);
        }
        
        private void delayedNext(final T t) {
            DelaySubscriber.DELAYED.decrementAndGet(this);
            this.actual.onNext(t);
        }
        
        @Override
        public void onError(final Throwable t) {
            if (this.done) {
                Operators.onErrorDropped(t, this.currentContext());
                return;
            }
            this.done = true;
            if (DelaySubscriber.DELAYED.compareAndSet(this, 0L, -1L)) {
                this.actual.onError(t);
            }
            else {
                this.w.schedule(new OnError(t), this.delay, this.timeUnit);
            }
        }
        
        @Override
        public void onComplete() {
            if (this.done) {
                return;
            }
            this.done = true;
            if (DelaySubscriber.DELAYED.compareAndSet(this, 0L, -1L)) {
                this.actual.onComplete();
            }
            else {
                this.w.schedule(new OnComplete(), this.delay, this.timeUnit);
            }
        }
        
        @Override
        public void request(final long n) {
            this.s.request(n);
        }
        
        @Override
        public void cancel() {
            this.s.cancel();
            this.w.dispose();
        }
        
        @Override
        public Object scanUnsafe(final Scannable.Attr key) {
            if (key == Scannable.Attr.PARENT) {
                return this.s;
            }
            if (key == Scannable.Attr.RUN_ON) {
                return this.w;
            }
            if (key == Scannable.Attr.TERMINATED) {
                return this.done;
            }
            if (key == Scannable.Attr.CANCELLED) {
                return this.w.isDisposed() && !this.done;
            }
            if (key == Scannable.Attr.RUN_STYLE) {
                return Scannable.Attr.RunStyle.ASYNC;
            }
            return super.scanUnsafe(key);
        }
        
        static {
            DELAYED = AtomicLongFieldUpdater.newUpdater(DelaySubscriber.class, "delayed");
        }
        
        final class OnError implements Runnable
        {
            private final Throwable t;
            
            OnError(final Throwable t) {
                this.t = t;
            }
            
            @Override
            public void run() {
                try {
                    DelaySubscriber.this.actual.onError(this.t);
                }
                finally {
                    DelaySubscriber.this.w.dispose();
                }
            }
        }
        
        final class OnComplete implements Runnable
        {
            @Override
            public void run() {
                try {
                    DelaySubscriber.this.actual.onComplete();
                }
                finally {
                    DelaySubscriber.this.w.dispose();
                }
            }
        }
    }
}
