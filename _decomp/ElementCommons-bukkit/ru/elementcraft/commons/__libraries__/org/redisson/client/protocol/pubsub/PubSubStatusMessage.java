// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.pubsub;

import ru.elementcraft.commons.__libraries__.org.redisson.client.ChannelName;

public class PubSubStatusMessage implements Message
{
    private final PubSubType type;
    private final ChannelName channel;
    
    public PubSubStatusMessage(final PubSubType type, final ChannelName channel) {
        this.type = type;
        this.channel = channel;
    }
    
    @Override
    public ChannelName getChannel() {
        return this.channel;
    }
    
    public PubSubType getType() {
        return this.type;
    }
    
    @Override
    public String toString() {
        return "PubSubStatusMessage [type=" + this.type + ", channels=" + (Object)this.channel + "]";
    }
}
