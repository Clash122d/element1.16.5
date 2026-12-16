// 
// Decompiled by Procyon v0.6.0
// 

package me.filoghost.holographicdisplays.nms.v1_17_R1;

import me.filoghost.holographicdisplays.nms.common.PacketGroup;
import org.bukkit.inventory.ItemStack;
import me.filoghost.holographicdisplays.common.PositionCoordinates;
import me.filoghost.holographicdisplays.nms.common.EntityID;
import me.filoghost.holographicdisplays.nms.common.entity.ItemNMSPacketEntity;

class VersionItemNMSPacketEntity implements ItemNMSPacketEntity
{
    private final EntityID itemID;
    private final EntityID vehicleID;
    
    VersionItemNMSPacketEntity(final EntityID itemID, final EntityID vehicleID) {
        this.itemID = itemID;
        this.vehicleID = vehicleID;
    }
    
    @Override
    public PacketGroup newSpawnPackets(final PositionCoordinates position, final ItemStack itemStack) {
        return PacketGroup.of(new EntityLivingSpawnNMSPacket(this.vehicleID, 1, position, 0.0), EntityMetadataNMSPacket.builder(this.vehicleID).setArmorStandMarker().build(), new EntitySpawnNMSPacket(this.itemID, 41, position, 0.0), EntityMetadataNMSPacket.builder(this.itemID).setItemStack(itemStack).build(), new EntityMountNMSPacket(this.vehicleID, this.itemID));
    }
    
    @Override
    public PacketGroup newChangePackets(final ItemStack itemStack) {
        return EntityMetadataNMSPacket.builder(this.itemID).setItemStack(itemStack).build();
    }
    
    @Override
    public PacketGroup newTeleportPackets(final PositionCoordinates position) {
        return new EntityTeleportNMSPacket(this.vehicleID, position, 0.0);
    }
    
    @Override
    public PacketGroup newDestroyPackets() {
        return PacketHelper.newDestroyPackets(this.itemID, this.vehicleID);
    }
}
