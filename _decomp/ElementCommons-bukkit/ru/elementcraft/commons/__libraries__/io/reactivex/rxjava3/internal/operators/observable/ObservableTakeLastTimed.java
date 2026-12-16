// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.observable;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.operators.SpscLinkedArrayQueue;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.disposables.Disposable;
import java.util.concurrent.atomic.AtomicBoolean;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Observer;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.ObservableSource;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Scheduler;
import java.util.concurrent.TimeUnit;

public final class ObservableTakeLastTimed<T> extends AbstractObservableWithUpstream<T, T>
{
    final long count;
    final long time;
    final TimeUnit unit;
    final Scheduler scheduler;
    final int bufferSize;
    final boolean delayError;
    
    public ObservableTakeLastTimed(final ObservableSource<T> source, final long count, final long time, final TimeUnit unit, final Scheduler scheduler, final int bufferSize, final boolean delayError) {
        super(source);
        this.count = count;
        this.time = time;
        this.unit = unit;
        this.scheduler = scheduler;
        this.bufferSize = bufferSize;
        this.delayError = delayError;
    }
    
    public void subscribeActual(final Observer<? super T> t) {
        this.source.subscribe(new TakeLastTimedObserver<Object>((Observer<? super T>)t, this.count, this.time, this.unit, this.scheduler, this.bufferSize, this.delayError));
    }
    
    static final class TakeLastTimedObserver<T> extends AtomicBoolean implements Observer<T>, Disposable
    {
        private static final long serialVersionUID = -5677354903406201275L;
        final Observer<? super T> downstream;
        final long count;
        final long time;
        final TimeUnit unit;
        final Scheduler scheduler;
        final SpscLinkedArrayQueue<Object> queue;
        final boolean delayError;
        Disposable upstream;
        volatile boolean cancelled;
        Throwable error;
        
        TakeLastTimedObserver(final Observer<? super T> actual, final long count, final long time, final TimeUnit unit, final Scheduler scheduler, final int bufferSize, final boolean delayError) {
            this.downstream = actual;
            this.count = count;
            this.time = time;
            this.unit = unit;
            this.scheduler = scheduler;
            this.queue = new SpscLinkedArrayQueue<Object>(bufferSize);
            this.delayError = delayError;
        }
        
        @Override
        public void onSubscribe(final Disposable d) {
            if (DisposableHelper.validate(this.upstream, d)) {
                this.upstream = d;
                this.downstream.onSubscribe(this);
            }
        }
        
        @Override
        public void onNext(final T t) {
            final SpscLinkedArrayQueue<Object> q = this.queue;
            final long now = this.scheduler.now(this.unit);
            final long time = this.time;
            final long c = this.count;
            final boolean unbounded = c == Long.MAX_VALUE;
            q.offer(now, t);
            while (!q.isEmpty()) {
                final long ts = q.peek();
                if (ts > now - time && (unbounded || q.size() >> 1 <= c)) {
                    break;
                }
                q.poll();
                q.poll();
            }
        }
        
        @Override
        public void onError(final Throwable t) {
            this.error = t;
            this.drain();
        }
        
        @Override
        public void onComplete() {
            this.drain();
        }
        
        @Override
        public void dispose() {
            if (!this.cancelled) {
                this.cancelled = true;
                this.upstream.dispose();
                if (this.compareAndSet(false, true)) {
                    this.queue.clear();
                }
            }
        }
        
        @Override
        public boolean isDisposed() {
            return this.cancelled;
        }
        
        void drain() {
            if (!this.compareAndSet(false, true)) {
                return;
            }
            final Observer<? super T> a = this.downstream;
            final SpscLinkedArrayQueue<Object> q = this.queue;
            final boolean delayError = this.delayError;
            final long timestampLimit = this.scheduler.now(this.unit) - this.time;
            while (!this.cancelled) {
                if (!delayError) {
                    final Throwable ex = this.error;
                    if (ex != null) {
                        q.clear();
                        a.onError(ex);
                        return;
                    }
                }
                final Object ts = q.poll();
                final boolean empty = ts == null;
                if (empty) {
                    final Throwable ex2 = this.error;
                    if (ex2 != null) {
                        a.onError(ex2);
                    }
                    else {
                        a.onComplete();
                    }
                    return;
                }
                final T o = (T)q.poll();
                if ((long)ts < timestampLimit) {
                    continue;
                }
                a.onNext(o);
            }
            q.clear();
        }
    }
}
