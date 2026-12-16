// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.okhttp3.internal.http;

import java.io.IOException;
import ru.elementcraft.commons.__libraries__.okhttp3.Response;
import ru.elementcraft.commons.__libraries__.okhttp3.Call;
import ru.elementcraft.commons.__libraries__.okhttp3.internal.Util;
import java.util.concurrent.TimeUnit;
import ru.elementcraft.commons.__libraries__.okhttp3.Connection;
import kotlin.jvm.internal.Intrinsics;
import ru.elementcraft.commons.__libraries__.okhttp3.Request;
import org.jetbrains.annotations.Nullable;
import ru.elementcraft.commons.__libraries__.okhttp3.internal.connection.Exchange;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import ru.elementcraft.commons.__libraries__.okhttp3.internal.connection.RealCall;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.Metadata;
import ru.elementcraft.commons.__libraries__.okhttp3.Interceptor;

@Metadata(mv = { 1, 8, 0 }, k = 1, xi = 48, d1 = { "\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001BM\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\b\u0012\u0006\u0010\u000e\u001a\u00020\b\u0012\u0006\u0010\u000f\u001a\u00020\b¢\u0006\u0002\u0010\u0010J\b\u0010\u0002\u001a\u00020\u001cH\u0016J\b\u0010\r\u001a\u00020\bH\u0016J\n\u0010\u001d\u001a\u0004\u0018\u00010\u001eH\u0016JK\u0010\u001f\u001a\u00020\u00002\b\b\u0002\u0010\u0007\u001a\u00020\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\b2\b\b\u0002\u0010\u000e\u001a\u00020\b2\b\b\u0002\u0010\u000f\u001a\u00020\bH\u0000¢\u0006\u0002\b J\u0010\u0010!\u001a\u00020\"2\u0006\u0010\u000b\u001a\u00020\fH\u0016J\b\u0010\u000e\u001a\u00020\bH\u0016J\b\u0010\u000b\u001a\u00020\fH\u0016J\u0018\u0010#\u001a\u00020\u00012\u0006\u0010$\u001a\u00020\b2\u0006\u0010%\u001a\u00020&H\u0016J\u0018\u0010'\u001a\u00020\u00012\u0006\u0010$\u001a\u00020\b2\u0006\u0010%\u001a\u00020&H\u0016J\u0018\u0010(\u001a\u00020\u00012\u0006\u0010$\u001a\u00020\b2\u0006\u0010%\u001a\u00020&H\u0016J\b\u0010\u000f\u001a\u00020\bH\u0016R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u000e\u0010\u0013\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\r\u001a\u00020\bX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0016\u0010\t\u001a\u0004\u0018\u00010\nX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000e\u001a\u00020\bX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0015R\u0014\u0010\u000b\u001a\u00020\fX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0014\u0010\u000f\u001a\u00020\bX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0015¨\u0006)" }, d2 = { "Lru/elementcraft/commons/__libraries__/okhttp3/internal/http/RealInterceptorChain;", "Lru/elementcraft/commons/__libraries__/okhttp3/Interceptor$Chain;", "call", "Lru/elementcraft/commons/__libraries__/okhttp3/internal/connection/RealCall;", "interceptors", "", "Lru/elementcraft/commons/__libraries__/okhttp3/Interceptor;", "index", "", "exchange", "Lru/elementcraft/commons/__libraries__/okhttp3/internal/connection/Exchange;", "request", "Lru/elementcraft/commons/__libraries__/okhttp3/Request;", "connectTimeoutMillis", "readTimeoutMillis", "writeTimeoutMillis", "(Lokhttp3/internal/connection/RealCall;Ljava/util/List;ILokhttp3/internal/connection/Exchange;Lokhttp3/Request;III)V", "getCall$okhttp", "()Lokhttp3/internal/connection/RealCall;", "calls", "getConnectTimeoutMillis$okhttp", "()I", "getExchange$okhttp", "()Lokhttp3/internal/connection/Exchange;", "getReadTimeoutMillis$okhttp", "getRequest$okhttp", "()Lokhttp3/Request;", "getWriteTimeoutMillis$okhttp", "Lru/elementcraft/commons/__libraries__/okhttp3/Call;", "connection", "Lru/elementcraft/commons/__libraries__/okhttp3/Connection;", "copy", "copy$okhttp", "proceed", "Lru/elementcraft/commons/__libraries__/okhttp3/Response;", "withConnectTimeout", "timeout", "unit", "Ljava/util/concurrent/TimeUnit;", "withReadTimeout", "withWriteTimeout", "okhttp" })
@SourceDebugExtension({ "SMAP\nRealInterceptorChain.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RealInterceptorChain.kt\nokhttp3/internal/http/RealInterceptorChain\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,123:1\n1#2:124\n*E\n" })
public final class RealInterceptorChain implements Interceptor.Chain
{
    @NotNull
    private final RealCall call;
    @NotNull
    private final List<Interceptor> interceptors;
    private final int index;
    @Nullable
    private final Exchange exchange;
    @NotNull
    private final Request request;
    private final int connectTimeoutMillis;
    private final int readTimeoutMillis;
    private final int writeTimeoutMillis;
    private int calls;
    
    public RealInterceptorChain(@NotNull final RealCall call, @NotNull final List<? extends Interceptor> interceptors, final int index, @Nullable final Exchange exchange, @NotNull final Request request, final int connectTimeoutMillis, final int readTimeoutMillis, final int writeTimeoutMillis) {
        Intrinsics.checkNotNullParameter(call, "call");
        Intrinsics.checkNotNullParameter(interceptors, "interceptors");
        Intrinsics.checkNotNullParameter(request, "request");
        this.call = call;
        this.interceptors = (List<Interceptor>)interceptors;
        this.index = index;
        this.exchange = exchange;
        this.request = request;
        this.connectTimeoutMillis = connectTimeoutMillis;
        this.readTimeoutMillis = readTimeoutMillis;
        this.writeTimeoutMillis = writeTimeoutMillis;
    }
    
    @NotNull
    public final RealCall getCall$okhttp() {
        return this.call;
    }
    
    @Nullable
    public final Exchange getExchange$okhttp() {
        return this.exchange;
    }
    
    @NotNull
    public final Request getRequest$okhttp() {
        return this.request;
    }
    
    public final int getConnectTimeoutMillis$okhttp() {
        return this.connectTimeoutMillis;
    }
    
    public final int getReadTimeoutMillis$okhttp() {
        return this.readTimeoutMillis;
    }
    
    public final int getWriteTimeoutMillis$okhttp() {
        return this.writeTimeoutMillis;
    }
    
    @NotNull
    public final RealInterceptorChain copy$okhttp(final int index, @Nullable final Exchange exchange, @NotNull final Request request, final int connectTimeoutMillis, final int readTimeoutMillis, final int writeTimeoutMillis) {
        Intrinsics.checkNotNullParameter(request, "request");
        return new RealInterceptorChain(this.call, this.interceptors, index, exchange, request, connectTimeoutMillis, readTimeoutMillis, writeTimeoutMillis);
    }
    
    public static /* synthetic */ RealInterceptorChain copy$okhttp$default(final RealInterceptorChain realInterceptorChain, int index, Exchange exchange, Request request, int connectTimeoutMillis, int readTimeoutMillis, int writeTimeoutMillis, final int n, final Object o) {
        if ((n & 0x1) != 0x0) {
            index = realInterceptorChain.index;
        }
        if ((n & 0x2) != 0x0) {
            exchange = realInterceptorChain.exchange;
        }
        if ((n & 0x4) != 0x0) {
            request = realInterceptorChain.request;
        }
        if ((n & 0x8) != 0x0) {
            connectTimeoutMillis = realInterceptorChain.connectTimeoutMillis;
        }
        if ((n & 0x10) != 0x0) {
            readTimeoutMillis = realInterceptorChain.readTimeoutMillis;
        }
        if ((n & 0x20) != 0x0) {
            writeTimeoutMillis = realInterceptorChain.writeTimeoutMillis;
        }
        return realInterceptorChain.copy$okhttp(index, exchange, request, connectTimeoutMillis, readTimeoutMillis, writeTimeoutMillis);
    }
    
    @Nullable
    @Override
    public Connection connection() {
        final Exchange exchange = this.exchange;
        return (exchange != null) ? exchange.getConnection$okhttp() : null;
    }
    
    @Override
    public int connectTimeoutMillis() {
        return this.connectTimeoutMillis;
    }
    
    @NotNull
    @Override
    public Interceptor.Chain withConnectTimeout(final int timeout, @NotNull final TimeUnit unit) {
        Intrinsics.checkNotNullParameter(unit, "unit");
        if (this.exchange != null) {
            final int n = 0;
            throw new IllegalStateException("Timeouts can't be adjusted in a network interceptor".toString());
        }
        return copy$okhttp$default(this, 0, null, null, Util.checkDuration("connectTimeout", timeout, unit), 0, 0, 55, null);
    }
    
    @Override
    public int readTimeoutMillis() {
        return this.readTimeoutMillis;
    }
    
    @NotNull
    @Override
    public Interceptor.Chain withReadTimeout(final int timeout, @NotNull final TimeUnit unit) {
        Intrinsics.checkNotNullParameter(unit, "unit");
        if (this.exchange != null) {
            final int n = 0;
            throw new IllegalStateException("Timeouts can't be adjusted in a network interceptor".toString());
        }
        return copy$okhttp$default(this, 0, null, null, 0, Util.checkDuration("readTimeout", timeout, unit), 0, 47, null);
    }
    
    @Override
    public int writeTimeoutMillis() {
        return this.writeTimeoutMillis;
    }
    
    @NotNull
    @Override
    public Interceptor.Chain withWriteTimeout(final int timeout, @NotNull final TimeUnit unit) {
        Intrinsics.checkNotNullParameter(unit, "unit");
        if (this.exchange != null) {
            final int n = 0;
            throw new IllegalStateException("Timeouts can't be adjusted in a network interceptor".toString());
        }
        return copy$okhttp$default(this, 0, null, null, 0, 0, Util.checkDuration("writeTimeout", timeout, unit), 31, null);
    }
    
    @NotNull
    @Override
    public Call call() {
        return this.call;
    }
    
    @NotNull
    @Override
    public Request request() {
        return this.request;
    }
    
    @NotNull
    @Override
    public Response proceed(@NotNull final Request request) throws IOException {
        Intrinsics.checkNotNullParameter(request, "request");
        if (this.index >= this.interceptors.size()) {
            throw new IllegalStateException("Check failed.".toString());
        }
        ++this.calls;
        if (this.exchange != null) {
            if (!this.exchange.getFinder$okhttp().sameHostAndPort(request.url())) {
                final int n = 0;
                throw new IllegalStateException(("network interceptor " + this.interceptors.get(this.index - 1) + " must retain the same host and port").toString());
            }
            if (this.calls != 1) {
                final int n2 = 0;
                throw new IllegalStateException(("network interceptor " + this.interceptors.get(this.index - 1) + " must call proceed() exactly once").toString());
            }
        }
        final RealInterceptorChain next = copy$okhttp$default(this, this.index + 1, null, request, 0, 0, 0, 58, null);
        final Interceptor interceptor = this.interceptors.get(this.index);
        final Response intercept = interceptor.intercept(next);
        if (intercept == null) {
            throw new NullPointerException("interceptor " + interceptor + " returned null");
        }
        final Response response = intercept;
        if (this.exchange != null && this.index + 1 < this.interceptors.size() && next.calls != 1) {
            final int n3 = 0;
            throw new IllegalStateException(("network interceptor " + interceptor + " must call proceed() exactly once").toString());
        }
        if (response.body() == null) {
            final int n4 = 0;
            throw new IllegalStateException(("interceptor " + interceptor + " returned a response with no body").toString());
        }
        return response;
    }
}
