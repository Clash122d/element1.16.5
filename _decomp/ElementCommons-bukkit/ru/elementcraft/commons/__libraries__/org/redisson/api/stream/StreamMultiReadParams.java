// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api.stream;

import java.time.Duration;
import ru.elementcraft.commons.__libraries__.org.redisson.api.StreamMessageId;
import java.util.Map;

public final class StreamMultiReadParams implements StreamMultiReadArgs
{
    private final StreamReadParams params;
    private final Map<String, StreamMessageId> offsets;
    
    StreamMultiReadParams(final StreamMessageId id1, final Map<String, StreamMessageId> offsets) {
        this.params = new StreamReadParams(id1);
        this.offsets = offsets;
    }
    
    @Override
    public StreamMultiReadArgs count(final int count) {
        this.params.count(count);
        return this;
    }
    
    @Override
    public StreamMultiReadArgs timeout(final Duration timeout) {
        this.params.timeout(timeout);
        return this;
    }
    
    public StreamMessageId getId1() {
        return this.params.getId1();
    }
    
    public int getCount() {
        return this.params.getCount();
    }
    
    public Duration getTimeout() {
        return this.params.getTimeout();
    }
    
    public Map<String, StreamMessageId> getOffsets() {
        return this.offsets;
    }
}
