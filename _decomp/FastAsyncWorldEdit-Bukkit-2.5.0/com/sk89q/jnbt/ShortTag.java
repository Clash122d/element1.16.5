// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.jnbt;

import com.sk89q.worldedit.util.nbt.BinaryTag;
import com.sk89q.worldedit.util.nbt.ShortBinaryTag;

@Deprecated
public final class ShortTag extends Tag
{
    private final ShortBinaryTag innerTag;
    
    public ShortTag(final short value) {
        this.innerTag = ShortBinaryTag.of(value);
    }
    
    public ShortTag(final ShortBinaryTag adventureTag) {
        this.innerTag = adventureTag;
    }
    
    @Override
    public ShortBinaryTag asBinaryTag() {
        return this.innerTag;
    }
    
    @Override
    public Short getValue() {
        return this.innerTag.value();
    }
    
    @Override
    public int getTypeCode() {
        return 2;
    }
}
