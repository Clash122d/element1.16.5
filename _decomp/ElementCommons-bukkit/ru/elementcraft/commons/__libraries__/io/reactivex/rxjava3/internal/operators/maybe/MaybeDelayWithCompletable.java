// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.maybe;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.disposables.Disposable;
import java.util.concurrent.atomic.AtomicReference;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.CompletableObserver;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.MaybeObserver;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.CompletableSource;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.MaybeSource;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Maybe;

public final class MaybeDelayWithCompletable<T> extends Maybe<T>
{
    final MaybeSource<T> source;
    final CompletableSource other;
    
    public MaybeDelayWithCompletable(final MaybeSource<T> source, final CompletableSource other) {
        this.source = source;
        this.other = other;
    }
    
    @Override
    protected void subscribeActual(final MaybeObserver<? super T> observer) {
        this.other.subscribe(new OtherObserver<Object>(observer, this.source));
    }
    
    static final class OtherObserver<T> extends AtomicReference<Disposable> implements CompletableObserver, Disposable
    {
        private static final long serialVersionUID = 703409937383992161L;
        final MaybeObserver<? super T> downstream;
        final MaybeSource<T> source;
        
        OtherObserver(final MaybeObserver<? super T> actual, final MaybeSource<T> source) {
            this.downstream = actual;
            this.source = source;
        }
        
        @Override
        public void onSubscribe(final Disposable d) {
            if (DisposableHelper.setOnce(this, d)) {
                this.downstream.onSubscribe(this);
            }
        }
        
        @Override
        public void onError(final Throwable e) {
            this.downstream.onError(e);
        }
        
        @Override
        public void onComplete() {
            this.source.subscribe(new DelayWithMainObserver<Object>(this, this.downstream));
        }
        
        @Override
        public void dispose() {
            DisposableHelper.dispose(this);
        }
        
        @Override
        public boolean isDisposed() {
            return DisposableHelper.isDisposed(this.get());
        }
    }
    
    static final class DelayWithMainObserver<T> implements MaybeObserver<T>
    {
        final AtomicReference<Disposable> parent;
        final MaybeObserver<? super T> downstream;
        
        DelayWithMainObserver(final AtomicReference<Disposable> parent, final MaybeObserver<? super T> downstream) {
            this.parent = parent;
            this.downstream = downstream;
        }
        
        @Override
        public void onSubscribe(final Disposable d) {
            DisposableHelper.replace(this.parent, d);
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
