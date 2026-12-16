// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.reactor.core.publisher;

import ru.elementcraft.commons.__libraries__.reactor.core.Exceptions;
import java.util.NoSuchElementException;
import java.util.stream.Stream;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscription;
import ru.elementcraft.commons.__libraries__.reactor.core.Scannable;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscriber;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.reactor.core.CoreSubscriber;
import ru.elementcraft.commons.__libraries__.reactor.util.annotation.Nullable;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Publisher;

final class FluxFirstWithValue<T> extends Flux<T> implements SourceProducer<T>
{
    final Publisher<? extends T>[] array;
    final Iterable<? extends Publisher<? extends T>> iterable;
    
    private FluxFirstWithValue(final Publisher<? extends T>[] array) {
        this.array = Objects.requireNonNull(array, "array");
        this.iterable = null;
    }
    
    @SafeVarargs
    FluxFirstWithValue(final Publisher<? extends T> first, final Publisher<? extends T>... others) {
        Objects.requireNonNull(first, "first");
        Objects.requireNonNull(others, "others");
        final Publisher<? extends T>[] newArray = new Publisher[others.length + 1];
        newArray[0] = first;
        System.arraycopy(others, 0, newArray, 1, others.length);
        this.array = newArray;
        this.iterable = null;
    }
    
    FluxFirstWithValue(final Iterable<? extends Publisher<? extends T>> iterable) {
        this.array = null;
        this.iterable = Objects.requireNonNull(iterable);
    }
    
    @SafeVarargs
    @Nullable
    final FluxFirstWithValue<T> firstValuedAdditionalSources(final Publisher<? extends T>... others) {
        Objects.requireNonNull(others, "others");
        if (others.length == 0) {
            return this;
        }
        if (this.array == null) {
            return null;
        }
        final int currentSize = this.array.length;
        final int otherSize = others.length;
        final Publisher<? extends T>[] newArray = new Publisher[currentSize + otherSize];
        System.arraycopy(this.array, 0, newArray, 0, currentSize);
        System.arraycopy(others, 0, newArray, currentSize, otherSize);
        return new FluxFirstWithValue<T>(newArray);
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
            final Publisher<? extends T> p2 = (Publisher<? extends T>)Flux.from((Publisher<?>)a[0]);
            if (p2 == null) {
                Operators.error(actual, new NullPointerException("The single source Publisher is null"));
            }
            else {
                p2.subscribe(actual);
            }
            return;
        }
        final RaceValuesCoordinator<T> coordinator = new RaceValuesCoordinator<T>(n);
        coordinator.subscribe(a, n, actual);
    }
    
    @Override
    public Object scanUnsafe(final Scannable.Attr key) {
        if (key == Scannable.Attr.RUN_STYLE) {
            return Scannable.Attr.RunStyle.SYNC;
        }
        return super.scanUnsafe(key);
    }
    
    static final class RaceValuesCoordinator<T> implements Subscription, Scannable
    {
        final FirstValuesEmittingSubscriber<T>[] subscribers;
        final Throwable[] errorsOrCompleteEmpty;
        volatile boolean cancelled;
        volatile int winner;
        static final AtomicIntegerFieldUpdater<RaceValuesCoordinator> WINNER;
        volatile int nbErrorsOrCompletedEmpty;
        static final AtomicIntegerFieldUpdater<RaceValuesCoordinator> ERRORS_OR_COMPLETED_EMPTY;
        
        public RaceValuesCoordinator(final int n) {
            this.subscribers = new FirstValuesEmittingSubscriber[n];
            this.errorsOrCompleteEmpty = new Throwable[n];
            this.winner = Integer.MIN_VALUE;
        }
        
        @Override
        public Stream<? extends Scannable> inners() {
            return Stream.of((Scannable[])this.subscribers);
        }
        
        @Override
        public Object scanUnsafe(final Attr key) {
            if (key == Attr.CANCELLED) {
                return this.cancelled;
            }
            return null;
        }
        
        void subscribe(final Publisher<? extends T>[] sources, final int n, final CoreSubscriber<? super T> actual) {
            for (int i = 0; i < n; ++i) {
                this.subscribers[i] = new FirstValuesEmittingSubscriber<T>(actual, this, i);
            }
            actual.onSubscribe(this);
            Operators.toFluxOrMono((Publisher<?>[])sources);
            for (int i = 0; i < n; ++i) {
                if (this.cancelled || this.winner != Integer.MIN_VALUE) {
                    return;
                }
                if (sources[i] == null) {
                    actual.onError(new NullPointerException("The " + i + " th Publisher source is null"));
                    return;
                }
                sources[i].subscribe(this.subscribers[i]);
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
                    for (final FirstValuesEmittingSubscriber<T> s : this.subscribers) {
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
                for (final FirstValuesEmittingSubscriber<T> s : this.subscribers) {
                    s.cancel();
                }
            }
        }
        
        boolean tryWin(final int index) {
            if (this.winner == Integer.MIN_VALUE && RaceValuesCoordinator.WINNER.compareAndSet(this, Integer.MIN_VALUE, index)) {
                for (int i = 0; i < this.subscribers.length; ++i) {
                    if (i != index) {
                        this.subscribers[i].cancel();
                        this.errorsOrCompleteEmpty[i] = null;
                    }
                }
                return true;
            }
            return false;
        }
        
        static {
            WINNER = AtomicIntegerFieldUpdater.newUpdater(RaceValuesCoordinator.class, "winner");
            ERRORS_OR_COMPLETED_EMPTY = AtomicIntegerFieldUpdater.newUpdater(RaceValuesCoordinator.class, "nbErrorsOrCompletedEmpty");
        }
    }
    
    static final class FirstValuesEmittingSubscriber<T> extends Operators.DeferredSubscription implements InnerOperator<T, T>
    {
        final RaceValuesCoordinator<T> parent;
        final CoreSubscriber<? super T> actual;
        final int index;
        boolean won;
        
        FirstValuesEmittingSubscriber(final CoreSubscriber<? super T> actual, final RaceValuesCoordinator<T> parent, final int index) {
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
            else {
                this.recordTerminalSignals(t);
            }
        }
        
        @Override
        public void onComplete() {
            if (this.won) {
                this.actual.onComplete();
            }
            else {
                this.recordTerminalSignals(new NoSuchElementException("source at index " + this.index + " completed empty"));
            }
        }
        
        void recordTerminalSignals(final Throwable t) {
            this.parent.errorsOrCompleteEmpty[this.index] = t;
            final int nb = RaceValuesCoordinator.ERRORS_OR_COMPLETED_EMPTY.incrementAndGet(this.parent);
            if (nb == this.parent.subscribers.length) {
                final NoSuchElementException e = new NoSuchElementException("All sources completed with error or without values");
                e.initCause(Exceptions.multiple(this.parent.errorsOrCompleteEmpty));
                this.actual.onError(e);
            }
        }
    }
}
