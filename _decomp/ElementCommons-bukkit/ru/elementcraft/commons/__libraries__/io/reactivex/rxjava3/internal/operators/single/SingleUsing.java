// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.single;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.disposables.Disposable;
import java.util.concurrent.atomic.AtomicReference;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.plugins.RxJavaPlugins;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.exceptions.CompositeException;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.disposables.EmptyDisposable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.exceptions.Exceptions;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.SingleObserver;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.Consumer;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.SingleSource;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.Function;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.Supplier;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Single;

public final class SingleUsing<T, U> extends Single<T>
{
    final Supplier<U> resourceSupplier;
    final Function<? super U, ? extends SingleSource<? extends T>> singleFunction;
    final Consumer<? super U> disposer;
    final boolean eager;
    
    public SingleUsing(final Supplier<U> resourceSupplier, final Function<? super U, ? extends SingleSource<? extends T>> singleFunction, final Consumer<? super U> disposer, final boolean eager) {
        this.resourceSupplier = resourceSupplier;
        this.singleFunction = singleFunction;
        this.disposer = disposer;
        this.eager = eager;
    }
    
    @Override
    protected void subscribeActual(final SingleObserver<? super T> observer) {
        U resource;
        try {
            resource = this.resourceSupplier.get();
        }
        catch (final Throwable ex) {
            Exceptions.throwIfFatal(ex);
            EmptyDisposable.error(ex, observer);
            return;
        }
        SingleSource<? extends T> source;
        try {
            source = Objects.requireNonNull((SingleSource<? extends T>)this.singleFunction.apply(resource), "The singleFunction returned a null SingleSource");
        }
        catch (final Throwable ex2) {
            Exceptions.throwIfFatal(ex2);
            if (this.eager) {
                try {
                    this.disposer.accept(resource);
                }
                catch (final Throwable exc) {
                    Exceptions.throwIfFatal(exc);
                    ex2 = new CompositeException(new Throwable[] { ex2, exc });
                }
            }
            EmptyDisposable.error(ex2, observer);
            if (!this.eager) {
                try {
                    this.disposer.accept(resource);
                }
                catch (final Throwable exc) {
                    Exceptions.throwIfFatal(exc);
                    RxJavaPlugins.onError(exc);
                }
            }
            return;
        }
        source.subscribe(new UsingSingleObserver<Object, Object>(observer, resource, this.eager, this.disposer));
    }
    
    static final class UsingSingleObserver<T, U> extends AtomicReference<Object> implements SingleObserver<T>, Disposable
    {
        private static final long serialVersionUID = -5331524057054083935L;
        final SingleObserver<? super T> downstream;
        final Consumer<? super U> disposer;
        final boolean eager;
        Disposable upstream;
        
        UsingSingleObserver(final SingleObserver<? super T> actual, final U resource, final boolean eager, final Consumer<? super U> disposer) {
            super(resource);
            this.downstream = actual;
            this.eager = eager;
            this.disposer = disposer;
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
            return this.upstream.isDisposed();
        }
        
        @Override
        public void onSubscribe(final Disposable d) {
            if (DisposableHelper.validate(this.upstream, d)) {
                this.upstream = d;
                this.downstream.onSubscribe(this);
            }
        }
        
        @Override
        public void onSuccess(final T value) {
            this.upstream = DisposableHelper.DISPOSED;
            Label_0055: {
                if (this.eager) {
                    final Object u = this.getAndSet(this);
                    if (u != this) {
                        try {
                            this.disposer.accept((Object)u);
                            break Label_0055;
                        }
                        catch (final Throwable ex) {
                            Exceptions.throwIfFatal(ex);
                            this.downstream.onError(ex);
                        }
                    }
                    return;
                }
            }
            this.downstream.onSuccess(value);
            if (!this.eager) {
                this.disposeResource();
            }
        }
        
        @Override
        public void onError(Throwable e) {
            this.upstream = DisposableHelper.DISPOSED;
            if (this.eager) {
                final Object u = this.getAndSet(this);
                if (u == this) {
                    return;
                }
                try {
                    this.disposer.accept((Object)u);
                }
                catch (final Throwable ex) {
                    Exceptions.throwIfFatal(ex);
                    e = new CompositeException(new Throwable[] { e, ex });
                }
            }
            this.downstream.onError(e);
            if (!this.eager) {
                this.disposeResource();
            }
        }
        
        void disposeResource() {
            final Object u = this.getAndSet(this);
            if (u != this) {
                try {
                    this.disposer.accept((Object)u);
                }
                catch (final Throwable ex) {
                    Exceptions.throwIfFatal(ex);
                    RxJavaPlugins.onError(ex);
                }
            }
        }
    }
}
