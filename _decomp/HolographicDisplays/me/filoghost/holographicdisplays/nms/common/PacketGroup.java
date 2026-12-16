// 
// Decompiled by Procyon v0.6.0
// 

package me.filoghost.holographicdisplays.nms.common;

import org.bukkit.entity.Player;

public interface PacketGroup
{
    void sendTo(final Player p0);
    
    default PacketGroup of(final PacketGroup packet1, final PacketGroup packet2) {
        return new PacketGroupImpl.PacketGroup2(packet1, packet2);
    }
    
    default PacketGroup of(final PacketGroup packet1, final PacketGroup packet2, final PacketGroup packet3, final PacketGroup packet4) {
        return new PacketGroupImpl.PacketGroup4(packet1, packet2, packet3, packet4);
    }
    
    default PacketGroup of(final PacketGroup packet1, final PacketGroup packet2, final PacketGroup packet3, final PacketGroup packet4, final PacketGroup packet5) {
        return new PacketGroupImpl.PacketGroup5(packet1, packet2, packet3, packet4, packet5);
    }
}
