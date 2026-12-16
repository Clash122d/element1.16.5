// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xc_libs.redis.jedis.search.querybuilder;

import java.util.Locale;
import me.yic.xc_libs.redis.jedis.args.GeoUnit;

public class GeoValue extends Value
{
    private final GeoUnit unit;
    private final double lon;
    private final double lat;
    private final double radius;
    
    public GeoValue(final double lon, final double lat, final double radius, final GeoUnit unit) {
        this.lon = lon;
        this.lat = lat;
        this.radius = radius;
        this.unit = unit;
    }
    
    @Override
    public String toString() {
        return "[" + this.lon + " " + this.lat + " " + this.radius + " " + this.unit.name().toLowerCase(Locale.ENGLISH) + "]";
    }
    
    @Override
    public boolean isCombinable() {
        return false;
    }
}
