// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.client.handler;

import org.slf4j.LoggerFactory;
import java.io.IOException;
import io.netty.channel.ChannelHandlerContext;
import java.util.regex.Pattern;
import org.slf4j.Logger;
import io.netty.channel.ChannelDuplexHandler;

public class ErrorsLoggingHandler extends ChannelDuplexHandler
{
    private static final Logger log;
    private static final Pattern IGNORABLE_ERROR_MESSAGE;
    
    public void exceptionCaught(final ChannelHandlerContext ctx, final Throwable cause) throws Exception {
        if (cause instanceof IOException) {
            final String message = String.valueOf(cause.getMessage()).toLowerCase();
            if (ErrorsLoggingHandler.IGNORABLE_ERROR_MESSAGE.matcher(message).matches()) {
                return;
            }
        }
        ErrorsLoggingHandler.log.error("Exception occured. Channel: {}", (Object)ctx.channel(), (Object)cause);
    }
    
    static {
        log = LoggerFactory.getLogger((Class)ErrorsLoggingHandler.class);
        IGNORABLE_ERROR_MESSAGE = Pattern.compile("^.*(?:connection.*(?:reset|closed|abort|broken)|broken.*pipe).*$", 2);
    }
}
