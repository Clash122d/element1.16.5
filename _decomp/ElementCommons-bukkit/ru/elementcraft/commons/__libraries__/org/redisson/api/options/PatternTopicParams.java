// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api.options;

import java.time.Duration;
import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.Codec;

public final class PatternTopicParams extends BaseOptions<PatternTopicOptions, Codec> implements PatternTopicOptions
{
    private final String pattern;
    
    PatternTopicParams(final String pattern) {
        this.pattern = pattern;
    }
    
    public String getPattern() {
        return this.pattern;
    }
}
