// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.subjects;

import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.annotations.Nullable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.util.NotificationLite;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.plugins.RxJavaPlugins;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.util.ExceptionHelper;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.disposables.Disposable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Observer;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Scheduler;
import java.util.concurrent.TimeUnit;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.functions.ObjectHelper;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.annotations.NonNull;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.annotations.CheckReturnValue;
import java.util.concurrent.atomic.AtomicReference;

public final class ReplaySubject<T> extends Subject<T>
{
    final ReplayBuffer<T> buffer;
    final AtomicReference<ReplayDisposable<T>[]> observers;
    static final ReplayDisposable[] EMPTY;
    static final ReplayDisposable[] TERMINATED;
    boolean done;
    private static final Object[] EMPTY_ARRAY;
    
    @CheckReturnValue
    @NonNull
    public static <T> ReplaySubject<T> create() {
        return new ReplaySubject<T>(new UnboundedReplayBuffer<T>(16));
    }
    
    @CheckReturnValue
    @NonNull
    public static <T> ReplaySubject<T> create(final int capacityHint) {
        ObjectHelper.verifyPositive(capacityHint, "capacityHint");
        return new ReplaySubject<T>(new UnboundedReplayBuffer<T>(capacityHint));
    }
    
    @CheckReturnValue
    @NonNull
    public static <T> ReplaySubject<T> createWithSize(final int maxSize) {
        ObjectHelper.verifyPositive(maxSize, "maxSize");
        return new ReplaySubject<T>(new SizeBoundReplayBuffer<T>(maxSize));
    }
    
    static <T> ReplaySubject<T> createUnbounded() {
        return new ReplaySubject<T>(new SizeBoundReplayBuffer<T>(Integer.MAX_VALUE));
    }
    
    @CheckReturnValue
    @NonNull
    public static <T> ReplaySubject<T> createWithTime(final long maxAge, @NonNull final TimeUnit unit, @NonNull final Scheduler scheduler) {
        ObjectHelper.verifyPositive(maxAge, "maxAge");
        Objects.requireNonNull(unit, "unit is null");
        Objects.requireNonNull(scheduler, "scheduler is null");
        return new ReplaySubject<T>(new SizeAndTimeBoundReplayBuffer<T>(Integer.MAX_VALUE, maxAge, unit, scheduler));
    }
    
    @CheckReturnValue
    @NonNull
    public static <T> ReplaySubject<T> createWithTimeAndSize(final long maxAge, @NonNull final TimeUnit unit, @NonNull final Scheduler scheduler, final int maxSize) {
        ObjectHelper.verifyPositive(maxSize, "maxSize");
        ObjectHelper.verifyPositive(maxAge, "maxAge");
        Objects.requireNonNull(unit, "unit is null");
        Objects.requireNonNull(scheduler, "scheduler is null");
        return new ReplaySubject<T>(new SizeAndTimeBoundReplayBuffer<T>(maxSize, maxAge, unit, scheduler));
    }
    
    ReplaySubject(final ReplayBuffer<T> buffer) {
        this.buffer = buffer;
        this.observers = new AtomicReference<ReplayDisposable<T>[]>(ReplaySubject.EMPTY);
    }
    
    @Override
    protected void subscribeActual(final Observer<? super T> observer) {
        final ReplayDisposable<T> rs = new ReplayDisposable<T>(observer, this);
        observer.onSubscribe(rs);
        if (this.add(rs) && rs.cancelled) {
            this.remove(rs);
            return;
        }
        this.buffer.replay(rs);
    }
    
    @Override
    public void onSubscribe(final Disposable d) {
        if (this.done) {
            d.dispose();
        }
    }
    
    @Override
    public void onNext(final T t) {
        ExceptionHelper.nullCheck(t, "onNext called with a null value.");
        if (this.done) {
            return;
        }
        final ReplayBuffer<T> b = this.buffer;
        b.add(t);
        for (final ReplayDisposable<T> rs : this.observers.get()) {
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
        final Object o = NotificationLite.error(t);
        final ReplayBuffer<T> b = this.buffer;
        b.addFinal(o);
        for (final ReplayDisposable<T> rs : this.terminate(o)) {
            b.replay(rs);
        }
    }
    
    @Override
    public void onComplete() {
        if (this.done) {
            return;
        }
        this.done = true;
        final Object o = NotificationLite.complete();
        final ReplayBuffer<T> b = this.buffer;
        b.addFinal(o);
        for (final ReplayDisposable<T> rs : this.terminate(o)) {
            b.replay(rs);
        }
    }
    
    @CheckReturnValue
    @Override
    public boolean hasObservers() {
        return this.observers.get().length != 0;
    }
    
    @CheckReturnValue
    int observerCount() {
        return this.observers.get().length;
    }
    
    @CheckReturnValue
    @Nullable
    @Override
    public Throwable getThrowable() {
        final Object o = this.buffer.get();
        if (NotificationLite.isError(o)) {
            return NotificationLite.getError(o);
        }
        return null;
    }
    
    @CheckReturnValue
    @Nullable
    public T getValue() {
        return this.buffer.getValue();
    }
    
    public void cleanupBuffer() {
        this.buffer.trimHead();
    }
    
    @CheckReturnValue
    public Object[] getValues() {
        final T[] a = (T[])ReplaySubject.EMPTY_ARRAY;
        final T[] b = this.getValues(a);
        if (b == ReplaySubject.EMPTY_ARRAY) {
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
        final Object o = this.buffer.get();
        return NotificationLite.isComplete(o);
    }
    
    @CheckReturnValue
    @Override
    public boolean hasThrowable() {
        final Object o = this.buffer.get();
        return NotificationLite.isError(o);
    }
    
    @CheckReturnValue
    public boolean hasValue() {
        return this.buffer.size() != 0;
    }
    
    @CheckReturnValue
    int size() {
        return this.buffer.size();
    }
    
    boolean add(final ReplayDisposable<T> rs) {
        while (true) {
            final ReplayDisposable<T>[] a = this.observers.get();
            if (a == ReplaySubject.TERMINATED) {
                return false;
            }
            final int len = a.length;
            final ReplayDisposable<T>[] b = new ReplayDisposable[len + 1];
            System.arraycopy(a, 0, b, 0, len);
            b[len] = rs;
            if (this.observers.compareAndSet(a, b)) {
                return true;
            }
        }
    }
    
    void remove(final ReplayDisposable<T> rs) {
        while (true) {
            final ReplayDisposable<T>[] a = this.observers.get();
            if (a == ReplaySubject.TERMINATED || a == ReplaySubject.EMPTY) {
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
            ReplayDisposable<T>[] b;
            if (len == 1) {
                b = ReplaySubject.EMPTY;
            }
            else {
                b = new ReplayDisposable[len - 1];
                System.arraycopy(a, 0, b, 0, j);
                System.arraycopy(a, j + 1, b, j, len - j - 1);
            }
            if (this.observers.compareAndSet(a, b)) {
                return;
            }
        }
    }
    
    ReplayDisposable<T>[] terminate(final Object terminalValue) {
        this.buffer.compareAndSet(null, terminalValue);
        return this.observers.getAndSet(ReplaySubject.TERMINATED);
    }
    
    static {
        EMPTY = new ReplayDisposable[0];
        TERMINATED = new ReplayDisposable[0];
        EMPTY_ARRAY = new Object[0];
    }
    
    static final class ReplayDisposable<T> extends AtomicInteger implements Disposable
    {
        private static final long serialVersionUID = 466549804534799122L;
        final Observer<? super T> downstream;
        final ReplaySubject<T> state;
        Object index;
        volatile boolean cancelled;
        
        ReplayDisposable(final Observer<? super T> actual, final ReplaySubject<T> state) {
            this.downstream = actual;
            this.state = state;
        }
        
        @Override
        public void dispose() {
            if (!this.cancelled) {
                this.cancelled = true;
                this.state.remove(this);
            }
        }
        
        @Override
        public boolean isDisposed() {
            return this.cancelled;
        }
    }
    
    static final class UnboundedReplayBuffer<T> extends AtomicReference<Object> implements ReplayBuffer<T>
    {
        private static final long serialVersionUID = -733876083048047795L;
        final List<Object> buffer;
        volatile boolean done;
        volatile int size;
        
        UnboundedReplayBuffer(final int capacityHint) {
            this.buffer = new ArrayList<Object>(capacityHint);
        }
        
        @Override
        public void add(final T value) {
            this.buffer.add(value);
            ++this.size;
        }
        
        @Override
        public void addFinal(final Object notificationLite) {
            this.buffer.add(notificationLite);
            this.trimHead();
            ++this.size;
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
            final List<Object> b = this.buffer;
            final Object o = b.get(s - 1);
            if (!NotificationLite.isComplete(o) && !NotificationLite.isError(o)) {
                return (T)o;
            }
            if (s == 1) {
                return null;
            }
            return (T)b.get(s - 2);
        }
        
        @Override
        public T[] getValues(T[] array) {
            int s = this.size;
            if (s == 0) {
                if (array.length != 0) {
                    array[0] = null;
                }
                return array;
            }
            final List<Object> b = this.buffer;
            final Object o = b.get(s - 1);
            if ((NotificationLite.isComplete(o) || NotificationLite.isError(o)) && --s == 0) {
                if (array.length != 0) {
                    array[0] = null;
                }
                return array;
            }
            if (array.length < s) {
                array = (T[])Array.newInstance(array.getClass().getComponentType(), s);
            }
            for (int i = 0; i < s; ++i) {
                array[i] = (T)b.get(i);
            }
            if (array.length > s) {
                array[s] = null;
            }
            return array;
        }
        
        @Override
        public void replay(final ReplayDisposable<T> rs) {
            if (rs.getAndIncrement() != 0) {
                return;
            }
            int missed = 1;
            final List<Object> b = this.buffer;
            final Observer<? super T> a = rs.downstream;
            final Integer indexObject = (Integer)rs.index;
            int index;
            if (indexObject != null) {
                index = indexObject;
            }
            else {
                index = 0;
                rs.index = 0;
            }
            while (!rs.cancelled) {
                for (int s = this.size; s != index; ++index) {
                    if (rs.cancelled) {
                        rs.index = null;
                        return;
                    }
                    final Object o = b.get(index);
                    if (this.done && index + 1 == s) {
                        s = this.size;
                        if (index + 1 == s) {
                            if (NotificationLite.isComplete(o)) {
                                a.onComplete();
                            }
                            else {
                                a.onError(NotificationLite.getError(o));
                            }
                            rs.index = null;
                            rs.cancelled = true;
                            return;
                        }
                    }
                    a.onNext((Object)o);
                }
                if (index != this.size) {
                    continue;
                }
                rs.index = index;
                missed = rs.addAndGet(-missed);
                if (missed == 0) {
                    return;
                }
            }
            rs.index = null;
        }
        
        @Override
        public int size() {
            final int s = this.size;
            if (s == 0) {
                return 0;
            }
            final Object o = this.buffer.get(s - 1);
            if (NotificationLite.isComplete(o) || NotificationLite.isError(o)) {
                return s - 1;
            }
            return s;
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
    
    static final class SizeBoundReplayBuffer<T> extends AtomicReference<Object> implements ReplayBuffer<T>
    {
        private static final long serialVersionUID = 1107649250281456395L;
        final int maxSize;
        int size;
        volatile Node<Object> head;
        Node<Object> tail;
        volatile boolean done;
        
        SizeBoundReplayBuffer(final int maxSize) {
            this.maxSize = maxSize;
            final Node<Object> h = new Node<Object>(null);
            this.tail = h;
            this.head = h;
        }
        
        void trim() {
            if (this.size > this.maxSize) {
                --this.size;
                final Node<Object> h = this.head;
                this.head = h.get();
            }
        }
        
        @Override
        public void add(final T value) {
            final Node<Object> n = new Node<Object>(value);
            final Node<Object> t = this.tail;
            this.tail = n;
            ++this.size;
            t.set(n);
            this.trim();
        }
        
        @Override
        public void addFinal(final Object notificationLite) {
            final Node<Object> n = new Node<Object>(notificationLite);
            final Node<Object> t = this.tail;
            this.tail = n;
            ++this.size;
            t.lazySet(n);
            this.trimHead();
            this.done = true;
        }
        
        @Override
        public void trimHead() {
            final Node<Object> h = this.head;
            if (h.value != null) {
                final Node<Object> n = new Node<Object>(null);
                n.lazySet(h.get());
                this.head = n;
            }
        }
        
        @Nullable
        @Override
        public T getValue() {
            Node<Object> prev = null;
            Node<Object> h = this.head;
            while (true) {
                final Node<Object> next = h.get();
                if (next == null) {
                    break;
                }
                prev = h;
                h = next;
            }
            final Object v = h.value;
            if (v == null) {
                return null;
            }
            if (NotificationLite.isComplete(v) || NotificationLite.isError(v)) {
                return (T)prev.value;
            }
            return (T)v;
        }
        
        @Override
        public T[] getValues(T[] array) {
            Node<Object> h = this.head;
            final int s = this.size();
            if (s == 0) {
                if (array.length != 0) {
                    array[0] = null;
                }
            }
            else {
                if (array.length < s) {
                    array = (T[])Array.newInstance(array.getClass().getComponentType(), s);
                }
                Node<Object> next;
                for (int i = 0; i != s; ++i, h = next) {
                    next = h.get();
                    array[i] = (T)next.value;
                }
                if (array.length > s) {
                    array[s] = null;
                }
            }
            return array;
        }
        
        @Override
        public void replay(final ReplayDisposable<T> rs) {
            if (rs.getAndIncrement() != 0) {
                return;
            }
            int missed = 1;
            final Observer<? super T> a = rs.downstream;
            Node<Object> index = (Node<Object>)rs.index;
            if (index == null) {
                index = this.head;
            }
            while (!rs.cancelled) {
                final Node<Object> n = index.get();
                if (n == null) {
                    if (index.get() != null) {
                        continue;
                    }
                    rs.index = index;
                    missed = rs.addAndGet(-missed);
                    if (missed == 0) {
                        return;
                    }
                    continue;
                }
                else {
                    final Object o = n.value;
                    if (this.done && n.get() == null) {
                        if (NotificationLite.isComplete(o)) {
                            a.onComplete();
                        }
                        else {
                            a.onError(NotificationLite.getError(o));
                        }
                        rs.index = null;
                        rs.cancelled = true;
                        return;
                    }
                    a.onNext((Object)o);
                    index = n;
                }
            }
            rs.index = null;
        }
        
        @Override
        public int size() {
            int s = 0;
            Node<Object> h = this.head;
            while (s != Integer.MAX_VALUE) {
                final Node<Object> next = h.get();
                if (next == null) {
                    final Object o = h.value;
                    if (NotificationLite.isComplete(o) || NotificationLite.isError(o)) {
                        --s;
                        break;
                    }
                    break;
                }
                else {
                    ++s;
                    h = next;
                }
            }
            return s;
        }
    }
    
    static final class SizeAndTimeBoundReplayBuffer<T> extends AtomicReference<Object> implements ReplayBuffer<T>
    {
        private static final long serialVersionUID = -8056260896137901749L;
        final int maxSize;
        final long maxAge;
        final TimeUnit unit;
        final Scheduler scheduler;
        int size;
        volatile TimedNode<Object> head;
        TimedNode<Object> tail;
        volatile boolean done;
        
        SizeAndTimeBoundReplayBuffer(final int maxSize, final long maxAge, final TimeUnit unit, final Scheduler scheduler) {
            this.maxSize = maxSize;
            this.maxAge = maxAge;
            this.unit = unit;
            this.scheduler = scheduler;
            final TimedNode<Object> h = new TimedNode<Object>(null, 0L);
            this.tail = h;
            this.head = h;
        }
        
        void trim() {
            if (this.size > this.maxSize) {
                --this.size;
                final TimedNode<Object> h = this.head;
                this.head = h.get();
            }
            final long limit = this.scheduler.now(this.unit) - this.maxAge;
            TimedNode<Object> h2 = this.head;
            while (this.size > 1) {
                final TimedNode<Object> next = h2.get();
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
            TimedNode<Object> h = this.head;
            while (true) {
                final TimedNode<Object> next = h.get();
                if (next.get() == null) {
                    if (h.value != null) {
                        final TimedNode<Object> lasth = new TimedNode<Object>(null, 0L);
                        lasth.lazySet(h.get());
                        this.head = lasth;
                        break;
                    }
                    this.head = h;
                    break;
                }
                else if (next.time > limit) {
                    if (h.value != null) {
                        final TimedNode<Object> lasth = new TimedNode<Object>(null, 0L);
                        lasth.lazySet(h.get());
                        this.head = lasth;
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
        public void add(final T value) {
            final TimedNode<Object> n = new TimedNode<Object>(value, this.scheduler.now(this.unit));
            final TimedNode<Object> t = this.tail;
            this.tail = n;
            ++this.size;
            t.set(n);
            this.trim();
        }
        
        @Override
        public void addFinal(final Object notificationLite) {
            final TimedNode<Object> n = new TimedNode<Object>(notificationLite, Long.MAX_VALUE);
            final TimedNode<Object> t = this.tail;
            this.tail = n;
            ++this.size;
            t.lazySet(n);
            this.trimFinal();
            this.done = true;
        }
        
        @Override
        public void trimHead() {
            final TimedNode<Object> h = this.head;
            if (h.value != null) {
                final TimedNode<Object> n = new TimedNode<Object>(null, 0L);
                n.lazySet(h.get());
                this.head = n;
            }
        }
        
        @Nullable
        @Override
        public T getValue() {
            TimedNode<Object> prev = null;
            TimedNode<Object> h = this.head;
            while (true) {
                final TimedNode<Object> next = h.get();
                if (next == null) {
                    break;
                }
                prev = h;
                h = next;
            }
            final long limit = this.scheduler.now(this.unit) - this.maxAge;
            if (h.time < limit) {
                return null;
            }
            final Object v = h.value;
            if (v == null) {
                return null;
            }
            if (NotificationLite.isComplete(v) || NotificationLite.isError(v)) {
                return (T)prev.value;
            }
            return (T)v;
        }
        
        TimedNode<Object> getHead() {
            TimedNode<Object> index = this.head;
            final long limit = this.scheduler.now(this.unit) - this.maxAge;
            for (TimedNode<Object> next = index.get(); next != null; next = index.get()) {
                final long ts = next.time;
                if (ts > limit) {
                    break;
                }
                index = next;
            }
            return index;
        }
        
        @Override
        public T[] getValues(T[] array) {
            TimedNode<Object> h = this.getHead();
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
                TimedNode<Object> next;
                for (int i = 0; i != s; ++i, h = next) {
                    next = h.get();
                    array[i] = (T)next.value;
                }
                if (array.length > s) {
                    array[s] = null;
                }
            }
            return array;
        }
        
        @Override
        public void replay(final ReplayDisposable<T> rs) {
            if (rs.getAndIncrement() != 0) {
                return;
            }
            int missed = 1;
            final Observer<? super T> a = rs.downstream;
            TimedNode<Object> index = (TimedNode<Object>)rs.index;
            if (index == null) {
                index = this.getHead();
            }
            while (!rs.cancelled) {
                final TimedNode<Object> n = index.get();
                if (n == null) {
                    rs.index = index;
                    missed = rs.addAndGet(-missed);
                    if (missed == 0) {
                        return;
                    }
                    continue;
                }
                else {
                    final Object o = n.value;
                    if (this.done && n.get() == null) {
                        if (NotificationLite.isComplete(o)) {
                            a.onComplete();
                        }
                        else {
                            a.onError(NotificationLite.getError(o));
                        }
                        rs.index = null;
                        rs.cancelled = true;
                        return;
                    }
                    a.onNext((Object)o);
                    index = n;
                }
            }
            rs.index = null;
        }
        
        @Override
        public int size() {
            return this.size(this.getHead());
        }
        
        int size(TimedNode<Object> h) {
            int s = 0;
            while (s != Integer.MAX_VALUE) {
                final TimedNode<Object> next = h.get();
                if (next == null) {
                    final Object o = h.value;
                    if (NotificationLite.isComplete(o) || NotificationLite.isError(o)) {
                        --s;
                        break;
                    }
                    break;
                }
                else {
                    ++s;
                    h = next;
                }
            }
            return s;
        }
    }
    
    interface ReplayBuffer<T>
    {
        void add(final T value);
        
        void addFinal(final Object notificationLite);
        
        void replay(final ReplayDisposable<T> rs);
        
        int size();
        
        @Nullable
        T getValue();
        
        T[] getValues(final T[] array);
        
        Object get();
        
        boolean compareAndSet(final Object expected, final Object next);
        
        void trimHead();
    }
}
