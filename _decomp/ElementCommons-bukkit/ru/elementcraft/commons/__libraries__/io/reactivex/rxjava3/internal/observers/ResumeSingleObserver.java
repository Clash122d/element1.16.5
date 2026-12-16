// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.observers;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.disposables.Disposable;
import java.util.concurrent.atomic.AtomicReference;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.SingleObserver;

public final class ResumeSingleObserver<T> implements SingleObserver<T>
{
    final AtomicReference<Disposable> parent;
    final SingleObserver<? super T> downstream;
    
    public ResumeSingleObserver(final AtomicReference<Disposable> parent, final SingleObserver<? super T> downstream) {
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
}
