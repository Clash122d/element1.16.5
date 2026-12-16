// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.maybe;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.plugins.RxJavaPlugins;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.exceptions.Exceptions;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.disposables.Disposable;
import java.util.concurrent.atomic.AtomicInteger;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.MaybeObserver;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.MaybeSource;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.Action;

public final class MaybeDoFinally<T> extends AbstractMaybeWithUpstream<T, T>
{
    final Action onFinally;
    
    public MaybeDoFinally(final MaybeSource<T> source, final Action onFinally) {
        super(source);
        this.onFinally = onFinally;
    }
    
    @Override
    protected void subscribeActual(final MaybeObserver<? super T> observer) {
        this.source.subscribe(new DoFinallyObserver<Object>((MaybeObserver<? super T>)observer, this.onFinally));
    }
    
    static final class DoFinallyObserver<T> extends AtomicInteger implements MaybeObserver<T>, Disposable
    {
        private static final long serialVersionUID = 4109457741734051389L;
        final MaybeObserver<? super T> downstream;
        final Action onFinally;
        Disposable upstream;
        
        DoFinallyObserver(final MaybeObserver<? super T> actual, final Action onFinally) {
            this.downstream = actual;
            this.onFinally = onFinally;
        }
        
        @Override
        public void onSubscribe(final Disposable d) {
            if (DisposableHelper.validate(this.upstream, d)) {
                this.upstream = d;
                this.downstream.onSubscribe(this);
            }
        }
        
        @Override
        public void onSuccess(final T t) {
            this.downstream.onSuccess(t);
            this.runFinally();
        }
        
        @Override
        public void onError(final Throwable t) {
            this.downstream.onError(t);
            this.runFinally();
        }
        
        @Override
        public void onComplete() {
            this.downstream.onComplete();
            this.runFinally();
        }
        
        @Override
        public void dispose() {
            this.upstream.dispose();
            this.runFinally();
        }
        
        @Override
        public boolean isDisposed() {
            return this.upstream.isDisposed();
        }
        
        void runFinally() {
            if (this.compareAndSet(0, 1)) {
                try {
                    this.onFinally.run();
                }
                catch (final Throwable ex) {
                    Exceptions.throwIfFatal(ex);
                    RxJavaPlugins.onError(ex);
                }
            }
        }
    }
}
