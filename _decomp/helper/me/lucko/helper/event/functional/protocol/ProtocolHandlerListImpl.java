// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.event.functional.protocol;

import me.lucko.helper.event.functional.FunctionalHandlerList;
import java.util.Objects;
import java.util.ArrayList;
import javax.annotation.Nonnull;
import com.comphenix.protocol.events.PacketEvent;
import me.lucko.helper.event.ProtocolSubscription;
import java.util.function.BiConsumer;
import java.util.List;

class ProtocolHandlerListImpl implements ProtocolHandlerList
{
    private final ProtocolSubscriptionBuilderImpl builder;
    private final List<BiConsumer<ProtocolSubscription, ? super PacketEvent>> handlers;
    
    ProtocolHandlerListImpl(@Nonnull final ProtocolSubscriptionBuilderImpl builder) {
        this.handlers = new ArrayList<BiConsumer<ProtocolSubscription, ? super PacketEvent>>(1);
        this.builder = builder;
    }
    
    @Nonnull
    @Override
    public ProtocolHandlerList biConsumer(@Nonnull final BiConsumer<ProtocolSubscription, ? super PacketEvent> handler) {
        Objects.requireNonNull(handler, "handler");
        this.handlers.add(handler);
        return this;
    }
    
    @Nonnull
    @Override
    public ProtocolSubscription register() {
        return new HelperProtocolListener(this.builder, this.handlers);
    }
}
