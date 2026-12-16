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
@Generated(from = "FloatRange", generator = "Immutables")
@Immutable
final class FloatRangeImpl implements FloatRange
{
    private final float minFloat;
    private final float maxFloat;
    
    private FloatRangeImpl(final float minFloat, final float maxFloat) {
        this.minFloat = minFloat;
        this.maxFloat = maxFloat;
    }
    
    @Override
    public float minFloat() {
        return this.minFloat;
    }
    
    @Override
    public float maxFloat() {
        return this.maxFloat;
    }
    
    public final FloatRangeImpl withMinFloat(final float value) {
        if (Float.floatToIntBits(this.minFloat) == Float.floatToIntBits(value)) {
            return this;
        }
        return new FloatRangeImpl(value, this.maxFloat);
    }
    
    public final FloatRangeImpl withMaxFloat(final float value) {
        if (Float.floatToIntBits(this.maxFloat) == Float.floatToIntBits(value)) {
            return this;
        }
        return new FloatRangeImpl(this.minFloat, value);
    }
    
    @Override
    public boolean equals(@Nullable final Object another) {
        return this == another || (another instanceof FloatRangeImpl && this.equalTo(0, (FloatRangeImpl)another));
    }
    
    private boolean equalTo(final int synthetic, final FloatRangeImpl another) {
        return Float.floatToIntBits(this.minFloat) == Float.floatToIntBits(another.minFloat) && Float.floatToIntBits(this.maxFloat) == Float.floatToIntBits(another.maxFloat);
    }
    
    @Override
    public int hashCode() {
        int h = 5381;
        h += (h << 5) + Float.hashCode(this.minFloat);
        h += (h << 5) + Float.hashCode(this.maxFloat);
        return h;
    }
    
    @Override
    public String toString() {
        return "FloatRange{minFloat=" + this.minFloat + ", maxFloat=" + this.maxFloat + "}";
    }
    
    public static FloatRangeImpl of(final float minFloat, final float maxFloat) {
        return new FloatRangeImpl(minFloat, maxFloat);
    }
    
    public static FloatRangeImpl copyOf(final FloatRange instance) {
        if (instance instanceof FloatRangeImpl) {
            return (FloatRangeImpl)instance;
        }
        return of(instance.minFloat(), instance.maxFloat());
    }
}
