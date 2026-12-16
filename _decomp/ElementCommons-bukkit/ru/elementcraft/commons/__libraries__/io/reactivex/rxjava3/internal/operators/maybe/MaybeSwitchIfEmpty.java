// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.maybe;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.disposables.Disposable;
import java.util.concurrent.atomic.AtomicReference;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.MaybeObserver;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.MaybeSource;

public final class MaybeSwitchIfEmpty<T> extends AbstractMaybeWithUpstream<T, T>
{
    final MaybeSource<? extends T> other;
    
    public MaybeSwitchIfEmpty(final MaybeSource<T> source, final MaybeSource<? extends T> other) {
        super(source);
        this.other = other;
    }
    
    @Override
    protected void subscribeActual(final MaybeObserver<? super T> observer) {
        this.source.subscribe(new SwitchIfEmptyMaybeObserver<Object>((MaybeObserver<? super T>)observer, (MaybeSource<? extends T>)this.other));
    }
    
    static final class SwitchIfEmptyMaybeObserver<T> extends AtomicReference<Disposable> implements MaybeObserver<T>, Disposable
    {
        private static final long serialVersionUID = -2223459372976438024L;
        final MaybeObserver<? super T> downstream;
        final MaybeSource<? extends T> other;
        
        SwitchIfEmptyMaybeObserver(final MaybeObserver<? super T> actual, final MaybeSource<? extends T> other) {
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
                this.other.subscribe(new OtherMaybeObserver<Object>(this.downstream, this));
            }
        }
        
        static final class OtherMaybeObserver<T> implements MaybeObserver<T>
        {
            final MaybeObserver<? super T> downstream;
            final AtomicReference<Disposable> parent;
            
            OtherMaybeObserver(final MaybeObserver<? super T> actual, final AtomicReference<Disposable> parent) {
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
            
            @Override
            public void onComplete() {
                this.downstream.onComplete();
            }
        }
    }
}
