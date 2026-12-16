// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.decoder;

import java.util.HashMap;
import java.util.Collections;
import ru.elementcraft.commons.__libraries__.org.redisson.client.handler.State;
import java.util.List;
import java.util.Map;

public class GeoPositionMapDecoder implements MultiDecoder<Map<Object, Object>>
{
    private final List<Object> args;
    
    public GeoPositionMapDecoder(final List<Object> args) {
        this.args = args;
    }
    
    @Override
    public Map<Object, Object> decode(final List<Object> parts, final State state) {
        if (parts.isEmpty()) {
            return Collections.emptyMap();
        }
        final Map<Object, Object> result = new HashMap<Object, Object>(parts.size());
        for (int index = 0; index < this.args.size(); ++index) {
            final Object value = parts.get(index);
            if (value != null) {
                if (value != Collections.emptyMap()) {
                    if (!(value instanceof List) || !((List)value).isEmpty()) {
                        result.put(this.args.get(index), value);
                    }
                }
            }
        }
        return result;
    }
}
