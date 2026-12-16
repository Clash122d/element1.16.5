// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.okhttp3.internal.connection;

import kotlin.jvm.internal.DefaultConstructorMarker;
import ru.elementcraft.commons.__libraries__.okhttp3.internal.http2.ConnectionShutdownException;
import ru.elementcraft.commons.__libraries__.okhttp3.internal.http2.StreamResetException;
import ru.elementcraft.commons.__libraries__.okhttp3.internal.http2.Settings;
import ru.elementcraft.commons.__libraries__.okhttp3.internal.http2.ErrorCode;
import ru.elementcraft.commons.__libraries__.okhttp3.internal.http2.Http2Stream;
import ru.elementcraft.commons.__libraries__.okhttp3.internal.ws.RealWebSocket;
import java.net.SocketException;
import ru.elementcraft.commons.__libraries__.okhttp3.internal.http2.Http2ExchangeCodec;
import ru.elementcraft.commons.__libraries__.okhttp3.internal.http.ExchangeCodec;
import ru.elementcraft.commons.__libraries__.okhttp3.internal.http.RealInterceptorChain;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.okhttp3.RequestBody;
import java.util.concurrent.TimeUnit;
import ru.elementcraft.commons.__libraries__.okhttp3.OkHttpClient;
import ru.elementcraft.commons.__libraries__.okhttp3.internal.http1.Http1ExchangeCodec;
import ru.elementcraft.commons.__libraries__.okhttp3.Response;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLSession;
import javax.net.ssl.SSLSocketFactory;
import kotlin.jvm.functions.Function0;
import javax.net.ssl.SSLPeerUnverifiedException;
import ru.elementcraft.commons.__libraries__.okhttp3.internal.tls.OkHostnameVerifier;
import java.security.cert.Certificate;
import ru.elementcraft.commons.__libraries__.okhttp3.CertificatePinner;
import java.security.cert.X509Certificate;
import java.util.Collection;
import javax.net.ssl.SSLSocket;
import ru.elementcraft.commons.__libraries__.okhttp3.internal.concurrent.TaskRunner;
import ru.elementcraft.commons.__libraries__.okhttp3.Address;
import java.net.Proxy;
import ru.elementcraft.commons.__libraries__.okio.Okio;
import java.net.ConnectException;
import ru.elementcraft.commons.__libraries__.okhttp3.HttpUrl;
import ru.elementcraft.commons.__libraries__.okhttp3.Request;
import java.net.ProtocolException;
import ru.elementcraft.commons.__libraries__.okhttp3.internal.Util;
import ru.elementcraft.commons.__libraries__.okhttp3.internal.platform.Platform;
import java.net.UnknownServiceException;
import java.io.IOException;
import ru.elementcraft.commons.__libraries__.okhttp3.ConnectionSpec;
import ru.elementcraft.commons.__libraries__.okhttp3.EventListener;
import ru.elementcraft.commons.__libraries__.okhttp3.Call;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import java.lang.ref.Reference;
import java.util.List;
import ru.elementcraft.commons.__libraries__.okio.BufferedSink;
import ru.elementcraft.commons.__libraries__.okio.BufferedSource;
import ru.elementcraft.commons.__libraries__.okhttp3.Protocol;
import ru.elementcraft.commons.__libraries__.okhttp3.Handshake;
import org.jetbrains.annotations.Nullable;
import java.net.Socket;
import ru.elementcraft.commons.__libraries__.okhttp3.Route;
import org.jetbrains.annotations.NotNull;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.Metadata;
import ru.elementcraft.commons.__libraries__.okhttp3.Connection;
import ru.elementcraft.commons.__libraries__.okhttp3.internal.http2.Http2Connection;

@Metadata(mv = { 1, 8, 0 }, k = 1, xi = 48, d1 = { "\u0000\u00ec\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u0000 {2\u00020\u00012\u00020\u0002:\u0001{B\u0015\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\u0006\u00105\u001a\u000206J\u0018\u00107\u001a\u00020\u001d2\u0006\u00108\u001a\u0002092\u0006\u0010\u0012\u001a\u00020\u0013H\u0002J>\u0010:\u001a\u0002062\u0006\u0010;\u001a\u00020\t2\u0006\u0010<\u001a\u00020\t2\u0006\u0010=\u001a\u00020\t2\u0006\u0010>\u001a\u00020\t2\u0006\u0010?\u001a\u00020\u001d2\u0006\u0010@\u001a\u00020A2\u0006\u0010B\u001a\u00020CJ%\u0010D\u001a\u0002062\u0006\u0010E\u001a\u00020F2\u0006\u0010G\u001a\u00020\u00062\u0006\u0010H\u001a\u00020IH\u0000¢\u0006\u0002\bJJ(\u0010K\u001a\u0002062\u0006\u0010;\u001a\u00020\t2\u0006\u0010<\u001a\u00020\t2\u0006\u0010@\u001a\u00020A2\u0006\u0010B\u001a\u00020CH\u0002J\u0010\u0010L\u001a\u0002062\u0006\u0010M\u001a\u00020NH\u0002J0\u0010O\u001a\u0002062\u0006\u0010;\u001a\u00020\t2\u0006\u0010<\u001a\u00020\t2\u0006\u0010=\u001a\u00020\t2\u0006\u0010@\u001a\u00020A2\u0006\u0010B\u001a\u00020CH\u0002J*\u0010P\u001a\u0004\u0018\u00010Q2\u0006\u0010<\u001a\u00020\t2\u0006\u0010=\u001a\u00020\t2\u0006\u0010R\u001a\u00020Q2\u0006\u00108\u001a\u000209H\u0002J\b\u0010S\u001a\u00020QH\u0002J(\u0010T\u001a\u0002062\u0006\u0010M\u001a\u00020N2\u0006\u0010>\u001a\u00020\t2\u0006\u0010@\u001a\u00020A2\u0006\u0010B\u001a\u00020CH\u0002J\n\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u0016J\r\u0010U\u001a\u000206H\u0000¢\u0006\u0002\bVJ%\u0010W\u001a\u00020\u001d2\u0006\u0010X\u001a\u00020Y2\u000e\u0010Z\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010[H\u0000¢\u0006\u0002\b\\J\u000e\u0010]\u001a\u00020\u001d2\u0006\u0010^\u001a\u00020\u001dJ\u001d\u0010_\u001a\u00020`2\u0006\u0010E\u001a\u00020F2\u0006\u0010a\u001a\u00020bH\u0000¢\u0006\u0002\bcJ\u0015\u0010d\u001a\u00020e2\u0006\u0010f\u001a\u00020gH\u0000¢\u0006\u0002\bhJ\r\u0010 \u001a\u000206H\u0000¢\u0006\u0002\biJ\r\u0010!\u001a\u000206H\u0000¢\u0006\u0002\bjJ\u0018\u0010k\u001a\u0002062\u0006\u0010l\u001a\u00020\u00152\u0006\u0010m\u001a\u00020nH\u0016J\u0010\u0010o\u001a\u0002062\u0006\u0010p\u001a\u00020qH\u0016J\b\u0010%\u001a\u00020&H\u0016J\b\u0010\u0005\u001a\u00020\u0006H\u0016J\u0016\u0010r\u001a\u00020\u001d2\f\u0010s\u001a\b\u0012\u0004\u0012\u00020\u00060[H\u0002J\b\u00101\u001a\u00020(H\u0016J\u0010\u0010t\u001a\u0002062\u0006\u0010>\u001a\u00020\tH\u0002J\u0010\u0010u\u001a\u00020\u001d2\u0006\u00108\u001a\u000209H\u0002J\b\u0010v\u001a\u00020wH\u0016J\u001f\u0010x\u001a\u0002062\u0006\u0010@\u001a\u00020\r2\b\u0010y\u001a\u0004\u0018\u00010IH\u0000¢\u0006\u0002\bzR\u000e\u0010\b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u001d\u0010\n\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\f0\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0016\u001a\u00020\u0017X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\u0014\u0010\u001c\u001a\u00020\u001d8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u001fR\u000e\u0010 \u001a\u00020\u001dX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010!\u001a\u00020\u001dX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010\u001f\"\u0004\b#\u0010$R\u0010\u0010%\u001a\u0004\u0018\u00010&X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010'\u001a\u0004\u0018\u00010(X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010)\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010*\u001a\u00020\tX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.R\u0010\u0010/\u001a\u0004\u0018\u000100X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u00101\u001a\u0004\u0018\u00010(X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u00102\u001a\u0004\u0018\u000103X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00104\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006|" }, d2 = { "Lru/elementcraft/commons/__libraries__/okhttp3/internal/connection/RealConnection;", "Lru/elementcraft/commons/__libraries__/okhttp3/internal/http2/Http2Connection$Listener;", "Lru/elementcraft/commons/__libraries__/okhttp3/Connection;", "connectionPool", "Lru/elementcraft/commons/__libraries__/okhttp3/internal/connection/RealConnectionPool;", "route", "Lru/elementcraft/commons/__libraries__/okhttp3/Route;", "(Lokhttp3/internal/connection/RealConnectionPool;Lokhttp3/Route;)V", "allocationLimit", "", "calls", "", "Ljava/lang/ref/Reference;", "Lru/elementcraft/commons/__libraries__/okhttp3/internal/connection/RealCall;", "getCalls", "()Ljava/util/List;", "getConnectionPool", "()Lokhttp3/internal/connection/RealConnectionPool;", "handshake", "Lru/elementcraft/commons/__libraries__/okhttp3/Handshake;", "http2Connection", "Lru/elementcraft/commons/__libraries__/okhttp3/internal/http2/Http2Connection;", "idleAtNs", "", "getIdleAtNs$okhttp", "()J", "setIdleAtNs$okhttp", "(J)V", "isMultiplexed", "", "isMultiplexed$okhttp", "()Z", "noCoalescedConnections", "noNewExchanges", "getNoNewExchanges", "setNoNewExchanges", "(Z)V", "protocol", "Lru/elementcraft/commons/__libraries__/okhttp3/Protocol;", "rawSocket", "Ljava/net/Socket;", "refusedStreamCount", "routeFailureCount", "getRouteFailureCount$okhttp", "()I", "setRouteFailureCount$okhttp", "(I)V", "sink", "Lru/elementcraft/commons/__libraries__/okio/BufferedSink;", "socket", "source", "Lru/elementcraft/commons/__libraries__/okio/BufferedSource;", "successCount", "cancel", "", "certificateSupportHost", "url", "Lru/elementcraft/commons/__libraries__/okhttp3/HttpUrl;", "connect", "connectTimeout", "readTimeout", "writeTimeout", "pingIntervalMillis", "connectionRetryEnabled", "call", "Lru/elementcraft/commons/__libraries__/okhttp3/Call;", "eventListener", "Lru/elementcraft/commons/__libraries__/okhttp3/EventListener;", "connectFailed", "client", "Lru/elementcraft/commons/__libraries__/okhttp3/OkHttpClient;", "failedRoute", "failure", "Ljava/io/IOException;", "connectFailed$okhttp", "connectSocket", "connectTls", "connectionSpecSelector", "Lru/elementcraft/commons/__libraries__/okhttp3/internal/connection/ConnectionSpecSelector;", "connectTunnel", "createTunnel", "Lru/elementcraft/commons/__libraries__/okhttp3/Request;", "tunnelRequest", "createTunnelRequest", "establishProtocol", "incrementSuccessCount", "incrementSuccessCount$okhttp", "isEligible", "address", "Lru/elementcraft/commons/__libraries__/okhttp3/Address;", "routes", "", "isEligible$okhttp", "isHealthy", "doExtensiveChecks", "newCodec", "Lru/elementcraft/commons/__libraries__/okhttp3/internal/http/ExchangeCodec;", "chain", "Lru/elementcraft/commons/__libraries__/okhttp3/internal/http/RealInterceptorChain;", "newCodec$okhttp", "newWebSocketStreams", "Lru/elementcraft/commons/__libraries__/okhttp3/internal/ws/RealWebSocket$Streams;", "exchange", "Lru/elementcraft/commons/__libraries__/okhttp3/internal/connection/Exchange;", "newWebSocketStreams$okhttp", "noCoalescedConnections$okhttp", "noNewExchanges$okhttp", "onSettings", "connection", "settings", "Lru/elementcraft/commons/__libraries__/okhttp3/internal/http2/Settings;", "onStream", "stream", "Lru/elementcraft/commons/__libraries__/okhttp3/internal/http2/Http2Stream;", "routeMatchesAny", "candidates", "startHttp2", "supportsUrl", "toString", "", "trackFailure", "e", "trackFailure$okhttp", "Companion", "okhttp" })
@SourceDebugExtension({ "SMAP\nRealConnection.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RealConnection.kt\nokhttp3/internal/connection/RealConnection\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Util.kt\nokhttp3/internal/Util\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,765:1\n1#2:766\n608#3,4:767\n608#3,4:774\n615#3,4:778\n1747#4,3:771\n*S KotlinDebug\n*F\n+ 1 RealConnection.kt\nokhttp3/internal/connection/RealConnection\n*L\n529#1:767,4\n582#1:774,4\n648#1:778,4\n574#1:771,3\n*E\n" })
public final class RealConnection extends Http2Connection.Listener implements Connection
{
    @NotNull
    public static final Companion Companion;
    @NotNull
    private final RealConnectionPool connectionPool;
    @NotNull
    private final Route route;
    @Nullable
    private Socket rawSocket;
    @Nullable
    private Socket socket;
    @Nullable
    private Handshake handshake;
    @Nullable
    private Protocol protocol;
    @Nullable
    private Http2Connection http2Connection;
    @Nullable
    private BufferedSource source;
    @Nullable
    private BufferedSink sink;
    private boolean noNewExchanges;
    private boolean noCoalescedConnections;
    private int routeFailureCount;
    private int successCount;
    private int refusedStreamCount;
    private int allocationLimit;
    @NotNull
    private final List<Reference<RealCall>> calls;
    private long idleAtNs;
    @NotNull
    private static final String NPE_THROW_WITH_NULL = "throw with null exception";
    private static final int MAX_TUNNEL_ATTEMPTS = 21;
    public static final long IDLE_CONNECTION_HEALTHY_NS = 10000000000L;
    
    public RealConnection(@NotNull final RealConnectionPool connectionPool, @NotNull final Route route) {
        Intrinsics.checkNotNullParameter(connectionPool, "connectionPool");
        Intrinsics.checkNotNullParameter(route, "route");
        this.connectionPool = connectionPool;
        this.route = route;
        this.allocationLimit = 1;
        this.calls = new ArrayList<Reference<RealCall>>();
        this.idleAtNs = Long.MAX_VALUE;
    }
    
    @NotNull
    public final RealConnectionPool getConnectionPool() {
        return this.connectionPool;
    }
    
    public final boolean getNoNewExchanges() {
        return this.noNewExchanges;
    }
    
    public final void setNoNewExchanges(final boolean <set-?>) {
        this.noNewExchanges = <set-?>;
    }
    
    public final int getRouteFailureCount$okhttp() {
        return this.routeFailureCount;
    }
    
    public final void setRouteFailureCount$okhttp(final int <set-?>) {
        this.routeFailureCount = <set-?>;
    }
    
    @NotNull
    public final List<Reference<RealCall>> getCalls() {
        return this.calls;
    }
    
    public final long getIdleAtNs$okhttp() {
        return this.idleAtNs;
    }
    
    public final void setIdleAtNs$okhttp(final long <set-?>) {
        this.idleAtNs = <set-?>;
    }
    
    public final boolean isMultiplexed$okhttp() {
        return this.http2Connection != null;
    }
    
    public final synchronized void noNewExchanges$okhttp() {
        this.noNewExchanges = true;
    }
    
    public final synchronized void noCoalescedConnections$okhttp() {
        this.noCoalescedConnections = true;
    }
    
    public final synchronized void incrementSuccessCount$okhttp() {
        ++this.successCount;
    }
    
    public final void connect(final int connectTimeout, final int readTimeout, final int writeTimeout, final int pingIntervalMillis, final boolean connectionRetryEnabled, @NotNull final Call call, @NotNull final EventListener eventListener) {
        Intrinsics.checkNotNullParameter(call, "call");
        Intrinsics.checkNotNullParameter(eventListener, "eventListener");
        if (this.protocol != null) {
            final int n = 0;
            throw new IllegalStateException("already connected".toString());
        }
        RouteException routeException = null;
        final List connectionSpecs = this.route.address().connectionSpecs();
        final ConnectionSpecSelector connectionSpecSelector = new ConnectionSpecSelector(connectionSpecs);
        if (this.route.address().sslSocketFactory() == null) {
            if (!connectionSpecs.contains(ConnectionSpec.CLEARTEXT)) {
                throw new RouteException(new UnknownServiceException("CLEARTEXT communication not enabled for client"));
            }
            final String host = this.route.address().url().host();
            if (!Platform.Companion.get().isCleartextTrafficPermitted(host)) {
                throw new RouteException(new UnknownServiceException("CLEARTEXT communication to " + host + " not permitted by network security policy"));
            }
        }
        else if (this.route.address().protocols().contains(Protocol.H2_PRIOR_KNOWLEDGE)) {
            throw new RouteException(new UnknownServiceException("H2_PRIOR_KNOWLEDGE cannot be used with HTTPS"));
        }
        while (true) {
            try {
                if (this.route.requiresTunnel()) {
                    this.connectTunnel(connectTimeout, readTimeout, writeTimeout, call, eventListener);
                    if (this.rawSocket == null) {
                        break;
                    }
                }
                else {
                    this.connectSocket(connectTimeout, readTimeout, call, eventListener);
                }
                this.establishProtocol(connectionSpecSelector, pingIntervalMillis, call, eventListener);
                eventListener.connectEnd(call, this.route.socketAddress(), this.route.proxy(), this.protocol);
            }
            catch (final IOException e) {
                final Socket socket = this.socket;
                if (socket != null) {
                    Util.closeQuietly(socket);
                }
                final Socket rawSocket = this.rawSocket;
                if (rawSocket != null) {
                    Util.closeQuietly(rawSocket);
                }
                this.socket = null;
                this.rawSocket = null;
                this.source = null;
                this.sink = null;
                this.handshake = null;
                this.protocol = null;
                this.http2Connection = null;
                this.allocationLimit = 1;
                eventListener.connectFailed(call, this.route.socketAddress(), this.route.proxy(), null, e);
                if (routeException == null) {
                    routeException = new RouteException(e);
                }
                else {
                    routeException.addConnectException(e);
                }
                if (!connectionRetryEnabled || !connectionSpecSelector.connectionFailed(e)) {
                    throw routeException;
                }
                continue;
            }
            break;
        }
        if (this.route.requiresTunnel() && this.rawSocket == null) {
            throw new RouteException(new ProtocolException("Too many tunnel connections attempted: 21"));
        }
        this.idleAtNs = System.nanoTime();
    }
    
    private final void connectTunnel(final int connectTimeout, final int readTimeout, final int writeTimeout, final Call call, final EventListener eventListener) throws IOException {
        Request tunnelRequest = this.createTunnelRequest();
        final HttpUrl url = tunnelRequest.url();
        for (int i = 0; i < 21; ++i) {
            this.connectSocket(connectTimeout, readTimeout, call, eventListener);
            final Request tunnel = this.createTunnel(readTimeout, writeTimeout, tunnelRequest, url);
            if (tunnel == null) {
                break;
            }
            tunnelRequest = tunnel;
            final Socket rawSocket = this.rawSocket;
            if (rawSocket != null) {
                Util.closeQuietly(rawSocket);
            }
            this.rawSocket = null;
            this.sink = null;
            this.source = null;
            eventListener.connectEnd(call, this.route.socketAddress(), this.route.proxy(), null);
        }
    }
    
    private final void connectSocket(final int connectTimeout, final int readTimeout, final Call call, final EventListener eventListener) throws IOException {
        final Proxy proxy = this.route.proxy();
        final Address address = this.route.address();
        final Proxy.Type type = proxy.type();
        Socket socket = null;
        switch ((type == null) ? -1 : WhenMappings.$EnumSwitchMapping$0[type.ordinal()]) {
            case 1:
            case 2: {
                Intrinsics.checkNotNull(socket = address.socketFactory().createSocket());
                break;
            }
            default: {
                socket = new Socket(proxy);
                break;
            }
        }
        final Socket rawSocket = socket;
        this.rawSocket = rawSocket;
        eventListener.connectStart(call, this.route.socketAddress(), proxy);
        rawSocket.setSoTimeout(readTimeout);
        try {
            Platform.Companion.get().connectSocket(rawSocket, this.route.socketAddress(), connectTimeout);
        }
        catch (final ConnectException e) {
            final ConnectException $this$connectSocket_u24lambda_u241 = new ConnectException("Failed to connect to " + this.route.socketAddress());
            final int n = 0;
            $this$connectSocket_u24lambda_u241.initCause(e);
            throw $this$connectSocket_u24lambda_u241;
        }
        try {
            this.source = Okio.buffer(Okio.source(rawSocket));
            this.sink = Okio.buffer(Okio.sink(rawSocket));
        }
        catch (final NullPointerException npe) {
            if (Intrinsics.areEqual(npe.getMessage(), "throw with null exception")) {
                throw new IOException(npe);
            }
        }
    }
    
    private final void establishProtocol(final ConnectionSpecSelector connectionSpecSelector, final int pingIntervalMillis, final Call call, final EventListener eventListener) throws IOException {
        if (this.route.address().sslSocketFactory() != null) {
            eventListener.secureConnectStart(call);
            this.connectTls(connectionSpecSelector);
            eventListener.secureConnectEnd(call, this.handshake);
            if (this.protocol == Protocol.HTTP_2) {
                this.startHttp2(pingIntervalMillis);
            }
            return;
        }
        if (this.route.address().protocols().contains(Protocol.H2_PRIOR_KNOWLEDGE)) {
            this.socket = this.rawSocket;
            this.protocol = Protocol.H2_PRIOR_KNOWLEDGE;
            this.startHttp2(pingIntervalMillis);
            return;
        }
        this.socket = this.rawSocket;
        this.protocol = Protocol.HTTP_1_1;
    }
    
    private final void startHttp2(final int pingIntervalMillis) throws IOException {
        final Socket socket2 = this.socket;
        Intrinsics.checkNotNull(socket2);
        final Socket socket = socket2;
        final BufferedSource source2 = this.source;
        Intrinsics.checkNotNull(source2);
        final BufferedSource source = source2;
        final BufferedSink sink2 = this.sink;
        Intrinsics.checkNotNull(sink2);
        final BufferedSink sink = sink2;
        socket.setSoTimeout(0);
        final Http2Connection http2Connection = new Http2Connection.Builder(true, TaskRunner.INSTANCE).socket(socket, this.route.address().url().host(), source, sink).listener(this).pingIntervalMillis(pingIntervalMillis).build();
        this.http2Connection = http2Connection;
        this.allocationLimit = Http2Connection.Companion.getDEFAULT_SETTINGS().getMaxConcurrentStreams();
        Http2Connection.start$default(http2Connection, false, null, 3, null);
    }
    
    private final void connectTls(final ConnectionSpecSelector connectionSpecSelector) throws IOException {
        final Address address = this.route.address();
        final SSLSocketFactory sslSocketFactory = address.sslSocketFactory();
        boolean success = false;
        SSLSocket sslSocket = null;
        try {
            final SSLSocketFactory object = sslSocketFactory;
            Intrinsics.checkNotNull(object);
            final Socket socket = object.createSocket(this.rawSocket, address.url().host(), address.url().port(), true);
            Intrinsics.checkNotNull(socket, "null cannot be cast to non-null type javax.net.ssl.SSLSocket");
            sslSocket = (SSLSocket)socket;
            final ConnectionSpec connectionSpec = connectionSpecSelector.configureSecureSocket(sslSocket);
            if (connectionSpec.supportsTlsExtensions()) {
                Platform.Companion.get().configureTlsExtensions(sslSocket, address.url().host(), address.protocols());
            }
            sslSocket.startHandshake();
            final SSLSession sslSocketSession = sslSocket.getSession();
            final Handshake.Companion companion = Handshake.Companion;
            Intrinsics.checkNotNullExpressionValue(sslSocketSession, "sslSocketSession");
            final Handshake unverifiedHandshake = companion.get(sslSocketSession);
            final HostnameVerifier hostnameVerifier = address.hostnameVerifier();
            Intrinsics.checkNotNull(hostnameVerifier);
            if (!hostnameVerifier.verify(address.url().host(), sslSocketSession)) {
                final List peerCertificates = unverifiedHandshake.peerCertificates();
                if (!peerCertificates.isEmpty()) {
                    final X509Certificate value = peerCertificates.get(0);
                    Intrinsics.checkNotNull(value, "null cannot be cast to non-null type java.security.cert.X509Certificate");
                    final X509Certificate cert = value;
                    throw new SSLPeerUnverifiedException(StringsKt__IndentKt.trimMargin$default("\n              |Hostname " + address.url().host() + " not verified:\n              |    certificate: " + CertificatePinner.Companion.pin(cert) + "\n              |    DN: " + cert.getSubjectDN().getName() + "\n              |    subjectAltNames: " + OkHostnameVerifier.INSTANCE.allSubjectAltNames(cert) + "\n              ", null, 1, null));
                }
                throw new SSLPeerUnverifiedException("Hostname " + address.url().host() + " not verified (no certificates)");
            }
            else {
                final CertificatePinner certificatePinner2 = address.certificatePinner();
                Intrinsics.checkNotNull(certificatePinner2);
                final CertificatePinner certificatePinner = certificatePinner2;
                this.handshake = new Handshake(unverifiedHandshake.tlsVersion(), unverifiedHandshake.cipherSuite(), unverifiedHandshake.localCertificates(), (Function0<? extends List<? extends Certificate>>)new RealConnection$connectTls.RealConnection$connectTls$1(certificatePinner, unverifiedHandshake, address));
                certificatePinner.check$okhttp(address.url().host(), (Function0<? extends List<? extends X509Certificate>>)new RealConnection$connectTls.RealConnection$connectTls$2(this));
                final String maybeProtocol = connectionSpec.supportsTlsExtensions() ? Platform.Companion.get().getSelectedProtocol(sslSocket) : null;
                this.socket = sslSocket;
                this.source = Okio.buffer(Okio.source(sslSocket));
                this.sink = Okio.buffer(Okio.sink(sslSocket));
                final String protocol = maybeProtocol;
                this.protocol = ((protocol != null) ? Protocol.Companion.get(protocol) : Protocol.HTTP_1_1);
                success = true;
                Platform.Companion.get().afterHandshake(sslSocket);
            }
        }
        finally {
            if (sslSocket != null) {
                Platform.Companion.get().afterHandshake(sslSocket);
            }
            final SSLSocket sslSocket2 = sslSocket;
            if (sslSocket2 != null) {
                Util.closeQuietly(sslSocket2);
            }
        }
    }
    
    private final Request createTunnel(final int readTimeout, final int writeTimeout, final Request tunnelRequest, final HttpUrl url) throws IOException {
        Request nextRequest = tunnelRequest;
        final String requestLine = "CONNECT " + Util.toHostHeader(url, true) + " HTTP/1.1";
        Response response;
        do {
            final BufferedSource source2 = this.source;
            Intrinsics.checkNotNull(source2);
            final BufferedSource source = source2;
            final BufferedSink sink2 = this.sink;
            Intrinsics.checkNotNull(sink2);
            final BufferedSink sink = sink2;
            final Http1ExchangeCodec tunnelCodec = new Http1ExchangeCodec(null, this, source, sink);
            source.timeout().timeout(readTimeout, TimeUnit.MILLISECONDS);
            sink.timeout().timeout(writeTimeout, TimeUnit.MILLISECONDS);
            tunnelCodec.writeRequest(nextRequest.headers(), requestLine);
            tunnelCodec.finishRequest();
            final Response.Builder responseHeaders = tunnelCodec.readResponseHeaders(false);
            Intrinsics.checkNotNull(responseHeaders);
            response = responseHeaders.request(nextRequest).build();
            tunnelCodec.skipConnectBody(response);
            switch (response.code()) {
                case 200: {
                    if (!source.getBuffer().exhausted() || !sink.getBuffer().exhausted()) {
                        throw new IOException("TLS tunnel buffered too many bytes!");
                    }
                    return null;
                }
                case 407: {
                    final Request authenticate = this.route.address().proxyAuthenticator().authenticate(this.route, response);
                    if (authenticate == null) {
                        throw new IOException("Failed to authenticate with proxy");
                    }
                    nextRequest = authenticate;
                    continue;
                }
                default: {
                    throw new IOException("Unexpected response code for CONNECT: " + response.code());
                }
            }
        } while (!StringsKt__StringsJVMKt.equals("close", Response.header$default(response, "Connection", null, 2, null), true));
        return nextRequest;
    }
    
    private final Request createTunnelRequest() throws IOException {
        final Request proxyConnectRequest = new Request.Builder().url(this.route.address().url()).method("CONNECT", null).header("Host", Util.toHostHeader(this.route.address().url(), true)).header("Proxy-Connection", "Keep-Alive").header("User-Agent", "okhttp/4.12.0").build();
        final Response fakeAuthChallengeResponse = new Response.Builder().request(proxyConnectRequest).protocol(Protocol.HTTP_1_1).code(407).message("Preemptive Authenticate").body(Util.EMPTY_RESPONSE).sentRequestAtMillis(-1L).receivedResponseAtMillis(-1L).header("Proxy-Authenticate", "OkHttp-Preemptive").build();
        final Request authenticatedRequest = this.route.address().proxyAuthenticator().authenticate(this.route, fakeAuthChallengeResponse);
        Request request;
        if ((request = authenticatedRequest) == null) {
            request = proxyConnectRequest;
        }
        return request;
    }
    
    public final boolean isEligible$okhttp(@NotNull final Address address, @Nullable final List<Route> routes) {
        Intrinsics.checkNotNullParameter(address, "address");
        final Object $this$assertThreadHoldsLock$iv = this;
        final int $i$f$assertThreadHoldsLock = 0;
        if (Util.assertionsEnabled && !Thread.holdsLock($this$assertThreadHoldsLock$iv)) {
            throw new AssertionError((Object)("Thread " + Thread.currentThread().getName() + " MUST hold lock on " + $this$assertThreadHoldsLock$iv));
        }
        if (this.calls.size() >= this.allocationLimit || this.noNewExchanges) {
            return false;
        }
        if (!this.route.address().equalsNonHost$okhttp(address)) {
            return false;
        }
        if (Intrinsics.areEqual(address.url().host(), this.route().address().url().host())) {
            return true;
        }
        if (this.http2Connection == null) {
            return false;
        }
        if (routes == null || !this.routeMatchesAny(routes)) {
            return false;
        }
        if (address.hostnameVerifier() != OkHostnameVerifier.INSTANCE) {
            return false;
        }
        if (!this.supportsUrl(address.url())) {
            return false;
        }
        try {
            final CertificatePinner certificatePinner = address.certificatePinner();
            Intrinsics.checkNotNull(certificatePinner);
            final String host = address.url().host();
            final Handshake handshake = this.handshake();
            Intrinsics.checkNotNull(handshake);
            certificatePinner.check(host, handshake.peerCertificates());
        }
        catch (final SSLPeerUnverifiedException _) {
            return false;
        }
        return true;
    }
    
    private final boolean routeMatchesAny(final List<Route> candidates) {
        final Iterable $this$any$iv = candidates;
        final int $i$f$any = 0;
        boolean b;
        if ($this$any$iv instanceof Collection && ((Collection)$this$any$iv).isEmpty()) {
            b = false;
        }
        else {
            for (final Object element$iv : $this$any$iv) {
                final Route it = (Route)element$iv;
                final int n = 0;
                if (it.proxy().type() == Proxy.Type.DIRECT && this.route.proxy().type() == Proxy.Type.DIRECT && Intrinsics.areEqual(this.route.socketAddress(), it.socketAddress())) {
                    b = true;
                    return b;
                }
            }
            b = false;
        }
        return b;
    }
    
    private final boolean supportsUrl(final HttpUrl url) {
        final Object $this$assertThreadHoldsLock$iv = this;
        final int $i$f$assertThreadHoldsLock = 0;
        if (Util.assertionsEnabled && !Thread.holdsLock($this$assertThreadHoldsLock$iv)) {
            throw new AssertionError((Object)("Thread " + Thread.currentThread().getName() + " MUST hold lock on " + $this$assertThreadHoldsLock$iv));
        }
        final HttpUrl routeUrl = this.route.address().url();
        if (url.port() != routeUrl.port()) {
            return false;
        }
        if (Intrinsics.areEqual(url.host(), routeUrl.host())) {
            return true;
        }
        if (!this.noCoalescedConnections && this.handshake != null) {
            final Handshake handshake = this.handshake;
            Intrinsics.checkNotNull(handshake);
            if (this.certificateSupportHost(url, handshake)) {
                return true;
            }
        }
        return false;
    }
    
    private final boolean certificateSupportHost(final HttpUrl url, final Handshake handshake) {
        final List peerCertificates = handshake.peerCertificates();
        if (!peerCertificates.isEmpty()) {
            final OkHostnameVerifier instance = OkHostnameVerifier.INSTANCE;
            final String host = url.host();
            final X509Certificate value = peerCertificates.get(0);
            Intrinsics.checkNotNull(value, "null cannot be cast to non-null type java.security.cert.X509Certificate");
            if (instance.verify(host, value)) {
                return true;
            }
        }
        return false;
    }
    
    @NotNull
    public final ExchangeCodec newCodec$okhttp(@NotNull final OkHttpClient client, @NotNull final RealInterceptorChain chain) throws SocketException {
        Intrinsics.checkNotNullParameter(client, "client");
        Intrinsics.checkNotNullParameter(chain, "chain");
        final Socket socket2 = this.socket;
        Intrinsics.checkNotNull(socket2);
        final Socket socket = socket2;
        final BufferedSource source2 = this.source;
        Intrinsics.checkNotNull(source2);
        final BufferedSource source = source2;
        final BufferedSink sink2 = this.sink;
        Intrinsics.checkNotNull(sink2);
        final BufferedSink sink = sink2;
        final Http2Connection http2Connection = this.http2Connection;
        ExchangeCodec exchangeCodec;
        if (http2Connection != null) {
            exchangeCodec = new Http2ExchangeCodec(client, this, chain, http2Connection);
        }
        else {
            socket.setSoTimeout(chain.readTimeoutMillis());
            source.timeout().timeout(chain.getReadTimeoutMillis$okhttp(), TimeUnit.MILLISECONDS);
            sink.timeout().timeout(chain.getWriteTimeoutMillis$okhttp(), TimeUnit.MILLISECONDS);
            exchangeCodec = new Http1ExchangeCodec(client, this, source, sink);
        }
        return exchangeCodec;
    }
    
    @NotNull
    public final RealWebSocket.Streams newWebSocketStreams$okhttp(@NotNull final Exchange exchange) throws SocketException {
        Intrinsics.checkNotNullParameter(exchange, "exchange");
        final Socket socket2 = this.socket;
        Intrinsics.checkNotNull(socket2);
        final Socket socket = socket2;
        final BufferedSource source2 = this.source;
        Intrinsics.checkNotNull(source2);
        final BufferedSource source = source2;
        final BufferedSink sink2 = this.sink;
        Intrinsics.checkNotNull(sink2);
        final BufferedSink sink = sink2;
        socket.setSoTimeout(0);
        this.noNewExchanges$okhttp();
        return (RealWebSocket.Streams)new RealConnection$newWebSocketStreams.RealConnection$newWebSocketStreams$1(source, sink, exchange);
    }
    
    @NotNull
    @Override
    public Route route() {
        return this.route;
    }
    
    public final void cancel() {
        final Socket rawSocket = this.rawSocket;
        if (rawSocket != null) {
            Util.closeQuietly(rawSocket);
        }
    }
    
    @NotNull
    @Override
    public Socket socket() {
        final Socket socket = this.socket;
        Intrinsics.checkNotNull(socket);
        return socket;
    }
    
    public final boolean isHealthy(final boolean doExtensiveChecks) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: astore_2        /* $this$assertThreadDoesntHoldLock$iv */
        //     2: iconst_0       
        //     3: istore_3        /* $i$f$assertThreadDoesntHoldLock */
        //     4: getstatic       ru/elementcraft/commons/__libraries__/okhttp3/internal/Util.assertionsEnabled:Z
        //     7: ifeq            60
        //    10: aload_2         /* $this$assertThreadDoesntHoldLock$iv */
        //    11: invokestatic    java/lang/Thread.holdsLock:(Ljava/lang/Object;)Z
        //    14: ifeq            60
        //    17: new             Ljava/lang/AssertionError;
        //    20: dup            
        //    21: new             Ljava/lang/StringBuilder;
        //    24: dup            
        //    25: invokespecial   java/lang/StringBuilder.<init>:()V
        //    28: ldc_w           "Thread "
        //    31: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //    34: invokestatic    java/lang/Thread.currentThread:()Ljava/lang/Thread;
        //    37: invokevirtual   java/lang/Thread.getName:()Ljava/lang/String;
        //    40: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //    43: ldc_w           " MUST NOT hold lock on "
        //    46: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //    49: aload_2         /* $this$assertThreadDoesntHoldLock$iv */
        //    50: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/Object;)Ljava/lang/StringBuilder;
        //    53: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //    56: invokespecial   java/lang/AssertionError.<init>:(Ljava/lang/Object;)V
        //    59: athrow         
        //    60: nop            
        //    61: invokestatic    java/lang/System.nanoTime:()J
        //    64: lstore_2        /* nowNs */
        //    65: aload_0         /* this */
        //    66: getfield        ru/elementcraft/commons/__libraries__/okhttp3/internal/connection/RealConnection.rawSocket:Ljava/net/Socket;
        //    69: dup            
        //    70: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNull:(Ljava/lang/Object;)V
        //    73: astore          rawSocket
        //    75: aload_0         /* this */
        //    76: getfield        ru/elementcraft/commons/__libraries__/okhttp3/internal/connection/RealConnection.socket:Ljava/net/Socket;
        //    79: dup            
        //    80: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNull:(Ljava/lang/Object;)V
        //    83: astore          socket
        //    85: aload_0         /* this */
        //    86: getfield        ru/elementcraft/commons/__libraries__/okhttp3/internal/connection/RealConnection.source:Lru/elementcraft/commons/__libraries__/okio/BufferedSource;
        //    89: dup            
        //    90: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNull:(Ljava/lang/Object;)V
        //    93: astore          source
        //    95: aload           rawSocket
        //    97: invokevirtual   java/net/Socket.isClosed:()Z
        //   100: ifne            127
        //   103: aload           socket
        //   105: invokevirtual   java/net/Socket.isClosed:()Z
        //   108: ifne            127
        //   111: aload           socket
        //   113: invokevirtual   java/net/Socket.isInputShutdown:()Z
        //   116: ifne            127
        //   119: aload           socket
        //   121: invokevirtual   java/net/Socket.isOutputShutdown:()Z
        //   124: ifeq            129
        //   127: iconst_0       
        //   128: ireturn        
        //   129: aload_0         /* this */
        //   130: getfield        ru/elementcraft/commons/__libraries__/okhttp3/internal/connection/RealConnection.http2Connection:Lru/elementcraft/commons/__libraries__/okhttp3/internal/http2/Http2Connection;
        //   133: astore          http2Connection
        //   135: aload           http2Connection
        //   137: ifnull          147
        //   140: aload           http2Connection
        //   142: lload_2         /* nowNs */
        //   143: invokevirtual   ru/elementcraft/commons/__libraries__/okhttp3/internal/http2/Http2Connection.isHealthy:(J)Z
        //   146: ireturn        
        //   147: aload_0         /* this */
        //   148: astore          10
        //   150: aload           10
        //   152: monitorenter   
        //   153: nop            
        //   154: iconst_0       
        //   155: istore          $i$a$-synchronized-RealConnection$isHealthy$idleDurationNs$1
        //   157: lload_2         /* nowNs */
        //   158: aload_0         /* this */
        //   159: getfield        ru/elementcraft/commons/__libraries__/okhttp3/internal/connection/RealConnection.idleAtNs:J
        //   162: lsub           
        //   163: lstore          null
        //   165: aload           10
        //   167: monitorexit    
        //   168: lload           11
        //   170: goto            181
        //   173: astore          11
        //   175: aload           10
        //   177: monitorexit    
        //   178: aload           11
        //   180: athrow         
        //   181: lstore          idleDurationNs
        //   183: lload           idleDurationNs
        //   185: ldc2_w          10000000000
        //   188: lcmp           
        //   189: iflt            204
        //   192: iload_1         /* doExtensiveChecks */
        //   193: ifeq            204
        //   196: aload           socket
        //   198: aload           source
        //   200: invokestatic    ru/elementcraft/commons/__libraries__/okhttp3/internal/Util.isHealthy:(Ljava/net/Socket;Lru/elementcraft/commons/__libraries__/okio/BufferedSource;)Z
        //   203: ireturn        
        //   204: iconst_1       
        //   205: ireturn        
        //    StackMapTable: 00 07 FD 00 3C 07 00 02 01 FF 00 42 00 06 07 00 02 01 04 07 01 87 07 01 87 07 02 FB 00 00 01 FC 00 11 07 00 B5 FF 00 19 00 0A 07 00 02 01 04 07 01 87 07 01 87 07 02 FB 07 00 B5 00 00 07 00 02 00 01 07 01 DE FF 00 07 00 0B 07 00 02 01 04 07 01 87 07 01 87 07 02 FB 07 00 B5 00 00 07 00 02 04 00 01 04 FF 00 16 00 0A 07 00 02 01 04 07 01 87 07 01 87 07 02 FB 07 00 B5 04 07 00 02 04 00 00
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type
        //  -----  -----  -----  -----  ----
        //  153    165    173    181    Any
        //  173    175    173    181    Any
        // 
        // The error that occurred was:
        // 
        // java.lang.IndexOutOfBoundsException: Index -1 out of bounds for length 0
        //     at java.base/jdk.internal.util.Preconditions.outOfBounds(Preconditions.java:100)
        //     at java.base/jdk.internal.util.Preconditions.outOfBoundsCheckIndex(Preconditions.java:106)
        //     at java.base/jdk.internal.util.Preconditions.checkIndex(Preconditions.java:302)
        //     at java.base/java.util.Objects.checkIndex(Objects.java:385)
        //     at java.base/java.util.ArrayList.remove(ArrayList.java:551)
        //     at com.strobel.assembler.ir.StackMappingVisitor.pop(StackMappingVisitor.java:267)
        //     at com.strobel.assembler.ir.StackMappingVisitor$InstructionAnalyzer.visitVariable(StackMappingVisitor.java:474)
        //     at com.strobel.assembler.ir.Instruction.accept(Instruction.java:553)
        //     at com.strobel.assembler.ir.StackMappingVisitor$InstructionAnalyzer.visit(StackMappingVisitor.java:403)
        //     at com.strobel.decompiler.ast.AstBuilder.performStackAnalysis(AstBuilder.java:2086)
        //     at com.strobel.decompiler.ast.AstBuilder.build(AstBuilder.java:108)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:203)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:93)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createMethodBody(AstBuilder.java:868)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createMethod(AstBuilder.java:761)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addTypeMembers(AstBuilder.java:638)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeCore(AstBuilder.java:605)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeNoCache(AstBuilder.java:195)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createType(AstBuilder.java:162)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addType(AstBuilder.java:137)
        //     at com.strobel.decompiler.languages.java.JavaLanguage.buildAst(JavaLanguage.java:71)
        //     at com.strobel.decompiler.languages.java.JavaLanguage.decompileType(JavaLanguage.java:59)
        //     at com.strobel.decompiler.DecompilerDriver.decompileType(DecompilerDriver.java:334)
        //     at com.strobel.decompiler.DecompilerDriver.decompileJar(DecompilerDriver.java:255)
        //     at com.strobel.decompiler.DecompilerDriver.main(DecompilerDriver.java:145)
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    @Override
    public void onStream(@NotNull final Http2Stream stream) throws IOException {
        Intrinsics.checkNotNullParameter(stream, "stream");
        stream.close(ErrorCode.REFUSED_STREAM, null);
    }
    
    @Override
    public synchronized void onSettings(@NotNull final Http2Connection connection, @NotNull final Settings settings) {
        Intrinsics.checkNotNullParameter(connection, "connection");
        Intrinsics.checkNotNullParameter(settings, "settings");
        this.allocationLimit = settings.getMaxConcurrentStreams();
    }
    
    @Nullable
    @Override
    public Handshake handshake() {
        return this.handshake;
    }
    
    public final void connectFailed$okhttp(@NotNull final OkHttpClient client, @NotNull final Route failedRoute, @NotNull final IOException failure) {
        Intrinsics.checkNotNullParameter(client, "client");
        Intrinsics.checkNotNullParameter(failedRoute, "failedRoute");
        Intrinsics.checkNotNullParameter(failure, "failure");
        if (failedRoute.proxy().type() != Proxy.Type.DIRECT) {
            final Address address = failedRoute.address();
            address.proxySelector().connectFailed(address.url().uri(), failedRoute.proxy().address(), failure);
        }
        client.getRouteDatabase().failed(failedRoute);
    }
    
    public final synchronized void trackFailure$okhttp(@NotNull final RealCall call, @Nullable final IOException e) {
        Intrinsics.checkNotNullParameter(call, "call");
        if (e instanceof StreamResetException) {
            if (((StreamResetException)e).errorCode == ErrorCode.REFUSED_STREAM) {
                ++this.refusedStreamCount;
                if (this.refusedStreamCount > 1) {
                    this.noNewExchanges = true;
                    ++this.routeFailureCount;
                }
            }
            else if (((StreamResetException)e).errorCode != ErrorCode.CANCEL || !call.isCanceled()) {
                this.noNewExchanges = true;
                ++this.routeFailureCount;
            }
        }
        else if (!this.isMultiplexed$okhttp() || e instanceof ConnectionShutdownException) {
            this.noNewExchanges = true;
            if (this.successCount == 0) {
                if (e != null) {
                    this.connectFailed$okhttp(call.getClient(), this.route, e);
                }
                ++this.routeFailureCount;
            }
        }
    }
    
    @NotNull
    @Override
    public Protocol protocol() {
        final Protocol protocol = this.protocol;
        Intrinsics.checkNotNull(protocol);
        return protocol;
    }
    
    @NotNull
    @Override
    public String toString() {
        final StringBuilder append = new StringBuilder().append("Connection{").append(this.route.address().url().host()).append(':').append(this.route.address().url().port()).append(", proxy=").append(this.route.proxy()).append(" hostAddress=").append(this.route.socketAddress()).append(" cipherSuite=");
        final Handshake handshake = this.handshake;
        Object cipherSuite;
        if (handshake == null || (cipherSuite = handshake.cipherSuite()) == null) {
            cipherSuite = "none";
        }
        return append.append(cipherSuite).append(" protocol=").append(this.protocol).append('}').toString();
    }
    
    public static final /* synthetic */ void access$setSocket$p(final RealConnection $this, final Socket <set-?>) {
        $this.socket = <set-?>;
    }
    
    static {
        Companion = new Companion(null);
    }
    
    @Metadata(mv = { 1, 8, 0 }, k = 1, xi = 48, d1 = { "\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J&\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0004R\u000e\u0010\u0003\u001a\u00020\u0004X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0012" }, d2 = { "Lru/elementcraft/commons/__libraries__/okhttp3/internal/connection/RealConnection$Companion;", "", "()V", "IDLE_CONNECTION_HEALTHY_NS", "", "MAX_TUNNEL_ATTEMPTS", "", "NPE_THROW_WITH_NULL", "", "newTestConnection", "Lru/elementcraft/commons/__libraries__/okhttp3/internal/connection/RealConnection;", "connectionPool", "Lru/elementcraft/commons/__libraries__/okhttp3/internal/connection/RealConnectionPool;", "route", "Lru/elementcraft/commons/__libraries__/okhttp3/Route;", "socket", "Ljava/net/Socket;", "idleAtNs", "okhttp" })
    public static final class Companion
    {
        private Companion() {
        }
        
        @NotNull
        public final RealConnection newTestConnection(@NotNull final RealConnectionPool connectionPool, @NotNull final Route route, @NotNull final Socket socket, final long idleAtNs) {
            Intrinsics.checkNotNullParameter(connectionPool, "connectionPool");
            Intrinsics.checkNotNullParameter(route, "route");
            Intrinsics.checkNotNullParameter(socket, "socket");
            final RealConnection result = new RealConnection(connectionPool, route);
            RealConnection.access$setSocket$p(result, socket);
            result.setIdleAtNs$okhttp(idleAtNs);
            return result;
        }
    }
}
