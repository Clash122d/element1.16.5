// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.reactor.core.publisher;

import ru.elementcraft.commons.__libraries__.reactor.util.annotation.Nullable;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import ru.elementcraft.commons.__libraries__.reactor.core.Scannable;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscription;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscriber;
import ru.elementcraft.commons.__libraries__.reactor.core.CoreSubscriber;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.reactor.core.Fuseable;

final class FluxArray<T> extends Flux<T> implements Fuseable, SourceProducer<T>
{
    final T[] array;
    
    @SafeVarargs
    public FluxArray(final T... array) {
        this.array = Objects.requireNonNull(array, "array");
    }
    
    public static <T> void subscribe(final CoreSubscriber<? super T> s, final T[] array) {
        if (array.length == 0) {
            Operators.complete(s);
            return;
        }
        if (s instanceof ConditionalSubscriber) {
            s.onSubscribe(new ArrayConditionalSubscription<Object>((ConditionalSubscriber<?>)(ConditionalSubscriber)s, (Object[])array));
        }
        else {
            s.onSubscribe(new ArraySubscription<Object>((CoreSubscriber<?>)s, (Object[])array));
        }
    }
    
    @Override
    public void subscribe(final CoreSubscriber<? super T> actual) {
        subscribe(actual, this.array);
    }
    
    @Override
    public Object scanUnsafe(final Scannable.Attr key) {
        if (key == Scannable.Attr.BUFFERED) {
            return this.array.length;
        }
        if (key == Scannable.Attr.RUN_STYLE) {
            return Scannable.Attr.RunStyle.SYNC;
        }
        return super.scanUnsafe(key);
    }
    
    static final class ArraySubscription<T> implements InnerProducer<T>, SynchronousSubscription<T>
    {
        final CoreSubscriber<? super T> actual;
        final T[] array;
        int index;
        volatile boolean cancelled;
        volatile long requested;
        static final AtomicLongFieldUpdater<ArraySubscription> REQUESTED;
        
        ArraySubscription(final CoreSubscriber<? super T> actual, final T[] array) {
            this.actual = actual;
            this.array = array;
        }
        
        @Override
        public void request(final long n) {
            if (Operators.validate(n) && Operators.addCap(ArraySubscription.REQUESTED, this, n) == 0L) {
                if (n == Long.MAX_VALUE) {
                    this.fastPath();
                }
                else {
                    this.slowPath(n);
                }
            }
        }
        
        void slowPath(long n) {
            final T[] a = this.array;
            final int len = a.length;
            final Subscriber<? super T> s = this.actual;
            int i = this.index;
            int e = 0;
            while (!this.cancelled) {
                while (i != len && e != n) {
                    final T t = a[i];
                    if (t == null) {
                        s.onError(new NullPointerException("The " + i + "th array element was null"));
                        return;
                    }
                    s.onNext(t);
                    if (this.cancelled) {
                        return;
                    }
                    ++i;
                    ++e;
                }
                if (i == len) {
                    s.onComplete();
                    return;
                }
                n = this.requested;
                if (n != e) {
                    continue;
                }
                this.index = i;
                n = ArraySubscription.REQUESTED.addAndGet(this, -e);
                if (n == 0L) {
                    return;
                }
                e = 0;
            }
        }
        
        void fastPath() {
            final T[] a = this.array;
            final int len = a.length;
            final Subscriber<? super T> s = this.actual;
            for (int i = this.index; i != len; ++i) {
                if (this.cancelled) {
                    return;
                }
                final T t = a[i];
                if (t == null) {
                    s.onError(new NullPointerException("The " + i + "th array element was null"));
                    return;
                }
                s.onNext(t);
            }
            if (this.cancelled) {
                return;
            }
            s.onComplete();
        }
        
        @Override
        public void cancel() {
            this.cancelled = true;
        }
        
        @Nullable
        @Override
        public T poll() {
            final int i = this.index;
            final T[] a = this.array;
            if (i != a.length) {
                final T t = a[i];
                Objects.requireNonNull(t);
                this.index = i + 1;
                return t;
            }
            return null;
        }
        
        @Override
        public boolean isEmpty() {
            return this.index == this.array.length;
        }
        
        @Override
        public CoreSubscriber<? super T> actual() {
            return this.actual;
        }
        
        @Override
        public void clear() {
            this.index = this.array.length;
        }
        
        @Override
        public int size() {
            return this.array.length - this.index;
        }
        
        @Nullable
        @Override
        public Object scanUnsafe(final Scannable.Attr key) {
            if (key == Scannable.Attr.TERMINATED) {
                return this.isEmpty();
            }
            if (key == Scannable.Attr.BUFFERED) {
                return this.size();
            }
            if (key == Scannable.Attr.CANCELLED) {
                return this.cancelled;
            }
            if (key == Scannable.Attr.REQUESTED_FROM_DOWNSTREAM) {
                return this.requested;
            }
            return super.scanUnsafe(key);
        }
        
        static {
            REQUESTED = AtomicLongFieldUpdater.newUpdater(ArraySubscription.class, "requested");
        }
    }
    
    static final class ArrayConditionalSubscription<T> implements InnerProducer<T>, SynchronousSubscription<T>
    {
        final ConditionalSubscriber<? super T> actual;
        final T[] array;
        int index;
        volatile boolean cancelled;
        volatile long requested;
        static final AtomicLongFieldUpdater<ArrayConditionalSubscription> REQUESTED;
        
        ArrayConditionalSubscription(final ConditionalSubscriber<? super T> actual, final T[] array) {
            this.actual = actual;
            this.array = array;
        }
        
        @Override
        public CoreSubscriber<? super T> actual() {
            return this.actual;
        }
        
        @Override
        public void request(final long n) {
            if (Operators.validate(n) && Operators.addCap(ArrayConditionalSubscription.REQUESTED, this, n) == 0L) {
                if (n == Long.MAX_VALUE) {
                    this.fastPath();
                }
                else {
                    this.slowPath(n);
                }
            }
        }
        
        void slowPath(long n) {
            final T[] a = this.array;
            final int len = a.length;
            final ConditionalSubscriber<? super T> s = this.actual;
            int i = this.index;
            int e = 0;
            while (!this.cancelled) {
                while (i != len && e != n) {
                    final T t = a[i];
                    if (t == null) {
                        s.onError(new NullPointerException("The " + i + "th array element was null"));
                        return;
                    }
                    final boolean b = s.tryOnNext(t);
                    if (this.cancelled) {
                        return;
                    }
                    ++i;
                    if (!b) {
                        continue;
                    }
                    ++e;
                }
                if (i == len) {
                    s.onComplete();
                    return;
                }
                n = this.requested;
                if (n != e) {
                    continue;
                }
                this.index = i;
                n = ArrayConditionalSubscription.REQUESTED.addAndGet(this, -e);
                if (n == 0L) {
                    return;
                }
                e = 0;
            }
        }
        
        void fastPath() {
            final T[] a = this.array;
            final int len = a.length;
            final Subscriber<? super T> s = this.actual;
            for (int i = this.index; i != len; ++i) {
                if (this.cancelled) {
                    return;
                }
                final T t = a[i];
                if (t == null) {
                    s.onError(new NullPointerException("The " + i + "th array element was null"));
                    return;
                }
                s.onNext(t);
            }
            if (this.cancelled) {
                return;
            }
            s.onComplete();
        }
        
        @Override
        public void cancel() {
            this.cancelled = true;
        }
        
        @Nullable
        @Override
        public Object scanUnsafe(final Scannable.Attr key) {
            if (key == Scannable.Attr.TERMINATED) {
                return this.isEmpty();
            }
            if (key == Scannable.Attr.BUFFERED) {
                return this.size();
            }
            if (key == Scannable.Attr.CANCELLED) {
                return this.cancelled;
            }
            if (key == Scannable.Attr.REQUESTED_FROM_DOWNSTREAM) {
                return this.requested;
            }
            return super.scanUnsafe(key);
        }
        
        @Nullable
        @Override
        public T poll() {
            final int i = this.index;
            final T[] a = this.array;
            if (i != a.length) {
                final T t = Objects.requireNonNull(a[i], "Array returned null value");
                this.index = i + 1;
                return t;
            }
            return null;
        }
        
        @Override
        public boolean isEmpty() {
            return this.index == this.array.length;
        }
        
        @Override
        public void clear() {
            this.index = this.array.length;
        }
        
        @Override
        public int size() {
            return this.array.length - this.index;
        }
        
        static {
            REQUESTED = AtomicLongFieldUpdater.newUpdater(ArrayConditionalSubscription.class, "requested");
        }
    }
}
