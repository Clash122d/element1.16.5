// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xc_libs.redis.jedis;

public class GeoCoordinate
{
    private double longitude;
    private double latitude;
    
    public GeoCoordinate(final double longitude, final double latitude) {
        this.longitude = longitude;
        this.latitude = latitude;
    }
    
    public double getLongitude() {
        return this.longitude;
    }
    
    public double getLatitude() {
        return this.latitude;
    }
    
    @Override
    public boolean equals(final Object o) {
        if (o == null) {
            return false;
        }
        if (o == this) {
            return true;
        }
        if (!(o instanceof GeoCoordinate)) {
            return false;
        }
        final GeoCoordinate that = (GeoCoordinate)o;
        return Double.compare(that.longitude, this.longitude) == 0 && Double.compare(that.latitude, this.latitude) == 0;
    }
    
    @Override
    public int hashCode() {
        long temp = Double.doubleToLongBits(this.longitude);
        int result = (int)(temp ^ temp >>> 32);
        temp = Double.doubleToLongBits(this.latitude);
        result = 31 * result + (int)(temp ^ temp >>> 32);
        return result;
    }
    
    @Override
    public String toString() {
        return "(" + this.longitude + "," + this.latitude + ")";
    }
}
