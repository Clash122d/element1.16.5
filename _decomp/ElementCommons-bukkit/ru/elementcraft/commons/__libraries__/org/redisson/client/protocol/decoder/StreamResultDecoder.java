// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.decoder;

import java.util.Iterator;
import java.util.LinkedHashMap;
import ru.elementcraft.commons.__libraries__.org.redisson.api.StreamMessageId;
import java.util.Map;
import java.util.HashMap;
import ru.elementcraft.commons.__libraries__.org.redisson.client.handler.State;
import java.util.List;

public class StreamResultDecoder implements MultiDecoder<Object>
{
    private final boolean firstResult;
    
    public StreamResultDecoder(final boolean firstResult) {
        this.firstResult = firstResult;
    }
    
    @Override
    public Object decode(final List<Object> parts, final State state) {
        final List<List<Object>> list = (List<List<Object>>)parts;
        final Map<String, Map<StreamMessageId, Map<Object, Object>>> result = new HashMap<String, Map<StreamMessageId, Map<Object, Object>>>();
        for (final List<Object> entries : list) {
            final List<List<Object>> streamEntries = entries.get(1);
            if (!streamEntries.isEmpty()) {
                final String name = entries.get(0);
                final Map<StreamMessageId, Map<Object, Object>> ee = new LinkedHashMap<StreamMessageId, Map<Object, Object>>();
                result.put(name, ee);
                for (final List<Object> se : streamEntries) {
                    ee.put(se.get(0), se.get(1));
                }
                if (this.firstResult) {
                    return ee;
                }
                continue;
            }
        }
        return result;
    }
}
