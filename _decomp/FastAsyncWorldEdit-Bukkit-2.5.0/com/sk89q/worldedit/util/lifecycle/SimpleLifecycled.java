// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.util.lifecycle;

import java.util.Optional;
import java.util.Objects;
import javax.annotation.Nullable;

public final class SimpleLifecycled<T> implements Lifecycled<T>
{
    private final LifecycledCallbackHandler<T> events;
    @Nullable
    private T value;
    
    public static <T> SimpleLifecycled<T> valid(final T value) {
        return new SimpleLifecycled<T>(Objects.requireNonNull(value));
    }
    
    public static <T> SimpleLifecycled<T> invalid() {
        return new SimpleLifecycled<T>(null);
    }
    
    private SimpleLifecycled(@Nullable final T value) {
        this.events = new LifecycledCallbackHandler<T>(this);
        this.value = value;
    }
    
    public void newValue(final T value) {
        this.invalidate();
        this.value = Objects.requireNonNull(value);
        this.events.fireOnNewValue();
    }
    
    public void invalidate() {
        final boolean fire = this.value != null;
        this.value = null;
        if (fire) {
            this.events.fireInvalidated();
        }
    }
    
    @Override
    public Optional<T> value() {
        return Optional.ofNullable(this.value);
    }
    
    @Override
    public Events<T> events() {
        return this.events;
    }
}
