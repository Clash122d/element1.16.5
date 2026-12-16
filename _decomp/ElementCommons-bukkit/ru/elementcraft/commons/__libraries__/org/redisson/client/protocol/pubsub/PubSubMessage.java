// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.pubsub;

import ru.elementcraft.commons.__libraries__.org.redisson.client.ChannelName;

public class PubSubMessage implements Message
{
    private final ChannelName channel;
    private final Object value;
    
    public PubSubMessage(final ChannelName channel, final Object value) {
        this.channel = channel;
        this.value = value;
    }
    
    @Override
    public ChannelName getChannel() {
        return this.channel;
    }
    
    public Object getValue() {
        return this.value;
    }
    
    @Override
    public String toString() {
        return "Message [channel=" + (Object)this.channel + ", value=" + this.value + "]";
    }
}
