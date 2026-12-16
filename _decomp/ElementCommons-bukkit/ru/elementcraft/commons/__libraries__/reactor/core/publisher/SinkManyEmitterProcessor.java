// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.reactor.core.publisher;

import ru.elementcraft.commons.__libraries__.reactor.util.annotation.Nullable;
import ru.elementcraft.commons.__libraries__.reactor.core.Fuseable;
import ru.elementcraft.commons.__libraries__.reactor.util.concurrent.Queues;
import ru.elementcraft.commons.__libraries__.reactor.core.Exceptions;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscriber;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Publisher;
import java.util.concurrent.CancellationException;
import ru.elementcraft.commons.__libraries__.reactor.util.context.Context;
import java.util.stream.Stream;
import java.util.Queue;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscription;
import ru.elementcraft.commons.__libraries__.reactor.core.Disposable;
import ru.elementcraft.commons.__libraries__.reactor.core.Scannable;
import ru.elementcraft.commons.__libraries__.reactor.core.CoreSubscriber;

final class SinkManyEmitterProcessor<T> extends Flux<T> implements InternalManySink<T>, Sinks.ManyWithUpstream<T>, CoreSubscriber<T>, Scannable, Disposable, ContextHolder
{
    static final FluxPublish.PubSubInner[] EMPTY;
    final int prefetch;
    final boolean autoCancel;
    volatile Subscription s;
    static final AtomicReferenceFieldUpdater<SinkManyEmitterProcessor, Subscription> S;
    volatile FluxPublish.PubSubInner<T>[] subscribers;
    static final AtomicReferenceFieldUpdater<SinkManyEmitterProcessor, FluxPublish.PubSubInner[]> SUBSCRIBERS;
    volatile EmitterDisposable upstreamDisposable;
    static final AtomicReferenceFieldUpdater<SinkManyEmitterProcessor, EmitterDisposable> UPSTREAM_DISPOSABLE;
    volatile int wip;
    static final AtomicIntegerFieldUpdater<SinkManyEmitterProcessor> WIP;
    volatile Queue<T> queue;
    int sourceMode;
    volatile boolean done;
    volatile Throwable error;
    static final AtomicReferenceFieldUpdater<SinkManyEmitterProcessor, Throwable> ERROR;
    
    SinkManyEmitterProcessor(final boolean autoCancel, final int prefetch) {
        if (prefetch < 1) {
            throw new IllegalArgumentException("bufferSize must be strictly positive, was: " + prefetch);
        }
        this.autoCancel = autoCancel;
        this.prefetch = prefetch;
        SinkManyEmitterProcessor.SUBSCRIBERS.lazySet(this, SinkManyEmitterProcessor.EMPTY);
    }
    
    @Override
    public Stream<? extends Scannable> inners() {
        return Stream.of((Scannable[])this.subscribers);
    }
    
    @Override
    public Context currentContext() {
        return Operators.multiSubscribersContext(this.subscribers);
    }
    
    private boolean isDetached() {
        return this.s == Operators.cancelledSubscription() && this.done && this.error instanceof CancellationException;
    }
    
    private boolean detach() {
        if (Operators.terminate(SinkManyEmitterProcessor.S, this)) {
            this.done = true;
            final CancellationException detachException = new CancellationException("the ManyWithUpstream sink had a Subscription to an upstream which has been manually cancelled");
            if (SinkManyEmitterProcessor.ERROR.compareAndSet(this, null, detachException)) {
                final Queue<T> q = this.queue;
                if (q != null) {
                    q.clear();
                }
                for (final FluxPublish.PubSubInner<T> inner : this.terminate()) {
                    inner.actual.onError(detachException);
                }
                return true;
            }
        }
        return false;
    }
    
    @Override
    public Disposable subscribeTo(final Publisher<? extends T> upstream) {
        final EmitterDisposable ed = new EmitterDisposable(this);
        if (SinkManyEmitterProcessor.UPSTREAM_DISPOSABLE.compareAndSet(this, null, ed)) {
            upstream.subscribe(this);
            return ed;
        }
        throw new IllegalStateException("A Sinks.ManyWithUpstream must be subscribed to a source only once");
    }
    
    @Override
    public void subscribe(final CoreSubscriber<? super T> actual) {
        Objects.requireNonNull(actual, "subscribe");
        final CoreSubscriber<? super T> wrapped = Operators.restoreContextOnSubscriberIfAutoCPEnabled(this, (CoreSubscriber<? super Object>)actual);
        final EmitterInner<T> inner = new EmitterInner<T>(wrapped, this);
        wrapped.onSubscribe(inner);
        if (inner.isCancelled()) {
            return;
        }
        if (this.add(inner)) {
            if (inner.isCancelled()) {
                this.remove(inner);
            }
            this.drain();
        }
        else {
            final Throwable e = this.error;
            if (e != null) {
                inner.actual.onError(e);
            }
            else {
                inner.actual.onComplete();
            }
        }
    }
    
    @Override
    public void onComplete() {
        final Sinks.EmitResult emitResult = this.tryEmitComplete();
    }
    
    @Override
    public Sinks.EmitResult tryEmitComplete() {
        if (this.done) {
            return Sinks.EmitResult.FAIL_TERMINATED;
        }
        this.done = true;
        this.drain();
        return Sinks.EmitResult.OK;
    }
    
    @Override
    public void onError(final Throwable throwable) {
        this.emitError(throwable, Sinks.EmitFailureHandler.FAIL_FAST);
    }
    
    @Override
    public Sinks.EmitResult tryEmitError(final Throwable t) {
        Objects.requireNonNull(t, "tryEmitError must be invoked with a non-null Throwable");
        if (this.done) {
            return Sinks.EmitResult.FAIL_TERMINATED;
        }
        if (Exceptions.addThrowable(SinkManyEmitterProcessor.ERROR, this, t)) {
            this.done = true;
            this.drain();
            return Sinks.EmitResult.OK;
        }
        return Sinks.EmitResult.FAIL_TERMINATED;
    }
    
    @Override
    public void onNext(final T t) {
        if (this.sourceMode == 2) {
            this.drain();
            return;
        }
        this.emitNext(t, Sinks.EmitFailureHandler.FAIL_FAST);
    }
    
    @Override
    public Sinks.EmitResult tryEmitNext(final T t) {
        if (this.done) {
            return Sinks.EmitResult.FAIL_TERMINATED;
        }
        Objects.requireNonNull(t, "tryEmitNext must be invoked with a non-null value");
        Queue<T> q = this.queue;
        Label_0088: {
            if (q == null) {
                if (!Operators.setOnce(SinkManyEmitterProcessor.S, this, Operators.emptySubscription())) {
                    while (!this.isCancelled()) {
                        q = this.queue;
                        if (q != null) {
                            break Label_0088;
                        }
                    }
                    return Sinks.EmitResult.FAIL_CANCELLED;
                }
                q = (Queue)Queues.get(this.prefetch).get();
                this.queue = q;
            }
        }
        if (!q.offer(t)) {
            return (this.subscribers == SinkManyEmitterProcessor.EMPTY) ? Sinks.EmitResult.FAIL_ZERO_SUBSCRIBER : Sinks.EmitResult.FAIL_OVERFLOW;
        }
        this.drain();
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
    
    int getPending() {
        final Queue<T> q = this.queue;
        return (q != null) ? q.size() : 0;
    }
    
    @Override
    public void dispose() {
        this.onError(new CancellationException("Disposed"));
    }
    
    @Override
    public boolean isDisposed() {
        return this.isTerminated() || this.isCancelled();
    }
    
    @Override
    public void onSubscribe(final Subscription s) {
        if (Operators.setOnce(SinkManyEmitterProcessor.S, this, s)) {
            if (s instanceof Fuseable.QueueSubscription) {
                final Fuseable.QueueSubscription<T> f = (Fuseable.QueueSubscription<T>)s;
                final int m = f.requestFusion(3);
                if (m == 1) {
                    this.sourceMode = m;
                    this.queue = f;
                    this.drain();
                    return;
                }
                if (m == 2) {
                    this.sourceMode = m;
                    this.queue = f;
                    s.request(Operators.unboundedOrPrefetch(this.prefetch));
                    return;
                }
            }
            this.queue = (Queue)Queues.get(this.prefetch).get();
            s.request(Operators.unboundedOrPrefetch(this.prefetch));
        }
    }
    
    @Nullable
    Throwable getError() {
        return this.error;
    }
    
    boolean isCancelled() {
        return Operators.cancelledSubscription() == this.s;
    }
    
    public boolean isTerminated() {
        return this.done && this.getPending() == 0;
    }
    
    @Override
    public int getPrefetch() {
        return this.prefetch;
    }
    
    @Nullable
    @Override
    public Object scanUnsafe(final Attr key) {
        if (key == Attr.PARENT) {
            return this.s;
        }
        if (key == Attr.BUFFERED) {
            return this.getPending();
        }
        if (key == Attr.CANCELLED) {
            return this.isCancelled();
        }
        if (key == Attr.PREFETCH) {
            return this.getPrefetch();
        }
        if (key == Attr.TERMINATED) {
            return this.isTerminated();
        }
        if (key == Attr.ERROR) {
            return this.getError();
        }
        if (key == Attr.CAPACITY) {
            return this.getPrefetch();
        }
        if (key == InternalProducerAttr.INSTANCE) {
            return true;
        }
        return null;
    }
    
    final void drain() {
        if (SinkManyEmitterProcessor.WIP.getAndIncrement(this) != 0) {
            return;
        }
        int missed = 1;
        while (true) {
            boolean d = this.done;
            final Queue<T> q = this.queue;
            boolean empty = q == null || q.isEmpty();
            if (this.checkTerminated(d, empty)) {
                return;
            }
            final FluxPublish.PubSubInner<T>[] a = this.subscribers;
            if (a != SinkManyEmitterProcessor.EMPTY && !empty) {
                long maxRequested = Long.MAX_VALUE;
                final int len = a.length;
                int cancel = 0;
                for (final FluxPublish.PubSubInner<T> inner : a) {
                    final long r = inner.requested;
                    if (r >= 0L) {
                        maxRequested = Math.min(maxRequested, r);
                    }
                    else {
                        ++cancel;
                    }
                }
                if (len == cancel) {
                    T v;
                    try {
                        v = q.poll();
                    }
                    catch (final Throwable ex) {
                        Exceptions.addThrowable(SinkManyEmitterProcessor.ERROR, this, Operators.onOperatorError(this.s, ex, this.currentContext()));
                        d = true;
                        v = null;
                    }
                    if (this.checkTerminated(d, v == null)) {
                        return;
                    }
                    if (this.sourceMode != 1) {
                        this.s.request(1L);
                        continue;
                    }
                    continue;
                }
                else {
                    int e = 0;
                    while (e < maxRequested && cancel != Integer.MIN_VALUE) {
                        d = this.done;
                        T v2;
                        try {
                            v2 = q.poll();
                        }
                        catch (final Throwable ex2) {
                            Exceptions.addThrowable(SinkManyEmitterProcessor.ERROR, this, Operators.onOperatorError(this.s, ex2, this.currentContext()));
                            d = true;
                            v2 = null;
                        }
                        empty = (v2 == null);
                        if (this.checkTerminated(d, empty)) {
                            return;
                        }
                        if (empty) {
                            if (this.sourceMode == 1) {
                                this.checkTerminated(this.done = true, true);
                                break;
                            }
                            break;
                        }
                        else {
                            for (final FluxPublish.PubSubInner<T> inner2 : a) {
                                inner2.actual.onNext(v2);
                                if (Operators.producedCancellable(FluxPublish.PublishInner.REQUESTED, inner2, 1L) == Long.MIN_VALUE) {
                                    cancel = Integer.MIN_VALUE;
                                }
                            }
                            ++e;
                        }
                    }
                    if (e != 0 && this.sourceMode != 1) {
                        this.s.request(e);
                    }
                    if (maxRequested != 0L && !empty) {
                        continue;
                    }
                }
            }
            else if (this.sourceMode == 1) {
                this.done = true;
                if (this.checkTerminated(true, empty)) {
                    break;
                }
            }
            missed = SinkManyEmitterProcessor.WIP.addAndGet(this, -missed);
            if (missed == 0) {
                break;
            }
        }
    }
    
    FluxPublish.PubSubInner<T>[] terminate() {
        return SinkManyEmitterProcessor.SUBSCRIBERS.getAndSet(this, FluxPublish.PublishSubscriber.TERMINATED);
    }
    
    boolean checkTerminated(final boolean d, final boolean empty) {
        if (this.s == Operators.cancelledSubscription()) {
            if (this.autoCancel) {
                this.terminate();
                final Queue<T> q = this.queue;
                if (q != null) {
                    q.clear();
                }
            }
            return true;
        }
        if (d) {
            final Throwable e = this.error;
            if (e != null && e != Exceptions.TERMINATED) {
                final Queue<T> q2 = this.queue;
                if (q2 != null) {
                    q2.clear();
                }
                for (final FluxPublish.PubSubInner<T> inner : this.terminate()) {
                    inner.actual.onError(e);
                }
                return true;
            }
            if (empty) {
                for (final FluxPublish.PubSubInner<T> inner2 : this.terminate()) {
                    inner2.actual.onComplete();
                }
                return true;
            }
        }
        return false;
    }
    
    final boolean add(final EmitterInner<T> inner) {
        while (true) {
            final FluxPublish.PubSubInner<T>[] a = this.subscribers;
            if (a == FluxPublish.PublishSubscriber.TERMINATED) {
                return false;
            }
            final int n = a.length;
            final FluxPublish.PubSubInner<?>[] b = new FluxPublish.PubSubInner[n + 1];
            System.arraycopy(a, 0, b, 0, n);
            b[n] = inner;
            if (SinkManyEmitterProcessor.SUBSCRIBERS.compareAndSet(this, a, b)) {
                return true;
            }
        }
    }
    
    final void remove(final FluxPublish.PubSubInner<T> inner) {
        while (true) {
            final FluxPublish.PubSubInner<T>[] a = this.subscribers;
            if (a == FluxPublish.PublishSubscriber.TERMINATED || a == SinkManyEmitterProcessor.EMPTY) {
                return;
            }
            final int n = a.length;
            int j = -1;
            for (int i = 0; i < n; ++i) {
                if (a[i] == inner) {
                    j = i;
                    break;
                }
            }
            if (j < 0) {
                return;
            }
            FluxPublish.PubSubInner<?>[] b;
            if (n == 1) {
                b = SinkManyEmitterProcessor.EMPTY;
            }
            else {
                b = new FluxPublish.PubSubInner[n - 1];
                System.arraycopy(a, 0, b, 0, j);
                System.arraycopy(a, j + 1, b, j, n - j - 1);
            }
            if (SinkManyEmitterProcessor.SUBSCRIBERS.compareAndSet(this, a, b)) {
                if (this.autoCancel && b == SinkManyEmitterProcessor.EMPTY && Operators.terminate(SinkManyEmitterProcessor.S, this)) {
                    if (SinkManyEmitterProcessor.WIP.getAndIncrement(this) != 0) {
                        return;
                    }
                    this.terminate();
                    final Queue<T> q = this.queue;
                    if (q != null) {
                        q.clear();
                    }
                }
            }
        }
    }
    
    static {
        EMPTY = new FluxPublish.PublishInner[0];
        S = AtomicReferenceFieldUpdater.newUpdater(SinkManyEmitterProcessor.class, Subscription.class, "s");
        SUBSCRIBERS = AtomicReferenceFieldUpdater.newUpdater(SinkManyEmitterProcessor.class, (Class<FluxPublish.PubSubInner[]>)FluxPublish.PubSubInner[].class, "subscribers");
        UPSTREAM_DISPOSABLE = AtomicReferenceFieldUpdater.newUpdater(SinkManyEmitterProcessor.class, EmitterDisposable.class, "upstreamDisposable");
        WIP = AtomicIntegerFieldUpdater.newUpdater(SinkManyEmitterProcessor.class, "wip");
        ERROR = AtomicReferenceFieldUpdater.newUpdater(SinkManyEmitterProcessor.class, Throwable.class, "error");
    }
    
    static final class EmitterInner<T> extends FluxPublish.PubSubInner<T>
    {
        final SinkManyEmitterProcessor<T> parent;
        
        EmitterInner(final CoreSubscriber<? super T> actual, final SinkManyEmitterProcessor<T> parent) {
            super(actual);
            this.parent = parent;
        }
        
        @Override
        void drainParent() {
            this.parent.drain();
        }
        
        @Override
        void removeAndDrainParent() {
            this.parent.remove(this);
            this.parent.drain();
        }
    }
    
    static final class EmitterDisposable implements Disposable
    {
        @Nullable
        SinkManyEmitterProcessor<?> target;
        
        public EmitterDisposable(final SinkManyEmitterProcessor<?> emitterProcessor) {
            this.target = emitterProcessor;
        }
        
        @Override
        public boolean isDisposed() {
            return this.target == null || ((SinkManyEmitterProcessor<Object>)this.target).isDetached();
        }
        
        @Override
        public void dispose() {
            final SinkManyEmitterProcessor<?> t = this.target;
            if (t == null) {
                return;
            }
            if (((SinkManyEmitterProcessor<Object>)t).detach() || ((SinkManyEmitterProcessor<Object>)t).isDetached()) {
                this.target = null;
            }
        }
    }
}
