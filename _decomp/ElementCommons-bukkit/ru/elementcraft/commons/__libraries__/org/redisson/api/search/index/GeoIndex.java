// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api.search.index;

public interface GeoIndex extends FieldIndex
{
    GeoIndex as(final String p0);
    
    GeoIndex sortMode(final SortMode p0);
    
    GeoIndex noIndex();
    
    GeoIndex indexMissing();
}
