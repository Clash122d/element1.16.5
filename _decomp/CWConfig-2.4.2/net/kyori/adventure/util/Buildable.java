// 
// Decompiled by Procyon v0.6.0
// 

package net.kyori.adventure.util;

import org.jetbrains.annotations.Contract;
import java.util.function.Consumer;

public interface Buildable<R, B extends Builder<R>>
{
    @Contract(mutates = "param1")
    default <R extends Buildable<R, B>, B extends Builder<R>> R configureAndBuild(final B builder, final Consumer<? super B> consumer) {
        if (consumer != null) {
            consumer.accept(builder);
        }
        return builder.build();
    }
    
    @Contract(value = "-> new", pure = true)
    B toBuilder();
    
    public interface Builder<R>
    {
        @Contract(value = "-> new", pure = true)
        R build();
    }
}
