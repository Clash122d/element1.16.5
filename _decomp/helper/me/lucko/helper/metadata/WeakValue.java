// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.metadata;

import javax.annotation.Nullable;
import java.util.function.Supplier;
import java.util.Objects;
import java.lang.ref.WeakReference;

public final class WeakValue<T> implements TransientValue<T>
{
    private final WeakReference<T> value;
    
    public static <T> WeakValue<T> of(final T value) {
        Objects.requireNonNull(value, "value");
        return new WeakValue<T>(value);
    }
    
    public static <T> Supplier<WeakValue<T>> supplied(final Supplier<? extends T> supplier) {
        Objects.requireNonNull(supplier, "supplier");
        return (Supplier<WeakValue<T>>)(() -> {
            final T value = supplier.get();
            Objects.requireNonNull(value, "value");
            return new WeakValue(value);
        });
    }
    
    private WeakValue(final T value) {
        this.value = new WeakReference<T>(value);
    }
    
    @Nullable
    @Override
    public T getOrNull() {
        return this.value.get();
    }
    
    @Override
    public boolean shouldExpire() {
        return this.value.get() == null;
    }
}
