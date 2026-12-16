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
@Generated(from = "ByteRange", generator = "Immutables")
@Immutable
final class ByteRangeImpl implements ByteRange
{
    private final byte minByte;
    private final byte maxByte;
    
    private ByteRangeImpl(final byte minByte, final byte maxByte) {
        this.minByte = minByte;
        this.maxByte = maxByte;
    }
    
    @Override
    public byte minByte() {
        return this.minByte;
    }
    
    @Override
    public byte maxByte() {
        return this.maxByte;
    }
    
    public final ByteRangeImpl withMinByte(final byte value) {
        if (this.minByte == value) {
            return this;
        }
        return new ByteRangeImpl(value, this.maxByte);
    }
    
    public final ByteRangeImpl withMaxByte(final byte value) {
        if (this.maxByte == value) {
            return this;
        }
        return new ByteRangeImpl(this.minByte, value);
    }
    
    @Override
    public boolean equals(@Nullable final Object another) {
        return this == another || (another instanceof ByteRangeImpl && this.equalTo(0, (ByteRangeImpl)another));
    }
    
    private boolean equalTo(final int synthetic, final ByteRangeImpl another) {
        return this.minByte == another.minByte && this.maxByte == another.maxByte;
    }
    
    @Override
    public int hashCode() {
        int h = 5381;
        h += (h << 5) + Byte.hashCode(this.minByte);
        h += (h << 5) + Byte.hashCode(this.maxByte);
        return h;
    }
    
    @Override
    public String toString() {
        return "ByteRange{minByte=" + this.minByte + ", maxByte=" + this.maxByte + "}";
    }
    
    public static ByteRangeImpl of(final byte minByte, final byte maxByte) {
        return new ByteRangeImpl(minByte, maxByte);
    }
    
    public static ByteRangeImpl copyOf(final ByteRange instance) {
        if (instance instanceof ByteRangeImpl) {
            return (ByteRangeImpl)instance;
        }
        return of(instance.minByte(), instance.maxByte());
    }
}
