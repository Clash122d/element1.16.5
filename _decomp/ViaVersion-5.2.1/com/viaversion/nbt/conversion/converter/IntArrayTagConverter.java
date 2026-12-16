// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.nbt.conversion.converter;

import com.viaversion.nbt.tag.Tag;
import com.viaversion.nbt.tag.IntArrayTag;
import com.viaversion.nbt.conversion.TagConverter;

public class IntArrayTagConverter implements TagConverter<IntArrayTag, int[]>
{
    @Override
    public int[] convert(final IntArrayTag tag) {
        return tag.getValue();
    }
    
    @Override
    public IntArrayTag convert(final int[] value) {
        return new IntArrayTag(value);
    }
}
