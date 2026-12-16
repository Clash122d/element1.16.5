// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.panda_std;

import ru.elementcraft.commons.__libraries__.panda_std.stream.PandaStream;
import java.util.stream.Stream;
import java.util.NoSuchElementException;
import java.util.function.Consumer;
import java.util.List;
import java.util.Arrays;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.Collections;
import ru.elementcraft.commons.__libraries__.panda_std.collection.SingletonIterator;
import java.util.Iterator;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.panda_std.function.ThrowingRunnable;
import ru.elementcraft.commons.__libraries__.panda_std.function.ThrowingSupplier;
import java.util.function.Supplier;
import ru.elementcraft.commons.__libraries__.panda_std.reactive.Completable;
import java.util.Optional;
import org.jetbrains.annotations.Nullable;
import java.io.Serializable;

public class Option<T> implements Iterable<T>, Serializable
{
    private static final Option<?> NONE;
    @Nullable
    protected T value;
    
    protected Option(@Nullable final T value) {
        this.value = value;
    }
    
    public static <T> Option<T> none() {
        return (Option<T>)Option.NONE;
    }
    
    public static Option<Blank> blank() {
        return of(Blank.BLANK);
    }
    
    public static <T> Option<T> of(@Nullable final T value) {
        return (value != null) ? new Option<T>(value) : none();
    }
    
    public static <T> Option<T> ofOptional(final Optional<T> optional) {
        return of(optional.orElse(null));
    }
    
    public static <T> Option<Completable<T>> withCompleted(final T value) {
        return of(Completable.completed(value));
    }
    
    public static <T> Option<T> when(final boolean condition, @Nullable final T value) {
        return when(condition, () -> value);
    }
    
    public static <T> Option<T> when(final boolean condition, final Supplier<T> valueSupplier) {
        return condition ? of(valueSupplier.get()) : none();
    }
    
    public static <T> Option<T> flatWhen(final boolean condition, final Option<T> value) {
        return condition ? value : none();
    }
    
    public static <T> Option<T> flatWhen(final boolean condition, final Supplier<Option<T>> supplier) {
        return condition ? supplier.get() : none();
    }
    
    @Deprecated
    public static <T, E extends Throwable> Option<T> attempt(final Class<E> throwableType, final ThrowingSupplier<T, E> supplier) throws AttemptFailedException {
        return (Option<T>)supplyThrowing((Class<Throwable>)throwableType, (ThrowingSupplier<Object, Throwable>)supplier);
    }
    
    public static Option<Blank> runThrowing(final ThrowingRunnable<Exception> runnable) throws AttemptFailedException {
        return supplyThrowing(() -> {
            runnable.run();
            return Blank.BLANK;
        });
    }
    
    public static <T> Option<T> supplyThrowing(final ThrowingSupplier<T, Exception> supplier) throws AttemptFailedException {
        return supplyThrowing(Exception.class, supplier);
    }
    
    public static <T, E extends Throwable> Option<T> supplyThrowing(final Class<E> throwableType, final ThrowingSupplier<T, E> supplier) throws AttemptFailedException {
        try {
            return of(supplier.get());
        }
        catch (final Throwable throwable) {
            if (throwableType.isAssignableFrom(throwable.getClass())) {
                return none();
            }
            throw new AttemptFailedException(throwable);
        }
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.value);
    }
    
    @Override
    public boolean equals(@Nullable final Object to) {
        return to instanceof Option && this.contentEquals(((Option)to).value);
    }
    
    public boolean contentEquals(@Nullable final Object to) {
        return Objects.equals(this.value, to);
    }
    
    @Override
    public String toString() {
        return this.isEmpty() ? "Option{EMPTY}" : ("Option{'" + this.value + "'}");
    }
    
    @Override
    public Iterator<T> iterator() {
        return this.isDefined() ? new SingletonIterator<T>(this.value) : Collections.emptyIterator();
    }
    
    public Option<T> filter(final Predicate<T> predicate) {
        return (this.isDefined() && predicate.test(this.value)) ? this : none();
    }
    
    public Option<T> filterNot(final Predicate<T> predicate) {
        return this.filter(value -> !predicate.test(value));
    }
    
    public <R> Option<R> map(final Function<T, R> function) {
        return this.isDefined() ? of(function.apply(this.value)) : none();
    }
    
    public <R> Option<R> flatMap(final Function<T, Option<R>> function) {
        return this.isDefined() ? function.apply(this.value) : none();
    }
    
    public <R> Option<Pair<T, R>> associateWith(final Function<T, Option<R>> supplier) {
        return (Option<Pair<T, R>>)this.flatMap(a -> supplier.apply(a).map(b -> new Pair(a, b)));
    }
    
    @SafeVarargs
    public final <R> Option<R> match(final Case<T, R>... cases) {
        return this.match((List<? extends Case<T, R>>)Arrays.asList((Case<T, R>[])cases));
    }
    
    public <R> Option<R> match(final List<? extends Case<T, R>> cases) {
        for (final Case<T, R> currentCase : cases) {
            if (currentCase.getCondition().test(this.value)) {
                return of(currentCase.getValue().apply(this.value));
            }
        }
        return none();
    }
    
    public boolean is(final Predicate<T> predicate) {
        return this.isDefined() && predicate.test(this.value);
    }
    
    public boolean isNot(final Predicate<T> predicate) {
        return this.isDefined() && !predicate.test(this.value);
    }
    
    public <S> Option<S> is(final Class<S> type) {
        Objects.requireNonNull(type);
        final Option<Object> filter = this.filter(type::isInstance);
        Objects.requireNonNull(type);
        return filter.map(type::cast);
    }
    
    public Option<T> isNot(final Class<?> type) {
        Objects.requireNonNull(type);
        return this.filterNot(type::isInstance);
    }
    
    public Option<T> peek(final Consumer<T> consumer) {
        if (this.isDefined()) {
            consumer.accept(this.value);
        }
        return this;
    }
    
    public Option<T> peekIf(final Predicate<T> predicate, final Consumer<T> consumer) {
        return this.peek(value -> {
            if (predicate.test(value)) {
                consumer.accept(value);
            }
        });
    }
    
    public Option<T> peekIfNot(final Predicate<T> predicate, final Consumer<T> consumer) {
        return this.peek(value -> {
            if (!predicate.test(value)) {
                consumer.accept(value);
            }
        });
    }
    
    public Option<T> onEmpty(final Runnable runnable) {
        if (this.isEmpty()) {
            runnable.run();
        }
        return this;
    }
    
    public Option<T> orElse(final T value) {
        return this.isDefined() ? this : of(value);
    }
    
    public Option<T> orElse(final Option<T> value) {
        return this.isDefined() ? this : value;
    }
    
    public Option<T> orElse(final Supplier<Option<T>> supplier) {
        return this.isDefined() ? this : supplier.get();
    }
    
    public Option<T> orElseSupply(final Supplier<T> supplier) {
        return this.isDefined() ? this : of(supplier.get());
    }
    
    public <E extends Throwable> T orThrow(final Supplier<E> exceptionSupplier) throws E, Throwable {
        if (this.isEmpty()) {
            throw exceptionSupplier.get();
        }
        return this.value;
    }
    
    public T orElseGet(final T elseValue) {
        return this.isDefined() ? this.value : elseValue;
    }
    
    public T orElseGet(final Supplier<T> supplier) {
        return this.isDefined() ? this.value : supplier.get();
    }
    
    @Deprecated
    @Nullable
    public T getOrNull() {
        return this.value;
    }
    
    @Nullable
    public T orNull() {
        return this.value;
    }
    
    public T get() throws NoSuchElementException {
        if (this.isEmpty()) {
            throw new NoSuchElementException("Value is not defined");
        }
        return this.value;
    }
    
    public boolean isPresent() {
        return this.isDefined();
    }
    
    public boolean isDefined() {
        return this.value != null;
    }
    
    public boolean isEmpty() {
        return this.value == null;
    }
    
    public <R> PandaStream<R> toStream(final Function<T, Stream<R>> function) {
        return this.isDefined() ? PandaStream.of(function.apply(this.value)) : PandaStream.empty();
    }
    
    public PandaStream<T> toStream() {
        return PandaStream.of(this.toJavaStream());
    }
    
    public Stream<T> toJavaStream() {
        return this.isDefined() ? Stream.of(this.value) : Stream.empty();
    }
    
    public <E> Result<T, E> toResult(final E orElse) {
        return this.toResult(() -> orElse);
    }
    
    public <E> Result<T, E> toResult(final Supplier<E> orElse) {
        return this.isDefined() ? Result.ok(this.get()) : Result.error(orElse.get());
    }
    
    public Optional<T> toOptional() {
        return Optional.ofNullable(this.value);
    }
    
    static {
        NONE = new Option<Object>(null);
    }
}
