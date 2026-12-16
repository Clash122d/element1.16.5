// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.okhttp3;

import ru.elementcraft.commons.__libraries__.okio.Timeout;
import java.io.IOException;
import org.jetbrains.annotations.NotNull;
import kotlin.Metadata;

@Metadata(mv = { 1, 8, 0 }, k = 1, xi = 48, d1 = { "\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u001a\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001:\u0001\u0011J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0000H&J\u0010\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0007H&J\b\u0010\b\u001a\u00020\tH&J\b\u0010\n\u001a\u00020\u000bH&J\b\u0010\f\u001a\u00020\u000bH&J\b\u0010\r\u001a\u00020\u000eH&J\b\u0010\u000f\u001a\u00020\u0010H&¨\u0006\u0012" }, d2 = { "Lru/elementcraft/commons/__libraries__/okhttp3/Call;", "", "cancel", "", "clone", "enqueue", "responseCallback", "Lru/elementcraft/commons/__libraries__/okhttp3/Callback;", "execute", "Lru/elementcraft/commons/__libraries__/okhttp3/Response;", "isCanceled", "", "isExecuted", "request", "Lru/elementcraft/commons/__libraries__/okhttp3/Request;", "timeout", "Lru/elementcraft/commons/__libraries__/okio/Timeout;", "Factory", "okhttp" })
public interface Call extends Cloneable
{
    @NotNull
    Request request();
    
    @NotNull
    Response execute() throws IOException;
    
    void enqueue(@NotNull final Callback p0);
    
    void cancel();
    
    boolean isExecuted();
    
    boolean isCanceled();
    
    @NotNull
    Timeout timeout();
    
    @NotNull
    Call clone();
    
    @Metadata(mv = { 1, 8, 0 }, k = 1, xi = 48, d1 = { "\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u00e6\u0080\u0001\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006" }, d2 = { "Lru/elementcraft/commons/__libraries__/okhttp3/Call$Factory;", "", "newCall", "Lru/elementcraft/commons/__libraries__/okhttp3/Call;", "request", "Lru/elementcraft/commons/__libraries__/okhttp3/Request;", "okhttp" })
    public interface Factory
    {
        @NotNull
        Call newCall(@NotNull final Request p0);
    }
}
