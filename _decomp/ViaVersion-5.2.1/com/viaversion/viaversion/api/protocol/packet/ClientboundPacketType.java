// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.api.protocol.packet;

public non-sealed interface ClientboundPacketType extends PacketType
{
    default Direction direction() {
        return Direction.CLIENTBOUND;
    }
}
