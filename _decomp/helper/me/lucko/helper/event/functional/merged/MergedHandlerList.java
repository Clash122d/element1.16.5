// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.event.functional.merged;

import java.util.function.BiConsumer;
import me.lucko.helper.utils.Delegates;
import java.util.Objects;
import javax.annotation.Nonnull;
import java.util.function.Consumer;
import me.lucko.helper.event.MergedSubscription;
import me.lucko.helper.event.functional.FunctionalHandlerList;

public interface MergedHandlerList<T> extends FunctionalHandlerList<T, MergedSubscription<T>>
{
    @Nonnull
    default MergedHandlerList<T> consumer(@Nonnull final Consumer<? super T> handler) {
        Objects.requireNonNull(handler, "handler");
        return this.biConsumer(Delegates.consumerToBiConsumerSecond(handler));
    }
    
    @Nonnull
    MergedHandlerList<T> biConsumer(@Nonnull final BiConsumer<MergedSubscription<T>, ? super T> p0);
}
