// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.asynchttpclient.netty.handler.intercept;

import org.slf4j.LoggerFactory;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.cookie.CookieStore;
import io.netty.handler.codec.http.HttpHeaders;
import io.netty.handler.codec.http.HttpMessage;
import io.netty.handler.codec.http.HttpUtil;
import io.netty.handler.codec.http.cookie.Cookie;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.uri.Uri;
import io.netty.handler.codec.http.HttpHeaderNames;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.util.MiscUtils;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.RequestBuilder;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.util.HttpConstants;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.util.HttpUtils;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.Realm;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.Request;
import io.netty.handler.codec.http.HttpResponse;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.netty.NettyResponseFuture;
import io.netty.channel.Channel;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.util.ThrowableUtil;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.handler.MaxRedirectException;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.netty.request.NettyRequestSender;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.AsyncHttpClientConfig;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.netty.channel.ChannelManager;
import org.slf4j.Logger;
import java.util.Set;

public class Redirect30xInterceptor
{
    public static final Set<Integer> REDIRECT_STATUSES;
    private static final Logger LOGGER;
    private final ChannelManager channelManager;
    private final AsyncHttpClientConfig config;
    private final NettyRequestSender requestSender;
    private final MaxRedirectException maxRedirectException;
    
    Redirect30xInterceptor(final ChannelManager channelManager, final AsyncHttpClientConfig config, final NettyRequestSender requestSender) {
        this.channelManager = channelManager;
        this.config = config;
        this.requestSender = requestSender;
        this.maxRedirectException = ThrowableUtil.unknownStackTrace(new MaxRedirectException("Maximum redirect reached: " + config.getMaxRedirects()), Redirect30xInterceptor.class, "exitAfterHandlingRedirect");
    }
    
    public boolean exitAfterHandlingRedirect(final Channel channel, final NettyResponseFuture<?> future, final HttpResponse response, final Request request, final int statusCode, final Realm realm) throws Exception {
        if (!HttpUtils.followRedirect(this.config, request)) {
            return false;
        }
        if (future.incrementAndGetCurrentRedirectCount() >= this.config.getMaxRedirects()) {
            throw this.maxRedirectException;
        }
        future.setInAuth(false);
        future.setInProxyAuth(false);
        final String originalMethod = request.getMethod();
        final boolean switchToGet = !originalMethod.equals(HttpConstants.Methods.GET) && !originalMethod.equals(HttpConstants.Methods.OPTIONS) && !originalMethod.equals(HttpConstants.Methods.HEAD) && (statusCode == HttpConstants.ResponseStatusCodes.MOVED_PERMANENTLY_301 || statusCode == HttpConstants.ResponseStatusCodes.SEE_OTHER_303 || (statusCode == HttpConstants.ResponseStatusCodes.FOUND_302 && !this.config.isStrict302Handling()));
        final boolean keepBody = statusCode == HttpConstants.ResponseStatusCodes.TEMPORARY_REDIRECT_307 || statusCode == HttpConstants.ResponseStatusCodes.PERMANENT_REDIRECT_308 || (statusCode == HttpConstants.ResponseStatusCodes.FOUND_302 && this.config.isStrict302Handling());
        final RequestBuilder requestBuilder = new RequestBuilder(switchToGet ? HttpConstants.Methods.GET : originalMethod).setChannelPoolPartitioning(request.getChannelPoolPartitioning()).setFollowRedirect(true).setLocalAddress(request.getLocalAddress()).setNameResolver(request.getNameResolver()).setProxyServer(request.getProxyServer()).setRealm(request.getRealm()).setRequestTimeout(request.getRequestTimeout());
        if (keepBody) {
            requestBuilder.setCharset(request.getCharset());
            if (MiscUtils.isNonEmpty(request.getFormParams())) {
                requestBuilder.setFormParams(request.getFormParams());
            }
            else if (request.getStringData() != null) {
                requestBuilder.setBody(request.getStringData());
            }
            else if (request.getByteData() != null) {
                requestBuilder.setBody(request.getByteData());
            }
            else if (request.getByteBufferData() != null) {
                requestBuilder.setBody(request.getByteBufferData());
            }
            else if (request.getBodyGenerator() != null) {
                requestBuilder.setBody(request.getBodyGenerator());
            }
            else if (MiscUtils.isNonEmpty(request.getBodyParts())) {
                requestBuilder.setBodyParts(request.getBodyParts());
            }
        }
        requestBuilder.setHeaders(this.propagatedHeaders(request, realm, keepBody));
        final boolean initialConnectionKeepAlive = future.isKeepAlive();
        final Object initialPartitionKey = future.getPartitionKey();
        final HttpHeaders responseHeaders = response.headers();
        final String location = responseHeaders.get((CharSequence)HttpHeaderNames.LOCATION);
        final Uri newUri = Uri.create(future.getUri(), location);
        Redirect30xInterceptor.LOGGER.debug("Redirecting to {}", (Object)newUri);
        final CookieStore cookieStore = this.config.getCookieStore();
        if (cookieStore != null) {
            final List<Cookie> cookies = cookieStore.get(newUri);
            if (!cookies.isEmpty()) {
                for (final Cookie cookie : cookies) {
                    requestBuilder.addOrReplaceCookie(cookie);
                }
            }
        }
        final boolean sameBase = request.getUri().isSameBase(newUri);
        if (sameBase) {
            requestBuilder.setVirtualHost(request.getVirtualHost());
        }
        final Request nextRequest = requestBuilder.setUri(newUri).build();
        future.setTargetRequest(nextRequest);
        Redirect30xInterceptor.LOGGER.debug("Sending redirect to {}", (Object)newUri);
        if (future.isKeepAlive() && !HttpUtil.isTransferEncodingChunked((HttpMessage)response)) {
            if (sameBase) {
                future.setReuseChannel(true);
                this.requestSender.drainChannelAndExecuteNextRequest(channel, future, nextRequest);
            }
            else {
                this.channelManager.drainChannelAndOffer(channel, future, initialConnectionKeepAlive, initialPartitionKey);
                this.requestSender.sendNextRequest(nextRequest, future);
            }
        }
        else {
            this.channelManager.closeChannel(channel);
            this.requestSender.sendNextRequest(nextRequest, future);
        }
        return true;
    }
    
    private HttpHeaders propagatedHeaders(final Request request, final Realm realm, final boolean keepBody) {
        final HttpHeaders headers = request.getHeaders().remove((CharSequence)HttpHeaderNames.HOST).remove((CharSequence)HttpHeaderNames.CONTENT_LENGTH);
        if (!keepBody) {
            headers.remove((CharSequence)HttpHeaderNames.CONTENT_TYPE);
        }
        if (realm != null && realm.getScheme() == Realm.AuthScheme.NTLM) {
            headers.remove((CharSequence)HttpHeaderNames.AUTHORIZATION).remove((CharSequence)HttpHeaderNames.PROXY_AUTHORIZATION);
        }
        return headers;
    }
    
    static {
        REDIRECT_STATUSES = new HashSet<Integer>();
        LOGGER = LoggerFactory.getLogger((Class)Redirect30xInterceptor.class);
        Redirect30xInterceptor.REDIRECT_STATUSES.add(HttpConstants.ResponseStatusCodes.MOVED_PERMANENTLY_301);
        Redirect30xInterceptor.REDIRECT_STATUSES.add(HttpConstants.ResponseStatusCodes.FOUND_302);
        Redirect30xInterceptor.REDIRECT_STATUSES.add(HttpConstants.ResponseStatusCodes.SEE_OTHER_303);
        Redirect30xInterceptor.REDIRECT_STATUSES.add(HttpConstants.ResponseStatusCodes.TEMPORARY_REDIRECT_307);
        Redirect30xInterceptor.REDIRECT_STATUSES.add(HttpConstants.ResponseStatusCodes.PERMANENT_REDIRECT_308);
    }
}
