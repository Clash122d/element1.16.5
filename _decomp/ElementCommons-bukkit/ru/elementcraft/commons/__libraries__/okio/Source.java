// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.okio;

import java.io.IOException;
import org.jetbrains.annotations.NotNull;
import kotlin.Metadata;
import java.io.Closeable;

@Metadata(mv = { 1, 9, 0 }, k = 1, xi = 48, d1 = { "\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00060\u0001j\u0002`\u0002J\b\u0010\u0003\u001a\u00020\u0004H&J\u0018\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0006H&J\b\u0010\n\u001a\u00020\u000bH&\u00f8\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\f\u00c0\u0006\u0001" }, d2 = { "Lru/elementcraft/commons/__libraries__/okio/Source;", "Ljava/io/Closeable;", "Lru/elementcraft/commons/__libraries__/okio/Closeable;", "close", "", "read", "", "sink", "Lru/elementcraft/commons/__libraries__/okio/Buffer;", "byteCount", "timeout", "Lru/elementcraft/commons/__libraries__/okio/Timeout;", "ru.elementcraft.commons.__libraries__.okio" })
public interface Source extends Closeable
{
    long read(@NotNull final Buffer p0, final long p1) throws IOException;
    
    @NotNull
    Timeout timeout();
    
    void close() throws IOException;
}
