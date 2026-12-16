// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.api.type.types.misc;

import com.viaversion.viaversion.api.type.OptionalType;
import com.viaversion.viaversion.api.type.Types;
import io.netty.buffer.ByteBuf;
import com.viaversion.viaversion.api.minecraft.HolderSet;
import com.viaversion.viaversion.api.type.Type;

public class HolderSetType extends Type<HolderSet>
{
    public HolderSetType() {
        super(HolderSet.class);
    }
    
    @Override
    public HolderSet read(final ByteBuf buffer) {
        final int size = Types.VAR_INT.readPrimitive(buffer) - 1;
        if (size == -1) {
            final String tag = Types.STRING.read(buffer);
            return HolderSet.of(tag);
        }
        final int[] values = new int[size];
        for (int i = 0; i < size; ++i) {
            values[i] = Types.VAR_INT.readPrimitive(buffer);
        }
        return HolderSet.of(values);
    }
    
    @Override
    public void write(final ByteBuf buffer, final HolderSet object) {
        if (object.hasTagKey()) {
            Types.VAR_INT.writePrimitive(buffer, 0);
            Types.STRING.write(buffer, object.tagKey());
        }
        else {
            final int[] values = object.ids();
            Types.VAR_INT.writePrimitive(buffer, values.length + 1);
            for (final int value : values) {
                Types.VAR_INT.writePrimitive(buffer, value);
            }
        }
    }
    
    public static final class OptionalHolderSetType extends OptionalType<HolderSet>
    {
        public OptionalHolderSetType() {
            super(Types.HOLDER_SET);
        }
    }
}
