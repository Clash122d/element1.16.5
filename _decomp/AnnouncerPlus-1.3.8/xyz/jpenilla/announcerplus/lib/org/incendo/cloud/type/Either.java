// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.org.incendo.cloud.type;

import java.util.function.Function;
import java.util.Optional;
import java.util.Objects;
import org.immutables.value.Value;
import org.apiguardian.api.API;

@API(status = API.Status.STABLE)
@Value.Immutable
public interface Either<U, V>
{
    default <U, V> Either<U, V> ofPrimary(final U value) {
        return (Either<U, V>)EitherImpl.of((Object)Objects.requireNonNull((U)value, "value"), (Object)null);
    }
    
    default <U, V> Either<U, V> ofFallback(final V value) {
        return (Either<U, V>)EitherImpl.of((Object)null, (Object)Objects.requireNonNull((V)value, "value"));
    }
    
    Optional<U> primary();
    
    Optional<V> fallback();
    
    default U primaryOrMapFallback(final Function<V, U> mapFallback) {
        return this.primary().orElseGet(() -> mapFallback.apply(this.fallback().get()));
    }
    
    default V fallbackOrMapPrimary(final Function<U, V> mapPrimary) {
        return this.fallback().orElseGet(() -> mapPrimary.apply(this.primary().get()));
    }
    
    default <R> R mapEither(final Function<U, R> mapPrimary, final Function<V, R> mapFallback) {
        return this.primary().map((Function<? super U, ? extends R>)mapPrimary).orElseGet(() -> this.fallback().map((Function<? super V, ?>)mapFallback).get());
    }
}
