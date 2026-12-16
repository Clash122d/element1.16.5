// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson;

import java.util.Collection;
import ru.elementcraft.commons.__libraries__.org.redisson.client.RedisClient;

public interface ScanResult<R>
{
    void setRedisClient(final RedisClient p0);
    
    RedisClient getRedisClient();
    
    String getPos();
    
    Collection<R> getValues();
}
