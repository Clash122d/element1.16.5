// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.observable;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.annotations.Nullable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.exceptions.Exceptions;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.plugins.RxJavaPlugins;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.operators.SpscLinkedArrayQueue;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.operators.QueueDisposable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.disposables.Disposable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.operators.SimpleQueue;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.observers.BasicIntQueueDisposable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.schedulers.TrampolineScheduler;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Observer;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.ObservableSource;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Scheduler;

public final class ObservableObserveOn<T> extends AbstractObservableWithUpstream<T, T>
{
    final Scheduler scheduler;
    final boolean delayError;
    final int bufferSize;
    
    public ObservableObserveOn(final ObservableSource<T> source, final Scheduler scheduler, final boolean delayError, final int bufferSize) {
        super(source);
        this.scheduler = scheduler;
        this.delayError = delayError;
        this.bufferSize = bufferSize;
    }
    
    @Override
    protected void subscribeActual(final Observer<? super T> observer) {
        if (this.scheduler instanceof TrampolineScheduler) {
            this.source.subscribe((Observer<? super T>)observer);
        }
        else {
            final Scheduler.Worker w = this.scheduler.createWorker();
            this.source.subscribe(new ObserveOnObserver<Object>((Observer<? super T>)observer, w, this.delayError, this.bufferSize));
        }
    }
    
    static final class ObserveOnObserver<T> extends BasicIntQueueDisposable<T> implements Observer<T>, Runnable
    {
        private static final long serialVersionUID = 6576896619930983584L;
        final Observer<? super T> downstream;
        final Scheduler.Worker worker;
        final boolean delayError;
        final int bufferSize;
        SimpleQueue<T> queue;
        Disposable upstream;
        Throwable error;
        volatile boolean done;
        volatile boolean disposed;
        int sourceMode;
        boolean outputFused;
        
        ObserveOnObserver(final Observer<? super T> actual, final Scheduler.Worker worker, final boolean delayError, final int bufferSize) {
            this.downstream = actual;
            this.worker = worker;
            this.delayError = delayError;
            this.bufferSize = bufferSize;
        }
        
        @Override
        public void onSubscribe(final Disposable d) {
            if (DisposableHelper.validate(this.upstream, d)) {
                this.upstream = d;
                if (d instanceof QueueDisposable) {
                    final QueueDisposable<T> qd = (QueueDisposable<T>)d;
                    final int m = qd.requestFusion(7);
                    if (m == 1) {
                        this.sourceMode = m;
                        this.queue = qd;
                        this.done = true;
                        this.downstream.onSubscribe(this);
                        this.schedule();
                        return;
                    }
                    if (m == 2) {
                        this.sourceMode = m;
                        this.queue = qd;
                        this.downstream.onSubscribe(this);
                        return;
                    }
                }
                this.queue = new SpscLinkedArrayQueue<T>(this.bufferSize);
                this.downstream.onSubscribe(this);
            }
        }
        
        @Override
        public void onNext(final T t) {
            if (this.done) {
                return;
            }
            if (this.sourceMode != 2) {
                this.queue.offer(t);
            }
            this.schedule();
        }
        
        @Override
        public void onError(final Throwable t) {
            if (this.done) {
                RxJavaPlugins.onError(t);
                return;
            }
            this.error = t;
            this.done = true;
            this.schedule();
        }
        
        @Override
        public void onComplete() {
            if (this.done) {
                return;
            }
            this.done = true;
            this.schedule();
        }
        
        @Override
        public void dispose() {
            if (!this.disposed) {
                this.disposed = true;
                this.upstream.dispose();
                this.worker.dispose();
                if (!this.outputFused && this.getAndIncrement() == 0) {
                    this.queue.clear();
                }
            }
        }
        
        @Override
        public boolean isDisposed() {
            return this.disposed;
        }
        
        void schedule() {
            if (this.getAndIncrement() == 0) {
                this.worker.schedule(this);
            }
        }
        
        void drainNormal() {
            int missed = 1;
            final SimpleQueue<T> q = this.queue;
            final Observer<? super T> a = this.downstream;
            while (!this.checkTerminated(this.done, q.isEmpty(), a)) {
                while (true) {
                    final boolean d = this.done;
                    T v;
                    try {
                        v = q.poll();
                    }
                    catch (final Throwable ex) {
                        Exceptions.throwIfFatal(ex);
                        this.disposed = true;
                        this.upstream.dispose();
                        q.clear();
                        a.onError(ex);
                        this.worker.dispose();
                        return;
                    }
                    final boolean empty = v == null;
                    if (this.checkTerminated(d, empty, a)) {
                        return;
                    }
                    if (empty) {
                        missed = this.addAndGet(-missed);
                        if (missed == 0) {
                            return;
                        }
                        break;
                    }
                    else {
                        a.onNext(v);
                    }
                }
            }
        }
        
        void drainFused() {
            int missed = 1;
            while (!this.disposed) {
                final boolean d = this.done;
                Throwable ex = this.error;
                if (!this.delayError && d && ex != null) {
                    this.disposed = true;
                    this.downstream.onError(this.error);
                    this.worker.dispose();
                    return;
                }
                this.downstream.onNext(null);
                if (d) {
                    this.disposed = true;
                    ex = this.error;
                    if (ex != null) {
                        this.downstream.onError(ex);
                    }
                    else {
                        this.downstream.onComplete();
                    }
                    this.worker.dispose();
                    return;
                }
                missed = this.addAndGet(-missed);
                if (missed == 0) {
                    return;
                }
            }
        }
        
        @Override
        public void run() {
            if (this.outputFused) {
                this.drainFused();
            }
            else {
                this.drainNormal();
            }
        }
        
        boolean checkTerminated(final boolean d, final boolean empty, final Observer<? super T> a) {
            if (this.disposed) {
                this.queue.clear();
                return true;
            }
            if (d) {
                final Throwable e = this.error;
                if (this.delayError) {
                    if (empty) {
                        this.disposed = true;
                        if (e != null) {
                            a.onError(e);
                        }
                        else {
                            a.onComplete();
                        }
                        this.worker.dispose();
                        return true;
                    }
                }
                else {
                    if (e != null) {
                        this.disposed = true;
                        this.queue.clear();
                        a.onError(e);
                        this.worker.dispose();
                        return true;
                    }
                    if (empty) {
                        this.disposed = true;
                        a.onComplete();
                        this.worker.dispose();
                        return true;
                    }
                }
            }
            return false;
        }
        
        @Override
        public int requestFusion(final int mode) {
            if ((mode & 0x2) != 0x0) {
                this.outputFused = true;
                return 2;
            }
            return 0;
        }
        
        @Nullable
        @Override
        public T poll() throws Throwable {
            return this.queue.poll();
        }
        
        @Override
        public void clear() {
            this.queue.clear();
        }
        
        @Override
        public boolean isEmpty() {
            return this.queue.isEmpty();
        }
    }
}
