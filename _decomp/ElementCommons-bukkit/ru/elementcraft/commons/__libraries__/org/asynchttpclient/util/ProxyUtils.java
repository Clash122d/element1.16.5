// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.asynchttpclient.util;

import org.slf4j.LoggerFactory;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.uri.Uri;
import java.util.Iterator;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.net.ProxySelector;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.Realm;
import java.util.List;
import java.util.Collection;
import java.util.ArrayList;
import java.util.Arrays;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.Dsl;
import java.util.Properties;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.proxy.ProxyServerSelector;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.proxy.ProxyServer;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.Request;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.AsyncHttpClientConfig;
import org.slf4j.Logger;

public final class ProxyUtils
{
    public static final String PROXY_HOST = "http.proxyHost";
    public static final String PROXY_PORT = "http.proxyPort";
    public static final String PROXY_NONPROXYHOSTS = "http.nonProxyHosts";
    private static final Logger logger;
    private static final String PROPERTY_PREFIX = "ru.elementcraft.commons.__libraries__.org.asynchttpclient.AsyncHttpClientConfig.proxy.";
    private static final String PROXY_USER = "ru.elementcraft.commons.__libraries__.org.asynchttpclient.AsyncHttpClientConfig.proxy.user";
    private static final String PROXY_PASSWORD = "ru.elementcraft.commons.__libraries__.org.asynchttpclient.AsyncHttpClientConfig.proxy.password";
    
    private ProxyUtils() {
    }
    
    public static ProxyServer getProxyServer(final AsyncHttpClientConfig config, final Request request) {
        ProxyServer proxyServer = request.getProxyServer();
        if (proxyServer == null) {
            final ProxyServerSelector selector = config.getProxyServerSelector();
            if (selector != null) {
                proxyServer = selector.select(request.getUri());
            }
        }
        return (proxyServer != null && !proxyServer.isIgnoredForHost(request.getUri().getHost())) ? proxyServer : null;
    }
    
    public static ProxyServerSelector createProxyServerSelector(final Properties properties) {
        final String host = properties.getProperty("http.proxyHost");
        if (host != null) {
            final int port = Integer.valueOf(properties.getProperty("http.proxyPort", "80"));
            final String principal = properties.getProperty("ru.elementcraft.commons.__libraries__.org.asynchttpclient.AsyncHttpClientConfig.proxy.user");
            final String password = properties.getProperty("ru.elementcraft.commons.__libraries__.org.asynchttpclient.AsyncHttpClientConfig.proxy.password");
            Realm realm = null;
            if (principal != null) {
                realm = Dsl.basicAuthRealm(principal, password).build();
            }
            final ProxyServer.Builder proxyServer = Dsl.proxyServer(host, port).setRealm(realm);
            final String nonProxyHosts = properties.getProperty("http.nonProxyHosts");
            if (nonProxyHosts != null) {
                proxyServer.setNonProxyHosts(new ArrayList<String>(Arrays.asList(nonProxyHosts.split("\\|"))));
            }
            final ProxyServer proxy = proxyServer.build();
            return uri -> proxy;
        }
        return ProxyServerSelector.NO_PROXY_SELECTOR;
    }
    
    public static ProxyServerSelector getJdkDefaultProxyServerSelector() {
        return createProxyServerSelector(ProxySelector.getDefault());
    }
    
    private static ProxyServerSelector createProxyServerSelector(final ProxySelector proxySelector) {
        return uri -> {
            try {
                final URI javaUri = uri.toJavaNetURI();
                final List<Proxy> proxies = proxySelector.select(javaUri);
                if (proxies != null) {
                    proxies.iterator();
                    final Iterator iterator;
                    while (iterator.hasNext()) {
                        final Proxy proxy = iterator.next();
                        switch (proxy.type()) {
                            case HTTP: {
                                if (!(proxy.address() instanceof InetSocketAddress)) {
                                    ProxyUtils.logger.warn("Don't know how to connect to address " + proxy.address());
                                    return null;
                                }
                                else {
                                    final InetSocketAddress address = (InetSocketAddress)proxy.address();
                                    return Dsl.proxyServer(address.getHostString(), address.getPort()).build();
                                }
                                break;
                            }
                            case DIRECT: {
                                return null;
                            }
                            default: {
                                ProxyUtils.logger.warn("ProxySelector returned proxy type that we don't know how to use: " + proxy.type());
                                continue;
                            }
                        }
                    }
                }
                return null;
            }
            catch (final URISyntaxException e) {
                ProxyUtils.logger.warn(uri + " couldn't be turned into a java.net.URI", (Throwable)e);
                return null;
            }
        };
    }
    
    static {
        logger = LoggerFactory.getLogger((Class)ProxyUtils.class);
    }
}
