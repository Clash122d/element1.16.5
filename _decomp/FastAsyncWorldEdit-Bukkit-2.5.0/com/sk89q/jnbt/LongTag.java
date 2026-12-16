// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.jnbt;

import com.sk89q.worldedit.util.nbt.BinaryTag;
import com.sk89q.worldedit.util.nbt.LongBinaryTag;

@Deprecated
public final class LongTag extends Tag
{
    private final LongBinaryTag innerTag;
    
    public LongTag(final long value) {
        this.innerTag = LongBinaryTag.of(value);
    }
    
    public LongTag(final LongBinaryTag adventureTag) {
        this.innerTag = adventureTag;
    }
    
    @Override
    public LongBinaryTag asBinaryTag() {
        return this.innerTag;
    }
    
    @Override
    public Long getValue() {
        return this.innerTag.value();
    }
    
    @Override
    public int getTypeCode() {
        return 4;
    }
}
