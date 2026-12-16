// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api.stream;

import ru.elementcraft.commons.__libraries__.org.redisson.api.StreamMessageId;
import java.time.Duration;

public interface StreamReadArgs
{
    StreamReadArgs count(final int p0);
    
    StreamReadArgs timeout(final Duration p0);
    
    default StreamReadArgs greaterThan(final StreamMessageId id0) {
        return new StreamReadParams(id0);
    }
}
