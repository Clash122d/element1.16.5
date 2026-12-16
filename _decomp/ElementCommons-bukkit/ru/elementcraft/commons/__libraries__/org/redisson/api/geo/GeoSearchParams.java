// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api.geo;

import ru.elementcraft.commons.__libraries__.org.redisson.api.GeoOrder;
import ru.elementcraft.commons.__libraries__.org.redisson.api.GeoUnit;

public final class GeoSearchParams implements ShapeGeoSearch, OptionalGeoSearch
{
    private Object member;
    private Double longitude;
    private Double latitude;
    private Double width;
    private Double height;
    private Double radius;
    private GeoUnit unit;
    private Integer count;
    private boolean countAny;
    private GeoOrder order;
    
    GeoSearchParams(final Object member) {
        this.member = member;
    }
    
    GeoSearchParams(final double longitude, final double latitude) {
        this.longitude = longitude;
        this.latitude = latitude;
    }
    
    @Override
    public OptionalGeoSearch box(final double width, final double height, final GeoUnit geoUnit) {
        this.width = width;
        this.height = height;
        this.unit = geoUnit;
        return this;
    }
    
    @Override
    public OptionalGeoSearch radius(final double radius, final GeoUnit geoUnit) {
        this.radius = radius;
        this.unit = geoUnit;
        return this;
    }
    
    @Override
    public OptionalGeoSearch count(final int value) {
        this.count = value;
        this.countAny = false;
        return this;
    }
    
    @Override
    public OptionalGeoSearch countAny(final int value) {
        this.count = value;
        this.countAny = true;
        return this;
    }
    
    @Override
    public OptionalGeoSearch order(final GeoOrder value) {
        this.order = value;
        return this;
    }
    
    public Object getMember() {
        return this.member;
    }
    
    public Double getLongitude() {
        return this.longitude;
    }
    
    public Double getLatitude() {
        return this.latitude;
    }
    
    public Double getWidth() {
        return this.width;
    }
    
    public Double getHeight() {
        return this.height;
    }
    
    public Double getRadius() {
        return this.radius;
    }
    
    public GeoUnit getUnit() {
        return this.unit;
    }
    
    public Integer getCount() {
        return this.count;
    }
    
    public boolean isCountAny() {
        return this.countAny;
    }
    
    public GeoOrder getOrder() {
        return this.order;
    }
}
