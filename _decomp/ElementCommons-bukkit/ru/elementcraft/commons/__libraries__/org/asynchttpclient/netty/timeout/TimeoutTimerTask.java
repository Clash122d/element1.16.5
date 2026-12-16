// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.asynchttpclient.netty.timeout;

import org.slf4j.LoggerFactory;
import java.net.InetSocketAddress;
import java.util.concurrent.TimeoutException;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.netty.NettyResponseFuture;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.netty.request.NettyRequestSender;
import java.util.concurrent.atomic.AtomicBoolean;
import org.slf4j.Logger;
import io.netty.util.TimerTask;

public abstract class TimeoutTimerTask implements TimerTask
{
    private static final Logger LOGGER;
    protected final AtomicBoolean done;
    protected final NettyRequestSender requestSender;
    final TimeoutsHolder timeoutsHolder;
    volatile NettyResponseFuture<?> nettyResponseFuture;
    
    TimeoutTimerTask(final NettyResponseFuture<?> nettyResponseFuture, final NettyRequestSender requestSender, final TimeoutsHolder timeoutsHolder) {
        this.done = new AtomicBoolean();
        this.nettyResponseFuture = nettyResponseFuture;
        this.requestSender = requestSender;
        this.timeoutsHolder = timeoutsHolder;
    }
    
    void expire(final String message, final long time) {
        TimeoutTimerTask.LOGGER.debug("{} for {} after {} ms", new Object[] { message, this.nettyResponseFuture, time });
        this.requestSender.abort(this.nettyResponseFuture.channel(), this.nettyResponseFuture, new TimeoutException(message));
    }
    
    public void clean() {
        if (this.done.compareAndSet(false, true)) {
            this.nettyResponseFuture = null;
        }
    }
    
    void appendRemoteAddress(final StringBuilder sb) {
        final InetSocketAddress remoteAddress = this.timeoutsHolder.remoteAddress();
        sb.append(remoteAddress.getHostString());
        if (!remoteAddress.isUnresolved()) {
            sb.append('/').append(remoteAddress.getAddress().getHostAddress());
        }
        sb.append(':').append(remoteAddress.getPort());
    }
    
    static {
        LOGGER = LoggerFactory.getLogger((Class)TimeoutTimerTask.class);
    }
}
