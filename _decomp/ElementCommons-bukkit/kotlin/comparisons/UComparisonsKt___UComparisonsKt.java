// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.comparisons;

import kotlin.UShortArray;
import kotlin.UByteArray;
import kotlin.ULongArray;
import kotlin.UIntArray;
import org.jetbrains.annotations.NotNull;
import kotlin.internal.InlineOnly;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ExperimentalUnsignedTypes;
import kotlin.WasExperimental;
import kotlin.SinceKotlin;
import kotlin.Metadata;

@Metadata(mv = { 2, 1, 0 }, k = 5, xi = 49, d1 = { "\u0000B\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\u001a\u001f\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u001f\u0010\u0000\u001a\u00020\u00062\u0006\u0010\u0002\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u0007\u0010\b\u001a\u001f\u0010\u0000\u001a\u00020\t2\u0006\u0010\u0002\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\tH\u0007¢\u0006\u0004\b\n\u0010\u000b\u001a\u001f\u0010\u0000\u001a\u00020\f2\u0006\u0010\u0002\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\fH\u0007¢\u0006\u0004\b\r\u0010\u000e\u001a(\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00012\u0006\u0010\u000f\u001a\u00020\u0001H\u0087\b¢\u0006\u0004\b\u0010\u0010\u0011\u001a(\u0010\u0000\u001a\u00020\u00062\u0006\u0010\u0002\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u0006H\u0087\b¢\u0006\u0004\b\u0012\u0010\u0013\u001a(\u0010\u0000\u001a\u00020\t2\u0006\u0010\u0002\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\tH\u0087\b¢\u0006\u0004\b\u0014\u0010\u0015\u001a(\u0010\u0000\u001a\u00020\f2\u0006\u0010\u0002\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\fH\u0087\b¢\u0006\u0004\b\u0016\u0010\u0017\u001a#\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00012\n\u0010\u0018\u001a\u00020\u0019\"\u00020\u0001H\u0007¢\u0006\u0004\b\u001a\u0010\u001b\u001a#\u0010\u0000\u001a\u00020\u00062\u0006\u0010\u0002\u001a\u00020\u00062\n\u0010\u0018\u001a\u00020\u001c\"\u00020\u0006H\u0007¢\u0006\u0004\b\u001d\u0010\u001e\u001a#\u0010\u0000\u001a\u00020\t2\u0006\u0010\u0002\u001a\u00020\t2\n\u0010\u0018\u001a\u00020\u001f\"\u00020\tH\u0007¢\u0006\u0004\b \u0010!\u001a#\u0010\u0000\u001a\u00020\f2\u0006\u0010\u0002\u001a\u00020\f2\n\u0010\u0018\u001a\u00020\"\"\u00020\fH\u0007¢\u0006\u0004\b#\u0010$\u001a\u001f\u0010%\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0001H\u0007¢\u0006\u0004\b&\u0010\u0005\u001a\u001f\u0010%\u001a\u00020\u00062\u0006\u0010\u0002\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0006H\u0007¢\u0006\u0004\b'\u0010\b\u001a\u001f\u0010%\u001a\u00020\t2\u0006\u0010\u0002\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\tH\u0007¢\u0006\u0004\b(\u0010\u000b\u001a\u001f\u0010%\u001a\u00020\f2\u0006\u0010\u0002\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\fH\u0007¢\u0006\u0004\b)\u0010\u000e\u001a(\u0010%\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00012\u0006\u0010\u000f\u001a\u00020\u0001H\u0087\b¢\u0006\u0004\b*\u0010\u0011\u001a(\u0010%\u001a\u00020\u00062\u0006\u0010\u0002\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u0006H\u0087\b¢\u0006\u0004\b+\u0010\u0013\u001a(\u0010%\u001a\u00020\t2\u0006\u0010\u0002\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\tH\u0087\b¢\u0006\u0004\b,\u0010\u0015\u001a(\u0010%\u001a\u00020\f2\u0006\u0010\u0002\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\fH\u0087\b¢\u0006\u0004\b-\u0010\u0017\u001a#\u0010%\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00012\n\u0010\u0018\u001a\u00020\u0019\"\u00020\u0001H\u0007¢\u0006\u0004\b.\u0010\u001b\u001a#\u0010%\u001a\u00020\u00062\u0006\u0010\u0002\u001a\u00020\u00062\n\u0010\u0018\u001a\u00020\u001c\"\u00020\u0006H\u0007¢\u0006\u0004\b/\u0010\u001e\u001a#\u0010%\u001a\u00020\t2\u0006\u0010\u0002\u001a\u00020\t2\n\u0010\u0018\u001a\u00020\u001f\"\u00020\tH\u0007¢\u0006\u0004\b0\u0010!\u001a#\u0010%\u001a\u00020\f2\u0006\u0010\u0002\u001a\u00020\f2\n\u0010\u0018\u001a\u00020\"\"\u00020\fH\u0007¢\u0006\u0004\b1\u0010$¨\u00062" }, d2 = { "maxOf", "Lkotlin/UInt;", "a", "b", "maxOf-J1ME1BU", "(II)I", "Lkotlin/ULong;", "maxOf-eb3DHEI", "(JJ)J", "Lkotlin/UByte;", "maxOf-Kr8caGY", "(BB)B", "Lkotlin/UShort;", "maxOf-5PvTz6A", "(SS)S", "c", "maxOf-WZ9TVnA", "(III)I", "maxOf-sambcqE", "(JJJ)J", "maxOf-b33U2AM", "(BBB)B", "maxOf-VKSA0NQ", "(SSS)S", "other", "Lkotlin/UIntArray;", "maxOf-Md2H83M", "(I[I)I", "Lkotlin/ULongArray;", "maxOf-R03FKyM", "(J[J)J", "Lkotlin/UByteArray;", "maxOf-Wr6uiD8", "(B[B)B", "Lkotlin/UShortArray;", "maxOf-t1qELG4", "(S[S)S", "minOf", "minOf-J1ME1BU", "minOf-eb3DHEI", "minOf-Kr8caGY", "minOf-5PvTz6A", "minOf-WZ9TVnA", "minOf-sambcqE", "minOf-b33U2AM", "minOf-VKSA0NQ", "minOf-Md2H83M", "minOf-R03FKyM", "minOf-Wr6uiD8", "minOf-t1qELG4", "kotlin-stdlib" }, xs = "kotlin/comparisons/UComparisonsKt")
class UComparisonsKt___UComparisonsKt
{
    @SinceKotlin(version = "1.5")
    @WasExperimental(markerClass = { ExperimentalUnsignedTypes.class })
    public static final int maxOf-J1ME1BU(final int a, final int b) {
        return (Integer.compareUnsigned(a, b) >= 0) ? a : b;
    }
    
    @SinceKotlin(version = "1.5")
    @WasExperimental(markerClass = { ExperimentalUnsignedTypes.class })
    public static final long maxOf-eb3DHEI(final long a, final long b) {
        return (Long.compareUnsigned(a, b) >= 0) ? a : b;
    }
    
    @SinceKotlin(version = "1.5")
    @WasExperimental(markerClass = { ExperimentalUnsignedTypes.class })
    public static final byte maxOf-Kr8caGY(final byte a, final byte b) {
        return (Intrinsics.compare(a & 0xFF, b & 0xFF) >= 0) ? a : b;
    }
    
    @SinceKotlin(version = "1.5")
    @WasExperimental(markerClass = { ExperimentalUnsignedTypes.class })
    public static final short maxOf-5PvTz6A(final short a, final short b) {
        return (Intrinsics.compare(a & 0xFFFF, b & 0xFFFF) >= 0) ? a : b;
    }
    
    @SinceKotlin(version = "1.5")
    @WasExperimental(markerClass = { ExperimentalUnsignedTypes.class })
    @InlineOnly
    private static final int maxOf-WZ9TVnA(final int a, final int b, final int c) {
        return maxOf-J1ME1BU(a, maxOf-J1ME1BU(b, c));
    }
    
    @SinceKotlin(version = "1.5")
    @WasExperimental(markerClass = { ExperimentalUnsignedTypes.class })
    @InlineOnly
    private static final long maxOf-sambcqE(final long a, final long b, final long c) {
        return maxOf-eb3DHEI(a, maxOf-eb3DHEI(b, c));
    }
    
    @SinceKotlin(version = "1.5")
    @WasExperimental(markerClass = { ExperimentalUnsignedTypes.class })
    @InlineOnly
    private static final byte maxOf-b33U2AM(final byte a, final byte b, final byte c) {
        return maxOf-Kr8caGY(a, maxOf-Kr8caGY(b, c));
    }
    
    @SinceKotlin(version = "1.5")
    @WasExperimental(markerClass = { ExperimentalUnsignedTypes.class })
    @InlineOnly
    private static final short maxOf-VKSA0NQ(final short a, final short b, final short c) {
        return maxOf-5PvTz6A(a, maxOf-5PvTz6A(b, c));
    }
    
    @SinceKotlin(version = "1.4")
    @ExperimentalUnsignedTypes
    public static final int maxOf-Md2H83M(final int a, @NotNull final int... other) {
        Intrinsics.checkNotNullParameter(other, "other");
        int max = a;
        for (int i = 0; i < UIntArray.getSize-impl(other); ++i) {
            final int e = UIntArray.get-pVg5ArA(other, i);
            max = maxOf-J1ME1BU(max, e);
        }
        return max;
    }
    
    @SinceKotlin(version = "1.4")
    @ExperimentalUnsignedTypes
    public static final long maxOf-R03FKyM(final long a, @NotNull final long... other) {
        Intrinsics.checkNotNullParameter(other, "other");
        long max = a;
        for (int i = 0; i < ULongArray.getSize-impl(other); ++i) {
            final long e = ULongArray.get-s-VKNKU(other, i);
            max = maxOf-eb3DHEI(max, e);
        }
        return max;
    }
    
    @SinceKotlin(version = "1.4")
    @ExperimentalUnsignedTypes
    public static final byte maxOf-Wr6uiD8(final byte a, @NotNull final byte... other) {
        Intrinsics.checkNotNullParameter(other, "other");
        byte max = a;
        for (int i = 0; i < UByteArray.getSize-impl(other); ++i) {
            final byte e = UByteArray.get-w2LRezQ(other, i);
            max = maxOf-Kr8caGY(max, e);
        }
        return max;
    }
    
    @SinceKotlin(version = "1.4")
    @ExperimentalUnsignedTypes
    public static final short maxOf-t1qELG4(final short a, @NotNull final short... other) {
        Intrinsics.checkNotNullParameter(other, "other");
        short max = a;
        for (int i = 0; i < UShortArray.getSize-impl(other); ++i) {
            final short e = UShortArray.get-Mh2AYeg(other, i);
            max = maxOf-5PvTz6A(max, e);
        }
        return max;
    }
    
    @SinceKotlin(version = "1.5")
    @WasExperimental(markerClass = { ExperimentalUnsignedTypes.class })
    public static final int minOf-J1ME1BU(final int a, final int b) {
        return (Integer.compareUnsigned(a, b) <= 0) ? a : b;
    }
    
    @SinceKotlin(version = "1.5")
    @WasExperimental(markerClass = { ExperimentalUnsignedTypes.class })
    public static final long minOf-eb3DHEI(final long a, final long b) {
        return (Long.compareUnsigned(a, b) <= 0) ? a : b;
    }
    
    @SinceKotlin(version = "1.5")
    @WasExperimental(markerClass = { ExperimentalUnsignedTypes.class })
    public static final byte minOf-Kr8caGY(final byte a, final byte b) {
        return (Intrinsics.compare(a & 0xFF, b & 0xFF) <= 0) ? a : b;
    }
    
    @SinceKotlin(version = "1.5")
    @WasExperimental(markerClass = { ExperimentalUnsignedTypes.class })
    public static final short minOf-5PvTz6A(final short a, final short b) {
        return (Intrinsics.compare(a & 0xFFFF, b & 0xFFFF) <= 0) ? a : b;
    }
    
    @SinceKotlin(version = "1.5")
    @WasExperimental(markerClass = { ExperimentalUnsignedTypes.class })
    @InlineOnly
    private static final int minOf-WZ9TVnA(final int a, final int b, final int c) {
        return minOf-J1ME1BU(a, minOf-J1ME1BU(b, c));
    }
    
    @SinceKotlin(version = "1.5")
    @WasExperimental(markerClass = { ExperimentalUnsignedTypes.class })
    @InlineOnly
    private static final long minOf-sambcqE(final long a, final long b, final long c) {
        return minOf-eb3DHEI(a, minOf-eb3DHEI(b, c));
    }
    
    @SinceKotlin(version = "1.5")
    @WasExperimental(markerClass = { ExperimentalUnsignedTypes.class })
    @InlineOnly
    private static final byte minOf-b33U2AM(final byte a, final byte b, final byte c) {
        return minOf-Kr8caGY(a, minOf-Kr8caGY(b, c));
    }
    
    @SinceKotlin(version = "1.5")
    @WasExperimental(markerClass = { ExperimentalUnsignedTypes.class })
    @InlineOnly
    private static final short minOf-VKSA0NQ(final short a, final short b, final short c) {
        return minOf-5PvTz6A(a, minOf-5PvTz6A(b, c));
    }
    
    @SinceKotlin(version = "1.4")
    @ExperimentalUnsignedTypes
    public static final int minOf-Md2H83M(final int a, @NotNull final int... other) {
        Intrinsics.checkNotNullParameter(other, "other");
        int min = a;
        for (int i = 0; i < UIntArray.getSize-impl(other); ++i) {
            final int e = UIntArray.get-pVg5ArA(other, i);
            min = minOf-J1ME1BU(min, e);
        }
        return min;
    }
    
    @SinceKotlin(version = "1.4")
    @ExperimentalUnsignedTypes
    public static final long minOf-R03FKyM(final long a, @NotNull final long... other) {
        Intrinsics.checkNotNullParameter(other, "other");
        long min = a;
        for (int i = 0; i < ULongArray.getSize-impl(other); ++i) {
            final long e = ULongArray.get-s-VKNKU(other, i);
            min = minOf-eb3DHEI(min, e);
        }
        return min;
    }
    
    @SinceKotlin(version = "1.4")
    @ExperimentalUnsignedTypes
    public static final byte minOf-Wr6uiD8(final byte a, @NotNull final byte... other) {
        Intrinsics.checkNotNullParameter(other, "other");
        byte min = a;
        for (int i = 0; i < UByteArray.getSize-impl(other); ++i) {
            final byte e = UByteArray.get-w2LRezQ(other, i);
            min = minOf-Kr8caGY(min, e);
        }
        return min;
    }
    
    @SinceKotlin(version = "1.4")
    @ExperimentalUnsignedTypes
    public static final short minOf-t1qELG4(final short a, @NotNull final short... other) {
        Intrinsics.checkNotNullParameter(other, "other");
        short min = a;
        for (int i = 0; i < UShortArray.getSize-impl(other); ++i) {
            final short e = UShortArray.get-Mh2AYeg(other, i);
            min = minOf-5PvTz6A(min, e);
        }
        return min;
    }
    
    public UComparisonsKt___UComparisonsKt() {
    }
}
