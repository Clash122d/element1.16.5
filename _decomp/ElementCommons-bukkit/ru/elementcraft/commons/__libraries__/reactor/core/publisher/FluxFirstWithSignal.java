// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.reactor.core.publisher;

import java.util.stream.Stream;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscription;
import ru.elementcraft.commons.__libraries__.reactor.core.Scannable;
import ru.elementcraft.commons.__libraries__.reactor.util.annotation.Nullable;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscriber;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.reactor.core.CoreSubscriber;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Publisher;

final class FluxFirstWithSignal<T> extends Flux<T> implements SourceProducer<T>
{
    final Publisher<? extends T>[] array;
    final Iterable<? extends Publisher<? extends T>> iterable;
    
    @SafeVarargs
    FluxFirstWithSignal(final Publisher<? extends T>... array) {
        this.array = Objects.requireNonNull(array, "array");
        this.iterable = null;
    }
    
    FluxFirstWithSignal(final Iterable<? extends Publisher<? extends T>> iterable) {
        this.array = null;
        this.iterable = Objects.requireNonNull(iterable);
    }
    
    @Override
    public void subscribe(final CoreSubscriber<? super T> actual) {
        Publisher<? extends T>[] a = this.array;
        int n;
        if (a == null) {
            n = 0;
            a = new Publisher[8];
            Iterator<? extends Publisher<? extends T>> it;
            try {
                it = Objects.requireNonNull(this.iterable.iterator(), "The iterator returned is null");
            }
            catch (final Throwable e) {
                Operators.error(actual, Operators.onOperatorError(e, actual.currentContext()));
                return;
            }
            while (true) {
                boolean b;
                try {
                    b = it.hasNext();
                }
                catch (final Throwable e2) {
                    Operators.error(actual, Operators.onOperatorError(e2, actual.currentContext()));
                    return;
                }
                if (!b) {
                    break;
                }
                Publisher<? extends T> p;
                try {
                    p = Objects.requireNonNull((Publisher<? extends T>)it.next(), "The Publisher returned by the iterator is null");
                }
                catch (final Throwable e3) {
                    Operators.error(actual, Operators.onOperatorError(e3, actual.currentContext()));
                    return;
                }
                if (n == a.length) {
                    final Publisher<? extends T>[] c = new Publisher[n + (n >> 2)];
                    System.arraycopy(a, 0, c, 0, n);
                    a = c;
                }
                a[n++] = p;
            }
        }
        else {
            n = a.length;
        }
        if (n == 0) {
            Operators.complete(actual);
            return;
        }
        if (n == 1) {
            Publisher<? extends T> p2 = a[0];
            if (p2 == null) {
                Operators.error(actual, new NullPointerException("The single source Publisher is null"));
            }
            else {
                p2 = Operators.toFluxOrMono(p2);
                p2.subscribe(actual);
            }
            return;
        }
        Operators.toFluxOrMono((Publisher<?>[])a);
        final RaceCoordinator<T> coordinator = new RaceCoordinator<T>(n);
        coordinator.subscribe(a, n, actual);
    }
    
    @Nullable
    FluxFirstWithSignal<T> orAdditionalSource(final Publisher<? extends T> source) {
        if (this.array != null) {
            final int n = this.array.length;
            final Publisher<? extends T>[] newArray = new Publisher[n + 1];
            System.arraycopy(this.array, 0, newArray, 0, n);
            newArray[n] = source;
            return new FluxFirstWithSignal<T>(newArray);
        }
        return null;
    }
    
    @Override
    public Object scanUnsafe(final Scannable.Attr key) {
        if (key == Scannable.Attr.RUN_STYLE) {
            return Scannable.Attr.RunStyle.SYNC;
        }
        return super.scanUnsafe(key);
    }
    
    static final class RaceCoordinator<T> implements Subscription, Scannable
    {
        final FirstEmittingSubscriber<T>[] subscribers;
        volatile boolean cancelled;
        volatile int winner;
        static final AtomicIntegerFieldUpdater<RaceCoordinator> WINNER;
        
        RaceCoordinator(final int n) {
            this.subscribers = new FirstEmittingSubscriber[n];
            this.winner = Integer.MIN_VALUE;
        }
        
        @Override
        public Stream<? extends Scannable> inners() {
            return Stream.of((Scannable[])this.subscribers);
        }
        
        @Nullable
        @Override
        public Object scanUnsafe(final Attr key) {
            if (key == Attr.CANCELLED) {
                return this.cancelled;
            }
            return null;
        }
        
        void subscribe(final Publisher<? extends T>[] sources, final int n, final CoreSubscriber<? super T> actual) {
            final FirstEmittingSubscriber<T>[] a = this.subscribers;
            for (int i = 0; i < n; ++i) {
                a[i] = new FirstEmittingSubscriber<T>(actual, this, i);
            }
            actual.onSubscribe(this);
            for (int i = 0; i < n; ++i) {
                if (this.cancelled || this.winner != Integer.MIN_VALUE) {
                    return;
                }
                final Publisher<? extends T> p = sources[i];
                if (p == null) {
                    if (RaceCoordinator.WINNER.compareAndSet(this, Integer.MIN_VALUE, -1)) {
                        actual.onError(new NullPointerException("The " + i + " th Publisher source is null"));
                    }
                    return;
                }
                p.subscribe(a[i]);
            }
        }
        
        @Override
        public void request(final long n) {
            if (Operators.validate(n)) {
                final int w = this.winner;
                if (w >= 0) {
                    this.subscribers[w].request(n);
                }
                else {
                    for (final FirstEmittingSubscriber<T> s : this.subscribers) {
                        s.request(n);
                    }
                }
            }
        }
        
        @Override
        public void cancel() {
            if (this.cancelled) {
                return;
            }
            this.cancelled = true;
            final int w = this.winner;
            if (w >= 0) {
                this.subscribers[w].cancel();
            }
            else {
                for (final FirstEmittingSubscriber<T> s : this.subscribers) {
                    s.cancel();
                }
            }
        }
        
        boolean tryWin(final int index) {
            if (this.winner == Integer.MIN_VALUE && RaceCoordinator.WINNER.compareAndSet(this, Integer.MIN_VALUE, index)) {
                final FirstEmittingSubscriber<T>[] a = this.subscribers;
                for (int n = a.length, i = 0; i < n; ++i) {
                    if (i != index) {
                        a[i].cancel();
                    }
                }
                return true;
            }
            return false;
        }
        
        static {
            WINNER = AtomicIntegerFieldUpdater.newUpdater(RaceCoordinator.class, "winner");
        }
    }
    
    static final class FirstEmittingSubscriber<T> extends Operators.DeferredSubscription implements InnerOperator<T, T>
    {
        final RaceCoordinator<T> parent;
        final CoreSubscriber<? super T> actual;
        final int index;
        boolean won;
        
        FirstEmittingSubscriber(final CoreSubscriber<? super T> actual, final RaceCoordinator<T> parent, final int index) {
            this.actual = actual;
            this.parent = parent;
            this.index = index;
        }
        
        @Nullable
        @Override
        public Object scanUnsafe(final Scannable.Attr key) {
            if (key == Scannable.Attr.PARENT) {
                return this.s;
            }
            if (key == Scannable.Attr.CANCELLED) {
                return this.parent.cancelled;
            }
            if (key == Scannable.Attr.RUN_STYLE) {
                return Scannable.Attr.RunStyle.SYNC;
            }
            return super.scanUnsafe(key);
        }
        
        @Override
        public void onSubscribe(final Subscription s) {
            this.set(s);
        }
        
        @Override
        public CoreSubscriber<? super T> actual() {
            return this.actual;
        }
        
        @Override
        public void onNext(final T t) {
            if (this.won) {
                this.actual.onNext(t);
            }
            else if (this.parent.tryWin(this.index)) {
                this.won = true;
                this.actual.onNext(t);
            }
        }
        
        @Override
        public void onError(final Throwable t) {
            if (this.won) {
                this.actual.onError(t);
            }
            else if (this.parent.tryWin(this.index)) {
                this.won = true;
                this.actual.onError(t);
            }
        }
        
        @Override
        public void onComplete() {
            if (this.won) {
                this.actual.onComplete();
            }
            else if (this.parent.tryWin(this.index)) {
                this.won = true;
                this.actual.onComplete();
            }
        }
    }
}
