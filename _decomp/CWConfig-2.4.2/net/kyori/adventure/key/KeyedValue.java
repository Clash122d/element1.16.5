// 
// Decompiled by Procyon v0.6.0
// 

package net.kyori.adventure.key;

import java.util.Objects;

public interface KeyedValue<T> extends Keyed
{
    default <T> KeyedValue<T> of(final Key key, final T value) {
        return new KeyedValueImpl<T>(key, Objects.requireNonNull(value, "value"));
    }
    
    T value();
}
