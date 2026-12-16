// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.api.protocol.packet;

public non-sealed interface ServerboundPacketType extends PacketType
{
    default Direction direction() {
        return Direction.SERVERBOUND;
    }
}
