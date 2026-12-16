// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api.geo;

import ru.elementcraft.commons.__libraries__.org.redisson.api.GeoOrder;

public interface OptionalGeoSearch extends GeoSearchArgs
{
    OptionalGeoSearch count(final int p0);
    
    OptionalGeoSearch countAny(final int p0);
    
    OptionalGeoSearch order(final GeoOrder p0);
}
