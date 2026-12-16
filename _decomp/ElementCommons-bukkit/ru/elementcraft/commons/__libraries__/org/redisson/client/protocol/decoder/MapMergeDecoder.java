// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.decoder;

import java.util.stream.Stream;
import java.util.stream.Collectors;
import ru.elementcraft.commons.__libraries__.org.redisson.client.handler.State;
import java.util.List;
import java.util.Map;

public class MapMergeDecoder implements MultiDecoder<Map<Object, Object>>
{
    @Override
    public Map<Object, Object> decode(final List<Object> parts, final State state) {
        return parts.stream().flatMap(l -> ((Map)l).entrySet().stream()).collect(Collectors.toMap(v -> v.getKey(), v -> v.getValue()));
    }
}
