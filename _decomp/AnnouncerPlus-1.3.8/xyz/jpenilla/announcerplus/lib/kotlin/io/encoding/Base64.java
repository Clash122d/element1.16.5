// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.io.encoding;

import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.DefaultConstructorMarker;
import xyz.jpenilla.announcerplus.lib.kotlin.collections.AbstractList;
import java.nio.charset.Charset;
import xyz.jpenilla.announcerplus.lib.kotlin.text.Charsets;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.SinceKotlin;
import xyz.jpenilla.announcerplus.lib.kotlin.Metadata;

@Metadata(mv = { 1, 9, 0 }, k = 1, xi = 48, d1 = { "\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\b\u0017\u0018\u0000 22\u00020\u0001:\u00012B\u0017\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005J\u0015\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0000¢\u0006\u0002\b\rJ%\u0010\u000e\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0011H\u0000¢\u0006\u0002\b\u0013J \u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00112\u0006\u0010\u0017\u001a\u00020\u00112\u0006\u0010\u0018\u001a\u00020\u0011H\u0002J%\u0010\u0019\u001a\u00020\u00152\u0006\u0010\u001a\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0011H\u0000¢\u0006\u0002\b\u001bJ\"\u0010\u001c\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\u0010\u001a\u00020\u00112\b\b\u0002\u0010\u0012\u001a\u00020\u0011J\"\u0010\u001c\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u00112\b\b\u0002\u0010\u0012\u001a\u00020\u0011J0\u0010\u001d\u001a\u00020\u00112\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\u001e\u001a\u00020\f2\u0006\u0010\u0017\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0011H\u0002J4\u0010\u001f\u001a\u00020\u00112\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\u001e\u001a\u00020\f2\b\b\u0002\u0010\u0017\u001a\u00020\u00112\b\b\u0002\u0010\u0010\u001a\u00020\u00112\b\b\u0002\u0010\u0012\u001a\u00020\u0011J4\u0010\u001f\u001a\u00020\u00112\u0006\u0010\u000b\u001a\u00020\u000f2\u0006\u0010\u001e\u001a\u00020\f2\b\b\u0002\u0010\u0017\u001a\u00020\u00112\b\b\u0002\u0010\u0010\u001a\u00020\u00112\b\b\u0002\u0010\u0012\u001a\u00020\u0011J \u0010 \u001a\u00020\u00112\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0011H\u0002J\"\u0010!\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\u0010\u001a\u00020\u00112\b\b\u0002\u0010\u0012\u001a\u00020\u0011J4\u0010\"\u001a\u00020\u00112\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\u001e\u001a\u00020\f2\b\b\u0002\u0010\u0017\u001a\u00020\u00112\b\b\u0002\u0010\u0010\u001a\u00020\u00112\b\b\u0002\u0010\u0012\u001a\u00020\u0011J5\u0010#\u001a\u00020\u00112\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\u001e\u001a\u00020\f2\u0006\u0010\u0017\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0011H\u0000¢\u0006\u0002\b$J\u0010\u0010%\u001a\u00020\u00112\u0006\u0010\u001a\u001a\u00020\u0011H\u0002J=\u0010&\u001a\u0002H'\"\f\b\u0000\u0010'*\u00060(j\u0002`)2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\u001e\u001a\u0002H'2\b\b\u0002\u0010\u0010\u001a\u00020\u00112\b\b\u0002\u0010\u0012\u001a\u00020\u0011¢\u0006\u0002\u0010*J\"\u0010+\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\u0010\u001a\u00020\u00112\b\b\u0002\u0010\u0012\u001a\u00020\u0011J%\u0010,\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0011H\u0000¢\u0006\u0002\b-J(\u0010.\u001a\u00020\u00112\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010/\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u00100\u001a\u00020\u0011H\u0002J \u00101\u001a\u00020\u00112\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0011H\u0002R\u0014\u0010\u0004\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007¨\u00063" }, d2 = { "Lxyz/jpenilla/announcerplus/lib/kotlin/io/encoding/Base64;", "", "isUrlSafe", "", "isMimeScheme", "(ZZ)V", "isMimeScheme$kotlin_stdlib", "()Z", "isUrlSafe$kotlin_stdlib", "bytesToStringImpl", "", "source", "", "bytesToStringImpl$kotlin_stdlib", "charsToBytesImpl", "", "startIndex", "", "endIndex", "charsToBytesImpl$kotlin_stdlib", "checkDestinationBounds", "", "destinationSize", "destinationOffset", "capacityNeeded", "checkSourceBounds", "sourceSize", "checkSourceBounds$kotlin_stdlib", "decode", "decodeImpl", "destination", "decodeIntoByteArray", "decodeSize", "encode", "encodeIntoByteArray", "encodeIntoByteArrayImpl", "encodeIntoByteArrayImpl$kotlin_stdlib", "encodeSize", "encodeToAppendable", "A", "Ljava/lang/Appendable;", "Lxyz/jpenilla/announcerplus/lib/kotlin/text/Appendable;", "([BLjava/lang/Appendable;II)Ljava/lang/Appendable;", "encodeToByteArray", "encodeToByteArrayImpl", "encodeToByteArrayImpl$kotlin_stdlib", "handlePaddingSymbol", "padIndex", "byteStart", "skipIllegalSymbolsIfMime", "Default", "xyz.jpenilla.announcerplus.lib.kotlin-stdlib" })
@SinceKotlin(version = "1.8")
@ExperimentalEncodingApi
public class Base64
{
    @NotNull
    public static final Default Default;
    private final boolean isUrlSafe;
    private final boolean isMimeScheme;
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
    
    private Base64(final boolean isUrlSafe, final boolean isMimeScheme) {
        this.isUrlSafe = isUrlSafe;
        this.isMimeScheme = isMimeScheme;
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
        final int decodeSize = this.decodeSize(source, startIndex, endIndex);
        final byte[] destination = new byte[decodeSize];
        final int bytesWritten = this.decodeImpl(source, destination, 0, startIndex, endIndex);
        if (bytesWritten != destination.length) {
            throw new IllegalStateException("Check failed.".toString());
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
        this.checkDestinationBounds(destination.length, destinationOffset, this.decodeSize(source, startIndex, endIndex));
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
            this.checkSourceBounds$kotlin_stdlib(source.length(), startIndex, endIndex);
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
            this.checkSourceBounds$kotlin_stdlib(source.length(), startIndex, endIndex);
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
        final int encodeSize = this.encodeSize(endIndex - startIndex);
        final byte[] destination = new byte[encodeSize];
        this.encodeIntoByteArrayImpl$kotlin_stdlib(source, destination, 0, startIndex, endIndex);
        return destination;
    }
    
    public final int encodeIntoByteArrayImpl$kotlin_stdlib(@NotNull final byte[] source, @NotNull final byte[] destination, final int destinationOffset, final int startIndex, final int endIndex) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(destination, "destination");
        this.checkSourceBounds$kotlin_stdlib(source.length, startIndex, endIndex);
        this.checkDestinationBounds(destination.length, destinationOffset, this.encodeSize(endIndex - startIndex));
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
                destination[destinationIndex++] = 61;
                destination[destinationIndex++] = 61;
                break;
            }
            case 2: {
                final int byte4 = source[sourceIndex++] & 0xFF;
                final int byte5 = source[sourceIndex++] & 0xFF;
                final int bits3 = byte4 << 10 | byte5 << 2;
                destination[destinationIndex++] = encodeMap[bits3 >>> 12];
                destination[destinationIndex++] = encodeMap[bits3 >>> 6 & 0x3F];
                destination[destinationIndex++] = encodeMap[bits3 & 0x3F];
                destination[destinationIndex++] = 61;
                break;
            }
        }
        if (sourceIndex != endIndex) {
            throw new IllegalStateException("Check failed.".toString());
        }
        return destinationIndex - destinationOffset;
    }
    
    private final int encodeSize(final int sourceSize) {
        final int groups = (sourceSize + 3 - 1) / 3;
        final int lineSeparators = this.isMimeScheme ? ((groups - 1) / 19) : 0;
        final int size = groups * 4 + lineSeparators * 2;
        if (size < 0) {
            throw new IllegalArgumentException("Input is too big");
        }
        return size;
    }
    
    private final int decodeImpl(final byte[] source, final byte[] destination, final int destinationOffset, final int startIndex, final int endIndex) {
        final int[] decodeMap = this.isUrlSafe ? Base64Kt.access$getBase64UrlDecodeMap$p() : Base64Kt.access$getBase64DecodeMap$p();
        int payload = 0;
        int byteStart = -8;
        int sourceIndex = startIndex;
        int destinationIndex = destinationOffset;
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
    
    private final int decodeSize(final byte[] source, final int startIndex, final int endIndex) {
        int symbols = endIndex - startIndex;
        if (symbols == 0) {
            return 0;
        }
        if (symbols == 1) {
            throw new IllegalArgumentException("Input should have at list 2 symbols for Base64 decoding, startIndex: " + startIndex + ", endIndex: " + endIndex);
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
        final String string = stringBuilder.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }
    
    private final int handlePaddingSymbol(final byte[] source, final int padIndex, final int endIndex, final int byteStart) {
        return switch (byteStart) {
            case -8 -> throw new IllegalArgumentException("Redundant pad character at index " + padIndex);
            case -2 -> padIndex + 1;
            case -4 -> {
                final int secondPadIndex = this.skipIllegalSymbolsIfMime(source, padIndex + 1, endIndex);
                if (secondPadIndex == endIndex || source[secondPadIndex] != 61) {
                    throw new IllegalArgumentException("Missing one pad character at index " + secondPadIndex);
                }
                yield secondPadIndex + 1;
            }
            case -6 -> padIndex + 1;
            default -> throw new IllegalStateException("Unreachable".toString());
        };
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
        UrlSafe = new Base64(true, false);
        Mime = new Base64(false, true);
    }
    
    @Metadata(mv = { 1, 9, 0 }, k = 1, xi = 48, d1 = { "\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0010\u0005\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0011\u0010\u0003\u001a\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0006\u001a\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\u0005R\u000e\u0010\b\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\tX\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\tX\u0080T¢\u0006\u0002\n\u0000R\u0014\u0010\u000e\u001a\u00020\u000fX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u000e\u0010\u0012\u001a\u00020\u0013X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\tX\u0080T¢\u0006\u0002\n\u0000¨\u0006\u0015" }, d2 = { "Lxyz/jpenilla/announcerplus/lib/kotlin/io/encoding/Base64$Default;", "Lxyz/jpenilla/announcerplus/lib/kotlin/io/encoding/Base64;", "()V", "Mime", "getMime", "()Lkotlin/io/encoding/Base64;", "UrlSafe", "getUrlSafe", "bitsPerByte", "", "bitsPerSymbol", "bytesPerGroup", "mimeGroupsPerLine", "mimeLineLength", "mimeLineSeparatorSymbols", "", "getMimeLineSeparatorSymbols$kotlin_stdlib", "()[B", "padSymbol", "", "symbolsPerGroup", "xyz.jpenilla.announcerplus.lib.kotlin-stdlib" })
    public static final class Default extends Base64
    {
        private Default() {
            super(false, false, null);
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
