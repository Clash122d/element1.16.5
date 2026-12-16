// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.processors;

import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.List;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.util.BackpressureHelper;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicInteger;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.annotations.Nullable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.plugins.RxJavaPlugins;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.util.ExceptionHelper;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscription;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscriber;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Scheduler;
import java.util.concurrent.TimeUnit;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.functions.ObjectHelper;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.annotations.NonNull;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.annotations.CheckReturnValue;
import java.util.concurrent.atomic.AtomicReference;

public final class ReplayProcessor<T> extends FlowableProcessor<T>
{
    private static final Object[] EMPTY_ARRAY;
    final ReplayBuffer<T> buffer;
    boolean done;
    final AtomicReference<ReplaySubscription<T>[]> subscribers;
    static final ReplaySubscription[] EMPTY;
    static final ReplaySubscription[] TERMINATED;
    
    @CheckReturnValue
    @NonNull
    public static <T> ReplayProcessor<T> create() {
        return new ReplayProcessor<T>(new UnboundedReplayBuffer<T>(16));
    }
    
    @CheckReturnValue
    @NonNull
    public static <T> ReplayProcessor<T> create(final int capacityHint) {
        ObjectHelper.verifyPositive(capacityHint, "capacityHint");
        return new ReplayProcessor<T>(new UnboundedReplayBuffer<T>(capacityHint));
    }
    
    @CheckReturnValue
    @NonNull
    public static <T> ReplayProcessor<T> createWithSize(final int maxSize) {
        ObjectHelper.verifyPositive(maxSize, "maxSize");
        return new ReplayProcessor<T>(new SizeBoundReplayBuffer<T>(maxSize));
    }
    
    @CheckReturnValue
    static <T> ReplayProcessor<T> createUnbounded() {
        return new ReplayProcessor<T>(new SizeBoundReplayBuffer<T>(Integer.MAX_VALUE));
    }
    
    @CheckReturnValue
    @NonNull
    public static <T> ReplayProcessor<T> createWithTime(final long maxAge, @NonNull final TimeUnit unit, @NonNull final Scheduler scheduler) {
        ObjectHelper.verifyPositive(maxAge, "maxAge");
        Objects.requireNonNull(unit, "unit is null");
        Objects.requireNonNull(scheduler, "scheduler is null");
        return new ReplayProcessor<T>(new SizeAndTimeBoundReplayBuffer<T>(Integer.MAX_VALUE, maxAge, unit, scheduler));
    }
    
    @CheckReturnValue
    @NonNull
    public static <T> ReplayProcessor<T> createWithTimeAndSize(final long maxAge, @NonNull final TimeUnit unit, @NonNull final Scheduler scheduler, final int maxSize) {
        ObjectHelper.verifyPositive(maxSize, "maxSize");
        ObjectHelper.verifyPositive(maxAge, "maxAge");
        Objects.requireNonNull(unit, "unit is null");
        Objects.requireNonNull(scheduler, "scheduler is null");
        return new ReplayProcessor<T>(new SizeAndTimeBoundReplayBuffer<T>(maxSize, maxAge, unit, scheduler));
    }
    
    ReplayProcessor(final ReplayBuffer<T> buffer) {
        this.buffer = buffer;
        this.subscribers = new AtomicReference<ReplaySubscription<T>[]>(ReplayProcessor.EMPTY);
    }
    
    @Override
    protected void subscribeActual(final Subscriber<? super T> s) {
        final ReplaySubscription<T> rs = new ReplaySubscription<T>(s, this);
        s.onSubscribe(rs);
        if (this.add(rs) && rs.cancelled) {
            this.remove(rs);
            return;
        }
        this.buffer.replay(rs);
    }
    
    @Override
    public void onSubscribe(final Subscription s) {
        if (this.done) {
            s.cancel();
            return;
        }
        s.request(Long.MAX_VALUE);
    }
    
    @Override
    public void onNext(final T t) {
        ExceptionHelper.nullCheck(t, "onNext called with a null value.");
        if (this.done) {
            return;
        }
        final ReplayBuffer<T> b = this.buffer;
        b.next(t);
        for (final ReplaySubscription<T> rs : this.subscribers.get()) {
            b.replay(rs);
        }
    }
    
    @Override
    public void onError(final Throwable t) {
        ExceptionHelper.nullCheck(t, "onError called with a null Throwable.");
        if (this.done) {
            RxJavaPlugins.onError(t);
            return;
        }
        this.done = true;
        final ReplayBuffer<T> b = this.buffer;
        b.error(t);
        for (final ReplaySubscription<T> rs : this.subscribers.getAndSet(ReplayProcessor.TERMINATED)) {
            b.replay(rs);
        }
    }
    
    @Override
    public void onComplete() {
        if (this.done) {
            return;
        }
        this.done = true;
        final ReplayBuffer<T> b = this.buffer;
        b.complete();
        for (final ReplaySubscription<T> rs : this.subscribers.getAndSet(ReplayProcessor.TERMINATED)) {
            b.replay(rs);
        }
    }
    
    @CheckReturnValue
    @Override
    public boolean hasSubscribers() {
        return this.subscribers.get().length != 0;
    }
    
    @CheckReturnValue
    int subscriberCount() {
        return this.subscribers.get().length;
    }
    
    @CheckReturnValue
    @Nullable
    @Override
    public Throwable getThrowable() {
        final ReplayBuffer<T> b = this.buffer;
        if (b.isDone()) {
            return b.getError();
        }
        return null;
    }
    
    public void cleanupBuffer() {
        this.buffer.trimHead();
    }
    
    @CheckReturnValue
    public T getValue() {
        return this.buffer.getValue();
    }
    
    @CheckReturnValue
    public Object[] getValues() {
        final T[] a = (T[])ReplayProcessor.EMPTY_ARRAY;
        final T[] b = this.getValues(a);
        if (b == ReplayProcessor.EMPTY_ARRAY) {
            return new Object[0];
        }
        return b;
    }
    
    @CheckReturnValue
    public T[] getValues(final T[] array) {
        return this.buffer.getValues(array);
    }
    
    @CheckReturnValue
    @Override
    public boolean hasComplete() {
        final ReplayBuffer<T> b = this.buffer;
        return b.isDone() && b.getError() == null;
    }
    
    @CheckReturnValue
    @Override
    public boolean hasThrowable() {
        final ReplayBuffer<T> b = this.buffer;
        return b.isDone() && b.getError() != null;
    }
    
    @CheckReturnValue
    public boolean hasValue() {
        return this.buffer.size() != 0;
    }
    
    @CheckReturnValue
    int size() {
        return this.buffer.size();
    }
    
    boolean add(final ReplaySubscription<T> rs) {
        while (true) {
            final ReplaySubscription<T>[] a = this.subscribers.get();
            if (a == ReplayProcessor.TERMINATED) {
                return false;
            }
            final int len = a.length;
            final ReplaySubscription<T>[] b = new ReplaySubscription[len + 1];
            System.arraycopy(a, 0, b, 0, len);
            b[len] = rs;
            if (this.subscribers.compareAndSet(a, b)) {
                return true;
            }
        }
    }
    
    void remove(final ReplaySubscription<T> rs) {
        while (true) {
            final ReplaySubscription<T>[] a = this.subscribers.get();
            if (a == ReplayProcessor.TERMINATED || a == ReplayProcessor.EMPTY) {
                return;
            }
            final int len = a.length;
            int j = -1;
            for (int i = 0; i < len; ++i) {
                if (a[i] == rs) {
                    j = i;
                    break;
                }
            }
            if (j < 0) {
                return;
            }
            ReplaySubscription<T>[] b;
            if (len == 1) {
                b = ReplayProcessor.EMPTY;
            }
            else {
                b = new ReplaySubscription[len - 1];
                System.arraycopy(a, 0, b, 0, j);
                System.arraycopy(a, j + 1, b, j, len - j - 1);
            }
            if (this.subscribers.compareAndSet(a, b)) {
                return;
            }
        }
    }
    
    static {
        EMPTY_ARRAY = new Object[0];
        EMPTY = new ReplaySubscription[0];
        TERMINATED = new ReplaySubscription[0];
    }
    
    static final class ReplaySubscription<T> extends AtomicInteger implements Subscription
    {
        private static final long serialVersionUID = 466549804534799122L;
        final Subscriber<? super T> downstream;
        final ReplayProcessor<T> state;
        Object index;
        final AtomicLong requested;
        volatile boolean cancelled;
        long emitted;
        
        ReplaySubscription(final Subscriber<? super T> actual, final ReplayProcessor<T> state) {
            this.downstream = actual;
            this.state = state;
            this.requested = new AtomicLong();
        }
        
        @Override
        public void request(final long n) {
            if (SubscriptionHelper.validate(n)) {
                BackpressureHelper.add(this.requested, n);
                this.state.buffer.replay(this);
            }
        }
        
        @Override
        public void cancel() {
            if (!this.cancelled) {
                this.cancelled = true;
                this.state.remove(this);
            }
        }
    }
    
    static final class UnboundedReplayBuffer<T> implements ReplayBuffer<T>
    {
        final List<T> buffer;
        Throwable error;
        volatile boolean done;
        volatile int size;
        
        UnboundedReplayBuffer(final int capacityHint) {
            this.buffer = new ArrayList<T>(capacityHint);
        }
        
        @Override
        public void next(final T value) {
            this.buffer.add(value);
            ++this.size;
        }
        
        @Override
        public void error(final Throwable ex) {
            this.error = ex;
            this.done = true;
        }
        
        @Override
        public void complete() {
            this.done = true;
        }
        
        @Override
        public void trimHead() {
        }
        
        @Nullable
        @Override
        public T getValue() {
            final int s = this.size;
            if (s == 0) {
                return null;
            }
            return this.buffer.get(s - 1);
        }
        
        @Override
        public T[] getValues(T[] array) {
            final int s = this.size;
            if (s == 0) {
                if (array.length != 0) {
                    array[0] = null;
                }
                return array;
            }
            final List<T> b = this.buffer;
            if (array.length < s) {
                array = (T[])Array.newInstance(array.getClass().getComponentType(), s);
            }
            for (int i = 0; i < s; ++i) {
                array[i] = b.get(i);
            }
            if (array.length > s) {
                array[s] = null;
            }
            return array;
        }
        
        @Override
        public void replay(final ReplaySubscription<T> rs) {
            if (rs.getAndIncrement() != 0) {
                return;
            }
            int missed = 1;
            final List<T> b = this.buffer;
            final Subscriber<? super T> a = rs.downstream;
            final Integer indexObject = (Integer)rs.index;
            int index;
            if (indexObject != null) {
                index = indexObject;
            }
            else {
                index = 0;
                rs.index = 0;
            }
            long e = rs.emitted;
            while (true) {
                long r;
                for (r = rs.requested.get(); e != r; ++e) {
                    if (rs.cancelled) {
                        rs.index = null;
                        return;
                    }
                    final boolean d = this.done;
                    final int s = this.size;
                    if (d && index == s) {
                        rs.index = null;
                        rs.cancelled = true;
                        final Throwable ex = this.error;
                        if (ex == null) {
                            a.onComplete();
                        }
                        else {
                            a.onError(ex);
                        }
                        return;
                    }
                    if (index == s) {
                        break;
                    }
                    a.onNext(b.get(index));
                    ++index;
                }
                if (e == r) {
                    if (rs.cancelled) {
                        rs.index = null;
                        return;
                    }
                    final boolean d = this.done;
                    final int s = this.size;
                    if (d && index == s) {
                        rs.index = null;
                        rs.cancelled = true;
                        final Throwable ex = this.error;
                        if (ex == null) {
                            a.onComplete();
                        }
                        else {
                            a.onError(ex);
                        }
                        return;
                    }
                }
                rs.index = index;
                rs.emitted = e;
                missed = rs.addAndGet(-missed);
                if (missed == 0) {
                    return;
                }
            }
        }
        
        @Override
        public int size() {
            return this.size;
        }
        
        @Override
        public boolean isDone() {
            return this.done;
        }
        
        @Override
        public Throwable getError() {
            return this.error;
        }
    }
    
    static final class Node<T> extends AtomicReference<Node<T>>
    {
        private static final long serialVersionUID = 6404226426336033100L;
        final T value;
        
        Node(final T value) {
            this.value = value;
        }
    }
    
    static final class TimedNode<T> extends AtomicReference<TimedNode<T>>
    {
        private static final long serialVersionUID = 6404226426336033100L;
        final T value;
        final long time;
        
        TimedNode(final T value, final long time) {
            this.value = value;
            this.time = time;
        }
    }
    
    static final class SizeBoundReplayBuffer<T> implements ReplayBuffer<T>
    {
        final int maxSize;
        int size;
        volatile Node<T> head;
        Node<T> tail;
        Throwable error;
        volatile boolean done;
        
        SizeBoundReplayBuffer(final int maxSize) {
            this.maxSize = maxSize;
            final Node<T> h = new Node<T>(null);
            this.tail = h;
            this.head = h;
        }
        
        void trim() {
            if (this.size > this.maxSize) {
                --this.size;
                final Node<T> h = this.head;
                this.head = (Node)h.get();
            }
        }
        
        @Override
        public void next(final T value) {
            final Node<T> n = new Node<T>(value);
            final Node<T> t = this.tail;
            this.tail = n;
            ++this.size;
            t.set((Node<T>)n);
            this.trim();
        }
        
        @Override
        public void error(final Throwable ex) {
            this.error = ex;
            this.trimHead();
            this.done = true;
        }
        
        @Override
        public void complete() {
            this.trimHead();
            this.done = true;
        }
        
        @Override
        public void trimHead() {
            if (this.head.value != null) {
                final Node<T> n = new Node<T>(null);
                n.lazySet(this.head.get());
                this.head = n;
            }
        }
        
        @Override
        public boolean isDone() {
            return this.done;
        }
        
        @Override
        public Throwable getError() {
            return this.error;
        }
        
        @Override
        public T getValue() {
            Node<T> h = this.head;
            while (true) {
                final Node<T> n = (Node<T>)h.get();
                if (n == null) {
                    break;
                }
                h = n;
            }
            return h.value;
        }
        
        @Override
        public T[] getValues(T[] array) {
            int s = 0;
            Node<T> h2;
            Node<T> h = h2 = this.head;
            while (true) {
                final Node<T> next = (Node<T>)h2.get();
                if (next == null) {
                    break;
                }
                ++s;
                h2 = next;
            }
            if (array.length < s) {
                array = (T[])Array.newInstance(array.getClass().getComponentType(), s);
            }
            for (int j = 0; j < s; ++j) {
                h = (Node)h.get();
                array[j] = h.value;
            }
            if (array.length > s) {
                array[s] = null;
            }
            return array;
        }
        
        @Override
        public void replay(final ReplaySubscription<T> rs) {
            if (rs.getAndIncrement() != 0) {
                return;
            }
            int missed = 1;
            final Subscriber<? super T> a = rs.downstream;
            Node<T> index = (Node<T>)rs.index;
            if (index == null) {
                index = this.head;
            }
            long e = rs.emitted;
            while (true) {
                long r;
                Node<T> next;
                for (r = rs.requested.get(); e != r; ++e, index = next) {
                    if (rs.cancelled) {
                        rs.index = null;
                        return;
                    }
                    final boolean d = this.done;
                    next = (Node)index.get();
                    final boolean empty = next == null;
                    if (d && empty) {
                        rs.index = null;
                        rs.cancelled = true;
                        final Throwable ex = this.error;
                        if (ex == null) {
                            a.onComplete();
                        }
                        else {
                            a.onError(ex);
                        }
                        return;
                    }
                    if (empty) {
                        break;
                    }
                    a.onNext(next.value);
                }
                if (e == r) {
                    if (rs.cancelled) {
                        rs.index = null;
                        return;
                    }
                    final boolean d = this.done;
                    if (d && index.get() == null) {
                        rs.index = null;
                        rs.cancelled = true;
                        final Throwable ex2 = this.error;
                        if (ex2 == null) {
                            a.onComplete();
                        }
                        else {
                            a.onError(ex2);
                        }
                        return;
                    }
                }
                rs.index = index;
                rs.emitted = e;
                missed = rs.addAndGet(-missed);
                if (missed == 0) {
                    return;
                }
            }
        }
        
        @Override
        public int size() {
            int s = 0;
            Node<T> h = this.head;
            while (s != Integer.MAX_VALUE) {
                final Node<T> next = (Node<T>)h.get();
                if (next == null) {
                    break;
                }
                ++s;
                h = next;
            }
            return s;
        }
    }
    
    static final class SizeAndTimeBoundReplayBuffer<T> implements ReplayBuffer<T>
    {
        final int maxSize;
        final long maxAge;
        final TimeUnit unit;
        final Scheduler scheduler;
        int size;
        volatile TimedNode<T> head;
        TimedNode<T> tail;
        Throwable error;
        volatile boolean done;
        
        SizeAndTimeBoundReplayBuffer(final int maxSize, final long maxAge, final TimeUnit unit, final Scheduler scheduler) {
            this.maxSize = maxSize;
            this.maxAge = maxAge;
            this.unit = unit;
            this.scheduler = scheduler;
            final TimedNode<T> h = new TimedNode<T>(null, 0L);
            this.tail = h;
            this.head = h;
        }
        
        void trim() {
            if (this.size > this.maxSize) {
                --this.size;
                final TimedNode<T> h = this.head;
                this.head = (TimedNode)h.get();
            }
            final long limit = this.scheduler.now(this.unit) - this.maxAge;
            TimedNode<T> h2 = this.head;
            while (this.size > 1) {
                final TimedNode<T> next = (TimedNode<T>)h2.get();
                if (next.time > limit) {
                    this.head = h2;
                    return;
                }
                h2 = next;
                --this.size;
            }
            this.head = h2;
        }
        
        void trimFinal() {
            final long limit = this.scheduler.now(this.unit) - this.maxAge;
            TimedNode<T> h = this.head;
            while (true) {
                final TimedNode<T> next = (TimedNode<T>)h.get();
                if (next == null) {
                    if (h.value != null) {
                        this.head = new TimedNode<T>(null, 0L);
                        break;
                    }
                    this.head = h;
                    break;
                }
                else if (next.time > limit) {
                    if (h.value != null) {
                        final TimedNode<T> n = new TimedNode<T>(null, 0L);
                        n.lazySet(h.get());
                        this.head = n;
                        break;
                    }
                    this.head = h;
                    break;
                }
                else {
                    h = next;
                }
            }
        }
        
        @Override
        public void trimHead() {
            if (this.head.value != null) {
                final TimedNode<T> n = new TimedNode<T>(null, 0L);
                n.lazySet(this.head.get());
                this.head = n;
            }
        }
        
        @Override
        public void next(final T value) {
            final TimedNode<T> n = new TimedNode<T>(value, this.scheduler.now(this.unit));
            final TimedNode<T> t = this.tail;
            this.tail = n;
            ++this.size;
            t.set((TimedNode<T>)n);
            this.trim();
        }
        
        @Override
        public void error(final Throwable ex) {
            this.trimFinal();
            this.error = ex;
            this.done = true;
        }
        
        @Override
        public void complete() {
            this.trimFinal();
            this.done = true;
        }
        
        @Nullable
        @Override
        public T getValue() {
            TimedNode<T> h = this.head;
            while (true) {
                final TimedNode<T> next = (TimedNode<T>)h.get();
                if (next == null) {
                    break;
                }
                h = next;
            }
            final long limit = this.scheduler.now(this.unit) - this.maxAge;
            if (h.time < limit) {
                return null;
            }
            return h.value;
        }
        
        @Override
        public T[] getValues(T[] array) {
            TimedNode<T> h = this.getHead();
            final int s = this.size(h);
            if (s == 0) {
                if (array.length != 0) {
                    array[0] = null;
                }
            }
            else {
                if (array.length < s) {
                    array = (T[])Array.newInstance(array.getClass().getComponentType(), s);
                }
                TimedNode<T> next;
                for (int i = 0; i != s; ++i, h = next) {
                    next = (TimedNode)h.get();
                    array[i] = next.value;
                }
                if (array.length > s) {
                    array[s] = null;
                }
            }
            return array;
        }
        
        TimedNode<T> getHead() {
            TimedNode<T> index = this.head;
            final long limit = this.scheduler.now(this.unit) - this.maxAge;
            for (TimedNode<T> next = (TimedNode<T>)index.get(); next != null; next = (TimedNode)index.get()) {
                final long ts = next.time;
                if (ts > limit) {
                    break;
                }
                index = next;
            }
            return index;
        }
        
        @Override
        public void replay(final ReplaySubscription<T> rs) {
            if (rs.getAndIncrement() != 0) {
                return;
            }
            int missed = 1;
            final Subscriber<? super T> a = rs.downstream;
            TimedNode<T> index = (TimedNode<T>)rs.index;
            if (index == null) {
                index = this.getHead();
            }
            long e = rs.emitted;
            while (true) {
                long r;
                TimedNode<T> next;
                for (r = rs.requested.get(); e != r; ++e, index = next) {
                    if (rs.cancelled) {
                        rs.index = null;
                        return;
                    }
                    final boolean d = this.done;
                    next = (TimedNode)index.get();
                    final boolean empty = next == null;
                    if (d && empty) {
                        rs.index = null;
                        rs.cancelled = true;
                        final Throwable ex = this.error;
                        if (ex == null) {
                            a.onComplete();
                        }
                        else {
                            a.onError(ex);
                        }
                        return;
                    }
                    if (empty) {
                        break;
                    }
                    a.onNext(next.value);
                }
                if (e == r) {
                    if (rs.cancelled) {
                        rs.index = null;
                        return;
                    }
                    final boolean d = this.done;
                    if (d && index.get() == null) {
                        rs.index = null;
                        rs.cancelled = true;
                        final Throwable ex2 = this.error;
                        if (ex2 == null) {
                            a.onComplete();
                        }
                        else {
                            a.onError(ex2);
                        }
                        return;
                    }
                }
                rs.index = index;
                rs.emitted = e;
                missed = rs.addAndGet(-missed);
                if (missed == 0) {
                    return;
                }
            }
        }
        
        @Override
        public int size() {
            return this.size(this.getHead());
        }
        
        int size(TimedNode<T> h) {
            int s;
            TimedNode<T> next;
            for (s = 0; s != Integer.MAX_VALUE; ++s, h = next) {
                next = (TimedNode)h.get();
                if (next == null) {
                    break;
                }
            }
            return s;
        }
        
        @Override
        public Throwable getError() {
            return this.error;
        }
        
        @Override
        public boolean isDone() {
            return this.done;
        }
    }
    
    interface ReplayBuffer<T>
    {
        void next(final T value);
        
        void error(final Throwable ex);
        
        void complete();
        
        void replay(final ReplaySubscription<T> rs);
        
        int size();
        
        @Nullable
        T getValue();
        
        T[] getValues(final T[] array);
        
        boolean isDone();
        
        Throwable getError();
        
        void trimHead();
    }
}
