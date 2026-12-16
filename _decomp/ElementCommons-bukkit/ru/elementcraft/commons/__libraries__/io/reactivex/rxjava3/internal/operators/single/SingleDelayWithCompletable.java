// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.single;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.observers.ResumeSingleObserver;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.disposables.Disposable;
import java.util.concurrent.atomic.AtomicReference;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.CompletableObserver;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.SingleObserver;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.CompletableSource;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.SingleSource;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Single;

public final class SingleDelayWithCompletable<T> extends Single<T>
{
    final SingleSource<T> source;
    final CompletableSource other;
    
    public SingleDelayWithCompletable(final SingleSource<T> source, final CompletableSource other) {
        this.source = source;
        this.other = other;
    }
    
    @Override
    protected void subscribeActual(final SingleObserver<? super T> observer) {
        this.other.subscribe(new OtherObserver<Object>(observer, this.source));
    }
    
    static final class OtherObserver<T> extends AtomicReference<Disposable> implements CompletableObserver, Disposable
    {
        private static final long serialVersionUID = -8565274649390031272L;
        final SingleObserver<? super T> downstream;
        final SingleSource<T> source;
        
        OtherObserver(final SingleObserver<? super T> actual, final SingleSource<T> source) {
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
            this.source.subscribe(new ResumeSingleObserver<Object>(this, this.downstream));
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
}
