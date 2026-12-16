// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.client.handler;

import io.netty.util.concurrent.Future;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.QueueCommand;
import io.netty.channel.ChannelPromise;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.redisson.client.WriteRedisConnectionException;
import ru.elementcraft.commons.__libraries__.org.redisson.misc.LogHelper;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedDeque;
import io.netty.channel.ChannelHandlerContext;
import ru.elementcraft.commons.__libraries__.org.redisson.misc.SpinLock;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.QueueCommandHolder;
import java.util.Deque;
import io.netty.util.AttributeKey;
import io.netty.channel.ChannelDuplexHandler;

public class CommandsQueue extends ChannelDuplexHandler
{
    public static final AttributeKey<Deque<QueueCommandHolder>> COMMANDS_QUEUE;
    private final SpinLock lock;
    
    public CommandsQueue() {
        this.lock = new SpinLock();
    }
    
    public void channelRegistered(final ChannelHandlerContext ctx) throws Exception {
        super.channelRegistered(ctx);
        ctx.channel().attr((AttributeKey)CommandsQueue.COMMANDS_QUEUE).set((Object)new ConcurrentLinkedDeque());
    }
    
    public void channelInactive(final ChannelHandlerContext ctx) throws Exception {
        final Queue<QueueCommandHolder> queue = (Queue<QueueCommandHolder>)ctx.channel().attr((AttributeKey)CommandsQueue.COMMANDS_QUEUE).get();
        final Iterator<QueueCommandHolder> iterator = queue.iterator();
        while (iterator.hasNext()) {
            final QueueCommandHolder command = iterator.next();
            if (command.getCommand().isBlockingCommand()) {
                continue;
            }
            iterator.remove();
            command.getChannelPromise().tryFailure((Throwable)new WriteRedisConnectionException("Channel has been closed! Can't write command: " + LogHelper.toString(command.getCommand()) + " to channel: " + ctx.channel()));
        }
        super.channelInactive(ctx);
    }
    
    public void write(final ChannelHandlerContext ctx, final Object msg, final ChannelPromise promise) throws Exception {
        if (msg instanceof QueueCommand) {
            final QueueCommand data = (QueueCommand)msg;
            final QueueCommandHolder holder = new QueueCommandHolder(data, promise);
            final Queue<QueueCommandHolder> queue = (Queue<QueueCommandHolder>)ctx.channel().attr((AttributeKey)CommandsQueue.COMMANDS_QUEUE).get();
            holder.getChannelPromise().addListener(future -> {
                if (!future.isSuccess()) {
                    queue.remove(holder);
                }
            });
            this.lock.executeInterruptibly(() -> {
                try {
                    queue.add(holder);
                    ctx.writeAndFlush((Object)data, holder.getChannelPromise());
                }
                catch (final Exception e) {
                    queue.remove(holder);
                    throw e;
                }
            });
        }
        else {
            super.write(ctx, msg, promise);
        }
    }
    
    static {
        COMMANDS_QUEUE = AttributeKey.valueOf("COMMANDS_QUEUE");
    }
}
