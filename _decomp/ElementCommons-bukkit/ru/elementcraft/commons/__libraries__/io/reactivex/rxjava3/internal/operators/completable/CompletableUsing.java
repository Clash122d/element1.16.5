// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.completable;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.disposables.Disposable;
import java.util.concurrent.atomic.AtomicReference;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.plugins.RxJavaPlugins;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.exceptions.CompositeException;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.disposables.EmptyDisposable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.exceptions.Exceptions;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.CompletableObserver;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.Consumer;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.CompletableSource;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.Function;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.Supplier;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Completable;

public final class CompletableUsing<R> extends Completable
{
    final Supplier<R> resourceSupplier;
    final Function<? super R, ? extends CompletableSource> completableFunction;
    final Consumer<? super R> disposer;
    final boolean eager;
    
    public CompletableUsing(final Supplier<R> resourceSupplier, final Function<? super R, ? extends CompletableSource> completableFunction, final Consumer<? super R> disposer, final boolean eager) {
        this.resourceSupplier = resourceSupplier;
        this.completableFunction = completableFunction;
        this.disposer = disposer;
        this.eager = eager;
    }
    
    @Override
    protected void subscribeActual(final CompletableObserver observer) {
        R resource;
        try {
            resource = this.resourceSupplier.get();
        }
        catch (final Throwable ex) {
            Exceptions.throwIfFatal(ex);
            EmptyDisposable.error(ex, observer);
            return;
        }
        CompletableSource source;
        try {
            source = Objects.requireNonNull((CompletableSource)this.completableFunction.apply(resource), "The completableFunction returned a null CompletableSource");
        }
        catch (final Throwable ex2) {
            Exceptions.throwIfFatal(ex2);
            if (this.eager) {
                try {
                    this.disposer.accept(resource);
                }
                catch (final Throwable exc) {
                    Exceptions.throwIfFatal(exc);
                    EmptyDisposable.error(new CompositeException(new Throwable[] { ex2, exc }), observer);
                    return;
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
        source.subscribe(new UsingObserver<Object>(observer, resource, this.disposer, this.eager));
    }
    
    static final class UsingObserver<R> extends AtomicReference<Object> implements CompletableObserver, Disposable
    {
        private static final long serialVersionUID = -674404550052917487L;
        final CompletableObserver downstream;
        final Consumer<? super R> disposer;
        final boolean eager;
        Disposable upstream;
        
        UsingObserver(final CompletableObserver actual, final R resource, final Consumer<? super R> disposer, final boolean eager) {
            super(resource);
            this.downstream = actual;
            this.disposer = disposer;
            this.eager = eager;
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
        
        void disposeResource() {
            final Object resource = this.getAndSet(this);
            if (resource != this) {
                try {
                    this.disposer.accept((Object)resource);
                }
                catch (final Throwable ex) {
                    Exceptions.throwIfFatal(ex);
                    RxJavaPlugins.onError(ex);
                }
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
        public void onError(Throwable e) {
            this.upstream = DisposableHelper.DISPOSED;
            if (this.eager) {
                final Object resource = this.getAndSet(this);
                if (resource == this) {
                    return;
                }
                try {
                    this.disposer.accept((Object)resource);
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
        
        @Override
        public void onComplete() {
            this.upstream = DisposableHelper.DISPOSED;
            Label_0055: {
                if (this.eager) {
                    final Object resource = this.getAndSet(this);
                    if (resource != this) {
                        try {
                            this.disposer.accept((Object)resource);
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
            this.downstream.onComplete();
            if (!this.eager) {
                this.disposeResource();
            }
        }
    }
}
