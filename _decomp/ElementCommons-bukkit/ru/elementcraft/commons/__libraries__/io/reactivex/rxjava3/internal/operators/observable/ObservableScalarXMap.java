// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.observable;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.annotations.Nullable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.operators.QueueDisposable;
import java.util.concurrent.atomic.AtomicInteger;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.plugins.RxJavaPlugins;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Observable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.disposables.Disposable;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.disposables.EmptyDisposable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.exceptions.Exceptions;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.Supplier;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.Function;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Observer;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.ObservableSource;

public final class ObservableScalarXMap
{
    private ObservableScalarXMap() {
        throw new IllegalStateException("No instances!");
    }
    
    public static <T, R> boolean tryScalarXMapSubscribe(final ObservableSource<T> source, final Observer<? super R> observer, final Function<? super T, ? extends ObservableSource<? extends R>> mapper) {
        if (!(source instanceof Supplier)) {
            return false;
        }
        T t;
        try {
            t = ((Supplier)source).get();
        }
        catch (final Throwable ex) {
            Exceptions.throwIfFatal(ex);
            EmptyDisposable.error(ex, observer);
            return true;
        }
        if (t == null) {
            EmptyDisposable.complete(observer);
            return true;
        }
        ObservableSource<? extends R> r;
        try {
            r = Objects.requireNonNull((ObservableSource<? extends R>)mapper.apply(t), "The mapper returned a null ObservableSource");
        }
        catch (final Throwable ex2) {
            Exceptions.throwIfFatal(ex2);
            EmptyDisposable.error(ex2, observer);
            return true;
        }
        if (r instanceof Supplier) {
            R u;
            try {
                u = ((Supplier)r).get();
            }
            catch (final Throwable ex3) {
                Exceptions.throwIfFatal(ex3);
                EmptyDisposable.error(ex3, observer);
                return true;
            }
            if (u == null) {
                EmptyDisposable.complete(observer);
                return true;
            }
            final ScalarDisposable<R> sd = new ScalarDisposable<R>(observer, u);
            observer.onSubscribe(sd);
            sd.run();
        }
        else {
            r.subscribe(observer);
        }
        return true;
    }
    
    public static <T, U> Observable<U> scalarXMap(final T value, final Function<? super T, ? extends ObservableSource<? extends U>> mapper) {
        return RxJavaPlugins.onAssembly((Observable<U>)new ScalarXMapObservable(value, (Function<? super Object, ? extends ObservableSource<?>>)mapper));
    }
    
    static final class ScalarXMapObservable<T, R> extends Observable<R>
    {
        final T value;
        final Function<? super T, ? extends ObservableSource<? extends R>> mapper;
        
        ScalarXMapObservable(final T value, final Function<? super T, ? extends ObservableSource<? extends R>> mapper) {
            this.value = value;
            this.mapper = mapper;
        }
        
        public void subscribeActual(final Observer<? super R> observer) {
            ObservableSource<? extends R> other;
            try {
                other = Objects.requireNonNull((ObservableSource<? extends R>)this.mapper.apply(this.value), "The mapper returned a null ObservableSource");
            }
            catch (final Throwable e) {
                Exceptions.throwIfFatal(e);
                EmptyDisposable.error(e, observer);
                return;
            }
            if (other instanceof Supplier) {
                R u;
                try {
                    u = ((Supplier)other).get();
                }
                catch (final Throwable ex) {
                    Exceptions.throwIfFatal(ex);
                    EmptyDisposable.error(ex, observer);
                    return;
                }
                if (u == null) {
                    EmptyDisposable.complete(observer);
                    return;
                }
                final ScalarDisposable<R> sd = new ScalarDisposable<R>(observer, u);
                observer.onSubscribe(sd);
                sd.run();
            }
            else {
                other.subscribe(observer);
            }
        }
    }
    
    public static final class ScalarDisposable<T> extends AtomicInteger implements QueueDisposable<T>, Runnable
    {
        private static final long serialVersionUID = 3880992722410194083L;
        final Observer<? super T> observer;
        final T value;
        static final int START = 0;
        static final int FUSED = 1;
        static final int ON_NEXT = 2;
        static final int ON_COMPLETE = 3;
        
        public ScalarDisposable(final Observer<? super T> observer, final T value) {
            this.observer = observer;
            this.value = value;
        }
        
        @Override
        public boolean offer(final T value) {
            throw new UnsupportedOperationException("Should not be called!");
        }
        
        @Override
        public boolean offer(final T v1, final T v2) {
            throw new UnsupportedOperationException("Should not be called!");
        }
        
        @Nullable
        @Override
        public T poll() {
            if (this.get() == 1) {
                this.lazySet(3);
                return this.value;
            }
            return null;
        }
        
        @Override
        public boolean isEmpty() {
            return this.get() != 1;
        }
        
        @Override
        public void clear() {
            this.lazySet(3);
        }
        
        @Override
        public void dispose() {
            this.set(3);
        }
        
        @Override
        public boolean isDisposed() {
            return this.get() == 3;
        }
        
        @Override
        public int requestFusion(final int mode) {
            if ((mode & 0x1) != 0x0) {
                this.lazySet(1);
                return 1;
            }
            return 0;
        }
        
        @Override
        public void run() {
            if (this.get() == 0 && this.compareAndSet(0, 2)) {
                this.observer.onNext(this.value);
                if (this.get() == 2) {
                    this.lazySet(3);
                    this.observer.onComplete();
                }
            }
        }
    }
}
