// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.okio;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import java.io.OutputStream;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.Metadata;

@Metadata(mv = { 1, 9, 0 }, k = 1, xi = 48, d1 = { "\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\b\u0002\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\b\u0010\u0007\u001a\u00020\bH\u0016J\b\u0010\t\u001a\u00020\bH\u0016J\b\u0010\u0004\u001a\u00020\u0005H\u0016J\b\u0010\n\u001a\u00020\u000bH\u0016J\u0018\u0010\f\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0011" }, d2 = { "Lru/elementcraft/commons/__libraries__/okio/OutputStreamSink;", "Lru/elementcraft/commons/__libraries__/okio/Sink;", "out", "Ljava/io/OutputStream;", "timeout", "Lru/elementcraft/commons/__libraries__/okio/Timeout;", "(Ljava/io/OutputStream;Lokio/Timeout;)V", "close", "", "flush", "toString", "", "write", "source", "Lru/elementcraft/commons/__libraries__/okio/Buffer;", "byteCount", "", "ru.elementcraft.commons.__libraries__.okio" })
@SourceDebugExtension({ "SMAP\nJvmOkio.kt\nKotlin\n*S Kotlin\n*F\n+ 1 JvmOkio.kt\nokio/OutputStreamSink\n+ 2 Util.kt\nokio/-SegmentedByteString\n*L\n1#1,239:1\n86#2:240\n*S KotlinDebug\n*F\n+ 1 JvmOkio.kt\nokio/OutputStreamSink\n*L\n55#1:240\n*E\n" })
final class OutputStreamSink implements Sink
{
    @NotNull
    private final OutputStream out;
    @NotNull
    private final Timeout timeout;
    
    public OutputStreamSink(@NotNull final OutputStream out, @NotNull final Timeout timeout) {
        Intrinsics.checkNotNullParameter(out, "out");
        Intrinsics.checkNotNullParameter(timeout, "timeout");
        this.out = out;
        this.timeout = timeout;
    }
    
    @Override
    public void write(@NotNull final Buffer source, final long byteCount) {
        Intrinsics.checkNotNullParameter(source, "source");
        -SegmentedByteString.checkOffsetAndCount(source.size(), 0L, byteCount);
        long remaining = byteCount;
        while (remaining > 0L) {
            this.timeout.throwIfReached();
            final Segment head2 = source.head;
            Intrinsics.checkNotNull(head2);
            final Segment head = head2;
            final int b$iv = head.limit - head.pos;
            final int $i$f$minOf = 0;
            final int toCopy = (int)Math.min(remaining, b$iv);
            this.out.write(head.data, head.pos, toCopy);
            head.pos += toCopy;
            remaining -= toCopy;
            source.setSize$okio(source.size() - toCopy);
            if (head.pos == head.limit) {
                source.head = head.pop();
                SegmentPool.recycle(head);
            }
        }
    }
    
    @Override
    public void flush() {
        this.out.flush();
    }
    
    @Override
    public void close() {
        this.out.close();
    }
    
    @NotNull
    @Override
    public Timeout timeout() {
        return this.timeout;
    }
    
    @NotNull
    @Override
    public String toString() {
        return "sink(" + this.out + ')';
    }
}
