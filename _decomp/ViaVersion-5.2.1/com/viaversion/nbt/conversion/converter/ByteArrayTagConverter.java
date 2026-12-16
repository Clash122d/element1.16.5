// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.nbt.conversion.converter;

import com.viaversion.nbt.tag.Tag;
import com.viaversion.nbt.tag.ByteArrayTag;
import com.viaversion.nbt.conversion.TagConverter;

public class ByteArrayTagConverter implements TagConverter<ByteArrayTag, byte[]>
{
    @Override
    public byte[] convert(final ByteArrayTag tag) {
        return tag.getValue();
    }
    
    @Override
    public ByteArrayTag convert(final byte[] value) {
        return new ByteArrayTag(value);
    }
}
