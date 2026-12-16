// 
// Decompiled by Procyon v0.6.0
// 

package net.kyori.adventure.text.serializer;

import net.william278.husksync.libraries.annotations.Contract;
import net.william278.husksync.libraries.annotations.Nullable;
import net.william278.husksync.libraries.annotations.NotNull;
import net.kyori.adventure.text.Component;

public interface ComponentEncoder<I extends Component, R>
{
    @NotNull
    R serialize(@NotNull final I component);
    
    @Contract(value = "!null -> !null; null -> null", pure = true)
    @Nullable
    default R serializeOrNull(@Nullable final I component) {
        return this.serializeOr(component, null);
    }
    
    @Contract(value = "!null, _ -> !null; null, _ -> param2", pure = true)
    @Nullable
    default R serializeOr(@Nullable final I component, @Nullable final R fallback) {
        if (component == null) {
            return fallback;
        }
        return this.serialize(component);
    }
}
