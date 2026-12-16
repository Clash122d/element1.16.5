// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.okhttp3;

import org.jetbrains.annotations.Nullable;
import java.net.Socket;
import org.jetbrains.annotations.NotNull;
import kotlin.Metadata;

@Metadata(mv = { 1, 8, 0 }, k = 1, xi = 48, d1 = { "\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\n\u0010\u0002\u001a\u0004\u0018\u00010\u0003H&J\b\u0010\u0004\u001a\u00020\u0005H&J\b\u0010\u0006\u001a\u00020\u0007H&J\b\u0010\b\u001a\u00020\tH&¨\u0006\n" }, d2 = { "Lru/elementcraft/commons/__libraries__/okhttp3/Connection;", "", "handshake", "Lru/elementcraft/commons/__libraries__/okhttp3/Handshake;", "protocol", "Lru/elementcraft/commons/__libraries__/okhttp3/Protocol;", "route", "Lru/elementcraft/commons/__libraries__/okhttp3/Route;", "socket", "Ljava/net/Socket;", "okhttp" })
public interface Connection
{
    @NotNull
    Route route();
    
    @NotNull
    Socket socket();
    
    @Nullable
    Handshake handshake();
    
    @NotNull
    Protocol protocol();
}
