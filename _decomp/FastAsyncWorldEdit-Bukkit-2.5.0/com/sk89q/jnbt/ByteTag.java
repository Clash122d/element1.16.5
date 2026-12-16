// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.jnbt;

import com.sk89q.worldedit.util.nbt.BinaryTag;
import com.sk89q.worldedit.util.nbt.ByteBinaryTag;

@Deprecated
public final class ByteTag extends Tag
{
    private final ByteBinaryTag innerTag;
    
    public ByteTag(final byte value) {
        this.innerTag = ByteBinaryTag.of(value);
    }
    
    public ByteTag(final ByteBinaryTag adventureTag) {
        this.innerTag = adventureTag;
    }
    
    @Override
    public Byte getValue() {
        return this.innerTag.value();
    }
    
    @Override
    public ByteBinaryTag asBinaryTag() {
        return this.innerTag;
    }
    
    @Override
    public int getTypeCode() {
        return 1;
    }
}
