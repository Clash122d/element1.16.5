// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.processors;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.util.BackpressureHelper;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.subscriptions.SubscriptionHelper;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.annotations.Nullable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.subscriptions.EmptySubscription;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.plugins.RxJavaPlugins;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.util.ExceptionHelper;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscription;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.functions.ObjectHelper;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.annotations.NonNull;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.annotations.CheckReturnValue;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Flowable;
import java.util.concurrent.atomic.AtomicLong;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.subscriptions.BasicIntQueueSubscription;
import java.util.concurrent.atomic.AtomicBoolean;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscriber;
import java.util.concurrent.atomic.AtomicReference;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.operators.SpscLinkedArrayQueue;

public final class UnicastProcessor<T> extends FlowableProcessor<T>
{
    final SpscLinkedArrayQueue<T> queue;
    final AtomicReference<Runnable> onTerminate;
    final boolean delayError;
    volatile boolean done;
    Throwable error;
    final AtomicReference<Subscriber<? super T>> downstream;
    volatile boolean cancelled;
    final AtomicBoolean once;
    final BasicIntQueueSubscription<T> wip;
    final AtomicLong requested;
    boolean enableOperatorFusion;
    
    @CheckReturnValue
    @NonNull
    public static <T> UnicastProcessor<T> create() {
        return new UnicastProcessor<T>(Flowable.bufferSize(), null, true);
    }
    
    @CheckReturnValue
    @NonNull
    public static <T> UnicastProcessor<T> create(final int capacityHint) {
        ObjectHelper.verifyPositive(capacityHint, "capacityHint");
        return new UnicastProcessor<T>(capacityHint, null, true);
    }
    
    @CheckReturnValue
    @NonNull
    public static <T> UnicastProcessor<T> create(final boolean delayError) {
        return new UnicastProcessor<T>(Flowable.bufferSize(), null, delayError);
    }
    
    @CheckReturnValue
    @NonNull
    public static <T> UnicastProcessor<T> create(final int capacityHint, @NonNull final Runnable onTerminate) {
        return create(capacityHint, onTerminate, true);
    }
    
    @CheckReturnValue
    @NonNull
    public static <T> UnicastProcessor<T> create(final int capacityHint, @NonNull final Runnable onTerminate, final boolean delayError) {
        Objects.requireNonNull(onTerminate, "onTerminate");
        ObjectHelper.verifyPositive(capacityHint, "capacityHint");
        return new UnicastProcessor<T>(capacityHint, onTerminate, delayError);
    }
    
    UnicastProcessor(final int capacityHint, final Runnable onTerminate, final boolean delayError) {
        this.queue = new SpscLinkedArrayQueue<T>(capacityHint);
        this.onTerminate = new AtomicReference<Runnable>(onTerminate);
        this.delayError = delayError;
        this.downstream = new AtomicReference<Subscriber<? super T>>();
        this.once = new AtomicBoolean();
        this.wip = new UnicastQueueSubscription();
        this.requested = new AtomicLong();
    }
    
    void doTerminate() {
        final Runnable r = this.onTerminate.getAndSet(null);
        if (r != null) {
            r.run();
        }
    }
    
    void drainRegular(final Subscriber<? super T> a) {
        int missed = 1;
        final SpscLinkedArrayQueue<T> q = this.queue;
        final boolean failFast = !this.delayError;
        while (true) {
            long r;
            long e;
            for (r = this.requested.get(), e = 0L; r != e; ++e) {
                final boolean d = this.done;
                final T t = q.poll();
                final boolean empty = t == null;
                if (this.checkTerminated(failFast, d, empty, a, q)) {
                    return;
                }
                if (empty) {
                    break;
                }
                a.onNext(t);
            }
            if (r == e && this.checkTerminated(failFast, this.done, q.isEmpty(), a, q)) {
                return;
            }
            if (e != 0L && r != Long.MAX_VALUE) {
                this.requested.addAndGet(-e);
            }
            missed = this.wip.addAndGet(-missed);
            if (missed == 0) {
                return;
            }
        }
    }
    
    void drainFused(final Subscriber<? super T> a) {
        int missed = 1;
        final SpscLinkedArrayQueue<T> q = this.queue;
        final boolean failFast = !this.delayError;
        while (!this.cancelled) {
            final boolean d = this.done;
            if (failFast && d && this.error != null) {
                q.clear();
                this.downstream.lazySet(null);
                a.onError(this.error);
                return;
            }
            a.onNext(null);
            if (d) {
                this.downstream.lazySet(null);
                final Throwable ex = this.error;
                if (ex != null) {
                    a.onError(ex);
                }
                else {
                    a.onComplete();
                }
                return;
            }
            missed = this.wip.addAndGet(-missed);
            if (missed == 0) {
                return;
            }
        }
        this.downstream.lazySet(null);
    }
    
    void drain() {
        if (this.wip.getAndIncrement() != 0) {
            return;
        }
        int missed = 1;
        Subscriber<? super T> a;
        for (a = this.downstream.get(); a == null; a = this.downstream.get()) {
            missed = this.wip.addAndGet(-missed);
            if (missed == 0) {
                return;
            }
        }
        if (this.enableOperatorFusion) {
            this.drainFused(a);
        }
        else {
            this.drainRegular(a);
        }
    }
    
    boolean checkTerminated(final boolean failFast, final boolean d, final boolean empty, final Subscriber<? super T> a, final SpscLinkedArrayQueue<T> q) {
        if (this.cancelled) {
            q.clear();
            this.downstream.lazySet(null);
            return true;
        }
        if (d) {
            if (failFast && this.error != null) {
                q.clear();
                this.downstream.lazySet(null);
                a.onError(this.error);
                return true;
            }
            if (empty) {
                final Throwable e = this.error;
                this.downstream.lazySet(null);
                if (e != null) {
                    a.onError(e);
                }
                else {
                    a.onComplete();
                }
                return true;
            }
        }
        return false;
    }
    
    @Override
    public void onSubscribe(final Subscription s) {
        if (this.done || this.cancelled) {
            s.cancel();
        }
        else {
            s.request(Long.MAX_VALUE);
        }
    }
    
    @Override
    public void onNext(final T t) {
        ExceptionHelper.nullCheck(t, "onNext called with a null value.");
        if (this.done || this.cancelled) {
            return;
        }
        this.queue.offer(t);
        this.drain();
    }
    
    @Override
    public void onError(final Throwable t) {
        ExceptionHelper.nullCheck(t, "onError called with a null Throwable.");
        if (this.done || this.cancelled) {
            RxJavaPlugins.onError(t);
            return;
        }
        this.error = t;
        this.done = true;
        this.doTerminate();
        this.drain();
    }
    
    @Override
    public void onComplete() {
        if (this.done || this.cancelled) {
            return;
        }
        this.done = true;
        this.doTerminate();
        this.drain();
    }
    
    @Override
    protected void subscribeActual(final Subscriber<? super T> s) {
        if (!this.once.get() && this.once.compareAndSet(false, true)) {
            s.onSubscribe(this.wip);
            this.downstream.set(s);
            if (this.cancelled) {
                this.downstream.lazySet(null);
            }
            else {
                this.drain();
            }
        }
        else {
            EmptySubscription.error(new IllegalStateException("This processor allows only a single Subscriber"), s);
        }
    }
    
    @CheckReturnValue
    @Override
    public boolean hasSubscribers() {
        return this.downstream.get() != null;
    }
    
    @CheckReturnValue
    @Nullable
    @Override
    public Throwable getThrowable() {
        if (this.done) {
            return this.error;
        }
        return null;
    }
    
    @CheckReturnValue
    @Override
    public boolean hasComplete() {
        return this.done && this.error == null;
    }
    
    @CheckReturnValue
    @Override
    public boolean hasThrowable() {
        return this.done && this.error != null;
    }
    
    final class UnicastQueueSubscription extends BasicIntQueueSubscription<T>
    {
        private static final long serialVersionUID = -4896760517184205454L;
        
        @Nullable
        @Override
        public T poll() {
            return UnicastProcessor.this.queue.poll();
        }
        
        @Override
        public boolean isEmpty() {
            return UnicastProcessor.this.queue.isEmpty();
        }
        
        @Override
        public void clear() {
            UnicastProcessor.this.queue.clear();
        }
        
        @Override
        public int requestFusion(final int requestedMode) {
            if ((requestedMode & 0x2) != 0x0) {
                UnicastProcessor.this.enableOperatorFusion = true;
                return 2;
            }
            return 0;
        }
        
        @Override
        public void request(final long n) {
            if (SubscriptionHelper.validate(n)) {
                BackpressureHelper.add(UnicastProcessor.this.requested, n);
                UnicastProcessor.this.drain();
            }
        }
        
        @Override
        public void cancel() {
            if (UnicastProcessor.this.cancelled) {
                return;
            }
            UnicastProcessor.this.cancelled = true;
            UnicastProcessor.this.doTerminate();
            UnicastProcessor.this.downstream.lazySet(null);
            if (UnicastProcessor.this.wip.getAndIncrement() == 0) {
                UnicastProcessor.this.downstream.lazySet(null);
                if (!UnicastProcessor.this.enableOperatorFusion) {
                    UnicastProcessor.this.queue.clear();
                }
            }
        }
    }
}
