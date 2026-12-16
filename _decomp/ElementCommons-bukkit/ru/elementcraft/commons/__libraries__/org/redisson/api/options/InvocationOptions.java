// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api.options;

import java.time.Duration;

public interface InvocationOptions<T extends InvocationOptions<T>>
{
    T timeout(final Duration p0);
    
    T retryAttempts(final int p0);
    
    T retryInterval(final Duration p0);
}
