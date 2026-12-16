// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.reactor.core.publisher;

import java.util.function.BiPredicate;
import java.util.function.Function;
import java.util.Collections;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.reactor.core.Disposable;
import ru.elementcraft.commons.__libraries__.reactor.core.Exceptions;
import ru.elementcraft.commons.__libraries__.reactor.util.context.Context;
import java.util.Queue;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscriber;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscription;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import ru.elementcraft.commons.__libraries__.reactor.util.annotation.Nullable;
import java.util.function.BooleanSupplier;
import ru.elementcraft.commons.__libraries__.reactor.core.Fuseable;
import java.util.AbstractQueue;
import ru.elementcraft.commons.__libraries__.reactor.core.Scannable;
import ru.elementcraft.commons.__libraries__.reactor.core.CoreSubscriber;
import java.util.Objects;
import java.util.function.Supplier;
import java.util.function.Predicate;
import java.util.Collection;

final class FluxBufferPredicate<T, C extends Collection<? super T>> extends InternalFluxOperator<T, C>
{
    final Predicate<? super T> predicate;
    final Supplier<C> bufferSupplier;
    final Mode mode;
    
    FluxBufferPredicate(final Flux<? extends T> source, final Predicate<? super T> predicate, final Supplier<C> bufferSupplier, final Mode mode) {
        super(source);
        this.predicate = Objects.requireNonNull(predicate, "predicate");
        this.bufferSupplier = Objects.requireNonNull(bufferSupplier, "bufferSupplier");
        this.mode = mode;
    }
    
    @Override
    public int getPrefetch() {
        return 1;
    }
    
    @Override
    public CoreSubscriber<? super T> subscribeOrReturn(final CoreSubscriber<? super C> actual) {
        final C initialBuffer = Objects.requireNonNull(this.bufferSupplier.get(), "The bufferSupplier returned a null initial buffer");
        final BufferPredicateSubscriber<T, C> parent = new BufferPredicateSubscriber<T, C>(actual, initialBuffer, this.bufferSupplier, this.predicate, this.mode);
        return parent;
    }
    
    @Override
    public Object scanUnsafe(final Scannable.Attr key) {
        if (key == Scannable.Attr.RUN_STYLE) {
            return Scannable.Attr.RunStyle.SYNC;
        }
        return super.scanUnsafe(key);
    }
    
    public enum Mode
    {
        UNTIL, 
        UNTIL_CUT_BEFORE, 
        WHILE;
    }
    
    static final class BufferPredicateSubscriber<T, C extends Collection<? super T>> extends AbstractQueue<C> implements Fuseable.ConditionalSubscriber<T>, InnerOperator<T, C>, BooleanSupplier
    {
        final CoreSubscriber<? super C> actual;
        final Supplier<C> bufferSupplier;
        final Mode mode;
        final Predicate<? super T> predicate;
        @Nullable
        C buffer;
        boolean done;
        volatile boolean fastpath;
        volatile long requestedBuffers;
        static final AtomicLongFieldUpdater<BufferPredicateSubscriber> REQUESTED_BUFFERS;
        volatile long requestedFromSource;
        static final AtomicLongFieldUpdater<BufferPredicateSubscriber> REQUESTED_FROM_SOURCE;
        volatile Subscription s;
        static final AtomicReferenceFieldUpdater<BufferPredicateSubscriber, Subscription> S;
        
        BufferPredicateSubscriber(final CoreSubscriber<? super C> actual, final C initialBuffer, final Supplier<C> bufferSupplier, final Predicate<? super T> predicate, final Mode mode) {
            this.actual = actual;
            this.buffer = initialBuffer;
            this.bufferSupplier = bufferSupplier;
            this.predicate = predicate;
            this.mode = mode;
        }
        
        @Override
        public void request(final long n) {
            if (Operators.validate(n)) {
                if (n == Long.MAX_VALUE) {
                    this.fastpath = true;
                    BufferPredicateSubscriber.REQUESTED_BUFFERS.set(this, Long.MAX_VALUE);
                    BufferPredicateSubscriber.REQUESTED_FROM_SOURCE.set(this, Long.MAX_VALUE);
                    this.s.request(Long.MAX_VALUE);
                }
                else if (!DrainUtils.postCompleteRequest(n, (Subscriber<? super Object>)this.actual, (Queue<Object>)this, BufferPredicateSubscriber.REQUESTED_BUFFERS, this, this)) {
                    Operators.addCap(BufferPredicateSubscriber.REQUESTED_FROM_SOURCE, this, n);
                    this.s.request(n);
                }
            }
        }
        
        @Override
        public void cancel() {
            synchronized (this) {
                final C b = this.buffer;
                this.buffer = null;
                Operators.onDiscardMultiple(b, this.actual.currentContext());
            }
            this.cleanup();
            Operators.terminate(BufferPredicateSubscriber.S, this);
        }
        
        @Override
        public void onSubscribe(final Subscription s) {
            if (Operators.setOnce(BufferPredicateSubscriber.S, this, s)) {
                this.actual.onSubscribe(this);
            }
        }
        
        @Override
        public void onNext(final T t) {
            if (!this.tryOnNext(t)) {
                this.s.request(1L);
            }
        }
        
        @Override
        public boolean tryOnNext(final T t) {
            if (this.done) {
                Operators.onNextDropped(t, this.actual.currentContext());
                return true;
            }
            boolean match;
            try {
                match = this.predicate.test(t);
            }
            catch (final Throwable e) {
                final Context ctx = this.actual.currentContext();
                this.onError(Operators.onOperatorError(this.s, e, t, ctx));
                Operators.onDiscard(t, ctx);
                return true;
            }
            if (this.mode == Mode.UNTIL && match) {
                if (this.cancelledWhileAdding(t)) {
                    return true;
                }
                this.onNextNewBuffer();
            }
            else if (this.mode == Mode.UNTIL_CUT_BEFORE && match) {
                this.onNextNewBuffer();
                if (this.cancelledWhileAdding(t)) {
                    return true;
                }
            }
            else if (this.mode == Mode.WHILE && !match) {
                this.onNextNewBuffer();
            }
            else if (this.cancelledWhileAdding(t)) {
                return true;
            }
            if (this.fastpath) {
                return true;
            }
            final boolean isNotExpectingFromSource = BufferPredicateSubscriber.REQUESTED_FROM_SOURCE.decrementAndGet(this) == 0L;
            final boolean isStillExpectingBuffer = BufferPredicateSubscriber.REQUESTED_BUFFERS.get(this) > 0L;
            return !isNotExpectingFromSource || !isStillExpectingBuffer || !BufferPredicateSubscriber.REQUESTED_FROM_SOURCE.compareAndSet(this, 0L, 1L);
        }
        
        boolean cancelledWhileAdding(final T value) {
            synchronized (this) {
                final C b = this.buffer;
                if (b == null || this.s == Operators.cancelledSubscription()) {
                    Operators.onDiscard(value, this.actual.currentContext());
                    return true;
                }
                b.add(value);
                return false;
            }
        }
        
        @Nullable
        C triggerNewBuffer() {
            final C b;
            synchronized (this) {
                b = this.buffer;
                if (b == null || this.s == Operators.cancelledSubscription()) {
                    return null;
                }
            }
            if (b.isEmpty()) {
                return null;
            }
            C c;
            try {
                c = Objects.requireNonNull(this.bufferSupplier.get(), "The bufferSupplier returned a null buffer");
            }
            catch (final Throwable e) {
                this.onError(Operators.onOperatorError(this.s, e, this.actual.currentContext()));
                return null;
            }
            synchronized (this) {
                if (this.buffer == null) {
                    return null;
                }
                this.buffer = c;
            }
            return b;
        }
        
        private void onNextNewBuffer() {
            final C b = this.triggerNewBuffer();
            if (b != null) {
                if (this.fastpath) {
                    this.actual.onNext(b);
                    return;
                }
                final long r = BufferPredicateSubscriber.REQUESTED_BUFFERS.getAndDecrement(this);
                if (r > 0L) {
                    this.actual.onNext(b);
                    return;
                }
                this.cancel();
                this.actual.onError(Exceptions.failWithOverflow("Could not emit buffer due to lack of requests"));
            }
        }
        
        @Override
        public CoreSubscriber<? super C> actual() {
            return this.actual;
        }
        
        @Override
        public void onError(final Throwable t) {
            if (this.done) {
                Operators.onErrorDropped(t, this.actual.currentContext());
                return;
            }
            this.done = true;
            final C b;
            synchronized (this) {
                b = this.buffer;
                this.buffer = null;
            }
            this.cleanup();
            Operators.onDiscardMultiple(b, this.actual.currentContext());
            this.actual.onError(t);
        }
        
        @Override
        public void onComplete() {
            if (this.done) {
                return;
            }
            this.done = true;
            this.cleanup();
            DrainUtils.postComplete((CoreSubscriber<? super Object>)this.actual, (Queue<Object>)this, BufferPredicateSubscriber.REQUESTED_BUFFERS, this, this);
        }
        
        void cleanup() {
            if (this.predicate instanceof Disposable) {
                ((Disposable)this.predicate).dispose();
            }
        }
        
        @Override
        public Object scanUnsafe(final Scannable.Attr key) {
            if (key == Scannable.Attr.PARENT) {
                return this.s;
            }
            if (key == Scannable.Attr.TERMINATED) {
                return this.done;
            }
            if (key == Scannable.Attr.CANCELLED) {
                return this.getAsBoolean();
            }
            if (key == Scannable.Attr.CAPACITY) {
                final C b = this.buffer;
                return (b != null) ? b.size() : 0;
            }
            if (key == Scannable.Attr.REQUESTED_FROM_DOWNSTREAM) {
                return this.requestedBuffers;
            }
            if (key == Scannable.Attr.RUN_STYLE) {
                return Scannable.Attr.RunStyle.SYNC;
            }
            return super.scanUnsafe(key);
        }
        
        @Override
        public boolean getAsBoolean() {
            return this.s == Operators.cancelledSubscription();
        }
        
        @Override
        public Iterator<C> iterator() {
            if (this.isEmpty()) {
                return Collections.emptyIterator();
            }
            return Collections.singleton(this.buffer).iterator();
        }
        
        @Override
        public boolean offer(final C objects) {
            throw new IllegalArgumentException();
        }
        
        @Nullable
        @Override
        public C poll() {
            final C b = this.buffer;
            if (b != null && !b.isEmpty()) {
                synchronized (this) {
                    this.buffer = null;
                }
                return b;
            }
            return null;
        }
        
        @Nullable
        @Override
        public C peek() {
            return this.buffer;
        }
        
        @Override
        public int size() {
            final C b = this.buffer;
            return (b != null && !b.isEmpty()) ? 1 : 0;
        }
        
        @Override
        public String toString() {
            return "FluxBufferPredicate";
        }
        
        static {
            REQUESTED_BUFFERS = AtomicLongFieldUpdater.newUpdater(BufferPredicateSubscriber.class, "requestedBuffers");
            REQUESTED_FROM_SOURCE = AtomicLongFieldUpdater.newUpdater(BufferPredicateSubscriber.class, "requestedFromSource");
            S = AtomicReferenceFieldUpdater.newUpdater(BufferPredicateSubscriber.class, Subscription.class, "s");
        }
    }
    
    static class ChangedPredicate<T, K> implements Predicate<T>, Disposable
    {
        private Function<? super T, ? extends K> keySelector;
        private BiPredicate<? super K, ? super K> keyComparator;
        private K lastKey;
        
        ChangedPredicate(final Function<? super T, ? extends K> keySelector, final BiPredicate<? super K, ? super K> keyComparator) {
            this.keySelector = keySelector;
            this.keyComparator = keyComparator;
        }
        
        @Override
        public void dispose() {
            this.lastKey = null;
        }
        
        @Override
        public boolean test(final T t) {
            final K k = (K)this.keySelector.apply(t);
            if (null == this.lastKey) {
                this.lastKey = k;
                return false;
            }
            final boolean match = this.keyComparator.test((Object)this.lastKey, (Object)k);
            this.lastKey = k;
            return !match;
        }
    }
}
