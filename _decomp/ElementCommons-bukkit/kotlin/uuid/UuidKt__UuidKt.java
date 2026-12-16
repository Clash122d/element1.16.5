// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.uuid;

import kotlin.text.HexExtensionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.Metadata;

@Metadata(mv = { 2, 1, 0 }, k = 5, xi = 49, d1 = { "\u0000,\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\u001a\u0010\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0001\u001a\u0019\u0010\u0004\u001a\u00020\u0005*\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0007H\u0002¢\u0006\u0002\b\b\u001a)\u0010\t\u001a\u00020\n*\u00020\u00052\u0006\u0010\u000b\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0007H\u0002¢\u0006\u0002\b\u000e\u001a\u0019\u0010\u000f\u001a\u00020\n*\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0007H\u0002¢\u0006\u0002\b\u0012\u001a!\u0010\u0013\u001a\u00020\n*\u00020\u00052\u0006\u0010\u000b\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\u0007H\u0002¢\u0006\u0002\b\u0014¨\u0006\u0015" }, d2 = { "uuidFromRandomBytes", "Lkotlin/uuid/Uuid;", "randomBytes", "", "toLong", "", "startIndex", "", "toLong$UuidKt__UuidKt", "formatBytesInto", "", "dst", "dstOffset", "count", "formatBytesInto$UuidKt__UuidKt", "checkHyphenAt", "", "index", "checkHyphenAt$UuidKt__UuidKt", "toByteArray", "toByteArray$UuidKt__UuidKt", "kotlin-stdlib" }, xs = "kotlin/uuid/UuidKt")
@SourceDebugExtension({ "SMAP\nUuid.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Uuid.kt\nkotlin/uuid/UuidKt__UuidKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,452:1\n1#2:453\n*E\n" })
class UuidKt__UuidKt extends UuidKt__UuidJVMKt
{
    @ExperimentalUuidApi
    @NotNull
    public static final Uuid uuidFromRandomBytes(@NotNull final byte[] randomBytes) {
        Intrinsics.checkNotNullParameter(randomBytes, "randomBytes");
        randomBytes[6] &= 0xF;
        randomBytes[6] |= 0x40;
        randomBytes[8] &= 0x3F;
        randomBytes[8] |= (byte)128;
        return Uuid.Companion.fromByteArray(randomBytes);
    }
    
    private static final long toLong$UuidKt__UuidKt(final byte[] $this$toLong, final int startIndex) {
        return ((long)$this$toLong[startIndex + 0] & 0xFFL) << 56 | ((long)$this$toLong[startIndex + 1] & 0xFFL) << 48 | ((long)$this$toLong[startIndex + 2] & 0xFFL) << 40 | ((long)$this$toLong[startIndex + 3] & 0xFFL) << 32 | ((long)$this$toLong[startIndex + 4] & 0xFFL) << 24 | ((long)$this$toLong[startIndex + 5] & 0xFFL) << 16 | ((long)$this$toLong[startIndex + 6] & 0xFFL) << 8 | ((long)$this$toLong[startIndex + 7] & 0xFFL);
    }
    
    private static final void formatBytesInto$UuidKt__UuidKt(final long $this$formatBytesInto, final byte[] dst, final int dstOffset, final int count) {
        long long1 = 0L;
        long1 = $this$formatBytesInto;
        int dstIndex = 0;
        dstIndex = dstOffset + 2 * count;
        for (int i = 0; i < count; ++i) {
            final int it = i;
            final int n = 0;
            final int byte1 = (int)(long1 & 0xFFL);
            final int byteDigits = HexExtensionsKt.getBYTE_TO_LOWER_CASE_HEX_DIGITS()[byte1];
            --dstIndex;
            dst[dstIndex] = (byte)byteDigits;
            --dstIndex;
            dst[dstIndex] = (byte)(byteDigits >> 8);
            long1 >>= 8;
        }
    }
    
    private static final void checkHyphenAt$UuidKt__UuidKt(final String $this$checkHyphenAt, final int index) {
        if ($this$checkHyphenAt.charAt(index) != '-') {
            final int n = 0;
            throw new IllegalArgumentException(("Expected '-' (hyphen) at index " + index + ", but was '" + $this$checkHyphenAt.charAt(index) + '\'').toString());
        }
    }
    
    private static final void toByteArray$UuidKt__UuidKt(final long $this$toByteArray, final byte[] dst, final int dstOffset) {
        for (int index = 0; index < 8; ++index) {
            final int shift = 8 * (7 - index);
            dst[dstOffset + index] = (byte)($this$toByteArray >>> shift);
        }
    }
    
    public UuidKt__UuidKt() {
    }
}
