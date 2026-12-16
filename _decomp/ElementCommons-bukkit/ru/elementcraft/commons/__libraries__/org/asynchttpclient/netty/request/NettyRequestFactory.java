// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.asynchttpclient.netty.request;

import io.netty.buffer.ByteBuf;
import io.netty.handler.codec.http.HttpRequest;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.uri.Uri;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.util.AuthenticatorUtils;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.ws.WebSocketUtils;
import io.netty.handler.codec.http.DefaultHttpRequest;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.netty.request.body.NettyDirectBody;
import io.netty.handler.codec.http.DefaultFullHttpRequest;
import io.netty.buffer.Unpooled;
import io.netty.handler.codec.http.HttpVersion;
import io.netty.handler.codec.http.HttpMethod;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.Realm;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.proxy.ProxyServer;
import io.netty.handler.codec.http.HttpHeaders;
import java.nio.charset.Charset;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.netty.request.body.NettyBodyBody;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.netty.request.body.NettyReactiveStreamsBody;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.request.body.generator.ReactiveStreamsBodyGenerator;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.request.body.generator.InputStreamBodyGenerator;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.request.body.generator.FileBodyGenerator;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.netty.request.body.NettyFileBody;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.netty.request.body.NettyMultipartBody;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.util.HttpUtils;
import io.netty.handler.codec.http.HttpHeaderValues;
import io.netty.handler.codec.http.HttpHeaderNames;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.util.MiscUtils;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.netty.request.body.NettyInputStreamBody;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.netty.request.body.NettyByteBufferBody;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.util.StringUtils;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.netty.request.body.NettyCompositeByteArrayBody;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.netty.request.body.NettyByteArrayBody;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.netty.request.body.NettyBody;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.Request;
import io.netty.handler.codec.http.cookie.ClientCookieEncoder;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.AsyncHttpClientConfig;

public final class NettyRequestFactory
{
    private static final Integer ZERO_CONTENT_LENGTH;
    private final AsyncHttpClientConfig config;
    private final ClientCookieEncoder cookieEncoder;
    
    NettyRequestFactory(final AsyncHttpClientConfig config) {
        this.config = config;
        this.cookieEncoder = (config.isUseLaxCookieEncoder() ? ClientCookieEncoder.LAX : ClientCookieEncoder.STRICT);
    }
    
    private NettyBody body(final Request request) {
        NettyBody nettyBody = null;
        final Charset bodyCharset = request.getCharset();
        if (request.getByteData() != null) {
            nettyBody = new NettyByteArrayBody(request.getByteData());
        }
        else if (request.getCompositeByteData() != null) {
            nettyBody = new NettyCompositeByteArrayBody(request.getCompositeByteData());
        }
        else if (request.getStringData() != null) {
            nettyBody = new NettyByteBufferBody(StringUtils.charSequence2ByteBuffer(request.getStringData(), bodyCharset));
        }
        else if (request.getByteBufferData() != null) {
            nettyBody = new NettyByteBufferBody(request.getByteBufferData());
        }
        else if (request.getStreamData() != null) {
            nettyBody = new NettyInputStreamBody(request.getStreamData());
        }
        else if (MiscUtils.isNonEmpty(request.getFormParams())) {
            final CharSequence contentTypeOverride = (CharSequence)(request.getHeaders().contains((CharSequence)HttpHeaderNames.CONTENT_TYPE) ? null : HttpHeaderValues.APPLICATION_X_WWW_FORM_URLENCODED);
            nettyBody = new NettyByteBufferBody(HttpUtils.urlEncodeFormParams(request.getFormParams(), bodyCharset), contentTypeOverride);
        }
        else if (MiscUtils.isNonEmpty(request.getBodyParts())) {
            nettyBody = new NettyMultipartBody(request.getBodyParts(), request.getHeaders(), this.config);
        }
        else if (request.getFile() != null) {
            nettyBody = new NettyFileBody(request.getFile(), this.config);
        }
        else if (request.getBodyGenerator() instanceof FileBodyGenerator) {
            final FileBodyGenerator fileBodyGenerator = (FileBodyGenerator)request.getBodyGenerator();
            nettyBody = new NettyFileBody(fileBodyGenerator.getFile(), fileBodyGenerator.getRegionSeek(), fileBodyGenerator.getRegionLength(), this.config);
        }
        else if (request.getBodyGenerator() instanceof InputStreamBodyGenerator) {
            final InputStreamBodyGenerator inStreamGenerator = InputStreamBodyGenerator.class.cast(request.getBodyGenerator());
            nettyBody = new NettyInputStreamBody(inStreamGenerator.getInputStream(), inStreamGenerator.getContentLength());
        }
        else if (request.getBodyGenerator() instanceof ReactiveStreamsBodyGenerator) {
            final ReactiveStreamsBodyGenerator reactiveStreamsBodyGenerator = (ReactiveStreamsBodyGenerator)request.getBodyGenerator();
            nettyBody = new NettyReactiveStreamsBody(reactiveStreamsBodyGenerator.getPublisher(), reactiveStreamsBodyGenerator.getContentLength());
        }
        else if (request.getBodyGenerator() != null) {
            nettyBody = new NettyBodyBody(request.getBodyGenerator().createBody(), this.config);
        }
        return nettyBody;
    }
    
    public void addAuthorizationHeader(final HttpHeaders headers, final String authorizationHeader) {
        if (authorizationHeader != null) {
            headers.add((CharSequence)HttpHeaderNames.AUTHORIZATION, (Object)authorizationHeader);
        }
    }
    
    public void setProxyAuthorizationHeader(final HttpHeaders headers, final String proxyAuthorizationHeader) {
        if (proxyAuthorizationHeader != null) {
            headers.set((CharSequence)HttpHeaderNames.PROXY_AUTHORIZATION, (Object)proxyAuthorizationHeader);
        }
    }
    
    public NettyRequest newNettyRequest(final Request request, final boolean performConnectRequest, final ProxyServer proxyServer, final Realm realm, final Realm proxyRealm) {
        final Uri uri = request.getUri();
        final HttpMethod method = performConnectRequest ? HttpMethod.CONNECT : HttpMethod.valueOf(request.getMethod());
        final boolean connect = method == HttpMethod.CONNECT;
        final HttpVersion httpVersion = HttpVersion.HTTP_1_1;
        final String requestUri = this.requestUri(uri, proxyServer, connect);
        final NettyBody body = connect ? null : this.body(request);
        NettyRequest nettyRequest;
        if (body == null) {
            final HttpRequest httpRequest = (HttpRequest)new DefaultFullHttpRequest(httpVersion, method, requestUri, Unpooled.EMPTY_BUFFER);
            nettyRequest = new NettyRequest(httpRequest, null);
        }
        else if (body instanceof NettyDirectBody) {
            final ByteBuf buf = NettyDirectBody.class.cast(body).byteBuf();
            final HttpRequest httpRequest2 = (HttpRequest)new DefaultFullHttpRequest(httpVersion, method, requestUri, buf);
            nettyRequest = new NettyRequest(httpRequest2, null);
        }
        else {
            final HttpRequest httpRequest = (HttpRequest)new DefaultHttpRequest(httpVersion, method, requestUri);
            nettyRequest = new NettyRequest(httpRequest, body);
        }
        final HttpHeaders headers = nettyRequest.getHttpRequest().headers();
        if (connect) {
            headers.set((CharSequence)HttpHeaderNames.PROXY_AUTHORIZATION, (Iterable)request.getHeaders().getAll((CharSequence)HttpHeaderNames.PROXY_AUTHORIZATION));
            headers.set((CharSequence)HttpHeaderNames.USER_AGENT, (Iterable)request.getHeaders().getAll((CharSequence)HttpHeaderNames.USER_AGENT));
        }
        else {
            headers.set(request.getHeaders());
            if (MiscUtils.isNonEmpty(request.getCookies())) {
                headers.set((CharSequence)HttpHeaderNames.COOKIE, (Object)this.cookieEncoder.encode((Collection)request.getCookies()));
            }
            final String userDefinedAcceptEncoding = headers.get((CharSequence)HttpHeaderNames.ACCEPT_ENCODING);
            if (userDefinedAcceptEncoding != null) {
                headers.set((CharSequence)HttpHeaderNames.ACCEPT_ENCODING, (Object)HttpUtils.filterOutBrotliFromAcceptEncoding(userDefinedAcceptEncoding));
            }
            else if (this.config.isCompressionEnforced()) {
                headers.set((CharSequence)HttpHeaderNames.ACCEPT_ENCODING, (Object)HttpUtils.GZIP_DEFLATE);
            }
        }
        if (!headers.contains((CharSequence)HttpHeaderNames.CONTENT_LENGTH)) {
            if (body != null) {
                if (body.getContentLength() < 0L) {
                    headers.set((CharSequence)HttpHeaderNames.TRANSFER_ENCODING, (Object)HttpHeaderValues.CHUNKED);
                }
                else {
                    headers.set((CharSequence)HttpHeaderNames.CONTENT_LENGTH, (Object)body.getContentLength());
                }
            }
            else if (method == HttpMethod.POST || method == HttpMethod.PUT || method == HttpMethod.PATCH) {
                headers.set((CharSequence)HttpHeaderNames.CONTENT_LENGTH, (Object)NettyRequestFactory.ZERO_CONTENT_LENGTH);
            }
        }
        if (body != null && body.getContentTypeOverride() != null) {
            headers.set((CharSequence)HttpHeaderNames.CONTENT_TYPE, (Object)body.getContentTypeOverride());
        }
        if (!connect && uri.isWebSocket()) {
            headers.set((CharSequence)HttpHeaderNames.UPGRADE, (Object)HttpHeaderValues.WEBSOCKET).set((CharSequence)HttpHeaderNames.CONNECTION, (Object)HttpHeaderValues.UPGRADE).set((CharSequence)HttpHeaderNames.SEC_WEBSOCKET_KEY, (Object)WebSocketUtils.getWebSocketKey()).set((CharSequence)HttpHeaderNames.SEC_WEBSOCKET_VERSION, (Object)"13");
            if (!headers.contains((CharSequence)HttpHeaderNames.ORIGIN)) {
                headers.set((CharSequence)HttpHeaderNames.ORIGIN, (Object)HttpUtils.originHeader(uri));
            }
        }
        else if (!headers.contains((CharSequence)HttpHeaderNames.CONNECTION)) {
            final CharSequence connectionHeaderValue = this.connectionHeader(this.config.isKeepAlive(), httpVersion);
            if (connectionHeaderValue != null) {
                headers.set((CharSequence)HttpHeaderNames.CONNECTION, (Object)connectionHeaderValue);
            }
        }
        if (!headers.contains((CharSequence)HttpHeaderNames.HOST)) {
            final String virtualHost = request.getVirtualHost();
            headers.set((CharSequence)HttpHeaderNames.HOST, (Object)((virtualHost != null) ? virtualHost : HttpUtils.hostHeader(uri)));
        }
        this.addAuthorizationHeader(headers, AuthenticatorUtils.perRequestAuthorizationHeader(request, realm));
        if (!uri.isSecured() || connect) {
            this.setProxyAuthorizationHeader(headers, AuthenticatorUtils.perRequestProxyAuthorizationHeader(request, proxyRealm));
        }
        if (!headers.contains((CharSequence)HttpHeaderNames.ACCEPT)) {
            headers.set((CharSequence)HttpHeaderNames.ACCEPT, (Object)HttpUtils.ACCEPT_ALL_HEADER_VALUE);
        }
        if (!headers.contains((CharSequence)HttpHeaderNames.USER_AGENT) && this.config.getUserAgent() != null) {
            headers.set((CharSequence)HttpHeaderNames.USER_AGENT, (Object)this.config.getUserAgent());
        }
        return nettyRequest;
    }
    
    private String requestUri(final Uri uri, final ProxyServer proxyServer, final boolean connect) {
        if (connect) {
            return uri.getAuthority();
        }
        if (proxyServer != null && !uri.isSecured() && proxyServer.getProxyType().isHttp()) {
            return uri.toUrl();
        }
        return uri.toRelativeUrl();
    }
    
    private CharSequence connectionHeader(final boolean keepAlive, final HttpVersion httpVersion) {
        if (httpVersion.isKeepAliveDefault()) {
            return (CharSequence)(keepAlive ? null : HttpHeaderValues.CLOSE);
        }
        return (CharSequence)(keepAlive ? HttpHeaderValues.KEEP_ALIVE : null);
    }
    
    static {
        ZERO_CONTENT_LENGTH = 0;
    }
}
