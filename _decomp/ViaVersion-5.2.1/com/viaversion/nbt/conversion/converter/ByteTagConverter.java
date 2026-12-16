// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.nbt.conversion.converter;

import com.viaversion.nbt.tag.Tag;
import com.viaversion.nbt.tag.ByteTag;
import com.viaversion.nbt.conversion.TagConverter;

public class ByteTagConverter implements TagConverter<ByteTag, Byte>
{
    @Override
    public Byte convert(final ByteTag tag) {
        return tag.getValue();
    }
    
    @Override
    public ByteTag convert(final Byte value) {
        return new ByteTag(value);
    }
}
