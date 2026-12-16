// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.flowable;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.annotations.Nullable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.util.BackpressureHelper;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.exceptions.Exceptions;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.exceptions.MissingBackpressureException;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.subscriptions.SubscriptionHelper;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.operators.SpscArrayQueue;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.operators.SpscLinkedArrayQueue;
import java.util.concurrent.atomic.AtomicLong;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscription;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.operators.SimplePlainQueue;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.subscriptions.BasicIntQueueSubscription;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.FlowableSubscriber;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscriber;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Flowable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.Consumer;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.Action;

public final class FlowableOnBackpressureBuffer<T> extends AbstractFlowableWithUpstream<T, T>
{
    final int bufferSize;
    final boolean unbounded;
    final boolean delayError;
    final Action onOverflow;
    final Consumer<? super T> onDropped;
    
    public FlowableOnBackpressureBuffer(final Flowable<T> source, final int bufferSize, final boolean unbounded, final boolean delayError, final Action onOverflow, final Consumer<? super T> onDropped) {
        super(source);
        this.bufferSize = bufferSize;
        this.unbounded = unbounded;
        this.delayError = delayError;
        this.onOverflow = onOverflow;
        this.onDropped = onDropped;
    }
    
    @Override
    protected void subscribeActual(final Subscriber<? super T> s) {
        this.source.subscribe(new BackpressureBufferSubscriber<Object>((Subscriber<? super T>)s, this.bufferSize, this.unbounded, this.delayError, this.onOverflow, (Consumer<? super T>)this.onDropped));
    }
    
    static final class BackpressureBufferSubscriber<T> extends BasicIntQueueSubscription<T> implements FlowableSubscriber<T>
    {
        private static final long serialVersionUID = -2514538129242366402L;
        final Subscriber<? super T> downstream;
        final SimplePlainQueue<T> queue;
        final boolean delayError;
        final Action onOverflow;
        final Consumer<? super T> onDropped;
        Subscription upstream;
        volatile boolean cancelled;
        volatile boolean done;
        Throwable error;
        final AtomicLong requested;
        boolean outputFused;
        
        BackpressureBufferSubscriber(final Subscriber<? super T> actual, final int bufferSize, final boolean unbounded, final boolean delayError, final Action onOverflow, final Consumer<? super T> onDropped) {
            this.requested = new AtomicLong();
            this.downstream = actual;
            this.onOverflow = onOverflow;
            this.delayError = delayError;
            this.onDropped = onDropped;
            SimplePlainQueue<T> q;
            if (unbounded) {
                q = new SpscLinkedArrayQueue<T>(bufferSize);
            }
            else {
                q = new SpscArrayQueue<T>(bufferSize);
            }
            this.queue = q;
        }
        
        @Override
        public void onSubscribe(final Subscription s) {
            if (SubscriptionHelper.validate(this.upstream, s)) {
                this.upstream = s;
                this.downstream.onSubscribe(this);
                s.request(Long.MAX_VALUE);
            }
        }
        
        @Override
        public void onNext(final T t) {
            if (!this.queue.offer(t)) {
                this.upstream.cancel();
                final MissingBackpressureException ex = new MissingBackpressureException("Buffer is full");
                try {
                    this.onOverflow.run();
                    this.onDropped.accept(t);
                }
                catch (final Throwable e) {
                    Exceptions.throwIfFatal(e);
                    ex.initCause(e);
                }
                this.onError(ex);
                return;
            }
            if (this.outputFused) {
                this.downstream.onNext(null);
            }
            else {
                this.drain();
            }
        }
        
        @Override
        public void onError(final Throwable t) {
            this.error = t;
            this.done = true;
            if (this.outputFused) {
                this.downstream.onError(t);
            }
            else {
                this.drain();
            }
        }
        
        @Override
        public void onComplete() {
            this.done = true;
            if (this.outputFused) {
                this.downstream.onComplete();
            }
            else {
                this.drain();
            }
        }
        
        @Override
        public void request(final long n) {
            if (!this.outputFused && SubscriptionHelper.validate(n)) {
                BackpressureHelper.add(this.requested, n);
                this.drain();
            }
        }
        
        @Override
        public void cancel() {
            if (!this.cancelled) {
                this.cancelled = true;
                this.upstream.cancel();
                if (!this.outputFused && this.getAndIncrement() == 0) {
                    this.queue.clear();
                }
            }
        }
        
        void drain() {
            if (this.getAndIncrement() == 0) {
                int missed = 1;
                final SimplePlainQueue<T> q = this.queue;
                final Subscriber<? super T> a = this.downstream;
                while (!this.checkTerminated(this.done, q.isEmpty(), a)) {
                    long r;
                    long e;
                    for (r = this.requested.get(), e = 0L; e != r; ++e) {
                        final boolean d = this.done;
                        final T v = q.poll();
                        final boolean empty = v == null;
                        if (this.checkTerminated(d, empty, a)) {
                            return;
                        }
                        if (empty) {
                            break;
                        }
                        a.onNext(v);
                    }
                    if (e == r) {
                        final boolean d = this.done;
                        final boolean empty2 = q.isEmpty();
                        if (this.checkTerminated(d, empty2, a)) {
                            return;
                        }
                    }
                    if (e != 0L && r != Long.MAX_VALUE) {
                        this.requested.addAndGet(-e);
                    }
                    missed = this.addAndGet(-missed);
                    if (missed == 0) {
                        return;
                    }
                }
            }
        }
        
        boolean checkTerminated(final boolean d, final boolean empty, final Subscriber<? super T> a) {
            if (this.cancelled) {
                this.queue.clear();
                return true;
            }
            if (d) {
                if (this.delayError) {
                    if (empty) {
                        final Throwable e = this.error;
                        if (e != null) {
                            a.onError(e);
                        }
                        else {
                            a.onComplete();
                        }
                        return true;
                    }
                }
                else {
                    final Throwable e = this.error;
                    if (e != null) {
                        this.queue.clear();
                        a.onError(e);
                        return true;
                    }
                    if (empty) {
                        a.onComplete();
                        return true;
                    }
                }
            }
            return false;
        }
        
        @Override
        public int requestFusion(final int mode) {
            if ((mode & 0x2) != 0x0) {
                this.outputFused = true;
                return 2;
            }
            return 0;
        }
        
        @Nullable
        @Override
        public T poll() {
            return this.queue.poll();
        }
        
        @Override
        public void clear() {
            this.queue.clear();
        }
        
        @Override
        public boolean isEmpty() {
            return this.queue.isEmpty();
        }
    }
}
