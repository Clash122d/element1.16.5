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
@Generated(from = "ShortRange", generator = "Immutables")
@Immutable
final class ShortRangeImpl implements ShortRange
{
    private final short minShort;
    private final short maxShort;
    
    private ShortRangeImpl(final short minShort, final short maxShort) {
        this.minShort = minShort;
        this.maxShort = maxShort;
    }
    
    @Override
    public short minShort() {
        return this.minShort;
    }
    
    @Override
    public short maxShort() {
        return this.maxShort;
    }
    
    public final ShortRangeImpl withMinShort(final short value) {
        if (this.minShort == value) {
            return this;
        }
        return new ShortRangeImpl(value, this.maxShort);
    }
    
    public final ShortRangeImpl withMaxShort(final short value) {
        if (this.maxShort == value) {
            return this;
        }
        return new ShortRangeImpl(this.minShort, value);
    }
    
    @Override
    public boolean equals(@Nullable final Object another) {
        return this == another || (another instanceof ShortRangeImpl && this.equalTo(0, (ShortRangeImpl)another));
    }
    
    private boolean equalTo(final int synthetic, final ShortRangeImpl another) {
        return this.minShort == another.minShort && this.maxShort == another.maxShort;
    }
    
    @Override
    public int hashCode() {
        int h = 5381;
        h += (h << 5) + Short.hashCode(this.minShort);
        h += (h << 5) + Short.hashCode(this.maxShort);
        return h;
    }
    
    @Override
    public String toString() {
        return "ShortRange{minShort=" + this.minShort + ", maxShort=" + this.maxShort + "}";
    }
    
    public static ShortRangeImpl of(final short minShort, final short maxShort) {
        return new ShortRangeImpl(minShort, maxShort);
    }
    
    public static ShortRangeImpl copyOf(final ShortRange instance) {
        if (instance instanceof ShortRangeImpl) {
            return (ShortRangeImpl)instance;
        }
        return of(instance.minShort(), instance.maxShort());
    }
}
