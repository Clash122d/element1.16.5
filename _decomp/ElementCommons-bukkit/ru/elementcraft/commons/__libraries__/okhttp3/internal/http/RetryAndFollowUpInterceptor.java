// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.okhttp3.internal.http;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.text.Regex;
import ru.elementcraft.commons.__libraries__.okhttp3.HttpUrl;
import ru.elementcraft.commons.__libraries__.okhttp3.Route;
import ru.elementcraft.commons.__libraries__.okhttp3.internal.connection.RealConnection;
import java.net.Proxy;
import javax.net.ssl.SSLPeerUnverifiedException;
import java.security.cert.CertificateException;
import javax.net.ssl.SSLHandshakeException;
import java.net.SocketTimeoutException;
import java.io.InterruptedIOException;
import java.io.FileNotFoundException;
import ru.elementcraft.commons.__libraries__.okhttp3.RequestBody;
import ru.elementcraft.commons.__libraries__.okhttp3.internal.connection.Exchange;
import ru.elementcraft.commons.__libraries__.okhttp3.internal.connection.RealCall;
import ru.elementcraft.commons.__libraries__.okhttp3.Request;
import java.net.ProtocolException;
import java.io.Closeable;
import ru.elementcraft.commons.__libraries__.okhttp3.ResponseBody;
import ru.elementcraft.commons.__libraries__.okhttp3.internal.http2.ConnectionShutdownException;
import ru.elementcraft.commons.__libraries__.okhttp3.internal.connection.RouteException;
import java.util.Collection;
import java.util.List;
import ru.elementcraft.commons.__libraries__.okhttp3.internal.Util;
import java.io.IOException;
import ru.elementcraft.commons.__libraries__.okhttp3.Response;
import kotlin.jvm.internal.Intrinsics;
import ru.elementcraft.commons.__libraries__.okhttp3.OkHttpClient;
import org.jetbrains.annotations.NotNull;
import kotlin.Metadata;
import ru.elementcraft.commons.__libraries__.okhttp3.Interceptor;

@Metadata(mv = { 1, 8, 0 }, k = 1, xi = 48, d1 = { "\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u0000 \u001e2\u00020\u0001:\u0001\u001eB\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u001a\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0002J\u001c\u0010\u000b\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0007\u001a\u00020\b2\b\u0010\f\u001a\u0004\u0018\u00010\rH\u0002J\u0010\u0010\u000e\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J\u0018\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0012H\u0002J(\u0010\u0016\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u0012H\u0002J\u0018\u0010\u001a\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0019\u001a\u00020\u0006H\u0002J\u0018\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\u001d\u001a\u00020\u001cH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001f" }, d2 = { "Lru/elementcraft/commons/__libraries__/okhttp3/internal/http/RetryAndFollowUpInterceptor;", "Lru/elementcraft/commons/__libraries__/okhttp3/Interceptor;", "client", "Lru/elementcraft/commons/__libraries__/okhttp3/OkHttpClient;", "(Lokhttp3/OkHttpClient;)V", "buildRedirectRequest", "Lru/elementcraft/commons/__libraries__/okhttp3/Request;", "userResponse", "Lru/elementcraft/commons/__libraries__/okhttp3/Response;", "method", "", "followUpRequest", "exchange", "Lru/elementcraft/commons/__libraries__/okhttp3/internal/connection/Exchange;", "intercept", "chain", "Lru/elementcraft/commons/__libraries__/okhttp3/Interceptor$Chain;", "isRecoverable", "", "e", "Ljava/io/IOException;", "requestSendStarted", "recover", "call", "Lru/elementcraft/commons/__libraries__/okhttp3/internal/connection/RealCall;", "userRequest", "requestIsOneShot", "retryAfter", "", "defaultDelay", "Companion", "okhttp" })
public final class RetryAndFollowUpInterceptor implements Interceptor
{
    @NotNull
    public static final Companion Companion;
    @NotNull
    private final OkHttpClient client;
    private static final int MAX_FOLLOW_UPS = 20;
    
    public RetryAndFollowUpInterceptor(@NotNull final OkHttpClient client) {
        Intrinsics.checkNotNullParameter(client, "client");
        this.client = client;
    }
    
    @NotNull
    @Override
    public Response intercept(@NotNull final Chain chain) throws IOException {
        Intrinsics.checkNotNullParameter(chain, "chain");
        final RealInterceptorChain realChain = (RealInterceptorChain)chain;
        Request request = ((RealInterceptorChain)chain).getRequest$okhttp();
        final RealCall call = realChain.getCall$okhttp();
        int followUpCount = 0;
        Response priorResponse = null;
        boolean newExchangeFinder = true;
        List recoveredFailures = CollectionsKt__CollectionsKt.emptyList();
        while (true) {
            call.enterNetworkInterceptorExchange(request, newExchangeFinder);
            Response response = null;
            boolean closeActiveExchange = true;
            try {
                if (call.isCanceled()) {
                    throw new IOException("Canceled");
                }
                try {
                    response = realChain.proceed(request);
                    newExchangeFinder = true;
                }
                catch (final RouteException e) {
                    if (!this.recover(e.getLastConnectException(), call, request, false)) {
                        throw Util.withSuppressed(e.getFirstConnectException(), recoveredFailures);
                    }
                    recoveredFailures = CollectionsKt___CollectionsKt.plus(recoveredFailures, e.getFirstConnectException());
                    newExchangeFinder = false;
                    continue;
                }
                catch (final IOException e2) {
                    if (!this.recover(e2, call, request, !(e2 instanceof ConnectionShutdownException))) {
                        throw Util.withSuppressed(e2, recoveredFailures);
                    }
                    recoveredFailures = CollectionsKt___CollectionsKt.plus(recoveredFailures, e2);
                    newExchangeFinder = false;
                    continue;
                }
                if (priorResponse != null) {
                    response = response.newBuilder().priorResponse(priorResponse.newBuilder().body(null).build()).build();
                }
                final Exchange exchange = call.getInterceptorScopedExchange$okhttp();
                final Request followUp = this.followUpRequest(response, exchange);
                if (followUp == null) {
                    if (exchange != null && exchange.isDuplex$okhttp()) {
                        call.timeoutEarlyExit();
                    }
                    closeActiveExchange = false;
                    return response;
                }
                final RequestBody followUpBody = followUp.body();
                if (followUpBody != null && followUpBody.isOneShot()) {
                    closeActiveExchange = false;
                    return response;
                }
                final ResponseBody body = response.body();
                if (body != null) {
                    Util.closeQuietly(body);
                }
                if (++followUpCount > 20) {
                    throw new ProtocolException("Too many follow-up requests: " + followUpCount);
                }
                request = followUp;
                priorResponse = response;
            }
            finally {
                call.exitNetworkInterceptorExchange$okhttp(closeActiveExchange);
            }
        }
    }
    
    private final boolean recover(final IOException e, final RealCall call, final Request userRequest, final boolean requestSendStarted) {
        return this.client.retryOnConnectionFailure() && (!requestSendStarted || !this.requestIsOneShot(e, userRequest)) && this.isRecoverable(e, requestSendStarted) && call.retryAfterFailure();
    }
    
    private final boolean requestIsOneShot(final IOException e, final Request userRequest) {
        final RequestBody requestBody = userRequest.body();
        return (requestBody != null && requestBody.isOneShot()) || e instanceof FileNotFoundException;
    }
    
    private final boolean isRecoverable(final IOException e, final boolean requestSendStarted) {
        if (e instanceof ProtocolException) {
            return false;
        }
        if (e instanceof InterruptedIOException) {
            return e instanceof SocketTimeoutException && !requestSendStarted;
        }
        return (!(e instanceof SSLHandshakeException) || !(e.getCause() instanceof CertificateException)) && !(e instanceof SSLPeerUnverifiedException);
    }
    
    private final Request followUpRequest(final Response userResponse, final Exchange exchange) throws IOException {
        Route route2 = null;
        Label_0020: {
            if (exchange != null) {
                final RealConnection connection$okhttp = exchange.getConnection$okhttp();
                if (connection$okhttp != null) {
                    route2 = connection$okhttp.route();
                    break Label_0020;
                }
            }
            route2 = null;
        }
        final Route route = route2;
        final int responseCode = userResponse.code();
        final String method = userResponse.request().method();
        switch (responseCode) {
            case 407: {
                final Route object = route;
                Intrinsics.checkNotNull(object);
                final Proxy selectedProxy = object.proxy();
                if (selectedProxy.type() != Proxy.Type.HTTP) {
                    throw new ProtocolException("Received HTTP_PROXY_AUTH (407) code while not using proxy");
                }
                return this.client.proxyAuthenticator().authenticate(route, userResponse);
            }
            case 401: {
                return this.client.authenticator().authenticate(route, userResponse);
            }
            case 300:
            case 301:
            case 302:
            case 303:
            case 307:
            case 308: {
                return this.buildRedirectRequest(userResponse, method);
            }
            case 408: {
                if (!this.client.retryOnConnectionFailure()) {
                    return null;
                }
                final RequestBody requestBody = userResponse.request().body();
                if (requestBody != null && requestBody.isOneShot()) {
                    return null;
                }
                final Response priorResponse = userResponse.priorResponse();
                if (priorResponse != null && priorResponse.code() == 408) {
                    return null;
                }
                if (this.retryAfter(userResponse, 0) > 0) {
                    return null;
                }
                return userResponse.request();
            }
            case 503: {
                final Response priorResponse2 = userResponse.priorResponse();
                if (priorResponse2 != null && priorResponse2.code() == 503) {
                    return null;
                }
                if (this.retryAfter(userResponse, Integer.MAX_VALUE) == 0) {
                    return userResponse.request();
                }
                return null;
            }
            case 421: {
                final RequestBody requestBody = userResponse.request().body();
                if (requestBody != null && requestBody.isOneShot()) {
                    return null;
                }
                if (exchange == null || !exchange.isCoalescedConnection$okhttp()) {
                    return null;
                }
                exchange.getConnection$okhttp().noCoalescedConnections$okhttp();
                return userResponse.request();
            }
            default: {
                return null;
            }
        }
    }
    
    private final Request buildRedirectRequest(final Response userResponse, final String method) {
        if (!this.client.followRedirects()) {
            return null;
        }
        final String header$default = Response.header$default(userResponse, "Location", null, 2, null);
        if (header$default == null) {
            return null;
        }
        final String location = header$default;
        final HttpUrl resolve = userResponse.request().url().resolve(location);
        if (resolve == null) {
            return null;
        }
        final HttpUrl url = resolve;
        final boolean sameScheme = Intrinsics.areEqual(url.scheme(), userResponse.request().url().scheme());
        if (!sameScheme && !this.client.followSslRedirects()) {
            return null;
        }
        final Request.Builder requestBuilder = userResponse.request().newBuilder();
        if (HttpMethod.permitsRequestBody(method)) {
            final int responseCode = userResponse.code();
            final boolean maintainBody = HttpMethod.INSTANCE.redirectsWithBody(method) || responseCode == 308 || responseCode == 307;
            if (HttpMethod.INSTANCE.redirectsToGet(method) && responseCode != 308 && responseCode != 307) {
                requestBuilder.method("GET", null);
            }
            else {
                final RequestBody requestBody = maintainBody ? userResponse.request().body() : null;
                requestBuilder.method(method, requestBody);
            }
            if (!maintainBody) {
                requestBuilder.removeHeader("Transfer-Encoding");
                requestBuilder.removeHeader("Content-Length");
                requestBuilder.removeHeader("Content-Type");
            }
        }
        if (!Util.canReuseConnectionFor(userResponse.request().url(), url)) {
            requestBuilder.removeHeader("Authorization");
        }
        return requestBuilder.url(url).build();
    }
    
    private final int retryAfter(final Response userResponse, final int defaultDelay) {
        final String header$default = Response.header$default(userResponse, "Retry-After", null, 2, null);
        if (header$default == null) {
            return defaultDelay;
        }
        final String header = header$default;
        if (new Regex("\\d+").matches(header)) {
            final Integer value = Integer.valueOf(header);
            Intrinsics.checkNotNullExpressionValue(value, "valueOf(header)");
            return value.intValue();
        }
        return Integer.MAX_VALUE;
    }
    
    static {
        Companion = new Companion(null);
    }
    
    @Metadata(mv = { 1, 8, 0 }, k = 1, xi = 48, d1 = { "\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0005" }, d2 = { "Lru/elementcraft/commons/__libraries__/okhttp3/internal/http/RetryAndFollowUpInterceptor$Companion;", "", "()V", "MAX_FOLLOW_UPS", "", "okhttp" })
    public static final class Companion
    {
        private Companion() {
        }
    }
}
