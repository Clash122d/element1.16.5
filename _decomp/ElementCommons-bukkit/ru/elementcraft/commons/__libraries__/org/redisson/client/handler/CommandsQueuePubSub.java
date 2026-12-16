// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.client.handler;

import io.netty.channel.ChannelFuture;
import java.util.Iterator;
import io.netty.util.concurrent.GenericFutureListener;
import ru.elementcraft.commons.__libraries__.org.redisson.client.ChannelName;
import io.netty.channel.ChannelPromise;
import ru.elementcraft.commons.__libraries__.org.redisson.client.WriteRedisConnectionException;
import ru.elementcraft.commons.__libraries__.org.redisson.misc.LogHelper;
import io.netty.channel.ChannelHandlerContext;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.CommandData;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.QueueCommand;
import io.netty.channel.Channel;
import java.util.concurrent.ConcurrentLinkedQueue;
import io.netty.channel.ChannelFutureListener;
import java.util.Queue;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.QueueCommandHolder;
import io.netty.util.AttributeKey;
import io.netty.channel.ChannelDuplexHandler;

public class CommandsQueuePubSub extends ChannelDuplexHandler
{
    public static final AttributeKey<QueueCommandHolder> CURRENT_COMMAND;
    private final Queue<QueueCommandHolder> queue;
    private final ChannelFutureListener listener;
    
    public CommandsQueuePubSub() {
        this.queue = new ConcurrentLinkedQueue<QueueCommandHolder>();
        this.listener = (future -> {
            if (!future.isSuccess() && future.channel().isActive()) {
                this.sendNextCommand(future.channel());
            }
        });
    }
    
    public void sendNextCommand(final Channel channel) {
        final QueueCommandHolder holder = (QueueCommandHolder)channel.attr((AttributeKey)CommandsQueuePubSub.CURRENT_COMMAND).getAndSet((Object)null);
        if (holder != null) {
            this.queue.poll();
        }
        else {
            final QueueCommandHolder c = this.queue.peek();
            if (c != null) {
                final QueueCommand data = c.getCommand();
                final List<CommandData<Object, Object>> pubSubOps = data.getPubSubOperations();
                if (!pubSubOps.isEmpty()) {
                    this.queue.poll();
                }
            }
        }
        this.sendData(channel);
    }
    
    public void channelInactive(final ChannelHandlerContext ctx) throws Exception {
        while (true) {
            final QueueCommandHolder command = this.queue.poll();
            if (command == null) {
                break;
            }
            command.getChannelPromise().tryFailure((Throwable)new WriteRedisConnectionException("Channel has been closed! Can't write command: " + LogHelper.toString(command.getCommand()) + " to channel: " + ctx.channel()));
        }
        super.channelInactive(ctx);
    }
    
    public void write(final ChannelHandlerContext ctx, final Object msg, final ChannelPromise promise) throws Exception {
        if (msg instanceof QueueCommand) {
            final QueueCommand data = (QueueCommand)msg;
            final QueueCommandHolder holder = this.queue.peek();
            if (holder != null && holder.getCommand() == data) {
                super.write(ctx, msg, promise);
            }
            else {
                this.queue.add(new QueueCommandHolder(data, promise));
                this.sendData(ctx.channel());
            }
        }
        else {
            super.write(ctx, msg, promise);
        }
    }
    
    private void sendData(final Channel ch) {
        final QueueCommandHolder holder = this.queue.peek();
        if (holder != null && holder.trySend()) {
            final QueueCommand data = holder.getCommand();
            final List<CommandData<Object, Object>> pubSubOps = data.getPubSubOperations();
            if (!pubSubOps.isEmpty()) {
                for (final CommandData<Object, Object> cd : pubSubOps) {
                    for (final Object channel : cd.getParams()) {
                        ((CommandPubSubDecoder)ch.pipeline().get((Class)CommandPubSubDecoder.class)).addPubSubCommand((ChannelName)channel, cd);
                    }
                }
            }
            else {
                ch.attr((AttributeKey)CommandsQueuePubSub.CURRENT_COMMAND).set((Object)holder);
            }
            holder.getChannelPromise().addListener((GenericFutureListener)this.listener);
            ch.writeAndFlush((Object)data, holder.getChannelPromise());
        }
    }
    
    static {
        CURRENT_COMMAND = AttributeKey.valueOf("promise");
    }
}
