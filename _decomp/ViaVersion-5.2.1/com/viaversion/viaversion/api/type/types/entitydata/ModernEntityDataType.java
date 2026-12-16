// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.api.type.types.entitydata;

import com.viaversion.viaversion.api.minecraft.entitydata.EntityDataType;
import com.viaversion.viaversion.api.type.Types;
import com.viaversion.viaversion.api.minecraft.entitydata.EntityData;
import io.netty.buffer.ByteBuf;

public abstract class ModernEntityDataType extends EntityDataTypeTemplate
{
    private static final int END = 255;
    
    @Override
    public EntityData read(final ByteBuf buffer) {
        final short index = buffer.readUnsignedByte();
        if (index == 255) {
            return null;
        }
        final EntityDataType type = this.getType(Types.VAR_INT.readPrimitive(buffer));
        return new EntityData(index, type, type.type().read(buffer));
    }
    
    protected abstract EntityDataType getType(final int p0);
    
    @Override
    public void write(final ByteBuf buffer, final EntityData object) {
        if (object == null) {
            buffer.writeByte(255);
        }
        else {
            buffer.writeByte(object.id());
            final EntityDataType type = object.dataType();
            Types.VAR_INT.writePrimitive(buffer, type.typeId());
            type.type().write(buffer, object.getValue());
        }
    }
}
