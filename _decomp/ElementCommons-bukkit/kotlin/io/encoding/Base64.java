// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.io.encoding;

import kotlin.enums.EnumEntriesKt;
import kotlin.enums.EnumEntries;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.collections.AbstractList;
import java.nio.charset.Charset;
import kotlin.text.Charsets;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import kotlin.SinceKotlin;
import kotlin.Metadata;

@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { "\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\r\n\u0002\b\u0013\n\u0002\u0010\u0002\n\u0002\b\t\b\u0017\u0018\u0000 >2\u00020\u0001:\u0002=>B!\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\u000e\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u0006H\u0007J\"\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00112\b\b\u0002\u0010\u0013\u001a\u00020\u00142\b\b\u0002\u0010\u0015\u001a\u00020\u0014J4\u0010\u0016\u001a\u00020\u00142\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0017\u001a\u00020\u00112\b\b\u0002\u0010\u0018\u001a\u00020\u00142\b\b\u0002\u0010\u0013\u001a\u00020\u00142\b\b\u0002\u0010\u0015\u001a\u00020\u0014J\"\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u0012\u001a\u00020\u00112\b\b\u0002\u0010\u0013\u001a\u00020\u00142\b\b\u0002\u0010\u0015\u001a\u00020\u0014J=\u0010\u001b\u001a\u0002H\u001c\"\f\b\u0000\u0010\u001c*\u00060\u001dj\u0002`\u001e2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0017\u001a\u0002H\u001c2\b\b\u0002\u0010\u0013\u001a\u00020\u00142\b\b\u0002\u0010\u0015\u001a\u00020\u0014¢\u0006\u0002\u0010\u001fJ\"\u0010 \u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00112\b\b\u0002\u0010\u0013\u001a\u00020\u00142\b\b\u0002\u0010\u0015\u001a\u00020\u0014J4\u0010!\u001a\u00020\u00142\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0017\u001a\u00020\u00112\b\b\u0002\u0010\u0018\u001a\u00020\u00142\b\b\u0002\u0010\u0013\u001a\u00020\u00142\b\b\u0002\u0010\u0015\u001a\u00020\u0014J\"\u0010 \u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\"2\b\b\u0002\u0010\u0013\u001a\u00020\u00142\b\b\u0002\u0010\u0015\u001a\u00020\u0014J4\u0010!\u001a\u00020\u00142\u0006\u0010\u0012\u001a\u00020\"2\u0006\u0010\u0017\u001a\u00020\u00112\b\b\u0002\u0010\u0018\u001a\u00020\u00142\b\b\u0002\u0010\u0013\u001a\u00020\u00142\b\b\u0002\u0010\u0015\u001a\u00020\u0014J%\u0010#\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0014H\u0000¢\u0006\u0002\b$J5\u0010%\u001a\u00020\u00142\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0017\u001a\u00020\u00112\u0006\u0010\u0018\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0014H\u0000¢\u0006\u0002\b&J\u0015\u0010'\u001a\u00020\u00142\u0006\u0010(\u001a\u00020\u0014H\u0000¢\u0006\u0002\b)J\b\u0010*\u001a\u00020\u0003H\u0002J0\u0010+\u001a\u00020\u00142\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0017\u001a\u00020\u00112\u0006\u0010\u0018\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0014H\u0002J%\u0010,\u001a\u00020\u00142\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0014H\u0000¢\u0006\u0002\b-J%\u0010.\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\"2\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0014H\u0000¢\u0006\u0002\b/J\u0015\u00100\u001a\u00020\u001a2\u0006\u0010\u0012\u001a\u00020\u0011H\u0000¢\u0006\u0002\b1J(\u00102\u001a\u00020\u00142\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u00103\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u00104\u001a\u00020\u0014H\u0002J\u0010\u00105\u001a\u0002062\u0006\u00103\u001a\u00020\u0014H\u0002J \u00107\u001a\u00020\u00142\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0014H\u0002J%\u00108\u001a\u0002062\u0006\u0010(\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0014H\u0000¢\u0006\u0002\b9J \u0010:\u001a\u0002062\u0006\u0010;\u001a\u00020\u00142\u0006\u0010\u0018\u001a\u00020\u00142\u0006\u0010<\u001a\u00020\u0014H\u0002R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0014\u0010\u0004\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0014\u0010\u0005\u001a\u00020\u0006X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006?" }, d2 = { "Lkotlin/io/encoding/Base64;", "", "isUrlSafe", "", "isMimeScheme", "paddingOption", "Lkotlin/io/encoding/Base64$PaddingOption;", "<init>", "(ZZLkotlin/io/encoding/Base64$PaddingOption;)V", "isUrlSafe$kotlin_stdlib", "()Z", "isMimeScheme$kotlin_stdlib", "getPaddingOption$kotlin_stdlib", "()Lkotlin/io/encoding/Base64$PaddingOption;", "withPadding", "option", "encodeToByteArray", "", "source", "startIndex", "", "endIndex", "encodeIntoByteArray", "destination", "destinationOffset", "encode", "", "encodeToAppendable", "A", "Ljava/lang/Appendable;", "Lkotlin/text/Appendable;", "([BLjava/lang/Appendable;II)Ljava/lang/Appendable;", "decode", "decodeIntoByteArray", "", "encodeToByteArrayImpl", "encodeToByteArrayImpl$kotlin_stdlib", "encodeIntoByteArrayImpl", "encodeIntoByteArrayImpl$kotlin_stdlib", "encodeSize", "sourceSize", "encodeSize$kotlin_stdlib", "shouldPadOnEncode", "decodeImpl", "decodeSize", "decodeSize$kotlin_stdlib", "charsToBytesImpl", "charsToBytesImpl$kotlin_stdlib", "bytesToStringImpl", "bytesToStringImpl$kotlin_stdlib", "handlePaddingSymbol", "padIndex", "byteStart", "checkPaddingIsAllowed", "", "skipIllegalSymbolsIfMime", "checkSourceBounds", "checkSourceBounds$kotlin_stdlib", "checkDestinationBounds", "destinationSize", "capacityNeeded", "PaddingOption", "Default", "kotlin-stdlib" })
@SinceKotlin(version = "1.8")
@ExperimentalEncodingApi
public class Base64
{
    @NotNull
    public static final Default Default;
    private final boolean isUrlSafe;
    private final boolean isMimeScheme;
    @NotNull
    private final PaddingOption paddingOption;
    private static final int bitsPerByte = 8;
    private static final int bitsPerSymbol = 6;
    public static final int bytesPerGroup = 3;
    public static final int symbolsPerGroup = 4;
    public static final byte padSymbol = 61;
    public static final int mimeLineLength = 76;
    private static final int mimeGroupsPerLine = 19;
    @NotNull
    private static final byte[] mimeLineSeparatorSymbols;
    @NotNull
    private static final Base64 UrlSafe;
    @NotNull
    private static final Base64 Mime;
    
    private Base64(final boolean isUrlSafe, final boolean isMimeScheme, final PaddingOption paddingOption) {
        this.isUrlSafe = isUrlSafe;
        this.isMimeScheme = isMimeScheme;
        this.paddingOption = paddingOption;
        if (this.isUrlSafe && this.isMimeScheme) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
    }
    
    public final boolean isUrlSafe$kotlin_stdlib() {
        return this.isUrlSafe;
    }
    
    public final boolean isMimeScheme$kotlin_stdlib() {
        return this.isMimeScheme;
    }
    
    @NotNull
    public final PaddingOption getPaddingOption$kotlin_stdlib() {
        return this.paddingOption;
    }
    
    @SinceKotlin(version = "2.0")
    @NotNull
    public final Base64 withPadding(@NotNull final PaddingOption option) {
        Intrinsics.checkNotNullParameter(option, "option");
        return (this.paddingOption == option) ? this : new Base64(this.isUrlSafe, this.isMimeScheme, option);
    }
    
    @NotNull
    public final byte[] encodeToByteArray(@NotNull final byte[] source, final int startIndex, final int endIndex) {
        Intrinsics.checkNotNullParameter(source, "source");
        return this.encodeToByteArrayImpl$kotlin_stdlib(source, startIndex, endIndex);
    }
    
    public final int encodeIntoByteArray(@NotNull final byte[] source, @NotNull final byte[] destination, final int destinationOffset, final int startIndex, final int endIndex) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(destination, "destination");
        return this.encodeIntoByteArrayImpl$kotlin_stdlib(source, destination, destinationOffset, startIndex, endIndex);
    }
    
    @NotNull
    public final String encode(@NotNull final byte[] source, final int startIndex, final int endIndex) {
        Intrinsics.checkNotNullParameter(source, "source");
        return new String(this.encodeToByteArrayImpl$kotlin_stdlib(source, startIndex, endIndex), Charsets.ISO_8859_1);
    }
    
    @NotNull
    public final <A extends Appendable> A encodeToAppendable(@NotNull final byte[] source, @NotNull final A destination, final int startIndex, final int endIndex) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(destination, "destination");
        final String stringResult = new String(this.encodeToByteArrayImpl$kotlin_stdlib(source, startIndex, endIndex), Charsets.ISO_8859_1);
        destination.append(stringResult);
        return destination;
    }
    
    @NotNull
    public final byte[] decode(@NotNull final byte[] source, final int startIndex, final int endIndex) {
        Intrinsics.checkNotNullParameter(source, "source");
        this.checkSourceBounds$kotlin_stdlib(source.length, startIndex, endIndex);
        final int decodeSize = this.decodeSize$kotlin_stdlib(source, startIndex, endIndex);
        final byte[] destination = new byte[decodeSize];
        final int bytesWritten = this.decodeImpl(source, destination, 0, startIndex, endIndex);
        if (bytesWritten != destination.length) {
            throw new IllegalStateException("Check failed.");
        }
        return destination;
    }
    
    public static /* synthetic */ byte[] decode$default(final Base64 base64, final byte[] source, int startIndex, int length, final int n, final Object o) {
        if (o != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: decode");
        }
        if ((n & 0x2) != 0x0) {
            startIndex = 0;
        }
        if ((n & 0x4) != 0x0) {
            length = source.length;
        }
        return base64.decode(source, startIndex, length);
    }
    
    public final int decodeIntoByteArray(@NotNull final byte[] source, @NotNull final byte[] destination, final int destinationOffset, final int startIndex, final int endIndex) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(destination, "destination");
        this.checkSourceBounds$kotlin_stdlib(source.length, startIndex, endIndex);
        this.checkDestinationBounds(destination.length, destinationOffset, this.decodeSize$kotlin_stdlib(source, startIndex, endIndex));
        return this.decodeImpl(source, destination, destinationOffset, startIndex, endIndex);
    }
    
    public static /* synthetic */ int decodeIntoByteArray$default(final Base64 base64, final byte[] source, final byte[] destination, int destinationOffset, int startIndex, int length, final int n, final Object o) {
        if (o != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: decodeIntoByteArray");
        }
        if ((n & 0x4) != 0x0) {
            destinationOffset = 0;
        }
        if ((n & 0x8) != 0x0) {
            startIndex = 0;
        }
        if ((n & 0x10) != 0x0) {
            length = source.length;
        }
        return base64.decodeIntoByteArray(source, destination, destinationOffset, startIndex, length);
    }
    
    @NotNull
    public final byte[] decode(@NotNull final CharSequence source, final int startIndex, final int endIndex) {
        Intrinsics.checkNotNullParameter(source, "source");
        byte[] array;
        if (source instanceof String) {
            this.checkSourceBounds$kotlin_stdlib(((String)source).length(), startIndex, endIndex);
            final String substring = ((String)source).substring(startIndex, endIndex);
            Intrinsics.checkNotNullExpressionValue(substring, "substring(...)");
            final String object = substring;
            final Charset iso_8859_1 = Charsets.ISO_8859_1;
            Intrinsics.checkNotNull(object, "null cannot be cast to non-null type java.lang.String");
            Intrinsics.checkNotNullExpressionValue(array = object.getBytes(iso_8859_1), "getBytes(...)");
        }
        else {
            array = this.charsToBytesImpl$kotlin_stdlib(source, startIndex, endIndex);
        }
        final byte[] byteSource = array;
        return decode$default(this, byteSource, 0, 0, 6, null);
    }
    
    public final int decodeIntoByteArray(@NotNull final CharSequence source, @NotNull final byte[] destination, final int destinationOffset, final int startIndex, final int endIndex) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(destination, "destination");
        byte[] array;
        if (source instanceof String) {
            this.checkSourceBounds$kotlin_stdlib(((String)source).length(), startIndex, endIndex);
            final String substring = ((String)source).substring(startIndex, endIndex);
            Intrinsics.checkNotNullExpressionValue(substring, "substring(...)");
            final String object = substring;
            final Charset iso_8859_1 = Charsets.ISO_8859_1;
            Intrinsics.checkNotNull(object, "null cannot be cast to non-null type java.lang.String");
            Intrinsics.checkNotNullExpressionValue(array = object.getBytes(iso_8859_1), "getBytes(...)");
        }
        else {
            array = this.charsToBytesImpl$kotlin_stdlib(source, startIndex, endIndex);
        }
        final byte[] byteSource = array;
        return decodeIntoByteArray$default(this, byteSource, destination, destinationOffset, 0, 0, 24, null);
    }
    
    @NotNull
    public final byte[] encodeToByteArrayImpl$kotlin_stdlib(@NotNull final byte[] source, final int startIndex, final int endIndex) {
        Intrinsics.checkNotNullParameter(source, "source");
        this.checkSourceBounds$kotlin_stdlib(source.length, startIndex, endIndex);
        final int encodeSize = this.encodeSize$kotlin_stdlib(endIndex - startIndex);
        final byte[] destination = new byte[encodeSize];
        this.encodeIntoByteArrayImpl$kotlin_stdlib(source, destination, 0, startIndex, endIndex);
        return destination;
    }
    
    public final int encodeIntoByteArrayImpl$kotlin_stdlib(@NotNull final byte[] source, @NotNull final byte[] destination, final int destinationOffset, final int startIndex, final int endIndex) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(destination, "destination");
        this.checkSourceBounds$kotlin_stdlib(source.length, startIndex, endIndex);
        this.checkDestinationBounds(destination.length, destinationOffset, this.encodeSize$kotlin_stdlib(endIndex - startIndex));
        final byte[] encodeMap = this.isUrlSafe ? Base64Kt.access$getBase64UrlEncodeMap$p() : Base64Kt.access$getBase64EncodeMap$p();
        int sourceIndex = startIndex;
        int destinationIndex = destinationOffset;
        final int groupsPerLine = this.isMimeScheme ? 19 : Integer.MAX_VALUE;
        while (sourceIndex + 2 < endIndex) {
            final int groups = Math.min((endIndex - sourceIndex) / 3, groupsPerLine);
            for (int i = 0; i < groups; ++i) {
                final int byte1 = source[sourceIndex++] & 0xFF;
                final int byte2 = source[sourceIndex++] & 0xFF;
                final int byte3 = source[sourceIndex++] & 0xFF;
                final int bits = byte1 << 16 | byte2 << 8 | byte3;
                destination[destinationIndex++] = encodeMap[bits >>> 18];
                destination[destinationIndex++] = encodeMap[bits >>> 12 & 0x3F];
                destination[destinationIndex++] = encodeMap[bits >>> 6 & 0x3F];
                destination[destinationIndex++] = encodeMap[bits & 0x3F];
            }
            if (groups == groupsPerLine && sourceIndex != endIndex) {
                destination[destinationIndex++] = Base64.mimeLineSeparatorSymbols[0];
                destination[destinationIndex++] = Base64.mimeLineSeparatorSymbols[1];
            }
        }
        switch (endIndex - sourceIndex) {
            case 1: {
                final int byte4 = source[sourceIndex++] & 0xFF;
                final int bits2 = byte4 << 4;
                destination[destinationIndex++] = encodeMap[bits2 >>> 6];
                destination[destinationIndex++] = encodeMap[bits2 & 0x3F];
                if (this.shouldPadOnEncode()) {
                    destination[destinationIndex++] = 61;
                    destination[destinationIndex++] = 61;
                    break;
                }
                break;
            }
            case 2: {
                final int byte4 = source[sourceIndex++] & 0xFF;
                final int byte5 = source[sourceIndex++] & 0xFF;
                final int bits3 = byte4 << 10 | byte5 << 2;
                destination[destinationIndex++] = encodeMap[bits3 >>> 12];
                destination[destinationIndex++] = encodeMap[bits3 >>> 6 & 0x3F];
                destination[destinationIndex++] = encodeMap[bits3 & 0x3F];
                if (this.shouldPadOnEncode()) {
                    destination[destinationIndex++] = 61;
                    break;
                }
                break;
            }
        }
        if (sourceIndex != endIndex) {
            throw new IllegalStateException("Check failed.");
        }
        return destinationIndex - destinationOffset;
    }
    
    public final int encodeSize$kotlin_stdlib(final int sourceSize) {
        final int groups = sourceSize / 3;
        final int trailingBytes = sourceSize % 3;
        int size = groups * 4;
        if (trailingBytes != 0) {
            size += (this.shouldPadOnEncode() ? 4 : (trailingBytes + 1));
        }
        if (this.isMimeScheme) {
            size += (size - 1) / 76 * 2;
        }
        if (size < 0) {
            throw new IllegalArgumentException("Input is too big");
        }
        return size;
    }
    
    private final boolean shouldPadOnEncode() {
        return this.paddingOption == PaddingOption.PRESENT || this.paddingOption == PaddingOption.PRESENT_OPTIONAL;
    }
    
    private final int decodeImpl(final byte[] source, final byte[] destination, final int destinationOffset, final int startIndex, final int endIndex) {
        final int[] decodeMap = this.isUrlSafe ? Base64Kt.access$getBase64UrlDecodeMap$p() : Base64Kt.access$getBase64DecodeMap$p();
        int payload = 0;
        int byteStart = -8;
        int sourceIndex = startIndex;
        int destinationIndex = destinationOffset;
        boolean hasPadding = false;
        while (sourceIndex < endIndex) {
            if (byteStart == -8 && sourceIndex + 3 < endIndex) {
                final int symbol1 = decodeMap[source[sourceIndex++] & 0xFF];
                final int symbol2 = decodeMap[source[sourceIndex++] & 0xFF];
                final int symbol3 = decodeMap[source[sourceIndex++] & 0xFF];
                final int symbol4 = decodeMap[source[sourceIndex++] & 0xFF];
                final int bits = symbol1 << 18 | symbol2 << 12 | symbol3 << 6 | symbol4;
                if (bits >= 0) {
                    destination[destinationIndex++] = (byte)(bits >> 16);
                    destination[destinationIndex++] = (byte)(bits >> 8);
                    destination[destinationIndex++] = (byte)bits;
                    continue;
                }
                sourceIndex -= 4;
            }
            final int symbol5 = source[sourceIndex] & 0xFF;
            final int symbolBits = decodeMap[symbol5];
            if (symbolBits < 0) {
                if (symbolBits == -2) {
                    hasPadding = true;
                    sourceIndex = this.handlePaddingSymbol(source, sourceIndex, endIndex, byteStart);
                    break;
                }
                if (!this.isMimeScheme) {
                    final StringBuilder append = new StringBuilder().append("Invalid symbol '").append((char)symbol5).append("'(");
                    final String string = Integer.toString(symbol5, CharsKt__CharJVMKt.checkRadix(8));
                    Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                    throw new IllegalArgumentException(append.append(string).append(") at index ").append(sourceIndex).toString());
                }
                ++sourceIndex;
            }
            else {
                ++sourceIndex;
                payload = (payload << 6 | symbolBits);
                byteStart += 6;
                if (byteStart < 0) {
                    continue;
                }
                destination[destinationIndex++] = (byte)(payload >>> byteStart);
                payload &= (1 << byteStart) - 1;
                byteStart -= 8;
            }
        }
        if (byteStart == -2) {
            throw new IllegalArgumentException("The last unit of input does not have enough bits");
        }
        if (byteStart != -8 && !hasPadding && this.paddingOption == PaddingOption.PRESENT) {
            throw new IllegalArgumentException("The padding option is set to PRESENT, but the input is not properly padded");
        }
        if (payload != 0) {
            throw new IllegalArgumentException("The pad bits must be zeros");
        }
        sourceIndex = this.skipIllegalSymbolsIfMime(source, sourceIndex, endIndex);
        if (sourceIndex < endIndex) {
            final int symbol5 = source[sourceIndex] & 0xFF;
            final StringBuilder append2 = new StringBuilder().append("Symbol '").append((char)symbol5).append("'(");
            final String string2 = Integer.toString(symbol5, CharsKt__CharJVMKt.checkRadix(8));
            Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
            throw new IllegalArgumentException(append2.append(string2).append(") at index ").append(sourceIndex - 1).append(" is prohibited after the pad character").toString());
        }
        return destinationIndex - destinationOffset;
    }
    
    public final int decodeSize$kotlin_stdlib(@NotNull final byte[] source, final int startIndex, final int endIndex) {
        Intrinsics.checkNotNullParameter(source, "source");
        int symbols = endIndex - startIndex;
        if (symbols == 0) {
            return 0;
        }
        if (symbols == 1) {
            throw new IllegalArgumentException("Input should have at least 2 symbols for Base64 decoding, startIndex: " + startIndex + ", endIndex: " + endIndex);
        }
        if (this.isMimeScheme) {
            for (int index = startIndex; index < endIndex; ++index) {
                final int symbol = source[index] & 0xFF;
                final int symbolBits = Base64Kt.access$getBase64DecodeMap$p()[symbol];
                if (symbolBits < 0) {
                    if (symbolBits == -2) {
                        symbols -= endIndex - index;
                        break;
                    }
                    --symbols;
                }
            }
        }
        else if (source[endIndex - 1] == 61) {
            --symbols;
            if (source[endIndex - 2] == 61) {
                --symbols;
            }
        }
        return (int)(symbols * (long)6 / 8);
    }
    
    @NotNull
    public final byte[] charsToBytesImpl$kotlin_stdlib(@NotNull final CharSequence source, final int startIndex, final int endIndex) {
        Intrinsics.checkNotNullParameter(source, "source");
        this.checkSourceBounds$kotlin_stdlib(source.length(), startIndex, endIndex);
        final byte[] byteArray = new byte[endIndex - startIndex];
        int length = 0;
        for (int index = startIndex; index < endIndex; ++index) {
            final int symbol = source.charAt(index);
            if (symbol <= 255) {
                byteArray[length++] = (byte)symbol;
            }
            else {
                byteArray[length++] = 63;
            }
        }
        return byteArray;
    }
    
    @NotNull
    public final String bytesToStringImpl$kotlin_stdlib(@NotNull final byte[] source) {
        Intrinsics.checkNotNullParameter(source, "source");
        final StringBuilder stringBuilder = new StringBuilder(source.length);
        for (int i = 0; i < source.length; ++i) {
            final byte byte1 = source[i];
            stringBuilder.append((char)byte1);
        }
        return stringBuilder.toString();
    }
    
    private final int handlePaddingSymbol(final byte[] source, final int padIndex, final int endIndex, final int byteStart) {
        return switch (byteStart) {
            case -8 -> throw new IllegalArgumentException("Redundant pad character at index " + padIndex);
            case -2 -> padIndex + 1;
            case -4 -> {
                this.checkPaddingIsAllowed(padIndex);
                final int secondPadIndex = this.skipIllegalSymbolsIfMime(source, padIndex + 1, endIndex);
                if (secondPadIndex == endIndex || source[secondPadIndex] != 61) {
                    throw new IllegalArgumentException("Missing one pad character at index " + secondPadIndex);
                }
                yield secondPadIndex + 1;
            }
            case -6 -> {
                this.checkPaddingIsAllowed(padIndex);
                yield padIndex + 1;
            }
            default -> throw new IllegalStateException("Unreachable".toString());
        };
    }
    
    private final void checkPaddingIsAllowed(final int padIndex) {
        if (this.paddingOption == PaddingOption.ABSENT) {
            throw new IllegalArgumentException("The padding option is set to ABSENT, but the input has a pad character at index " + padIndex);
        }
    }
    
    private final int skipIllegalSymbolsIfMime(final byte[] source, final int startIndex, final int endIndex) {
        if (!this.isMimeScheme) {
            return startIndex;
        }
        int sourceIndex;
        for (sourceIndex = startIndex; sourceIndex < endIndex; ++sourceIndex) {
            final int symbol = source[sourceIndex] & 0xFF;
            if (Base64Kt.access$getBase64DecodeMap$p()[symbol] != -1) {
                return sourceIndex;
            }
        }
        return sourceIndex;
    }
    
    public final void checkSourceBounds$kotlin_stdlib(final int sourceSize, final int startIndex, final int endIndex) {
        AbstractList.Companion.checkBoundsIndexes$kotlin_stdlib(startIndex, endIndex, sourceSize);
    }
    
    private final void checkDestinationBounds(final int destinationSize, final int destinationOffset, final int capacityNeeded) {
        if (destinationOffset < 0 || destinationOffset > destinationSize) {
            throw new IndexOutOfBoundsException("destination offset: " + destinationOffset + ", destination size: " + destinationSize);
        }
        final int destinationEndIndex = destinationOffset + capacityNeeded;
        if (destinationEndIndex < 0 || destinationEndIndex > destinationSize) {
            throw new IndexOutOfBoundsException("The destination array does not have enough capacity, destination offset: " + destinationOffset + ", destination size: " + destinationSize + ", capacity needed: " + capacityNeeded);
        }
    }
    
    public static final /* synthetic */ byte[] access$getMimeLineSeparatorSymbols$cp() {
        return Base64.mimeLineSeparatorSymbols;
    }
    
    public static final /* synthetic */ Base64 access$getUrlSafe$cp() {
        return Base64.UrlSafe;
    }
    
    public static final /* synthetic */ Base64 access$getMime$cp() {
        return Base64.Mime;
    }
    
    static {
        Default = new Default(null);
        mimeLineSeparatorSymbols = new byte[] { 13, 10 };
        UrlSafe = new Base64(true, false, PaddingOption.PRESENT);
        Mime = new Base64(false, true, PaddingOption.PRESENT);
    }
    
    @Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { "\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0087\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b" }, d2 = { "Lkotlin/io/encoding/Base64$PaddingOption;", "", "<init>", "(Ljava/lang/String;I)V", "PRESENT", "ABSENT", "PRESENT_OPTIONAL", "ABSENT_OPTIONAL", "kotlin-stdlib" })
    @SinceKotlin(version = "2.0")
    public enum PaddingOption
    {
        PRESENT, 
        ABSENT, 
        PRESENT_OPTIONAL, 
        ABSENT_OPTIONAL;
        
        private static final /* synthetic */ PaddingOption[] $VALUES;
        private static final /* synthetic */ EnumEntries $ENTRIES;
        
        @NotNull
        public static EnumEntries<PaddingOption> getEntries() {
            return PaddingOption.$ENTRIES;
        }
        
        static {
            $VALUES = $values();
            $ENTRIES = EnumEntriesKt.enumEntries((Enum[])PaddingOption.$VALUES);
        }
    }
    
    @Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { "\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0005\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0002\b\b\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u0014\u0010\r\u001a\u00020\u000eX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0011\u001a\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0014\u001a\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0013¨\u0006\u0016" }, d2 = { "Lkotlin/io/encoding/Base64$Default;", "Lkotlin/io/encoding/Base64;", "<init>", "()V", "bitsPerByte", "", "bitsPerSymbol", "bytesPerGroup", "symbolsPerGroup", "padSymbol", "", "mimeLineLength", "mimeGroupsPerLine", "mimeLineSeparatorSymbols", "", "getMimeLineSeparatorSymbols$kotlin_stdlib", "()[B", "UrlSafe", "getUrlSafe", "()Lkotlin/io/encoding/Base64;", "Mime", "getMime", "kotlin-stdlib" })
    public static final class Default extends Base64
    {
        private Default() {
            super(false, false, PaddingOption.PRESENT, null);
        }
        
        @NotNull
        public final byte[] getMimeLineSeparatorSymbols$kotlin_stdlib() {
            return Base64.access$getMimeLineSeparatorSymbols$cp();
        }
        
        @NotNull
        public final Base64 getUrlSafe() {
            return Base64.access$getUrlSafe$cp();
        }
        
        @NotNull
        public final Base64 getMime() {
            return Base64.access$getMime$cp();
        }
    }
}
