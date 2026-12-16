// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.panda_std.reactive;

import org.jetbrains.annotations.NotNull;
import java.util.function.Function;

public class MutableReference<V> extends Reference<V>
{
    public MutableReference(final V value) {
        super(value);
    }
    
    public MutableReference<V> update(final V value) {
        this.set(value);
        return this;
    }
    
    public MutableReference<V> update(final Function<V, V> function) {
        this.set(function.apply(this.get()));
        return this;
    }
    
    @NotNull
    public static <T> MutableReference<T> mutableReference(final T value) {
        return new MutableReference<T>(value);
    }
}
