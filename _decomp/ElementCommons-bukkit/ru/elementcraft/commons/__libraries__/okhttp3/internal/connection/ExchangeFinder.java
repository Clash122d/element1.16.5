// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.okhttp3.internal.connection;

import ru.elementcraft.commons.__libraries__.okhttp3.HttpUrl;
import ru.elementcraft.commons.__libraries__.okhttp3.internal.http2.ConnectionShutdownException;
import ru.elementcraft.commons.__libraries__.okhttp3.internal.http2.ErrorCode;
import ru.elementcraft.commons.__libraries__.okhttp3.internal.http2.StreamResetException;
import java.util.List;
import ru.elementcraft.commons.__libraries__.okhttp3.Connection;
import ru.elementcraft.commons.__libraries__.okhttp3.Call;
import java.net.Socket;
import ru.elementcraft.commons.__libraries__.okhttp3.internal.Util;
import kotlin.Unit;
import java.io.IOException;
import ru.elementcraft.commons.__libraries__.okhttp3.internal.http.ExchangeCodec;
import ru.elementcraft.commons.__libraries__.okhttp3.internal.http.RealInterceptorChain;
import ru.elementcraft.commons.__libraries__.okhttp3.OkHttpClient;
import kotlin.jvm.internal.Intrinsics;
import ru.elementcraft.commons.__libraries__.okhttp3.Route;
import org.jetbrains.annotations.Nullable;
import ru.elementcraft.commons.__libraries__.okhttp3.EventListener;
import ru.elementcraft.commons.__libraries__.okhttp3.Address;
import org.jetbrains.annotations.NotNull;
import kotlin.Metadata;

@Metadata(mv = { 1, 8, 0 }, k = 1, xi = 48, d1 = { "\u0000r\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJ\u0016\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001cJ0\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u000e2\u0006\u0010 \u001a\u00020\u000e2\u0006\u0010!\u001a\u00020\u000e2\u0006\u0010\"\u001a\u00020\u000e2\u0006\u0010#\u001a\u00020$H\u0002J8\u0010%\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u000e2\u0006\u0010 \u001a\u00020\u000e2\u0006\u0010!\u001a\u00020\u000e2\u0006\u0010\"\u001a\u00020\u000e2\u0006\u0010#\u001a\u00020$2\u0006\u0010&\u001a\u00020$H\u0002J\u0006\u0010'\u001a\u00020$J\n\u0010(\u001a\u0004\u0018\u00010\u0010H\u0002J\u000e\u0010)\u001a\u00020$2\u0006\u0010*\u001a\u00020+J\u000e\u0010,\u001a\u00020-2\u0006\u0010.\u001a\u00020/R\u0014\u0010\u0004\u001a\u00020\u0005X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0016X\u0082\u000e¢\u0006\u0002\n\u0000¨\u00060" }, d2 = { "Lru/elementcraft/commons/__libraries__/okhttp3/internal/connection/ExchangeFinder;", "", "connectionPool", "Lru/elementcraft/commons/__libraries__/okhttp3/internal/connection/RealConnectionPool;", "address", "Lru/elementcraft/commons/__libraries__/okhttp3/Address;", "call", "Lru/elementcraft/commons/__libraries__/okhttp3/internal/connection/RealCall;", "eventListener", "Lru/elementcraft/commons/__libraries__/okhttp3/EventListener;", "(Lokhttp3/internal/connection/RealConnectionPool;Lokhttp3/Address;Lokhttp3/internal/connection/RealCall;Lokhttp3/EventListener;)V", "getAddress$okhttp", "()Lokhttp3/Address;", "connectionShutdownCount", "", "nextRouteToTry", "Lru/elementcraft/commons/__libraries__/okhttp3/Route;", "otherFailureCount", "refusedStreamCount", "routeSelection", "Lru/elementcraft/commons/__libraries__/okhttp3/internal/connection/RouteSelector$Selection;", "routeSelector", "Lru/elementcraft/commons/__libraries__/okhttp3/internal/connection/RouteSelector;", "find", "Lru/elementcraft/commons/__libraries__/okhttp3/internal/http/ExchangeCodec;", "client", "Lru/elementcraft/commons/__libraries__/okhttp3/OkHttpClient;", "chain", "Lru/elementcraft/commons/__libraries__/okhttp3/internal/http/RealInterceptorChain;", "findConnection", "Lru/elementcraft/commons/__libraries__/okhttp3/internal/connection/RealConnection;", "connectTimeout", "readTimeout", "writeTimeout", "pingIntervalMillis", "connectionRetryEnabled", "", "findHealthyConnection", "doExtensiveHealthChecks", "retryAfterFailure", "retryRoute", "sameHostAndPort", "url", "Lru/elementcraft/commons/__libraries__/okhttp3/HttpUrl;", "trackFailure", "", "e", "Ljava/io/IOException;", "okhttp" })
public final class ExchangeFinder
{
    @NotNull
    private final RealConnectionPool connectionPool;
    @NotNull
    private final Address address;
    @NotNull
    private final RealCall call;
    @NotNull
    private final EventListener eventListener;
    @Nullable
    private RouteSelector.Selection routeSelection;
    @Nullable
    private RouteSelector routeSelector;
    private int refusedStreamCount;
    private int connectionShutdownCount;
    private int otherFailureCount;
    @Nullable
    private Route nextRouteToTry;
    
    public ExchangeFinder(@NotNull final RealConnectionPool connectionPool, @NotNull final Address address, @NotNull final RealCall call, @NotNull final EventListener eventListener) {
        Intrinsics.checkNotNullParameter(connectionPool, "connectionPool");
        Intrinsics.checkNotNullParameter(address, "address");
        Intrinsics.checkNotNullParameter(call, "call");
        Intrinsics.checkNotNullParameter(eventListener, "eventListener");
        this.connectionPool = connectionPool;
        this.address = address;
        this.call = call;
        this.eventListener = eventListener;
    }
    
    @NotNull
    public final Address getAddress$okhttp() {
        return this.address;
    }
    
    @NotNull
    public final ExchangeCodec find(@NotNull final OkHttpClient client, @NotNull final RealInterceptorChain chain) {
        Intrinsics.checkNotNullParameter(client, "client");
        Intrinsics.checkNotNullParameter(chain, "chain");
        try {
            final RealConnection resultConnection = this.findHealthyConnection(chain.getConnectTimeoutMillis$okhttp(), chain.getReadTimeoutMillis$okhttp(), chain.getWriteTimeoutMillis$okhttp(), client.pingIntervalMillis(), client.retryOnConnectionFailure(), !Intrinsics.areEqual(chain.getRequest$okhttp().method(), "GET"));
            return resultConnection.newCodec$okhttp(client, chain);
        }
        catch (final RouteException e) {
            this.trackFailure(e.getLastConnectException());
            throw e;
        }
        catch (final IOException e2) {
            this.trackFailure(e2);
            throw new RouteException(e2);
        }
    }
    
    private final RealConnection findHealthyConnection(final int connectTimeout, final int readTimeout, final int writeTimeout, final int pingIntervalMillis, final boolean connectionRetryEnabled, final boolean doExtensiveHealthChecks) throws IOException {
        while (true) {
            final RealConnection candidate = this.findConnection(connectTimeout, readTimeout, writeTimeout, pingIntervalMillis, connectionRetryEnabled);
            if (candidate.isHealthy(doExtensiveHealthChecks)) {
                return candidate;
            }
            candidate.noNewExchanges$okhttp();
            if (this.nextRouteToTry != null) {
                continue;
            }
            final RouteSelector.Selection routeSelection = this.routeSelection;
            final boolean routesLeft = routeSelection == null || routeSelection.hasNext();
            if (routesLeft) {
                continue;
            }
            final RouteSelector routeSelector = this.routeSelector;
            final boolean routesSelectionLeft = routeSelector == null || routeSelector.hasNext();
            if (!routesSelectionLeft) {
                throw new IOException("exhausted all routes");
            }
        }
    }
    
    private final RealConnection findConnection(final int connectTimeout, final int readTimeout, final int writeTimeout, final int pingIntervalMillis, final boolean connectionRetryEnabled) throws IOException {
        if (this.call.isCanceled()) {
            throw new IOException("Canceled");
        }
        final RealConnection callConnection = this.call.getConnection();
        if (callConnection != null) {
            Object toClose = null;
            synchronized (callConnection) {
                final int n = 0;
                if (callConnection.getNoNewExchanges() || !this.sameHostAndPort(callConnection.route().address().url())) {
                    toClose = this.call.releaseConnectionNoEvents$okhttp();
                }
                final Unit instance = Unit.INSTANCE;
            }
            if (this.call.getConnection() != null) {
                if (toClose != null) {
                    throw new IllegalStateException("Check failed.".toString());
                }
                return callConnection;
            }
            else {
                final Object $this$closeQuietly = toClose;
                if ($this$closeQuietly != null) {
                    Util.closeQuietly((Socket)$this$closeQuietly);
                }
                this.eventListener.connectionReleased(this.call, callConnection);
            }
        }
        this.refusedStreamCount = 0;
        this.connectionShutdownCount = 0;
        this.otherFailureCount = 0;
        if (this.connectionPool.callAcquirePooledConnection(this.address, this.call, null, false)) {
            final RealConnection connection = this.call.getConnection();
            Intrinsics.checkNotNull(connection);
            final RealConnection result = connection;
            this.eventListener.connectionAcquired(this.call, result);
            return result;
        }
        List routes = null;
        Route route = null;
        Label_0476: {
            if (this.nextRouteToTry != null) {
                routes = null;
                final Route nextRouteToTry = this.nextRouteToTry;
                Intrinsics.checkNotNull(nextRouteToTry);
                route = nextRouteToTry;
                this.nextRouteToTry = null;
            }
            else {
                if (this.routeSelection != null) {
                    final RouteSelector.Selection routeSelection = this.routeSelection;
                    Intrinsics.checkNotNull(routeSelection);
                    if (routeSelection.hasNext()) {
                        routes = null;
                        final RouteSelector.Selection routeSelection2 = this.routeSelection;
                        Intrinsics.checkNotNull(routeSelection2);
                        route = routeSelection2.next();
                        break Label_0476;
                    }
                }
                RouteSelector localRouteSelector = this.routeSelector;
                if (localRouteSelector == null) {
                    localRouteSelector = new RouteSelector(this.address, this.call.getClient().getRouteDatabase(), this.call, this.eventListener);
                    this.routeSelector = localRouteSelector;
                }
                final RouteSelector.Selection localRouteSelection = localRouteSelector.next();
                this.routeSelection = localRouteSelection;
                routes = localRouteSelection.getRoutes();
                if (this.call.isCanceled()) {
                    throw new IOException("Canceled");
                }
                if (this.connectionPool.callAcquirePooledConnection(this.address, this.call, routes, false)) {
                    final RealConnection connection2 = this.call.getConnection();
                    Intrinsics.checkNotNull(connection2);
                    final RealConnection result2 = connection2;
                    this.eventListener.connectionAcquired(this.call, result2);
                    return result2;
                }
                route = localRouteSelection.next();
            }
        }
        final RealConnection newConnection = new RealConnection(this.connectionPool, route);
        this.call.setConnectionToCancel(newConnection);
        try {
            newConnection.connect(connectTimeout, readTimeout, writeTimeout, pingIntervalMillis, connectionRetryEnabled, this.call, this.eventListener);
        }
        finally {
            this.call.setConnectionToCancel(null);
        }
        this.call.getClient().getRouteDatabase().connected(newConnection.route());
        if (this.connectionPool.callAcquirePooledConnection(this.address, this.call, routes, true)) {
            final RealConnection connection3 = this.call.getConnection();
            Intrinsics.checkNotNull(connection3);
            final RealConnection result3 = connection3;
            this.nextRouteToTry = route;
            Util.closeQuietly(newConnection.socket());
            this.eventListener.connectionAcquired(this.call, result3);
            return result3;
        }
        synchronized (newConnection) {
            final int n2 = 0;
            this.connectionPool.put(newConnection);
            this.call.acquireConnectionNoEvents(newConnection);
            final Unit instance2 = Unit.INSTANCE;
        }
        this.eventListener.connectionAcquired(this.call, newConnection);
        return newConnection;
    }
    
    public final void trackFailure(@NotNull final IOException e) {
        Intrinsics.checkNotNullParameter(e, "e");
        this.nextRouteToTry = null;
        if (e instanceof StreamResetException && ((StreamResetException)e).errorCode == ErrorCode.REFUSED_STREAM) {
            ++this.refusedStreamCount;
        }
        else if (e instanceof ConnectionShutdownException) {
            ++this.connectionShutdownCount;
        }
        else {
            ++this.otherFailureCount;
        }
    }
    
    public final boolean retryAfterFailure() {
        if (this.refusedStreamCount == 0 && this.connectionShutdownCount == 0 && this.otherFailureCount == 0) {
            return false;
        }
        if (this.nextRouteToTry != null) {
            return true;
        }
        final Route retryRoute = this.retryRoute();
        if (retryRoute != null) {
            this.nextRouteToTry = retryRoute;
            return true;
        }
        final RouteSelector.Selection routeSelection = this.routeSelection;
        if (routeSelection != null && routeSelection.hasNext()) {
            return true;
        }
        final RouteSelector routeSelector = this.routeSelector;
        if (routeSelector == null) {
            return true;
        }
        final RouteSelector localRouteSelector = routeSelector;
        return localRouteSelector.hasNext();
    }
    
    private final Route retryRoute() {
        if (this.refusedStreamCount > 1 || this.connectionShutdownCount > 1 || this.otherFailureCount > 0) {
            return null;
        }
        final RealConnection connection2 = this.call.getConnection();
        if (connection2 == null) {
            return null;
        }
        final RealConnection connection = connection2;
        synchronized (connection) {
            final int n = 0;
            if (connection.getRouteFailureCount$okhttp() != 0) {
                return null;
            }
            if (!Util.canReuseConnectionFor(connection.route().address().url(), this.address.url())) {
                return null;
            }
            return connection.route();
        }
    }
    
    public final boolean sameHostAndPort(@NotNull final HttpUrl url) {
        Intrinsics.checkNotNullParameter(url, "url");
        final HttpUrl routeUrl = this.address.url();
        return url.port() == routeUrl.port() && Intrinsics.areEqual(url.host(), routeUrl.host());
    }
}
