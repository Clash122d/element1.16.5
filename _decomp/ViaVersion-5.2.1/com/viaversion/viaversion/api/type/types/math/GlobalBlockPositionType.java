// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.api.type.types.math;

import com.viaversion.viaversion.api.type.OptionalType;
import com.viaversion.viaversion.api.minecraft.BlockPosition;
import com.viaversion.viaversion.api.type.Types;
import io.netty.buffer.ByteBuf;
import com.viaversion.viaversion.api.minecraft.GlobalBlockPosition;
import com.viaversion.viaversion.api.type.Type;

public class GlobalBlockPositionType extends Type<GlobalBlockPosition>
{
    public GlobalBlockPositionType() {
        super(GlobalBlockPosition.class);
    }
    
    @Override
    public GlobalBlockPosition read(final ByteBuf buffer) {
        final String dimension = Types.STRING.read(buffer);
        return Types.BLOCK_POSITION1_14.read(buffer).withDimension(dimension);
    }
    
    @Override
    public void write(final ByteBuf buffer, final GlobalBlockPosition object) {
        Types.STRING.write(buffer, object.dimension());
        Types.BLOCK_POSITION1_14.write(buffer, object);
    }
    
    public static final class OptionalGlobalPositionType extends OptionalType<GlobalBlockPosition>
    {
        public OptionalGlobalPositionType() {
            super(Types.GLOBAL_POSITION);
        }
    }
}
