// 
// Decompiled by Procyon v0.6.0
// 

package com.comphenix.protocol.injector;

import com.comphenix.protocol.events.PacketEvent;
import com.comphenix.protocol.PacketType;

public interface ListenerManager
{
    boolean hasInboundListener(final PacketType p0);
    
    boolean hasOutboundListener(final PacketType p0);
    
    boolean hasMainThreadListener(final PacketType p0);
    
    void invokeInboundPacketListeners(final PacketEvent p0);
    
    void invokeOutboundPacketListeners(final PacketEvent p0);
}
