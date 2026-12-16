// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api.options;

import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.Codec;

public interface PatternTopicOptions extends CodecOptions<PatternTopicOptions, Codec>
{
    default PatternTopicOptions pattern(final String pattern) {
        return new PatternTopicParams(pattern);
    }
}
