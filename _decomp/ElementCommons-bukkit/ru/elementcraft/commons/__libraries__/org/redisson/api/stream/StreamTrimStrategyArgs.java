// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api.stream;

import ru.elementcraft.commons.__libraries__.org.redisson.api.StreamMessageId;

public interface StreamTrimStrategyArgs<T>
{
    StreamTrimLimitArgs<T> maxLen(final int p0);
    
    StreamTrimLimitArgs<T> minId(final StreamMessageId p0);
}
