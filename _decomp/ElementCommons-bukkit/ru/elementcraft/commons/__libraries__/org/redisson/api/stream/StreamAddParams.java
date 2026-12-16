// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api.stream;

import ru.elementcraft.commons.__libraries__.org.redisson.api.StreamMessageId;
import java.util.Map;

public final class StreamAddParams<K, V> implements StreamAddArgs<K, V>, StreamTrimStrategyArgs<StreamAddArgs<K, V>>, StreamTrimLimitArgs<StreamAddArgs<K, V>>
{
    private final Map<K, V> entries;
    private boolean noMakeStream;
    private boolean trimStrict;
    private int maxLen;
    private StreamMessageId minId;
    private int limit;
    
    StreamAddParams(final Map<K, V> entries) {
        this.entries = entries;
    }
    
    @Override
    public StreamAddArgs<K, V> noMakeStream() {
        this.noMakeStream = true;
        return this;
    }
    
    @Override
    public StreamTrimStrategyArgs<StreamAddArgs<K, V>> trim() {
        this.trimStrict = true;
        return this;
    }
    
    @Override
    public StreamTrimStrategyArgs<StreamAddArgs<K, V>> trimNonStrict() {
        this.trimStrict = false;
        return this;
    }
    
    @Override
    public StreamTrimLimitArgs<StreamAddArgs<K, V>> maxLen(final int threshold) {
        this.maxLen = threshold;
        return this;
    }
    
    @Override
    public StreamTrimLimitArgs<StreamAddArgs<K, V>> minId(final StreamMessageId messageId) {
        this.minId = messageId;
        return this;
    }
    
    @Override
    public StreamAddArgs<K, V> noLimit() {
        this.limit = 0;
        return this;
    }
    
    @Override
    public StreamAddArgs<K, V> limit(final int size) {
        this.limit = size;
        return this;
    }
    
    public Map<K, V> getEntries() {
        return this.entries;
    }
    
    public boolean isNoMakeStream() {
        return this.noMakeStream;
    }
    
    public boolean isTrimStrict() {
        return this.trimStrict;
    }
    
    public int getMaxLen() {
        return this.maxLen;
    }
    
    public StreamMessageId getMinId() {
        return this.minId;
    }
    
    public int getLimit() {
        return this.limit;
    }
}
