// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.event.functional.single;

import me.lucko.helper.event.functional.FunctionalHandlerList;
import org.bukkit.plugin.Plugin;
import me.lucko.helper.internal.LoaderUtils;
import java.util.Objects;
import java.util.ArrayList;
import javax.annotation.Nonnull;
import me.lucko.helper.event.SingleSubscription;
import java.util.function.BiConsumer;
import java.util.List;
import org.bukkit.event.Event;

class SingleHandlerListImpl<T extends Event> implements SingleHandlerList<T>
{
    private final SingleSubscriptionBuilderImpl<T> builder;
    private final List<BiConsumer<SingleSubscription<T>, ? super T>> handlers;
    
    SingleHandlerListImpl(@Nonnull final SingleSubscriptionBuilderImpl<T> builder) {
        this.handlers = new ArrayList<BiConsumer<SingleSubscription<T>, ? super T>>(1);
        this.builder = builder;
    }
    
    @Nonnull
    @Override
    public SingleHandlerList<T> biConsumer(@Nonnull final BiConsumer<SingleSubscription<T>, ? super T> handler) {
        Objects.requireNonNull(handler, "handler");
        this.handlers.add(handler);
        return this;
    }
    
    @Nonnull
    @Override
    public SingleSubscription<T> register() {
        if (this.handlers.isEmpty()) {
            throw new IllegalStateException("No handlers have been registered");
        }
        final HelperEventListener<T> listener = new HelperEventListener<T>(this.builder, this.handlers);
        listener.register((Plugin)LoaderUtils.getPlugin());
        return listener;
    }
}
