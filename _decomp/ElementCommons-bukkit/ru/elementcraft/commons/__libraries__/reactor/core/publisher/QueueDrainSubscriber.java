// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.reactor.core.publisher;

import ru.elementcraft.commons.__libraries__.reactor.util.annotation.Nullable;
import ru.elementcraft.commons.__libraries__.reactor.core.Scannable;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscriber;
import ru.elementcraft.commons.__libraries__.reactor.core.Exceptions;
import ru.elementcraft.commons.__libraries__.reactor.core.Disposable;
import java.util.Queue;
import ru.elementcraft.commons.__libraries__.reactor.core.CoreSubscriber;

abstract class QueueDrainSubscriber<T, U, V> extends QueueDrainSubscriberPad4 implements InnerOperator<T, V>
{
    final CoreSubscriber<? super V> actual;
    final Queue<U> queue;
    volatile boolean cancelled;
    volatile boolean done;
    Throwable error;
    
    QueueDrainSubscriber(final CoreSubscriber<? super V> actual, final Queue<U> queue) {
        this.actual = actual;
        this.queue = queue;
    }
    
    @Override
    public CoreSubscriber<? super V> actual() {
        return this.actual;
    }
    
    public final boolean cancelled() {
        return this.cancelled;
    }
    
    public final boolean done() {
        return this.done;
    }
    
    public final boolean enter() {
        return this.wip.getAndIncrement() == 0;
    }
    
    public final boolean fastEnter() {
        return this.wip.get() == 0 && this.wip.compareAndSet(0, 1);
    }
    
    protected final void fastPathEmitMax(final U value, final boolean delayError, final Disposable dispose) {
        final Subscriber<? super V> s = this.actual;
        final Queue<U> q = this.queue;
        if (this.wip.get() == 0 && this.wip.compareAndSet(0, 1)) {
            final long r = this.requested;
            if (r == 0L) {
                dispose.dispose();
                s.onError(Exceptions.failWithOverflow("Could not emit buffer due to lack of requests"));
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
        drainMaxLoop(q, (Subscriber<? super Object>)s, delayError, dispose, (QueueDrainSubscriber<?, U, Object>)this);
    }
    
    protected final void fastPathOrderedEmitMax(final U value, final boolean delayError, final Disposable dispose) {
        final Subscriber<? super V> s = this.actual;
        final Queue<U> q = this.queue;
        if (this.wip.get() == 0 && this.wip.compareAndSet(0, 1)) {
            final long r = this.requested;
            if (r == 0L) {
                this.cancelled = true;
                dispose.dispose();
                s.onError(Exceptions.failWithOverflow("Could not emit buffer due to lack of requests"));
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
        drainMaxLoop(q, (Subscriber<? super Object>)s, delayError, dispose, (QueueDrainSubscriber<?, U, Object>)this);
    }
    
    public boolean accept(final Subscriber<? super V> a, final U v) {
        return false;
    }
    
    public final Throwable error() {
        return this.error;
    }
    
    public final int leave(final int m) {
        return this.wip.addAndGet(m);
    }
    
    public final long requested() {
        return this.requested;
    }
    
    public final long produced(final long n) {
        return QueueDrainSubscriber.REQUESTED.addAndGet(this, -n);
    }
    
    public final void requested(final long n) {
        if (Operators.validate(n)) {
            Operators.addCap(QueueDrainSubscriber.REQUESTED, this, n);
        }
    }
    
    @Nullable
    @Override
    public Object scanUnsafe(final Scannable.Attr key) {
        if (key == Scannable.Attr.TERMINATED) {
            return this.done;
        }
        if (key == Scannable.Attr.CANCELLED) {
            return this.cancelled;
        }
        if (key == Scannable.Attr.REQUESTED_FROM_DOWNSTREAM) {
            return this.requested;
        }
        if (key == Scannable.Attr.ERROR) {
            return this.error;
        }
        return super.scanUnsafe(key);
    }
    
    static <Q, S> void drainMaxLoop(final Queue<Q> q, final Subscriber<? super S> a, final boolean delayError, final Disposable dispose, final QueueDrainSubscriber<?, Q, S> qd) {
        int missed = 1;
        while (true) {
            final boolean d = qd.done();
            final Q v = q.poll();
            final boolean empty = v == null;
            if (checkTerminated(d, empty, a, delayError, q, qd)) {
                if (dispose != null) {
                    dispose.dispose();
                }
                return;
            }
            if (empty) {
                missed = qd.leave(-missed);
                if (missed == 0) {
                    return;
                }
                continue;
            }
            else {
                final long r = qd.requested();
                if (r == 0L) {
                    q.clear();
                    if (dispose != null) {
                        dispose.dispose();
                    }
                    a.onError(Exceptions.failWithOverflow("Could not emit value due to lack of requests."));
                    return;
                }
                if (!qd.accept(a, v) || r == Long.MAX_VALUE) {
                    continue;
                }
                qd.produced(1L);
            }
        }
    }
    
    static <Q, S> boolean checkTerminated(final boolean d, final boolean empty, final Subscriber<?> s, final boolean delayError, final Queue<?> q, final QueueDrainSubscriber<?, Q, S> qd) {
        if (qd.cancelled()) {
            q.clear();
            return true;
        }
        if (d) {
            if (delayError) {
                if (empty) {
                    final Throwable err = qd.error();
                    if (err != null) {
                        s.onError(err);
                    }
                    else {
                        s.onComplete();
                    }
                    return true;
                }
            }
            else {
                final Throwable err = qd.error();
                if (err != null) {
                    q.clear();
                    s.onError(err);
                    return true;
                }
                if (empty) {
                    s.onComplete();
                    return true;
                }
            }
        }
        return false;
    }
}
