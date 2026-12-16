// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.observable;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.disposables.EmptyDisposable;
import java.util.concurrent.atomic.AtomicReference;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.operators.SpscLinkedArrayQueue;
import java.util.Iterator;
import java.util.List;
import java.util.Collection;
import java.util.ArrayList;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.exceptions.Exceptions;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.disposables.Disposable;
import java.util.concurrent.atomic.AtomicInteger;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Observer;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.ObservableSource;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.Function;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.observables.GroupedObservable;

public final class ObservableGroupBy<T, K, V> extends AbstractObservableWithUpstream<T, GroupedObservable<K, V>>
{
    final Function<? super T, ? extends K> keySelector;
    final Function<? super T, ? extends V> valueSelector;
    final int bufferSize;
    final boolean delayError;
    
    public ObservableGroupBy(final ObservableSource<T> source, final Function<? super T, ? extends K> keySelector, final Function<? super T, ? extends V> valueSelector, final int bufferSize, final boolean delayError) {
        super(source);
        this.keySelector = keySelector;
        this.valueSelector = valueSelector;
        this.bufferSize = bufferSize;
        this.delayError = delayError;
    }
    
    public void subscribeActual(final Observer<? super GroupedObservable<K, V>> t) {
        this.source.subscribe(new GroupByObserver<Object, Object, Object>((Observer<? super GroupedObservable<?, ?>>)t, (Function<? super T, ?>)this.keySelector, (Function<? super T, ?>)this.valueSelector, this.bufferSize, this.delayError));
    }
    
    public static final class GroupByObserver<T, K, V> extends AtomicInteger implements Observer<T>, Disposable
    {
        private static final long serialVersionUID = -3688291656102519502L;
        final Observer<? super GroupedObservable<K, V>> downstream;
        final Function<? super T, ? extends K> keySelector;
        final Function<? super T, ? extends V> valueSelector;
        final int bufferSize;
        final boolean delayError;
        final Map<Object, GroupedUnicast<K, V>> groups;
        static final Object NULL_KEY;
        Disposable upstream;
        final AtomicBoolean cancelled;
        
        public GroupByObserver(final Observer<? super GroupedObservable<K, V>> actual, final Function<? super T, ? extends K> keySelector, final Function<? super T, ? extends V> valueSelector, final int bufferSize, final boolean delayError) {
            this.cancelled = new AtomicBoolean();
            this.downstream = actual;
            this.keySelector = keySelector;
            this.valueSelector = valueSelector;
            this.bufferSize = bufferSize;
            this.delayError = delayError;
            this.groups = new ConcurrentHashMap<Object, GroupedUnicast<K, V>>();
            this.lazySet(1);
        }
        
        @Override
        public void onSubscribe(final Disposable d) {
            if (DisposableHelper.validate(this.upstream, d)) {
                this.upstream = d;
                this.downstream.onSubscribe(this);
            }
        }
        
        @Override
        public void onNext(final T t) {
            K key;
            try {
                key = (K)this.keySelector.apply(t);
            }
            catch (final Throwable e) {
                Exceptions.throwIfFatal(e);
                this.upstream.dispose();
                this.onError(e);
                return;
            }
            final Object mapKey = (key != null) ? key : GroupByObserver.NULL_KEY;
            GroupedUnicast<K, V> group = this.groups.get(mapKey);
            boolean newGroup = false;
            if (group == null) {
                if (this.cancelled.get()) {
                    return;
                }
                group = GroupedUnicast.createWith(key, this.bufferSize, (GroupByObserver<?, K, V>)this, this.delayError);
                this.groups.put(mapKey, group);
                this.getAndIncrement();
                newGroup = true;
            }
            V v;
            try {
                v = Objects.requireNonNull((V)this.valueSelector.apply(t), "The value supplied is null");
            }
            catch (final Throwable e2) {
                Exceptions.throwIfFatal(e2);
                this.upstream.dispose();
                if (newGroup) {
                    this.downstream.onNext(group);
                }
                this.onError(e2);
                return;
            }
            group.onNext(v);
            if (newGroup) {
                this.downstream.onNext(group);
                if (group.state.tryAbandon()) {
                    this.cancel(key);
                    group.onComplete();
                }
            }
        }
        
        @Override
        public void onError(final Throwable t) {
            final List<GroupedUnicast<K, V>> list = new ArrayList<GroupedUnicast<K, V>>(this.groups.values());
            this.groups.clear();
            for (final GroupedUnicast<K, V> e : list) {
                e.onError(t);
            }
            this.downstream.onError(t);
        }
        
        @Override
        public void onComplete() {
            final List<GroupedUnicast<K, V>> list = new ArrayList<GroupedUnicast<K, V>>(this.groups.values());
            this.groups.clear();
            for (final GroupedUnicast<K, V> e : list) {
                e.onComplete();
            }
            this.downstream.onComplete();
        }
        
        @Override
        public void dispose() {
            if (this.cancelled.compareAndSet(false, true) && this.decrementAndGet() == 0) {
                this.upstream.dispose();
            }
        }
        
        @Override
        public boolean isDisposed() {
            return this.cancelled.get();
        }
        
        public void cancel(final K key) {
            final Object mapKey = (key != null) ? key : GroupByObserver.NULL_KEY;
            this.groups.remove(mapKey);
            if (this.decrementAndGet() == 0) {
                this.upstream.dispose();
            }
        }
        
        static {
            NULL_KEY = new Object();
        }
    }
    
    static final class GroupedUnicast<K, T> extends GroupedObservable<K, T>
    {
        final State<T, K> state;
        
        public static <T, K> GroupedUnicast<K, T> createWith(final K key, final int bufferSize, final GroupByObserver<?, K, T> parent, final boolean delayError) {
            final State<T, K> state = new State<T, K>(bufferSize, parent, key, delayError);
            return new GroupedUnicast<K, T>(key, state);
        }
        
        protected GroupedUnicast(final K key, final State<T, K> state) {
            super(key);
            this.state = state;
        }
        
        @Override
        protected void subscribeActual(final Observer<? super T> observer) {
            this.state.subscribe(observer);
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
    
    static final class State<T, K> extends AtomicInteger implements Disposable, ObservableSource<T>
    {
        private static final long serialVersionUID = -3852313036005250360L;
        final K key;
        final SpscLinkedArrayQueue<T> queue;
        final GroupByObserver<?, K, T> parent;
        final boolean delayError;
        volatile boolean done;
        Throwable error;
        final AtomicBoolean cancelled;
        final AtomicReference<Observer<? super T>> actual;
        final AtomicInteger once;
        static final int FRESH = 0;
        static final int HAS_SUBSCRIBER = 1;
        static final int ABANDONED = 2;
        static final int ABANDONED_HAS_SUBSCRIBER = 3;
        
        State(final int bufferSize, final GroupByObserver<?, K, T> parent, final K key, final boolean delayError) {
            this.cancelled = new AtomicBoolean();
            this.actual = new AtomicReference<Observer<? super T>>();
            this.once = new AtomicInteger();
            this.queue = new SpscLinkedArrayQueue<T>(bufferSize);
            this.parent = parent;
            this.key = key;
            this.delayError = delayError;
        }
        
        @Override
        public void dispose() {
            if (this.cancelled.compareAndSet(false, true) && this.getAndIncrement() == 0) {
                this.actual.lazySet(null);
                this.cancelParent();
            }
        }
        
        @Override
        public boolean isDisposed() {
            return this.cancelled.get();
        }
        
        @Override
        public void subscribe(final Observer<? super T> observer) {
            while (true) {
                final int s = this.once.get();
                if ((s & 0x1) != 0x0) {
                    EmptyDisposable.error(new IllegalStateException("Only one Observer allowed!"), observer);
                    return;
                }
                final int u = s | 0x1;
                if (this.once.compareAndSet(s, u)) {
                    observer.onSubscribe(this);
                    this.actual.lazySet(observer);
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
        
        void drain() {
            if (this.getAndIncrement() != 0) {
                return;
            }
            int missed = 1;
            final SpscLinkedArrayQueue<T> q = this.queue;
            final boolean delayError = this.delayError;
            Observer<? super T> a = this.actual.get();
            while (true) {
                if (a != null) {
                    while (true) {
                        final boolean d = this.done;
                        final T v = q.poll();
                        final boolean empty = v == null;
                        if (this.checkTerminated(d, empty, a, delayError)) {
                            return;
                        }
                        if (empty) {
                            break;
                        }
                        a.onNext(v);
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
        
        void cancelParent() {
            if ((this.once.get() & 0x2) == 0x0) {
                this.parent.cancel(this.key);
            }
        }
        
        boolean tryAbandon() {
            return this.once.get() == 0 && this.once.compareAndSet(0, 2);
        }
        
        boolean checkTerminated(final boolean d, final boolean empty, final Observer<? super T> a, final boolean delayError) {
            if (this.cancelled.get()) {
                this.queue.clear();
                this.actual.lazySet(null);
                this.cancelParent();
                return true;
            }
            if (d) {
                if (delayError) {
                    if (empty) {
                        final Throwable e = this.error;
                        this.actual.lazySet(null);
                        if (e != null) {
                            a.onError(e);
                        }
                        else {
                            a.onComplete();
                        }
                        return true;
                    }
                }
                else {
                    final Throwable e = this.error;
                    if (e != null) {
                        this.queue.clear();
                        this.actual.lazySet(null);
                        a.onError(e);
                        return true;
                    }
                    if (empty) {
                        this.actual.lazySet(null);
                        a.onComplete();
                        return true;
                    }
                }
            }
            return false;
        }
    }
}
