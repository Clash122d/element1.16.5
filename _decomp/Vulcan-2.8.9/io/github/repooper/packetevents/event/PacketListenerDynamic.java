// 
// Decompiled by Procyon v0.6.0
// 

package io.github.repooper.packetevents.event;

import io.github.repooper.packetevents.event.priority.PacketEventPriority;

@Deprecated
public abstract class PacketListenerDynamic extends PacketListenerAbstract
{
    @Deprecated
    public PacketListenerDynamic(final PacketEventPriority packetEventPriority) {
        super(packetEventPriority);
    }
    
    public PacketListenerDynamic(final PacketListenerPriority packetListenerPriority) {
        super(packetListenerPriority);
    }
    
    public PacketListenerDynamic() {
        super(PacketListenerPriority.NORMAL);
    }
}
