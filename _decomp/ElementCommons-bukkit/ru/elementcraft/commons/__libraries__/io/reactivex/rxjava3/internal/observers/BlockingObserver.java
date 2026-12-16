// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.observers;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.util.NotificationLite;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import java.util.Queue;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Observer;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.disposables.Disposable;
import java.util.concurrent.atomic.AtomicReference;

public final class BlockingObserver<T> extends AtomicReference<Disposable> implements Observer<T>, Disposable
{
    private static final long serialVersionUID = -4875965440900746268L;
    public static final Object TERMINATED;
    final Queue<Object> queue;
    
    public BlockingObserver(final Queue<Object> queue) {
        this.queue = queue;
    }
    
    @Override
    public void onSubscribe(final Disposable d) {
        DisposableHelper.setOnce(this, d);
    }
    
    @Override
    public void onNext(final T t) {
        this.queue.offer(NotificationLite.next(t));
    }
    
    @Override
    public void onError(final Throwable t) {
        this.queue.offer(NotificationLite.error(t));
    }
    
    @Override
    public void onComplete() {
        this.queue.offer(NotificationLite.complete());
    }
    
    @Override
    public void dispose() {
        if (DisposableHelper.dispose(this)) {
            this.queue.offer(BlockingObserver.TERMINATED);
        }
    }
    
    @Override
    public boolean isDisposed() {
        return this.get() == DisposableHelper.DISPOSED;
    }
    
    static {
        TERMINATED = new Object();
    }
}
