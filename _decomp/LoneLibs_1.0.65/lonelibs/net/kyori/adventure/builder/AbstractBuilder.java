// 
// Decompiled by Procyon v0.6.0
// 

package lonelibs.net.kyori.adventure.builder;

import lonelibs.org.jetbrains.annotations.Contract;
import lonelibs.org.jetbrains.annotations.Nullable;
import java.util.function.Consumer;
import lonelibs.org.jetbrains.annotations.NotNull;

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
