// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api.stream;

import ru.elementcraft.commons.__libraries__.org.redisson.api.StreamMessageId;
import java.time.Duration;

public interface StreamReadGroupArgs
{
    StreamReadGroupArgs noAck();
    
    StreamReadGroupArgs count(final int p0);
    
    StreamReadGroupArgs timeout(final Duration p0);
    
    default StreamReadGroupArgs neverDelivered() {
        return greaterThan(null);
    }
    
    default StreamReadGroupArgs greaterThan(final StreamMessageId id) {
        return new StreamReadGroupParams(id);
    }
}
