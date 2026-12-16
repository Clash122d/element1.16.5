// 
// Decompiled by Procyon v0.6.0
// 

package net.kyori.adventure.text.event;

import net.william278.husksync.libraries.annotations.NotNull;
import java.util.function.UnaryOperator;
import net.william278.husksync.libraries.annotations.Nullable;

public interface HoverEventSource<V>
{
    @Nullable
    default <V> HoverEvent<V> unbox(@Nullable final HoverEventSource<V> source) {
        return (source != null) ? source.asHoverEvent() : null;
    }
    
    @NotNull
    default HoverEvent<V> asHoverEvent() {
        return this.asHoverEvent(UnaryOperator.identity());
    }
    
    @NotNull
    HoverEvent<V> asHoverEvent(@NotNull final UnaryOperator<V> op);
}
