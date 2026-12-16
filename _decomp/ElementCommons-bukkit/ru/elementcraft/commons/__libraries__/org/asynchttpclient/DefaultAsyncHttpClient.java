// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.asynchttpclient;

import org.slf4j.LoggerFactory;
import java.util.function.Predicate;
import io.netty.channel.EventLoopGroup;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.channel.ChannelPool;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.filter.FilterException;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.handler.resumable.ResumableAsyncHandler;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.util.Assertions;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.filter.RequestFilter;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.netty.NettyResponseFuture;
import java.util.Iterator;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.filter.FilterContext;
import io.netty.handler.codec.http.cookie.Cookie;
import java.util.concurrent.ThreadFactory;
import io.netty.util.HashedWheelTimer;
import io.netty.util.concurrent.DefaultThreadFactory;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.cookie.CookieStore;
import io.netty.util.TimerTask;
import java.util.concurrent.TimeUnit;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.cookie.CookieEvictionTask;
import io.netty.util.Timer;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.netty.request.NettyRequestSender;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.netty.channel.ChannelManager;
import java.util.concurrent.atomic.AtomicBoolean;
import org.slf4j.Logger;

public class DefaultAsyncHttpClient implements AsyncHttpClient
{
    private static final Logger LOGGER;
    private final AsyncHttpClientConfig config;
    private final boolean noRequestFilters;
    private final AtomicBoolean closed;
    private final ChannelManager channelManager;
    private final NettyRequestSender requestSender;
    private final boolean allowStopNettyTimer;
    private final Timer nettyTimer;
    private SignatureCalculator signatureCalculator;
    
    public DefaultAsyncHttpClient() {
        this(new DefaultAsyncHttpClientConfig.Builder().build());
    }
    
    public DefaultAsyncHttpClient(final AsyncHttpClientConfig config) {
        this.closed = new AtomicBoolean(false);
        this.config = config;
        this.noRequestFilters = config.getRequestFilters().isEmpty();
        this.allowStopNettyTimer = (config.getNettyTimer() == null);
        this.nettyTimer = (this.allowStopNettyTimer ? this.newNettyTimer(config) : config.getNettyTimer());
        this.channelManager = new ChannelManager(config, this.nettyTimer);
        this.requestSender = new NettyRequestSender(config, this.channelManager, this.nettyTimer, new AsyncHttpClientState(this.closed));
        this.channelManager.configureBootstraps(this.requestSender);
        final CookieStore cookieStore = config.getCookieStore();
        if (cookieStore != null) {
            final int cookieStoreCount = config.getCookieStore().incrementAndGet();
            if (this.allowStopNettyTimer || cookieStoreCount == 1) {
                this.nettyTimer.newTimeout((TimerTask)new CookieEvictionTask(config.expiredCookieEvictionDelay(), cookieStore), (long)config.expiredCookieEvictionDelay(), TimeUnit.MILLISECONDS);
            }
        }
    }
    
    private Timer newNettyTimer(final AsyncHttpClientConfig config) {
        final ThreadFactory threadFactory = (ThreadFactory)((config.getThreadFactory() != null) ? config.getThreadFactory() : new DefaultThreadFactory(config.getThreadPoolName() + "-timer"));
        final HashedWheelTimer timer = new HashedWheelTimer(threadFactory, config.getHashedWheelTimerTickDuration(), TimeUnit.MILLISECONDS, config.getHashedWheelTimerSize());
        timer.start();
        return (Timer)timer;
    }
    
    @Override
    public void close() {
        if (this.closed.compareAndSet(false, true)) {
            try {
                this.channelManager.close();
            }
            catch (final Throwable t) {
                DefaultAsyncHttpClient.LOGGER.warn("Unexpected error on ChannelManager close", t);
            }
            final CookieStore cookieStore = this.config.getCookieStore();
            if (cookieStore != null) {
                cookieStore.decrementAndGet();
            }
            if (this.allowStopNettyTimer) {
                try {
                    this.nettyTimer.stop();
                }
                catch (final Throwable t2) {
                    DefaultAsyncHttpClient.LOGGER.warn("Unexpected error on HashedWheelTimer close", t2);
                }
            }
        }
    }
    
    @Override
    public boolean isClosed() {
        return this.closed.get();
    }
    
    @Override
    public DefaultAsyncHttpClient setSignatureCalculator(final SignatureCalculator signatureCalculator) {
        this.signatureCalculator = signatureCalculator;
        return this;
    }
    
    @Override
    public BoundRequestBuilder prepare(final String method, final String url) {
        return this.requestBuilder(method, url);
    }
    
    @Override
    public BoundRequestBuilder prepareGet(final String url) {
        return this.requestBuilder("GET", url);
    }
    
    @Override
    public BoundRequestBuilder prepareConnect(final String url) {
        return this.requestBuilder("CONNECT", url);
    }
    
    @Override
    public BoundRequestBuilder prepareOptions(final String url) {
        return this.requestBuilder("OPTIONS", url);
    }
    
    @Override
    public BoundRequestBuilder prepareHead(final String url) {
        return this.requestBuilder("HEAD", url);
    }
    
    @Override
    public BoundRequestBuilder preparePost(final String url) {
        return this.requestBuilder("POST", url);
    }
    
    @Override
    public BoundRequestBuilder preparePut(final String url) {
        return this.requestBuilder("PUT", url);
    }
    
    @Override
    public BoundRequestBuilder prepareDelete(final String url) {
        return this.requestBuilder("DELETE", url);
    }
    
    @Override
    public BoundRequestBuilder preparePatch(final String url) {
        return this.requestBuilder("PATCH", url);
    }
    
    @Override
    public BoundRequestBuilder prepareTrace(final String url) {
        return this.requestBuilder("TRACE", url);
    }
    
    @Override
    public BoundRequestBuilder prepareRequest(final Request request) {
        return this.requestBuilder(request);
    }
    
    @Override
    public BoundRequestBuilder prepareRequest(final RequestBuilder requestBuilder) {
        return this.prepareRequest(requestBuilder.build());
    }
    
    @Override
    public <T> ListenableFuture<T> executeRequest(Request request, final AsyncHandler<T> handler) {
        if (this.config.getCookieStore() != null) {
            try {
                final List<Cookie> cookies = this.config.getCookieStore().get(request.getUri());
                if (!cookies.isEmpty()) {
                    final RequestBuilder requestBuilder = request.toBuilder();
                    for (final Cookie cookie : cookies) {
                        requestBuilder.addOrReplaceCookie(cookie);
                    }
                    request = requestBuilder.build();
                }
            }
            catch (final Exception e) {
                handler.onThrowable(e);
                return new ListenableFuture.CompletedFailure<T>("Failed to set cookies of request", e);
            }
        }
        if (this.noRequestFilters) {
            return (ListenableFuture<T>)this.execute(request, (AsyncHandler<Object>)handler);
        }
        FilterContext<T> fc = new FilterContext.FilterContextBuilder<T>().asyncHandler(handler).request(request).build();
        try {
            fc = this.preProcessRequest(fc);
        }
        catch (final Exception e2) {
            handler.onThrowable(e2);
            return new ListenableFuture.CompletedFailure<T>("preProcessRequest failed", e2);
        }
        return (ListenableFuture<T>)this.execute(fc.getRequest(), (AsyncHandler<Object>)fc.getAsyncHandler());
    }
    
    @Override
    public <T> ListenableFuture<T> executeRequest(final RequestBuilder requestBuilder, final AsyncHandler<T> handler) {
        return this.executeRequest(requestBuilder.build(), handler);
    }
    
    @Override
    public ListenableFuture<Response> executeRequest(final Request request) {
        return this.executeRequest(request, (AsyncHandler<Response>)new AsyncCompletionHandlerBase());
    }
    
    @Override
    public ListenableFuture<Response> executeRequest(final RequestBuilder requestBuilder) {
        return this.executeRequest(requestBuilder.build());
    }
    
    private <T> ListenableFuture<T> execute(final Request request, final AsyncHandler<T> asyncHandler) {
        try {
            return this.requestSender.sendRequest(request, asyncHandler, null);
        }
        catch (final Exception e) {
            asyncHandler.onThrowable(e);
            return new ListenableFuture.CompletedFailure<T>(e);
        }
    }
    
    private <T> FilterContext<T> preProcessRequest(FilterContext<T> fc) throws FilterException {
        for (final RequestFilter asyncFilter : this.config.getRequestFilters()) {
            fc = asyncFilter.filter(fc);
            Assertions.assertNotNull(fc, "filterContext");
        }
        Request request = fc.getRequest();
        if (fc.getAsyncHandler() instanceof ResumableAsyncHandler) {
            request = ResumableAsyncHandler.class.cast(fc.getAsyncHandler()).adjustRequestRange(request);
        }
        if (request.getRangeOffset() != 0L) {
            final RequestBuilder builder = request.toBuilder();
            builder.setHeader("Range", "bytes=" + request.getRangeOffset() + "-");
            request = builder.build();
        }
        fc = new FilterContext.FilterContextBuilder<T>(fc).request(request).build();
        return fc;
    }
    
    public ChannelPool getChannelPool() {
        return this.channelManager.getChannelPool();
    }
    
    public EventLoopGroup getEventLoopGroup() {
        return this.channelManager.getEventLoopGroup();
    }
    
    @Override
    public ClientStats getClientStats() {
        return this.channelManager.getClientStats();
    }
    
    @Override
    public void flushChannelPoolPartitions(final Predicate<Object> predicate) {
        this.getChannelPool().flushPartitions(predicate);
    }
    
    protected BoundRequestBuilder requestBuilder(final String method, final String url) {
        return new BoundRequestBuilder(this, method, this.config.isDisableUrlEncodingForBoundRequests()).setUrl(url).setSignatureCalculator(this.signatureCalculator);
    }
    
    protected BoundRequestBuilder requestBuilder(final Request prototype) {
        return new BoundRequestBuilder(this, prototype).setSignatureCalculator(this.signatureCalculator);
    }
    
    @Override
    public AsyncHttpClientConfig getConfig() {
        return this.config;
    }
    
    static {
        LOGGER = LoggerFactory.getLogger((Class)DefaultAsyncHttpClient.class);
    }
}
