// 
// Decompiled by Procyon v0.6.0
// 

package com.comphenix.protocol.injector.netty;

import io.netty.buffer.Unpooled;
import com.comphenix.protocol.utility.MinecraftReflection;
import com.comphenix.protocol.reflect.accessors.MethodAccessor;
import io.netty.buffer.ByteBuf;
import io.netty.util.ReferenceCountUtil;
import java.util.Arrays;
import com.comphenix.protocol.utility.StreamSerializer;
import com.comphenix.protocol.utility.MinecraftMethods;
import com.comphenix.protocol.events.PacketContainer;
import com.google.common.base.Preconditions;
import com.comphenix.protocol.PacketType;

public class WirePacket
{
    private final int id;
    private final byte[] bytes;
    
    public WirePacket(final PacketType type, final byte[] bytes) {
        this.id = ((PacketType)Preconditions.checkNotNull((Object)type, (Object)"type cannot be null")).getCurrentId();
        this.bytes = bytes;
    }
    
    public WirePacket(final int id, final byte[] bytes) {
        this.id = id;
        this.bytes = bytes;
    }
    
    public static WirePacket fromPacket(final PacketContainer packet) {
        final int id = packet.getType().getCurrentId();
        return new WirePacket(id, bytesFromPacket(packet));
    }
    
    public static byte[] bytesFromPacket(final PacketContainer packet) {
        Preconditions.checkNotNull((Object)packet, (Object)"packet cannot be null!");
        final ByteBuf buffer = PacketContainer.createPacketBuffer();
        final ByteBuf store = PacketContainer.createPacketBuffer();
        final MethodAccessor write = MinecraftMethods.getPacketWriteByteBufMethod();
        write.invoke(packet.getHandle(), buffer);
        byte[] bytes = StreamSerializer.getDefault().getBytesAndRelease(buffer);
        if (packet.getType() == PacketType.Play.Server.CUSTOM_PAYLOAD || packet.getType() == PacketType.Play.Client.CUSTOM_PAYLOAD) {
            final byte[] ret = Arrays.copyOf(bytes, bytes.length);
            store.writeBytes(bytes);
            final MethodAccessor read = MinecraftMethods.getPacketReadByteBufMethod();
            read.invoke(packet.getHandle(), store);
            bytes = ret;
        }
        ReferenceCountUtil.safeRelease((Object)store);
        return bytes;
    }
    
    public static WirePacket fromPacket(final Object packet) {
        Preconditions.checkNotNull(packet, (Object)"packet cannot be null!");
        Preconditions.checkArgument(MinecraftReflection.isPacketClass(packet), (Object)"packet must be a Minecraft packet");
        final ByteBuf buffer = PacketContainer.createPacketBuffer();
        final MethodAccessor write = MinecraftMethods.getPacketWriteByteBufMethod();
        write.invoke(packet, buffer);
        final byte[] bytes = StreamSerializer.getDefault().getBytesAndRelease(buffer);
        final int id = PacketType.fromClass(packet.getClass()).getCurrentId();
        return new WirePacket(id, bytes);
    }
    
    public static void writeVarInt(final ByteBuf output, int value) {
        while ((value & 0xFFFFFF80) != 0x0) {
            output.writeByte((value & 0x7F) | 0x80);
            value >>>= 7;
        }
        output.writeByte(value);
    }
    
    public static int readVarInt(final ByteBuf input) {
        int result = 0;
        for (byte j = 0; j < 5; ++j) {
            final int nextByte = input.readByte();
            result |= (nextByte & 0x7F) << j * 7;
            if ((nextByte & 0x80) != 0x80) {
                return result;
            }
        }
        throw new RuntimeException("VarInt is too big");
    }
    
    public int getId() {
        return this.id;
    }
    
    public byte[] getBytes() {
        return this.bytes;
    }
    
    public void writeId(final ByteBuf output) {
        writeVarInt(output, this.id);
    }
    
    public void writeBytes(final ByteBuf output) {
        Preconditions.checkNotNull((Object)output, (Object)"output cannot be null!");
        output.writeBytes(this.bytes);
    }
    
    public void writeFully(final ByteBuf output) {
        this.writeId(output);
        this.writeBytes(output);
    }
    
    public ByteBuf serialize() {
        final ByteBuf buffer = Unpooled.buffer();
        this.writeFully(buffer);
        return buffer;
    }
    
    @Override
    public boolean equals(final Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof WirePacket) {
            final WirePacket that = (WirePacket)obj;
            return this.id == that.id && Arrays.equals(this.bytes, that.bytes);
        }
        return false;
    }
    
    @Override
    public int hashCode() {
        final int prime = 31;
        int result = 1;
        result = 31 * result + Arrays.hashCode(this.bytes);
        result = 31 * result + this.id;
        return result;
    }
    
    @Override
    public String toString() {
        return "WirePacket[id=" + this.id + ", bytes=" + Arrays.toString(this.bytes) + "]";
    }
}
