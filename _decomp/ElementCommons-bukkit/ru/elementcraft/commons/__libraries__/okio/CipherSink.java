// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.okio;

import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import javax.crypto.Cipher;
import org.jetbrains.annotations.NotNull;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.Metadata;

@Metadata(mv = { 1, 9, 0 }, k = 1, xi = 48, d1 = { "\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\b\u0010\r\u001a\u00020\u000eH\u0016J\n\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0002J\b\u0010\u0011\u001a\u00020\u000eH\u0016J\b\u0010\u0012\u001a\u00020\u0013H\u0016J\u0018\u0010\u0014\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0018H\u0002J\u0018\u0010\u0019\u001a\u00020\u000e2\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u001a\u001a\u00020\u0018H\u0016R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u000e\u0010\u000b\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001b" }, d2 = { "Lru/elementcraft/commons/__libraries__/okio/CipherSink;", "Lru/elementcraft/commons/__libraries__/okio/Sink;", "sink", "Lru/elementcraft/commons/__libraries__/okio/BufferedSink;", "cipher", "Ljavax/crypto/Cipher;", "(Lokio/BufferedSink;Ljavax/crypto/Cipher;)V", "blockSize", "", "getCipher", "()Ljavax/crypto/Cipher;", "closed", "", "close", "", "doFinal", "", "flush", "timeout", "Lru/elementcraft/commons/__libraries__/okio/Timeout;", "update", "source", "Lru/elementcraft/commons/__libraries__/okio/Buffer;", "remaining", "", "write", "byteCount", "ru.elementcraft.commons.__libraries__.okio" })
@SourceDebugExtension({ "SMAP\nCipherSink.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CipherSink.kt\nokio/CipherSink\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Util.kt\nokio/-SegmentedByteString\n*L\n1#1,148:1\n1#2:149\n86#3:150\n*S KotlinDebug\n*F\n+ 1 CipherSink.kt\nokio/CipherSink\n*L\n47#1:150\n*E\n" })
public final class CipherSink implements Sink
{
    @NotNull
    private final BufferedSink sink;
    @NotNull
    private final Cipher cipher;
    private final int blockSize;
    private boolean closed;
    
    public CipherSink(@NotNull final BufferedSink sink, @NotNull final Cipher cipher) {
        Intrinsics.checkNotNullParameter(sink, "sink");
        Intrinsics.checkNotNullParameter(cipher, "cipher");
        this.sink = sink;
        this.cipher = cipher;
        this.blockSize = this.cipher.getBlockSize();
        if (this.blockSize <= 0) {
            final int n = 0;
            throw new IllegalArgumentException(("Block cipher required " + this.cipher).toString());
        }
    }
    
    @NotNull
    public final Cipher getCipher() {
        return this.cipher;
    }
    
    @Override
    public void write(@NotNull final Buffer source, final long byteCount) throws IOException {
        Intrinsics.checkNotNullParameter(source, "source");
        -SegmentedByteString.checkOffsetAndCount(source.size(), 0L, byteCount);
        if (this.closed) {
            final int n = 0;
            throw new IllegalStateException("closed".toString());
        }
        int size;
        for (long remaining = byteCount; remaining > 0L; remaining -= size) {
            size = this.update(source, remaining);
        }
    }
    
    private final int update(final Buffer source, final long remaining) {
        final Segment head2 = source.head;
        Intrinsics.checkNotNull(head2);
        final Segment head = head2;
        final int b$iv = head.limit - head.pos;
        final int $i$f$minOf = 0;
        int size = (int)Math.min(remaining, b$iv);
        final Buffer buffer = this.sink.getBuffer();
        int outputSize;
        for (outputSize = this.cipher.getOutputSize(size); outputSize > 8192; outputSize = this.cipher.getOutputSize(size)) {
            if (size <= this.blockSize) {
                final BufferedSink sink = this.sink;
                final byte[] update = this.cipher.update(source.readByteArray(remaining));
                Intrinsics.checkNotNullExpressionValue(update, "update(...)");
                sink.write(update);
                return (int)remaining;
            }
            size -= this.blockSize;
        }
        final Segment s = buffer.writableSegment$okio(outputSize);
        final int ciphered = this.cipher.update(head.data, head.pos, size, s.data, s.limit);
        s.limit += ciphered;
        buffer.setSize$okio(buffer.size() + ciphered);
        if (s.pos == s.limit) {
            buffer.head = s.pop();
            SegmentPool.recycle(s);
        }
        this.sink.emitCompleteSegments();
        source.setSize$okio(source.size() - size);
        head.pos += size;
        if (head.pos == head.limit) {
            source.head = head.pop();
            SegmentPool.recycle(head);
        }
        return size;
    }
    
    @Override
    public void flush() {
        this.sink.flush();
    }
    
    @NotNull
    @Override
    public Timeout timeout() {
        return this.sink.timeout();
    }
    
    @Override
    public void close() throws IOException {
        if (this.closed) {
            return;
        }
        this.closed = true;
        Throwable thrown = this.doFinal();
        try {
            this.sink.close();
        }
        catch (final Throwable e) {
            if (thrown == null) {
                thrown = e;
            }
        }
        final Throwable t = thrown;
        if (t != null) {
            throw t;
        }
    }
    
    private final Throwable doFinal() {
        final int outputSize = this.cipher.getOutputSize(0);
        if (outputSize == 0) {
            return null;
        }
        if (outputSize > 8192) {
            try {
                final BufferedSink sink = this.sink;
                final byte[] doFinal = this.cipher.doFinal();
                Intrinsics.checkNotNullExpressionValue(doFinal, "doFinal(...)");
                sink.write(doFinal);
            }
            catch (final Throwable t) {
                return t;
            }
            return null;
        }
        Throwable thrown = null;
        final Buffer buffer = this.sink.getBuffer();
        final Segment s = buffer.writableSegment$okio(outputSize);
        try {
            final int ciphered = this.cipher.doFinal(s.data, s.limit);
            s.limit += ciphered;
            buffer.setSize$okio(buffer.size() + ciphered);
        }
        catch (final Throwable e) {
            thrown = e;
        }
        if (s.pos == s.limit) {
            buffer.head = s.pop();
            SegmentPool.recycle(s);
        }
        return thrown;
    }
}
