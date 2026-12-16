// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.client.handler;

import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.CommandData;
import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelPromise;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.ChannelHandler;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.CommandsData;
import io.netty.handler.codec.MessageToByteEncoder;

@ChannelHandler.Sharable
public class CommandBatchEncoder extends MessageToByteEncoder<CommandsData>
{
    public static final CommandBatchEncoder INSTANCE;
    
    public void write(final ChannelHandlerContext ctx, final Object msg, final ChannelPromise promise) throws Exception {
        if (this.acceptOutboundMessage(msg) && !promise.setUncancellable()) {
            return;
        }
        super.write(ctx, msg, promise);
    }
    
    protected void encode(final ChannelHandlerContext ctx, final CommandsData msg, final ByteBuf out) throws Exception {
        final CommandEncoder encoder = (CommandEncoder)ctx.pipeline().get((Class)CommandEncoder.class);
        for (final CommandData<?, ?> commandData : msg.getCommands()) {
            encoder.encode(ctx, commandData, out);
        }
    }
    
    static {
        INSTANCE = new CommandBatchEncoder();
    }
}
