// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.maybe;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.disposables.Disposable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.SingleObserver;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.MaybeObserver;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.SingleSource;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.fuseable.HasUpstreamSingleSource;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Maybe;

public final class MaybeFromSingle<T> extends Maybe<T> implements HasUpstreamSingleSource<T>
{
    final SingleSource<T> source;
    
    public MaybeFromSingle(final SingleSource<T> source) {
        this.source = source;
    }
    
    @Override
    public SingleSource<T> source() {
        return this.source;
    }
    
    @Override
    protected void subscribeActual(final MaybeObserver<? super T> observer) {
        this.source.subscribe(new FromSingleObserver<Object>(observer));
    }
    
    static final class FromSingleObserver<T> implements SingleObserver<T>, Disposable
    {
        final MaybeObserver<? super T> downstream;
        Disposable upstream;
        
        FromSingleObserver(final MaybeObserver<? super T> downstream) {
            this.downstream = downstream;
        }
        
        @Override
        public void dispose() {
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
            this.downstream.onSuccess(value);
        }
        
        @Override
        public void onError(final Throwable e) {
            this.upstream = DisposableHelper.DISPOSED;
            this.downstream.onError(e);
        }
    }
}
