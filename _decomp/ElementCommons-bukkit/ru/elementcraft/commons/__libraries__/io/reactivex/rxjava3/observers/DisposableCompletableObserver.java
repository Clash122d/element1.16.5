// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.observers;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.util.EndConsumerHelper;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.annotations.NonNull;
import java.util.concurrent.atomic.AtomicReference;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.disposables.Disposable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.CompletableObserver;

public abstract class DisposableCompletableObserver implements CompletableObserver, Disposable
{
    final AtomicReference<Disposable> upstream;
    
    public DisposableCompletableObserver() {
        this.upstream = new AtomicReference<Disposable>();
    }
    
    @Override
    public final void onSubscribe(@NonNull final Disposable d) {
        if (EndConsumerHelper.setOnce(this.upstream, d, this.getClass())) {
            this.onStart();
        }
    }
    
    protected void onStart() {
    }
    
    @Override
    public final boolean isDisposed() {
        return this.upstream.get() == DisposableHelper.DISPOSED;
    }
    
    @Override
    public final void dispose() {
        DisposableHelper.dispose(this.upstream);
    }
}
