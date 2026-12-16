// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.function.chain;

import java.util.Optional;
import java.util.function.Function;
import java.util.function.Supplier;
import java.util.function.Predicate;
import java.util.Objects;
import java.util.function.Consumer;
import javax.annotation.Nullable;
import me.lucko.helper.utils.annotation.NonnullByDefault;

@NonnullByDefault
class SimpleChain<T> implements Chain<T>
{
    @Nullable
    private T object;
    
    SimpleChain(@Nullable final T object) {
        this.object = object;
    }
    
    @Override
    public Chain<T> apply(final Consumer<? super T> action) {
        Objects.requireNonNull(action, "action");
        action.accept(this.object);
        return this;
    }
    
    @Override
    public Chain<T> applyIf(final Predicate<? super T> test, final Consumer<? super T> action) {
        Objects.requireNonNull(test, "test");
        Objects.requireNonNull(action, "action");
        if (test.test(this.object)) {
            action.accept(this.object);
        }
        return this;
    }
    
    @Override
    public Chain<T> applyIfNonNull(final Consumer<? super T> action) {
        Objects.requireNonNull(action, "action");
        if (this.object != null) {
            action.accept(this.object);
        }
        return this;
    }
    
    @Override
    public Chain<T> orElse(final Predicate<? super T> test, final T failValue) {
        Objects.requireNonNull(test, "test");
        if (!test.test(this.object)) {
            this.object = failValue;
        }
        return this;
    }
    
    @Override
    public Chain<T> orElseIfNull(final T otherValue) {
        if (this.object == null) {
            this.object = otherValue;
        }
        return this;
    }
    
    @Override
    public Chain<T> orElseGet(final Predicate<? super T> test, final Supplier<? extends T> failSupplier) {
        Objects.requireNonNull(test, "test");
        Objects.requireNonNull(failSupplier, "failSupplier");
        if (!test.test(this.object)) {
            this.object = (T)failSupplier.get();
        }
        return this;
    }
    
    @Override
    public Chain<T> orElseGetIfNull(final Supplier<? extends T> supplier) {
        Objects.requireNonNull(supplier, "supplier");
        if (this.object == null) {
            this.object = (T)supplier.get();
        }
        return this;
    }
    
    @Override
    public <R> Chain<R> ifElse(final Predicate<? super T> test, final R passValue, final R failValue) {
        Objects.requireNonNull(test, "test");
        return test.test(this.object) ? this.map(s -> passValue) : this.map(s -> failValue);
    }
    
    @Override
    public <R> Chain<R> map(final Function<? super T, ? extends R> mapper) {
        Objects.requireNonNull(mapper, "mapper");
        final R result = (R)mapper.apply(this.object);
        if (result == this.object) {
            return (Chain<R>)this;
        }
        return new SimpleChain<R>(result);
    }
    
    @Override
    public <R> Chain<R> mapOrElse(final Predicate<? super T> test, final Function<? super T, ? extends R> passedMapper, final R otherValue) {
        Objects.requireNonNull(test, "test");
        Objects.requireNonNull(passedMapper, "passedMapper");
        return this.mapOrElse(test, passedMapper, s -> otherValue);
    }
    
    @Override
    public <R> Chain<R> mapOrElse(final Predicate<? super T> test, final Function<? super T, ? extends R> passedMapper, final Function<? super T, ? extends R> failedMapper) {
        Objects.requireNonNull(test, "test");
        Objects.requireNonNull(passedMapper, "passedMapper");
        Objects.requireNonNull(failedMapper, "failedMapper");
        return test.test(this.object) ? this.map(passedMapper) : this.map(failedMapper);
    }
    
    @Override
    public <R> Chain<R> mapNullSafe(final Function<? super T, ? extends R> nonNullMapper, final R otherValue) {
        Objects.requireNonNull(nonNullMapper, "nonNullMapper");
        return this.mapNullSafeGet(nonNullMapper, () -> otherValue);
    }
    
    @Override
    public <R> Chain<R> mapNullSafeGet(final Function<? super T, ? extends R> nonNullMapper, final Supplier<? extends R> nullSupplier) {
        Objects.requireNonNull(nonNullMapper, "nonNullMapper");
        Objects.requireNonNull(nullSupplier, "nullSupplier");
        final R result = (this.object != null) ? nonNullMapper.apply(this.object) : nullSupplier.get();
        if (result == this.object) {
            return (Chain<R>)this;
        }
        return new SimpleChain<R>(result);
    }
    
    @Override
    public <R> Chain<R> flatMap(final Function<? super T, ? extends Chain<? extends R>> mapper) {
        Objects.requireNonNull(mapper, "mapper");
        return (Chain)mapper.apply(this.object);
    }
    
    @Override
    public Optional<T> end() {
        return Optional.ofNullable(this.object);
    }
    
    @Nullable
    @Override
    public T endOrNull() {
        return this.object;
    }
}
