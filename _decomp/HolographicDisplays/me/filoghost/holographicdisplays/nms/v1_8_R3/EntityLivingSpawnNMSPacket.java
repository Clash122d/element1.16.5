// 
// Decompiled by Procyon v0.6.0
// 

package me.filoghost.holographicdisplays.nms.v1_8_R3;

import net.minecraft.server.v1_8_R3.PacketDataSerializer;
import net.minecraft.server.v1_8_R3.Entity;
import net.minecraft.server.v1_8_R3.PacketPlayOutSpawnEntityLiving;
import net.minecraft.server.v1_8_R3.MathHelper;
import me.filoghost.holographicdisplays.common.PositionCoordinates;
import me.filoghost.holographicdisplays.nms.common.EntityID;
import net.minecraft.server.v1_8_R3.Packet;
import net.minecraft.server.v1_8_R3.DataWatcher;
import me.filoghost.holographicdisplays.plugin.lib.fcommons.reflection.ReflectField;

class EntityLivingSpawnNMSPacket extends VersionNMSPacket
{
    private static final ReflectField<DataWatcher> DATA_WATCHER_FIELD;
    private final Packet<?> rawPacket;
    
    private EntityLivingSpawnNMSPacket(final Packet<?> rawPacket, final DataWatcher dataWatcher) {
        this.rawPacket = rawPacket;
        try {
            EntityLivingSpawnNMSPacket.DATA_WATCHER_FIELD.set(rawPacket, dataWatcher);
        }
        catch (final ReflectiveOperationException e) {
            throw new RuntimeException(e);
        }
    }
    
    @Override
    Packet<?> getRawPacket() {
        return this.rawPacket;
    }
    
    public static DataWatcherPacketBuilder<EntityLivingSpawnNMSPacket> builder(final EntityID entityID, final int entityTypeID, final PositionCoordinates position, final double positionOffsetY) {
        final PacketByteBuffer packetByteBuffer = PacketByteBuffer.get();
        packetByteBuffer.writeVarInt(entityID.getNumericID());
        packetByteBuffer.writeByte(entityTypeID);
        packetByteBuffer.writeInt(MathHelper.floor(position.getX() * 32.0));
        packetByteBuffer.writeInt(MathHelper.floor((position.getY() + positionOffsetY) * 32.0));
        packetByteBuffer.writeInt(MathHelper.floor(position.getZ() * 32.0));
        packetByteBuffer.writeByte(0);
        packetByteBuffer.writeByte(0);
        packetByteBuffer.writeByte(0);
        packetByteBuffer.writeShort(0);
        packetByteBuffer.writeShort(0);
        packetByteBuffer.writeShort(0);
        packetByteBuffer.writeDataWatcherEntriesEnd();
        final Packet<?> rawPacket = packetByteBuffer.writeDataTo((Packet<?>)new PacketPlayOutSpawnEntityLiving());
        return new Builder((Packet)rawPacket, PacketByteBuffer.get());
    }
    
    static {
        DATA_WATCHER_FIELD = ReflectField.lookup(DataWatcher.class, PacketPlayOutSpawnEntityLiving.class, "l");
    }
    
    private static class Builder extends DataWatcherPacketBuilder<EntityLivingSpawnNMSPacket>
    {
        private final Packet<?> rawPacket;
        
        private Builder(final Packet<?> rawPacket, final PacketByteBuffer packetByteBuffer) {
            super(packetByteBuffer);
            this.rawPacket = rawPacket;
        }
        
        @Override
        EntityLivingSpawnNMSPacket createPacket(final PacketByteBuffer packetByteBuffer) {
            return new EntityLivingSpawnNMSPacket(this.rawPacket, new SerializedDataWatcher(packetByteBuffer), null);
        }
    }
    
    private static class SerializedDataWatcher extends DataWatcher
    {
        private final byte[] serializedValue;
        
        SerializedDataWatcher(final PacketByteBuffer dataByteBuffer) {
            super((Entity)null);
            dataByteBuffer.readBytes(this.serializedValue = new byte[dataByteBuffer.readableBytes()]);
        }
        
        public void a(final PacketDataSerializer packetDataSerializer) {
            packetDataSerializer.writeBytes(this.serializedValue);
        }
    }
}
