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
@Generated(from = "IntRange", generator = "Immutables")
@Immutable
final class IntRangeImpl implements IntRange
{
    private final int minInt;
    private final int maxInt;
    
    private IntRangeImpl(final int minInt, final int maxInt) {
        this.minInt = minInt;
        this.maxInt = maxInt;
    }
    
    @Override
    public int minInt() {
        return this.minInt;
    }
    
    @Override
    public int maxInt() {
        return this.maxInt;
    }
    
    public final IntRangeImpl withMinInt(final int value) {
        if (this.minInt == value) {
            return this;
        }
        return new IntRangeImpl(value, this.maxInt);
    }
    
    public final IntRangeImpl withMaxInt(final int value) {
        if (this.maxInt == value) {
            return this;
        }
        return new IntRangeImpl(this.minInt, value);
    }
    
    @Override
    public boolean equals(@Nullable final Object another) {
        return this == another || (another instanceof IntRangeImpl && this.equalTo(0, (IntRangeImpl)another));
    }
    
    private boolean equalTo(final int synthetic, final IntRangeImpl another) {
        return this.minInt == another.minInt && this.maxInt == another.maxInt;
    }
    
    @Override
    public int hashCode() {
        int h = 5381;
        h += (h << 5) + this.minInt;
        h += (h << 5) + this.maxInt;
        return h;
    }
    
    @Override
    public String toString() {
        return "IntRange{minInt=" + this.minInt + ", maxInt=" + this.maxInt + "}";
    }
    
    public static IntRangeImpl of(final int minInt, final int maxInt) {
        return new IntRangeImpl(minInt, maxInt);
    }
    
    public static IntRangeImpl copyOf(final IntRange instance) {
        if (instance instanceof IntRangeImpl) {
            return (IntRangeImpl)instance;
        }
        return of(instance.minInt(), instance.maxInt());
    }
}
