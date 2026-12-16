// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.okhttp3.internal.connection;

import java.lang.ref.WeakReference;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.atomic.AtomicInteger;
import ru.elementcraft.commons.__libraries__.okio.Timeout;
import ru.elementcraft.commons.__libraries__.okhttp3.CertificatePinner;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLSocketFactory;
import ru.elementcraft.commons.__libraries__.okhttp3.Protocol;
import ru.elementcraft.commons.__libraries__.okhttp3.Address;
import ru.elementcraft.commons.__libraries__.okhttp3.HttpUrl;
import java.io.InterruptedIOException;
import java.util.Iterator;
import java.lang.ref.Reference;
import java.net.Socket;
import ru.elementcraft.commons.__libraries__.okhttp3.internal.http.ExchangeCodec;
import kotlin.Unit;
import java.io.IOException;
import ru.elementcraft.commons.__libraries__.okhttp3.internal.Util;
import java.io.Closeable;
import ru.elementcraft.commons.__libraries__.okhttp3.Interceptor;
import ru.elementcraft.commons.__libraries__.okhttp3.internal.http.RealInterceptorChain;
import ru.elementcraft.commons.__libraries__.okhttp3.internal.http.CallServerInterceptor;
import ru.elementcraft.commons.__libraries__.okhttp3.internal.cache.CacheInterceptor;
import ru.elementcraft.commons.__libraries__.okhttp3.internal.http.BridgeInterceptor;
import ru.elementcraft.commons.__libraries__.okhttp3.internal.http.RetryAndFollowUpInterceptor;
import java.util.Collection;
import java.util.ArrayList;
import java.util.List;
import ru.elementcraft.commons.__libraries__.okhttp3.internal.platform.Platform;
import kotlin.jvm.internal.Intrinsics;
import ru.elementcraft.commons.__libraries__.okhttp3.Callback;
import ru.elementcraft.commons.__libraries__.okhttp3.Response;
import ru.elementcraft.commons.__libraries__.okio.AsyncTimeout;
import org.jetbrains.annotations.Nullable;
import java.util.concurrent.atomic.AtomicBoolean;
import ru.elementcraft.commons.__libraries__.okhttp3.EventListener;
import ru.elementcraft.commons.__libraries__.okhttp3.Request;
import org.jetbrains.annotations.NotNull;
import ru.elementcraft.commons.__libraries__.okhttp3.OkHttpClient;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.Metadata;
import ru.elementcraft.commons.__libraries__.okhttp3.Call;

@Metadata(mv = { 1, 8, 0 }, k = 1, xi = 48, d1 = { "\u0000§\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006*\u0001.\u0018\u00002\u00020\u0001:\u0002deB\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\u000e\u00101\u001a\u0002022\u0006\u0010\u0010\u001a\u00020\u000fJ!\u00103\u001a\u0002H4\"\n\b\u0000\u00104*\u0004\u0018\u0001052\u0006\u00106\u001a\u0002H4H\u0002¢\u0006\u0002\u00107J\b\u00108\u001a\u000202H\u0002J\b\u00109\u001a\u000202H\u0016J\b\u0010:\u001a\u00020\u0000H\u0016J\u0010\u0010;\u001a\u00020<2\u0006\u0010=\u001a\u00020>H\u0002J\u0010\u0010?\u001a\u0002022\u0006\u0010@\u001a\u00020AH\u0016J\u0016\u0010B\u001a\u0002022\u0006\u0010C\u001a\u00020\u00052\u0006\u0010D\u001a\u00020\u0007J\b\u0010E\u001a\u00020FH\u0016J\u0015\u0010G\u001a\u0002022\u0006\u0010H\u001a\u00020\u0007H\u0000¢\u0006\u0002\bIJ\r\u0010J\u001a\u00020FH\u0000¢\u0006\u0002\bKJ\u0015\u0010L\u001a\u00020\u001e2\u0006\u0010M\u001a\u00020NH\u0000¢\u0006\u0002\bOJ\b\u0010P\u001a\u00020\u0007H\u0016J\b\u0010Q\u001a\u00020\u0007H\u0016J;\u0010R\u001a\u0002H4\"\n\b\u0000\u00104*\u0004\u0018\u0001052\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010S\u001a\u00020\u00072\u0006\u0010T\u001a\u00020\u00072\u0006\u00106\u001a\u0002H4H\u0000¢\u0006\u0004\bU\u0010VJ\u0019\u0010W\u001a\u0004\u0018\u0001052\b\u00106\u001a\u0004\u0018\u000105H\u0000¢\u0006\u0002\bXJ\r\u0010Y\u001a\u00020ZH\u0000¢\u0006\u0002\b[J\u000f\u0010\\\u001a\u0004\u0018\u00010]H\u0000¢\u0006\u0002\b^J\b\u0010C\u001a\u00020\u0005H\u0016J\u0006\u0010_\u001a\u00020\u0007J\b\u0010-\u001a\u00020`H\u0016J\u0006\u00100\u001a\u000202J!\u0010a\u001a\u0002H4\"\n\b\u0000\u00104*\u0004\u0018\u0001052\u0006\u0010b\u001a\u0002H4H\u0002¢\u0006\u0002\u00107J\b\u0010c\u001a\u00020ZH\u0002R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\"\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u0015\u001a\u0004\u0018\u00010\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0012\"\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0019\u001a\u00020\u001aX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0010\u0010\u001d\u001a\u0004\u0018\u00010\u001eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001f\u001a\u0004\u0018\u00010 X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\"X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%R\"\u0010&\u001a\u0004\u0018\u00010\u001e2\b\u0010\u000e\u001a\u0004\u0018\u00010\u001e@BX\u0080\u000e¢\u0006\b\n\u0000\u001a\u0004\b'\u0010(R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b)\u0010*R\u000e\u0010+\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010,\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010-\u001a\u00020.X\u0082\u0004¢\u0006\u0004\n\u0002\u0010/R\u000e\u00100\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006f" }, d2 = { "Lru/elementcraft/commons/__libraries__/okhttp3/internal/connection/RealCall;", "Lru/elementcraft/commons/__libraries__/okhttp3/Call;", "client", "Lru/elementcraft/commons/__libraries__/okhttp3/OkHttpClient;", "originalRequest", "Lru/elementcraft/commons/__libraries__/okhttp3/Request;", "forWebSocket", "", "(Lokhttp3/OkHttpClient;Lokhttp3/Request;Z)V", "callStackTrace", "", "canceled", "getClient", "()Lokhttp3/OkHttpClient;", "<set-?>", "Lru/elementcraft/commons/__libraries__/okhttp3/internal/connection/RealConnection;", "connection", "getConnection", "()Lokhttp3/internal/connection/RealConnection;", "connectionPool", "Lru/elementcraft/commons/__libraries__/okhttp3/internal/connection/RealConnectionPool;", "connectionToCancel", "getConnectionToCancel", "setConnectionToCancel", "(Lokhttp3/internal/connection/RealConnection;)V", "eventListener", "Lru/elementcraft/commons/__libraries__/okhttp3/EventListener;", "getEventListener$okhttp", "()Lokhttp3/EventListener;", "exchange", "Lru/elementcraft/commons/__libraries__/okhttp3/internal/connection/Exchange;", "exchangeFinder", "Lru/elementcraft/commons/__libraries__/okhttp3/internal/connection/ExchangeFinder;", "executed", "Ljava/util/concurrent/atomic/AtomicBoolean;", "expectMoreExchanges", "getForWebSocket", "()Z", "interceptorScopedExchange", "getInterceptorScopedExchange$okhttp", "()Lokhttp3/internal/connection/Exchange;", "getOriginalRequest", "()Lokhttp3/Request;", "requestBodyOpen", "responseBodyOpen", "timeout", "ru/elementcraft/commons/__libraries__/okhttp3/internal/connection/RealCall$timeout$1", "Lru/elementcraft/commons/__libraries__/okhttp3/internal/connection/RealCall$timeout$1;", "timeoutEarlyExit", "acquireConnectionNoEvents", "", "callDone", "E", "Ljava/io/IOException;", "e", "(Ljava/io/IOException;)Ljava/io/IOException;", "callStart", "cancel", "clone", "createAddress", "Lru/elementcraft/commons/__libraries__/okhttp3/Address;", "url", "Lru/elementcraft/commons/__libraries__/okhttp3/HttpUrl;", "enqueue", "responseCallback", "Lru/elementcraft/commons/__libraries__/okhttp3/Callback;", "enterNetworkInterceptorExchange", "request", "newExchangeFinder", "execute", "Lru/elementcraft/commons/__libraries__/okhttp3/Response;", "exitNetworkInterceptorExchange", "closeExchange", "exitNetworkInterceptorExchange$okhttp", "getResponseWithInterceptorChain", "getResponseWithInterceptorChain$okhttp", "initExchange", "chain", "Lru/elementcraft/commons/__libraries__/okhttp3/internal/http/RealInterceptorChain;", "initExchange$okhttp", "isCanceled", "isExecuted", "messageDone", "requestDone", "responseDone", "messageDone$okhttp", "(Lokhttp3/internal/connection/Exchange;ZZLjava/io/IOException;)Ljava/io/IOException;", "noMoreExchanges", "noMoreExchanges$okhttp", "redactedUrl", "", "redactedUrl$okhttp", "releaseConnectionNoEvents", "Ljava/net/Socket;", "releaseConnectionNoEvents$okhttp", "retryAfterFailure", "Lru/elementcraft/commons/__libraries__/okio/AsyncTimeout;", "timeoutExit", "cause", "toLoggableString", "AsyncCall", "CallReference", "okhttp" })
@SourceDebugExtension({ "SMAP\nRealCall.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RealCall.kt\nokhttp3/internal/connection/RealCall\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Util.kt\nokhttp3/internal/Util\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,551:1\n1#2:552\n608#3,4:553\n615#3,4:557\n615#3,4:561\n608#3,4:565\n350#4,7:569\n*S KotlinDebug\n*F\n+ 1 RealCall.kt\nokhttp3/internal/connection/RealCall\n*L\n269#1:553,4\n344#1:557,4\n348#1:561,4\n375#1:565,4\n378#1:569,7\n*E\n" })
public final class RealCall implements Call
{
    @NotNull
    private final OkHttpClient client;
    @NotNull
    private final Request originalRequest;
    private final boolean forWebSocket;
    @NotNull
    private final RealConnectionPool connectionPool;
    @NotNull
    private final EventListener eventListener;
    @NotNull
    private final RealCall$timeout.RealCall$timeout$1 timeout;
    @NotNull
    private final AtomicBoolean executed;
    @Nullable
    private Object callStackTrace;
    @Nullable
    private ExchangeFinder exchangeFinder;
    @Nullable
    private RealConnection connection;
    private boolean timeoutEarlyExit;
    @Nullable
    private Exchange interceptorScopedExchange;
    private boolean requestBodyOpen;
    private boolean responseBodyOpen;
    private boolean expectMoreExchanges;
    private volatile boolean canceled;
    @Nullable
    private volatile Exchange exchange;
    @Nullable
    private volatile RealConnection connectionToCancel;
    
    public RealCall(@NotNull final OkHttpClient client, @NotNull final Request originalRequest, final boolean forWebSocket) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "client"
        //     3: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: aload_2         /* originalRequest */
        //     7: ldc             "originalRequest"
        //     9: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //    12: aload_0         /* this */
        //    13: invokespecial   java/lang/Object.<init>:()V
        //    16: aload_0         /* this */
        //    17: aload_1         /* client */
        //    18: putfield        ru/elementcraft/commons/__libraries__/okhttp3/internal/connection/RealCall.client:Lru/elementcraft/commons/__libraries__/okhttp3/OkHttpClient;
        //    21: aload_0         /* this */
        //    22: aload_2         /* originalRequest */
        //    23: putfield        ru/elementcraft/commons/__libraries__/okhttp3/internal/connection/RealCall.originalRequest:Lru/elementcraft/commons/__libraries__/okhttp3/Request;
        //    26: aload_0         /* this */
        //    27: iload_3         /* forWebSocket */
        //    28: putfield        ru/elementcraft/commons/__libraries__/okhttp3/internal/connection/RealCall.forWebSocket:Z
        //    31: aload_0         /* this */
        //    32: aload_0         /* this */
        //    33: getfield        ru/elementcraft/commons/__libraries__/okhttp3/internal/connection/RealCall.client:Lru/elementcraft/commons/__libraries__/okhttp3/OkHttpClient;
        //    36: invokevirtual   ru/elementcraft/commons/__libraries__/okhttp3/OkHttpClient.connectionPool:()Lru/elementcraft/commons/__libraries__/okhttp3/ConnectionPool;
        //    39: invokevirtual   ru/elementcraft/commons/__libraries__/okhttp3/ConnectionPool.getDelegate$okhttp:()Lru/elementcraft/commons/__libraries__/okhttp3/internal/connection/RealConnectionPool;
        //    42: putfield        ru/elementcraft/commons/__libraries__/okhttp3/internal/connection/RealCall.connectionPool:Lru/elementcraft/commons/__libraries__/okhttp3/internal/connection/RealConnectionPool;
        //    45: aload_0         /* this */
        //    46: aload_0         /* this */
        //    47: getfield        ru/elementcraft/commons/__libraries__/okhttp3/internal/connection/RealCall.client:Lru/elementcraft/commons/__libraries__/okhttp3/OkHttpClient;
        //    50: invokevirtual   ru/elementcraft/commons/__libraries__/okhttp3/OkHttpClient.eventListenerFactory:()Lru/elementcraft/commons/__libraries__/okhttp3/EventListener$Factory;
        //    53: aload_0         /* this */
        //    54: checkcast       Lru/elementcraft/commons/__libraries__/okhttp3/Call;
        //    57: invokeinterface ru/elementcraft/commons/__libraries__/okhttp3/EventListener$Factory.create:(Lru/elementcraft/commons/__libraries__/okhttp3/Call;)Lru/elementcraft/commons/__libraries__/okhttp3/EventListener;
        //    62: putfield        ru/elementcraft/commons/__libraries__/okhttp3/internal/connection/RealCall.eventListener:Lru/elementcraft/commons/__libraries__/okhttp3/EventListener;
        //    65: aload_0         /* this */
        //    66: new             Lru/elementcraft/commons/__libraries__/okhttp3/internal/connection/RealCall$timeout$1;
        //    69: dup            
        //    70: aload_0         /* this */
        //    71: invokespecial   ru/elementcraft/commons/__libraries__/okhttp3/internal/connection/RealCall$timeout$1.<init>:(Lru/elementcraft/commons/__libraries__/okhttp3/internal/connection/RealCall;)V
        //    74: astore          4
        //    76: aload           4
        //    78: astore          5
        //    80: astore          7
        //    82: iconst_0       
        //    83: istore          $i$a$-apply-RealCall$timeout$2
        //    85: aload           $this$timeout_u24lambda_u240
        //    87: aload_0         /* this */
        //    88: getfield        ru/elementcraft/commons/__libraries__/okhttp3/internal/connection/RealCall.client:Lru/elementcraft/commons/__libraries__/okhttp3/OkHttpClient;
        //    91: invokevirtual   ru/elementcraft/commons/__libraries__/okhttp3/OkHttpClient.callTimeoutMillis:()I
        //    94: i2l            
        //    95: getstatic       java/util/concurrent/TimeUnit.MILLISECONDS:Ljava/util/concurrent/TimeUnit;
        //    98: invokevirtual   ru/elementcraft/commons/__libraries__/okhttp3/internal/connection/RealCall$timeout$1.timeout:(JLjava/util/concurrent/TimeUnit;)Lru/elementcraft/commons/__libraries__/okio/Timeout;
        //   101: pop            
        //   102: nop            
        //   103: aload           7
        //   105: aload           4
        //   107: putfield        ru/elementcraft/commons/__libraries__/okhttp3/internal/connection/RealCall.timeout:Lru/elementcraft/commons/__libraries__/okhttp3/internal/connection/RealCall$timeout$1;
        //   110: aload_0         /* this */
        //   111: new             Ljava/util/concurrent/atomic/AtomicBoolean;
        //   114: dup            
        //   115: invokespecial   java/util/concurrent/atomic/AtomicBoolean.<init>:()V
        //   118: putfield        ru/elementcraft/commons/__libraries__/okhttp3/internal/connection/RealCall.executed:Ljava/util/concurrent/atomic/AtomicBoolean;
        //   121: aload_0         /* this */
        //   122: iconst_1       
        //   123: putfield        ru/elementcraft/commons/__libraries__/okhttp3/internal/connection/RealCall.expectMoreExchanges:Z
        //   126: return         
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    @NotNull
    public final OkHttpClient getClient() {
        return this.client;
    }
    
    @NotNull
    public final Request getOriginalRequest() {
        return this.originalRequest;
    }
    
    public final boolean getForWebSocket() {
        return this.forWebSocket;
    }
    
    @NotNull
    public final EventListener getEventListener$okhttp() {
        return this.eventListener;
    }
    
    @Nullable
    public final RealConnection getConnection() {
        return this.connection;
    }
    
    @Nullable
    public final Exchange getInterceptorScopedExchange$okhttp() {
        return this.interceptorScopedExchange;
    }
    
    @Nullable
    public final RealConnection getConnectionToCancel() {
        return this.connectionToCancel;
    }
    
    public final void setConnectionToCancel(@Nullable final RealConnection <set-?>) {
        this.connectionToCancel = <set-?>;
    }
    
    @NotNull
    @Override
    public AsyncTimeout timeout() {
        return (AsyncTimeout)this.timeout;
    }
    
    @NotNull
    @Override
    public RealCall clone() {
        return new RealCall(this.client, this.originalRequest, this.forWebSocket);
    }
    
    @NotNull
    @Override
    public Request request() {
        return this.originalRequest;
    }
    
    @Override
    public void cancel() {
        if (this.canceled) {
            return;
        }
        this.canceled = true;
        final Exchange exchange = this.exchange;
        if (exchange != null) {
            exchange.cancel();
        }
        final RealConnection connectionToCancel = this.connectionToCancel;
        if (connectionToCancel != null) {
            connectionToCancel.cancel();
        }
        this.eventListener.canceled(this);
    }
    
    @Override
    public boolean isCanceled() {
        return this.canceled;
    }
    
    @NotNull
    @Override
    public Response execute() {
        if (!this.executed.compareAndSet(false, true)) {
            final int n = 0;
            throw new IllegalStateException("Already Executed".toString());
        }
        this.timeout.enter();
        this.callStart();
        try {
            this.client.dispatcher().executed$okhttp(this);
            return this.getResponseWithInterceptorChain$okhttp();
        }
        finally {
            this.client.dispatcher().finished$okhttp(this);
        }
    }
    
    @Override
    public void enqueue(@NotNull final Callback responseCallback) {
        Intrinsics.checkNotNullParameter(responseCallback, "responseCallback");
        if (!this.executed.compareAndSet(false, true)) {
            final int n = 0;
            throw new IllegalStateException("Already Executed".toString());
        }
        this.callStart();
        this.client.dispatcher().enqueue$okhttp(new AsyncCall(responseCallback));
    }
    
    @Override
    public boolean isExecuted() {
        return this.executed.get();
    }
    
    private final void callStart() {
        this.callStackTrace = Platform.Companion.get().getStackTraceForCloseable("response.body().close()");
        this.eventListener.callStart(this);
    }
    
    @NotNull
    public final Response getResponseWithInterceptorChain$okhttp() throws IOException {
        final List interceptors = new ArrayList();
        CollectionsKt__MutableCollectionsKt.addAll((Collection<? super Object>)interceptors, (Iterable<?>)this.client.interceptors());
        interceptors.add(new RetryAndFollowUpInterceptor(this.client));
        interceptors.add(new BridgeInterceptor(this.client.cookieJar()));
        interceptors.add(new CacheInterceptor(this.client.cache()));
        interceptors.add(ConnectInterceptor.INSTANCE);
        if (!this.forWebSocket) {
            CollectionsKt__MutableCollectionsKt.addAll((Collection<? super Object>)interceptors, (Iterable<?>)this.client.networkInterceptors());
        }
        interceptors.add(new CallServerInterceptor(this.forWebSocket));
        final RealInterceptorChain chain = new RealInterceptorChain(this, interceptors, 0, null, this.originalRequest, this.client.connectTimeoutMillis(), this.client.readTimeoutMillis(), this.client.writeTimeoutMillis());
        boolean calledNoMoreExchanges = false;
        try {
            final Response response = chain.proceed(this.originalRequest);
            if (this.isCanceled()) {
                Util.closeQuietly(response);
                throw new IOException("Canceled");
            }
            final Response response2 = response;
            this.noMoreExchanges$okhttp(null);
            return response2;
        }
        catch (final IOException e) {
            calledNoMoreExchanges = true;
            final IOException noMoreExchanges$okhttp = this.noMoreExchanges$okhttp(e);
            Intrinsics.checkNotNull(noMoreExchanges$okhttp, "null cannot be cast to non-null type kotlin.Throwable");
            throw noMoreExchanges$okhttp;
        }
        finally {
            if (!calledNoMoreExchanges) {
                this.noMoreExchanges$okhttp(null);
            }
        }
    }
    
    public final void enterNetworkInterceptorExchange(@NotNull final Request request, final boolean newExchangeFinder) {
        Intrinsics.checkNotNullParameter(request, "request");
        if (this.interceptorScopedExchange != null) {
            throw new IllegalStateException("Check failed.".toString());
        }
        synchronized (this) {
            final int n = 0;
            if (this.responseBodyOpen) {
                final int n2 = 0;
                throw new IllegalStateException("cannot make a new request because the previous response is still open: please call response.close()".toString());
            }
            if (this.requestBodyOpen) {
                throw new IllegalStateException("Check failed.".toString());
            }
            final Unit instance = Unit.INSTANCE;
        }
        if (newExchangeFinder) {
            this.exchangeFinder = new ExchangeFinder(this.connectionPool, this.createAddress(request.url()), this, this.eventListener);
        }
    }
    
    @NotNull
    public final Exchange initExchange$okhttp(@NotNull final RealInterceptorChain chain) {
        Intrinsics.checkNotNullParameter(chain, "chain");
        synchronized (this) {
            final int n = 0;
            if (!this.expectMoreExchanges) {
                final int n2 = 0;
                throw new IllegalStateException("released".toString());
            }
            if (this.responseBodyOpen) {
                throw new IllegalStateException("Check failed.".toString());
            }
            if (this.requestBodyOpen) {
                throw new IllegalStateException("Check failed.".toString());
            }
            final Unit instance = Unit.INSTANCE;
        }
        final ExchangeFinder exchangeFinder2 = this.exchangeFinder;
        Intrinsics.checkNotNull(exchangeFinder2);
        final ExchangeFinder exchangeFinder = exchangeFinder2;
        final ExchangeCodec codec = exchangeFinder.find(this.client, chain);
        final Exchange result = new Exchange(this, this.eventListener, exchangeFinder, codec);
        this.interceptorScopedExchange = result;
        this.exchange = result;
        synchronized (this) {
            final int n3 = 0;
            this.requestBodyOpen = true;
            this.responseBodyOpen = true;
            final Unit instance2 = Unit.INSTANCE;
        }
        if (this.canceled) {
            throw new IOException("Canceled");
        }
        return result;
    }
    
    public final void acquireConnectionNoEvents(@NotNull final RealConnection connection) {
        Intrinsics.checkNotNullParameter(connection, "connection");
        final Object $this$assertThreadHoldsLock$iv = connection;
        final int $i$f$assertThreadHoldsLock = 0;
        if (Util.assertionsEnabled && !Thread.holdsLock($this$assertThreadHoldsLock$iv)) {
            throw new AssertionError((Object)("Thread " + Thread.currentThread().getName() + " MUST hold lock on " + $this$assertThreadHoldsLock$iv));
        }
        if (this.connection != null) {
            throw new IllegalStateException("Check failed.".toString());
        }
        this.connection = connection;
        connection.getCalls().add(new CallReference(this, this.callStackTrace));
    }
    
    public final <E extends IOException> E messageDone$okhttp(@NotNull final Exchange exchange, final boolean requestDone, final boolean responseDone, final E e) {
        Intrinsics.checkNotNullParameter(exchange, "exchange");
        if (!Intrinsics.areEqual(exchange, this.exchange)) {
            return e;
        }
        boolean bothStreamsDone = false;
        boolean callDone = false;
        synchronized (this) {
            final int n = 0;
            if ((requestDone && this.requestBodyOpen) || (responseDone && this.responseBodyOpen)) {
                if (requestDone) {
                    this.requestBodyOpen = false;
                }
                if (responseDone) {
                    this.responseBodyOpen = false;
                }
                bothStreamsDone = (!this.requestBodyOpen && !this.responseBodyOpen);
                callDone = (!this.requestBodyOpen && !this.responseBodyOpen && !this.expectMoreExchanges);
            }
            final Unit instance = Unit.INSTANCE;
        }
        if (bothStreamsDone) {
            this.exchange = null;
            final RealConnection connection = this.connection;
            if (connection != null) {
                connection.incrementSuccessCount$okhttp();
            }
        }
        if (callDone) {
            return this.callDone(e);
        }
        return e;
    }
    
    @Nullable
    public final IOException noMoreExchanges$okhttp(@Nullable final IOException e) {
        boolean callDone = false;
        synchronized (this) {
            final int n = 0;
            if (this.expectMoreExchanges) {
                this.expectMoreExchanges = false;
                callDone = (!this.requestBodyOpen && !this.responseBodyOpen);
            }
            final Unit instance = Unit.INSTANCE;
        }
        if (callDone) {
            return this.callDone(e);
        }
        return e;
    }
    
    private final <E extends IOException> E callDone(final E e) {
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
        //    61: aload_0         /* this */
        //    62: getfield        ru/elementcraft/commons/__libraries__/okhttp3/internal/connection/RealCall.connection:Lru/elementcraft/commons/__libraries__/okhttp3/internal/connection/RealConnection;
        //    65: astore_2        /* connection */
        //    66: aload_2         /* connection */
        //    67: ifnull          232
        //    70: aload_2         /* connection */
        //    71: astore_3        /* $this$assertThreadDoesntHoldLock$iv */
        //    72: iconst_0       
        //    73: istore          $i$f$assertThreadDoesntHoldLock
        //    75: getstatic       ru/elementcraft/commons/__libraries__/okhttp3/internal/Util.assertionsEnabled:Z
        //    78: ifeq            131
        //    81: aload_3         /* $this$assertThreadDoesntHoldLock$iv */
        //    82: invokestatic    java/lang/Thread.holdsLock:(Ljava/lang/Object;)Z
        //    85: ifeq            131
        //    88: new             Ljava/lang/AssertionError;
        //    91: dup            
        //    92: new             Ljava/lang/StringBuilder;
        //    95: dup            
        //    96: invokespecial   java/lang/StringBuilder.<init>:()V
        //    99: ldc_w           "Thread "
        //   102: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   105: invokestatic    java/lang/Thread.currentThread:()Ljava/lang/Thread;
        //   108: invokevirtual   java/lang/Thread.getName:()Ljava/lang/String;
        //   111: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   114: ldc_w           " MUST NOT hold lock on "
        //   117: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   120: aload_3         /* $this$assertThreadDoesntHoldLock$iv */
        //   121: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/Object;)Ljava/lang/StringBuilder;
        //   124: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   127: invokespecial   java/lang/AssertionError.<init>:(Ljava/lang/Object;)V
        //   130: athrow         
        //   131: nop            
        //   132: aload_2         /* connection */
        //   133: astore          4
        //   135: aload           4
        //   137: monitorenter   
        //   138: nop            
        //   139: iconst_0       
        //   140: istore          $i$a$-synchronized-RealCall$callDone$socket$1
        //   142: aload_0         /* this */
        //   143: invokevirtual   ru/elementcraft/commons/__libraries__/okhttp3/internal/connection/RealCall.releaseConnectionNoEvents$okhttp:()Ljava/net/Socket;
        //   146: astore          null
        //   148: aload           4
        //   150: monitorexit    
        //   151: aload           5
        //   153: goto            164
        //   156: astore          5
        //   158: aload           4
        //   160: monitorexit    
        //   161: aload           5
        //   163: athrow         
        //   164: astore_3        /* socket */
        //   165: aload_0         /* this */
        //   166: getfield        ru/elementcraft/commons/__libraries__/okhttp3/internal/connection/RealCall.connection:Lru/elementcraft/commons/__libraries__/okhttp3/internal/connection/RealConnection;
        //   169: ifnonnull       202
        //   172: aload_3         /* socket */
        //   173: dup            
        //   174: ifnull          183
        //   177: invokestatic    ru/elementcraft/commons/__libraries__/okhttp3/internal/Util.closeQuietly:(Ljava/net/Socket;)V
        //   180: goto            184
        //   183: pop            
        //   184: aload_0         /* this */
        //   185: getfield        ru/elementcraft/commons/__libraries__/okhttp3/internal/connection/RealCall.eventListener:Lru/elementcraft/commons/__libraries__/okhttp3/EventListener;
        //   188: aload_0         /* this */
        //   189: checkcast       Lru/elementcraft/commons/__libraries__/okhttp3/Call;
        //   192: aload_2         /* connection */
        //   193: checkcast       Lru/elementcraft/commons/__libraries__/okhttp3/Connection;
        //   196: invokevirtual   ru/elementcraft/commons/__libraries__/okhttp3/EventListener.connectionReleased:(Lru/elementcraft/commons/__libraries__/okhttp3/Call;Lru/elementcraft/commons/__libraries__/okhttp3/Connection;)V
        //   199: goto            232
        //   202: aload_3         /* socket */
        //   203: ifnonnull       210
        //   206: iconst_1       
        //   207: goto            211
        //   210: iconst_0       
        //   211: ifne            232
        //   214: ldc_w           "Check failed."
        //   217: astore          5
        //   219: new             Ljava/lang/IllegalStateException;
        //   222: dup            
        //   223: aload           5
        //   225: invokevirtual   java/lang/Object.toString:()Ljava/lang/String;
        //   228: invokespecial   java/lang/IllegalStateException.<init>:(Ljava/lang/String;)V
        //   231: athrow         
        //   232: aload_0         /* this */
        //   233: aload_1         /* e */
        //   234: invokespecial   ru/elementcraft/commons/__libraries__/okhttp3/internal/connection/RealCall.timeoutExit:(Ljava/io/IOException;)Ljava/io/IOException;
        //   237: astore_3        /* result */
        //   238: aload_1         /* e */
        //   239: ifnull          261
        //   242: aload_0         /* this */
        //   243: getfield        ru/elementcraft/commons/__libraries__/okhttp3/internal/connection/RealCall.eventListener:Lru/elementcraft/commons/__libraries__/okhttp3/EventListener;
        //   246: aload_0         /* this */
        //   247: checkcast       Lru/elementcraft/commons/__libraries__/okhttp3/Call;
        //   250: aload_3         /* result */
        //   251: dup            
        //   252: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNull:(Ljava/lang/Object;)V
        //   255: invokevirtual   ru/elementcraft/commons/__libraries__/okhttp3/EventListener.callFailed:(Lru/elementcraft/commons/__libraries__/okhttp3/Call;Ljava/io/IOException;)V
        //   258: goto            272
        //   261: aload_0         /* this */
        //   262: getfield        ru/elementcraft/commons/__libraries__/okhttp3/internal/connection/RealCall.eventListener:Lru/elementcraft/commons/__libraries__/okhttp3/EventListener;
        //   265: aload_0         /* this */
        //   266: checkcast       Lru/elementcraft/commons/__libraries__/okhttp3/Call;
        //   269: invokevirtual   ru/elementcraft/commons/__libraries__/okhttp3/EventListener.callEnd:(Lru/elementcraft/commons/__libraries__/okhttp3/Call;)V
        //   272: aload_3         /* result */
        //   273: areturn        
        //    Signature:
        //  <E:Ljava/io/IOException;>(TE;)TE;
        //    StackMapTable: 00 0C FD 00 3C 07 00 02 01 FF 00 46 00 05 07 00 02 07 01 3D 07 00 F4 07 00 F4 01 00 00 FF 00 18 00 05 07 00 02 07 01 3D 07 00 F4 07 00 F4 07 00 F4 00 01 07 01 1D FF 00 07 00 06 07 00 02 07 01 3D 07 00 F4 07 00 F4 07 00 F4 07 02 1D 00 01 07 02 1D FF 00 12 00 06 07 00 02 07 01 3D 07 00 F4 07 02 1D 07 00 F4 07 02 1D 00 01 07 02 1D 00 11 07 40 01 F8 00 14 FC 00 1C 07 01 3D 0A
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type
        //  -----  -----  -----  -----  ----
        //  138    148    156    164    Any
        //  156    158    156    164    Any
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
        //     at com.strobel.assembler.ir.StackMappingVisitor$InstructionAnalyzer.visit(StackMappingVisitor.java:414)
        //     at com.strobel.assembler.ir.Instruction.accept(Instruction.java:484)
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
    
    @Nullable
    public final Socket releaseConnectionNoEvents$okhttp() {
        final Object connection2 = this.connection;
        Intrinsics.checkNotNull(connection2);
        final Object $this$assertThreadHoldsLock$iv;
        final RealConnection connection = (RealConnection)($this$assertThreadHoldsLock$iv = connection2);
        final int $i$f$assertThreadHoldsLock = 0;
        if (Util.assertionsEnabled && !Thread.holdsLock($this$assertThreadHoldsLock$iv)) {
            throw new AssertionError((Object)("Thread " + Thread.currentThread().getName() + " MUST hold lock on " + $this$assertThreadHoldsLock$iv));
        }
        final List $this$indexOfFirst$iv;
        final List calls = $this$indexOfFirst$iv = connection.getCalls();
        final int $i$f$indexOfFirst = 0;
        int index$iv = 0;
        while (true) {
            for (final Object item$iv : $this$indexOfFirst$iv) {
                final Reference it = (Reference)item$iv;
                final int n = 0;
                if (Intrinsics.areEqual(it.get(), this)) {
                    final int n2 = index$iv;
                    final int index = n2;
                    if (index == -1) {
                        throw new IllegalStateException("Check failed.".toString());
                    }
                    calls.remove(index);
                    this.connection = null;
                    if (calls.isEmpty()) {
                        connection.setIdleAtNs$okhttp(System.nanoTime());
                        if (this.connectionPool.connectionBecameIdle(connection)) {
                            return connection.socket();
                        }
                    }
                    return null;
                }
                else {
                    ++index$iv;
                }
            }
            final int n2 = -1;
            continue;
        }
    }
    
    private final <E extends IOException> E timeoutExit(final E cause) {
        if (this.timeoutEarlyExit) {
            return cause;
        }
        if (!this.timeout.exit()) {
            return cause;
        }
        final InterruptedIOException e = new InterruptedIOException("timeout");
        if (cause != null) {
            e.initCause(cause);
        }
        return (E)e;
    }
    
    public final void timeoutEarlyExit() {
        if (this.timeoutEarlyExit) {
            throw new IllegalStateException("Check failed.".toString());
        }
        this.timeoutEarlyExit = true;
        this.timeout.exit();
    }
    
    public final void exitNetworkInterceptorExchange$okhttp(final boolean closeExchange) {
        synchronized (this) {
            final int n = 0;
            if (!this.expectMoreExchanges) {
                final int n2 = 0;
                throw new IllegalStateException("released".toString());
            }
            final Unit instance = Unit.INSTANCE;
        }
        if (closeExchange) {
            final Exchange exchange = this.exchange;
            if (exchange != null) {
                exchange.detachWithViolence();
            }
        }
        this.interceptorScopedExchange = null;
    }
    
    private final Address createAddress(final HttpUrl url) {
        SSLSocketFactory sslSocketFactory = null;
        HostnameVerifier hostnameVerifier = null;
        CertificatePinner certificatePinner = null;
        if (url.isHttps()) {
            sslSocketFactory = this.client.sslSocketFactory();
            hostnameVerifier = this.client.hostnameVerifier();
            certificatePinner = this.client.certificatePinner();
        }
        return new Address(url.host(), url.port(), this.client.dns(), this.client.socketFactory(), sslSocketFactory, hostnameVerifier, certificatePinner, this.client.proxyAuthenticator(), this.client.proxy(), this.client.protocols(), this.client.connectionSpecs(), this.client.proxySelector());
    }
    
    public final boolean retryAfterFailure() {
        final ExchangeFinder exchangeFinder = this.exchangeFinder;
        Intrinsics.checkNotNull(exchangeFinder);
        return exchangeFinder.retryAfterFailure();
    }
    
    private final String toLoggableString() {
        return (this.isCanceled() ? "canceled " : "") + (this.forWebSocket ? "web socket" : "call") + " to " + this.redactedUrl$okhttp();
    }
    
    @NotNull
    public final String redactedUrl$okhttp() {
        return this.originalRequest.url().redact();
    }
    
    @Metadata(mv = { 1, 8, 0 }, k = 1, xi = 48, d1 = { "\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0080\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u000e\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0019J\u0012\u0010\u001a\u001a\u00020\u00172\n\u0010\u001b\u001a\u00060\u0000R\u00020\u0006J\b\u0010\u001c\u001a\u00020\u0017H\u0016R\u0011\u0010\u0005\u001a\u00020\u00068F¢\u0006\u0006\u001a\u0004\b\u0007\u0010\bR\u001e\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\n@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u000e\u001a\u00020\u000f8F¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0012\u001a\u00020\u00138F¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001d" }, d2 = { "Lru/elementcraft/commons/__libraries__/okhttp3/internal/connection/RealCall$AsyncCall;", "Ljava/lang/Runnable;", "responseCallback", "Lru/elementcraft/commons/__libraries__/okhttp3/Callback;", "(Lokhttp3/internal/connection/RealCall;Lokhttp3/Callback;)V", "call", "Lru/elementcraft/commons/__libraries__/okhttp3/internal/connection/RealCall;", "getCall", "()Lokhttp3/internal/connection/RealCall;", "<set-?>", "Ljava/util/concurrent/atomic/AtomicInteger;", "callsPerHost", "getCallsPerHost", "()Ljava/util/concurrent/atomic/AtomicInteger;", "host", "", "getHost", "()Ljava/lang/String;", "request", "Lru/elementcraft/commons/__libraries__/okhttp3/Request;", "getRequest", "()Lokhttp3/Request;", "executeOn", "", "executorService", "Ljava/util/concurrent/ExecutorService;", "reuseCallsPerHostFrom", "other", "run", "okhttp" })
    @SourceDebugExtension({ "SMAP\nRealCall.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RealCall.kt\nokhttp3/internal/connection/RealCall$AsyncCall\n+ 2 Util.kt\nokhttp3/internal/Util\n*L\n1#1,551:1\n615#2,4:552\n409#2,9:556\n*S KotlinDebug\n*F\n+ 1 RealCall.kt\nokhttp3/internal/connection/RealCall$AsyncCall\n*L\n494#1:552,4\n513#1:556,9\n*E\n" })
    public final class AsyncCall implements Runnable
    {
        @NotNull
        private final Callback responseCallback;
        @NotNull
        private volatile AtomicInteger callsPerHost;
        
        public AsyncCall(final Callback responseCallback) {
            Intrinsics.checkNotNullParameter(responseCallback, "responseCallback");
            this.responseCallback = responseCallback;
            this.callsPerHost = new AtomicInteger(0);
        }
        
        @NotNull
        public final AtomicInteger getCallsPerHost() {
            return this.callsPerHost;
        }
        
        public final void reuseCallsPerHostFrom(@NotNull final AsyncCall other) {
            Intrinsics.checkNotNullParameter(other, "other");
            this.callsPerHost = other.callsPerHost;
        }
        
        @NotNull
        public final String getHost() {
            return RealCall.this.getOriginalRequest().url().host();
        }
        
        @NotNull
        public final Request getRequest() {
            return RealCall.this.getOriginalRequest();
        }
        
        @NotNull
        public final RealCall getCall() {
            return RealCall.this;
        }
        
        public final void executeOn(@NotNull final ExecutorService executorService) {
            Intrinsics.checkNotNullParameter(executorService, "executorService");
            final Object $this$assertThreadDoesntHoldLock$iv = RealCall.this.getClient().dispatcher();
            final int $i$f$assertThreadDoesntHoldLock = 0;
            if (Util.assertionsEnabled && Thread.holdsLock($this$assertThreadDoesntHoldLock$iv)) {
                throw new AssertionError((Object)("Thread " + Thread.currentThread().getName() + " MUST NOT hold lock on " + $this$assertThreadDoesntHoldLock$iv));
            }
            boolean success = false;
            try {
                executorService.execute(this);
                success = true;
            }
            catch (final RejectedExecutionException e) {
                final InterruptedIOException ioException = new InterruptedIOException("executor rejected");
                ioException.initCause(e);
                RealCall.this.noMoreExchanges$okhttp(ioException);
                this.responseCallback.onFailure(RealCall.this, ioException);
            }
            finally {
                RealCall.this.getClient().dispatcher().finished$okhttp(this);
            }
        }
        
        @Override
        public void run() {
            // 
            // This method could not be decompiled.
            // 
            // Original Bytecode:
            // 
            //     3: dup            
            //     4: invokespecial   java/lang/StringBuilder.<init>:()V
            //     7: ldc             "OkHttp "
            //     9: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
            //    12: aload_0         /* this */
            //    13: getfield        ru/elementcraft/commons/__libraries__/okhttp3/internal/connection/RealCall$AsyncCall.this$0:Lru/elementcraft/commons/__libraries__/okhttp3/internal/connection/RealCall;
            //    16: invokevirtual   ru/elementcraft/commons/__libraries__/okhttp3/internal/connection/RealCall.redactedUrl$okhttp:()Ljava/lang/String;
            //    19: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
            //    22: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
            //    25: astore_1       
            //    26: aload_0         /* this */
            //    27: getfield        ru/elementcraft/commons/__libraries__/okhttp3/internal/connection/RealCall$AsyncCall.this$0:Lru/elementcraft/commons/__libraries__/okhttp3/internal/connection/RealCall;
            //    30: astore_2       
            //    31: iconst_0       
            //    32: istore_3        /* $i$f$threadName */
            //    33: invokestatic    java/lang/Thread.currentThread:()Ljava/lang/Thread;
            //    36: astore          currentThread$iv
            //    38: aload           currentThread$iv
            //    40: invokevirtual   java/lang/Thread.getName:()Ljava/lang/String;
            //    43: astore          oldName$iv
            //    45: aload           currentThread$iv
            //    47: aload_1         /* name$iv */
            //    48: invokevirtual   java/lang/Thread.setName:(Ljava/lang/String;)V
            //    51: nop            
            //    52: iconst_0       
            //    53: istore          $i$a$-threadName-RealCall$AsyncCall$run$1
            //    55: iconst_0       
            //    56: istore          signalledCallback
            //    58: aload_2        
            //    59: invokestatic    ru/elementcraft/commons/__libraries__/okhttp3/internal/connection/RealCall.access$getTimeout$p:(Lru/elementcraft/commons/__libraries__/okhttp3/internal/connection/RealCall;)Lru/elementcraft/commons/__libraries__/okhttp3/internal/connection/RealCall$timeout$1;
            //    62: invokevirtual   ru/elementcraft/commons/__libraries__/okhttp3/internal/connection/RealCall$timeout$1.enter:()V
            //    65: nop            
            //    66: aload_2        
            //    67: invokevirtual   ru/elementcraft/commons/__libraries__/okhttp3/internal/connection/RealCall.getResponseWithInterceptorChain$okhttp:()Lru/elementcraft/commons/__libraries__/okhttp3/Response;
            //    70: astore          response
            //    72: iconst_1       
            //    73: istore          signalledCallback
            //    75: aload_0         /* this */
            //    76: getfield        ru/elementcraft/commons/__libraries__/okhttp3/internal/connection/RealCall$AsyncCall.responseCallback:Lru/elementcraft/commons/__libraries__/okhttp3/Callback;
            //    79: aload_2        
            //    80: checkcast       Lru/elementcraft/commons/__libraries__/okhttp3/Call;
            //    83: aload           response
            //    85: invokeinterface ru/elementcraft/commons/__libraries__/okhttp3/Callback.onResponse:(Lru/elementcraft/commons/__libraries__/okhttp3/Call;Lru/elementcraft/commons/__libraries__/okhttp3/Response;)V
            //    90: aload_2        
            //    91: invokevirtual   ru/elementcraft/commons/__libraries__/okhttp3/internal/connection/RealCall.getClient:()Lru/elementcraft/commons/__libraries__/okhttp3/OkHttpClient;
            //    94: invokevirtual   ru/elementcraft/commons/__libraries__/okhttp3/OkHttpClient.dispatcher:()Lru/elementcraft/commons/__libraries__/okhttp3/Dispatcher;
            //    97: aload_0         /* this */
            //    98: invokevirtual   ru/elementcraft/commons/__libraries__/okhttp3/Dispatcher.finished$okhttp:(Lru/elementcraft/commons/__libraries__/okhttp3/internal/connection/RealCall$AsyncCall;)V
            //   101: goto            264
            //   104: astore          e
            //   106: iload           signalledCallback
            //   108: ifeq            151
            //   111: getstatic       ru/elementcraft/commons/__libraries__/okhttp3/internal/platform/Platform.Companion:Lru/elementcraft/commons/__libraries__/okhttp3/internal/platform/Platform$Companion;
            //   114: invokevirtual   ru/elementcraft/commons/__libraries__/okhttp3/internal/platform/Platform$Companion.get:()Lru/elementcraft/commons/__libraries__/okhttp3/internal/platform/Platform;
            //   117: new             Ljava/lang/StringBuilder;
            //   120: dup            
            //   121: invokespecial   java/lang/StringBuilder.<init>:()V
            //   124: ldc             "Callback failure for "
            //   126: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
            //   129: aload_2        
            //   130: invokestatic    ru/elementcraft/commons/__libraries__/okhttp3/internal/connection/RealCall.access$toLoggableString:(Lru/elementcraft/commons/__libraries__/okhttp3/internal/connection/RealCall;)Ljava/lang/String;
            //   133: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
            //   136: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
            //   139: iconst_4       
            //   140: aload           e
            //   142: checkcast       Ljava/lang/Throwable;
            //   145: invokevirtual   ru/elementcraft/commons/__libraries__/okhttp3/internal/platform/Platform.log:(Ljava/lang/String;ILjava/lang/Throwable;)V
            //   148: goto            166
            //   151: aload_0         /* this */
            //   152: getfield        ru/elementcraft/commons/__libraries__/okhttp3/internal/connection/RealCall$AsyncCall.responseCallback:Lru/elementcraft/commons/__libraries__/okhttp3/Callback;
            //   155: aload_2        
            //   156: checkcast       Lru/elementcraft/commons/__libraries__/okhttp3/Call;
            //   159: aload           e
            //   161: invokeinterface ru/elementcraft/commons/__libraries__/okhttp3/Callback.onFailure:(Lru/elementcraft/commons/__libraries__/okhttp3/Call;Ljava/io/IOException;)V
            //   166: aload_2        
            //   167: invokevirtual   ru/elementcraft/commons/__libraries__/okhttp3/internal/connection/RealCall.getClient:()Lru/elementcraft/commons/__libraries__/okhttp3/OkHttpClient;
            //   170: invokevirtual   ru/elementcraft/commons/__libraries__/okhttp3/OkHttpClient.dispatcher:()Lru/elementcraft/commons/__libraries__/okhttp3/Dispatcher;
            //   173: aload_0         /* this */
            //   174: invokevirtual   ru/elementcraft/commons/__libraries__/okhttp3/Dispatcher.finished$okhttp:(Lru/elementcraft/commons/__libraries__/okhttp3/internal/connection/RealCall$AsyncCall;)V
            //   177: goto            264
            //   180: astore          t
            //   182: aload_2        
            //   183: invokevirtual   ru/elementcraft/commons/__libraries__/okhttp3/internal/connection/RealCall.cancel:()V
            //   186: iload           signalledCallback
            //   188: ifne            245
            //   191: new             Ljava/io/IOException;
            //   194: dup            
            //   195: new             Ljava/lang/StringBuilder;
            //   198: dup            
            //   199: invokespecial   java/lang/StringBuilder.<init>:()V
            //   202: ldc             "canceled due to "
            //   204: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
            //   207: aload           t
            //   209: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/Object;)Ljava/lang/StringBuilder;
            //   212: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
            //   215: invokespecial   java/io/IOException.<init>:(Ljava/lang/String;)V
            //   218: astore          canceledException
            //   220: aload           canceledException
            //   222: checkcast       Ljava/lang/Throwable;
            //   225: aload           t
            //   227: invokestatic    kotlin/ExceptionsKt.addSuppressed:(Ljava/lang/Throwable;Ljava/lang/Throwable;)V
            //   230: aload_0         /* this */
            //   231: getfield        ru/elementcraft/commons/__libraries__/okhttp3/internal/connection/RealCall$AsyncCall.responseCallback:Lru/elementcraft/commons/__libraries__/okhttp3/Callback;
            //   234: aload_2        
            //   235: checkcast       Lru/elementcraft/commons/__libraries__/okhttp3/Call;
            //   238: aload           canceledException
            //   240: invokeinterface ru/elementcraft/commons/__libraries__/okhttp3/Callback.onFailure:(Lru/elementcraft/commons/__libraries__/okhttp3/Call;Ljava/io/IOException;)V
            //   245: aload           t
            //   247: athrow         
            //   248: astore          null
            //   250: aload_2        
            //   251: invokevirtual   ru/elementcraft/commons/__libraries__/okhttp3/internal/connection/RealCall.getClient:()Lru/elementcraft/commons/__libraries__/okhttp3/OkHttpClient;
            //   254: invokevirtual   ru/elementcraft/commons/__libraries__/okhttp3/OkHttpClient.dispatcher:()Lru/elementcraft/commons/__libraries__/okhttp3/Dispatcher;
            //   257: aload_0         /* this */
            //   258: invokevirtual   ru/elementcraft/commons/__libraries__/okhttp3/Dispatcher.finished$okhttp:(Lru/elementcraft/commons/__libraries__/okhttp3/internal/connection/RealCall$AsyncCall;)V
            //   261: aload           8
            //   263: athrow         
            //   264: nop            
            //   265: nop            
            //   266: aload           currentThread$iv
            //   268: aload           oldName$iv
            //   270: invokevirtual   java/lang/Thread.setName:(Ljava/lang/String;)V
            //   273: goto            288
            //   276: astore          6
            //   278: aload           currentThread$iv
            //   280: aload           oldName$iv
            //   282: invokevirtual   java/lang/Thread.setName:(Ljava/lang/String;)V
            //   285: aload           6
            //   287: athrow         
            //   288: nop            
            //   289: return         
            //    StackMapTable: 00 09 FF 00 68 00 08 07 00 02 07 00 E7 07 00 36 01 07 00 7E 07 00 E7 01 01 00 01 07 00 B6 FC 00 2E 07 00 B6 0E FF 00 0D 00 08 07 00 02 07 00 E7 07 00 36 01 07 00 7E 07 00 E7 01 01 00 01 07 00 B0 FC 00 40 07 00 B0 FF 00 02 00 08 07 00 02 07 00 E7 07 00 36 01 07 00 7E 07 00 E7 01 01 00 01 07 00 B0 FC 00 0F 07 00 04 FF 00 0B 00 06 07 00 02 07 00 E7 07 00 36 01 07 00 7E 07 00 E7 00 01 07 00 B0 FE 00 0B 01 01 07 00 04
            //    Exceptions:
            //  Try           Handler
            //  Start  End    Start  End    Type                 
            //  -----  -----  -----  -----  ---------------------
            //  65     90     104    180    Ljava/io/IOException;
            //  65     90     180    248    Ljava/lang/Throwable;
            //  65     90     248    264    Any
            //  104    166    248    264    Any
            //  180    248    248    264    Any
            //  248    250    248    264    Any
            //  51     266    276    288    Any
            //  276    278    276    288    Any
            // 
            // The error that occurred was:
            // 
            // java.lang.NullPointerException
            // 
            throw new IllegalStateException("An error occurred while decompiling this method.");
        }
    }
    
    @Metadata(mv = { 1, 8, 0 }, k = 1, xi = 48, d1 = { "\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\t" }, d2 = { "Lru/elementcraft/commons/__libraries__/okhttp3/internal/connection/RealCall$CallReference;", "Ljava/lang/ref/WeakReference;", "Lru/elementcraft/commons/__libraries__/okhttp3/internal/connection/RealCall;", "referent", "callStackTrace", "", "(Lokhttp3/internal/connection/RealCall;Ljava/lang/Object;)V", "getCallStackTrace", "()Ljava/lang/Object;", "okhttp" })
    public static final class CallReference extends WeakReference<RealCall>
    {
        @Nullable
        private final Object callStackTrace;
        
        public CallReference(@NotNull final RealCall referent, @Nullable final Object callStackTrace) {
            Intrinsics.checkNotNullParameter(referent, "referent");
            super(referent);
            this.callStackTrace = callStackTrace;
        }
        
        @Nullable
        public final Object getCallStackTrace() {
            return this.callStackTrace;
        }
    }
}
