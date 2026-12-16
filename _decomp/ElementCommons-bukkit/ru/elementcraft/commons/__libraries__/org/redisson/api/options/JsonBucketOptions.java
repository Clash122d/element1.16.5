// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api.options;

import ru.elementcraft.commons.__libraries__.org.redisson.codec.JsonCodec;

public interface JsonBucketOptions<V> extends CodecOptions<JsonBucketOptions<V>, JsonCodec>
{
    default <V> JsonBucketOptions<V> name(final String name) {
        return new JsonBucketParams<V>(name);
    }
}
