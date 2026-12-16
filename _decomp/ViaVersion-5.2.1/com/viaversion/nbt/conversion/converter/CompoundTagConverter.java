// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.nbt.conversion.converter;

import java.util.Iterator;
import com.viaversion.nbt.conversion.ConverterRegistry;
import com.viaversion.nbt.tag.Tag;
import java.util.HashMap;
import java.util.Map;
import com.viaversion.nbt.tag.CompoundTag;
import com.viaversion.nbt.conversion.TagConverter;

public class CompoundTagConverter implements TagConverter<CompoundTag, Map>
{
    @Override
    public Map convert(final CompoundTag tag) {
        final Map<String, Object> ret = new HashMap<String, Object>();
        final Map<String, Tag> tags = tag.getValue();
        for (final Map.Entry<String, Tag> entry : tags.entrySet()) {
            ret.put(entry.getKey(), ConverterRegistry.convertToValue(entry.getValue()));
        }
        return ret;
    }
    
    @Override
    public CompoundTag convert(final Map value) {
        final Map<String, Tag> tags = new HashMap<String, Tag>();
        for (final Object na : value.keySet()) {
            final String n = (String)na;
            tags.put(n, ConverterRegistry.convertToTag(value.get(n)));
        }
        return new CompoundTag(tags);
    }
}
