// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.observable;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.disposables.EmptyDisposable;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.schedulers.Timed;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.util.NotificationLite;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicInteger;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicBoolean;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.util.ExceptionHelper;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.exceptions.Exceptions;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.disposables.Disposable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.Consumer;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Observer;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Scheduler;
import java.util.concurrent.TimeUnit;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.plugins.RxJavaPlugins;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Observable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.Function;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.Supplier;
import java.util.concurrent.atomic.AtomicReference;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.ObservableSource;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.fuseable.HasUpstreamObservableSource;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.observables.ConnectableObservable;

public final class ObservableReplay<T> extends ConnectableObservable<T> implements HasUpstreamObservableSource<T>
{
    final ObservableSource<T> source;
    final AtomicReference<ReplayObserver<T>> current;
    final BufferSupplier<T> bufferFactory;
    final ObservableSource<T> onSubscribe;
    static final BufferSupplier DEFAULT_UNBOUNDED_FACTORY;
    
    public static <U, R> Observable<R> multicastSelector(final Supplier<? extends ConnectableObservable<U>> connectableFactory, final Function<? super Observable<U>, ? extends ObservableSource<R>> selector) {
        return RxJavaPlugins.onAssembly((Observable<R>)new MulticastReplay((Supplier<? extends ConnectableObservable<Object>>)connectableFactory, (Function<? super Observable<Object>, ? extends ObservableSource<Object>>)selector));
    }
    
    public static <T> ConnectableObservable<T> createFrom(final ObservableSource<? extends T> source) {
        return create((ObservableSource<T>)source, ObservableReplay.DEFAULT_UNBOUNDED_FACTORY);
    }
    
    public static <T> ConnectableObservable<T> create(final ObservableSource<T> source, final int bufferSize, final boolean eagerTruncate) {
        if (bufferSize == Integer.MAX_VALUE) {
            return createFrom((ObservableSource<? extends T>)source);
        }
        return create(source, new ReplayBufferSupplier<T>(bufferSize, eagerTruncate));
    }
    
    public static <T> ConnectableObservable<T> create(final ObservableSource<T> source, final long maxAge, final TimeUnit unit, final Scheduler scheduler, final boolean eagerTruncate) {
        return create(source, maxAge, unit, scheduler, Integer.MAX_VALUE, eagerTruncate);
    }
    
    public static <T> ConnectableObservable<T> create(final ObservableSource<T> source, final long maxAge, final TimeUnit unit, final Scheduler scheduler, final int bufferSize, final boolean eagerTruncate) {
        return create(source, new ScheduledReplaySupplier<T>(bufferSize, maxAge, unit, scheduler, eagerTruncate));
    }
    
    static <T> ConnectableObservable<T> create(final ObservableSource<T> source, final BufferSupplier<T> bufferFactory) {
        final AtomicReference<ReplayObserver<T>> curr = new AtomicReference<ReplayObserver<T>>();
        final ObservableSource<T> onSubscribe = new ReplaySource<T>(curr, bufferFactory);
        return RxJavaPlugins.onAssembly(new ObservableReplay<T>(onSubscribe, source, curr, bufferFactory));
    }
    
    private ObservableReplay(final ObservableSource<T> onSubscribe, final ObservableSource<T> source, final AtomicReference<ReplayObserver<T>> current, final BufferSupplier<T> bufferFactory) {
        this.onSubscribe = onSubscribe;
        this.source = source;
        this.current = current;
        this.bufferFactory = bufferFactory;
    }
    
    @Override
    public ObservableSource<T> source() {
        return this.source;
    }
    
    @Override
    public void reset() {
        final ReplayObserver<T> conn = this.current.get();
        if (conn != null && conn.isDisposed()) {
            this.current.compareAndSet(conn, null);
        }
    }
    
    @Override
    protected void subscribeActual(final Observer<? super T> observer) {
        this.onSubscribe.subscribe(observer);
    }
    
    @Override
    public void connect(final Consumer<? super Disposable> connection) {
        ReplayObserver<T> ps;
        while (true) {
            ps = this.current.get();
            if (ps != null && !ps.isDisposed()) {
                break;
            }
            final ReplayBuffer<T> buf = this.bufferFactory.call();
            final ReplayObserver<T> u = new ReplayObserver<T>(buf, this.current);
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
        catch (final Throwable ex) {
            Exceptions.throwIfFatal(ex);
            if (doConnect) {
                ps.shouldConnect.compareAndSet(true, false);
            }
            Exceptions.throwIfFatal(ex);
            throw ExceptionHelper.wrapOrThrow(ex);
        }
        if (doConnect) {
            this.source.subscribe(ps);
        }
    }
    
    static {
        DEFAULT_UNBOUNDED_FACTORY = new UnBoundedFactory();
    }
    
    static final class ReplayObserver<T> extends AtomicReference<Disposable> implements Observer<T>, Disposable
    {
        private static final long serialVersionUID = -533785617179540163L;
        final ReplayBuffer<T> buffer;
        boolean done;
        static final InnerDisposable[] EMPTY;
        static final InnerDisposable[] TERMINATED;
        final AtomicReference<InnerDisposable[]> observers;
        final AtomicBoolean shouldConnect;
        final AtomicReference<ReplayObserver<T>> current;
        
        ReplayObserver(final ReplayBuffer<T> buffer, final AtomicReference<ReplayObserver<T>> current) {
            this.buffer = buffer;
            this.current = current;
            this.observers = new AtomicReference<InnerDisposable[]>(ReplayObserver.EMPTY);
            this.shouldConnect = new AtomicBoolean();
        }
        
        @Override
        public boolean isDisposed() {
            return this.observers.get() == ReplayObserver.TERMINATED;
        }
        
        @Override
        public void dispose() {
            this.observers.set(ReplayObserver.TERMINATED);
            this.current.compareAndSet(this, null);
            DisposableHelper.dispose(this);
        }
        
        boolean add(final InnerDisposable<T> producer) {
            while (true) {
                final InnerDisposable[] c = this.observers.get();
                if (c == ReplayObserver.TERMINATED) {
                    return false;
                }
                final int len = c.length;
                final InnerDisposable[] u = new InnerDisposable[len + 1];
                System.arraycopy(c, 0, u, 0, len);
                u[len] = producer;
                if (this.observers.compareAndSet(c, u)) {
                    return true;
                }
            }
        }
        
        void remove(final InnerDisposable<T> producer) {
            while (true) {
                final InnerDisposable[] c = this.observers.get();
                final int len = c.length;
                if (len == 0) {
                    return;
                }
                int j = -1;
                for (int i = 0; i < len; ++i) {
                    if (c[i].equals(producer)) {
                        j = i;
                        break;
                    }
                }
                if (j < 0) {
                    return;
                }
                InnerDisposable[] u;
                if (len == 1) {
                    u = ReplayObserver.EMPTY;
                }
                else {
                    u = new InnerDisposable[len - 1];
                    System.arraycopy(c, 0, u, 0, j);
                    System.arraycopy(c, j + 1, u, j, len - j - 1);
                }
                if (this.observers.compareAndSet(c, u)) {
                    return;
                }
            }
        }
        
        @Override
        public void onSubscribe(final Disposable p) {
            if (DisposableHelper.setOnce(this, p)) {
                this.replay();
            }
        }
        
        @Override
        public void onNext(final T t) {
            if (!this.done) {
                this.buffer.next(t);
                this.replay();
            }
        }
        
        @Override
        public void onError(final Throwable e) {
            if (!this.done) {
                this.done = true;
                this.buffer.error(e);
                this.replayFinal();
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
                this.replayFinal();
            }
        }
        
        void replay() {
            final InnerDisposable[] array;
            final InnerDisposable<T>[] a = array = this.observers.get();
            for (final InnerDisposable<T> rp : array) {
                this.buffer.replay(rp);
            }
        }
        
        void replayFinal() {
            final InnerDisposable[] array;
            final InnerDisposable<T>[] a = array = this.observers.getAndSet(ReplayObserver.TERMINATED);
            for (final InnerDisposable<T> rp : array) {
                this.buffer.replay(rp);
            }
        }
        
        static {
            EMPTY = new InnerDisposable[0];
            TERMINATED = new InnerDisposable[0];
        }
    }
    
    static final class InnerDisposable<T> extends AtomicInteger implements Disposable
    {
        private static final long serialVersionUID = 2728361546769921047L;
        final ReplayObserver<T> parent;
        final Observer<? super T> child;
        Object index;
        volatile boolean cancelled;
        
        InnerDisposable(final ReplayObserver<T> parent, final Observer<? super T> child) {
            this.parent = parent;
            this.child = child;
        }
        
        @Override
        public boolean isDisposed() {
            return this.cancelled;
        }
        
        @Override
        public void dispose() {
            if (!this.cancelled) {
                this.cancelled = true;
                this.parent.remove(this);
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
        public void replay(final InnerDisposable<T> output) {
            if (output.getAndIncrement() != 0) {
                return;
            }
            final Observer<? super T> child = output.child;
            int missed = 1;
            while (!output.isDisposed()) {
                final int sourceIndex = this.size;
                final Integer destinationIndexObject = output.index();
                int destinationIndex;
                for (destinationIndex = ((destinationIndexObject != null) ? destinationIndexObject : 0); destinationIndex < sourceIndex; ++destinationIndex) {
                    final Object o = this.get(destinationIndex);
                    if (NotificationLite.accept(o, (Observer<? super Object>)child)) {
                        return;
                    }
                    if (output.isDisposed()) {
                        return;
                    }
                }
                output.index = destinationIndex;
                missed = output.addAndGet(-missed);
                if (missed == 0) {
                    return;
                }
            }
        }
    }
    
    static final class Node extends AtomicReference<Node>
    {
        private static final long serialVersionUID = 245354315435971818L;
        final Object value;
        
        Node(final Object value) {
            this.value = value;
        }
    }
    
    abstract static class BoundedReplayBuffer<T> extends AtomicReference<Node> implements ReplayBuffer<T>
    {
        private static final long serialVersionUID = 2346567790059478686L;
        Node tail;
        int size;
        final boolean eagerTruncate;
        
        BoundedReplayBuffer(final boolean eagerTruncate) {
            this.eagerTruncate = eagerTruncate;
            final Node n = new Node(null);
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
            --this.size;
            this.setFirst(next);
        }
        
        final void trimHead() {
            final Node head = this.get();
            if (head.value != null) {
                final Node n = new Node(null);
                n.lazySet(head.get());
                this.set(n);
            }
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
                final Node m = new Node(null);
                m.lazySet(n.get());
                n = m;
            }
            this.set(n);
        }
        
        @Override
        public final void next(final T value) {
            final Object o = this.enterTransform(NotificationLite.next(value));
            final Node n = new Node(o);
            this.addLast(n);
            this.truncate();
        }
        
        @Override
        public final void error(final Throwable e) {
            final Object o = this.enterTransform(NotificationLite.error(e));
            final Node n = new Node(o);
            this.addLast(n);
            this.truncateFinal();
        }
        
        @Override
        public final void complete() {
            final Object o = this.enterTransform(NotificationLite.complete());
            final Node n = new Node(o);
            this.addLast(n);
            this.truncateFinal();
        }
        
        @Override
        public final void replay(final InnerDisposable<T> output) {
            if (output.getAndIncrement() != 0) {
                return;
            }
            int missed = 1;
        Label_0010:
            while (true) {
                Node node = output.index();
                if (node == null) {
                    node = this.getHead();
                    output.index = node;
                }
                while (!output.isDisposed()) {
                    final Node v = node.get();
                    if (v != null) {
                        final Object o = this.leaveTransform(v.value);
                        if (NotificationLite.accept(o, (Observer<? super Object>)output.child)) {
                            output.index = null;
                            return;
                        }
                        node = v;
                    }
                    else {
                        output.index = node;
                        missed = output.addAndGet(-missed);
                        if (missed == 0) {
                            return;
                        }
                        continue Label_0010;
                    }
                }
                output.index = null;
            }
        }
        
        Object enterTransform(final Object value) {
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
        Object enterTransform(final Object value) {
            return new Timed(value, this.scheduler.now(this.unit), this.unit);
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
    
    static final class UnBoundedFactory implements BufferSupplier<Object>
    {
        @Override
        public ReplayBuffer<Object> call() {
            return new UnboundedReplayBuffer<Object>(16);
        }
    }
    
    static final class DisposeConsumer<R> implements Consumer<Disposable>
    {
        private final ObserverResourceWrapper<R> srw;
        
        DisposeConsumer(final ObserverResourceWrapper<R> srw) {
            this.srw = srw;
        }
        
        @Override
        public void accept(final Disposable r) {
            this.srw.setResource(r);
        }
    }
    
    static final class ReplayBufferSupplier<T> implements BufferSupplier<T>
    {
        final int bufferSize;
        final boolean eagerTruncate;
        
        ReplayBufferSupplier(final int bufferSize, final boolean eagerTruncate) {
            this.bufferSize = bufferSize;
            this.eagerTruncate = eagerTruncate;
        }
        
        @Override
        public ReplayBuffer<T> call() {
            return new SizeBoundReplayBuffer<T>(this.bufferSize, this.eagerTruncate);
        }
    }
    
    static final class ScheduledReplaySupplier<T> implements BufferSupplier<T>
    {
        private final int bufferSize;
        private final long maxAge;
        private final TimeUnit unit;
        private final Scheduler scheduler;
        final boolean eagerTruncate;
        
        ScheduledReplaySupplier(final int bufferSize, final long maxAge, final TimeUnit unit, final Scheduler scheduler, final boolean eagerTruncate) {
            this.bufferSize = bufferSize;
            this.maxAge = maxAge;
            this.unit = unit;
            this.scheduler = scheduler;
            this.eagerTruncate = eagerTruncate;
        }
        
        @Override
        public ReplayBuffer<T> call() {
            return new SizeAndTimeBoundReplayBuffer<T>(this.bufferSize, this.maxAge, this.unit, this.scheduler, this.eagerTruncate);
        }
    }
    
    static final class ReplaySource<T> implements ObservableSource<T>
    {
        private final AtomicReference<ReplayObserver<T>> curr;
        private final BufferSupplier<T> bufferFactory;
        
        ReplaySource(final AtomicReference<ReplayObserver<T>> curr, final BufferSupplier<T> bufferFactory) {
            this.curr = curr;
            this.bufferFactory = bufferFactory;
        }
        
        @Override
        public void subscribe(final Observer<? super T> child) {
            ReplayObserver<T> r;
            while (true) {
                r = this.curr.get();
                if (r != null) {
                    break;
                }
                final ReplayBuffer<T> buf = this.bufferFactory.call();
                final ReplayObserver<T> u = new ReplayObserver<T>(buf, this.curr);
                if (!this.curr.compareAndSet(null, u)) {
                    continue;
                }
                r = u;
                break;
            }
            final InnerDisposable<T> inner = new InnerDisposable<T>(r, child);
            child.onSubscribe(inner);
            r.add(inner);
            if (inner.isDisposed()) {
                r.remove(inner);
                return;
            }
            r.buffer.replay(inner);
        }
    }
    
    static final class MulticastReplay<R, U> extends Observable<R>
    {
        private final Supplier<? extends ConnectableObservable<U>> connectableFactory;
        private final Function<? super Observable<U>, ? extends ObservableSource<R>> selector;
        
        MulticastReplay(final Supplier<? extends ConnectableObservable<U>> connectableFactory, final Function<? super Observable<U>, ? extends ObservableSource<R>> selector) {
            this.connectableFactory = connectableFactory;
            this.selector = selector;
        }
        
        @Override
        protected void subscribeActual(final Observer<? super R> child) {
            ConnectableObservable<U> co;
            ObservableSource<R> observable;
            try {
                co = Objects.requireNonNull((ConnectableObservable<U>)this.connectableFactory.get(), "The connectableFactory returned a null ConnectableObservable");
                observable = Objects.requireNonNull((ObservableSource<R>)this.selector.apply(co), "The selector returned a null ObservableSource");
            }
            catch (final Throwable e) {
                Exceptions.throwIfFatal(e);
                EmptyDisposable.error(e, child);
                return;
            }
            final ObserverResourceWrapper<R> srw = new ObserverResourceWrapper<R>(child);
            observable.subscribe(srw);
            co.connect(new DisposeConsumer<Object>(srw));
        }
    }
    
    interface ReplayBuffer<T>
    {
        void next(final T value);
        
        void error(final Throwable e);
        
        void complete();
        
        void replay(final InnerDisposable<T> output);
    }
    
    interface BufferSupplier<T>
    {
        ReplayBuffer<T> call();
    }
}
