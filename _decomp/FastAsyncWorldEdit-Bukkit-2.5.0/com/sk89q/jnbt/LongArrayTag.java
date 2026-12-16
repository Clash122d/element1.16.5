// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.jnbt;

import com.sk89q.worldedit.util.nbt.BinaryTag;
import com.google.common.base.Preconditions;
import com.sk89q.worldedit.util.nbt.LongArrayBinaryTag;

@Deprecated
public class LongArrayTag extends Tag
{
    private final LongArrayBinaryTag innerTag;
    
    public LongArrayTag(final long[] value) {
        Preconditions.checkNotNull((Object)value);
        this.innerTag = LongArrayBinaryTag.of(value);
    }
    
    public LongArrayTag(final LongArrayBinaryTag adventureTag) {
        this.innerTag = adventureTag;
    }
    
    @Override
    public LongArrayBinaryTag asBinaryTag() {
        return this.innerTag;
    }
    
    @Override
    public long[] getValue() {
        return this.innerTag.value();
    }
    
    @Override
    public int getTypeCode() {
        return 12;
    }
}
