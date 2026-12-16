// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.jnbt;

import com.sk89q.worldedit.util.nbt.BinaryTag;
import com.sk89q.worldedit.util.nbt.CompoundBinaryTag;
import java.util.Map;

@Deprecated
public abstract class LazyCompoundTag extends CompoundTag
{
    public LazyCompoundTag(final Map<String, Tag> value) {
        super(value);
    }
    
    public LazyCompoundTag(final CompoundBinaryTag adventureTag) {
        super(adventureTag);
    }
    
    @Override
    public abstract CompoundBinaryTag asBinaryTag();
}
