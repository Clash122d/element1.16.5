// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api.options;

import java.time.Duration;
import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.Codec;

public final class PlainParams extends BaseOptions<PlainOptions, Codec> implements PlainOptions
{
    private final String name;
    
    PlainParams(final String name) {
        this.name = name;
    }
    
    public String getName() {
        return this.name;
    }
}
