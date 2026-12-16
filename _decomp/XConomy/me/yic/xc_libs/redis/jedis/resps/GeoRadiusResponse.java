// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xc_libs.redis.jedis.resps;

import java.util.Arrays;
import me.yic.xc_libs.redis.jedis.util.SafeEncoder;
import me.yic.xc_libs.redis.jedis.GeoCoordinate;

public class GeoRadiusResponse
{
    private byte[] member;
    private double distance;
    private GeoCoordinate coordinate;
    private long rawScore;
    
    public GeoRadiusResponse(final byte[] member) {
        this.member = member;
    }
    
    public void setDistance(final double distance) {
        this.distance = distance;
    }
    
    public void setCoordinate(final GeoCoordinate coordinate) {
        this.coordinate = coordinate;
    }
    
    public byte[] getMember() {
        return this.member;
    }
    
    public String getMemberByString() {
        return SafeEncoder.encode(this.member);
    }
    
    public double getDistance() {
        return this.distance;
    }
    
    public GeoCoordinate getCoordinate() {
        return this.coordinate;
    }
    
    public long getRawScore() {
        return this.rawScore;
    }
    
    public void setRawScore(final long rawScore) {
        this.rawScore = rawScore;
    }
    
    @Override
    public boolean equals(final Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof GeoRadiusResponse)) {
            return false;
        }
        final GeoRadiusResponse response = (GeoRadiusResponse)obj;
        return Double.compare(this.distance, response.getDistance()) == 0 && this.rawScore == response.getRawScore() && this.coordinate.equals(response.coordinate) && Arrays.equals(this.member, response.getMember());
    }
}
