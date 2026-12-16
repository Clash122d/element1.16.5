// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.okhttp3.internal.authenticator;

import java.net.InetAddress;
import java.io.IOException;
import java.net.PasswordAuthentication;
import java.net.SocketAddress;
import ru.elementcraft.commons.__libraries__.okhttp3.Address;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.okhttp3.HttpUrl;
import java.util.List;
import ru.elementcraft.commons.__libraries__.okhttp3.Credentials;
import java.net.InetSocketAddress;
import ru.elementcraft.commons.__libraries__.okhttp3.Challenge;
import java.net.Proxy;
import ru.elementcraft.commons.__libraries__.okhttp3.Request;
import ru.elementcraft.commons.__libraries__.okhttp3.Response;
import org.jetbrains.annotations.Nullable;
import ru.elementcraft.commons.__libraries__.okhttp3.Route;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import ru.elementcraft.commons.__libraries__.okhttp3.Dns;
import kotlin.Metadata;
import ru.elementcraft.commons.__libraries__.okhttp3.Authenticator;

@Metadata(mv = { 1, 8, 0 }, k = 1, xi = 48, d1 = { "\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\b2\u0006\u0010\t\u001a\u00020\nH\u0016J\u001c\u0010\u000b\u001a\u00020\f*\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0003H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0011" }, d2 = { "Lru/elementcraft/commons/__libraries__/okhttp3/internal/authenticator/JavaNetAuthenticator;", "Lru/elementcraft/commons/__libraries__/okhttp3/Authenticator;", "defaultDns", "Lru/elementcraft/commons/__libraries__/okhttp3/Dns;", "(Lokhttp3/Dns;)V", "authenticate", "Lru/elementcraft/commons/__libraries__/okhttp3/Request;", "route", "Lru/elementcraft/commons/__libraries__/okhttp3/Route;", "response", "Lru/elementcraft/commons/__libraries__/okhttp3/Response;", "connectToInetAddress", "Ljava/net/InetAddress;", "Ljava/net/Proxy;", "url", "Lru/elementcraft/commons/__libraries__/okhttp3/HttpUrl;", "dns", "okhttp" })
public final class JavaNetAuthenticator implements Authenticator
{
    @NotNull
    private final Dns defaultDns;
    
    public JavaNetAuthenticator(@NotNull final Dns defaultDns) {
        Intrinsics.checkNotNullParameter(defaultDns, "defaultDns");
        this.defaultDns = defaultDns;
    }
    
    @Nullable
    @Override
    public Request authenticate(@Nullable final Route route, @NotNull final Response response) throws IOException {
        Intrinsics.checkNotNullParameter(response, "response");
        final List challenges = response.challenges();
        final Request request = response.request();
        final HttpUrl url = request.url();
        final boolean proxyAuthorization = response.code() == 407;
        Proxy proxy2;
        if (route == null || (proxy2 = route.proxy()) == null) {
            proxy2 = Proxy.NO_PROXY;
        }
        final Proxy proxy = proxy2;
        for (final Challenge challenge : challenges) {
            if (!StringsKt__StringsJVMKt.equals("Basic", challenge.scheme(), true)) {
                continue;
            }
            Dns dns2 = null;
            Label_0130: {
                if (route != null) {
                    final Address address = route.address();
                    if (address != null && (dns2 = address.dns()) != null) {
                        break Label_0130;
                    }
                }
                dns2 = this.defaultDns;
            }
            final Dns dns = dns2;
            PasswordAuthentication passwordAuthentication;
            if (proxyAuthorization) {
                final SocketAddress address2 = proxy.address();
                Intrinsics.checkNotNull(address2, "null cannot be cast to non-null type java.net.InetSocketAddress");
                final InetSocketAddress proxyAddress = (InetSocketAddress)address2;
                final String hostName = proxyAddress.getHostName();
                Intrinsics.checkNotNullExpressionValue(proxy, "proxy");
                passwordAuthentication = java.net.Authenticator.requestPasswordAuthentication(hostName, this.connectToInetAddress(proxy, url, dns), proxyAddress.getPort(), url.scheme(), challenge.realm(), challenge.scheme(), url.url(), java.net.Authenticator.RequestorType.PROXY);
            }
            else {
                final String host = url.host();
                Intrinsics.checkNotNullExpressionValue(proxy, "proxy");
                passwordAuthentication = java.net.Authenticator.requestPasswordAuthentication(host, this.connectToInetAddress(proxy, url, dns), url.port(), url.scheme(), challenge.realm(), challenge.scheme(), url.url(), java.net.Authenticator.RequestorType.SERVER);
            }
            final PasswordAuthentication auth = passwordAuthentication;
            if (auth != null) {
                final String credentialHeader = proxyAuthorization ? "Proxy-Authorization" : "Authorization";
                final String userName = auth.getUserName();
                Intrinsics.checkNotNullExpressionValue(userName, "auth.userName");
                final char[] password = auth.getPassword();
                Intrinsics.checkNotNullExpressionValue(password, "auth.password");
                final String credential = Credentials.basic(userName, new String(password), challenge.charset());
                return request.newBuilder().header(credentialHeader, credential).build();
            }
        }
        return null;
    }
    
    private final InetAddress connectToInetAddress(final Proxy $this$connectToInetAddress, final HttpUrl url, final Dns dns) throws IOException {
        final Proxy.Type type = $this$connectToInetAddress.type();
        InetAddress address;
        if (((type == null) ? -1 : WhenMappings.$EnumSwitchMapping$0[type.ordinal()]) == 1) {
            address = CollectionsKt___CollectionsKt.first((List<? extends InetAddress>)dns.lookup(url.host()));
        }
        else {
            final SocketAddress address2 = $this$connectToInetAddress.address();
            Intrinsics.checkNotNull(address2, "null cannot be cast to non-null type java.net.InetSocketAddress");
            Intrinsics.checkNotNullExpressionValue(address = ((InetSocketAddress)address2).getAddress(), "address() as InetSocketAddress).address");
        }
        return address;
    }
    
    public JavaNetAuthenticator() {
        this(null, 1, null);
    }
}
