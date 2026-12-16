// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.pubsub;

import ru.elementcraft.commons.__libraries__.org.redisson.client.ChannelName;

public class PubSubPatternMessage implements Message
{
    private final ChannelName pattern;
    private final ChannelName channel;
    private final Object value;
    
    public PubSubPatternMessage(final ChannelName pattern, final ChannelName channel, final Object value) {
        this.pattern = pattern;
        this.channel = channel;
        this.value = value;
    }
    
    public ChannelName getPattern() {
        return this.pattern;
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
        return "PubSubPatternMessage [pattern=" + (Object)this.pattern + ", channel=" + (Object)this.channel + ", value=" + this.value + "]";
    }
}
