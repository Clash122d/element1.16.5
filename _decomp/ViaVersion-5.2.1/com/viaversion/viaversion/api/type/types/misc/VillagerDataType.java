// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.api.type.types.misc;

import com.viaversion.viaversion.api.type.Types;
import io.netty.buffer.ByteBuf;
import com.viaversion.viaversion.api.minecraft.VillagerData;
import com.viaversion.viaversion.api.type.Type;

public class VillagerDataType extends Type<VillagerData>
{
    public VillagerDataType() {
        super(VillagerData.class);
    }
    
    @Override
    public VillagerData read(final ByteBuf buffer) {
        return new VillagerData(Types.VAR_INT.readPrimitive(buffer), Types.VAR_INT.readPrimitive(buffer), Types.VAR_INT.readPrimitive(buffer));
    }
    
    @Override
    public void write(final ByteBuf buffer, final VillagerData object) {
        Types.VAR_INT.writePrimitive(buffer, object.type());
        Types.VAR_INT.writePrimitive(buffer, object.profession());
        Types.VAR_INT.writePrimitive(buffer, object.level());
    }
}
