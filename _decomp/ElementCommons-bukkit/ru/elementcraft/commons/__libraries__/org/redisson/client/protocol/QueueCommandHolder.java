// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.client.protocol;

import io.netty.channel.ChannelPromise;
import java.util.concurrent.atomic.AtomicBoolean;

public class QueueCommandHolder
{
    final AtomicBoolean sent;
    final ChannelPromise channelPromise;
    final QueueCommand command;
    
    public QueueCommandHolder(final QueueCommand command, final ChannelPromise channelPromise) {
        this.sent = new AtomicBoolean();
        this.command = command;
        this.channelPromise = channelPromise;
    }
    
    public QueueCommand getCommand() {
        return this.command;
    }
    
    public ChannelPromise getChannelPromise() {
        return this.channelPromise;
    }
    
    public boolean trySend() {
        return this.sent.compareAndSet(false, true);
    }
    
    @Override
    public String toString() {
        return "QueueCommandHolder [command=" + this.command + "]";
    }
}
