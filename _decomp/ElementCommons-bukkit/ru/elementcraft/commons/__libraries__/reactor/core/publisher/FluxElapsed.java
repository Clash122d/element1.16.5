// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.reactor.core.publisher;

import ru.elementcraft.commons.__libraries__.reactor.util.function.Tuples;
import java.util.concurrent.TimeUnit;
import ru.elementcraft.commons.__libraries__.reactor.util.annotation.Nullable;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscription;
import ru.elementcraft.commons.__libraries__.reactor.core.Scannable;
import ru.elementcraft.commons.__libraries__.reactor.core.CoreSubscriber;
import ru.elementcraft.commons.__libraries__.reactor.core.scheduler.Scheduler;
import ru.elementcraft.commons.__libraries__.reactor.core.Fuseable;
import ru.elementcraft.commons.__libraries__.reactor.util.function.Tuple2;

final class FluxElapsed<T> extends InternalFluxOperator<T, Tuple2<Long, T>> implements Fuseable
{
    final Scheduler scheduler;
    
    FluxElapsed(final Flux<T> source, final Scheduler scheduler) {
        super(source);
        this.scheduler = scheduler;
    }
    
    @Override
    public CoreSubscriber<? super T> subscribeOrReturn(final CoreSubscriber<? super Tuple2<Long, T>> actual) {
        return new ElapsedSubscriber<Object>((CoreSubscriber<? super Tuple2<Long, ? super T>>)actual, this.scheduler);
    }
    
    @Override
    public Object scanUnsafe(final Scannable.Attr key) {
        if (key == Scannable.Attr.RUN_ON) {
            return this.scheduler;
        }
        if (key == Scannable.Attr.RUN_STYLE) {
            return Scannable.Attr.RunStyle.SYNC;
        }
        return super.scanUnsafe(key);
    }
    
    static final class ElapsedSubscriber<T> implements InnerOperator<T, Tuple2<Long, T>>, QueueSubscription<Tuple2<Long, T>>
    {
        final CoreSubscriber<? super Tuple2<Long, T>> actual;
        final Scheduler scheduler;
        Subscription s;
        QueueSubscription<T> qs;
        long lastTime;
        
        ElapsedSubscriber(final CoreSubscriber<? super Tuple2<Long, T>> actual, final Scheduler scheduler) {
            this.actual = actual;
            this.scheduler = scheduler;
        }
        
        @Nullable
        @Override
        public Object scanUnsafe(final Scannable.Attr key) {
            if (key == Scannable.Attr.PARENT) {
                return this.s;
            }
            if (key == Scannable.Attr.RUN_ON) {
                return this.scheduler;
            }
            if (key == Scannable.Attr.RUN_STYLE) {
                return Scannable.Attr.RunStyle.SYNC;
            }
            return super.scanUnsafe(key);
        }
        
        @Override
        public void onSubscribe(final Subscription s) {
            if (Operators.validate(this.s, s)) {
                this.lastTime = this.scheduler.now(TimeUnit.MILLISECONDS);
                this.s = s;
                this.actual.onSubscribe(this);
            }
        }
        
        @Override
        public CoreSubscriber<? super Tuple2<Long, T>> actual() {
            return this.actual;
        }
        
        @Override
        public void onNext(final T t) {
            if (t == null) {
                this.actual.onNext(null);
                return;
            }
            this.actual.onNext(this.snapshot(t));
        }
        
        @Override
        public void onError(final Throwable t) {
            this.actual.onError(t);
        }
        
        @Override
        public void onComplete() {
            this.actual.onComplete();
        }
        
        @Override
        public void request(final long n) {
            this.s.request(n);
        }
        
        @Override
        public void cancel() {
            this.s.cancel();
        }
        
        @Override
        public int requestFusion(final int requestedMode) {
            final QueueSubscription<T> qs = Operators.as(this.s);
            if (qs != null) {
                this.qs = qs;
                return qs.requestFusion(requestedMode);
            }
            return 0;
        }
        
        Tuple2<Long, T> snapshot(final T data) {
            final long now = this.scheduler.now(TimeUnit.MILLISECONDS);
            final long last = this.lastTime;
            this.lastTime = now;
            final long delta = now - last;
            return Tuples.of(delta, data);
        }
        
        @Nullable
        @Override
        public Tuple2<Long, T> poll() {
            final T data = this.qs.poll();
            if (data != null) {
                return this.snapshot(data);
            }
            return null;
        }
        
        @Override
        public int size() {
            return this.qs.size();
        }
        
        @Override
        public boolean isEmpty() {
            return this.qs.isEmpty();
        }
        
        @Override
        public void clear() {
            this.qs.clear();
        }
    }
}
