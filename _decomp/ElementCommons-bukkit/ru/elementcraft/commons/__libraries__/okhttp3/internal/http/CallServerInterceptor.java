// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.okhttp3.internal.http;

import ru.elementcraft.commons.__libraries__.okhttp3.ResponseBody;
import ru.elementcraft.commons.__libraries__.okio.BufferedSink;
import ru.elementcraft.commons.__libraries__.okhttp3.RequestBody;
import ru.elementcraft.commons.__libraries__.okhttp3.Request;
import ru.elementcraft.commons.__libraries__.okhttp3.internal.connection.Exchange;
import java.net.ProtocolException;
import ru.elementcraft.commons.__libraries__.okhttp3.internal.Util;
import java.io.IOException;
import ru.elementcraft.commons.__libraries__.okhttp3.internal.http2.ConnectionShutdownException;
import ru.elementcraft.commons.__libraries__.okio.Okio;
import kotlin.jvm.internal.Intrinsics;
import ru.elementcraft.commons.__libraries__.okhttp3.Response;
import org.jetbrains.annotations.NotNull;
import kotlin.Metadata;
import ru.elementcraft.commons.__libraries__.okhttp3.Interceptor;

@Metadata(mv = { 1, 8, 0 }, k = 1, xi = 48, d1 = { "\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0010\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0016J\u0010\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u000bH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f" }, d2 = { "Lru/elementcraft/commons/__libraries__/okhttp3/internal/http/CallServerInterceptor;", "Lru/elementcraft/commons/__libraries__/okhttp3/Interceptor;", "forWebSocket", "", "(Z)V", "intercept", "Lru/elementcraft/commons/__libraries__/okhttp3/Response;", "chain", "Lru/elementcraft/commons/__libraries__/okhttp3/Interceptor$Chain;", "shouldIgnoreAndWaitForRealResponse", "code", "", "okhttp" })
public final class CallServerInterceptor implements Interceptor
{
    private final boolean forWebSocket;
    
    public CallServerInterceptor(final boolean forWebSocket) {
        this.forWebSocket = forWebSocket;
    }
    
    @NotNull
    @Override
    public Response intercept(@NotNull final Chain chain) throws IOException {
        Intrinsics.checkNotNullParameter(chain, "chain");
        final RealInterceptorChain realChain = (RealInterceptorChain)chain;
        final Exchange exchange$okhttp = realChain.getExchange$okhttp();
        Intrinsics.checkNotNull(exchange$okhttp);
        final Exchange exchange = exchange$okhttp;
        final Request request = realChain.getRequest$okhttp();
        final RequestBody requestBody = request.body();
        final long sentRequestMillis = System.currentTimeMillis();
        boolean invokeStartEvent = true;
        Response.Builder responseBuilder = null;
        IOException sendRequestException = null;
        try {
            exchange.writeRequestHeaders(request);
            if (HttpMethod.permitsRequestBody(request.method()) && requestBody != null) {
                if (StringsKt__StringsJVMKt.equals("100-continue", request.header("Expect"), true)) {
                    exchange.flushRequest();
                    responseBuilder = exchange.readResponseHeaders(true);
                    exchange.responseHeadersStart();
                    invokeStartEvent = false;
                }
                if (responseBuilder == null) {
                    if (requestBody.isDuplex()) {
                        exchange.flushRequest();
                        final BufferedSink bufferedRequestBody = Okio.buffer(exchange.createRequestBody(request, true));
                        requestBody.writeTo(bufferedRequestBody);
                    }
                    else {
                        final BufferedSink bufferedRequestBody = Okio.buffer(exchange.createRequestBody(request, false));
                        requestBody.writeTo(bufferedRequestBody);
                        bufferedRequestBody.close();
                    }
                }
                else {
                    exchange.noRequestBody();
                    if (!exchange.getConnection$okhttp().isMultiplexed$okhttp()) {
                        exchange.noNewExchangesOnConnection();
                    }
                }
            }
            else {
                exchange.noRequestBody();
            }
            if (requestBody == null || !requestBody.isDuplex()) {
                exchange.finishRequest();
            }
        }
        catch (final IOException e) {
            if (e instanceof ConnectionShutdownException) {
                throw e;
            }
            if (!exchange.getHasFailure$okhttp()) {
                throw e;
            }
            sendRequestException = e;
        }
        try {
            if (responseBuilder == null) {
                final Response.Builder responseHeaders = exchange.readResponseHeaders(false);
                Intrinsics.checkNotNull(responseHeaders);
                responseBuilder = responseHeaders;
                if (invokeStartEvent) {
                    exchange.responseHeadersStart();
                    invokeStartEvent = false;
                }
            }
            Response response = responseBuilder.request(request).handshake(exchange.getConnection$okhttp().handshake()).sentRequestAtMillis(sentRequestMillis).receivedResponseAtMillis(System.currentTimeMillis()).build();
            int code = response.code();
            if (this.shouldIgnoreAndWaitForRealResponse(code)) {
                final Response.Builder responseHeaders2 = exchange.readResponseHeaders(false);
                Intrinsics.checkNotNull(responseHeaders2);
                responseBuilder = responseHeaders2;
                if (invokeStartEvent) {
                    exchange.responseHeadersStart();
                }
                response = responseBuilder.request(request).handshake(exchange.getConnection$okhttp().handshake()).sentRequestAtMillis(sentRequestMillis).receivedResponseAtMillis(System.currentTimeMillis()).build();
                code = response.code();
            }
            exchange.responseHeadersEnd(response);
            response = ((this.forWebSocket && code == 101) ? response.newBuilder().body(Util.EMPTY_RESPONSE).build() : response.newBuilder().body(exchange.openResponseBody(response)).build());
            if (StringsKt__StringsJVMKt.equals("close", response.request().header("Connection"), true) || StringsKt__StringsJVMKt.equals("close", Response.header$default(response, "Connection", null, 2, null), true)) {
                exchange.noNewExchangesOnConnection();
            }
            if (code == 204 || code == 205) {
                final ResponseBody body = response.body();
                if (((body != null) ? body.contentLength() : -1L) > 0L) {
                    final StringBuilder append = new StringBuilder().append("HTTP ").append(code).append(" had non-zero Content-Length: ");
                    final ResponseBody body2 = response.body();
                    throw new ProtocolException(append.append((body2 != null) ? Long.valueOf(body2.contentLength()) : null).toString());
                }
            }
            return response;
        }
        catch (final IOException e) {
            if (sendRequestException != null) {
                ExceptionsKt__ExceptionsKt.addSuppressed(sendRequestException, e);
                throw sendRequestException;
            }
            throw e;
        }
    }
    
    private final boolean shouldIgnoreAndWaitForRealResponse(final int code) {
        return code == 100 || (102 <= code && code < 200);
    }
}
