// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.panda_std;

import ru.elementcraft.commons.__libraries__.panda_std.function.ThrowingFunction;
import java.util.function.Consumer;
import java.util.Objects;
import java.util.function.Predicate;
import java.util.function.Function;
import java.util.function.BiFunction;
import ru.elementcraft.commons.__libraries__.panda_std.function.ThrowingSupplier;
import ru.elementcraft.commons.__libraries__.panda_std.function.ThrowingRunnable;
import java.util.function.Supplier;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public class Result<VALUE, ERROR>
{
    private final State state;
    private final VALUE value;
    private final ERROR error;
    
    private Result(final State state, @Nullable final VALUE value, @Nullable final ERROR error) {
        if (value != null && error != null) {
            throw new IllegalStateException("Value and error are not null - Cannot determine state of Result");
        }
        this.state = state;
        this.value = value;
        this.error = error;
    }
    
    @NotNull
    public static <VALUE, ERROR> Result<VALUE, ERROR> ok(final VALUE value) {
        return new Result<VALUE, ERROR>(State.OK, value, null);
    }
    
    @NotNull
    public static <ERROR> Result<Blank, ERROR> ok() {
        return new Result<Blank, ERROR>(State.OK, Blank.BLANK, null);
    }
    
    @NotNull
    public static <VALUE, ERROR> Result<VALUE, ERROR> error(final ERROR err) {
        return new Result<VALUE, ERROR>(State.ERROR, null, err);
    }
    
    @NotNull
    public static <VALUE> Result<VALUE, Blank> error() {
        return new Result<VALUE, Blank>(State.ERROR, null, Blank.BLANK);
    }
    
    @NotNull
    public static <VALUE, ERROR> Result<VALUE, ERROR> when(final boolean condition, @NotNull final Supplier<VALUE> value, @NotNull final Supplier<ERROR> err) {
        return condition ? ok(value.get()) : error(err.get());
    }
    
    @NotNull
    public static <VALUE, ERROR> Result<VALUE, ERROR> when(final boolean condition, final VALUE value, final ERROR err) {
        return condition ? ok(value) : error(err);
    }
    
    @NotNull
    public static <ERROR extends Exception> Result<Void, Exception> runThrowing(@NotNull final ThrowingRunnable<Exception> runnable) throws AttemptFailedException {
        return runThrowing(Exception.class, runnable);
    }
    
    @NotNull
    public static <ERROR extends Throwable> Result<Void, ERROR> runThrowing(@NotNull final Class<? extends ERROR> exceptionType, @NotNull final ThrowingRunnable<ERROR> runnable) throws AttemptFailedException {
        return supplyThrowing(exceptionType, () -> {
            runnable.run();
            return Blank.voidness();
        });
    }
    
    @Deprecated
    @NotNull
    public static <VALUE> Result<VALUE, Exception> attempt(@NotNull final ThrowingSupplier<VALUE, Exception> supplier) {
        return supplyThrowing(Exception.class, supplier);
    }
    
    @Deprecated
    @NotNull
    public static <VALUE, ERROR extends Throwable> Result<VALUE, ERROR> attempt(@NotNull final Class<? extends ERROR> exceptionType, @NotNull final ThrowingSupplier<VALUE, ERROR> supplier) throws AttemptFailedException {
        return (Result<VALUE, ERROR>)supplyThrowing(exceptionType, (ThrowingSupplier<Object, Throwable>)supplier);
    }
    
    @NotNull
    public static <VALUE> Result<VALUE, Exception> supplyThrowing(@NotNull final ThrowingSupplier<VALUE, Exception> supplier) {
        return supplyThrowing(Exception.class, supplier);
    }
    
    @NotNull
    public static <VALUE, ERROR extends Throwable> Result<VALUE, ERROR> supplyThrowing(@NotNull final Class<? extends ERROR> exceptionType, @NotNull final ThrowingSupplier<VALUE, ERROR> supplier) throws AttemptFailedException {
        try {
            return ok(supplier.get());
        }
        catch (final Throwable throwable) {
            if (exceptionType.isAssignableFrom(throwable.getClass())) {
                return error(throwable);
            }
            throw new AttemptFailedException(throwable);
        }
    }
    
    @NotNull
    public <SECOND_VALUE, R> Result<R, ERROR> merge(@NotNull final Result<SECOND_VALUE, ? extends ERROR> second, @NotNull final BiFunction<VALUE, SECOND_VALUE, R> mergeFunction) {
        return this.flatMap(firstValue -> second.map(secondValue -> mergeFunction.apply(firstValue, secondValue)));
    }
    
    @NotNull
    public <MAPPED_VALUE> Result<MAPPED_VALUE, ERROR> map(@NotNull final Function<VALUE, MAPPED_VALUE> function) {
        return this.isOk() ? ok(function.apply(this.get())) : this.projectToError();
    }
    
    @NotNull
    public Result<Blank, ERROR> mapToBlank() {
        return this.isOk() ? ok() : this.projectToError();
    }
    
    @NotNull
    public Result<VALUE, Blank> mapErrToBlank() {
        return this.isErr() ? error() : this.projectToValue();
    }
    
    @NotNull
    public <MAPPED_ERROR> Result<VALUE, MAPPED_ERROR> mapErr(@NotNull final Function<ERROR, MAPPED_ERROR> function) {
        return this.isOk() ? this.projectToValue() : error(function.apply(this.getError()));
    }
    
    @NotNull
    public <MAPPED_VALUE> Result<MAPPED_VALUE, ERROR> flatMap(@NotNull final Function<VALUE, Result<MAPPED_VALUE, ? extends ERROR>> function) {
        return (Result<MAPPED_VALUE, ERROR>)(this.isOk() ? function.apply(this.get()) : this.projectToError());
    }
    
    @NotNull
    public <MAPPED_ERROR> Result<VALUE, MAPPED_ERROR> flatMapErr(@NotNull final Function<ERROR, Result<? extends VALUE, MAPPED_ERROR>> function) {
        return (Result<VALUE, MAPPED_ERROR>)(this.isErr() ? function.apply(this.getError()) : this.projectToValue());
    }
    
    @NotNull
    public Result<VALUE, ERROR> filter(@NotNull final Predicate<VALUE> predicate, @NotNull final Function<VALUE, ERROR> errorSupplier) {
        return (this.isOk() && !predicate.test(this.get())) ? error(errorSupplier.apply(this.get())) : this;
    }
    
    @NotNull
    public Result<VALUE, ERROR> filterNot(@NotNull final Predicate<VALUE> predicate, @NotNull final Function<VALUE, ERROR> errorSupplier) {
        return this.filter(value -> !predicate.test(value), errorSupplier);
    }
    
    public <COMMON> COMMON fold(@NotNull final Function<VALUE, COMMON> valueMerge, @NotNull final Function<ERROR, COMMON> errorMerge) {
        return this.isOk() ? valueMerge.apply(this.get()) : errorMerge.apply(this.getError());
    }
    
    public boolean matches(final Predicate<VALUE> condition) {
        return this.isOk() && condition.test(this.value);
    }
    
    @NotNull
    public <MAPPED_VALUE> Result<MAPPED_VALUE, ERROR> is(@NotNull final Class<MAPPED_VALUE> type, @NotNull final Function<VALUE, ERROR> errorSupplier) {
        Objects.requireNonNull(type);
        final Result<Object, ERROR> filter = this.filter(type::isInstance, (Function<Object, ERROR>)errorSupplier);
        Objects.requireNonNull(type);
        return filter.map(type::cast);
    }
    
    @NotNull
    public Result<ERROR, VALUE> swap() {
        return this.isOk() ? error(this.get()) : ok(this.getError());
    }
    
    public Result<VALUE, ERROR> consume(@NotNull final Consumer<VALUE> valueConsumer, @NotNull final Consumer<ERROR> errorConsumer) {
        return this.peek(valueConsumer).onError(errorConsumer);
    }
    
    @NotNull
    public <REQUIRED_VALUE, REQUIRED_ERROR> Result<REQUIRED_VALUE, REQUIRED_ERROR> project() {
        return (Result<REQUIRED_VALUE, REQUIRED_ERROR>)this;
    }
    
    @NotNull
    public <REQUIRED_ERROR> Result<VALUE, REQUIRED_ERROR> projectToValue() {
        return (Result<VALUE, REQUIRED_ERROR>)this;
    }
    
    @NotNull
    public <REQUIRED_VALUE> Result<REQUIRED_VALUE, ERROR> projectToError() {
        return (Result<REQUIRED_VALUE, ERROR>)this;
    }
    
    @NotNull
    public Result<VALUE, ERROR> orElse(@NotNull final Function<ERROR, Result<VALUE, ERROR>> orElse) {
        return this.isOk() ? this : orElse.apply(this.getError());
    }
    
    @NotNull
    public VALUE orElseGet(@NotNull final Function<ERROR, VALUE> orElse) {
        return this.isOk() ? this.get() : orElse.apply(this.getError());
    }
    
    @NotNull
    public <E extends Exception> VALUE orThrow(@NotNull final ThrowingFunction<ERROR, E, E> consumer) throws E, Exception {
        if (this.isOk()) {
            return this.get();
        }
        throw consumer.apply(this.getError());
    }
    
    @Deprecated
    @NotNull
    public <E extends Exception> VALUE orElseThrow(@NotNull final ThrowingFunction<ERROR, E, E> consumer) throws E, Exception {
        return this.orThrow((ThrowingFunction<ERROR, Exception, Exception>)consumer);
    }
    
    @NotNull
    public Result<VALUE, ERROR> peek(@NotNull final Consumer<VALUE> consumer) {
        if (this.isOk()) {
            consumer.accept(this.get());
        }
        return this;
    }
    
    @NotNull
    public Result<VALUE, ERROR> onError(@NotNull final Consumer<ERROR> consumer) {
        if (this.isErr()) {
            consumer.accept(this.getError());
        }
        return this;
    }
    
    public boolean isOk() {
        return this.state == State.OK;
    }
    
    public boolean isErr() {
        return this.state == State.ERROR;
    }
    
    public VALUE get() {
        if (this.isErr()) {
            throw new IllegalStateException("Result contains error - Cannot get the success value");
        }
        return this.value;
    }
    
    public ERROR getError() {
        if (this.isOk()) {
            throw new IllegalStateException("Result completed successfully - Cannot get the error value");
        }
        return this.error;
    }
    
    public Object getAny() {
        return this.isOk() ? this.value : this.error;
    }
    
    public <AS> AS getAnyAs() {
        return (AS)this.getAny();
    }
    
    @NotNull
    public Option<VALUE> toOption() {
        return Option.of(this.value);
    }
    
    @NotNull
    public Option<ERROR> errorToOption() {
        return Option.of(this.error);
    }
    
    @Nullable
    public VALUE orNull() {
        return this.value;
    }
    
    public State getState() {
        return this.state;
    }
    
    @Override
    public boolean equals(final Object to) {
        if (this == to) {
            return true;
        }
        if (to == null || this.getClass() != to.getClass()) {
            return false;
        }
        final Result<?, ?> other = (Result<?, ?>)to;
        return Objects.equals(this.value, other.value) && Objects.equals(this.error, other.error);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.value, this.error);
    }
    
    @Override
    public String toString() {
        return "Result{" + (this.isOk() ? ("VALUE=" + this.value) : ("ERR=" + this.error)) + "}";
    }
    
    public enum State
    {
        OK, 
        ERROR;
    }
}
