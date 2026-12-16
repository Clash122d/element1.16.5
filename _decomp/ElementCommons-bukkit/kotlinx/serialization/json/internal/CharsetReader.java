// 
// Decompiled by Procyon v0.6.0
// 

package kotlinx.serialization.json.internal;

import java.nio.Buffer;
import java.nio.charset.CoderResult;
import kotlin._Assertions;
import java.nio.CharBuffer;
import java.nio.charset.CodingErrorAction;
import kotlin.jvm.internal.Intrinsics;
import java.nio.ByteBuffer;
import java.nio.charset.CharsetDecoder;
import java.nio.charset.Charset;
import org.jetbrains.annotations.NotNull;
import java.io.InputStream;
import kotlin.Metadata;

@Metadata(mv = { 2, 0, 0 }, k = 1, xi = 48, d1 = { "\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\f\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0019\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u001e\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u0011J \u0010\u0016\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u0011H\u0002J\b\u0010\u0017\u001a\u00020\u0011H\u0002J\b\u0010\u0018\u001a\u00020\u0011H\u0002J\u0006\u0010\u0019\u001a\u00020\u001aR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001b" }, d2 = { "Lkotlinx/serialization/json/internal/CharsetReader;", "", "inputStream", "Ljava/io/InputStream;", "charset", "Ljava/nio/charset/Charset;", "<init>", "(Ljava/io/InputStream;Ljava/nio/charset/Charset;)V", "decoder", "Ljava/nio/charset/CharsetDecoder;", "byteBuffer", "Ljava/nio/ByteBuffer;", "hasLeftoverPotentiallySurrogateChar", "", "leftoverChar", "", "read", "", "array", "", "offset", "length", "doRead", "fillByteBuffer", "oneShotReadSlowPath", "release", "", "kotlinx-serialization-json" })
public final class CharsetReader
{
    @NotNull
    private final InputStream inputStream;
    @NotNull
    private final Charset charset;
    @NotNull
    private final CharsetDecoder decoder;
    @NotNull
    private final ByteBuffer byteBuffer;
    private boolean hasLeftoverPotentiallySurrogateChar;
    private char leftoverChar;
    
    public CharsetReader(@NotNull final InputStream inputStream, @NotNull final Charset charset) {
        Intrinsics.checkNotNullParameter(inputStream, "inputStream");
        Intrinsics.checkNotNullParameter(charset, "charset");
        this.inputStream = inputStream;
        this.charset = charset;
        this.decoder = this.charset.newDecoder().onMalformedInput(CodingErrorAction.REPLACE).onUnmappableCharacter(CodingErrorAction.REPLACE);
        (this.byteBuffer = ByteBuffer.wrap(ByteArrayPool8k.INSTANCE.take())).flip();
    }
    
    public final int read(@NotNull final char[] array, final int offset, final int length) {
        Intrinsics.checkNotNullParameter(array, "array");
        if (length == 0) {
            return 0;
        }
        if (0 > offset || offset >= array.length || length < 0 || offset + length > array.length) {
            final int n = 0;
            throw new IllegalArgumentException(("Unexpected arguments: " + offset + ", " + length + ", " + array.length).toString());
        }
        int offset2 = offset;
        int length2 = length;
        int bytesRead = 0;
        if (this.hasLeftoverPotentiallySurrogateChar) {
            array[offset2] = this.leftoverChar;
            ++offset2;
            --length2;
            this.hasLeftoverPotentiallySurrogateChar = false;
            bytesRead = 1;
            if (length2 == 0) {
                return bytesRead;
            }
        }
        if (length2 != 1) {
            return this.doRead(array, offset2, length2) + bytesRead;
        }
        final int c = this.oneShotReadSlowPath();
        if (c == -1) {
            return (bytesRead == 0) ? -1 : bytesRead;
        }
        array[offset2] = (char)c;
        return bytesRead + 1;
    }
    
    private final int doRead(final char[] array, final int offset, final int length) {
        CharBuffer charBuffer = CharBuffer.wrap(array, offset, length);
        if (charBuffer.position() != 0) {
            charBuffer = charBuffer.slice();
        }
        boolean isEof = false;
        while (true) {
            final CoderResult cr = this.decoder.decode(this.byteBuffer, charBuffer, isEof);
            if (cr.isUnderflow()) {
                if (isEof || !charBuffer.hasRemaining()) {
                    break;
                }
                final int n = this.fillByteBuffer();
                if (n >= 0) {
                    continue;
                }
                isEof = true;
                if (charBuffer.position() == 0 && !this.byteBuffer.hasRemaining()) {
                    break;
                }
                this.decoder.reset();
            }
            else if (cr.isOverflow()) {
                final boolean b = charBuffer.position() > 0;
                if (_Assertions.ENABLED && !b) {
                    throw new AssertionError((Object)"Assertion failed");
                }
                break;
            }
            else {
                cr.throwException();
            }
        }
        if (isEof) {
            this.decoder.reset();
        }
        return (charBuffer.position() == 0) ? -1 : charBuffer.position();
    }
    
    private final int fillByteBuffer() {
        this.byteBuffer.compact();
        try {
            final int limit = this.byteBuffer.limit();
            final int position = this.byteBuffer.position();
            final int remaining = (position <= limit) ? (limit - position) : 0;
            final int bytesRead = this.inputStream.read(this.byteBuffer.array(), this.byteBuffer.arrayOffset() + position, remaining);
            if (bytesRead < 0) {
                return bytesRead;
            }
            final ByteBuffer byteBuffer = this.byteBuffer;
            Intrinsics.checkNotNull(byteBuffer, "null cannot be cast to non-null type java.nio.Buffer");
            byteBuffer.position(position + bytesRead);
        }
        finally {
            this.byteBuffer.flip();
        }
        return this.byteBuffer.remaining();
    }
    
    private final int oneShotReadSlowPath() {
        if (this.hasLeftoverPotentiallySurrogateChar) {
            this.hasLeftoverPotentiallySurrogateChar = false;
            return this.leftoverChar;
        }
        final char[] array = new char[2];
        final int bytesRead = this.read(array, 0, 2);
        return switch (bytesRead) {
            case -1 -> -1;
            case 1 -> array[0];
            case 2 -> {
                this.leftoverChar = array[1];
                this.hasLeftoverPotentiallySurrogateChar = true;
                yield array[0];
            }
            default -> throw new IllegalStateException(("Unreachable state: " + bytesRead).toString());
        };
    }
    
    public final void release() {
        final ByteArrayPool8k instance = ByteArrayPool8k.INSTANCE;
        final byte[] array = this.byteBuffer.array();
        Intrinsics.checkNotNullExpressionValue(array, "array(...)");
        instance.release(array);
    }
}
