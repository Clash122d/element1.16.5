// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.asynchttpclient;

import java.util.Iterator;
import java.util.Collection;
import java.util.Map;
import java.util.Collections;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.util.MiscUtils;
import io.netty.resolver.NameResolver;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.channel.ChannelPoolPartitioning;
import java.nio.charset.Charset;
import java.io.File;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.request.body.multipart.Part;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.request.body.generator.BodyGenerator;
import java.io.InputStream;
import java.nio.ByteBuffer;
import io.netty.handler.codec.http.cookie.Cookie;
import java.util.List;
import io.netty.handler.codec.http.HttpHeaders;
import java.net.InetAddress;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.uri.Uri;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.proxy.ProxyServer;

public class DefaultRequest implements Request
{
    public final ProxyServer proxyServer;
    private final String method;
    private final Uri uri;
    private final InetAddress address;
    private final InetAddress localAddress;
    private final HttpHeaders headers;
    private final List<Cookie> cookies;
    private final byte[] byteData;
    private final List<byte[]> compositeByteData;
    private final String stringData;
    private final ByteBuffer byteBufferData;
    private final InputStream streamData;
    private final BodyGenerator bodyGenerator;
    private final List<Param> formParams;
    private final List<Part> bodyParts;
    private final String virtualHost;
    private final Realm realm;
    private final File file;
    private final Boolean followRedirect;
    private final int requestTimeout;
    private final int readTimeout;
    private final long rangeOffset;
    private final Charset charset;
    private final ChannelPoolPartitioning channelPoolPartitioning;
    private final NameResolver<InetAddress> nameResolver;
    private List<Param> queryParams;
    
    public DefaultRequest(final String method, final Uri uri, final InetAddress address, final InetAddress localAddress, final HttpHeaders headers, final List<Cookie> cookies, final byte[] byteData, final List<byte[]> compositeByteData, final String stringData, final ByteBuffer byteBufferData, final InputStream streamData, final BodyGenerator bodyGenerator, final List<Param> formParams, final List<Part> bodyParts, final String virtualHost, final ProxyServer proxyServer, final Realm realm, final File file, final Boolean followRedirect, final int requestTimeout, final int readTimeout, final long rangeOffset, final Charset charset, final ChannelPoolPartitioning channelPoolPartitioning, final NameResolver<InetAddress> nameResolver) {
        this.method = method;
        this.uri = uri;
        this.address = address;
        this.localAddress = localAddress;
        this.headers = headers;
        this.cookies = cookies;
        this.byteData = byteData;
        this.compositeByteData = compositeByteData;
        this.stringData = stringData;
        this.byteBufferData = byteBufferData;
        this.streamData = streamData;
        this.bodyGenerator = bodyGenerator;
        this.formParams = formParams;
        this.bodyParts = bodyParts;
        this.virtualHost = virtualHost;
        this.proxyServer = proxyServer;
        this.realm = realm;
        this.file = file;
        this.followRedirect = followRedirect;
        this.requestTimeout = requestTimeout;
        this.readTimeout = readTimeout;
        this.rangeOffset = rangeOffset;
        this.charset = charset;
        this.channelPoolPartitioning = channelPoolPartitioning;
        this.nameResolver = nameResolver;
    }
    
    @Override
    public String getUrl() {
        return this.uri.toUrl();
    }
    
    @Override
    public String getMethod() {
        return this.method;
    }
    
    @Override
    public Uri getUri() {
        return this.uri;
    }
    
    @Override
    public InetAddress getAddress() {
        return this.address;
    }
    
    @Override
    public InetAddress getLocalAddress() {
        return this.localAddress;
    }
    
    @Override
    public HttpHeaders getHeaders() {
        return this.headers;
    }
    
    @Override
    public List<Cookie> getCookies() {
        return this.cookies;
    }
    
    @Override
    public byte[] getByteData() {
        return this.byteData;
    }
    
    @Override
    public List<byte[]> getCompositeByteData() {
        return this.compositeByteData;
    }
    
    @Override
    public String getStringData() {
        return this.stringData;
    }
    
    @Override
    public ByteBuffer getByteBufferData() {
        return this.byteBufferData;
    }
    
    @Override
    public InputStream getStreamData() {
        return this.streamData;
    }
    
    @Override
    public BodyGenerator getBodyGenerator() {
        return this.bodyGenerator;
    }
    
    @Override
    public List<Param> getFormParams() {
        return this.formParams;
    }
    
    @Override
    public List<Part> getBodyParts() {
        return this.bodyParts;
    }
    
    @Override
    public String getVirtualHost() {
        return this.virtualHost;
    }
    
    @Override
    public ProxyServer getProxyServer() {
        return this.proxyServer;
    }
    
    @Override
    public Realm getRealm() {
        return this.realm;
    }
    
    @Override
    public File getFile() {
        return this.file;
    }
    
    @Override
    public Boolean getFollowRedirect() {
        return this.followRedirect;
    }
    
    @Override
    public int getRequestTimeout() {
        return this.requestTimeout;
    }
    
    @Override
    public int getReadTimeout() {
        return this.readTimeout;
    }
    
    @Override
    public long getRangeOffset() {
        return this.rangeOffset;
    }
    
    @Override
    public Charset getCharset() {
        return this.charset;
    }
    
    @Override
    public ChannelPoolPartitioning getChannelPoolPartitioning() {
        return this.channelPoolPartitioning;
    }
    
    @Override
    public NameResolver<InetAddress> getNameResolver() {
        return this.nameResolver;
    }
    
    @Override
    public List<Param> getQueryParams() {
        if (this.queryParams == null) {
            if (MiscUtils.isNonEmpty(this.uri.getQuery())) {
                this.queryParams = new ArrayList<Param>(1);
                for (final String queryStringParam : this.uri.getQuery().split("&")) {
                    final int pos = queryStringParam.indexOf(61);
                    if (pos <= 0) {
                        this.queryParams.add(new Param(queryStringParam, null));
                    }
                    else {
                        this.queryParams.add(new Param(queryStringParam.substring(0, pos), queryStringParam.substring(pos + 1)));
                    }
                }
            }
            else {
                this.queryParams = Collections.emptyList();
            }
        }
        return this.queryParams;
    }
    
    @Override
    public String toString() {
        final StringBuilder sb = new StringBuilder(this.getUrl());
        sb.append("\t");
        sb.append(this.method);
        sb.append("\theaders:");
        if (!this.headers.isEmpty()) {
            for (final Map.Entry<String, String> header : this.headers) {
                sb.append("\t");
                sb.append(header.getKey());
                sb.append(":");
                sb.append(header.getValue());
            }
        }
        if (MiscUtils.isNonEmpty(this.formParams)) {
            sb.append("\tformParams:");
            for (final Param param : this.formParams) {
                sb.append("\t");
                sb.append(param.getName());
                sb.append(":");
                sb.append(param.getValue());
            }
        }
        return sb.toString();
    }
}
