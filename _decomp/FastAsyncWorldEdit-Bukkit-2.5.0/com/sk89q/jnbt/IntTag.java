// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.jnbt;

import com.sk89q.worldedit.util.nbt.BinaryTag;
import com.sk89q.worldedit.util.nbt.IntBinaryTag;

@Deprecated
public final class IntTag extends Tag
{
    private final IntBinaryTag innerTag;
    
    public IntTag(final int value) {
        this.innerTag = IntBinaryTag.of(value);
    }
    
    public IntTag(final IntBinaryTag adventureTag) {
        this.innerTag = adventureTag;
    }
    
    @Override
    public IntBinaryTag asBinaryTag() {
        return this.innerTag;
    }
    
    @Override
    public Integer getValue() {
        return this.innerTag.value();
    }
    
    @Override
    public int getTypeCode() {
        return 3;
    }
}
