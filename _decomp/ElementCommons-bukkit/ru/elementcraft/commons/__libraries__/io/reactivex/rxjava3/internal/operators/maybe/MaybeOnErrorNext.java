// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.maybe;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.exceptions.CompositeException;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.exceptions.Exceptions;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.disposables.Disposable;
import java.util.concurrent.atomic.AtomicReference;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.MaybeObserver;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.MaybeSource;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.Function;

public final class MaybeOnErrorNext<T> extends AbstractMaybeWithUpstream<T, T>
{
    final Function<? super Throwable, ? extends MaybeSource<? extends T>> resumeFunction;
    
    public MaybeOnErrorNext(final MaybeSource<T> source, final Function<? super Throwable, ? extends MaybeSource<? extends T>> resumeFunction) {
        super(source);
        this.resumeFunction = resumeFunction;
    }
    
    @Override
    protected void subscribeActual(final MaybeObserver<? super T> observer) {
        this.source.subscribe(new OnErrorNextMaybeObserver<Object>((MaybeObserver<? super T>)observer, (Function<? super Throwable, ? extends MaybeSource<? extends T>>)this.resumeFunction));
    }
    
    static final class OnErrorNextMaybeObserver<T> extends AtomicReference<Disposable> implements MaybeObserver<T>, Disposable
    {
        private static final long serialVersionUID = 2026620218879969836L;
        final MaybeObserver<? super T> downstream;
        final Function<? super Throwable, ? extends MaybeSource<? extends T>> resumeFunction;
        
        OnErrorNextMaybeObserver(final MaybeObserver<? super T> actual, final Function<? super Throwable, ? extends MaybeSource<? extends T>> resumeFunction) {
            this.downstream = actual;
            this.resumeFunction = resumeFunction;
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
        public void onSubscribe(final Disposable d) {
            if (DisposableHelper.setOnce(this, d)) {
                this.downstream.onSubscribe(this);
            }
        }
        
        @Override
        public void onSuccess(final T value) {
            this.downstream.onSuccess(value);
        }
        
        @Override
        public void onError(final Throwable e) {
            MaybeSource<? extends T> m;
            try {
                m = Objects.requireNonNull((MaybeSource<? extends T>)this.resumeFunction.apply(e), "The resumeFunction returned a null MaybeSource");
            }
            catch (final Throwable ex) {
                Exceptions.throwIfFatal(ex);
                this.downstream.onError(new CompositeException(new Throwable[] { e, ex }));
                return;
            }
            DisposableHelper.replace(this, null);
            m.subscribe(new NextMaybeObserver<Object>(this.downstream, this));
        }
        
        @Override
        public void onComplete() {
            this.downstream.onComplete();
        }
        
        static final class NextMaybeObserver<T> implements MaybeObserver<T>
        {
            final MaybeObserver<? super T> downstream;
            final AtomicReference<Disposable> upstream;
            
            NextMaybeObserver(final MaybeObserver<? super T> actual, final AtomicReference<Disposable> d) {
                this.downstream = actual;
                this.upstream = d;
            }
            
            @Override
            public void onSubscribe(final Disposable d) {
                DisposableHelper.setOnce(this.upstream, d);
            }
            
            @Override
            public void onSuccess(final T value) {
                this.downstream.onSuccess(value);
            }
            
            @Override
            public void onError(final Throwable e) {
                this.downstream.onError(e);
            }
            
            @Override
            public void onComplete() {
                this.downstream.onComplete();
            }
        }
    }
}
