// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.nbt.conversion;

import com.viaversion.nbt.tag.Tag;

public interface TagConverter<T extends Tag, V>
{
    V convert(final T p0);
    
    T convert(final V p0);
}
