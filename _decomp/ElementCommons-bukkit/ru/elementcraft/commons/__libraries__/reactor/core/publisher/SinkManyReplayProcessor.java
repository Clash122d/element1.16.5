// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.reactor.core.publisher;

import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import ru.elementcraft.commons.__libraries__.reactor.util.context.Context;
import java.util.concurrent.CancellationException;
import java.util.stream.Stream;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Publisher;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.reactor.core.scheduler.Scheduler;
import ru.elementcraft.commons.__libraries__.reactor.core.scheduler.Schedulers;
import java.time.Duration;
import ru.elementcraft.commons.__libraries__.reactor.util.concurrent.Queues;
import ru.elementcraft.commons.__libraries__.reactor.util.annotation.Nullable;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscription;
import ru.elementcraft.commons.__libraries__.reactor.core.Scannable;
import ru.elementcraft.commons.__libraries__.reactor.core.Fuseable;
import ru.elementcraft.commons.__libraries__.reactor.core.Disposable;
import ru.elementcraft.commons.__libraries__.reactor.core.CoreSubscriber;

final class SinkManyReplayProcessor<T> extends Flux<T> implements InternalManySink<T>, CoreSubscriber<T>, ContextHolder, Disposable, Fuseable, Scannable
{
    final FluxReplay.ReplayBuffer<T> buffer;
    Subscription subscription;
    volatile FluxReplay.ReplaySubscription<T>[] subscribers;
    static final AtomicReferenceFieldUpdater<SinkManyReplayProcessor, FluxReplay.ReplaySubscription[]> SUBSCRIBERS;
    
    static <T> SinkManyReplayProcessor<T> cacheLast() {
        return cacheLastOrDefault((T)null);
    }
    
    static <T> SinkManyReplayProcessor<T> cacheLastOrDefault(@Nullable final T value) {
        final SinkManyReplayProcessor<T> b = create(1);
        if (value != null) {
            b.onNext(value);
        }
        return b;
    }
    
    static <E> SinkManyReplayProcessor<E> create() {
        return create(Queues.SMALL_BUFFER_SIZE, true);
    }
    
    static <E> SinkManyReplayProcessor<E> create(final int historySize) {
        return create(historySize, false);
    }
    
    static <E> SinkManyReplayProcessor<E> create(final int historySize, final boolean unbounded) {
        FluxReplay.ReplayBuffer<E> buffer;
        if (unbounded) {
            buffer = new FluxReplay.UnboundedReplayBuffer<E>(historySize);
        }
        else {
            buffer = new FluxReplay.SizeBoundReplayBuffer<E>(historySize);
        }
        return new SinkManyReplayProcessor<E>(buffer);
    }
    
    static <T> SinkManyReplayProcessor<T> createTimeout(final Duration maxAge) {
        return createTimeout(maxAge, Schedulers.parallel());
    }
    
    static <T> SinkManyReplayProcessor<T> createTimeout(final Duration maxAge, final Scheduler scheduler) {
        return createSizeAndTimeout(Integer.MAX_VALUE, maxAge, scheduler);
    }
    
    static <T> SinkManyReplayProcessor<T> createSizeAndTimeout(final int size, final Duration maxAge) {
        return createSizeAndTimeout(size, maxAge, Schedulers.parallel());
    }
    
    static <T> SinkManyReplayProcessor<T> createSizeAndTimeout(final int size, final Duration maxAge, final Scheduler scheduler) {
        Objects.requireNonNull(scheduler, "scheduler is null");
        if (size <= 0) {
            throw new IllegalArgumentException("size > 0 required but it was " + size);
        }
        return new SinkManyReplayProcessor<T>(new FluxReplay.SizeAndTimeBoundReplayBuffer<T>(size, maxAge.toNanos(), scheduler));
    }
    
    SinkManyReplayProcessor(final FluxReplay.ReplayBuffer<T> buffer) {
        this.buffer = buffer;
        SinkManyReplayProcessor.SUBSCRIBERS.lazySet(this, FluxReplay.ReplaySubscriber.EMPTY);
    }
    
    @Override
    public void subscribe(final CoreSubscriber<? super T> actual) {
        Objects.requireNonNull(actual, "subscribe");
        final CoreSubscriber<? super T> wrapped = Operators.restoreContextOnSubscriberIfAutoCPEnabled(this, (CoreSubscriber<? super Object>)actual);
        final FluxReplay.ReplaySubscription<T> rs = new ReplayInner<T>(wrapped, this);
        wrapped.onSubscribe(rs);
        if (this.add(rs) && rs.isCancelled()) {
            this.remove(rs);
            return;
        }
        this.buffer.replay(rs);
    }
    
    @Nullable
    @Override
    public Object scanUnsafe(final Attr key) {
        if (key == Attr.PARENT) {
            return this.subscription;
        }
        if (key == Attr.CAPACITY) {
            return this.buffer.capacity();
        }
        if (key == Attr.TERMINATED) {
            return this.buffer.isDone();
        }
        if (key == Attr.ERROR) {
            return this.buffer.getError();
        }
        return null;
    }
    
    @Override
    public Stream<? extends Scannable> inners() {
        return Stream.of((Scannable[])this.subscribers);
    }
    
    @Override
    public void dispose() {
        this.emitError(new CancellationException("Disposed"), Sinks.EmitFailureHandler.FAIL_FAST);
    }
    
    @Override
    public boolean isDisposed() {
        return this.buffer.isDone();
    }
    
    boolean add(final FluxReplay.ReplaySubscription<T> rs) {
        while (true) {
            final FluxReplay.ReplaySubscription<T>[] a = this.subscribers;
            if (a == FluxReplay.ReplaySubscriber.TERMINATED) {
                return false;
            }
            final int n = a.length;
            final FluxReplay.ReplaySubscription<T>[] b = new ReplayInner[n + 1];
            System.arraycopy(a, 0, b, 0, n);
            b[n] = rs;
            if (SinkManyReplayProcessor.SUBSCRIBERS.compareAndSet(this, a, b)) {
                return true;
            }
        }
    }
    
    void remove(final FluxReplay.ReplaySubscription<T> rs) {
    Label_0000:
        while (true) {
            final FluxReplay.ReplaySubscription<T>[] a = this.subscribers;
            if (a == FluxReplay.ReplaySubscriber.TERMINATED || a == FluxReplay.ReplaySubscriber.EMPTY) {
                return;
            }
            final int n = a.length;
            int i = 0;
            while (i < n) {
                if (a[i] == rs) {
                    FluxReplay.ReplaySubscription<T>[] b;
                    if (n == 1) {
                        b = FluxReplay.ReplaySubscriber.EMPTY;
                    }
                    else {
                        b = new ReplayInner[n - 1];
                        System.arraycopy(a, 0, b, 0, i);
                        System.arraycopy(a, i + 1, b, i, n - i - 1);
                    }
                    if (SinkManyReplayProcessor.SUBSCRIBERS.compareAndSet(this, a, b)) {
                        return;
                    }
                    continue Label_0000;
                }
                else {
                    ++i;
                }
            }
        }
    }
    
    @Override
    public void onSubscribe(final Subscription s) {
        if (this.buffer.isDone()) {
            s.cancel();
        }
        else if (Operators.validate(this.subscription, s)) {
            (this.subscription = s).request(Long.MAX_VALUE);
        }
    }
    
    @Override
    public Context currentContext() {
        return Operators.multiSubscribersContext(this.subscribers);
    }
    
    @Override
    public int getPrefetch() {
        return Integer.MAX_VALUE;
    }
    
    @Override
    public void onComplete() {
        final Sinks.EmitResult emitResult = this.tryEmitComplete();
    }
    
    @Override
    public Sinks.EmitResult tryEmitComplete() {
        final FluxReplay.ReplayBuffer<T> b = this.buffer;
        if (b.isDone()) {
            return Sinks.EmitResult.FAIL_TERMINATED;
        }
        b.onComplete();
        final FluxReplay.ReplaySubscription[] array;
        final FluxReplay.ReplaySubscription<T>[] a = array = SinkManyReplayProcessor.SUBSCRIBERS.getAndSet(this, FluxReplay.ReplaySubscriber.TERMINATED);
        for (final FluxReplay.ReplaySubscription<T> rs : array) {
            b.replay(rs);
        }
        return Sinks.EmitResult.OK;
    }
    
    @Override
    public void onError(final Throwable throwable) {
        this.emitError(throwable, Sinks.EmitFailureHandler.FAIL_FAST);
    }
    
    @Override
    public Sinks.EmitResult tryEmitError(final Throwable t) {
        final FluxReplay.ReplayBuffer<T> b = this.buffer;
        if (b.isDone()) {
            return Sinks.EmitResult.FAIL_TERMINATED;
        }
        b.onError(t);
        final FluxReplay.ReplaySubscription[] array;
        final FluxReplay.ReplaySubscription<T>[] a = array = SinkManyReplayProcessor.SUBSCRIBERS.getAndSet(this, FluxReplay.ReplaySubscriber.TERMINATED);
        for (final FluxReplay.ReplaySubscription<T> rs : array) {
            b.replay(rs);
        }
        return Sinks.EmitResult.OK;
    }
    
    @Override
    public void onNext(final T t) {
        this.emitNext(t, Sinks.EmitFailureHandler.FAIL_FAST);
    }
    
    @Override
    public Sinks.EmitResult tryEmitNext(final T t) {
        final FluxReplay.ReplayBuffer<T> b = this.buffer;
        if (b.isDone()) {
            return Sinks.EmitResult.FAIL_TERMINATED;
        }
        b.add(t);
        for (final FluxReplay.ReplaySubscription<T> rs : this.subscribers) {
            b.replay(rs);
        }
        return Sinks.EmitResult.OK;
    }
    
    @Override
    public int currentSubscriberCount() {
        return this.subscribers.length;
    }
    
    @Override
    public Flux<T> asFlux() {
        return this;
    }
    
    static {
        SUBSCRIBERS = AtomicReferenceFieldUpdater.newUpdater(SinkManyReplayProcessor.class, (Class<FluxReplay.ReplaySubscription[]>)FluxReplay.ReplaySubscription[].class, "subscribers");
    }
    
    static final class ReplayInner<T> implements FluxReplay.ReplaySubscription<T>
    {
        final CoreSubscriber<? super T> actual;
        final SinkManyReplayProcessor<T> parent;
        final FluxReplay.ReplayBuffer<T> buffer;
        int index;
        int tailIndex;
        Object node;
        volatile int wip;
        static final AtomicIntegerFieldUpdater<ReplayInner> WIP;
        volatile long requested;
        static final AtomicLongFieldUpdater<ReplayInner> REQUESTED;
        int fusionMode;
        
        ReplayInner(final CoreSubscriber<? super T> actual, final SinkManyReplayProcessor<T> parent) {
            this.actual = actual;
            this.parent = parent;
            this.buffer = parent.buffer;
        }
        
        @Override
        public long requested() {
            return this.requested;
        }
        
        @Override
        public boolean isCancelled() {
            return this.requested == Long.MIN_VALUE;
        }
        
        @Override
        public CoreSubscriber<? super T> actual() {
            return this.actual;
        }
        
        @Override
        public int requestFusion(final int requestedMode) {
            if ((requestedMode & 0x2) != 0x0) {
                return this.fusionMode = 2;
            }
            return 0;
        }
        
        @Nullable
        @Override
        public T poll() {
            return this.buffer.poll(this);
        }
        
        @Override
        public void clear() {
            this.buffer.clear(this);
        }
        
        @Override
        public boolean isEmpty() {
            return this.buffer.isEmpty(this);
        }
        
        @Override
        public int size() {
            return this.buffer.size(this);
        }
        
        @Override
        public void request(final long n) {
            if (Operators.validate(n)) {
                if (this.fusionMode() == 0) {
                    Operators.addCapCancellable(ReplayInner.REQUESTED, this, n);
                }
                this.buffer.replay(this);
            }
        }
        
        @Override
        public void requestMore(final int index) {
            this.index = index;
        }
        
        @Override
        public void cancel() {
            if (ReplayInner.REQUESTED.getAndSet(this, Long.MIN_VALUE) != Long.MIN_VALUE) {
                this.parent.remove(this);
                if (this.enter()) {
                    this.node = null;
                }
            }
        }
        
        @Override
        public void node(@Nullable final Object node) {
            this.node = node;
        }
        
        @Override
        public int fusionMode() {
            return this.fusionMode;
        }
        
        @Nullable
        @Override
        public Object node() {
            return this.node;
        }
        
        @Override
        public int index() {
            return this.index;
        }
        
        @Override
        public void index(final int index) {
            this.index = index;
        }
        
        @Override
        public int tailIndex() {
            return this.tailIndex;
        }
        
        @Override
        public void tailIndex(final int tailIndex) {
            this.tailIndex = tailIndex;
        }
        
        @Override
        public boolean enter() {
            return ReplayInner.WIP.getAndIncrement(this) == 0;
        }
        
        @Override
        public int leave(final int missed) {
            return ReplayInner.WIP.addAndGet(this, -missed);
        }
        
        @Override
        public void produced(final long n) {
            ReplayInner.REQUESTED.addAndGet(this, -n);
        }
        
        static {
            WIP = AtomicIntegerFieldUpdater.newUpdater(ReplayInner.class, "wip");
            REQUESTED = AtomicLongFieldUpdater.newUpdater(ReplayInner.class, "requested");
        }
    }
}
