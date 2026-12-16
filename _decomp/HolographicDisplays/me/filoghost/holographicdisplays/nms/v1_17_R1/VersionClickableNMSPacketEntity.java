// 
// Decompiled by Procyon v0.6.0
// 

package me.filoghost.holographicdisplays.nms.v1_17_R1;

import me.filoghost.holographicdisplays.nms.common.PacketGroup;
import me.filoghost.holographicdisplays.common.PositionCoordinates;
import me.filoghost.holographicdisplays.nms.common.EntityID;
import me.filoghost.holographicdisplays.nms.common.entity.ClickableNMSPacketEntity;

class VersionClickableNMSPacketEntity implements ClickableNMSPacketEntity
{
    private final EntityID slimeID;
    
    VersionClickableNMSPacketEntity(final EntityID slimeID) {
        this.slimeID = slimeID;
    }
    
    @Override
    public EntityID getID() {
        return this.slimeID;
    }
    
    @Override
    public PacketGroup newSpawnPackets(final PositionCoordinates position) {
        return PacketGroup.of(new EntityLivingSpawnNMSPacket(this.slimeID, 80, position, 0.0), EntityMetadataNMSPacket.builder(this.slimeID).setInvisible().setSlimeSmall().build());
    }
    
    @Override
    public PacketGroup newTeleportPackets(final PositionCoordinates position) {
        return new EntityTeleportNMSPacket(this.slimeID, position, 0.0);
    }
    
    @Override
    public PacketGroup newDestroyPackets() {
        return PacketHelper.newDestroyPackets(this.slimeID);
    }
}
