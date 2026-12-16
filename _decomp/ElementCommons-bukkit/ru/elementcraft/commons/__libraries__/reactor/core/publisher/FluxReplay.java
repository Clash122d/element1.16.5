// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.reactor.core.publisher;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.stream.Stream;
import ru.elementcraft.commons.__libraries__.reactor.util.context.Context;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.TimeUnit;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscription;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscriber;
import ru.elementcraft.commons.__libraries__.reactor.core.CoreSubscriber;
import ru.elementcraft.commons.__libraries__.reactor.core.Disposable;
import java.util.function.Consumer;
import ru.elementcraft.commons.__libraries__.reactor.util.concurrent.Queues;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.reactor.util.annotation.Nullable;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import ru.elementcraft.commons.__libraries__.reactor.core.scheduler.Scheduler;
import ru.elementcraft.commons.__libraries__.reactor.core.CorePublisher;
import ru.elementcraft.commons.__libraries__.reactor.core.Fuseable;
import ru.elementcraft.commons.__libraries__.reactor.core.Scannable;

final class FluxReplay<T> extends ConnectableFlux<T> implements Scannable, Fuseable, OptimizableOperator<T, T>
{
    final CorePublisher<T> source;
    final int history;
    final long ttl;
    final Scheduler scheduler;
    volatile ReplaySubscriber<T> connection;
    static final AtomicReferenceFieldUpdater<FluxReplay, ReplaySubscriber> CONNECTION;
    @Nullable
    final OptimizableOperator<?, T> optimizableOperator;
    
    FluxReplay(final CorePublisher<T> source, final int history, final long ttl, @Nullable final Scheduler scheduler) {
        this.source = Objects.requireNonNull(source, "source");
        if (source instanceof OptimizableOperator) {
            final OptimizableOperator<?, T> optimSource = (OptimizableOperator)source;
            this.optimizableOperator = optimSource;
        }
        else {
            this.optimizableOperator = null;
        }
        if (history <= 0) {
            throw new IllegalArgumentException("History cannot be zero or negative : " + history);
        }
        this.history = history;
        if (scheduler != null && ttl < 0L) {
            throw new IllegalArgumentException("TTL cannot be negative : " + ttl);
        }
        this.ttl = ttl;
        this.scheduler = scheduler;
    }
    
    @Override
    public int getPrefetch() {
        return this.history;
    }
    
    ReplaySubscriber<T> newState() {
        if (this.scheduler != null) {
            return new ReplaySubscriber<T>(new SizeAndTimeBoundReplayBuffer<T>(this.history, this.ttl, this.scheduler), this, this.history);
        }
        if (this.history != Integer.MAX_VALUE) {
            return new ReplaySubscriber<T>(new SizeBoundReplayBuffer<T>(this.history), this, this.history);
        }
        return new ReplaySubscriber<T>(new UnboundedReplayBuffer<T>(Queues.SMALL_BUFFER_SIZE), this, Queues.SMALL_BUFFER_SIZE);
    }
    
    @Override
    public void connect(final Consumer<? super Disposable> cancelSupport) {
        ReplaySubscriber<T> s;
        while (true) {
            s = this.connection;
            if (s != null) {
                break;
            }
            final ReplaySubscriber<T> u = this.newState();
            if (!FluxReplay.CONNECTION.compareAndSet(this, null, u)) {
                continue;
            }
            s = u;
            break;
        }
        final boolean doConnect = s.tryConnect();
        cancelSupport.accept(s);
        if (doConnect) {
            try {
                this.source.subscribe(s);
            }
            catch (final Throwable e) {
                Operators.reportThrowInSubscribe(s, e);
            }
        }
    }
    
    @Override
    public void subscribe(final CoreSubscriber<? super T> actual) {
        try {
            final CoreSubscriber nextSubscriber = this.subscribeOrReturn(actual);
            if (nextSubscriber == null) {
                return;
            }
            this.source.subscribe(nextSubscriber);
        }
        catch (final Throwable e) {
            Operators.error(actual, Operators.onOperatorError(e, actual.currentContext()));
        }
    }
    
    @Override
    public final CoreSubscriber<? super T> subscribeOrReturn(final CoreSubscriber<? super T> actual) throws Throwable {
        ReplaySubscriber<T> c;
        boolean expired;
        while (true) {
            c = this.connection;
            expired = (this.scheduler != null && c != null && c.buffer.isExpired());
            if (c != null && !expired) {
                break;
            }
            final ReplaySubscriber<T> u = this.newState();
            if (!FluxReplay.CONNECTION.compareAndSet(this, c, u)) {
                continue;
            }
            c = u;
            break;
        }
        final ReplayInner<T> inner = new ReplayInner<T>(actual, c);
        actual.onSubscribe(inner);
        c.add(inner);
        if (inner.isCancelled()) {
            c.remove(inner);
            return null;
        }
        c.buffer.replay(inner);
        if (expired) {
            return c;
        }
        return null;
    }
    
    @Override
    public final CorePublisher<? extends T> source() {
        return (CorePublisher<? extends T>)this.source;
    }
    
    @Override
    public final OptimizableOperator<?, ? extends T> nextOptimizableSource() {
        return (OptimizableOperator<?, ? extends T>)this.optimizableOperator;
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
        if (key == Attr.RUN_ON) {
            return this.scheduler;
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
        CONNECTION = AtomicReferenceFieldUpdater.newUpdater(FluxReplay.class, ReplaySubscriber.class, "connection");
    }
    
    static final class SizeAndTimeBoundReplayBuffer<T> implements ReplayBuffer<T>
    {
        final int limit;
        final int indexUpdateLimit;
        final long maxAge;
        final Scheduler scheduler;
        int size;
        volatile TimedNode<T> head;
        TimedNode<T> tail;
        Throwable error;
        static final long NOT_DONE = Long.MIN_VALUE;
        volatile long done;
        
        SizeAndTimeBoundReplayBuffer(final int limit, final long maxAge, final Scheduler scheduler) {
            this.done = Long.MIN_VALUE;
            this.limit = limit;
            this.indexUpdateLimit = Operators.unboundedOrLimit(limit);
            this.maxAge = maxAge;
            this.scheduler = scheduler;
            final TimedNode<T> h = new TimedNode<T>(-1, null, 0L);
            this.tail = h;
            this.head = h;
        }
        
        @Override
        public boolean isExpired() {
            final long done = this.done;
            return done != Long.MIN_VALUE && this.scheduler.now(TimeUnit.NANOSECONDS) - this.maxAge > done;
        }
        
        void replayNormal(final ReplaySubscription<T> rs) {
            int missed = 1;
            final Subscriber<? super T> a = rs.actual();
            while (true) {
                TimedNode<T> node = (TimedNode<T>)rs.node();
                if (node == null) {
                    node = this.head;
                    if (this.done == Long.MIN_VALUE) {
                        final long limit = this.scheduler.now(TimeUnit.NANOSECONDS) - this.maxAge;
                        for (TimedNode<T> next = node; next != null; next = (TimedNode)node.get()) {
                            final long ts = next.time;
                            if (ts > limit) {
                                break;
                            }
                            node = next;
                        }
                    }
                }
                final long r = rs.requested();
                long e = 0L;
                while (e != r) {
                    if (rs.isCancelled()) {
                        rs.node(null);
                        return;
                    }
                    final boolean d = this.done != Long.MIN_VALUE;
                    final TimedNode<T> next2 = (TimedNode<T>)node.get();
                    final boolean empty = next2 == null;
                    if (d && empty) {
                        rs.node(null);
                        final Throwable ex = this.error;
                        if (ex != null) {
                            a.onError(ex);
                        }
                        else {
                            a.onComplete();
                        }
                        return;
                    }
                    if (empty) {
                        break;
                    }
                    a.onNext(next2.value);
                    ++e;
                    node = next2;
                    if ((next2.index + 1) % this.indexUpdateLimit != 0) {
                        continue;
                    }
                    rs.requestMore(next2.index + 1);
                }
                if (e == r) {
                    if (rs.isCancelled()) {
                        rs.node(null);
                        return;
                    }
                    final boolean d = this.done != Long.MIN_VALUE;
                    final boolean empty2 = node.get() == null;
                    if (d && empty2) {
                        rs.node(null);
                        final Throwable ex2 = this.error;
                        if (ex2 != null) {
                            a.onError(ex2);
                        }
                        else {
                            a.onComplete();
                        }
                        return;
                    }
                }
                if (e != 0L && r != Long.MAX_VALUE) {
                    rs.produced(e);
                }
                rs.node(node);
                missed = rs.leave(missed);
                if (missed == 0) {
                    return;
                }
            }
        }
        
        void replayFused(final ReplaySubscription<T> rs) {
            int missed = 1;
            final Subscriber<? super T> a = rs.actual();
            while (!rs.isCancelled()) {
                final boolean d = this.done != Long.MIN_VALUE;
                a.onNext(null);
                if (d) {
                    final Throwable ex = this.error;
                    if (ex != null) {
                        a.onError(ex);
                    }
                    else {
                        a.onComplete();
                    }
                    return;
                }
                missed = rs.leave(missed);
                if (missed == 0) {
                    return;
                }
            }
            rs.node(null);
        }
        
        @Override
        public void onError(final Throwable ex) {
            this.done = this.scheduler.now(TimeUnit.NANOSECONDS);
            this.error = ex;
        }
        
        @Nullable
        @Override
        public Throwable getError() {
            return this.error;
        }
        
        @Override
        public void onComplete() {
            this.done = this.scheduler.now(TimeUnit.NANOSECONDS);
        }
        
        @Override
        public boolean isDone() {
            return this.done != Long.MIN_VALUE;
        }
        
        TimedNode<T> latestHead(final ReplaySubscription<T> rs) {
            final long now = this.scheduler.now(TimeUnit.NANOSECONDS) - this.maxAge;
            TimedNode<T> h = (TimedNode<T>)rs.node();
            if (h == null) {
                h = this.head;
            }
            TimedNode<T> n;
            while ((n = (TimedNode)h.get()) != null && n.time <= now) {
                h = n;
            }
            return h;
        }
        
        @Nullable
        @Override
        public T poll(final ReplaySubscription<T> rs) {
            TimedNode<T> node = this.latestHead(rs);
            final long now = this.scheduler.now(TimeUnit.NANOSECONDS) - this.maxAge;
            TimedNode<T> next;
            while ((next = (TimedNode)node.get()) != null) {
                if (next.time > now) {
                    node = next;
                    break;
                }
                node = next;
            }
            if (next == null) {
                if (node.index != -1 && (node.index + 1) % this.indexUpdateLimit == 0) {
                    rs.requestMore(node.index + 1);
                }
                return null;
            }
            rs.node(next);
            if ((next.index + 1) % this.indexUpdateLimit == 0) {
                rs.requestMore(next.index + 1);
            }
            return node.value;
        }
        
        @Override
        public void clear(final ReplaySubscription<T> rs) {
            rs.node(null);
        }
        
        @Override
        public boolean isEmpty(final ReplaySubscription<T> rs) {
            final TimedNode<T> node = this.latestHead(rs);
            return node.get() == null;
        }
        
        @Override
        public int size(final ReplaySubscription<T> rs) {
            TimedNode<T> node;
            int count;
            TimedNode<T> next;
            for (node = this.latestHead(rs), count = 0; (next = (TimedNode)node.get()) != null && count != Integer.MAX_VALUE; ++count, node = next) {}
            return count;
        }
        
        @Override
        public int size() {
            TimedNode<T> node;
            int count;
            TimedNode<T> next;
            for (node = this.head, count = 0; (next = (TimedNode)node.get()) != null && count != Integer.MAX_VALUE; ++count, node = next) {}
            return count;
        }
        
        @Override
        public int capacity() {
            return this.limit;
        }
        
        @Override
        public void add(final T value) {
            final TimedNode<T> tail = this.tail;
            final TimedNode<T> valueNode = new TimedNode<T>(tail.index + 1, value, this.scheduler.now(TimeUnit.NANOSECONDS));
            tail.set((TimedNode<T>)valueNode);
            this.tail = valueNode;
            final int s = this.size;
            if (s == this.limit) {
                this.head = (TimedNode)this.head.get();
            }
            else {
                this.size = s + 1;
            }
            final long limit = this.scheduler.now(TimeUnit.NANOSECONDS) - this.maxAge;
            if (this.maxAge == 0L) {
                this.head = valueNode;
                return;
            }
            TimedNode<T> h = this.head;
            int removed = 0;
            while (true) {
                final TimedNode<T> next = (TimedNode<T>)h.get();
                if (next == null) {
                    break;
                }
                if (next.time > limit || next == valueNode) {
                    if (removed != 0) {
                        this.size -= removed;
                        this.head = h;
                        break;
                    }
                    break;
                }
                else {
                    h = next;
                    ++removed;
                }
            }
        }
        
        @Override
        public void replay(final ReplaySubscription<T> rs) {
            if (!rs.enter()) {
                return;
            }
            if (rs.fusionMode() == 0) {
                this.replayNormal(rs);
            }
            else {
                this.replayFused(rs);
            }
        }
        
        static final class TimedNode<T> extends AtomicReference<TimedNode<T>>
        {
            final int index;
            final T value;
            final long time;
            
            TimedNode(final int index, @Nullable final T value, final long time) {
                this.index = index;
                this.value = value;
                this.time = time;
            }
            
            @Override
            public String toString() {
                return "TimedNode{index=" + this.index + ", value=" + this.value + ", time=" + this.time + '}';
            }
        }
    }
    
    static final class UnboundedReplayBuffer<T> implements ReplayBuffer<T>
    {
        final int batchSize;
        final int indexUpdateLimit;
        volatile int size;
        final Object[] head;
        Object[] tail;
        int tailIndex;
        volatile boolean done;
        Throwable error;
        
        UnboundedReplayBuffer(final int batchSize) {
            this.batchSize = batchSize;
            this.indexUpdateLimit = Operators.unboundedOrLimit(batchSize);
            final Object[] n = new Object[batchSize + 1];
            this.tail = n;
            this.head = n;
        }
        
        @Override
        public boolean isExpired() {
            return false;
        }
        
        @Nullable
        @Override
        public Throwable getError() {
            return this.error;
        }
        
        @Override
        public int capacity() {
            return Integer.MAX_VALUE;
        }
        
        @Override
        public void add(final T value) {
            final int i = this.tailIndex;
            final Object[] a = this.tail;
            if (i == a.length - 1) {
                final Object[] b = new Object[a.length];
                b[0] = value;
                this.tailIndex = 1;
                a[i] = b;
                this.tail = b;
            }
            else {
                a[i] = value;
                this.tailIndex = i + 1;
            }
            ++this.size;
        }
        
        @Override
        public void onError(final Throwable ex) {
            this.error = ex;
            this.done = true;
        }
        
        @Override
        public void onComplete() {
            this.done = true;
        }
        
        void replayNormal(final ReplaySubscription<T> rs) {
            int missed = 1;
            final Subscriber<? super T> a = rs.actual();
            final int n = this.batchSize;
            while (true) {
                final long r = rs.requested();
                long e = 0L;
                Object[] node = (Object[])rs.node();
                if (node == null) {
                    node = this.head;
                }
                int tailIndex = rs.tailIndex();
                int index = rs.index();
                while (e != r) {
                    if (rs.isCancelled()) {
                        rs.node(null);
                        return;
                    }
                    final boolean d = this.done;
                    final boolean empty = index == this.size;
                    if (d && empty) {
                        rs.node(null);
                        final Throwable ex = this.error;
                        if (ex != null) {
                            a.onError(ex);
                        }
                        else {
                            a.onComplete();
                        }
                        return;
                    }
                    if (empty) {
                        break;
                    }
                    if (tailIndex == n) {
                        node = (Object[])node[tailIndex];
                        tailIndex = 0;
                    }
                    final T v = (T)node[tailIndex];
                    a.onNext(v);
                    ++e;
                    ++tailIndex;
                    if (++index % this.indexUpdateLimit != 0) {
                        continue;
                    }
                    rs.requestMore(index);
                }
                if (e == r) {
                    if (rs.isCancelled()) {
                        rs.node(null);
                        return;
                    }
                    final boolean d = this.done;
                    final boolean empty = index == this.size;
                    if (d && empty) {
                        rs.node(null);
                        final Throwable ex = this.error;
                        if (ex != null) {
                            a.onError(ex);
                        }
                        else {
                            a.onComplete();
                        }
                        return;
                    }
                }
                if (e != 0L && r != Long.MAX_VALUE) {
                    rs.produced(e);
                }
                rs.index(index);
                rs.tailIndex(tailIndex);
                rs.node(node);
                missed = rs.leave(missed);
                if (missed == 0) {
                    return;
                }
            }
        }
        
        void replayFused(final ReplaySubscription<T> rs) {
            int missed = 1;
            final Subscriber<? super T> a = rs.actual();
            while (!rs.isCancelled()) {
                final boolean d = this.done;
                a.onNext(null);
                if (d) {
                    final Throwable ex = this.error;
                    if (ex != null) {
                        a.onError(ex);
                    }
                    else {
                        a.onComplete();
                    }
                    return;
                }
                missed = rs.leave(missed);
                if (missed == 0) {
                    return;
                }
            }
            rs.node(null);
        }
        
        @Override
        public void replay(final ReplaySubscription<T> rs) {
            if (!rs.enter()) {
                return;
            }
            if (rs.fusionMode() == 0) {
                this.replayNormal(rs);
            }
            else {
                this.replayFused(rs);
            }
        }
        
        @Override
        public boolean isDone() {
            return this.done;
        }
        
        @Nullable
        @Override
        public T poll(final ReplaySubscription<T> rs) {
            final int index = rs.index();
            if (index == this.size) {
                return null;
            }
            Object[] node = (Object[])rs.node();
            if (node == null) {
                node = this.head;
                rs.node(node);
            }
            int tailIndex = rs.tailIndex();
            if (tailIndex == this.batchSize) {
                node = (Object[])node[tailIndex];
                tailIndex = 0;
                rs.node(node);
            }
            final T v = (T)node[tailIndex];
            rs.tailIndex(tailIndex + 1);
            if ((index + 1) % this.indexUpdateLimit == 0) {
                rs.requestMore(index + 1);
            }
            else {
                rs.index(index + 1);
            }
            return v;
        }
        
        @Override
        public void clear(final ReplaySubscription<T> rs) {
            rs.node(null);
        }
        
        @Override
        public boolean isEmpty(final ReplaySubscription<T> rs) {
            return rs.index() == this.size;
        }
        
        @Override
        public int size(final ReplaySubscription<T> rs) {
            return this.size - rs.index();
        }
        
        @Override
        public int size() {
            return this.size;
        }
    }
    
    static final class SizeBoundReplayBuffer<T> implements ReplayBuffer<T>
    {
        final int limit;
        final int indexUpdateLimit;
        volatile Node<T> head;
        Node<T> tail;
        int size;
        volatile boolean done;
        Throwable error;
        
        SizeBoundReplayBuffer(final int limit) {
            if (limit < 0) {
                throw new IllegalArgumentException("Limit cannot be negative");
            }
            this.limit = limit;
            this.indexUpdateLimit = Operators.unboundedOrLimit(limit);
            final Node<T> n = new Node<T>(-1, null);
            this.tail = n;
            this.head = n;
        }
        
        @Override
        public boolean isExpired() {
            return false;
        }
        
        @Override
        public int capacity() {
            return this.limit;
        }
        
        @Override
        public void add(final T value) {
            final Node<T> tail = this.tail;
            final Node<T> n = new Node<T>(tail.index + 1, value);
            tail.set((Node<T>)n);
            this.tail = n;
            final int s = this.size;
            if (s == this.limit) {
                this.head = (Node)this.head.get();
            }
            else {
                this.size = s + 1;
            }
        }
        
        @Override
        public void onError(final Throwable ex) {
            this.error = ex;
            this.done = true;
        }
        
        @Override
        public void onComplete() {
            this.done = true;
        }
        
        void replayNormal(final ReplaySubscription<T> rs) {
            final Subscriber<? super T> a = rs.actual();
            int missed = 1;
            while (true) {
                final long r = rs.requested();
                long e = 0L;
                Node<T> node = (Node<T>)rs.node();
                if (node == null) {
                    node = this.head;
                }
                while (e != r) {
                    if (rs.isCancelled()) {
                        rs.node(null);
                        return;
                    }
                    final boolean d = this.done;
                    final Node<T> next = (Node<T>)node.get();
                    final boolean empty = next == null;
                    if (d && empty) {
                        rs.node(null);
                        final Throwable ex = this.error;
                        if (ex != null) {
                            a.onError(ex);
                        }
                        else {
                            a.onComplete();
                        }
                        return;
                    }
                    if (empty) {
                        break;
                    }
                    a.onNext(next.value);
                    ++e;
                    node = next;
                    if ((next.index + 1) % this.indexUpdateLimit != 0) {
                        continue;
                    }
                    rs.requestMore(next.index + 1);
                }
                if (e == r) {
                    if (rs.isCancelled()) {
                        rs.node(null);
                        return;
                    }
                    final boolean d = this.done;
                    final boolean empty2 = node.get() == null;
                    if (d && empty2) {
                        rs.node(null);
                        final Throwable ex2 = this.error;
                        if (ex2 != null) {
                            a.onError(ex2);
                        }
                        else {
                            a.onComplete();
                        }
                        return;
                    }
                }
                if (e != 0L && r != Long.MAX_VALUE) {
                    rs.produced(e);
                }
                rs.node(node);
                missed = rs.leave(missed);
                if (missed == 0) {
                    return;
                }
            }
        }
        
        void replayFused(final ReplaySubscription<T> rs) {
            int missed = 1;
            final Subscriber<? super T> a = rs.actual();
            while (!rs.isCancelled()) {
                final boolean d = this.done;
                a.onNext(null);
                if (d) {
                    final Throwable ex = this.error;
                    if (ex != null) {
                        a.onError(ex);
                    }
                    else {
                        a.onComplete();
                    }
                    return;
                }
                missed = rs.leave(missed);
                if (missed == 0) {
                    return;
                }
            }
            rs.node(null);
        }
        
        @Override
        public void replay(final ReplaySubscription<T> rs) {
            if (!rs.enter()) {
                return;
            }
            if (rs.fusionMode() == 0) {
                this.replayNormal(rs);
            }
            else {
                this.replayFused(rs);
            }
        }
        
        @Nullable
        @Override
        public Throwable getError() {
            return this.error;
        }
        
        @Override
        public boolean isDone() {
            return this.done;
        }
        
        @Nullable
        @Override
        public T poll(final ReplaySubscription<T> rs) {
            Node<T> node = (Node<T>)rs.node();
            if (node == null) {
                node = this.head;
                rs.node(node);
            }
            final Node<T> next = (Node<T>)node.get();
            if (next == null) {
                return null;
            }
            rs.node(next);
            if ((next.index + 1) % this.indexUpdateLimit == 0) {
                rs.requestMore(next.index + 1);
            }
            return next.value;
        }
        
        @Override
        public void clear(final ReplaySubscription<T> rs) {
            rs.node(null);
        }
        
        @Override
        public boolean isEmpty(final ReplaySubscription<T> rs) {
            Node<T> node = (Node<T>)rs.node();
            if (node == null) {
                node = this.head;
                rs.node(node);
            }
            return node.get() == null;
        }
        
        @Override
        public int size(final ReplaySubscription<T> rs) {
            Node<T> node = (Node<T>)rs.node();
            if (node == null) {
                node = this.head;
            }
            int count;
            Node<T> next;
            for (count = 0; (next = (Node)node.get()) != null && count != Integer.MAX_VALUE; ++count, node = next) {}
            return count;
        }
        
        @Override
        public int size() {
            Node<T> node;
            int count;
            Node<T> next;
            for (node = this.head, count = 0; (next = (Node)node.get()) != null && count != Integer.MAX_VALUE; ++count, node = next) {}
            return count;
        }
        
        static final class Node<T> extends AtomicReference<Node<T>>
        {
            private static final long serialVersionUID = 3713592843205853725L;
            final int index;
            final T value;
            
            Node(final int index, @Nullable final T value) {
                this.index = index;
                this.value = value;
            }
            
            @Override
            public String toString() {
                return "Node(" + this.value + ")";
            }
        }
    }
    
    static final class ReplaySubscriber<T> implements InnerConsumer<T>, Disposable
    {
        final FluxReplay<T> parent;
        final ReplayBuffer<T> buffer;
        final long prefetch;
        final int limit;
        Subscription s;
        int produced;
        int nextPrefetchIndex;
        volatile ReplaySubscription<T>[] subscribers;
        volatile long state;
        static final AtomicLongFieldUpdater<ReplaySubscriber> STATE;
        static final ReplaySubscription[] EMPTY;
        static final ReplaySubscription[] TERMINATED;
        static final long CONNECTED_FLAG = 1152921504606846976L;
        static final long SUBSCRIBED_FLAG = 2305843009213693952L;
        static final long DISPOSED_FLAG = Long.MIN_VALUE;
        static final long WORK_IN_PROGRESS_MAX_VALUE = 1152921504606846975L;
        
        ReplaySubscriber(final ReplayBuffer<T> buffer, final FluxReplay<T> parent, final int prefetch) {
            this.buffer = buffer;
            this.parent = parent;
            this.subscribers = ReplaySubscriber.EMPTY;
            this.prefetch = Operators.unboundedOrPrefetch(prefetch);
            this.limit = Operators.unboundedOrLimit(prefetch);
            this.nextPrefetchIndex = this.limit;
        }
        
        @Override
        public void onSubscribe(final Subscription s) {
            if (this.buffer.isDone()) {
                s.cancel();
                return;
            }
            if (Operators.validate(this.s, s)) {
                this.s = s;
                final long previousState = markSubscribed(this);
                if (isDisposed(previousState)) {
                    s.cancel();
                    return;
                }
                s.request(this.prefetch);
            }
        }
        
        void manageRequest(long currentState) {
            final Subscription p = this.s;
            while (true) {
                final int nextPrefetchIndex = this.nextPrefetchIndex;
                final ReplaySubscription<T>[] subscribers = this.subscribers;
                boolean shouldPrefetch;
                if (subscribers.length > 0) {
                    shouldPrefetch = true;
                    for (final ReplaySubscription<T> rp : subscribers) {
                        if (rp.index() < nextPrefetchIndex) {
                            shouldPrefetch = false;
                            break;
                        }
                    }
                }
                else {
                    shouldPrefetch = (this.produced >= nextPrefetchIndex);
                }
                if (shouldPrefetch) {
                    final int limit = this.limit;
                    this.nextPrefetchIndex = nextPrefetchIndex + limit;
                    p.request(limit);
                }
                currentState = markWorkDone(this, currentState);
                if (isDisposed(currentState)) {
                    return;
                }
                if (!isWorkInProgress(currentState)) {
                    return;
                }
            }
        }
        
        @Override
        public void onNext(final T t) {
            final ReplayBuffer<T> b = this.buffer;
            if (b.isDone()) {
                Operators.onNextDropped(t, this.currentContext());
                return;
            }
            ++this.produced;
            b.add(t);
            final ReplaySubscription<T>[] subscribers = this.subscribers;
            if (subscribers.length == 0) {
                if (this.produced % this.limit == 0) {
                    final long previousState = markWorkAdded(this);
                    if (isDisposed(previousState)) {
                        return;
                    }
                    if (isWorkInProgress(previousState)) {
                        return;
                    }
                    this.manageRequest(previousState + 1L);
                }
                return;
            }
            for (final ReplaySubscription<T> rs : subscribers) {
                b.replay(rs);
            }
        }
        
        @Override
        public void onError(final Throwable t) {
            final ReplayBuffer<T> b = this.buffer;
            if (b.isDone()) {
                Operators.onErrorDropped(t, this.currentContext());
            }
            else {
                b.onError(t);
                for (final ReplaySubscription<T> rs : this.terminate()) {
                    b.replay(rs);
                }
            }
        }
        
        @Override
        public void onComplete() {
            final ReplayBuffer<T> b = this.buffer;
            if (!b.isDone()) {
                b.onComplete();
                for (final ReplaySubscription<T> rs : this.terminate()) {
                    b.replay(rs);
                }
            }
        }
        
        @Override
        public void dispose() {
            final long previousState = markDisposed(this);
            if (isDisposed(previousState)) {
                return;
            }
            if (isSubscribed(previousState)) {
                this.s.cancel();
            }
            FluxReplay.CONNECTION.lazySet(this.parent, null);
            final CancellationException ex = new CancellationException("Disconnected");
            final ReplayBuffer<T> buffer = this.buffer;
            buffer.onError(ex);
            for (final ReplaySubscription<T> inner : this.terminate()) {
                buffer.replay(inner);
            }
        }
        
        boolean add(final ReplayInner<T> inner) {
            if (this.subscribers == ReplaySubscriber.TERMINATED) {
                return false;
            }
            synchronized (this) {
                final ReplaySubscription<T>[] a = this.subscribers;
                if (a == ReplaySubscriber.TERMINATED) {
                    return false;
                }
                final int n = a.length;
                final ReplayInner<T>[] b = new ReplayInner[n + 1];
                System.arraycopy(a, 0, b, 0, n);
                b[n] = inner;
                this.subscribers = b;
                return true;
            }
        }
        
        void remove(final ReplaySubscription<T> inner) {
            ReplaySubscription<T>[] a = this.subscribers;
            if (a == ReplaySubscriber.TERMINATED || a == ReplaySubscriber.EMPTY) {
                return;
            }
            synchronized (this) {
                a = this.subscribers;
                if (a == ReplaySubscriber.TERMINATED || a == ReplaySubscriber.EMPTY) {
                    return;
                }
                int j = -1;
                final int n = a.length;
                for (int i = 0; i < n; ++i) {
                    if (a[i] == inner) {
                        j = i;
                        break;
                    }
                }
                if (j < 0) {
                    return;
                }
                ReplaySubscription<T>[] b;
                if (n == 1) {
                    b = ReplaySubscriber.EMPTY;
                }
                else {
                    b = new ReplayInner[n - 1];
                    System.arraycopy(a, 0, b, 0, j);
                    System.arraycopy(a, j + 1, b, j, n - j - 1);
                }
                this.subscribers = b;
            }
        }
        
        ReplaySubscription<T>[] terminate() {
            ReplaySubscription<T>[] a = this.subscribers;
            if (a == ReplaySubscriber.TERMINATED) {
                return a;
            }
            synchronized (this) {
                a = this.subscribers;
                if (a != ReplaySubscriber.TERMINATED) {
                    this.subscribers = ReplaySubscriber.TERMINATED;
                }
                return a;
            }
        }
        
        boolean isTerminated() {
            return this.subscribers == ReplaySubscriber.TERMINATED;
        }
        
        boolean tryConnect() {
            return markConnected(this);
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
                return Integer.MAX_VALUE;
            }
            if (key == Attr.CAPACITY) {
                return this.buffer.capacity();
            }
            if (key == Attr.ERROR) {
                return this.buffer.getError();
            }
            if (key == Attr.BUFFERED) {
                return this.buffer.size();
            }
            if (key == Attr.TERMINATED) {
                return this.isTerminated();
            }
            if (key == Attr.CANCELLED) {
                return this.isDisposed();
            }
            if (key == Attr.RUN_STYLE) {
                return Attr.RunStyle.SYNC;
            }
            return null;
        }
        
        @Override
        public Stream<? extends Scannable> inners() {
            return Stream.of((Scannable[])this.subscribers);
        }
        
        @Override
        public boolean isDisposed() {
            return isDisposed(this.state);
        }
        
        static boolean markConnected(final ReplaySubscriber<?> instance) {
            while (true) {
                final long state = instance.state;
                if (isConnected(state)) {
                    return false;
                }
                if (ReplaySubscriber.STATE.compareAndSet(instance, state, state | 0x1000000000000000L)) {
                    return true;
                }
            }
        }
        
        static long markSubscribed(final ReplaySubscriber<?> instance) {
            while (true) {
                final long state = instance.state;
                if (isDisposed(state)) {
                    return state;
                }
                if (ReplaySubscriber.STATE.compareAndSet(instance, state, state | 0x2000000000000000L)) {
                    return state;
                }
            }
        }
        
        static long markWorkAdded(final ReplaySubscriber<?> instance) {
            while (true) {
                final long state = instance.state;
                if (isDisposed(state)) {
                    return state;
                }
                if ((state & 0xFFFFFFFFFFFFFFFL) == 0xFFFFFFFFFFFFFFFL) {
                    return state;
                }
                if (ReplaySubscriber.STATE.compareAndSet(instance, state, state + 1L)) {
                    return state;
                }
            }
        }
        
        static long markWorkDone(final ReplaySubscriber<?> instance, final long currentState) {
            while (true) {
                final long state = instance.state;
                if (currentState != state) {
                    return state;
                }
                final long nextState = state & 0xF000000000000000L;
                if (ReplaySubscriber.STATE.compareAndSet(instance, state, nextState)) {
                    return nextState;
                }
            }
        }
        
        static long markDisposed(final ReplaySubscriber<?> instance) {
            while (true) {
                final long state = instance.state;
                if (isDisposed(state)) {
                    return state;
                }
                if (ReplaySubscriber.STATE.compareAndSet(instance, state, state | Long.MIN_VALUE)) {
                    return state;
                }
            }
        }
        
        static boolean isConnected(final long state) {
            return (state & 0x1000000000000000L) == 0x1000000000000000L;
        }
        
        static boolean isSubscribed(final long state) {
            return (state & 0x2000000000000000L) == 0x2000000000000000L;
        }
        
        static boolean isWorkInProgress(final long state) {
            return (state & 0xFFFFFFFFFFFFFFFL) > 0L;
        }
        
        static boolean isDisposed(final long state) {
            return (state & Long.MIN_VALUE) == Long.MIN_VALUE;
        }
        
        static {
            STATE = AtomicLongFieldUpdater.newUpdater(ReplaySubscriber.class, "state");
            EMPTY = new ReplaySubscription[0];
            TERMINATED = new ReplaySubscription[0];
        }
    }
    
    static final class ReplayInner<T> implements ReplaySubscription<T>
    {
        final CoreSubscriber<? super T> actual;
        final ReplaySubscriber<T> parent;
        int index;
        int tailIndex;
        Object node;
        int fusionMode;
        long totalRequested;
        volatile int wip;
        static final AtomicIntegerFieldUpdater<ReplayInner> WIP;
        volatile long requested;
        static final AtomicLongFieldUpdater<ReplayInner> REQUESTED;
        
        ReplayInner(final CoreSubscriber<? super T> actual, final ReplaySubscriber<T> parent) {
            this.actual = actual;
            this.parent = parent;
        }
        
        @Override
        public void request(final long n) {
            if (Operators.validate(n) && Operators.addCapCancellable(ReplayInner.REQUESTED, this, n) != Long.MIN_VALUE) {
                this.totalRequested = Operators.addCap(this.totalRequested, n);
                this.parent.buffer.replay(this);
            }
        }
        
        @Nullable
        @Override
        public Object scanUnsafe(final Attr key) {
            if (key == Attr.PARENT) {
                return this.parent;
            }
            if (key == Attr.TERMINATED) {
                return this.parent.isTerminated();
            }
            if (key == Attr.BUFFERED) {
                return this.size();
            }
            if (key == Attr.CANCELLED) {
                return this.isCancelled();
            }
            if (key == Attr.REQUESTED_FROM_DOWNSTREAM) {
                return Math.max(0L, this.requested);
            }
            if (key == Attr.RUN_ON) {
                return this.parent.parent.scheduler;
            }
            return super.scanUnsafe(key);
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
            return this.parent.buffer.poll(this);
        }
        
        @Override
        public void clear() {
            this.parent.buffer.clear(this);
        }
        
        @Override
        public boolean isEmpty() {
            return this.parent.buffer.isEmpty(this);
        }
        
        @Override
        public int size() {
            return this.parent.buffer.size(this);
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
        public void requestMore(final int index) {
            this.index = index;
            final long previousState = ReplaySubscriber.markWorkAdded(this.parent);
            if (ReplaySubscriber.isDisposed(previousState)) {
                return;
            }
            if (ReplaySubscriber.isWorkInProgress(previousState)) {
                return;
            }
            this.parent.manageRequest(previousState + 1L);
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
    
    interface ReplaySubscription<T> extends QueueSubscription<T>, InnerProducer<T>
    {
        CoreSubscriber<? super T> actual();
        
        boolean enter();
        
        int leave(final int p0);
        
        void produced(final long p0);
        
        void node(@Nullable final Object p0);
        
        @Nullable
        Object node();
        
        int tailIndex();
        
        void tailIndex(final int p0);
        
        int index();
        
        void index(final int p0);
        
        int fusionMode();
        
        boolean isCancelled();
        
        long requested();
        
        void requestMore(final int p0);
    }
    
    interface ReplayBuffer<T>
    {
        void add(final T p0);
        
        void onError(final Throwable p0);
        
        @Nullable
        Throwable getError();
        
        void onComplete();
        
        void replay(final ReplaySubscription<T> p0);
        
        boolean isDone();
        
        @Nullable
        T poll(final ReplaySubscription<T> p0);
        
        void clear(final ReplaySubscription<T> p0);
        
        boolean isEmpty(final ReplaySubscription<T> p0);
        
        int size(final ReplaySubscription<T> p0);
        
        int size();
        
        int capacity();
        
        boolean isExpired();
    }
}
