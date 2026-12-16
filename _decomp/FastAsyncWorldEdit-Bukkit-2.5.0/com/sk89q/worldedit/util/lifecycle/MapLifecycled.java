// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.util.lifecycle;

import java.util.Optional;
import java.util.Objects;
import javax.annotation.Nullable;
import java.util.function.Function;

class MapLifecycled<T, U> implements Lifecycled<U>
{
    private final LifecycledCallbackHandler<U> events;
    private final Lifecycled<T> upstream;
    private final Function<T, U> mapper;
    @Nullable
    private U cache;
    private boolean computable;
    
    MapLifecycled(final Lifecycled<T> upstream, final Function<T, U> mapper) {
        this.events = new LifecycledCallbackHandler<U>(this);
        this.upstream = upstream;
        this.mapper = mapper;
        upstream.events().onInvalidated(this, (this$, __) -> {
            final boolean fire = this$.computable;
            this$.cache = null;
            this$.computable = false;
            if (fire) {
                this$.events.fireInvalidated();
            }
            return;
        });
        upstream.events().onNewValue(this, (this$, __) -> {
            final boolean fire2 = !this$.computable;
            this$.computable = true;
            if (fire2) {
                this$.events.fireOnNewValue();
            }
        });
    }
    
    private void compute() {
        final T value = this.upstream.value().orElseThrow(() -> new AssertionError((Object)"Upstream lost value without calling onInvalidated event"));
        this.cache = Objects.requireNonNull(this.mapper.apply(value), "Mapper cannot produce null");
    }
    
    @Override
    public Optional<U> value() {
        if (!this.computable) {
            return Optional.empty();
        }
        if (this.cache == null) {
            this.compute();
        }
        return Optional.of(this.cache);
    }
    
    @Override
    public boolean isValid() {
        return this.computable;
    }
    
    @Override
    public Events<U> events() {
        return this.events;
    }
}
