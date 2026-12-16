// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.okio;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import kotlin.Metadata;

@Metadata(mv = { 1, 9, 0 }, k = 1, xi = 48, d1 = { "\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\b\u0002\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0016J\b\u0010\u0005\u001a\u00020\u0004H\u0016J\b\u0010\u0006\u001a\u00020\u0007H\u0016J\u0018\u0010\b\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0016¨\u0006\r" }, d2 = { "Lru/elementcraft/commons/__libraries__/okio/BlackholeSink;", "Lru/elementcraft/commons/__libraries__/okio/Sink;", "()V", "close", "", "flush", "timeout", "Lru/elementcraft/commons/__libraries__/okio/Timeout;", "write", "source", "Lru/elementcraft/commons/__libraries__/okio/Buffer;", "byteCount", "", "ru.elementcraft.commons.__libraries__.okio" })
final class BlackholeSink implements Sink
{
    public BlackholeSink() {
    }
    
    @Override
    public void write(@NotNull final Buffer source, final long byteCount) {
        Intrinsics.checkNotNullParameter(source, "source");
        source.skip(byteCount);
    }
    
    @Override
    public void flush() {
    }
    
    @NotNull
    @Override
    public Timeout timeout() {
        return Timeout.NONE;
    }
    
    @Override
    public void close() {
    }
}
