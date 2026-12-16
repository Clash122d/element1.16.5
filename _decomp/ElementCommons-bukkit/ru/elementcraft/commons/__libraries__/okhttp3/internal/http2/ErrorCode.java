// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.okhttp3.internal.http2;

import org.jetbrains.annotations.Nullable;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import kotlin.Metadata;

@Metadata(mv = { 1, 8, 0 }, k = 1, xi = 48, d1 = { "\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\u0013\b\u0086\u0001\u0018\u0000 \u00152\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0015B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014¨\u0006\u0016" }, d2 = { "Lru/elementcraft/commons/__libraries__/okhttp3/internal/http2/ErrorCode;", "", "httpCode", "", "(Ljava/lang/String;II)V", "getHttpCode", "()I", "NO_ERROR", "PROTOCOL_ERROR", "INTERNAL_ERROR", "FLOW_CONTROL_ERROR", "SETTINGS_TIMEOUT", "STREAM_CLOSED", "FRAME_SIZE_ERROR", "REFUSED_STREAM", "CANCEL", "COMPRESSION_ERROR", "CONNECT_ERROR", "ENHANCE_YOUR_CALM", "INADEQUATE_SECURITY", "HTTP_1_1_REQUIRED", "Companion", "okhttp" })
public enum ErrorCode
{
    @NotNull
    public static final Companion Companion;
    private final int httpCode;
    
    NO_ERROR(0), 
    PROTOCOL_ERROR(1), 
    INTERNAL_ERROR(2), 
    FLOW_CONTROL_ERROR(3), 
    SETTINGS_TIMEOUT(4), 
    STREAM_CLOSED(5), 
    FRAME_SIZE_ERROR(6), 
    REFUSED_STREAM(7), 
    CANCEL(8), 
    COMPRESSION_ERROR(9), 
    CONNECT_ERROR(10), 
    ENHANCE_YOUR_CALM(11), 
    INADEQUATE_SECURITY(12), 
    HTTP_1_1_REQUIRED(13);
    
    private ErrorCode(final int httpCode) {
        this.httpCode = httpCode;
    }
    
    public final int getHttpCode() {
        return this.httpCode;
    }
    
    static {
        Companion = new Companion(null);
    }
    
    @Metadata(mv = { 1, 8, 0 }, k = 1, xi = 48, d1 = { "\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u0006¨\u0006\u0007" }, d2 = { "Lru/elementcraft/commons/__libraries__/okhttp3/internal/http2/ErrorCode$Companion;", "", "()V", "fromHttp2", "Lru/elementcraft/commons/__libraries__/okhttp3/internal/http2/ErrorCode;", "code", "", "okhttp" })
    @SourceDebugExtension({ "SMAP\nErrorCode.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ErrorCode.kt\nokhttp3/internal/http2/ErrorCode$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,53:1\n1#2:54\n*E\n" })
    public static final class Companion
    {
        private Companion() {
        }
        
        @Nullable
        public final ErrorCode fromHttp2(final int code) {
            final ErrorCode[] values = ErrorCode.values();
            for (int i = 0; i < values.length; ++i) {
                final ErrorCode it = values[i];
                final int n = 0;
                if (it.getHttpCode() == code) {
                    return it;
                }
            }
            return null;
        }
    }
}
