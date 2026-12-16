// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.observers;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.util.QueueDrainHelper;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.disposables.Disposable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.operators.SimplePlainQueue;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.util.ObservableQueueDrain;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Observer;

public abstract class QueueDrainObserver<T, U, V> extends QueueDrainSubscriberPad2 implements Observer<T>, ObservableQueueDrain<U, V>
{
    protected final Observer<? super V> downstream;
    protected final SimplePlainQueue<U> queue;
    protected volatile boolean cancelled;
    protected volatile boolean done;
    protected Throwable error;
    
    public QueueDrainObserver(final Observer<? super V> actual, final SimplePlainQueue<U> queue) {
        this.downstream = actual;
        this.queue = queue;
    }
    
    @Override
    public final boolean cancelled() {
        return this.cancelled;
    }
    
    @Override
    public final boolean done() {
        return this.done;
    }
    
    @Override
    public final boolean enter() {
        return this.wip.getAndIncrement() == 0;
    }
    
    protected final void fastPathEmit(final U value, final boolean delayError, final Disposable dispose) {
        final Observer<? super V> observer = this.downstream;
        final SimplePlainQueue<U> q = this.queue;
        if (this.wip.get() == 0 && this.wip.compareAndSet(0, 1)) {
            this.accept(observer, value);
            if (this.leave(-1) == 0) {
                return;
            }
        }
        else {
            q.offer(value);
            if (!this.enter()) {
                return;
            }
        }
        QueueDrainHelper.drainLoop(q, (Observer<? super Object>)observer, delayError, dispose, (ObservableQueueDrain<U, Object>)this);
    }
    
    protected final void fastPathOrderedEmit(final U value, final boolean delayError, final Disposable disposable) {
        final Observer<? super V> observer = this.downstream;
        final SimplePlainQueue<U> q = this.queue;
        if (this.wip.get() == 0 && this.wip.compareAndSet(0, 1)) {
            if (q.isEmpty()) {
                this.accept(observer, value);
                if (this.leave(-1) == 0) {
                    return;
                }
            }
            else {
                q.offer(value);
            }
        }
        else {
            q.offer(value);
            if (!this.enter()) {
                return;
            }
        }
        QueueDrainHelper.drainLoop(q, (Observer<? super Object>)observer, delayError, disposable, (ObservableQueueDrain<U, Object>)this);
    }
    
    @Override
    public final Throwable error() {
        return this.error;
    }
    
    @Override
    public final int leave(final int m) {
        return this.wip.addAndGet(m);
    }
    
    @Override
    public void accept(final Observer<? super V> a, final U v) {
    }
}
