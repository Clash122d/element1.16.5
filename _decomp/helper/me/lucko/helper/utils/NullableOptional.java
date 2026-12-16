// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.utils;

import java.util.function.Supplier;
import java.util.function.Function;
import java.util.Objects;
import java.util.function.Predicate;
import java.util.function.Consumer;
import java.util.NoSuchElementException;
import java.util.Optional;
import javax.annotation.Nullable;
import javax.annotation.Nonnull;

public final class NullableOptional<T>
{
    private static final NullableOptional<?> EMPTY;
    private final T value;
    private final boolean isPresent;
    
    @Nonnull
    public static <T> NullableOptional<T> empty() {
        final NullableOptional<T> t = (NullableOptional<T>)NullableOptional.EMPTY;
        return t;
    }
    
    @Nonnull
    public static <T> NullableOptional<T> of(@Nullable final T value) {
        return new NullableOptional<T>(value);
    }
    
    @Nonnull
    public static <T> NullableOptional<T> fromOptional(@Nonnull final Optional<T> value) {
        return value.isPresent() ? of(value.get()) : empty();
    }
    
    private NullableOptional() {
        this.value = null;
        this.isPresent = false;
    }
    
    private NullableOptional(@Nullable final T value) {
        this.value = value;
        this.isPresent = true;
    }
    
    @Nullable
    public T get() {
        if (!this.isPresent()) {
            throw new NoSuchElementException("No value present");
        }
        return this.value;
    }
    
    @Nonnull
    public Optional<T> asOptional() {
        return this.isPresent() ? Optional.ofNullable(this.value) : Optional.empty();
    }
    
    public boolean isPresent() {
        return this.isPresent;
    }
    
    public void ifPresent(@Nonnull final Consumer<? super T> consumer) {
        if (this.isPresent()) {
            consumer.accept(this.value);
        }
    }
    
    @Nonnull
    public NullableOptional<T> filter(@Nonnull final Predicate<? super T> predicate) {
        Objects.requireNonNull(predicate);
        if (!this.isPresent()) {
            return this;
        }
        return predicate.test(this.value) ? this : empty();
    }
    
    @Nonnull
    public <U> NullableOptional<U> map(@Nonnull final Function<? super T, ? extends U> mapper) {
        Objects.requireNonNull(mapper);
        if (!this.isPresent()) {
            return empty();
        }
        return of((U)mapper.apply(this.value));
    }
    
    @Nonnull
    public <U> NullableOptional<U> flatMap(@Nonnull final Function<? super T, NullableOptional<U>> mapper) {
        Objects.requireNonNull(mapper);
        if (!this.isPresent()) {
            return empty();
        }
        return Objects.requireNonNull(mapper.apply(this.value));
    }
    
    @Nullable
    public T orElse(@Nullable final T other) {
        return this.isPresent() ? this.value : other;
    }
    
    @Nullable
    public T orElseGet(@Nonnull final Supplier<? extends T> other) {
        return this.isPresent() ? this.value : other.get();
    }
    
    @Nullable
    public <X extends Throwable> T orElseThrow(@Nonnull final Supplier<? extends X> exceptionSupplier) throws X, Throwable {
        if (this.isPresent()) {
            return this.value;
        }
        throw (Throwable)exceptionSupplier.get();
    }
    
    @Override
    public boolean equals(final Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof NullableOptional)) {
            return false;
        }
        final NullableOptional<?> other = (NullableOptional<?>)obj;
        return this.isPresent == other.isPresent && Objects.equals(this.value, other.value);
    }
    
    @Override
    public int hashCode() {
        if (!this.isPresent) {
            return -1;
        }
        return Objects.hashCode(this.value);
    }
    
    @Override
    public String toString() {
        return this.isPresent() ? String.format("NullableOptional[%s]", this.value) : "NullableOptional.empty";
    }
    
    static {
        EMPTY = new NullableOptional<Object>();
    }
}
