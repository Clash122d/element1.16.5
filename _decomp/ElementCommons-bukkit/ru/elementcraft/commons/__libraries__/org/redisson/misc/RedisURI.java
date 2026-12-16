// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.misc;

import java.net.InetSocketAddress;
import io.netty.util.NetUtil;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.net.MalformedURLException;
import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;
import java.net.URL;
import java.util.Objects;

public final class RedisURI
{
    public static final String REDIS_PROTOCOL = "redis://";
    public static final String REDIS_SSL_PROTOCOL = "rediss://";
    public static final String REDIS_UDS_PROTOCOL = "redis+uds://";
    public static final String VALKEY_PROTOCOL = "valkey://";
    public static final String VALKEY_SSL_PROTOCOL = "valkeys://";
    public static final String VALKEY_UDS_PROTOCOL = "valkey+uds://";
    private final String scheme;
    private final String host;
    private final int port;
    private String username;
    private String password;
    private int hashCode;
    
    public static boolean isValid(final String url) {
        return url.startsWith("redis://") || url.startsWith("rediss://") || url.startsWith("valkey://") || url.startsWith("valkeys://") || url.startsWith("redis+uds://") || url.startsWith("valkey+uds://");
    }
    
    public RedisURI(final String scheme, final String host, final int port) {
        this.scheme = scheme;
        this.host = host;
        this.port = port;
        this.hashCode = Objects.hash(this.isSsl(), host, port);
    }
    
    public RedisURI(final String uri) {
        if (!isValid(uri)) {
            throw new IllegalArgumentException("Redis url should start with redis:// or rediss:// (for SSL connection)");
        }
        this.scheme = uri.split("://")[0];
        try {
            if (this.isUDS()) {
                this.host = uri.split("://")[1];
                this.port = 0;
                return;
            }
            if (uri.split(":").length < 3) {
                throw new IllegalArgumentException("Redis url doesn't contain a port");
            }
            final String urlHost = this.parseUrl(uri);
            final URL url = new URL(urlHost);
            if (url.getUserInfo() != null) {
                final String[] details = url.getUserInfo().split(":", 2);
                if (details.length == 2) {
                    if (!details[0].isEmpty()) {
                        this.username = URLDecoder.decode(details[0], StandardCharsets.UTF_8.toString());
                    }
                    this.password = URLDecoder.decode(details[1], StandardCharsets.UTF_8.toString());
                }
            }
            if (url.getHost().isEmpty()) {
                throw new IllegalArgumentException("Redis host can't be parsed");
            }
            this.host = url.getHost();
            this.port = url.getPort();
        }
        catch (final MalformedURLException | UnsupportedEncodingException e) {
            throw new IllegalArgumentException(e);
        }
    }
    
    private String parseUrl(final String uri) {
        final int hostStartIndex = uri.indexOf("://") + 3;
        String urlHost = "http://" + uri.substring(hostStartIndex);
        String ipV6Host = uri.substring(hostStartIndex, uri.lastIndexOf(":"));
        if (ipV6Host.contains("@")) {
            ipV6Host = ipV6Host.split("@")[1];
        }
        if (ipV6Host.contains(":") && !ipV6Host.startsWith("[")) {
            urlHost = urlHost.replace(ipV6Host, "[" + ipV6Host + "]");
        }
        return urlHost;
    }
    
    public String getScheme() {
        return this.scheme;
    }
    
    public String getUsername() {
        return this.username;
    }
    
    public String getPassword() {
        return this.password;
    }
    
    public boolean isSsl() {
        return "rediss".equals(this.scheme) || "valkeys".equals(this.scheme);
    }
    
    public String getHost() {
        return this.host;
    }
    
    public int getPort() {
        return this.port;
    }
    
    public boolean isUDS() {
        return "redis+uds".equals(this.scheme) || "valkey+uds".equals(this.scheme);
    }
    
    public boolean isIP() {
        return NetUtil.createByteArrayFromIpAddressString(this.host) != null;
    }
    
    private String trimIpv6Brackets(final String host) {
        if (host.startsWith("[") && host.endsWith("]")) {
            return host.substring(1, host.length() - 1);
        }
        return host;
    }
    
    public boolean equals(final InetSocketAddress entryAddr) {
        final String ip = this.trimIpv6Brackets(this.getHost());
        return ((entryAddr.getHostName() != null && entryAddr.getHostName().equals(ip)) || entryAddr.getAddress().getHostAddress().equals(ip)) && entryAddr.getPort() == this.getPort();
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final RedisURI redisURI = (RedisURI)o;
        return this.isSsl() == redisURI.isSsl() && this.port == redisURI.port && Objects.equals(this.host, redisURI.host);
    }
    
    @Override
    public int hashCode() {
        return this.hashCode;
    }
    
    @Override
    public String toString() {
        return this.getScheme() + "://" + this.trimIpv6Brackets(this.host) + ":" + this.port;
    }
}
