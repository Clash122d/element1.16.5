// 
// Decompiled by Procyon v0.6.0
// 

package me.filoghost.holographicdisplays.nms.v1_19_R2;

import me.filoghost.holographicdisplays.nms.common.EntityID;
import net.minecraft.network.protocol.game.PacketPlayOutEntityMetadata;
import net.minecraft.network.protocol.Packet;

class EntityMetadataNMSPacket extends VersionNMSPacket
{
    private final Packet<?> rawPacket;
    
    private EntityMetadataNMSPacket(final PacketByteBuffer packetByteBuffer) {
        this.rawPacket = (Packet<?>)new PacketPlayOutEntityMetadata(packetByteBuffer.getInternalSerializer());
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
