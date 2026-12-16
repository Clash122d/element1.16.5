// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api;

import java.util.concurrent.TimeUnit;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.Time;
import java.util.Map;

@Deprecated
public interface NodeAsync
{
    RFuture<Map<String, String>> infoAsync(final Node.InfoSection p0);
    
    RFuture<Time> timeAsync();
    
    RFuture<Boolean> pingAsync();
    
    RFuture<Boolean> pingAsync(final long p0, final TimeUnit p1);
    
    RFuture<Map<String, String>> clusterInfoAsync();
}
