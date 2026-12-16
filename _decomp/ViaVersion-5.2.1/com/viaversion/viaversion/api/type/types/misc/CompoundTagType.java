// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.api.type.types.misc;

import com.viaversion.viaversion.api.type.Types;
import com.viaversion.viaversion.api.type.OptionalType;
import com.viaversion.nbt.tag.Tag;
import java.io.IOException;
import io.netty.buffer.ByteBuf;
import com.viaversion.nbt.tag.CompoundTag;
import com.viaversion.viaversion.api.type.Type;

public class CompoundTagType extends Type<CompoundTag>
{
    public CompoundTagType() {
        super(CompoundTag.class);
    }
    
    @Override
    public CompoundTag read(final ByteBuf buffer) {
        try {
            return NamedCompoundTagType.read(buffer, false);
        }
        catch (final IOException e) {
            throw new RuntimeException(e);
        }
    }
    
    @Override
    public void write(final ByteBuf buffer, final CompoundTag object) {
        try {
            NamedCompoundTagType.write(buffer, object, null);
        }
        catch (final IOException e) {
            throw new RuntimeException(e);
        }
    }
    
    public static final class OptionalCompoundTagType extends OptionalType<CompoundTag>
    {
        public OptionalCompoundTagType() {
            super(Types.COMPOUND_TAG);
        }
    }
}
