// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.reactor.core.publisher;

import ru.elementcraft.commons.__libraries__.reactor.util.context.Context;
import java.util.stream.Stream;
import java.util.concurrent.CancellationException;
import ru.elementcraft.commons.__libraries__.reactor.core.Exceptions;
import ru.elementcraft.commons.__libraries__.reactor.core.Fuseable;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import ru.elementcraft.commons.__libraries__.reactor.util.annotation.Nullable;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscription;
import ru.elementcraft.commons.__libraries__.reactor.core.CoreSubscriber;
import ru.elementcraft.commons.__libraries__.reactor.core.Disposable;
import java.util.function.Consumer;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.Queue;
import java.util.function.Supplier;
import ru.elementcraft.commons.__libraries__.reactor.core.Scannable;

final class FluxPublish<T> extends ConnectableFlux<T> implements Scannable
{
    final Flux<? extends T> source;
    final int prefetch;
    final Supplier<? extends Queue<T>> queueSupplier;
    final boolean resetUponSourceTermination;
    volatile PublishSubscriber<T> connection;
    static final AtomicReferenceFieldUpdater<FluxPublish, PublishSubscriber> CONNECTION;
    
    FluxPublish(final Flux<? extends T> source, final int prefetch, final Supplier<? extends Queue<T>> queueSupplier, final boolean resetUponSourceTermination) {
        if (prefetch <= 0) {
            throw new IllegalArgumentException("bufferSize > 0 required but it was " + prefetch);
        }
        this.source = Objects.requireNonNull(source, "source");
        this.prefetch = prefetch;
        this.queueSupplier = Objects.requireNonNull(queueSupplier, "queueSupplier");
        this.resetUponSourceTermination = resetUponSourceTermination;
    }
    
    @Override
    public void connect(final Consumer<? super Disposable> cancelSupport) {
        PublishSubscriber<T> s;
        while (true) {
            s = this.connection;
            if (s != null && !s.isTerminated()) {
                break;
            }
            final PublishSubscriber<T> u = new PublishSubscriber<T>(this.prefetch, this);
            if (!FluxPublish.CONNECTION.compareAndSet(this, s, u)) {
                continue;
            }
            s = u;
            break;
        }
        final boolean doConnect = s.tryConnect();
        cancelSupport.accept(s);
        if (doConnect) {
            this.source.subscribe(s);
        }
    }
    
    @Override
    public void subscribe(final CoreSubscriber<? super T> actual) {
        final PublishInner<T> inner = new PublishInner<T>(actual);
        actual.onSubscribe(inner);
        while (!inner.isCancelled()) {
            PublishSubscriber<T> c = this.connection;
            if (c == null || (this.resetUponSourceTermination && c.isTerminated())) {
                final PublishSubscriber<T> u = new PublishSubscriber<T>(this.prefetch, this);
                if (!FluxPublish.CONNECTION.compareAndSet(this, c, u)) {
                    continue;
                }
                c = u;
            }
            if (c.add(inner)) {
                if (inner.isCancelled()) {
                    c.remove(inner);
                }
                else {
                    inner.parent = c;
                }
                c.drainFromInner();
            }
            else {
                if (this.resetUponSourceTermination) {
                    continue;
                }
                if (c.error != null) {
                    inner.actual.onError(c.error);
                }
                else {
                    inner.actual.onComplete();
                }
            }
        }
    }
    
    @Override
    public int getPrefetch() {
        return this.prefetch;
    }
    
    @Nullable
    @Override
    public Object scanUnsafe(final Attr key) {
        if (key == Attr.PREFETCH) {
            return this.getPrefetch();
        }
        if (key == Attr.PARENT) {
            return this.source;
        }
        if (key == Attr.RUN_STYLE) {
            return Attr.RunStyle.SYNC;
        }
        if (key == InternalProducerAttr.INSTANCE) {
            return true;
        }
        return null;
    }
    
    static {
        CONNECTION = AtomicReferenceFieldUpdater.newUpdater(FluxPublish.class, PublishSubscriber.class, "connection");
    }
    
    static final class PublishSubscriber<T> implements InnerConsumer<T>, Disposable
    {
        final int prefetch;
        final FluxPublish<T> parent;
        Subscription s;
        volatile PubSubInner<T>[] subscribers;
        static final AtomicReferenceFieldUpdater<PublishSubscriber, PubSubInner[]> SUBSCRIBERS;
        volatile long state;
        static final AtomicLongFieldUpdater<PublishSubscriber> STATE;
        static final PubSubInner[] INIT;
        static final PubSubInner[] CANCELLED;
        static final PubSubInner[] TERMINATED;
        Queue<T> queue;
        int sourceMode;
        boolean done;
        volatile Throwable error;
        static final AtomicReferenceFieldUpdater<PublishSubscriber, Throwable> ERROR;
        static final long FINALIZED_FLAG = Long.MIN_VALUE;
        static final long CANCELLED_FLAG = 2305843009213693952L;
        static final long TERMINATED_FLAG = 4611686018427387904L;
        static final long SUBSCRIPTION_SET_FLAG = 576460752303423488L;
        static final long CONNECTED_FLAG = 288230376151711744L;
        static final long WORK_IN_PROGRESS_MASK = 4294967295L;
        
        PublishSubscriber(final int prefetch, final FluxPublish<T> parent) {
            this.prefetch = prefetch;
            this.parent = parent;
            PublishSubscriber.SUBSCRIBERS.lazySet(this, PublishSubscriber.INIT);
        }
        
        boolean isTerminated() {
            return this.subscribers == PublishSubscriber.TERMINATED;
        }
        
        @Override
        public void onSubscribe(final Subscription s) {
            if (Operators.validate(this.s, s)) {
                this.s = s;
                if (s instanceof Fuseable.QueueSubscription) {
                    final Fuseable.QueueSubscription<T> f = (Fuseable.QueueSubscription<T>)s;
                    final int m = f.requestFusion(7);
                    if (m == 1) {
                        this.sourceMode = m;
                        this.queue = f;
                        final long previousState = markSubscriptionSetAndAddWork(this);
                        if (isCancelled(previousState)) {
                            s.cancel();
                            return;
                        }
                        if (hasWorkInProgress(previousState)) {
                            return;
                        }
                        this.drain(previousState | 0x800000000000000L | 0x1L);
                        return;
                    }
                    else if (m == 2) {
                        this.sourceMode = m;
                        this.queue = f;
                        final long previousState = markSubscriptionSet(this);
                        if (isCancelled(previousState)) {
                            s.cancel();
                        }
                        else {
                            s.request(Operators.unboundedOrPrefetch(this.prefetch));
                        }
                        return;
                    }
                }
                this.queue = (Queue)this.parent.queueSupplier.get();
                final long previousState2 = markSubscriptionSet(this);
                if (isCancelled(previousState2)) {
                    s.cancel();
                }
                else {
                    s.request(Operators.unboundedOrPrefetch(this.prefetch));
                }
            }
        }
        
        @Override
        public void onNext(@Nullable final T t) {
            if (this.done) {
                if (t != null) {
                    Operators.onNextDropped(t, this.currentContext());
                }
                return;
            }
            final boolean isAsyncMode = this.sourceMode == 2;
            if (!isAsyncMode && !this.queue.offer(t)) {
                final Throwable ex = Operators.onOperatorError(this.s, Exceptions.failWithOverflow("Queue is full: Reactive Streams source doesn't respect backpressure"), t, this.currentContext());
                if (!Exceptions.addThrowable(PublishSubscriber.ERROR, this, ex)) {
                    Operators.onErrorDroppedMulticast(ex, this.subscribers);
                    return;
                }
                this.done = true;
            }
            final long previousState = addWork(this);
            if (isFinalized(previousState)) {
                this.clear();
                return;
            }
            if (isTerminated(previousState) || isCancelled(previousState)) {
                return;
            }
            if (hasWorkInProgress(previousState)) {
                return;
            }
            this.drain(previousState + 1L);
        }
        
        @Override
        public void onError(final Throwable t) {
            if (this.done) {
                Operators.onErrorDroppedMulticast(t, this.subscribers);
                return;
            }
            if (!Exceptions.addThrowable(PublishSubscriber.ERROR, this, t)) {
                Operators.onErrorDroppedMulticast(t, this.subscribers);
                return;
            }
            this.done = true;
            final long previousState = markTerminated(this);
            if (isTerminated(previousState) || isCancelled(previousState)) {
                return;
            }
            if (hasWorkInProgress(previousState)) {
                return;
            }
            this.drain((previousState | 0x4000000000000000L) + 1L);
        }
        
        @Override
        public void onComplete() {
            if (this.done) {
                return;
            }
            this.done = true;
            final long previousState = markTerminated(this);
            if (isTerminated(previousState) || isCancelled(previousState)) {
                return;
            }
            if (hasWorkInProgress(previousState)) {
                return;
            }
            this.drain((previousState | 0x4000000000000000L) + 1L);
        }
        
        @Override
        public void dispose() {
            if (PublishSubscriber.SUBSCRIBERS.get(this) == PublishSubscriber.TERMINATED) {
                return;
            }
            if (FluxPublish.CONNECTION.compareAndSet(this.parent, this, null)) {
                final long previousState = markCancelled(this);
                if (isTerminated(previousState) || isCancelled(previousState)) {
                    return;
                }
                if (hasWorkInProgress(previousState)) {
                    return;
                }
                this.disconnectAction(previousState);
            }
        }
        
        void clear() {
            if (this.sourceMode == 0) {
                T t;
                while ((t = this.queue.poll()) != null) {
                    Operators.onDiscard(t, this.currentContext());
                }
            }
            else {
                this.queue.clear();
            }
        }
        
        void disconnectAction(final long previousState) {
            if (isSubscriptionSet(previousState)) {
                this.s.cancel();
                this.clear();
            }
            final PubSubInner<T>[] inners = PublishSubscriber.SUBSCRIBERS.getAndSet(this, PublishSubscriber.CANCELLED);
            if (inners.length > 0) {
                final CancellationException ex = new CancellationException("Disconnected");
                for (final PubSubInner<T> inner : inners) {
                    inner.actual.onError(ex);
                }
            }
        }
        
        boolean add(final PublishInner<T> inner) {
            while (true) {
                final PubSubInner<T>[] a = this.subscribers;
                if (a == PublishSubscriber.TERMINATED) {
                    return false;
                }
                final int n = a.length;
                final PubSubInner<?>[] b = new PubSubInner[n + 1];
                System.arraycopy(a, 0, b, 0, n);
                b[n] = inner;
                if (PublishSubscriber.SUBSCRIBERS.compareAndSet(this, a, b)) {
                    return true;
                }
            }
        }
        
        public void remove(final PubSubInner<T> inner) {
            while (true) {
                final PubSubInner<T>[] a = this.subscribers;
                if (a == PublishSubscriber.TERMINATED || a == PublishSubscriber.CANCELLED) {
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
                PubSubInner<?>[] b;
                if (n == 1) {
                    b = PublishSubscriber.CANCELLED;
                }
                else {
                    b = new PubSubInner[n - 1];
                    System.arraycopy(a, 0, b, 0, j);
                    System.arraycopy(a, j + 1, b, j, n - j - 1);
                }
                if (PublishSubscriber.SUBSCRIBERS.compareAndSet(this, a, b)) {
                    return;
                }
            }
        }
        
        PubSubInner<T>[] terminate() {
            return PublishSubscriber.SUBSCRIBERS.getAndSet(this, PublishSubscriber.TERMINATED);
        }
        
        boolean tryConnect() {
            final long previousState = markConnected(this);
            return !isConnected(previousState);
        }
        
        final void drainFromInner() {
            final long previousState = addWorkIfSubscribed(this);
            if (!isSubscriptionSet(previousState)) {
                return;
            }
            if (hasWorkInProgress(previousState)) {
                return;
            }
            this.drain(previousState + 1L);
        }
        
        final void drain(long expectedState) {
            while (true) {
                boolean d = this.done;
                final Queue<T> q = this.queue;
                final int mode = this.sourceMode;
                boolean empty = q == null || q.isEmpty();
                if (this.checkTerminated(d, empty, null)) {
                    return;
                }
                final PubSubInner<T>[] a = this.subscribers;
                if (a != PublishSubscriber.CANCELLED && !empty) {
                    long maxRequested = Long.MAX_VALUE;
                    final int len = a.length;
                    int cancel = 0;
                    for (final PubSubInner<T> inner : a) {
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
                            Exceptions.addThrowable(PublishSubscriber.ERROR, this, Operators.onOperatorError(this.s, ex, this.currentContext()));
                            d = true;
                            v = null;
                        }
                        if (this.checkTerminated(d, v == null, v)) {
                            return;
                        }
                        if (mode != 1) {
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
                                Exceptions.addThrowable(PublishSubscriber.ERROR, this, Operators.onOperatorError(this.s, ex2, this.currentContext()));
                                d = true;
                                v2 = null;
                            }
                            empty = (v2 == null);
                            if (this.checkTerminated(d, empty, v2)) {
                                return;
                            }
                            if (empty) {
                                if (mode == 1) {
                                    this.checkTerminated(this.done = true, true, null);
                                    break;
                                }
                                break;
                            }
                            else {
                                for (final PubSubInner<T> inner2 : a) {
                                    inner2.actual.onNext(v2);
                                    if (Operators.producedCancellable(PubSubInner.REQUESTED, inner2, 1L) == Long.MIN_VALUE) {
                                        cancel = Integer.MIN_VALUE;
                                    }
                                }
                                ++e;
                            }
                        }
                        if (e != 0 && mode != 1) {
                            this.s.request(e);
                        }
                        if (maxRequested != 0L && !empty) {
                            continue;
                        }
                    }
                }
                else if (q != null && mode == 1) {
                    this.done = true;
                    if (this.checkTerminated(true, empty, null)) {
                        return;
                    }
                }
                expectedState = markWorkDone(this, expectedState);
                if (isCancelled(expectedState)) {
                    clearAndFinalize(this);
                    return;
                }
                if (!hasWorkInProgress(expectedState)) {
                    return;
                }
            }
        }
        
        boolean checkTerminated(final boolean d, final boolean empty, @Nullable final T t) {
            final long state = this.state;
            if (isCancelled(state)) {
                Operators.onDiscard(t, this.currentContext());
                this.disconnectAction(state);
                return true;
            }
            if (d) {
                Throwable e = this.error;
                if (e != null && e != Exceptions.TERMINATED) {
                    if (this.parent.resetUponSourceTermination) {
                        FluxPublish.CONNECTION.compareAndSet(this.parent, this, null);
                        e = Exceptions.terminate(PublishSubscriber.ERROR, this);
                    }
                    this.queue.clear();
                    for (final PubSubInner<T> inner : this.terminate()) {
                        inner.actual.onError(e);
                    }
                    return true;
                }
                if (empty) {
                    if (this.parent.resetUponSourceTermination) {
                        FluxPublish.CONNECTION.compareAndSet(this.parent, this, null);
                    }
                    for (final PubSubInner<T> inner : this.terminate()) {
                        inner.actual.onComplete();
                    }
                    return true;
                }
            }
            return false;
        }
        
        @Override
        public Stream<? extends Scannable> inners() {
            return Stream.of((Scannable[])this.subscribers);
        }
        
        @Override
        public Context currentContext() {
            return Operators.multiSubscribersContext(this.subscribers);
        }
        
        @Nullable
        @Override
        public Object scanUnsafe(final Attr key) {
            if (key == Attr.PARENT) {
                return this.s;
            }
            if (key == Attr.PREFETCH) {
                return this.prefetch;
            }
            if (key == Attr.ERROR) {
                return this.error;
            }
            if (key == Attr.BUFFERED) {
                return (this.queue != null) ? this.queue.size() : 0;
            }
            if (key == Attr.TERMINATED) {
                return this.isTerminated();
            }
            if (key == Attr.CANCELLED) {
                return this.s == Operators.cancelledSubscription();
            }
            if (key == Attr.RUN_STYLE) {
                return Attr.RunStyle.SYNC;
            }
            return null;
        }
        
        @Override
        public boolean isDisposed() {
            final long state = this.state;
            return isTerminated(state) || isCancelled(state);
        }
        
        static void clearAndFinalize(final PublishSubscriber<?> instance) {
            while (true) {
                final long state = instance.state;
                if (isFinalized(state)) {
                    instance.clear();
                    return;
                }
                if (isSubscriptionSet(state)) {
                    instance.clear();
                }
                if (PublishSubscriber.STATE.compareAndSet(instance, state, (state & 0xFFFFFFFF00000000L) | Long.MIN_VALUE)) {
                    return;
                }
            }
        }
        
        static long addWork(final PublishSubscriber<?> instance) {
            long state;
            do {
                state = instance.state;
            } while (!PublishSubscriber.STATE.compareAndSet(instance, state, addWork(state)));
            return state;
        }
        
        static long addWorkIfSubscribed(final PublishSubscriber<?> instance) {
            while (true) {
                final long state = instance.state;
                if (!isSubscriptionSet(state)) {
                    return state;
                }
                if (PublishSubscriber.STATE.compareAndSet(instance, state, addWork(state))) {
                    return state;
                }
            }
        }
        
        static long addWork(final long state) {
            if ((state & 0xFFFFFFFFL) == 0xFFFFFFFFL) {
                return (state & 0xFFFFFFFF00000000L) | 0x1L;
            }
            return state + 1L;
        }
        
        static long markTerminated(final PublishSubscriber<?> instance) {
            while (true) {
                final long state = instance.state;
                if (isCancelled(state) || isTerminated(state)) {
                    return state;
                }
                final long nextState = addWork(state);
                if (PublishSubscriber.STATE.compareAndSet(instance, state, nextState | 0x4000000000000000L)) {
                    return state;
                }
            }
        }
        
        static long markConnected(final PublishSubscriber<?> instance) {
            while (true) {
                final long state = instance.state;
                if (isConnected(state)) {
                    return state;
                }
                if (PublishSubscriber.STATE.compareAndSet(instance, state, state | 0x400000000000000L)) {
                    return state;
                }
            }
        }
        
        static long markSubscriptionSet(final PublishSubscriber<?> instance) {
            while (true) {
                final long state = instance.state;
                if (isCancelled(state)) {
                    return state;
                }
                if (PublishSubscriber.STATE.compareAndSet(instance, state, state | 0x800000000000000L)) {
                    return state;
                }
            }
        }
        
        static long markSubscriptionSetAndAddWork(final PublishSubscriber<?> instance) {
            while (true) {
                final long state = instance.state;
                if (isCancelled(state)) {
                    return state;
                }
                final long nextState = addWork(state);
                if (PublishSubscriber.STATE.compareAndSet(instance, state, nextState | 0x800000000000000L)) {
                    return state;
                }
            }
        }
        
        static long markCancelled(final PublishSubscriber<?> instance) {
            while (true) {
                final long state = instance.state;
                if (isCancelled(state)) {
                    return state;
                }
                final long nextState = addWork(state);
                if (PublishSubscriber.STATE.compareAndSet(instance, state, nextState | 0x2000000000000000L)) {
                    return state;
                }
            }
        }
        
        static long markWorkDone(final PublishSubscriber<?> instance, final long expectedState) {
            while (true) {
                final long state = instance.state;
                if (expectedState != state) {
                    return state;
                }
                final long nextState = state & 0xFFFFFFFF00000000L;
                if (PublishSubscriber.STATE.compareAndSet(instance, state, nextState)) {
                    return nextState;
                }
            }
        }
        
        static boolean isConnected(final long state) {
            return (state & 0x400000000000000L) == 0x400000000000000L;
        }
        
        static boolean isFinalized(final long state) {
            return (state & Long.MIN_VALUE) == Long.MIN_VALUE;
        }
        
        static boolean isCancelled(final long state) {
            return (state & 0x2000000000000000L) == 0x2000000000000000L;
        }
        
        static boolean isTerminated(final long state) {
            return (state & 0x4000000000000000L) == 0x4000000000000000L;
        }
        
        static boolean isSubscriptionSet(final long state) {
            return (state & 0x800000000000000L) == 0x800000000000000L;
        }
        
        static boolean hasWorkInProgress(final long state) {
            return (state & 0xFFFFFFFFL) > 0L;
        }
        
        static {
            SUBSCRIBERS = AtomicReferenceFieldUpdater.newUpdater(PublishSubscriber.class, (Class<PubSubInner[]>)PubSubInner[].class, "subscribers");
            STATE = AtomicLongFieldUpdater.newUpdater(PublishSubscriber.class, "state");
            INIT = new PublishInner[0];
            CANCELLED = new PublishInner[0];
            TERMINATED = new PublishInner[0];
            ERROR = AtomicReferenceFieldUpdater.newUpdater(PublishSubscriber.class, Throwable.class, "error");
        }
    }
    
    abstract static class PubSubInner<T> implements InnerProducer<T>
    {
        final CoreSubscriber<? super T> actual;
        volatile long requested;
        static final AtomicLongFieldUpdater<PubSubInner> REQUESTED;
        
        PubSubInner(final CoreSubscriber<? super T> actual) {
            this.actual = actual;
        }
        
        @Override
        public final void request(final long n) {
            if (Operators.validate(n)) {
                Operators.addCapCancellable(PubSubInner.REQUESTED, this, n);
                this.drainParent();
            }
        }
        
        @Override
        public final void cancel() {
            long r = this.requested;
            if (r != Long.MIN_VALUE) {
                r = PubSubInner.REQUESTED.getAndSet(this, Long.MIN_VALUE);
                if (r != Long.MIN_VALUE) {
                    this.removeAndDrainParent();
                }
            }
        }
        
        final boolean isCancelled() {
            return this.requested == Long.MIN_VALUE;
        }
        
        @Override
        public final CoreSubscriber<? super T> actual() {
            return this.actual;
        }
        
        @Nullable
        @Override
        public Object scanUnsafe(final Attr key) {
            if (key == Attr.CANCELLED) {
                return this.isCancelled();
            }
            if (key == Attr.REQUESTED_FROM_DOWNSTREAM) {
                return this.isCancelled() ? 0L : this.requested;
            }
            if (key == Attr.RUN_STYLE) {
                return Attr.RunStyle.SYNC;
            }
            return super.scanUnsafe(key);
        }
        
        abstract void drainParent();
        
        abstract void removeAndDrainParent();
        
        static {
            REQUESTED = AtomicLongFieldUpdater.newUpdater(PubSubInner.class, "requested");
        }
    }
    
    static final class PublishInner<T> extends PubSubInner<T>
    {
        PublishSubscriber<T> parent;
        
        PublishInner(final CoreSubscriber<? super T> actual) {
            super(actual);
        }
        
        @Override
        void drainParent() {
            final PublishSubscriber<T> p = this.parent;
            if (p != null) {
                p.drainFromInner();
            }
        }
        
        @Override
        void removeAndDrainParent() {
            final PublishSubscriber<T> p = this.parent;
            if (p != null) {
                p.remove(this);
                p.drainFromInner();
            }
        }
        
        @Nullable
        @Override
        public Object scanUnsafe(final Attr key) {
            if (key == Attr.PARENT) {
                return this.parent;
            }
            if (key == Attr.TERMINATED) {
                return this.parent != null && this.parent.isTerminated();
            }
            if (key == Attr.RUN_STYLE) {
                return Attr.RunStyle.SYNC;
            }
            return super.scanUnsafe(key);
        }
    }
}
