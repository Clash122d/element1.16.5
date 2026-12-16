// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.subscribers;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.util.BackpressureHelper;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.subscriptions.SubscriptionHelper;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.util.QueueDrainHelper;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.exceptions.MissingBackpressureException;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.disposables.Disposable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.operators.SimplePlainQueue;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscriber;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.util.QueueDrain;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.FlowableSubscriber;

public abstract class QueueDrainSubscriber<T, U, V> extends QueueDrainSubscriberPad4 implements FlowableSubscriber<T>, QueueDrain<U, V>
{
    protected final Subscriber<? super V> downstream;
    protected final SimplePlainQueue<U> queue;
    protected volatile boolean cancelled;
    protected volatile boolean done;
    protected Throwable error;
    
    public QueueDrainSubscriber(final Subscriber<? super V> actual, final SimplePlainQueue<U> queue) {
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
    
    public final boolean fastEnter() {
        return this.wip.get() == 0 && this.wip.compareAndSet(0, 1);
    }
    
    protected final void fastPathEmitMax(final U value, final boolean delayError, final Disposable dispose) {
        final Subscriber<? super V> s = this.downstream;
        final SimplePlainQueue<U> q = this.queue;
        if (this.fastEnter()) {
            final long r = this.requested.get();
            if (r == 0L) {
                dispose.dispose();
                s.onError(MissingBackpressureException.createDefault());
                return;
            }
            if (this.accept(s, value) && r != Long.MAX_VALUE) {
                this.produced(1L);
            }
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
        QueueDrainHelper.drainMaxLoop(q, (Subscriber<? super Object>)s, delayError, dispose, (QueueDrain<U, Object>)this);
    }
    
    protected final void fastPathOrderedEmitMax(final U value, final boolean delayError, final Disposable dispose) {
        final Subscriber<? super V> s = this.downstream;
        final SimplePlainQueue<U> q = this.queue;
        if (this.fastEnter()) {
            final long r = this.requested.get();
            if (r == 0L) {
                this.cancelled = true;
                dispose.dispose();
                s.onError(MissingBackpressureException.createDefault());
                return;
            }
            if (q.isEmpty()) {
                if (this.accept(s, value) && r != Long.MAX_VALUE) {
                    this.produced(1L);
                }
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
        QueueDrainHelper.drainMaxLoop(q, (Subscriber<? super Object>)s, delayError, dispose, (QueueDrain<U, Object>)this);
    }
    
    @Override
    public boolean accept(final Subscriber<? super V> a, final U v) {
        return false;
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
    public final long requested() {
        return this.requested.get();
    }
    
    @Override
    public final long produced(final long n) {
        return this.requested.addAndGet(-n);
    }
    
    public final void requested(final long n) {
        if (SubscriptionHelper.validate(n)) {
            BackpressureHelper.add(this.requested, n);
        }
    }
}
