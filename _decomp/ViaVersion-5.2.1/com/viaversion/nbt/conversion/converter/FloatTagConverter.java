// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.nbt.conversion.converter;

import com.viaversion.nbt.tag.Tag;
import com.viaversion.nbt.tag.FloatTag;
import com.viaversion.nbt.conversion.TagConverter;

public class FloatTagConverter implements TagConverter<FloatTag, Float>
{
    @Override
    public Float convert(final FloatTag tag) {
        return tag.getValue();
    }
    
    @Override
    public FloatTag convert(final Float value) {
        return new FloatTag(value);
    }
}
