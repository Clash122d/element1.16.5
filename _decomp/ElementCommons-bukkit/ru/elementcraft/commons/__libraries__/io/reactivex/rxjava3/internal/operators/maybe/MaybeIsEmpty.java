// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.maybe;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.disposables.Disposable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.MaybeObserver;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.MaybeSource;

public final class MaybeIsEmpty<T> extends AbstractMaybeWithUpstream<T, Boolean>
{
    public MaybeIsEmpty(final MaybeSource<T> source) {
        super(source);
    }
    
    @Override
    protected void subscribeActual(final MaybeObserver<? super Boolean> observer) {
        this.source.subscribe(new IsEmptyMaybeObserver<Object>(observer));
    }
    
    static final class IsEmptyMaybeObserver<T> implements MaybeObserver<T>, Disposable
    {
        final MaybeObserver<? super Boolean> downstream;
        Disposable upstream;
        
        IsEmptyMaybeObserver(final MaybeObserver<? super Boolean> downstream) {
            this.downstream = downstream;
        }
        
        @Override
        public void dispose() {
            this.upstream.dispose();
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
            this.downstream.onSuccess(false);
        }
        
        @Override
        public void onError(final Throwable e) {
            this.downstream.onError(e);
        }
        
        @Override
        public void onComplete() {
            this.downstream.onSuccess(true);
        }
    }
}
