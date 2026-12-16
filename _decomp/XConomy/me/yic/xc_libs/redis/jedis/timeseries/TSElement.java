// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xc_libs.redis.jedis.timeseries;

public class TSElement
{
    private final long timestamp;
    private final double value;
    
    public TSElement(final long timestamp, final double value) {
        this.timestamp = timestamp;
        this.value = value;
    }
    
    public long getTimestamp() {
        return this.timestamp;
    }
    
    public double getValue() {
        return this.value;
    }
    
    @Override
    public int hashCode() {
        return 31 * Long.hashCode(this.timestamp) + Long.hashCode(Double.doubleToLongBits(this.value));
    }
    
    @Override
    public boolean equals(final Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof TSElement)) {
            return false;
        }
        final TSElement other = (TSElement)obj;
        return this.timestamp == other.timestamp && this.value == other.value;
    }
    
    @Override
    public String toString() {
        return "(" + this.timestamp + ":" + this.value + ")";
    }
}
