// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.api.type.types;

import com.viaversion.viaversion.api.type.Types;
import com.google.common.base.Preconditions;
import io.netty.buffer.ByteBuf;
import com.viaversion.viaversion.api.type.Type;

public class BooleanArrayType extends Type<boolean[]>
{
    private final int length;
    
    public BooleanArrayType(final int length) {
        super(boolean[].class);
        this.length = length;
    }
    
    public BooleanArrayType() {
        super(boolean[].class);
        this.length = -1;
    }
    
    @Override
    public void write(final ByteBuf buffer, final boolean[] object) {
        if (this.length != -1) {
            Preconditions.checkArgument(this.length == object.length, (Object)"Length does not match expected length");
        }
        else {
            Types.VAR_INT.writePrimitive(buffer, object.length);
        }
        for (final boolean b : object) {
            buffer.writeBoolean(b);
        }
    }
    
    @Override
    public boolean[] read(final ByteBuf buffer) {
        final int length = (this.length == -1) ? Types.VAR_INT.readPrimitive(buffer) : this.length;
        Preconditions.checkArgument(buffer.isReadable(length), (Object)"Length is fewer than readable bytes");
        final boolean[] array = new boolean[length];
        for (int i = 0; i < length; ++i) {
            array[i] = buffer.readBoolean();
        }
        return array;
    }
}
