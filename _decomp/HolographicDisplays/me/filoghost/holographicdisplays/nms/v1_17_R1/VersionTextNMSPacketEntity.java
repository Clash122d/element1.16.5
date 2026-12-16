// 
// Decompiled by Procyon v0.6.0
// 

package me.filoghost.holographicdisplays.nms.v1_17_R1;

import me.filoghost.holographicdisplays.nms.common.IndividualTextPacketGroup;
import me.filoghost.holographicdisplays.nms.common.PacketGroup;
import me.filoghost.holographicdisplays.common.PositionCoordinates;
import me.filoghost.holographicdisplays.nms.common.EntityID;
import me.filoghost.holographicdisplays.nms.common.entity.TextNMSPacketEntity;

class VersionTextNMSPacketEntity implements TextNMSPacketEntity
{
    private final EntityID armorStandID;
    
    VersionTextNMSPacketEntity(final EntityID armorStandID) {
        this.armorStandID = armorStandID;
    }
    
    @Override
    public PacketGroup newSpawnPackets(final PositionCoordinates position, final String text) {
        return PacketGroup.of(new EntityLivingSpawnNMSPacket(this.armorStandID, 1, position, -0.29), EntityMetadataNMSPacket.builder(this.armorStandID).setArmorStandMarker().setCustomName(text).build());
    }
    
    @Override
    public IndividualTextPacketGroup newSpawnPackets(final PositionCoordinates position) {
        return IndividualTextPacketGroup.of(new EntityLivingSpawnNMSPacket(this.armorStandID, 1, position, -0.29), text -> EntityMetadataNMSPacket.builder(this.armorStandID).setArmorStandMarker().setCustomName(text).build());
    }
    
    @Override
    public PacketGroup newChangePackets(final String text) {
        return EntityMetadataNMSPacket.builder(this.armorStandID).setCustomName(text).build();
    }
    
    @Override
    public IndividualTextPacketGroup newChangePackets() {
        return IndividualTextPacketGroup.of(text -> EntityMetadataNMSPacket.builder(this.armorStandID).setCustomName(text).build());
    }
    
    @Override
    public PacketGroup newTeleportPackets(final PositionCoordinates position) {
        return new EntityTeleportNMSPacket(this.armorStandID, position, -0.29);
    }
    
    @Override
    public PacketGroup newDestroyPackets() {
        return PacketHelper.newDestroyPackets(this.armorStandID);
    }
}
