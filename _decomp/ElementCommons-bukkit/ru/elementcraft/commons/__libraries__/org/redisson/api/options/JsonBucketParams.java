// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api.options;

import java.time.Duration;
import ru.elementcraft.commons.__libraries__.org.redisson.codec.JsonCodec;

public final class JsonBucketParams<V> extends BaseOptions<JsonBucketOptions<V>, JsonCodec> implements JsonBucketOptions<V>
{
    private final String name;
    
    JsonBucketParams(final String name) {
        this.name = name;
    }
    
    public String getName() {
        return this.name;
    }
}
