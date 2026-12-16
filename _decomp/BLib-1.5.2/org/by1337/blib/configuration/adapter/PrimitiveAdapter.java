// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.blib.configuration.adapter;

public interface PrimitiveAdapter<T>
{
    default Object serialize(final T obj) {
        return obj;
    }
    
    T deserialize(final Object p0);
}
