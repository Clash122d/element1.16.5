// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api.search.query;

import ru.elementcraft.commons.__libraries__.org.redisson.api.GeoUnit;

public final class GeoFilterParams implements GeoFilter, GeoFilterRadius, QueryFilter
{
    private String fieldName;
    private double longitude;
    private double latitude;
    private double radius;
    private GeoUnit unit;
    
    GeoFilterParams(final String fieldName) {
        this.fieldName = fieldName;
    }
    
    @Override
    public GeoFilterRadius from(final double longitude, final double latitude) {
        this.longitude = longitude;
        this.latitude = latitude;
        return this;
    }
    
    @Override
    public QueryFilter radius(final double radius, final GeoUnit geoUnit) {
        this.radius = radius;
        this.unit = geoUnit;
        return this;
    }
    
    public String getFieldName() {
        return this.fieldName;
    }
    
    public double getLongitude() {
        return this.longitude;
    }
    
    public double getLatitude() {
        return this.latitude;
    }
    
    public double getRadius() {
        return this.radius;
    }
    
    public GeoUnit getUnit() {
        return this.unit;
    }
}
