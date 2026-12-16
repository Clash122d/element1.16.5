// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.commons.lang3.function;

import java.util.stream.Stream;
import org.apache.commons.lang3.stream.Streams;
import java.util.Collection;
import java.lang.reflect.UndeclaredThrowableException;
import java.io.UncheckedIOException;
import java.io.IOException;
import java.util.Objects;
import java.util.function.Supplier;
import java.util.function.Predicate;
import java.util.function.Function;
import java.util.function.Consumer;
import java.util.concurrent.Callable;
import java.util.function.BiPredicate;
import java.util.function.BiFunction;
import java.util.function.BiConsumer;

public class Failable
{
    public static <T, U, E extends Throwable> void accept(final FailableBiConsumer<T, U, E> failableBiConsumer, final T t, final U u) {
        run(() -> failableBiConsumer2.accept(o, o2));
    }
    
    public static <T, E extends Throwable> void accept(final FailableConsumer<T, E> failableConsumer, final T t) {
        run(() -> failableConsumer2.accept(o));
    }
    
    public static <E extends Throwable> void accept(final FailableDoubleConsumer<E> failableDoubleConsumer, final double n) {
        run(() -> failableDoubleConsumer2.accept(n2));
    }
    
    public static <E extends Throwable> void accept(final FailableIntConsumer<E> failableIntConsumer, final int n) {
        run(() -> failableIntConsumer2.accept(n2));
    }
    
    public static <E extends Throwable> void accept(final FailableLongConsumer<E> failableLongConsumer, final long n) {
        run(() -> failableLongConsumer2.accept(n2));
    }
    
    public static <T, U, R, E extends Throwable> R apply(final FailableBiFunction<T, U, R, E> failableBiFunction, final T t, final U u) {
        return get(() -> failableBiFunction2.apply(o, o2));
    }
    
    public static <T, R, E extends Throwable> R apply(final FailableFunction<T, R, E> failableFunction, final T t) {
        return get(() -> failableFunction2.apply(o));
    }
    
    public static <E extends Throwable> double applyAsDouble(final FailableDoubleBinaryOperator<E> failableDoubleBinaryOperator, final double n, final double n2) {
        return getAsDouble(() -> failableDoubleBinaryOperator2.applyAsDouble(n3, n4));
    }
    
    public static <T, U> BiConsumer<T, U> asBiConsumer(final FailableBiConsumer<T, U, ?> failableBiConsumer) {
        return (o, o2) -> accept((FailableBiConsumer<Object, Object, Throwable>)failableBiConsumer2, o, o2);
    }
    
    public static <T, U, R> BiFunction<T, U, R> asBiFunction(final FailableBiFunction<T, U, R, ?> failableBiFunction) {
        return (BiFunction<T, U, R>)((o2, o4) -> apply((FailableBiFunction<Object, Object, Object, Throwable>)failableBiFunction2, o2, o4));
    }
    
    public static <T, U> BiPredicate<T, U> asBiPredicate(final FailableBiPredicate<T, U, ?> failableBiPredicate) {
        return (o, o2) -> test((FailableBiPredicate<Object, Object, Throwable>)failableBiPredicate2, o, o2);
    }
    
    public static <V> Callable<V> asCallable(final FailableCallable<V, ?> failableCallable) {
        return (Callable<V>)(() -> call((FailableCallable<Object, Throwable>)failableCallable2));
    }
    
    public static <T> Consumer<T> asConsumer(final FailableConsumer<T, ?> failableConsumer) {
        return o -> accept((FailableConsumer<Object, Throwable>)failableConsumer2, o);
    }
    
    public static <T, R> Function<T, R> asFunction(final FailableFunction<T, R, ?> failableFunction) {
        return (Function<T, R>)(o2 -> apply((FailableFunction<Object, Object, Throwable>)failableFunction2, o2));
    }
    
    public static <T> Predicate<T> asPredicate(final FailablePredicate<T, ?> failablePredicate) {
        return o -> test((FailablePredicate<Object, Throwable>)failablePredicate2, o);
    }
    
    public static Runnable asRunnable(final FailableRunnable<?> failableRunnable) {
        return () -> run((FailableRunnable<Throwable>)failableRunnable2);
    }
    
    public static <T> Supplier<T> asSupplier(final FailableSupplier<T, ?> failableSupplier) {
        return (Supplier<T>)(() -> get((FailableSupplier<Object, Throwable>)failableSupplier2));
    }
    
    public static <V, E extends Throwable> V call(final FailableCallable<V, E> failableCallable) {
        return get(failableCallable::call);
    }
    
    public static <T, E extends Throwable> T get(final FailableSupplier<T, E> failableSupplier) {
        try {
            return failableSupplier.get();
        }
        catch (final Throwable t) {
            throw rethrow(t);
        }
    }
    
    public static <E extends Throwable> boolean getAsBoolean(final FailableBooleanSupplier<E> failableBooleanSupplier) {
        try {
            return failableBooleanSupplier.getAsBoolean();
        }
        catch (final Throwable t) {
            throw rethrow(t);
        }
    }
    
    public static <E extends Throwable> double getAsDouble(final FailableDoubleSupplier<E> failableDoubleSupplier) {
        try {
            return failableDoubleSupplier.getAsDouble();
        }
        catch (final Throwable t) {
            throw rethrow(t);
        }
    }
    
    public static <E extends Throwable> int getAsInt(final FailableIntSupplier<E> failableIntSupplier) {
        try {
            return failableIntSupplier.getAsInt();
        }
        catch (final Throwable t) {
            throw rethrow(t);
        }
    }
    
    public static <E extends Throwable> long getAsLong(final FailableLongSupplier<E> failableLongSupplier) {
        try {
            return failableLongSupplier.getAsLong();
        }
        catch (final Throwable t) {
            throw rethrow(t);
        }
    }
    
    public static <E extends Throwable> short getAsShort(final FailableShortSupplier<E> failableShortSupplier) {
        try {
            return failableShortSupplier.getAsShort();
        }
        catch (final Throwable t) {
            throw rethrow(t);
        }
    }
    
    public static RuntimeException rethrow(final Throwable t) {
        Objects.requireNonNull(t, "throwable");
        if (t instanceof RuntimeException) {
            throw (RuntimeException)t;
        }
        if (t instanceof Error) {
            throw (Error)t;
        }
        if (t instanceof IOException) {
            throw new UncheckedIOException((IOException)t);
        }
        throw new UndeclaredThrowableException(t);
    }
    
    public static <E extends Throwable> void run(final FailableRunnable<E> failableRunnable) {
        try {
            failableRunnable.run();
        }
        catch (final Throwable t) {
            throw rethrow(t);
        }
    }
    
    public static <E> Streams.FailableStream<E> stream(final Collection<E> collection) {
        return new Streams.FailableStream<E>(collection.stream());
    }
    
    public static <T> Streams.FailableStream<T> stream(final Stream<T> stream) {
        return new Streams.FailableStream<T>(stream);
    }
    
    public static <T, U, E extends Throwable> boolean test(final FailableBiPredicate<T, U, E> failableBiPredicate, final T t, final U u) {
        return getAsBoolean(() -> failableBiPredicate2.test(o, o2));
    }
    
    public static <T, E extends Throwable> boolean test(final FailablePredicate<T, E> failablePredicate, final T t) {
        return getAsBoolean(() -> failablePredicate2.test(o));
    }
    
    @SafeVarargs
    public static void tryWithResources(final FailableRunnable<? extends Throwable> failableRunnable, final FailableConsumer<Throwable, ? extends Throwable> failableConsumer, final FailableRunnable<? extends Throwable>... array) {
        FailableConsumer<Throwable, ? extends Throwable> failableConsumer2;
        if (failableConsumer == null) {
            failableConsumer2 = Failable::rethrow;
        }
        else {
            failableConsumer2 = failableConsumer;
        }
        if (array != null) {
            for (int length = array.length, i = 0; i < length; ++i) {
                Objects.requireNonNull(array[i], "runnable");
            }
        }
        Throwable t = null;
        try {
            failableRunnable.run();
        }
        catch (final Throwable t2) {
            t = t2;
        }
        if (array != null) {
            for (final FailableRunnable<? extends Throwable> failableRunnable2 : array) {
                try {
                    failableRunnable2.run();
                }
                catch (final Throwable t3) {
                    if (t == null) {
                        t = t3;
                    }
                }
            }
        }
        if (t != null) {
            try {
                failableConsumer2.accept(t);
            }
            catch (final Throwable t4) {
                throw rethrow(t4);
            }
        }
    }
    
    @SafeVarargs
    public static void tryWithResources(final FailableRunnable<? extends Throwable> failableRunnable, final FailableRunnable<? extends Throwable>... array) {
        tryWithResources(failableRunnable, (FailableConsumer<Throwable, ? extends Throwable>)null, array);
    }
    
    private Failable() {
    }
}
