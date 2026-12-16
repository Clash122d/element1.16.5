// 
// Decompiled by Procyon v0.6.0
// 

package me.filoghost.holographicdisplays.nms.common.entity;

import me.filoghost.holographicdisplays.nms.common.PacketGroup;
import me.filoghost.holographicdisplays.common.PositionCoordinates;
import me.filoghost.holographicdisplays.nms.common.EntityID;

public interface ClickableNMSPacketEntity extends NMSPacketEntity
{
    public static final double SLIME_Y_OFFSET = 0.0;
    public static final double SLIME_HEIGHT = 0.5;
    
    EntityID getID();
    
    PacketGroup newSpawnPackets(final PositionCoordinates p0);
}
