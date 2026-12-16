// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.api.data;

public interface Mappings
{
    int getNewId(final int p0);
    
    default int getNewIdOrDefault(final int id, final int def) {
        final int mappedId = this.getNewId(id);
        return (mappedId != -1) ? mappedId : def;
    }
    
    default boolean contains(final int id) {
        return this.getNewId(id) != -1;
    }
    
    void setNewId(final int p0, final int p1);
    
    int size();
    
    int mappedSize();
    
    Mappings inverse();
}
