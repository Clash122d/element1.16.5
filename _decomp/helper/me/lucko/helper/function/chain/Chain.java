// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.function.chain;

import java.util.function.Function;
import java.util.function.Supplier;
import java.util.function.Predicate;
import java.util.function.Consumer;
import javax.annotation.Nonnull;
import java.util.Optional;
import javax.annotation.Nullable;
import me.lucko.helper.utils.annotation.NonnullByDefault;

@NonnullByDefault
public interface Chain<T>
{
    default <T> Chain<T> start(@Nullable final T object) {
        return new SimpleChain<T>(object);
    }
    
    default <T> Chain<T> startOpt(@Nonnull final Optional<T> optional) {
        return new SimpleChain<T>(optional.orElse(null));
    }
    
    Chain<T> apply(final Consumer<? super T> p0);
    
    Chain<T> applyIf(final Predicate<? super T> p0, final Consumer<? super T> p1);
    
    Chain<T> applyIfNonNull(final Consumer<? super T> p0);
    
    Chain<T> orElse(final Predicate<? super T> p0, final T p1);
    
    Chain<T> orElseIfNull(final T p0);
    
    Chain<T> orElseGet(final Predicate<? super T> p0, final Supplier<? extends T> p1);
    
    Chain<T> orElseGetIfNull(final Supplier<? extends T> p0);
    
     <R> Chain<R> ifElse(final Predicate<? super T> p0, final R p1, final R p2);
    
     <R> Chain<R> map(final Function<? super T, ? extends R> p0);
    
     <R> Chain<R> mapOrElse(final Predicate<? super T> p0, final Function<? super T, ? extends R> p1, final R p2);
    
     <R> Chain<R> mapOrElse(final Predicate<? super T> p0, final Function<? super T, ? extends R> p1, final Function<? super T, ? extends R> p2);
    
     <R> Chain<R> mapNullSafe(final Function<? super T, ? extends R> p0, final R p1);
    
     <R> Chain<R> mapNullSafeGet(final Function<? super T, ? extends R> p0, final Supplier<? extends R> p1);
    
     <R> Chain<R> flatMap(final Function<? super T, ? extends Chain<? extends R>> p0);
    
    Optional<T> end();
    
    @Nullable
    T endOrNull();
}
