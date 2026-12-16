// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.asynchttpclient.channel;

import java.util.Map;
import java.util.function.Predicate;
import io.netty.channel.Channel;

public interface ChannelPool
{
    boolean offer(final Channel p0, final Object p1);
    
    Channel poll(final Object p0);
    
    boolean removeAll(final Channel p0);
    
    boolean isOpen();
    
    void destroy();
    
    void flushPartitions(final Predicate<Object> p0);
    
    Map<String, Long> getIdleChannelCountPerHost();
}
