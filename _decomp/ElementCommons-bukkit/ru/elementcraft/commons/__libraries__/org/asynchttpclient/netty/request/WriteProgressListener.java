// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.asynchttpclient.netty.request;

import io.netty.util.concurrent.Future;
import io.netty.util.concurrent.ProgressiveFuture;
import io.netty.channel.ChannelProgressiveFuture;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.netty.NettyResponseFuture;
import io.netty.channel.ChannelProgressiveFutureListener;

public class WriteProgressListener extends WriteListener implements ChannelProgressiveFutureListener
{
    private final long expectedTotal;
    private long lastProgress;
    
    public WriteProgressListener(final NettyResponseFuture<?> future, final boolean notifyHeaders, final long expectedTotal) {
        super(future, notifyHeaders);
        this.lastProgress = 0L;
        this.expectedTotal = expectedTotal;
    }
    
    public void operationComplete(final ChannelProgressiveFuture cf) {
        this.operationComplete(cf.channel(), cf.cause());
    }
    
    public void operationProgressed(final ChannelProgressiveFuture f, final long progress, long total) {
        this.future.touch();
        if (this.progressAsyncHandler != null && !this.notifyHeaders) {
            final long lastLastProgress = this.lastProgress;
            this.lastProgress = progress;
            if (total < 0L) {
                total = this.expectedTotal;
            }
            if (progress != lastLastProgress) {
                this.progressAsyncHandler.onContentWriteProgress(progress - lastLastProgress, progress, total);
            }
        }
    }
}
