// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.jnbt;

import com.sk89q.worldedit.util.nbt.BinaryTagLike;

@Deprecated(forRemoval = true)
public abstract class Tag implements BinaryTagLike
{
    public abstract Object getValue();
    
    @Override
    public String toString() {
        return this.asBinaryTag().toString();
    }
    
    public Object toRaw() {
        return this.getValue();
    }
    
    public abstract int getTypeCode();
}
