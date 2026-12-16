// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.flowable;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.annotations.Nullable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.subscriptions.EmptySubscription;
import java.util.concurrent.atomic.AtomicReference;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.operators.SpscLinkedArrayQueue;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Publisher;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.subscriptions.BasicIntQueueSubscription;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.util.BackpressureHelper;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.plugins.RxJavaPlugins;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.exceptions.MissingBackpressureException;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.util.ExceptionHelper;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.FlowableSubscriber;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscription;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.util.EmptyComponent;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.exceptions.Exceptions;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.ConcurrentHashMap;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscriber;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Flowable;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.Consumer;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.Function;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.flowables.GroupedFlowable;

public final class FlowableGroupBy<T, K, V> extends AbstractFlowableWithUpstream<T, GroupedFlowable<K, V>>
{
    final Function<? super T, ? extends K> keySelector;
    final Function<? super T, ? extends V> valueSelector;
    final int bufferSize;
    final boolean delayError;
    final Function<? super Consumer<Object>, ? extends Map<K, Object>> mapFactory;
    
    public FlowableGroupBy(final Flowable<T> source, final Function<? super T, ? extends K> keySelector, final Function<? super T, ? extends V> valueSelector, final int bufferSize, final boolean delayError, final Function<? super Consumer<Object>, ? extends Map<K, Object>> mapFactory) {
        super(source);
        this.keySelector = keySelector;
        this.valueSelector = valueSelector;
        this.bufferSize = bufferSize;
        this.delayError = delayError;
        this.mapFactory = mapFactory;
    }
    
    @Override
    protected void subscribeActual(final Subscriber<? super GroupedFlowable<K, V>> s) {
        Queue<GroupedUnicast<K, V>> evictedGroups;
        Map<Object, GroupedUnicast<K, V>> groups;
        try {
            if (this.mapFactory == null) {
                evictedGroups = null;
                groups = new ConcurrentHashMap<Object, GroupedUnicast<K, V>>();
            }
            else {
                evictedGroups = new ConcurrentLinkedQueue<GroupedUnicast<K, V>>();
                final Consumer<Object> evictionAction = (Consumer<Object>)new EvictionAction((Queue<GroupedUnicast<Object, Object>>)evictedGroups);
                groups = (Map)this.mapFactory.apply(evictionAction);
            }
        }
        catch (final Throwable e) {
            Exceptions.throwIfFatal(e);
            s.onSubscribe(EmptyComponent.INSTANCE);
            s.onError(e);
            return;
        }
        final GroupBySubscriber<T, K, V> subscriber = new GroupBySubscriber<T, K, V>(s, this.keySelector, this.valueSelector, this.bufferSize, this.delayError, groups, evictedGroups);
        this.source.subscribe((FlowableSubscriber<? super T>)subscriber);
    }
    
    public static final class GroupBySubscriber<T, K, V> extends AtomicLong implements FlowableSubscriber<T>, Subscription
    {
        private static final long serialVersionUID = -3688291656102519502L;
        final Subscriber<? super GroupedFlowable<K, V>> downstream;
        final Function<? super T, ? extends K> keySelector;
        final Function<? super T, ? extends V> valueSelector;
        final int bufferSize;
        final int limit;
        final boolean delayError;
        final Map<Object, GroupedUnicast<K, V>> groups;
        final Queue<GroupedUnicast<K, V>> evictedGroups;
        static final Object NULL_KEY;
        Subscription upstream;
        final AtomicBoolean cancelled;
        long emittedGroups;
        final AtomicInteger groupCount;
        final AtomicLong groupConsumed;
        boolean done;
        
        public GroupBySubscriber(final Subscriber<? super GroupedFlowable<K, V>> actual, final Function<? super T, ? extends K> keySelector, final Function<? super T, ? extends V> valueSelector, final int bufferSize, final boolean delayError, final Map<Object, GroupedUnicast<K, V>> groups, final Queue<GroupedUnicast<K, V>> evictedGroups) {
            this.cancelled = new AtomicBoolean();
            this.groupCount = new AtomicInteger(1);
            this.groupConsumed = new AtomicLong();
            this.downstream = actual;
            this.keySelector = keySelector;
            this.valueSelector = valueSelector;
            this.bufferSize = bufferSize;
            this.limit = bufferSize - (bufferSize >> 2);
            this.delayError = delayError;
            this.groups = groups;
            this.evictedGroups = evictedGroups;
        }
        
        @Override
        public void onSubscribe(final Subscription s) {
            if (SubscriptionHelper.validate(this.upstream, s)) {
                this.upstream = s;
                this.downstream.onSubscribe(this);
                s.request(this.bufferSize);
            }
        }
        
        @Override
        public void onNext(final T t) {
            if (this.done) {
                return;
            }
            K key;
            try {
                key = (K)this.keySelector.apply(t);
            }
            catch (final Throwable ex) {
                Exceptions.throwIfFatal(ex);
                this.upstream.cancel();
                this.onError(ex);
                return;
            }
            boolean newGroup = false;
            final Object mapKey = (key != null) ? key : GroupBySubscriber.NULL_KEY;
            GroupedUnicast<K, V> group = this.groups.get(mapKey);
            if (group == null) {
                if (this.cancelled.get()) {
                    return;
                }
                group = GroupedUnicast.createWith(key, this.bufferSize, (GroupBySubscriber<?, K, V>)this, this.delayError);
                this.groups.put(mapKey, group);
                this.groupCount.getAndIncrement();
                newGroup = true;
            }
            V v;
            try {
                v = ExceptionHelper.nullCheck((V)this.valueSelector.apply(t), "The valueSelector returned a null value.");
            }
            catch (final Throwable ex2) {
                Exceptions.throwIfFatal(ex2);
                this.upstream.cancel();
                if (newGroup) {
                    if (this.emittedGroups == this.get()) {
                        final MissingBackpressureException mbe = groupHangWarning(this.emittedGroups);
                        mbe.initCause(ex2);
                        this.onError(mbe);
                        return;
                    }
                    this.downstream.onNext(group);
                }
                this.onError(ex2);
                return;
            }
            group.onNext(v);
            this.completeEvictions();
            if (newGroup) {
                if (this.emittedGroups != this.get()) {
                    ++this.emittedGroups;
                    this.downstream.onNext(group);
                    if (group.state.tryAbandon()) {
                        this.cancel(key);
                        group.onComplete();
                        this.requestGroup(1L);
                    }
                }
                else {
                    this.upstream.cancel();
                    this.onError(groupHangWarning(this.emittedGroups));
                }
            }
        }
        
        static MissingBackpressureException groupHangWarning(final long n) {
            return new MissingBackpressureException("Unable to emit a new group (#" + n + ") due to lack of requests. Please make sure the downstream can always accept a new group as well as each group is consumed in order for the whole operator to be able to proceed.");
        }
        
        @Override
        public void onError(final Throwable t) {
            if (this.done) {
                RxJavaPlugins.onError(t);
                return;
            }
            this.done = true;
            for (final GroupedUnicast<K, V> g : this.groups.values()) {
                g.onError(t);
            }
            this.groups.clear();
            this.completeEvictions();
            this.downstream.onError(t);
        }
        
        @Override
        public void onComplete() {
            if (!this.done) {
                for (final GroupedUnicast<K, V> g : this.groups.values()) {
                    g.onComplete();
                }
                this.groups.clear();
                this.completeEvictions();
                this.done = true;
                this.downstream.onComplete();
            }
        }
        
        @Override
        public void request(final long n) {
            if (SubscriptionHelper.validate(n)) {
                BackpressureHelper.add(this, n);
            }
        }
        
        @Override
        public void cancel() {
            if (this.cancelled.compareAndSet(false, true)) {
                this.completeEvictions();
                if (this.groupCount.decrementAndGet() == 0) {
                    this.upstream.cancel();
                }
            }
        }
        
        private void completeEvictions() {
            if (this.evictedGroups != null) {
                int count = 0;
                GroupedUnicast<K, V> evictedGroup;
                while ((evictedGroup = this.evictedGroups.poll()) != null) {
                    if (evictedGroup.state.tryComplete()) {
                        ++count;
                    }
                }
                if (count != 0) {
                    this.groupCount.addAndGet(-count);
                }
            }
        }
        
        public void cancel(final K key) {
            final Object mapKey = (key != null) ? key : GroupBySubscriber.NULL_KEY;
            if (this.groups.remove(mapKey) != null && this.groupCount.decrementAndGet() == 0) {
                this.upstream.cancel();
            }
        }
        
        void requestGroup(final long n) {
            final AtomicLong groupConsumed = this.groupConsumed;
            final int limit = this.limit;
            long currentConsumed;
            long newConsumed;
            do {
                currentConsumed = groupConsumed.get();
                newConsumed = BackpressureHelper.addCap(currentConsumed, n);
            } while (!groupConsumed.compareAndSet(currentConsumed, newConsumed));
            while (newConsumed >= limit) {
                final long newConsumedAfterLimit = newConsumed - limit;
                if (groupConsumed.compareAndSet(newConsumed, newConsumedAfterLimit)) {
                    this.upstream.request(limit);
                }
                newConsumed = groupConsumed.get();
            }
        }
        
        static {
            NULL_KEY = new Object();
        }
    }
    
    static final class EvictionAction<K, V> implements Consumer<GroupedUnicast<K, V>>
    {
        final Queue<GroupedUnicast<K, V>> evictedGroups;
        
        EvictionAction(final Queue<GroupedUnicast<K, V>> evictedGroups) {
            this.evictedGroups = evictedGroups;
        }
        
        @Override
        public void accept(final GroupedUnicast<K, V> value) {
            this.evictedGroups.offer(value);
        }
    }
    
    static final class GroupedUnicast<K, T> extends GroupedFlowable<K, T>
    {
        final State<T, K> state;
        
        public static <T, K> GroupedUnicast<K, T> createWith(final K key, final int bufferSize, final GroupBySubscriber<?, K, T> parent, final boolean delayError) {
            final State<T, K> state = new State<T, K>(bufferSize, parent, key, delayError);
            return new GroupedUnicast<K, T>(key, state);
        }
        
        protected GroupedUnicast(final K key, final State<T, K> state) {
            super(key);
            this.state = state;
        }
        
        @Override
        protected void subscribeActual(final Subscriber<? super T> s) {
            this.state.subscribe(s);
        }
        
        public void onNext(final T t) {
            this.state.onNext(t);
        }
        
        public void onError(final Throwable e) {
            this.state.onError(e);
        }
        
        public void onComplete() {
            this.state.onComplete();
        }
    }
    
    static final class State<T, K> extends BasicIntQueueSubscription<T> implements Publisher<T>
    {
        private static final long serialVersionUID = -3852313036005250360L;
        final K key;
        final SpscLinkedArrayQueue<T> queue;
        final GroupBySubscriber<?, K, T> parent;
        final boolean delayError;
        final AtomicLong requested;
        volatile boolean done;
        Throwable error;
        final AtomicBoolean cancelled;
        final AtomicReference<Subscriber<? super T>> actual;
        boolean outputFused;
        int produced;
        final AtomicInteger once;
        static final int FRESH = 0;
        static final int HAS_SUBSCRIBER = 1;
        static final int ABANDONED = 2;
        static final int ABANDONED_HAS_SUBSCRIBER = 3;
        final AtomicBoolean evictOnce;
        
        State(final int bufferSize, final GroupBySubscriber<?, K, T> parent, final K key, final boolean delayError) {
            this.requested = new AtomicLong();
            this.cancelled = new AtomicBoolean();
            this.actual = new AtomicReference<Subscriber<? super T>>();
            this.once = new AtomicInteger();
            this.evictOnce = new AtomicBoolean();
            this.queue = new SpscLinkedArrayQueue<T>(bufferSize);
            this.parent = parent;
            this.key = key;
            this.delayError = delayError;
        }
        
        @Override
        public void request(final long n) {
            if (SubscriptionHelper.validate(n)) {
                BackpressureHelper.add(this.requested, n);
                this.drain();
            }
        }
        
        @Override
        public void cancel() {
            if (this.cancelled.compareAndSet(false, true)) {
                this.cancelParent();
                this.drain();
            }
        }
        
        @Override
        public void subscribe(final Subscriber<? super T> subscriber) {
            while (true) {
                final int s = this.once.get();
                if ((s & 0x1) != 0x0) {
                    EmptySubscription.error(new IllegalStateException("Only one Subscriber allowed!"), subscriber);
                    return;
                }
                final int u = s | 0x1;
                if (this.once.compareAndSet(s, u)) {
                    subscriber.onSubscribe(this);
                    this.actual.lazySet(subscriber);
                    if (this.cancelled.get()) {
                        this.actual.lazySet(null);
                    }
                    else {
                        this.drain();
                    }
                }
            }
        }
        
        public void onNext(final T t) {
            this.queue.offer(t);
            this.drain();
        }
        
        public void onError(final Throwable e) {
            this.error = e;
            this.done = true;
            this.drain();
        }
        
        public void onComplete() {
            this.done = true;
            this.drain();
        }
        
        boolean tryComplete() {
            final boolean canEvict = this.evictOnce.compareAndSet(false, true);
            this.done = true;
            this.drain();
            return canEvict;
        }
        
        void cancelParent() {
            if ((this.once.get() & 0x2) == 0x0 && this.evictOnce.compareAndSet(false, true)) {
                this.parent.cancel(this.key);
            }
        }
        
        boolean tryAbandon() {
            return this.once.get() == 0 && this.once.compareAndSet(0, 2);
        }
        
        void drain() {
            if (this.getAndIncrement() != 0) {
                return;
            }
            if (this.outputFused) {
                this.drainFused();
            }
            else {
                this.drainNormal();
            }
        }
        
        void drainFused() {
            int missed = 1;
            final SpscLinkedArrayQueue<T> q = this.queue;
            Subscriber<? super T> a = this.actual.get();
            while (true) {
                if (a != null) {
                    if (this.cancelled.get()) {
                        return;
                    }
                    final boolean d = this.done;
                    if (d && !this.delayError) {
                        final Throwable ex = this.error;
                        if (ex != null) {
                            q.clear();
                            a.onError(ex);
                            return;
                        }
                    }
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
                }
                missed = this.addAndGet(-missed);
                if (missed == 0) {
                    return;
                }
                if (a != null) {
                    continue;
                }
                a = this.actual.get();
            }
        }
        
        void drainNormal() {
            int missed = 1;
            final SpscLinkedArrayQueue<T> q = this.queue;
            final boolean delayError = this.delayError;
            Subscriber<? super T> a = this.actual.get();
            final AtomicBoolean cancelled = this.cancelled;
        Label_0030:
            while (true) {
                if (cancelled.get()) {
                    this.cleanupQueue(0L, false);
                }
                else if (a != null) {
                    long r;
                    long e;
                    for (r = this.requested.get(), e = 0L; e != r; ++e) {
                        final boolean d = this.done;
                        final T v = q.poll();
                        final boolean empty = v == null;
                        if (this.checkTerminated(d, empty, a, delayError, e, !empty)) {
                            continue Label_0030;
                        }
                        if (empty) {
                            break;
                        }
                        a.onNext(v);
                    }
                    if (e == r && this.checkTerminated(this.done, q.isEmpty(), a, delayError, e, false)) {
                        continue;
                    }
                    if (e != 0L) {
                        BackpressureHelper.produced(this.requested, e);
                        this.requestParent(e);
                    }
                }
                missed = this.addAndGet(-missed);
                if (missed == 0) {
                    break;
                }
                if (a != null) {
                    continue;
                }
                a = this.actual.get();
            }
        }
        
        void requestParent(final long e) {
            if ((this.once.get() & 0x2) == 0x0) {
                this.parent.requestGroup(e);
            }
        }
        
        void cleanupQueue(long emitted, final boolean polled) {
            while (this.queue.poll() != null) {
                ++emitted;
            }
            this.replenishParent(emitted, polled);
        }
        
        void replenishParent(long emitted, final boolean polled) {
            if (polled) {
                ++emitted;
            }
            if (emitted != 0L) {
                this.requestParent(emitted);
            }
        }
        
        boolean checkTerminated(final boolean d, final boolean empty, final Subscriber<? super T> a, final boolean delayError, final long emitted, final boolean polled) {
            if (this.cancelled.get()) {
                this.cleanupQueue(emitted, polled);
                return true;
            }
            if (d) {
                if (delayError) {
                    if (empty) {
                        this.cancelled.lazySet(true);
                        final Throwable e = this.error;
                        if (e != null) {
                            a.onError(e);
                        }
                        else {
                            a.onComplete();
                            this.replenishParent(emitted, polled);
                        }
                        return true;
                    }
                }
                else {
                    final Throwable e = this.error;
                    if (e != null) {
                        this.queue.clear();
                        this.cancelled.lazySet(true);
                        a.onError(e);
                        return true;
                    }
                    if (empty) {
                        this.cancelled.lazySet(true);
                        a.onComplete();
                        this.replenishParent(emitted, polled);
                        return true;
                    }
                }
            }
            return false;
        }
        
        @Override
        public int requestFusion(final int mode) {
            return 0;
        }
        
        void tryReplenish() {
            final int p = this.produced;
            if (p != 0) {
                this.produced = 0;
                this.requestParent(p);
            }
        }
        
        @Nullable
        @Override
        public T poll() {
            final T v = this.queue.poll();
            if (v != null) {
                ++this.produced;
                return v;
            }
            this.tryReplenish();
            return null;
        }
        
        @Override
        public boolean isEmpty() {
            if (this.queue.isEmpty()) {
                this.tryReplenish();
                return true;
            }
            this.tryReplenish();
            return false;
        }
        
        @Override
        public void clear() {
            final SpscLinkedArrayQueue<T> q = this.queue;
            while (q.poll() != null) {
                ++this.produced;
            }
            this.tryReplenish();
        }
    }
}
