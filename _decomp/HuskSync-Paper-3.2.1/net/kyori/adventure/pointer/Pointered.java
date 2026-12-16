// 
// Decompiled by Procyon v0.6.0
// 

package net.kyori.adventure.pointer;

import java.util.function.Supplier;
import net.william278.husksync.libraries.annotations.Contract;
import net.william278.husksync.libraries.annotations.Nullable;
import java.util.Optional;
import net.william278.husksync.libraries.annotations.NotNull;

public interface Pointered
{
    @NotNull
    default <T> Optional<T> get(@NotNull final Pointer<T> pointer) {
        return this.pointers().get(pointer);
    }
    
    @Contract("_, null -> _; _, !null -> !null")
    @Nullable
    default <T> T getOrDefault(@NotNull final Pointer<T> pointer, @Nullable final T defaultValue) {
        return this.pointers().getOrDefault(pointer, defaultValue);
    }
    
    default <T> T getOrDefaultFrom(@NotNull final Pointer<T> pointer, @NotNull final Supplier<? extends T> defaultValue) {
        return this.pointers().getOrDefaultFrom(pointer, defaultValue);
    }
    
    @NotNull
    default Pointers pointers() {
        return Pointers.empty();
    }
}
