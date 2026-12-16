// 
// Decompiled by Procyon v0.6.0
// 

package me.filoghost.holographicdisplays.nms.v1_19_R1;

import net.minecraft.network.protocol.game.PacketPlayOutMount;
import me.filoghost.holographicdisplays.nms.common.EntityID;
import net.minecraft.network.protocol.Packet;

class EntityMountNMSPacket extends VersionNMSPacket
{
    private final Packet<?> rawPacket;
    
    EntityMountNMSPacket(final EntityID vehicleEntityID, final EntityID passengerEntityID) {
        final PacketByteBuffer packetByteBuffer = PacketByteBuffer.get();
        packetByteBuffer.writeVarInt(vehicleEntityID.getNumericID());
        packetByteBuffer.writeVarIntArray(passengerEntityID.getNumericID());
        this.rawPacket = (Packet<?>)new PacketPlayOutMount(packetByteBuffer.getInternalSerializer());
    }
    
    @Override
    Packet<?> getRawPacket() {
        return this.rawPacket;
    }
}
