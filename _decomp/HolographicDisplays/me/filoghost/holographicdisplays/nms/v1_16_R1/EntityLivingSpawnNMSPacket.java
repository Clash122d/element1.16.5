// 
// Decompiled by Procyon v0.6.0
// 

package me.filoghost.holographicdisplays.nms.v1_16_R1;

import net.minecraft.server.v1_16_R1.PacketPlayOutSpawnEntityLiving;
import me.filoghost.holographicdisplays.common.PositionCoordinates;
import me.filoghost.holographicdisplays.nms.common.EntityID;
import net.minecraft.server.v1_16_R1.Packet;

class EntityLivingSpawnNMSPacket extends VersionNMSPacket
{
    private final Packet<?> rawPacket;
    
    EntityLivingSpawnNMSPacket(final EntityID entityID, final int entityTypeID, final PositionCoordinates position, final double positionOffsetY) {
        final PacketByteBuffer packetByteBuffer = PacketByteBuffer.get();
        packetByteBuffer.writeVarInt(entityID.getNumericID());
        packetByteBuffer.writeUUID(entityID.getUUID());
        packetByteBuffer.writeVarInt(entityTypeID);
        packetByteBuffer.writeDouble(position.getX());
        packetByteBuffer.writeDouble(position.getY() + positionOffsetY);
        packetByteBuffer.writeDouble(position.getZ());
        packetByteBuffer.writeByte(0);
        packetByteBuffer.writeByte(0);
        packetByteBuffer.writeByte(0);
        packetByteBuffer.writeShort(0);
        packetByteBuffer.writeShort(0);
        packetByteBuffer.writeShort(0);
        this.rawPacket = packetByteBuffer.writeDataTo((Packet<?>)new PacketPlayOutSpawnEntityLiving());
    }
    
    @Override
    Packet<?> getRawPacket() {
        return this.rawPacket;
    }
}
