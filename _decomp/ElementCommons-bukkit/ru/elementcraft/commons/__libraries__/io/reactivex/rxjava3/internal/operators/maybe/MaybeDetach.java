// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.maybe;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.disposables.Disposable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.MaybeObserver;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.MaybeSource;

public final class MaybeDetach<T> extends AbstractMaybeWithUpstream<T, T>
{
    public MaybeDetach(final MaybeSource<T> source) {
        super(source);
    }
    
    @Override
    protected void subscribeActual(final MaybeObserver<? super T> observer) {
        this.source.subscribe(new DetachMaybeObserver<Object>((MaybeObserver<? super T>)observer));
    }
    
    static final class DetachMaybeObserver<T> implements MaybeObserver<T>, Disposable
    {
        MaybeObserver<? super T> downstream;
        Disposable upstream;
        
        DetachMaybeObserver(final MaybeObserver<? super T> downstream) {
            this.downstream = downstream;
        }
        
        @Override
        public void dispose() {
            this.downstream = null;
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
                this.upstream = d;
                this.downstream.onSubscribe(this);
            }
        }
        
        @Override
        public void onSuccess(final T value) {
            this.upstream = DisposableHelper.DISPOSED;
            final MaybeObserver<? super T> a = this.downstream;
            if (a != null) {
                this.downstream = null;
                a.onSuccess(value);
            }
        }
        
        @Override
        public void onError(final Throwable e) {
            this.upstream = DisposableHelper.DISPOSED;
            final MaybeObserver<? super T> a = this.downstream;
            if (a != null) {
                this.downstream = null;
                a.onError(e);
            }
        }
        
        @Override
        public void onComplete() {
            this.upstream = DisposableHelper.DISPOSED;
            final MaybeObserver<? super T> a = this.downstream;
            if (a != null) {
                this.downstream = null;
                a.onComplete();
            }
        }
    }
}
