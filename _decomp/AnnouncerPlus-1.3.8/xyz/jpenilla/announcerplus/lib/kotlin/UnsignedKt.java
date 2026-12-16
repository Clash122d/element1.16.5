// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin;

import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.internal.InlineOnly;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.JvmName;

@Metadata(mv = { 1, 9, 0 }, k = 2, xi = 48, d1 = { "\u00006\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\u001a\u0015\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0001¢\u0006\u0002\u0010\u0004\u001a\u0015\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0002\u001a\u00020\u0003H\u0001¢\u0006\u0002\u0010\u0007\u001a\u0016\u0010\b\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\tH\u0081\b¢\u0006\u0002\u0010\n\u001a\u0016\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u0002\u001a\u00020\tH\u0081\b¢\u0006\u0002\u0010\f\u001a\u0018\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000eH\u0001\u001a\u001f\u0010\u0011\u001a\u00020\u00012\u0006\u0010\u000f\u001a\u00020\u00012\u0006\u0010\u0010\u001a\u00020\u0001H\u0001¢\u0006\u0004\b\u0012\u0010\u0013\u001a\u001f\u0010\u0014\u001a\u00020\u00012\u0006\u0010\u000f\u001a\u00020\u00012\u0006\u0010\u0010\u001a\u00020\u0001H\u0001¢\u0006\u0004\b\u0015\u0010\u0013\u001a\u0010\u0010\u0016\u001a\u00020\u00032\u0006\u0010\u0002\u001a\u00020\u000eH\u0001\u001a\u0011\u0010\u0017\u001a\u00020\t2\u0006\u0010\u0002\u001a\u00020\u000eH\u0081\b\u001a\u0011\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u0002\u001a\u00020\u000eH\u0081\b\u001a\u0011\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u0002\u001a\u00020\u000eH\u0081\b\u001a\u0019\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u0002\u001a\u00020\u000e2\u0006\u0010\u001c\u001a\u00020\u000eH\u0081\b\u001a\u0016\u0010\u001d\u001a\u00020\u00062\u0006\u0010\u0002\u001a\u00020\u000eH\u0081\b¢\u0006\u0002\u0010\u001e\u001a\u0018\u0010\u001f\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00192\u0006\u0010\u0010\u001a\u00020\u0019H\u0001\u001a\u001f\u0010 \u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u0006H\u0001¢\u0006\u0004\b!\u0010\"\u001a\u001f\u0010#\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u0006H\u0001¢\u0006\u0004\b$\u0010\"\u001a\u0010\u0010%\u001a\u00020\u00032\u0006\u0010\u0002\u001a\u00020\u0019H\u0001\u001a\u0011\u0010&\u001a\u00020\t2\u0006\u0010\u0002\u001a\u00020\u0019H\u0081\b\u001a\u0011\u0010'\u001a\u00020\u001b2\u0006\u0010\u0002\u001a\u00020\u0019H\u0081\b\u001a\u0018\u0010'\u001a\u00020\u001b2\u0006\u0010\u0002\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u000eH\u0000¨\u0006(" }, d2 = { "doubleToUInt", "Lxyz/jpenilla/announcerplus/lib/kotlin/UInt;", "value", "", "(D)I", "doubleToULong", "Lxyz/jpenilla/announcerplus/lib/kotlin/ULong;", "(D)J", "floatToUInt", "", "(F)I", "floatToULong", "(F)J", "uintCompare", "", "v1", "v2", "uintDivide", "uintDivide-J1ME1BU", "(II)I", "uintRemainder", "uintRemainder-J1ME1BU", "uintToDouble", "uintToFloat", "uintToLong", "", "uintToString", "", "base", "uintToULong", "(I)J", "ulongCompare", "ulongDivide", "ulongDivide-eb3DHEI", "(JJ)J", "ulongRemainder", "ulongRemainder-eb3DHEI", "ulongToDouble", "ulongToFloat", "ulongToString", "xyz.jpenilla.announcerplus.lib.kotlin-stdlib" })
@JvmName(name = "UnsignedKt")
public final class UnsignedKt
{
    @PublishedApi
    public static final int uintRemainder-J1ME1BU(final int v1, final int v2) {
        return UInt.constructor-impl((int)(((long)v1 & 0xFFFFFFFFL) % ((long)v2 & 0xFFFFFFFFL)));
    }
    
    @PublishedApi
    public static final int uintDivide-J1ME1BU(final int v1, final int v2) {
        return UInt.constructor-impl((int)(((long)v1 & 0xFFFFFFFFL) / ((long)v2 & 0xFFFFFFFFL)));
    }
    
    @PublishedApi
    public static final long ulongDivide-eb3DHEI(final long v1, final long v2) {
        final long dividend = v1;
        final long divisor = v2;
        if (divisor < 0L) {
            return (Long.compareUnsigned(v1, v2) < 0) ? ULong.constructor-impl(0L) : ULong.constructor-impl(1L);
        }
        if (dividend >= 0L) {
            return ULong.constructor-impl(dividend / divisor);
        }
        final long quotient = (dividend >>> 1) / divisor << 1;
        final long rem = dividend - quotient * divisor;
        return ULong.constructor-impl(quotient + (long)((Long.compareUnsigned(ULong.constructor-impl(rem), ULong.constructor-impl(divisor)) >= 0) ? 1 : 0));
    }
    
    @PublishedApi
    public static final long ulongRemainder-eb3DHEI(final long v1, final long v2) {
        final long dividend = v1;
        final long divisor = v2;
        if (divisor < 0L) {
            return (Long.compareUnsigned(v1, v2) < 0) ? v1 : ULong.constructor-impl(v1 - v2);
        }
        if (dividend >= 0L) {
            return ULong.constructor-impl(dividend % divisor);
        }
        final long quotient = (dividend >>> 1) / divisor << 1;
        final long rem = dividend - quotient * divisor;
        return ULong.constructor-impl(rem - ((Long.compareUnsigned(ULong.constructor-impl(rem), ULong.constructor-impl(divisor)) >= 0) ? divisor : 0L));
    }
    
    @PublishedApi
    public static final int uintCompare(final int v1, final int v2) {
        return Intrinsics.compare(v1 ^ Integer.MIN_VALUE, v2 ^ Integer.MIN_VALUE);
    }
    
    @PublishedApi
    public static final int ulongCompare(final long v1, final long v2) {
        return Intrinsics.compare(v1 ^ Long.MIN_VALUE, v2 ^ Long.MIN_VALUE);
    }
    
    @PublishedApi
    @InlineOnly
    private static final long uintToULong(final int value) {
        return ULong.constructor-impl((long)value & 0xFFFFFFFFL);
    }
    
    @PublishedApi
    @InlineOnly
    private static final long uintToLong(final int value) {
        return (long)value & 0xFFFFFFFFL;
    }
    
    @PublishedApi
    @InlineOnly
    private static final float uintToFloat(final int value) {
        return (float)uintToDouble(value);
    }
    
    @PublishedApi
    @InlineOnly
    private static final int floatToUInt(final float value) {
        return doubleToUInt(value);
    }
    
    @PublishedApi
    public static final double uintToDouble(final int value) {
        return (value & Integer.MAX_VALUE) + (value >>> 31 << 30) * (double)2;
    }
    
    @PublishedApi
    public static final int doubleToUInt(final double value) {
        return Double.isNaN(value) ? 0 : ((value <= uintToDouble(0)) ? 0 : ((value >= uintToDouble(-1)) ? -1 : ((value <= 2.147483647E9) ? UInt.constructor-impl((int)value) : UInt.constructor-impl(UInt.constructor-impl((int)(value - Integer.MAX_VALUE)) + UInt.constructor-impl(Integer.MAX_VALUE)))));
    }
    
    @PublishedApi
    @InlineOnly
    private static final float ulongToFloat(final long value) {
        return (float)ulongToDouble(value);
    }
    
    @PublishedApi
    @InlineOnly
    private static final long floatToULong(final float value) {
        return doubleToULong(value);
    }
    
    @PublishedApi
    public static final double ulongToDouble(final long value) {
        return (value >>> 11) * (double)2048 + (value & 0x7FFL);
    }
    
    @PublishedApi
    public static final long doubleToULong(final double value) {
        return Double.isNaN(value) ? 0L : ((value <= ulongToDouble(0L)) ? 0L : ((value >= ulongToDouble(-1L)) ? -1L : ((value < 9.223372036854776E18) ? ULong.constructor-impl((long)value) : ULong.constructor-impl(ULong.constructor-impl((long)(value - 9.223372036854776E18)) + Long.MIN_VALUE))));
    }
    
    @InlineOnly
    private static final String uintToString(final int value) {
        return String.valueOf((long)value & 0xFFFFFFFFL);
    }
    
    @InlineOnly
    private static final String uintToString(final int value, final int base) {
        return ulongToString((long)value & 0xFFFFFFFFL, base);
    }
    
    @InlineOnly
    private static final String ulongToString(final long value) {
        return ulongToString(value, 10);
    }
    
    @NotNull
    public static final String ulongToString(final long value, final int base) {
        if (value >= 0L) {
            final String string = Long.toString(value, CharsKt__CharJVMKt.checkRadix(base));
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            return string;
        }
        long quotient = (value >>> 1) / base << 1;
        long rem = value - quotient * base;
        if (rem >= base) {
            rem -= base;
            ++quotient;
        }
        final StringBuilder sb = new StringBuilder();
        final String string2 = Long.toString(quotient, CharsKt__CharJVMKt.checkRadix(base));
        Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
        final StringBuilder append = sb.append(string2);
        final String string3 = Long.toString(rem, CharsKt__CharJVMKt.checkRadix(base));
        Intrinsics.checkNotNullExpressionValue(string3, "toString(...)");
        return append.append(string3).toString();
    }
}
