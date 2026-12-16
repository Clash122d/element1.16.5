// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.nbt.conversion.converter;

import com.viaversion.nbt.tag.Tag;
import com.viaversion.nbt.tag.IntTag;
import com.viaversion.nbt.conversion.TagConverter;

public class IntTagConverter implements TagConverter<IntTag, Integer>
{
    @Override
    public Integer convert(final IntTag tag) {
        return tag.getValue();
    }
    
    @Override
    public IntTag convert(final Integer value) {
        return new IntTag(value);
    }
}
