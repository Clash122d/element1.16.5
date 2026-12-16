// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.internal.util;

import java.util.Objects;
import java.util.function.Supplier;

public class LazyValue<T>
{
    public static final Object NULL;
    private final Supplier<T> supplier;
    private Object value;
    
    public LazyValue(final Supplier<T> supplier) {
        this.supplier = supplier;
    }
    
    public T getValue() {
        if (this.value == null) {
            final T obtainedValue = this.supplier.get();
            this.value = Objects.requireNonNullElse(obtainedValue, LazyValue.NULL);
        }
        return (T)((this.value == LazyValue.NULL) ? null : this.value);
    }
    
    static {
        NULL = new Object();
    }
}
