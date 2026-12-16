// 
// Decompiled by Procyon v0.6.0
// 

package me.filoghost.holographicdisplays.nms.v1_8_R3;

import net.minecraft.server.v1_8_R3.PacketPlayOutEntityTeleport;
import net.minecraft.server.v1_8_R3.MathHelper;
import me.filoghost.holographicdisplays.common.PositionCoordinates;
import me.filoghost.holographicdisplays.nms.common.EntityID;
import net.minecraft.server.v1_8_R3.Packet;

class EntityTeleportNMSPacket extends VersionNMSPacket
{
    private final Packet<?> rawPacket;
    
    EntityTeleportNMSPacket(final EntityID entityID, final PositionCoordinates position, final double positionOffsetY) {
        final PacketByteBuffer packetByteBuffer = PacketByteBuffer.get();
        packetByteBuffer.writeVarInt(entityID.getNumericID());
        packetByteBuffer.writeInt(MathHelper.floor(position.getX() * 32.0));
        packetByteBuffer.writeInt(MathHelper.floor((position.getY() + positionOffsetY) * 32.0));
        packetByteBuffer.writeInt(MathHelper.floor(position.getZ() * 32.0));
        packetByteBuffer.writeByte(0);
        packetByteBuffer.writeByte(0);
        packetByteBuffer.writeBoolean(false);
        this.rawPacket = packetByteBuffer.writeDataTo((Packet<?>)new PacketPlayOutEntityTeleport());
    }
    
    @Override
    Packet<?> getRawPacket() {
        return this.rawPacket;
    }
}
