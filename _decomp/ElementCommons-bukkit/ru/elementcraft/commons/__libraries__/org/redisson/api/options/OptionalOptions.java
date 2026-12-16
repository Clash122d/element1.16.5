// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api.options;

import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.Codec;

public interface OptionalOptions extends CodecOptions<OptionalOptions, Codec>
{
    default OptionalOptions defaults() {
        return new OptionalParams();
    }
}
