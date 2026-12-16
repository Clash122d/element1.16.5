// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api.stream;

import java.time.Duration;
import ru.elementcraft.commons.__libraries__.org.redisson.api.StreamMessageId;
import java.util.Map;

public final class StreamMultiReadGroupParams implements StreamMultiReadGroupArgs
{
    private final StreamReadGroupParams params;
    private final Map<String, StreamMessageId> offsets;
    
    StreamMultiReadGroupParams(final StreamMessageId id1, final Map<String, StreamMessageId> offsets) {
        this.params = new StreamReadGroupParams(id1);
        this.offsets = offsets;
    }
    
    @Override
    public StreamMultiReadGroupArgs noAck() {
        this.params.noAck();
        return this;
    }
    
    @Override
    public StreamMultiReadGroupArgs count(final int count) {
        this.params.count(count);
        return this;
    }
    
    @Override
    public StreamMultiReadGroupArgs timeout(final Duration timeout) {
        this.params.timeout(timeout);
        return this;
    }
    
    public boolean isNoAck() {
        return this.params.isNoAck();
    }
    
    public StreamMessageId getId1() {
        return this.params.getId1();
    }
    
    public Map<String, StreamMessageId> getOffsets() {
        return this.offsets;
    }
    
    public int getCount() {
        return this.params.getCount();
    }
    
    public Duration getTimeout() {
        return this.params.getTimeout();
    }
}
