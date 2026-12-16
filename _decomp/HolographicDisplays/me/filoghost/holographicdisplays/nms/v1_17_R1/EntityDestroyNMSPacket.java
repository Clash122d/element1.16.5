// 
// Decompiled by Procyon v0.6.0
// 

package me.filoghost.holographicdisplays.nms.v1_17_R1;

import net.minecraft.network.protocol.game.PacketPlayOutEntityDestroy;
import me.filoghost.holographicdisplays.nms.common.EntityID;
import net.minecraft.network.protocol.Packet;

class EntityDestroyNMSPacket extends VersionNMSPacket
{
    private final Packet<?> rawPacket;
    
    EntityDestroyNMSPacket(final EntityID entityID) {
        final PacketByteBuffer packetByteBuffer = PacketByteBuffer.get();
        packetByteBuffer.writeVarInt(entityID.getNumericID());
        this.rawPacket = (Packet<?>)new PacketPlayOutEntityDestroy(packetByteBuffer.getInternalSerializer());
    }
    
    @Override
    Packet<?> getRawPacket() {
        return this.rawPacket;
    }
}
