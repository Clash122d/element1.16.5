// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.io.encoding;

import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import kotlin.Metadata;
import java.io.InputStream;

@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { "\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u0002\n\u0002\b\u000b\b\u0003\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\b\u0010\u0014\u001a\u00020\u000fH\u0016J \u0010\u0014\u001a\u00020\u000f2\u0006\u0010\u0015\u001a\u00020\u000b2\u0006\u0010\u0016\u001a\u00020\u000f2\u0006\u0010\u0017\u001a\u00020\u000fH\u0016J\b\u0010\u0018\u001a\u00020\u0019H\u0016J(\u0010\u001a\u001a\u00020\u000f2\u0006\u0010\u001b\u001a\u00020\u000b2\u0006\u0010\u001c\u001a\u00020\u000f2\u0006\u0010\u001d\u001a\u00020\u000f2\u0006\u0010\u001e\u001a\u00020\u000fH\u0002J \u0010\u001f\u001a\u00020\u00192\u0006\u0010\u001b\u001a\u00020\u000b2\u0006\u0010\u001c\u001a\u00020\u000f2\u0006\u0010\u0017\u001a\u00020\u000fH\u0002J\b\u0010 \u001a\u00020\u0019H\u0002J\b\u0010!\u001a\u00020\u0019H\u0002J\u0010\u0010\"\u001a\u00020\u000f2\u0006\u0010\u001e\u001a\u00020\u000fH\u0002J\b\u0010#\u001a\u00020\u000fH\u0002R\u000e\u0010\u0002\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0011\u001a\u00020\u000f8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013¨\u0006$" }, d2 = { "Lkotlin/io/encoding/DecodeInputStream;", "Ljava/io/InputStream;", "input", "base64", "Lkotlin/io/encoding/Base64;", "<init>", "(Ljava/io/InputStream;Lkotlin/io/encoding/Base64;)V", "isClosed", "", "isEOF", "singleByteBuffer", "", "symbolBuffer", "byteBuffer", "byteBufferStartIndex", "", "byteBufferEndIndex", "byteBufferLength", "getByteBufferLength", "()I", "read", "destination", "offset", "length", "close", "", "decodeSymbolBufferInto", "dst", "dstOffset", "dstEndIndex", "symbolBufferLength", "copyByteBufferInto", "resetByteBufferIfEmpty", "shiftByteBufferToStartIfNeeded", "handlePaddingSymbol", "readNextSymbol", "kotlin-stdlib" })
@ExperimentalEncodingApi
final class DecodeInputStream extends InputStream
{
    @NotNull
    private final InputStream input;
    @NotNull
    private final Base64 base64;
    private boolean isClosed;
    private boolean isEOF;
    @NotNull
    private final byte[] singleByteBuffer;
    @NotNull
    private final byte[] symbolBuffer;
    @NotNull
    private final byte[] byteBuffer;
    private int byteBufferStartIndex;
    private int byteBufferEndIndex;
    
    public DecodeInputStream(@NotNull final InputStream input, @NotNull final Base64 base64) {
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(base64, "base64");
        this.input = input;
        this.base64 = base64;
        this.singleByteBuffer = new byte[1];
        this.symbolBuffer = new byte[1024];
        this.byteBuffer = new byte[1024];
    }
    
    private final int getByteBufferLength() {
        return this.byteBufferEndIndex - this.byteBufferStartIndex;
    }
    
    @Override
    public int read() {
        if (this.byteBufferStartIndex < this.byteBufferEndIndex) {
            final int byte1 = this.byteBuffer[this.byteBufferStartIndex] & 0xFF;
            ++this.byteBufferStartIndex;
            this.resetByteBufferIfEmpty();
            return byte1;
        }
        return switch (this.read(this.singleByteBuffer, 0, 1)) {
            case -1 -> -1;
            case 1 -> this.singleByteBuffer[0] & 0xFF;
            default -> throw new IllegalStateException("Unreachable".toString());
        };
    }
    
    @Override
    public int read(@NotNull final byte[] destination, final int offset, final int length) {
        Intrinsics.checkNotNullParameter(destination, "destination");
        if (offset < 0 || length < 0 || offset + length > destination.length) {
            throw new IndexOutOfBoundsException("offset: " + offset + ", length: " + length + ", buffer size: " + destination.length);
        }
        if (this.isClosed) {
            throw new IOException("The input stream is closed.");
        }
        if (this.isEOF) {
            return -1;
        }
        if (length == 0) {
            return 0;
        }
        if (this.getByteBufferLength() >= length) {
            this.copyByteBufferInto(destination, offset, length);
            return length;
        }
        final int bytesNeeded = length - this.getByteBufferLength();
        final int groupsNeeded = (bytesNeeded + 3 - 1) / 3;
        int symbolsNeeded;
        int dstOffset;
        int symbolBufferLength;
        for (symbolsNeeded = groupsNeeded * 4, dstOffset = offset; !this.isEOF && symbolsNeeded > 0; symbolsNeeded -= symbolBufferLength, dstOffset += this.decodeSymbolBufferInto(destination, dstOffset, length + offset, symbolBufferLength)) {
            symbolBufferLength = 0;
            final int symbolsToRead = Math.min(this.symbolBuffer.length, symbolsNeeded);
            while (!this.isEOF && symbolBufferLength < symbolsToRead) {
                final int symbol = this.readNextSymbol();
                switch (symbol) {
                    case -1: {
                        this.isEOF = true;
                        continue;
                    }
                    case 61: {
                        symbolBufferLength = this.handlePaddingSymbol(symbolBufferLength);
                        this.isEOF = true;
                        continue;
                    }
                    default: {
                        this.symbolBuffer[symbolBufferLength] = (byte)symbol;
                        ++symbolBufferLength;
                        continue;
                    }
                }
            }
            if (!this.isEOF && symbolBufferLength != symbolsToRead) {
                throw new IllegalStateException("Check failed.");
            }
        }
        return (dstOffset == offset && this.isEOF) ? -1 : (dstOffset - offset);
    }
    
    @Override
    public void close() {
        if (!this.isClosed) {
            this.isClosed = true;
            this.input.close();
        }
    }
    
    private final int decodeSymbolBufferInto(final byte[] dst, final int dstOffset, final int dstEndIndex, final int symbolBufferLength) {
        this.byteBufferEndIndex += this.base64.decodeIntoByteArray(this.symbolBuffer, this.byteBuffer, this.byteBufferEndIndex, 0, symbolBufferLength);
        final int bytesToCopy = Math.min(this.getByteBufferLength(), dstEndIndex - dstOffset);
        this.copyByteBufferInto(dst, dstOffset, bytesToCopy);
        this.shiftByteBufferToStartIfNeeded();
        return bytesToCopy;
    }
    
    private final void copyByteBufferInto(final byte[] dst, final int dstOffset, final int length) {
        ArraysKt___ArraysJvmKt.copyInto(this.byteBuffer, dst, dstOffset, this.byteBufferStartIndex, this.byteBufferStartIndex + length);
        this.byteBufferStartIndex += length;
        this.resetByteBufferIfEmpty();
    }
    
    private final void resetByteBufferIfEmpty() {
        if (this.byteBufferStartIndex == this.byteBufferEndIndex) {
            this.byteBufferStartIndex = 0;
            this.byteBufferEndIndex = 0;
        }
    }
    
    private final void shiftByteBufferToStartIfNeeded() {
        final int byteBufferCapacity = this.byteBuffer.length - this.byteBufferEndIndex;
        final int symbolBufferCapacity = this.symbolBuffer.length / 4 * 3;
        if (symbolBufferCapacity > byteBufferCapacity) {
            ArraysKt___ArraysJvmKt.copyInto(this.byteBuffer, this.byteBuffer, 0, this.byteBufferStartIndex, this.byteBufferEndIndex);
            this.byteBufferEndIndex -= this.byteBufferStartIndex;
            this.byteBufferStartIndex = 0;
        }
    }
    
    private final int handlePaddingSymbol(final int symbolBufferLength) {
        this.symbolBuffer[symbolBufferLength] = 61;
        int n;
        if ((symbolBufferLength & 0x3) == 0x2) {
            final int secondPad = this.readNextSymbol();
            if (secondPad >= 0) {
                this.symbolBuffer[symbolBufferLength + 1] = (byte)secondPad;
            }
            n = symbolBufferLength + 2;
        }
        else {
            n = symbolBufferLength + 1;
        }
        return n;
    }
    
    private final int readNextSymbol() {
        if (!this.base64.isMimeScheme$kotlin_stdlib()) {
            return this.input.read();
        }
        int read = 0;
        do {
            read = this.input.read();
        } while (read != -1 && !Base64Kt.isInMimeAlphabet(read));
        return read;
    }
}
