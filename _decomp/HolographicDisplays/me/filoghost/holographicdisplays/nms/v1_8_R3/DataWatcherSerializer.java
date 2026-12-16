// 
// Decompiled by Procyon v0.6.0
// 

package me.filoghost.holographicdisplays.nms.v1_8_R3;

import java.util.function.BiConsumer;
import net.minecraft.server.v1_8_R3.ItemStack;

class DataWatcherSerializer<T>
{
    static final DataWatcherSerializer<Byte> BYTE;
    static final DataWatcherSerializer<String> STRING;
    static final DataWatcherSerializer<ItemStack> ITEM_STACK;
    private final int typeID;
    private final BiConsumer<PacketByteBuffer, T> serializeFunction;
    
    private DataWatcherSerializer(final int typeID, final BiConsumer<PacketByteBuffer, T> serializeFunction) {
        this.typeID = typeID;
        this.serializeFunction = serializeFunction;
    }
    
    int getTypeID() {
        return this.typeID;
    }
    
    void write(final PacketByteBuffer packetByteBuffer, final T value) {
        this.serializeFunction.accept(packetByteBuffer, value);
    }
    
    static {
        BYTE = new DataWatcherSerializer<Byte>(0, PacketByteBuffer::writeByte);
        STRING = new DataWatcherSerializer<String>(4, PacketByteBuffer::writeString);
        ITEM_STACK = new DataWatcherSerializer<ItemStack>(5, PacketByteBuffer::writeItemStack);
    }
}
