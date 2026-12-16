// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.asynchttpclient.channel;

import java.util.Collections;
import java.util.Map;
import java.util.function.Predicate;
import io.netty.channel.Channel;

public enum NoopChannelPool implements ChannelPool
{
    INSTANCE;
    
    @Override
    public boolean offer(final Channel channel, final Object partitionKey) {
        return false;
    }
    
    @Override
    public Channel poll(final Object partitionKey) {
        return null;
    }
    
    @Override
    public boolean removeAll(final Channel channel) {
        return false;
    }
    
    @Override
    public boolean isOpen() {
        return true;
    }
    
    @Override
    public void destroy() {
    }
    
    @Override
    public void flushPartitions(final Predicate<Object> predicate) {
    }
    
    @Override
    public Map<String, Long> getIdleChannelCountPerHost() {
        return Collections.emptyMap();
    }
}
