// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.observable;

import java.util.concurrent.TimeoutException;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.plugins.RxJavaPlugins;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.exceptions.Exceptions;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.disposables.SequentialDisposable;
import java.util.concurrent.atomic.AtomicLong;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.disposables.Disposable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Observer;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Observable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.Function;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.ObservableSource;

public final class ObservableTimeout<T, U, V> extends AbstractObservableWithUpstream<T, T>
{
    final ObservableSource<U> firstTimeoutIndicator;
    final Function<? super T, ? extends ObservableSource<V>> itemTimeoutIndicator;
    final ObservableSource<? extends T> other;
    
    public ObservableTimeout(final Observable<T> source, final ObservableSource<U> firstTimeoutIndicator, final Function<? super T, ? extends ObservableSource<V>> itemTimeoutIndicator, final ObservableSource<? extends T> other) {
        super(source);
        this.firstTimeoutIndicator = firstTimeoutIndicator;
        this.itemTimeoutIndicator = itemTimeoutIndicator;
        this.other = other;
    }
    
    @Override
    protected void subscribeActual(final Observer<? super T> observer) {
        if (this.other == null) {
            final TimeoutObserver<T> parent = new TimeoutObserver<T>(observer, this.itemTimeoutIndicator);
            observer.onSubscribe(parent);
            parent.startFirstTimeout(this.firstTimeoutIndicator);
            this.source.subscribe((Observer<? super T>)parent);
        }
        else {
            final TimeoutFallbackObserver<T> parent2 = new TimeoutFallbackObserver<T>(observer, this.itemTimeoutIndicator, this.other);
            observer.onSubscribe(parent2);
            parent2.startFirstTimeout(this.firstTimeoutIndicator);
            this.source.subscribe((Observer<? super T>)parent2);
        }
    }
    
    static final class TimeoutObserver<T> extends AtomicLong implements Observer<T>, Disposable, TimeoutSelectorSupport
    {
        private static final long serialVersionUID = 3764492702657003550L;
        final Observer<? super T> downstream;
        final Function<? super T, ? extends ObservableSource<?>> itemTimeoutIndicator;
        final SequentialDisposable task;
        final AtomicReference<Disposable> upstream;
        
        TimeoutObserver(final Observer<? super T> actual, final Function<? super T, ? extends ObservableSource<?>> itemTimeoutIndicator) {
            this.downstream = actual;
            this.itemTimeoutIndicator = itemTimeoutIndicator;
            this.task = new SequentialDisposable();
            this.upstream = new AtomicReference<Disposable>();
        }
        
        @Override
        public void onSubscribe(final Disposable d) {
            DisposableHelper.setOnce(this.upstream, d);
        }
        
        @Override
        public void onNext(final T t) {
            final long idx = this.get();
            if (idx == Long.MAX_VALUE || !this.compareAndSet(idx, idx + 1L)) {
                return;
            }
            final Disposable d = this.task.get();
            if (d != null) {
                d.dispose();
            }
            this.downstream.onNext(t);
            ObservableSource<?> itemTimeoutObservableSource;
            try {
                itemTimeoutObservableSource = Objects.requireNonNull((ObservableSource<?>)this.itemTimeoutIndicator.apply(t), "The itemTimeoutIndicator returned a null ObservableSource.");
            }
            catch (final Throwable ex) {
                Exceptions.throwIfFatal(ex);
                this.upstream.get().dispose();
                this.getAndSet(Long.MAX_VALUE);
                this.downstream.onError(ex);
                return;
            }
            final TimeoutConsumer consumer = new TimeoutConsumer(idx + 1L, this);
            if (this.task.replace(consumer)) {
                itemTimeoutObservableSource.subscribe(consumer);
            }
        }
        
        void startFirstTimeout(final ObservableSource<?> firstTimeoutIndicator) {
            if (firstTimeoutIndicator != null) {
                final TimeoutConsumer consumer = new TimeoutConsumer(0L, this);
                if (this.task.replace(consumer)) {
                    firstTimeoutIndicator.subscribe(consumer);
                }
            }
        }
        
        @Override
        public void onError(final Throwable t) {
            if (this.getAndSet(Long.MAX_VALUE) != Long.MAX_VALUE) {
                this.task.dispose();
                this.downstream.onError(t);
            }
            else {
                RxJavaPlugins.onError(t);
            }
        }
        
        @Override
        public void onComplete() {
            if (this.getAndSet(Long.MAX_VALUE) != Long.MAX_VALUE) {
                this.task.dispose();
                this.downstream.onComplete();
            }
        }
        
        @Override
        public void onTimeout(final long idx) {
            if (this.compareAndSet(idx, Long.MAX_VALUE)) {
                DisposableHelper.dispose(this.upstream);
                this.downstream.onError(new TimeoutException());
            }
        }
        
        @Override
        public void onTimeoutError(final long idx, final Throwable ex) {
            if (this.compareAndSet(idx, Long.MAX_VALUE)) {
                DisposableHelper.dispose(this.upstream);
                this.downstream.onError(ex);
            }
            else {
                RxJavaPlugins.onError(ex);
            }
        }
        
        @Override
        public void dispose() {
            DisposableHelper.dispose(this.upstream);
            this.task.dispose();
        }
        
        @Override
        public boolean isDisposed() {
            return DisposableHelper.isDisposed(this.upstream.get());
        }
    }
    
    static final class TimeoutFallbackObserver<T> extends AtomicReference<Disposable> implements Observer<T>, Disposable, TimeoutSelectorSupport
    {
        private static final long serialVersionUID = -7508389464265974549L;
        final Observer<? super T> downstream;
        final Function<? super T, ? extends ObservableSource<?>> itemTimeoutIndicator;
        final SequentialDisposable task;
        final AtomicLong index;
        final AtomicReference<Disposable> upstream;
        ObservableSource<? extends T> fallback;
        
        TimeoutFallbackObserver(final Observer<? super T> actual, final Function<? super T, ? extends ObservableSource<?>> itemTimeoutIndicator, final ObservableSource<? extends T> fallback) {
            this.downstream = actual;
            this.itemTimeoutIndicator = itemTimeoutIndicator;
            this.task = new SequentialDisposable();
            this.fallback = fallback;
            this.index = new AtomicLong();
            this.upstream = new AtomicReference<Disposable>();
        }
        
        @Override
        public void onSubscribe(final Disposable d) {
            DisposableHelper.setOnce(this.upstream, d);
        }
        
        @Override
        public void onNext(final T t) {
            final long idx = this.index.get();
            if (idx == Long.MAX_VALUE || !this.index.compareAndSet(idx, idx + 1L)) {
                return;
            }
            final Disposable d = this.task.get();
            if (d != null) {
                d.dispose();
            }
            this.downstream.onNext(t);
            ObservableSource<?> itemTimeoutObservableSource;
            try {
                itemTimeoutObservableSource = Objects.requireNonNull((ObservableSource<?>)this.itemTimeoutIndicator.apply(t), "The itemTimeoutIndicator returned a null ObservableSource.");
            }
            catch (final Throwable ex) {
                Exceptions.throwIfFatal(ex);
                this.upstream.get().dispose();
                this.index.getAndSet(Long.MAX_VALUE);
                this.downstream.onError(ex);
                return;
            }
            final TimeoutConsumer consumer = new TimeoutConsumer(idx + 1L, this);
            if (this.task.replace(consumer)) {
                itemTimeoutObservableSource.subscribe(consumer);
            }
        }
        
        void startFirstTimeout(final ObservableSource<?> firstTimeoutIndicator) {
            if (firstTimeoutIndicator != null) {
                final TimeoutConsumer consumer = new TimeoutConsumer(0L, this);
                if (this.task.replace(consumer)) {
                    firstTimeoutIndicator.subscribe(consumer);
                }
            }
        }
        
        @Override
        public void onError(final Throwable t) {
            if (this.index.getAndSet(Long.MAX_VALUE) != Long.MAX_VALUE) {
                this.task.dispose();
                this.downstream.onError(t);
                this.task.dispose();
            }
            else {
                RxJavaPlugins.onError(t);
            }
        }
        
        @Override
        public void onComplete() {
            if (this.index.getAndSet(Long.MAX_VALUE) != Long.MAX_VALUE) {
                this.task.dispose();
                this.downstream.onComplete();
                this.task.dispose();
            }
        }
        
        @Override
        public void onTimeout(final long idx) {
            if (this.index.compareAndSet(idx, Long.MAX_VALUE)) {
                DisposableHelper.dispose(this.upstream);
                final ObservableSource<? extends T> f = this.fallback;
                this.fallback = null;
                f.subscribe(new ObservableTimeoutTimed.FallbackObserver<Object>(this.downstream, this));
            }
        }
        
        @Override
        public void onTimeoutError(final long idx, final Throwable ex) {
            if (this.index.compareAndSet(idx, Long.MAX_VALUE)) {
                DisposableHelper.dispose(this);
                this.downstream.onError(ex);
            }
            else {
                RxJavaPlugins.onError(ex);
            }
        }
        
        @Override
        public void dispose() {
            DisposableHelper.dispose(this.upstream);
            DisposableHelper.dispose(this);
            this.task.dispose();
        }
        
        @Override
        public boolean isDisposed() {
            return DisposableHelper.isDisposed(this.get());
        }
    }
    
    static final class TimeoutConsumer extends AtomicReference<Disposable> implements Observer<Object>, Disposable
    {
        private static final long serialVersionUID = 8708641127342403073L;
        final TimeoutSelectorSupport parent;
        final long idx;
        
        TimeoutConsumer(final long idx, final TimeoutSelectorSupport parent) {
            this.idx = idx;
            this.parent = parent;
        }
        
        @Override
        public void onSubscribe(final Disposable d) {
            DisposableHelper.setOnce(this, d);
        }
        
        @Override
        public void onNext(final Object t) {
            final Disposable upstream = this.get();
            if (upstream != DisposableHelper.DISPOSED) {
                upstream.dispose();
                ((AtomicReference<DisposableHelper>)this).lazySet(DisposableHelper.DISPOSED);
                this.parent.onTimeout(this.idx);
            }
        }
        
        @Override
        public void onError(final Throwable t) {
            if (this.get() != DisposableHelper.DISPOSED) {
                ((AtomicReference<DisposableHelper>)this).lazySet(DisposableHelper.DISPOSED);
                this.parent.onTimeoutError(this.idx, t);
            }
            else {
                RxJavaPlugins.onError(t);
            }
        }
        
        @Override
        public void onComplete() {
            if (this.get() != DisposableHelper.DISPOSED) {
                ((AtomicReference<DisposableHelper>)this).lazySet(DisposableHelper.DISPOSED);
                this.parent.onTimeout(this.idx);
            }
        }
        
        @Override
        public void dispose() {
            DisposableHelper.dispose(this);
        }
        
        @Override
        public boolean isDisposed() {
            return DisposableHelper.isDisposed(this.get());
        }
    }
    
    interface TimeoutSelectorSupport extends ObservableTimeoutTimed.TimeoutSupport
    {
        void onTimeoutError(final long idx, final Throwable ex);
    }
}
