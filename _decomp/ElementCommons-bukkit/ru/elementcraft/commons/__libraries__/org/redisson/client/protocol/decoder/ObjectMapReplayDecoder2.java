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
import ru.elementcraft.commons.__libraries__.org.redisson.client.handler.State;
import java.util.List;
import java.util.Map;

public class ObjectMapReplayDecoder2 implements MultiDecoder<Map<Object, Object>>
{
    @Override
    public Map<Object, Object> decode(final List<Object> parts, final State state) {
        final List<List<Object>> list = (List<List<Object>>)parts;
        return list.stream().filter(Objects::nonNull).collect((Collector<? super Object, ?, Map<Object, Object>>)Collectors.toMap(e -> e.get(0), e -> e.get(1), (a, b) -> a, (Supplier<R>)LinkedHashMap::new));
    }
}
