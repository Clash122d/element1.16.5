// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.okhttp3;

import org.codehaus.mojo.animal_sniffer.IgnoreJRERequirement;
import java.time.Duration;
import java.util.concurrent.TimeUnit;
import java.util.Collections;
import kotlin.jvm.functions.Function1;
import ru.elementcraft.commons.__libraries__.okhttp3.internal.tls.OkHostnameVerifier;
import java.util.ArrayList;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.DeprecationLevel;
import kotlin.ReplaceWith;
import kotlin.Deprecated;
import ru.elementcraft.commons.__libraries__.okhttp3.internal.ws.WebSocketExtensions;
import ru.elementcraft.commons.__libraries__.okhttp3.internal.ws.RealWebSocket;
import java.util.Random;
import ru.elementcraft.commons.__libraries__.okhttp3.internal.concurrent.TaskRunner;
import ru.elementcraft.commons.__libraries__.okhttp3.internal.connection.RealCall;
import kotlin.jvm.JvmName;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.okhttp3.internal.platform.Platform;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.okhttp3.internal.proxy.NullProxySelector;
import ru.elementcraft.commons.__libraries__.okhttp3.internal.Util;
import kotlin.jvm.internal.Intrinsics;
import ru.elementcraft.commons.__libraries__.okhttp3.internal.connection.RouteDatabase;
import ru.elementcraft.commons.__libraries__.okhttp3.internal.tls.CertificateChainCleaner;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.X509TrustManager;
import javax.net.ssl.SSLSocketFactory;
import javax.net.SocketFactory;
import java.net.ProxySelector;
import java.net.Proxy;
import org.jetbrains.annotations.Nullable;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.Metadata;

@Metadata(mv = { 1, 8, 0 }, k = 1, xi = 48, d1 = { "\u0000\u00ee\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0016\u0018\u0000 y2\u00020\u00012\u00020\u00022\u00020\u0003:\u0002xyB\u0007\b\u0016¢\u0006\u0002\u0010\u0004B\u000f\b\u0000\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\r\u0010\b\u001a\u00020\tH\u0007¢\u0006\u0002\bSJ\u000f\u0010\u000b\u001a\u0004\u0018\u00010\fH\u0007¢\u0006\u0002\bTJ\r\u0010\u000e\u001a\u00020\u000fH\u0007¢\u0006\u0002\bUJ\r\u0010\u0014\u001a\u00020\u0015H\u0007¢\u0006\u0002\bVJ\r\u0010\u0017\u001a\u00020\u000fH\u0007¢\u0006\u0002\bWJ\r\u0010\u0018\u001a\u00020\u0019H\u0007¢\u0006\u0002\bXJ\u0013\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001cH\u0007¢\u0006\u0002\bYJ\r\u0010\u001f\u001a\u00020 H\u0007¢\u0006\u0002\bZJ\r\u0010\"\u001a\u00020#H\u0007¢\u0006\u0002\b[J\r\u0010%\u001a\u00020&H\u0007¢\u0006\u0002\b\\J\r\u0010(\u001a\u00020)H\u0007¢\u0006\u0002\b]J\r\u0010+\u001a\u00020,H\u0007¢\u0006\u0002\b^J\r\u0010.\u001a\u00020,H\u0007¢\u0006\u0002\b_J\r\u0010/\u001a\u000200H\u0007¢\u0006\u0002\b`J\u0013\u00102\u001a\b\u0012\u0004\u0012\u0002030\u001cH\u0007¢\u0006\u0002\baJ\u0013\u00107\u001a\b\u0012\u0004\u0012\u0002030\u001cH\u0007¢\u0006\u0002\bbJ\b\u0010c\u001a\u00020\u0006H\u0016J\u0010\u0010d\u001a\u00020e2\u0006\u0010f\u001a\u00020gH\u0016J\u0018\u0010h\u001a\u00020i2\u0006\u0010f\u001a\u00020g2\u0006\u0010j\u001a\u00020kH\u0016J\r\u00108\u001a\u00020\u000fH\u0007¢\u0006\u0002\blJ\u0013\u00109\u001a\b\u0012\u0004\u0012\u00020:0\u001cH\u0007¢\u0006\u0002\bmJ\u000f\u0010;\u001a\u0004\u0018\u00010<H\u0007¢\u0006\u0002\bnJ\r\u0010>\u001a\u00020\tH\u0007¢\u0006\u0002\boJ\r\u0010?\u001a\u00020@H\u0007¢\u0006\u0002\bpJ\r\u0010B\u001a\u00020\u000fH\u0007¢\u0006\u0002\bqJ\r\u0010C\u001a\u00020,H\u0007¢\u0006\u0002\brJ\r\u0010H\u001a\u00020IH\u0007¢\u0006\u0002\bsJ\r\u0010K\u001a\u00020LH\u0007¢\u0006\u0002\btJ\b\u0010u\u001a\u00020vH\u0002J\r\u0010O\u001a\u00020\u000fH\u0007¢\u0006\u0002\bwR\u0013\u0010\b\u001a\u00020\t8G¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\nR\u0015\u0010\u000b\u001a\u0004\u0018\u00010\f8G¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\rR\u0013\u0010\u000e\u001a\u00020\u000f8G¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u0010R\u0015\u0010\u0011\u001a\u0004\u0018\u00010\u00128G¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0013R\u0013\u0010\u0014\u001a\u00020\u00158G¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0016R\u0013\u0010\u0017\u001a\u00020\u000f8G¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0010R\u0013\u0010\u0018\u001a\u00020\u00198G¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u001aR\u0019\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001c8G¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001eR\u0013\u0010\u001f\u001a\u00020 8G¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010!R\u0013\u0010\"\u001a\u00020#8G¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010$R\u0013\u0010%\u001a\u00020&8G¢\u0006\b\n\u0000\u001a\u0004\b%\u0010'R\u0013\u0010(\u001a\u00020)8G¢\u0006\b\n\u0000\u001a\u0004\b(\u0010*R\u0013\u0010+\u001a\u00020,8G¢\u0006\b\n\u0000\u001a\u0004\b+\u0010-R\u0013\u0010.\u001a\u00020,8G¢\u0006\b\n\u0000\u001a\u0004\b.\u0010-R\u0013\u0010/\u001a\u0002008G¢\u0006\b\n\u0000\u001a\u0004\b/\u00101R\u0019\u00102\u001a\b\u0012\u0004\u0012\u0002030\u001c8G¢\u0006\b\n\u0000\u001a\u0004\b2\u0010\u001eR\u0013\u00104\u001a\u0002058G¢\u0006\b\n\u0000\u001a\u0004\b4\u00106R\u0019\u00107\u001a\b\u0012\u0004\u0012\u0002030\u001c8G¢\u0006\b\n\u0000\u001a\u0004\b7\u0010\u001eR\u0013\u00108\u001a\u00020\u000f8G¢\u0006\b\n\u0000\u001a\u0004\b8\u0010\u0010R\u0019\u00109\u001a\b\u0012\u0004\u0012\u00020:0\u001c8G¢\u0006\b\n\u0000\u001a\u0004\b9\u0010\u001eR\u0015\u0010;\u001a\u0004\u0018\u00010<8G¢\u0006\b\n\u0000\u001a\u0004\b;\u0010=R\u0013\u0010>\u001a\u00020\t8G¢\u0006\b\n\u0000\u001a\u0004\b>\u0010\nR\u0013\u0010?\u001a\u00020@8G¢\u0006\b\n\u0000\u001a\u0004\b?\u0010AR\u0013\u0010B\u001a\u00020\u000f8G¢\u0006\b\n\u0000\u001a\u0004\bB\u0010\u0010R\u0013\u0010C\u001a\u00020,8G¢\u0006\b\n\u0000\u001a\u0004\bC\u0010-R\u0011\u0010D\u001a\u00020E¢\u0006\b\n\u0000\u001a\u0004\bF\u0010GR\u0013\u0010H\u001a\u00020I8G¢\u0006\b\n\u0000\u001a\u0004\bH\u0010JR\u0011\u0010K\u001a\u00020L8G¢\u0006\u0006\u001a\u0004\bK\u0010MR\u0010\u0010N\u001a\u0004\u0018\u00010LX\u0082\u0004¢\u0006\u0002\n\u0000R\u0013\u0010O\u001a\u00020\u000f8G¢\u0006\b\n\u0000\u001a\u0004\bO\u0010\u0010R\u0015\u0010P\u001a\u0004\u0018\u00010Q8G¢\u0006\b\n\u0000\u001a\u0004\bP\u0010R¨\u0006z" }, d2 = { "Lru/elementcraft/commons/__libraries__/okhttp3/OkHttpClient;", "", "Lru/elementcraft/commons/__libraries__/okhttp3/Call$Factory;", "Lru/elementcraft/commons/__libraries__/okhttp3/WebSocket$Factory;", "()V", "builder", "Lru/elementcraft/commons/__libraries__/okhttp3/OkHttpClient$Builder;", "(Lokhttp3/OkHttpClient$Builder;)V", "authenticator", "Lru/elementcraft/commons/__libraries__/okhttp3/Authenticator;", "()Lokhttp3/Authenticator;", "cache", "Lru/elementcraft/commons/__libraries__/okhttp3/Cache;", "()Lokhttp3/Cache;", "callTimeoutMillis", "", "()I", "certificateChainCleaner", "Lru/elementcraft/commons/__libraries__/okhttp3/internal/tls/CertificateChainCleaner;", "()Lokhttp3/internal/tls/CertificateChainCleaner;", "certificatePinner", "Lru/elementcraft/commons/__libraries__/okhttp3/CertificatePinner;", "()Lokhttp3/CertificatePinner;", "connectTimeoutMillis", "connectionPool", "Lru/elementcraft/commons/__libraries__/okhttp3/ConnectionPool;", "()Lokhttp3/ConnectionPool;", "connectionSpecs", "", "Lru/elementcraft/commons/__libraries__/okhttp3/ConnectionSpec;", "()Ljava/util/List;", "cookieJar", "Lru/elementcraft/commons/__libraries__/okhttp3/CookieJar;", "()Lokhttp3/CookieJar;", "dispatcher", "Lru/elementcraft/commons/__libraries__/okhttp3/Dispatcher;", "()Lokhttp3/Dispatcher;", "dns", "Lru/elementcraft/commons/__libraries__/okhttp3/Dns;", "()Lokhttp3/Dns;", "eventListenerFactory", "Lru/elementcraft/commons/__libraries__/okhttp3/EventListener$Factory;", "()Lokhttp3/EventListener$Factory;", "followRedirects", "", "()Z", "followSslRedirects", "hostnameVerifier", "Ljavax/net/ssl/HostnameVerifier;", "()Ljavax/net/ssl/HostnameVerifier;", "interceptors", "Lru/elementcraft/commons/__libraries__/okhttp3/Interceptor;", "minWebSocketMessageToCompress", "", "()J", "networkInterceptors", "pingIntervalMillis", "protocols", "Lru/elementcraft/commons/__libraries__/okhttp3/Protocol;", "proxy", "Ljava/net/Proxy;", "()Ljava/net/Proxy;", "proxyAuthenticator", "proxySelector", "Ljava/net/ProxySelector;", "()Ljava/net/ProxySelector;", "readTimeoutMillis", "retryOnConnectionFailure", "routeDatabase", "Lru/elementcraft/commons/__libraries__/okhttp3/internal/connection/RouteDatabase;", "getRouteDatabase", "()Lokhttp3/internal/connection/RouteDatabase;", "socketFactory", "Ljavax/net/SocketFactory;", "()Ljavax/net/SocketFactory;", "sslSocketFactory", "Ljavax/net/ssl/SSLSocketFactory;", "()Ljavax/net/ssl/SSLSocketFactory;", "sslSocketFactoryOrNull", "writeTimeoutMillis", "x509TrustManager", "Ljavax/net/ssl/X509TrustManager;", "()Ljavax/net/ssl/X509TrustManager;", "-deprecated_authenticator", "-deprecated_cache", "-deprecated_callTimeoutMillis", "-deprecated_certificatePinner", "-deprecated_connectTimeoutMillis", "-deprecated_connectionPool", "-deprecated_connectionSpecs", "-deprecated_cookieJar", "-deprecated_dispatcher", "-deprecated_dns", "-deprecated_eventListenerFactory", "-deprecated_followRedirects", "-deprecated_followSslRedirects", "-deprecated_hostnameVerifier", "-deprecated_interceptors", "-deprecated_networkInterceptors", "newBuilder", "newCall", "Lru/elementcraft/commons/__libraries__/okhttp3/Call;", "request", "Lru/elementcraft/commons/__libraries__/okhttp3/Request;", "newWebSocket", "Lru/elementcraft/commons/__libraries__/okhttp3/WebSocket;", "listener", "Lru/elementcraft/commons/__libraries__/okhttp3/WebSocketListener;", "-deprecated_pingIntervalMillis", "-deprecated_protocols", "-deprecated_proxy", "-deprecated_proxyAuthenticator", "-deprecated_proxySelector", "-deprecated_readTimeoutMillis", "-deprecated_retryOnConnectionFailure", "-deprecated_socketFactory", "-deprecated_sslSocketFactory", "verifyClientState", "", "-deprecated_writeTimeoutMillis", "Builder", "Companion", "okhttp" })
@SourceDebugExtension({ "SMAP\nOkHttpClient.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OkHttpClient.kt\nokhttp3/OkHttpClient\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1079:1\n2624#2,3:1080\n2624#2,3:1083\n1#3:1086\n*S KotlinDebug\n*F\n+ 1 OkHttpClient.kt\nokhttp3/OkHttpClient\n*L\n225#1:1080,3\n255#1:1083,3\n*E\n" })
public class OkHttpClient implements Cloneable, Call.Factory, WebSocket.Factory
{
    @NotNull
    public static final Companion Companion;
    @NotNull
    private final Dispatcher dispatcher;
    @NotNull
    private final ConnectionPool connectionPool;
    @NotNull
    private final List<Interceptor> interceptors;
    @NotNull
    private final List<Interceptor> networkInterceptors;
    @NotNull
    private final EventListener.Factory eventListenerFactory;
    private final boolean retryOnConnectionFailure;
    @NotNull
    private final Authenticator authenticator;
    private final boolean followRedirects;
    private final boolean followSslRedirects;
    @NotNull
    private final CookieJar cookieJar;
    @Nullable
    private final Cache cache;
    @NotNull
    private final Dns dns;
    @Nullable
    private final Proxy proxy;
    @NotNull
    private final ProxySelector proxySelector;
    @NotNull
    private final Authenticator proxyAuthenticator;
    @NotNull
    private final SocketFactory socketFactory;
    @Nullable
    private final SSLSocketFactory sslSocketFactoryOrNull;
    @Nullable
    private final X509TrustManager x509TrustManager;
    @NotNull
    private final List<ConnectionSpec> connectionSpecs;
    @NotNull
    private final List<Protocol> protocols;
    @NotNull
    private final HostnameVerifier hostnameVerifier;
    @NotNull
    private final CertificatePinner certificatePinner;
    @Nullable
    private final CertificateChainCleaner certificateChainCleaner;
    private final int callTimeoutMillis;
    private final int connectTimeoutMillis;
    private final int readTimeoutMillis;
    private final int writeTimeoutMillis;
    private final int pingIntervalMillis;
    private final long minWebSocketMessageToCompress;
    @NotNull
    private final RouteDatabase routeDatabase;
    @NotNull
    private static final List<Protocol> DEFAULT_PROTOCOLS;
    @NotNull
    private static final List<ConnectionSpec> DEFAULT_CONNECTION_SPECS;
    
    public OkHttpClient(@NotNull final Builder builder) {
        Intrinsics.checkNotNullParameter(builder, "builder");
        this.dispatcher = builder.getDispatcher$okhttp();
        this.connectionPool = builder.getConnectionPool$okhttp();
        this.interceptors = Util.toImmutableList((List<? extends Interceptor>)builder.getInterceptors$okhttp());
        this.networkInterceptors = Util.toImmutableList((List<? extends Interceptor>)builder.getNetworkInterceptors$okhttp());
        this.eventListenerFactory = builder.getEventListenerFactory$okhttp();
        this.retryOnConnectionFailure = builder.getRetryOnConnectionFailure$okhttp();
        this.authenticator = builder.getAuthenticator$okhttp();
        this.followRedirects = builder.getFollowRedirects$okhttp();
        this.followSslRedirects = builder.getFollowSslRedirects$okhttp();
        this.cookieJar = builder.getCookieJar$okhttp();
        this.cache = builder.getCache$okhttp();
        this.dns = builder.getDns$okhttp();
        this.proxy = builder.getProxy$okhttp();
        ProxySelector proxySelector$okhttp;
        if (builder.getProxy$okhttp() != null) {
            proxySelector$okhttp = NullProxySelector.INSTANCE;
        }
        else {
            ProxySelector default1;
            if ((default1 = (proxySelector$okhttp = builder.getProxySelector$okhttp())) == null) {
                proxySelector$okhttp = (default1 = ProxySelector.getDefault());
            }
            if (default1 == null) {
                proxySelector$okhttp = NullProxySelector.INSTANCE;
            }
        }
        this.proxySelector = proxySelector$okhttp;
        this.proxyAuthenticator = builder.getProxyAuthenticator$okhttp();
        this.socketFactory = builder.getSocketFactory$okhttp();
        this.connectionSpecs = builder.getConnectionSpecs$okhttp();
        this.protocols = builder.getProtocols$okhttp();
        this.hostnameVerifier = builder.getHostnameVerifier$okhttp();
        this.callTimeoutMillis = builder.getCallTimeout$okhttp();
        this.connectTimeoutMillis = builder.getConnectTimeout$okhttp();
        this.readTimeoutMillis = builder.getReadTimeout$okhttp();
        this.writeTimeoutMillis = builder.getWriteTimeout$okhttp();
        this.pingIntervalMillis = builder.getPingInterval$okhttp();
        this.minWebSocketMessageToCompress = builder.getMinWebSocketMessageToCompress$okhttp();
        RouteDatabase routeDatabase$okhttp;
        if ((routeDatabase$okhttp = builder.getRouteDatabase$okhttp()) == null) {
            routeDatabase$okhttp = new RouteDatabase();
        }
        this.routeDatabase = routeDatabase$okhttp;
        final Iterable $this$none$iv = this.connectionSpecs;
        final int $i$f$none = 0;
        boolean b = false;
        Label_0355: {
            if ($this$none$iv instanceof Collection && ((Collection)$this$none$iv).isEmpty()) {
                b = true;
            }
            else {
                for (final Object element$iv : $this$none$iv) {
                    final ConnectionSpec it = (ConnectionSpec)element$iv;
                    final int n = 0;
                    if (it.isTls()) {
                        b = false;
                        break Label_0355;
                    }
                }
                b = true;
            }
        }
        if (b) {
            this.sslSocketFactoryOrNull = null;
            this.certificateChainCleaner = null;
            this.x509TrustManager = null;
            this.certificatePinner = CertificatePinner.DEFAULT;
        }
        else if (builder.getSslSocketFactoryOrNull$okhttp() != null) {
            this.sslSocketFactoryOrNull = builder.getSslSocketFactoryOrNull$okhttp();
            final CertificateChainCleaner certificateChainCleaner$okhttp = builder.getCertificateChainCleaner$okhttp();
            Intrinsics.checkNotNull(certificateChainCleaner$okhttp);
            this.certificateChainCleaner = certificateChainCleaner$okhttp;
            final X509TrustManager x509TrustManagerOrNull$okhttp = builder.getX509TrustManagerOrNull$okhttp();
            Intrinsics.checkNotNull(x509TrustManagerOrNull$okhttp);
            this.x509TrustManager = x509TrustManagerOrNull$okhttp;
            final CertificatePinner certificatePinner$okhttp = builder.getCertificatePinner$okhttp();
            final CertificateChainCleaner certificateChainCleaner = this.certificateChainCleaner;
            Intrinsics.checkNotNull(certificateChainCleaner);
            this.certificatePinner = certificatePinner$okhttp.withCertificateChainCleaner$okhttp(certificateChainCleaner);
        }
        else {
            this.x509TrustManager = Platform.Companion.get().platformTrustManager();
            final Platform value = Platform.Companion.get();
            final X509TrustManager x509TrustManager = this.x509TrustManager;
            Intrinsics.checkNotNull(x509TrustManager);
            this.sslSocketFactoryOrNull = value.newSslSocketFactory(x509TrustManager);
            final CertificateChainCleaner.Companion companion = CertificateChainCleaner.Companion;
            final X509TrustManager x509TrustManager2 = this.x509TrustManager;
            Intrinsics.checkNotNull(x509TrustManager2);
            this.certificateChainCleaner = companion.get(x509TrustManager2);
            final CertificatePinner certificatePinner$okhttp2 = builder.getCertificatePinner$okhttp();
            final CertificateChainCleaner certificateChainCleaner2 = this.certificateChainCleaner;
            Intrinsics.checkNotNull(certificateChainCleaner2);
            this.certificatePinner = certificatePinner$okhttp2.withCertificateChainCleaner$okhttp(certificateChainCleaner2);
        }
        this.verifyClientState();
    }
    
    @JvmName(name = "dispatcher")
    @NotNull
    public final Dispatcher dispatcher() {
        return this.dispatcher;
    }
    
    @JvmName(name = "connectionPool")
    @NotNull
    public final ConnectionPool connectionPool() {
        return this.connectionPool;
    }
    
    @JvmName(name = "interceptors")
    @NotNull
    public final List<Interceptor> interceptors() {
        return this.interceptors;
    }
    
    @JvmName(name = "networkInterceptors")
    @NotNull
    public final List<Interceptor> networkInterceptors() {
        return this.networkInterceptors;
    }
    
    @JvmName(name = "eventListenerFactory")
    @NotNull
    public final EventListener.Factory eventListenerFactory() {
        return this.eventListenerFactory;
    }
    
    @JvmName(name = "retryOnConnectionFailure")
    public final boolean retryOnConnectionFailure() {
        return this.retryOnConnectionFailure;
    }
    
    @JvmName(name = "authenticator")
    @NotNull
    public final Authenticator authenticator() {
        return this.authenticator;
    }
    
    @JvmName(name = "followRedirects")
    public final boolean followRedirects() {
        return this.followRedirects;
    }
    
    @JvmName(name = "followSslRedirects")
    public final boolean followSslRedirects() {
        return this.followSslRedirects;
    }
    
    @JvmName(name = "cookieJar")
    @NotNull
    public final CookieJar cookieJar() {
        return this.cookieJar;
    }
    
    @JvmName(name = "cache")
    @Nullable
    public final Cache cache() {
        return this.cache;
    }
    
    @JvmName(name = "dns")
    @NotNull
    public final Dns dns() {
        return this.dns;
    }
    
    @JvmName(name = "proxy")
    @Nullable
    public final Proxy proxy() {
        return this.proxy;
    }
    
    @JvmName(name = "proxySelector")
    @NotNull
    public final ProxySelector proxySelector() {
        return this.proxySelector;
    }
    
    @JvmName(name = "proxyAuthenticator")
    @NotNull
    public final Authenticator proxyAuthenticator() {
        return this.proxyAuthenticator;
    }
    
    @JvmName(name = "socketFactory")
    @NotNull
    public final SocketFactory socketFactory() {
        return this.socketFactory;
    }
    
    @JvmName(name = "sslSocketFactory")
    @NotNull
    public final SSLSocketFactory sslSocketFactory() {
        final SSLSocketFactory sslSocketFactoryOrNull = this.sslSocketFactoryOrNull;
        if (sslSocketFactoryOrNull == null) {
            throw new IllegalStateException("CLEARTEXT-only client");
        }
        return sslSocketFactoryOrNull;
    }
    
    @JvmName(name = "x509TrustManager")
    @Nullable
    public final X509TrustManager x509TrustManager() {
        return this.x509TrustManager;
    }
    
    @JvmName(name = "connectionSpecs")
    @NotNull
    public final List<ConnectionSpec> connectionSpecs() {
        return this.connectionSpecs;
    }
    
    @JvmName(name = "protocols")
    @NotNull
    public final List<Protocol> protocols() {
        return this.protocols;
    }
    
    @JvmName(name = "hostnameVerifier")
    @NotNull
    public final HostnameVerifier hostnameVerifier() {
        return this.hostnameVerifier;
    }
    
    @JvmName(name = "certificatePinner")
    @NotNull
    public final CertificatePinner certificatePinner() {
        return this.certificatePinner;
    }
    
    @JvmName(name = "certificateChainCleaner")
    @Nullable
    public final CertificateChainCleaner certificateChainCleaner() {
        return this.certificateChainCleaner;
    }
    
    @JvmName(name = "callTimeoutMillis")
    public final int callTimeoutMillis() {
        return this.callTimeoutMillis;
    }
    
    @JvmName(name = "connectTimeoutMillis")
    public final int connectTimeoutMillis() {
        return this.connectTimeoutMillis;
    }
    
    @JvmName(name = "readTimeoutMillis")
    public final int readTimeoutMillis() {
        return this.readTimeoutMillis;
    }
    
    @JvmName(name = "writeTimeoutMillis")
    public final int writeTimeoutMillis() {
        return this.writeTimeoutMillis;
    }
    
    @JvmName(name = "pingIntervalMillis")
    public final int pingIntervalMillis() {
        return this.pingIntervalMillis;
    }
    
    @JvmName(name = "minWebSocketMessageToCompress")
    public final long minWebSocketMessageToCompress() {
        return this.minWebSocketMessageToCompress;
    }
    
    @NotNull
    public final RouteDatabase getRouteDatabase() {
        return this.routeDatabase;
    }
    
    public OkHttpClient() {
        this(new Builder());
    }
    
    private final void verifyClientState() {
        final List<Interceptor> interceptors = this.interceptors;
        Intrinsics.checkNotNull(interceptors, "null cannot be cast to non-null type kotlin.collections.List<okhttp3.Interceptor?>");
        if (interceptors.contains(null)) {
            final int n = 0;
            throw new IllegalStateException(("Null interceptor: " + this.interceptors).toString());
        }
        final List<Interceptor> networkInterceptors = this.networkInterceptors;
        Intrinsics.checkNotNull(networkInterceptors, "null cannot be cast to non-null type kotlin.collections.List<okhttp3.Interceptor?>");
        if (networkInterceptors.contains(null)) {
            final int n2 = 0;
            throw new IllegalStateException(("Null network interceptor: " + this.networkInterceptors).toString());
        }
        final Iterable $this$none$iv = this.connectionSpecs;
        final int $i$f$none = 0;
        boolean b = false;
        Label_0212: {
            if ($this$none$iv instanceof Collection && ((Collection)$this$none$iv).isEmpty()) {
                b = true;
            }
            else {
                for (final Object element$iv : $this$none$iv) {
                    final ConnectionSpec it = (ConnectionSpec)element$iv;
                    final int n3 = 0;
                    if (it.isTls()) {
                        b = false;
                        break Label_0212;
                    }
                }
                b = true;
            }
        }
        if (b) {
            if (this.sslSocketFactoryOrNull != null) {
                throw new IllegalStateException("Check failed.".toString());
            }
            if (this.certificateChainCleaner != null) {
                throw new IllegalStateException("Check failed.".toString());
            }
            if (this.x509TrustManager != null) {
                throw new IllegalStateException("Check failed.".toString());
            }
            if (!Intrinsics.areEqual(this.certificatePinner, CertificatePinner.DEFAULT)) {
                throw new IllegalStateException("Check failed.".toString());
            }
        }
        else {
            if (this.sslSocketFactoryOrNull == null) {
                final int n4 = 0;
                throw new IllegalStateException("sslSocketFactory == null".toString());
            }
            if (this.certificateChainCleaner == null) {
                final int n5 = 0;
                throw new IllegalStateException("certificateChainCleaner == null".toString());
            }
            if (this.x509TrustManager == null) {
                final int n6 = 0;
                throw new IllegalStateException("x509TrustManager == null".toString());
            }
        }
    }
    
    @NotNull
    @Override
    public Call newCall(@NotNull final Request request) {
        Intrinsics.checkNotNullParameter(request, "request");
        return new RealCall(this, request, false);
    }
    
    @NotNull
    @Override
    public WebSocket newWebSocket(@NotNull final Request request, @NotNull final WebSocketListener listener) {
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(listener, "listener");
        final RealWebSocket webSocket = new RealWebSocket(TaskRunner.INSTANCE, request, listener, new Random(), this.pingIntervalMillis, null, this.minWebSocketMessageToCompress);
        webSocket.connect(this);
        return webSocket;
    }
    
    @NotNull
    public Builder newBuilder() {
        return new Builder(this);
    }
    
    @Deprecated(message = "moved to val", replaceWith = @ReplaceWith(expression = "dispatcher", imports = {}), level = DeprecationLevel.ERROR)
    @JvmName(name = "-deprecated_dispatcher")
    @NotNull
    @java.lang.Deprecated
    public final Dispatcher -deprecated_dispatcher() {
        return this.dispatcher;
    }
    
    @Deprecated(message = "moved to val", replaceWith = @ReplaceWith(expression = "connectionPool", imports = {}), level = DeprecationLevel.ERROR)
    @JvmName(name = "-deprecated_connectionPool")
    @NotNull
    @java.lang.Deprecated
    public final ConnectionPool -deprecated_connectionPool() {
        return this.connectionPool;
    }
    
    @Deprecated(message = "moved to val", replaceWith = @ReplaceWith(expression = "interceptors", imports = {}), level = DeprecationLevel.ERROR)
    @JvmName(name = "-deprecated_interceptors")
    @NotNull
    @java.lang.Deprecated
    public final List<Interceptor> -deprecated_interceptors() {
        return this.interceptors;
    }
    
    @Deprecated(message = "moved to val", replaceWith = @ReplaceWith(expression = "networkInterceptors", imports = {}), level = DeprecationLevel.ERROR)
    @JvmName(name = "-deprecated_networkInterceptors")
    @NotNull
    @java.lang.Deprecated
    public final List<Interceptor> -deprecated_networkInterceptors() {
        return this.networkInterceptors;
    }
    
    @Deprecated(message = "moved to val", replaceWith = @ReplaceWith(expression = "eventListenerFactory", imports = {}), level = DeprecationLevel.ERROR)
    @JvmName(name = "-deprecated_eventListenerFactory")
    @NotNull
    @java.lang.Deprecated
    public final EventListener.Factory -deprecated_eventListenerFactory() {
        return this.eventListenerFactory;
    }
    
    @Deprecated(message = "moved to val", replaceWith = @ReplaceWith(expression = "retryOnConnectionFailure", imports = {}), level = DeprecationLevel.ERROR)
    @JvmName(name = "-deprecated_retryOnConnectionFailure")
    @java.lang.Deprecated
    public final boolean -deprecated_retryOnConnectionFailure() {
        return this.retryOnConnectionFailure;
    }
    
    @Deprecated(message = "moved to val", replaceWith = @ReplaceWith(expression = "authenticator", imports = {}), level = DeprecationLevel.ERROR)
    @JvmName(name = "-deprecated_authenticator")
    @NotNull
    @java.lang.Deprecated
    public final Authenticator -deprecated_authenticator() {
        return this.authenticator;
    }
    
    @Deprecated(message = "moved to val", replaceWith = @ReplaceWith(expression = "followRedirects", imports = {}), level = DeprecationLevel.ERROR)
    @JvmName(name = "-deprecated_followRedirects")
    @java.lang.Deprecated
    public final boolean -deprecated_followRedirects() {
        return this.followRedirects;
    }
    
    @Deprecated(message = "moved to val", replaceWith = @ReplaceWith(expression = "followSslRedirects", imports = {}), level = DeprecationLevel.ERROR)
    @JvmName(name = "-deprecated_followSslRedirects")
    @java.lang.Deprecated
    public final boolean -deprecated_followSslRedirects() {
        return this.followSslRedirects;
    }
    
    @Deprecated(message = "moved to val", replaceWith = @ReplaceWith(expression = "cookieJar", imports = {}), level = DeprecationLevel.ERROR)
    @JvmName(name = "-deprecated_cookieJar")
    @NotNull
    @java.lang.Deprecated
    public final CookieJar -deprecated_cookieJar() {
        return this.cookieJar;
    }
    
    @Deprecated(message = "moved to val", replaceWith = @ReplaceWith(expression = "cache", imports = {}), level = DeprecationLevel.ERROR)
    @JvmName(name = "-deprecated_cache")
    @Nullable
    @java.lang.Deprecated
    public final Cache -deprecated_cache() {
        return this.cache;
    }
    
    @Deprecated(message = "moved to val", replaceWith = @ReplaceWith(expression = "dns", imports = {}), level = DeprecationLevel.ERROR)
    @JvmName(name = "-deprecated_dns")
    @NotNull
    @java.lang.Deprecated
    public final Dns -deprecated_dns() {
        return this.dns;
    }
    
    @Deprecated(message = "moved to val", replaceWith = @ReplaceWith(expression = "proxy", imports = {}), level = DeprecationLevel.ERROR)
    @JvmName(name = "-deprecated_proxy")
    @Nullable
    @java.lang.Deprecated
    public final Proxy -deprecated_proxy() {
        return this.proxy;
    }
    
    @Deprecated(message = "moved to val", replaceWith = @ReplaceWith(expression = "proxySelector", imports = {}), level = DeprecationLevel.ERROR)
    @JvmName(name = "-deprecated_proxySelector")
    @NotNull
    @java.lang.Deprecated
    public final ProxySelector -deprecated_proxySelector() {
        return this.proxySelector;
    }
    
    @Deprecated(message = "moved to val", replaceWith = @ReplaceWith(expression = "proxyAuthenticator", imports = {}), level = DeprecationLevel.ERROR)
    @JvmName(name = "-deprecated_proxyAuthenticator")
    @NotNull
    @java.lang.Deprecated
    public final Authenticator -deprecated_proxyAuthenticator() {
        return this.proxyAuthenticator;
    }
    
    @Deprecated(message = "moved to val", replaceWith = @ReplaceWith(expression = "socketFactory", imports = {}), level = DeprecationLevel.ERROR)
    @JvmName(name = "-deprecated_socketFactory")
    @NotNull
    @java.lang.Deprecated
    public final SocketFactory -deprecated_socketFactory() {
        return this.socketFactory;
    }
    
    @Deprecated(message = "moved to val", replaceWith = @ReplaceWith(expression = "sslSocketFactory", imports = {}), level = DeprecationLevel.ERROR)
    @JvmName(name = "-deprecated_sslSocketFactory")
    @NotNull
    @java.lang.Deprecated
    public final SSLSocketFactory -deprecated_sslSocketFactory() {
        return this.sslSocketFactory();
    }
    
    @Deprecated(message = "moved to val", replaceWith = @ReplaceWith(expression = "connectionSpecs", imports = {}), level = DeprecationLevel.ERROR)
    @JvmName(name = "-deprecated_connectionSpecs")
    @NotNull
    @java.lang.Deprecated
    public final List<ConnectionSpec> -deprecated_connectionSpecs() {
        return this.connectionSpecs;
    }
    
    @Deprecated(message = "moved to val", replaceWith = @ReplaceWith(expression = "protocols", imports = {}), level = DeprecationLevel.ERROR)
    @JvmName(name = "-deprecated_protocols")
    @NotNull
    @java.lang.Deprecated
    public final List<Protocol> -deprecated_protocols() {
        return this.protocols;
    }
    
    @Deprecated(message = "moved to val", replaceWith = @ReplaceWith(expression = "hostnameVerifier", imports = {}), level = DeprecationLevel.ERROR)
    @JvmName(name = "-deprecated_hostnameVerifier")
    @NotNull
    @java.lang.Deprecated
    public final HostnameVerifier -deprecated_hostnameVerifier() {
        return this.hostnameVerifier;
    }
    
    @Deprecated(message = "moved to val", replaceWith = @ReplaceWith(expression = "certificatePinner", imports = {}), level = DeprecationLevel.ERROR)
    @JvmName(name = "-deprecated_certificatePinner")
    @NotNull
    @java.lang.Deprecated
    public final CertificatePinner -deprecated_certificatePinner() {
        return this.certificatePinner;
    }
    
    @Deprecated(message = "moved to val", replaceWith = @ReplaceWith(expression = "callTimeoutMillis", imports = {}), level = DeprecationLevel.ERROR)
    @JvmName(name = "-deprecated_callTimeoutMillis")
    @java.lang.Deprecated
    public final int -deprecated_callTimeoutMillis() {
        return this.callTimeoutMillis;
    }
    
    @Deprecated(message = "moved to val", replaceWith = @ReplaceWith(expression = "connectTimeoutMillis", imports = {}), level = DeprecationLevel.ERROR)
    @JvmName(name = "-deprecated_connectTimeoutMillis")
    @java.lang.Deprecated
    public final int -deprecated_connectTimeoutMillis() {
        return this.connectTimeoutMillis;
    }
    
    @Deprecated(message = "moved to val", replaceWith = @ReplaceWith(expression = "readTimeoutMillis", imports = {}), level = DeprecationLevel.ERROR)
    @JvmName(name = "-deprecated_readTimeoutMillis")
    @java.lang.Deprecated
    public final int -deprecated_readTimeoutMillis() {
        return this.readTimeoutMillis;
    }
    
    @Deprecated(message = "moved to val", replaceWith = @ReplaceWith(expression = "writeTimeoutMillis", imports = {}), level = DeprecationLevel.ERROR)
    @JvmName(name = "-deprecated_writeTimeoutMillis")
    @java.lang.Deprecated
    public final int -deprecated_writeTimeoutMillis() {
        return this.writeTimeoutMillis;
    }
    
    @Deprecated(message = "moved to val", replaceWith = @ReplaceWith(expression = "pingIntervalMillis", imports = {}), level = DeprecationLevel.ERROR)
    @JvmName(name = "-deprecated_pingIntervalMillis")
    @java.lang.Deprecated
    public final int -deprecated_pingIntervalMillis() {
        return this.pingIntervalMillis;
    }
    
    @NotNull
    public Object clone() {
        return super.clone();
    }
    
    public static final /* synthetic */ SSLSocketFactory access$getSslSocketFactoryOrNull$p(final OkHttpClient $this) {
        return $this.sslSocketFactoryOrNull;
    }
    
    public static final /* synthetic */ List access$getDEFAULT_PROTOCOLS$cp() {
        return OkHttpClient.DEFAULT_PROTOCOLS;
    }
    
    public static final /* synthetic */ List access$getDEFAULT_CONNECTION_SPECS$cp() {
        return OkHttpClient.DEFAULT_CONNECTION_SPECS;
    }
    
    static {
        Companion = new Companion(null);
        DEFAULT_PROTOCOLS = Util.immutableListOf(Protocol.HTTP_2, Protocol.HTTP_1_1);
        DEFAULT_CONNECTION_SPECS = Util.immutableListOf(ConnectionSpec.MODERN_TLS, ConnectionSpec.CLEARTEXT);
    }
    
    @Metadata(mv = { 1, 8, 0 }, k = 1, xi = 48, d1 = { "\u0000\u00f8\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u000f\b\u0010\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004B\u0005¢\u0006\u0002\u0010\u0005J?\u0010\u009e\u0001\u001a\u00020\u00002*\b\u0004\u0010\u009f\u0001\u001a#\u0012\u0017\u0012\u00150¡\u0001¢\u0006\u000f\b¢\u0001\u0012\n\b£\u0001\u0012\u0005\b\b(¤\u0001\u0012\u0005\u0012\u00030¥\u00010 \u0001H\u0087\b\u00f8\u0001\u0000¢\u0006\u0003\b¦\u0001J\u0010\u0010\u009e\u0001\u001a\u00020\u00002\u0007\u0010§\u0001\u001a\u00020]J?\u0010¨\u0001\u001a\u00020\u00002*\b\u0004\u0010\u009f\u0001\u001a#\u0012\u0017\u0012\u00150¡\u0001¢\u0006\u000f\b¢\u0001\u0012\n\b£\u0001\u0012\u0005\b\b(¤\u0001\u0012\u0005\u0012\u00030¥\u00010 \u0001H\u0087\b\u00f8\u0001\u0000¢\u0006\u0003\b©\u0001J\u0010\u0010¨\u0001\u001a\u00020\u00002\u0007\u0010§\u0001\u001a\u00020]J\u000e\u0010\u0006\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u0007J\u0007\u0010ª\u0001\u001a\u00020\u0003J\u0010\u0010\f\u001a\u00020\u00002\b\u0010\f\u001a\u0004\u0018\u00010\rJ\u0012\u0010\u0012\u001a\u00020\u00002\b\u0010«\u0001\u001a\u00030¬\u0001H\u0007J\u0019\u0010\u0012\u001a\u00020\u00002\u0007\u0010\u00ad\u0001\u001a\u00020`2\b\u0010®\u0001\u001a\u00030¯\u0001J\u000e\u0010\u001e\u001a\u00020\u00002\u0006\u0010\u001e\u001a\u00020\u001fJ\u0012\u0010$\u001a\u00020\u00002\b\u0010«\u0001\u001a\u00030¬\u0001H\u0007J\u0019\u0010$\u001a\u00020\u00002\u0007\u0010\u00ad\u0001\u001a\u00020`2\b\u0010®\u0001\u001a\u00030¯\u0001J\u000e\u0010'\u001a\u00020\u00002\u0006\u0010'\u001a\u00020(J\u0014\u0010-\u001a\u00020\u00002\f\u0010-\u001a\b\u0012\u0004\u0012\u00020/0.J\u000e\u00104\u001a\u00020\u00002\u0006\u00104\u001a\u000205J\u000e\u0010:\u001a\u00020\u00002\u0006\u0010:\u001a\u00020;J\u000e\u0010@\u001a\u00020\u00002\u0006\u0010@\u001a\u00020AJ\u0011\u0010°\u0001\u001a\u00020\u00002\b\u0010°\u0001\u001a\u00030±\u0001J\u000e\u0010F\u001a\u00020\u00002\u0006\u0010F\u001a\u00020GJ\u000e\u0010L\u001a\u00020\u00002\u0006\u0010L\u001a\u00020MJ\u000f\u0010R\u001a\u00020\u00002\u0007\u0010²\u0001\u001a\u00020MJ\u000e\u0010U\u001a\u00020\u00002\u0006\u0010U\u001a\u00020VJ\f\u0010[\u001a\b\u0012\u0004\u0012\u00020]0\\J\u000f\u0010_\u001a\u00020\u00002\u0007\u0010³\u0001\u001a\u00020`J\f\u0010e\u001a\b\u0012\u0004\u0012\u00020]0\\J\u0012\u0010g\u001a\u00020\u00002\b\u0010«\u0001\u001a\u00030¬\u0001H\u0007J\u0019\u0010g\u001a\u00020\u00002\u0007\u0010´\u0001\u001a\u00020`2\b\u0010®\u0001\u001a\u00030¯\u0001J\u0014\u0010j\u001a\u00020\u00002\f\u0010j\u001a\b\u0012\u0004\u0012\u00020k0.J\u0010\u0010n\u001a\u00020\u00002\b\u0010n\u001a\u0004\u0018\u00010oJ\u000e\u0010t\u001a\u00020\u00002\u0006\u0010t\u001a\u00020\u0007J\u000e\u0010w\u001a\u00020\u00002\u0006\u0010w\u001a\u00020xJ\u0012\u0010}\u001a\u00020\u00002\b\u0010«\u0001\u001a\u00030¬\u0001H\u0007J\u0019\u0010}\u001a\u00020\u00002\u0007\u0010\u00ad\u0001\u001a\u00020`2\b\u0010®\u0001\u001a\u00030¯\u0001J\u0010\u0010\u0080\u0001\u001a\u00020\u00002\u0007\u0010\u0080\u0001\u001a\u00020MJ\u0011\u0010\u0089\u0001\u001a\u00020\u00002\b\u0010\u0089\u0001\u001a\u00030\u008a\u0001J\u0013\u0010µ\u0001\u001a\u00020\u00002\b\u0010µ\u0001\u001a\u00030\u0090\u0001H\u0007J\u001b\u0010µ\u0001\u001a\u00020\u00002\b\u0010µ\u0001\u001a\u00030\u0090\u00012\b\u0010¶\u0001\u001a\u00030\u0099\u0001J\u0013\u0010\u0095\u0001\u001a\u00020\u00002\b\u0010«\u0001\u001a\u00030¬\u0001H\u0007J\u001a\u0010\u0095\u0001\u001a\u00020\u00002\u0007\u0010\u00ad\u0001\u001a\u00020`2\b\u0010®\u0001\u001a\u00030¯\u0001R\u001a\u0010\u0006\u001a\u00020\u0007X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001c\u0010\f\u001a\u0004\u0018\u00010\rX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0012\u001a\u00020\u0013X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001c\u0010\u0018\u001a\u0004\u0018\u00010\u0019X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\u001a\u0010\u001e\u001a\u00020\u001fX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\u001a\u0010$\u001a\u00020\u0013X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010\u0015\"\u0004\b&\u0010\u0017R\u001a\u0010'\u001a\u00020(X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,R \u0010-\u001a\b\u0012\u0004\u0012\u00020/0.X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b0\u00101\"\u0004\b2\u00103R\u001a\u00104\u001a\u000205X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b6\u00107\"\u0004\b8\u00109R\u001a\u0010:\u001a\u00020;X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b<\u0010=\"\u0004\b>\u0010?R\u001a\u0010@\u001a\u00020AX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bB\u0010C\"\u0004\bD\u0010ER\u001a\u0010F\u001a\u00020GX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bH\u0010I\"\u0004\bJ\u0010KR\u001a\u0010L\u001a\u00020MX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bN\u0010O\"\u0004\bP\u0010QR\u001a\u0010R\u001a\u00020MX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bS\u0010O\"\u0004\bT\u0010QR\u001a\u0010U\u001a\u00020VX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bW\u0010X\"\u0004\bY\u0010ZR\u001a\u0010[\u001a\b\u0012\u0004\u0012\u00020]0\\X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b^\u00101R\u001a\u0010_\u001a\u00020`X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\ba\u0010b\"\u0004\bc\u0010dR\u001a\u0010e\u001a\b\u0012\u0004\u0012\u00020]0\\X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\bf\u00101R\u001a\u0010g\u001a\u00020\u0013X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bh\u0010\u0015\"\u0004\bi\u0010\u0017R \u0010j\u001a\b\u0012\u0004\u0012\u00020k0.X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bl\u00101\"\u0004\bm\u00103R\u001c\u0010n\u001a\u0004\u0018\u00010oX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bp\u0010q\"\u0004\br\u0010sR\u001a\u0010t\u001a\u00020\u0007X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bu\u0010\t\"\u0004\bv\u0010\u000bR\u001c\u0010w\u001a\u0004\u0018\u00010xX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\by\u0010z\"\u0004\b{\u0010|R\u001a\u0010}\u001a\u00020\u0013X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b~\u0010\u0015\"\u0004\b\u007f\u0010\u0017R\u001d\u0010\u0080\u0001\u001a\u00020MX\u0080\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0081\u0001\u0010O\"\u0005\b\u0082\u0001\u0010QR\"\u0010\u0083\u0001\u001a\u0005\u0018\u00010\u0084\u0001X\u0080\u000e¢\u0006\u0012\n\u0000\u001a\u0006\b\u0085\u0001\u0010\u0086\u0001\"\u0006\b\u0087\u0001\u0010\u0088\u0001R \u0010\u0089\u0001\u001a\u00030\u008a\u0001X\u0080\u000e¢\u0006\u0012\n\u0000\u001a\u0006\b\u008b\u0001\u0010\u008c\u0001\"\u0006\b\u008d\u0001\u0010\u008e\u0001R\"\u0010\u008f\u0001\u001a\u0005\u0018\u00010\u0090\u0001X\u0080\u000e¢\u0006\u0012\n\u0000\u001a\u0006\b\u0091\u0001\u0010\u0092\u0001\"\u0006\b\u0093\u0001\u0010\u0094\u0001R\u001d\u0010\u0095\u0001\u001a\u00020\u0013X\u0080\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0096\u0001\u0010\u0015\"\u0005\b\u0097\u0001\u0010\u0017R\"\u0010\u0098\u0001\u001a\u0005\u0018\u00010\u0099\u0001X\u0080\u000e¢\u0006\u0012\n\u0000\u001a\u0006\b\u009a\u0001\u0010\u009b\u0001\"\u0006\b\u009c\u0001\u0010\u009d\u0001\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006·\u0001" }, d2 = { "Lru/elementcraft/commons/__libraries__/okhttp3/OkHttpClient$Builder;", "", "okHttpClient", "Lru/elementcraft/commons/__libraries__/okhttp3/OkHttpClient;", "(Lokhttp3/OkHttpClient;)V", "()V", "authenticator", "Lru/elementcraft/commons/__libraries__/okhttp3/Authenticator;", "getAuthenticator$okhttp", "()Lokhttp3/Authenticator;", "setAuthenticator$okhttp", "(Lokhttp3/Authenticator;)V", "cache", "Lru/elementcraft/commons/__libraries__/okhttp3/Cache;", "getCache$okhttp", "()Lokhttp3/Cache;", "setCache$okhttp", "(Lokhttp3/Cache;)V", "callTimeout", "", "getCallTimeout$okhttp", "()I", "setCallTimeout$okhttp", "(I)V", "certificateChainCleaner", "Lru/elementcraft/commons/__libraries__/okhttp3/internal/tls/CertificateChainCleaner;", "getCertificateChainCleaner$okhttp", "()Lokhttp3/internal/tls/CertificateChainCleaner;", "setCertificateChainCleaner$okhttp", "(Lokhttp3/internal/tls/CertificateChainCleaner;)V", "certificatePinner", "Lru/elementcraft/commons/__libraries__/okhttp3/CertificatePinner;", "getCertificatePinner$okhttp", "()Lokhttp3/CertificatePinner;", "setCertificatePinner$okhttp", "(Lokhttp3/CertificatePinner;)V", "connectTimeout", "getConnectTimeout$okhttp", "setConnectTimeout$okhttp", "connectionPool", "Lru/elementcraft/commons/__libraries__/okhttp3/ConnectionPool;", "getConnectionPool$okhttp", "()Lokhttp3/ConnectionPool;", "setConnectionPool$okhttp", "(Lokhttp3/ConnectionPool;)V", "connectionSpecs", "", "Lru/elementcraft/commons/__libraries__/okhttp3/ConnectionSpec;", "getConnectionSpecs$okhttp", "()Ljava/util/List;", "setConnectionSpecs$okhttp", "(Ljava/util/List;)V", "cookieJar", "Lru/elementcraft/commons/__libraries__/okhttp3/CookieJar;", "getCookieJar$okhttp", "()Lokhttp3/CookieJar;", "setCookieJar$okhttp", "(Lokhttp3/CookieJar;)V", "dispatcher", "Lru/elementcraft/commons/__libraries__/okhttp3/Dispatcher;", "getDispatcher$okhttp", "()Lokhttp3/Dispatcher;", "setDispatcher$okhttp", "(Lokhttp3/Dispatcher;)V", "dns", "Lru/elementcraft/commons/__libraries__/okhttp3/Dns;", "getDns$okhttp", "()Lokhttp3/Dns;", "setDns$okhttp", "(Lokhttp3/Dns;)V", "eventListenerFactory", "Lru/elementcraft/commons/__libraries__/okhttp3/EventListener$Factory;", "getEventListenerFactory$okhttp", "()Lokhttp3/EventListener$Factory;", "setEventListenerFactory$okhttp", "(Lokhttp3/EventListener$Factory;)V", "followRedirects", "", "getFollowRedirects$okhttp", "()Z", "setFollowRedirects$okhttp", "(Z)V", "followSslRedirects", "getFollowSslRedirects$okhttp", "setFollowSslRedirects$okhttp", "hostnameVerifier", "Ljavax/net/ssl/HostnameVerifier;", "getHostnameVerifier$okhttp", "()Ljavax/net/ssl/HostnameVerifier;", "setHostnameVerifier$okhttp", "(Ljavax/net/ssl/HostnameVerifier;)V", "interceptors", "", "Lru/elementcraft/commons/__libraries__/okhttp3/Interceptor;", "getInterceptors$okhttp", "minWebSocketMessageToCompress", "", "getMinWebSocketMessageToCompress$okhttp", "()J", "setMinWebSocketMessageToCompress$okhttp", "(J)V", "networkInterceptors", "getNetworkInterceptors$okhttp", "pingInterval", "getPingInterval$okhttp", "setPingInterval$okhttp", "protocols", "Lru/elementcraft/commons/__libraries__/okhttp3/Protocol;", "getProtocols$okhttp", "setProtocols$okhttp", "proxy", "Ljava/net/Proxy;", "getProxy$okhttp", "()Ljava/net/Proxy;", "setProxy$okhttp", "(Ljava/net/Proxy;)V", "proxyAuthenticator", "getProxyAuthenticator$okhttp", "setProxyAuthenticator$okhttp", "proxySelector", "Ljava/net/ProxySelector;", "getProxySelector$okhttp", "()Ljava/net/ProxySelector;", "setProxySelector$okhttp", "(Ljava/net/ProxySelector;)V", "readTimeout", "getReadTimeout$okhttp", "setReadTimeout$okhttp", "retryOnConnectionFailure", "getRetryOnConnectionFailure$okhttp", "setRetryOnConnectionFailure$okhttp", "routeDatabase", "Lru/elementcraft/commons/__libraries__/okhttp3/internal/connection/RouteDatabase;", "getRouteDatabase$okhttp", "()Lokhttp3/internal/connection/RouteDatabase;", "setRouteDatabase$okhttp", "(Lokhttp3/internal/connection/RouteDatabase;)V", "socketFactory", "Ljavax/net/SocketFactory;", "getSocketFactory$okhttp", "()Ljavax/net/SocketFactory;", "setSocketFactory$okhttp", "(Ljavax/net/SocketFactory;)V", "sslSocketFactoryOrNull", "Ljavax/net/ssl/SSLSocketFactory;", "getSslSocketFactoryOrNull$okhttp", "()Ljavax/net/ssl/SSLSocketFactory;", "setSslSocketFactoryOrNull$okhttp", "(Ljavax/net/ssl/SSLSocketFactory;)V", "writeTimeout", "getWriteTimeout$okhttp", "setWriteTimeout$okhttp", "x509TrustManagerOrNull", "Ljavax/net/ssl/X509TrustManager;", "getX509TrustManagerOrNull$okhttp", "()Ljavax/net/ssl/X509TrustManager;", "setX509TrustManagerOrNull$okhttp", "(Ljavax/net/ssl/X509TrustManager;)V", "addInterceptor", "block", "Lkotlin/Function1;", "Lru/elementcraft/commons/__libraries__/okhttp3/Interceptor$Chain;", "Lkotlin/ParameterName;", "name", "chain", "Lru/elementcraft/commons/__libraries__/okhttp3/Response;", "-addInterceptor", "interceptor", "addNetworkInterceptor", "-addNetworkInterceptor", "build", "duration", "Ljava/time/Duration;", "timeout", "unit", "Ljava/util/concurrent/TimeUnit;", "eventListener", "Lru/elementcraft/commons/__libraries__/okhttp3/EventListener;", "followProtocolRedirects", "bytes", "interval", "sslSocketFactory", "trustManager", "okhttp" })
    @SourceDebugExtension({ "SMAP\nOkHttpClient.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OkHttpClient.kt\nokhttp3/OkHttpClient$Builder\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1079:1\n1#2:1080\n*E\n" })
    public static final class Builder
    {
        @NotNull
        private Dispatcher dispatcher;
        @NotNull
        private ConnectionPool connectionPool;
        @NotNull
        private final List<Interceptor> interceptors;
        @NotNull
        private final List<Interceptor> networkInterceptors;
        @NotNull
        private EventListener.Factory eventListenerFactory;
        private boolean retryOnConnectionFailure;
        @NotNull
        private Authenticator authenticator;
        private boolean followRedirects;
        private boolean followSslRedirects;
        @NotNull
        private CookieJar cookieJar;
        @Nullable
        private Cache cache;
        @NotNull
        private Dns dns;
        @Nullable
        private Proxy proxy;
        @Nullable
        private ProxySelector proxySelector;
        @NotNull
        private Authenticator proxyAuthenticator;
        @NotNull
        private SocketFactory socketFactory;
        @Nullable
        private SSLSocketFactory sslSocketFactoryOrNull;
        @Nullable
        private X509TrustManager x509TrustManagerOrNull;
        @NotNull
        private List<ConnectionSpec> connectionSpecs;
        @NotNull
        private List<? extends Protocol> protocols;
        @NotNull
        private HostnameVerifier hostnameVerifier;
        @NotNull
        private CertificatePinner certificatePinner;
        @Nullable
        private CertificateChainCleaner certificateChainCleaner;
        private int callTimeout;
        private int connectTimeout;
        private int readTimeout;
        private int writeTimeout;
        private int pingInterval;
        private long minWebSocketMessageToCompress;
        @Nullable
        private RouteDatabase routeDatabase;
        
        public Builder() {
            this.dispatcher = new Dispatcher();
            this.connectionPool = new ConnectionPool();
            this.interceptors = new ArrayList<Interceptor>();
            this.networkInterceptors = new ArrayList<Interceptor>();
            this.eventListenerFactory = Util.asFactory(EventListener.NONE);
            this.retryOnConnectionFailure = true;
            this.authenticator = Authenticator.NONE;
            this.followRedirects = true;
            this.followSslRedirects = true;
            this.cookieJar = CookieJar.NO_COOKIES;
            this.dns = Dns.SYSTEM;
            this.proxyAuthenticator = Authenticator.NONE;
            final SocketFactory default1 = SocketFactory.getDefault();
            Intrinsics.checkNotNullExpressionValue(default1, "getDefault()");
            this.socketFactory = default1;
            this.connectionSpecs = OkHttpClient.Companion.getDEFAULT_CONNECTION_SPECS$okhttp();
            this.protocols = OkHttpClient.Companion.getDEFAULT_PROTOCOLS$okhttp();
            this.hostnameVerifier = OkHostnameVerifier.INSTANCE;
            this.certificatePinner = CertificatePinner.DEFAULT;
            this.connectTimeout = 10000;
            this.readTimeout = 10000;
            this.writeTimeout = 10000;
            this.minWebSocketMessageToCompress = 1024L;
        }
        
        @NotNull
        public final Dispatcher getDispatcher$okhttp() {
            return this.dispatcher;
        }
        
        public final void setDispatcher$okhttp(@NotNull final Dispatcher <set-?>) {
            Intrinsics.checkNotNullParameter(<set-?>, "<set-?>");
            this.dispatcher = <set-?>;
        }
        
        @NotNull
        public final ConnectionPool getConnectionPool$okhttp() {
            return this.connectionPool;
        }
        
        public final void setConnectionPool$okhttp(@NotNull final ConnectionPool <set-?>) {
            Intrinsics.checkNotNullParameter(<set-?>, "<set-?>");
            this.connectionPool = <set-?>;
        }
        
        @NotNull
        public final List<Interceptor> getInterceptors$okhttp() {
            return this.interceptors;
        }
        
        @NotNull
        public final List<Interceptor> getNetworkInterceptors$okhttp() {
            return this.networkInterceptors;
        }
        
        @NotNull
        public final EventListener.Factory getEventListenerFactory$okhttp() {
            return this.eventListenerFactory;
        }
        
        public final void setEventListenerFactory$okhttp(@NotNull final EventListener.Factory <set-?>) {
            Intrinsics.checkNotNullParameter(<set-?>, "<set-?>");
            this.eventListenerFactory = <set-?>;
        }
        
        public final boolean getRetryOnConnectionFailure$okhttp() {
            return this.retryOnConnectionFailure;
        }
        
        public final void setRetryOnConnectionFailure$okhttp(final boolean <set-?>) {
            this.retryOnConnectionFailure = <set-?>;
        }
        
        @NotNull
        public final Authenticator getAuthenticator$okhttp() {
            return this.authenticator;
        }
        
        public final void setAuthenticator$okhttp(@NotNull final Authenticator <set-?>) {
            Intrinsics.checkNotNullParameter(<set-?>, "<set-?>");
            this.authenticator = <set-?>;
        }
        
        public final boolean getFollowRedirects$okhttp() {
            return this.followRedirects;
        }
        
        public final void setFollowRedirects$okhttp(final boolean <set-?>) {
            this.followRedirects = <set-?>;
        }
        
        public final boolean getFollowSslRedirects$okhttp() {
            return this.followSslRedirects;
        }
        
        public final void setFollowSslRedirects$okhttp(final boolean <set-?>) {
            this.followSslRedirects = <set-?>;
        }
        
        @NotNull
        public final CookieJar getCookieJar$okhttp() {
            return this.cookieJar;
        }
        
        public final void setCookieJar$okhttp(@NotNull final CookieJar <set-?>) {
            Intrinsics.checkNotNullParameter(<set-?>, "<set-?>");
            this.cookieJar = <set-?>;
        }
        
        @Nullable
        public final Cache getCache$okhttp() {
            return this.cache;
        }
        
        public final void setCache$okhttp(@Nullable final Cache <set-?>) {
            this.cache = <set-?>;
        }
        
        @NotNull
        public final Dns getDns$okhttp() {
            return this.dns;
        }
        
        public final void setDns$okhttp(@NotNull final Dns <set-?>) {
            Intrinsics.checkNotNullParameter(<set-?>, "<set-?>");
            this.dns = <set-?>;
        }
        
        @Nullable
        public final Proxy getProxy$okhttp() {
            return this.proxy;
        }
        
        public final void setProxy$okhttp(@Nullable final Proxy <set-?>) {
            this.proxy = <set-?>;
        }
        
        @Nullable
        public final ProxySelector getProxySelector$okhttp() {
            return this.proxySelector;
        }
        
        public final void setProxySelector$okhttp(@Nullable final ProxySelector <set-?>) {
            this.proxySelector = <set-?>;
        }
        
        @NotNull
        public final Authenticator getProxyAuthenticator$okhttp() {
            return this.proxyAuthenticator;
        }
        
        public final void setProxyAuthenticator$okhttp(@NotNull final Authenticator <set-?>) {
            Intrinsics.checkNotNullParameter(<set-?>, "<set-?>");
            this.proxyAuthenticator = <set-?>;
        }
        
        @NotNull
        public final SocketFactory getSocketFactory$okhttp() {
            return this.socketFactory;
        }
        
        public final void setSocketFactory$okhttp(@NotNull final SocketFactory <set-?>) {
            Intrinsics.checkNotNullParameter(<set-?>, "<set-?>");
            this.socketFactory = <set-?>;
        }
        
        @Nullable
        public final SSLSocketFactory getSslSocketFactoryOrNull$okhttp() {
            return this.sslSocketFactoryOrNull;
        }
        
        public final void setSslSocketFactoryOrNull$okhttp(@Nullable final SSLSocketFactory <set-?>) {
            this.sslSocketFactoryOrNull = <set-?>;
        }
        
        @Nullable
        public final X509TrustManager getX509TrustManagerOrNull$okhttp() {
            return this.x509TrustManagerOrNull;
        }
        
        public final void setX509TrustManagerOrNull$okhttp(@Nullable final X509TrustManager <set-?>) {
            this.x509TrustManagerOrNull = <set-?>;
        }
        
        @NotNull
        public final List<ConnectionSpec> getConnectionSpecs$okhttp() {
            return this.connectionSpecs;
        }
        
        public final void setConnectionSpecs$okhttp(@NotNull final List<ConnectionSpec> <set-?>) {
            Intrinsics.checkNotNullParameter(<set-?>, "<set-?>");
            this.connectionSpecs = <set-?>;
        }
        
        @NotNull
        public final List<Protocol> getProtocols$okhttp() {
            return (List<Protocol>)this.protocols;
        }
        
        public final void setProtocols$okhttp(@NotNull final List<? extends Protocol> <set-?>) {
            Intrinsics.checkNotNullParameter(<set-?>, "<set-?>");
            this.protocols = <set-?>;
        }
        
        @NotNull
        public final HostnameVerifier getHostnameVerifier$okhttp() {
            return this.hostnameVerifier;
        }
        
        public final void setHostnameVerifier$okhttp(@NotNull final HostnameVerifier <set-?>) {
            Intrinsics.checkNotNullParameter(<set-?>, "<set-?>");
            this.hostnameVerifier = <set-?>;
        }
        
        @NotNull
        public final CertificatePinner getCertificatePinner$okhttp() {
            return this.certificatePinner;
        }
        
        public final void setCertificatePinner$okhttp(@NotNull final CertificatePinner <set-?>) {
            Intrinsics.checkNotNullParameter(<set-?>, "<set-?>");
            this.certificatePinner = <set-?>;
        }
        
        @Nullable
        public final CertificateChainCleaner getCertificateChainCleaner$okhttp() {
            return this.certificateChainCleaner;
        }
        
        public final void setCertificateChainCleaner$okhttp(@Nullable final CertificateChainCleaner <set-?>) {
            this.certificateChainCleaner = <set-?>;
        }
        
        public final int getCallTimeout$okhttp() {
            return this.callTimeout;
        }
        
        public final void setCallTimeout$okhttp(final int <set-?>) {
            this.callTimeout = <set-?>;
        }
        
        public final int getConnectTimeout$okhttp() {
            return this.connectTimeout;
        }
        
        public final void setConnectTimeout$okhttp(final int <set-?>) {
            this.connectTimeout = <set-?>;
        }
        
        public final int getReadTimeout$okhttp() {
            return this.readTimeout;
        }
        
        public final void setReadTimeout$okhttp(final int <set-?>) {
            this.readTimeout = <set-?>;
        }
        
        public final int getWriteTimeout$okhttp() {
            return this.writeTimeout;
        }
        
        public final void setWriteTimeout$okhttp(final int <set-?>) {
            this.writeTimeout = <set-?>;
        }
        
        public final int getPingInterval$okhttp() {
            return this.pingInterval;
        }
        
        public final void setPingInterval$okhttp(final int <set-?>) {
            this.pingInterval = <set-?>;
        }
        
        public final long getMinWebSocketMessageToCompress$okhttp() {
            return this.minWebSocketMessageToCompress;
        }
        
        public final void setMinWebSocketMessageToCompress$okhttp(final long <set-?>) {
            this.minWebSocketMessageToCompress = <set-?>;
        }
        
        @Nullable
        public final RouteDatabase getRouteDatabase$okhttp() {
            return this.routeDatabase;
        }
        
        public final void setRouteDatabase$okhttp(@Nullable final RouteDatabase <set-?>) {
            this.routeDatabase = <set-?>;
        }
        
        public Builder(@NotNull final OkHttpClient okHttpClient) {
            Intrinsics.checkNotNullParameter(okHttpClient, "okHttpClient");
            this();
            this.dispatcher = okHttpClient.dispatcher();
            this.connectionPool = okHttpClient.connectionPool();
            CollectionsKt__MutableCollectionsKt.addAll((Collection<? super Object>)this.interceptors, (Iterable<?>)okHttpClient.interceptors());
            CollectionsKt__MutableCollectionsKt.addAll((Collection<? super Object>)this.networkInterceptors, (Iterable<?>)okHttpClient.networkInterceptors());
            this.eventListenerFactory = okHttpClient.eventListenerFactory();
            this.retryOnConnectionFailure = okHttpClient.retryOnConnectionFailure();
            this.authenticator = okHttpClient.authenticator();
            this.followRedirects = okHttpClient.followRedirects();
            this.followSslRedirects = okHttpClient.followSslRedirects();
            this.cookieJar = okHttpClient.cookieJar();
            this.cache = okHttpClient.cache();
            this.dns = okHttpClient.dns();
            this.proxy = okHttpClient.proxy();
            this.proxySelector = okHttpClient.proxySelector();
            this.proxyAuthenticator = okHttpClient.proxyAuthenticator();
            this.socketFactory = okHttpClient.socketFactory();
            this.sslSocketFactoryOrNull = OkHttpClient.access$getSslSocketFactoryOrNull$p(okHttpClient);
            this.x509TrustManagerOrNull = okHttpClient.x509TrustManager();
            this.connectionSpecs = okHttpClient.connectionSpecs();
            this.protocols = okHttpClient.protocols();
            this.hostnameVerifier = okHttpClient.hostnameVerifier();
            this.certificatePinner = okHttpClient.certificatePinner();
            this.certificateChainCleaner = okHttpClient.certificateChainCleaner();
            this.callTimeout = okHttpClient.callTimeoutMillis();
            this.connectTimeout = okHttpClient.connectTimeoutMillis();
            this.readTimeout = okHttpClient.readTimeoutMillis();
            this.writeTimeout = okHttpClient.writeTimeoutMillis();
            this.pingInterval = okHttpClient.pingIntervalMillis();
            this.minWebSocketMessageToCompress = okHttpClient.minWebSocketMessageToCompress();
            this.routeDatabase = okHttpClient.getRouteDatabase();
        }
        
        @NotNull
        public final Builder dispatcher(@NotNull final Dispatcher dispatcher) {
            Intrinsics.checkNotNullParameter(dispatcher, "dispatcher");
            final Builder $this$dispatcher_u24lambda_u240 = this;
            final int n = 0;
            $this$dispatcher_u24lambda_u240.dispatcher = dispatcher;
            return this;
        }
        
        @NotNull
        public final Builder connectionPool(@NotNull final ConnectionPool connectionPool) {
            Intrinsics.checkNotNullParameter(connectionPool, "connectionPool");
            final Builder $this$connectionPool_u24lambda_u241 = this;
            final int n = 0;
            $this$connectionPool_u24lambda_u241.connectionPool = connectionPool;
            return this;
        }
        
        @NotNull
        public final List<Interceptor> interceptors() {
            return this.interceptors;
        }
        
        @NotNull
        public final Builder addInterceptor(@NotNull final Interceptor interceptor) {
            Intrinsics.checkNotNullParameter(interceptor, "interceptor");
            final Builder $this$addInterceptor_u24lambda_u242 = this;
            final int n = 0;
            $this$addInterceptor_u24lambda_u242.interceptors.add(interceptor);
            return this;
        }
        
        @JvmName(name = "-addInterceptor")
        @NotNull
        public final Builder -addInterceptor(@NotNull final Function1<? super Interceptor.Chain, Response> block) {
            Intrinsics.checkNotNullParameter(block, "block");
            final int n = 0;
            return this.addInterceptor((Interceptor)new OkHttpClient$Builder$addInterceptor.OkHttpClient$Builder$addInterceptor$2((Function1)block));
        }
        
        @NotNull
        public final List<Interceptor> networkInterceptors() {
            return this.networkInterceptors;
        }
        
        @NotNull
        public final Builder addNetworkInterceptor(@NotNull final Interceptor interceptor) {
            Intrinsics.checkNotNullParameter(interceptor, "interceptor");
            final Builder $this$addNetworkInterceptor_u24lambda_u243 = this;
            final int n = 0;
            $this$addNetworkInterceptor_u24lambda_u243.networkInterceptors.add(interceptor);
            return this;
        }
        
        @JvmName(name = "-addNetworkInterceptor")
        @NotNull
        public final Builder -addNetworkInterceptor(@NotNull final Function1<? super Interceptor.Chain, Response> block) {
            Intrinsics.checkNotNullParameter(block, "block");
            final int n = 0;
            return this.addNetworkInterceptor((Interceptor)new OkHttpClient$Builder$addNetworkInterceptor.OkHttpClient$Builder$addNetworkInterceptor$2((Function1)block));
        }
        
        @NotNull
        public final Builder eventListener(@NotNull final EventListener eventListener) {
            Intrinsics.checkNotNullParameter(eventListener, "eventListener");
            final Builder $this$eventListener_u24lambda_u244 = this;
            final int n = 0;
            $this$eventListener_u24lambda_u244.eventListenerFactory = Util.asFactory(eventListener);
            return this;
        }
        
        @NotNull
        public final Builder eventListenerFactory(@NotNull final EventListener.Factory eventListenerFactory) {
            Intrinsics.checkNotNullParameter(eventListenerFactory, "eventListenerFactory");
            final Builder $this$eventListenerFactory_u24lambda_u245 = this;
            final int n = 0;
            $this$eventListenerFactory_u24lambda_u245.eventListenerFactory = eventListenerFactory;
            return this;
        }
        
        @NotNull
        public final Builder retryOnConnectionFailure(final boolean retryOnConnectionFailure) {
            final Builder $this$retryOnConnectionFailure_u24lambda_u246 = this;
            final int n = 0;
            $this$retryOnConnectionFailure_u24lambda_u246.retryOnConnectionFailure = retryOnConnectionFailure;
            return this;
        }
        
        @NotNull
        public final Builder authenticator(@NotNull final Authenticator authenticator) {
            Intrinsics.checkNotNullParameter(authenticator, "authenticator");
            final Builder $this$authenticator_u24lambda_u247 = this;
            final int n = 0;
            $this$authenticator_u24lambda_u247.authenticator = authenticator;
            return this;
        }
        
        @NotNull
        public final Builder followRedirects(final boolean followRedirects) {
            final Builder $this$followRedirects_u24lambda_u248 = this;
            final int n = 0;
            $this$followRedirects_u24lambda_u248.followRedirects = followRedirects;
            return this;
        }
        
        @NotNull
        public final Builder followSslRedirects(final boolean followProtocolRedirects) {
            final Builder $this$followSslRedirects_u24lambda_u249 = this;
            final int n = 0;
            $this$followSslRedirects_u24lambda_u249.followSslRedirects = followProtocolRedirects;
            return this;
        }
        
        @NotNull
        public final Builder cookieJar(@NotNull final CookieJar cookieJar) {
            Intrinsics.checkNotNullParameter(cookieJar, "cookieJar");
            final Builder $this$cookieJar_u24lambda_u2410 = this;
            final int n = 0;
            $this$cookieJar_u24lambda_u2410.cookieJar = cookieJar;
            return this;
        }
        
        @NotNull
        public final Builder cache(@Nullable final Cache cache) {
            final Builder $this$cache_u24lambda_u2411 = this;
            final int n = 0;
            $this$cache_u24lambda_u2411.cache = cache;
            return this;
        }
        
        @NotNull
        public final Builder dns(@NotNull final Dns dns) {
            Intrinsics.checkNotNullParameter(dns, "dns");
            final Builder $this$dns_u24lambda_u2412 = this;
            final int n = 0;
            if (!Intrinsics.areEqual(dns, $this$dns_u24lambda_u2412.dns)) {
                $this$dns_u24lambda_u2412.routeDatabase = null;
            }
            $this$dns_u24lambda_u2412.dns = dns;
            return this;
        }
        
        @NotNull
        public final Builder proxy(@Nullable final Proxy proxy) {
            final Builder $this$proxy_u24lambda_u2413 = this;
            final int n = 0;
            if (!Intrinsics.areEqual(proxy, $this$proxy_u24lambda_u2413.proxy)) {
                $this$proxy_u24lambda_u2413.routeDatabase = null;
            }
            $this$proxy_u24lambda_u2413.proxy = proxy;
            return this;
        }
        
        @NotNull
        public final Builder proxySelector(@NotNull final ProxySelector proxySelector) {
            Intrinsics.checkNotNullParameter(proxySelector, "proxySelector");
            final Builder $this$proxySelector_u24lambda_u2414 = this;
            final int n = 0;
            if (!Intrinsics.areEqual(proxySelector, $this$proxySelector_u24lambda_u2414.proxySelector)) {
                $this$proxySelector_u24lambda_u2414.routeDatabase = null;
            }
            $this$proxySelector_u24lambda_u2414.proxySelector = proxySelector;
            return this;
        }
        
        @NotNull
        public final Builder proxyAuthenticator(@NotNull final Authenticator proxyAuthenticator) {
            Intrinsics.checkNotNullParameter(proxyAuthenticator, "proxyAuthenticator");
            final Builder $this$proxyAuthenticator_u24lambda_u2415 = this;
            final int n = 0;
            if (!Intrinsics.areEqual(proxyAuthenticator, $this$proxyAuthenticator_u24lambda_u2415.proxyAuthenticator)) {
                $this$proxyAuthenticator_u24lambda_u2415.routeDatabase = null;
            }
            $this$proxyAuthenticator_u24lambda_u2415.proxyAuthenticator = proxyAuthenticator;
            return this;
        }
        
        @NotNull
        public final Builder socketFactory(@NotNull final SocketFactory socketFactory) {
            Intrinsics.checkNotNullParameter(socketFactory, "socketFactory");
            final Builder $this$socketFactory_u24lambda_u2417 = this;
            final int n = 0;
            if (socketFactory instanceof SSLSocketFactory) {
                final int n2 = 0;
                throw new IllegalArgumentException("socketFactory instanceof SSLSocketFactory".toString());
            }
            if (!Intrinsics.areEqual(socketFactory, $this$socketFactory_u24lambda_u2417.socketFactory)) {
                $this$socketFactory_u24lambda_u2417.routeDatabase = null;
            }
            $this$socketFactory_u24lambda_u2417.socketFactory = socketFactory;
            return this;
        }
        
        @Deprecated(message = "Use the sslSocketFactory overload that accepts a X509TrustManager.", level = DeprecationLevel.ERROR)
        @NotNull
        @java.lang.Deprecated
        public final Builder sslSocketFactory(@NotNull final SSLSocketFactory sslSocketFactory) {
            Intrinsics.checkNotNullParameter(sslSocketFactory, "sslSocketFactory");
            final Builder $this$sslSocketFactory_u24lambda_u2418 = this;
            final int n = 0;
            if (!Intrinsics.areEqual(sslSocketFactory, $this$sslSocketFactory_u24lambda_u2418.sslSocketFactoryOrNull)) {
                $this$sslSocketFactory_u24lambda_u2418.routeDatabase = null;
            }
            $this$sslSocketFactory_u24lambda_u2418.sslSocketFactoryOrNull = sslSocketFactory;
            final Builder builder = $this$sslSocketFactory_u24lambda_u2418;
            final X509TrustManager trustManager = Platform.Companion.get().trustManager(sslSocketFactory);
            if (trustManager == null) {
                throw new IllegalStateException("Unable to extract the trust manager on " + Platform.Companion.get() + ", sslSocketFactory is " + sslSocketFactory.getClass());
            }
            builder.x509TrustManagerOrNull = trustManager;
            final Builder builder2 = $this$sslSocketFactory_u24lambda_u2418;
            final Platform value = Platform.Companion.get();
            final X509TrustManager x509TrustManagerOrNull = $this$sslSocketFactory_u24lambda_u2418.x509TrustManagerOrNull;
            Intrinsics.checkNotNull(x509TrustManagerOrNull);
            builder2.certificateChainCleaner = value.buildCertificateChainCleaner(x509TrustManagerOrNull);
            return this;
        }
        
        @NotNull
        public final Builder sslSocketFactory(@NotNull final SSLSocketFactory sslSocketFactory, @NotNull final X509TrustManager trustManager) {
            Intrinsics.checkNotNullParameter(sslSocketFactory, "sslSocketFactory");
            Intrinsics.checkNotNullParameter(trustManager, "trustManager");
            final Builder $this$sslSocketFactory_u24lambda_u2419 = this;
            final int n = 0;
            if (!Intrinsics.areEqual(sslSocketFactory, $this$sslSocketFactory_u24lambda_u2419.sslSocketFactoryOrNull) || !Intrinsics.areEqual(trustManager, $this$sslSocketFactory_u24lambda_u2419.x509TrustManagerOrNull)) {
                $this$sslSocketFactory_u24lambda_u2419.routeDatabase = null;
            }
            $this$sslSocketFactory_u24lambda_u2419.sslSocketFactoryOrNull = sslSocketFactory;
            $this$sslSocketFactory_u24lambda_u2419.certificateChainCleaner = CertificateChainCleaner.Companion.get(trustManager);
            $this$sslSocketFactory_u24lambda_u2419.x509TrustManagerOrNull = trustManager;
            return this;
        }
        
        @NotNull
        public final Builder connectionSpecs(@NotNull final List<ConnectionSpec> connectionSpecs) {
            Intrinsics.checkNotNullParameter(connectionSpecs, "connectionSpecs");
            final Builder $this$connectionSpecs_u24lambda_u2420 = this;
            final int n = 0;
            if (!Intrinsics.areEqual(connectionSpecs, $this$connectionSpecs_u24lambda_u2420.connectionSpecs)) {
                $this$connectionSpecs_u24lambda_u2420.routeDatabase = null;
            }
            $this$connectionSpecs_u24lambda_u2420.connectionSpecs = Util.toImmutableList((List<? extends ConnectionSpec>)connectionSpecs);
            return this;
        }
        
        @NotNull
        public final Builder protocols(@NotNull final List<? extends Protocol> protocols) {
            Intrinsics.checkNotNullParameter(protocols, "protocols");
            final Builder $this$protocols_u24lambda_u2425 = this;
            final int n = 0;
            final List protocolsCopy = CollectionsKt___CollectionsKt.toMutableList((Collection<?>)protocols);
            if (!protocolsCopy.contains(Protocol.H2_PRIOR_KNOWLEDGE) && !protocolsCopy.contains(Protocol.HTTP_1_1)) {
                final int n2 = 0;
                throw new IllegalArgumentException(("protocols must contain h2_prior_knowledge or http/1.1: " + protocolsCopy).toString());
            }
            if (protocolsCopy.contains(Protocol.H2_PRIOR_KNOWLEDGE) && protocolsCopy.size() > 1) {
                final int n3 = 0;
                throw new IllegalArgumentException(("protocols containing h2_prior_knowledge cannot use other protocols: " + protocolsCopy).toString());
            }
            if (protocolsCopy.contains(Protocol.HTTP_1_0)) {
                final int n4 = 0;
                throw new IllegalArgumentException(("protocols must not contain http/1.0: " + protocolsCopy).toString());
            }
            Intrinsics.checkNotNull(protocolsCopy, "null cannot be cast to non-null type kotlin.collections.List<okhttp3.Protocol?>");
            if (protocolsCopy.contains(null)) {
                final int n5 = 0;
                throw new IllegalArgumentException("protocols must not contain null".toString());
            }
            protocolsCopy.remove(Protocol.SPDY_3);
            if (!Intrinsics.areEqual(protocolsCopy, $this$protocols_u24lambda_u2425.protocols)) {
                $this$protocols_u24lambda_u2425.routeDatabase = null;
            }
            final Builder builder = $this$protocols_u24lambda_u2425;
            final List<? extends Protocol> unmodifiableList = Collections.unmodifiableList((List<? extends Protocol>)protocolsCopy);
            Intrinsics.checkNotNullExpressionValue(unmodifiableList, "unmodifiableList(protocolsCopy)");
            builder.protocols = unmodifiableList;
            return this;
        }
        
        @NotNull
        public final Builder hostnameVerifier(@NotNull final HostnameVerifier hostnameVerifier) {
            Intrinsics.checkNotNullParameter(hostnameVerifier, "hostnameVerifier");
            final Builder $this$hostnameVerifier_u24lambda_u2426 = this;
            final int n = 0;
            if (!Intrinsics.areEqual(hostnameVerifier, $this$hostnameVerifier_u24lambda_u2426.hostnameVerifier)) {
                $this$hostnameVerifier_u24lambda_u2426.routeDatabase = null;
            }
            $this$hostnameVerifier_u24lambda_u2426.hostnameVerifier = hostnameVerifier;
            return this;
        }
        
        @NotNull
        public final Builder certificatePinner(@NotNull final CertificatePinner certificatePinner) {
            Intrinsics.checkNotNullParameter(certificatePinner, "certificatePinner");
            final Builder $this$certificatePinner_u24lambda_u2427 = this;
            final int n = 0;
            if (!Intrinsics.areEqual(certificatePinner, $this$certificatePinner_u24lambda_u2427.certificatePinner)) {
                $this$certificatePinner_u24lambda_u2427.routeDatabase = null;
            }
            $this$certificatePinner_u24lambda_u2427.certificatePinner = certificatePinner;
            return this;
        }
        
        @NotNull
        public final Builder callTimeout(final long timeout, @NotNull final TimeUnit unit) {
            Intrinsics.checkNotNullParameter(unit, "unit");
            final Builder $this$callTimeout_u24lambda_u2428 = this;
            final int n = 0;
            $this$callTimeout_u24lambda_u2428.callTimeout = Util.checkDuration("timeout", timeout, unit);
            return this;
        }
        
        @IgnoreJRERequirement
        @NotNull
        public final Builder callTimeout(@NotNull final Duration duration) {
            Intrinsics.checkNotNullParameter(duration, "duration");
            final Builder $this$callTimeout_u24lambda_u2429 = this;
            final int n = 0;
            $this$callTimeout_u24lambda_u2429.callTimeout(duration.toMillis(), TimeUnit.MILLISECONDS);
            return this;
        }
        
        @NotNull
        public final Builder connectTimeout(final long timeout, @NotNull final TimeUnit unit) {
            Intrinsics.checkNotNullParameter(unit, "unit");
            final Builder $this$connectTimeout_u24lambda_u2430 = this;
            final int n = 0;
            $this$connectTimeout_u24lambda_u2430.connectTimeout = Util.checkDuration("timeout", timeout, unit);
            return this;
        }
        
        @IgnoreJRERequirement
        @NotNull
        public final Builder connectTimeout(@NotNull final Duration duration) {
            Intrinsics.checkNotNullParameter(duration, "duration");
            final Builder $this$connectTimeout_u24lambda_u2431 = this;
            final int n = 0;
            $this$connectTimeout_u24lambda_u2431.connectTimeout(duration.toMillis(), TimeUnit.MILLISECONDS);
            return this;
        }
        
        @NotNull
        public final Builder readTimeout(final long timeout, @NotNull final TimeUnit unit) {
            Intrinsics.checkNotNullParameter(unit, "unit");
            final Builder $this$readTimeout_u24lambda_u2432 = this;
            final int n = 0;
            $this$readTimeout_u24lambda_u2432.readTimeout = Util.checkDuration("timeout", timeout, unit);
            return this;
        }
        
        @IgnoreJRERequirement
        @NotNull
        public final Builder readTimeout(@NotNull final Duration duration) {
            Intrinsics.checkNotNullParameter(duration, "duration");
            final Builder $this$readTimeout_u24lambda_u2433 = this;
            final int n = 0;
            $this$readTimeout_u24lambda_u2433.readTimeout(duration.toMillis(), TimeUnit.MILLISECONDS);
            return this;
        }
        
        @NotNull
        public final Builder writeTimeout(final long timeout, @NotNull final TimeUnit unit) {
            Intrinsics.checkNotNullParameter(unit, "unit");
            final Builder $this$writeTimeout_u24lambda_u2434 = this;
            final int n = 0;
            $this$writeTimeout_u24lambda_u2434.writeTimeout = Util.checkDuration("timeout", timeout, unit);
            return this;
        }
        
        @IgnoreJRERequirement
        @NotNull
        public final Builder writeTimeout(@NotNull final Duration duration) {
            Intrinsics.checkNotNullParameter(duration, "duration");
            final Builder $this$writeTimeout_u24lambda_u2435 = this;
            final int n = 0;
            $this$writeTimeout_u24lambda_u2435.writeTimeout(duration.toMillis(), TimeUnit.MILLISECONDS);
            return this;
        }
        
        @NotNull
        public final Builder pingInterval(final long interval, @NotNull final TimeUnit unit) {
            Intrinsics.checkNotNullParameter(unit, "unit");
            final Builder $this$pingInterval_u24lambda_u2436 = this;
            final int n = 0;
            $this$pingInterval_u24lambda_u2436.pingInterval = Util.checkDuration("interval", interval, unit);
            return this;
        }
        
        @IgnoreJRERequirement
        @NotNull
        public final Builder pingInterval(@NotNull final Duration duration) {
            Intrinsics.checkNotNullParameter(duration, "duration");
            final Builder $this$pingInterval_u24lambda_u2437 = this;
            final int n = 0;
            $this$pingInterval_u24lambda_u2437.pingInterval(duration.toMillis(), TimeUnit.MILLISECONDS);
            return this;
        }
        
        @NotNull
        public final Builder minWebSocketMessageToCompress(final long bytes) {
            final Builder $this$minWebSocketMessageToCompress_u24lambda_u2439 = this;
            final int n = 0;
            if (bytes < 0L) {
                final int n2 = 0;
                throw new IllegalArgumentException(("minWebSocketMessageToCompress must be positive: " + bytes).toString());
            }
            $this$minWebSocketMessageToCompress_u24lambda_u2439.minWebSocketMessageToCompress = bytes;
            return this;
        }
        
        @NotNull
        public final OkHttpClient build() {
            return new OkHttpClient(this);
        }
    }
    
    @Metadata(mv = { 1, 8, 0 }, k = 1, xi = 48, d1 = { "\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u001a\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\t0\u0004X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u0007¨\u0006\u000b" }, d2 = { "Lru/elementcraft/commons/__libraries__/okhttp3/OkHttpClient$Companion;", "", "()V", "DEFAULT_CONNECTION_SPECS", "", "Lru/elementcraft/commons/__libraries__/okhttp3/ConnectionSpec;", "getDEFAULT_CONNECTION_SPECS$okhttp", "()Ljava/util/List;", "DEFAULT_PROTOCOLS", "Lru/elementcraft/commons/__libraries__/okhttp3/Protocol;", "getDEFAULT_PROTOCOLS$okhttp", "okhttp" })
    public static final class Companion
    {
        private Companion() {
        }
        
        @NotNull
        public final List<Protocol> getDEFAULT_PROTOCOLS$okhttp() {
            return OkHttpClient.access$getDEFAULT_PROTOCOLS$cp();
        }
        
        @NotNull
        public final List<ConnectionSpec> getDEFAULT_CONNECTION_SPECS$okhttp() {
            return OkHttpClient.access$getDEFAULT_CONNECTION_SPECS$cp();
        }
    }
}
