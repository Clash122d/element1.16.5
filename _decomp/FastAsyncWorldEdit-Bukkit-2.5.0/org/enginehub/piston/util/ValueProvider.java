// 
// Decompiled by Procyon v0.6.0
// 

package org.enginehub.piston.util;

import java.util.Optional;
import javax.annotation.Nullable;

public interface ValueProvider<C, T>
{
    default <C, T> ValueProvider<C, T> constant(@Nullable final T value) {
        final Optional<T> opt = Optional.ofNullable(value);
        return context -> opt;
    }
    
    Optional<T> value(final C p0);
}
