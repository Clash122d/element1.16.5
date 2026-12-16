// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.api.type.types.item;

import com.viaversion.viaversion.api.type.Types;
import com.viaversion.viaversion.api.minecraft.item.Item;
import io.netty.buffer.ByteBuf;

public class ItemShortArrayType1_13_2 extends BaseItemArrayType
{
    @Override
    public Item[] read(final ByteBuf buffer) {
        final int amount = Types.SHORT.readPrimitive(buffer);
        final Item[] array = new Item[amount];
        for (int i = 0; i < amount; ++i) {
            array[i] = Types.ITEM1_13_2.read(buffer);
        }
        return array;
    }
    
    @Override
    public void write(final ByteBuf buffer, final Item[] object) {
        Types.SHORT.writePrimitive(buffer, (short)object.length);
        for (final Item o : object) {
            Types.ITEM1_13_2.write(buffer, o);
        }
    }
}
