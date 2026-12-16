// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.util.lifecycle;

import java.util.function.BiConsumer;
import java.util.Optional;
import java.util.Objects;

public final class ConstantLifecycled<T> implements Lifecycled<T>
{
    private final T value;
    
    public ConstantLifecycled(final T value) {
        this.value = Objects.requireNonNull(value);
    }
    
    @Override
    public Optional<T> value() {
        return Optional.of(this.value);
    }
    
    @Override
    public Events<T> events() {
        return new Events<T>() {
            @Override
            public <O> void onNewValue(final O owner, final BiConsumer<O, ? super Lifecycled<T>> callback) {
                callback.accept(owner, ConstantLifecycled.this);
            }
            
            @Override
            public <O> void onInvalidated(final O owner, final BiConsumer<O, ? super Lifecycled<T>> callback) {
            }
        };
    }
}
