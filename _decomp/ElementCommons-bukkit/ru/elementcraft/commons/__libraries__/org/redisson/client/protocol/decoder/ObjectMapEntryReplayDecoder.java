// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.decoder;

import java.util.List;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.Decoder;
import ru.elementcraft.commons.__libraries__.org.redisson.client.handler.State;
import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.Codec;
import java.util.Map;
import java.util.Set;

public class ObjectMapEntryReplayDecoder implements MultiDecoder<Set<Map.Entry<Object, Object>>>
{
    @Override
    public Decoder<Object> getDecoder(final Codec codec, final int paramNum, final State state, final long size) {
        if (paramNum % 2 != 0) {
            return codec.getMapValueDecoder();
        }
        return codec.getMapKeyDecoder();
    }
    
    @Override
    public Set<Map.Entry<Object, Object>> decode(final List<Object> parts, final State state) {
        final Map<Object, Object> result = MultiDecoder.newLinkedHashMap(parts.size() / 2);
        for (int i = 0; i < parts.size(); ++i) {
            if (i % 2 != 0) {
                result.put(parts.get(i - 1), parts.get(i));
            }
        }
        return result.entrySet();
    }
}
