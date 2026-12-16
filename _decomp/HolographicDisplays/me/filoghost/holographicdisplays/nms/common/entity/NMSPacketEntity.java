// 
// Decompiled by Procyon v0.6.0
// 

package me.filoghost.holographicdisplays.nms.common.entity;

import me.filoghost.holographicdisplays.nms.common.PacketGroup;
import me.filoghost.holographicdisplays.common.PositionCoordinates;

public interface NMSPacketEntity
{
    PacketGroup newTeleportPackets(final PositionCoordinates p0);
    
    PacketGroup newDestroyPackets();
}
