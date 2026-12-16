// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.asynchttpclient.proxy;

import java.util.Collections;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.util.MiscUtils;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.util.Assertions;
import io.netty.handler.codec.http.HttpHeaders;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.Request;
import java.util.function.Function;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.Realm;

public class ProxyServer
{
    private final String host;
    private final int port;
    private final int securedPort;
    private final Realm realm;
    private final List<String> nonProxyHosts;
    private final ProxyType proxyType;
    private final Function<Request, HttpHeaders> customHeaders;
    
    public ProxyServer(final String host, final int port, final int securedPort, final Realm realm, final List<String> nonProxyHosts, final ProxyType proxyType, final Function<Request, HttpHeaders> customHeaders) {
        this.host = host;
        this.port = port;
        this.securedPort = securedPort;
        this.realm = realm;
        this.nonProxyHosts = nonProxyHosts;
        this.proxyType = proxyType;
        this.customHeaders = customHeaders;
    }
    
    public ProxyServer(final String host, final int port, final int securedPort, final Realm realm, final List<String> nonProxyHosts, final ProxyType proxyType) {
        this(host, port, securedPort, realm, nonProxyHosts, proxyType, null);
    }
    
    public String getHost() {
        return this.host;
    }
    
    public int getPort() {
        return this.port;
    }
    
    public int getSecuredPort() {
        return this.securedPort;
    }
    
    public List<String> getNonProxyHosts() {
        return this.nonProxyHosts;
    }
    
    public Realm getRealm() {
        return this.realm;
    }
    
    public ProxyType getProxyType() {
        return this.proxyType;
    }
    
    public Function<Request, HttpHeaders> getCustomHeaders() {
        return this.customHeaders;
    }
    
    public boolean isIgnoredForHost(final String hostname) {
        Assertions.assertNotNull(hostname, "hostname");
        if (MiscUtils.isNonEmpty(this.nonProxyHosts)) {
            for (final String nonProxyHost : this.nonProxyHosts) {
                if (this.matchNonProxyHost(hostname, nonProxyHost)) {
                    return true;
                }
            }
        }
        return false;
    }
    
    private boolean matchNonProxyHost(final String targetHost, final String nonProxyHost) {
        if (nonProxyHost.length() > 1) {
            if (nonProxyHost.charAt(0) == '*') {
                return targetHost.regionMatches(true, targetHost.length() - nonProxyHost.length() + 1, nonProxyHost, 1, nonProxyHost.length() - 1);
            }
            if (nonProxyHost.charAt(nonProxyHost.length() - 1) == '*') {
                return targetHost.regionMatches(true, 0, nonProxyHost, 0, nonProxyHost.length() - 1);
            }
        }
        return nonProxyHost.equalsIgnoreCase(targetHost);
    }
    
    public static class Builder
    {
        private String host;
        private int port;
        private int securedPort;
        private Realm realm;
        private List<String> nonProxyHosts;
        private ProxyType proxyType;
        private Function<Request, HttpHeaders> customHeaders;
        
        public Builder(final String host, final int port) {
            this.host = host;
            this.port = port;
            this.securedPort = port;
        }
        
        public Builder setSecuredPort(final int securedPort) {
            this.securedPort = securedPort;
            return this;
        }
        
        public Builder setRealm(final Realm realm) {
            this.realm = realm;
            return this;
        }
        
        public Builder setRealm(final Realm.Builder realm) {
            this.realm = realm.build();
            return this;
        }
        
        public Builder setNonProxyHost(final String nonProxyHost) {
            if (this.nonProxyHosts == null) {
                this.nonProxyHosts = new ArrayList<String>(1);
            }
            this.nonProxyHosts.add(nonProxyHost);
            return this;
        }
        
        public Builder setNonProxyHosts(final List<String> nonProxyHosts) {
            this.nonProxyHosts = nonProxyHosts;
            return this;
        }
        
        public Builder setProxyType(final ProxyType proxyType) {
            this.proxyType = proxyType;
            return this;
        }
        
        public Builder setCustomHeaders(final Function<Request, HttpHeaders> customHeaders) {
            this.customHeaders = customHeaders;
            return this;
        }
        
        public ProxyServer build() {
            final List<String> nonProxyHosts = (this.nonProxyHosts != null) ? Collections.unmodifiableList((List<? extends String>)this.nonProxyHosts) : Collections.emptyList();
            final ProxyType proxyType = (this.proxyType != null) ? this.proxyType : ProxyType.HTTP;
            return new ProxyServer(this.host, this.port, this.securedPort, this.realm, nonProxyHosts, proxyType, this.customHeaders);
        }
    }
}
