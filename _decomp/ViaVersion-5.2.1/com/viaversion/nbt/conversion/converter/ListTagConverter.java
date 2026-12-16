// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.nbt.conversion.converter;

import java.util.Iterator;
import com.viaversion.nbt.conversion.ConverterRegistry;
import com.viaversion.nbt.tag.Tag;
import java.util.ArrayList;
import java.util.List;
import com.viaversion.nbt.tag.ListTag;
import com.viaversion.nbt.conversion.TagConverter;

public class ListTagConverter implements TagConverter<ListTag, List>
{
    @Override
    public List convert(final ListTag tag) {
        final List<Object> ret = new ArrayList<Object>();
        final List<? extends Tag> tags = tag.getValue();
        for (final Tag t : tags) {
            ret.add(ConverterRegistry.convertToValue(t));
        }
        return ret;
    }
    
    @Override
    public ListTag convert(final List value) {
        final List<Tag> tags = new ArrayList<Tag>();
        for (final Object o : value) {
            tags.add(ConverterRegistry.convertToTag(o));
        }
        return new ListTag((List<T>)tags);
    }
}
