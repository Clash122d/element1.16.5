// 
// Decompiled by Procyon v0.6.0
// 

package me.filoghost.holographicdisplays.nms.v1_8_R3;

import net.minecraft.server.v1_8_R3.PacketPlayOutAttachEntity;
import me.filoghost.holographicdisplays.nms.common.EntityID;
import net.minecraft.server.v1_8_R3.Packet;

class EntityMountNMSPacket extends VersionNMSPacket
{
    private final Packet<?> rawPacket;
    
    EntityMountNMSPacket(final EntityID vehicleEntityID, final EntityID passengerEntityID) {
        final PacketByteBuffer packetByteBuffer = PacketByteBuffer.get();
        packetByteBuffer.writeInt(passengerEntityID.getNumericID());
        packetByteBuffer.writeInt(vehicleEntityID.getNumericID());
        packetByteBuffer.writeByte(0);
        this.rawPacket = packetByteBuffer.writeDataTo((Packet<?>)new PacketPlayOutAttachEntity());
    }
    
    @Override
    Packet<?> getRawPacket() {
        return this.rawPacket;
    }
}
