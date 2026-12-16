// 
// Decompiled by Procyon v0.6.0
// 

package me.filoghost.holographicdisplays.nms.v1_8_R3;

import net.minecraft.server.v1_8_R3.ItemStack;

class DataWatcherKey<T>
{
    static final DataWatcherKey<Byte> ENTITY_STATUS;
    static final DataWatcherKey<String> CUSTOM_NAME;
    static final DataWatcherKey<Byte> CUSTOM_NAME_VISIBILITY;
    static final DataWatcherKey<ItemStack> ITEM_STACK;
    static final DataWatcherKey<Byte> ARMOR_STAND_STATUS;
    static final DataWatcherKey<Byte> SLIME_SIZE;
    private final int index;
    private final DataWatcherSerializer<T> serializer;
    
    private DataWatcherKey(final int index, final DataWatcherSerializer<T> serializer) {
        this.index = index;
        this.serializer = serializer;
    }
    
    int getIndex() {
        return this.index;
    }
    
    DataWatcherSerializer<T> getSerializer() {
        return this.serializer;
    }
    
    static {
        ENTITY_STATUS = new DataWatcherKey<Byte>(0, DataWatcherSerializer.BYTE);
        CUSTOM_NAME = new DataWatcherKey<String>(2, DataWatcherSerializer.STRING);
        CUSTOM_NAME_VISIBILITY = new DataWatcherKey<Byte>(3, DataWatcherSerializer.BYTE);
        ITEM_STACK = new DataWatcherKey<ItemStack>(10, DataWatcherSerializer.ITEM_STACK);
        ARMOR_STAND_STATUS = new DataWatcherKey<Byte>(10, DataWatcherSerializer.BYTE);
        SLIME_SIZE = new DataWatcherKey<Byte>(16, DataWatcherSerializer.BYTE);
    }
}
