// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.org.incendo.cloud.type;

import java.util.Objects;
import java.util.Optional;
import javax.annotation.Nullable;
import javax.annotation.concurrent.Immutable;
import org.immutables.value.Generated;
import org.apiguardian.api.API;
import javax.annotation.CheckReturnValue;
import javax.annotation.ParametersAreNonnullByDefault;

@ParametersAreNonnullByDefault
@CheckReturnValue
@API(status = API.Status.INTERNAL, consumers = { "xyz.jpenilla.announcerplus.lib.org.incendo.cloud.*" })
@Generated(from = "Either", generator = "Immutables")
@Immutable
final class EitherImpl<U, V> implements Either<U, V>
{
    @Nullable
    private final U primary;
    @Nullable
    private final V fallback;
    
    private EitherImpl(final Optional<? extends U> primary, final Optional<? extends V> fallback) {
        this.primary = (U)primary.orElse(null);
        this.fallback = (V)fallback.orElse(null);
    }
    
    private EitherImpl(@Nullable final U primary, @Nullable final V fallback) {
        this.primary = primary;
        this.fallback = fallback;
    }
    
    private EitherImpl(final EitherImpl<U, V> original, @Nullable final U primary, @Nullable final V fallback) {
        this.primary = primary;
        this.fallback = fallback;
    }
    
    @Override
    public Optional<U> primary() {
        return Optional.ofNullable(this.primary);
    }
    
    @Override
    public Optional<V> fallback() {
        return Optional.ofNullable(this.fallback);
    }
    
    public final EitherImpl<U, V> withPrimary(@Nullable final U value) {
        final U newValue = value;
        if (this.primary == newValue) {
            return this;
        }
        return new EitherImpl<U, V>(this, newValue, this.fallback);
    }
    
    public final EitherImpl<U, V> withPrimary(final Optional<? extends U> optional) {
        final U value = (U)optional.orElse(null);
        if (this.primary == value) {
            return this;
        }
        return new EitherImpl<U, V>(this, value, this.fallback);
    }
    
    public final EitherImpl<U, V> withFallback(@Nullable final V value) {
        final V newValue = value;
        if (this.fallback == newValue) {
            return this;
        }
        return new EitherImpl<U, V>(this, this.primary, newValue);
    }
    
    public final EitherImpl<U, V> withFallback(final Optional<? extends V> optional) {
        final V value = (V)optional.orElse(null);
        if (this.fallback == value) {
            return this;
        }
        return new EitherImpl<U, V>(this, this.primary, value);
    }
    
    @Override
    public boolean equals(@Nullable final Object another) {
        return this == another || (another instanceof EitherImpl && this.equalTo(0, (EitherImpl<?, ?>)another));
    }
    
    private boolean equalTo(final int synthetic, final EitherImpl<?, ?> another) {
        return Objects.equals(this.primary, another.primary) && Objects.equals(this.fallback, another.fallback);
    }
    
    @Override
    public int hashCode() {
        int h = 5381;
        h += (h << 5) + Objects.hashCode(this.primary);
        h += (h << 5) + Objects.hashCode(this.fallback);
        return h;
    }
    
    @Override
    public String toString() {
        final StringBuilder builder = new StringBuilder("Either{");
        if (this.primary != null) {
            builder.append("primary=").append(this.primary);
        }
        if (this.fallback != null) {
            if (builder.length() > 7) {
                builder.append(", ");
            }
            builder.append("fallback=").append(this.fallback);
        }
        return builder.append("}").toString();
    }
    
    public static <U, V> EitherImpl<U, V> of(final Optional<? extends U> primary, final Optional<? extends V> fallback) {
        return new EitherImpl<U, V>(primary, fallback);
    }
    
    public static <U, V> EitherImpl<U, V> of(@Nullable final U primary, @Nullable final V fallback) {
        return new EitherImpl<U, V>(primary, fallback);
    }
    
    public static <U, V> EitherImpl<U, V> copyOf(final Either<U, V> instance) {
        if (instance instanceof EitherImpl) {
            return (EitherImpl)instance;
        }
        return of((Optional<? extends U>)instance.primary(), (Optional<? extends V>)instance.fallback());
    }
}
