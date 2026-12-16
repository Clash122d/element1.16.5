// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.metadata;

import javax.annotation.Nullable;
import java.util.function.Supplier;
import java.util.Objects;
import java.lang.ref.SoftReference;

public final class SoftValue<T> implements TransientValue<T>
{
    private final SoftReference<T> value;
    
    public static <T> SoftValue<T> of(final T value) {
        Objects.requireNonNull(value, "value");
        return new SoftValue<T>(value);
    }
    
    public static <T> Supplier<SoftValue<T>> supplied(final Supplier<? extends T> supplier) {
        Objects.requireNonNull(supplier, "supplier");
        return (Supplier<SoftValue<T>>)(() -> {
            final T value = supplier.get();
            Objects.requireNonNull(value, "value");
            return new SoftValue(value);
        });
    }
    
    private SoftValue(final T value) {
        this.value = new SoftReference<T>(value);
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
