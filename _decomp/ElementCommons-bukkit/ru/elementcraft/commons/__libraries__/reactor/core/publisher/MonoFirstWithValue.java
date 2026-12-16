// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.reactor.core.publisher;

import ru.elementcraft.commons.__libraries__.reactor.core.Scannable;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscriber;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Publisher;
import ru.elementcraft.commons.__libraries__.reactor.core.CoreSubscriber;
import ru.elementcraft.commons.__libraries__.reactor.util.annotation.Nullable;
import java.util.Objects;

final class MonoFirstWithValue<T> extends Mono<T> implements SourceProducer<T>
{
    final Mono<? extends T>[] array;
    final Iterable<? extends Mono<? extends T>> iterable;
    
    private MonoFirstWithValue(final Mono<? extends T>[] array) {
        this.array = Objects.requireNonNull(array, "array");
        this.iterable = null;
    }
    
    @SafeVarargs
    MonoFirstWithValue(final Mono<? extends T> first, final Mono<? extends T>... others) {
        Objects.requireNonNull(first, "first");
        Objects.requireNonNull(others, "others");
        final Mono<? extends T>[] newArray = new Mono[others.length + 1];
        newArray[0] = first;
        System.arraycopy(others, 0, newArray, 1, others.length);
        this.array = newArray;
        this.iterable = null;
    }
    
    MonoFirstWithValue(final Iterable<? extends Mono<? extends T>> iterable) {
        this.array = null;
        this.iterable = Objects.requireNonNull(iterable);
    }
    
    @Nullable
    @SafeVarargs
    final MonoFirstWithValue<T> firstValuedAdditionalSources(final Mono<? extends T>... others) {
        Objects.requireNonNull(others, "others");
        if (others.length == 0) {
            return this;
        }
        if (this.array == null) {
            return null;
        }
        final int currentSize = this.array.length;
        final int otherSize = others.length;
        final Mono<? extends T>[] newArray = new Mono[currentSize + otherSize];
        System.arraycopy(this.array, 0, newArray, 0, currentSize);
        System.arraycopy(others, 0, newArray, currentSize, otherSize);
        return new MonoFirstWithValue<T>(newArray);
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
            final Publisher<? extends T> p2 = (Publisher<? extends T>)Mono.from((Publisher<?>)a[0]);
            if (p2 == null) {
                Operators.error(actual, Operators.onOperatorError(new NullPointerException("The single source Publisher is null"), actual.currentContext()));
            }
            else {
                p2.subscribe(actual);
            }
            return;
        }
        final FluxFirstWithValue.RaceValuesCoordinator<T> coordinator = new FluxFirstWithValue.RaceValuesCoordinator<T>(n);
        coordinator.subscribe(a, n, actual);
    }
    
    @Override
    public Object scanUnsafe(final Scannable.Attr key) {
        if (key == Scannable.Attr.RUN_STYLE) {
            return Scannable.Attr.RunStyle.SYNC;
        }
        return super.scanUnsafe(key);
    }
}
