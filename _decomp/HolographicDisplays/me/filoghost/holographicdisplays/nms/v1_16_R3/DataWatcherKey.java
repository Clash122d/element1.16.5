// 
// Decompiled by Procyon v0.6.0
// 

package me.filoghost.holographicdisplays.nms.v1_16_R3;

import io.netty.handler.codec.EncoderException;
import net.minecraft.server.v1_16_R3.DataWatcherRegistry;
import net.minecraft.server.v1_16_R3.IChatBaseComponent;
import java.util.Optional;
import net.minecraft.server.v1_16_R3.ItemStack;
import net.minecraft.server.v1_16_R3.DataWatcherSerializer;

class DataWatcherKey<T>
{
    private static final DataWatcherSerializer<Byte> BYTE_SERIALIZER;
    private static final DataWatcherSerializer<Integer> INT_SERIALIZER;
    private static final DataWatcherSerializer<Boolean> BOOLEAN_SERIALIZER;
    private static final DataWatcherSerializer<ItemStack> ITEM_STACK_SERIALIZER;
    private static final DataWatcherSerializer<Optional<IChatBaseComponent>> OPTIONAL_CHAT_COMPONENT_SERIALIZER;
    static final DataWatcherKey<Byte> ENTITY_STATUS;
    static final DataWatcherKey<Optional<IChatBaseComponent>> CUSTOM_NAME;
    static final DataWatcherKey<Boolean> CUSTOM_NAME_VISIBILITY;
    static final DataWatcherKey<ItemStack> ITEM_STACK;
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
        BOOLEAN_SERIALIZER = DataWatcherRegistry.i;
        ITEM_STACK_SERIALIZER = DataWatcherRegistry.g;
        OPTIONAL_CHAT_COMPONENT_SERIALIZER = DataWatcherRegistry.f;
        ENTITY_STATUS = new DataWatcherKey<Byte>(0, DataWatcherKey.BYTE_SERIALIZER);
        CUSTOM_NAME = new DataWatcherKey<Optional<IChatBaseComponent>>(2, DataWatcherKey.OPTIONAL_CHAT_COMPONENT_SERIALIZER);
        CUSTOM_NAME_VISIBILITY = new DataWatcherKey<Boolean>(3, DataWatcherKey.BOOLEAN_SERIALIZER);
        ITEM_STACK = new DataWatcherKey<ItemStack>(7, DataWatcherKey.ITEM_STACK_SERIALIZER);
        ARMOR_STAND_STATUS = new DataWatcherKey<Byte>(14, DataWatcherKey.BYTE_SERIALIZER);
        SLIME_SIZE = new DataWatcherKey<Integer>(15, DataWatcherKey.INT_SERIALIZER);
    }
}
