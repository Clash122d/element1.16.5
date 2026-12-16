// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.jnbt;

import com.sk89q.worldedit.util.nbt.BinaryTag;
import com.sk89q.worldedit.util.nbt.ByteArrayBinaryTag;

@Deprecated
public final class ByteArrayTag extends Tag
{
    private final ByteArrayBinaryTag innerTag;
    
    public ByteArrayTag(final byte[] value) {
        this.innerTag = ByteArrayBinaryTag.of(value);
    }
    
    public ByteArrayTag(final ByteArrayBinaryTag adventureTag) {
        this.innerTag = adventureTag;
    }
    
    @Override
    public byte[] getValue() {
        return this.innerTag.value();
    }
    
    @Override
    public ByteArrayBinaryTag asBinaryTag() {
        return this.innerTag;
    }
    
    @Override
    public int getTypeCode() {
        return 7;
    }
}
