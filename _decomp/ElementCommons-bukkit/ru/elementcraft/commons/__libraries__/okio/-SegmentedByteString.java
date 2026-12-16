// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.okio;

import ru.elementcraft.commons.__libraries__.okio.internal.-ByteString;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.JvmName;
import kotlin.Metadata;

@Metadata(mv = { 1, 9, 0 }, k = 2, xi = 48, d1 = { "\u0000N\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\u0005\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\n\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\u001a0\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u00012\u0006\u0010\u000f\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u00012\u0006\u0010\u0011\u001a\u00020\u0001H\u0000\u001a \u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0011\u001a\u00020\u0015H\u0000\u001a\u0019\u0010\u0017\u001a\u00020\u00152\u0006\u0010\f\u001a\u00020\u00012\u0006\u0010\u000f\u001a\u00020\u0015H\u0080\b\u001a\u0019\u0010\u0017\u001a\u00020\u00152\u0006\u0010\f\u001a\u00020\u00152\u0006\u0010\u000f\u001a\u00020\u0001H\u0080\b\u001a\u0010\u0010\u0018\u001a\u00020\u00052\u0006\u0010\u0019\u001a\u00020\u0005H\u0000\u001a\u0015\u0010\u001a\u001a\u00020\u0001*\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u0001H\u0080\f\u001a\u0015\u0010\u001a\u001a\u00020\u0015*\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u0015H\u0080\f\u001a\u0015\u0010\u001a\u001a\u00020\u0015*\u00020\u00012\u0006\u0010\u001c\u001a\u00020\u0015H\u0080\f\u001a\u0015\u0010\u001d\u001a\u00020\u0001*\u00020\u00012\u0006\u0010\u001e\u001a\u00020\u0001H\u0080\f\u001a\u0014\u0010\u0018\u001a\u00020\u0001*\u00020\r2\u0006\u0010\u001f\u001a\u00020\u0001H\u0000\u001a\u0014\u0010\u0018\u001a\u00020\u0001*\u00020 2\u0006\u0010!\u001a\u00020\u0001H\u0000\u001a\f\u0010\"\u001a\u00020\u0001*\u00020\u0001H\u0000\u001a\f\u0010\"\u001a\u00020\u0015*\u00020\u0015H\u0000\u001a\f\u0010\"\u001a\u00020#*\u00020#H\u0000\u001a\u0015\u0010$\u001a\u00020\u0015*\u00020\u00152\u0006\u0010\u001e\u001a\u00020\u0001H\u0080\f\u001a\u0015\u0010%\u001a\u00020\u0001*\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u0001H\u0080\f\u001a\u0015\u0010&\u001a\u00020\u0001*\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u0001H\u0080\f\u001a\f\u0010'\u001a\u00020(*\u00020\u001bH\u0000\u001a\f\u0010'\u001a\u00020(*\u00020\u0001H\u0000\u001a\f\u0010'\u001a\u00020(*\u00020\u0015H\u0000\u001a\u0015\u0010)\u001a\u00020\u001b*\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001bH\u0080\f\"\u0014\u0010\u0000\u001a\u00020\u0001X\u0080D¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u0003\"\u001c\u0010\u0004\u001a\u00020\u00058\u0000X\u0081\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006*" }, d2 = { "DEFAULT__ByteString_size", "", "getDEFAULT__ByteString_size", "()I", "DEFAULT__new_UnsafeCursor", "Lru/elementcraft/commons/__libraries__/okio/Buffer$UnsafeCursor;", "getDEFAULT__new_UnsafeCursor$annotations", "()V", "getDEFAULT__new_UnsafeCursor", "()Lokio/Buffer$UnsafeCursor;", "arrayRangeEquals", "", "a", "", "aOffset", "b", "bOffset", "byteCount", "checkOffsetAndCount", "", "size", "", "offset", "minOf", "resolveDefaultParameter", "unsafeCursor", "and", "", "other", "leftRotate", "bitCount", "sizeParam", "Lru/elementcraft/commons/__libraries__/okio/ByteString;", "position", "reverseBytes", "", "rightRotate", "shl", "shr", "toHexString", "", "xor", "ru.elementcraft.commons.__libraries__.okio" })
@JvmName(name = "-SegmentedByteString")
@SourceDebugExtension({ "SMAP\nUtil.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Util.kt\nokio/-SegmentedByteString\n*L\n1#1,187:1\n68#1:188\n74#1:189\n*S KotlinDebug\n*F\n+ 1 Util.kt\nokio/-SegmentedByteString\n*L\n106#1:188\n107#1:189\n*E\n" })
public final class -SegmentedByteString
{
    @NotNull
    private static final Buffer.UnsafeCursor DEFAULT__new_UnsafeCursor;
    private static final int DEFAULT__ByteString_size;
    
    public static final void checkOffsetAndCount(final long size, final long offset, final long byteCount) {
        if ((offset | byteCount) < 0L || offset > size || size - offset < byteCount) {
            throw new ArrayIndexOutOfBoundsException("size=" + size + " offset=" + offset + " byteCount=" + byteCount);
        }
    }
    
    public static final short reverseBytes(final short $this$reverseBytes) {
        final int i = $this$reverseBytes & 0xFFFF;
        final int reversed = (i & 0xFF00) >>> 8 | (i & 0xFF) << 8;
        return (short)reversed;
    }
    
    public static final int reverseBytes(final int $this$reverseBytes) {
        return ($this$reverseBytes & 0xFF000000) >>> 24 | ($this$reverseBytes & 0xFF0000) >>> 8 | ($this$reverseBytes & 0xFF00) << 8 | ($this$reverseBytes & 0xFF) << 24;
    }
    
    public static final long reverseBytes(final long $this$reverseBytes) {
        return ($this$reverseBytes & 0xFF00000000000000L) >>> 56 | ($this$reverseBytes & 0xFF000000000000L) >>> 40 | ($this$reverseBytes & 0xFF0000000000L) >>> 24 | ($this$reverseBytes & 0xFF00000000L) >>> 8 | ($this$reverseBytes & 0xFF000000L) << 8 | ($this$reverseBytes & 0xFF0000L) << 24 | ($this$reverseBytes & 0xFF00L) << 40 | ($this$reverseBytes & 0xFFL) << 56;
    }
    
    public static final int leftRotate(final int $this$leftRotate, final int bitCount) {
        final int $i$f$leftRotate = 0;
        return $this$leftRotate << bitCount | $this$leftRotate >>> 32 - bitCount;
    }
    
    public static final long rightRotate(final long $this$rightRotate, final int bitCount) {
        final int $i$f$rightRotate = 0;
        return $this$rightRotate >>> bitCount | $this$rightRotate << 64 - bitCount;
    }
    
    public static final int shr(final byte $this$shr, final int other) {
        final int $i$f$shr = 0;
        return $this$shr >> other;
    }
    
    public static final int shl(final byte $this$shl, final int other) {
        final int $i$f$shl = 0;
        return $this$shl << other;
    }
    
    public static final int and(final byte $this$and, final int other) {
        final int $i$f$and = 0;
        return $this$and & other;
    }
    
    public static final long and(final byte $this$and, final long other) {
        final int $i$f$and = 0;
        return (long)$this$and & other;
    }
    
    public static final byte xor(final byte $this$xor, final byte other) {
        final int $i$f$xor = 0;
        return (byte)($this$xor ^ other);
    }
    
    public static final long and(final int $this$and, final long other) {
        final int $i$f$and = 0;
        return (long)$this$and & other;
    }
    
    public static final long minOf(final long a, final int b) {
        final int $i$f$minOf = 0;
        return Math.min(a, b);
    }
    
    public static final long minOf(final int a, final long b) {
        final int $i$f$minOf = 0;
        return Math.min(a, b);
    }
    
    public static final boolean arrayRangeEquals(@NotNull final byte[] a, final int aOffset, @NotNull final byte[] b, final int bOffset, final int byteCount) {
        Intrinsics.checkNotNullParameter(a, "a");
        Intrinsics.checkNotNullParameter(b, "b");
        for (int i = 0; i < byteCount; ++i) {
            if (a[i + aOffset] != b[i + bOffset]) {
                return false;
            }
        }
        return true;
    }
    
    @NotNull
    public static final String toHexString(final byte $this$toHexString) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: newarray        C
        //     3: astore_1        /* result */
        //     4: aload_1         /* result */
        //     5: iconst_0       
        //     6: invokestatic    ru/elementcraft/commons/__libraries__/okio/internal/-ByteString.getHEX_DIGIT_CHARS:()[C
        //     9: iload_0         /* $this$toHexString */
        //    10: istore_2       
        //    11: iconst_4       
        //    12: istore_3        /* other$iv */
        //    13: iconst_0       
        //    14: istore          $i$f$shr
        //    16: iload_2         /* $this$shr$iv */
        //    17: iload_3         /* other$iv */
        //    18: ishr           
        //    19: bipush          15
        //    21: iand           
        //    22: caload         
        //    23: castore        
        //    24: aload_1         /* result */
        //    25: iconst_1       
        //    26: invokestatic    ru/elementcraft/commons/__libraries__/okio/internal/-ByteString.getHEX_DIGIT_CHARS:()[C
        //    29: iload_0         /* $this$toHexString */
        //    30: istore_2       
        //    31: bipush          15
        //    33: istore_3        /* other$iv */
        //    34: iconst_0       
        //    35: istore          $i$f$and
        //    37: iload_2         /* $this$and$iv */
        //    38: iload_3         /* other$iv */
        //    39: iand           
        //    40: caload         
        //    41: castore        
        //    42: aload_1         /* result */
        //    43: invokestatic    kotlin/text/StringsKt.concatToString:([C)Ljava/lang/String;
        //    46: areturn        
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    @NotNull
    public static final String toHexString(final int $this$toHexString) {
        if ($this$toHexString == 0) {
            return "0";
        }
        char[] result;
        int i;
        for (result = new char[] { -ByteString.getHEX_DIGIT_CHARS()[$this$toHexString >> 28 & 0xF], -ByteString.getHEX_DIGIT_CHARS()[$this$toHexString >> 24 & 0xF], -ByteString.getHEX_DIGIT_CHARS()[$this$toHexString >> 20 & 0xF], -ByteString.getHEX_DIGIT_CHARS()[$this$toHexString >> 16 & 0xF], -ByteString.getHEX_DIGIT_CHARS()[$this$toHexString >> 12 & 0xF], -ByteString.getHEX_DIGIT_CHARS()[$this$toHexString >> 8 & 0xF], -ByteString.getHEX_DIGIT_CHARS()[$this$toHexString >> 4 & 0xF], -ByteString.getHEX_DIGIT_CHARS()[$this$toHexString & 0xF] }, i = 0; i < result.length && result[i] == '0'; ++i) {}
        return StringsKt__StringsJVMKt.concatToString(result, i, result.length);
    }
    
    @NotNull
    public static final String toHexString(final long $this$toHexString) {
        if ($this$toHexString == 0L) {
            return "0";
        }
        char[] result;
        int i;
        for (result = new char[] { -ByteString.getHEX_DIGIT_CHARS()[(int)($this$toHexString >> 60 & 0xFL)], -ByteString.getHEX_DIGIT_CHARS()[(int)($this$toHexString >> 56 & 0xFL)], -ByteString.getHEX_DIGIT_CHARS()[(int)($this$toHexString >> 52 & 0xFL)], -ByteString.getHEX_DIGIT_CHARS()[(int)($this$toHexString >> 48 & 0xFL)], -ByteString.getHEX_DIGIT_CHARS()[(int)($this$toHexString >> 44 & 0xFL)], -ByteString.getHEX_DIGIT_CHARS()[(int)($this$toHexString >> 40 & 0xFL)], -ByteString.getHEX_DIGIT_CHARS()[(int)($this$toHexString >> 36 & 0xFL)], -ByteString.getHEX_DIGIT_CHARS()[(int)($this$toHexString >> 32 & 0xFL)], -ByteString.getHEX_DIGIT_CHARS()[(int)($this$toHexString >> 28 & 0xFL)], -ByteString.getHEX_DIGIT_CHARS()[(int)($this$toHexString >> 24 & 0xFL)], -ByteString.getHEX_DIGIT_CHARS()[(int)($this$toHexString >> 20 & 0xFL)], -ByteString.getHEX_DIGIT_CHARS()[(int)($this$toHexString >> 16 & 0xFL)], -ByteString.getHEX_DIGIT_CHARS()[(int)($this$toHexString >> 12 & 0xFL)], -ByteString.getHEX_DIGIT_CHARS()[(int)($this$toHexString >> 8 & 0xFL)], -ByteString.getHEX_DIGIT_CHARS()[(int)($this$toHexString >> 4 & 0xFL)], -ByteString.getHEX_DIGIT_CHARS()[(int)($this$toHexString & 0xFL)] }, i = 0; i < result.length && result[i] == '0'; ++i) {}
        return StringsKt__StringsJVMKt.concatToString(result, i, result.length);
    }
    
    @NotNull
    public static final Buffer.UnsafeCursor getDEFAULT__new_UnsafeCursor() {
        return -SegmentedByteString.DEFAULT__new_UnsafeCursor;
    }
    
    @NotNull
    public static final Buffer.UnsafeCursor resolveDefaultParameter(@NotNull final Buffer.UnsafeCursor unsafeCursor) {
        Intrinsics.checkNotNullParameter(unsafeCursor, "unsafeCursor");
        if (unsafeCursor == -SegmentedByteString.DEFAULT__new_UnsafeCursor) {
            return new Buffer.UnsafeCursor();
        }
        return unsafeCursor;
    }
    
    public static final int getDEFAULT__ByteString_size() {
        return -SegmentedByteString.DEFAULT__ByteString_size;
    }
    
    public static final int resolveDefaultParameter(@NotNull final ByteString $this$resolveDefaultParameter, final int position) {
        Intrinsics.checkNotNullParameter($this$resolveDefaultParameter, "<this>");
        if (position == -SegmentedByteString.DEFAULT__ByteString_size) {
            return $this$resolveDefaultParameter.size();
        }
        return position;
    }
    
    public static final int resolveDefaultParameter(@NotNull final byte[] $this$resolveDefaultParameter, final int sizeParam) {
        Intrinsics.checkNotNullParameter($this$resolveDefaultParameter, "<this>");
        if (sizeParam == -SegmentedByteString.DEFAULT__ByteString_size) {
            return $this$resolveDefaultParameter.length;
        }
        return sizeParam;
    }
    
    static {
        DEFAULT__new_UnsafeCursor = new Buffer.UnsafeCursor();
        DEFAULT__ByteString_size = -1234567890;
    }
}
