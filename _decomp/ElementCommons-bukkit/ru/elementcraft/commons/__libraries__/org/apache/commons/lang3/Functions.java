// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.apache.commons.lang3;

import ru.elementcraft.commons.__libraries__.org.apache.commons.lang3.function.FailableConsumer;
import ru.elementcraft.commons.__libraries__.org.apache.commons.lang3.function.Failable;
import java.util.Arrays;
import ru.elementcraft.commons.__libraries__.org.apache.commons.lang3.function.FailableRunnable;
import java.util.stream.Stream;
import java.util.Collection;
import java.lang.reflect.UndeclaredThrowableException;
import java.io.UncheckedIOException;
import java.io.IOException;
import ru.elementcraft.commons.__libraries__.org.apache.commons.lang3.exception.ExceptionUtils;
import ru.elementcraft.commons.__libraries__.org.apache.commons.lang3.function.FailableBooleanSupplier;
import java.util.Objects;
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
    public static <O1, O2, T extends Throwable> void accept(final FailableBiConsumer<O1, O2, T> consumer, final O1 object1, final O2 object2) {
        run(() -> consumer.accept(object1, object2));
    }
    
    public static <O, T extends Throwable> void accept(final FailableConsumer<O, T> consumer, final O object) {
        run(() -> consumer.accept(object));
    }
    
    public static <O1, O2, O, T extends Throwable> O apply(final FailableBiFunction<O1, O2, O, T> function, final O1 input1, final O2 input2) {
        return get(() -> function.apply(input1, input2));
    }
    
    public static <I, O, T extends Throwable> O apply(final FailableFunction<I, O, T> function, final I input) {
        return get(() -> function.apply(input));
    }
    
    public static <O1, O2> BiConsumer<O1, O2> asBiConsumer(final FailableBiConsumer<O1, O2, ?> consumer) {
        return (input1, input2) -> accept((FailableBiConsumer<Object, Object, Throwable>)consumer, input1, input2);
    }
    
    public static <O1, O2, O> BiFunction<O1, O2, O> asBiFunction(final FailableBiFunction<O1, O2, O, ?> function) {
        return (BiFunction<O1, O2, O>)((input1, input2) -> apply((FailableBiFunction<Object, Object, Object, Throwable>)function, input1, input2));
    }
    
    public static <O1, O2> BiPredicate<O1, O2> asBiPredicate(final FailableBiPredicate<O1, O2, ?> predicate) {
        return (input1, input2) -> test((FailableBiPredicate<Object, Object, Throwable>)predicate, input1, input2);
    }
    
    public static <O> Callable<O> asCallable(final FailableCallable<O, ?> callable) {
        return (Callable<O>)(() -> call((FailableCallable<Object, Throwable>)callable));
    }
    
    public static <I> Consumer<I> asConsumer(final FailableConsumer<I, ?> consumer) {
        return input -> accept((FailableConsumer<Object, Throwable>)consumer, input);
    }
    
    public static <I, O> Function<I, O> asFunction(final FailableFunction<I, O, ?> function) {
        return (Function<I, O>)(input -> apply((FailableFunction<Object, Object, Throwable>)function, input));
    }
    
    public static <I> Predicate<I> asPredicate(final FailablePredicate<I, ?> predicate) {
        return input -> test((FailablePredicate<Object, Throwable>)predicate, input);
    }
    
    public static Runnable asRunnable(final FailableRunnable<?> runnable) {
        return () -> run((FailableRunnable<Throwable>)runnable);
    }
    
    public static <O> Supplier<O> asSupplier(final FailableSupplier<O, ?> supplier) {
        return (Supplier<O>)(() -> get((FailableSupplier<Object, Throwable>)supplier));
    }
    
    public static <O, T extends Throwable> O call(final FailableCallable<O, T> callable) {
        Objects.requireNonNull(callable);
        return get(callable::call);
    }
    
    public static <O, T extends Throwable> O get(final FailableSupplier<O, T> supplier) {
        try {
            return supplier.get();
        }
        catch (final Throwable t) {
            throw rethrow(t);
        }
    }
    
    private static <T extends Throwable> boolean getAsBoolean(final FailableBooleanSupplier<T> supplier) {
        try {
            return supplier.getAsBoolean();
        }
        catch (final Throwable t) {
            throw rethrow(t);
        }
    }
    
    public static RuntimeException rethrow(final Throwable throwable) {
        Objects.requireNonNull(throwable, "throwable");
        ExceptionUtils.throwUnchecked(throwable);
        if (throwable instanceof IOException) {
            throw new UncheckedIOException((IOException)throwable);
        }
        throw new UndeclaredThrowableException(throwable);
    }
    
    public static <T extends Throwable> void run(final FailableRunnable<T> runnable) {
        try {
            runnable.run();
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
    
    public static <O1, O2, T extends Throwable> boolean test(final FailableBiPredicate<O1, O2, T> predicate, final O1 object1, final O2 object2) {
        return getAsBoolean(() -> predicate.test(object1, object2));
    }
    
    public static <O, T extends Throwable> boolean test(final FailablePredicate<O, T> predicate, final O object) {
        return getAsBoolean(() -> predicate.test(object));
    }
    
    @SafeVarargs
    public static void tryWithResources(final FailableRunnable<? extends Throwable> action, final FailableConsumer<Throwable, ? extends Throwable> errorHandler, final FailableRunnable<? extends Throwable>... resources) {
        final ru.elementcraft.commons.__libraries__.org.apache.commons.lang3.function.FailableRunnable<?>[] fr = new ru.elementcraft.commons.__libraries__.org.apache.commons.lang3.function.FailableRunnable[resources.length];
        Arrays.setAll(fr, i -> () -> resources[i].run());
        Objects.requireNonNull(action);
        final ru.elementcraft.commons.__libraries__.org.apache.commons.lang3.function.FailableRunnable<? extends Throwable> action2 = action::run;
        ru.elementcraft.commons.__libraries__.org.apache.commons.lang3.function.FailableConsumer<Throwable, ? extends Throwable> errorHandler2;
        if (errorHandler != null) {
            Objects.requireNonNull(errorHandler);
            errorHandler2 = errorHandler::accept;
        }
        else {
            errorHandler2 = null;
        }
        Failable.tryWithResources(action2, errorHandler2, (ru.elementcraft.commons.__libraries__.org.apache.commons.lang3.function.FailableRunnable<? extends Throwable>[])fr);
    }
    
    @SafeVarargs
    public static void tryWithResources(final FailableRunnable<? extends Throwable> action, final FailableRunnable<? extends Throwable>... resources) {
        tryWithResources(action, (FailableConsumer<Throwable, ? extends Throwable>)null, resources);
    }
    
    @Deprecated
    @FunctionalInterface
    public interface FailableBiConsumer<O1, O2, T extends Throwable>
    {
        void accept(final O1 p0, final O2 p1) throws T, Throwable;
    }
    
    @Deprecated
    @FunctionalInterface
    public interface FailableRunnable<T extends Throwable>
    {
        void run() throws T, Throwable;
    }
    
    @Deprecated
    @FunctionalInterface
    public interface FailableConsumer<O, T extends Throwable>
    {
        void accept(final O p0) throws T, Throwable;
    }
    
    @Deprecated
    @FunctionalInterface
    public interface FailableBiFunction<O1, O2, R, T extends Throwable>
    {
        R apply(final O1 p0, final O2 p1) throws T, Throwable;
    }
    
    @Deprecated
    @FunctionalInterface
    public interface FailableSupplier<R, T extends Throwable>
    {
        R get() throws T, Throwable;
    }
    
    @Deprecated
    @FunctionalInterface
    public interface FailableFunction<I, R, T extends Throwable>
    {
        R apply(final I p0) throws T, Throwable;
    }
    
    @Deprecated
    @FunctionalInterface
    public interface FailableBiPredicate<O1, O2, T extends Throwable>
    {
        boolean test(final O1 p0, final O2 p1) throws T, Throwable;
    }
    
    @Deprecated
    @FunctionalInterface
    public interface FailableCallable<R, T extends Throwable>
    {
        R call() throws T, Throwable;
    }
    
    @Deprecated
    @FunctionalInterface
    public interface FailablePredicate<I, T extends Throwable>
    {
        boolean test(final I p0) throws T, Throwable;
    }
}
