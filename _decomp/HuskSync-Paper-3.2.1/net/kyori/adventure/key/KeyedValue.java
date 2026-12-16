// 
// Decompiled by Procyon v0.6.0
// 

package net.kyori.adventure.key;

import net.william278.husksync.libraries.annotations.ApiStatus;
import java.util.Objects;
import net.william278.husksync.libraries.annotations.NotNull;

public interface KeyedValue<T> extends Keyed
{
    @NotNull
    default <T> KeyedValue<T> keyedValue(@NotNull final Key key, @NotNull final T value) {
        return new KeyedValueImpl<T>(key, Objects.requireNonNull(value, "value"));
    }
    
    @Deprecated
    @ApiStatus.ScheduledForRemoval(inVersion = "5.0.0")
    @NotNull
    default <T> KeyedValue<T> of(@NotNull final Key key, @NotNull final T value) {
        return new KeyedValueImpl<T>(key, Objects.requireNonNull(value, "value"));
    }
    
    @NotNull
    T value();
}
