// 
// Decompiled by Procyon v0.6.0
// 

package me.filoghost.holographicdisplays.nms.common.entity;

import me.filoghost.holographicdisplays.nms.common.IndividualTextPacketGroup;
import me.filoghost.holographicdisplays.nms.common.PacketGroup;
import me.filoghost.holographicdisplays.common.PositionCoordinates;

public interface TextNMSPacketEntity extends NMSPacketEntity
{
    public static final double ARMOR_STAND_Y_OFFSET = -0.29;
    public static final double ARMOR_STAND_TEXT_HEIGHT = 0.23;
    
    PacketGroup newSpawnPackets(final PositionCoordinates p0, final String p1);
    
    IndividualTextPacketGroup newSpawnPackets(final PositionCoordinates p0);
    
    PacketGroup newChangePackets(final String p0);
    
    IndividualTextPacketGroup newChangePackets();
}
