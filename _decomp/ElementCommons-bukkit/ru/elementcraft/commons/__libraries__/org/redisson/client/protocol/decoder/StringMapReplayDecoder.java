// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.decoder;

import ru.elementcraft.commons.__libraries__.org.redisson.client.handler.State;
import java.util.List;
import java.util.Map;

public class StringMapReplayDecoder implements MultiDecoder<Map<String, String>>
{
    @Override
    public Map<String, String> decode(final List<Object> parts, final State state) {
        final Map<String, String> result = (Map<String, String>)MultiDecoder.newLinkedHashMap(parts.size() / 2);
        for (int i = 0; i < parts.size(); ++i) {
            if (i % 2 != 0) {
                result.put(parts.get(i - 1).toString(), parts.get(i).toString());
            }
        }
        return result;
    }
}
