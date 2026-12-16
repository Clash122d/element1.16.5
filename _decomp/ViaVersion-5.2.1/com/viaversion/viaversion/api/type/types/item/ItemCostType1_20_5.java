// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.api.type.types.item;

import com.viaversion.viaversion.api.type.OptionalType;
import com.viaversion.viaversion.api.minecraft.item.StructuredItem;
import com.viaversion.viaversion.api.minecraft.data.StructuredDataContainer;
import com.viaversion.viaversion.api.type.Types;
import io.netty.buffer.ByteBuf;
import com.viaversion.viaversion.api.minecraft.data.StructuredData;
import com.viaversion.viaversion.api.minecraft.item.Item;
import com.viaversion.viaversion.api.type.Type;

public final class ItemCostType1_20_5 extends Type<Item>
{
    private static final StructuredData<?>[] EMPTY_DATA_ARRAY;
    private final Type<StructuredData<?>[]> dataArrayType;
    
    public ItemCostType1_20_5(final Type<StructuredData<?>[]> dataArrayType) {
        super(Item.class);
        this.dataArrayType = dataArrayType;
    }
    
    @Override
    public Item read(final ByteBuf buffer) {
        final int id = Types.VAR_INT.readPrimitive(buffer);
        final int amount = Types.VAR_INT.readPrimitive(buffer);
        final StructuredData<?>[] dataArray = this.dataArrayType.read(buffer);
        return new StructuredItem(id, amount, new StructuredDataContainer(dataArray));
    }
    
    @Override
    public void write(final ByteBuf buffer, final Item object) {
        Types.VAR_INT.writePrimitive(buffer, object.identifier());
        Types.VAR_INT.writePrimitive(buffer, object.amount());
        this.dataArrayType.write(buffer, object.dataContainer().data().values().toArray(ItemCostType1_20_5.EMPTY_DATA_ARRAY));
    }
    
    static {
        EMPTY_DATA_ARRAY = new StructuredData[0];
    }
    
    public static final class OptionalItemCostType extends OptionalType<Item>
    {
        public OptionalItemCostType(final Type<Item> type) {
            super(type);
        }
    }
}
