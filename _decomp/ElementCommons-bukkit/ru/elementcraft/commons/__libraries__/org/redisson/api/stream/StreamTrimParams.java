// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api.stream;

import ru.elementcraft.commons.__libraries__.org.redisson.api.StreamMessageId;

public final class StreamTrimParams implements StreamTrimStrategyArgs<StreamTrimArgs>, StreamTrimArgs, StreamTrimLimitArgs<StreamTrimArgs>
{
    Integer maxLen;
    StreamMessageId minId;
    int limit;
    
    StreamTrimParams(final int threshold) {
        this.maxLen = threshold;
    }
    
    StreamTrimParams(final StreamMessageId minId) {
        this.minId = minId;
    }
    
    @Override
    public StreamTrimLimitArgs<StreamTrimArgs> maxLen(final int threshold) {
        this.maxLen = threshold;
        return this;
    }
    
    @Override
    public StreamTrimLimitArgs<StreamTrimArgs> minId(final StreamMessageId messageId) {
        this.minId = messageId;
        return this;
    }
    
    @Override
    public StreamTrimArgs noLimit() {
        this.limit = 0;
        return this;
    }
    
    @Override
    public StreamTrimArgs limit(final int size) {
        this.limit = size;
        return this;
    }
    
    public Integer getMaxLen() {
        return this.maxLen;
    }
    
    public StreamMessageId getMinId() {
        return this.minId;
    }
    
    public int getLimit() {
        return this.limit;
    }
}
