// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.maybe;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.disposables.Disposable;
import java.util.concurrent.atomic.AtomicReference;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.plugins.RxJavaPlugins;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.exceptions.CompositeException;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.disposables.EmptyDisposable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.exceptions.Exceptions;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.MaybeObserver;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.Consumer;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.MaybeSource;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.Function;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.Supplier;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Maybe;

public final class MaybeUsing<T, D> extends Maybe<T>
{
    final Supplier<? extends D> resourceSupplier;
    final Function<? super D, ? extends MaybeSource<? extends T>> sourceSupplier;
    final Consumer<? super D> resourceDisposer;
    final boolean eager;
    
    public MaybeUsing(final Supplier<? extends D> resourceSupplier, final Function<? super D, ? extends MaybeSource<? extends T>> sourceSupplier, final Consumer<? super D> resourceDisposer, final boolean eager) {
        this.resourceSupplier = resourceSupplier;
        this.sourceSupplier = sourceSupplier;
        this.resourceDisposer = resourceDisposer;
        this.eager = eager;
    }
    
    @Override
    protected void subscribeActual(final MaybeObserver<? super T> observer) {
        D resource;
        try {
            resource = (D)this.resourceSupplier.get();
        }
        catch (final Throwable ex) {
            Exceptions.throwIfFatal(ex);
            EmptyDisposable.error(ex, observer);
            return;
        }
        MaybeSource<? extends T> source;
        try {
            source = Objects.requireNonNull((MaybeSource<? extends T>)this.sourceSupplier.apply(resource), "The sourceSupplier returned a null MaybeSource");
        }
        catch (final Throwable ex2) {
            Exceptions.throwIfFatal(ex2);
            if (this.eager) {
                try {
                    this.resourceDisposer.accept(resource);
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
                    this.resourceDisposer.accept(resource);
                }
                catch (final Throwable exc) {
                    Exceptions.throwIfFatal(exc);
                    RxJavaPlugins.onError(exc);
                }
            }
            return;
        }
        source.subscribe(new UsingObserver<Object, Object>(observer, resource, this.resourceDisposer, this.eager));
    }
    
    static final class UsingObserver<T, D> extends AtomicReference<Object> implements MaybeObserver<T>, Disposable
    {
        private static final long serialVersionUID = -674404550052917487L;
        final MaybeObserver<? super T> downstream;
        final Consumer<? super D> disposer;
        final boolean eager;
        Disposable upstream;
        
        UsingObserver(final MaybeObserver<? super T> actual, final D resource, final Consumer<? super D> disposer, final boolean eager) {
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
        public void onSuccess(final T value) {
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
            this.downstream.onSuccess(value);
            if (!this.eager) {
                this.disposeResource();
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
