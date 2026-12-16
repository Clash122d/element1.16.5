// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shadow.kyori.adventure.pointer;

import net.skinsrestorer.shadow.kyori.adventure.builder.AbstractBuilder;
import java.util.function.Supplier;
import net.skinsrestorer.shadow.jbannotations.Nullable;
import java.util.Optional;
import net.skinsrestorer.shadow.jbannotations.NotNull;
import net.skinsrestorer.shadow.jbannotations.Contract;
import net.skinsrestorer.shadow.kyori.adventure.util.Buildable;

public interface Pointers extends Buildable<Pointers, Builder>
{
    @Contract(pure = true)
    @NotNull
    default Pointers empty() {
        return PointersImpl.EMPTY;
    }
    
    @Contract(pure = true)
    @NotNull
    default Builder builder() {
        return new PointersImpl.BuilderImpl();
    }
    
    @NotNull
     <T> Optional<T> get(@NotNull final Pointer<T> pointer);
    
    @Contract("_, null -> _; _, !null -> !null")
    @Nullable
    default <T> T getOrDefault(@NotNull final Pointer<T> pointer, @Nullable final T defaultValue) {
        return this.get(pointer).orElse(defaultValue);
    }
    
    default <T> T getOrDefaultFrom(@NotNull final Pointer<T> pointer, @NotNull final Supplier<? extends T> defaultValue) {
        return this.get(pointer).orElseGet(defaultValue);
    }
    
     <T> boolean supports(@NotNull final Pointer<T> pointer);
    
    public interface Builder extends AbstractBuilder<Pointers>, Buildable.Builder<Pointers>
    {
        @Contract("_, _ -> this")
        @NotNull
        default <T> Builder withStatic(@NotNull final Pointer<T> pointer, @Nullable final T value) {
            return this.withDynamic(pointer, () -> value);
        }
        
        @Contract("_, _ -> this")
        @NotNull
         <T> Builder withDynamic(@NotNull final Pointer<T> pointer, @NotNull final Supplier<T> value);
    }
}
