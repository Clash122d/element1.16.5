// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api.stream;

import ru.elementcraft.commons.__libraries__.org.redisson.api.StreamMessageId;

public interface StreamTrimArgs
{
    default StreamTrimLimitArgs<StreamTrimArgs> maxLen(final int threshold) {
        return new StreamTrimParams(threshold);
    }
    
    default StreamTrimLimitArgs<StreamTrimArgs> minId(final StreamMessageId messageId) {
        return new StreamTrimParams(messageId);
    }
}
