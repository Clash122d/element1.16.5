// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.okio;

import kotlin.DeprecationLevel;
import kotlin.ReplaceWith;
import kotlin.Deprecated;
import java.io.IOException;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.Intrinsics;
import java.util.zip.CRC32;
import java.util.zip.Deflater;
import org.jetbrains.annotations.NotNull;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.Metadata;

@Metadata(mv = { 1, 9, 0 }, k = 1, xi = 48, d1 = { "\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0002\u0010\u0003J\b\u0010\u000e\u001a\u00020\u000fH\u0016J\r\u0010\b\u001a\u00020\tH\u0007¢\u0006\u0002\b\u0010J\b\u0010\u0011\u001a\u00020\u000fH\u0016J\b\u0010\u0012\u001a\u00020\u0013H\u0016J\u0018\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0018H\u0002J\u0018\u0010\u0019\u001a\u00020\u000f2\u0006\u0010\u001a\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0018H\u0016J\b\u0010\u001b\u001a\u00020\u000fH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0013\u0010\b\u001a\u00020\t8G¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\nR\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001c" }, d2 = { "Lru/elementcraft/commons/__libraries__/okio/GzipSink;", "Lru/elementcraft/commons/__libraries__/okio/Sink;", "sink", "(Lokio/Sink;)V", "closed", "", "crc", "Ljava/util/zip/CRC32;", "deflater", "Ljava/util/zip/Deflater;", "()Ljava/util/zip/Deflater;", "deflaterSink", "Lru/elementcraft/commons/__libraries__/okio/DeflaterSink;", "Lru/elementcraft/commons/__libraries__/okio/RealBufferedSink;", "close", "", "-deprecated_deflater", "flush", "timeout", "Lru/elementcraft/commons/__libraries__/okio/Timeout;", "updateCrc", "buffer", "Lru/elementcraft/commons/__libraries__/okio/Buffer;", "byteCount", "", "write", "source", "writeFooter", "ru.elementcraft.commons.__libraries__.okio" })
@SourceDebugExtension({ "SMAP\nGzipSink.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GzipSink.kt\nokio/GzipSink\n+ 2 RealBufferedSink.kt\nokio/RealBufferedSink\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 Util.kt\nokio/-SegmentedByteString\n*L\n1#1,153:1\n51#2:154\n1#3:155\n86#4:156\n*S KotlinDebug\n*F\n+ 1 GzipSink.kt\nokio/GzipSink\n*L\n63#1:154\n131#1:156\n*E\n" })
public final class GzipSink implements Sink
{
    @NotNull
    private final RealBufferedSink sink;
    @NotNull
    private final Deflater deflater;
    @NotNull
    private final DeflaterSink deflaterSink;
    private boolean closed;
    @NotNull
    private final CRC32 crc;
    
    public GzipSink(@NotNull final Sink sink) {
        Intrinsics.checkNotNullParameter(sink, "sink");
        this.sink = new RealBufferedSink(sink);
        this.deflater = new Deflater(-1, true);
        this.deflaterSink = new DeflaterSink(this.sink, this.deflater);
        this.crc = new CRC32();
        final RealBufferedSink this_$iv = this.sink;
        final int $i$f$getBuffer = 0;
        final Buffer $this$_init__u24lambda_u240 = this_$iv.bufferField;
        final int n = 0;
        $this$_init__u24lambda_u240.writeShort(8075);
        $this$_init__u24lambda_u240.writeByte(8);
        $this$_init__u24lambda_u240.writeByte(0);
        $this$_init__u24lambda_u240.writeInt(0);
        $this$_init__u24lambda_u240.writeByte(0);
        $this$_init__u24lambda_u240.writeByte(0);
    }
    
    @JvmName(name = "deflater")
    @NotNull
    public final Deflater deflater() {
        return this.deflater;
    }
    
    @Override
    public void write(@NotNull final Buffer source, final long byteCount) throws IOException {
        Intrinsics.checkNotNullParameter(source, "source");
        if (byteCount < 0L) {
            final int n = 0;
            throw new IllegalArgumentException(("byteCount < 0: " + byteCount).toString());
        }
        if (byteCount == 0L) {
            return;
        }
        this.updateCrc(source, byteCount);
        this.deflaterSink.write(source, byteCount);
    }
    
    @Override
    public void flush() throws IOException {
        this.deflaterSink.flush();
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
        Throwable thrown = null;
        try {
            this.deflaterSink.finishDeflate$okio();
            this.writeFooter();
        }
        catch (final Throwable e) {
            thrown = e;
        }
        try {
            this.deflater.end();
        }
        catch (final Throwable e) {
            if (thrown == null) {
                thrown = e;
            }
        }
        try {
            this.sink.close();
        }
        catch (final Throwable e) {
            if (thrown == null) {
                thrown = e;
            }
        }
        this.closed = true;
        final Throwable t = thrown;
        if (t != null) {
            throw t;
        }
    }
    
    private final void writeFooter() {
        this.sink.writeIntLe((int)this.crc.getValue());
        this.sink.writeIntLe((int)this.deflater.getBytesRead());
    }
    
    private final void updateCrc(final Buffer buffer, final long byteCount) {
        final Segment head2 = buffer.head;
        Intrinsics.checkNotNull(head2);
        Segment head = head2;
        long remaining = byteCount;
        while (remaining > 0L) {
            final int b$iv = head.limit - head.pos;
            final int $i$f$minOf = 0;
            final int segmentLength = (int)Math.min(remaining, b$iv);
            this.crc.update(head.data, head.pos, segmentLength);
            remaining -= segmentLength;
            final Segment next = head.next;
            Intrinsics.checkNotNull(next);
            head = next;
        }
    }
    
    @Deprecated(message = "moved to val", replaceWith = @ReplaceWith(expression = "deflater", imports = {}), level = DeprecationLevel.ERROR)
    @JvmName(name = "-deprecated_deflater")
    @NotNull
    @java.lang.Deprecated
    public final Deflater -deprecated_deflater() {
        return this.deflater;
    }
}
