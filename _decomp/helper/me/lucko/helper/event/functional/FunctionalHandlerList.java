// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.event.functional;

import java.util.function.BiConsumer;
import javax.annotation.Nonnull;
import java.util.function.Consumer;

public interface FunctionalHandlerList<T, R>
{
    @Nonnull
    FunctionalHandlerList<T, R> consumer(@Nonnull final Consumer<? super T> p0);
    
    @Nonnull
    FunctionalHandlerList<T, R> biConsumer(@Nonnull final BiConsumer<R, ? super T> p0);
    
    @Nonnull
    R register();
}
