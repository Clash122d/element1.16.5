// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.flowable;

import java.util.concurrent.atomic.AtomicLong;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.util.BackpressureHelper;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.subscriptions.SubscriptionHelper;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.annotations.Nullable;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.subscriptions.BasicQueueSubscription;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscription;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.operators.ConditionalSubscriber;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscriber;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Flowable;

public final class FlowableFromArray<T> extends Flowable<T>
{
    final T[] array;
    
    public FlowableFromArray(final T[] array) {
        this.array = array;
    }
    
    public void subscribeActual(final Subscriber<? super T> s) {
        if (s instanceof ConditionalSubscriber) {
            s.onSubscribe(new ArrayConditionalSubscription<Object>((ConditionalSubscriber<?>)(ConditionalSubscriber)s, (Object[])this.array));
        }
        else {
            s.onSubscribe(new ArraySubscription<Object>((Subscriber<?>)s, (Object[])this.array));
        }
    }
    
    abstract static class BaseArraySubscription<T> extends BasicQueueSubscription<T>
    {
        private static final long serialVersionUID = -2252972430506210021L;
        final T[] array;
        int index;
        volatile boolean cancelled;
        
        BaseArraySubscription(final T[] array) {
            this.array = array;
        }
        
        @Override
        public final int requestFusion(final int mode) {
            return mode & 0x1;
        }
        
        @Nullable
        @Override
        public final T poll() {
            final int i = this.index;
            final T[] arr = this.array;
            if (i == arr.length) {
                return null;
            }
            this.index = i + 1;
            return Objects.requireNonNull(arr[i], "array element is null");
        }
        
        @Override
        public final boolean isEmpty() {
            return this.index == this.array.length;
        }
        
        @Override
        public final void clear() {
            this.index = this.array.length;
        }
        
        @Override
        public final void request(final long n) {
            if (SubscriptionHelper.validate(n) && BackpressureHelper.add(this, n) == 0L) {
                if (n == Long.MAX_VALUE) {
                    this.fastPath();
                }
                else {
                    this.slowPath(n);
                }
            }
        }
        
        @Override
        public final void cancel() {
            this.cancelled = true;
        }
        
        abstract void fastPath();
        
        abstract void slowPath(final long r);
    }
    
    static final class ArraySubscription<T> extends BaseArraySubscription<T>
    {
        private static final long serialVersionUID = 2587302975077663557L;
        final Subscriber<? super T> downstream;
        
        ArraySubscription(final Subscriber<? super T> actual, final T[] array) {
            super(array);
            this.downstream = actual;
        }
        
        @Override
        void fastPath() {
            final T[] arr = this.array;
            final int f = arr.length;
            final Subscriber<? super T> a = this.downstream;
            for (int i = this.index; i != f; ++i) {
                if (this.cancelled) {
                    return;
                }
                final T t = arr[i];
                if (t == null) {
                    a.onError(new NullPointerException("The element at index " + i + " is null"));
                    return;
                }
                a.onNext(t);
            }
            if (this.cancelled) {
                return;
            }
            a.onComplete();
        }
        
        @Override
        void slowPath(long r) {
            long e = 0L;
            final T[] arr = this.array;
            final int f = arr.length;
            int i = this.index;
            final Subscriber<? super T> a = this.downstream;
            while (true) {
                if (e != r && i != f) {
                    if (this.cancelled) {
                        return;
                    }
                    final T t = arr[i];
                    if (t == null) {
                        a.onError(new NullPointerException("The element at index " + i + " is null"));
                        return;
                    }
                    a.onNext(t);
                    ++e;
                    ++i;
                }
                else {
                    if (i == f) {
                        if (!this.cancelled) {
                            a.onComplete();
                        }
                        return;
                    }
                    r = this.get();
                    if (e != r) {
                        continue;
                    }
                    this.index = i;
                    r = this.addAndGet(-e);
                    if (r == 0L) {
                        return;
                    }
                    e = 0L;
                }
            }
        }
    }
    
    static final class ArrayConditionalSubscription<T> extends BaseArraySubscription<T>
    {
        private static final long serialVersionUID = 2587302975077663557L;
        final ConditionalSubscriber<? super T> downstream;
        
        ArrayConditionalSubscription(final ConditionalSubscriber<? super T> actual, final T[] array) {
            super(array);
            this.downstream = actual;
        }
        
        @Override
        void fastPath() {
            final T[] arr = this.array;
            final int f = arr.length;
            final ConditionalSubscriber<? super T> a = this.downstream;
            for (int i = this.index; i != f; ++i) {
                if (this.cancelled) {
                    return;
                }
                final T t = arr[i];
                if (t == null) {
                    a.onError(new NullPointerException("The element at index " + i + " is null"));
                    return;
                }
                a.tryOnNext(t);
            }
            if (this.cancelled) {
                return;
            }
            a.onComplete();
        }
        
        @Override
        void slowPath(long r) {
            long e = 0L;
            final T[] arr = this.array;
            final int f = arr.length;
            int i = this.index;
            final ConditionalSubscriber<? super T> a = this.downstream;
            while (true) {
                if (e != r && i != f) {
                    if (this.cancelled) {
                        return;
                    }
                    final T t = arr[i];
                    if (t == null) {
                        a.onError(new NullPointerException("The element at index " + i + " is null"));
                        return;
                    }
                    if (a.tryOnNext(t)) {
                        ++e;
                    }
                    ++i;
                }
                else {
                    if (i == f) {
                        if (!this.cancelled) {
                            a.onComplete();
                        }
                        return;
                    }
                    r = this.get();
                    if (e != r) {
                        continue;
                    }
                    this.index = i;
                    r = this.addAndGet(-e);
                    if (r == 0L) {
                        return;
                    }
                    e = 0L;
                }
            }
        }
    }
}
