// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.flowable;

import java.util.Iterator;
import java.util.Queue;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.util.QueueDrainHelper;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.ArrayDeque;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.BooleanSupplier;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicInteger;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.plugins.RxJavaPlugins;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.exceptions.Exceptions;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.util.BackpressureHelper;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.subscriptions.SubscriptionHelper;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscription;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.FlowableSubscriber;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscriber;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Flowable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.Supplier;
import java.util.Collection;

public final class FlowableBuffer<T, C extends Collection<? super T>> extends AbstractFlowableWithUpstream<T, C>
{
    final int size;
    final int skip;
    final Supplier<C> bufferSupplier;
    
    public FlowableBuffer(final Flowable<T> source, final int size, final int skip, final Supplier<C> bufferSupplier) {
        super(source);
        this.size = size;
        this.skip = skip;
        this.bufferSupplier = bufferSupplier;
    }
    
    public void subscribeActual(final Subscriber<? super C> s) {
        if (this.size == this.skip) {
            this.source.subscribe(new PublisherBufferExactSubscriber<Object, Object>(s, this.size, this.bufferSupplier));
        }
        else if (this.skip > this.size) {
            this.source.subscribe(new PublisherBufferSkipSubscriber<Object, Object>(s, this.size, this.skip, this.bufferSupplier));
        }
        else {
            this.source.subscribe(new PublisherBufferOverlappingSubscriber<Object, Object>(s, this.size, this.skip, this.bufferSupplier));
        }
    }
    
    static final class PublisherBufferExactSubscriber<T, C extends Collection<? super T>> implements FlowableSubscriber<T>, Subscription
    {
        final Subscriber<? super C> downstream;
        final Supplier<C> bufferSupplier;
        final int size;
        C buffer;
        Subscription upstream;
        boolean done;
        int index;
        
        PublisherBufferExactSubscriber(final Subscriber<? super C> actual, final int size, final Supplier<C> bufferSupplier) {
            this.downstream = actual;
            this.size = size;
            this.bufferSupplier = bufferSupplier;
        }
        
        @Override
        public void request(final long n) {
            if (SubscriptionHelper.validate(n)) {
                this.upstream.request(BackpressureHelper.multiplyCap(n, this.size));
            }
        }
        
        @Override
        public void cancel() {
            this.upstream.cancel();
        }
        
        @Override
        public void onSubscribe(final Subscription s) {
            if (SubscriptionHelper.validate(this.upstream, s)) {
                this.upstream = s;
                this.downstream.onSubscribe(this);
            }
        }
        
        @Override
        public void onNext(final T t) {
            if (this.done) {
                return;
            }
            C b = this.buffer;
            if (b == null) {
                try {
                    b = Objects.requireNonNull(this.bufferSupplier.get(), "The bufferSupplier returned a null buffer");
                }
                catch (final Throwable e) {
                    Exceptions.throwIfFatal(e);
                    this.cancel();
                    this.onError(e);
                    return;
                }
                this.buffer = b;
            }
            b.add(t);
            final int i = this.index + 1;
            if (i == this.size) {
                this.index = 0;
                this.buffer = null;
                this.downstream.onNext(b);
            }
            else {
                this.index = i;
            }
        }
        
        @Override
        public void onError(final Throwable t) {
            if (this.done) {
                RxJavaPlugins.onError(t);
                return;
            }
            this.buffer = null;
            this.done = true;
            this.downstream.onError(t);
        }
        
        @Override
        public void onComplete() {
            if (this.done) {
                return;
            }
            this.done = true;
            final C b = this.buffer;
            this.buffer = null;
            if (b != null) {
                this.downstream.onNext(b);
            }
            this.downstream.onComplete();
        }
    }
    
    static final class PublisherBufferSkipSubscriber<T, C extends Collection<? super T>> extends AtomicInteger implements FlowableSubscriber<T>, Subscription
    {
        private static final long serialVersionUID = -5616169793639412593L;
        final Subscriber<? super C> downstream;
        final Supplier<C> bufferSupplier;
        final int size;
        final int skip;
        C buffer;
        Subscription upstream;
        boolean done;
        int index;
        
        PublisherBufferSkipSubscriber(final Subscriber<? super C> actual, final int size, final int skip, final Supplier<C> bufferSupplier) {
            this.downstream = actual;
            this.size = size;
            this.skip = skip;
            this.bufferSupplier = bufferSupplier;
        }
        
        @Override
        public void request(final long n) {
            if (SubscriptionHelper.validate(n)) {
                if (this.get() == 0 && this.compareAndSet(0, 1)) {
                    final long u = BackpressureHelper.multiplyCap(n, this.size);
                    final long v = BackpressureHelper.multiplyCap(this.skip - this.size, n - 1L);
                    this.upstream.request(BackpressureHelper.addCap(u, v));
                }
                else {
                    this.upstream.request(BackpressureHelper.multiplyCap(this.skip, n));
                }
            }
        }
        
        @Override
        public void cancel() {
            this.upstream.cancel();
        }
        
        @Override
        public void onSubscribe(final Subscription s) {
            if (SubscriptionHelper.validate(this.upstream, s)) {
                this.upstream = s;
                this.downstream.onSubscribe(this);
            }
        }
        
        @Override
        public void onNext(final T t) {
            if (this.done) {
                return;
            }
            C b = this.buffer;
            int i = this.index;
            if (i++ == 0) {
                try {
                    b = Objects.requireNonNull(this.bufferSupplier.get(), "The bufferSupplier returned a null buffer");
                }
                catch (final Throwable e) {
                    Exceptions.throwIfFatal(e);
                    this.cancel();
                    this.onError(e);
                    return;
                }
                this.buffer = b;
            }
            if (b != null) {
                b.add(t);
                if (b.size() == this.size) {
                    this.buffer = null;
                    this.downstream.onNext(b);
                }
            }
            if (i == this.skip) {
                i = 0;
            }
            this.index = i;
        }
        
        @Override
        public void onError(final Throwable t) {
            if (this.done) {
                RxJavaPlugins.onError(t);
                return;
            }
            this.done = true;
            this.buffer = null;
            this.downstream.onError(t);
        }
        
        @Override
        public void onComplete() {
            if (this.done) {
                return;
            }
            this.done = true;
            final C b = this.buffer;
            this.buffer = null;
            if (b != null) {
                this.downstream.onNext(b);
            }
            this.downstream.onComplete();
        }
    }
    
    static final class PublisherBufferOverlappingSubscriber<T, C extends Collection<? super T>> extends AtomicLong implements FlowableSubscriber<T>, Subscription, BooleanSupplier
    {
        private static final long serialVersionUID = -7370244972039324525L;
        final Subscriber<? super C> downstream;
        final Supplier<C> bufferSupplier;
        final int size;
        final int skip;
        final ArrayDeque<C> buffers;
        final AtomicBoolean once;
        Subscription upstream;
        boolean done;
        int index;
        volatile boolean cancelled;
        long produced;
        
        PublisherBufferOverlappingSubscriber(final Subscriber<? super C> actual, final int size, final int skip, final Supplier<C> bufferSupplier) {
            this.downstream = actual;
            this.size = size;
            this.skip = skip;
            this.bufferSupplier = bufferSupplier;
            this.once = new AtomicBoolean();
            this.buffers = new ArrayDeque<C>();
        }
        
        @Override
        public boolean getAsBoolean() {
            return this.cancelled;
        }
        
        @Override
        public void request(final long n) {
            if (SubscriptionHelper.validate(n)) {
                if (QueueDrainHelper.postCompleteRequest(n, this.downstream, this.buffers, this, this)) {
                    return;
                }
                if (!this.once.get() && this.once.compareAndSet(false, true)) {
                    final long u = BackpressureHelper.multiplyCap(this.skip, n - 1L);
                    final long r = BackpressureHelper.addCap(this.size, u);
                    this.upstream.request(r);
                }
                else {
                    final long r2 = BackpressureHelper.multiplyCap(this.skip, n);
                    this.upstream.request(r2);
                }
            }
        }
        
        @Override
        public void cancel() {
            this.cancelled = true;
            this.upstream.cancel();
        }
        
        @Override
        public void onSubscribe(final Subscription s) {
            if (SubscriptionHelper.validate(this.upstream, s)) {
                this.upstream = s;
                this.downstream.onSubscribe(this);
            }
        }
        
        @Override
        public void onNext(final T t) {
            if (this.done) {
                return;
            }
            final ArrayDeque<C> bs = this.buffers;
            int i = this.index;
            if (i++ == 0) {
                C b;
                try {
                    b = Objects.requireNonNull(this.bufferSupplier.get(), "The bufferSupplier returned a null buffer");
                }
                catch (final Throwable e) {
                    Exceptions.throwIfFatal(e);
                    this.cancel();
                    this.onError(e);
                    return;
                }
                bs.offer(b);
            }
            C b = bs.peek();
            if (b.size() + 1 == this.size) {
                bs.poll();
                b.add(t);
                ++this.produced;
                this.downstream.onNext(b);
            }
            for (final C b2 : bs) {
                b2.add(t);
            }
            if (i == this.skip) {
                i = 0;
            }
            this.index = i;
        }
        
        @Override
        public void onError(final Throwable t) {
            if (this.done) {
                RxJavaPlugins.onError(t);
                return;
            }
            this.done = true;
            this.buffers.clear();
            this.downstream.onError(t);
        }
        
        @Override
        public void onComplete() {
            if (this.done) {
                return;
            }
            this.done = true;
            final long p = this.produced;
            if (p != 0L) {
                BackpressureHelper.produced(this, p);
            }
            QueueDrainHelper.postComplete(this.downstream, this.buffers, this, this);
        }
    }
}
