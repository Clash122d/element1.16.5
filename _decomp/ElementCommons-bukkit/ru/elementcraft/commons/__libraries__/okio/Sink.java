// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.okio;

import java.io.IOException;
import org.jetbrains.annotations.NotNull;
import kotlin.Metadata;
import java.io.Flushable;
import java.io.Closeable;

@Metadata(mv = { 1, 9, 0 }, k = 1, xi = 48, d1 = { "\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\bf\u0018\u00002\u00020\u00012\u00020\u0002J\b\u0010\u0003\u001a\u00020\u0004H&J\b\u0010\u0005\u001a\u00020\u0004H&J\b\u0010\u0006\u001a\u00020\u0007H&J\u0018\u0010\b\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH&\u00f8\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\r\u00c0\u0006\u0001" }, d2 = { "Lru/elementcraft/commons/__libraries__/okio/Sink;", "Ljava/io/Closeable;", "Ljava/io/Flushable;", "close", "", "flush", "timeout", "Lru/elementcraft/commons/__libraries__/okio/Timeout;", "write", "source", "Lru/elementcraft/commons/__libraries__/okio/Buffer;", "byteCount", "", "ru.elementcraft.commons.__libraries__.okio" })
public interface Sink extends Closeable, Flushable
{
    void write(@NotNull final Buffer p0, final long p1) throws IOException;
    
    void flush() throws IOException;
    
    @NotNull
    Timeout timeout();
    
    void close() throws IOException;
}
