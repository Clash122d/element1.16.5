// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.api.type.types.math;

import com.viaversion.viaversion.api.type.Types;
import io.netty.buffer.ByteBuf;
import com.viaversion.viaversion.api.minecraft.EulerAngle;
import com.viaversion.viaversion.api.type.Type;

public class EulerAngleType extends Type<EulerAngle>
{
    public EulerAngleType() {
        super(EulerAngle.class);
    }
    
    @Override
    public EulerAngle read(final ByteBuf buffer) {
        final float x = Types.FLOAT.readPrimitive(buffer);
        final float y = Types.FLOAT.readPrimitive(buffer);
        final float z = Types.FLOAT.readPrimitive(buffer);
        return new EulerAngle(x, y, z);
    }
    
    @Override
    public void write(final ByteBuf buffer, final EulerAngle object) {
        Types.FLOAT.writePrimitive(buffer, object.x());
        Types.FLOAT.writePrimitive(buffer, object.y());
        Types.FLOAT.writePrimitive(buffer, object.z());
    }
}
