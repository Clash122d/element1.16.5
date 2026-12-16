// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.metadata;

import javax.annotation.Nullable;
import java.util.function.Supplier;
import java.util.Objects;
import com.google.common.base.Preconditions;
import java.util.concurrent.TimeUnit;

public final class ExpiringValue<T> implements TransientValue<T>
{
    private final T value;
    private final long expireAt;
    
    public static <T> ExpiringValue<T> of(final T value, final long duration, final TimeUnit unit) {
        Preconditions.checkArgument(duration >= 0L, (Object)"duration must be >= 0");
        Objects.requireNonNull(value, "value");
        Objects.requireNonNull(unit, "unit");
        final long millis = unit.toMillis(duration);
        return new ExpiringValue<T>(value, millis);
    }
    
    public static <T> Supplier<ExpiringValue<T>> supplied(final Supplier<? extends T> supplier, final long duration, final TimeUnit unit) {
        Preconditions.checkArgument(duration >= 0L, (Object)"duration must be >= 0");
        Objects.requireNonNull(supplier, "supplier");
        Objects.requireNonNull(unit, "unit");
        final long millis = unit.toMillis(duration);
        return (Supplier<ExpiringValue<T>>)(() -> {
            final T value = supplier.get();
            Objects.requireNonNull(value, "value");
            return new ExpiringValue(value, millis);
        });
    }
    
    private ExpiringValue(final T value, final long millis) {
        this.value = value;
        this.expireAt = System.currentTimeMillis() + millis;
    }
    
    @Nullable
    @Override
    public T getOrNull() {
        return this.shouldExpire() ? null : this.value;
    }
    
    @Override
    public boolean shouldExpire() {
        return System.currentTimeMillis() > this.expireAt;
    }
}
