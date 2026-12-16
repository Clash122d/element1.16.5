// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shadow.kyori.adventure.builder;

import net.skinsrestorer.shadow.jbannotations.Contract;
import net.skinsrestorer.shadow.jbannotations.Nullable;
import java.util.function.Consumer;
import net.skinsrestorer.shadow.jbannotations.NotNull;

@FunctionalInterface
public interface AbstractBuilder<R>
{
    @Contract(mutates = "param1")
    @NotNull
    default <R, B extends AbstractBuilder<R>> R configureAndBuild(@NotNull final B builder, @Nullable final Consumer<? super B> consumer) {
        if (consumer != null) {
            consumer.accept(builder);
        }
        return builder.build();
    }
    
    @Contract(value = "-> new", pure = true)
    @NotNull
    R build();
}
