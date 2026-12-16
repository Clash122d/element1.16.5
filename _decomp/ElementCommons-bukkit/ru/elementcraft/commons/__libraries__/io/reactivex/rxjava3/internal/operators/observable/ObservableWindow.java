// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.observable;

import java.util.Iterator;
import java.util.ArrayDeque;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.subjects.Subject;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.subjects.UnicastSubject;
import java.util.concurrent.atomic.AtomicBoolean;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.disposables.Disposable;
import java.util.concurrent.atomic.AtomicInteger;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Observer;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.ObservableSource;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Observable;

public final class ObservableWindow<T> extends AbstractObservableWithUpstream<T, Observable<T>>
{
    final long count;
    final long skip;
    final int capacityHint;
    
    public ObservableWindow(final ObservableSource<T> source, final long count, final long skip, final int capacityHint) {
        super(source);
        this.count = count;
        this.skip = skip;
        this.capacityHint = capacityHint;
    }
    
    public void subscribeActual(final Observer<? super Observable<T>> t) {
        if (this.count == this.skip) {
            this.source.subscribe(new WindowExactObserver<Object>((Observer<? super Observable<? super T>>)t, this.count, this.capacityHint));
        }
        else {
            this.source.subscribe(new WindowSkipObserver<Object>((Observer<? super Observable<? super T>>)t, this.count, this.skip, this.capacityHint));
        }
    }
    
    static final class WindowExactObserver<T> extends AtomicInteger implements Observer<T>, Disposable, Runnable
    {
        private static final long serialVersionUID = -7481782523886138128L;
        final Observer<? super Observable<T>> downstream;
        final long count;
        final int capacityHint;
        final AtomicBoolean cancelled;
        long size;
        Disposable upstream;
        UnicastSubject<T> window;
        
        WindowExactObserver(final Observer<? super Observable<T>> actual, final long count, final int capacityHint) {
            this.downstream = actual;
            this.count = count;
            this.capacityHint = capacityHint;
            this.cancelled = new AtomicBoolean();
            this.lazySet(1);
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
            UnicastSubject<T> w = this.window;
            ObservableWindowSubscribeIntercept<T> intercept = null;
            if (w == null && !this.cancelled.get()) {
                this.getAndIncrement();
                w = UnicastSubject.create(this.capacityHint, this);
                this.window = w;
                intercept = new ObservableWindowSubscribeIntercept<T>(w);
                this.downstream.onNext(intercept);
            }
            if (w != null) {
                w.onNext(t);
                final long size = this.size + 1L;
                this.size = size;
                if (size >= this.count) {
                    this.size = 0L;
                    this.window = null;
                    w.onComplete();
                }
                if (intercept != null && intercept.tryAbandon()) {
                    this.window = null;
                    w.onComplete();
                    w = null;
                }
            }
        }
        
        @Override
        public void onError(final Throwable t) {
            final UnicastSubject<T> w = this.window;
            if (w != null) {
                this.window = null;
                w.onError(t);
            }
            this.downstream.onError(t);
        }
        
        @Override
        public void onComplete() {
            final UnicastSubject<T> w = this.window;
            if (w != null) {
                this.window = null;
                w.onComplete();
            }
            this.downstream.onComplete();
        }
        
        @Override
        public void dispose() {
            if (this.cancelled.compareAndSet(false, true)) {
                this.run();
            }
        }
        
        @Override
        public boolean isDisposed() {
            return this.cancelled.get();
        }
        
        @Override
        public void run() {
            if (this.decrementAndGet() == 0) {
                this.upstream.dispose();
            }
        }
    }
    
    static final class WindowSkipObserver<T> extends AtomicInteger implements Observer<T>, Disposable, Runnable
    {
        private static final long serialVersionUID = 3366976432059579510L;
        final Observer<? super Observable<T>> downstream;
        final long count;
        final long skip;
        final int capacityHint;
        final ArrayDeque<UnicastSubject<T>> windows;
        final AtomicBoolean cancelled;
        long index;
        long firstEmission;
        Disposable upstream;
        
        WindowSkipObserver(final Observer<? super Observable<T>> actual, final long count, final long skip, final int capacityHint) {
            this.downstream = actual;
            this.count = count;
            this.skip = skip;
            this.capacityHint = capacityHint;
            this.windows = new ArrayDeque<UnicastSubject<T>>();
            this.cancelled = new AtomicBoolean();
            this.lazySet(1);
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
            final ArrayDeque<UnicastSubject<T>> ws = this.windows;
            final long i = this.index;
            final long s = this.skip;
            ObservableWindowSubscribeIntercept<T> intercept = null;
            if (i % s == 0L && !this.cancelled.get()) {
                this.getAndIncrement();
                final UnicastSubject<T> w = UnicastSubject.create(this.capacityHint, this);
                intercept = new ObservableWindowSubscribeIntercept<T>(w);
                ws.offer(w);
                this.downstream.onNext(intercept);
            }
            final long c = this.firstEmission + 1L;
            for (final UnicastSubject<T> w2 : ws) {
                w2.onNext(t);
            }
            if (c >= this.count) {
                ws.poll().onComplete();
                if (ws.isEmpty() && this.cancelled.get()) {
                    return;
                }
                this.firstEmission = c - s;
            }
            else {
                this.firstEmission = c;
            }
            this.index = i + 1L;
            if (intercept != null && intercept.tryAbandon()) {
                intercept.window.onComplete();
            }
        }
        
        @Override
        public void onError(final Throwable t) {
            final ArrayDeque<UnicastSubject<T>> ws = this.windows;
            while (!ws.isEmpty()) {
                ws.poll().onError(t);
            }
            this.downstream.onError(t);
        }
        
        @Override
        public void onComplete() {
            final ArrayDeque<UnicastSubject<T>> ws = this.windows;
            while (!ws.isEmpty()) {
                ws.poll().onComplete();
            }
            this.downstream.onComplete();
        }
        
        @Override
        public void dispose() {
            if (this.cancelled.compareAndSet(false, true)) {
                this.run();
            }
        }
        
        @Override
        public boolean isDisposed() {
            return this.cancelled.get();
        }
        
        @Override
        public void run() {
            if (this.decrementAndGet() == 0) {
                this.upstream.dispose();
            }
        }
    }
}
