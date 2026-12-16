// 
// Decompiled by Procyon v0.6.0
// 

package me.filoghost.holographicdisplays.nms.v1_15_R1;

import net.minecraft.server.v1_15_R1.PacketPlayOutSpawnEntity;
import me.filoghost.holographicdisplays.common.PositionCoordinates;
import me.filoghost.holographicdisplays.nms.common.EntityID;
import net.minecraft.server.v1_15_R1.Packet;

class EntitySpawnNMSPacket extends VersionNMSPacket
{
    private final Packet<?> rawPacket;
    
    EntitySpawnNMSPacket(final EntityID entityID, final int entityTypeID, final PositionCoordinates position, final double positionOffsetY) {
        final PacketByteBuffer packetByteBuffer = PacketByteBuffer.get();
        packetByteBuffer.writeVarInt(entityID.getNumericID());
        packetByteBuffer.writeUUID(entityID.getUUID());
        packetByteBuffer.writeVarInt(entityTypeID);
        packetByteBuffer.writeDouble(position.getX());
        packetByteBuffer.writeDouble(position.getY() + positionOffsetY);
        packetByteBuffer.writeDouble(position.getZ());
        packetByteBuffer.writeByte(0);
        packetByteBuffer.writeByte(0);
        if (entityTypeID == 35) {
            packetByteBuffer.writeInt(1);
        }
        else {
            packetByteBuffer.writeInt(0);
        }
        packetByteBuffer.writeShort(0);
        packetByteBuffer.writeShort(0);
        packetByteBuffer.writeShort(0);
        this.rawPacket = packetByteBuffer.writeDataTo((Packet<?>)new PacketPlayOutSpawnEntity());
    }
    
    @Override
    Packet<?> getRawPacket() {
        return this.rawPacket;
    }
}
