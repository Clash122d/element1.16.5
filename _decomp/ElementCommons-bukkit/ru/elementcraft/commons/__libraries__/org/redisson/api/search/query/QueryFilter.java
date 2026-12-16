// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api.search.query;

public interface QueryFilter
{
    default NumericFilter numeric(final String fieldName) {
        return new NumericFilterParams(fieldName);
    }
    
    default GeoFilter geo(final String fieldName) {
        return new GeoFilterParams(fieldName);
    }
}
