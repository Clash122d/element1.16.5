// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xc_libs.redis.jedis.search.querybuilder;

import java.util.StringJoiner;
import me.yic.xc_libs.redis.jedis.args.GeoUnit;
import me.yic.xc_libs.redis.jedis.GeoCoordinate;

public class Values
{
    private Values() {
        throw new InstantiationError("Must not instantiate this class");
    }
    
    public static Value value(final String s) {
        return new ScalableValue() {
            @Override
            public String toString() {
                return s;
            }
        };
    }
    
    public static GeoValue geo(final GeoCoordinate coord, final double radius, final GeoUnit unit) {
        return new GeoValue(coord.getLongitude(), coord.getLatitude(), radius, unit);
    }
    
    public static RangeValue between(final double from, final double to) {
        return new DoubleRangeValue(from, to);
    }
    
    public static RangeValue between(final int from, final int to) {
        return new LongRangeValue(from, to);
    }
    
    public static RangeValue eq(final double d) {
        return new DoubleRangeValue(d, d);
    }
    
    public static RangeValue eq(final int i) {
        return new LongRangeValue(i, i);
    }
    
    public static RangeValue lt(final double d) {
        return new DoubleRangeValue(Double.NEGATIVE_INFINITY, d).inclusiveMax(false);
    }
    
    public static RangeValue lt(final int d) {
        return new LongRangeValue(Long.MIN_VALUE, d).inclusiveMax(false);
    }
    
    public static RangeValue gt(final double d) {
        return new DoubleRangeValue(d, Double.POSITIVE_INFINITY).inclusiveMin(false);
    }
    
    public static RangeValue gt(final int d) {
        return new LongRangeValue(d, Long.MAX_VALUE).inclusiveMin(false);
    }
    
    public static RangeValue le(final double d) {
        return lt(d).inclusiveMax(true);
    }
    
    public static RangeValue le(final int d) {
        return lt(d).inclusiveMax(true);
    }
    
    public static RangeValue ge(final double d) {
        return gt(d).inclusiveMin(true);
    }
    
    public static RangeValue ge(final int d) {
        return gt(d).inclusiveMin(true);
    }
    
    public static Value tags(final String... tags) {
        if (tags.length == 0) {
            throw new IllegalArgumentException("Must have at least one tag");
        }
        final StringJoiner sj = new StringJoiner(" | ");
        for (final String s : tags) {
            sj.add(s);
        }
        return new Value() {
            @Override
            public String toString() {
                return "{" + sj.toString() + "}";
            }
        };
    }
    
    private abstract static class ScalableValue extends Value
    {
        @Override
        public boolean isCombinable() {
            return true;
        }
    }
}
