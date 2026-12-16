// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.nbt.conversion.converter;

import com.viaversion.nbt.tag.Tag;
import com.viaversion.nbt.tag.LongTag;
import com.viaversion.nbt.conversion.TagConverter;

public class LongTagConverter implements TagConverter<LongTag, Long>
{
    @Override
    public Long convert(final LongTag tag) {
        return tag.getValue();
    }
    
    @Override
    public LongTag convert(final Long value) {
        return new LongTag(value);
    }
}
