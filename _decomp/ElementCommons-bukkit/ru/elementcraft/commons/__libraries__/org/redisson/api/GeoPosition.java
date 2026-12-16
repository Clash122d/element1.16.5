// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api;

import java.util.Objects;

public class GeoPosition
{
    private final double longitude;
    private final double latitude;
    
    public GeoPosition(final double longitude, final double latitude) {
        this.longitude = longitude;
        this.latitude = latitude;
    }
    
    public double getLatitude() {
        return this.latitude;
    }
    
    public double getLongitude() {
        return this.longitude;
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final GeoPosition that = (GeoPosition)o;
        return Double.compare(this.longitude, that.longitude) == 0 && Double.compare(this.latitude, that.latitude) == 0;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.longitude, this.latitude);
    }
    
    @Override
    public String toString() {
        return "GeoPosition [longitude=" + this.longitude + ", latitude=" + this.latitude + "]";
    }
}
