// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.completable;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.disposables.Disposable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.SingleObserver;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.CompletableObserver;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.SingleSource;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Completable;

public final class CompletableFromSingle<T> extends Completable
{
    final SingleSource<T> single;
    
    public CompletableFromSingle(final SingleSource<T> single) {
        this.single = single;
    }
    
    @Override
    protected void subscribeActual(final CompletableObserver observer) {
        this.single.subscribe(new CompletableFromSingleObserver<Object>(observer));
    }
    
    static final class CompletableFromSingleObserver<T> implements SingleObserver<T>
    {
        final CompletableObserver co;
        
        CompletableFromSingleObserver(final CompletableObserver co) {
            this.co = co;
        }
        
        @Override
        public void onError(final Throwable e) {
            this.co.onError(e);
        }
        
        @Override
        public void onSubscribe(final Disposable d) {
            this.co.onSubscribe(d);
        }
        
        @Override
        public void onSuccess(final T value) {
            this.co.onComplete();
        }
    }
}
