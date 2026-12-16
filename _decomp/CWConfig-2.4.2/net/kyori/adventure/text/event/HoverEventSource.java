// 
// Decompiled by Procyon v0.6.0
// 

package net.kyori.adventure.text.event;

import java.util.function.UnaryOperator;

public interface HoverEventSource<V>
{
    default <V> HoverEvent<V> unbox(final HoverEventSource<V> source) {
        return (source != null) ? source.asHoverEvent() : null;
    }
    
    default HoverEvent<V> asHoverEvent() {
        return this.asHoverEvent(UnaryOperator.identity());
    }
    
    HoverEvent<V> asHoverEvent(final UnaryOperator<V> op);
}
