// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.jnbt;

import com.sk89q.worldedit.util.nbt.BinaryTag;
import com.google.common.base.Preconditions;
import com.sk89q.worldedit.util.nbt.IntArrayBinaryTag;

@Deprecated
public final class IntArrayTag extends Tag
{
    private final IntArrayBinaryTag innerTag;
    
    public IntArrayTag(final int[] value) {
        Preconditions.checkNotNull((Object)value);
        this.innerTag = IntArrayBinaryTag.of(value);
    }
    
    public IntArrayTag(final IntArrayBinaryTag adventureTag) {
        this.innerTag = adventureTag;
    }
    
    @Override
    public IntArrayBinaryTag asBinaryTag() {
        return this.innerTag;
    }
    
    @Override
    public int[] getValue() {
        return this.innerTag.value();
    }
    
    @Override
    public int getTypeCode() {
        return 11;
    }
}
