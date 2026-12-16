// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.commons.lang3;

import java.util.stream.Stream;
import java.util.Collection;
import java.lang.reflect.UndeclaredThrowableException;
import java.io.UncheckedIOException;
import java.io.IOException;
import java.util.Objects;
import org.apache.commons.lang3.function.FailableBooleanSupplier;
import java.util.function.Supplier;
import java.util.function.Predicate;
import java.util.function.Function;
import java.util.function.Consumer;
import java.util.concurrent.Callable;
import java.util.function.BiPredicate;
import java.util.function.BiFunction;
import java.util.function.BiConsumer;

@Deprecated
public class Functions
{
    public static <O1, O2, T extends Throwable> void accept(final FailableBiConsumer<O1, O2, T> failableBiConsumer, final O1 o1, final O2 o2) {
        run(() -> failableBiConsumer2.accept(o3, o4));
    }
    
    public static <O, T extends Throwable> void accept(final FailableConsumer<O, T> failableConsumer, final O o) {
        run(() -> failableConsumer2.accept(o2));
    }
    
    public static <O1, O2, O, T extends Throwable> O apply(final FailableBiFunction<O1, O2, O, T> failableBiFunction, final O1 o1, final O2 o2) {
        return get(() -> failableBiFunction2.apply(o3, o4));
    }
    
    public static <I, O, T extends Throwable> O apply(final FailableFunction<I, O, T> failableFunction, final I n) {
        return get(() -> failableFunction2.apply(o));
    }
    
    public static <O1, O2> BiConsumer<O1, O2> asBiConsumer(final FailableBiConsumer<O1, O2, ?> failableBiConsumer) {
        return (o, o2) -> accept((FailableBiConsumer<Object, Object, Throwable>)failableBiConsumer2, o, o2);
    }
    
    public static <O1, O2, O> BiFunction<O1, O2, O> asBiFunction(final FailableBiFunction<O1, O2, O, ?> failableBiFunction) {
        return (BiFunction<O1, O2, O>)((o2, o4) -> apply((FailableBiFunction<Object, Object, Object, Throwable>)failableBiFunction2, o2, o4));
    }
    
    public static <O1, O2> BiPredicate<O1, O2> asBiPredicate(final FailableBiPredicate<O1, O2, ?> failableBiPredicate) {
        return (o, o2) -> test((FailableBiPredicate<Object, Object, Throwable>)failableBiPredicate2, o, o2);
    }
    
    public static <O> Callable<O> asCallable(final FailableCallable<O, ?> failableCallable) {
        return (Callable<O>)(() -> call((FailableCallable<Object, Throwable>)failableCallable2));
    }
    
    public static <I> Consumer<I> asConsumer(final FailableConsumer<I, ?> failableConsumer) {
        return o -> accept((FailableConsumer<Object, Throwable>)failableConsumer2, o);
    }
    
    public static <I, O> Function<I, O> asFunction(final FailableFunction<I, O, ?> failableFunction) {
        return (Function<I, O>)(o2 -> apply((FailableFunction<Object, Object, Throwable>)failableFunction2, o2));
    }
    
    public static <I> Predicate<I> asPredicate(final FailablePredicate<I, ?> failablePredicate) {
        return o -> test((FailablePredicate<Object, Throwable>)failablePredicate2, o);
    }
    
    public static Runnable asRunnable(final FailableRunnable<?> failableRunnable) {
        return () -> run((FailableRunnable<Throwable>)failableRunnable2);
    }
    
    public static <O> Supplier<O> asSupplier(final FailableSupplier<O, ?> failableSupplier) {
        return (Supplier<O>)(() -> get((FailableSupplier<Object, Throwable>)failableSupplier2));
    }
    
    public static <O, T extends Throwable> O call(final FailableCallable<O, T> failableCallable) {
        return get(failableCallable::call);
    }
    
    public static <O, T extends Throwable> O get(final FailableSupplier<O, T> failableSupplier) {
        try {
            return failableSupplier.get();
        }
        catch (final Throwable t) {
            throw rethrow(t);
        }
    }
    
    private static <T extends Throwable> boolean getAsBoolean(final FailableBooleanSupplier<T> failableBooleanSupplier) {
        try {
            return failableBooleanSupplier.getAsBoolean();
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
    
    public static <T extends Throwable> void run(final FailableRunnable<T> failableRunnable) {
        try {
            failableRunnable.run();
        }
        catch (final Throwable t) {
            throw rethrow(t);
        }
    }
    
    public static <O> Streams.FailableStream<O> stream(final Collection<O> collection) {
        return new Streams.FailableStream<O>(collection.stream());
    }
    
    public static <O> Streams.FailableStream<O> stream(final Stream<O> stream) {
        return new Streams.FailableStream<O>(stream);
    }
    
    public static <O1, O2, T extends Throwable> boolean test(final FailableBiPredicate<O1, O2, T> failableBiPredicate, final O1 o1, final O2 o2) {
        return getAsBoolean(() -> failableBiPredicate2.test(o3, o4));
    }
    
    public static <O, T extends Throwable> boolean test(final FailablePredicate<O, T> failablePredicate, final O o) {
        return getAsBoolean(() -> failablePredicate2.test(o2));
    }
    
    @SafeVarargs
    public static void tryWithResources(final FailableRunnable<? extends Throwable> failableRunnable, final FailableConsumer<Throwable, ? extends Throwable> failableConsumer, final FailableRunnable<? extends Throwable>... array) {
        FailableConsumer<Throwable, ? extends Throwable> failableConsumer2;
        if (failableConsumer == null) {
            failableConsumer2 = Functions::rethrow;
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
    
    @Deprecated
    @FunctionalInterface
    public interface FailableSupplier<R, T extends Throwable>
    {
        R get() throws T, Throwable;
    }
    
    @Deprecated
    @FunctionalInterface
    public interface FailableRunnable<T extends Throwable>
    {
        void run() throws T, Throwable;
    }
    
    @Deprecated
    @FunctionalInterface
    public interface FailablePredicate<I, T extends Throwable>
    {
        boolean test(final I p0) throws T, Throwable;
    }
    
    @Deprecated
    @FunctionalInterface
    public interface FailableFunction<I, R, T extends Throwable>
    {
        R apply(final I p0) throws T, Throwable;
    }
    
    @Deprecated
    @FunctionalInterface
    public interface FailableConsumer<O, T extends Throwable>
    {
        void accept(final O p0) throws T, Throwable;
    }
    
    @Deprecated
    @FunctionalInterface
    public interface FailableCallable<R, T extends Throwable>
    {
        R call() throws T, Throwable;
    }
    
    @Deprecated
    @FunctionalInterface
    public interface FailableBiPredicate<O1, O2, T extends Throwable>
    {
        boolean test(final O1 p0, final O2 p1) throws T, Throwable;
    }
    
    @Deprecated
    @FunctionalInterface
    public interface FailableBiFunction<O1, O2, R, T extends Throwable>
    {
        R apply(final O1 p0, final O2 p1) throws T, Throwable;
    }
    
    @Deprecated
    @FunctionalInterface
    public interface FailableBiConsumer<O1, O2, T extends Throwable>
    {
        void accept(final O1 p0, final O2 p1) throws T, Throwable;
    }
}
