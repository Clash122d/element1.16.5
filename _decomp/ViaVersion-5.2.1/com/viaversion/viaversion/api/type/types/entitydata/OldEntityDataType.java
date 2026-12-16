// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.api.type.types.entitydata;

import com.viaversion.viaversion.api.minecraft.entitydata.EntityDataType;
import com.viaversion.viaversion.api.minecraft.entitydata.EntityData;
import io.netty.buffer.ByteBuf;

public abstract class OldEntityDataType extends EntityDataTypeTemplate
{
    private static final int END = 127;
    
    @Override
    public EntityData read(final ByteBuf buffer) {
        final byte index = buffer.readByte();
        if (index == 127) {
            return null;
        }
        final EntityDataType type = this.getType((index & 0xE0) >> 5);
        return new EntityData(index & 0x1F, type, type.type().read(buffer));
    }
    
    protected abstract EntityDataType getType(final int p0);
    
    @Override
    public void write(final ByteBuf buffer, final EntityData object) {
        if (object == null) {
            buffer.writeByte(127);
        }
        else {
            final int index = (object.dataType().typeId() << 5 | (object.id() & 0x1F)) & 0xFF;
            buffer.writeByte(index);
            object.dataType().type().write(buffer, object.getValue());
        }
    }
}
