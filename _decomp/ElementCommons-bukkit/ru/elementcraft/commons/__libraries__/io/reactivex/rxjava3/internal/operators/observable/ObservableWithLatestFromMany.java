// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.observable;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.plugins.RxJavaPlugins;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.util.HalfSerializer;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.util.AtomicThrowable;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.disposables.Disposable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.disposables.EmptyDisposable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.exceptions.Exceptions;
import java.util.Arrays;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Observer;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.annotations.NonNull;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.Function;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.annotations.Nullable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.ObservableSource;

public final class ObservableWithLatestFromMany<T, R> extends AbstractObservableWithUpstream<T, R>
{
    @Nullable
    final ObservableSource<?>[] otherArray;
    @Nullable
    final Iterable<? extends ObservableSource<?>> otherIterable;
    @NonNull
    final Function<? super Object[], R> combiner;
    
    public ObservableWithLatestFromMany(@NonNull final ObservableSource<T> source, @NonNull final ObservableSource<?>[] otherArray, @NonNull final Function<? super Object[], R> combiner) {
        super(source);
        this.otherArray = otherArray;
        this.otherIterable = null;
        this.combiner = combiner;
    }
    
    public ObservableWithLatestFromMany(@NonNull final ObservableSource<T> source, @NonNull final Iterable<? extends ObservableSource<?>> otherIterable, @NonNull final Function<? super Object[], R> combiner) {
        super(source);
        this.otherArray = null;
        this.otherIterable = otherIterable;
        this.combiner = combiner;
    }
    
    @Override
    protected void subscribeActual(final Observer<? super R> observer) {
        ObservableSource<?>[] others = this.otherArray;
        int n = 0;
        Label_0100: {
            if (others == null) {
                others = new ObservableSource[8];
                try {
                    for (final ObservableSource<?> p : this.otherIterable) {
                        if (n == others.length) {
                            others = Arrays.copyOf(others, n + (n >> 1));
                        }
                        others[n++] = p;
                    }
                    break Label_0100;
                }
                catch (final Throwable ex) {
                    Exceptions.throwIfFatal(ex);
                    EmptyDisposable.error(ex, observer);
                    return;
                }
            }
            n = others.length;
        }
        if (n == 0) {
            new ObservableMap(this.source, new SingletonArrayFunc()).subscribeActual((Observer)observer);
            return;
        }
        final WithLatestFromObserver<T, R> parent = new WithLatestFromObserver<T, R>(observer, this.combiner, n);
        observer.onSubscribe(parent);
        parent.subscribe(others, n);
        this.source.subscribe(parent);
    }
    
    static final class WithLatestFromObserver<T, R> extends AtomicInteger implements Observer<T>, Disposable
    {
        private static final long serialVersionUID = 1577321883966341961L;
        final Observer<? super R> downstream;
        final Function<? super Object[], R> combiner;
        final WithLatestInnerObserver[] observers;
        final AtomicReferenceArray<Object> values;
        final AtomicReference<Disposable> upstream;
        final AtomicThrowable error;
        volatile boolean done;
        
        WithLatestFromObserver(final Observer<? super R> actual, final Function<? super Object[], R> combiner, final int n) {
            this.downstream = actual;
            this.combiner = combiner;
            final WithLatestInnerObserver[] s = new WithLatestInnerObserver[n];
            for (int i = 0; i < n; ++i) {
                s[i] = new WithLatestInnerObserver(this, i);
            }
            this.observers = s;
            this.values = new AtomicReferenceArray<Object>(n);
            this.upstream = new AtomicReference<Disposable>();
            this.error = new AtomicThrowable();
        }
        
        void subscribe(final ObservableSource<?>[] others, final int n) {
            final WithLatestInnerObserver[] observers = this.observers;
            final AtomicReference<Disposable> upstream = this.upstream;
            for (int i = 0; i < n; ++i) {
                if (DisposableHelper.isDisposed(upstream.get()) || this.done) {
                    return;
                }
                others[i].subscribe(observers[i]);
            }
        }
        
        @Override
        public void onSubscribe(final Disposable d) {
            DisposableHelper.setOnce(this.upstream, d);
        }
        
        @Override
        public void onNext(final T t) {
            if (this.done) {
                return;
            }
            final AtomicReferenceArray<Object> ara = this.values;
            final int n = ara.length();
            final Object[] objects = new Object[n + 1];
            objects[0] = t;
            for (int i = 0; i < n; ++i) {
                final Object o = ara.get(i);
                if (o == null) {
                    return;
                }
                objects[i + 1] = o;
            }
            R v;
            try {
                v = Objects.requireNonNull(this.combiner.apply(objects), "combiner returned a null value");
            }
            catch (final Throwable ex) {
                Exceptions.throwIfFatal(ex);
                this.dispose();
                this.onError(ex);
                return;
            }
            HalfSerializer.onNext(this.downstream, v, this, this.error);
        }
        
        @Override
        public void onError(final Throwable t) {
            if (this.done) {
                RxJavaPlugins.onError(t);
                return;
            }
            this.done = true;
            this.cancelAllBut(-1);
            HalfSerializer.onError(this.downstream, t, this, this.error);
        }
        
        @Override
        public void onComplete() {
            if (!this.done) {
                this.done = true;
                this.cancelAllBut(-1);
                HalfSerializer.onComplete(this.downstream, this, this.error);
            }
        }
        
        @Override
        public boolean isDisposed() {
            return DisposableHelper.isDisposed(this.upstream.get());
        }
        
        @Override
        public void dispose() {
            DisposableHelper.dispose(this.upstream);
            for (final WithLatestInnerObserver observer : this.observers) {
                observer.dispose();
            }
        }
        
        void innerNext(final int index, final Object o) {
            this.values.set(index, o);
        }
        
        void innerError(final int index, final Throwable t) {
            this.done = true;
            DisposableHelper.dispose(this.upstream);
            this.cancelAllBut(index);
            HalfSerializer.onError(this.downstream, t, this, this.error);
        }
        
        void innerComplete(final int index, final boolean nonEmpty) {
            if (!nonEmpty) {
                this.done = true;
                this.cancelAllBut(index);
                HalfSerializer.onComplete(this.downstream, this, this.error);
            }
        }
        
        void cancelAllBut(final int index) {
            final WithLatestInnerObserver[] observers = this.observers;
            for (int i = 0; i < observers.length; ++i) {
                if (i != index) {
                    observers[i].dispose();
                }
            }
        }
    }
    
    static final class WithLatestInnerObserver extends AtomicReference<Disposable> implements Observer<Object>
    {
        private static final long serialVersionUID = 3256684027868224024L;
        final WithLatestFromObserver<?, ?> parent;
        final int index;
        boolean hasValue;
        
        WithLatestInnerObserver(final WithLatestFromObserver<?, ?> parent, final int index) {
            this.parent = parent;
            this.index = index;
        }
        
        @Override
        public void onSubscribe(final Disposable d) {
            DisposableHelper.setOnce(this, d);
        }
        
        @Override
        public void onNext(final Object t) {
            if (!this.hasValue) {
                this.hasValue = true;
            }
            this.parent.innerNext(this.index, t);
        }
        
        @Override
        public void onError(final Throwable t) {
            this.parent.innerError(this.index, t);
        }
        
        @Override
        public void onComplete() {
            this.parent.innerComplete(this.index, this.hasValue);
        }
        
        public void dispose() {
            DisposableHelper.dispose(this);
        }
    }
    
    final class SingletonArrayFunc implements Function<T, R>
    {
        @Override
        public R apply(final T t) throws Throwable {
            return Objects.requireNonNull(ObservableWithLatestFromMany.this.combiner.apply(new Object[] { t }), "The combiner returned a null value");
        }
    }
}
