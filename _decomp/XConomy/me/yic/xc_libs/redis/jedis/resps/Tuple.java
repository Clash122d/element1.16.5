// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xc_libs.redis.jedis.resps;

import me.yic.xc_libs.redis.jedis.util.ByteArrayComparator;
import java.util.Objects;
import java.util.Arrays;
import me.yic.xc_libs.redis.jedis.util.SafeEncoder;

public class Tuple implements Comparable<Tuple>
{
    private byte[] element;
    private Double score;
    
    public Tuple(final String element, final Double score) {
        this(SafeEncoder.encode(element), score);
    }
    
    public Tuple(final byte[] element, final Double score) {
        this.element = element;
        this.score = score;
    }
    
    @Override
    public int hashCode() {
        final int prime = 31;
        int result = 1;
        result *= 31;
        if (null != this.element) {
            for (final byte b : this.element) {
                result = 31 * result + b;
            }
        }
        final long temp = Double.doubleToLongBits(this.score);
        result = 31 * result + (int)(temp ^ temp >>> 32);
        return result;
    }
    
    @Override
    public boolean equals(final Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Tuple)) {
            return false;
        }
        final Tuple other = (Tuple)obj;
        return Arrays.equals(this.element, other.element) && Objects.equals(this.score, other.score);
    }
    
    @Override
    public int compareTo(final Tuple other) {
        return compare(this, other);
    }
    
    public static int compare(final Tuple t1, final Tuple t2) {
        final int compScore = Double.compare(t1.score, t2.score);
        if (compScore != 0) {
            return compScore;
        }
        return ByteArrayComparator.compare(t1.element, t2.element);
    }
    
    public String getElement() {
        if (null != this.element) {
            return SafeEncoder.encode(this.element);
        }
        return null;
    }
    
    public byte[] getBinaryElement() {
        return this.element;
    }
    
    public double getScore() {
        return this.score;
    }
    
    @Override
    public String toString() {
        return '[' + SafeEncoder.encode(this.element) + ',' + this.score + ']';
    }
}
