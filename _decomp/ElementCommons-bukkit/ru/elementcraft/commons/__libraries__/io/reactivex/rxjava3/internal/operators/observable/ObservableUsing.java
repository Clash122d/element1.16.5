// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.observable;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.plugins.RxJavaPlugins;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.disposables.Disposable;
import java.util.concurrent.atomic.AtomicBoolean;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.exceptions.CompositeException;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.disposables.EmptyDisposable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.exceptions.Exceptions;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Observer;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.Consumer;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.ObservableSource;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.Function;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.Supplier;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Observable;

public final class ObservableUsing<T, D> extends Observable<T>
{
    final Supplier<? extends D> resourceSupplier;
    final Function<? super D, ? extends ObservableSource<? extends T>> sourceSupplier;
    final Consumer<? super D> disposer;
    final boolean eager;
    
    public ObservableUsing(final Supplier<? extends D> resourceSupplier, final Function<? super D, ? extends ObservableSource<? extends T>> sourceSupplier, final Consumer<? super D> disposer, final boolean eager) {
        this.resourceSupplier = resourceSupplier;
        this.sourceSupplier = sourceSupplier;
        this.disposer = disposer;
        this.eager = eager;
    }
    
    public void subscribeActual(final Observer<? super T> observer) {
        D resource;
        try {
            resource = (D)this.resourceSupplier.get();
        }
        catch (final Throwable e) {
            Exceptions.throwIfFatal(e);
            EmptyDisposable.error(e, observer);
            return;
        }
        ObservableSource<? extends T> source;
        try {
            source = Objects.requireNonNull((ObservableSource<? extends T>)this.sourceSupplier.apply(resource), "The sourceSupplier returned a null ObservableSource");
        }
        catch (final Throwable e2) {
            Exceptions.throwIfFatal(e2);
            try {
                this.disposer.accept(resource);
            }
            catch (final Throwable ex) {
                Exceptions.throwIfFatal(ex);
                EmptyDisposable.error(new CompositeException(new Throwable[] { e2, ex }), observer);
                return;
            }
            EmptyDisposable.error(e2, observer);
            return;
        }
        final UsingObserver<T, D> us = new UsingObserver<T, D>(observer, resource, this.disposer, this.eager);
        source.subscribe(us);
    }
    
    static final class UsingObserver<T, D> extends AtomicBoolean implements Observer<T>, Disposable
    {
        private static final long serialVersionUID = 5904473792286235046L;
        final Observer<? super T> downstream;
        final D resource;
        final Consumer<? super D> disposer;
        final boolean eager;
        Disposable upstream;
        
        UsingObserver(final Observer<? super T> actual, final D resource, final Consumer<? super D> disposer, final boolean eager) {
            this.downstream = actual;
            this.resource = resource;
            this.disposer = disposer;
            this.eager = eager;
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
            this.downstream.onNext(t);
        }
        
        @Override
        public void onError(Throwable t) {
            if (this.eager) {
                if (this.compareAndSet(false, true)) {
                    try {
                        this.disposer.accept(this.resource);
                    }
                    catch (final Throwable e) {
                        Exceptions.throwIfFatal(e);
                        t = new CompositeException(new Throwable[] { t, e });
                    }
                }
                this.downstream.onError(t);
            }
            else {
                this.downstream.onError(t);
                this.disposeResource();
            }
        }
        
        @Override
        public void onComplete() {
            if (this.eager) {
                if (this.compareAndSet(false, true)) {
                    try {
                        this.disposer.accept(this.resource);
                    }
                    catch (final Throwable e) {
                        Exceptions.throwIfFatal(e);
                        this.downstream.onError(e);
                        return;
                    }
                }
                this.downstream.onComplete();
            }
            else {
                this.downstream.onComplete();
                this.disposeResource();
            }
        }
        
        @Override
        public void dispose() {
            if (this.eager) {
                this.disposeResource();
                this.upstream.dispose();
                this.upstream = DisposableHelper.DISPOSED;
            }
            else {
                this.upstream.dispose();
                this.upstream = DisposableHelper.DISPOSED;
                this.disposeResource();
            }
        }
        
        @Override
        public boolean isDisposed() {
            return this.get();
        }
        
        void disposeResource() {
            if (this.compareAndSet(false, true)) {
                try {
                    this.disposer.accept(this.resource);
                }
                catch (final Throwable e) {
                    Exceptions.throwIfFatal(e);
                    RxJavaPlugins.onError(e);
                }
            }
        }
    }
}
