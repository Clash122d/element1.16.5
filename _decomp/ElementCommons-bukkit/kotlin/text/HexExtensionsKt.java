// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.text;

import kotlin.KotlinNothingValueException;
import kotlin.ULong;
import kotlin.collections.AbstractList;
import kotlin.SinceKotlin;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ExperimentalStdlibApi;
import org.jetbrains.annotations.NotNull;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.Metadata;

@Metadata(mv = { 2, 1, 0 }, k = 2, xi = 48, d1 = { "\u0000r\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0015\n\u0002\b\u0007\n\u0002\u0010\u0016\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0019\n\u0002\b\u000b\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0010\u0005\n\u0002\b\t\n\u0002\u0010\n\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0010\u0001\n\u0000\u001a\u0016\u0010\r\u001a\u00020\u0001*\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u0010H\u0007\u001a*\u0010\r\u001a\u00020\u0001*\u00020\u000e2\b\b\u0002\u0010\u0011\u001a\u00020\u00122\b\b\u0002\u0010\u0013\u001a\u00020\u00122\b\b\u0002\u0010\u000f\u001a\u00020\u0010H\u0007\u001a,\u0010\u0014\u001a\u00020\u0001*\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0004H\u0003\u001a,\u0010\u0018\u001a\u00020\u0001*\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0004H\u0003\u001a,\u0010\u0019\u001a\u00020\u0001*\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0004H\u0003\u001a,\u0010\u001a\u001a\u00020\u0001*\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0004H\u0003\u001a<\u0010\u001b\u001a\u00020\u0012*\u00020\u000e2\u0006\u0010\u001c\u001a\u00020\u00122\u0006\u0010\u001d\u001a\u00020\u00012\u0006\u0010\u001e\u001a\u00020\u00012\u0006\u0010\u0017\u001a\u00020\u00042\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\u0012H\u0002\u001a,\u0010\u001b\u001a\u00020\u0012*\u00020\u000e2\u0006\u0010\u001c\u001a\u00020\u00122\u0006\u0010\u0017\u001a\u00020\u00042\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\u0012H\u0002\u001a(\u0010\"\u001a\u00020\u00122\u0006\u0010#\u001a\u00020\u00122\u0006\u0010$\u001a\u00020\u00122\u0006\u0010%\u001a\u00020\u00122\u0006\u0010&\u001a\u00020\u0012H\u0002\u001a@\u0010\"\u001a\u00020\u00122\u0006\u0010#\u001a\u00020\u00122\u0006\u0010'\u001a\u00020\u00122\u0006\u0010(\u001a\u00020\u00122\u0006\u0010)\u001a\u00020\u00122\u0006\u0010$\u001a\u00020\u00122\u0006\u0010%\u001a\u00020\u00122\u0006\u0010&\u001a\u00020\u0012H\u0000\u001a\u0010\u0010*\u001a\u00020\u00122\u0006\u0010+\u001a\u00020,H\u0002\u001a\u0016\u0010-\u001a\u00020\u000e*\u00020\u00012\b\b\u0002\u0010\u000f\u001a\u00020\u0010H\u0007\u001a*\u0010-\u001a\u00020\u000e*\u00020\u00012\b\b\u0002\u0010\u0011\u001a\u00020\u00122\b\b\u0002\u0010\u0013\u001a\u00020\u00122\b\b\u0002\u0010\u000f\u001a\u00020\u0010H\u0003\u001a&\u0010.\u001a\u0004\u0018\u00010\u000e*\u00020\u00012\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0016H\u0003\u001a&\u0010/\u001a\u0004\u0018\u00010\u000e*\u00020\u00012\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0016H\u0003\u001a&\u00100\u001a\u0004\u0018\u00010\u000e*\u00020\u00012\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0016H\u0003\u001a$\u00101\u001a\u00020\u000e*\u00020\u00012\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0016H\u0003\u001a\u0014\u00102\u001a\u000203*\u00020\u00012\u0006\u0010\u001c\u001a\u00020\u0012H\u0002\u001a@\u00104\u001a\u00020\u00122\u0006\u00105\u001a\u00020\u00122\u0006\u0010'\u001a\u00020\u00122\u0006\u0010(\u001a\u00020\u00122\u0006\u0010)\u001a\u00020\u00122\u0006\u0010$\u001a\u00020\u00122\u0006\u0010%\u001a\u00020\u00122\u0006\u0010&\u001a\u00020\u0012H\u0000\u001a \u00106\u001a\u00020,2\u0006\u00107\u001a\u00020,2\u0006\u00108\u001a\u00020\u00122\u0006\u00109\u001a\u00020\u0012H\u0002\u001a \u0010:\u001a\u00020,2\u0006\u00106\u001a\u00020,2\u0006\u00107\u001a\u00020,2\u0006\u00109\u001a\u00020\u0012H\u0002\u001a\u001c\u0010;\u001a\u00020\u0012*\u00020\u00012\u0006\u0010\u001c\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0012H\u0002\u001a\u0016\u0010\r\u001a\u00020\u0001*\u0002032\b\b\u0002\u0010\u000f\u001a\u00020\u0010H\u0007\u001a\u0016\u0010<\u001a\u000203*\u00020\u00012\b\b\u0002\u0010\u000f\u001a\u00020\u0010H\u0007\u001a*\u0010<\u001a\u000203*\u00020\u00012\b\b\u0002\u0010\u0011\u001a\u00020\u00122\b\b\u0002\u0010\u0013\u001a\u00020\u00122\b\b\u0002\u0010\u000f\u001a\u00020\u0010H\u0003\u001a\u0016\u0010\r\u001a\u00020\u0001*\u00020=2\b\b\u0002\u0010\u000f\u001a\u00020\u0010H\u0007\u001a\u0016\u0010>\u001a\u00020=*\u00020\u00012\b\b\u0002\u0010\u000f\u001a\u00020\u0010H\u0007\u001a*\u0010>\u001a\u00020=*\u00020\u00012\b\b\u0002\u0010\u0011\u001a\u00020\u00122\b\b\u0002\u0010\u0013\u001a\u00020\u00122\b\b\u0002\u0010\u000f\u001a\u00020\u0010H\u0003\u001a\u0016\u0010\r\u001a\u00020\u0001*\u00020\u00122\b\b\u0002\u0010\u000f\u001a\u00020\u0010H\u0007\u001a\u0016\u0010?\u001a\u00020\u0012*\u00020\u00012\b\b\u0002\u0010\u000f\u001a\u00020\u0010H\u0007\u001a*\u0010?\u001a\u00020\u0012*\u00020\u00012\b\b\u0002\u0010\u0011\u001a\u00020\u00122\b\b\u0002\u0010\u0013\u001a\u00020\u00122\b\b\u0002\u0010\u000f\u001a\u00020\u0010H\u0003\u001a\u0016\u0010\r\u001a\u00020\u0001*\u00020,2\b\b\u0002\u0010\u000f\u001a\u00020\u0010H\u0007\u001a\u0016\u0010@\u001a\u00020,*\u00020\u00012\b\b\u0002\u0010\u000f\u001a\u00020\u0010H\u0007\u001a*\u0010@\u001a\u00020,*\u00020\u00012\b\b\u0002\u0010\u0011\u001a\u00020\u00122\b\b\u0002\u0010\u0013\u001a\u00020\u00122\b\b\u0002\u0010\u000f\u001a\u00020\u0010H\u0001\u001a$\u0010A\u001a\u00020\u0001*\u00020,2\u0006\u0010B\u001a\u00020C2\u0006\u0010D\u001a\u00020\u00012\u0006\u0010E\u001a\u00020\u0012H\u0003\u001a\u001c\u0010F\u001a\u00020\u0012*\u00020\u00012\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\u0012H\u0002\u001a,\u0010G\u001a\u00020\u0012*\u00020\u00012\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010H\u001a\u00020\u0012H\u0003\u001a,\u0010I\u001a\u00020,*\u00020\u00012\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010H\u001a\u00020\u0012H\u0003\u001a<\u0010J\u001a\u00020K*\u00020\u00012\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010L\u001a\u00020\u00012\u0006\u0010M\u001a\u00020\u00012\u0006\u0010N\u001a\u00020O2\u0006\u0010H\u001a\u00020\u0012H\u0002\u001a$\u0010P\u001a\u00020K*\u00020\u00012\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010H\u001a\u00020\u0012H\u0002\u001a\u001c\u0010Q\u001a\u00020K*\u00020\u00012\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0012H\u0002\u001a\u001c\u0010R\u001a\u00020\u0012*\u00020\u00012\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0012H\u0002\u001a\u001c\u0010S\u001a\u00020,*\u00020\u00012\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0012H\u0002\u001a5\u0010T\u001a\u00020\u0012*\u00020\u00012\u0006\u0010\u001c\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010U\u001a\u00020\u00012\u0006\u0010N\u001a\u00020O2\u0006\u0010V\u001a\u00020\u0001H\u0082\b\u001a\u0015\u0010W\u001a\u00020\u0012*\u00020\u00012\u0006\u0010\u001c\u001a\u00020\u0012H\u0082\b\u001a\u0015\u0010X\u001a\u00020,*\u00020\u00012\u0006\u0010\u001c\u001a\u00020\u0012H\u0082\b\u001a,\u0010Y\u001a\u00020K*\u00020\u00012\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010Z\u001a\u00020\u00012\u0006\u0010[\u001a\u00020\u0012H\u0002\u001a,\u0010\\\u001a\u00020K*\u00020\u00012\u0006\u0010\u001c\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010U\u001a\u00020\u00012\u0006\u0010V\u001a\u00020\u0001H\u0002\u001a,\u0010]\u001a\u00020K*\u00020\u00012\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010L\u001a\u00020\u00012\u0006\u0010M\u001a\u00020\u0001H\u0002\u001a\u0014\u0010^\u001a\u00020_*\u00020\u00012\u0006\u0010\u001c\u001a\u00020\u0012H\u0002\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u001c\u0010\u0003\u001a\u00020\u00048\u0000X\u0081\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b\"\u000e\u0010\t\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000\"\u000e\u0010\n\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000\"\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006`" }, d2 = { "LOWER_CASE_HEX_DIGITS", "", "UPPER_CASE_HEX_DIGITS", "BYTE_TO_LOWER_CASE_HEX_DIGITS", "", "getBYTE_TO_LOWER_CASE_HEX_DIGITS$annotations", "()V", "getBYTE_TO_LOWER_CASE_HEX_DIGITS", "()[I", "BYTE_TO_UPPER_CASE_HEX_DIGITS", "HEX_DIGITS_TO_DECIMAL", "HEX_DIGITS_TO_LONG_DECIMAL", "", "toHexString", "", "format", "Lkotlin/text/HexFormat;", "startIndex", "", "endIndex", "toHexStringNoLineAndGroupSeparator", "bytesFormat", "Lkotlin/text/HexFormat$BytesHexFormat;", "byteToDigits", "toHexStringShortByteSeparatorNoPrefixAndSuffix", "toHexStringNoLineAndGroupSeparatorSlowPath", "toHexStringSlowPath", "formatByteAt", "index", "bytePrefix", "byteSuffix", "destination", "", "destinationOffset", "formattedStringLength", "numberOfBytes", "byteSeparatorLength", "bytePrefixLength", "byteSuffixLength", "bytesPerLine", "bytesPerGroup", "groupSeparatorLength", "checkFormatLength", "formatLength", "", "hexToByteArray", "hexToByteArrayNoLineAndGroupSeparator", "hexToByteArrayShortByteSeparatorNoPrefixAndSuffix", "hexToByteArrayNoLineAndGroupSeparatorSlowPath", "hexToByteArraySlowPath", "parseByteAt", "", "parsedByteArrayMaxSize", "stringLength", "charsPerSet", "charsPerElement", "elementsPerSet", "elementSeparatorLength", "wholeElementsPerSet", "checkNewLineAt", "hexToByte", "", "hexToShort", "hexToInt", "hexToLong", "toHexStringImpl", "numberFormat", "Lkotlin/text/HexFormat$NumberHexFormat;", "digits", "bits", "toCharArrayIfNotEmpty", "hexToIntImpl", "typeHexLength", "hexToLongImpl", "checkPrefixSuffixNumberOfDigits", "", "prefix", "suffix", "ignoreCase", "", "checkNumberOfDigits", "checkZeroDigits", "parseInt", "parseLong", "checkContainsAt", "part", "partName", "decimalFromHexDigitAt", "longDecimalFromHexDigitAt", "throwInvalidNumberOfDigits", "specifier", "expected", "throwNotContainedAt", "throwInvalidPrefixSuffix", "throwInvalidDigitAt", "", "kotlin-stdlib" })
@SourceDebugExtension({ "SMAP\nHexExtensions.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HexExtensions.kt\nkotlin/text/HexExtensionsKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Strings.kt\nkotlin/text/StringsKt___StringsKt\n*L\n1#1,1249:1\n1198#1,7:1251\n1198#1,7:1258\n1198#1,7:1265\n1198#1,7:1272\n1198#1,7:1279\n1198#1,7:1286\n1198#1,7:1293\n1198#1,7:1300\n1209#1,5:1307\n1209#1,5:1312\n1198#1,7:1317\n1198#1,7:1324\n1209#1,5:1331\n1218#1,5:1336\n1#2:1250\n1188#3,3:1341\n1188#3,3:1344\n1188#3,3:1347\n1188#3,3:1350\n*S KotlinDebug\n*F\n+ 1 HexExtensions.kt\nkotlin/text/HexExtensionsKt\n*L\n457#1:1251,7\n490#1:1258,7\n494#1:1265,7\n497#1:1272,7\n538#1:1279,7\n541#1:1286,7\n546#1:1293,7\n551#1:1300,7\n558#1:1307,5\n559#1:1312,5\n1153#1:1317,7\n1155#1:1324,7\n1183#1:1331,5\n1191#1:1336,5\n43#1:1341,3\n44#1:1344,3\n55#1:1347,3\n56#1:1350,3\n*E\n" })
public final class HexExtensionsKt
{
    @NotNull
    private static final String LOWER_CASE_HEX_DIGITS = "0123456789abcdef";
    @NotNull
    private static final String UPPER_CASE_HEX_DIGITS = "0123456789ABCDEF";
    @NotNull
    private static final int[] BYTE_TO_LOWER_CASE_HEX_DIGITS;
    @NotNull
    private static final int[] BYTE_TO_UPPER_CASE_HEX_DIGITS;
    @NotNull
    private static final int[] HEX_DIGITS_TO_DECIMAL;
    @NotNull
    private static final long[] HEX_DIGITS_TO_LONG_DECIMAL;
    
    @NotNull
    public static final int[] getBYTE_TO_LOWER_CASE_HEX_DIGITS() {
        return HexExtensionsKt.BYTE_TO_LOWER_CASE_HEX_DIGITS;
    }
    
    @ExperimentalStdlibApi
    @SinceKotlin(version = "1.9")
    @NotNull
    public static final String toHexString(@NotNull final byte[] $this$toHexString, @NotNull final HexFormat format) {
        Intrinsics.checkNotNullParameter($this$toHexString, "<this>");
        Intrinsics.checkNotNullParameter(format, "format");
        return toHexString($this$toHexString, 0, $this$toHexString.length, format);
    }
    
    @ExperimentalStdlibApi
    @SinceKotlin(version = "1.9")
    @NotNull
    public static final String toHexString(@NotNull final byte[] $this$toHexString, final int startIndex, final int endIndex, @NotNull final HexFormat format) {
        Intrinsics.checkNotNullParameter($this$toHexString, "<this>");
        Intrinsics.checkNotNullParameter(format, "format");
        AbstractList.Companion.checkBoundsIndexes$kotlin_stdlib(startIndex, endIndex, $this$toHexString.length);
        if (startIndex == endIndex) {
            return "";
        }
        final int[] byteToDigits = format.getUpperCase() ? HexExtensionsKt.BYTE_TO_UPPER_CASE_HEX_DIGITS : HexExtensionsKt.BYTE_TO_LOWER_CASE_HEX_DIGITS;
        final HexFormat.BytesHexFormat bytesFormat = format.getBytes();
        if (bytesFormat.getNoLineAndGroupSeparator$kotlin_stdlib()) {
            return toHexStringNoLineAndGroupSeparator($this$toHexString, startIndex, endIndex, bytesFormat, byteToDigits);
        }
        return toHexStringSlowPath($this$toHexString, startIndex, endIndex, bytesFormat, byteToDigits);
    }
    
    @ExperimentalStdlibApi
    private static final String toHexStringNoLineAndGroupSeparator(final byte[] $this$toHexStringNoLineAndGroupSeparator, final int startIndex, final int endIndex, final HexFormat.BytesHexFormat bytesFormat, final int[] byteToDigits) {
        if (bytesFormat.getShortByteSeparatorNoPrefixAndSuffix$kotlin_stdlib()) {
            return toHexStringShortByteSeparatorNoPrefixAndSuffix($this$toHexStringNoLineAndGroupSeparator, startIndex, endIndex, bytesFormat, byteToDigits);
        }
        return toHexStringNoLineAndGroupSeparatorSlowPath($this$toHexStringNoLineAndGroupSeparator, startIndex, endIndex, bytesFormat, byteToDigits);
    }
    
    @ExperimentalStdlibApi
    private static final String toHexStringShortByteSeparatorNoPrefixAndSuffix(final byte[] $this$toHexStringShortByteSeparatorNoPrefixAndSuffix, final int startIndex, final int endIndex, final HexFormat.BytesHexFormat bytesFormat, final int[] byteToDigits) {
        final int byteSeparatorLength = bytesFormat.getByteSeparator().length();
        if (byteSeparatorLength > 1) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        final int numberOfBytes = endIndex - startIndex;
        int charIndex = 0;
        if (byteSeparatorLength == 0) {
            final char[] charArray = new char[checkFormatLength(2L * numberOfBytes)];
            for (int byteIndex = startIndex; byteIndex < endIndex; ++byteIndex) {
                charIndex = formatByteAt($this$toHexStringShortByteSeparatorNoPrefixAndSuffix, byteIndex, byteToDigits, charArray, charIndex);
            }
            return StringsKt__StringsJVMKt.concatToString(charArray);
        }
        final char[] charArray = new char[checkFormatLength(3L * numberOfBytes - 1L)];
        final char byteSeparatorChar = bytesFormat.getByteSeparator().charAt(0);
        charIndex = formatByteAt($this$toHexStringShortByteSeparatorNoPrefixAndSuffix, startIndex, byteToDigits, charArray, charIndex);
        for (int byteIndex2 = startIndex + 1; byteIndex2 < endIndex; ++byteIndex2) {
            charArray[charIndex++] = byteSeparatorChar;
            charIndex = formatByteAt($this$toHexStringShortByteSeparatorNoPrefixAndSuffix, byteIndex2, byteToDigits, charArray, charIndex);
        }
        return StringsKt__StringsJVMKt.concatToString(charArray);
    }
    
    @ExperimentalStdlibApi
    private static final String toHexStringNoLineAndGroupSeparatorSlowPath(final byte[] $this$toHexStringNoLineAndGroupSeparatorSlowPath, final int startIndex, final int endIndex, final HexFormat.BytesHexFormat bytesFormat, final int[] byteToDigits) {
        final String bytePrefix = bytesFormat.getBytePrefix();
        final String byteSuffix = bytesFormat.getByteSuffix();
        final String byteSeparator = bytesFormat.getByteSeparator();
        final int formatLength = formattedStringLength(endIndex - startIndex, byteSeparator.length(), bytePrefix.length(), byteSuffix.length());
        final char[] charArray = new char[formatLength];
        int charIndex = 0;
        charIndex = formatByteAt($this$toHexStringNoLineAndGroupSeparatorSlowPath, startIndex, bytePrefix, byteSuffix, byteToDigits, charArray, charIndex);
        for (int byteIndex = startIndex + 1; byteIndex < endIndex; ++byteIndex) {
            charIndex = toCharArrayIfNotEmpty(byteSeparator, charArray, charIndex);
            charIndex = formatByteAt($this$toHexStringNoLineAndGroupSeparatorSlowPath, byteIndex, bytePrefix, byteSuffix, byteToDigits, charArray, charIndex);
        }
        return StringsKt__StringsJVMKt.concatToString(charArray);
    }
    
    @ExperimentalStdlibApi
    private static final String toHexStringSlowPath(final byte[] $this$toHexStringSlowPath, final int startIndex, final int endIndex, final HexFormat.BytesHexFormat bytesFormat, final int[] byteToDigits) {
        final int bytesPerLine = bytesFormat.getBytesPerLine();
        final int bytesPerGroup = bytesFormat.getBytesPerGroup();
        final String bytePrefix = bytesFormat.getBytePrefix();
        final String byteSuffix = bytesFormat.getByteSuffix();
        final String byteSeparator = bytesFormat.getByteSeparator();
        final String groupSeparator = bytesFormat.getGroupSeparator();
        final int formatLength = formattedStringLength(endIndex - startIndex, bytesPerLine, bytesPerGroup, groupSeparator.length(), byteSeparator.length(), bytePrefix.length(), byteSuffix.length());
        final char[] charArray = new char[formatLength];
        int charIndex = 0;
        int indexInLine = 0;
        int indexInGroup = 0;
        for (int byteIndex = startIndex; byteIndex < endIndex; ++byteIndex) {
            if (indexInLine == bytesPerLine) {
                charArray[charIndex++] = '\n';
                indexInLine = 0;
                indexInGroup = 0;
            }
            else if (indexInGroup == bytesPerGroup) {
                charIndex = toCharArrayIfNotEmpty(groupSeparator, charArray, charIndex);
                indexInGroup = 0;
            }
            if (indexInGroup != 0) {
                charIndex = toCharArrayIfNotEmpty(byteSeparator, charArray, charIndex);
            }
            charIndex = formatByteAt($this$toHexStringSlowPath, byteIndex, bytePrefix, byteSuffix, byteToDigits, charArray, charIndex);
            ++indexInGroup;
            ++indexInLine;
        }
        if (charIndex != formatLength) {
            throw new IllegalStateException("Check failed.");
        }
        return StringsKt__StringsJVMKt.concatToString(charArray);
    }
    
    private static final int formatByteAt(final byte[] $this$formatByteAt, final int index, final String bytePrefix, final String byteSuffix, final int[] byteToDigits, final char[] destination, final int destinationOffset) {
        int offset = toCharArrayIfNotEmpty(bytePrefix, destination, destinationOffset);
        offset = formatByteAt($this$formatByteAt, index, byteToDigits, destination, offset);
        return toCharArrayIfNotEmpty(byteSuffix, destination, offset);
    }
    
    private static final int formatByteAt(final byte[] $this$formatByteAt, final int index, final int[] byteToDigits, final char[] destination, final int destinationOffset) {
        final int byte1 = $this$formatByteAt[index] & 0xFF;
        final int byteDigits = byteToDigits[byte1];
        destination[destinationOffset] = (char)(byteDigits >> 8);
        destination[destinationOffset + 1] = (char)(byteDigits & 0xFF);
        return destinationOffset + 2;
    }
    
    private static final int formattedStringLength(final int numberOfBytes, final int byteSeparatorLength, final int bytePrefixLength, final int byteSuffixLength) {
        if (numberOfBytes <= 0) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        final long charsPerByte = 2L + bytePrefixLength + byteSuffixLength + byteSeparatorLength;
        final long formatLength = numberOfBytes * charsPerByte - byteSeparatorLength;
        return checkFormatLength(formatLength);
    }
    
    public static final int formattedStringLength(final int numberOfBytes, final int bytesPerLine, final int bytesPerGroup, final int groupSeparatorLength, final int byteSeparatorLength, final int bytePrefixLength, final int byteSuffixLength) {
        if (numberOfBytes <= 0) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        final int lineSeparators = (numberOfBytes - 1) / bytesPerLine;
        final int n = 0;
        final int groupSeparatorsPerLine = (bytesPerLine - 1) / bytesPerGroup;
        final int it = numberOfBytes % bytesPerLine;
        final int n2 = 0;
        final int bytesInLastLine = (it == 0) ? bytesPerLine : it;
        final int groupSeparatorsInLastLine = (bytesInLastLine - 1) / bytesPerGroup;
        final int groupSeparators = lineSeparators * groupSeparatorsPerLine + groupSeparatorsInLastLine;
        final int byteSeparators = numberOfBytes - 1 - lineSeparators - groupSeparators;
        final long formatLength = lineSeparators + groupSeparators * (long)groupSeparatorLength + byteSeparators * (long)byteSeparatorLength + numberOfBytes * (bytePrefixLength + 2L + byteSuffixLength);
        return checkFormatLength(formatLength);
    }
    
    private static final int checkFormatLength(final long formatLength) {
        if (0L > formatLength || formatLength > 2147483647L) {
            throw new IllegalArgumentException("The resulting string length is too big: " + (Object)ULong.toString-impl(ULong.constructor-impl(formatLength)));
        }
        return (int)formatLength;
    }
    
    @ExperimentalStdlibApi
    @SinceKotlin(version = "1.9")
    @NotNull
    public static final byte[] hexToByteArray(@NotNull final String $this$hexToByteArray, @NotNull final HexFormat format) {
        Intrinsics.checkNotNullParameter($this$hexToByteArray, "<this>");
        Intrinsics.checkNotNullParameter(format, "format");
        return hexToByteArray($this$hexToByteArray, 0, $this$hexToByteArray.length(), format);
    }
    
    @ExperimentalStdlibApi
    private static final byte[] hexToByteArray(final String $this$hexToByteArray, final int startIndex, final int endIndex, final HexFormat format) {
        AbstractList.Companion.checkBoundsIndexes$kotlin_stdlib(startIndex, endIndex, $this$hexToByteArray.length());
        if (startIndex == endIndex) {
            return new byte[0];
        }
        final HexFormat.BytesHexFormat bytesFormat = format.getBytes();
        if (bytesFormat.getNoLineAndGroupSeparator$kotlin_stdlib()) {
            final byte[] hexToByteArrayNoLineAndGroupSeparator = hexToByteArrayNoLineAndGroupSeparator($this$hexToByteArray, startIndex, endIndex, bytesFormat);
            if (hexToByteArrayNoLineAndGroupSeparator != null) {
                final byte[] it = hexToByteArrayNoLineAndGroupSeparator;
                final int n = 0;
                return it;
            }
        }
        return hexToByteArraySlowPath($this$hexToByteArray, startIndex, endIndex, bytesFormat);
    }
    
    @ExperimentalStdlibApi
    private static final byte[] hexToByteArrayNoLineAndGroupSeparator(final String $this$hexToByteArrayNoLineAndGroupSeparator, final int startIndex, final int endIndex, final HexFormat.BytesHexFormat bytesFormat) {
        if (bytesFormat.getShortByteSeparatorNoPrefixAndSuffix$kotlin_stdlib()) {
            return hexToByteArrayShortByteSeparatorNoPrefixAndSuffix($this$hexToByteArrayNoLineAndGroupSeparator, startIndex, endIndex, bytesFormat);
        }
        return hexToByteArrayNoLineAndGroupSeparatorSlowPath($this$hexToByteArrayNoLineAndGroupSeparator, startIndex, endIndex, bytesFormat);
    }
    
    @ExperimentalStdlibApi
    private static final byte[] hexToByteArrayShortByteSeparatorNoPrefixAndSuffix(final String $this$hexToByteArrayShortByteSeparatorNoPrefixAndSuffix, final int startIndex, final int endIndex, final HexFormat.BytesHexFormat bytesFormat) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: invokevirtual   kotlin/text/HexFormat$BytesHexFormat.getByteSeparator:()Ljava/lang/String;
        //     4: invokevirtual   java/lang/String.length:()I
        //     7: istore          byteSeparatorLength
        //     9: iload           byteSeparatorLength
        //    11: iconst_1       
        //    12: if_icmpgt       19
        //    15: iconst_1       
        //    16: goto            20
        //    19: iconst_0       
        //    20: ifne            40
        //    23: ldc             "Failed requirement."
        //    25: astore          6
        //    27: new             Ljava/lang/IllegalArgumentException;
        //    30: dup            
        //    31: aload           6
        //    33: invokevirtual   java/lang/Object.toString:()Ljava/lang/String;
        //    36: invokespecial   java/lang/IllegalArgumentException.<init>:(Ljava/lang/String;)V
        //    39: athrow         
        //    40: iload_2         /* endIndex */
        //    41: iload_1         /* startIndex */
        //    42: isub           
        //    43: istore          numberOfChars
        //    45: iconst_0       
        //    46: istore          charIndex
        //    48: iload           byteSeparatorLength
        //    50: ifne            107
        //    53: iload           numberOfChars
        //    55: iconst_1       
        //    56: iand           
        //    57: ifeq            62
        //    60: aconst_null    
        //    61: areturn        
        //    62: iload           numberOfChars
        //    64: iconst_1       
        //    65: ishr           
        //    66: istore          numberOfBytes
        //    68: iload           numberOfBytes
        //    70: newarray        B
        //    72: astore          byteArray
        //    74: iconst_0       
        //    75: istore          byteIndex
        //    77: iload           byteIndex
        //    79: iload           numberOfBytes
        //    81: if_icmpge       104
        //    84: aload           byteArray
        //    86: iload           byteIndex
        //    88: aload_0         /* $this$hexToByteArrayShortByteSeparatorNoPrefixAndSuffix */
        //    89: iload           charIndex
        //    91: invokestatic    kotlin/text/HexExtensionsKt.parseByteAt:(Ljava/lang/String;I)B
        //    94: bastore        
        //    95: iinc            charIndex, 2
        //    98: iinc            byteIndex, 1
        //   101: goto            77
        //   104: aload           byteArray
        //   106: areturn        
        //   107: iload           numberOfChars
        //   109: iconst_3       
        //   110: irem           
        //   111: iconst_2       
        //   112: if_icmpeq       117
        //   115: aconst_null    
        //   116: areturn        
        //   117: iload           numberOfChars
        //   119: iconst_3       
        //   120: idiv           
        //   121: iconst_1       
        //   122: iadd           
        //   123: istore          numberOfBytes
        //   125: iload           numberOfBytes
        //   127: newarray        B
        //   129: astore          byteArray
        //   131: aload_3         /* bytesFormat */
        //   132: invokevirtual   kotlin/text/HexFormat$BytesHexFormat.getByteSeparator:()Ljava/lang/String;
        //   135: iconst_0       
        //   136: invokevirtual   java/lang/String.charAt:(I)C
        //   139: istore          byteSeparatorChar
        //   141: aload           byteArray
        //   143: iconst_0       
        //   144: aload_0         /* $this$hexToByteArrayShortByteSeparatorNoPrefixAndSuffix */
        //   145: iload           charIndex
        //   147: invokestatic    kotlin/text/HexExtensionsKt.parseByteAt:(Ljava/lang/String;I)B
        //   150: bastore        
        //   151: iinc            charIndex, 2
        //   154: iconst_1       
        //   155: istore          byteIndex
        //   157: iload           byteIndex
        //   159: iload           numberOfBytes
        //   161: if_icmpge       315
        //   164: aload_0         /* $this$hexToByteArrayShortByteSeparatorNoPrefixAndSuffix */
        //   165: iload           charIndex
        //   167: invokevirtual   java/lang/String.charAt:(I)C
        //   170: iload           byteSeparatorChar
        //   172: if_icmpeq       293
        //   175: aload_0         /* $this$hexToByteArrayShortByteSeparatorNoPrefixAndSuffix */
        //   176: astore          11
        //   178: aload_3         /* bytesFormat */
        //   179: invokevirtual   kotlin/text/HexFormat$BytesHexFormat.getByteSeparator:()Ljava/lang/String;
        //   182: astore          12
        //   184: aload_3         /* bytesFormat */
        //   185: invokevirtual   kotlin/text/HexFormat$BytesHexFormat.getIgnoreCase$kotlin_stdlib:()Z
        //   188: istore          13
        //   190: ldc_w           "byte separator"
        //   193: astore          partName$iv
        //   195: iconst_0       
        //   196: istore          $i$f$checkContainsAt
        //   198: aload           part$iv
        //   200: checkcast       Ljava/lang/CharSequence;
        //   203: invokeinterface java/lang/CharSequence.length:()I
        //   208: ifne            215
        //   211: iconst_1       
        //   212: goto            216
        //   215: iconst_0       
        //   216: ifne            293
        //   219: iconst_0       
        //   220: istore          i$iv
        //   222: aload           part$iv
        //   224: checkcast       Ljava/lang/CharSequence;
        //   227: invokeinterface java/lang/CharSequence.length:()I
        //   232: istore          17
        //   234: iload           i$iv
        //   236: iload           17
        //   238: if_icmpge       284
        //   241: aload           part$iv
        //   243: iload           i$iv
        //   245: invokevirtual   java/lang/String.charAt:(I)C
        //   248: aload           $this$checkContainsAt$iv
        //   250: iload           charIndex
        //   252: iload           i$iv
        //   254: iadd           
        //   255: invokevirtual   java/lang/String.charAt:(I)C
        //   258: iload           ignoreCase$iv
        //   260: invokestatic    kotlin/text/CharsKt.equals:(CCZ)Z
        //   263: ifne            278
        //   266: aload           $this$checkContainsAt$iv
        //   268: iload           charIndex
        //   270: iload_2         /* endIndex */
        //   271: aload           part$iv
        //   273: aload           partName$iv
        //   275: invokestatic    kotlin/text/HexExtensionsKt.throwNotContainedAt:(Ljava/lang/String;IILjava/lang/String;Ljava/lang/String;)V
        //   278: iinc            i$iv, 1
        //   281: goto            234
        //   284: iload           charIndex
        //   286: aload           part$iv
        //   288: invokevirtual   java/lang/String.length:()I
        //   291: iadd           
        //   292: pop            
        //   293: aload           byteArray
        //   295: iload           byteIndex
        //   297: aload_0         /* $this$hexToByteArrayShortByteSeparatorNoPrefixAndSuffix */
        //   298: iload           charIndex
        //   300: iconst_1       
        //   301: iadd           
        //   302: invokestatic    kotlin/text/HexExtensionsKt.parseByteAt:(Ljava/lang/String;I)B
        //   305: bastore        
        //   306: iinc            charIndex, 3
        //   309: iinc            byteIndex, 1
        //   312: goto            157
        //   315: aload           byteArray
        //   317: areturn        
        //    StackMapTable: 00 10 FC 00 13 01 40 01 13 FD 00 15 01 01 FE 00 0E 01 07 00 E8 01 1A F8 00 02 09 FF 00 27 00 0B 07 00 D3 01 01 07 00 78 01 01 01 01 07 00 E8 01 01 00 00 FF 00 39 00 10 07 00 D3 01 01 07 00 78 01 01 01 01 07 00 E8 01 01 07 00 D3 07 00 D3 01 07 00 D3 01 00 00 40 01 FD 00 11 01 01 2B 05 FF 00 08 00 0B 07 00 D3 01 01 07 00 78 01 01 01 01 07 00 E8 01 01 00 00 15
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    @ExperimentalStdlibApi
    private static final byte[] hexToByteArrayNoLineAndGroupSeparatorSlowPath(final String $this$hexToByteArrayNoLineAndGroupSeparatorSlowPath, final int startIndex, final int endIndex, final HexFormat.BytesHexFormat bytesFormat) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: invokevirtual   kotlin/text/HexFormat$BytesHexFormat.getBytePrefix:()Ljava/lang/String;
        //     4: astore          bytePrefix
        //     6: aload_3         /* bytesFormat */
        //     7: invokevirtual   kotlin/text/HexFormat$BytesHexFormat.getByteSuffix:()Ljava/lang/String;
        //    10: astore          byteSuffix
        //    12: aload_3         /* bytesFormat */
        //    13: invokevirtual   kotlin/text/HexFormat$BytesHexFormat.getByteSeparator:()Ljava/lang/String;
        //    16: astore          byteSeparator
        //    18: aload           byteSeparator
        //    20: invokevirtual   java/lang/String.length:()I
        //    23: istore          byteSeparatorLength
        //    25: ldc2_w          2
        //    28: aload           bytePrefix
        //    30: invokevirtual   java/lang/String.length:()I
        //    33: i2l            
        //    34: ladd           
        //    35: aload           byteSuffix
        //    37: invokevirtual   java/lang/String.length:()I
        //    40: i2l            
        //    41: ladd           
        //    42: iload           byteSeparatorLength
        //    44: i2l            
        //    45: ladd           
        //    46: lstore          charsPerByte
        //    48: iload_2         /* endIndex */
        //    49: iload_1         /* startIndex */
        //    50: isub           
        //    51: i2l            
        //    52: lstore          numberOfChars
        //    54: lload           numberOfChars
        //    56: iload           byteSeparatorLength
        //    58: i2l            
        //    59: ladd           
        //    60: lload           charsPerByte
        //    62: ldiv           
        //    63: l2i            
        //    64: istore          numberOfBytes
        //    66: iload           numberOfBytes
        //    68: i2l            
        //    69: lload           charsPerByte
        //    71: lmul           
        //    72: iload           byteSeparatorLength
        //    74: i2l            
        //    75: lsub           
        //    76: lload           numberOfChars
        //    78: lcmp           
        //    79: ifeq            84
        //    82: aconst_null    
        //    83: areturn        
        //    84: aload_3         /* bytesFormat */
        //    85: invokevirtual   kotlin/text/HexFormat$BytesHexFormat.getIgnoreCase$kotlin_stdlib:()Z
        //    88: istore          ignoreCase
        //    90: iload           numberOfBytes
        //    92: newarray        B
        //    94: astore          byteArray
        //    96: iload_1         /* startIndex */
        //    97: istore          charIndex
        //    99: aload_0         /* $this$hexToByteArrayNoLineAndGroupSeparatorSlowPath */
        //   100: astore          16
        //   102: ldc_w           "byte prefix"
        //   105: astore          partName$iv
        //   107: iconst_0       
        //   108: istore          $i$f$checkContainsAt
        //   110: aload           bytePrefix
        //   112: checkcast       Ljava/lang/CharSequence;
        //   115: invokeinterface java/lang/CharSequence.length:()I
        //   120: ifne            127
        //   123: iconst_1       
        //   124: goto            128
        //   127: iconst_0       
        //   128: ifeq            136
        //   131: iload           charIndex
        //   133: goto            209
        //   136: iconst_0       
        //   137: istore          i$iv
        //   139: aload           bytePrefix
        //   141: checkcast       Ljava/lang/CharSequence;
        //   144: invokeinterface java/lang/CharSequence.length:()I
        //   149: istore          20
        //   151: iload           i$iv
        //   153: iload           20
        //   155: if_icmpge       201
        //   158: aload           bytePrefix
        //   160: iload           i$iv
        //   162: invokevirtual   java/lang/String.charAt:(I)C
        //   165: aload           $this$checkContainsAt$iv
        //   167: iload           charIndex
        //   169: iload           i$iv
        //   171: iadd           
        //   172: invokevirtual   java/lang/String.charAt:(I)C
        //   175: iload           ignoreCase
        //   177: invokestatic    kotlin/text/CharsKt.equals:(CCZ)Z
        //   180: ifne            195
        //   183: aload           $this$checkContainsAt$iv
        //   185: iload           charIndex
        //   187: iload_2         /* endIndex */
        //   188: aload           bytePrefix
        //   190: aload           partName$iv
        //   192: invokestatic    kotlin/text/HexExtensionsKt.throwNotContainedAt:(Ljava/lang/String;IILjava/lang/String;Ljava/lang/String;)V
        //   195: iinc            i$iv, 1
        //   198: goto            151
        //   201: iload           charIndex
        //   203: aload           bytePrefix
        //   205: invokevirtual   java/lang/String.length:()I
        //   208: iadd           
        //   209: istore          charIndex
        //   211: new             Ljava/lang/StringBuilder;
        //   214: dup            
        //   215: invokespecial   java/lang/StringBuilder.<init>:()V
        //   218: aload           byteSuffix
        //   220: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   223: aload           byteSeparator
        //   225: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   228: aload           bytePrefix
        //   230: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   233: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   236: astore          between
        //   238: iconst_0       
        //   239: istore          byteIndex
        //   241: iload           numberOfBytes
        //   243: iconst_1       
        //   244: isub           
        //   245: istore          18
        //   247: iload           byteIndex
        //   249: iload           18
        //   251: if_icmpge       389
        //   254: aload           byteArray
        //   256: iload           byteIndex
        //   258: aload_0         /* $this$hexToByteArrayNoLineAndGroupSeparatorSlowPath */
        //   259: iload           charIndex
        //   261: invokestatic    kotlin/text/HexExtensionsKt.parseByteAt:(Ljava/lang/String;I)B
        //   264: bastore        
        //   265: aload_0         /* $this$hexToByteArrayNoLineAndGroupSeparatorSlowPath */
        //   266: astore          19
        //   268: iload           charIndex
        //   270: iconst_2       
        //   271: iadd           
        //   272: istore          20
        //   274: ldc_w           "byte suffix + byte separator + byte prefix"
        //   277: astore          partName$iv
        //   279: iconst_0       
        //   280: istore          $i$f$checkContainsAt
        //   282: aload           between
        //   284: checkcast       Ljava/lang/CharSequence;
        //   287: invokeinterface java/lang/CharSequence.length:()I
        //   292: ifne            299
        //   295: iconst_1       
        //   296: goto            300
        //   299: iconst_0       
        //   300: ifeq            308
        //   303: iload           index$iv
        //   305: goto            381
        //   308: iconst_0       
        //   309: istore          i$iv
        //   311: aload           between
        //   313: checkcast       Ljava/lang/CharSequence;
        //   316: invokeinterface java/lang/CharSequence.length:()I
        //   321: istore          24
        //   323: iload           i$iv
        //   325: iload           24
        //   327: if_icmpge       373
        //   330: aload           between
        //   332: iload           i$iv
        //   334: invokevirtual   java/lang/String.charAt:(I)C
        //   337: aload           $this$checkContainsAt$iv
        //   339: iload           index$iv
        //   341: iload           i$iv
        //   343: iadd           
        //   344: invokevirtual   java/lang/String.charAt:(I)C
        //   347: iload           ignoreCase
        //   349: invokestatic    kotlin/text/CharsKt.equals:(CCZ)Z
        //   352: ifne            367
        //   355: aload           $this$checkContainsAt$iv
        //   357: iload           index$iv
        //   359: iload_2         /* endIndex */
        //   360: aload           between
        //   362: aload           partName$iv
        //   364: invokestatic    kotlin/text/HexExtensionsKt.throwNotContainedAt:(Ljava/lang/String;IILjava/lang/String;Ljava/lang/String;)V
        //   367: iinc            i$iv, 1
        //   370: goto            323
        //   373: iload           index$iv
        //   375: aload           between
        //   377: invokevirtual   java/lang/String.length:()I
        //   380: iadd           
        //   381: istore          charIndex
        //   383: iinc            byteIndex, 1
        //   386: goto            247
        //   389: aload           byteArray
        //   391: iload           numberOfBytes
        //   393: iconst_1       
        //   394: isub           
        //   395: aload_0         /* $this$hexToByteArrayNoLineAndGroupSeparatorSlowPath */
        //   396: iload           charIndex
        //   398: invokestatic    kotlin/text/HexExtensionsKt.parseByteAt:(Ljava/lang/String;I)B
        //   401: bastore        
        //   402: aload_0         /* $this$hexToByteArrayNoLineAndGroupSeparatorSlowPath */
        //   403: astore          17
        //   405: iload           charIndex
        //   407: iconst_2       
        //   408: iadd           
        //   409: istore          18
        //   411: ldc_w           "byte suffix"
        //   414: astore          partName$iv
        //   416: iconst_0       
        //   417: istore          $i$f$checkContainsAt
        //   419: aload           byteSuffix
        //   421: checkcast       Ljava/lang/CharSequence;
        //   424: invokeinterface java/lang/CharSequence.length:()I
        //   429: ifne            436
        //   432: iconst_1       
        //   433: goto            437
        //   436: iconst_0       
        //   437: ifne            514
        //   440: iconst_0       
        //   441: istore          i$iv
        //   443: aload           byteSuffix
        //   445: checkcast       Ljava/lang/CharSequence;
        //   448: invokeinterface java/lang/CharSequence.length:()I
        //   453: istore          22
        //   455: iload           i$iv
        //   457: iload           22
        //   459: if_icmpge       505
        //   462: aload           byteSuffix
        //   464: iload           i$iv
        //   466: invokevirtual   java/lang/String.charAt:(I)C
        //   469: aload           $this$checkContainsAt$iv
        //   471: iload           index$iv
        //   473: iload           i$iv
        //   475: iadd           
        //   476: invokevirtual   java/lang/String.charAt:(I)C
        //   479: iload           ignoreCase
        //   481: invokestatic    kotlin/text/CharsKt.equals:(CCZ)Z
        //   484: ifne            499
        //   487: aload           $this$checkContainsAt$iv
        //   489: iload           index$iv
        //   491: iload_2         /* endIndex */
        //   492: aload           byteSuffix
        //   494: aload           partName$iv
        //   496: invokestatic    kotlin/text/HexExtensionsKt.throwNotContainedAt:(Ljava/lang/String;IILjava/lang/String;Ljava/lang/String;)V
        //   499: iinc            i$iv, 1
        //   502: goto            455
        //   505: iload           index$iv
        //   507: aload           byteSuffix
        //   509: invokevirtual   java/lang/String.length:()I
        //   512: iadd           
        //   513: pop            
        //   514: aload           byteArray
        //   516: areturn        
        //    StackMapTable: 00 17 FF 00 54 00 0B 07 00 D3 01 01 07 00 78 07 00 D3 07 00 D3 07 00 D3 01 04 04 01 00 00 FF 00 2A 00 11 07 00 D3 01 01 07 00 78 07 00 D3 07 00 D3 07 00 D3 01 04 04 01 01 07 00 E8 01 07 00 D3 07 00 D3 01 00 00 40 01 07 FD 00 0E 01 01 2B 05 FF 00 07 00 11 07 00 D3 01 01 07 00 78 07 00 D3 07 00 D3 07 00 D3 01 04 04 01 01 07 00 E8 01 07 00 D3 07 00 D3 01 00 01 01 FF 00 25 00 11 07 00 D3 01 01 07 00 78 07 00 D3 07 00 D3 07 00 D3 01 04 04 01 01 07 00 E8 01 07 00 D3 01 01 00 00 FF 00 33 00 15 07 00 D3 01 01 07 00 78 07 00 D3 07 00 D3 07 00 D3 01 04 04 01 01 07 00 E8 01 07 00 D3 01 01 07 00 D3 01 07 00 D3 01 00 00 40 01 07 FD 00 0E 01 01 2B 05 FF 00 07 00 15 07 00 D3 01 01 07 00 78 07 00 D3 07 00 D3 07 00 D3 01 04 04 01 01 07 00 E8 01 07 00 D3 01 01 07 00 D3 01 07 00 D3 01 00 01 01 FF 00 07 00 11 07 00 D3 01 01 07 00 78 07 00 D3 07 00 D3 07 00 D3 01 04 04 01 01 07 00 E8 01 07 00 D3 01 01 00 00 FF 00 2E 00 13 07 00 D3 01 01 07 00 78 07 00 D3 07 00 D3 07 00 D3 01 04 04 01 01 07 00 E8 01 07 00 D3 07 00 D3 01 07 00 D3 01 00 00 40 01 FD 00 11 01 01 2B 05 F9 00 08
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    @ExperimentalStdlibApi
    private static final byte[] hexToByteArraySlowPath(final String $this$hexToByteArraySlowPath, final int startIndex, final int endIndex, final HexFormat.BytesHexFormat bytesFormat) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: invokevirtual   kotlin/text/HexFormat$BytesHexFormat.getBytesPerLine:()I
        //     4: istore          bytesPerLine
        //     6: aload_3         /* bytesFormat */
        //     7: invokevirtual   kotlin/text/HexFormat$BytesHexFormat.getBytesPerGroup:()I
        //    10: istore          bytesPerGroup
        //    12: aload_3         /* bytesFormat */
        //    13: invokevirtual   kotlin/text/HexFormat$BytesHexFormat.getBytePrefix:()Ljava/lang/String;
        //    16: astore          bytePrefix
        //    18: aload_3         /* bytesFormat */
        //    19: invokevirtual   kotlin/text/HexFormat$BytesHexFormat.getByteSuffix:()Ljava/lang/String;
        //    22: astore          byteSuffix
        //    24: aload_3         /* bytesFormat */
        //    25: invokevirtual   kotlin/text/HexFormat$BytesHexFormat.getByteSeparator:()Ljava/lang/String;
        //    28: astore          byteSeparator
        //    30: aload_3         /* bytesFormat */
        //    31: invokevirtual   kotlin/text/HexFormat$BytesHexFormat.getGroupSeparator:()Ljava/lang/String;
        //    34: astore          groupSeparator
        //    36: aload_3         /* bytesFormat */
        //    37: invokevirtual   kotlin/text/HexFormat$BytesHexFormat.getIgnoreCase$kotlin_stdlib:()Z
        //    40: istore          ignoreCase
        //    42: iload_2         /* endIndex */
        //    43: iload_1         /* startIndex */
        //    44: isub           
        //    45: iload           bytesPerLine
        //    47: iload           bytesPerGroup
        //    49: aload           groupSeparator
        //    51: invokevirtual   java/lang/String.length:()I
        //    54: aload           byteSeparator
        //    56: invokevirtual   java/lang/String.length:()I
        //    59: aload           bytePrefix
        //    61: invokevirtual   java/lang/String.length:()I
        //    64: aload           byteSuffix
        //    66: invokevirtual   java/lang/String.length:()I
        //    69: invokestatic    kotlin/text/HexExtensionsKt.parsedByteArrayMaxSize:(IIIIIII)I
        //    72: istore          parseMaxSize
        //    74: iload           parseMaxSize
        //    76: newarray        B
        //    78: astore          byteArray
        //    80: iload_1         /* startIndex */
        //    81: istore          charIndex
        //    83: iconst_0       
        //    84: istore          byteIndex
        //    86: iconst_0       
        //    87: istore          indexInLine
        //    89: iconst_0       
        //    90: istore          indexInGroup
        //    92: iload           charIndex
        //    94: iload_2         /* endIndex */
        //    95: if_icmpge       637
        //    98: iload           indexInLine
        //   100: iload           bytesPerLine
        //   102: if_icmpne       123
        //   105: aload_0         /* $this$hexToByteArraySlowPath */
        //   106: iload           charIndex
        //   108: iload_2         /* endIndex */
        //   109: invokestatic    kotlin/text/HexExtensionsKt.checkNewLineAt:(Ljava/lang/String;II)I
        //   112: istore          charIndex
        //   114: iconst_0       
        //   115: istore          indexInLine
        //   117: iconst_0       
        //   118: istore          indexInGroup
        //   120: goto            365
        //   123: iload           indexInGroup
        //   125: iload           bytesPerGroup
        //   127: if_icmpne       248
        //   130: aload_0         /* $this$hexToByteArraySlowPath */
        //   131: astore          17
        //   133: ldc_w           "group separator"
        //   136: astore          partName$iv
        //   138: iconst_0       
        //   139: istore          $i$f$checkContainsAt
        //   141: aload           groupSeparator
        //   143: checkcast       Ljava/lang/CharSequence;
        //   146: invokeinterface java/lang/CharSequence.length:()I
        //   151: ifne            158
        //   154: iconst_1       
        //   155: goto            159
        //   158: iconst_0       
        //   159: ifeq            167
        //   162: iload           charIndex
        //   164: goto            240
        //   167: iconst_0       
        //   168: istore          i$iv
        //   170: aload           groupSeparator
        //   172: checkcast       Ljava/lang/CharSequence;
        //   175: invokeinterface java/lang/CharSequence.length:()I
        //   180: istore          21
        //   182: iload           i$iv
        //   184: iload           21
        //   186: if_icmpge       232
        //   189: aload           groupSeparator
        //   191: iload           i$iv
        //   193: invokevirtual   java/lang/String.charAt:(I)C
        //   196: aload           $this$checkContainsAt$iv
        //   198: iload           charIndex
        //   200: iload           i$iv
        //   202: iadd           
        //   203: invokevirtual   java/lang/String.charAt:(I)C
        //   206: iload           ignoreCase
        //   208: invokestatic    kotlin/text/CharsKt.equals:(CCZ)Z
        //   211: ifne            226
        //   214: aload           $this$checkContainsAt$iv
        //   216: iload           charIndex
        //   218: iload_2         /* endIndex */
        //   219: aload           groupSeparator
        //   221: aload           partName$iv
        //   223: invokestatic    kotlin/text/HexExtensionsKt.throwNotContainedAt:(Ljava/lang/String;IILjava/lang/String;Ljava/lang/String;)V
        //   226: iinc            i$iv, 1
        //   229: goto            182
        //   232: iload           charIndex
        //   234: aload           groupSeparator
        //   236: invokevirtual   java/lang/String.length:()I
        //   239: iadd           
        //   240: istore          charIndex
        //   242: iconst_0       
        //   243: istore          indexInGroup
        //   245: goto            365
        //   248: iload           indexInGroup
        //   250: ifeq            365
        //   253: aload_0         /* $this$hexToByteArraySlowPath */
        //   254: astore          17
        //   256: ldc_w           "byte separator"
        //   259: astore          partName$iv
        //   261: iconst_0       
        //   262: istore          $i$f$checkContainsAt
        //   264: aload           byteSeparator
        //   266: checkcast       Ljava/lang/CharSequence;
        //   269: invokeinterface java/lang/CharSequence.length:()I
        //   274: ifne            281
        //   277: iconst_1       
        //   278: goto            282
        //   281: iconst_0       
        //   282: ifeq            290
        //   285: iload           charIndex
        //   287: goto            363
        //   290: iconst_0       
        //   291: istore          i$iv
        //   293: aload           byteSeparator
        //   295: checkcast       Ljava/lang/CharSequence;
        //   298: invokeinterface java/lang/CharSequence.length:()I
        //   303: istore          21
        //   305: iload           i$iv
        //   307: iload           21
        //   309: if_icmpge       355
        //   312: aload           byteSeparator
        //   314: iload           i$iv
        //   316: invokevirtual   java/lang/String.charAt:(I)C
        //   319: aload           $this$checkContainsAt$iv
        //   321: iload           charIndex
        //   323: iload           i$iv
        //   325: iadd           
        //   326: invokevirtual   java/lang/String.charAt:(I)C
        //   329: iload           ignoreCase
        //   331: invokestatic    kotlin/text/CharsKt.equals:(CCZ)Z
        //   334: ifne            349
        //   337: aload           $this$checkContainsAt$iv
        //   339: iload           charIndex
        //   341: iload_2         /* endIndex */
        //   342: aload           byteSeparator
        //   344: aload           partName$iv
        //   346: invokestatic    kotlin/text/HexExtensionsKt.throwNotContainedAt:(Ljava/lang/String;IILjava/lang/String;Ljava/lang/String;)V
        //   349: iinc            i$iv, 1
        //   352: goto            305
        //   355: iload           charIndex
        //   357: aload           byteSeparator
        //   359: invokevirtual   java/lang/String.length:()I
        //   362: iadd           
        //   363: istore          charIndex
        //   365: iinc            indexInLine, 1
        //   368: iinc            indexInGroup, 1
        //   371: aload_0         /* $this$hexToByteArraySlowPath */
        //   372: astore          17
        //   374: ldc_w           "byte prefix"
        //   377: astore          partName$iv
        //   379: iconst_0       
        //   380: istore          $i$f$checkContainsAt
        //   382: aload           bytePrefix
        //   384: checkcast       Ljava/lang/CharSequence;
        //   387: invokeinterface java/lang/CharSequence.length:()I
        //   392: ifne            399
        //   395: iconst_1       
        //   396: goto            400
        //   399: iconst_0       
        //   400: ifeq            408
        //   403: iload           charIndex
        //   405: goto            481
        //   408: iconst_0       
        //   409: istore          i$iv
        //   411: aload           bytePrefix
        //   413: checkcast       Ljava/lang/CharSequence;
        //   416: invokeinterface java/lang/CharSequence.length:()I
        //   421: istore          21
        //   423: iload           i$iv
        //   425: iload           21
        //   427: if_icmpge       473
        //   430: aload           bytePrefix
        //   432: iload           i$iv
        //   434: invokevirtual   java/lang/String.charAt:(I)C
        //   437: aload           $this$checkContainsAt$iv
        //   439: iload           charIndex
        //   441: iload           i$iv
        //   443: iadd           
        //   444: invokevirtual   java/lang/String.charAt:(I)C
        //   447: iload           ignoreCase
        //   449: invokestatic    kotlin/text/CharsKt.equals:(CCZ)Z
        //   452: ifne            467
        //   455: aload           $this$checkContainsAt$iv
        //   457: iload           charIndex
        //   459: iload_2         /* endIndex */
        //   460: aload           bytePrefix
        //   462: aload           partName$iv
        //   464: invokestatic    kotlin/text/HexExtensionsKt.throwNotContainedAt:(Ljava/lang/String;IILjava/lang/String;Ljava/lang/String;)V
        //   467: iinc            i$iv, 1
        //   470: goto            423
        //   473: iload           charIndex
        //   475: aload           bytePrefix
        //   477: invokevirtual   java/lang/String.length:()I
        //   480: iadd           
        //   481: istore          charIndex
        //   483: iload_2         /* endIndex */
        //   484: iconst_2       
        //   485: isub           
        //   486: iload           charIndex
        //   488: if_icmpge       502
        //   491: aload_0         /* $this$hexToByteArraySlowPath */
        //   492: iload           charIndex
        //   494: iload_2         /* endIndex */
        //   495: ldc_w           "exactly"
        //   498: iconst_2       
        //   499: invokestatic    kotlin/text/HexExtensionsKt.throwInvalidNumberOfDigits:(Ljava/lang/String;IILjava/lang/String;I)V
        //   502: aload           byteArray
        //   504: iload           byteIndex
        //   506: iinc            byteIndex, 1
        //   509: aload_0         /* $this$hexToByteArraySlowPath */
        //   510: iload           charIndex
        //   512: invokestatic    kotlin/text/HexExtensionsKt.parseByteAt:(Ljava/lang/String;I)B
        //   515: bastore        
        //   516: aload_0         /* $this$hexToByteArraySlowPath */
        //   517: astore          17
        //   519: iload           charIndex
        //   521: iconst_2       
        //   522: iadd           
        //   523: istore          18
        //   525: ldc_w           "byte suffix"
        //   528: astore          partName$iv
        //   530: iconst_0       
        //   531: istore          $i$f$checkContainsAt
        //   533: aload           byteSuffix
        //   535: checkcast       Ljava/lang/CharSequence;
        //   538: invokeinterface java/lang/CharSequence.length:()I
        //   543: ifne            550
        //   546: iconst_1       
        //   547: goto            551
        //   550: iconst_0       
        //   551: ifeq            559
        //   554: iload           index$iv
        //   556: goto            632
        //   559: iconst_0       
        //   560: istore          i$iv
        //   562: aload           byteSuffix
        //   564: checkcast       Ljava/lang/CharSequence;
        //   567: invokeinterface java/lang/CharSequence.length:()I
        //   572: istore          22
        //   574: iload           i$iv
        //   576: iload           22
        //   578: if_icmpge       624
        //   581: aload           byteSuffix
        //   583: iload           i$iv
        //   585: invokevirtual   java/lang/String.charAt:(I)C
        //   588: aload           $this$checkContainsAt$iv
        //   590: iload           index$iv
        //   592: iload           i$iv
        //   594: iadd           
        //   595: invokevirtual   java/lang/String.charAt:(I)C
        //   598: iload           ignoreCase
        //   600: invokestatic    kotlin/text/CharsKt.equals:(CCZ)Z
        //   603: ifne            618
        //   606: aload           $this$checkContainsAt$iv
        //   608: iload           index$iv
        //   610: iload_2         /* endIndex */
        //   611: aload           byteSuffix
        //   613: aload           partName$iv
        //   615: invokestatic    kotlin/text/HexExtensionsKt.throwNotContainedAt:(Ljava/lang/String;IILjava/lang/String;Ljava/lang/String;)V
        //   618: iinc            i$iv, 1
        //   621: goto            574
        //   624: iload           index$iv
        //   626: aload           byteSuffix
        //   628: invokevirtual   java/lang/String.length:()I
        //   631: iadd           
        //   632: istore          charIndex
        //   634: goto            92
        //   637: iload           byteIndex
        //   639: aload           byteArray
        //   641: arraylength    
        //   642: if_icmpne       650
        //   645: aload           byteArray
        //   647: goto            664
        //   650: aload           byteArray
        //   652: iload           byteIndex
        //   654: invokestatic    java/util/Arrays.copyOf:([BI)[B
        //   657: dup            
        //   658: ldc_w           "copyOf(...)"
        //   661: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //   664: areturn        
        //    StackMapTable: 00 24 FF 00 5C 00 11 07 00 D3 01 01 07 00 78 01 01 07 00 D3 07 00 D3 07 00 D3 07 00 D3 01 01 07 00 E8 01 01 01 01 00 00 1E FE 00 22 07 00 D3 07 00 D3 01 40 01 07 FD 00 0E 01 01 2B 05 FF 00 07 00 14 07 00 D3 01 01 07 00 78 01 01 07 00 D3 07 00 D3 07 00 D3 07 00 D3 01 01 07 00 E8 01 01 01 01 07 00 D3 07 00 D3 01 00 01 01 F8 00 07 FE 00 20 07 00 D3 07 00 D3 01 40 01 07 FD 00 0E 01 01 2B 05 FF 00 07 00 14 07 00 D3 01 01 07 00 78 01 01 07 00 D3 07 00 D3 07 00 D3 07 00 D3 01 01 07 00 E8 01 01 01 01 07 00 D3 07 00 D3 01 00 01 01 F8 00 01 FE 00 21 07 00 D3 07 00 D3 01 40 01 07 FD 00 0E 01 01 2B 05 FF 00 07 00 14 07 00 D3 01 01 07 00 78 01 01 07 00 D3 07 00 D3 07 00 D3 07 00 D3 01 01 07 00 E8 01 01 01 01 07 00 D3 07 00 D3 01 00 01 01 14 FF 00 2F 00 15 07 00 D3 01 01 07 00 78 01 01 07 00 D3 07 00 D3 07 00 D3 07 00 D3 01 01 07 00 E8 01 01 01 01 07 00 D3 01 07 00 D3 01 00 00 40 01 07 FD 00 0E 01 01 2B 05 FF 00 07 00 15 07 00 D3 01 01 07 00 78 01 01 07 00 D3 07 00 D3 07 00 D3 07 00 D3 01 01 07 00 E8 01 01 01 01 07 00 D3 01 07 00 D3 01 00 01 01 FF 00 04 00 11 07 00 D3 01 01 07 00 78 01 01 07 00 D3 07 00 D3 07 00 D3 07 00 D3 01 01 07 00 E8 01 01 01 01 00 00 0C 4D 07 00 E8
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    private static final byte parseByteAt(final String $this$parseByteAt, final int index) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: astore_3        /* $this$decimalFromHexDigitAt$iv */
        //     2: iconst_0       
        //     3: istore          $i$f$decimalFromHexDigitAt
        //     5: aload_3         /* $this$decimalFromHexDigitAt$iv */
        //     6: iload_1         /* index */
        //     7: invokevirtual   java/lang/String.charAt:(I)C
        //    10: istore          code$iv
        //    12: iload           code$iv
        //    14: bipush          8
        //    16: iushr          
        //    17: ifne            38
        //    20: getstatic       kotlin/text/HexExtensionsKt.HEX_DIGITS_TO_DECIMAL:[I
        //    23: iload           code$iv
        //    25: iaload         
        //    26: iflt            38
        //    29: getstatic       kotlin/text/HexExtensionsKt.HEX_DIGITS_TO_DECIMAL:[I
        //    32: iload           code$iv
        //    34: iaload         
        //    35: goto            52
        //    38: aload_3         /* $this$decimalFromHexDigitAt$iv */
        //    39: iload_1         /* index */
        //    40: invokestatic    kotlin/text/HexExtensionsKt.throwInvalidDigitAt:(Ljava/lang/String;I)Ljava/lang/Void;
        //    43: pop            
        //    44: new             Lkotlin/KotlinNothingValueException;
        //    47: dup            
        //    48: invokespecial   kotlin/KotlinNothingValueException.<init>:()V
        //    51: athrow         
        //    52: istore_2        /* high */
        //    53: aload_0         /* $this$parseByteAt */
        //    54: astore          4
        //    56: iload_1         /* index */
        //    57: iconst_1       
        //    58: iadd           
        //    59: istore          index$iv
        //    61: iconst_0       
        //    62: istore          $i$f$decimalFromHexDigitAt
        //    64: aload           $this$decimalFromHexDigitAt$iv
        //    66: iload           index$iv
        //    68: invokevirtual   java/lang/String.charAt:(I)C
        //    71: istore          code$iv
        //    73: iload           code$iv
        //    75: bipush          8
        //    77: iushr          
        //    78: ifne            99
        //    81: getstatic       kotlin/text/HexExtensionsKt.HEX_DIGITS_TO_DECIMAL:[I
        //    84: iload           code$iv
        //    86: iaload         
        //    87: iflt            99
        //    90: getstatic       kotlin/text/HexExtensionsKt.HEX_DIGITS_TO_DECIMAL:[I
        //    93: iload           code$iv
        //    95: iaload         
        //    96: goto            115
        //    99: aload           $this$decimalFromHexDigitAt$iv
        //   101: iload           index$iv
        //   103: invokestatic    kotlin/text/HexExtensionsKt.throwInvalidDigitAt:(Ljava/lang/String;I)Ljava/lang/Void;
        //   106: pop            
        //   107: new             Lkotlin/KotlinNothingValueException;
        //   110: dup            
        //   111: invokespecial   kotlin/KotlinNothingValueException.<init>:()V
        //   114: athrow         
        //   115: istore_3        /* low */
        //   116: iload_2         /* high */
        //   117: iconst_4       
        //   118: ishl           
        //   119: iload_3         /* low */
        //   120: ior            
        //   121: i2b            
        //   122: ireturn        
        //    StackMapTable: 00 04 FF 00 26 00 06 07 00 D3 01 00 07 00 D3 01 01 00 00 4D 01 FF 00 2E 00 08 07 00 D3 01 01 07 00 D3 07 00 D3 01 01 01 00 00 4F 01
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    public static final int parsedByteArrayMaxSize(final int stringLength, final int bytesPerLine, final int bytesPerGroup, final int groupSeparatorLength, final int byteSeparatorLength, final int bytePrefixLength, final int byteSuffixLength) {
        if (stringLength <= 0) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        final long charsPerByte = bytePrefixLength + 2L + byteSuffixLength;
        final long charsPerGroup = charsPerSet(charsPerByte, bytesPerGroup, byteSeparatorLength);
        long charsPerSet;
        if (bytesPerLine <= bytesPerGroup) {
            charsPerSet = charsPerSet(charsPerByte, bytesPerLine, byteSeparatorLength);
        }
        else {
            final int groupsPerLine = bytesPerLine / bytesPerGroup;
            long result = charsPerSet(charsPerGroup, groupsPerLine, groupSeparatorLength);
            final int bytesPerLastGroupInLine = bytesPerLine % bytesPerGroup;
            if (bytesPerLastGroupInLine != 0) {
                result += groupSeparatorLength;
                result += charsPerSet(charsPerByte, bytesPerLastGroupInLine, byteSeparatorLength);
            }
            charsPerSet = result;
        }
        final long charsPerLine = charsPerSet;
        long numberOfChars = stringLength;
        final long wholeLines = wholeElementsPerSet(numberOfChars, charsPerLine, 1);
        numberOfChars -= wholeLines * (charsPerLine + 1L);
        final long wholeGroupsInLastLine = wholeElementsPerSet(numberOfChars, charsPerGroup, groupSeparatorLength);
        numberOfChars -= wholeGroupsInLastLine * (charsPerGroup + groupSeparatorLength);
        final long wholeBytesInLastGroup = wholeElementsPerSet(numberOfChars, charsPerByte, byteSeparatorLength);
        numberOfChars -= wholeBytesInLastGroup * (charsPerByte + byteSeparatorLength);
        final int spare = (numberOfChars > 0L) ? 1 : 0;
        return (int)(wholeLines * bytesPerLine + wholeGroupsInLastLine * bytesPerGroup + wholeBytesInLastGroup + spare);
    }
    
    private static final long charsPerSet(final long charsPerElement, final int elementsPerSet, final int elementSeparatorLength) {
        if (elementsPerSet <= 0) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        return charsPerElement * elementsPerSet + elementSeparatorLength * (elementsPerSet - 1L);
    }
    
    private static final long wholeElementsPerSet(final long charsPerSet, final long charsPerElement, final int elementSeparatorLength) {
        return (charsPerSet <= 0L || charsPerElement <= 0L) ? 0L : ((charsPerSet + elementSeparatorLength) / (charsPerElement + elementSeparatorLength));
    }
    
    private static final int checkNewLineAt(final String $this$checkNewLineAt, final int index, final int endIndex) {
        int n;
        if ($this$checkNewLineAt.charAt(index) == '\r') {
            n = ((index + 1 < endIndex && $this$checkNewLineAt.charAt(index + 1) == '\n') ? (index + 2) : (index + 1));
        }
        else {
            if ($this$checkNewLineAt.charAt(index) != '\n') {
                throw new NumberFormatException("Expected a new line at index " + index + ", but was " + $this$checkNewLineAt.charAt(index));
            }
            n = index + 1;
        }
        return n;
    }
    
    @ExperimentalStdlibApi
    @SinceKotlin(version = "1.9")
    @NotNull
    public static final String toHexString(final byte $this$toHexString, @NotNull final HexFormat format) {
        Intrinsics.checkNotNullParameter(format, "format");
        final String digits = format.getUpperCase() ? "0123456789ABCDEF" : "0123456789abcdef";
        final HexFormat.NumberHexFormat numberFormat = format.getNumber();
        if (numberFormat.isDigitsOnlyAndNoPadding$kotlin_stdlib()) {
            final char[] charArray = new char[2];
            final int value = $this$toHexString;
            charArray[0] = digits.charAt(value >> 4 & 0xF);
            charArray[1] = digits.charAt(value & 0xF);
            return numberFormat.getRemoveLeadingZeros() ? StringsKt__StringsJVMKt.concatToString$default(charArray, RangesKt___RangesKt.coerceAtMost(Integer.numberOfLeadingZeros($this$toHexString & 0xFF) - 24 >> 2, 1), 0, 2, null) : StringsKt__StringsJVMKt.concatToString(charArray);
        }
        return toHexStringImpl($this$toHexString, numberFormat, digits, 8);
    }
    
    @ExperimentalStdlibApi
    @SinceKotlin(version = "1.9")
    public static final byte hexToByte(@NotNull final String $this$hexToByte, @NotNull final HexFormat format) {
        Intrinsics.checkNotNullParameter($this$hexToByte, "<this>");
        Intrinsics.checkNotNullParameter(format, "format");
        return hexToByte($this$hexToByte, 0, $this$hexToByte.length(), format);
    }
    
    @ExperimentalStdlibApi
    private static final byte hexToByte(final String $this$hexToByte, final int startIndex, final int endIndex, final HexFormat format) {
        return (byte)hexToIntImpl($this$hexToByte, startIndex, endIndex, format, 2);
    }
    
    @ExperimentalStdlibApi
    @SinceKotlin(version = "1.9")
    @NotNull
    public static final String toHexString(final short $this$toHexString, @NotNull final HexFormat format) {
        Intrinsics.checkNotNullParameter(format, "format");
        final String digits = format.getUpperCase() ? "0123456789ABCDEF" : "0123456789abcdef";
        final HexFormat.NumberHexFormat numberFormat = format.getNumber();
        if (numberFormat.isDigitsOnlyAndNoPadding$kotlin_stdlib()) {
            final char[] charArray = new char[4];
            final int value = $this$toHexString;
            charArray[0] = digits.charAt(value >> 12 & 0xF);
            charArray[1] = digits.charAt(value >> 8 & 0xF);
            charArray[2] = digits.charAt(value >> 4 & 0xF);
            charArray[3] = digits.charAt(value & 0xF);
            return numberFormat.getRemoveLeadingZeros() ? StringsKt__StringsJVMKt.concatToString$default(charArray, RangesKt___RangesKt.coerceAtMost(Integer.numberOfLeadingZeros($this$toHexString & 0xFFFF) - 16 >> 2, 3), 0, 2, null) : StringsKt__StringsJVMKt.concatToString(charArray);
        }
        return toHexStringImpl($this$toHexString, numberFormat, digits, 16);
    }
    
    @ExperimentalStdlibApi
    @SinceKotlin(version = "1.9")
    public static final short hexToShort(@NotNull final String $this$hexToShort, @NotNull final HexFormat format) {
        Intrinsics.checkNotNullParameter($this$hexToShort, "<this>");
        Intrinsics.checkNotNullParameter(format, "format");
        return hexToShort($this$hexToShort, 0, $this$hexToShort.length(), format);
    }
    
    @ExperimentalStdlibApi
    private static final short hexToShort(final String $this$hexToShort, final int startIndex, final int endIndex, final HexFormat format) {
        return (short)hexToIntImpl($this$hexToShort, startIndex, endIndex, format, 4);
    }
    
    @ExperimentalStdlibApi
    @SinceKotlin(version = "1.9")
    @NotNull
    public static final String toHexString(final int $this$toHexString, @NotNull final HexFormat format) {
        Intrinsics.checkNotNullParameter(format, "format");
        final String digits = format.getUpperCase() ? "0123456789ABCDEF" : "0123456789abcdef";
        final HexFormat.NumberHexFormat numberFormat = format.getNumber();
        if (numberFormat.isDigitsOnlyAndNoPadding$kotlin_stdlib()) {
            final char[] charArray = new char[8];
            final int value = $this$toHexString;
            charArray[0] = digits.charAt(value >> 28 & 0xF);
            charArray[1] = digits.charAt(value >> 24 & 0xF);
            charArray[2] = digits.charAt(value >> 20 & 0xF);
            charArray[3] = digits.charAt(value >> 16 & 0xF);
            charArray[4] = digits.charAt(value >> 12 & 0xF);
            charArray[5] = digits.charAt(value >> 8 & 0xF);
            charArray[6] = digits.charAt(value >> 4 & 0xF);
            charArray[7] = digits.charAt(value & 0xF);
            return numberFormat.getRemoveLeadingZeros() ? StringsKt__StringsJVMKt.concatToString$default(charArray, RangesKt___RangesKt.coerceAtMost(Integer.numberOfLeadingZeros($this$toHexString) >> 2, 7), 0, 2, null) : StringsKt__StringsJVMKt.concatToString(charArray);
        }
        return toHexStringImpl($this$toHexString, numberFormat, digits, 32);
    }
    
    @ExperimentalStdlibApi
    @SinceKotlin(version = "1.9")
    public static final int hexToInt(@NotNull final String $this$hexToInt, @NotNull final HexFormat format) {
        Intrinsics.checkNotNullParameter($this$hexToInt, "<this>");
        Intrinsics.checkNotNullParameter(format, "format");
        return hexToInt($this$hexToInt, 0, $this$hexToInt.length(), format);
    }
    
    @ExperimentalStdlibApi
    private static final int hexToInt(final String $this$hexToInt, final int startIndex, final int endIndex, final HexFormat format) {
        return hexToIntImpl($this$hexToInt, startIndex, endIndex, format, 8);
    }
    
    @ExperimentalStdlibApi
    @SinceKotlin(version = "1.9")
    @NotNull
    public static final String toHexString(final long $this$toHexString, @NotNull final HexFormat format) {
        Intrinsics.checkNotNullParameter(format, "format");
        final String digits = format.getUpperCase() ? "0123456789ABCDEF" : "0123456789abcdef";
        final HexFormat.NumberHexFormat numberFormat = format.getNumber();
        if (numberFormat.isDigitsOnlyAndNoPadding$kotlin_stdlib()) {
            final char[] charArray = new char[16];
            final long value = $this$toHexString;
            charArray[0] = digits.charAt((int)(value >> 60 & 0xFL));
            charArray[1] = digits.charAt((int)(value >> 56 & 0xFL));
            charArray[2] = digits.charAt((int)(value >> 52 & 0xFL));
            charArray[3] = digits.charAt((int)(value >> 48 & 0xFL));
            charArray[4] = digits.charAt((int)(value >> 44 & 0xFL));
            charArray[5] = digits.charAt((int)(value >> 40 & 0xFL));
            charArray[6] = digits.charAt((int)(value >> 36 & 0xFL));
            charArray[7] = digits.charAt((int)(value >> 32 & 0xFL));
            charArray[8] = digits.charAt((int)(value >> 28 & 0xFL));
            charArray[9] = digits.charAt((int)(value >> 24 & 0xFL));
            charArray[10] = digits.charAt((int)(value >> 20 & 0xFL));
            charArray[11] = digits.charAt((int)(value >> 16 & 0xFL));
            charArray[12] = digits.charAt((int)(value >> 12 & 0xFL));
            charArray[13] = digits.charAt((int)(value >> 8 & 0xFL));
            charArray[14] = digits.charAt((int)(value >> 4 & 0xFL));
            charArray[15] = digits.charAt((int)(value & 0xFL));
            return numberFormat.getRemoveLeadingZeros() ? StringsKt__StringsJVMKt.concatToString$default(charArray, RangesKt___RangesKt.coerceAtMost(Long.numberOfLeadingZeros($this$toHexString) >> 2, 15), 0, 2, null) : StringsKt__StringsJVMKt.concatToString(charArray);
        }
        return toHexStringImpl($this$toHexString, numberFormat, digits, 64);
    }
    
    @ExperimentalStdlibApi
    @SinceKotlin(version = "1.9")
    public static final long hexToLong(@NotNull final String $this$hexToLong, @NotNull final HexFormat format) {
        Intrinsics.checkNotNullParameter($this$hexToLong, "<this>");
        Intrinsics.checkNotNullParameter(format, "format");
        return hexToLong($this$hexToLong, 0, $this$hexToLong.length(), format);
    }
    
    @ExperimentalStdlibApi
    public static final long hexToLong(@NotNull final String $this$hexToLong, final int startIndex, final int endIndex, @NotNull final HexFormat format) {
        Intrinsics.checkNotNullParameter($this$hexToLong, "<this>");
        Intrinsics.checkNotNullParameter(format, "format");
        return hexToLongImpl($this$hexToLong, startIndex, endIndex, format, 16);
    }
    
    @ExperimentalStdlibApi
    private static final String toHexStringImpl(final long $this$toHexStringImpl, final HexFormat.NumberHexFormat numberFormat, final String digits, final int bits) {
        if ((bits & 0x3) != 0x0) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        final long value = $this$toHexStringImpl;
        final int typeHexLength = bits >> 2;
        final int minLength = numberFormat.getMinLength();
        final int pads = RangesKt___RangesKt.coerceAtLeast(minLength - typeHexLength, 0);
        final String prefix = numberFormat.getPrefix();
        final String suffix = numberFormat.getSuffix();
        boolean removeZeros = false;
        removeZeros = numberFormat.getRemoveLeadingZeros();
        final long formatLength = prefix.length() + (long)pads + typeHexLength + suffix.length();
        final char[] charArray = new char[checkFormatLength(formatLength)];
        int charIndex = 0;
        charIndex = toCharArrayIfNotEmpty(prefix, charArray, 0);
        if (pads > 0) {
            ArraysKt___ArraysJvmKt.fill(charArray, digits.charAt(0), charIndex, charIndex + pads);
            charIndex += pads;
        }
        int shift = 0;
        shift = bits;
        for (int i = 0; i < typeHexLength; ++i) {
            final int it = i;
            final int n = 0;
            shift -= 4;
            final int decimal = (int)(value >> shift & 0xFL);
            removeZeros = (removeZeros && decimal == 0 && shift >> 2 >= minLength);
            if (!removeZeros) {
                final char[] array = charArray;
                final int n2 = charIndex;
                charIndex = n2 + 1;
                array[n2] = digits.charAt(decimal);
            }
        }
        charIndex = toCharArrayIfNotEmpty(suffix, charArray, charIndex);
        return (charIndex == charArray.length) ? StringsKt__StringsJVMKt.concatToString(charArray) : StringsKt__StringsJVMKt.concatToString$default(charArray, 0, charIndex, 1, null);
    }
    
    private static final int toCharArrayIfNotEmpty(final String $this$toCharArrayIfNotEmpty, final char[] destination, final int destinationOffset) {
        switch ($this$toCharArrayIfNotEmpty.length()) {
            case 0: {
                break;
            }
            case 1: {
                destination[destinationOffset] = $this$toCharArrayIfNotEmpty.charAt(0);
                break;
            }
            default: {
                final int srcBegin = 0;
                final int length = $this$toCharArrayIfNotEmpty.length();
                Intrinsics.checkNotNull($this$toCharArrayIfNotEmpty, "null cannot be cast to non-null type java.lang.String");
                $this$toCharArrayIfNotEmpty.getChars(srcBegin, length, destination, destinationOffset);
                break;
            }
        }
        return destinationOffset + $this$toCharArrayIfNotEmpty.length();
    }
    
    @ExperimentalStdlibApi
    private static final int hexToIntImpl(final String $this$hexToIntImpl, final int startIndex, final int endIndex, final HexFormat format, final int typeHexLength) {
        AbstractList.Companion.checkBoundsIndexes$kotlin_stdlib(startIndex, endIndex, $this$hexToIntImpl.length());
        final HexFormat.NumberHexFormat numberFormat = format.getNumber();
        if (numberFormat.isDigitsOnly$kotlin_stdlib()) {
            checkNumberOfDigits($this$hexToIntImpl, startIndex, endIndex, typeHexLength);
            return parseInt($this$hexToIntImpl, startIndex, endIndex);
        }
        final String prefix = numberFormat.getPrefix();
        final String suffix = numberFormat.getSuffix();
        checkPrefixSuffixNumberOfDigits($this$hexToIntImpl, startIndex, endIndex, prefix, suffix, numberFormat.getIgnoreCase$kotlin_stdlib(), typeHexLength);
        return parseInt($this$hexToIntImpl, startIndex + prefix.length(), endIndex - suffix.length());
    }
    
    @ExperimentalStdlibApi
    private static final long hexToLongImpl(final String $this$hexToLongImpl, final int startIndex, final int endIndex, final HexFormat format, final int typeHexLength) {
        AbstractList.Companion.checkBoundsIndexes$kotlin_stdlib(startIndex, endIndex, $this$hexToLongImpl.length());
        final HexFormat.NumberHexFormat numberFormat = format.getNumber();
        if (numberFormat.isDigitsOnly$kotlin_stdlib()) {
            checkNumberOfDigits($this$hexToLongImpl, startIndex, endIndex, typeHexLength);
            return parseLong($this$hexToLongImpl, startIndex, endIndex);
        }
        final String prefix = numberFormat.getPrefix();
        final String suffix = numberFormat.getSuffix();
        checkPrefixSuffixNumberOfDigits($this$hexToLongImpl, startIndex, endIndex, prefix, suffix, numberFormat.getIgnoreCase$kotlin_stdlib(), typeHexLength);
        return parseLong($this$hexToLongImpl, startIndex + prefix.length(), endIndex - suffix.length());
    }
    
    private static final void checkPrefixSuffixNumberOfDigits(final String $this$checkPrefixSuffixNumberOfDigits, final int startIndex, final int endIndex, final String prefix, final String suffix, final boolean ignoreCase, final int typeHexLength) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: iload_1         /* startIndex */
        //     2: isub           
        //     3: aload_3         /* prefix */
        //     4: invokevirtual   java/lang/String.length:()I
        //     7: isub           
        //     8: aload           suffix
        //    10: invokevirtual   java/lang/String.length:()I
        //    13: if_icmpgt       25
        //    16: aload_0         /* $this$checkPrefixSuffixNumberOfDigits */
        //    17: iload_1         /* startIndex */
        //    18: iload_2         /* endIndex */
        //    19: aload_3         /* prefix */
        //    20: aload           suffix
        //    22: invokestatic    kotlin/text/HexExtensionsKt.throwInvalidPrefixSuffix:(Ljava/lang/String;IILjava/lang/String;Ljava/lang/String;)V
        //    25: aload_0         /* $this$checkPrefixSuffixNumberOfDigits */
        //    26: astore          8
        //    28: ldc_w           "prefix"
        //    31: astore          partName$iv
        //    33: iconst_0       
        //    34: istore          $i$f$checkContainsAt
        //    36: aload_3         /* prefix */
        //    37: checkcast       Ljava/lang/CharSequence;
        //    40: invokeinterface java/lang/CharSequence.length:()I
        //    45: ifne            52
        //    48: iconst_1       
        //    49: goto            53
        //    52: iconst_0       
        //    53: ifeq            60
        //    56: iload_1         /* startIndex */
        //    57: goto            126
        //    60: iconst_0       
        //    61: istore          i$iv
        //    63: aload_3         /* prefix */
        //    64: checkcast       Ljava/lang/CharSequence;
        //    67: invokeinterface java/lang/CharSequence.length:()I
        //    72: istore          12
        //    74: iload           i$iv
        //    76: iload           12
        //    78: if_icmpge       120
        //    81: aload_3         /* prefix */
        //    82: iload           i$iv
        //    84: invokevirtual   java/lang/String.charAt:(I)C
        //    87: aload           $this$checkContainsAt$iv
        //    89: iload_1         /* startIndex */
        //    90: iload           i$iv
        //    92: iadd           
        //    93: invokevirtual   java/lang/String.charAt:(I)C
        //    96: iload           ignoreCase
        //    98: invokestatic    kotlin/text/CharsKt.equals:(CCZ)Z
        //   101: ifne            114
        //   104: aload           $this$checkContainsAt$iv
        //   106: iload_1         /* startIndex */
        //   107: iload_2         /* endIndex */
        //   108: aload_3         /* prefix */
        //   109: aload           partName$iv
        //   111: invokestatic    kotlin/text/HexExtensionsKt.throwNotContainedAt:(Ljava/lang/String;IILjava/lang/String;Ljava/lang/String;)V
        //   114: iinc            i$iv, 1
        //   117: goto            74
        //   120: iload_1         /* startIndex */
        //   121: aload_3         /* prefix */
        //   122: invokevirtual   java/lang/String.length:()I
        //   125: iadd           
        //   126: istore          digitsStartIndex
        //   128: iload_2         /* endIndex */
        //   129: aload           suffix
        //   131: invokevirtual   java/lang/String.length:()I
        //   134: isub           
        //   135: istore          digitsEndIndex
        //   137: aload_0         /* $this$checkPrefixSuffixNumberOfDigits */
        //   138: astore          9
        //   140: ldc_w           "suffix"
        //   143: astore          partName$iv
        //   145: iconst_0       
        //   146: istore          $i$f$checkContainsAt
        //   148: aload           suffix
        //   150: checkcast       Ljava/lang/CharSequence;
        //   153: invokeinterface java/lang/CharSequence.length:()I
        //   158: ifne            165
        //   161: iconst_1       
        //   162: goto            166
        //   165: iconst_0       
        //   166: ifne            243
        //   169: iconst_0       
        //   170: istore          i$iv
        //   172: aload           suffix
        //   174: checkcast       Ljava/lang/CharSequence;
        //   177: invokeinterface java/lang/CharSequence.length:()I
        //   182: istore          13
        //   184: iload           i$iv
        //   186: iload           13
        //   188: if_icmpge       234
        //   191: aload           suffix
        //   193: iload           i$iv
        //   195: invokevirtual   java/lang/String.charAt:(I)C
        //   198: aload           $this$checkContainsAt$iv
        //   200: iload           digitsEndIndex
        //   202: iload           i$iv
        //   204: iadd           
        //   205: invokevirtual   java/lang/String.charAt:(I)C
        //   208: iload           ignoreCase
        //   210: invokestatic    kotlin/text/CharsKt.equals:(CCZ)Z
        //   213: ifne            228
        //   216: aload           $this$checkContainsAt$iv
        //   218: iload           digitsEndIndex
        //   220: iload_2         /* endIndex */
        //   221: aload           suffix
        //   223: aload           partName$iv
        //   225: invokestatic    kotlin/text/HexExtensionsKt.throwNotContainedAt:(Ljava/lang/String;IILjava/lang/String;Ljava/lang/String;)V
        //   228: iinc            i$iv, 1
        //   231: goto            184
        //   234: iload           digitsEndIndex
        //   236: aload           suffix
        //   238: invokevirtual   java/lang/String.length:()I
        //   241: iadd           
        //   242: pop            
        //   243: aload_0         /* $this$checkPrefixSuffixNumberOfDigits */
        //   244: iload           digitsStartIndex
        //   246: iload           digitsEndIndex
        //   248: iload           typeHexLength
        //   250: invokestatic    kotlin/text/HexExtensionsKt.checkNumberOfDigits:(Ljava/lang/String;III)V
        //   253: return         
        //    StackMapTable: 00 0E 19 FF 00 1A 00 0B 07 00 D3 01 01 07 00 D3 07 00 D3 01 01 00 07 00 D3 07 00 D3 01 00 00 40 01 06 FD 00 0D 01 01 27 05 FF 00 05 00 0B 07 00 D3 01 01 07 00 D3 07 00 D3 01 01 00 07 00 D3 07 00 D3 01 00 01 01 FF 00 26 00 0C 07 00 D3 01 01 07 00 D3 07 00 D3 01 01 01 01 07 00 D3 07 00 D3 01 00 00 40 01 FD 00 11 01 01 2B 05 F9 00 08
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    private static final void checkNumberOfDigits(final String $this$checkNumberOfDigits, final int startIndex, final int endIndex, final int typeHexLength) {
        final int digits = endIndex - startIndex;
        if (digits < 1) {
            throwInvalidNumberOfDigits($this$checkNumberOfDigits, startIndex, endIndex, "at least", 1);
        }
        else if (digits > typeHexLength) {
            checkZeroDigits($this$checkNumberOfDigits, startIndex, startIndex + digits - typeHexLength);
        }
    }
    
    private static final void checkZeroDigits(final String $this$checkZeroDigits, final int startIndex, final int endIndex) {
        for (int index = startIndex; index < endIndex; ++index) {
            if ($this$checkZeroDigits.charAt(index) != '0') {
                throw new NumberFormatException("Expected the hexadecimal digit '0' at index " + index + ", but was '" + $this$checkZeroDigits.charAt(index) + "'.\nThe result won't fit the type being parsed.");
            }
        }
    }
    
    private static final int parseInt(final String $this$parseInt, final int startIndex, final int endIndex) {
        int result = 0;
        for (int i = startIndex; i < endIndex; ++i) {
            final int n = result << 4;
            final String $this$decimalFromHexDigitAt$iv = $this$parseInt;
            final int $i$f$decimalFromHexDigitAt = 0;
            final int code$iv = $this$decimalFromHexDigitAt$iv.charAt(i);
            if (code$iv >>> 8 != 0 || HexExtensionsKt.HEX_DIGITS_TO_DECIMAL[code$iv] < 0) {
                throwInvalidDigitAt($this$decimalFromHexDigitAt$iv, i);
                throw new KotlinNothingValueException();
            }
            result = (n | HexExtensionsKt.HEX_DIGITS_TO_DECIMAL[code$iv]);
        }
        return result;
    }
    
    private static final long parseLong(final String $this$parseLong, final int startIndex, final int endIndex) {
        long result = 0L;
        for (int i = startIndex; i < endIndex; ++i) {
            final long n = result << 4;
            final String $this$longDecimalFromHexDigitAt$iv = $this$parseLong;
            final int $i$f$longDecimalFromHexDigitAt = 0;
            final int code$iv = $this$longDecimalFromHexDigitAt$iv.charAt(i);
            if (code$iv >>> 8 != 0 || HexExtensionsKt.HEX_DIGITS_TO_LONG_DECIMAL[code$iv] < 0L) {
                throwInvalidDigitAt($this$longDecimalFromHexDigitAt$iv, i);
                throw new KotlinNothingValueException();
            }
            result = (n | HexExtensionsKt.HEX_DIGITS_TO_LONG_DECIMAL[code$iv]);
        }
        return result;
    }
    
    private static final int checkContainsAt(final String $this$checkContainsAt, final int index, final int endIndex, final String part, final boolean ignoreCase, final String partName) {
        final int $i$f$checkContainsAt = 0;
        if (part.length() == 0) {
            return index;
        }
        for (int i = 0; i < part.length(); ++i) {
            if (!CharsKt__CharKt.equals(part.charAt(i), $this$checkContainsAt.charAt(index + i), ignoreCase)) {
                throwNotContainedAt($this$checkContainsAt, index, endIndex, part, partName);
            }
        }
        return index + part.length();
    }
    
    private static final int decimalFromHexDigitAt(final String $this$decimalFromHexDigitAt, final int index) {
        final int $i$f$decimalFromHexDigitAt = 0;
        final int code = $this$decimalFromHexDigitAt.charAt(index);
        if (code >>> 8 == 0 && HexExtensionsKt.HEX_DIGITS_TO_DECIMAL[code] >= 0) {
            return HexExtensionsKt.HEX_DIGITS_TO_DECIMAL[code];
        }
        throwInvalidDigitAt($this$decimalFromHexDigitAt, index);
        throw new KotlinNothingValueException();
    }
    
    private static final long longDecimalFromHexDigitAt(final String $this$longDecimalFromHexDigitAt, final int index) {
        final int $i$f$longDecimalFromHexDigitAt = 0;
        final int code = $this$longDecimalFromHexDigitAt.charAt(index);
        if (code >>> 8 == 0 && HexExtensionsKt.HEX_DIGITS_TO_LONG_DECIMAL[code] >= 0L) {
            return HexExtensionsKt.HEX_DIGITS_TO_LONG_DECIMAL[code];
        }
        throwInvalidDigitAt($this$longDecimalFromHexDigitAt, index);
        throw new KotlinNothingValueException();
    }
    
    private static final void throwInvalidNumberOfDigits(final String $this$throwInvalidNumberOfDigits, final int startIndex, final int endIndex, final String specifier, final int expected) {
        Intrinsics.checkNotNull($this$throwInvalidNumberOfDigits, "null cannot be cast to non-null type java.lang.String");
        final String substring2 = $this$throwInvalidNumberOfDigits.substring(startIndex, endIndex);
        Intrinsics.checkNotNullExpressionValue(substring2, "substring(...)");
        final String substring = substring2;
        throw new NumberFormatException("Expected " + specifier + ' ' + expected + " hexadecimal digits at index " + startIndex + ", but was \"" + substring + "\" of length " + (endIndex - startIndex));
    }
    
    private static final void throwNotContainedAt(final String $this$throwNotContainedAt, final int index, final int endIndex, final String part, final String partName) {
        final int coerceAtMost = RangesKt___RangesKt.coerceAtMost(index + part.length(), endIndex);
        Intrinsics.checkNotNull($this$throwNotContainedAt, "null cannot be cast to non-null type java.lang.String");
        final String substring2 = $this$throwNotContainedAt.substring(index, coerceAtMost);
        Intrinsics.checkNotNullExpressionValue(substring2, "substring(...)");
        final String substring = substring2;
        throw new NumberFormatException("Expected " + partName + " \"" + part + "\" at index " + index + ", but was " + substring);
    }
    
    private static final void throwInvalidPrefixSuffix(final String $this$throwInvalidPrefixSuffix, final int startIndex, final int endIndex, final String prefix, final String suffix) {
        Intrinsics.checkNotNull($this$throwInvalidPrefixSuffix, "null cannot be cast to non-null type java.lang.String");
        final String substring2 = $this$throwInvalidPrefixSuffix.substring(startIndex, endIndex);
        Intrinsics.checkNotNullExpressionValue(substring2, "substring(...)");
        final String substring = substring2;
        throw new NumberFormatException("Expected a hexadecimal number with prefix \"" + prefix + "\" and suffix \"" + suffix + "\", but was " + substring);
    }
    
    private static final Void throwInvalidDigitAt(final String $this$throwInvalidDigitAt, final int index) {
        throw new NumberFormatException("Expected a hexadecimal digit at index " + index + ", but was " + $this$throwInvalidDigitAt.charAt(index));
    }
    
    static {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: istore_0       
        //     2: sipush          256
        //     5: newarray        I
        //     7: astore_1       
        //     8: iload_0        
        //     9: sipush          256
        //    12: if_icmpge       47
        //    15: iload_0        
        //    16: istore_2       
        //    17: aload_1        
        //    18: iload_2        
        //    19: ldc             "0123456789abcdef"
        //    21: iload_2        
        //    22: iconst_4       
        //    23: ishr           
        //    24: invokevirtual   java/lang/String.charAt:(I)C
        //    27: bipush          8
        //    29: ishl           
        //    30: ldc             "0123456789abcdef"
        //    32: iload_2        
        //    33: bipush          15
        //    35: iand           
        //    36: invokevirtual   java/lang/String.charAt:(I)C
        //    39: ior            
        //    40: iastore        
        //    41: iinc            0, 1
        //    44: goto            8
        //    47: aload_1        
        //    48: putstatic       kotlin/text/HexExtensionsKt.BYTE_TO_LOWER_CASE_HEX_DIGITS:[I
        //    51: iconst_0       
        //    52: istore_0       
        //    53: sipush          256
        //    56: newarray        I
        //    58: astore_1       
        //    59: iload_0        
        //    60: sipush          256
        //    63: if_icmpge       98
        //    66: iload_0        
        //    67: istore_2       
        //    68: aload_1        
        //    69: iload_2        
        //    70: ldc             "0123456789ABCDEF"
        //    72: iload_2        
        //    73: iconst_4       
        //    74: ishr           
        //    75: invokevirtual   java/lang/String.charAt:(I)C
        //    78: bipush          8
        //    80: ishl           
        //    81: ldc             "0123456789ABCDEF"
        //    83: iload_2        
        //    84: bipush          15
        //    86: iand           
        //    87: invokevirtual   java/lang/String.charAt:(I)C
        //    90: ior            
        //    91: iastore        
        //    92: iinc            0, 1
        //    95: goto            59
        //    98: aload_1        
        //    99: putstatic       kotlin/text/HexExtensionsKt.BYTE_TO_UPPER_CASE_HEX_DIGITS:[I
        //   102: iconst_0       
        //   103: istore_0       
        //   104: sipush          256
        //   107: newarray        I
        //   109: astore_1       
        //   110: iload_0        
        //   111: sipush          256
        //   114: if_icmpge       129
        //   117: iload_0        
        //   118: istore_2       
        //   119: aload_1        
        //   120: iload_2        
        //   121: iconst_m1      
        //   122: iastore        
        //   123: iinc            0, 1
        //   126: goto            110
        //   129: aload_1        
        //   130: astore_0       
        //   131: aload_0        
        //   132: astore_1        /* $this$HEX_DIGITS_TO_DECIMAL_u24lambda_u242 */
        //   133: iconst_0       
        //   134: istore_2        /* $i$a$-apply-HexExtensionsKt$HEX_DIGITS_TO_DECIMAL$2 */
        //   135: ldc             "0123456789abcdef"
        //   137: checkcast       Ljava/lang/CharSequence;
        //   140: astore_3        /* $this$forEachIndexed$iv */
        //   141: iconst_0       
        //   142: istore          $i$f$forEachIndexed
        //   144: iconst_0       
        //   145: istore          index$iv
        //   147: iconst_0       
        //   148: istore          6
        //   150: iload           6
        //   152: aload_3         /* $this$forEachIndexed$iv */
        //   153: invokeinterface java/lang/CharSequence.length:()I
        //   158: if_icmpge       198
        //   161: aload_3         /* $this$forEachIndexed$iv */
        //   162: iload           6
        //   164: invokeinterface java/lang/CharSequence.charAt:(I)C
        //   169: istore          item$iv
        //   171: iload           index$iv
        //   173: iinc            index$iv, 1
        //   176: iload           item$iv
        //   178: istore          8
        //   180: istore          index
        //   182: iconst_0       
        //   183: istore          $i$a$-forEachIndexed-HexExtensionsKt$HEX_DIGITS_TO_DECIMAL$2$1
        //   185: aload_1         /* $this$HEX_DIGITS_TO_DECIMAL_u24lambda_u242 */
        //   186: iload           char
        //   188: iload           index
        //   190: iastore        
        //   191: nop            
        //   192: iinc            6, 1
        //   195: goto            150
        //   198: nop            
        //   199: ldc             "0123456789ABCDEF"
        //   201: checkcast       Ljava/lang/CharSequence;
        //   204: astore_3        /* $this$forEachIndexed$iv */
        //   205: iconst_0       
        //   206: istore          $i$f$forEachIndexed
        //   208: iconst_0       
        //   209: istore          index$iv
        //   211: iconst_0       
        //   212: istore          6
        //   214: iload           6
        //   216: aload_3         /* $this$forEachIndexed$iv */
        //   217: invokeinterface java/lang/CharSequence.length:()I
        //   222: if_icmpge       262
        //   225: aload_3         /* $this$forEachIndexed$iv */
        //   226: iload           6
        //   228: invokeinterface java/lang/CharSequence.charAt:(I)C
        //   233: istore          item$iv
        //   235: iload           index$iv
        //   237: iinc            index$iv, 1
        //   240: iload           item$iv
        //   242: istore          8
        //   244: istore          index
        //   246: iconst_0       
        //   247: istore          $i$a$-forEachIndexed-HexExtensionsKt$HEX_DIGITS_TO_DECIMAL$2$2
        //   249: aload_1         /* $this$HEX_DIGITS_TO_DECIMAL_u24lambda_u242 */
        //   250: iload           char
        //   252: iload           index
        //   254: iastore        
        //   255: nop            
        //   256: iinc            6, 1
        //   259: goto            214
        //   262: nop            
        //   263: nop            
        //   264: aload_0        
        //   265: putstatic       kotlin/text/HexExtensionsKt.HEX_DIGITS_TO_DECIMAL:[I
        //   268: iconst_0       
        //   269: istore_0       
        //   270: sipush          256
        //   273: newarray        J
        //   275: astore_1       
        //   276: iload_0        
        //   277: sipush          256
        //   280: if_icmpge       297
        //   283: iload_0        
        //   284: istore_2       
        //   285: aload_1        
        //   286: iload_2        
        //   287: ldc2_w          -1
        //   290: lastore        
        //   291: iinc            0, 1
        //   294: goto            276
        //   297: aload_1        
        //   298: astore_0       
        //   299: aload_0        
        //   300: astore_1        /* $this$HEX_DIGITS_TO_LONG_DECIMAL_u24lambda_u245 */
        //   301: iconst_0       
        //   302: istore_2        /* $i$a$-apply-HexExtensionsKt$HEX_DIGITS_TO_LONG_DECIMAL$2 */
        //   303: ldc             "0123456789abcdef"
        //   305: checkcast       Ljava/lang/CharSequence;
        //   308: astore_3        /* $this$forEachIndexed$iv */
        //   309: iconst_0       
        //   310: istore          $i$f$forEachIndexed
        //   312: iconst_0       
        //   313: istore          index$iv
        //   315: iconst_0       
        //   316: istore          6
        //   318: iload           6
        //   320: aload_3         /* $this$forEachIndexed$iv */
        //   321: invokeinterface java/lang/CharSequence.length:()I
        //   326: if_icmpge       367
        //   329: aload_3         /* $this$forEachIndexed$iv */
        //   330: iload           6
        //   332: invokeinterface java/lang/CharSequence.charAt:(I)C
        //   337: istore          item$iv
        //   339: iload           index$iv
        //   341: iinc            index$iv, 1
        //   344: iload           item$iv
        //   346: istore          8
        //   348: istore          index
        //   350: iconst_0       
        //   351: istore          $i$a$-forEachIndexed-HexExtensionsKt$HEX_DIGITS_TO_LONG_DECIMAL$2$1
        //   353: aload_1         /* $this$HEX_DIGITS_TO_LONG_DECIMAL_u24lambda_u245 */
        //   354: iload           char
        //   356: iload           index
        //   358: i2l            
        //   359: lastore        
        //   360: nop            
        //   361: iinc            6, 1
        //   364: goto            318
        //   367: nop            
        //   368: ldc             "0123456789ABCDEF"
        //   370: checkcast       Ljava/lang/CharSequence;
        //   373: astore_3        /* $this$forEachIndexed$iv */
        //   374: iconst_0       
        //   375: istore          $i$f$forEachIndexed
        //   377: iconst_0       
        //   378: istore          index$iv
        //   380: iconst_0       
        //   381: istore          6
        //   383: iload           6
        //   385: aload_3         /* $this$forEachIndexed$iv */
        //   386: invokeinterface java/lang/CharSequence.length:()I
        //   391: if_icmpge       432
        //   394: aload_3         /* $this$forEachIndexed$iv */
        //   395: iload           6
        //   397: invokeinterface java/lang/CharSequence.charAt:(I)C
        //   402: istore          item$iv
        //   404: iload           index$iv
        //   406: iinc            index$iv, 1
        //   409: iload           item$iv
        //   411: istore          8
        //   413: istore          index
        //   415: iconst_0       
        //   416: istore          $i$a$-forEachIndexed-HexExtensionsKt$HEX_DIGITS_TO_LONG_DECIMAL$2$2
        //   418: aload_1         /* $this$HEX_DIGITS_TO_LONG_DECIMAL_u24lambda_u245 */
        //   419: iload           char
        //   421: iload           index
        //   423: i2l            
        //   424: lastore        
        //   425: nop            
        //   426: iinc            6, 1
        //   429: goto            383
        //   432: nop            
        //   433: nop            
        //   434: aload_0        
        //   435: putstatic       kotlin/text/HexExtensionsKt.HEX_DIGITS_TO_LONG_DECIMAL:[J
        //   438: return         
        //    StackMapTable: 00 10 FD 00 08 01 07 00 B7 26 0B 26 0B 12 FF 00 14 00 07 07 00 B7 07 00 B7 01 07 01 6D 01 01 01 00 00 2F 0F 2F FF 00 0D 00 07 01 07 02 A9 01 07 01 6D 01 01 01 00 00 14 FF 00 14 00 07 07 02 A9 07 02 A9 01 07 01 6D 01 01 01 00 00 30 0F 30
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
}
