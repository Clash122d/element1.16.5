// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.okhttp3;

import ru.elementcraft.commons.__libraries__.okhttp3.internal.http.HttpHeaders;
import ru.elementcraft.commons.__libraries__.okio.BufferedSource;
import ru.elementcraft.commons.__libraries__.okio.Source;
import ru.elementcraft.commons.__libraries__.okio.Buffer;
import java.io.IOException;
import kotlin.jvm.JvmOverloads;
import java.util.List;
import kotlin.DeprecationLevel;
import kotlin.ReplaceWith;
import kotlin.Deprecated;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.Intrinsics;
import ru.elementcraft.commons.__libraries__.okhttp3.internal.connection.Exchange;
import org.jetbrains.annotations.Nullable;
import org.jetbrains.annotations.NotNull;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.Metadata;
import java.io.Closeable;

@Metadata(mv = { 1, 8, 0 }, k = 1, xi = 48, d1 = { "\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u00002\u00020\u0001:\u0001FB{\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0000\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0000\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0000\u0012\u0006\u0010\u0013\u001a\u00020\u0014\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017¢\u0006\u0002\u0010\u0018J\u000f\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u0007¢\u0006\u0002\b+J\r\u0010\u001a\u001a\u00020\u001bH\u0007¢\u0006\u0002\b,J\u000f\u0010\u0011\u001a\u0004\u0018\u00010\u0000H\u0007¢\u0006\u0002\b-J\f\u0010.\u001a\b\u0012\u0004\u0012\u0002000/J\b\u00101\u001a\u000202H\u0016J\r\u0010\b\u001a\u00020\tH\u0007¢\u0006\u0002\b3J\u000f\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0007¢\u0006\u0002\b4J\u001e\u00105\u001a\u0004\u0018\u00010\u00072\u0006\u00106\u001a\u00020\u00072\n\b\u0002\u00107\u001a\u0004\u0018\u00010\u0007H\u0007J\r\u0010\f\u001a\u00020\rH\u0007¢\u0006\u0002\b8J\u0014\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00070/2\u0006\u00106\u001a\u00020\u0007J\r\u0010\u0006\u001a\u00020\u0007H\u0007¢\u0006\u0002\b9J\u000f\u0010\u0010\u001a\u0004\u0018\u00010\u0000H\u0007¢\u0006\u0002\b:J\u0006\u0010;\u001a\u00020<J\u000e\u0010=\u001a\u00020\u000f2\u0006\u0010>\u001a\u00020\u0014J\u000f\u0010\u0012\u001a\u0004\u0018\u00010\u0000H\u0007¢\u0006\u0002\b?J\r\u0010\u0004\u001a\u00020\u0005H\u0007¢\u0006\u0002\b@J\r\u0010\u0015\u001a\u00020\u0014H\u0007¢\u0006\u0002\bAJ\r\u0010\u0002\u001a\u00020\u0003H\u0007¢\u0006\u0002\bBJ\r\u0010\u0013\u001a\u00020\u0014H\u0007¢\u0006\u0002\bCJ\b\u0010D\u001a\u00020\u0007H\u0016J\u0006\u0010E\u001a\u00020\rR\u0015\u0010\u000e\u001a\u0004\u0018\u00010\u000f8\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u0019R\u0011\u0010\u001a\u001a\u00020\u001b8G¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u001cR\u0015\u0010\u0011\u001a\u0004\u0018\u00010\u00008\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u001dR\u0013\u0010\b\u001a\u00020\t8\u0007¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u001eR\u0018\u0010\u0016\u001a\u0004\u0018\u00010\u00178\u0001X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u001fR\u0015\u0010\n\u001a\u0004\u0018\u00010\u000b8\u0007¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010 R\u0013\u0010\f\u001a\u00020\r8\u0007¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010!R\u0011\u0010\"\u001a\u00020#8F¢\u0006\u0006\u001a\u0004\b\"\u0010$R\u0011\u0010%\u001a\u00020#8F¢\u0006\u0006\u001a\u0004\b%\u0010$R\u0010\u0010&\u001a\u0004\u0018\u00010\u001bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0013\u0010\u0006\u001a\u00020\u00078\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010'R\u0015\u0010\u0010\u001a\u0004\u0018\u00010\u00008\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u001dR\u0015\u0010\u0012\u001a\u0004\u0018\u00010\u00008\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u001dR\u0013\u0010\u0004\u001a\u00020\u00058\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010(R\u0013\u0010\u0015\u001a\u00020\u00148\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010)R\u0013\u0010\u0002\u001a\u00020\u00038\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010*R\u0013\u0010\u0013\u001a\u00020\u00148\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010)¨\u0006G" }, d2 = { "Lru/elementcraft/commons/__libraries__/okhttp3/Response;", "Ljava/io/Closeable;", "request", "Lru/elementcraft/commons/__libraries__/okhttp3/Request;", "protocol", "Lru/elementcraft/commons/__libraries__/okhttp3/Protocol;", "message", "", "code", "", "handshake", "Lru/elementcraft/commons/__libraries__/okhttp3/Handshake;", "headers", "Lru/elementcraft/commons/__libraries__/okhttp3/Headers;", "body", "Lru/elementcraft/commons/__libraries__/okhttp3/ResponseBody;", "networkResponse", "cacheResponse", "priorResponse", "sentRequestAtMillis", "", "receivedResponseAtMillis", "exchange", "Lru/elementcraft/commons/__libraries__/okhttp3/internal/connection/Exchange;", "(Lokhttp3/Request;Lokhttp3/Protocol;Ljava/lang/String;ILokhttp3/Handshake;Lokhttp3/Headers;Lokhttp3/ResponseBody;Lokhttp3/Response;Lokhttp3/Response;Lokhttp3/Response;JJLokhttp3/internal/connection/Exchange;)V", "()Lokhttp3/ResponseBody;", "cacheControl", "Lru/elementcraft/commons/__libraries__/okhttp3/CacheControl;", "()Lokhttp3/CacheControl;", "()Lokhttp3/Response;", "()I", "()Lokhttp3/internal/connection/Exchange;", "()Lokhttp3/Handshake;", "()Lokhttp3/Headers;", "isRedirect", "", "()Z", "isSuccessful", "lazyCacheControl", "()Ljava/lang/String;", "()Lokhttp3/Protocol;", "()J", "()Lokhttp3/Request;", "-deprecated_body", "-deprecated_cacheControl", "-deprecated_cacheResponse", "challenges", "", "Lru/elementcraft/commons/__libraries__/okhttp3/Challenge;", "close", "", "-deprecated_code", "-deprecated_handshake", "header", "name", "defaultValue", "-deprecated_headers", "-deprecated_message", "-deprecated_networkResponse", "newBuilder", "Lru/elementcraft/commons/__libraries__/okhttp3/Response$Builder;", "peekBody", "byteCount", "-deprecated_priorResponse", "-deprecated_protocol", "-deprecated_receivedResponseAtMillis", "-deprecated_request", "-deprecated_sentRequestAtMillis", "toString", "trailers", "Builder", "okhttp" })
@SourceDebugExtension({ "SMAP\nResponse.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Response.kt\nokhttp3/Response\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,455:1\n1#2:456\n*E\n" })
public final class Response implements Closeable
{
    @NotNull
    private final Request request;
    @NotNull
    private final Protocol protocol;
    @NotNull
    private final String message;
    private final int code;
    @Nullable
    private final Handshake handshake;
    @NotNull
    private final Headers headers;
    @Nullable
    private final ResponseBody body;
    @Nullable
    private final Response networkResponse;
    @Nullable
    private final Response cacheResponse;
    @Nullable
    private final Response priorResponse;
    private final long sentRequestAtMillis;
    private final long receivedResponseAtMillis;
    @Nullable
    private final Exchange exchange;
    @Nullable
    private CacheControl lazyCacheControl;
    
    public Response(@NotNull final Request request, @NotNull final Protocol protocol, @NotNull final String message, final int code, @Nullable final Handshake handshake, @NotNull final Headers headers, @Nullable final ResponseBody body, @Nullable final Response networkResponse, @Nullable final Response cacheResponse, @Nullable final Response priorResponse, final long sentRequestAtMillis, final long receivedResponseAtMillis, @Nullable final Exchange exchange) {
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(protocol, "protocol");
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(headers, "headers");
        this.request = request;
        this.protocol = protocol;
        this.message = message;
        this.code = code;
        this.handshake = handshake;
        this.headers = headers;
        this.body = body;
        this.networkResponse = networkResponse;
        this.cacheResponse = cacheResponse;
        this.priorResponse = priorResponse;
        this.sentRequestAtMillis = sentRequestAtMillis;
        this.receivedResponseAtMillis = receivedResponseAtMillis;
        this.exchange = exchange;
    }
    
    @JvmName(name = "request")
    @NotNull
    public final Request request() {
        return this.request;
    }
    
    @JvmName(name = "protocol")
    @NotNull
    public final Protocol protocol() {
        return this.protocol;
    }
    
    @JvmName(name = "message")
    @NotNull
    public final String message() {
        return this.message;
    }
    
    @JvmName(name = "code")
    public final int code() {
        return this.code;
    }
    
    @JvmName(name = "handshake")
    @Nullable
    public final Handshake handshake() {
        return this.handshake;
    }
    
    @JvmName(name = "headers")
    @NotNull
    public final Headers headers() {
        return this.headers;
    }
    
    @JvmName(name = "body")
    @Nullable
    public final ResponseBody body() {
        return this.body;
    }
    
    @JvmName(name = "networkResponse")
    @Nullable
    public final Response networkResponse() {
        return this.networkResponse;
    }
    
    @JvmName(name = "cacheResponse")
    @Nullable
    public final Response cacheResponse() {
        return this.cacheResponse;
    }
    
    @JvmName(name = "priorResponse")
    @Nullable
    public final Response priorResponse() {
        return this.priorResponse;
    }
    
    @JvmName(name = "sentRequestAtMillis")
    public final long sentRequestAtMillis() {
        return this.sentRequestAtMillis;
    }
    
    @JvmName(name = "receivedResponseAtMillis")
    public final long receivedResponseAtMillis() {
        return this.receivedResponseAtMillis;
    }
    
    @JvmName(name = "exchange")
    @Nullable
    public final Exchange exchange() {
        return this.exchange;
    }
    
    @Deprecated(message = "moved to val", replaceWith = @ReplaceWith(expression = "request", imports = {}), level = DeprecationLevel.ERROR)
    @JvmName(name = "-deprecated_request")
    @NotNull
    @java.lang.Deprecated
    public final Request -deprecated_request() {
        return this.request;
    }
    
    @Deprecated(message = "moved to val", replaceWith = @ReplaceWith(expression = "protocol", imports = {}), level = DeprecationLevel.ERROR)
    @JvmName(name = "-deprecated_protocol")
    @NotNull
    @java.lang.Deprecated
    public final Protocol -deprecated_protocol() {
        return this.protocol;
    }
    
    @Deprecated(message = "moved to val", replaceWith = @ReplaceWith(expression = "code", imports = {}), level = DeprecationLevel.ERROR)
    @JvmName(name = "-deprecated_code")
    @java.lang.Deprecated
    public final int -deprecated_code() {
        return this.code;
    }
    
    public final boolean isSuccessful() {
        final int code = this.code;
        return 200 <= code && code < 300;
    }
    
    @Deprecated(message = "moved to val", replaceWith = @ReplaceWith(expression = "message", imports = {}), level = DeprecationLevel.ERROR)
    @JvmName(name = "-deprecated_message")
    @NotNull
    @java.lang.Deprecated
    public final String -deprecated_message() {
        return this.message;
    }
    
    @Deprecated(message = "moved to val", replaceWith = @ReplaceWith(expression = "handshake", imports = {}), level = DeprecationLevel.ERROR)
    @JvmName(name = "-deprecated_handshake")
    @Nullable
    @java.lang.Deprecated
    public final Handshake -deprecated_handshake() {
        return this.handshake;
    }
    
    @NotNull
    public final List<String> headers(@NotNull final String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        return this.headers.values(name);
    }
    
    @JvmOverloads
    @Nullable
    public final String header(@NotNull final String name, @Nullable final String defaultValue) {
        Intrinsics.checkNotNullParameter(name, "name");
        String value;
        if ((value = this.headers.get(name)) == null) {
            value = defaultValue;
        }
        return value;
    }
    
    public static /* synthetic */ String header$default(final Response response, final String name, String defaultValue, final int n, final Object o) {
        if ((n & 0x2) != 0x0) {
            defaultValue = null;
        }
        return response.header(name, defaultValue);
    }
    
    @Deprecated(message = "moved to val", replaceWith = @ReplaceWith(expression = "headers", imports = {}), level = DeprecationLevel.ERROR)
    @JvmName(name = "-deprecated_headers")
    @NotNull
    @java.lang.Deprecated
    public final Headers -deprecated_headers() {
        return this.headers;
    }
    
    @NotNull
    public final Headers trailers() throws IOException {
        final Exchange exchange = this.exchange;
        if (exchange == null) {
            final int n = 0;
            throw new IllegalStateException("trailers not available".toString());
        }
        return exchange.trailers();
    }
    
    @NotNull
    public final ResponseBody peekBody(final long byteCount) throws IOException {
        final ResponseBody body = this.body;
        Intrinsics.checkNotNull(body);
        final BufferedSource peeked = body.source().peek();
        final Buffer buffer = new Buffer();
        peeked.request(byteCount);
        buffer.write((Source)peeked, Math.min(byteCount, peeked.getBuffer().size()));
        return ResponseBody.Companion.create(buffer, this.body.contentType(), buffer.size());
    }
    
    @Deprecated(message = "moved to val", replaceWith = @ReplaceWith(expression = "body", imports = {}), level = DeprecationLevel.ERROR)
    @JvmName(name = "-deprecated_body")
    @Nullable
    @java.lang.Deprecated
    public final ResponseBody -deprecated_body() {
        return this.body;
    }
    
    @NotNull
    public final Builder newBuilder() {
        return new Builder(this);
    }
    
    public final boolean isRedirect() {
        return switch (this.code) {
            case 300,  301,  302,  303,  307,  308 -> true;
            default -> false;
        };
    }
    
    @Deprecated(message = "moved to val", replaceWith = @ReplaceWith(expression = "networkResponse", imports = {}), level = DeprecationLevel.ERROR)
    @JvmName(name = "-deprecated_networkResponse")
    @Nullable
    @java.lang.Deprecated
    public final Response -deprecated_networkResponse() {
        return this.networkResponse;
    }
    
    @Deprecated(message = "moved to val", replaceWith = @ReplaceWith(expression = "cacheResponse", imports = {}), level = DeprecationLevel.ERROR)
    @JvmName(name = "-deprecated_cacheResponse")
    @Nullable
    @java.lang.Deprecated
    public final Response -deprecated_cacheResponse() {
        return this.cacheResponse;
    }
    
    @Deprecated(message = "moved to val", replaceWith = @ReplaceWith(expression = "priorResponse", imports = {}), level = DeprecationLevel.ERROR)
    @JvmName(name = "-deprecated_priorResponse")
    @Nullable
    @java.lang.Deprecated
    public final Response -deprecated_priorResponse() {
        return this.priorResponse;
    }
    
    @NotNull
    public final List<Challenge> challenges() {
        final Headers headers = this.headers;
        String headerName = null;
        switch (this.code) {
            case 401: {
                headerName = "WWW-Authenticate";
                break;
            }
            case 407: {
                headerName = "Proxy-Authenticate";
                break;
            }
            default: {
                return CollectionsKt__CollectionsKt.emptyList();
            }
        }
        return HttpHeaders.parseChallenges(headers, headerName);
    }
    
    @JvmName(name = "cacheControl")
    @NotNull
    public final CacheControl cacheControl() {
        CacheControl result = this.lazyCacheControl;
        if (result == null) {
            result = CacheControl.Companion.parse(this.headers);
            this.lazyCacheControl = result;
        }
        return result;
    }
    
    @Deprecated(message = "moved to val", replaceWith = @ReplaceWith(expression = "cacheControl", imports = {}), level = DeprecationLevel.ERROR)
    @JvmName(name = "-deprecated_cacheControl")
    @NotNull
    @java.lang.Deprecated
    public final CacheControl -deprecated_cacheControl() {
        return this.cacheControl();
    }
    
    @Deprecated(message = "moved to val", replaceWith = @ReplaceWith(expression = "sentRequestAtMillis", imports = {}), level = DeprecationLevel.ERROR)
    @JvmName(name = "-deprecated_sentRequestAtMillis")
    @java.lang.Deprecated
    public final long -deprecated_sentRequestAtMillis() {
        return this.sentRequestAtMillis;
    }
    
    @Deprecated(message = "moved to val", replaceWith = @ReplaceWith(expression = "receivedResponseAtMillis", imports = {}), level = DeprecationLevel.ERROR)
    @JvmName(name = "-deprecated_receivedResponseAtMillis")
    @java.lang.Deprecated
    public final long -deprecated_receivedResponseAtMillis() {
        return this.receivedResponseAtMillis;
    }
    
    @Override
    public void close() {
        final ResponseBody body = this.body;
        if (body == null) {
            final int n = 0;
            throw new IllegalStateException("response is not eligible for a body and must not be closed".toString());
        }
        body.close();
    }
    
    @NotNull
    @Override
    public String toString() {
        return "Response{protocol=" + this.protocol + ", code=" + this.code + ", message=" + this.message + ", url=" + this.request.url() + '}';
    }
    
    @JvmOverloads
    @Nullable
    public final String header(@NotNull final String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        return header$default(this, name, null, 2, null);
    }
    
    @Metadata(mv = { 1, 8, 0 }, k = 1, xi = 48, d1 = { "\u0000l\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0016\u0018\u00002\u00020\u0001B\u0007\b\u0016¢\u0006\u0002\u0010\u0002B\u000f\b\u0010\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\u0018\u0010I\u001a\u00020\u00002\u0006\u0010J\u001a\u00020)2\u0006\u0010K\u001a\u00020)H\u0016J\u0012\u0010\u0006\u001a\u00020\u00002\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0016J\b\u0010L\u001a\u00020\u0004H\u0016J\u0012\u0010\f\u001a\u00020\u00002\b\u0010\f\u001a\u0004\u0018\u00010\u0004H\u0016J\u0012\u0010M\u001a\u00020N2\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004H\u0002J\u001a\u0010O\u001a\u00020N2\u0006\u0010J\u001a\u00020)2\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004H\u0002J\u0010\u0010\u0010\u001a\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u0011H\u0016J\u0012\u0010\u001c\u001a\u00020\u00002\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dH\u0016J\u0018\u0010P\u001a\u00020\u00002\u0006\u0010J\u001a\u00020)2\u0006\u0010K\u001a\u00020)H\u0016J\u0010\u0010\"\u001a\u00020\u00002\u0006\u0010\"\u001a\u00020QH\u0016J\u0015\u0010R\u001a\u00020N2\u0006\u0010S\u001a\u00020\u0017H\u0000¢\u0006\u0002\bTJ\u0010\u0010(\u001a\u00020\u00002\u0006\u0010(\u001a\u00020)H\u0016J\u0012\u0010.\u001a\u00020\u00002\b\u0010.\u001a\u0004\u0018\u00010\u0004H\u0016J\u0012\u00101\u001a\u00020\u00002\b\u00101\u001a\u0004\u0018\u00010\u0004H\u0016J\u0010\u00104\u001a\u00020\u00002\u0006\u00104\u001a\u000205H\u0016J\u0010\u0010:\u001a\u00020\u00002\u0006\u0010:\u001a\u00020;H\u0016J\u0010\u0010U\u001a\u00020\u00002\u0006\u0010J\u001a\u00020)H\u0016J\u0010\u0010@\u001a\u00020\u00002\u0006\u0010@\u001a\u00020AH\u0016J\u0010\u0010F\u001a\u00020\u00002\u0006\u0010F\u001a\u00020;H\u0016R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001c\u0010\f\u001a\u0004\u0018\u00010\u0004X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0005R\u001a\u0010\u0010\u001a\u00020\u0011X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u001c\u0010\u0016\u001a\u0004\u0018\u00010\u0017X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\u001c\u0010\u001c\u001a\u0004\u0018\u00010\u001dX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\u001a\u0010\"\u001a\u00020#X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R\u001c\u0010(\u001a\u0004\u0018\u00010)X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R\u001c\u0010.\u001a\u0004\u0018\u00010\u0004X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b/\u0010\u000e\"\u0004\b0\u0010\u0005R\u001c\u00101\u001a\u0004\u0018\u00010\u0004X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b2\u0010\u000e\"\u0004\b3\u0010\u0005R\u001c\u00104\u001a\u0004\u0018\u000105X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b6\u00107\"\u0004\b8\u00109R\u001a\u0010:\u001a\u00020;X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b<\u0010=\"\u0004\b>\u0010?R\u001c\u0010@\u001a\u0004\u0018\u00010AX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bB\u0010C\"\u0004\bD\u0010ER\u001a\u0010F\u001a\u00020;X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bG\u0010=\"\u0004\bH\u0010?¨\u0006V" }, d2 = { "Lru/elementcraft/commons/__libraries__/okhttp3/Response$Builder;", "", "()V", "response", "Lru/elementcraft/commons/__libraries__/okhttp3/Response;", "(Lokhttp3/Response;)V", "body", "Lru/elementcraft/commons/__libraries__/okhttp3/ResponseBody;", "getBody$okhttp", "()Lokhttp3/ResponseBody;", "setBody$okhttp", "(Lokhttp3/ResponseBody;)V", "cacheResponse", "getCacheResponse$okhttp", "()Lokhttp3/Response;", "setCacheResponse$okhttp", "code", "", "getCode$okhttp", "()I", "setCode$okhttp", "(I)V", "exchange", "Lru/elementcraft/commons/__libraries__/okhttp3/internal/connection/Exchange;", "getExchange$okhttp", "()Lokhttp3/internal/connection/Exchange;", "setExchange$okhttp", "(Lokhttp3/internal/connection/Exchange;)V", "handshake", "Lru/elementcraft/commons/__libraries__/okhttp3/Handshake;", "getHandshake$okhttp", "()Lokhttp3/Handshake;", "setHandshake$okhttp", "(Lokhttp3/Handshake;)V", "headers", "Lru/elementcraft/commons/__libraries__/okhttp3/Headers$Builder;", "getHeaders$okhttp", "()Lokhttp3/Headers$Builder;", "setHeaders$okhttp", "(Lokhttp3/Headers$Builder;)V", "message", "", "getMessage$okhttp", "()Ljava/lang/String;", "setMessage$okhttp", "(Ljava/lang/String;)V", "networkResponse", "getNetworkResponse$okhttp", "setNetworkResponse$okhttp", "priorResponse", "getPriorResponse$okhttp", "setPriorResponse$okhttp", "protocol", "Lru/elementcraft/commons/__libraries__/okhttp3/Protocol;", "getProtocol$okhttp", "()Lokhttp3/Protocol;", "setProtocol$okhttp", "(Lokhttp3/Protocol;)V", "receivedResponseAtMillis", "", "getReceivedResponseAtMillis$okhttp", "()J", "setReceivedResponseAtMillis$okhttp", "(J)V", "request", "Lru/elementcraft/commons/__libraries__/okhttp3/Request;", "getRequest$okhttp", "()Lokhttp3/Request;", "setRequest$okhttp", "(Lokhttp3/Request;)V", "sentRequestAtMillis", "getSentRequestAtMillis$okhttp", "setSentRequestAtMillis$okhttp", "addHeader", "name", "value", "build", "checkPriorResponse", "", "checkSupportResponse", "header", "Lru/elementcraft/commons/__libraries__/okhttp3/Headers;", "initExchange", "deferredTrailers", "initExchange$okhttp", "removeHeader", "okhttp" })
    @SourceDebugExtension({ "SMAP\nResponse.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Response.kt\nokhttp3/Response$Builder\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,455:1\n1#2:456\n*E\n" })
    public static class Builder
    {
        @Nullable
        private Request request;
        @Nullable
        private Protocol protocol;
        private int code;
        @Nullable
        private String message;
        @Nullable
        private Handshake handshake;
        @NotNull
        private Headers.Builder headers;
        @Nullable
        private ResponseBody body;
        @Nullable
        private Response networkResponse;
        @Nullable
        private Response cacheResponse;
        @Nullable
        private Response priorResponse;
        private long sentRequestAtMillis;
        private long receivedResponseAtMillis;
        @Nullable
        private Exchange exchange;
        
        @Nullable
        public final Request getRequest$okhttp() {
            return this.request;
        }
        
        public final void setRequest$okhttp(@Nullable final Request <set-?>) {
            this.request = <set-?>;
        }
        
        @Nullable
        public final Protocol getProtocol$okhttp() {
            return this.protocol;
        }
        
        public final void setProtocol$okhttp(@Nullable final Protocol <set-?>) {
            this.protocol = <set-?>;
        }
        
        public final int getCode$okhttp() {
            return this.code;
        }
        
        public final void setCode$okhttp(final int <set-?>) {
            this.code = <set-?>;
        }
        
        @Nullable
        public final String getMessage$okhttp() {
            return this.message;
        }
        
        public final void setMessage$okhttp(@Nullable final String <set-?>) {
            this.message = <set-?>;
        }
        
        @Nullable
        public final Handshake getHandshake$okhttp() {
            return this.handshake;
        }
        
        public final void setHandshake$okhttp(@Nullable final Handshake <set-?>) {
            this.handshake = <set-?>;
        }
        
        @NotNull
        public final Headers.Builder getHeaders$okhttp() {
            return this.headers;
        }
        
        public final void setHeaders$okhttp(@NotNull final Headers.Builder <set-?>) {
            Intrinsics.checkNotNullParameter(<set-?>, "<set-?>");
            this.headers = <set-?>;
        }
        
        @Nullable
        public final ResponseBody getBody$okhttp() {
            return this.body;
        }
        
        public final void setBody$okhttp(@Nullable final ResponseBody <set-?>) {
            this.body = <set-?>;
        }
        
        @Nullable
        public final Response getNetworkResponse$okhttp() {
            return this.networkResponse;
        }
        
        public final void setNetworkResponse$okhttp(@Nullable final Response <set-?>) {
            this.networkResponse = <set-?>;
        }
        
        @Nullable
        public final Response getCacheResponse$okhttp() {
            return this.cacheResponse;
        }
        
        public final void setCacheResponse$okhttp(@Nullable final Response <set-?>) {
            this.cacheResponse = <set-?>;
        }
        
        @Nullable
        public final Response getPriorResponse$okhttp() {
            return this.priorResponse;
        }
        
        public final void setPriorResponse$okhttp(@Nullable final Response <set-?>) {
            this.priorResponse = <set-?>;
        }
        
        public final long getSentRequestAtMillis$okhttp() {
            return this.sentRequestAtMillis;
        }
        
        public final void setSentRequestAtMillis$okhttp(final long <set-?>) {
            this.sentRequestAtMillis = <set-?>;
        }
        
        public final long getReceivedResponseAtMillis$okhttp() {
            return this.receivedResponseAtMillis;
        }
        
        public final void setReceivedResponseAtMillis$okhttp(final long <set-?>) {
            this.receivedResponseAtMillis = <set-?>;
        }
        
        @Nullable
        public final Exchange getExchange$okhttp() {
            return this.exchange;
        }
        
        public final void setExchange$okhttp(@Nullable final Exchange <set-?>) {
            this.exchange = <set-?>;
        }
        
        public Builder() {
            this.code = -1;
            this.headers = new Headers.Builder();
        }
        
        public Builder(@NotNull final Response response) {
            Intrinsics.checkNotNullParameter(response, "response");
            this.code = -1;
            this.request = response.request();
            this.protocol = response.protocol();
            this.code = response.code();
            this.message = response.message();
            this.handshake = response.handshake();
            this.headers = response.headers().newBuilder();
            this.body = response.body();
            this.networkResponse = response.networkResponse();
            this.cacheResponse = response.cacheResponse();
            this.priorResponse = response.priorResponse();
            this.sentRequestAtMillis = response.sentRequestAtMillis();
            this.receivedResponseAtMillis = response.receivedResponseAtMillis();
            this.exchange = response.exchange();
        }
        
        @NotNull
        public Builder request(@NotNull final Request request) {
            Intrinsics.checkNotNullParameter(request, "request");
            final Builder $this$request_u24lambda_u240 = this;
            final int n = 0;
            $this$request_u24lambda_u240.request = request;
            return this;
        }
        
        @NotNull
        public Builder protocol(@NotNull final Protocol protocol) {
            Intrinsics.checkNotNullParameter(protocol, "protocol");
            final Builder $this$protocol_u24lambda_u241 = this;
            final int n = 0;
            $this$protocol_u24lambda_u241.protocol = protocol;
            return this;
        }
        
        @NotNull
        public Builder code(final int code) {
            final Builder $this$code_u24lambda_u242 = this;
            final int n = 0;
            $this$code_u24lambda_u242.code = code;
            return this;
        }
        
        @NotNull
        public Builder message(@NotNull final String message) {
            Intrinsics.checkNotNullParameter(message, "message");
            final Builder $this$message_u24lambda_u243 = this;
            final int n = 0;
            $this$message_u24lambda_u243.message = message;
            return this;
        }
        
        @NotNull
        public Builder handshake(@Nullable final Handshake handshake) {
            final Builder $this$handshake_u24lambda_u244 = this;
            final int n = 0;
            $this$handshake_u24lambda_u244.handshake = handshake;
            return this;
        }
        
        @NotNull
        public Builder header(@NotNull final String name, @NotNull final String value) {
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(value, "value");
            final Builder $this$header_u24lambda_u245 = this;
            final int n = 0;
            $this$header_u24lambda_u245.headers.set(name, value);
            return this;
        }
        
        @NotNull
        public Builder addHeader(@NotNull final String name, @NotNull final String value) {
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(value, "value");
            final Builder $this$addHeader_u24lambda_u246 = this;
            final int n = 0;
            $this$addHeader_u24lambda_u246.headers.add(name, value);
            return this;
        }
        
        @NotNull
        public Builder removeHeader(@NotNull final String name) {
            Intrinsics.checkNotNullParameter(name, "name");
            final Builder $this$removeHeader_u24lambda_u247 = this;
            final int n = 0;
            $this$removeHeader_u24lambda_u247.headers.removeAll(name);
            return this;
        }
        
        @NotNull
        public Builder headers(@NotNull final Headers headers) {
            Intrinsics.checkNotNullParameter(headers, "headers");
            final Builder $this$headers_u24lambda_u248 = this;
            final int n = 0;
            $this$headers_u24lambda_u248.headers = headers.newBuilder();
            return this;
        }
        
        @NotNull
        public Builder body(@Nullable final ResponseBody body) {
            final Builder $this$body_u24lambda_u249 = this;
            final int n = 0;
            $this$body_u24lambda_u249.body = body;
            return this;
        }
        
        @NotNull
        public Builder networkResponse(@Nullable final Response networkResponse) {
            final Builder $this$networkResponse_u24lambda_u2410 = this;
            final int n = 0;
            $this$networkResponse_u24lambda_u2410.checkSupportResponse("networkResponse", networkResponse);
            $this$networkResponse_u24lambda_u2410.networkResponse = networkResponse;
            return this;
        }
        
        @NotNull
        public Builder cacheResponse(@Nullable final Response cacheResponse) {
            final Builder $this$cacheResponse_u24lambda_u2411 = this;
            final int n = 0;
            $this$cacheResponse_u24lambda_u2411.checkSupportResponse("cacheResponse", cacheResponse);
            $this$cacheResponse_u24lambda_u2411.cacheResponse = cacheResponse;
            return this;
        }
        
        private final void checkSupportResponse(final String name, final Response response) {
            if (response != null) {
                final Response $this$checkSupportResponse_u24lambda_u2416 = response;
                final int n = 0;
                if ($this$checkSupportResponse_u24lambda_u2416.body() != null) {
                    final int n2 = 0;
                    throw new IllegalArgumentException((name + ".body != null").toString());
                }
                if ($this$checkSupportResponse_u24lambda_u2416.networkResponse() != null) {
                    final int n3 = 0;
                    throw new IllegalArgumentException((name + ".networkResponse != null").toString());
                }
                if ($this$checkSupportResponse_u24lambda_u2416.cacheResponse() != null) {
                    final int n4 = 0;
                    throw new IllegalArgumentException((name + ".cacheResponse != null").toString());
                }
                if ($this$checkSupportResponse_u24lambda_u2416.priorResponse() != null) {
                    final int n5 = 0;
                    throw new IllegalArgumentException((name + ".priorResponse != null").toString());
                }
            }
        }
        
        @NotNull
        public Builder priorResponse(@Nullable final Response priorResponse) {
            final Builder $this$priorResponse_u24lambda_u2417 = this;
            final int n = 0;
            $this$priorResponse_u24lambda_u2417.checkPriorResponse(priorResponse);
            $this$priorResponse_u24lambda_u2417.priorResponse = priorResponse;
            return this;
        }
        
        private final void checkPriorResponse(final Response response) {
            if (response != null) {
                final Response $this$checkPriorResponse_u24lambda_u2419 = response;
                final int n = 0;
                if ($this$checkPriorResponse_u24lambda_u2419.body() != null) {
                    final int n2 = 0;
                    throw new IllegalArgumentException("priorResponse.body != null".toString());
                }
            }
        }
        
        @NotNull
        public Builder sentRequestAtMillis(final long sentRequestAtMillis) {
            final Builder $this$sentRequestAtMillis_u24lambda_u2420 = this;
            final int n = 0;
            $this$sentRequestAtMillis_u24lambda_u2420.sentRequestAtMillis = sentRequestAtMillis;
            return this;
        }
        
        @NotNull
        public Builder receivedResponseAtMillis(final long receivedResponseAtMillis) {
            final Builder $this$receivedResponseAtMillis_u24lambda_u2421 = this;
            final int n = 0;
            $this$receivedResponseAtMillis_u24lambda_u2421.receivedResponseAtMillis = receivedResponseAtMillis;
            return this;
        }
        
        public final void initExchange$okhttp(@NotNull final Exchange deferredTrailers) {
            Intrinsics.checkNotNullParameter(deferredTrailers, "deferredTrailers");
            this.exchange = deferredTrailers;
        }
        
        @NotNull
        public Response build() {
            if (this.code < 0) {
                final int n = 0;
                throw new IllegalStateException(("code < 0: " + this.code).toString());
            }
            final Request request = this.request;
            if (request == null) {
                final int n2 = 0;
                throw new IllegalStateException("request == null".toString());
            }
            final Protocol protocol = this.protocol;
            if (protocol == null) {
                final int n3 = 0;
                throw new IllegalStateException("protocol == null".toString());
            }
            final String message = this.message;
            if (message == null) {
                final int n4 = 0;
                throw new IllegalStateException("message == null".toString());
            }
            return new Response(request, protocol, message, this.code, this.handshake, this.headers.build(), this.body, this.networkResponse, this.cacheResponse, this.priorResponse, this.sentRequestAtMillis, this.receivedResponseAtMillis, this.exchange);
        }
    }
}
