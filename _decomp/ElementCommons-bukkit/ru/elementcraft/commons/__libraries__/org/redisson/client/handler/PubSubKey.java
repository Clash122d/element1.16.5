// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.client.handler;

import java.util.Objects;
import ru.elementcraft.commons.__libraries__.org.redisson.client.ChannelName;

public class PubSubKey
{
    private final ChannelName channel;
    private final String operation;
    
    public PubSubKey(final ChannelName channel, final String operation) {
        this.channel = channel;
        this.operation = operation;
    }
    
    public ChannelName getChannel() {
        return this.channel;
    }
    
    public String getOperation() {
        return this.operation;
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final PubSubKey pubSubKey = (PubSubKey)o;
        return Objects.equals(this.channel, pubSubKey.channel) && Objects.equals(this.operation, pubSubKey.operation);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.channel, this.operation);
    }
}
