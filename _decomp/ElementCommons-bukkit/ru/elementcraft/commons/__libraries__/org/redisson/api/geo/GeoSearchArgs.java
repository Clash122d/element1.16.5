// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api.geo;

public interface GeoSearchArgs
{
    default <V> ShapeGeoSearch from(final V member) {
        return new GeoSearchParams(member);
    }
    
    default ShapeGeoSearch from(final double longitude, final double latitude) {
        return new GeoSearchParams(longitude, latitude);
    }
}
