// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.jnbt;

import com.sk89q.worldedit.util.nbt.BinaryTag;
import com.sk89q.worldedit.util.nbt.DoubleBinaryTag;
import com.fastasyncworldedit.core.jnbt.NumberTag;

@Deprecated
public final class DoubleTag extends NumberTag
{
    private final DoubleBinaryTag innerTag;
    
    public DoubleTag(final double value) {
        this.innerTag = DoubleBinaryTag.of(value);
    }
    
    public DoubleTag(final DoubleBinaryTag adventureTag) {
        this.innerTag = adventureTag;
    }
    
    @Override
    public DoubleBinaryTag asBinaryTag() {
        return this.innerTag;
    }
    
    @Override
    public Double getValue() {
        return this.innerTag.value();
    }
    
    @Override
    public int getTypeCode() {
        return 6;
    }
}
