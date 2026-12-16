// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.maybe;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.disposables.CancellableDisposable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.Cancellable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.plugins.RxJavaPlugins;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.util.ExceptionHelper;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.exceptions.Exceptions;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.MaybeEmitter;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.disposables.Disposable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.MaybeObserver;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.MaybeOnSubscribe;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Maybe;

public final class MaybeCreate<T> extends Maybe<T>
{
    final MaybeOnSubscribe<T> source;
    
    public MaybeCreate(final MaybeOnSubscribe<T> source) {
        this.source = source;
    }
    
    @Override
    protected void subscribeActual(final MaybeObserver<? super T> observer) {
        final Emitter<T> parent = new Emitter<T>(observer);
        observer.onSubscribe(parent);
        try {
            this.source.subscribe(parent);
        }
        catch (final Throwable ex) {
            Exceptions.throwIfFatal(ex);
            parent.onError(ex);
        }
    }
    
    static final class Emitter<T> extends AtomicReference<Disposable> implements MaybeEmitter<T>, Disposable
    {
        final MaybeObserver<? super T> downstream;
        private static final long serialVersionUID = -2467358622224974244L;
        
        Emitter(final MaybeObserver<? super T> downstream) {
            this.downstream = downstream;
        }
        
        @Override
        public void onSuccess(final T value) {
            if (this.get() != DisposableHelper.DISPOSED) {
                final Disposable d = this.getAndSet(DisposableHelper.DISPOSED);
                if (d != DisposableHelper.DISPOSED) {
                    try {
                        if (value == null) {
                            this.downstream.onError(ExceptionHelper.createNullPointerException("onSuccess called with a null value."));
                        }
                        else {
                            this.downstream.onSuccess(value);
                        }
                    }
                    finally {
                        if (d != null) {
                            d.dispose();
                        }
                    }
                }
            }
        }
        
        @Override
        public void onError(final Throwable t) {
            if (!this.tryOnError(t)) {
                RxJavaPlugins.onError(t);
            }
        }
        
        @Override
        public boolean tryOnError(Throwable t) {
            if (t == null) {
                t = ExceptionHelper.createNullPointerException("onError called with a null Throwable.");
            }
            if (this.get() != DisposableHelper.DISPOSED) {
                final Disposable d = this.getAndSet(DisposableHelper.DISPOSED);
                if (d != DisposableHelper.DISPOSED) {
                    try {
                        this.downstream.onError(t);
                    }
                    finally {
                        if (d != null) {
                            d.dispose();
                        }
                    }
                    return true;
                }
            }
            return false;
        }
        
        @Override
        public void onComplete() {
            if (this.get() != DisposableHelper.DISPOSED) {
                final Disposable d = this.getAndSet(DisposableHelper.DISPOSED);
                if (d != DisposableHelper.DISPOSED) {
                    try {
                        this.downstream.onComplete();
                    }
                    finally {
                        if (d != null) {
                            d.dispose();
                        }
                    }
                }
            }
        }
        
        @Override
        public void setDisposable(final Disposable d) {
            DisposableHelper.set(this, d);
        }
        
        @Override
        public void setCancellable(final Cancellable c) {
            this.setDisposable(new CancellableDisposable(c));
        }
        
        @Override
        public void dispose() {
            DisposableHelper.dispose(this);
        }
        
        @Override
        public boolean isDisposed() {
            return DisposableHelper.isDisposed(this.get());
        }
        
        @Override
        public String toString() {
            return String.format("%s{%s}", this.getClass().getSimpleName(), super.toString());
        }
    }
}
