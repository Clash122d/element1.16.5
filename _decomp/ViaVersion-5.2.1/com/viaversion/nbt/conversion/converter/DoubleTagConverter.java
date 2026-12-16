// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.nbt.conversion.converter;

import com.viaversion.nbt.tag.Tag;
import com.viaversion.nbt.tag.DoubleTag;
import com.viaversion.nbt.conversion.TagConverter;

public class DoubleTagConverter implements TagConverter<DoubleTag, Double>
{
    @Override
    public Double convert(final DoubleTag tag) {
        return tag.getValue();
    }
    
    @Override
    public DoubleTag convert(final Double value) {
        return new DoubleTag(value);
    }
}
