// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api.stream;

import java.time.Duration;
import ru.elementcraft.commons.__libraries__.org.redisson.api.StreamMessageId;

public final class StreamReadParams implements StreamReadArgs
{
    private final StreamMessageId id1;
    private int count;
    private Duration timeout;
    
    StreamReadParams(final StreamMessageId id1) {
        this.id1 = id1;
    }
    
    @Override
    public StreamReadArgs count(final int count) {
        this.count = count;
        return this;
    }
    
    @Override
    public StreamReadArgs timeout(final Duration timeout) {
        this.timeout = timeout;
        return this;
    }
    
    public StreamMessageId getId1() {
        return this.id1;
    }
    
    public int getCount() {
        return this.count;
    }
    
    public Duration getTimeout() {
        return this.timeout;
    }
}
