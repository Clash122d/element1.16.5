// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.observable;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.operators.SpscLinkedArrayQueue;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.disposables.Disposable;
import java.util.concurrent.atomic.AtomicInteger;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Observer;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.ObservableSource;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Scheduler;
import java.util.concurrent.TimeUnit;

public final class ObservableSkipLastTimed<T> extends AbstractObservableWithUpstream<T, T>
{
    final long time;
    final TimeUnit unit;
    final Scheduler scheduler;
    final int bufferSize;
    final boolean delayError;
    
    public ObservableSkipLastTimed(final ObservableSource<T> source, final long time, final TimeUnit unit, final Scheduler scheduler, final int bufferSize, final boolean delayError) {
        super(source);
        this.time = time;
        this.unit = unit;
        this.scheduler = scheduler;
        this.bufferSize = bufferSize;
        this.delayError = delayError;
    }
    
    public void subscribeActual(final Observer<? super T> t) {
        this.source.subscribe(new SkipLastTimedObserver<Object>((Observer<? super T>)t, this.time, this.unit, this.scheduler, this.bufferSize, this.delayError));
    }
    
    static final class SkipLastTimedObserver<T> extends AtomicInteger implements Observer<T>, Disposable
    {
        private static final long serialVersionUID = -5677354903406201275L;
        final Observer<? super T> downstream;
        final long time;
        final TimeUnit unit;
        final Scheduler scheduler;
        final SpscLinkedArrayQueue<Object> queue;
        final boolean delayError;
        Disposable upstream;
        volatile boolean cancelled;
        volatile boolean done;
        Throwable error;
        
        SkipLastTimedObserver(final Observer<? super T> actual, final long time, final TimeUnit unit, final Scheduler scheduler, final int bufferSize, final boolean delayError) {
            this.downstream = actual;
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
            q.offer(now, t);
            this.drain();
        }
        
        @Override
        public void onError(final Throwable t) {
            this.error = t;
            this.done = true;
            this.drain();
        }
        
        @Override
        public void onComplete() {
            this.done = true;
            this.drain();
        }
        
        @Override
        public void dispose() {
            if (!this.cancelled) {
                this.cancelled = true;
                this.upstream.dispose();
                if (this.getAndIncrement() == 0) {
                    this.queue.clear();
                }
            }
        }
        
        @Override
        public boolean isDisposed() {
            return this.cancelled;
        }
        
        void drain() {
            if (this.getAndIncrement() != 0) {
                return;
            }
            int missed = 1;
            final Observer<? super T> a = this.downstream;
            final SpscLinkedArrayQueue<Object> q = this.queue;
            final boolean delayError = this.delayError;
            final TimeUnit unit = this.unit;
            final Scheduler scheduler = this.scheduler;
            final long time = this.time;
            while (!this.cancelled) {
                final boolean d = this.done;
                final Long ts = q.peek();
                boolean empty = ts == null;
                final long now = scheduler.now(unit);
                if (!empty && ts > now - time) {
                    empty = true;
                }
                if (d) {
                    if (delayError) {
                        if (empty) {
                            final Throwable e = this.error;
                            if (e != null) {
                                a.onError(e);
                            }
                            else {
                                a.onComplete();
                            }
                            return;
                        }
                    }
                    else {
                        final Throwable e = this.error;
                        if (e != null) {
                            this.queue.clear();
                            a.onError(e);
                            return;
                        }
                        if (empty) {
                            a.onComplete();
                            return;
                        }
                    }
                }
                if (empty) {
                    missed = this.addAndGet(-missed);
                    if (missed == 0) {
                        return;
                    }
                    continue;
                }
                else {
                    q.poll();
                    final T v = (T)q.poll();
                    a.onNext(v);
                }
            }
            this.queue.clear();
        }
    }
}
