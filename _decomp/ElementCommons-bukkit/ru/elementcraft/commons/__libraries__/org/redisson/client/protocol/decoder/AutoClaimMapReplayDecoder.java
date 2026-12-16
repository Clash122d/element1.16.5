// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.decoder;

import java.util.stream.Collector;
import java.util.function.Supplier;
import java.util.stream.Collectors;
import java.util.LinkedHashMap;
import java.util.function.Predicate;
import java.util.Objects;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.Decoder;
import ru.elementcraft.commons.__libraries__.org.redisson.client.handler.State;
import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.Codec;

public class AutoClaimMapReplayDecoder implements MultiDecoder<Object>
{
    @Override
    public Decoder<Object> getDecoder(final Codec codec, final int paramNum, final State state, final long size) {
        if (state.getValue() != null) {
            return new StreamIdDecoder();
        }
        return super.getDecoder(codec, paramNum, state, size);
    }
    
    @Override
    public Object decode(final List<Object> parts, final State state) {
        if (state.getValue() != null) {
            return parts;
        }
        state.setValue(true);
        final List<List<Object>> list = (List<List<Object>>)parts;
        return list.stream().filter(Objects::nonNull).collect((Collector<? super Object, ?, Object>)Collectors.toMap(e -> e.get(0), e -> e.get(1), (a, b) -> a, (Supplier<R>)LinkedHashMap::new));
    }
}
