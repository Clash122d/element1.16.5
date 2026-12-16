// 
// Decompiled by Procyon v0.6.0
// 

package kotlin;

import kotlin.internal.IntrinsicConstEvaluation;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.ranges.UIntRange;
import kotlin.internal.InlineOnly;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import kotlin.jvm.JvmInline;

@JvmInline
@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { "\u0000l\n\u0002\u0018\u0002\n\u0002\u0010\u000f\n\u0000\n\u0002\u0010\n\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b-\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u0005\n\u0002\b\b\n\u0002\u0010\t\n\u0002\b\u000b\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0087@\u0018\u0000 s2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001sB\u0011\b\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0018\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0087\n¢\u0006\u0004\b\f\u0010\rJ\u0018\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0000H\u0097\n¢\u0006\u0004\b\u000e\u0010\u000fJ\u0018\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0010H\u0087\n¢\u0006\u0004\b\u0011\u0010\u0012J\u0018\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0013H\u0087\n¢\u0006\u0004\b\u0014\u0010\u0015J\u0018\u0010\u0016\u001a\u00020\u00102\u0006\u0010\n\u001a\u00020\u000bH\u0087\n¢\u0006\u0004\b\u0017\u0010\rJ\u0018\u0010\u0016\u001a\u00020\u00102\u0006\u0010\n\u001a\u00020\u0000H\u0087\n¢\u0006\u0004\b\u0018\u0010\u000fJ\u0018\u0010\u0016\u001a\u00020\u00102\u0006\u0010\n\u001a\u00020\u0010H\u0087\n¢\u0006\u0004\b\u0019\u0010\u0012J\u0018\u0010\u0016\u001a\u00020\u00132\u0006\u0010\n\u001a\u00020\u0013H\u0087\n¢\u0006\u0004\b\u001a\u0010\u001bJ\u0018\u0010\u001c\u001a\u00020\u00102\u0006\u0010\n\u001a\u00020\u000bH\u0087\n¢\u0006\u0004\b\u001d\u0010\rJ\u0018\u0010\u001c\u001a\u00020\u00102\u0006\u0010\n\u001a\u00020\u0000H\u0087\n¢\u0006\u0004\b\u001e\u0010\u000fJ\u0018\u0010\u001c\u001a\u00020\u00102\u0006\u0010\n\u001a\u00020\u0010H\u0087\n¢\u0006\u0004\b\u001f\u0010\u0012J\u0018\u0010\u001c\u001a\u00020\u00132\u0006\u0010\n\u001a\u00020\u0013H\u0087\n¢\u0006\u0004\b \u0010\u001bJ\u0018\u0010!\u001a\u00020\u00102\u0006\u0010\n\u001a\u00020\u000bH\u0087\n¢\u0006\u0004\b\"\u0010\rJ\u0018\u0010!\u001a\u00020\u00102\u0006\u0010\n\u001a\u00020\u0000H\u0087\n¢\u0006\u0004\b#\u0010\u000fJ\u0018\u0010!\u001a\u00020\u00102\u0006\u0010\n\u001a\u00020\u0010H\u0087\n¢\u0006\u0004\b$\u0010\u0012J\u0018\u0010!\u001a\u00020\u00132\u0006\u0010\n\u001a\u00020\u0013H\u0087\n¢\u0006\u0004\b%\u0010\u001bJ\u0018\u0010&\u001a\u00020\u00102\u0006\u0010\n\u001a\u00020\u000bH\u0087\n¢\u0006\u0004\b'\u0010\rJ\u0018\u0010&\u001a\u00020\u00102\u0006\u0010\n\u001a\u00020\u0000H\u0087\n¢\u0006\u0004\b(\u0010\u000fJ\u0018\u0010&\u001a\u00020\u00102\u0006\u0010\n\u001a\u00020\u0010H\u0087\n¢\u0006\u0004\b)\u0010\u0012J\u0018\u0010&\u001a\u00020\u00132\u0006\u0010\n\u001a\u00020\u0013H\u0087\n¢\u0006\u0004\b*\u0010\u001bJ\u0018\u0010+\u001a\u00020\u00102\u0006\u0010\n\u001a\u00020\u000bH\u0087\n¢\u0006\u0004\b,\u0010\rJ\u0018\u0010+\u001a\u00020\u00102\u0006\u0010\n\u001a\u00020\u0000H\u0087\n¢\u0006\u0004\b-\u0010\u000fJ\u0018\u0010+\u001a\u00020\u00102\u0006\u0010\n\u001a\u00020\u0010H\u0087\n¢\u0006\u0004\b.\u0010\u0012J\u0018\u0010+\u001a\u00020\u00132\u0006\u0010\n\u001a\u00020\u0013H\u0087\n¢\u0006\u0004\b/\u0010\u001bJ\u0018\u00100\u001a\u00020\u00102\u0006\u0010\n\u001a\u00020\u000bH\u0087\b¢\u0006\u0004\b1\u0010\rJ\u0018\u00100\u001a\u00020\u00102\u0006\u0010\n\u001a\u00020\u0000H\u0087\b¢\u0006\u0004\b2\u0010\u000fJ\u0018\u00100\u001a\u00020\u00102\u0006\u0010\n\u001a\u00020\u0010H\u0087\b¢\u0006\u0004\b3\u0010\u0012J\u0018\u00100\u001a\u00020\u00132\u0006\u0010\n\u001a\u00020\u0013H\u0087\b¢\u0006\u0004\b4\u0010\u001bJ\u0018\u00105\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u000bH\u0087\b¢\u0006\u0004\b6\u00107J\u0018\u00105\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\u0000H\u0087\b¢\u0006\u0004\b8\u00109J\u0018\u00105\u001a\u00020\u00102\u0006\u0010\n\u001a\u00020\u0010H\u0087\b¢\u0006\u0004\b:\u0010\u0012J\u0018\u00105\u001a\u00020\u00132\u0006\u0010\n\u001a\u00020\u0013H\u0087\b¢\u0006\u0004\b;\u0010\u001bJ\u0010\u0010<\u001a\u00020\u0000H\u0087\n¢\u0006\u0004\b=\u0010\u0005J\u0010\u0010>\u001a\u00020\u0000H\u0087\n¢\u0006\u0004\b?\u0010\u0005J\u0018\u0010@\u001a\u00020A2\u0006\u0010\n\u001a\u00020\u0000H\u0087\n¢\u0006\u0004\bB\u0010CJ\u0018\u0010D\u001a\u00020A2\u0006\u0010\n\u001a\u00020\u0000H\u0087\n¢\u0006\u0004\bE\u0010CJ\u0018\u0010F\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\u0000H\u0087\f¢\u0006\u0004\bG\u00109J\u0018\u0010H\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\u0000H\u0087\f¢\u0006\u0004\bI\u00109J\u0018\u0010J\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\u0000H\u0087\f¢\u0006\u0004\bK\u00109J\u0010\u0010L\u001a\u00020\u0000H\u0087\b¢\u0006\u0004\bM\u0010\u0005J\u0010\u0010N\u001a\u00020OH\u0087\b¢\u0006\u0004\bP\u0010QJ\u0010\u0010R\u001a\u00020\u0003H\u0087\b¢\u0006\u0004\bS\u0010\u0005J\u0010\u0010T\u001a\u00020\tH\u0087\b¢\u0006\u0004\bU\u0010VJ\u0010\u0010W\u001a\u00020XH\u0087\b¢\u0006\u0004\bY\u0010ZJ\u0010\u0010[\u001a\u00020\u000bH\u0087\b¢\u0006\u0004\b\\\u0010QJ\u0010\u0010]\u001a\u00020\u0000H\u0087\b¢\u0006\u0004\b^\u0010\u0005J\u0010\u0010_\u001a\u00020\u0010H\u0087\b¢\u0006\u0004\b`\u0010VJ\u0010\u0010a\u001a\u00020\u0013H\u0087\b¢\u0006\u0004\bb\u0010ZJ\u0010\u0010c\u001a\u00020dH\u0087\b¢\u0006\u0004\be\u0010fJ\u0010\u0010g\u001a\u00020hH\u0087\b¢\u0006\u0004\bi\u0010jJ\u000f\u0010k\u001a\u00020lH\u0016¢\u0006\u0004\bm\u0010nJ\u0013\u0010o\u001a\u00020p2\b\u0010\n\u001a\u0004\u0018\u00010qH\u00d6\u0003J\t\u0010r\u001a\u00020\tH\u00d6\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0000X\u0081\u0004¢\u0006\b\n\u0000\u0012\u0004\b\u0006\u0010\u0007\u0088\u0001\u0002\u0092\u0001\u00020\u0003¨\u0006t" }, d2 = { "Lkotlin/UShort;", "", "data", "", "constructor-impl", "(S)S", "getData$annotations", "()V", "compareTo", "", "other", "Lkotlin/UByte;", "compareTo-7apg3OU", "(SB)I", "compareTo-xj2QHRw", "(SS)I", "Lkotlin/UInt;", "compareTo-WZ4Q5Ns", "(SI)I", "Lkotlin/ULong;", "compareTo-VKZWuLQ", "(SJ)I", "plus", "plus-7apg3OU", "plus-xj2QHRw", "plus-WZ4Q5Ns", "plus-VKZWuLQ", "(SJ)J", "minus", "minus-7apg3OU", "minus-xj2QHRw", "minus-WZ4Q5Ns", "minus-VKZWuLQ", "times", "times-7apg3OU", "times-xj2QHRw", "times-WZ4Q5Ns", "times-VKZWuLQ", "div", "div-7apg3OU", "div-xj2QHRw", "div-WZ4Q5Ns", "div-VKZWuLQ", "rem", "rem-7apg3OU", "rem-xj2QHRw", "rem-WZ4Q5Ns", "rem-VKZWuLQ", "floorDiv", "floorDiv-7apg3OU", "floorDiv-xj2QHRw", "floorDiv-WZ4Q5Ns", "floorDiv-VKZWuLQ", "mod", "mod-7apg3OU", "(SB)B", "mod-xj2QHRw", "(SS)S", "mod-WZ4Q5Ns", "mod-VKZWuLQ", "inc", "inc-Mh2AYeg", "dec", "dec-Mh2AYeg", "rangeTo", "Lkotlin/ranges/UIntRange;", "rangeTo-xj2QHRw", "(SS)Lkotlin/ranges/UIntRange;", "rangeUntil", "rangeUntil-xj2QHRw", "and", "and-xj2QHRw", "or", "or-xj2QHRw", "xor", "xor-xj2QHRw", "inv", "inv-Mh2AYeg", "toByte", "", "toByte-impl", "(S)B", "toShort", "toShort-impl", "toInt", "toInt-impl", "(S)I", "toLong", "", "toLong-impl", "(S)J", "toUByte", "toUByte-w2LRezQ", "toUShort", "toUShort-Mh2AYeg", "toUInt", "toUInt-pVg5ArA", "toULong", "toULong-s-VKNKU", "toFloat", "", "toFloat-impl", "(S)F", "toDouble", "", "toDouble-impl", "(S)D", "toString", "", "toString-impl", "(S)Ljava/lang/String;", "equals", "", "", "hashCode", "Companion", "kotlin-stdlib" })
@SinceKotlin(version = "1.5")
@WasExperimental(markerClass = { ExperimentalUnsignedTypes.class })
public final class UShort implements Comparable<UShort>
{
    @NotNull
    public static final Companion Companion;
    private final short data = data;
    public static final short MIN_VALUE = 0;
    public static final short MAX_VALUE = -1;
    public static final int SIZE_BYTES = 2;
    public static final int SIZE_BITS = 16;
    
    @InlineOnly
    private static final int compareTo-7apg3OU(final short arg0, final byte other) {
        return Intrinsics.compare(arg0 & 0xFFFF, other & 0xFF);
    }
    
    @InlineOnly
    private static int compareTo-xj2QHRw(final short arg0, final short other) {
        return Intrinsics.compare(arg0 & 0xFFFF, other & 0xFFFF);
    }
    
    @InlineOnly
    private int compareTo-xj2QHRw(final short other) {
        return Intrinsics.compare(this.unbox-impl() & 0xFFFF, other & 0xFFFF);
    }
    
    @InlineOnly
    private static final int compareTo-WZ4Q5Ns(final short arg0, final int other) {
        return Integer.compareUnsigned(UInt.constructor-impl(arg0 & 0xFFFF), other);
    }
    
    @InlineOnly
    private static final int compareTo-VKZWuLQ(final short arg0, final long other) {
        return Long.compareUnsigned(ULong.constructor-impl((long)arg0 & 0xFFFFL), other);
    }
    
    @InlineOnly
    private static final int plus-7apg3OU(final short arg0, final byte other) {
        return UInt.constructor-impl(UInt.constructor-impl(arg0 & 0xFFFF) + UInt.constructor-impl(other & 0xFF));
    }
    
    @InlineOnly
    private static final int plus-xj2QHRw(final short arg0, final short other) {
        return UInt.constructor-impl(UInt.constructor-impl(arg0 & 0xFFFF) + UInt.constructor-impl(other & 0xFFFF));
    }
    
    @InlineOnly
    private static final int plus-WZ4Q5Ns(final short arg0, final int other) {
        return UInt.constructor-impl(UInt.constructor-impl(arg0 & 0xFFFF) + other);
    }
    
    @InlineOnly
    private static final long plus-VKZWuLQ(final short arg0, final long other) {
        return ULong.constructor-impl(ULong.constructor-impl((long)arg0 & 0xFFFFL) + other);
    }
    
    @InlineOnly
    private static final int minus-7apg3OU(final short arg0, final byte other) {
        return UInt.constructor-impl(UInt.constructor-impl(arg0 & 0xFFFF) - UInt.constructor-impl(other & 0xFF));
    }
    
    @InlineOnly
    private static final int minus-xj2QHRw(final short arg0, final short other) {
        return UInt.constructor-impl(UInt.constructor-impl(arg0 & 0xFFFF) - UInt.constructor-impl(other & 0xFFFF));
    }
    
    @InlineOnly
    private static final int minus-WZ4Q5Ns(final short arg0, final int other) {
        return UInt.constructor-impl(UInt.constructor-impl(arg0 & 0xFFFF) - other);
    }
    
    @InlineOnly
    private static final long minus-VKZWuLQ(final short arg0, final long other) {
        return ULong.constructor-impl(ULong.constructor-impl((long)arg0 & 0xFFFFL) - other);
    }
    
    @InlineOnly
    private static final int times-7apg3OU(final short arg0, final byte other) {
        return UInt.constructor-impl(UInt.constructor-impl(arg0 & 0xFFFF) * UInt.constructor-impl(other & 0xFF));
    }
    
    @InlineOnly
    private static final int times-xj2QHRw(final short arg0, final short other) {
        return UInt.constructor-impl(UInt.constructor-impl(arg0 & 0xFFFF) * UInt.constructor-impl(other & 0xFFFF));
    }
    
    @InlineOnly
    private static final int times-WZ4Q5Ns(final short arg0, final int other) {
        return UInt.constructor-impl(UInt.constructor-impl(arg0 & 0xFFFF) * other);
    }
    
    @InlineOnly
    private static final long times-VKZWuLQ(final short arg0, final long other) {
        return ULong.constructor-impl(ULong.constructor-impl((long)arg0 & 0xFFFFL) * other);
    }
    
    @InlineOnly
    private static final int div-7apg3OU(final short arg0, final byte other) {
        return Integer.divideUnsigned(UInt.constructor-impl(arg0 & 0xFFFF), UInt.constructor-impl(other & 0xFF));
    }
    
    @InlineOnly
    private static final int div-xj2QHRw(final short arg0, final short other) {
        return Integer.divideUnsigned(UInt.constructor-impl(arg0 & 0xFFFF), UInt.constructor-impl(other & 0xFFFF));
    }
    
    @InlineOnly
    private static final int div-WZ4Q5Ns(final short arg0, final int other) {
        return Integer.divideUnsigned(UInt.constructor-impl(arg0 & 0xFFFF), other);
    }
    
    @InlineOnly
    private static final long div-VKZWuLQ(final short arg0, final long other) {
        return Long.divideUnsigned(ULong.constructor-impl((long)arg0 & 0xFFFFL), other);
    }
    
    @InlineOnly
    private static final int rem-7apg3OU(final short arg0, final byte other) {
        return Integer.remainderUnsigned(UInt.constructor-impl(arg0 & 0xFFFF), UInt.constructor-impl(other & 0xFF));
    }
    
    @InlineOnly
    private static final int rem-xj2QHRw(final short arg0, final short other) {
        return Integer.remainderUnsigned(UInt.constructor-impl(arg0 & 0xFFFF), UInt.constructor-impl(other & 0xFFFF));
    }
    
    @InlineOnly
    private static final int rem-WZ4Q5Ns(final short arg0, final int other) {
        return Integer.remainderUnsigned(UInt.constructor-impl(arg0 & 0xFFFF), other);
    }
    
    @InlineOnly
    private static final long rem-VKZWuLQ(final short arg0, final long other) {
        return Long.remainderUnsigned(ULong.constructor-impl((long)arg0 & 0xFFFFL), other);
    }
    
    @InlineOnly
    private static final int floorDiv-7apg3OU(final short arg0, final byte other) {
        return Integer.divideUnsigned(UInt.constructor-impl(arg0 & 0xFFFF), UInt.constructor-impl(other & 0xFF));
    }
    
    @InlineOnly
    private static final int floorDiv-xj2QHRw(final short arg0, final short other) {
        return Integer.divideUnsigned(UInt.constructor-impl(arg0 & 0xFFFF), UInt.constructor-impl(other & 0xFFFF));
    }
    
    @InlineOnly
    private static final int floorDiv-WZ4Q5Ns(final short arg0, final int other) {
        return Integer.divideUnsigned(UInt.constructor-impl(arg0 & 0xFFFF), other);
    }
    
    @InlineOnly
    private static final long floorDiv-VKZWuLQ(final short arg0, final long other) {
        return Long.divideUnsigned(ULong.constructor-impl((long)arg0 & 0xFFFFL), other);
    }
    
    @InlineOnly
    private static final byte mod-7apg3OU(final short arg0, final byte other) {
        return UByte.constructor-impl((byte)Integer.remainderUnsigned(UInt.constructor-impl(arg0 & 0xFFFF), UInt.constructor-impl(other & 0xFF)));
    }
    
    @InlineOnly
    private static final short mod-xj2QHRw(final short arg0, final short other) {
        return constructor-impl((short)Integer.remainderUnsigned(UInt.constructor-impl(arg0 & 0xFFFF), UInt.constructor-impl(other & 0xFFFF)));
    }
    
    @InlineOnly
    private static final int mod-WZ4Q5Ns(final short arg0, final int other) {
        return Integer.remainderUnsigned(UInt.constructor-impl(arg0 & 0xFFFF), other);
    }
    
    @InlineOnly
    private static final long mod-VKZWuLQ(final short arg0, final long other) {
        return Long.remainderUnsigned(ULong.constructor-impl((long)arg0 & 0xFFFFL), other);
    }
    
    @InlineOnly
    private static final short inc-Mh2AYeg(final short arg0) {
        return constructor-impl((short)(arg0 + 1));
    }
    
    @InlineOnly
    private static final short dec-Mh2AYeg(final short arg0) {
        return constructor-impl((short)(arg0 - 1));
    }
    
    @InlineOnly
    private static final UIntRange rangeTo-xj2QHRw(final short arg0, final short other) {
        return new UIntRange(UInt.constructor-impl(arg0 & 0xFFFF), UInt.constructor-impl(other & 0xFFFF), null);
    }
    
    @SinceKotlin(version = "1.9")
    @WasExperimental(markerClass = { ExperimentalStdlibApi.class })
    @InlineOnly
    private static final UIntRange rangeUntil-xj2QHRw(final short arg0, final short other) {
        return URangesKt___URangesKt.until-J1ME1BU(UInt.constructor-impl(arg0 & 0xFFFF), UInt.constructor-impl(other & 0xFFFF));
    }
    
    @InlineOnly
    private static final short and-xj2QHRw(final short arg0, final short other) {
        return constructor-impl((short)(arg0 & other));
    }
    
    @InlineOnly
    private static final short or-xj2QHRw(final short arg0, final short other) {
        return constructor-impl((short)(arg0 | other));
    }
    
    @InlineOnly
    private static final short xor-xj2QHRw(final short arg0, final short other) {
        return constructor-impl((short)(arg0 ^ other));
    }
    
    @InlineOnly
    private static final short inv-Mh2AYeg(final short arg0) {
        return constructor-impl((short)~arg0);
    }
    
    @InlineOnly
    private static final byte toByte-impl(final short arg0) {
        return (byte)arg0;
    }
    
    @InlineOnly
    private static final short toShort-impl(final short arg0) {
        return arg0;
    }
    
    @InlineOnly
    private static final int toInt-impl(final short arg0) {
        return arg0 & 0xFFFF;
    }
    
    @InlineOnly
    private static final long toLong-impl(final short arg0) {
        return (long)arg0 & 0xFFFFL;
    }
    
    @InlineOnly
    private static final byte toUByte-w2LRezQ(final short arg0) {
        return UByte.constructor-impl((byte)arg0);
    }
    
    @InlineOnly
    private static final short toUShort-Mh2AYeg(final short arg0) {
        return arg0;
    }
    
    @InlineOnly
    private static final int toUInt-pVg5ArA(final short arg0) {
        return UInt.constructor-impl(arg0 & 0xFFFF);
    }
    
    @InlineOnly
    private static final long toULong-s-VKNKU(final short arg0) {
        return ULong.constructor-impl((long)arg0 & 0xFFFFL);
    }
    
    @InlineOnly
    private static final float toFloat-impl(final short arg0) {
        return (float)UnsignedKt.uintToDouble(arg0 & 0xFFFF);
    }
    
    @InlineOnly
    private static final double toDouble-impl(final short arg0) {
        return UnsignedKt.uintToDouble(arg0 & 0xFFFF);
    }
    
    @NotNull
    public static String toString-impl(final short arg0) {
        return String.valueOf(arg0 & 0xFFFF);
    }
    
    @NotNull
    @Override
    public String toString() {
        return toString-impl(this.data);
    }
    
    public static int hashCode-impl(final short arg0) {
        return Short.hashCode(arg0);
    }
    
    @Override
    public int hashCode() {
        return hashCode-impl(this.data);
    }
    
    public static boolean equals-impl(final short arg0, final Object other) {
        return other instanceof UShort && arg0 == ((UShort)other).unbox-impl();
    }
    
    @Override
    public boolean equals(final Object other) {
        return equals-impl(this.data, other);
    }
    
    @IntrinsicConstEvaluation
    @PublishedApi
    public static short constructor-impl(final short data) {
        return data;
    }
    
    public final /* synthetic */ short unbox-impl() {
        return this.data;
    }
    
    public static final boolean equals-impl0(final short p1, final short p2) {
        return p1 == p2;
    }
    
    static {
        Companion = new Companion(null);
    }
    
    @Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { "\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0010\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0004\n\u0002\u0010\u0006R\u0010\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0004\n\u0002\u0010\u0006R\u000e\u0010\b\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000¨\u0006\u000b" }, d2 = { "Lkotlin/UShort$Companion;", "", "<init>", "()V", "MIN_VALUE", "Lkotlin/UShort;", "S", "MAX_VALUE", "SIZE_BYTES", "", "SIZE_BITS", "kotlin-stdlib" })
    public static final class Companion
    {
        private Companion() {
        }
    }
}
