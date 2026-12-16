// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.nbt.conversion.converter;

import com.viaversion.nbt.tag.Tag;
import com.viaversion.nbt.tag.StringTag;
import com.viaversion.nbt.conversion.TagConverter;

public class StringTagConverter implements TagConverter<StringTag, String>
{
    @Override
    public String convert(final StringTag tag) {
        return tag.getValue();
    }
    
    @Override
    public StringTag convert(final String value) {
        return new StringTag(value);
    }
}
