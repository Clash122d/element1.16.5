// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.decoder;

import java.util.LinkedHashMap;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.StringCodec;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.Decoder;
import ru.elementcraft.commons.__libraries__.org.redisson.client.handler.State;
import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.Codec;

public interface MultiDecoder<T>
{
    default Decoder<Object> getDecoder(Codec codec, final int paramNum, final State state, final long size) {
        if (codec == null) {
            codec = StringCodec.INSTANCE;
        }
        return codec.getValueDecoder();
    }
    
    T decode(final List<Object> p0, final State p1);
    
    default <K, V> LinkedHashMap<K, V> newLinkedHashMap(final int expectedSize) {
        if (expectedSize < 3) {
            return new LinkedHashMap<K, V>(expectedSize + 1);
        }
        return new LinkedHashMap<K, V>((int)Math.ceil(expectedSize / 0.75));
    }
}
