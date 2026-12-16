// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.observers;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.util.EndConsumerHelper;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.annotations.NonNull;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.disposables.Disposable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Observer;

public abstract class DefaultObserver<T> implements Observer<T>
{
    private Disposable upstream;
    
    @Override
    public final void onSubscribe(@NonNull final Disposable d) {
        if (EndConsumerHelper.validate(this.upstream, d, this.getClass())) {
            this.upstream = d;
            this.onStart();
        }
    }
    
    protected final void cancel() {
        final Disposable upstream = this.upstream;
        this.upstream = DisposableHelper.DISPOSED;
        upstream.dispose();
    }
    
    protected void onStart() {
    }
}
