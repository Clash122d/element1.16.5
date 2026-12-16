// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.asynchttpclient.netty.request;

import org.slf4j.LoggerFactory;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.netty.OnLastHttpContentCallback;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.ws.WebSocketUpgradeHandler;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.filter.FilterException;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.util.Assertions;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.filter.IOExceptionFilter;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.filter.FilterContext;
import java.io.IOException;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.exception.RemotelyClosedException;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.netty.handler.StreamedResponsePublisher;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.netty.timeout.TimeoutsHolder;
import io.netty.handler.codec.http.DefaultHttpHeaders;
import io.netty.channel.ChannelFuture;
import io.netty.channel.ChannelProgressivePromise;
import io.netty.channel.ChannelPromise;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.handler.TransferCompletionHandler;
import io.netty.handler.codec.http.HttpHeaderValues;
import io.netty.handler.codec.http.HttpHeaderNames;
import io.netty.util.concurrent.Promise;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.uri.Uri;
import java.util.Collections;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.resolver.RequestHostnameResolver;
import io.netty.util.concurrent.ImmediateEventExecutor;
import io.netty.util.concurrent.GenericFutureListener;
import io.netty.bootstrap.Bootstrap;
import io.netty.util.concurrent.Future;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.netty.channel.NettyChannelConnector;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.netty.channel.NettyConnectListener;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.netty.SimpleFutureListener;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.util.MiscUtils;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.exception.PoolAlreadyClosedException;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.util.AuthenticatorUtils;
import io.netty.handler.codec.http.HttpHeaders;
import io.netty.handler.codec.http.HttpRequest;
import java.net.SocketAddress;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.netty.channel.ChannelState;
import java.net.InetSocketAddress;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.Realm;
import io.netty.channel.Channel;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.netty.channel.Channels;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.util.HttpConstants;
import io.netty.handler.codec.http.HttpMethod;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.proxy.ProxyServer;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.util.ProxyUtils;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.ListenableFuture;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.netty.NettyResponseFuture;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.AsyncHandler;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.Request;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.netty.channel.DefaultConnectionSemaphoreFactory;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.AsyncHttpClientState;
import io.netty.util.Timer;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.netty.channel.ConnectionSemaphore;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.netty.channel.ChannelManager;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.AsyncHttpClientConfig;
import org.slf4j.Logger;

public final class NettyRequestSender
{
    private static final Logger LOGGER;
    private final AsyncHttpClientConfig config;
    private final ChannelManager channelManager;
    private final ConnectionSemaphore connectionSemaphore;
    private final Timer nettyTimer;
    private final AsyncHttpClientState clientState;
    private final NettyRequestFactory requestFactory;
    
    public NettyRequestSender(final AsyncHttpClientConfig config, final ChannelManager channelManager, final Timer nettyTimer, final AsyncHttpClientState clientState) {
        this.config = config;
        this.channelManager = channelManager;
        this.connectionSemaphore = ((config.getConnectionSemaphoreFactory() == null) ? new DefaultConnectionSemaphoreFactory().newConnectionSemaphore(config) : config.getConnectionSemaphoreFactory().newConnectionSemaphore(config));
        this.nettyTimer = nettyTimer;
        this.clientState = clientState;
        this.requestFactory = new NettyRequestFactory(config);
    }
    
    public <T> ListenableFuture<T> sendRequest(final Request request, final AsyncHandler<T> asyncHandler, final NettyResponseFuture<T> future) {
        if (this.isClosed()) {
            throw new IllegalStateException("Closed");
        }
        this.validateWebSocketRequest(request, asyncHandler);
        final ProxyServer proxyServer = ProxyUtils.getProxyServer(this.config, request);
        if (proxyServer == null || !proxyServer.getProxyType().isHttp() || (!request.getUri().isSecured() && !request.getUri().isWebSocket()) || this.isConnectAlreadyDone(request, future)) {
            return this.sendRequestWithCertainForceConnect(request, asyncHandler, future, proxyServer, false);
        }
        if (future != null && future.isConnectAllowed()) {
            return this.sendRequestWithCertainForceConnect(request, asyncHandler, future, proxyServer, true);
        }
        return this.sendRequestThroughProxy(request, asyncHandler, future, proxyServer);
    }
    
    private boolean isConnectAlreadyDone(final Request request, final NettyResponseFuture<?> future) {
        return future != null && future.getNettyRequest() != null && future.getNettyRequest().getHttpRequest().method() == HttpMethod.CONNECT && !request.getMethod().equals(HttpConstants.Methods.CONNECT);
    }
    
    private <T> ListenableFuture<T> sendRequestWithCertainForceConnect(final Request request, final AsyncHandler<T> asyncHandler, final NettyResponseFuture<T> future, final ProxyServer proxyServer, final boolean performConnectRequest) {
        final NettyResponseFuture<T> newFuture = this.newNettyRequestAndResponseFuture(request, asyncHandler, future, proxyServer, performConnectRequest);
        final Channel channel = this.getOpenChannel(future, request, proxyServer, asyncHandler);
        return Channels.isChannelActive(channel) ? this.sendRequestWithOpenChannel(newFuture, asyncHandler, channel) : this.sendRequestWithNewChannel(request, proxyServer, newFuture, asyncHandler);
    }
    
    private <T> ListenableFuture<T> sendRequestThroughProxy(final Request request, final AsyncHandler<T> asyncHandler, final NettyResponseFuture<T> future, final ProxyServer proxyServer) {
        NettyResponseFuture<T> newFuture = null;
        for (int i = 0; i < 3; ++i) {
            final Channel channel = this.getOpenChannel(future, request, proxyServer, asyncHandler);
            if (channel == null) {
                break;
            }
            if (newFuture == null) {
                newFuture = this.newNettyRequestAndResponseFuture(request, asyncHandler, future, proxyServer, false);
            }
            if (Channels.isChannelActive(channel)) {
                return this.sendRequestWithOpenChannel(newFuture, asyncHandler, channel);
            }
        }
        newFuture = this.newNettyRequestAndResponseFuture(request, asyncHandler, future, proxyServer, true);
        return this.sendRequestWithNewChannel(request, proxyServer, newFuture, asyncHandler);
    }
    
    private <T> NettyResponseFuture<T> newNettyRequestAndResponseFuture(final Request request, final AsyncHandler<T> asyncHandler, final NettyResponseFuture<T> originalFuture, final ProxyServer proxy, final boolean performConnectRequest) {
        Realm realm;
        if (originalFuture != null) {
            realm = originalFuture.getRealm();
        }
        else {
            realm = request.getRealm();
            if (realm == null) {
                realm = this.config.getRealm();
            }
        }
        Realm proxyRealm = null;
        if (originalFuture != null) {
            proxyRealm = originalFuture.getProxyRealm();
        }
        else if (proxy != null) {
            proxyRealm = proxy.getRealm();
        }
        final NettyRequest nettyRequest = this.requestFactory.newNettyRequest(request, performConnectRequest, proxy, realm, proxyRealm);
        if (originalFuture == null) {
            final NettyResponseFuture<T> future = this.newNettyResponseFuture(request, asyncHandler, nettyRequest, proxy);
            future.setRealm(realm);
            future.setProxyRealm(proxyRealm);
            return future;
        }
        originalFuture.setNettyRequest(nettyRequest);
        originalFuture.setCurrentRequest(request);
        return originalFuture;
    }
    
    private Channel getOpenChannel(final NettyResponseFuture<?> future, final Request request, final ProxyServer proxyServer, final AsyncHandler<?> asyncHandler) {
        if (future != null && future.isReuseChannel() && Channels.isChannelActive(future.channel())) {
            return future.channel();
        }
        return this.pollPooledChannel(request, proxyServer, asyncHandler);
    }
    
    private <T> ListenableFuture<T> sendRequestWithOpenChannel(final NettyResponseFuture<T> future, final AsyncHandler<T> asyncHandler, final Channel channel) {
        try {
            asyncHandler.onConnectionPooled(channel);
        }
        catch (final Exception e) {
            NettyRequestSender.LOGGER.error("onConnectionPooled crashed", (Throwable)e);
            this.abort(channel, future, e);
            return future;
        }
        final SocketAddress channelRemoteAddress = channel.remoteAddress();
        if (channelRemoteAddress != null) {
            this.scheduleRequestTimeout(future, (InetSocketAddress)channelRemoteAddress);
        }
        future.setChannelState(ChannelState.POOLED);
        future.attachChannel(channel, false);
        if (NettyRequestSender.LOGGER.isDebugEnabled()) {
            final HttpRequest httpRequest = future.getNettyRequest().getHttpRequest();
            NettyRequestSender.LOGGER.debug("Using open Channel {} for {} '{}'", new Object[] { channel, httpRequest.method(), httpRequest.uri() });
        }
        Channels.setAttribute(channel, future);
        if (Channels.isChannelActive(channel)) {
            this.writeRequest(future, channel);
        }
        else {
            this.handleUnexpectedClosedChannel(channel, future);
        }
        return future;
    }
    
    private <T> ListenableFuture<T> sendRequestWithNewChannel(final Request request, final ProxyServer proxy, final NettyResponseFuture<T> future, final AsyncHandler<T> asyncHandler) {
        final HttpHeaders headers = future.getNettyRequest().getHttpRequest().headers();
        if (proxy != null && proxy.getCustomHeaders() != null) {
            final HttpHeaders customHeaders = proxy.getCustomHeaders().apply(request);
            if (customHeaders != null) {
                headers.add(customHeaders);
            }
        }
        final Realm realm = future.getRealm();
        final Realm proxyRealm = future.getProxyRealm();
        this.requestFactory.addAuthorizationHeader(headers, AuthenticatorUtils.perConnectionAuthorizationHeader(request, proxy, realm));
        this.requestFactory.setProxyAuthorizationHeader(headers, AuthenticatorUtils.perConnectionProxyAuthorizationHeader(request, proxyRealm));
        future.setInAuth(realm != null && realm.isUsePreemptiveAuth() && realm.getScheme() != Realm.AuthScheme.NTLM);
        future.setInProxyAuth(proxyRealm != null && proxyRealm.isUsePreemptiveAuth() && proxyRealm.getScheme() != Realm.AuthScheme.NTLM);
        try {
            if (!this.channelManager.isOpen()) {
                throw PoolAlreadyClosedException.INSTANCE;
            }
            future.acquirePartitionLockLazily();
        }
        catch (final Throwable t) {
            this.abort(null, future, MiscUtils.getCause(t));
            return future;
        }
        this.resolveAddresses(request, proxy, future, asyncHandler).addListener((GenericFutureListener)new SimpleFutureListener<List<InetSocketAddress>>() {
            @Override
            protected void onSuccess(final List<InetSocketAddress> addresses) {
                final NettyConnectListener<T> connectListener = new NettyConnectListener<T>(future, NettyRequestSender.this, NettyRequestSender.this.channelManager, NettyRequestSender.this.connectionSemaphore);
                final NettyChannelConnector connector = new NettyChannelConnector(request.getLocalAddress(), addresses, asyncHandler, NettyRequestSender.this.clientState);
                if (!future.isDone()) {
                    NettyRequestSender.this.channelManager.getBootstrap(request.getUri(), request.getNameResolver(), proxy).addListener(whenBootstrap -> {
                        if (whenBootstrap.isSuccess()) {
                            connector.connect((Bootstrap)whenBootstrap.get(), connectListener);
                        }
                        else {
                            NettyRequestSender.this.abort(null, future, whenBootstrap.cause());
                        }
                    });
                }
            }
            
            @Override
            protected void onFailure(final Throwable cause) {
                NettyRequestSender.this.abort(null, future, MiscUtils.getCause(cause));
            }
        });
        return future;
    }
    
    private <T> Future<List<InetSocketAddress>> resolveAddresses(final Request request, final ProxyServer proxy, final NettyResponseFuture<T> future, final AsyncHandler<T> asyncHandler) {
        final Uri uri = request.getUri();
        final Promise<List<InetSocketAddress>> promise = (Promise<List<InetSocketAddress>>)ImmediateEventExecutor.INSTANCE.newPromise();
        if (proxy != null && !proxy.isIgnoredForHost(uri.getHost()) && proxy.getProxyType().isHttp()) {
            final int port = uri.isSecured() ? proxy.getSecuredPort() : proxy.getPort();
            final InetSocketAddress unresolvedRemoteAddress = InetSocketAddress.createUnresolved(proxy.getHost(), port);
            this.scheduleRequestTimeout(future, unresolvedRemoteAddress);
            return RequestHostnameResolver.INSTANCE.resolve(request.getNameResolver(), unresolvedRemoteAddress, asyncHandler);
        }
        final int port = uri.getExplicitPort();
        final InetSocketAddress unresolvedRemoteAddress = InetSocketAddress.createUnresolved(uri.getHost(), port);
        this.scheduleRequestTimeout(future, unresolvedRemoteAddress);
        if (request.getAddress() != null) {
            final InetSocketAddress inetSocketAddress = new InetSocketAddress(request.getAddress(), port);
            return (Future<List<InetSocketAddress>>)promise.setSuccess((Object)Collections.singletonList(inetSocketAddress));
        }
        return RequestHostnameResolver.INSTANCE.resolve(request.getNameResolver(), unresolvedRemoteAddress, asyncHandler);
    }
    
    private <T> NettyResponseFuture<T> newNettyResponseFuture(final Request request, final AsyncHandler<T> asyncHandler, final NettyRequest nettyRequest, final ProxyServer proxyServer) {
        final NettyResponseFuture<T> future = new NettyResponseFuture<T>(request, asyncHandler, nettyRequest, this.config.getMaxRequestRetry(), request.getChannelPoolPartitioning(), this.connectionSemaphore, proxyServer);
        final String expectHeader = request.getHeaders().get((CharSequence)HttpHeaderNames.EXPECT);
        if (HttpHeaderValues.CONTINUE.contentEqualsIgnoreCase((CharSequence)expectHeader)) {
            future.setDontWriteBodyBecauseExpectContinue(true);
        }
        return future;
    }
    
    public <T> void writeRequest(final NettyResponseFuture<T> future, final Channel channel) {
        final NettyRequest nettyRequest = future.getNettyRequest();
        final HttpRequest httpRequest = nettyRequest.getHttpRequest();
        final AsyncHandler<T> asyncHandler = future.getAsyncHandler();
        if (!Channels.isChannelActive(channel)) {
            return;
        }
        try {
            if (asyncHandler instanceof TransferCompletionHandler) {
                this.configureTransferAdapter(asyncHandler, httpRequest);
            }
            final boolean writeBody = !future.isDontWriteBodyBecauseExpectContinue() && httpRequest.method() != HttpMethod.CONNECT && nettyRequest.getBody() != null;
            if (!future.isHeadersAlreadyWrittenOnContinue()) {
                try {
                    asyncHandler.onRequestSend(nettyRequest);
                }
                catch (final Exception e) {
                    NettyRequestSender.LOGGER.error("onRequestSend crashed", (Throwable)e);
                    this.abort(channel, future, e);
                    return;
                }
                if (writeBody) {
                    final ChannelProgressivePromise promise = channel.newProgressivePromise();
                    final ChannelFuture f = channel.write((Object)httpRequest, (ChannelPromise)promise);
                    f.addListener((GenericFutureListener)new WriteProgressListener(future, true, 0L));
                }
                else {
                    final ChannelPromise promise2 = channel.newPromise();
                    final ChannelFuture f = channel.writeAndFlush((Object)httpRequest, promise2);
                    f.addListener((GenericFutureListener)new WriteCompleteListener(future));
                }
            }
            if (writeBody) {
                nettyRequest.getBody().write(channel, future);
            }
            if (Channels.isChannelActive(channel)) {
                this.scheduleReadTimeout(future);
            }
        }
        catch (final Exception e2) {
            NettyRequestSender.LOGGER.error("Can't write request", (Throwable)e2);
            this.abort(channel, future, e2);
        }
    }
    
    private void configureTransferAdapter(final AsyncHandler<?> handler, final HttpRequest httpRequest) {
        final HttpHeaders h = new DefaultHttpHeaders().set(httpRequest.headers());
        ((TransferCompletionHandler)handler).headers(h);
    }
    
    private void scheduleRequestTimeout(final NettyResponseFuture<?> nettyResponseFuture, final InetSocketAddress originalRemoteAddress) {
        nettyResponseFuture.touch();
        final TimeoutsHolder timeoutsHolder = new TimeoutsHolder(this.nettyTimer, nettyResponseFuture, this, this.config, originalRemoteAddress);
        nettyResponseFuture.setTimeoutsHolder(timeoutsHolder);
    }
    
    private void scheduleReadTimeout(final NettyResponseFuture<?> nettyResponseFuture) {
        final TimeoutsHolder timeoutsHolder = nettyResponseFuture.getTimeoutsHolder();
        if (timeoutsHolder != null) {
            nettyResponseFuture.touch();
            timeoutsHolder.startReadTimeout();
        }
    }
    
    public void abort(final Channel channel, final NettyResponseFuture<?> future, final Throwable t) {
        if (channel != null) {
            final Object attribute = Channels.getAttribute(channel);
            if (attribute instanceof StreamedResponsePublisher) {
                ((StreamedResponsePublisher)attribute).setError(t);
            }
            if (channel.isActive()) {
                this.channelManager.closeChannel(channel);
            }
        }
        if (!future.isDone()) {
            future.setChannelState(ChannelState.CLOSED);
            NettyRequestSender.LOGGER.debug("Aborting Future {}\n", (Object)future);
            NettyRequestSender.LOGGER.debug(t.getMessage(), t);
            future.abort(t);
        }
    }
    
    public void handleUnexpectedClosedChannel(final Channel channel, final NettyResponseFuture<?> future) {
        if (Channels.isActiveTokenSet(channel)) {
            if (future.isDone()) {
                this.channelManager.closeChannel(channel);
            }
            else if (future.incrementRetryAndCheck() && this.retry(future)) {
                future.pendingException = null;
            }
            else {
                this.abort(channel, future, (future.pendingException != null) ? future.pendingException : RemotelyClosedException.INSTANCE);
            }
        }
    }
    
    public boolean retry(final NettyResponseFuture<?> future) {
        if (this.isClosed()) {
            return false;
        }
        if (future.isReplayPossible()) {
            future.setChannelState(ChannelState.RECONNECTED);
            NettyRequestSender.LOGGER.debug("Trying to recover request {}\n", (Object)future.getNettyRequest().getHttpRequest());
            try {
                future.getAsyncHandler().onRetry();
            }
            catch (final Exception e) {
                NettyRequestSender.LOGGER.error("onRetry crashed", (Throwable)e);
                this.abort(future.channel(), future, e);
                return false;
            }
            try {
                this.sendNextRequest(future.getCurrentRequest(), future);
                return true;
            }
            catch (final Exception e) {
                this.abort(future.channel(), future, e);
                return false;
            }
        }
        NettyRequestSender.LOGGER.debug("Unable to recover future {}\n", (Object)future);
        return false;
    }
    
    public boolean applyIoExceptionFiltersAndReplayRequest(final NettyResponseFuture<?> future, final IOException e, final Channel channel) {
        boolean replayed = false;
        FilterContext<?> fc = new FilterContext.FilterContextBuilder<Object>().asyncHandler(future.getAsyncHandler()).request(future.getCurrentRequest()).ioException(e).build();
        for (final IOExceptionFilter asyncFilter : this.config.getIoExceptionFilters()) {
            try {
                fc = asyncFilter.filter(fc);
                Assertions.assertNotNull(fc, "filterContext");
            }
            catch (final FilterException efe) {
                this.abort(channel, future, efe);
            }
        }
        if (fc.replayRequest() && future.incrementRetryAndCheck() && future.isReplayPossible()) {
            future.setKeepAlive(false);
            this.replayRequest(future, fc, channel);
            replayed = true;
        }
        return replayed;
    }
    
    public <T> void sendNextRequest(final Request request, final NettyResponseFuture<T> future) {
        this.sendRequest(request, future.getAsyncHandler(), future);
    }
    
    private void validateWebSocketRequest(final Request request, final AsyncHandler<?> asyncHandler) {
        final Uri uri = request.getUri();
        final boolean isWs = uri.isWebSocket();
        if (asyncHandler instanceof WebSocketUpgradeHandler) {
            if (!isWs) {
                throw new IllegalArgumentException("WebSocketUpgradeHandler but scheme isn't ws or wss: " + uri.getScheme());
            }
            if (!request.getMethod().equals(HttpConstants.Methods.GET) && !request.getMethod().equals(HttpConstants.Methods.CONNECT)) {
                throw new IllegalArgumentException("WebSocketUpgradeHandler but method isn't GET or CONNECT: " + request.getMethod());
            }
        }
        else if (isWs) {
            throw new IllegalArgumentException("No WebSocketUpgradeHandler but scheme is " + uri.getScheme());
        }
    }
    
    private Channel pollPooledChannel(final Request request, final ProxyServer proxy, final AsyncHandler<?> asyncHandler) {
        try {
            asyncHandler.onConnectionPoolAttempt();
        }
        catch (final Exception e) {
            NettyRequestSender.LOGGER.error("onConnectionPoolAttempt crashed", (Throwable)e);
        }
        final Uri uri = request.getUri();
        final String virtualHost = request.getVirtualHost();
        final Channel channel = this.channelManager.poll(uri, virtualHost, proxy, request.getChannelPoolPartitioning());
        if (channel != null) {
            NettyRequestSender.LOGGER.debug("Using pooled Channel '{}' for '{}' to '{}'", new Object[] { channel, request.getMethod(), uri });
        }
        return channel;
    }
    
    public void replayRequest(final NettyResponseFuture<?> future, final FilterContext fc, final Channel channel) {
        final Request newRequest = fc.getRequest();
        future.setAsyncHandler(fc.getAsyncHandler());
        future.setChannelState(ChannelState.NEW);
        future.touch();
        NettyRequestSender.LOGGER.debug("\n\nReplaying Request {}\n for Future {}\n", (Object)newRequest, (Object)future);
        try {
            future.getAsyncHandler().onRetry();
        }
        catch (final Exception e) {
            NettyRequestSender.LOGGER.error("onRetry crashed", (Throwable)e);
            this.abort(channel, future, e);
            return;
        }
        this.channelManager.drainChannelAndOffer(channel, future);
        this.sendNextRequest(newRequest, future);
    }
    
    public boolean isClosed() {
        return this.clientState.isClosed();
    }
    
    public void drainChannelAndExecuteNextRequest(final Channel channel, final NettyResponseFuture<?> future, final Request nextRequest) {
        Channels.setAttribute(channel, new OnLastHttpContentCallback(future) {
            @Override
            public void call() {
                NettyRequestSender.this.sendNextRequest(nextRequest, this.future);
            }
        });
    }
    
    public void drainChannelAndExecuteNextRequest(final Channel channel, final NettyResponseFuture<?> future, final Request nextRequest, final Future<Channel> whenHandshaked) {
        Channels.setAttribute(channel, new OnLastHttpContentCallback(future) {
            @Override
            public void call() {
                whenHandshaked.addListener(f -> {
                    if (f.isSuccess()) {
                        NettyRequestSender.this.sendNextRequest(nextRequest, this.future);
                    }
                    else {
                        this.future.abort(f.cause());
                    }
                });
            }
        });
    }
    
    static {
        LOGGER = LoggerFactory.getLogger((Class)NettyRequestSender.class);
    }
}
