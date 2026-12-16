// 
// Decompiled by Procyon v0.6.0
// 

package kotlin;

import kotlin.internal.InlineOnly;
import kotlin.jvm.JvmName;

@Metadata(mv = { 2, 1, 0 }, k = 2, xi = 48, d1 = { "\u0000&\n\u0000\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u000b\u001a\u0014\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u0087\b¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0014\u0010\u0005\u001a\u00020\u0001*\u00020\u0002H\u0087\b¢\u0006\u0004\b\u0006\u0010\u0004\u001a\u0014\u0010\u0007\u001a\u00020\u0001*\u00020\u0002H\u0087\b¢\u0006\u0004\b\b\u0010\u0004\u001a\u0014\u0010\t\u001a\u00020\u0002*\u00020\u0002H\u0087\b¢\u0006\u0004\b\n\u0010\u0004\u001a\u0014\u0010\u000b\u001a\u00020\u0002*\u00020\u0002H\u0087\b¢\u0006\u0004\b\f\u0010\u0004\u001a\u001c\u0010\r\u001a\u00020\u0002*\u00020\u00022\u0006\u0010\u000e\u001a\u00020\u0001H\u0087\b¢\u0006\u0004\b\u000f\u0010\u0010\u001a\u001c\u0010\u0011\u001a\u00020\u0002*\u00020\u00022\u0006\u0010\u000e\u001a\u00020\u0001H\u0087\b¢\u0006\u0004\b\u0012\u0010\u0010\u001a\u0014\u0010\u0000\u001a\u00020\u0001*\u00020\u0013H\u0087\b¢\u0006\u0004\b\u0014\u0010\u0015\u001a\u0014\u0010\u0005\u001a\u00020\u0001*\u00020\u0013H\u0087\b¢\u0006\u0004\b\u0016\u0010\u0015\u001a\u0014\u0010\u0007\u001a\u00020\u0001*\u00020\u0013H\u0087\b¢\u0006\u0004\b\u0017\u0010\u0015\u001a\u0014\u0010\t\u001a\u00020\u0013*\u00020\u0013H\u0087\b¢\u0006\u0004\b\u0018\u0010\u0019\u001a\u0014\u0010\u000b\u001a\u00020\u0013*\u00020\u0013H\u0087\b¢\u0006\u0004\b\u001a\u0010\u0019\u001a\u001c\u0010\r\u001a\u00020\u0013*\u00020\u00132\u0006\u0010\u000e\u001a\u00020\u0001H\u0087\b¢\u0006\u0004\b\u001b\u0010\u001c\u001a\u001c\u0010\u0011\u001a\u00020\u0013*\u00020\u00132\u0006\u0010\u000e\u001a\u00020\u0001H\u0087\b¢\u0006\u0004\b\u001d\u0010\u001c\u001a\u0014\u0010\u0000\u001a\u00020\u0001*\u00020\u001eH\u0087\b¢\u0006\u0004\b\u001f\u0010 \u001a\u0014\u0010\u0005\u001a\u00020\u0001*\u00020\u001eH\u0087\b¢\u0006\u0004\b!\u0010 \u001a\u0014\u0010\u0007\u001a\u00020\u0001*\u00020\u001eH\u0087\b¢\u0006\u0004\b\"\u0010 \u001a\u0014\u0010\t\u001a\u00020\u001e*\u00020\u001eH\u0087\b¢\u0006\u0004\b#\u0010$\u001a\u0014\u0010\u000b\u001a\u00020\u001e*\u00020\u001eH\u0087\b¢\u0006\u0004\b%\u0010$\u001a\u001c\u0010\r\u001a\u00020\u001e*\u00020\u001e2\u0006\u0010\u000e\u001a\u00020\u0001H\u0087\b¢\u0006\u0004\b&\u0010'\u001a\u001c\u0010\u0011\u001a\u00020\u001e*\u00020\u001e2\u0006\u0010\u000e\u001a\u00020\u0001H\u0087\b¢\u0006\u0004\b(\u0010'\u001a\u0014\u0010\u0000\u001a\u00020\u0001*\u00020)H\u0087\b¢\u0006\u0004\b*\u0010+\u001a\u0014\u0010\u0005\u001a\u00020\u0001*\u00020)H\u0087\b¢\u0006\u0004\b,\u0010+\u001a\u0014\u0010\u0007\u001a\u00020\u0001*\u00020)H\u0087\b¢\u0006\u0004\b-\u0010+\u001a\u0014\u0010\t\u001a\u00020)*\u00020)H\u0087\b¢\u0006\u0004\b.\u0010/\u001a\u0014\u0010\u000b\u001a\u00020)*\u00020)H\u0087\b¢\u0006\u0004\b0\u0010/\u001a\u001c\u0010\r\u001a\u00020)*\u00020)2\u0006\u0010\u000e\u001a\u00020\u0001H\u0087\b¢\u0006\u0004\b1\u00102\u001a\u001c\u0010\u0011\u001a\u00020)*\u00020)2\u0006\u0010\u000e\u001a\u00020\u0001H\u0087\b¢\u0006\u0004\b3\u00102¨\u00064" }, d2 = { "countOneBits", "", "Lkotlin/UInt;", "countOneBits-WZ4Q5Ns", "(I)I", "countLeadingZeroBits", "countLeadingZeroBits-WZ4Q5Ns", "countTrailingZeroBits", "countTrailingZeroBits-WZ4Q5Ns", "takeHighestOneBit", "takeHighestOneBit-WZ4Q5Ns", "takeLowestOneBit", "takeLowestOneBit-WZ4Q5Ns", "rotateLeft", "bitCount", "rotateLeft-V7xB4Y4", "(II)I", "rotateRight", "rotateRight-V7xB4Y4", "Lkotlin/ULong;", "countOneBits-VKZWuLQ", "(J)I", "countLeadingZeroBits-VKZWuLQ", "countTrailingZeroBits-VKZWuLQ", "takeHighestOneBit-VKZWuLQ", "(J)J", "takeLowestOneBit-VKZWuLQ", "rotateLeft-JSWoG40", "(JI)J", "rotateRight-JSWoG40", "Lkotlin/UByte;", "countOneBits-7apg3OU", "(B)I", "countLeadingZeroBits-7apg3OU", "countTrailingZeroBits-7apg3OU", "takeHighestOneBit-7apg3OU", "(B)B", "takeLowestOneBit-7apg3OU", "rotateLeft-LxnNnR4", "(BI)B", "rotateRight-LxnNnR4", "Lkotlin/UShort;", "countOneBits-xj2QHRw", "(S)I", "countLeadingZeroBits-xj2QHRw", "countTrailingZeroBits-xj2QHRw", "takeHighestOneBit-xj2QHRw", "(S)S", "takeLowestOneBit-xj2QHRw", "rotateLeft-olVBNx4", "(SI)S", "rotateRight-olVBNx4", "kotlin-stdlib" })
@JvmName(name = "UNumbersKt")
public final class UNumbersKt
{
    @SinceKotlin(version = "1.5")
    @WasExperimental(markerClass = { ExperimentalUnsignedTypes.class, ExperimentalStdlibApi.class })
    @InlineOnly
    private static final int countOneBits-WZ4Q5Ns(final int $this$countOneBits_u2dWZ4Q5Ns) {
        return Integer.bitCount($this$countOneBits_u2dWZ4Q5Ns);
    }
    
    @SinceKotlin(version = "1.5")
    @WasExperimental(markerClass = { ExperimentalUnsignedTypes.class, ExperimentalStdlibApi.class })
    @InlineOnly
    private static final int countLeadingZeroBits-WZ4Q5Ns(final int $this$countLeadingZeroBits_u2dWZ4Q5Ns) {
        return Integer.numberOfLeadingZeros($this$countLeadingZeroBits_u2dWZ4Q5Ns);
    }
    
    @SinceKotlin(version = "1.5")
    @WasExperimental(markerClass = { ExperimentalUnsignedTypes.class, ExperimentalStdlibApi.class })
    @InlineOnly
    private static final int countTrailingZeroBits-WZ4Q5Ns(final int $this$countTrailingZeroBits_u2dWZ4Q5Ns) {
        return Integer.numberOfTrailingZeros($this$countTrailingZeroBits_u2dWZ4Q5Ns);
    }
    
    @SinceKotlin(version = "1.5")
    @WasExperimental(markerClass = { ExperimentalUnsignedTypes.class, ExperimentalStdlibApi.class })
    @InlineOnly
    private static final int takeHighestOneBit-WZ4Q5Ns(final int $this$takeHighestOneBit_u2dWZ4Q5Ns) {
        return UInt.constructor-impl(Integer.highestOneBit($this$takeHighestOneBit_u2dWZ4Q5Ns));
    }
    
    @SinceKotlin(version = "1.5")
    @WasExperimental(markerClass = { ExperimentalUnsignedTypes.class, ExperimentalStdlibApi.class })
    @InlineOnly
    private static final int takeLowestOneBit-WZ4Q5Ns(final int $this$takeLowestOneBit_u2dWZ4Q5Ns) {
        return UInt.constructor-impl(Integer.lowestOneBit($this$takeLowestOneBit_u2dWZ4Q5Ns));
    }
    
    @SinceKotlin(version = "1.6")
    @WasExperimental(markerClass = { ExperimentalStdlibApi.class, ExperimentalUnsignedTypes.class })
    @InlineOnly
    private static final int rotateLeft-V7xB4Y4(final int $this$rotateLeft_u2dV7xB4Y4, final int bitCount) {
        return UInt.constructor-impl(Integer.rotateLeft($this$rotateLeft_u2dV7xB4Y4, bitCount));
    }
    
    @SinceKotlin(version = "1.6")
    @WasExperimental(markerClass = { ExperimentalStdlibApi.class, ExperimentalUnsignedTypes.class })
    @InlineOnly
    private static final int rotateRight-V7xB4Y4(final int $this$rotateRight_u2dV7xB4Y4, final int bitCount) {
        return UInt.constructor-impl(Integer.rotateRight($this$rotateRight_u2dV7xB4Y4, bitCount));
    }
    
    @SinceKotlin(version = "1.5")
    @WasExperimental(markerClass = { ExperimentalUnsignedTypes.class, ExperimentalStdlibApi.class })
    @InlineOnly
    private static final int countOneBits-VKZWuLQ(final long $this$countOneBits_u2dVKZWuLQ) {
        return Long.bitCount($this$countOneBits_u2dVKZWuLQ);
    }
    
    @SinceKotlin(version = "1.5")
    @WasExperimental(markerClass = { ExperimentalUnsignedTypes.class, ExperimentalStdlibApi.class })
    @InlineOnly
    private static final int countLeadingZeroBits-VKZWuLQ(final long $this$countLeadingZeroBits_u2dVKZWuLQ) {
        return Long.numberOfLeadingZeros($this$countLeadingZeroBits_u2dVKZWuLQ);
    }
    
    @SinceKotlin(version = "1.5")
    @WasExperimental(markerClass = { ExperimentalUnsignedTypes.class, ExperimentalStdlibApi.class })
    @InlineOnly
    private static final int countTrailingZeroBits-VKZWuLQ(final long $this$countTrailingZeroBits_u2dVKZWuLQ) {
        return Long.numberOfTrailingZeros($this$countTrailingZeroBits_u2dVKZWuLQ);
    }
    
    @SinceKotlin(version = "1.5")
    @WasExperimental(markerClass = { ExperimentalUnsignedTypes.class, ExperimentalStdlibApi.class })
    @InlineOnly
    private static final long takeHighestOneBit-VKZWuLQ(final long $this$takeHighestOneBit_u2dVKZWuLQ) {
        return ULong.constructor-impl(Long.highestOneBit($this$takeHighestOneBit_u2dVKZWuLQ));
    }
    
    @SinceKotlin(version = "1.5")
    @WasExperimental(markerClass = { ExperimentalUnsignedTypes.class, ExperimentalStdlibApi.class })
    @InlineOnly
    private static final long takeLowestOneBit-VKZWuLQ(final long $this$takeLowestOneBit_u2dVKZWuLQ) {
        return ULong.constructor-impl(Long.lowestOneBit($this$takeLowestOneBit_u2dVKZWuLQ));
    }
    
    @SinceKotlin(version = "1.6")
    @WasExperimental(markerClass = { ExperimentalStdlibApi.class, ExperimentalUnsignedTypes.class })
    @InlineOnly
    private static final long rotateLeft-JSWoG40(final long $this$rotateLeft_u2dJSWoG40, final int bitCount) {
        return ULong.constructor-impl(Long.rotateLeft($this$rotateLeft_u2dJSWoG40, bitCount));
    }
    
    @SinceKotlin(version = "1.6")
    @WasExperimental(markerClass = { ExperimentalStdlibApi.class, ExperimentalUnsignedTypes.class })
    @InlineOnly
    private static final long rotateRight-JSWoG40(final long $this$rotateRight_u2dJSWoG40, final int bitCount) {
        return ULong.constructor-impl(Long.rotateRight($this$rotateRight_u2dJSWoG40, bitCount));
    }
    
    @SinceKotlin(version = "1.5")
    @WasExperimental(markerClass = { ExperimentalUnsignedTypes.class, ExperimentalStdlibApi.class })
    @InlineOnly
    private static final int countOneBits-7apg3OU(final byte $this$countOneBits_u2d7apg3OU) {
        return Integer.bitCount(UInt.constructor-impl($this$countOneBits_u2d7apg3OU & 0xFF));
    }
    
    @SinceKotlin(version = "1.5")
    @WasExperimental(markerClass = { ExperimentalUnsignedTypes.class, ExperimentalStdlibApi.class })
    @InlineOnly
    private static final int countLeadingZeroBits-7apg3OU(final byte $this$countLeadingZeroBits_u2d7apg3OU) {
        return Integer.numberOfLeadingZeros($this$countLeadingZeroBits_u2d7apg3OU & 0xFF) - 24;
    }
    
    @SinceKotlin(version = "1.5")
    @WasExperimental(markerClass = { ExperimentalUnsignedTypes.class, ExperimentalStdlibApi.class })
    @InlineOnly
    private static final int countTrailingZeroBits-7apg3OU(final byte $this$countTrailingZeroBits_u2d7apg3OU) {
        return Integer.numberOfTrailingZeros($this$countTrailingZeroBits_u2d7apg3OU | 0x100);
    }
    
    @SinceKotlin(version = "1.5")
    @WasExperimental(markerClass = { ExperimentalUnsignedTypes.class, ExperimentalStdlibApi.class })
    @InlineOnly
    private static final byte takeHighestOneBit-7apg3OU(final byte $this$takeHighestOneBit_u2d7apg3OU) {
        return UByte.constructor-impl((byte)Integer.highestOneBit($this$takeHighestOneBit_u2d7apg3OU & 0xFF));
    }
    
    @SinceKotlin(version = "1.5")
    @WasExperimental(markerClass = { ExperimentalUnsignedTypes.class, ExperimentalStdlibApi.class })
    @InlineOnly
    private static final byte takeLowestOneBit-7apg3OU(final byte $this$takeLowestOneBit_u2d7apg3OU) {
        return UByte.constructor-impl((byte)Integer.lowestOneBit($this$takeLowestOneBit_u2d7apg3OU & 0xFF));
    }
    
    @SinceKotlin(version = "1.6")
    @WasExperimental(markerClass = { ExperimentalStdlibApi.class, ExperimentalUnsignedTypes.class })
    @InlineOnly
    private static final byte rotateLeft-LxnNnR4(final byte $this$rotateLeft_u2dLxnNnR4, final int bitCount) {
        return UByte.constructor-impl(NumbersKt__NumbersKt.rotateLeft($this$rotateLeft_u2dLxnNnR4, bitCount));
    }
    
    @SinceKotlin(version = "1.6")
    @WasExperimental(markerClass = { ExperimentalStdlibApi.class, ExperimentalUnsignedTypes.class })
    @InlineOnly
    private static final byte rotateRight-LxnNnR4(final byte $this$rotateRight_u2dLxnNnR4, final int bitCount) {
        return UByte.constructor-impl(NumbersKt__NumbersKt.rotateRight($this$rotateRight_u2dLxnNnR4, bitCount));
    }
    
    @SinceKotlin(version = "1.5")
    @WasExperimental(markerClass = { ExperimentalUnsignedTypes.class, ExperimentalStdlibApi.class })
    @InlineOnly
    private static final int countOneBits-xj2QHRw(final short $this$countOneBits_u2dxj2QHRw) {
        return Integer.bitCount(UInt.constructor-impl($this$countOneBits_u2dxj2QHRw & 0xFFFF));
    }
    
    @SinceKotlin(version = "1.5")
    @WasExperimental(markerClass = { ExperimentalUnsignedTypes.class, ExperimentalStdlibApi.class })
    @InlineOnly
    private static final int countLeadingZeroBits-xj2QHRw(final short $this$countLeadingZeroBits_u2dxj2QHRw) {
        return Integer.numberOfLeadingZeros($this$countLeadingZeroBits_u2dxj2QHRw & 0xFFFF) - 16;
    }
    
    @SinceKotlin(version = "1.5")
    @WasExperimental(markerClass = { ExperimentalUnsignedTypes.class, ExperimentalStdlibApi.class })
    @InlineOnly
    private static final int countTrailingZeroBits-xj2QHRw(final short $this$countTrailingZeroBits_u2dxj2QHRw) {
        return Integer.numberOfTrailingZeros($this$countTrailingZeroBits_u2dxj2QHRw | 0x10000);
    }
    
    @SinceKotlin(version = "1.5")
    @WasExperimental(markerClass = { ExperimentalUnsignedTypes.class, ExperimentalStdlibApi.class })
    @InlineOnly
    private static final short takeHighestOneBit-xj2QHRw(final short $this$takeHighestOneBit_u2dxj2QHRw) {
        return UShort.constructor-impl((short)Integer.highestOneBit($this$takeHighestOneBit_u2dxj2QHRw & 0xFFFF));
    }
    
    @SinceKotlin(version = "1.5")
    @WasExperimental(markerClass = { ExperimentalUnsignedTypes.class, ExperimentalStdlibApi.class })
    @InlineOnly
    private static final short takeLowestOneBit-xj2QHRw(final short $this$takeLowestOneBit_u2dxj2QHRw) {
        return UShort.constructor-impl((short)Integer.lowestOneBit($this$takeLowestOneBit_u2dxj2QHRw & 0xFFFF));
    }
    
    @SinceKotlin(version = "1.6")
    @WasExperimental(markerClass = { ExperimentalStdlibApi.class, ExperimentalUnsignedTypes.class })
    @InlineOnly
    private static final short rotateLeft-olVBNx4(final short $this$rotateLeft_u2dolVBNx4, final int bitCount) {
        return UShort.constructor-impl(NumbersKt__NumbersKt.rotateLeft($this$rotateLeft_u2dolVBNx4, bitCount));
    }
    
    @SinceKotlin(version = "1.6")
    @WasExperimental(markerClass = { ExperimentalStdlibApi.class, ExperimentalUnsignedTypes.class })
    @InlineOnly
    private static final short rotateRight-olVBNx4(final short $this$rotateRight_u2dolVBNx4, final int bitCount) {
        return UShort.constructor-impl(NumbersKt__NumbersKt.rotateRight($this$rotateRight_u2dolVBNx4, bitCount));
    }
}
