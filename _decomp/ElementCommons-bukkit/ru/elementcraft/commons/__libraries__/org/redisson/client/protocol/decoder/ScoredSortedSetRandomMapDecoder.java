// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.decoder;

import java.util.stream.Stream;
import java.util.stream.Collectors;
import java.util.Map;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.DoubleCodec;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.Decoder;
import ru.elementcraft.commons.__libraries__.org.redisson.client.handler.State;
import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.Codec;

public class ScoredSortedSetRandomMapDecoder extends ObjectMapReplayDecoder<Object, Object>
{
    @Override
    public Decoder<Object> getDecoder(final Codec codec, final int paramNum, final State state, final long size) {
        if (paramNum % 2 == 0) {
            return super.getDecoder(codec, paramNum, state, size);
        }
        return DoubleCodec.INSTANCE.getValueDecoder();
    }
    
    @Override
    public Map<Object, Object> decode(final List<Object> parts, final State state) {
        if (!parts.isEmpty() && parts.get(0) instanceof Map) {
            return parts.stream().flatMap(v -> v.entrySet().stream()).collect(Collectors.toMap(v -> v.getKey(), v -> v.getValue()));
        }
        return super.decode(parts, state);
    }
}
