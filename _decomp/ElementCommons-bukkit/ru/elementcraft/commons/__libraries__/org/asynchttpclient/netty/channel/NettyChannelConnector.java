// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.asynchttpclient.netty.channel;

import org.slf4j.LoggerFactory;
import io.netty.util.concurrent.GenericFutureListener;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.netty.SimpleChannelFutureListener;
import java.net.SocketAddress;
import java.util.concurrent.RejectedExecutionException;
import io.netty.channel.Channel;
import io.netty.bootstrap.Bootstrap;
import java.net.InetAddress;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.AsyncHttpClientState;
import java.util.List;
import java.net.InetSocketAddress;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.AsyncHandler;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import org.slf4j.Logger;

public class NettyChannelConnector
{
    private static final Logger LOGGER;
    private static final AtomicIntegerFieldUpdater<NettyChannelConnector> I_UPDATER;
    private final AsyncHandler<?> asyncHandler;
    private final InetSocketAddress localAddress;
    private final List<InetSocketAddress> remoteAddresses;
    private final AsyncHttpClientState clientState;
    private volatile int i;
    
    public NettyChannelConnector(final InetAddress localAddress, final List<InetSocketAddress> remoteAddresses, final AsyncHandler<?> asyncHandler, final AsyncHttpClientState clientState) {
        this.i = 0;
        this.localAddress = ((localAddress != null) ? new InetSocketAddress(localAddress, 0) : null);
        this.remoteAddresses = remoteAddresses;
        this.asyncHandler = asyncHandler;
        this.clientState = clientState;
    }
    
    private boolean pickNextRemoteAddress() {
        NettyChannelConnector.I_UPDATER.incrementAndGet(this);
        return this.i < this.remoteAddresses.size();
    }
    
    public void connect(final Bootstrap bootstrap, final NettyConnectListener<?> connectListener) {
        final InetSocketAddress remoteAddress = this.remoteAddresses.get(this.i);
        try {
            this.asyncHandler.onTcpConnectAttempt(remoteAddress);
        }
        catch (final Exception e) {
            NettyChannelConnector.LOGGER.error("onTcpConnectAttempt crashed", (Throwable)e);
            connectListener.onFailure(null, e);
            return;
        }
        try {
            this.connect0(bootstrap, connectListener, remoteAddress);
        }
        catch (final RejectedExecutionException e2) {
            if (this.clientState.isClosed()) {
                NettyChannelConnector.LOGGER.info("Connect crash but engine is shutting down");
            }
            else {
                connectListener.onFailure(null, e2);
            }
        }
    }
    
    private void connect0(final Bootstrap bootstrap, final NettyConnectListener<?> connectListener, final InetSocketAddress remoteAddress) {
        bootstrap.connect((SocketAddress)remoteAddress, (SocketAddress)this.localAddress).addListener((GenericFutureListener)new SimpleChannelFutureListener() {
            @Override
            public void onSuccess(final Channel channel) {
                try {
                    NettyChannelConnector.this.asyncHandler.onTcpConnectSuccess(remoteAddress, channel);
                }
                catch (final Exception e) {
                    NettyChannelConnector.LOGGER.error("onTcpConnectSuccess crashed", (Throwable)e);
                    connectListener.onFailure(channel, e);
                    return;
                }
                connectListener.onSuccess(channel, remoteAddress);
            }
            
            @Override
            public void onFailure(final Channel channel, final Throwable t) {
                try {
                    NettyChannelConnector.this.asyncHandler.onTcpConnectFailure(remoteAddress, t);
                }
                catch (final Exception e) {
                    NettyChannelConnector.LOGGER.error("onTcpConnectFailure crashed", (Throwable)e);
                    connectListener.onFailure(channel, e);
                    return;
                }
                final boolean retry = NettyChannelConnector.this.pickNextRemoteAddress();
                if (retry) {
                    NettyChannelConnector.this.connect(bootstrap, connectListener);
                }
                else {
                    connectListener.onFailure(channel, t);
                }
            }
        });
    }
    
    static {
        LOGGER = LoggerFactory.getLogger((Class)NettyChannelConnector.class);
        I_UPDATER = AtomicIntegerFieldUpdater.newUpdater(NettyChannelConnector.class, "i");
    }
}
