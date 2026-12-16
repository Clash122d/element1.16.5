// 
// Decompiled by Procyon v0.6.0
// 

package me.filoghost.holographicdisplays.nms.v1_10_R1;

import io.netty.handler.codec.EncoderException;
import net.minecraft.server.v1_10_R1.DataWatcherRegistry;
import net.minecraft.server.v1_10_R1.ItemStack;
import com.google.common.base.Optional;
import net.minecraft.server.v1_10_R1.DataWatcherSerializer;

class DataWatcherKey<T>
{
    private static final DataWatcherSerializer<Byte> BYTE_SERIALIZER;
    private static final DataWatcherSerializer<Integer> INT_SERIALIZER;
    private static final DataWatcherSerializer<Boolean> BOOLEAN_SERIALIZER;
    private static final DataWatcherSerializer<Optional<ItemStack>> ITEM_STACK_SERIALIZER;
    private static final DataWatcherSerializer<String> STRING_SERIALIZER;
    static final DataWatcherKey<Byte> ENTITY_STATUS;
    static final DataWatcherKey<String> CUSTOM_NAME;
    static final DataWatcherKey<Boolean> CUSTOM_NAME_VISIBILITY;
    static final DataWatcherKey<Optional<ItemStack>> ITEM_STACK;
    static final DataWatcherKey<Byte> ARMOR_STAND_STATUS;
    static final DataWatcherKey<Integer> SLIME_SIZE;
    private final int index;
    private final DataWatcherSerializer<T> serializer;
    private final int serializerTypeID;
    
    private DataWatcherKey(final int index, final DataWatcherSerializer<T> serializer) {
        this.index = index;
        this.serializer = serializer;
        this.serializerTypeID = DataWatcherRegistry.b((DataWatcherSerializer)serializer);
        if (this.serializerTypeID < 0) {
            throw new EncoderException("Could not find serializer ID of " + serializer);
        }
    }
    
    int getIndex() {
        return this.index;
    }
    
    DataWatcherSerializer<T> getSerializer() {
        return this.serializer;
    }
    
    int getSerializerTypeID() {
        return this.serializerTypeID;
    }
    
    static {
        BYTE_SERIALIZER = DataWatcherRegistry.a;
        INT_SERIALIZER = DataWatcherRegistry.b;
        BOOLEAN_SERIALIZER = DataWatcherRegistry.h;
        ITEM_STACK_SERIALIZER = DataWatcherRegistry.f;
        STRING_SERIALIZER = DataWatcherRegistry.d;
        ENTITY_STATUS = new DataWatcherKey<Byte>(0, DataWatcherKey.BYTE_SERIALIZER);
        CUSTOM_NAME = new DataWatcherKey<String>(2, DataWatcherKey.STRING_SERIALIZER);
        CUSTOM_NAME_VISIBILITY = new DataWatcherKey<Boolean>(3, DataWatcherKey.BOOLEAN_SERIALIZER);
        ITEM_STACK = new DataWatcherKey<Optional<ItemStack>>(6, DataWatcherKey.ITEM_STACK_SERIALIZER);
        ARMOR_STAND_STATUS = new DataWatcherKey<Byte>(11, DataWatcherKey.BYTE_SERIALIZER);
        SLIME_SIZE = new DataWatcherKey<Integer>(12, DataWatcherKey.INT_SERIALIZER);
    }
}
