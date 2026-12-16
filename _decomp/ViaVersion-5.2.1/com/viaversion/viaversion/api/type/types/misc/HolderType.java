// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.api.type.types.misc;

import com.viaversion.viaversion.api.type.Types;
import io.netty.buffer.ByteBuf;
import com.viaversion.viaversion.api.minecraft.Holder;
import com.viaversion.viaversion.api.type.Type;

public abstract class HolderType<T> extends Type<Holder<T>>
{
    protected HolderType() {
        super(Holder.class);
    }
    
    @Override
    public Holder<T> read(final ByteBuf buffer) {
        final int id = Types.VAR_INT.readPrimitive(buffer) - 1;
        if (id == -1) {
            return Holder.of(this.readDirect(buffer));
        }
        return Holder.of(id);
    }
    
    @Override
    public void write(final ByteBuf buffer, final Holder<T> object) {
        if (object.hasId()) {
            Types.VAR_INT.writePrimitive(buffer, object.id() + 1);
        }
        else {
            Types.VAR_INT.writePrimitive(buffer, 0);
            this.writeDirect(buffer, object.value());
        }
    }
    
    public abstract T readDirect(final ByteBuf p0);
    
    public abstract void writeDirect(final ByteBuf p0, final T p1);
}
