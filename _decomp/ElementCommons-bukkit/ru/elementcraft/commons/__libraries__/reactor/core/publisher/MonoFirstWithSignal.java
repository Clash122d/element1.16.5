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

final class MonoFirstWithSignal<T> extends Mono<T> implements SourceProducer<T>
{
    final Mono<? extends T>[] array;
    final Iterable<? extends Mono<? extends T>> iterable;
    
    @SafeVarargs
    MonoFirstWithSignal(final Mono<? extends T>... array) {
        this.array = Objects.requireNonNull(array, "array");
        this.iterable = null;
    }
    
    MonoFirstWithSignal(final Iterable<? extends Mono<? extends T>> iterable) {
        this.array = null;
        this.iterable = Objects.requireNonNull(iterable);
    }
    
    @Nullable
    Mono<T> orAdditionalSource(final Mono<? extends T> other) {
        if (this.array != null) {
            final int n = this.array.length;
            final Mono<? extends T>[] newArray = new Mono[n + 1];
            System.arraycopy(this.array, 0, newArray, 0, n);
            newArray[n] = other;
            return new MonoFirstWithSignal((Mono<?>[])newArray);
        }
        return null;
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
                Operators.error(actual, Operators.onOperatorError(new NullPointerException("The single source Publisher is null"), actual.currentContext()));
            }
            else {
                p2 = Operators.toFluxOrMono(p2);
                p2.subscribe(actual);
            }
            return;
        }
        Operators.toFluxOrMono((Publisher<?>[])a);
        final FluxFirstWithSignal.RaceCoordinator<T> coordinator = new FluxFirstWithSignal.RaceCoordinator<T>(n);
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
