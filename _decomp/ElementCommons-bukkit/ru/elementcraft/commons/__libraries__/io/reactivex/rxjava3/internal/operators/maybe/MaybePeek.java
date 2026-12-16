// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.maybe;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.exceptions.CompositeException;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.disposables.EmptyDisposable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.plugins.RxJavaPlugins;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.exceptions.Exceptions;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.MaybeObserver;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.MaybeSource;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.Action;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.disposables.Disposable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.Consumer;

public final class MaybePeek<T> extends AbstractMaybeWithUpstream<T, T>
{
    final Consumer<? super Disposable> onSubscribeCall;
    final Consumer<? super T> onSuccessCall;
    final Consumer<? super Throwable> onErrorCall;
    final Action onCompleteCall;
    final Action onAfterTerminate;
    final Action onDisposeCall;
    
    public MaybePeek(final MaybeSource<T> source, final Consumer<? super Disposable> onSubscribeCall, final Consumer<? super T> onSuccessCall, final Consumer<? super Throwable> onErrorCall, final Action onCompleteCall, final Action onAfterTerminate, final Action onDispose) {
        super(source);
        this.onSubscribeCall = onSubscribeCall;
        this.onSuccessCall = onSuccessCall;
        this.onErrorCall = onErrorCall;
        this.onCompleteCall = onCompleteCall;
        this.onAfterTerminate = onAfterTerminate;
        this.onDisposeCall = onDispose;
    }
    
    @Override
    protected void subscribeActual(final MaybeObserver<? super T> observer) {
        this.source.subscribe(new MaybePeekObserver<Object>((MaybeObserver<? super T>)observer, (MaybePeek<? super T>)this));
    }
    
    static final class MaybePeekObserver<T> implements MaybeObserver<T>, Disposable
    {
        final MaybeObserver<? super T> downstream;
        final MaybePeek<T> parent;
        Disposable upstream;
        
        MaybePeekObserver(final MaybeObserver<? super T> actual, final MaybePeek<T> parent) {
            this.downstream = actual;
            this.parent = parent;
        }
        
        @Override
        public void dispose() {
            try {
                this.parent.onDisposeCall.run();
            }
            catch (final Throwable ex) {
                Exceptions.throwIfFatal(ex);
                RxJavaPlugins.onError(ex);
            }
            this.upstream.dispose();
            this.upstream = DisposableHelper.DISPOSED;
        }
        
        @Override
        public boolean isDisposed() {
            return this.upstream.isDisposed();
        }
        
        @Override
        public void onSubscribe(final Disposable d) {
            if (DisposableHelper.validate(this.upstream, d)) {
                try {
                    this.parent.onSubscribeCall.accept(d);
                }
                catch (final Throwable ex) {
                    Exceptions.throwIfFatal(ex);
                    d.dispose();
                    this.upstream = DisposableHelper.DISPOSED;
                    EmptyDisposable.error(ex, this.downstream);
                    return;
                }
                this.upstream = d;
                this.downstream.onSubscribe(this);
            }
        }
        
        @Override
        public void onSuccess(final T value) {
            if (this.upstream == DisposableHelper.DISPOSED) {
                return;
            }
            try {
                this.parent.onSuccessCall.accept(value);
            }
            catch (final Throwable ex) {
                Exceptions.throwIfFatal(ex);
                this.onErrorInner(ex);
                return;
            }
            this.upstream = DisposableHelper.DISPOSED;
            this.downstream.onSuccess(value);
            this.onAfterTerminate();
        }
        
        @Override
        public void onError(final Throwable e) {
            if (this.upstream == DisposableHelper.DISPOSED) {
                RxJavaPlugins.onError(e);
                return;
            }
            this.onErrorInner(e);
        }
        
        void onErrorInner(Throwable e) {
            try {
                this.parent.onErrorCall.accept(e);
            }
            catch (final Throwable ex) {
                Exceptions.throwIfFatal(ex);
                e = new CompositeException(new Throwable[] { e, ex });
            }
            this.upstream = DisposableHelper.DISPOSED;
            this.downstream.onError(e);
            this.onAfterTerminate();
        }
        
        @Override
        public void onComplete() {
            if (this.upstream == DisposableHelper.DISPOSED) {
                return;
            }
            try {
                this.parent.onCompleteCall.run();
            }
            catch (final Throwable ex) {
                Exceptions.throwIfFatal(ex);
                this.onErrorInner(ex);
                return;
            }
            this.upstream = DisposableHelper.DISPOSED;
            this.downstream.onComplete();
            this.onAfterTerminate();
        }
        
        void onAfterTerminate() {
            try {
                this.parent.onAfterTerminate.run();
            }
            catch (final Throwable ex) {
                Exceptions.throwIfFatal(ex);
                RxJavaPlugins.onError(ex);
            }
        }
    }
}
