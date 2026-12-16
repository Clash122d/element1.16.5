// 
// Decompiled by Procyon v0.6.0
// 

package me.filoghost.holographicdisplays.nms.v1_19_R2;

import net.minecraft.network.protocol.game.PacketPlayOutSpawnEntity;
import me.filoghost.holographicdisplays.common.PositionCoordinates;
import me.filoghost.holographicdisplays.nms.common.EntityID;
import net.minecraft.network.protocol.Packet;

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
        if (entityTypeID == 45) {
            packetByteBuffer.writeInt(1);
        }
        else {
            packetByteBuffer.writeInt(0);
        }
        packetByteBuffer.writeShort(0);
        packetByteBuffer.writeShort(0);
        packetByteBuffer.writeShort(0);
        this.rawPacket = (Packet<?>)new PacketPlayOutSpawnEntity(packetByteBuffer.getInternalSerializer());
    }
    
    @Override
    Packet<?> getRawPacket() {
        return this.rawPacket;
    }
}
