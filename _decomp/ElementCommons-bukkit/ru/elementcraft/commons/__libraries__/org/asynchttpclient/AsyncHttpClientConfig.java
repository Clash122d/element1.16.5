// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.asynchttpclient;

import ru.elementcraft.commons.__libraries__.org.asynchttpclient.netty.LazyResponseBodyPart;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.netty.EagerResponseBodyPart;
import io.netty.buffer.ByteBuf;
import io.netty.buffer.ByteBufAllocator;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.channel.KeepAliveStrategy;
import io.netty.util.Timer;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.netty.channel.ConnectionSemaphoreFactory;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.channel.ChannelPool;
import io.netty.channel.Channel;
import java.util.function.Consumer;
import io.netty.channel.EventLoopGroup;
import io.netty.channel.ChannelOption;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.cookie.CookieStore;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.filter.IOExceptionFilter;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.filter.ResponseFilter;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.filter.RequestFilter;
import java.util.List;
import io.netty.handler.ssl.SslContext;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.proxy.ProxyServerSelector;
import java.util.concurrent.ThreadFactory;

public interface AsyncHttpClientConfig
{
    String getAhcVersion();
    
    String getThreadPoolName();
    
    int getMaxConnections();
    
    int getMaxConnectionsPerHost();
    
    int getAcquireFreeChannelTimeout();
    
    int getConnectTimeout();
    
    int getReadTimeout();
    
    int getPooledConnectionIdleTimeout();
    
    int getConnectionPoolCleanerPeriod();
    
    int getRequestTimeout();
    
    boolean isFollowRedirect();
    
    int getMaxRedirects();
    
    boolean isKeepAlive();
    
    String getUserAgent();
    
    boolean isCompressionEnforced();
    
    ThreadFactory getThreadFactory();
    
    ProxyServerSelector getProxyServerSelector();
    
    SslContext getSslContext();
    
    Realm getRealm();
    
    List<RequestFilter> getRequestFilters();
    
    List<ResponseFilter> getResponseFilters();
    
    List<IOExceptionFilter> getIoExceptionFilters();
    
    CookieStore getCookieStore();
    
    int expiredCookieEvictionDelay();
    
    int getMaxRequestRetry();
    
    boolean isDisableUrlEncodingForBoundRequests();
    
    boolean isUseLaxCookieEncoder();
    
    boolean isStrict302Handling();
    
    int getConnectionTtl();
    
    boolean isUseOpenSsl();
    
    boolean isUseInsecureTrustManager();
    
    boolean isDisableHttpsEndpointIdentificationAlgorithm();
    
    String[] getEnabledProtocols();
    
    String[] getEnabledCipherSuites();
    
    boolean isFilterInsecureCipherSuites();
    
    int getSslSessionCacheSize();
    
    int getSslSessionTimeout();
    
    int getHttpClientCodecMaxInitialLineLength();
    
    int getHttpClientCodecMaxHeaderSize();
    
    int getHttpClientCodecMaxChunkSize();
    
    int getHttpClientCodecInitialBufferSize();
    
    boolean isDisableZeroCopy();
    
    int getHandshakeTimeout();
    
    SslEngineFactory getSslEngineFactory();
    
    int getChunkedFileChunkSize();
    
    int getWebSocketMaxBufferSize();
    
    int getWebSocketMaxFrameSize();
    
    boolean isKeepEncodingHeader();
    
    int getShutdownQuietPeriod();
    
    int getShutdownTimeout();
    
    Map<ChannelOption<Object>, Object> getChannelOptions();
    
    EventLoopGroup getEventLoopGroup();
    
    boolean isUseNativeTransport();
    
    Consumer<Channel> getHttpAdditionalChannelInitializer();
    
    Consumer<Channel> getWsAdditionalChannelInitializer();
    
    ResponseBodyPartFactory getResponseBodyPartFactory();
    
    ChannelPool getChannelPool();
    
    ConnectionSemaphoreFactory getConnectionSemaphoreFactory();
    
    Timer getNettyTimer();
    
    long getHashedWheelTimerTickDuration();
    
    int getHashedWheelTimerSize();
    
    KeepAliveStrategy getKeepAliveStrategy();
    
    boolean isValidateResponseHeaders();
    
    boolean isAggregateWebSocketFrameFragments();
    
    boolean isEnableWebSocketCompression();
    
    boolean isTcpNoDelay();
    
    boolean isSoReuseAddress();
    
    boolean isSoKeepAlive();
    
    int getSoLinger();
    
    int getSoSndBuf();
    
    int getSoRcvBuf();
    
    ByteBufAllocator getAllocator();
    
    int getIoThreadsCount();
    
    public enum ResponseBodyPartFactory
    {
        EAGER {
            @Override
            public HttpResponseBodyPart newResponseBodyPart(final ByteBuf buf, final boolean last) {
                return new EagerResponseBodyPart(buf, last);
            }
        }, 
        LAZY {
            @Override
            public HttpResponseBodyPart newResponseBodyPart(final ByteBuf buf, final boolean last) {
                return new LazyResponseBodyPart(buf, last);
            }
        };
        
        public abstract HttpResponseBodyPart newResponseBodyPart(final ByteBuf p0, final boolean p1);
    }
}
