// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.reactor.core.publisher;

import java.util.Iterator;
import java.util.Queue;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscriber;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.function.BooleanSupplier;
import java.util.ArrayDeque;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import ru.elementcraft.commons.__libraries__.reactor.util.annotation.Nullable;
import ru.elementcraft.commons.__libraries__.reactor.util.context.Context;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscription;
import ru.elementcraft.commons.__libraries__.reactor.core.Scannable;
import ru.elementcraft.commons.__libraries__.reactor.core.CoreSubscriber;
import java.util.Objects;
import java.util.function.Supplier;
import java.util.Collection;

final class FluxBuffer<T, C extends Collection<? super T>> extends InternalFluxOperator<T, C>
{
    final int size;
    final int skip;
    final Supplier<C> bufferSupplier;
    
    FluxBuffer(final Flux<? extends T> source, final int size, final Supplier<C> bufferSupplier) {
        this(source, size, size, bufferSupplier);
    }
    
    FluxBuffer(final Flux<? extends T> source, final int size, final int skip, final Supplier<C> bufferSupplier) {
        super(source);
        if (size <= 0) {
            throw new IllegalArgumentException("size > 0 required but it was " + size);
        }
        if (skip <= 0) {
            throw new IllegalArgumentException("skip > 0 required but it was " + skip);
        }
        this.size = size;
        this.skip = skip;
        this.bufferSupplier = Objects.requireNonNull(bufferSupplier, "bufferSupplier");
    }
    
    @Override
    public CoreSubscriber<? super T> subscribeOrReturn(final CoreSubscriber<? super C> actual) {
        if (this.size == this.skip) {
            return new BufferExactSubscriber<Object, Object>(actual, this.size, this.bufferSupplier);
        }
        if (this.skip > this.size) {
            return new BufferSkipSubscriber<Object, Object>(actual, this.size, this.skip, this.bufferSupplier);
        }
        return new BufferOverlappingSubscriber<Object, Object>(actual, this.size, this.skip, this.bufferSupplier);
    }
    
    @Override
    public Object scanUnsafe(final Scannable.Attr key) {
        if (key == Scannable.Attr.RUN_STYLE) {
            return Scannable.Attr.RunStyle.SYNC;
        }
        return super.scanUnsafe(key);
    }
    
    static final class BufferExactSubscriber<T, C extends Collection<? super T>> implements InnerOperator<T, C>
    {
        final CoreSubscriber<? super C> actual;
        final Supplier<C> bufferSupplier;
        final int size;
        C buffer;
        Subscription s;
        boolean done;
        
        BufferExactSubscriber(final CoreSubscriber<? super C> actual, final int size, final Supplier<C> bufferSupplier) {
            this.actual = actual;
            this.size = size;
            this.bufferSupplier = bufferSupplier;
        }
        
        @Override
        public void request(final long n) {
            if (Operators.validate(n)) {
                this.s.request(Operators.multiplyCap(n, this.size));
            }
        }
        
        @Override
        public void cancel() {
            this.s.cancel();
            Operators.onDiscardMultiple(this.buffer, this.actual.currentContext());
        }
        
        @Override
        public void onSubscribe(final Subscription s) {
            if (Operators.validate(this.s, s)) {
                this.s = s;
                this.actual.onSubscribe(this);
            }
        }
        
        @Override
        public void onNext(final T t) {
            if (this.done) {
                Operators.onNextDropped(t, this.actual.currentContext());
                return;
            }
            C b = this.buffer;
            if (b == null) {
                try {
                    b = Objects.requireNonNull(this.bufferSupplier.get(), "The bufferSupplier returned a null buffer");
                }
                catch (final Throwable e) {
                    final Context ctx = this.actual.currentContext();
                    this.onError(Operators.onOperatorError(this.s, e, t, ctx));
                    Operators.onDiscard(t, ctx);
                    return;
                }
                this.buffer = b;
            }
            b.add(t);
            if (b.size() == this.size) {
                this.buffer = null;
                this.actual.onNext(b);
            }
        }
        
        @Override
        public void onError(final Throwable t) {
            if (this.done) {
                Operators.onErrorDropped(t, this.actual.currentContext());
                return;
            }
            this.done = true;
            this.actual.onError(t);
            Operators.onDiscardMultiple(this.buffer, this.actual.currentContext());
        }
        
        @Override
        public void onComplete() {
            if (this.done) {
                return;
            }
            this.done = true;
            final C b = this.buffer;
            if (b != null && !b.isEmpty()) {
                this.actual.onNext(b);
            }
            this.actual.onComplete();
        }
        
        @Override
        public CoreSubscriber<? super C> actual() {
            return this.actual;
        }
        
        @Nullable
        @Override
        public Object scanUnsafe(final Scannable.Attr key) {
            if (key == Scannable.Attr.PARENT) {
                return this.s;
            }
            if (key == Scannable.Attr.TERMINATED) {
                return this.done;
            }
            if (key == Scannable.Attr.BUFFERED) {
                final C b = this.buffer;
                return (b != null) ? b.size() : 0;
            }
            if (key == Scannable.Attr.CAPACITY) {
                return this.size;
            }
            if (key == Scannable.Attr.PREFETCH) {
                return this.size;
            }
            if (key == Scannable.Attr.RUN_STYLE) {
                return Scannable.Attr.RunStyle.SYNC;
            }
            return super.scanUnsafe(key);
        }
    }
    
    static final class BufferSkipSubscriber<T, C extends Collection<? super T>> implements InnerOperator<T, C>
    {
        final CoreSubscriber<? super C> actual;
        final Context ctx;
        final Supplier<C> bufferSupplier;
        final int size;
        final int skip;
        C buffer;
        Subscription s;
        boolean done;
        long index;
        volatile int wip;
        static final AtomicIntegerFieldUpdater<BufferSkipSubscriber> WIP;
        
        BufferSkipSubscriber(final CoreSubscriber<? super C> actual, final int size, final int skip, final Supplier<C> bufferSupplier) {
            this.actual = actual;
            this.ctx = actual.currentContext();
            this.size = size;
            this.skip = skip;
            this.bufferSupplier = bufferSupplier;
        }
        
        @Override
        public void request(final long n) {
            if (!Operators.validate(n)) {
                return;
            }
            if (this.wip == 0 && BufferSkipSubscriber.WIP.compareAndSet(this, 0, 1)) {
                final long u = Operators.multiplyCap(n, this.size);
                final long v = Operators.multiplyCap(this.skip - this.size, n - 1L);
                this.s.request(Operators.addCap(u, v));
            }
            else {
                this.s.request(Operators.multiplyCap(this.skip, n));
            }
        }
        
        @Override
        public void cancel() {
            this.s.cancel();
            Operators.onDiscardMultiple(this.buffer, this.ctx);
        }
        
        @Override
        public void onSubscribe(final Subscription s) {
            if (Operators.validate(this.s, s)) {
                this.s = s;
                this.actual.onSubscribe(this);
            }
        }
        
        @Override
        public void onNext(final T t) {
            if (this.done) {
                Operators.onNextDropped(t, this.ctx);
                return;
            }
            C b = this.buffer;
            final long i = this.index;
            if (i % this.skip == 0L) {
                try {
                    b = Objects.requireNonNull(this.bufferSupplier.get(), "The bufferSupplier returned a null buffer");
                }
                catch (final Throwable e) {
                    this.onError(Operators.onOperatorError(this.s, e, t, this.ctx));
                    Operators.onDiscard(t, this.ctx);
                    return;
                }
                this.buffer = b;
            }
            if (b != null) {
                b.add(t);
                if (b.size() == this.size) {
                    this.buffer = null;
                    this.actual.onNext(b);
                }
            }
            else {
                Operators.onDiscard(t, this.ctx);
            }
            this.index = i + 1L;
        }
        
        @Override
        public void onError(final Throwable t) {
            if (this.done) {
                Operators.onErrorDropped(t, this.ctx);
                return;
            }
            this.done = true;
            final C b = this.buffer;
            this.buffer = null;
            this.actual.onError(t);
            Operators.onDiscardMultiple(b, this.ctx);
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
                this.actual.onNext(b);
            }
            this.actual.onComplete();
        }
        
        @Override
        public CoreSubscriber<? super C> actual() {
            return this.actual;
        }
        
        @Nullable
        @Override
        public Object scanUnsafe(final Scannable.Attr key) {
            if (key == Scannable.Attr.PARENT) {
                return this.s;
            }
            if (key == Scannable.Attr.TERMINATED) {
                return this.done;
            }
            if (key == Scannable.Attr.CAPACITY) {
                return this.size;
            }
            if (key == Scannable.Attr.BUFFERED) {
                final C b = this.buffer;
                return (b != null) ? b.size() : 0;
            }
            if (key == Scannable.Attr.PREFETCH) {
                return this.size;
            }
            if (key == Scannable.Attr.RUN_STYLE) {
                return Scannable.Attr.RunStyle.SYNC;
            }
            return super.scanUnsafe(key);
        }
        
        static {
            WIP = AtomicIntegerFieldUpdater.newUpdater(BufferSkipSubscriber.class, "wip");
        }
    }
    
    static final class BufferOverlappingSubscriber<T, C extends Collection<? super T>> extends ArrayDeque<C> implements BooleanSupplier, InnerOperator<T, C>
    {
        final CoreSubscriber<? super C> actual;
        final Supplier<C> bufferSupplier;
        final int size;
        final int skip;
        Subscription s;
        boolean done;
        long index;
        volatile boolean cancelled;
        long produced;
        volatile int once;
        static final AtomicIntegerFieldUpdater<BufferOverlappingSubscriber> ONCE;
        volatile long requested;
        static final AtomicLongFieldUpdater<BufferOverlappingSubscriber> REQUESTED;
        
        BufferOverlappingSubscriber(final CoreSubscriber<? super C> actual, final int size, final int skip, final Supplier<C> bufferSupplier) {
            this.actual = actual;
            this.size = size;
            this.skip = skip;
            this.bufferSupplier = bufferSupplier;
        }
        
        @Override
        public boolean getAsBoolean() {
            return this.cancelled;
        }
        
        @Override
        public void request(final long n) {
            if (!Operators.validate(n)) {
                return;
            }
            if (DrainUtils.postCompleteRequest(n, (Subscriber<? super Object>)this.actual, (Queue<Object>)this, BufferOverlappingSubscriber.REQUESTED, this, this)) {
                return;
            }
            if (this.once == 0 && BufferOverlappingSubscriber.ONCE.compareAndSet(this, 0, 1)) {
                final long u = Operators.multiplyCap(this.skip, n - 1L);
                final long r = Operators.addCap(this.size, u);
                this.s.request(r);
            }
            else {
                final long r2 = Operators.multiplyCap(this.skip, n);
                this.s.request(r2);
            }
        }
        
        @Override
        public void cancel() {
            this.cancelled = true;
            this.s.cancel();
            this.clear();
        }
        
        @Override
        public void onSubscribe(final Subscription s) {
            if (Operators.validate(this.s, s)) {
                this.s = s;
                this.actual.onSubscribe(this);
            }
        }
        
        @Override
        public void onNext(final T t) {
            if (this.done) {
                Operators.onNextDropped(t, this.actual.currentContext());
                return;
            }
            final long i = this.index;
            if (i % this.skip == 0L) {
                C b;
                try {
                    b = Objects.requireNonNull(this.bufferSupplier.get(), "The bufferSupplier returned a null buffer");
                }
                catch (final Throwable e) {
                    final Context ctx = this.actual.currentContext();
                    this.onError(Operators.onOperatorError(this.s, e, t, ctx));
                    Operators.onDiscard(t, ctx);
                    return;
                }
                this.offer(b);
            }
            C b = this.peek();
            if (b != null && b.size() + 1 == this.size) {
                this.poll();
                b.add(t);
                this.actual.onNext(b);
                ++this.produced;
            }
            for (final C b2 : this) {
                b2.add(t);
            }
            this.index = i + 1L;
        }
        
        @Override
        public void onError(final Throwable t) {
            if (this.done) {
                Operators.onErrorDropped(t, this.actual.currentContext());
                return;
            }
            this.done = true;
            this.clear();
            this.actual.onError(t);
        }
        
        @Override
        public void clear() {
            final Context ctx = this.actual.currentContext();
            for (final C b : this) {
                Operators.onDiscardMultiple(b, ctx);
            }
            super.clear();
        }
        
        @Override
        public void onComplete() {
            if (this.done) {
                return;
            }
            this.done = true;
            final long p = this.produced;
            if (p != 0L) {
                Operators.produced(BufferOverlappingSubscriber.REQUESTED, this, p);
            }
            DrainUtils.postComplete((CoreSubscriber<? super Object>)this.actual, (Queue<Object>)this, BufferOverlappingSubscriber.REQUESTED, this, this);
        }
        
        @Override
        public CoreSubscriber<? super C> actual() {
            return this.actual;
        }
        
        @Nullable
        @Override
        public Object scanUnsafe(final Scannable.Attr key) {
            if (key == Scannable.Attr.PARENT) {
                return this.s;
            }
            if (key == Scannable.Attr.TERMINATED) {
                return this.done;
            }
            if (key == Scannable.Attr.CANCELLED) {
                return this.cancelled;
            }
            if (key == Scannable.Attr.CAPACITY) {
                return this.size() * this.size;
            }
            if (key == Scannable.Attr.BUFFERED) {
                return this.stream().mapToInt(Collection::size).sum();
            }
            if (key == Scannable.Attr.PREFETCH) {
                return Integer.MAX_VALUE;
            }
            if (key == Scannable.Attr.REQUESTED_FROM_DOWNSTREAM) {
                return this.requested;
            }
            if (key == Scannable.Attr.RUN_STYLE) {
                return Scannable.Attr.RunStyle.SYNC;
            }
            return super.scanUnsafe(key);
        }
        
        static {
            ONCE = AtomicIntegerFieldUpdater.newUpdater(BufferOverlappingSubscriber.class, "once");
            REQUESTED = AtomicLongFieldUpdater.newUpdater(BufferOverlappingSubscriber.class, "requested");
        }
    }
}
