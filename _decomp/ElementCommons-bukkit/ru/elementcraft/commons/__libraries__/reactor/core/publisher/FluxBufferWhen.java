// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.reactor.core.publisher;

import ru.elementcraft.commons.__libraries__.reactor.util.annotation.Nullable;
import ru.elementcraft.commons.__libraries__.reactor.core.Exceptions;
import java.util.Iterator;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.reactor.core.Disposables;
import java.util.LinkedHashMap;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import ru.elementcraft.commons.__libraries__.reactor.util.context.Context;
import ru.elementcraft.commons.__libraries__.reactor.core.Scannable;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscriber;
import ru.elementcraft.commons.__libraries__.reactor.core.Disposable;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscription;
import ru.elementcraft.commons.__libraries__.reactor.core.CoreSubscriber;
import java.util.Objects;
import java.util.Queue;
import java.util.function.Supplier;
import java.util.function.Function;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Publisher;
import java.util.Collection;

final class FluxBufferWhen<T, OPEN, CLOSE, BUFFER extends Collection<? super T>> extends InternalFluxOperator<T, BUFFER>
{
    final Publisher<OPEN> start;
    final Function<? super OPEN, ? extends Publisher<CLOSE>> end;
    final Supplier<BUFFER> bufferSupplier;
    final Supplier<? extends Queue<BUFFER>> queueSupplier;
    
    FluxBufferWhen(final Flux<? extends T> source, final Publisher<OPEN> start, final Function<? super OPEN, ? extends Publisher<CLOSE>> end, final Supplier<BUFFER> bufferSupplier, final Supplier<? extends Queue<BUFFER>> queueSupplier) {
        super(source);
        this.start = (Publisher<OPEN>)Operators.toFluxOrMono((Publisher<Object>)Objects.requireNonNull((Publisher<T>)start, "start"));
        this.end = Objects.requireNonNull(end, "end");
        this.bufferSupplier = Objects.requireNonNull(bufferSupplier, "bufferSupplier");
        this.queueSupplier = Objects.requireNonNull(queueSupplier, "queueSupplier");
    }
    
    @Override
    public int getPrefetch() {
        return Integer.MAX_VALUE;
    }
    
    @Override
    public CoreSubscriber<? super T> subscribeOrReturn(final CoreSubscriber<? super BUFFER> actual) {
        final BufferWhenMainSubscriber<T, OPEN, CLOSE, BUFFER> main = new BufferWhenMainSubscriber<T, OPEN, CLOSE, BUFFER>(actual, this.bufferSupplier, this.queueSupplier, (Publisher<? extends OPEN>)this.start, (Function<? super OPEN, ? extends Publisher<? extends CLOSE>>)this.end);
        actual.onSubscribe(main);
        final BufferWhenOpenSubscriber<OPEN> bos = new BufferWhenOpenSubscriber<OPEN>(main);
        if (main.subscribers.add(bos)) {
            this.start.subscribe(bos);
            return main;
        }
        return null;
    }
    
    @Override
    public Object scanUnsafe(final Scannable.Attr key) {
        if (key == Scannable.Attr.RUN_STYLE) {
            return Scannable.Attr.RunStyle.SYNC;
        }
        return super.scanUnsafe(key);
    }
    
    static final class BufferWhenMainSubscriber<T, OPEN, CLOSE, BUFFER extends Collection<? super T>> implements InnerOperator<T, BUFFER>
    {
        final CoreSubscriber<? super BUFFER> actual;
        final Context ctx;
        final Publisher<? extends OPEN> bufferOpen;
        final Function<? super OPEN, ? extends Publisher<? extends CLOSE>> bufferClose;
        final Supplier<BUFFER> bufferSupplier;
        final Disposable.Composite subscribers;
        final Queue<BUFFER> queue;
        volatile long requested;
        static final AtomicLongFieldUpdater<BufferWhenMainSubscriber> REQUESTED;
        volatile Subscription s;
        static final AtomicReferenceFieldUpdater<BufferWhenMainSubscriber, Subscription> S;
        volatile Throwable errors;
        static final AtomicReferenceFieldUpdater<BufferWhenMainSubscriber, Throwable> ERRORS;
        volatile int windows;
        static final AtomicIntegerFieldUpdater<BufferWhenMainSubscriber> WINDOWS;
        volatile boolean done;
        volatile boolean cancelled;
        long index;
        LinkedHashMap<Long, BUFFER> buffers;
        long emitted;
        
        BufferWhenMainSubscriber(final CoreSubscriber<? super BUFFER> actual, final Supplier<BUFFER> bufferSupplier, final Supplier<? extends Queue<BUFFER>> queueSupplier, final Publisher<? extends OPEN> bufferOpen, final Function<? super OPEN, ? extends Publisher<? extends CLOSE>> bufferClose) {
            this.actual = actual;
            this.ctx = actual.currentContext();
            this.bufferOpen = bufferOpen;
            this.bufferClose = bufferClose;
            this.bufferSupplier = bufferSupplier;
            this.queue = (Queue)queueSupplier.get();
            this.buffers = new LinkedHashMap<Long, BUFFER>();
            this.subscribers = Disposables.composite();
        }
        
        @Override
        public void onSubscribe(final Subscription s) {
            if (Operators.setOnce(BufferWhenMainSubscriber.S, this, s)) {
                s.request(Long.MAX_VALUE);
            }
        }
        
        @Override
        public CoreSubscriber<? super BUFFER> actual() {
            return this.actual;
        }
        
        @Override
        public void onNext(final T t) {
            synchronized (this) {
                final Map<Long, BUFFER> bufs = this.buffers;
                if (bufs == null) {
                    return;
                }
                if (bufs.isEmpty()) {
                    Operators.onDiscard(t, this.ctx);
                    return;
                }
                for (final BUFFER b : bufs.values()) {
                    b.add(t);
                }
            }
        }
        
        @Override
        public void onError(final Throwable t) {
            if (Exceptions.addThrowable(BufferWhenMainSubscriber.ERRORS, this, t)) {
                this.subscribers.dispose();
                final Map<Long, BUFFER> bufs;
                synchronized (this) {
                    bufs = this.buffers;
                    this.buffers = null;
                }
                this.done = true;
                this.drain();
                if (bufs != null) {
                    for (final BUFFER b : bufs.values()) {
                        Operators.onDiscardMultiple(b, this.ctx);
                    }
                }
            }
            else {
                Operators.onErrorDropped(t, this.ctx);
            }
        }
        
        @Override
        public void onComplete() {
            this.subscribers.dispose();
            synchronized (this) {
                final Map<Long, BUFFER> bufs = this.buffers;
                if (bufs == null) {
                    return;
                }
                for (final BUFFER b : bufs.values()) {
                    this.queue.offer(b);
                }
                this.buffers = null;
            }
            this.done = true;
            this.drain();
        }
        
        @Override
        public void request(final long n) {
            Operators.addCap(BufferWhenMainSubscriber.REQUESTED, this, n);
            this.drain();
        }
        
        @Override
        public void cancel() {
            if (Operators.terminate(BufferWhenMainSubscriber.S, this)) {
                this.cancelled = true;
                this.subscribers.dispose();
                final Map<Long, BUFFER> bufs;
                synchronized (this) {
                    bufs = this.buffers;
                    this.buffers = null;
                }
                if (BufferWhenMainSubscriber.WINDOWS.getAndIncrement(this) == 0) {
                    Operators.onDiscardQueueWithClear(this.queue, this.ctx, Collection::stream);
                }
                if (bufs != null && !bufs.isEmpty()) {
                    for (final BUFFER buffer : bufs.values()) {
                        Operators.onDiscardMultiple(buffer, this.ctx);
                    }
                }
            }
        }
        
        void drain() {
            if (BufferWhenMainSubscriber.WINDOWS.getAndIncrement(this) != 0) {
                return;
            }
            int missed = 1;
            long e = this.emitted;
            final Subscriber<? super BUFFER> a = this.actual;
            final Queue<BUFFER> q = this.queue;
            while (true) {
                long r;
                for (r = this.requested; e != r; ++e) {
                    if (this.cancelled) {
                        Operators.onDiscardQueueWithClear(q, this.ctx, Collection::stream);
                        return;
                    }
                    final boolean d = this.done;
                    if (d && this.errors != null) {
                        Operators.onDiscardQueueWithClear(q, this.ctx, Collection::stream);
                        final Throwable ex = Exceptions.terminate(BufferWhenMainSubscriber.ERRORS, this);
                        a.onError(ex);
                        return;
                    }
                    final BUFFER v = q.poll();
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
                        Operators.onDiscardQueueWithClear(q, this.ctx, Collection::stream);
                        return;
                    }
                    if (this.done) {
                        if (this.errors != null) {
                            Operators.onDiscardQueueWithClear(q, this.ctx, Collection::stream);
                            final Throwable ex2 = Exceptions.terminate(BufferWhenMainSubscriber.ERRORS, this);
                            a.onError(ex2);
                            return;
                        }
                        if (q.isEmpty()) {
                            a.onComplete();
                            return;
                        }
                    }
                }
                this.emitted = e;
                missed = BufferWhenMainSubscriber.WINDOWS.addAndGet(this, -missed);
                if (missed == 0) {
                    return;
                }
            }
        }
        
        void open(final OPEN token) {
            BUFFER buf;
            Publisher<? extends CLOSE> p;
            try {
                buf = Objects.requireNonNull(this.bufferSupplier.get(), "The bufferSupplier returned a null Collection");
                p = Objects.requireNonNull((Publisher<? extends CLOSE>)this.bufferClose.apply(token), "The bufferClose returned a null Publisher");
            }
            catch (final Throwable ex) {
                Exceptions.throwIfFatal(ex);
                Operators.terminate(BufferWhenMainSubscriber.S, this);
                if (Exceptions.addThrowable(BufferWhenMainSubscriber.ERRORS, this, ex)) {
                    this.subscribers.dispose();
                    final Map<Long, BUFFER> bufs;
                    synchronized (this) {
                        bufs = this.buffers;
                        this.buffers = null;
                    }
                    this.done = true;
                    this.drain();
                    if (bufs != null) {
                        for (final BUFFER buffer : bufs.values()) {
                            Operators.onDiscardMultiple(buffer, this.ctx);
                        }
                    }
                }
                else {
                    Operators.onErrorDropped(ex, this.ctx);
                }
                return;
            }
            final long idx = this.index++;
            synchronized (this) {
                final Map<Long, BUFFER> bufs2 = this.buffers;
                if (bufs2 == null) {
                    return;
                }
                bufs2.put(idx, buf);
            }
            final BufferWhenCloseSubscriber<T, BUFFER> bc = new BufferWhenCloseSubscriber<T, BUFFER>(this, idx);
            this.subscribers.add(bc);
            p = Operators.toFluxOrMono(p);
            p.subscribe(bc);
        }
        
        void openComplete(final BufferWhenOpenSubscriber<OPEN> os) {
            this.subscribers.remove(os);
            if (this.subscribers.size() == 0) {
                Operators.terminate(BufferWhenMainSubscriber.S, this);
                this.done = true;
                this.drain();
            }
        }
        
        void close(final BufferWhenCloseSubscriber<T, BUFFER> closer, final long idx) {
            this.subscribers.remove(closer);
            boolean makeDone = false;
            if (this.subscribers.size() == 0) {
                makeDone = true;
                Operators.terminate(BufferWhenMainSubscriber.S, this);
            }
            synchronized (this) {
                final Map<Long, BUFFER> bufs = this.buffers;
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
        
        void boundaryError(final Disposable boundary, final Throwable ex) {
            Operators.terminate(BufferWhenMainSubscriber.S, this);
            this.subscribers.remove(boundary);
            if (Exceptions.addThrowable(BufferWhenMainSubscriber.ERRORS, this, ex)) {
                this.subscribers.dispose();
                final Map<Long, BUFFER> bufs;
                synchronized (this) {
                    bufs = this.buffers;
                    this.buffers = null;
                }
                this.done = true;
                this.drain();
                if (bufs != null) {
                    for (final BUFFER buffer : bufs.values()) {
                        Operators.onDiscardMultiple(buffer, this.ctx);
                    }
                }
            }
            else {
                Operators.onErrorDropped(ex, this.ctx);
            }
        }
        
        @Nullable
        @Override
        public Object scanUnsafe(final Scannable.Attr key) {
            if (key == Scannable.Attr.PARENT) {
                return this.s;
            }
            if (key == Scannable.Attr.ACTUAL) {
                return this.actual;
            }
            if (key == Scannable.Attr.PREFETCH) {
                return Integer.MAX_VALUE;
            }
            if (key == Scannable.Attr.BUFFERED) {
                return this.buffers.values().stream().mapToInt(Collection::size).sum();
            }
            if (key == Scannable.Attr.CANCELLED) {
                return this.cancelled;
            }
            if (key == Scannable.Attr.TERMINATED) {
                return this.done;
            }
            if (key == Scannable.Attr.REQUESTED_FROM_DOWNSTREAM) {
                return this.requested;
            }
            if (key == Scannable.Attr.ERROR) {
                return this.errors;
            }
            if (key == Scannable.Attr.RUN_STYLE) {
                return Scannable.Attr.RunStyle.SYNC;
            }
            return super.scanUnsafe(key);
        }
        
        static {
            REQUESTED = AtomicLongFieldUpdater.newUpdater(BufferWhenMainSubscriber.class, "requested");
            S = AtomicReferenceFieldUpdater.newUpdater(BufferWhenMainSubscriber.class, Subscription.class, "s");
            ERRORS = AtomicReferenceFieldUpdater.newUpdater(BufferWhenMainSubscriber.class, Throwable.class, "errors");
            WINDOWS = AtomicIntegerFieldUpdater.newUpdater(BufferWhenMainSubscriber.class, "windows");
        }
    }
    
    static final class BufferWhenOpenSubscriber<OPEN> implements Disposable, InnerConsumer<OPEN>
    {
        volatile Subscription subscription;
        static final AtomicReferenceFieldUpdater<BufferWhenOpenSubscriber, Subscription> SUBSCRIPTION;
        final BufferWhenMainSubscriber<?, OPEN, ?, ?> parent;
        
        BufferWhenOpenSubscriber(final BufferWhenMainSubscriber<?, OPEN, ?, ?> parent) {
            this.parent = parent;
        }
        
        @Override
        public Context currentContext() {
            return this.parent.currentContext();
        }
        
        @Override
        public void onSubscribe(final Subscription s) {
            if (Operators.setOnce(BufferWhenOpenSubscriber.SUBSCRIPTION, this, s)) {
                this.subscription.request(Long.MAX_VALUE);
            }
        }
        
        @Override
        public void dispose() {
            Operators.terminate(BufferWhenOpenSubscriber.SUBSCRIPTION, this);
        }
        
        @Override
        public boolean isDisposed() {
            return this.subscription == Operators.cancelledSubscription();
        }
        
        @Override
        public void onNext(final OPEN t) {
            this.parent.open(t);
        }
        
        @Override
        public void onError(final Throwable t) {
            BufferWhenOpenSubscriber.SUBSCRIPTION.lazySet(this, Operators.cancelledSubscription());
            this.parent.boundaryError(this, t);
        }
        
        @Override
        public void onComplete() {
            BufferWhenOpenSubscriber.SUBSCRIPTION.lazySet(this, Operators.cancelledSubscription());
            this.parent.openComplete(this);
        }
        
        @Nullable
        @Override
        public Object scanUnsafe(final Scannable.Attr key) {
            if (key == Scannable.Attr.ACTUAL) {
                return this.parent;
            }
            if (key == Scannable.Attr.PARENT) {
                return this.subscription;
            }
            if (key == Scannable.Attr.REQUESTED_FROM_DOWNSTREAM) {
                return Long.MAX_VALUE;
            }
            if (key == Scannable.Attr.CANCELLED) {
                return this.isDisposed();
            }
            if (key == Scannable.Attr.RUN_STYLE) {
                return Scannable.Attr.RunStyle.SYNC;
            }
            return null;
        }
        
        static {
            SUBSCRIPTION = AtomicReferenceFieldUpdater.newUpdater(BufferWhenOpenSubscriber.class, Subscription.class, "subscription");
        }
    }
    
    static final class BufferWhenCloseSubscriber<T, BUFFER extends Collection<? super T>> implements Disposable, InnerConsumer<Object>
    {
        volatile Subscription subscription;
        static final AtomicReferenceFieldUpdater<BufferWhenCloseSubscriber, Subscription> SUBSCRIPTION;
        final BufferWhenMainSubscriber<T, ?, ?, BUFFER> parent;
        final long index;
        
        BufferWhenCloseSubscriber(final BufferWhenMainSubscriber<T, ?, ?, BUFFER> parent, final long index) {
            this.parent = parent;
            this.index = index;
        }
        
        @Override
        public Context currentContext() {
            return this.parent.currentContext();
        }
        
        @Override
        public void onSubscribe(final Subscription s) {
            if (Operators.setOnce(BufferWhenCloseSubscriber.SUBSCRIPTION, this, s)) {
                this.subscription.request(Long.MAX_VALUE);
            }
        }
        
        @Override
        public void dispose() {
            Operators.terminate(BufferWhenCloseSubscriber.SUBSCRIPTION, this);
        }
        
        @Override
        public boolean isDisposed() {
            return this.subscription == Operators.cancelledSubscription();
        }
        
        @Override
        public void onNext(final Object t) {
            final Subscription s = this.subscription;
            if (s != Operators.cancelledSubscription()) {
                BufferWhenCloseSubscriber.SUBSCRIPTION.lazySet(this, Operators.cancelledSubscription());
                s.cancel();
                this.parent.close(this, this.index);
            }
        }
        
        @Override
        public void onError(final Throwable t) {
            if (this.subscription != Operators.cancelledSubscription()) {
                BufferWhenCloseSubscriber.SUBSCRIPTION.lazySet(this, Operators.cancelledSubscription());
                this.parent.boundaryError(this, t);
            }
            else {
                Operators.onErrorDropped(t, this.parent.ctx);
            }
        }
        
        @Override
        public void onComplete() {
            if (this.subscription != Operators.cancelledSubscription()) {
                BufferWhenCloseSubscriber.SUBSCRIPTION.lazySet(this, Operators.cancelledSubscription());
                this.parent.close(this, this.index);
            }
        }
        
        @Nullable
        @Override
        public Object scanUnsafe(final Scannable.Attr key) {
            if (key == Scannable.Attr.ACTUAL) {
                return this.parent;
            }
            if (key == Scannable.Attr.PARENT) {
                return this.subscription;
            }
            if (key == Scannable.Attr.REQUESTED_FROM_DOWNSTREAM) {
                return Long.MAX_VALUE;
            }
            if (key == Scannable.Attr.CANCELLED) {
                return this.isDisposed();
            }
            if (key == Scannable.Attr.RUN_STYLE) {
                return Scannable.Attr.RunStyle.SYNC;
            }
            return null;
        }
        
        static {
            SUBSCRIPTION = AtomicReferenceFieldUpdater.newUpdater(BufferWhenCloseSubscriber.class, Subscription.class, "subscription");
        }
    }
}
