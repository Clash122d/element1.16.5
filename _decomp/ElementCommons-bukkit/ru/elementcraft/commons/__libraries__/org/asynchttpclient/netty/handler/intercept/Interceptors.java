// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.asynchttpclient.netty.handler.intercept;

import io.netty.handler.codec.http.cookie.Cookie;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.cookie.CookieStore;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.Realm;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.Request;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.proxy.ProxyServer;
import io.netty.handler.codec.http.HttpRequest;
import io.netty.handler.codec.http.HttpMethod;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.util.HttpConstants;
import io.netty.handler.codec.http.HttpHeaderNames;
import io.netty.handler.codec.http.HttpHeaders;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.HttpResponseStatus;
import io.netty.handler.codec.http.HttpResponse;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.AsyncHandler;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.netty.NettyResponseFuture;
import io.netty.channel.Channel;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.netty.request.NettyRequestSender;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.netty.channel.ChannelManager;
import io.netty.handler.codec.http.cookie.ClientCookieDecoder;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.AsyncHttpClientConfig;

public class Interceptors
{
    private final AsyncHttpClientConfig config;
    private final Unauthorized401Interceptor unauthorized401Interceptor;
    private final ProxyUnauthorized407Interceptor proxyUnauthorized407Interceptor;
    private final Continue100Interceptor continue100Interceptor;
    private final Redirect30xInterceptor redirect30xInterceptor;
    private final ConnectSuccessInterceptor connectSuccessInterceptor;
    private final ResponseFiltersInterceptor responseFiltersInterceptor;
    private final boolean hasResponseFilters;
    private final ClientCookieDecoder cookieDecoder;
    
    public Interceptors(final AsyncHttpClientConfig config, final ChannelManager channelManager, final NettyRequestSender requestSender) {
        this.config = config;
        this.unauthorized401Interceptor = new Unauthorized401Interceptor(channelManager, requestSender);
        this.proxyUnauthorized407Interceptor = new ProxyUnauthorized407Interceptor(channelManager, requestSender);
        this.continue100Interceptor = new Continue100Interceptor(requestSender);
        this.redirect30xInterceptor = new Redirect30xInterceptor(channelManager, config, requestSender);
        this.connectSuccessInterceptor = new ConnectSuccessInterceptor(channelManager, requestSender);
        this.responseFiltersInterceptor = new ResponseFiltersInterceptor(config, requestSender);
        this.hasResponseFilters = !config.getResponseFilters().isEmpty();
        this.cookieDecoder = (config.isUseLaxCookieEncoder() ? ClientCookieDecoder.LAX : ClientCookieDecoder.STRICT);
    }
    
    public boolean exitAfterIntercept(final Channel channel, final NettyResponseFuture<?> future, final AsyncHandler<?> handler, final HttpResponse response, final HttpResponseStatus status, final HttpHeaders responseHeaders) throws Exception {
        final HttpRequest httpRequest = future.getNettyRequest().getHttpRequest();
        final ProxyServer proxyServer = future.getProxyServer();
        final int statusCode = response.status().code();
        final Request request = future.getCurrentRequest();
        final Realm realm = (request.getRealm() != null) ? request.getRealm() : this.config.getRealm();
        final CookieStore cookieStore = this.config.getCookieStore();
        if (cookieStore != null) {
            for (final String cookieStr : responseHeaders.getAll((CharSequence)HttpHeaderNames.SET_COOKIE)) {
                final Cookie c = this.cookieDecoder.decode(cookieStr);
                if (c != null) {
                    cookieStore.add(future.getCurrentRequest().getUri(), c);
                }
            }
        }
        if (this.hasResponseFilters && this.responseFiltersInterceptor.exitAfterProcessingFilters(channel, future, handler, status, responseHeaders)) {
            return true;
        }
        if (statusCode == HttpConstants.ResponseStatusCodes.UNAUTHORIZED_401) {
            return this.unauthorized401Interceptor.exitAfterHandling401(channel, future, response, request, realm, httpRequest);
        }
        if (statusCode == HttpConstants.ResponseStatusCodes.PROXY_AUTHENTICATION_REQUIRED_407) {
            return this.proxyUnauthorized407Interceptor.exitAfterHandling407(channel, future, response, request, proxyServer, httpRequest);
        }
        if (statusCode == HttpConstants.ResponseStatusCodes.CONTINUE_100) {
            return this.continue100Interceptor.exitAfterHandling100(channel, future);
        }
        if (Redirect30xInterceptor.REDIRECT_STATUSES.contains(statusCode)) {
            return this.redirect30xInterceptor.exitAfterHandlingRedirect(channel, future, response, request, statusCode, realm);
        }
        return httpRequest.method() == HttpMethod.CONNECT && statusCode == HttpConstants.ResponseStatusCodes.OK_200 && this.connectSuccessInterceptor.exitAfterHandlingConnect(channel, future, request, proxyServer);
    }
}
