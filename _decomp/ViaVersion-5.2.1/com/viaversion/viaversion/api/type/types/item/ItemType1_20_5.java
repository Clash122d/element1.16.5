// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.api.type.types.item;

import com.viaversion.viaversion.api.type.OptionalType;
import java.util.Iterator;
import com.google.common.base.Preconditions;
import com.viaversion.viaversion.libs.fastutil.objects.Reference2ObjectOpenHashMap;
import com.viaversion.viaversion.api.minecraft.data.StructuredData;
import com.viaversion.viaversion.api.minecraft.data.StructuredDataKey;
import java.util.Map;
import com.viaversion.viaversion.api.minecraft.data.StructuredDataContainer;
import com.viaversion.viaversion.api.minecraft.item.StructuredItem;
import com.viaversion.viaversion.api.type.Types;
import io.netty.buffer.ByteBuf;
import com.viaversion.viaversion.api.minecraft.item.Item;
import com.viaversion.viaversion.api.type.Type;

public class ItemType1_20_5 extends Type<Item>
{
    private final StructuredDataType dataType;
    
    public ItemType1_20_5(final StructuredDataType dataType) {
        super(Item.class);
        this.dataType = dataType;
    }
    
    @Override
    public Item read(final ByteBuf buffer) {
        final int amount = Types.VAR_INT.readPrimitive(buffer);
        if (amount <= 0) {
            return StructuredItem.empty();
        }
        final int id = Types.VAR_INT.readPrimitive(buffer);
        final Map<StructuredDataKey<?>, StructuredData<?>> data = this.readData(buffer);
        return new StructuredItem(id, amount, new StructuredDataContainer(data));
    }
    
    private Map<StructuredDataKey<?>, StructuredData<?>> readData(final ByteBuf buffer) {
        final int valuesSize = Types.VAR_INT.readPrimitive(buffer);
        final int markersSize = Types.VAR_INT.readPrimitive(buffer);
        if (valuesSize == 0 && markersSize == 0) {
            return new Reference2ObjectOpenHashMap<StructuredDataKey<?>, StructuredData<?>>();
        }
        final Map<StructuredDataKey<?>, StructuredData<?>> map = new Reference2ObjectOpenHashMap<StructuredDataKey<?>, StructuredData<?>>(Math.min(valuesSize + markersSize, 128));
        for (int i = 0; i < valuesSize; ++i) {
            final StructuredData<?> value = this.dataType.read(buffer);
            final StructuredDataKey<?> key = this.dataType.key(value.id());
            Preconditions.checkNotNull((Object)key, "No data component serializer found for %s", new Object[] { value });
            map.put(key, value);
        }
        for (int i = 0; i < markersSize; ++i) {
            final int id = Types.VAR_INT.readPrimitive(buffer);
            final StructuredDataKey<?> key = this.dataType.key(id);
            Preconditions.checkNotNull((Object)key, "No data component serializer found for empty id %s", new Object[] { id });
            map.put(key, StructuredData.empty(key, id));
        }
        return map;
    }
    
    @Override
    public void write(final ByteBuf buffer, final Item object) {
        if (object.isEmpty()) {
            Types.VAR_INT.writePrimitive(buffer, 0);
            return;
        }
        Types.VAR_INT.writePrimitive(buffer, object.amount());
        Types.VAR_INT.writePrimitive(buffer, object.identifier());
        final Map<StructuredDataKey<?>, StructuredData<?>> data = object.dataContainer().data();
        int valuesSize = 0;
        int markersSize = 0;
        for (final StructuredData<?> value : data.values()) {
            if (value.isPresent()) {
                ++valuesSize;
            }
            else {
                ++markersSize;
            }
        }
        Types.VAR_INT.writePrimitive(buffer, valuesSize);
        Types.VAR_INT.writePrimitive(buffer, markersSize);
        for (final StructuredData<?> value : data.values()) {
            if (value.isPresent()) {
                this.dataType.write(buffer, value);
            }
        }
        for (final StructuredData<?> value : data.values()) {
            if (value.isEmpty()) {
                Types.VAR_INT.writePrimitive(buffer, value.id());
            }
        }
    }
    
    public final class OptionalItemType extends OptionalType<Item>
    {
        public OptionalItemType() {
            super(ItemType1_20_5.this);
        }
    }
}
