// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api;

public class GeoEntry
{
    private final double longitude;
    private final double latitude;
    private final Object member;
    
    public GeoEntry(final double longitude, final double latitude, final Object member) {
        this.longitude = longitude;
        this.latitude = latitude;
        this.member = member;
    }
    
    public double getLatitude() {
        return this.latitude;
    }
    
    public double getLongitude() {
        return this.longitude;
    }
    
    public Object getMember() {
        return this.member;
    }
}
