// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.flowable;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.subscribers.SubscriberResourceWrapper;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.subscriptions.EmptySubscription;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.schedulers.Timed;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.util.NotificationLite;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.util.BackpressureHelper;
import java.util.concurrent.atomic.AtomicLong;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicBoolean;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscription;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.FlowableSubscriber;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.util.ExceptionHelper;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.exceptions.Exceptions;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.disposables.Disposable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.Consumer;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscriber;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.plugins.RxJavaPlugins;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Scheduler;
import java.util.concurrent.TimeUnit;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.Function;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Publisher;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.Supplier;
import java.util.concurrent.atomic.AtomicReference;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Flowable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.fuseable.HasUpstreamPublisher;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.flowables.ConnectableFlowable;

public final class FlowableReplay<T> extends ConnectableFlowable<T> implements HasUpstreamPublisher<T>
{
    final Flowable<T> source;
    final AtomicReference<ReplaySubscriber<T>> current;
    final Supplier<? extends ReplayBuffer<T>> bufferFactory;
    final Publisher<T> onSubscribe;
    static final Supplier DEFAULT_UNBOUNDED_FACTORY;
    
    public static <U, R> Flowable<R> multicastSelector(final Supplier<? extends ConnectableFlowable<U>> connectableFactory, final Function<? super Flowable<U>, ? extends Publisher<R>> selector) {
        return (Flowable<R>)new MulticastFlowable((Supplier<? extends ConnectableFlowable<Object>>)connectableFactory, (Function<? super Flowable<Object>, ? extends Publisher<Object>>)selector);
    }
    
    public static <T> ConnectableFlowable<T> createFrom(final Flowable<? extends T> source) {
        return create((Flowable<T>)source, FlowableReplay.DEFAULT_UNBOUNDED_FACTORY);
    }
    
    public static <T> ConnectableFlowable<T> create(final Flowable<T> source, final int bufferSize, final boolean eagerTruncate) {
        if (bufferSize == Integer.MAX_VALUE) {
            return createFrom((Flowable<? extends T>)source);
        }
        return create(source, (Supplier<? extends ReplayBuffer<T>>)new ReplayBufferSupplier(bufferSize, eagerTruncate));
    }
    
    public static <T> ConnectableFlowable<T> create(final Flowable<T> source, final long maxAge, final TimeUnit unit, final Scheduler scheduler, final boolean eagerTruncate) {
        return create(source, maxAge, unit, scheduler, Integer.MAX_VALUE, eagerTruncate);
    }
    
    public static <T> ConnectableFlowable<T> create(final Flowable<T> source, final long maxAge, final TimeUnit unit, final Scheduler scheduler, final int bufferSize, final boolean eagerTruncate) {
        return create(source, (Supplier<? extends ReplayBuffer<T>>)new ScheduledReplayBufferSupplier(bufferSize, maxAge, unit, scheduler, eagerTruncate));
    }
    
    static <T> ConnectableFlowable<T> create(final Flowable<T> source, final Supplier<? extends ReplayBuffer<T>> bufferFactory) {
        final AtomicReference<ReplaySubscriber<T>> curr = new AtomicReference<ReplaySubscriber<T>>();
        final Publisher<T> onSubscribe = new ReplayPublisher<T>(curr, bufferFactory);
        return RxJavaPlugins.onAssembly(new FlowableReplay<T>(onSubscribe, source, curr, bufferFactory));
    }
    
    private FlowableReplay(final Publisher<T> onSubscribe, final Flowable<T> source, final AtomicReference<ReplaySubscriber<T>> current, final Supplier<? extends ReplayBuffer<T>> bufferFactory) {
        this.onSubscribe = onSubscribe;
        this.source = source;
        this.current = current;
        this.bufferFactory = bufferFactory;
    }
    
    @Override
    public Publisher<T> source() {
        return this.source;
    }
    
    @Override
    protected void subscribeActual(final Subscriber<? super T> s) {
        this.onSubscribe.subscribe(s);
    }
    
    @Override
    public void reset() {
        final ReplaySubscriber<T> conn = this.current.get();
        if (conn != null && conn.isDisposed()) {
            this.current.compareAndSet(conn, null);
        }
    }
    
    @Override
    public void connect(final Consumer<? super Disposable> connection) {
        ReplaySubscriber<T> ps;
        while (true) {
            ps = this.current.get();
            if (ps != null) {
                if (!ps.isDisposed()) {
                    break;
                }
            }
            ReplayBuffer<T> buf;
            try {
                buf = (ReplayBuffer)this.bufferFactory.get();
            }
            catch (final Throwable ex) {
                Exceptions.throwIfFatal(ex);
                throw ExceptionHelper.wrapOrThrow(ex);
            }
            final ReplaySubscriber<T> u = new ReplaySubscriber<T>(buf, this.current);
            if (!this.current.compareAndSet(ps, u)) {
                continue;
            }
            ps = u;
            break;
        }
        final boolean doConnect = !ps.shouldConnect.get() && ps.shouldConnect.compareAndSet(false, true);
        try {
            connection.accept(ps);
        }
        catch (final Throwable ex2) {
            Exceptions.throwIfFatal(ex2);
            if (doConnect) {
                ps.shouldConnect.compareAndSet(true, false);
            }
            Exceptions.throwIfFatal(ex2);
            throw ExceptionHelper.wrapOrThrow(ex2);
        }
        if (doConnect) {
            this.source.subscribe(ps);
        }
    }
    
    static {
        DEFAULT_UNBOUNDED_FACTORY = new DefaultUnboundedFactory();
    }
    
    static final class ReplaySubscriber<T> extends AtomicReference<Subscription> implements FlowableSubscriber<T>, Disposable
    {
        private static final long serialVersionUID = 7224554242710036740L;
        final ReplayBuffer<T> buffer;
        boolean done;
        static final InnerSubscription[] EMPTY;
        static final InnerSubscription[] TERMINATED;
        final AtomicReference<InnerSubscription<T>[]> subscribers;
        final AtomicBoolean shouldConnect;
        final AtomicInteger management;
        long requestedFromUpstream;
        final AtomicReference<ReplaySubscriber<T>> current;
        
        ReplaySubscriber(final ReplayBuffer<T> buffer, final AtomicReference<ReplaySubscriber<T>> current) {
            this.buffer = buffer;
            this.current = current;
            this.management = new AtomicInteger();
            this.subscribers = new AtomicReference<InnerSubscription<T>[]>(ReplaySubscriber.EMPTY);
            this.shouldConnect = new AtomicBoolean();
        }
        
        @Override
        public boolean isDisposed() {
            return this.subscribers.get() == ReplaySubscriber.TERMINATED;
        }
        
        @Override
        public void dispose() {
            this.subscribers.set(ReplaySubscriber.TERMINATED);
            this.current.compareAndSet(this, null);
            SubscriptionHelper.cancel(this);
        }
        
        boolean add(final InnerSubscription<T> producer) {
            while (true) {
                final InnerSubscription<T>[] c = this.subscribers.get();
                if (c == ReplaySubscriber.TERMINATED) {
                    return false;
                }
                final int len = c.length;
                final InnerSubscription<T>[] u = new InnerSubscription[len + 1];
                System.arraycopy(c, 0, u, 0, len);
                u[len] = producer;
                if (this.subscribers.compareAndSet(c, u)) {
                    return true;
                }
            }
        }
        
        void remove(final InnerSubscription<T> p) {
            while (true) {
                final InnerSubscription<T>[] c = this.subscribers.get();
                final int len = c.length;
                if (len == 0) {
                    return;
                }
                int j = -1;
                for (int i = 0; i < len; ++i) {
                    if (c[i].equals(p)) {
                        j = i;
                        break;
                    }
                }
                if (j < 0) {
                    return;
                }
                InnerSubscription<T>[] u;
                if (len == 1) {
                    u = ReplaySubscriber.EMPTY;
                }
                else {
                    u = new InnerSubscription[len - 1];
                    System.arraycopy(c, 0, u, 0, j);
                    System.arraycopy(c, j + 1, u, j, len - j - 1);
                }
                if (this.subscribers.compareAndSet(c, u)) {
                    return;
                }
            }
        }
        
        @Override
        public void onSubscribe(final Subscription p) {
            if (SubscriptionHelper.setOnce(this, p)) {
                this.manageRequests();
                for (final InnerSubscription<T> rp : this.subscribers.get()) {
                    this.buffer.replay(rp);
                }
            }
        }
        
        @Override
        public void onNext(final T t) {
            if (!this.done) {
                this.buffer.next(t);
                for (final InnerSubscription<T> rp : this.subscribers.get()) {
                    this.buffer.replay(rp);
                }
            }
        }
        
        @Override
        public void onError(final Throwable e) {
            if (!this.done) {
                this.done = true;
                this.buffer.error(e);
                for (final InnerSubscription<T> rp : this.subscribers.getAndSet(ReplaySubscriber.TERMINATED)) {
                    this.buffer.replay(rp);
                }
            }
            else {
                RxJavaPlugins.onError(e);
            }
        }
        
        @Override
        public void onComplete() {
            if (!this.done) {
                this.done = true;
                this.buffer.complete();
                for (final InnerSubscription<T> rp : this.subscribers.getAndSet(ReplaySubscriber.TERMINATED)) {
                    this.buffer.replay(rp);
                }
            }
        }
        
        void manageRequests() {
            final AtomicInteger m = this.management;
            if (m.getAndIncrement() != 0) {
                return;
            }
            int missed = 1;
            while (!this.isDisposed()) {
                final Subscription p = this.get();
                if (p != null) {
                    long downstreamMaxRequest;
                    final long alreadyRequested = downstreamMaxRequest = this.requestedFromUpstream;
                    for (final InnerSubscription<T> rp : this.subscribers.get()) {
                        downstreamMaxRequest = Math.max(downstreamMaxRequest, rp.totalRequested.get());
                    }
                    final long diff = downstreamMaxRequest - alreadyRequested;
                    if (diff != 0L) {
                        this.requestedFromUpstream = downstreamMaxRequest;
                        p.request(diff);
                    }
                }
                missed = m.addAndGet(-missed);
                if (missed == 0) {
                    return;
                }
            }
        }
        
        static {
            EMPTY = new InnerSubscription[0];
            TERMINATED = new InnerSubscription[0];
        }
    }
    
    static final class InnerSubscription<T> extends AtomicLong implements Subscription, Disposable
    {
        private static final long serialVersionUID = -4453897557930727610L;
        final ReplaySubscriber<T> parent;
        final Subscriber<? super T> child;
        Object index;
        final AtomicLong totalRequested;
        boolean emitting;
        boolean missed;
        static final long CANCELLED = Long.MIN_VALUE;
        
        InnerSubscription(final ReplaySubscriber<T> parent, final Subscriber<? super T> child) {
            this.parent = parent;
            this.child = child;
            this.totalRequested = new AtomicLong();
        }
        
        @Override
        public void request(final long n) {
            if (SubscriptionHelper.validate(n) && BackpressureHelper.addCancel(this, n) != Long.MIN_VALUE) {
                BackpressureHelper.add(this.totalRequested, n);
                this.parent.manageRequests();
                this.parent.buffer.replay(this);
            }
        }
        
        public long produced(final long n) {
            return BackpressureHelper.producedCancel(this, n);
        }
        
        @Override
        public boolean isDisposed() {
            return this.get() == Long.MIN_VALUE;
        }
        
        @Override
        public void cancel() {
            this.dispose();
        }
        
        @Override
        public void dispose() {
            if (this.getAndSet(Long.MIN_VALUE) != Long.MIN_VALUE) {
                this.parent.remove(this);
                this.parent.manageRequests();
                this.index = null;
            }
        }
        
         <U> U index() {
            return (U)this.index;
        }
    }
    
    static final class UnboundedReplayBuffer<T> extends ArrayList<Object> implements ReplayBuffer<T>
    {
        private static final long serialVersionUID = 7063189396499112664L;
        volatile int size;
        
        UnboundedReplayBuffer(final int capacityHint) {
            super(capacityHint);
        }
        
        @Override
        public void next(final T value) {
            this.add(NotificationLite.next(value));
            ++this.size;
        }
        
        @Override
        public void error(final Throwable e) {
            this.add(NotificationLite.error(e));
            ++this.size;
        }
        
        @Override
        public void complete() {
            this.add(NotificationLite.complete());
            ++this.size;
        }
        
        @Override
        public void replay(final InnerSubscription<T> output) {
            synchronized (output) {
                if (output.emitting) {
                    output.missed = true;
                    return;
                }
                output.emitting = true;
            }
            final Subscriber<? super T> child = output.child;
            while (!output.isDisposed()) {
                final int sourceIndex = this.size;
                final Integer destinationIndexObject = output.index();
                int destinationIndex;
                long r2;
                long r;
                long e;
                Object o;
                for (destinationIndex = ((destinationIndexObject != null) ? destinationIndexObject : 0), r = (r2 = output.get()), e = 0L; r != 0L && destinationIndex < sourceIndex; ++destinationIndex, --r, ++e) {
                    o = this.get(destinationIndex);
                    try {
                        if (NotificationLite.accept(o, (Subscriber<? super Object>)child)) {
                            return;
                        }
                    }
                    catch (final Throwable err) {
                        Exceptions.throwIfFatal(err);
                        output.dispose();
                        if (!NotificationLite.isError(o) && !NotificationLite.isComplete(o)) {
                            child.onError(err);
                        }
                        else {
                            RxJavaPlugins.onError(err);
                        }
                        return;
                    }
                    if (output.isDisposed()) {
                        return;
                    }
                }
                if (e != 0L) {
                    output.index = destinationIndex;
                    if (r2 != Long.MAX_VALUE) {
                        output.produced(e);
                    }
                }
                synchronized (output) {
                    if (!output.missed) {
                        output.emitting = false;
                        return;
                    }
                    output.missed = false;
                }
            }
        }
    }
    
    static final class Node extends AtomicReference<Node>
    {
        private static final long serialVersionUID = 245354315435971818L;
        final Object value;
        final long index;
        
        Node(final Object value, final long index) {
            this.value = value;
            this.index = index;
        }
    }
    
    abstract static class BoundedReplayBuffer<T> extends AtomicReference<Node> implements ReplayBuffer<T>
    {
        private static final long serialVersionUID = 2346567790059478686L;
        final boolean eagerTruncate;
        Node tail;
        int size;
        long index;
        
        BoundedReplayBuffer(final boolean eagerTruncate) {
            this.eagerTruncate = eagerTruncate;
            final Node n = new Node(null, 0L);
            this.set(this.tail = n);
        }
        
        final void addLast(final Node n) {
            this.tail.set(n);
            this.tail = n;
            ++this.size;
        }
        
        final void removeFirst() {
            final Node head = this.get();
            final Node next = head.get();
            if (next == null) {
                throw new IllegalStateException("Empty list!");
            }
            --this.size;
            this.setFirst(next);
        }
        
        final void removeSome(int n) {
            Node head = this.get();
            while (n > 0) {
                head = head.get();
                --n;
                --this.size;
            }
            this.setFirst(head);
            head = this.get();
            if (head.get() == null) {
                this.tail = head;
            }
        }
        
        final void setFirst(Node n) {
            if (this.eagerTruncate) {
                final Node m = new Node(null, n.index);
                m.lazySet(n.get());
                n = m;
            }
            this.set(n);
        }
        
        @Override
        public final void next(final T value) {
            final Object o = this.enterTransform(NotificationLite.next(value), false);
            final Node n = new Node(o, ++this.index);
            this.addLast(n);
            this.truncate();
        }
        
        @Override
        public final void error(final Throwable e) {
            final Object o = this.enterTransform(NotificationLite.error(e), true);
            final Node n = new Node(o, ++this.index);
            this.addLast(n);
            this.truncateFinal();
        }
        
        @Override
        public final void complete() {
            final Object o = this.enterTransform(NotificationLite.complete(), true);
            final Node n = new Node(o, ++this.index);
            this.addLast(n);
            this.truncateFinal();
        }
        
        final void trimHead() {
            final Node head = this.get();
            if (head.value != null) {
                final Node n = new Node(null, 0L);
                n.lazySet(head.get());
                this.set(n);
            }
        }
        
        @Override
        public final void replay(final InnerSubscription<T> output) {
            synchronized (output) {
                if (output.emitting) {
                    output.missed = true;
                    return;
                }
                output.emitting = true;
            }
            while (true) {
                long r = output.get();
                final boolean unbounded = r == Long.MAX_VALUE;
                long e = 0L;
                Node node = output.index();
                if (node == null) {
                    node = this.getHead();
                    output.index = node;
                    BackpressureHelper.add(output.totalRequested, node.index);
                }
                while (r != 0L) {
                    if (output.isDisposed()) {
                        output.index = null;
                        return;
                    }
                    final Node v = node.get();
                    if (v == null) {
                        break;
                    }
                    final Object o = this.leaveTransform(v.value);
                    try {
                        if (NotificationLite.accept(o, (Subscriber<? super Object>)output.child)) {
                            output.index = null;
                            return;
                        }
                    }
                    catch (final Throwable err) {
                        Exceptions.throwIfFatal(err);
                        output.index = null;
                        output.dispose();
                        if (!NotificationLite.isError(o) && !NotificationLite.isComplete(o)) {
                            output.child.onError(err);
                        }
                        else {
                            RxJavaPlugins.onError(err);
                        }
                        return;
                    }
                    ++e;
                    --r;
                    node = v;
                }
                if (r == 0L && output.isDisposed()) {
                    output.index = null;
                    return;
                }
                if (e != 0L) {
                    output.index = node;
                    if (!unbounded) {
                        output.produced(e);
                    }
                }
                synchronized (output) {
                    if (!output.missed) {
                        output.emitting = false;
                        return;
                    }
                    output.missed = false;
                }
            }
        }
        
        Object enterTransform(final Object value, final boolean terminal) {
            return value;
        }
        
        Object leaveTransform(final Object value) {
            return value;
        }
        
        abstract void truncate();
        
        void truncateFinal() {
            this.trimHead();
        }
        
        final void collect(final Collection<? super T> output) {
            Node n = this.getHead();
            while (true) {
                final Node next = n.get();
                if (next == null) {
                    break;
                }
                final Object o = next.value;
                final Object v = this.leaveTransform(o);
                if (NotificationLite.isComplete(v)) {
                    break;
                }
                if (NotificationLite.isError(v)) {
                    break;
                }
                output.add(NotificationLite.getValue(v));
                n = next;
            }
        }
        
        boolean hasError() {
            return this.tail.value != null && NotificationLite.isError(this.leaveTransform(this.tail.value));
        }
        
        boolean hasCompleted() {
            return this.tail.value != null && NotificationLite.isComplete(this.leaveTransform(this.tail.value));
        }
        
        Node getHead() {
            return this.get();
        }
    }
    
    static final class SizeBoundReplayBuffer<T> extends BoundedReplayBuffer<T>
    {
        private static final long serialVersionUID = -5898283885385201806L;
        final int limit;
        
        SizeBoundReplayBuffer(final int limit, final boolean eagerTruncate) {
            super(eagerTruncate);
            this.limit = limit;
        }
        
        @Override
        void truncate() {
            if (this.size > this.limit) {
                this.removeFirst();
            }
        }
    }
    
    static final class SizeAndTimeBoundReplayBuffer<T> extends BoundedReplayBuffer<T>
    {
        private static final long serialVersionUID = 3457957419649567404L;
        final Scheduler scheduler;
        final long maxAge;
        final TimeUnit unit;
        final int limit;
        
        SizeAndTimeBoundReplayBuffer(final int limit, final long maxAge, final TimeUnit unit, final Scheduler scheduler, final boolean eagerTruncate) {
            super(eagerTruncate);
            this.scheduler = scheduler;
            this.limit = limit;
            this.maxAge = maxAge;
            this.unit = unit;
        }
        
        @Override
        Object enterTransform(final Object value, final boolean terminal) {
            return new Timed(value, terminal ? Long.MAX_VALUE : this.scheduler.now(this.unit), this.unit);
        }
        
        @Override
        Object leaveTransform(final Object value) {
            return ((Timed)value).value();
        }
        
        @Override
        void truncate() {
            final long timeLimit = this.scheduler.now(this.unit) - this.maxAge;
            Node prev = this.get();
            Node next = prev.get();
            int e = 0;
            while (this.size > 1) {
                if (this.size > this.limit) {
                    ++e;
                    --this.size;
                    prev = next;
                    next = next.get();
                }
                else {
                    final Timed<?> v = (Timed<?>)next.value;
                    if (v.time() > timeLimit) {
                        break;
                    }
                    ++e;
                    --this.size;
                    prev = next;
                    next = next.get();
                }
            }
            if (e != 0) {
                this.setFirst(prev);
            }
        }
        
        @Override
        void truncateFinal() {
            final long timeLimit = this.scheduler.now(this.unit) - this.maxAge;
            Node prev = this.get();
            Node next = prev.get();
            int e = 0;
            while (this.size > 1) {
                final Timed<?> v = (Timed<?>)next.value;
                if (v.time() > timeLimit) {
                    break;
                }
                ++e;
                --this.size;
                prev = next;
                next = next.get();
            }
            if (e != 0) {
                this.setFirst(prev);
            }
        }
        
        @Override
        Node getHead() {
            final long timeLimit = this.scheduler.now(this.unit) - this.maxAge;
            Node prev = this.get();
            Node next = prev.get();
            while (next != null) {
                final Timed<?> v = (Timed<?>)next.value;
                if (!NotificationLite.isComplete(v.value())) {
                    if (!NotificationLite.isError(v.value())) {
                        if (v.time() <= timeLimit) {
                            prev = next;
                            next = next.get();
                            continue;
                        }
                    }
                }
                return prev;
            }
            return prev;
        }
    }
    
    static final class MulticastFlowable<R, U> extends Flowable<R>
    {
        private final Supplier<? extends ConnectableFlowable<U>> connectableFactory;
        private final Function<? super Flowable<U>, ? extends Publisher<R>> selector;
        
        MulticastFlowable(final Supplier<? extends ConnectableFlowable<U>> connectableFactory, final Function<? super Flowable<U>, ? extends Publisher<R>> selector) {
            this.connectableFactory = connectableFactory;
            this.selector = selector;
        }
        
        @Override
        protected void subscribeActual(final Subscriber<? super R> child) {
            ConnectableFlowable<U> cf;
            try {
                cf = ExceptionHelper.nullCheck((ConnectableFlowable<U>)this.connectableFactory.get(), "The connectableFactory returned a null ConnectableFlowable.");
            }
            catch (final Throwable e) {
                Exceptions.throwIfFatal(e);
                EmptySubscription.error(e, child);
                return;
            }
            Publisher<R> observable;
            try {
                observable = ExceptionHelper.nullCheck((Publisher<R>)this.selector.apply(cf), "The selector returned a null Publisher.");
            }
            catch (final Throwable e2) {
                Exceptions.throwIfFatal(e2);
                EmptySubscription.error(e2, child);
                return;
            }
            final SubscriberResourceWrapper<R> srw = new SubscriberResourceWrapper<R>(child);
            observable.subscribe(srw);
            cf.connect(new DisposableConsumer(srw));
        }
        
        final class DisposableConsumer implements Consumer<Disposable>
        {
            private final SubscriberResourceWrapper<R> srw;
            
            DisposableConsumer(final SubscriberResourceWrapper<R> srw) {
                this.srw = srw;
            }
            
            @Override
            public void accept(final Disposable r) {
                this.srw.setResource(r);
            }
        }
    }
    
    static final class ReplayBufferSupplier<T> implements Supplier<ReplayBuffer<T>>
    {
        final int bufferSize;
        final boolean eagerTruncate;
        
        ReplayBufferSupplier(final int bufferSize, final boolean eagerTruncate) {
            this.bufferSize = bufferSize;
            this.eagerTruncate = eagerTruncate;
        }
        
        @Override
        public ReplayBuffer<T> get() {
            return new SizeBoundReplayBuffer<T>(this.bufferSize, this.eagerTruncate);
        }
    }
    
    static final class ScheduledReplayBufferSupplier<T> implements Supplier<ReplayBuffer<T>>
    {
        private final int bufferSize;
        private final long maxAge;
        private final TimeUnit unit;
        private final Scheduler scheduler;
        final boolean eagerTruncate;
        
        ScheduledReplayBufferSupplier(final int bufferSize, final long maxAge, final TimeUnit unit, final Scheduler scheduler, final boolean eagerTruncate) {
            this.bufferSize = bufferSize;
            this.maxAge = maxAge;
            this.unit = unit;
            this.scheduler = scheduler;
            this.eagerTruncate = eagerTruncate;
        }
        
        @Override
        public ReplayBuffer<T> get() {
            return new SizeAndTimeBoundReplayBuffer<T>(this.bufferSize, this.maxAge, this.unit, this.scheduler, this.eagerTruncate);
        }
    }
    
    static final class ReplayPublisher<T> implements Publisher<T>
    {
        private final AtomicReference<ReplaySubscriber<T>> curr;
        private final Supplier<? extends ReplayBuffer<T>> bufferFactory;
        
        ReplayPublisher(final AtomicReference<ReplaySubscriber<T>> curr, final Supplier<? extends ReplayBuffer<T>> bufferFactory) {
            this.curr = curr;
            this.bufferFactory = bufferFactory;
        }
        
        @Override
        public void subscribe(final Subscriber<? super T> child) {
            ReplaySubscriber<T> r;
            while (true) {
                r = this.curr.get();
                if (r != null) {
                    break;
                }
                ReplayBuffer<T> buf;
                try {
                    buf = (ReplayBuffer)this.bufferFactory.get();
                }
                catch (final Throwable ex) {
                    Exceptions.throwIfFatal(ex);
                    EmptySubscription.error(ex, child);
                    return;
                }
                final ReplaySubscriber<T> u = new ReplaySubscriber<T>(buf, this.curr);
                if (!this.curr.compareAndSet(null, u)) {
                    continue;
                }
                r = u;
                break;
            }
            final InnerSubscription<T> inner = new InnerSubscription<T>(r, child);
            child.onSubscribe(inner);
            r.add(inner);
            if (inner.isDisposed()) {
                r.remove(inner);
                return;
            }
            r.manageRequests();
            r.buffer.replay(inner);
        }
    }
    
    static final class DefaultUnboundedFactory implements Supplier<Object>
    {
        @Override
        public Object get() {
            return new UnboundedReplayBuffer(16);
        }
    }
    
    interface ReplayBuffer<T>
    {
        void next(final T value);
        
        void error(final Throwable e);
        
        void complete();
        
        void replay(final InnerSubscription<T> output);
    }
}
