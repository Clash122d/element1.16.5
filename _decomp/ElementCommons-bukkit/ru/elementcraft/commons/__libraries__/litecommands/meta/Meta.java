// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.litecommands.meta;

import java.util.Map;

public interface Meta
{
     <T> Meta set(final MetaKey<T> p0, final T p1);
    
     <T> T get(final MetaKey<T> p0);
    
    Map<MetaKey<?>, Object> getMeta();
    
    Meta apply(final Meta p0);
}
