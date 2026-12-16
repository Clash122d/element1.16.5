// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.org.incendo.cloud.type.range;

import javax.annotation.Nullable;
import javax.annotation.concurrent.Immutable;
import org.immutables.value.Generated;
import org.apiguardian.api.API;
import javax.annotation.CheckReturnValue;
import javax.annotation.ParametersAreNonnullByDefault;

@ParametersAreNonnullByDefault
@CheckReturnValue
@API(status = API.Status.INTERNAL, consumers = { "xyz.jpenilla.announcerplus.lib.org.incendo.cloud.*" })
@Generated(from = "LongRange", generator = "Immutables")
@Immutable
final class LongRangeImpl implements LongRange
{
    private final long minLong;
    private final long maxLong;
    
    private LongRangeImpl(final long minLong, final long maxLong) {
        this.minLong = minLong;
        this.maxLong = maxLong;
    }
    
    @Override
    public long minLong() {
        return this.minLong;
    }
    
    @Override
    public long maxLong() {
        return this.maxLong;
    }
    
    public final LongRangeImpl withMinLong(final long value) {
        if (this.minLong == value) {
            return this;
        }
        return new LongRangeImpl(value, this.maxLong);
    }
    
    public final LongRangeImpl withMaxLong(final long value) {
        if (this.maxLong == value) {
            return this;
        }
        return new LongRangeImpl(this.minLong, value);
    }
    
    @Override
    public boolean equals(@Nullable final Object another) {
        return this == another || (another instanceof LongRangeImpl && this.equalTo(0, (LongRangeImpl)another));
    }
    
    private boolean equalTo(final int synthetic, final LongRangeImpl another) {
        return this.minLong == another.minLong && this.maxLong == another.maxLong;
    }
    
    @Override
    public int hashCode() {
        int h = 5381;
        h += (h << 5) + Long.hashCode(this.minLong);
        h += (h << 5) + Long.hashCode(this.maxLong);
        return h;
    }
    
    @Override
    public String toString() {
        return "LongRange{minLong=" + this.minLong + ", maxLong=" + this.maxLong + "}";
    }
    
    public static LongRangeImpl of(final long minLong, final long maxLong) {
        return new LongRangeImpl(minLong, maxLong);
    }
    
    public static LongRangeImpl copyOf(final LongRange instance) {
        if (instance instanceof LongRangeImpl) {
            return (LongRangeImpl)instance;
        }
        return of(instance.minLong(), instance.maxLong());
    }
}
