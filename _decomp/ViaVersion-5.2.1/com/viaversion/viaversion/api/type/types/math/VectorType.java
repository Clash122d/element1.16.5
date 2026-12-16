// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.api.type.types.math;

import com.viaversion.viaversion.api.type.Types;
import io.netty.buffer.ByteBuf;
import com.viaversion.viaversion.api.minecraft.Vector;
import com.viaversion.viaversion.api.type.Type;

public class VectorType extends Type<Vector>
{
    public VectorType() {
        super(Vector.class);
    }
    
    @Override
    public Vector read(final ByteBuf buffer) {
        final int x = Types.INT.read(buffer);
        final int y = Types.INT.read(buffer);
        final int z = Types.INT.read(buffer);
        return new Vector(x, y, z);
    }
    
    @Override
    public void write(final ByteBuf buffer, final Vector object) {
        Types.INT.write(buffer, object.blockX());
        Types.INT.write(buffer, object.blockY());
        Types.INT.write(buffer, object.blockZ());
    }
}
