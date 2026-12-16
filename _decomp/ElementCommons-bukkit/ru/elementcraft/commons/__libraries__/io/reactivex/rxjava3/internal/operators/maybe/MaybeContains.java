// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.maybe;

import java.util.Objects;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.disposables.Disposable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.MaybeObserver;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.SingleObserver;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.MaybeSource;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.fuseable.HasUpstreamMaybeSource;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Single;

public final class MaybeContains<T> extends Single<Boolean> implements HasUpstreamMaybeSource<T>
{
    final MaybeSource<T> source;
    final Object value;
    
    public MaybeContains(final MaybeSource<T> source, final Object value) {
        this.source = source;
        this.value = value;
    }
    
    @Override
    public MaybeSource<T> source() {
        return this.source;
    }
    
    @Override
    protected void subscribeActual(final SingleObserver<? super Boolean> observer) {
        this.source.subscribe(new ContainsMaybeObserver(observer, this.value));
    }
    
    static final class ContainsMaybeObserver implements MaybeObserver<Object>, Disposable
    {
        final SingleObserver<? super Boolean> downstream;
        final Object value;
        Disposable upstream;
        
        ContainsMaybeObserver(final SingleObserver<? super Boolean> actual, final Object value) {
            this.downstream = actual;
            this.value = value;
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
        public void onSuccess(final Object value) {
            this.upstream = DisposableHelper.DISPOSED;
            this.downstream.onSuccess(Objects.equals(value, this.value));
        }
        
        @Override
        public void onError(final Throwable e) {
            this.upstream = DisposableHelper.DISPOSED;
            this.downstream.onError(e);
        }
        
        @Override
        public void onComplete() {
            this.upstream = DisposableHelper.DISPOSED;
            this.downstream.onSuccess(false);
        }
    }
}
