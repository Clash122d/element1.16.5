// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.processors;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.exceptions.MissingBackpressureException;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.util.BackpressureHelper;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.subscriptions.SubscriptionHelper;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.util.AppendOnlyLinkedArrayList;
import java.util.concurrent.atomic.AtomicLong;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.annotations.Nullable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.plugins.RxJavaPlugins;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.util.NotificationLite;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.util.ExceptionHelper;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscription;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscriber;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.annotations.NonNull;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.annotations.CheckReturnValue;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.atomic.AtomicReference;

public final class BehaviorProcessor<T> extends FlowableProcessor<T>
{
    final AtomicReference<BehaviorSubscription<T>[]> subscribers;
    static final Object[] EMPTY_ARRAY;
    static final BehaviorSubscription[] EMPTY;
    static final BehaviorSubscription[] TERMINATED;
    final ReadWriteLock lock;
    final Lock readLock;
    final Lock writeLock;
    final AtomicReference<Object> value;
    final AtomicReference<Throwable> terminalEvent;
    long index;
    
    @CheckReturnValue
    @NonNull
    public static <T> BehaviorProcessor<T> create() {
        return new BehaviorProcessor<T>();
    }
    
    @CheckReturnValue
    @NonNull
    public static <T> BehaviorProcessor<T> createDefault(final T defaultValue) {
        Objects.requireNonNull(defaultValue, "defaultValue is null");
        return new BehaviorProcessor<T>(defaultValue);
    }
    
    BehaviorProcessor() {
        this.value = new AtomicReference<Object>();
        this.lock = new ReentrantReadWriteLock();
        this.readLock = this.lock.readLock();
        this.writeLock = this.lock.writeLock();
        this.subscribers = new AtomicReference<BehaviorSubscription<T>[]>(BehaviorProcessor.EMPTY);
        this.terminalEvent = new AtomicReference<Throwable>();
    }
    
    BehaviorProcessor(final T defaultValue) {
        this();
        this.value.lazySet(defaultValue);
    }
    
    @Override
    protected void subscribeActual(@NonNull final Subscriber<? super T> s) {
        final BehaviorSubscription<T> bs = new BehaviorSubscription<T>(s, this);
        s.onSubscribe(bs);
        if (this.add(bs)) {
            if (bs.cancelled) {
                this.remove(bs);
            }
            else {
                bs.emitFirst();
            }
        }
        else {
            final Throwable ex = this.terminalEvent.get();
            if (ex == ExceptionHelper.TERMINATED) {
                s.onComplete();
            }
            else {
                s.onError(ex);
            }
        }
    }
    
    @Override
    public void onSubscribe(@NonNull final Subscription s) {
        if (this.terminalEvent.get() != null) {
            s.cancel();
            return;
        }
        s.request(Long.MAX_VALUE);
    }
    
    @Override
    public void onNext(@NonNull final T t) {
        ExceptionHelper.nullCheck(t, "onNext called with a null value.");
        if (this.terminalEvent.get() != null) {
            return;
        }
        final Object o = NotificationLite.next(t);
        this.setCurrent(o);
        for (final BehaviorSubscription<T> bs : this.subscribers.get()) {
            bs.emitNext(o, this.index);
        }
    }
    
    @Override
    public void onError(@NonNull final Throwable t) {
        ExceptionHelper.nullCheck(t, "onError called with a null Throwable.");
        if (!this.terminalEvent.compareAndSet(null, t)) {
            RxJavaPlugins.onError(t);
            return;
        }
        final Object o = NotificationLite.error(t);
        for (final BehaviorSubscription<T> bs : this.terminate(o)) {
            bs.emitNext(o, this.index);
        }
    }
    
    @Override
    public void onComplete() {
        if (!this.terminalEvent.compareAndSet(null, ExceptionHelper.TERMINATED)) {
            return;
        }
        final Object o = NotificationLite.complete();
        for (final BehaviorSubscription<T> bs : this.terminate(o)) {
            bs.emitNext(o, this.index);
        }
    }
    
    @CheckReturnValue
    public boolean offer(@NonNull final T t) {
        ExceptionHelper.nullCheck(t, "offer called with a null value.");
        final BehaviorSubscription[] array2;
        final BehaviorSubscription<T>[] array = array2 = this.subscribers.get();
        for (final BehaviorSubscription<T> s : array2) {
            if (s.isFull()) {
                return false;
            }
        }
        final Object o = NotificationLite.next(t);
        this.setCurrent(o);
        for (final BehaviorSubscription<T> bs : array) {
            bs.emitNext(o, this.index);
        }
        return true;
    }
    
    @CheckReturnValue
    @Override
    public boolean hasSubscribers() {
        return this.subscribers.get().length != 0;
    }
    
    @CheckReturnValue
    int subscriberCount() {
        return this.subscribers.get().length;
    }
    
    @CheckReturnValue
    @Nullable
    @Override
    public Throwable getThrowable() {
        final Object o = this.value.get();
        if (NotificationLite.isError(o)) {
            return NotificationLite.getError(o);
        }
        return null;
    }
    
    @CheckReturnValue
    @Nullable
    public T getValue() {
        final Object o = this.value.get();
        if (NotificationLite.isComplete(o) || NotificationLite.isError(o)) {
            return null;
        }
        return NotificationLite.getValue(o);
    }
    
    @CheckReturnValue
    @Override
    public boolean hasComplete() {
        final Object o = this.value.get();
        return NotificationLite.isComplete(o);
    }
    
    @CheckReturnValue
    @Override
    public boolean hasThrowable() {
        final Object o = this.value.get();
        return NotificationLite.isError(o);
    }
    
    @CheckReturnValue
    public boolean hasValue() {
        final Object o = this.value.get();
        return o != null && !NotificationLite.isComplete(o) && !NotificationLite.isError(o);
    }
    
    boolean add(final BehaviorSubscription<T> rs) {
        while (true) {
            final BehaviorSubscription<T>[] a = this.subscribers.get();
            if (a == BehaviorProcessor.TERMINATED) {
                return false;
            }
            final int len = a.length;
            final BehaviorSubscription<T>[] b = new BehaviorSubscription[len + 1];
            System.arraycopy(a, 0, b, 0, len);
            b[len] = rs;
            if (this.subscribers.compareAndSet(a, b)) {
                return true;
            }
        }
    }
    
    void remove(final BehaviorSubscription<T> rs) {
        while (true) {
            final BehaviorSubscription<T>[] a = this.subscribers.get();
            final int len = a.length;
            if (len == 0) {
                return;
            }
            int j = -1;
            for (int i = 0; i < len; ++i) {
                if (a[i] == rs) {
                    j = i;
                    break;
                }
            }
            if (j < 0) {
                return;
            }
            BehaviorSubscription<T>[] b;
            if (len == 1) {
                b = BehaviorProcessor.EMPTY;
            }
            else {
                b = new BehaviorSubscription[len - 1];
                System.arraycopy(a, 0, b, 0, j);
                System.arraycopy(a, j + 1, b, j, len - j - 1);
            }
            if (this.subscribers.compareAndSet(a, b)) {
                return;
            }
        }
    }
    
    BehaviorSubscription<T>[] terminate(final Object terminalValue) {
        this.setCurrent(terminalValue);
        return this.subscribers.getAndSet(BehaviorProcessor.TERMINATED);
    }
    
    void setCurrent(final Object o) {
        final Lock wl = this.writeLock;
        wl.lock();
        ++this.index;
        this.value.lazySet(o);
        wl.unlock();
    }
    
    static {
        EMPTY_ARRAY = new Object[0];
        EMPTY = new BehaviorSubscription[0];
        TERMINATED = new BehaviorSubscription[0];
    }
    
    static final class BehaviorSubscription<T> extends AtomicLong implements Subscription, AppendOnlyLinkedArrayList.NonThrowingPredicate<Object>
    {
        private static final long serialVersionUID = 3293175281126227086L;
        final Subscriber<? super T> downstream;
        final BehaviorProcessor<T> state;
        boolean next;
        boolean emitting;
        AppendOnlyLinkedArrayList<Object> queue;
        boolean fastPath;
        volatile boolean cancelled;
        long index;
        
        BehaviorSubscription(final Subscriber<? super T> actual, final BehaviorProcessor<T> state) {
            this.downstream = actual;
            this.state = state;
        }
        
        @Override
        public void request(final long n) {
            if (SubscriptionHelper.validate(n)) {
                BackpressureHelper.add(this, n);
            }
        }
        
        @Override
        public void cancel() {
            if (!this.cancelled) {
                this.cancelled = true;
                this.state.remove(this);
            }
        }
        
        void emitFirst() {
            if (this.cancelled) {
                return;
            }
            final Object o;
            synchronized (this) {
                if (this.cancelled) {
                    return;
                }
                if (this.next) {
                    return;
                }
                final BehaviorProcessor<T> s = this.state;
                final Lock readLock = s.readLock;
                readLock.lock();
                this.index = s.index;
                o = s.value.get();
                readLock.unlock();
                this.emitting = (o != null);
                this.next = true;
            }
            if (o != null) {
                if (this.test(o)) {
                    return;
                }
                this.emitLoop();
            }
        }
        
        void emitNext(final Object value, final long stateIndex) {
            if (this.cancelled) {
                return;
            }
            if (!this.fastPath) {
                synchronized (this) {
                    if (this.cancelled) {
                        return;
                    }
                    if (this.index == stateIndex) {
                        return;
                    }
                    if (this.emitting) {
                        AppendOnlyLinkedArrayList<Object> q = this.queue;
                        if (q == null) {
                            q = new AppendOnlyLinkedArrayList<Object>(4);
                            this.queue = q;
                        }
                        q.add(value);
                        return;
                    }
                    this.next = true;
                }
                this.fastPath = true;
            }
            this.test(value);
        }
        
        @Override
        public boolean test(final Object o) {
            if (this.cancelled) {
                return true;
            }
            if (NotificationLite.isComplete(o)) {
                this.downstream.onComplete();
                return true;
            }
            if (NotificationLite.isError(o)) {
                this.downstream.onError(NotificationLite.getError(o));
                return true;
            }
            final long r = this.get();
            if (r != 0L) {
                this.downstream.onNext(NotificationLite.getValue(o));
                if (r != Long.MAX_VALUE) {
                    this.decrementAndGet();
                }
                return false;
            }
            this.cancel();
            this.downstream.onError(MissingBackpressureException.createDefault());
            return true;
        }
        
        void emitLoop() {
            while (!this.cancelled) {
                final AppendOnlyLinkedArrayList<Object> q;
                synchronized (this) {
                    q = this.queue;
                    if (q == null) {
                        this.emitting = false;
                        return;
                    }
                    this.queue = null;
                }
                q.forEachWhile(this);
            }
        }
        
        public boolean isFull() {
            return this.get() == 0L;
        }
    }
}
