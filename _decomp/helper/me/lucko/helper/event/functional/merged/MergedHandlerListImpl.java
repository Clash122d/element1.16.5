// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.event.functional.merged;

import me.lucko.helper.event.functional.FunctionalHandlerList;
import org.bukkit.plugin.Plugin;
import me.lucko.helper.internal.LoaderUtils;
import java.util.Objects;
import java.util.ArrayList;
import javax.annotation.Nonnull;
import me.lucko.helper.event.MergedSubscription;
import java.util.function.BiConsumer;
import java.util.List;

class MergedHandlerListImpl<T> implements MergedHandlerList<T>
{
    private final MergedSubscriptionBuilderImpl<T> builder;
    private final List<BiConsumer<MergedSubscription<T>, ? super T>> handlers;
    
    MergedHandlerListImpl(@Nonnull final MergedSubscriptionBuilderImpl<T> builder) {
        this.handlers = new ArrayList<BiConsumer<MergedSubscription<T>, ? super T>>(1);
        this.builder = builder;
    }
    
    @Nonnull
    @Override
    public MergedHandlerList<T> biConsumer(@Nonnull final BiConsumer<MergedSubscription<T>, ? super T> handler) {
        Objects.requireNonNull(handler, "handler");
        this.handlers.add(handler);
        return this;
    }
    
    @Nonnull
    @Override
    public MergedSubscription<T> register() {
        if (this.handlers.isEmpty()) {
            throw new IllegalStateException("No handlers have been registered");
        }
        final HelperMergedEventListener<T> listener = new HelperMergedEventListener<T>(this.builder, this.handlers);
        listener.register((Plugin)LoaderUtils.getPlugin());
        return listener;
    }
}
