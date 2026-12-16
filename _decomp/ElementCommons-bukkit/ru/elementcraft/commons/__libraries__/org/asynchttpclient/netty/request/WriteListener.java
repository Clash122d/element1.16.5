// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.asynchttpclient.netty.request;

import org.slf4j.LoggerFactory;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.netty.channel.Channels;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.netty.future.StackTraceInspector;
import javax.net.ssl.SSLException;
import java.nio.channels.ClosedChannelException;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.netty.channel.ChannelState;
import io.netty.channel.Channel;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.handler.ProgressAsyncHandler;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.netty.NettyResponseFuture;
import org.slf4j.Logger;

public abstract class WriteListener
{
    private static final Logger LOGGER;
    protected final NettyResponseFuture<?> future;
    final ProgressAsyncHandler<?> progressAsyncHandler;
    final boolean notifyHeaders;
    
    WriteListener(final NettyResponseFuture<?> future, final boolean notifyHeaders) {
        this.future = future;
        this.progressAsyncHandler = ((future.getAsyncHandler() instanceof ProgressAsyncHandler) ? ((ProgressAsyncHandler)future.getAsyncHandler()) : null);
        this.notifyHeaders = notifyHeaders;
    }
    
    private void abortOnThrowable(final Channel channel, final Throwable cause) {
        if (this.future.getChannelState() == ChannelState.POOLED && (cause instanceof IllegalStateException || cause instanceof ClosedChannelException || cause instanceof SSLException || StackTraceInspector.recoverOnReadOrWriteException(cause))) {
            WriteListener.LOGGER.debug("Write exception on pooled channel, letting retry trigger", cause);
        }
        else {
            this.future.abort(cause);
        }
        Channels.silentlyCloseChannel(channel);
    }
    
    void operationComplete(final Channel channel, final Throwable cause) {
        this.future.touch();
        if (cause != null) {
            this.abortOnThrowable(channel, cause);
            return;
        }
        if (this.progressAsyncHandler != null) {
            final boolean startPublishing = !this.future.isInAuth() && !this.future.isInProxyAuth();
            if (startPublishing) {
                if (this.notifyHeaders) {
                    this.progressAsyncHandler.onHeadersWritten();
                }
                else {
                    this.progressAsyncHandler.onContentWritten();
                }
            }
        }
    }
    
    static {
        LOGGER = LoggerFactory.getLogger((Class)WriteListener.class);
    }
}
