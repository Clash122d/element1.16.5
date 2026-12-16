// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.org.incendo.cloud.type.range;

import org.apiguardian.api.API;

@API(status = API.Status.STABLE)
public interface Range<N extends Number>
{
    N min();
    
    N max();
    
    default ByteRange byteRange(final byte min, final byte max) {
        return ByteRangeImpl.of(min, max);
    }
    
    default DoubleRange doubleRange(final double min, final double max) {
        return DoubleRangeImpl.of(min, max);
    }
    
    default FloatRange floatRange(final float min, final float max) {
        return FloatRangeImpl.of(min, max);
    }
    
    default IntRange intRange(final int min, final int max) {
        return IntRangeImpl.of(min, max);
    }
    
    default LongRange longRange(final long min, final long max) {
        return LongRangeImpl.of(min, max);
    }
    
    default ShortRange shortRange(final short min, final short max) {
        return ShortRangeImpl.of(min, max);
    }
}
