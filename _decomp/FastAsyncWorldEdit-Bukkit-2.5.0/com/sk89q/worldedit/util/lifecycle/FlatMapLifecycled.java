// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.util.lifecycle;

import java.util.Optional;
import java.util.function.Function;
import javax.annotation.Nullable;

class FlatMapLifecycled<T, U> implements Lifecycled<U>
{
    private final LifecycledCallbackHandler<U> events;
    private Lifecycled<U> mapped;
    private Token<FlatMapLifecycled<T, U>> mappedToken;
    @Nullable
    private U value;
    
    FlatMapLifecycled(final Lifecycled<T> upstream, final Function<T, Lifecycled<U>> mapper) {
        this.events = new LifecycledCallbackHandler<U>(this);
        upstream.events().onInvalidated(this, (this$, up) -> {
            final boolean fire = this$.value != null;
            this$.value = null;
            this$.mappedToken = null;
            this$.mapped = null;
            if (fire) {
                this$.events.fireInvalidated();
            }
            return;
        });
        upstream.events().onNewValue(this, (this$, up) -> {
            this$.mapped = mapper.apply(up.valueOrThrow());
            this$.mappedToken = new Token<FlatMapLifecycled<T, U>>(this$);
            this.mapped.events().onInvalidated(this$.mappedToken, (token, mapped$) -> {
                final boolean fire2 = ((FlatMapLifecycled)token.inner).value != null;
                ((FlatMapLifecycled)token.inner).value = null;
                if (fire2) {
                    this$.events.fireInvalidated();
                }
                return;
            });
            this.mapped.events().onNewValue(this$.mappedToken, (token, mapped$) -> {
                final U newValue = mapped$.valueOrThrow();
                final boolean fire3 = ((FlatMapLifecycled)token.inner).value != newValue;
                ((FlatMapLifecycled)token.inner).value = newValue;
                if (fire3) {
                    this$.events.fireOnNewValue();
                }
            });
        });
    }
    
    @Override
    public Optional<U> value() {
        return Optional.ofNullable(this.value);
    }
    
    @Override
    public boolean isValid() {
        return this.value != null;
    }
    
    @Override
    public Events<U> events() {
        return this.events;
    }
}
