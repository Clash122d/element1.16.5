// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api.redisnode;

import java.time.Instant;
import java.util.concurrent.TimeUnit;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.Time;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RFuture;

public interface RedisNodeAsync
{
    RFuture<Map<String, String>> getMemoryStatisticsAsync();
    
    RFuture<Time> timeAsync();
    
    RFuture<Boolean> pingAsync();
    
    RFuture<Boolean> pingAsync(final long p0, final TimeUnit p1);
    
    RFuture<Map<String, String>> infoAsync(final RedisNode.InfoSection p0);
    
    RFuture<Map<String, String>> getConfigAsync(final String p0);
    
    RFuture<Void> setConfigAsync(final String p0, final String p1);
    
    RFuture<Void> bgSaveAsync();
    
    RFuture<Void> scheduleBgSaveAsync();
    
    RFuture<Void> saveAsync();
    
    RFuture<Instant> getLastSaveTimeAsync();
    
    RFuture<Void> bgRewriteAOFAsync();
    
    RFuture<Long> sizeAsync();
}
