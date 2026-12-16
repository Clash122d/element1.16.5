// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api.options;

import java.time.Duration;
import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.Codec;

public final class CommonParams extends BaseOptions<CommonOptions, Codec> implements CommonOptions
{
    private final String name;
    
    CommonParams(final String name) {
        this.name = name;
    }
    
    public String getName() {
        return this.name;
    }
}
