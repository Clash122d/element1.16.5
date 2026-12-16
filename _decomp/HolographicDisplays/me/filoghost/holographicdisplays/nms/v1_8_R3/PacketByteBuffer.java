// 
// Decompiled by Procyon v0.6.0
// 

package me.filoghost.holographicdisplays.nms.v1_8_R3;

import java.io.IOException;
import net.minecraft.server.v1_8_R3.Packet;
import net.minecraft.server.v1_8_R3.ItemStack;
import io.netty.buffer.Unpooled;
import net.minecraft.server.v1_8_R3.PacketDataSerializer;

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
    
    void writeByte(final byte b) {
        this.serializer.writeByte((int)b);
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
    
    void writeVarInt(final int i) {
        this.serializer.b(i);
    }
    
    void writeString(final String s) {
        this.serializer.a(s);
    }
    
    void writeItemStack(final ItemStack itemStack) {
        this.serializer.a(itemStack);
    }
    
     <T> void writeDataWatcherEntry(final DataWatcherKey<T> key, final T value) {
        final int typeIDAndIndex = (key.getSerializer().getTypeID() << 5 | (key.getIndex() & 0x1F)) & 0xFF;
        this.serializer.writeByte(typeIDAndIndex);
        key.getSerializer().write(this, value);
    }
    
    void writeDataWatcherEntriesEnd() {
        this.serializer.writeByte(127);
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
