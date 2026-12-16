// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.okhttp3.internal.http;

import ru.elementcraft.commons.__libraries__.okhttp3.Headers;
import ru.elementcraft.commons.__libraries__.okio.Source;
import org.jetbrains.annotations.Nullable;
import ru.elementcraft.commons.__libraries__.okhttp3.Response;
import java.io.IOException;
import ru.elementcraft.commons.__libraries__.okio.Sink;
import ru.elementcraft.commons.__libraries__.okhttp3.Request;
import ru.elementcraft.commons.__libraries__.okhttp3.internal.connection.RealConnection;
import org.jetbrains.annotations.NotNull;
import kotlin.Metadata;

@Metadata(mv = { 1, 8, 0 }, k = 1, xi = 48, d1 = { "\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u0000 \u001c2\u00020\u0001:\u0001\u001cJ\b\u0010\u0006\u001a\u00020\u0007H&J\u0018\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH&J\b\u0010\u000e\u001a\u00020\u0007H&J\b\u0010\u000f\u001a\u00020\u0007H&J\u0010\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013H&J\u0012\u0010\u0014\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0016\u001a\u00020\u0017H&J\u0010\u0010\u0018\u001a\u00020\r2\u0006\u0010\u0012\u001a\u00020\u0013H&J\b\u0010\u0019\u001a\u00020\u001aH&J\u0010\u0010\u001b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u000bH&R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u001d" }, d2 = { "Lru/elementcraft/commons/__libraries__/okhttp3/internal/http/ExchangeCodec;", "", "connection", "Lru/elementcraft/commons/__libraries__/okhttp3/internal/connection/RealConnection;", "getConnection", "()Lokhttp3/internal/connection/RealConnection;", "cancel", "", "createRequestBody", "Lru/elementcraft/commons/__libraries__/okio/Sink;", "request", "Lru/elementcraft/commons/__libraries__/okhttp3/Request;", "contentLength", "", "finishRequest", "flushRequest", "openResponseBodySource", "Lru/elementcraft/commons/__libraries__/okio/Source;", "response", "Lru/elementcraft/commons/__libraries__/okhttp3/Response;", "readResponseHeaders", "Lru/elementcraft/commons/__libraries__/okhttp3/Response$Builder;", "expectContinue", "", "reportedContentLength", "trailers", "Lru/elementcraft/commons/__libraries__/okhttp3/Headers;", "writeRequestHeaders", "Companion", "okhttp" })
public interface ExchangeCodec
{
    @NotNull
    public static final Companion Companion = ExchangeCodec.Companion.$$INSTANCE;
    public static final int DISCARD_STREAM_TIMEOUT_MILLIS = 100;
    
    @NotNull
    RealConnection getConnection();
    
    @NotNull
    Sink createRequestBody(@NotNull final Request p0, final long p1) throws IOException;
    
    void writeRequestHeaders(@NotNull final Request p0) throws IOException;
    
    void flushRequest() throws IOException;
    
    void finishRequest() throws IOException;
    
    @Nullable
    Response.Builder readResponseHeaders(final boolean p0) throws IOException;
    
    long reportedContentLength(@NotNull final Response p0) throws IOException;
    
    @NotNull
    Source openResponseBodySource(@NotNull final Response p0) throws IOException;
    
    @NotNull
    Headers trailers() throws IOException;
    
    void cancel();
    
    @Metadata(mv = { 1, 8, 0 }, k = 1, xi = 48, d1 = { "\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0005" }, d2 = { "Lru/elementcraft/commons/__libraries__/okhttp3/internal/http/ExchangeCodec$Companion;", "", "()V", "DISCARD_STREAM_TIMEOUT_MILLIS", "", "okhttp" })
    public static final class Companion
    {
        static final /* synthetic */ Companion $$INSTANCE;
        public static final int DISCARD_STREAM_TIMEOUT_MILLIS = 100;
        
        private Companion() {
        }
        
        static {
            $$INSTANCE = new Companion();
        }
    }
}
