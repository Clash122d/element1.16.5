// 
// Decompiled by Procyon v0.6.0
// 

package me.filoghost.holographicdisplays.nms.v1_12_R1;

import java.io.IOException;
import net.minecraft.server.v1_12_R1.Packet;
import java.util.UUID;
import io.netty.buffer.Unpooled;
import net.minecraft.server.v1_12_R1.PacketDataSerializer;

class PacketByteBuffer
{
    private static final PacketByteBuffer INSTANCE;
    private final PacketDataSerializer serializer;
    
    static PacketByteBuffer get() {
        PacketByteBuffer.INSTANCE.clear();
        return PacketByteBuffer.INSTANCE;
    }
    
    private PacketByteBuffer() {
        this.serializer = new PacketDataSerializer(Unpooled.buffer());
    }
    
    int readableBytes() {
        return this.serializer.readableBytes();
    }
    
    void readBytes(final byte[] bytes) {
        this.serializer.readBytes(bytes);
    }
    
    void writeBoolean(final boolean flag) {
        this.serializer.writeBoolean(flag);
    }
    
    void writeByte(final int i) {
        this.serializer.writeByte(i);
    }
    
    void writeShort(final int i) {
        this.serializer.writeShort(i);
    }
    
    void writeInt(final int i) {
        this.serializer.writeInt(i);
    }
    
    void writeDouble(final double d) {
        this.serializer.writeDouble(d);
    }
    
    void writeVarInt(final int i) {
        this.serializer.d(i);
    }
    
    void writeVarIntArray(final int i1) {
        this.writeVarInt(1);
        this.writeVarInt(i1);
    }
    
    void writeUUID(final UUID uuid) {
        this.serializer.a(uuid);
    }
    
     <T> void writeDataWatcherEntry(final DataWatcherKey<T> key, final T value) {
        this.serializer.writeByte(key.getIndex());
        this.writeVarInt(key.getSerializerTypeID());
        key.getSerializer().a(this.serializer, (Object)value);
    }
    
    void writeDataWatcherEntriesEnd() {
        this.serializer.writeByte(255);
    }
    
    void clear() {
        this.serializer.clear();
    }
    
     <T extends Packet<?>> T writeDataTo(final T packet) {
        try {
            packet.a(this.serializer);
            return packet;
        }
        catch (final IOException e) {
            throw new RuntimeException(e);
        }
    }
    
    static {
        INSTANCE = new PacketByteBuffer();
    }
}
