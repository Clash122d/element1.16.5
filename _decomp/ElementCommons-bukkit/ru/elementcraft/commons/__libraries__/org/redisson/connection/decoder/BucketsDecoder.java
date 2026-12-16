// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.connection.decoder;

import java.util.HashMap;
import ru.elementcraft.commons.__libraries__.org.redisson.client.handler.State;
import java.util.List;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.decoder.MultiDecoder;

public class BucketsDecoder implements MultiDecoder<Map<Object, Object>>
{
    private final List<Object> keys;
    
    public BucketsDecoder(final List<Object> keys) {
        this.keys = keys;
    }
    
    @Override
    public Map<Object, Object> decode(final List<Object> parts, final State state) {
        final Map<Object, Object> result = new HashMap<Object, Object>();
        for (int i = 0; i < parts.size(); ++i) {
            result.put(this.keys.get(i), parts.get(i));
        }
        return result;
    }
}
