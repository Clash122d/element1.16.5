// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.text;

import xyz.jpenilla.announcerplus.lib.kotlin.ULong;
import xyz.jpenilla.announcerplus.lib.kotlin.UInt;
import xyz.jpenilla.announcerplus.lib.kotlin.UShort;
import xyz.jpenilla.announcerplus.lib.kotlin.UByte;
import xyz.jpenilla.announcerplus.lib.kotlin.UByteArray;
import xyz.jpenilla.announcerplus.lib.kotlin.internal.InlineOnly;
import xyz.jpenilla.announcerplus.lib.kotlin.ExperimentalUnsignedTypes;
import xyz.jpenilla.announcerplus.lib.kotlin.SinceKotlin;
import xyz.jpenilla.announcerplus.lib.kotlin.ExperimentalStdlibApi;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import xyz.jpenilla.announcerplus.lib.kotlin.Metadata;

@Metadata(mv = { 1, 9, 0 }, k = 2, xi = 48, d1 = { "\u0000<\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\f\u001a\u001c\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\b\b\u0002\u0010\u0003\u001a\u00020\u0004H\u0087\b¢\u0006\u0002\u0010\u0005\u001a\u001c\u0010\u0006\u001a\u00020\u0007*\u00020\u00022\b\b\u0002\u0010\u0003\u001a\u00020\u0004H\u0087\b¢\u0006\u0002\u0010\b\u001a\u001c\u0010\t\u001a\u00020\n*\u00020\u00022\b\b\u0002\u0010\u0003\u001a\u00020\u0004H\u0087\b¢\u0006\u0002\u0010\u000b\u001a\u001c\u0010\f\u001a\u00020\r*\u00020\u00022\b\b\u0002\u0010\u0003\u001a\u00020\u0004H\u0087\b¢\u0006\u0002\u0010\u000e\u001a\u001c\u0010\u000f\u001a\u00020\u0010*\u00020\u00022\b\b\u0002\u0010\u0003\u001a\u00020\u0004H\u0087\b¢\u0006\u0002\u0010\u0011\u001a\u001e\u0010\u0012\u001a\u00020\u0002*\u00020\u00012\b\b\u0002\u0010\u0003\u001a\u00020\u0004H\u0087\b¢\u0006\u0004\b\u0013\u0010\u0014\u001a2\u0010\u0012\u001a\u00020\u0002*\u00020\u00072\b\b\u0002\u0010\u0015\u001a\u00020\u00162\b\b\u0002\u0010\u0017\u001a\u00020\u00162\b\b\u0002\u0010\u0003\u001a\u00020\u0004H\u0087\b¢\u0006\u0004\b\u0018\u0010\u0019\u001a\u001e\u0010\u0012\u001a\u00020\u0002*\u00020\u00072\b\b\u0002\u0010\u0003\u001a\u00020\u0004H\u0087\b¢\u0006\u0004\b\u001a\u0010\u001b\u001a\u001e\u0010\u0012\u001a\u00020\u0002*\u00020\n2\b\b\u0002\u0010\u0003\u001a\u00020\u0004H\u0087\b¢\u0006\u0004\b\u001c\u0010\u001d\u001a\u001e\u0010\u0012\u001a\u00020\u0002*\u00020\r2\b\b\u0002\u0010\u0003\u001a\u00020\u0004H\u0087\b¢\u0006\u0004\b\u001e\u0010\u001f\u001a\u001e\u0010\u0012\u001a\u00020\u0002*\u00020\u00102\b\b\u0002\u0010\u0003\u001a\u00020\u0004H\u0087\b¢\u0006\u0004\b \u0010!¨\u0006\"" }, d2 = { "hexToUByte", "Lxyz/jpenilla/announcerplus/lib/kotlin/UByte;", "", "format", "Lxyz/jpenilla/announcerplus/lib/kotlin/text/HexFormat;", "(Ljava/lang/String;Lkotlin/text/HexFormat;)B", "hexToUByteArray", "Lxyz/jpenilla/announcerplus/lib/kotlin/UByteArray;", "(Ljava/lang/String;Lkotlin/text/HexFormat;)[B", "hexToUInt", "Lxyz/jpenilla/announcerplus/lib/kotlin/UInt;", "(Ljava/lang/String;Lkotlin/text/HexFormat;)I", "hexToULong", "Lxyz/jpenilla/announcerplus/lib/kotlin/ULong;", "(Ljava/lang/String;Lkotlin/text/HexFormat;)J", "hexToUShort", "Lxyz/jpenilla/announcerplus/lib/kotlin/UShort;", "(Ljava/lang/String;Lkotlin/text/HexFormat;)S", "toHexString", "toHexString-ZQbaR00", "(BLkotlin/text/HexFormat;)Ljava/lang/String;", "startIndex", "", "endIndex", "toHexString-lZCiFrA", "([BIILkotlin/text/HexFormat;)Ljava/lang/String;", "toHexString-zHuV2wU", "([BLkotlin/text/HexFormat;)Ljava/lang/String;", "toHexString-8M7LxHw", "(ILkotlin/text/HexFormat;)Ljava/lang/String;", "toHexString-8UJCm-I", "(JLkotlin/text/HexFormat;)Ljava/lang/String;", "toHexString-r3ox_E0", "(SLkotlin/text/HexFormat;)Ljava/lang/String;", "xyz.jpenilla.announcerplus.lib.kotlin-stdlib" })
public final class UHexExtensionsKt
{
    @ExperimentalStdlibApi
    @SinceKotlin(version = "1.9")
    @ExperimentalUnsignedTypes
    @InlineOnly
    private static final String toHexString-zHuV2wU(final byte[] $this$toHexString_u2dzHuV2wU, final HexFormat format) {
        Intrinsics.checkNotNullParameter($this$toHexString_u2dzHuV2wU, "$this$toHexString");
        Intrinsics.checkNotNullParameter(format, "format");
        return HexExtensionsKt.toHexString($this$toHexString_u2dzHuV2wU, format);
    }
    
    @ExperimentalStdlibApi
    @SinceKotlin(version = "1.9")
    @ExperimentalUnsignedTypes
    @InlineOnly
    private static final String toHexString-lZCiFrA(final byte[] $this$toHexString_u2dlZCiFrA, final int startIndex, final int endIndex, final HexFormat format) {
        Intrinsics.checkNotNullParameter($this$toHexString_u2dlZCiFrA, "$this$toHexString");
        Intrinsics.checkNotNullParameter(format, "format");
        return HexExtensionsKt.toHexString($this$toHexString_u2dlZCiFrA, startIndex, endIndex, format);
    }
    
    @ExperimentalStdlibApi
    @SinceKotlin(version = "1.9")
    @ExperimentalUnsignedTypes
    @InlineOnly
    private static final byte[] hexToUByteArray(final String $this$hexToUByteArray, final HexFormat format) {
        Intrinsics.checkNotNullParameter($this$hexToUByteArray, "<this>");
        Intrinsics.checkNotNullParameter(format, "format");
        return UByteArray.constructor-impl(HexExtensionsKt.hexToByteArray($this$hexToUByteArray, format));
    }
    
    @ExperimentalStdlibApi
    @SinceKotlin(version = "1.9")
    @InlineOnly
    private static final String toHexString-ZQbaR00(final byte $this$toHexString_u2dZQbaR00, final HexFormat format) {
        Intrinsics.checkNotNullParameter(format, "format");
        return HexExtensionsKt.toHexString($this$toHexString_u2dZQbaR00, format);
    }
    
    @ExperimentalStdlibApi
    @SinceKotlin(version = "1.9")
    @InlineOnly
    private static final byte hexToUByte(final String $this$hexToUByte, final HexFormat format) {
        Intrinsics.checkNotNullParameter($this$hexToUByte, "<this>");
        Intrinsics.checkNotNullParameter(format, "format");
        return UByte.constructor-impl(HexExtensionsKt.hexToByte($this$hexToUByte, format));
    }
    
    @ExperimentalStdlibApi
    @SinceKotlin(version = "1.9")
    @InlineOnly
    private static final String toHexString-r3ox_E0(final short $this$toHexString_u2dr3ox_E0, final HexFormat format) {
        Intrinsics.checkNotNullParameter(format, "format");
        return HexExtensionsKt.toHexString($this$toHexString_u2dr3ox_E0, format);
    }
    
    @ExperimentalStdlibApi
    @SinceKotlin(version = "1.9")
    @InlineOnly
    private static final short hexToUShort(final String $this$hexToUShort, final HexFormat format) {
        Intrinsics.checkNotNullParameter($this$hexToUShort, "<this>");
        Intrinsics.checkNotNullParameter(format, "format");
        return UShort.constructor-impl(HexExtensionsKt.hexToShort($this$hexToUShort, format));
    }
    
    @ExperimentalStdlibApi
    @SinceKotlin(version = "1.9")
    @InlineOnly
    private static final String toHexString-8M7LxHw(final int $this$toHexString_u2d8M7LxHw, final HexFormat format) {
        Intrinsics.checkNotNullParameter(format, "format");
        return HexExtensionsKt.toHexString($this$toHexString_u2d8M7LxHw, format);
    }
    
    @ExperimentalStdlibApi
    @SinceKotlin(version = "1.9")
    @InlineOnly
    private static final int hexToUInt(final String $this$hexToUInt, final HexFormat format) {
        Intrinsics.checkNotNullParameter($this$hexToUInt, "<this>");
        Intrinsics.checkNotNullParameter(format, "format");
        return UInt.constructor-impl(HexExtensionsKt.hexToInt($this$hexToUInt, format));
    }
    
    @ExperimentalStdlibApi
    @SinceKotlin(version = "1.9")
    @InlineOnly
    private static final String toHexString-8UJCm-I(final long $this$toHexString_u2d8UJCm_u2dI, final HexFormat format) {
        Intrinsics.checkNotNullParameter(format, "format");
        return HexExtensionsKt.toHexString($this$toHexString_u2d8UJCm_u2dI, format);
    }
    
    @ExperimentalStdlibApi
    @SinceKotlin(version = "1.9")
    @InlineOnly
    private static final long hexToULong(final String $this$hexToULong, final HexFormat format) {
        Intrinsics.checkNotNullParameter($this$hexToULong, "<this>");
        Intrinsics.checkNotNullParameter(format, "format");
        return ULong.constructor-impl(HexExtensionsKt.hexToLong($this$hexToULong, format));
    }
}
