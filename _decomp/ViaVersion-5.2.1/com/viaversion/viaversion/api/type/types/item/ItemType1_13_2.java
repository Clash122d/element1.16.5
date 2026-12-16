// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.api.type.types.item;

import com.viaversion.nbt.tag.CompoundTag;
import com.viaversion.viaversion.api.type.Types;
import com.viaversion.viaversion.api.minecraft.item.DataItem;
import io.netty.buffer.ByteBuf;
import com.viaversion.viaversion.api.minecraft.item.Item;
import com.viaversion.viaversion.api.type.Type;

public class ItemType1_13_2 extends Type<Item>
{
    public ItemType1_13_2() {
        super(Item.class);
    }
    
    @Override
    public Item read(final ByteBuf buffer) {
        final boolean present = buffer.readBoolean();
        if (!present) {
            return null;
        }
        final Item item = new DataItem();
        item.setIdentifier(Types.VAR_INT.readPrimitive(buffer));
        item.setAmount(buffer.readByte());
        item.setTag(Types.NAMED_COMPOUND_TAG.read(buffer));
        return item;
    }
    
    @Override
    public void write(final ByteBuf buffer, final Item object) {
        if (object == null) {
            buffer.writeBoolean(false);
        }
        else {
            buffer.writeBoolean(true);
            Types.VAR_INT.writePrimitive(buffer, object.identifier());
            buffer.writeByte(object.amount());
            Types.NAMED_COMPOUND_TAG.write(buffer, object.tag());
        }
    }
}
