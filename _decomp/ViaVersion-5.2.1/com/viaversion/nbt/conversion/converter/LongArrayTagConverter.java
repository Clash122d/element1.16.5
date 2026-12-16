// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.nbt.conversion.converter;

import com.viaversion.nbt.tag.Tag;
import com.viaversion.nbt.tag.LongArrayTag;
import com.viaversion.nbt.conversion.TagConverter;

public class LongArrayTagConverter implements TagConverter<LongArrayTag, long[]>
{
    @Override
    public long[] convert(final LongArrayTag tag) {
        return tag.getValue();
    }
    
    @Override
    public LongArrayTag convert(final long[] value) {
        return new LongArrayTag(value);
    }
}
