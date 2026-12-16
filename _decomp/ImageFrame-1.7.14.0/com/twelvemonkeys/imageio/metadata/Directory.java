// 
// Decompiled by Procyon v0.6.0
// 

package com.twelvemonkeys.imageio.metadata;

public interface Directory extends Iterable<Entry>
{
    Entry getEntryById(final Object p0);
    
    Entry getEntryByFieldName(final String p0);
    
    boolean add(final Entry p0);
    
    boolean remove(final Object p0);
    
    int size();
    
    boolean isReadOnly();
}
