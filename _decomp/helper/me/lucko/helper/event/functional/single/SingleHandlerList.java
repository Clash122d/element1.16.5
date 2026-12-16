// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.event.functional.single;

import java.util.function.BiConsumer;
import me.lucko.helper.utils.Delegates;
import java.util.Objects;
import javax.annotation.Nonnull;
import java.util.function.Consumer;
import me.lucko.helper.event.SingleSubscription;
import me.lucko.helper.event.functional.FunctionalHandlerList;
import org.bukkit.event.Event;

public interface SingleHandlerList<T extends Event> extends FunctionalHandlerList<T, SingleSubscription<T>>
{
    @Nonnull
    default SingleHandlerList<T> consumer(@Nonnull final Consumer<? super T> handler) {
        Objects.requireNonNull(handler, "handler");
        return this.biConsumer(Delegates.consumerToBiConsumerSecond(handler));
    }
    
    @Nonnull
    SingleHandlerList<T> biConsumer(@Nonnull final BiConsumer<SingleSubscription<T>, ? super T> p0);
}
