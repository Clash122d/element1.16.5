// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.blib.configuration.adapter.codec;

import blib.com.mojang.serialization.DynamicOps;
import org.by1337.blib.configuration.YamlOps;
import blib.com.mojang.datafixers.util.Pair;
import blib.com.mojang.serialization.Codec;
import org.by1337.blib.configuration.YamlValue;

public interface YamlCodec<T>
{
    T decode(final YamlValue p0);
    
    YamlValue encode(final T p0);
    
    default <E> YamlCodec<E> codecOf(final Codec<E> codec) {
        return new YamlCodec<E>() {
            @Override
            public E decode(final YamlValue value) {
                return ((Pair)codec.decode(YamlOps.INSTANCE, value).getOrThrow()).getFirst();
            }
            
            @Override
            public YamlValue encode(final E value) {
                return (YamlValue)codec.encodeStart(YamlOps.INSTANCE, value).getOrThrow();
            }
        };
    }
}
