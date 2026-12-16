// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.blib.util.value;

import java.util.Objects;
import java.util.concurrent.TimeUnit;
import java.util.function.Supplier;
import org.jetbrains.annotations.Nullable;

public class ExpiringValue<T>
{
    private long lastAccess;
    @Nullable
    private T value;
    private final Supplier<T> supplier;
    private final long lifetime;
    
    public ExpiringValue(final Supplier<T> supplier, final long lifetime, final TimeUnit unit) {
        this.supplier = supplier;
        this.lifetime = unit.toMillis(lifetime);
    }
    
    public ExpiringValue(final Supplier<T> supplier, final long lifetime) {
        this.supplier = supplier;
        this.lifetime = lifetime;
    }
    
    public T get() {
        final long time = System.currentTimeMillis();
        if (time - this.lastAccess > this.lifetime) {
            this.value = Objects.requireNonNull(this.supplier.get());
            this.lastAccess = time;
        }
        return this.value;
    }
    
    public void update() {
        this.lastAccess = System.currentTimeMillis();
        this.value = Objects.requireNonNull(this.supplier.get());
    }
    
    public void setValue(final T value) {
        this.value = value;
        this.lastAccess = System.currentTimeMillis();
    }
    
    public void resetTime() {
        this.lastAccess = System.currentTimeMillis();
    }
    
    public Supplier<T> getSupplier() {
        return this.supplier;
    }
}
