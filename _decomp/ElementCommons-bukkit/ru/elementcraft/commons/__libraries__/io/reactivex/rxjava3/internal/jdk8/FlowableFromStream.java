// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.jdk8;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.annotations.Nullable;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.annotations.NonNull;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.util.BackpressureHelper;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.subscriptions.SubscriptionHelper;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.operators.QueueSubscription;
import java.util.concurrent.atomic.AtomicLong;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.plugins.RxJavaPlugins;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscription;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.operators.ConditionalSubscriber;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.exceptions.Exceptions;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.subscriptions.EmptySubscription;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscriber;
import java.util.stream.Stream;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Flowable;

public final class FlowableFromStream<T> extends Flowable<T>
{
    final Stream<T> stream;
    
    public FlowableFromStream(final Stream<T> stream) {
        this.stream = stream;
    }
    
    @Override
    protected void subscribeActual(final Subscriber<? super T> s) {
        subscribeStream(s, this.stream);
    }
    
    public static <T> void subscribeStream(final Subscriber<? super T> s, final Stream<T> stream) {
        Iterator<T> iterator;
        try {
            iterator = stream.iterator();
            if (!iterator.hasNext()) {
                EmptySubscription.complete(s);
                closeSafely(stream);
                return;
            }
        }
        catch (final Throwable ex) {
            Exceptions.throwIfFatal(ex);
            EmptySubscription.error(ex, s);
            closeSafely(stream);
            return;
        }
        if (s instanceof ConditionalSubscriber) {
            s.onSubscribe(new StreamConditionalSubscription<Object>((ConditionalSubscriber)s, iterator, stream));
        }
        else {
            s.onSubscribe(new StreamSubscription<Object>(s, iterator, stream));
        }
    }
    
    static void closeSafely(final AutoCloseable c) {
        try {
            c.close();
        }
        catch (final Throwable ex) {
            Exceptions.throwIfFatal(ex);
            RxJavaPlugins.onError(ex);
        }
    }
    
    abstract static class AbstractStreamSubscription<T> extends AtomicLong implements QueueSubscription<T>
    {
        private static final long serialVersionUID = -9082954702547571853L;
        Iterator<T> iterator;
        AutoCloseable closeable;
        volatile boolean cancelled;
        boolean once;
        
        AbstractStreamSubscription(final Iterator<T> iterator, final AutoCloseable closeable) {
            this.iterator = iterator;
            this.closeable = closeable;
        }
        
        @Override
        public void request(final long n) {
            if (SubscriptionHelper.validate(n) && BackpressureHelper.add(this, n) == 0L) {
                this.run(n);
            }
        }
        
        abstract void run(final long n);
        
        @Override
        public void cancel() {
            this.cancelled = true;
            this.request(1L);
        }
        
        @Override
        public int requestFusion(final int mode) {
            if ((mode & 0x1) != 0x0) {
                this.lazySet(Long.MAX_VALUE);
                return 1;
            }
            return 0;
        }
        
        @Override
        public boolean offer(@NonNull final T value) {
            throw new UnsupportedOperationException();
        }
        
        @Override
        public boolean offer(@NonNull final T v1, @NonNull final T v2) {
            throw new UnsupportedOperationException();
        }
        
        @Nullable
        @Override
        public T poll() {
            if (this.iterator == null) {
                return null;
            }
            if (!this.once) {
                this.once = true;
            }
            else if (!this.iterator.hasNext()) {
                this.clear();
                return null;
            }
            return Objects.requireNonNull(this.iterator.next(), "The Stream's Iterator.next() returned a null value");
        }
        
        @Override
        public boolean isEmpty() {
            final Iterator<T> it = this.iterator;
            if (it != null) {
                if (!this.once || it.hasNext()) {
                    return false;
                }
                this.clear();
            }
            return true;
        }
        
        @Override
        public void clear() {
            this.iterator = null;
            final AutoCloseable c = this.closeable;
            this.closeable = null;
            if (c != null) {
                FlowableFromStream.closeSafely(c);
            }
        }
    }
    
    static final class StreamSubscription<T> extends AbstractStreamSubscription<T>
    {
        private static final long serialVersionUID = -9082954702547571853L;
        final Subscriber<? super T> downstream;
        
        StreamSubscription(final Subscriber<? super T> downstream, final Iterator<T> iterator, final AutoCloseable closeable) {
            super(iterator, closeable);
            this.downstream = downstream;
        }
        
        public void run(long n) {
            long emitted = 0L;
            final Iterator<T> iterator = this.iterator;
            final Subscriber<? super T> downstream = this.downstream;
            while (!this.cancelled) {
                T next;
                try {
                    next = Objects.requireNonNull(iterator.next(), "The Stream's Iterator returned a null value");
                }
                catch (final Throwable ex) {
                    Exceptions.throwIfFatal(ex);
                    downstream.onError(ex);
                    this.cancelled = true;
                    continue;
                }
                downstream.onNext(next);
                if (this.cancelled) {
                    continue;
                }
                try {
                    if (!iterator.hasNext()) {
                        downstream.onComplete();
                        this.cancelled = true;
                        continue;
                    }
                }
                catch (final Throwable ex) {
                    Exceptions.throwIfFatal(ex);
                    downstream.onError(ex);
                    this.cancelled = true;
                    continue;
                }
                if (++emitted != n) {
                    continue;
                }
                n = this.get();
                if (emitted != n) {
                    continue;
                }
                if (this.compareAndSet(n, 0L)) {
                    return;
                }
                n = this.get();
            }
            this.clear();
        }
    }
    
    static final class StreamConditionalSubscription<T> extends AbstractStreamSubscription<T>
    {
        private static final long serialVersionUID = -9082954702547571853L;
        final ConditionalSubscriber<? super T> downstream;
        
        StreamConditionalSubscription(final ConditionalSubscriber<? super T> downstream, final Iterator<T> iterator, final AutoCloseable closeable) {
            super(iterator, closeable);
            this.downstream = downstream;
        }
        
        public void run(long n) {
            long emitted = 0L;
            final Iterator<T> iterator = this.iterator;
            final ConditionalSubscriber<? super T> downstream = this.downstream;
            while (!this.cancelled) {
                T next;
                try {
                    next = Objects.requireNonNull(iterator.next(), "The Stream's Iterator returned a null value");
                }
                catch (final Throwable ex) {
                    Exceptions.throwIfFatal(ex);
                    downstream.onError(ex);
                    this.cancelled = true;
                    continue;
                }
                if (downstream.tryOnNext(next)) {
                    ++emitted;
                }
                if (this.cancelled) {
                    continue;
                }
                try {
                    if (!iterator.hasNext()) {
                        downstream.onComplete();
                        this.cancelled = true;
                        continue;
                    }
                }
                catch (final Throwable ex) {
                    Exceptions.throwIfFatal(ex);
                    downstream.onError(ex);
                    this.cancelled = true;
                    continue;
                }
                if (emitted != n) {
                    continue;
                }
                n = this.get();
                if (emitted != n) {
                    continue;
                }
                if (this.compareAndSet(n, 0L)) {
                    return;
                }
                n = this.get();
            }
            this.clear();
        }
    }
}
