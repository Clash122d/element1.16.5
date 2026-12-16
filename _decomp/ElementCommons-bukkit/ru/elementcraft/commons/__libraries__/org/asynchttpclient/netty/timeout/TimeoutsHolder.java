// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.asynchttpclient.netty.timeout;

import java.util.concurrent.TimeUnit;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.Request;
import io.netty.util.TimerTask;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.util.DateUtils;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.AsyncHttpClientConfig;
import java.net.InetSocketAddress;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.netty.NettyResponseFuture;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.netty.request.NettyRequestSender;
import io.netty.util.Timer;
import java.util.concurrent.atomic.AtomicBoolean;
import io.netty.util.Timeout;

public class TimeoutsHolder
{
    private final Timeout requestTimeout;
    private final AtomicBoolean cancelled;
    private final Timer nettyTimer;
    private final NettyRequestSender requestSender;
    private final long requestTimeoutMillisTime;
    private final int readTimeoutValue;
    private volatile Timeout readTimeout;
    private volatile NettyResponseFuture<?> nettyResponseFuture;
    private volatile InetSocketAddress remoteAddress;
    
    public TimeoutsHolder(final Timer nettyTimer, final NettyResponseFuture<?> nettyResponseFuture, final NettyRequestSender requestSender, final AsyncHttpClientConfig config, final InetSocketAddress originalRemoteAddress) {
        this.cancelled = new AtomicBoolean();
        this.nettyTimer = nettyTimer;
        this.nettyResponseFuture = nettyResponseFuture;
        this.requestSender = requestSender;
        this.remoteAddress = originalRemoteAddress;
        final Request targetRequest = nettyResponseFuture.getTargetRequest();
        final int readTimeoutInMs = targetRequest.getReadTimeout();
        this.readTimeoutValue = ((readTimeoutInMs == 0) ? config.getReadTimeout() : readTimeoutInMs);
        int requestTimeoutInMs = targetRequest.getRequestTimeout();
        if (requestTimeoutInMs == 0) {
            requestTimeoutInMs = config.getRequestTimeout();
        }
        if (requestTimeoutInMs != -1) {
            this.requestTimeoutMillisTime = DateUtils.unpreciseMillisTime() + requestTimeoutInMs;
            this.requestTimeout = this.newTimeout((TimerTask)new RequestTimeoutTimerTask(nettyResponseFuture, requestSender, this, requestTimeoutInMs), requestTimeoutInMs);
        }
        else {
            this.requestTimeoutMillisTime = -1L;
            this.requestTimeout = null;
        }
    }
    
    public void setResolvedRemoteAddress(final InetSocketAddress address) {
        this.remoteAddress = address;
    }
    
    InetSocketAddress remoteAddress() {
        return this.remoteAddress;
    }
    
    public void startReadTimeout() {
        if (this.readTimeoutValue != -1) {
            this.startReadTimeout(null);
        }
    }
    
    void startReadTimeout(ReadTimeoutTimerTask task) {
        if (this.requestTimeout == null || (!this.requestTimeout.isExpired() && this.readTimeoutValue < this.requestTimeoutMillisTime - DateUtils.unpreciseMillisTime())) {
            if (task == null) {
                task = new ReadTimeoutTimerTask(this.nettyResponseFuture, this.requestSender, this, this.readTimeoutValue);
            }
            this.readTimeout = this.newTimeout((TimerTask)task, this.readTimeoutValue);
        }
        else if (task != null) {
            task.clean();
        }
    }
    
    public void cancel() {
        if (this.cancelled.compareAndSet(false, true)) {
            if (this.requestTimeout != null) {
                this.requestTimeout.cancel();
                RequestTimeoutTimerTask.class.cast(this.requestTimeout.task()).clean();
            }
            if (this.readTimeout != null) {
                this.readTimeout.cancel();
                ReadTimeoutTimerTask.class.cast(this.readTimeout.task()).clean();
            }
        }
    }
    
    private Timeout newTimeout(final TimerTask task, final long delay) {
        return this.requestSender.isClosed() ? null : this.nettyTimer.newTimeout(task, delay, TimeUnit.MILLISECONDS);
    }
}
