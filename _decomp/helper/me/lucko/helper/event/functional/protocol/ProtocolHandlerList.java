// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.event.functional.protocol;

import java.util.function.BiConsumer;
import me.lucko.helper.utils.Delegates;
import java.util.Objects;
import javax.annotation.Nonnull;
import java.util.function.Consumer;
import me.lucko.helper.event.ProtocolSubscription;
import com.comphenix.protocol.events.PacketEvent;
import me.lucko.helper.event.functional.FunctionalHandlerList;

public interface ProtocolHandlerList extends FunctionalHandlerList<PacketEvent, ProtocolSubscription>
{
    @Nonnull
    default ProtocolHandlerList consumer(@Nonnull final Consumer<? super PacketEvent> handler) {
        Objects.requireNonNull(handler, "handler");
        return this.biConsumer(Delegates.consumerToBiConsumerSecond(handler));
    }
    
    @Nonnull
    ProtocolHandlerList biConsumer(@Nonnull final BiConsumer<ProtocolSubscription, ? super PacketEvent> p0);
}
