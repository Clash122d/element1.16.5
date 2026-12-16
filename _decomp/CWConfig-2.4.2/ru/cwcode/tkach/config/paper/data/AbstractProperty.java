// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.config.paper.data;

import java.util.function.BiConsumer;

public abstract class AbstractProperty<T, V>
{
    private final BiConsumer<T, V> propertySetter;
    private final Class<V> type;
    
    protected AbstractProperty(final Class<V> type, final BiConsumer<T, V> propertySetter) {
        this.type = type;
        this.propertySetter = propertySetter;
    }
    
    public void apply(final T object, final Object value) {
        if (this.type.isInstance(value)) {
            this.propertySetter.accept(object, this.type.cast(value));
        }
    }
}
