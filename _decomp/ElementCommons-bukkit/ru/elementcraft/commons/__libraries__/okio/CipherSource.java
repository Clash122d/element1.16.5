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

@Metadata(mv = { 1, 9, 0 }, k = 1, xi = 48, d1 = { "\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\b\u0010\u0010\u001a\u00020\u0011H\u0016J\b\u0010\u0012\u001a\u00020\u0011H\u0002J\u0018\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\n2\u0006\u0010\u0016\u001a\u00020\u0014H\u0016J\b\u0010\u0017\u001a\u00020\u0011H\u0002J\b\u0010\u0018\u001a\u00020\u0019H\u0016J\b\u0010\u001a\u001a\u00020\u0011H\u0002R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u000e\u0010\r\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001b" }, d2 = { "Lru/elementcraft/commons/__libraries__/okio/CipherSource;", "Lru/elementcraft/commons/__libraries__/okio/Source;", "source", "Lru/elementcraft/commons/__libraries__/okio/BufferedSource;", "cipher", "Ljavax/crypto/Cipher;", "(Lokio/BufferedSource;Ljavax/crypto/Cipher;)V", "blockSize", "", "buffer", "Lru/elementcraft/commons/__libraries__/okio/Buffer;", "getCipher", "()Ljavax/crypto/Cipher;", "closed", "", "final", "close", "", "doFinal", "read", "", "sink", "byteCount", "refill", "timeout", "Lru/elementcraft/commons/__libraries__/okio/Timeout;", "update", "ru.elementcraft.commons.__libraries__.okio" })
@SourceDebugExtension({ "SMAP\nCipherSource.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CipherSource.kt\nokio/CipherSource\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,120:1\n1#2:121\n*E\n" })
public final class CipherSource implements Source
{
    @NotNull
    private final BufferedSource source;
    @NotNull
    private final Cipher cipher;
    private final int blockSize;
    @NotNull
    private final Buffer buffer;
    private boolean final;
    private boolean closed;
    
    public CipherSource(@NotNull final BufferedSource source, @NotNull final Cipher cipher) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(cipher, "cipher");
        this.source = source;
        this.cipher = cipher;
        this.blockSize = this.cipher.getBlockSize();
        this.buffer = new Buffer();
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
    public long read(@NotNull final Buffer sink, final long byteCount) throws IOException {
        Intrinsics.checkNotNullParameter(sink, "sink");
        if (byteCount < 0L) {
            final int n = 0;
            throw new IllegalArgumentException(("byteCount < 0: " + byteCount).toString());
        }
        if (this.closed) {
            final int n2 = 0;
            throw new IllegalStateException("closed".toString());
        }
        if (byteCount == 0L) {
            return 0L;
        }
        this.refill();
        return this.buffer.read(sink, byteCount);
    }
    
    private final void refill() {
        while (this.buffer.size() == 0L && !this.final) {
            if (this.source.exhausted()) {
                this.final = true;
                this.doFinal();
                break;
            }
            this.update();
        }
    }
    
    private final void update() {
        final Segment head2 = this.source.getBuffer().head;
        Intrinsics.checkNotNull(head2);
        final Segment head = head2;
        int size;
        int outputSize;
        for (size = head.limit - head.pos, outputSize = this.cipher.getOutputSize(size); outputSize > 8192; outputSize = this.cipher.getOutputSize(size)) {
            if (size <= this.blockSize) {
                this.final = true;
                final Buffer buffer = this.buffer;
                final byte[] doFinal = this.cipher.doFinal(this.source.readByteArray());
                Intrinsics.checkNotNullExpressionValue(doFinal, "doFinal(...)");
                buffer.write(doFinal);
                return;
            }
            size -= this.blockSize;
        }
        final Segment s = this.buffer.writableSegment$okio(outputSize);
        final int ciphered = this.cipher.update(head.data, head.pos, size, s.data, s.pos);
        this.source.skip(size);
        s.limit += ciphered;
        final Buffer buffer2 = this.buffer;
        buffer2.setSize$okio(buffer2.size() + ciphered);
        if (s.pos == s.limit) {
            this.buffer.head = s.pop();
            SegmentPool.recycle(s);
        }
    }
    
    private final void doFinal() {
        final int outputSize = this.cipher.getOutputSize(0);
        if (outputSize == 0) {
            return;
        }
        final Segment s = this.buffer.writableSegment$okio(outputSize);
        final int ciphered = this.cipher.doFinal(s.data, s.pos);
        s.limit += ciphered;
        final Buffer buffer = this.buffer;
        buffer.setSize$okio(buffer.size() + ciphered);
        if (s.pos == s.limit) {
            this.buffer.head = s.pop();
            SegmentPool.recycle(s);
        }
    }
    
    @NotNull
    @Override
    public Timeout timeout() {
        return this.source.timeout();
    }
    
    @Override
    public void close() throws IOException {
        this.closed = true;
        this.source.close();
    }
}
