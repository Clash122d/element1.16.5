// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.jnbt;

import com.sk89q.worldedit.util.nbt.BinaryTag;
import com.sk89q.worldedit.util.nbt.FloatBinaryTag;
import com.fastasyncworldedit.core.jnbt.NumberTag;

@Deprecated
public final class FloatTag extends NumberTag
{
    private final FloatBinaryTag innerTag;
    
    public FloatTag(final float value) {
        this.innerTag = FloatBinaryTag.of(value);
    }
    
    public FloatTag(final FloatBinaryTag adventureTag) {
        this.innerTag = adventureTag;
    }
    
    @Override
    public FloatBinaryTag asBinaryTag() {
        return this.innerTag;
    }
    
    @Override
    public Float getValue() {
        return this.innerTag.value();
    }
    
    @Override
    public int getTypeCode() {
        return 5;
    }
}
