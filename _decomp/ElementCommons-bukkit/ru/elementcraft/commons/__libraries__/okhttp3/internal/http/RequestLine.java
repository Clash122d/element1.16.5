// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.okhttp3.internal.http;

import ru.elementcraft.commons.__libraries__.okhttp3.HttpUrl;
import kotlin.jvm.internal.Intrinsics;
import java.net.Proxy;
import ru.elementcraft.commons.__libraries__.okhttp3.Request;
import org.jetbrains.annotations.NotNull;
import kotlin.Metadata;

@Metadata(mv = { 1, 8, 0 }, k = 1, xi = 48, d1 = { "\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0016\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bJ\u0018\u0010\t\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0002J\u000e\u0010\u000b\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\r¨\u0006\u000e" }, d2 = { "Lru/elementcraft/commons/__libraries__/okhttp3/internal/http/RequestLine;", "", "()V", "get", "", "request", "Lru/elementcraft/commons/__libraries__/okhttp3/Request;", "proxyType", "Ljava/net/Proxy$Type;", "includeAuthorityInRequestLine", "", "requestPath", "url", "Lru/elementcraft/commons/__libraries__/okhttp3/HttpUrl;", "okhttp" })
public final class RequestLine
{
    @NotNull
    public static final RequestLine INSTANCE;
    
    private RequestLine() {
    }
    
    @NotNull
    public final String get(@NotNull final Request request, @NotNull final Proxy.Type proxyType) {
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(proxyType, "proxyType");
        final StringBuilder $this$get_u24lambda_u240;
        final StringBuilder sb = $this$get_u24lambda_u240 = new StringBuilder();
        final int n = 0;
        $this$get_u24lambda_u240.append(request.method());
        $this$get_u24lambda_u240.append(' ');
        if (RequestLine.INSTANCE.includeAuthorityInRequestLine(request, proxyType)) {
            $this$get_u24lambda_u240.append(request.url());
        }
        else {
            $this$get_u24lambda_u240.append(RequestLine.INSTANCE.requestPath(request.url()));
        }
        $this$get_u24lambda_u240.append(" HTTP/1.1");
        final String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "StringBuilder().apply(builderAction).toString()");
        return string;
    }
    
    private final boolean includeAuthorityInRequestLine(final Request request, final Proxy.Type proxyType) {
        return !request.isHttps() && proxyType == Proxy.Type.HTTP;
    }
    
    @NotNull
    public final String requestPath(@NotNull final HttpUrl url) {
        Intrinsics.checkNotNullParameter(url, "url");
        final String path = url.encodedPath();
        final String query = url.encodedQuery();
        return (query != null) ? (path + '?' + query) : path;
    }
    
    static {
        INSTANCE = new RequestLine();
    }
}
