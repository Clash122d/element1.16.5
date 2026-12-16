// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.jnbt;

import com.sk89q.worldedit.util.nbt.BinaryTag;
import com.sk89q.worldedit.util.nbt.EndBinaryTag;

@Deprecated
public final class EndTag extends Tag
{
    @Override
    public Object getValue() {
        return null;
    }
    
    @Override
    public EndBinaryTag asBinaryTag() {
        return EndBinaryTag.get();
    }
    
    @Override
    public int getTypeCode() {
        return 0;
    }
}
