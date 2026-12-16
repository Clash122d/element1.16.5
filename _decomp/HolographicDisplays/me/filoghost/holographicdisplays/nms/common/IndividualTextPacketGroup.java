// 
// Decompiled by Procyon v0.6.0
// 

package me.filoghost.holographicdisplays.nms.common;

import org.bukkit.entity.Player;

public interface IndividualTextPacketGroup
{
    void sendTo(final Player p0, final String p1);
    
    default IndividualTextPacketGroup of(final IndividualTextPacketGroupFactory packet) {
        return new IndividualTextPacketGroupImpl.IndividualTextPacketGroup1(packet);
    }
    
    default IndividualTextPacketGroup of(final PacketGroup packet1, final IndividualTextPacketGroupFactory packet2) {
        return new IndividualTextPacketGroupImpl.IndividualTextPacketGroup2(packet1, packet2);
    }
    
    @FunctionalInterface
    public interface IndividualTextPacketGroupFactory
    {
        PacketGroup createPacket(final String p0);
    }
}
