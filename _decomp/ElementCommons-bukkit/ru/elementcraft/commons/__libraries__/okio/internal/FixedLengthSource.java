// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.okio.internal;

import java.io.IOException;
import ru.elementcraft.commons.__libraries__.okio.Buffer;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import ru.elementcraft.commons.__libraries__.okio.Source;
import kotlin.Metadata;
import ru.elementcraft.commons.__libraries__.okio.ForwardingSource;

@Metadata(mv = { 1, 9, 0 }, k = 1, xi = 48, d1 = { "\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\u0018\u0010\n\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u0005H\u0016J\u0014\u0010\u000e\u001a\u00020\u000f*\u00020\f2\u0006\u0010\u0010\u001a\u00020\u0005H\u0002R\u000e\u0010\t\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0011" }, d2 = { "Lru/elementcraft/commons/__libraries__/okio/internal/FixedLengthSource;", "Lru/elementcraft/commons/__libraries__/okio/ForwardingSource;", "delegate", "Lru/elementcraft/commons/__libraries__/okio/Source;", "size", "", "truncate", "", "(Lokio/Source;JZ)V", "bytesReceived", "read", "sink", "Lru/elementcraft/commons/__libraries__/okio/Buffer;", "byteCount", "truncateToSize", "", "newSize", "ru.elementcraft.commons.__libraries__.okio" })
public final class FixedLengthSource extends ForwardingSource
{
    private final long size;
    private final boolean truncate;
    private long bytesReceived;
    
    public FixedLengthSource(@NotNull final Source delegate, final long size, final boolean truncate) {
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        super(delegate);
        this.size = size;
        this.truncate = truncate;
    }
    
    @Override
    public long read(@NotNull final Buffer sink, final long byteCount) {
        Intrinsics.checkNotNullParameter(sink, "sink");
        long min;
        if (this.bytesReceived > this.size) {
            min = 0L;
        }
        else if (this.truncate) {
            final long remaining = this.size - this.bytesReceived;
            if (remaining == 0L) {
                return -1L;
            }
            min = Math.min(byteCount, remaining);
        }
        else {
            min = byteCount;
        }
        final long toRead = min;
        final long result = super.read(sink, toRead);
        if (result != -1L) {
            this.bytesReceived += result;
        }
        if ((this.bytesReceived < this.size && result == -1L) || this.bytesReceived > this.size) {
            if (result > 0L && this.bytesReceived > this.size) {
                this.truncateToSize(sink, sink.size() - (this.bytesReceived - this.size));
            }
            throw new IOException("expected " + this.size + " bytes but got " + this.bytesReceived);
        }
        return result;
    }
    
    private final void truncateToSize(final Buffer $this$truncateToSize, final long newSize) {
        final Buffer scratch = new Buffer();
        scratch.writeAll($this$truncateToSize);
        $this$truncateToSize.write(scratch, newSize);
        scratch.clear();
    }
}
