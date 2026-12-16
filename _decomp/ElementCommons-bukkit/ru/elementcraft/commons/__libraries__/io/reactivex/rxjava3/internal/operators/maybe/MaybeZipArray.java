// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.maybe;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.plugins.RxJavaPlugins;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.exceptions.Exceptions;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.disposables.Disposable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.MaybeObserver;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.Function;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.MaybeSource;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Maybe;

public final class MaybeZipArray<T, R> extends Maybe<R>
{
    final MaybeSource<? extends T>[] sources;
    final Function<? super Object[], ? extends R> zipper;
    
    public MaybeZipArray(final MaybeSource<? extends T>[] sources, final Function<? super Object[], ? extends R> zipper) {
        this.sources = sources;
        this.zipper = zipper;
    }
    
    @Override
    protected void subscribeActual(final MaybeObserver<? super R> observer) {
        final MaybeSource<? extends T>[] sources = this.sources;
        final int n = sources.length;
        if (n == 1) {
            sources[0].subscribe(new MaybeMap.MapMaybeObserver<Object, Object>(observer, new SingletonArrayFunc()));
            return;
        }
        final ZipCoordinator<T, R> parent = new ZipCoordinator<T, R>(observer, n, this.zipper);
        observer.onSubscribe(parent);
        for (int i = 0; i < n; ++i) {
            if (parent.isDisposed()) {
                return;
            }
            final MaybeSource<? extends T> source = sources[i];
            if (source == null) {
                parent.innerError(new NullPointerException("One of the sources is null"), i);
                return;
            }
            source.subscribe(parent.observers[i]);
        }
    }
    
    static final class ZipCoordinator<T, R> extends AtomicInteger implements Disposable
    {
        private static final long serialVersionUID = -5556924161382950569L;
        final MaybeObserver<? super R> downstream;
        final Function<? super Object[], ? extends R> zipper;
        final ZipMaybeObserver<T>[] observers;
        Object[] values;
        
        ZipCoordinator(final MaybeObserver<? super R> observer, final int n, final Function<? super Object[], ? extends R> zipper) {
            super(n);
            this.downstream = observer;
            this.zipper = zipper;
            final ZipMaybeObserver<T>[] o = new ZipMaybeObserver[n];
            for (int i = 0; i < n; ++i) {
                o[i] = new ZipMaybeObserver<T>(this, i);
            }
            this.observers = o;
            this.values = new Object[n];
        }
        
        @Override
        public boolean isDisposed() {
            return this.get() <= 0;
        }
        
        @Override
        public void dispose() {
            if (this.getAndSet(0) > 0) {
                for (final ZipMaybeObserver<?> d : this.observers) {
                    d.dispose();
                }
                this.values = null;
            }
        }
        
        void innerSuccess(final T value, final int index) {
            final Object[] values = this.values;
            if (values != null) {
                values[index] = value;
            }
            if (this.decrementAndGet() == 0) {
                R v;
                try {
                    v = Objects.requireNonNull((R)this.zipper.apply(values), "The zipper returned a null value");
                }
                catch (final Throwable ex) {
                    Exceptions.throwIfFatal(ex);
                    this.values = null;
                    this.downstream.onError(ex);
                    return;
                }
                this.values = null;
                this.downstream.onSuccess(v);
            }
        }
        
        void disposeExcept(final int index) {
            final ZipMaybeObserver<T>[] observers = this.observers;
            final int n = observers.length;
            for (int i = 0; i < index; ++i) {
                observers[i].dispose();
            }
            for (int i = index + 1; i < n; ++i) {
                observers[i].dispose();
            }
        }
        
        void innerError(final Throwable ex, final int index) {
            if (this.getAndSet(0) > 0) {
                this.disposeExcept(index);
                this.values = null;
                this.downstream.onError(ex);
            }
            else {
                RxJavaPlugins.onError(ex);
            }
        }
        
        void innerComplete(final int index) {
            if (this.getAndSet(0) > 0) {
                this.disposeExcept(index);
                this.values = null;
                this.downstream.onComplete();
            }
        }
    }
    
    static final class ZipMaybeObserver<T> extends AtomicReference<Disposable> implements MaybeObserver<T>
    {
        private static final long serialVersionUID = 3323743579927613702L;
        final ZipCoordinator<T, ?> parent;
        final int index;
        
        ZipMaybeObserver(final ZipCoordinator<T, ?> parent, final int index) {
            this.parent = parent;
            this.index = index;
        }
        
        public void dispose() {
            DisposableHelper.dispose(this);
        }
        
        @Override
        public void onSubscribe(final Disposable d) {
            DisposableHelper.setOnce(this, d);
        }
        
        @Override
        public void onSuccess(final T value) {
            this.parent.innerSuccess(value, this.index);
        }
        
        @Override
        public void onError(final Throwable e) {
            this.parent.innerError(e, this.index);
        }
        
        @Override
        public void onComplete() {
            this.parent.innerComplete(this.index);
        }
    }
    
    final class SingletonArrayFunc implements Function<T, R>
    {
        @Override
        public R apply(final T t) throws Throwable {
            return Objects.requireNonNull((R)MaybeZipArray.this.zipper.apply(new Object[] { t }), "The zipper returned a null value");
        }
    }
}
