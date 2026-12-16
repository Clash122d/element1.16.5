// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.okio;

import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import java.io.InputStream;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.Metadata;

@Metadata(mv = { 1, 9, 0 }, k = 1, xi = 48, d1 = { "\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0012\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\b\u0010\u0007\u001a\u00020\bH\u0016J\u0018\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\nH\u0016J\b\u0010\u0004\u001a\u00020\u0005H\u0016J\b\u0010\u000e\u001a\u00020\u000fH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0010" }, d2 = { "Lru/elementcraft/commons/__libraries__/okio/InputStreamSource;", "Lru/elementcraft/commons/__libraries__/okio/Source;", "input", "Ljava/io/InputStream;", "timeout", "Lru/elementcraft/commons/__libraries__/okio/Timeout;", "(Ljava/io/InputStream;Lokio/Timeout;)V", "close", "", "read", "", "sink", "Lru/elementcraft/commons/__libraries__/okio/Buffer;", "byteCount", "toString", "", "ru.elementcraft.commons.__libraries__.okio" })
@SourceDebugExtension({ "SMAP\nJvmOkio.kt\nKotlin\n*S Kotlin\n*F\n+ 1 JvmOkio.kt\nokio/InputStreamSource\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Util.kt\nokio/-SegmentedByteString\n*L\n1#1,239:1\n1#2:240\n86#3:241\n*S KotlinDebug\n*F\n+ 1 JvmOkio.kt\nokio/InputStreamSource\n*L\n92#1:241\n*E\n" })
class InputStreamSource implements Source
{
    @NotNull
    private final InputStream input;
    @NotNull
    private final Timeout timeout;
    
    public InputStreamSource(@NotNull final InputStream input, @NotNull final Timeout timeout) {
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(timeout, "timeout");
        this.input = input;
        this.timeout = timeout;
    }
    
    @Override
    public long read(@NotNull final Buffer sink, final long byteCount) {
        Intrinsics.checkNotNullParameter(sink, "sink");
        if (byteCount == 0L) {
            return 0L;
        }
        if (byteCount < 0L) {
            final int n = 0;
            throw new IllegalArgumentException(("byteCount < 0: " + byteCount).toString());
        }
        try {
            this.timeout.throwIfReached();
            final Segment tail = sink.writableSegment$okio(1);
            final int b$iv = 8192 - tail.limit;
            final int $i$f$minOf = 0;
            final int maxToCopy = (int)Math.min(byteCount, b$iv);
            final int bytesRead = this.input.read(tail.data, tail.limit, maxToCopy);
            if (bytesRead == -1) {
                if (tail.pos == tail.limit) {
                    sink.head = tail.pop();
                    SegmentPool.recycle(tail);
                }
                return -1L;
            }
            tail.limit += bytesRead;
            sink.setSize$okio(sink.size() + bytesRead);
            return bytesRead;
        }
        catch (final AssertionError e) {
            if (Okio.isAndroidGetsocknameError(e)) {
                throw new IOException(e);
            }
            throw e;
        }
    }
    
    @Override
    public void close() {
        this.input.close();
    }
    
    @NotNull
    @Override
    public Timeout timeout() {
        return this.timeout;
    }
    
    @NotNull
    @Override
    public String toString() {
        return "source(" + this.input + ')';
    }
}
