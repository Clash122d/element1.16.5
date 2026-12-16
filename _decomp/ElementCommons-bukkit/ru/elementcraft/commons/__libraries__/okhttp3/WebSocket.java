// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.okhttp3;

import org.jetbrains.annotations.Nullable;
import ru.elementcraft.commons.__libraries__.okio.ByteString;
import org.jetbrains.annotations.NotNull;
import kotlin.Metadata;

@Metadata(mv = { 1, 8, 0 }, k = 1, xi = 48, d1 = { "\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001:\u0001\u0012J\b\u0010\u0002\u001a\u00020\u0003H&J\u001a\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tH&J\b\u0010\n\u001a\u00020\u000bH&J\b\u0010\f\u001a\u00020\rH&J\u0010\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\tH&J\u0010\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u0011H&¨\u0006\u0013" }, d2 = { "Lru/elementcraft/commons/__libraries__/okhttp3/WebSocket;", "", "cancel", "", "close", "", "code", "", "reason", "", "queueSize", "", "request", "Lru/elementcraft/commons/__libraries__/okhttp3/Request;", "send", "text", "bytes", "Lru/elementcraft/commons/__libraries__/okio/ByteString;", "Factory", "okhttp" })
public interface WebSocket
{
    @NotNull
    Request request();
    
    long queueSize();
    
    boolean send(@NotNull final String p0);
    
    boolean send(@NotNull final ByteString p0);
    
    boolean close(final int p0, @Nullable final String p1);
    
    void cancel();
    
    @Metadata(mv = { 1, 8, 0 }, k = 1, xi = 48, d1 = { "\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u00e6\u0080\u0001\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&¨\u0006\b" }, d2 = { "Lru/elementcraft/commons/__libraries__/okhttp3/WebSocket$Factory;", "", "newWebSocket", "Lru/elementcraft/commons/__libraries__/okhttp3/WebSocket;", "request", "Lru/elementcraft/commons/__libraries__/okhttp3/Request;", "listener", "Lru/elementcraft/commons/__libraries__/okhttp3/WebSocketListener;", "okhttp" })
    public interface Factory
    {
        @NotNull
        WebSocket newWebSocket(@NotNull final Request p0, @NotNull final WebSocketListener p1);
    }
}
