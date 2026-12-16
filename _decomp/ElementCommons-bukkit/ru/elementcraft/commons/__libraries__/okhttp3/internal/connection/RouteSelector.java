// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.okhttp3.internal.connection;

import kotlin.jvm.internal.DefaultConstructorMarker;
import java.net.URI;
import java.net.SocketAddress;
import java.net.UnknownHostException;
import java.net.InetAddress;
import ru.elementcraft.commons.__libraries__.okhttp3.internal.Util;
import java.net.SocketException;
import ru.elementcraft.commons.__libraries__.okhttp3.HttpUrl;
import java.io.IOException;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.Collection;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import ru.elementcraft.commons.__libraries__.okhttp3.Route;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.util.List;
import ru.elementcraft.commons.__libraries__.okhttp3.EventListener;
import ru.elementcraft.commons.__libraries__.okhttp3.Call;
import ru.elementcraft.commons.__libraries__.okhttp3.Address;
import org.jetbrains.annotations.NotNull;
import kotlin.Metadata;

@Metadata(mv = { 1, 8, 0 }, k = 1, xi = 48, d1 = { "\u0000d\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 !2\u00020\u0001:\u0002!\"B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJ\t\u0010\u0015\u001a\u00020\u0016H\u0086\u0002J\b\u0010\u0017\u001a\u00020\u0016H\u0002J\t\u0010\u0018\u001a\u00020\u0019H\u0086\u0002J\b\u0010\u001a\u001a\u00020\u0014H\u0002J\u0010\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u0014H\u0002J\u001a\u0010\u001e\u001a\u00020\u001c2\u0006\u0010\u001f\u001a\u00020 2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0014H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00140\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006#" }, d2 = { "Lru/elementcraft/commons/__libraries__/okhttp3/internal/connection/RouteSelector;", "", "address", "Lru/elementcraft/commons/__libraries__/okhttp3/Address;", "routeDatabase", "Lru/elementcraft/commons/__libraries__/okhttp3/internal/connection/RouteDatabase;", "call", "Lru/elementcraft/commons/__libraries__/okhttp3/Call;", "eventListener", "Lru/elementcraft/commons/__libraries__/okhttp3/EventListener;", "(Lokhttp3/Address;Lokhttp3/internal/connection/RouteDatabase;Lokhttp3/Call;Lokhttp3/EventListener;)V", "inetSocketAddresses", "", "Ljava/net/InetSocketAddress;", "nextProxyIndex", "", "postponedRoutes", "", "Lru/elementcraft/commons/__libraries__/okhttp3/Route;", "proxies", "Ljava/net/Proxy;", "hasNext", "", "hasNextProxy", "next", "Lru/elementcraft/commons/__libraries__/okhttp3/internal/connection/RouteSelector$Selection;", "nextProxy", "resetNextInetSocketAddress", "", "proxy", "resetNextProxy", "url", "Lru/elementcraft/commons/__libraries__/okhttp3/HttpUrl;", "Companion", "Selection", "okhttp" })
public final class RouteSelector
{
    @NotNull
    public static final Companion Companion;
    @NotNull
    private final Address address;
    @NotNull
    private final RouteDatabase routeDatabase;
    @NotNull
    private final Call call;
    @NotNull
    private final EventListener eventListener;
    @NotNull
    private List<? extends Proxy> proxies;
    private int nextProxyIndex;
    @NotNull
    private List<? extends InetSocketAddress> inetSocketAddresses;
    @NotNull
    private final List<Route> postponedRoutes;
    
    public RouteSelector(@NotNull final Address address, @NotNull final RouteDatabase routeDatabase, @NotNull final Call call, @NotNull final EventListener eventListener) {
        Intrinsics.checkNotNullParameter(address, "address");
        Intrinsics.checkNotNullParameter(routeDatabase, "routeDatabase");
        Intrinsics.checkNotNullParameter(call, "call");
        Intrinsics.checkNotNullParameter(eventListener, "eventListener");
        this.address = address;
        this.routeDatabase = routeDatabase;
        this.call = call;
        this.eventListener = eventListener;
        this.proxies = CollectionsKt__CollectionsKt.emptyList();
        this.inetSocketAddresses = CollectionsKt__CollectionsKt.emptyList();
        this.postponedRoutes = new ArrayList<Route>();
        this.resetNextProxy(this.address.url(), this.address.proxy());
    }
    
    public final boolean hasNext() {
        return this.hasNextProxy() || !this.postponedRoutes.isEmpty();
    }
    
    @NotNull
    public final Selection next() throws IOException {
        if (!this.hasNext()) {
            throw new NoSuchElementException();
        }
        final List routes = new ArrayList();
        while (this.hasNextProxy()) {
            final Proxy proxy = this.nextProxy();
            for (final InetSocketAddress inetSocketAddress : this.inetSocketAddresses) {
                final Route route = new Route(this.address, proxy, inetSocketAddress);
                if (this.routeDatabase.shouldPostpone(route)) {
                    this.postponedRoutes.add(route);
                }
                else {
                    routes.add(route);
                }
            }
            if (!routes.isEmpty()) {
                break;
            }
        }
        if (routes.isEmpty()) {
            CollectionsKt__MutableCollectionsKt.addAll((Collection<? super Object>)routes, (Iterable<?>)this.postponedRoutes);
            this.postponedRoutes.clear();
        }
        return new Selection(routes);
    }
    
    private final void resetNextProxy(final HttpUrl url, final Proxy proxy) {
        this.eventListener.proxySelectStart(this.call, url);
        this.proxies = resetNextProxy$selectProxies(proxy, url, this);
        this.nextProxyIndex = 0;
        this.eventListener.proxySelectEnd(this.call, url, (List<Proxy>)this.proxies);
    }
    
    private final boolean hasNextProxy() {
        return this.nextProxyIndex < this.proxies.size();
    }
    
    private final Proxy nextProxy() throws IOException {
        if (!this.hasNextProxy()) {
            throw new SocketException("No route to " + this.address.url().host() + "; exhausted proxy configurations: " + this.proxies);
        }
        final Proxy result = (Proxy)this.proxies.get(this.nextProxyIndex++);
        this.resetNextInetSocketAddress(result);
        return result;
    }
    
    private final void resetNextInetSocketAddress(final Proxy proxy) throws IOException {
        final List mutableInetSocketAddresses = new ArrayList();
        this.inetSocketAddresses = mutableInetSocketAddresses;
        String socketHost = null;
        int socketPort = 0;
        if (proxy.type() == Proxy.Type.DIRECT || proxy.type() == Proxy.Type.SOCKS) {
            socketHost = this.address.url().host();
            socketPort = this.address.url().port();
        }
        else {
            final SocketAddress proxyAddress = proxy.address();
            if (!(proxyAddress instanceof InetSocketAddress)) {
                final int n = 0;
                throw new IllegalArgumentException(("Proxy.address() is not an InetSocketAddress: " + proxyAddress.getClass()).toString());
            }
            final Companion companion = RouteSelector.Companion;
            Intrinsics.checkNotNullExpressionValue(proxyAddress, "proxyAddress");
            socketHost = companion.getSocketHost((InetSocketAddress)proxyAddress);
            socketPort = ((InetSocketAddress)proxyAddress).getPort();
        }
        if (1 > socketPort || socketPort >= 65536) {
            throw new SocketException("No route to " + socketHost + ':' + socketPort + "; port is out of range");
        }
        if (proxy.type() == Proxy.Type.SOCKS) {
            mutableInetSocketAddresses.add(InetSocketAddress.createUnresolved(socketHost, socketPort));
        }
        else {
            List<InetAddress> list;
            if (Util.canParseAsIpAddress(socketHost)) {
                list = CollectionsKt__CollectionsJVMKt.listOf(InetAddress.getByName(socketHost));
            }
            else {
                this.eventListener.dnsStart(this.call, socketHost);
                final List result = this.address.dns().lookup(socketHost);
                if (result.isEmpty()) {
                    throw new UnknownHostException(this.address.dns() + " returned no addresses for " + socketHost);
                }
                this.eventListener.dnsEnd(this.call, socketHost, result);
                list = result;
            }
            final List addresses = list;
            for (final InetAddress inetAddress : addresses) {
                mutableInetSocketAddresses.add(new InetSocketAddress(inetAddress, socketPort));
            }
        }
    }
    
    private static final List<Proxy> resetNextProxy$selectProxies(final Proxy $proxy, final HttpUrl $url, final RouteSelector this$0) {
        if ($proxy != null) {
            return CollectionsKt__CollectionsJVMKt.listOf($proxy);
        }
        final URI uri = $url.uri();
        if (uri.getHost() == null) {
            return Util.immutableListOf(Proxy.NO_PROXY);
        }
        final List proxiesOrNull = this$0.address.proxySelector().select(uri);
        final Collection collection = proxiesOrNull;
        if (collection == null || collection.isEmpty()) {
            return Util.immutableListOf(Proxy.NO_PROXY);
        }
        Intrinsics.checkNotNullExpressionValue(proxiesOrNull, "proxiesOrNull");
        return Util.toImmutableList((List<? extends Proxy>)proxiesOrNull);
    }
    
    static {
        Companion = new Companion(null);
    }
    
    @Metadata(mv = { 1, 8, 0 }, k = 1, xi = 48, d1 = { "\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0013\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0002\u0010\u0005J\t\u0010\n\u001a\u00020\u000bH\u0086\u0002J\t\u0010\f\u001a\u00020\u0004H\u0086\u0002R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\r" }, d2 = { "Lru/elementcraft/commons/__libraries__/okhttp3/internal/connection/RouteSelector$Selection;", "", "routes", "", "Lru/elementcraft/commons/__libraries__/okhttp3/Route;", "(Ljava/util/List;)V", "nextRouteIndex", "", "getRoutes", "()Ljava/util/List;", "hasNext", "", "next", "okhttp" })
    public static final class Selection
    {
        @NotNull
        private final List<Route> routes;
        private int nextRouteIndex;
        
        public Selection(@NotNull final List<Route> routes) {
            Intrinsics.checkNotNullParameter(routes, "routes");
            this.routes = routes;
        }
        
        @NotNull
        public final List<Route> getRoutes() {
            return this.routes;
        }
        
        public final boolean hasNext() {
            return this.nextRouteIndex < this.routes.size();
        }
        
        @NotNull
        public final Route next() {
            if (!this.hasNext()) {
                throw new NoSuchElementException();
            }
            return this.routes.get(this.nextRouteIndex++);
        }
    }
    
    @Metadata(mv = { 1, 8, 0 }, k = 1, xi = 48, d1 = { "\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0015\u0010\u0003\u001a\u00020\u0004*\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b" }, d2 = { "Lru/elementcraft/commons/__libraries__/okhttp3/internal/connection/RouteSelector$Companion;", "", "()V", "socketHost", "", "Ljava/net/InetSocketAddress;", "getSocketHost", "(Ljava/net/InetSocketAddress;)Ljava/lang/String;", "okhttp" })
    public static final class Companion
    {
        private Companion() {
        }
        
        @NotNull
        public final String getSocketHost(@NotNull final InetSocketAddress $this$socketHost) {
            Intrinsics.checkNotNullParameter($this$socketHost, "<this>");
            final InetAddress address2 = $this$socketHost.getAddress();
            if (address2 == null) {
                final String hostName = $this$socketHost.getHostName();
                Intrinsics.checkNotNullExpressionValue(hostName, "hostName");
                return hostName;
            }
            final InetAddress address = address2;
            final String hostAddress = address.getHostAddress();
            Intrinsics.checkNotNullExpressionValue(hostAddress, "address.hostAddress");
            return hostAddress;
        }
    }
}
