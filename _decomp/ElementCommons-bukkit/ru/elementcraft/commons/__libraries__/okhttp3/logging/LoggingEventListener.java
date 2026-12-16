// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.okhttp3.logging;

import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import java.util.concurrent.TimeUnit;
import ru.elementcraft.commons.__libraries__.okhttp3.Response;
import ru.elementcraft.commons.__libraries__.okhttp3.Request;
import ru.elementcraft.commons.__libraries__.okhttp3.Connection;
import java.io.IOException;
import ru.elementcraft.commons.__libraries__.okhttp3.Protocol;
import org.jetbrains.annotations.Nullable;
import ru.elementcraft.commons.__libraries__.okhttp3.Handshake;
import java.net.InetSocketAddress;
import java.net.InetAddress;
import java.net.Proxy;
import java.util.List;
import ru.elementcraft.commons.__libraries__.okhttp3.HttpUrl;
import kotlin.jvm.internal.Intrinsics;
import ru.elementcraft.commons.__libraries__.okhttp3.Call;
import org.jetbrains.annotations.NotNull;
import kotlin.Metadata;
import ru.elementcraft.commons.__libraries__.okhttp3.EventListener;

@Metadata(mv = { 1, 8, 0 }, k = 1, xi = 48, d1 = { "\u0000z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001:\u0001CB\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0018\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0016J\u0018\u0010\r\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\fH\u0016J\u0010\u0010\u000f\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0016J\u0010\u0010\u0010\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0016J\u0018\u0010\u0011\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u0013H\u0016J\u0010\u0010\u0014\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0016J\u0010\u0010\u0015\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0016J*\u0010\u0016\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cH\u0016J2\u0010\u001d\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001c2\u0006\u0010\u0012\u001a\u00020\u0013H\u0016J \u0010\u001e\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001aH\u0016J\u0018\u0010\u001f\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010 \u001a\u00020!H\u0016J\u0018\u0010\"\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010 \u001a\u00020!H\u0016J&\u0010#\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010$\u001a\u00020%2\f\u0010&\u001a\b\u0012\u0004\u0012\u00020(0'H\u0016J\u0018\u0010)\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010$\u001a\u00020%H\u0016J\u0010\u0010*\u001a\u00020\b2\u0006\u0010+\u001a\u00020%H\u0002J&\u0010,\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010-\u001a\u00020.2\f\u0010/\u001a\b\u0012\u0004\u0012\u00020\u001a0'H\u0016J\u0018\u00100\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010-\u001a\u00020.H\u0016J\u0018\u00101\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u00102\u001a\u00020\u0006H\u0016J\u0010\u00103\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0016J\u0018\u00104\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u0013H\u0016J\u0018\u00105\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u00106\u001a\u000207H\u0016J\u0010\u00108\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0016J\u0018\u00109\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u00102\u001a\u00020\u0006H\u0016J\u0010\u0010:\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0016J\u0018\u0010;\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u0013H\u0016J\u0018\u0010<\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\fH\u0016J\u0010\u0010=\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0016J\u0018\u0010>\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\fH\u0016J\u001a\u0010?\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\b\u0010@\u001a\u0004\u0018\u00010AH\u0016J\u0010\u0010B\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006D" }, d2 = { "Lru/elementcraft/commons/__libraries__/okhttp3/logging/LoggingEventListener;", "Lru/elementcraft/commons/__libraries__/okhttp3/EventListener;", "logger", "Lru/elementcraft/commons/__libraries__/okhttp3/logging/HttpLoggingInterceptor$Logger;", "(Lokhttp3/logging/HttpLoggingInterceptor$Logger;)V", "startNs", "", "cacheConditionalHit", "", "call", "Lru/elementcraft/commons/__libraries__/okhttp3/Call;", "cachedResponse", "Lru/elementcraft/commons/__libraries__/okhttp3/Response;", "cacheHit", "response", "cacheMiss", "callEnd", "callFailed", "ioe", "Ljava/io/IOException;", "callStart", "canceled", "connectEnd", "inetSocketAddress", "Ljava/net/InetSocketAddress;", "proxy", "Ljava/net/Proxy;", "protocol", "Lru/elementcraft/commons/__libraries__/okhttp3/Protocol;", "connectFailed", "connectStart", "connectionAcquired", "connection", "Lru/elementcraft/commons/__libraries__/okhttp3/Connection;", "connectionReleased", "dnsEnd", "domainName", "", "inetAddressList", "", "Ljava/net/InetAddress;", "dnsStart", "logWithTime", "message", "proxySelectEnd", "url", "Lru/elementcraft/commons/__libraries__/okhttp3/HttpUrl;", "proxies", "proxySelectStart", "requestBodyEnd", "byteCount", "requestBodyStart", "requestFailed", "requestHeadersEnd", "request", "Lru/elementcraft/commons/__libraries__/okhttp3/Request;", "requestHeadersStart", "responseBodyEnd", "responseBodyStart", "responseFailed", "responseHeadersEnd", "responseHeadersStart", "satisfactionFailure", "secureConnectEnd", "handshake", "Lru/elementcraft/commons/__libraries__/okhttp3/Handshake;", "secureConnectStart", "Factory", "okhttp-logging-interceptor" })
public final class LoggingEventListener extends EventListener
{
    @NotNull
    private final HttpLoggingInterceptor.Logger logger;
    private long startNs;
    
    private LoggingEventListener(final HttpLoggingInterceptor.Logger logger) {
        this.logger = logger;
    }
    
    @Override
    public void callStart(@NotNull final Call call) {
        Intrinsics.checkNotNullParameter(call, "call");
        this.startNs = System.nanoTime();
        this.logWithTime("callStart: " + call.request());
    }
    
    @Override
    public void proxySelectStart(@NotNull final Call call, @NotNull final HttpUrl url) {
        Intrinsics.checkNotNullParameter(call, "call");
        Intrinsics.checkNotNullParameter(url, "url");
        this.logWithTime("proxySelectStart: " + url);
    }
    
    @Override
    public void proxySelectEnd(@NotNull final Call call, @NotNull final HttpUrl url, @NotNull final List<? extends Proxy> proxies) {
        Intrinsics.checkNotNullParameter(call, "call");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(proxies, "proxies");
        this.logWithTime("proxySelectEnd: " + proxies);
    }
    
    @Override
    public void dnsStart(@NotNull final Call call, @NotNull final String domainName) {
        Intrinsics.checkNotNullParameter(call, "call");
        Intrinsics.checkNotNullParameter(domainName, "domainName");
        this.logWithTime("dnsStart: " + domainName);
    }
    
    @Override
    public void dnsEnd(@NotNull final Call call, @NotNull final String domainName, @NotNull final List<? extends InetAddress> inetAddressList) {
        Intrinsics.checkNotNullParameter(call, "call");
        Intrinsics.checkNotNullParameter(domainName, "domainName");
        Intrinsics.checkNotNullParameter(inetAddressList, "inetAddressList");
        this.logWithTime("dnsEnd: " + inetAddressList);
    }
    
    @Override
    public void connectStart(@NotNull final Call call, @NotNull final InetSocketAddress inetSocketAddress, @NotNull final Proxy proxy) {
        Intrinsics.checkNotNullParameter(call, "call");
        Intrinsics.checkNotNullParameter(inetSocketAddress, "inetSocketAddress");
        Intrinsics.checkNotNullParameter(proxy, "proxy");
        this.logWithTime("connectStart: " + inetSocketAddress + ' ' + proxy);
    }
    
    @Override
    public void secureConnectStart(@NotNull final Call call) {
        Intrinsics.checkNotNullParameter(call, "call");
        this.logWithTime("secureConnectStart");
    }
    
    @Override
    public void secureConnectEnd(@NotNull final Call call, @Nullable final Handshake handshake) {
        Intrinsics.checkNotNullParameter(call, "call");
        this.logWithTime("secureConnectEnd: " + handshake);
    }
    
    @Override
    public void connectEnd(@NotNull final Call call, @NotNull final InetSocketAddress inetSocketAddress, @NotNull final Proxy proxy, @Nullable final Protocol protocol) {
        Intrinsics.checkNotNullParameter(call, "call");
        Intrinsics.checkNotNullParameter(inetSocketAddress, "inetSocketAddress");
        Intrinsics.checkNotNullParameter(proxy, "proxy");
        this.logWithTime("connectEnd: " + protocol);
    }
    
    @Override
    public void connectFailed(@NotNull final Call call, @NotNull final InetSocketAddress inetSocketAddress, @NotNull final Proxy proxy, @Nullable final Protocol protocol, @NotNull final IOException ioe) {
        Intrinsics.checkNotNullParameter(call, "call");
        Intrinsics.checkNotNullParameter(inetSocketAddress, "inetSocketAddress");
        Intrinsics.checkNotNullParameter(proxy, "proxy");
        Intrinsics.checkNotNullParameter(ioe, "ioe");
        this.logWithTime("connectFailed: " + protocol + ' ' + ioe);
    }
    
    @Override
    public void connectionAcquired(@NotNull final Call call, @NotNull final Connection connection) {
        Intrinsics.checkNotNullParameter(call, "call");
        Intrinsics.checkNotNullParameter(connection, "connection");
        this.logWithTime("connectionAcquired: " + connection);
    }
    
    @Override
    public void connectionReleased(@NotNull final Call call, @NotNull final Connection connection) {
        Intrinsics.checkNotNullParameter(call, "call");
        Intrinsics.checkNotNullParameter(connection, "connection");
        this.logWithTime("connectionReleased");
    }
    
    @Override
    public void requestHeadersStart(@NotNull final Call call) {
        Intrinsics.checkNotNullParameter(call, "call");
        this.logWithTime("requestHeadersStart");
    }
    
    @Override
    public void requestHeadersEnd(@NotNull final Call call, @NotNull final Request request) {
        Intrinsics.checkNotNullParameter(call, "call");
        Intrinsics.checkNotNullParameter(request, "request");
        this.logWithTime("requestHeadersEnd");
    }
    
    @Override
    public void requestBodyStart(@NotNull final Call call) {
        Intrinsics.checkNotNullParameter(call, "call");
        this.logWithTime("requestBodyStart");
    }
    
    @Override
    public void requestBodyEnd(@NotNull final Call call, final long byteCount) {
        Intrinsics.checkNotNullParameter(call, "call");
        this.logWithTime("requestBodyEnd: byteCount=" + byteCount);
    }
    
    @Override
    public void requestFailed(@NotNull final Call call, @NotNull final IOException ioe) {
        Intrinsics.checkNotNullParameter(call, "call");
        Intrinsics.checkNotNullParameter(ioe, "ioe");
        this.logWithTime("requestFailed: " + ioe);
    }
    
    @Override
    public void responseHeadersStart(@NotNull final Call call) {
        Intrinsics.checkNotNullParameter(call, "call");
        this.logWithTime("responseHeadersStart");
    }
    
    @Override
    public void responseHeadersEnd(@NotNull final Call call, @NotNull final Response response) {
        Intrinsics.checkNotNullParameter(call, "call");
        Intrinsics.checkNotNullParameter(response, "response");
        this.logWithTime("responseHeadersEnd: " + response);
    }
    
    @Override
    public void responseBodyStart(@NotNull final Call call) {
        Intrinsics.checkNotNullParameter(call, "call");
        this.logWithTime("responseBodyStart");
    }
    
    @Override
    public void responseBodyEnd(@NotNull final Call call, final long byteCount) {
        Intrinsics.checkNotNullParameter(call, "call");
        this.logWithTime("responseBodyEnd: byteCount=" + byteCount);
    }
    
    @Override
    public void responseFailed(@NotNull final Call call, @NotNull final IOException ioe) {
        Intrinsics.checkNotNullParameter(call, "call");
        Intrinsics.checkNotNullParameter(ioe, "ioe");
        this.logWithTime("responseFailed: " + ioe);
    }
    
    @Override
    public void callEnd(@NotNull final Call call) {
        Intrinsics.checkNotNullParameter(call, "call");
        this.logWithTime("callEnd");
    }
    
    @Override
    public void callFailed(@NotNull final Call call, @NotNull final IOException ioe) {
        Intrinsics.checkNotNullParameter(call, "call");
        Intrinsics.checkNotNullParameter(ioe, "ioe");
        this.logWithTime("callFailed: " + ioe);
    }
    
    @Override
    public void canceled(@NotNull final Call call) {
        Intrinsics.checkNotNullParameter(call, "call");
        this.logWithTime("canceled");
    }
    
    @Override
    public void satisfactionFailure(@NotNull final Call call, @NotNull final Response response) {
        Intrinsics.checkNotNullParameter(call, "call");
        Intrinsics.checkNotNullParameter(response, "response");
        this.logWithTime("satisfactionFailure: " + response);
    }
    
    @Override
    public void cacheHit(@NotNull final Call call, @NotNull final Response response) {
        Intrinsics.checkNotNullParameter(call, "call");
        Intrinsics.checkNotNullParameter(response, "response");
        this.logWithTime("cacheHit: " + response);
    }
    
    @Override
    public void cacheMiss(@NotNull final Call call) {
        Intrinsics.checkNotNullParameter(call, "call");
        this.logWithTime("cacheMiss");
    }
    
    @Override
    public void cacheConditionalHit(@NotNull final Call call, @NotNull final Response cachedResponse) {
        Intrinsics.checkNotNullParameter(call, "call");
        Intrinsics.checkNotNullParameter(cachedResponse, "cachedResponse");
        this.logWithTime("cacheConditionalHit: " + cachedResponse);
    }
    
    private final void logWithTime(final String message) {
        final long timeMs = TimeUnit.NANOSECONDS.toMillis(System.nanoTime() - this.startNs);
        this.logger.log(new StringBuilder().append('[').append(timeMs).append(" ms] ").append(message).toString());
    }
    
    @Metadata(mv = { 1, 8, 0 }, k = 1, xi = 48, d1 = { "\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0016\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0010\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\t" }, d2 = { "Lru/elementcraft/commons/__libraries__/okhttp3/logging/LoggingEventListener$Factory;", "Lru/elementcraft/commons/__libraries__/okhttp3/EventListener$Factory;", "logger", "Lru/elementcraft/commons/__libraries__/okhttp3/logging/HttpLoggingInterceptor$Logger;", "(Lokhttp3/logging/HttpLoggingInterceptor$Logger;)V", "create", "Lru/elementcraft/commons/__libraries__/okhttp3/EventListener;", "call", "Lru/elementcraft/commons/__libraries__/okhttp3/Call;", "okhttp-logging-interceptor" })
    public static class Factory implements EventListener.Factory
    {
        @NotNull
        private final HttpLoggingInterceptor.Logger logger;
        
        @JvmOverloads
        public Factory(@NotNull final HttpLoggingInterceptor.Logger logger) {
            Intrinsics.checkNotNullParameter(logger, "logger");
            this.logger = logger;
        }
        
        @NotNull
        @Override
        public EventListener create(@NotNull final Call call) {
            Intrinsics.checkNotNullParameter(call, "call");
            return new LoggingEventListener(this.logger, null);
        }
        
        @JvmOverloads
        public Factory() {
            this(null, 1, null);
        }
    }
}
