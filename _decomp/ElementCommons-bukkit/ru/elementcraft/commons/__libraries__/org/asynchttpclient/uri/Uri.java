// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.asynchttpclient.uri;

import ru.elementcraft.commons.__libraries__.org.asynchttpclient.util.StringBuilderPool;
import java.net.URISyntaxException;
import java.net.URI;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.util.MiscUtils;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.util.Assertions;

public class Uri
{
    public static final String HTTP = "http";
    public static final String HTTPS = "https";
    public static final String WS = "ws";
    public static final String WSS = "wss";
    private final String scheme;
    private final String userInfo;
    private final String host;
    private final int port;
    private final String query;
    private final String path;
    private final String fragment;
    private String url;
    private boolean secured;
    private boolean webSocket;
    
    public Uri(final String scheme, final String userInfo, final String host, final int port, final String path, final String query, final String fragment) {
        this.scheme = Assertions.assertNotEmpty(scheme, "scheme");
        this.userInfo = userInfo;
        this.host = Assertions.assertNotEmpty(host, "host");
        this.port = port;
        this.path = path;
        this.query = query;
        this.fragment = fragment;
        this.secured = ("https".equals(scheme) || "wss".equals(scheme));
        this.webSocket = ("ws".equals(scheme) || "wss".equalsIgnoreCase(scheme));
    }
    
    public static Uri create(final String originalUrl) {
        return create(null, originalUrl);
    }
    
    public static Uri create(final Uri context, final String originalUrl) {
        final UriParser parser = new UriParser();
        parser.parse(context, originalUrl);
        if (MiscUtils.isEmpty(parser.scheme)) {
            throw new IllegalArgumentException(originalUrl + " could not be parsed into a proper Uri, missing scheme");
        }
        if (MiscUtils.isEmpty(parser.host)) {
            throw new IllegalArgumentException(originalUrl + " could not be parsed into a proper Uri, missing host");
        }
        return new Uri(parser.scheme, parser.userInfo, parser.host, parser.port, parser.path, parser.query, parser.fragment);
    }
    
    public String getQuery() {
        return this.query;
    }
    
    public String getPath() {
        return this.path;
    }
    
    public String getUserInfo() {
        return this.userInfo;
    }
    
    public int getPort() {
        return this.port;
    }
    
    public String getScheme() {
        return this.scheme;
    }
    
    public String getHost() {
        return this.host;
    }
    
    public String getFragment() {
        return this.fragment;
    }
    
    public boolean isSecured() {
        return this.secured;
    }
    
    public boolean isWebSocket() {
        return this.webSocket;
    }
    
    public URI toJavaNetURI() throws URISyntaxException {
        return new URI(this.toUrl());
    }
    
    public int getExplicitPort() {
        return (this.port == -1) ? this.getSchemeDefaultPort() : this.port;
    }
    
    public int getSchemeDefaultPort() {
        return this.isSecured() ? 443 : 80;
    }
    
    public String toUrl() {
        if (this.url == null) {
            final StringBuilder sb = StringBuilderPool.DEFAULT.stringBuilder();
            sb.append(this.scheme).append("://");
            if (this.userInfo != null) {
                sb.append(this.userInfo).append('@');
            }
            sb.append(this.host);
            if (this.port != -1) {
                sb.append(':').append(this.port);
            }
            if (this.path != null) {
                sb.append(this.path);
            }
            if (this.query != null) {
                sb.append('?').append(this.query);
            }
            this.url = sb.toString();
            sb.setLength();
        }
        return this.url;
    }
    
    public String toBaseUrl() {
        final StringBuilder sb = StringBuilderPool.DEFAULT.stringBuilder();
        sb.append(this.scheme).append("://").append(this.host);
        if (this.port != -1 && this.port != this.getSchemeDefaultPort()) {
            sb.append(':').append(this.port);
        }
        if (MiscUtils.isNonEmpty(this.path)) {
            sb.append(this.path);
        }
        return sb.toString();
    }
    
    public String toRelativeUrl() {
        final StringBuilder sb = StringBuilderPool.DEFAULT.stringBuilder();
        if (MiscUtils.isNonEmpty(this.path)) {
            sb.append(this.path);
        }
        else {
            sb.append('/');
        }
        if (this.query != null) {
            sb.append('?').append(this.query);
        }
        return sb.toString();
    }
    
    public String toFullUrl() {
        return (this.fragment == null) ? this.toUrl() : (this.toUrl() + "#" + this.fragment);
    }
    
    public String getBaseUrl() {
        return this.scheme + "://" + this.host + ":" + this.getExplicitPort();
    }
    
    public String getAuthority() {
        return this.host + ":" + this.getExplicitPort();
    }
    
    public boolean isSameBase(final Uri other) {
        return this.scheme.equals(other.getScheme()) && this.host.equals(other.getHost()) && this.getExplicitPort() == other.getExplicitPort();
    }
    
    public String getNonEmptyPath() {
        return MiscUtils.isNonEmpty(this.path) ? this.path : "/";
    }
    
    @Override
    public String toString() {
        return this.toUrl();
    }
    
    public Uri withNewScheme(final String newScheme) {
        return new Uri(newScheme, this.userInfo, this.host, this.port, this.path, this.query, this.fragment);
    }
    
    public Uri withNewQuery(final String newQuery) {
        return new Uri(this.scheme, this.userInfo, this.host, this.port, this.path, newQuery, this.fragment);
    }
    
    @Override
    public int hashCode() {
        final int prime = 31;
        int result = 1;
        result = 31 * result + ((this.host == null) ? 0 : this.host.hashCode());
        result = 31 * result + ((this.path == null) ? 0 : this.path.hashCode());
        result = 31 * result + this.port;
        result = 31 * result + ((this.query == null) ? 0 : this.query.hashCode());
        result = 31 * result + ((this.scheme == null) ? 0 : this.scheme.hashCode());
        result = 31 * result + ((this.userInfo == null) ? 0 : this.userInfo.hashCode());
        result = 31 * result + ((this.fragment == null) ? 0 : this.fragment.hashCode());
        return result;
    }
    
    @Override
    public boolean equals(final Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null) {
            return false;
        }
        if (this.getClass() != obj.getClass()) {
            return false;
        }
        final Uri other = (Uri)obj;
        if (this.host == null) {
            if (other.host != null) {
                return false;
            }
        }
        else if (!this.host.equals(other.host)) {
            return false;
        }
        if (this.path == null) {
            if (other.path != null) {
                return false;
            }
        }
        else if (!this.path.equals(other.path)) {
            return false;
        }
        if (this.port != other.port) {
            return false;
        }
        if (this.query == null) {
            if (other.query != null) {
                return false;
            }
        }
        else if (!this.query.equals(other.query)) {
            return false;
        }
        if (this.scheme == null) {
            if (other.scheme != null) {
                return false;
            }
        }
        else if (!this.scheme.equals(other.scheme)) {
            return false;
        }
        if (this.userInfo == null) {
            if (other.userInfo != null) {
                return false;
            }
        }
        else if (!this.userInfo.equals(other.userInfo)) {
            return false;
        }
        if (this.fragment == null) {
            if (other.fragment != null) {
                return false;
            }
        }
        else if (!this.fragment.equals(other.fragment)) {
            return false;
        }
        return true;
    }
    
    public static void validateSupportedScheme(final Uri uri) {
        final String scheme = uri.getScheme();
        if (scheme == null || (!scheme.equalsIgnoreCase("http") && !scheme.equalsIgnoreCase("https") && !scheme.equalsIgnoreCase("ws") && !scheme.equalsIgnoreCase("wss"))) {
            throw new IllegalArgumentException("The URI scheme, of the URI " + uri + ", must be equal (ignoring case) to 'http', 'https', 'ws', or 'wss'");
        }
    }
}
