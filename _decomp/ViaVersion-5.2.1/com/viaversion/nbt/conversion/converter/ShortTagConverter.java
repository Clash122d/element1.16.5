// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.nbt.conversion.converter;

import com.viaversion.nbt.tag.Tag;
import com.viaversion.nbt.tag.ShortTag;
import com.viaversion.nbt.conversion.TagConverter;

public class ShortTagConverter implements TagConverter<ShortTag, Short>
{
    @Override
    public Short convert(final ShortTag tag) {
        return tag.getValue();
    }
    
    @Override
    public ShortTag convert(final Short value) {
        return new ShortTag(value);
    }
}
