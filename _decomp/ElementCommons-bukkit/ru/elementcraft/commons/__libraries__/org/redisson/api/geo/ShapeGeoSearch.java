// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api.geo;

import ru.elementcraft.commons.__libraries__.org.redisson.api.GeoUnit;

public interface ShapeGeoSearch
{
    OptionalGeoSearch box(final double p0, final double p1, final GeoUnit p2);
    
    OptionalGeoSearch radius(final double p0, final GeoUnit p1);
}
