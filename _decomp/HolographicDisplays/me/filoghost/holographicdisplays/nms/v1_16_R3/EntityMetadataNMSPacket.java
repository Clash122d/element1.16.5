// 
// Decompiled by Procyon v0.6.0
// 

package me.filoghost.holographicdisplays.nms.v1_16_R3;

import me.filoghost.holographicdisplays.nms.common.EntityID;
import net.minecraft.server.v1_16_R3.PacketPlayOutEntityMetadata;
import net.minecraft.server.v1_16_R3.Packet;

class EntityMetadataNMSPacket extends VersionNMSPacket
{
    private final Packet<?> rawPacket;
    
    private EntityMetadataNMSPacket(final PacketByteBuffer packetByteBuffer) {
        this.rawPacket = packetByteBuffer.writeDataTo((Packet<?>)new PacketPlayOutEntityMetadata());
    }
    
    @Override
    Packet<?> getRawPacket() {
        return this.rawPacket;
    }
    
    public static DataWatcherPacketBuilder<EntityMetadataNMSPacket> builder(final EntityID entityID) {
        final PacketByteBuffer packetByteBuffer = PacketByteBuffer.get();
        packetByteBuffer.writeVarInt(entityID.getNumericID());
        return new Builder(packetByteBuffer);
    }
    
    private static class Builder extends DataWatcherPacketBuilder<EntityMetadataNMSPacket>
    {
        private Builder(final PacketByteBuffer packetByteBuffer) {
            super(packetByteBuffer);
        }
        
        @Override
        EntityMetadataNMSPacket createPacket(final PacketByteBuffer packetByteBuffer) {
            return new EntityMetadataNMSPacket(packetByteBuffer, null);
        }
    }
}
