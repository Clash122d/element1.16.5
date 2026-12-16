// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.flowable;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.plugins.RxJavaPlugins;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.exceptions.Exceptions;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.util.BackpressureHelper;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.disposables.Disposable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.subscriptions.SubscriptionHelper;
import java.util.LinkedHashMap;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.operators.SpscLinkedArrayQueue;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.util.AtomicThrowable;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.atomic.AtomicLong;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.disposables.CompositeDisposable;
import java.util.concurrent.atomic.AtomicInteger;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.FlowableSubscriber;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscription;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscriber;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Flowable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.Function;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Publisher;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.Supplier;
import java.util.Collection;

public final class FlowableBufferBoundary<T, U extends Collection<? super T>, Open, Close> extends AbstractFlowableWithUpstream<T, U>
{
    final Supplier<U> bufferSupplier;
    final Publisher<? extends Open> bufferOpen;
    final Function<? super Open, ? extends Publisher<? extends Close>> bufferClose;
    
    public FlowableBufferBoundary(final Flowable<T> source, final Publisher<? extends Open> bufferOpen, final Function<? super Open, ? extends Publisher<? extends Close>> bufferClose, final Supplier<U> bufferSupplier) {
        super(source);
        this.bufferOpen = bufferOpen;
        this.bufferClose = bufferClose;
        this.bufferSupplier = bufferSupplier;
    }
    
    @Override
    protected void subscribeActual(final Subscriber<? super U> s) {
        final BufferBoundarySubscriber<T, U, Open, Close> parent = new BufferBoundarySubscriber<T, U, Open, Close>(s, this.bufferOpen, this.bufferClose, this.bufferSupplier);
        s.onSubscribe(parent);
        this.source.subscribe((FlowableSubscriber<? super T>)parent);
    }
    
    static final class BufferBoundarySubscriber<T, C extends Collection<? super T>, Open, Close> extends AtomicInteger implements FlowableSubscriber<T>, Subscription
    {
        private static final long serialVersionUID = -8466418554264089604L;
        final Subscriber<? super C> downstream;
        final Supplier<C> bufferSupplier;
        final Publisher<? extends Open> bufferOpen;
        final Function<? super Open, ? extends Publisher<? extends Close>> bufferClose;
        final CompositeDisposable subscribers;
        final AtomicLong requested;
        final AtomicReference<Subscription> upstream;
        final AtomicThrowable errors;
        volatile boolean done;
        final SpscLinkedArrayQueue<C> queue;
        volatile boolean cancelled;
        long index;
        Map<Long, C> buffers;
        long emitted;
        
        BufferBoundarySubscriber(final Subscriber<? super C> actual, final Publisher<? extends Open> bufferOpen, final Function<? super Open, ? extends Publisher<? extends Close>> bufferClose, final Supplier<C> bufferSupplier) {
            this.downstream = actual;
            this.bufferSupplier = bufferSupplier;
            this.bufferOpen = bufferOpen;
            this.bufferClose = bufferClose;
            this.queue = new SpscLinkedArrayQueue<C>(Flowable.bufferSize());
            this.subscribers = new CompositeDisposable();
            this.requested = new AtomicLong();
            this.upstream = new AtomicReference<Subscription>();
            this.buffers = new LinkedHashMap<Long, C>();
            this.errors = new AtomicThrowable();
        }
        
        @Override
        public void onSubscribe(final Subscription s) {
            if (SubscriptionHelper.setOnce(this.upstream, s)) {
                final BufferOpenSubscriber<Open> open = new BufferOpenSubscriber<Open>(this);
                this.subscribers.add(open);
                this.bufferOpen.subscribe(open);
                s.request(Long.MAX_VALUE);
            }
        }
        
        @Override
        public void onNext(final T t) {
            synchronized (this) {
                final Map<Long, C> bufs = this.buffers;
                if (bufs == null) {
                    return;
                }
                for (final C b : bufs.values()) {
                    b.add(t);
                }
            }
        }
        
        @Override
        public void onError(final Throwable t) {
            if (this.errors.tryAddThrowableOrReport(t)) {
                this.subscribers.dispose();
                synchronized (this) {
                    this.buffers = null;
                }
                this.done = true;
                this.drain();
            }
        }
        
        @Override
        public void onComplete() {
            this.subscribers.dispose();
            synchronized (this) {
                final Map<Long, C> bufs = this.buffers;
                if (bufs == null) {
                    return;
                }
                for (final C b : bufs.values()) {
                    this.queue.offer(b);
                }
                this.buffers = null;
            }
            this.done = true;
            this.drain();
        }
        
        @Override
        public void request(final long n) {
            BackpressureHelper.add(this.requested, n);
            this.drain();
        }
        
        @Override
        public void cancel() {
            if (SubscriptionHelper.cancel(this.upstream)) {
                this.cancelled = true;
                this.subscribers.dispose();
                synchronized (this) {
                    this.buffers = null;
                }
                if (this.getAndIncrement() != 0) {
                    this.queue.clear();
                }
            }
        }
        
        void open(final Open token) {
            C buf;
            Publisher<? extends Close> p;
            try {
                buf = Objects.requireNonNull(this.bufferSupplier.get(), "The bufferSupplier returned a null Collection");
                p = Objects.requireNonNull((Publisher<? extends Close>)this.bufferClose.apply(token), "The bufferClose returned a null Publisher");
            }
            catch (final Throwable ex) {
                Exceptions.throwIfFatal(ex);
                SubscriptionHelper.cancel(this.upstream);
                this.onError(ex);
                return;
            }
            final long idx = this.index++;
            synchronized (this) {
                final Map<Long, C> bufs = this.buffers;
                if (bufs == null) {
                    return;
                }
                bufs.put(idx, buf);
            }
            final BufferCloseSubscriber<T, C> bc = new BufferCloseSubscriber<T, C>(this, idx);
            this.subscribers.add(bc);
            p.subscribe(bc);
        }
        
        void openComplete(final BufferOpenSubscriber<Open> os) {
            this.subscribers.delete(os);
            if (this.subscribers.size() == 0) {
                SubscriptionHelper.cancel(this.upstream);
                this.done = true;
                this.drain();
            }
        }
        
        void close(final BufferCloseSubscriber<T, C> closer, final long idx) {
            this.subscribers.delete(closer);
            boolean makeDone = false;
            if (this.subscribers.size() == 0) {
                makeDone = true;
                SubscriptionHelper.cancel(this.upstream);
            }
            synchronized (this) {
                final Map<Long, C> bufs = this.buffers;
                if (bufs == null) {
                    return;
                }
                this.queue.offer(this.buffers.remove(idx));
            }
            if (makeDone) {
                this.done = true;
            }
            this.drain();
        }
        
        void boundaryError(final Disposable subscriber, final Throwable ex) {
            SubscriptionHelper.cancel(this.upstream);
            this.subscribers.delete(subscriber);
            this.onError(ex);
        }
        
        void drain() {
            if (this.getAndIncrement() != 0) {
                return;
            }
            int missed = 1;
            long e = this.emitted;
            final Subscriber<? super C> a = this.downstream;
            final SpscLinkedArrayQueue<C> q = this.queue;
            while (true) {
                long r;
                for (r = this.requested.get(); e != r; ++e) {
                    if (this.cancelled) {
                        q.clear();
                        return;
                    }
                    final boolean d = this.done;
                    if (d && this.errors.get() != null) {
                        q.clear();
                        this.errors.tryTerminateConsumer(a);
                        return;
                    }
                    final C v = q.poll();
                    final boolean empty = v == null;
                    if (d && empty) {
                        a.onComplete();
                        return;
                    }
                    if (empty) {
                        break;
                    }
                    a.onNext(v);
                }
                if (e == r) {
                    if (this.cancelled) {
                        q.clear();
                        return;
                    }
                    if (this.done) {
                        if (this.errors.get() != null) {
                            q.clear();
                            this.errors.tryTerminateConsumer(a);
                            return;
                        }
                        if (q.isEmpty()) {
                            a.onComplete();
                            return;
                        }
                    }
                }
                this.emitted = e;
                missed = this.addAndGet(-missed);
                if (missed == 0) {
                    return;
                }
            }
        }
        
        static final class BufferOpenSubscriber<Open> extends AtomicReference<Subscription> implements FlowableSubscriber<Open>, Disposable
        {
            private static final long serialVersionUID = -8498650778633225126L;
            final BufferBoundarySubscriber<?, ?, Open, ?> parent;
            
            BufferOpenSubscriber(final BufferBoundarySubscriber<?, ?, Open, ?> parent) {
                this.parent = parent;
            }
            
            @Override
            public void onSubscribe(final Subscription s) {
                SubscriptionHelper.setOnce(this, s, Long.MAX_VALUE);
            }
            
            @Override
            public void onNext(final Open t) {
                this.parent.open(t);
            }
            
            @Override
            public void onError(final Throwable t) {
                this.lazySet(SubscriptionHelper.CANCELLED);
                this.parent.boundaryError(this, t);
            }
            
            @Override
            public void onComplete() {
                this.lazySet(SubscriptionHelper.CANCELLED);
                this.parent.openComplete(this);
            }
            
            @Override
            public void dispose() {
                SubscriptionHelper.cancel(this);
            }
            
            @Override
            public boolean isDisposed() {
                return this.get() == SubscriptionHelper.CANCELLED;
            }
        }
    }
    
    static final class BufferCloseSubscriber<T, C extends Collection<? super T>> extends AtomicReference<Subscription> implements FlowableSubscriber<Object>, Disposable
    {
        private static final long serialVersionUID = -8498650778633225126L;
        final BufferBoundarySubscriber<T, C, ?, ?> parent;
        final long index;
        
        BufferCloseSubscriber(final BufferBoundarySubscriber<T, C, ?, ?> parent, final long index) {
            this.parent = parent;
            this.index = index;
        }
        
        @Override
        public void onSubscribe(final Subscription s) {
            SubscriptionHelper.setOnce(this, s, Long.MAX_VALUE);
        }
        
        @Override
        public void onNext(final Object t) {
            final Subscription s = this.get();
            if (s != SubscriptionHelper.CANCELLED) {
                this.lazySet(SubscriptionHelper.CANCELLED);
                s.cancel();
                this.parent.close(this, this.index);
            }
        }
        
        @Override
        public void onError(final Throwable t) {
            if (this.get() != SubscriptionHelper.CANCELLED) {
                this.lazySet(SubscriptionHelper.CANCELLED);
                this.parent.boundaryError(this, t);
            }
            else {
                RxJavaPlugins.onError(t);
            }
        }
        
        @Override
        public void onComplete() {
            if (this.get() != SubscriptionHelper.CANCELLED) {
                this.lazySet(SubscriptionHelper.CANCELLED);
                this.parent.close(this, this.index);
            }
        }
        
        @Override
        public void dispose() {
            SubscriptionHelper.cancel(this);
        }
        
        @Override
        public boolean isDisposed() {
            return this.get() == SubscriptionHelper.CANCELLED;
        }
    }
}
