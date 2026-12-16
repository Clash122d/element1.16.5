// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.observers;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.util.QueueDrainHelper;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.operators.QueueDisposable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.operators.SimpleQueue;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Observer;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.disposables.Disposable;
import java.util.concurrent.atomic.AtomicReference;

public final class InnerQueuedObserver<T> extends AtomicReference<Disposable> implements Observer<T>, Disposable
{
    private static final long serialVersionUID = -5417183359794346637L;
    final InnerQueuedObserverSupport<T> parent;
    final int prefetch;
    SimpleQueue<T> queue;
    volatile boolean done;
    int fusionMode;
    
    public InnerQueuedObserver(final InnerQueuedObserverSupport<T> parent, final int prefetch) {
        this.parent = parent;
        this.prefetch = prefetch;
    }
    
    @Override
    public void onSubscribe(final Disposable d) {
        if (DisposableHelper.setOnce(this, d)) {
            if (d instanceof QueueDisposable) {
                final QueueDisposable<T> qd = (QueueDisposable<T>)d;
                final int m = qd.requestFusion(3);
                if (m == 1) {
                    this.fusionMode = m;
                    this.queue = qd;
                    this.done = true;
                    this.parent.innerComplete(this);
                    return;
                }
                if (m == 2) {
                    this.fusionMode = m;
                    this.queue = qd;
                    return;
                }
            }
            this.queue = QueueDrainHelper.createQueue(-this.prefetch);
        }
    }
    
    @Override
    public void onNext(final T t) {
        if (this.fusionMode == 0) {
            this.parent.innerNext(this, t);
        }
        else {
            this.parent.drain();
        }
    }
    
    @Override
    public void onError(final Throwable t) {
        this.parent.innerError(this, t);
    }
    
    @Override
    public void onComplete() {
        this.parent.innerComplete(this);
    }
    
    @Override
    public void dispose() {
        DisposableHelper.dispose(this);
    }
    
    @Override
    public boolean isDisposed() {
        return DisposableHelper.isDisposed(this.get());
    }
    
    public boolean isDone() {
        return this.done;
    }
    
    public void setDone() {
        this.done = true;
    }
    
    public SimpleQueue<T> queue() {
        return this.queue;
    }
}
