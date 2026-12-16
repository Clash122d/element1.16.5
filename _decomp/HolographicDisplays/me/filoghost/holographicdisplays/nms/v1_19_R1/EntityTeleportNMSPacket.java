// 
// Decompiled by Procyon v0.6.0
// 

package me.filoghost.holographicdisplays.nms.v1_19_R1;

import net.minecraft.network.protocol.game.PacketPlayOutEntityTeleport;
import me.filoghost.holographicdisplays.common.PositionCoordinates;
import me.filoghost.holographicdisplays.nms.common.EntityID;
import net.minecraft.network.protocol.Packet;

class EntityTeleportNMSPacket extends VersionNMSPacket
{
    private final Packet<?> rawPacket;
    
    EntityTeleportNMSPacket(final EntityID entityID, final PositionCoordinates position, final double positionOffsetY) {
        final PacketByteBuffer packetByteBuffer = PacketByteBuffer.get();
        packetByteBuffer.writeVarInt(entityID.getNumericID());
        packetByteBuffer.writeDouble(position.getX());
        packetByteBuffer.writeDouble(position.getY() + positionOffsetY);
        packetByteBuffer.writeDouble(position.getZ());
        packetByteBuffer.writeByte(0);
        packetByteBuffer.writeByte(0);
        packetByteBuffer.writeBoolean(false);
        this.rawPacket = (Packet<?>)new PacketPlayOutEntityTeleport(packetByteBuffer.getInternalSerializer());
    }
    
    @Override
    Packet<?> getRawPacket() {
        return this.rawPacket;
    }
}
