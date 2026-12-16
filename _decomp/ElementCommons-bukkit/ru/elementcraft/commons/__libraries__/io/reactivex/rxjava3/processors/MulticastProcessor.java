// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.processors;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.util.BackpressureHelper;
import java.util.concurrent.atomic.AtomicLong;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.exceptions.Exceptions;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscriber;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.plugins.RxJavaPlugins;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.exceptions.MissingBackpressureException;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.util.ExceptionHelper;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.operators.QueueSubscription;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.operators.SpscLinkedArrayQueue;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.operators.SpscArrayQueue;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.subscriptions.SubscriptionHelper;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.subscriptions.EmptySubscription;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.functions.ObjectHelper;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.annotations.NonNull;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.annotations.CheckReturnValue;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Flowable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.operators.SimpleQueue;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscription;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.atomic.AtomicInteger;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.annotations.SchedulerSupport;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.annotations.BackpressureKind;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.annotations.BackpressureSupport;

@BackpressureSupport(BackpressureKind.FULL)
@SchedulerSupport("none")
public final class MulticastProcessor<T> extends FlowableProcessor<T>
{
    final AtomicInteger wip;
    final AtomicReference<Subscription> upstream;
    final AtomicReference<MulticastSubscription<T>[]> subscribers;
    final int bufferSize;
    final int limit;
    final boolean refcount;
    volatile SimpleQueue<T> queue;
    volatile boolean done;
    volatile Throwable error;
    int consumed;
    int fusionMode;
    static final MulticastSubscription[] EMPTY;
    static final MulticastSubscription[] TERMINATED;
    
    @CheckReturnValue
    @NonNull
    public static <T> MulticastProcessor<T> create() {
        return new MulticastProcessor<T>(Flowable.bufferSize(), false);
    }
    
    @CheckReturnValue
    @NonNull
    public static <T> MulticastProcessor<T> create(final boolean refCount) {
        return new MulticastProcessor<T>(Flowable.bufferSize(), refCount);
    }
    
    @CheckReturnValue
    @NonNull
    public static <T> MulticastProcessor<T> create(final int bufferSize) {
        ObjectHelper.verifyPositive(bufferSize, "bufferSize");
        return new MulticastProcessor<T>(bufferSize, false);
    }
    
    @CheckReturnValue
    @NonNull
    public static <T> MulticastProcessor<T> create(final int bufferSize, final boolean refCount) {
        ObjectHelper.verifyPositive(bufferSize, "bufferSize");
        return new MulticastProcessor<T>(bufferSize, refCount);
    }
    
    MulticastProcessor(final int bufferSize, final boolean refCount) {
        this.bufferSize = bufferSize;
        this.limit = bufferSize - (bufferSize >> 2);
        this.wip = new AtomicInteger();
        this.subscribers = new AtomicReference<MulticastSubscription<T>[]>(MulticastProcessor.EMPTY);
        this.upstream = new AtomicReference<Subscription>();
        this.refcount = refCount;
    }
    
    public void start() {
        if (SubscriptionHelper.setOnce(this.upstream, EmptySubscription.INSTANCE)) {
            this.queue = new SpscArrayQueue<T>(this.bufferSize);
        }
    }
    
    public void startUnbounded() {
        if (SubscriptionHelper.setOnce(this.upstream, EmptySubscription.INSTANCE)) {
            this.queue = new SpscLinkedArrayQueue<T>(this.bufferSize);
        }
    }
    
    @Override
    public void onSubscribe(@NonNull final Subscription s) {
        if (SubscriptionHelper.setOnce(this.upstream, s)) {
            if (s instanceof QueueSubscription) {
                final QueueSubscription<T> qs = (QueueSubscription<T>)s;
                final int m = qs.requestFusion(3);
                if (m == 1) {
                    this.fusionMode = m;
                    this.queue = qs;
                    this.done = true;
                    this.drain();
                    return;
                }
                if (m == 2) {
                    this.fusionMode = m;
                    this.queue = qs;
                    s.request(this.bufferSize);
                    return;
                }
            }
            this.queue = new SpscArrayQueue<T>(this.bufferSize);
            s.request(this.bufferSize);
        }
    }
    
    @Override
    public void onNext(@NonNull final T t) {
        if (this.done) {
            return;
        }
        if (this.fusionMode == 0) {
            ExceptionHelper.nullCheck(t, "onNext called with a null value.");
            if (!this.queue.offer(t)) {
                SubscriptionHelper.cancel(this.upstream);
                this.onError(MissingBackpressureException.createDefault());
                return;
            }
        }
        this.drain();
    }
    
    @CheckReturnValue
    public boolean offer(@NonNull final T t) {
        ExceptionHelper.nullCheck(t, "offer called with a null value.");
        if (this.done) {
            return false;
        }
        if (this.fusionMode != 0) {
            throw new IllegalStateException("offer() should not be called in fusion mode!");
        }
        if (this.queue.offer(t)) {
            this.drain();
            return true;
        }
        return false;
    }
    
    @Override
    public void onError(@NonNull final Throwable t) {
        ExceptionHelper.nullCheck(t, "onError called with a null Throwable.");
        if (!this.done) {
            this.error = t;
            this.done = true;
            this.drain();
            return;
        }
        RxJavaPlugins.onError(t);
    }
    
    @Override
    public void onComplete() {
        this.done = true;
        this.drain();
    }
    
    @CheckReturnValue
    @Override
    public boolean hasSubscribers() {
        return this.subscribers.get().length != 0;
    }
    
    @CheckReturnValue
    @Override
    public boolean hasThrowable() {
        return this.done && this.error != null;
    }
    
    @CheckReturnValue
    @Override
    public boolean hasComplete() {
        return this.done && this.error == null;
    }
    
    @CheckReturnValue
    @Override
    public Throwable getThrowable() {
        return this.done ? this.error : null;
    }
    
    @Override
    protected void subscribeActual(@NonNull final Subscriber<? super T> s) {
        final MulticastSubscription<T> ms = new MulticastSubscription<T>(s, this);
        s.onSubscribe(ms);
        if (this.add(ms)) {
            if (ms.get() == Long.MIN_VALUE) {
                this.remove(ms);
            }
            else {
                this.drain();
            }
        }
        else {
            if (this.done) {
                final Throwable ex = this.error;
                if (ex != null) {
                    s.onError(ex);
                    return;
                }
            }
            s.onComplete();
        }
    }
    
    boolean add(final MulticastSubscription<T> inner) {
        while (true) {
            final MulticastSubscription<T>[] a = this.subscribers.get();
            if (a == MulticastProcessor.TERMINATED) {
                return false;
            }
            final int n = a.length;
            final MulticastSubscription<T>[] b = new MulticastSubscription[n + 1];
            System.arraycopy(a, 0, b, 0, n);
            b[n] = inner;
            if (this.subscribers.compareAndSet(a, b)) {
                return true;
            }
        }
    }
    
    void remove(final MulticastSubscription<T> inner) {
        while (true) {
            final MulticastSubscription<T>[] a = this.subscribers.get();
            final int n = a.length;
            if (n == 0) {
                return;
            }
            int j = -1;
            for (int i = 0; i < n; ++i) {
                if (a[i] == inner) {
                    j = i;
                    break;
                }
            }
            if (j < 0) {
                break;
            }
            if (n == 1) {
                if (this.refcount) {
                    if (this.subscribers.compareAndSet(a, MulticastProcessor.TERMINATED)) {
                        SubscriptionHelper.cancel(this.upstream);
                        this.done = true;
                        break;
                    }
                    continue;
                }
                else {
                    if (this.subscribers.compareAndSet(a, MulticastProcessor.EMPTY)) {
                        break;
                    }
                    continue;
                }
            }
            else {
                final MulticastSubscription<T>[] b = new MulticastSubscription[n - 1];
                System.arraycopy(a, 0, b, 0, j);
                System.arraycopy(a, j + 1, b, j, n - j - 1);
                if (this.subscribers.compareAndSet(a, b)) {
                    break;
                }
                continue;
            }
        }
    }
    
    void drain() {
        if (this.wip.getAndIncrement() != 0) {
            return;
        }
        int missed = 1;
        final AtomicReference<MulticastSubscription<T>[]> subs = this.subscribers;
        int c = this.consumed;
        final int lim = this.limit;
        final int fm = this.fusionMode;
    Label_0035:
        while (true) {
            final SimpleQueue<T> q = this.queue;
            if (q != null) {
                final MulticastSubscription<T>[] as = subs.get();
                final int n = as.length;
                if (n != 0) {
                    long r = -1L;
                    for (final MulticastSubscription<T> a : as) {
                        final long ra = a.get();
                        if (ra >= 0L) {
                            if (r == -1L) {
                                r = ra - a.emitted;
                            }
                            else {
                                r = Math.min(r, ra - a.emitted);
                            }
                        }
                    }
                    while (r > 0L) {
                        final MulticastSubscription<T>[] bs = subs.get();
                        if (bs == MulticastProcessor.TERMINATED) {
                            q.clear();
                            return;
                        }
                        if (as != bs) {
                            continue Label_0035;
                        }
                        boolean d = this.done;
                        T v;
                        try {
                            v = q.poll();
                        }
                        catch (final Throwable ex) {
                            Exceptions.throwIfFatal(ex);
                            SubscriptionHelper.cancel(this.upstream);
                            d = true;
                            v = null;
                            this.error = ex;
                            this.done = true;
                        }
                        final boolean empty = v == null;
                        if (d && empty) {
                            final Throwable ex2 = this.error;
                            if (ex2 != null) {
                                for (final MulticastSubscription<T> inner : subs.getAndSet(MulticastProcessor.TERMINATED)) {
                                    inner.onError(ex2);
                                }
                            }
                            else {
                                for (final MulticastSubscription<T> inner : subs.getAndSet(MulticastProcessor.TERMINATED)) {
                                    inner.onComplete();
                                }
                            }
                            return;
                        }
                        if (empty) {
                            break;
                        }
                        for (final MulticastSubscription<T> inner2 : as) {
                            inner2.onNext(v);
                        }
                        --r;
                        if (fm == 1 || ++c != lim) {
                            continue;
                        }
                        c = 0;
                        this.upstream.get().request(lim);
                    }
                    if (r == 0L) {
                        final MulticastSubscription<T>[] bs = subs.get();
                        if (bs == MulticastProcessor.TERMINATED) {
                            q.clear();
                            return;
                        }
                        if (as != bs) {
                            continue;
                        }
                        if (this.done && q.isEmpty()) {
                            final Throwable ex3 = this.error;
                            if (ex3 != null) {
                                for (final MulticastSubscription<T> inner3 : subs.getAndSet(MulticastProcessor.TERMINATED)) {
                                    inner3.onError(ex3);
                                }
                            }
                            else {
                                for (final MulticastSubscription<T> inner3 : subs.getAndSet(MulticastProcessor.TERMINATED)) {
                                    inner3.onComplete();
                                }
                            }
                            return;
                        }
                    }
                }
            }
            this.consumed = c;
            missed = this.wip.addAndGet(-missed);
            if (missed == 0) {
                return;
            }
        }
    }
    
    static {
        EMPTY = new MulticastSubscription[0];
        TERMINATED = new MulticastSubscription[0];
    }
    
    static final class MulticastSubscription<T> extends AtomicLong implements Subscription
    {
        private static final long serialVersionUID = -363282618957264509L;
        final Subscriber<? super T> downstream;
        final MulticastProcessor<T> parent;
        long emitted;
        
        MulticastSubscription(final Subscriber<? super T> actual, final MulticastProcessor<T> parent) {
            this.downstream = actual;
            this.parent = parent;
        }
        
        @Override
        public void request(final long n) {
            if (SubscriptionHelper.validate(n)) {
                final long r = BackpressureHelper.addCancel(this, n);
                if (r != Long.MIN_VALUE && r != Long.MAX_VALUE) {
                    this.parent.drain();
                }
            }
        }
        
        @Override
        public void cancel() {
            if (this.getAndSet(Long.MIN_VALUE) != Long.MIN_VALUE) {
                this.parent.remove(this);
            }
        }
        
        void onNext(final T t) {
            if (this.get() != Long.MIN_VALUE) {
                ++this.emitted;
                this.downstream.onNext(t);
            }
        }
        
        void onError(final Throwable t) {
            if (this.get() != Long.MIN_VALUE) {
                this.downstream.onError(t);
            }
        }
        
        void onComplete() {
            if (this.get() != Long.MIN_VALUE) {
                this.downstream.onComplete();
            }
        }
    }
}
