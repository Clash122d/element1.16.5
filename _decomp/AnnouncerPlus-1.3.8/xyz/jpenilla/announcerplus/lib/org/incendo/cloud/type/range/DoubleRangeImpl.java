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
@Generated(from = "DoubleRange", generator = "Immutables")
@Immutable
final class DoubleRangeImpl implements DoubleRange
{
    private final double minDouble;
    private final double maxDouble;
    
    private DoubleRangeImpl(final double minDouble, final double maxDouble) {
        this.minDouble = minDouble;
        this.maxDouble = maxDouble;
    }
    
    @Override
    public double minDouble() {
        return this.minDouble;
    }
    
    @Override
    public double maxDouble() {
        return this.maxDouble;
    }
    
    public final DoubleRangeImpl withMinDouble(final double value) {
        if (Double.doubleToLongBits(this.minDouble) == Double.doubleToLongBits(value)) {
            return this;
        }
        return new DoubleRangeImpl(value, this.maxDouble);
    }
    
    public final DoubleRangeImpl withMaxDouble(final double value) {
        if (Double.doubleToLongBits(this.maxDouble) == Double.doubleToLongBits(value)) {
            return this;
        }
        return new DoubleRangeImpl(this.minDouble, value);
    }
    
    @Override
    public boolean equals(@Nullable final Object another) {
        return this == another || (another instanceof DoubleRangeImpl && this.equalTo(0, (DoubleRangeImpl)another));
    }
    
    private boolean equalTo(final int synthetic, final DoubleRangeImpl another) {
        return Double.doubleToLongBits(this.minDouble) == Double.doubleToLongBits(another.minDouble) && Double.doubleToLongBits(this.maxDouble) == Double.doubleToLongBits(another.maxDouble);
    }
    
    @Override
    public int hashCode() {
        int h = 5381;
        h += (h << 5) + Double.hashCode(this.minDouble);
        h += (h << 5) + Double.hashCode(this.maxDouble);
        return h;
    }
    
    @Override
    public String toString() {
        return "DoubleRange{minDouble=" + this.minDouble + ", maxDouble=" + this.maxDouble + "}";
    }
    
    public static DoubleRangeImpl of(final double minDouble, final double maxDouble) {
        return new DoubleRangeImpl(minDouble, maxDouble);
    }
    
    public static DoubleRangeImpl copyOf(final DoubleRange instance) {
        if (instance instanceof DoubleRangeImpl) {
            return (DoubleRangeImpl)instance;
        }
        return of(instance.minDouble(), instance.maxDouble());
    }
}
