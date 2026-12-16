// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.asynchttpclient.netty.timeout;

import ru.elementcraft.commons.__libraries__.org.asynchttpclient.util.DateUtils;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.util.StringBuilderPool;
import io.netty.util.Timeout;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.netty.request.NettyRequestSender;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.netty.NettyResponseFuture;

public class RequestTimeoutTimerTask extends TimeoutTimerTask
{
    private final long requestTimeout;
    
    RequestTimeoutTimerTask(final NettyResponseFuture<?> nettyResponseFuture, final NettyRequestSender requestSender, final TimeoutsHolder timeoutsHolder, final int requestTimeout) {
        super(nettyResponseFuture, requestSender, timeoutsHolder);
        this.requestTimeout = requestTimeout;
    }
    
    public void run(final Timeout timeout) {
        if (this.done.getAndSet(true) || this.requestSender.isClosed()) {
            return;
        }
        this.timeoutsHolder.cancel();
        if (this.nettyResponseFuture.isDone()) {
            return;
        }
        final StringBuilder sb = StringBuilderPool.DEFAULT.stringBuilder().append("Request timeout to ");
        this.appendRemoteAddress(sb);
        final String message = sb.append(" after ").append(this.requestTimeout).append(" ms").toString();
        final long age = DateUtils.unpreciseMillisTime() - this.nettyResponseFuture.getStart();
        this.expire(message, age);
    }
}
