// 
// Decompiled by Procyon v0.6.0
// 

package me.filoghost.holographicdisplays.nms.v1_11_R1;

import net.minecraft.server.v1_11_R1.PacketPlayOutMount;
import me.filoghost.holographicdisplays.nms.common.EntityID;
import net.minecraft.server.v1_11_R1.Packet;

class EntityMountNMSPacket extends VersionNMSPacket
{
    private final Packet<?> rawPacket;
    
    EntityMountNMSPacket(final EntityID vehicleEntityID, final EntityID passengerEntityID) {
        final PacketByteBuffer packetByteBuffer = PacketByteBuffer.get();
        packetByteBuffer.writeVarInt(vehicleEntityID.getNumericID());
        packetByteBuffer.writeVarIntArray(passengerEntityID.getNumericID());
        this.rawPacket = packetByteBuffer.writeDataTo((Packet<?>)new PacketPlayOutMount());
    }
    
    @Override
    Packet<?> getRawPacket() {
        return this.rawPacket;
    }
}
