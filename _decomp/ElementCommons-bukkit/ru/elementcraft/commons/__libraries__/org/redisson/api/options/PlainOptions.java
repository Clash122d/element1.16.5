// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api.options;

import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.Codec;

public interface PlainOptions extends CodecOptions<PlainOptions, Codec>
{
    default PlainOptions name(final String name) {
        return new PlainParams(name);
    }
}
