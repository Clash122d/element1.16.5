// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson;

import ru.elementcraft.commons.__libraries__.org.redisson.api.RFuture;
import ru.elementcraft.commons.__libraries__.org.redisson.client.RedisClient;

public interface ScanIterator
{
    ScanResult<Object> scanIterator(final String p0, final RedisClient p1, final String p2, final String p3, final int p4);
    
    RFuture<ScanResult<Object>> scanIteratorAsync(final String p0, final RedisClient p1, final String p2, final String p3, final int p4);
    
    boolean remove(final Object p0);
}
