// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.okhttp3.internal.http2;

import java.net.ProtocolException;
import ru.elementcraft.commons.__libraries__.okhttp3.internal.http.StatusLine;
import java.util.Locale;
import ru.elementcraft.commons.__libraries__.okhttp3.internal.http.RequestLine;
import java.util.ArrayList;
import kotlin.jvm.internal.DefaultConstructorMarker;
import ru.elementcraft.commons.__libraries__.okio.Source;
import ru.elementcraft.commons.__libraries__.okhttp3.internal.Util;
import ru.elementcraft.commons.__libraries__.okhttp3.internal.http.HttpHeaders;
import ru.elementcraft.commons.__libraries__.okhttp3.Headers;
import ru.elementcraft.commons.__libraries__.okhttp3.Response;
import java.util.concurrent.TimeUnit;
import java.io.IOException;
import ru.elementcraft.commons.__libraries__.okio.Sink;
import ru.elementcraft.commons.__libraries__.okhttp3.Request;
import kotlin.jvm.internal.Intrinsics;
import ru.elementcraft.commons.__libraries__.okhttp3.OkHttpClient;
import java.util.List;
import ru.elementcraft.commons.__libraries__.okhttp3.Protocol;
import org.jetbrains.annotations.Nullable;
import ru.elementcraft.commons.__libraries__.okhttp3.internal.http.RealInterceptorChain;
import ru.elementcraft.commons.__libraries__.okhttp3.internal.connection.RealConnection;
import org.jetbrains.annotations.NotNull;
import kotlin.Metadata;
import ru.elementcraft.commons.__libraries__.okhttp3.internal.http.ExchangeCodec;

@Metadata(mv = { 1, 8, 0 }, k = 1, xi = 48, d1 = { "\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 (2\u00020\u0001:\u0001(B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJ\b\u0010\u0013\u001a\u00020\u0014H\u0016J\u0018\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001aH\u0016J\b\u0010\u001b\u001a\u00020\u0014H\u0016J\b\u0010\u001c\u001a\u00020\u0014H\u0016J\u0010\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020 H\u0016J\u0012\u0010!\u001a\u0004\u0018\u00010\"2\u0006\u0010#\u001a\u00020\fH\u0016J\u0010\u0010$\u001a\u00020\u001a2\u0006\u0010\u001f\u001a\u00020 H\u0016J\b\u0010%\u001a\u00020&H\u0016J\u0010\u0010'\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u0018H\u0016R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006)" }, d2 = { "Lru/elementcraft/commons/__libraries__/okhttp3/internal/http2/Http2ExchangeCodec;", "Lru/elementcraft/commons/__libraries__/okhttp3/internal/http/ExchangeCodec;", "client", "Lru/elementcraft/commons/__libraries__/okhttp3/OkHttpClient;", "connection", "Lru/elementcraft/commons/__libraries__/okhttp3/internal/connection/RealConnection;", "chain", "Lru/elementcraft/commons/__libraries__/okhttp3/internal/http/RealInterceptorChain;", "http2Connection", "Lru/elementcraft/commons/__libraries__/okhttp3/internal/http2/Http2Connection;", "(Lokhttp3/OkHttpClient;Lokhttp3/internal/connection/RealConnection;Lokhttp3/internal/http/RealInterceptorChain;Lokhttp3/internal/http2/Http2Connection;)V", "canceled", "", "getConnection", "()Lokhttp3/internal/connection/RealConnection;", "protocol", "Lru/elementcraft/commons/__libraries__/okhttp3/Protocol;", "stream", "Lru/elementcraft/commons/__libraries__/okhttp3/internal/http2/Http2Stream;", "cancel", "", "createRequestBody", "Lru/elementcraft/commons/__libraries__/okio/Sink;", "request", "Lru/elementcraft/commons/__libraries__/okhttp3/Request;", "contentLength", "", "finishRequest", "flushRequest", "openResponseBodySource", "Lru/elementcraft/commons/__libraries__/okio/Source;", "response", "Lru/elementcraft/commons/__libraries__/okhttp3/Response;", "readResponseHeaders", "Lru/elementcraft/commons/__libraries__/okhttp3/Response$Builder;", "expectContinue", "reportedContentLength", "trailers", "Lru/elementcraft/commons/__libraries__/okhttp3/Headers;", "writeRequestHeaders", "Companion", "okhttp" })
public final class Http2ExchangeCodec implements ExchangeCodec
{
    @NotNull
    public static final Companion Companion;
    @NotNull
    private final RealConnection connection;
    @NotNull
    private final RealInterceptorChain chain;
    @NotNull
    private final Http2Connection http2Connection;
    @Nullable
    private volatile Http2Stream stream;
    @NotNull
    private final Protocol protocol;
    private volatile boolean canceled;
    @NotNull
    private static final String CONNECTION = "connection";
    @NotNull
    private static final String HOST = "host";
    @NotNull
    private static final String KEEP_ALIVE = "keep-alive";
    @NotNull
    private static final String PROXY_CONNECTION = "proxy-connection";
    @NotNull
    private static final String TRANSFER_ENCODING = "transfer-encoding";
    @NotNull
    private static final String TE = "te";
    @NotNull
    private static final String ENCODING = "encoding";
    @NotNull
    private static final String UPGRADE = "upgrade";
    @NotNull
    private static final List<String> HTTP_2_SKIPPED_REQUEST_HEADERS;
    @NotNull
    private static final List<String> HTTP_2_SKIPPED_RESPONSE_HEADERS;
    
    public Http2ExchangeCodec(@NotNull final OkHttpClient client, @NotNull final RealConnection connection, @NotNull final RealInterceptorChain chain, @NotNull final Http2Connection http2Connection) {
        Intrinsics.checkNotNullParameter(client, "client");
        Intrinsics.checkNotNullParameter(connection, "connection");
        Intrinsics.checkNotNullParameter(chain, "chain");
        Intrinsics.checkNotNullParameter(http2Connection, "http2Connection");
        this.connection = connection;
        this.chain = chain;
        this.http2Connection = http2Connection;
        this.protocol = (client.protocols().contains(Protocol.H2_PRIOR_KNOWLEDGE) ? Protocol.H2_PRIOR_KNOWLEDGE : Protocol.HTTP_2);
    }
    
    @NotNull
    @Override
    public RealConnection getConnection() {
        return this.connection;
    }
    
    @NotNull
    @Override
    public Sink createRequestBody(@NotNull final Request request, final long contentLength) {
        Intrinsics.checkNotNullParameter(request, "request");
        final Http2Stream stream = this.stream;
        Intrinsics.checkNotNull(stream);
        return stream.getSink();
    }
    
    @Override
    public void writeRequestHeaders(@NotNull final Request request) {
        Intrinsics.checkNotNullParameter(request, "request");
        if (this.stream != null) {
            return;
        }
        final boolean hasRequestBody = request.body() != null;
        final List requestHeaders = Http2ExchangeCodec.Companion.http2HeadersList(request);
        this.stream = this.http2Connection.newStream(requestHeaders, hasRequestBody);
        if (this.canceled) {
            final Http2Stream stream = this.stream;
            Intrinsics.checkNotNull(stream);
            stream.closeLater(ErrorCode.CANCEL);
            throw new IOException("Canceled");
        }
        final Http2Stream stream2 = this.stream;
        Intrinsics.checkNotNull(stream2);
        stream2.readTimeout().timeout(this.chain.getReadTimeoutMillis$okhttp(), TimeUnit.MILLISECONDS);
        final Http2Stream stream3 = this.stream;
        Intrinsics.checkNotNull(stream3);
        stream3.writeTimeout().timeout(this.chain.getWriteTimeoutMillis$okhttp(), TimeUnit.MILLISECONDS);
    }
    
    @Override
    public void flushRequest() {
        this.http2Connection.flush();
    }
    
    @Override
    public void finishRequest() {
        final Http2Stream stream = this.stream;
        Intrinsics.checkNotNull(stream);
        stream.getSink().close();
    }
    
    @Nullable
    @Override
    public Response.Builder readResponseHeaders(final boolean expectContinue) {
        final Http2Stream stream2 = this.stream;
        if (stream2 == null) {
            throw new IOException("stream wasn't created");
        }
        final Http2Stream stream = stream2;
        final Headers headers = stream.takeHeaders();
        final Response.Builder responseBuilder = Http2ExchangeCodec.Companion.readHttp2HeadersList(headers, this.protocol);
        return (expectContinue && responseBuilder.getCode$okhttp() == 100) ? null : responseBuilder;
    }
    
    @Override
    public long reportedContentLength(@NotNull final Response response) {
        Intrinsics.checkNotNullParameter(response, "response");
        return HttpHeaders.promisesBody(response) ? Util.headersContentLength(response) : 0L;
    }
    
    @NotNull
    @Override
    public Source openResponseBodySource(@NotNull final Response response) {
        Intrinsics.checkNotNullParameter(response, "response");
        final Http2Stream stream = this.stream;
        Intrinsics.checkNotNull(stream);
        return stream.getSource$okhttp();
    }
    
    @NotNull
    @Override
    public Headers trailers() {
        final Http2Stream stream = this.stream;
        Intrinsics.checkNotNull(stream);
        return stream.trailers();
    }
    
    @Override
    public void cancel() {
        this.canceled = true;
        final Http2Stream stream = this.stream;
        if (stream != null) {
            stream.closeLater(ErrorCode.CANCEL);
        }
    }
    
    public static final /* synthetic */ List access$getHTTP_2_SKIPPED_REQUEST_HEADERS$cp() {
        return Http2ExchangeCodec.HTTP_2_SKIPPED_REQUEST_HEADERS;
    }
    
    public static final /* synthetic */ List access$getHTTP_2_SKIPPED_RESPONSE_HEADERS$cp() {
        return Http2ExchangeCodec.HTTP_2_SKIPPED_RESPONSE_HEADERS;
    }
    
    static {
        Companion = new Companion(null);
        HTTP_2_SKIPPED_REQUEST_HEADERS = Util.immutableListOf("connection", "host", "keep-alive", "proxy-connection", "te", "transfer-encoding", "encoding", "upgrade", ":method", ":path", ":scheme", ":authority");
        HTTP_2_SKIPPED_RESPONSE_HEADERS = Util.immutableListOf("connection", "host", "keep-alive", "proxy-connection", "te", "transfer-encoding", "encoding", "upgrade");
    }
    
    @Metadata(mv = { 1, 8, 0 }, k = 1, xi = 48, d1 = { "\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0014\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00100\b2\u0006\u0010\u0011\u001a\u00020\u0012J\u0016\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0018R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u0014\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0019" }, d2 = { "Lru/elementcraft/commons/__libraries__/okhttp3/internal/http2/Http2ExchangeCodec$Companion;", "", "()V", "CONNECTION", "", "ENCODING", "HOST", "HTTP_2_SKIPPED_REQUEST_HEADERS", "", "HTTP_2_SKIPPED_RESPONSE_HEADERS", "KEEP_ALIVE", "PROXY_CONNECTION", "TE", "TRANSFER_ENCODING", "UPGRADE", "http2HeadersList", "Lru/elementcraft/commons/__libraries__/okhttp3/internal/http2/Header;", "request", "Lru/elementcraft/commons/__libraries__/okhttp3/Request;", "readHttp2HeadersList", "Lru/elementcraft/commons/__libraries__/okhttp3/Response$Builder;", "headerBlock", "Lru/elementcraft/commons/__libraries__/okhttp3/Headers;", "protocol", "Lru/elementcraft/commons/__libraries__/okhttp3/Protocol;", "okhttp" })
    public static final class Companion
    {
        private Companion() {
        }
        
        @NotNull
        public final List<Header> http2HeadersList(@NotNull final Request request) {
            Intrinsics.checkNotNullParameter(request, "request");
            final Headers headers = request.headers();
            final ArrayList result = new ArrayList(headers.size() + 4);
            result.add(new Header(Header.TARGET_METHOD, request.method()));
            result.add(new Header(Header.TARGET_PATH, RequestLine.INSTANCE.requestPath(request.url())));
            final String host = request.header("Host");
            if (host != null) {
                result.add(new Header(Header.TARGET_AUTHORITY, host));
            }
            result.add(new Header(Header.TARGET_SCHEME, request.url().scheme()));
            for (int i = 0; i < headers.size(); ++i) {
                final String name2 = headers.name(i);
                final Locale us = Locale.US;
                Intrinsics.checkNotNullExpressionValue(us, "US");
                final String lowerCase = name2.toLowerCase(us);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "this as java.lang.String).toLowerCase(locale)");
                final String name = lowerCase;
                if (!Http2ExchangeCodec.access$getHTTP_2_SKIPPED_REQUEST_HEADERS$cp().contains(name) || (Intrinsics.areEqual(name, "te") && Intrinsics.areEqual(headers.value(i), "trailers"))) {
                    result.add(new Header(name, headers.value(i)));
                }
            }
            return result;
        }
        
        @NotNull
        public final Response.Builder readHttp2HeadersList(@NotNull final Headers headerBlock, @NotNull final Protocol protocol) {
            Intrinsics.checkNotNullParameter(headerBlock, "headerBlock");
            Intrinsics.checkNotNullParameter(protocol, "protocol");
            StatusLine statusLine = null;
            final Headers.Builder headersBuilder = new Headers.Builder();
            for (int i = 0; i < headerBlock.size(); ++i) {
                final String name = headerBlock.name(i);
                final String value = headerBlock.value(i);
                if (Intrinsics.areEqual(name, ":status")) {
                    statusLine = StatusLine.Companion.parse("HTTP/1.1 " + value);
                }
                else if (!Http2ExchangeCodec.access$getHTTP_2_SKIPPED_RESPONSE_HEADERS$cp().contains(name)) {
                    headersBuilder.addLenient$okhttp(name, value);
                }
            }
            if (statusLine == null) {
                throw new ProtocolException("Expected ':status' header not present");
            }
            return new Response.Builder().protocol(protocol).code(statusLine.code).message(statusLine.message).headers(headersBuilder.build());
        }
    }
}
