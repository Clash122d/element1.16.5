// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.jnbt;

import com.sk89q.worldedit.util.nbt.BinaryTag;
import com.google.common.base.Preconditions;
import com.sk89q.worldedit.util.nbt.StringBinaryTag;

@Deprecated
public final class StringTag extends Tag
{
    private final StringBinaryTag innerTag;
    
    public StringTag(final String value) {
        Preconditions.checkNotNull((Object)value);
        this.innerTag = StringBinaryTag.of(value);
    }
    
    public StringTag(final StringBinaryTag adventureTag) {
        this.innerTag = adventureTag;
    }
    
    @Override
    public StringBinaryTag asBinaryTag() {
        return this.innerTag;
    }
    
    @Override
    public String getValue() {
        return this.innerTag.value();
    }
    
    @Override
    public int getTypeCode() {
        return 8;
    }
}
