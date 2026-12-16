// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api.redisnode;

import java.util.concurrent.TimeUnit;

public interface BaseRedisNodes
{
    boolean pingAll();
    
    boolean pingAll(final long p0, final TimeUnit p1);
}
