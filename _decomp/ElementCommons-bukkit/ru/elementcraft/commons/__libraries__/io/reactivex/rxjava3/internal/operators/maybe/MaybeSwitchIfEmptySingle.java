// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.maybe;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.disposables.Disposable;
import java.util.concurrent.atomic.AtomicReference;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.MaybeObserver;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.SingleObserver;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.SingleSource;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.MaybeSource;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.fuseable.HasUpstreamMaybeSource;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Single;

public final class MaybeSwitchIfEmptySingle<T> extends Single<T> implements HasUpstreamMaybeSource<T>
{
    final MaybeSource<T> source;
    final SingleSource<? extends T> other;
    
    public MaybeSwitchIfEmptySingle(final MaybeSource<T> source, final SingleSource<? extends T> other) {
        this.source = source;
        this.other = other;
    }
    
    @Override
    public MaybeSource<T> source() {
        return this.source;
    }
    
    @Override
    protected void subscribeActual(final SingleObserver<? super T> observer) {
        this.source.subscribe(new SwitchIfEmptyMaybeObserver<Object>(observer, this.other));
    }
    
    static final class SwitchIfEmptyMaybeObserver<T> extends AtomicReference<Disposable> implements MaybeObserver<T>, Disposable
    {
        private static final long serialVersionUID = 4603919676453758899L;
        final SingleObserver<? super T> downstream;
        final SingleSource<? extends T> other;
        
        SwitchIfEmptyMaybeObserver(final SingleObserver<? super T> actual, final SingleSource<? extends T> other) {
            this.downstream = actual;
            this.other = other;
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
            this.downstream.onError(e);
        }
        
        @Override
        public void onComplete() {
            final Disposable d = this.get();
            if (d != DisposableHelper.DISPOSED && this.compareAndSet(d, null)) {
                this.other.subscribe(new OtherSingleObserver<Object>(this.downstream, this));
            }
        }
        
        static final class OtherSingleObserver<T> implements SingleObserver<T>
        {
            final SingleObserver<? super T> downstream;
            final AtomicReference<Disposable> parent;
            
            OtherSingleObserver(final SingleObserver<? super T> actual, final AtomicReference<Disposable> parent) {
                this.downstream = actual;
                this.parent = parent;
            }
            
            @Override
            public void onSubscribe(final Disposable d) {
                DisposableHelper.setOnce(this.parent, d);
            }
            
            @Override
            public void onSuccess(final T value) {
                this.downstream.onSuccess(value);
            }
            
            @Override
            public void onError(final Throwable e) {
                this.downstream.onError(e);
            }
        }
    }
}
