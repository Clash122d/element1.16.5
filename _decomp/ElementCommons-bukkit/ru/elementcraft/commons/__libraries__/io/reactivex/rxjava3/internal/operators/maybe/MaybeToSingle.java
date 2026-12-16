// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.maybe;

import java.util.NoSuchElementException;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.disposables.Disposable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.MaybeObserver;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.SingleObserver;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.MaybeSource;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.fuseable.HasUpstreamMaybeSource;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Single;

public final class MaybeToSingle<T> extends Single<T> implements HasUpstreamMaybeSource<T>
{
    final MaybeSource<T> source;
    final T defaultValue;
    
    public MaybeToSingle(final MaybeSource<T> source, final T defaultValue) {
        this.source = source;
        this.defaultValue = defaultValue;
    }
    
    @Override
    public MaybeSource<T> source() {
        return this.source;
    }
    
    @Override
    protected void subscribeActual(final SingleObserver<? super T> observer) {
        this.source.subscribe(new ToSingleMaybeSubscriber<Object>(observer, this.defaultValue));
    }
    
    static final class ToSingleMaybeSubscriber<T> implements MaybeObserver<T>, Disposable
    {
        final SingleObserver<? super T> downstream;
        final T defaultValue;
        Disposable upstream;
        
        ToSingleMaybeSubscriber(final SingleObserver<? super T> actual, final T defaultValue) {
            this.downstream = actual;
            this.defaultValue = defaultValue;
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
        
        @Override
        public void onComplete() {
            this.upstream = DisposableHelper.DISPOSED;
            if (this.defaultValue != null) {
                this.downstream.onSuccess(this.defaultValue);
            }
            else {
                this.downstream.onError(new NoSuchElementException("The MaybeSource is empty"));
            }
        }
    }
}
