// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.observable;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.exceptions.Exceptions;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.operators.SpscLinkedArrayQueue;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Observer;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.disposables.ArrayCompositeDisposable;
import java.util.concurrent.atomic.AtomicInteger;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.plugins.RxJavaPlugins;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Observable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.disposables.Disposable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.SingleObserver;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.BiPredicate;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.ObservableSource;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.fuseable.FuseToObservable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Single;

public final class ObservableSequenceEqualSingle<T> extends Single<Boolean> implements FuseToObservable<Boolean>
{
    final ObservableSource<? extends T> first;
    final ObservableSource<? extends T> second;
    final BiPredicate<? super T, ? super T> comparer;
    final int bufferSize;
    
    public ObservableSequenceEqualSingle(final ObservableSource<? extends T> first, final ObservableSource<? extends T> second, final BiPredicate<? super T, ? super T> comparer, final int bufferSize) {
        this.first = first;
        this.second = second;
        this.comparer = comparer;
        this.bufferSize = bufferSize;
    }
    
    public void subscribeActual(final SingleObserver<? super Boolean> observer) {
        final EqualCoordinator<T> ec = new EqualCoordinator<T>(observer, this.bufferSize, this.first, this.second, this.comparer);
        observer.onSubscribe(ec);
        ec.subscribe();
    }
    
    @Override
    public Observable<Boolean> fuseToObservable() {
        return RxJavaPlugins.onAssembly((Observable<Boolean>)new ObservableSequenceEqual<Object>(this.first, this.second, this.comparer, this.bufferSize));
    }
    
    static final class EqualCoordinator<T> extends AtomicInteger implements Disposable
    {
        private static final long serialVersionUID = -6178010334400373240L;
        final SingleObserver<? super Boolean> downstream;
        final BiPredicate<? super T, ? super T> comparer;
        final ArrayCompositeDisposable resources;
        final ObservableSource<? extends T> first;
        final ObservableSource<? extends T> second;
        final EqualObserver<T>[] observers;
        volatile boolean cancelled;
        T v1;
        T v2;
        
        EqualCoordinator(final SingleObserver<? super Boolean> actual, final int bufferSize, final ObservableSource<? extends T> first, final ObservableSource<? extends T> second, final BiPredicate<? super T, ? super T> comparer) {
            this.downstream = actual;
            this.first = first;
            this.second = second;
            this.comparer = comparer;
            final EqualObserver<T>[] as = new EqualObserver[2];
            (this.observers = as)[0] = new EqualObserver<T>(this, 0, bufferSize);
            as[1] = new EqualObserver<T>(this, 1, bufferSize);
            this.resources = new ArrayCompositeDisposable(2);
        }
        
        boolean setDisposable(final Disposable d, final int index) {
            return this.resources.setResource(index, d);
        }
        
        void subscribe() {
            final EqualObserver<T>[] as = this.observers;
            this.first.subscribe(as[0]);
            this.second.subscribe(as[1]);
        }
        
        @Override
        public void dispose() {
            if (!this.cancelled) {
                this.cancelled = true;
                this.resources.dispose();
                if (this.getAndIncrement() == 0) {
                    final EqualObserver<T>[] as = this.observers;
                    as[0].queue.clear();
                    as[1].queue.clear();
                }
            }
        }
        
        @Override
        public boolean isDisposed() {
            return this.cancelled;
        }
        
        void cancel(final SpscLinkedArrayQueue<T> q1, final SpscLinkedArrayQueue<T> q2) {
            this.cancelled = true;
            q1.clear();
            q2.clear();
        }
        
        void drain() {
            if (this.getAndIncrement() != 0) {
                return;
            }
            int missed = 1;
            final EqualObserver<T>[] as = this.observers;
            final EqualObserver<T> observer1 = as[0];
            final SpscLinkedArrayQueue<T> q1 = observer1.queue;
            final EqualObserver<T> observer2 = as[1];
            final SpscLinkedArrayQueue<T> q2 = observer2.queue;
            while (!this.cancelled) {
                final boolean d1 = observer1.done;
                if (d1) {
                    final Throwable e = observer1.error;
                    if (e != null) {
                        this.cancel(q1, q2);
                        this.downstream.onError(e);
                        return;
                    }
                }
                final boolean d2 = observer2.done;
                if (d2) {
                    final Throwable e2 = observer2.error;
                    if (e2 != null) {
                        this.cancel(q1, q2);
                        this.downstream.onError(e2);
                        return;
                    }
                }
                if (this.v1 == null) {
                    this.v1 = q1.poll();
                }
                final boolean e3 = this.v1 == null;
                if (this.v2 == null) {
                    this.v2 = q2.poll();
                }
                final boolean e4 = this.v2 == null;
                if (d1 && d2 && e3 && e4) {
                    this.downstream.onSuccess(true);
                    return;
                }
                if (d1 && d2 && e3 != e4) {
                    this.cancel(q1, q2);
                    this.downstream.onSuccess(false);
                    return;
                }
                if (!e3 && !e4) {
                    boolean c;
                    try {
                        c = this.comparer.test((Object)this.v1, (Object)this.v2);
                    }
                    catch (final Throwable ex) {
                        Exceptions.throwIfFatal(ex);
                        this.cancel(q1, q2);
                        this.downstream.onError(ex);
                        return;
                    }
                    if (!c) {
                        this.cancel(q1, q2);
                        this.downstream.onSuccess(false);
                        return;
                    }
                    this.v1 = null;
                    this.v2 = null;
                }
                if (!e3 && !e4) {
                    continue;
                }
                missed = this.addAndGet(-missed);
                if (missed == 0) {
                    return;
                }
            }
            q1.clear();
            q2.clear();
        }
    }
    
    static final class EqualObserver<T> implements Observer<T>
    {
        final EqualCoordinator<T> parent;
        final SpscLinkedArrayQueue<T> queue;
        final int index;
        volatile boolean done;
        Throwable error;
        
        EqualObserver(final EqualCoordinator<T> parent, final int index, final int bufferSize) {
            this.parent = parent;
            this.index = index;
            this.queue = new SpscLinkedArrayQueue<T>(bufferSize);
        }
        
        @Override
        public void onSubscribe(final Disposable d) {
            this.parent.setDisposable(d, this.index);
        }
        
        @Override
        public void onNext(final T t) {
            this.queue.offer(t);
            this.parent.drain();
        }
        
        @Override
        public void onError(final Throwable t) {
            this.error = t;
            this.done = true;
            this.parent.drain();
        }
        
        @Override
        public void onComplete() {
            this.done = true;
            this.parent.drain();
        }
    }
}
