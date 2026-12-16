// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.asynchttpclient.netty.timeout;

import ru.elementcraft.commons.__libraries__.org.asynchttpclient.netty.handler.StreamedResponsePublisher;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.netty.channel.Channels;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.util.StringBuilderPool;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.util.DateUtils;
import io.netty.util.Timeout;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.netty.request.NettyRequestSender;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.netty.NettyResponseFuture;

public class ReadTimeoutTimerTask extends TimeoutTimerTask
{
    private final long readTimeout;
    
    ReadTimeoutTimerTask(final NettyResponseFuture<?> nettyResponseFuture, final NettyRequestSender requestSender, final TimeoutsHolder timeoutsHolder, final int readTimeout) {
        super(nettyResponseFuture, requestSender, timeoutsHolder);
        this.readTimeout = readTimeout;
    }
    
    public void run(final Timeout timeout) {
        if (this.done.getAndSet(true) || this.requestSender.isClosed()) {
            return;
        }
        if (this.nettyResponseFuture.isDone()) {
            this.timeoutsHolder.cancel();
            return;
        }
        final long now = DateUtils.unpreciseMillisTime();
        final long currentReadTimeoutInstant = this.readTimeout + this.nettyResponseFuture.getLastTouch();
        final long durationBeforeCurrentReadTimeout = currentReadTimeoutInstant - now;
        if (durationBeforeCurrentReadTimeout <= 0L && !this.isReactiveWithNoOutstandingRequest()) {
            final StringBuilder sb = StringBuilderPool.DEFAULT.stringBuilder().append("Read timeout to ");
            this.appendRemoteAddress(sb);
            final String message = sb.append(" after ").append(this.readTimeout).append(" ms").toString();
            final long durationSinceLastTouch = now - this.nettyResponseFuture.getLastTouch();
            this.expire(message, durationSinceLastTouch);
            this.timeoutsHolder.cancel();
        }
        else {
            this.done.set(false);
            this.timeoutsHolder.startReadTimeout(this);
        }
    }
    
    private boolean isReactiveWithNoOutstandingRequest() {
        final Object attribute = Channels.getAttribute(this.nettyResponseFuture.channel());
        return attribute instanceof StreamedResponsePublisher && !((StreamedResponsePublisher)attribute).hasOutstandingRequest();
    }
}
