// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.metadata;

import javax.annotation.Nullable;
import java.util.function.Supplier;
import java.util.Objects;
import com.google.common.base.Preconditions;
import java.util.concurrent.TimeUnit;

public class ExpireAfterAccessValue<T> implements TransientValue<T>
{
    private final T value;
    private final long millis;
    private long expireAt;
    
    public static <T> ExpireAfterAccessValue<T> of(final T value, final long duration, final TimeUnit unit) {
        Preconditions.checkArgument(duration >= 0L, (Object)"duration must be >= 0");
        Objects.requireNonNull(value, "value");
        Objects.requireNonNull(unit, "unit");
        final long millis = unit.toMillis(duration);
        return new ExpireAfterAccessValue<T>(value, millis);
    }
    
    public static <T> Supplier<ExpireAfterAccessValue<T>> supplied(final Supplier<? extends T> supplier, final long duration, final TimeUnit unit) {
        Preconditions.checkArgument(duration >= 0L, (Object)"duration must be >= 0");
        Objects.requireNonNull(supplier, "supplier");
        Objects.requireNonNull(unit, "unit");
        final long millis = unit.toMillis(duration);
        return (Supplier<ExpireAfterAccessValue<T>>)(() -> {
            final T value = supplier.get();
            Objects.requireNonNull(value, "value");
            return new ExpireAfterAccessValue(value, millis);
        });
    }
    
    private ExpireAfterAccessValue(final T value, final long millis) {
        this.value = value;
        this.millis = millis;
        this.expireAt = System.currentTimeMillis() + this.millis;
    }
    
    @Nullable
    @Override
    public T getOrNull() {
        if (this.shouldExpire()) {
            return null;
        }
        this.expireAt = System.currentTimeMillis() + this.millis;
        return this.value;
    }
    
    @Override
    public boolean shouldExpire() {
        return System.currentTimeMillis() > this.expireAt;
    }
}
