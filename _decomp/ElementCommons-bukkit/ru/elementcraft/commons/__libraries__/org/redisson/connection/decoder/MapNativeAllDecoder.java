// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.connection.decoder;

import java.util.LinkedHashMap;
import java.util.HashMap;
import ru.elementcraft.commons.__libraries__.org.redisson.client.handler.State;
import java.util.List;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.decoder.MultiDecoder;

public class MapNativeAllDecoder implements MultiDecoder<Map<Object, Object>>
{
    private final List<Object> args;
    private final Class<?> valueClass;
    
    public MapNativeAllDecoder(final List<Object> args, final Class<?> valueClass) {
        this.args = args;
        this.valueClass = valueClass;
    }
    
    @Override
    public Map<Object, Object> decode(final List<Object> parts, final State state) {
        if (parts.isEmpty()) {
            return new HashMap<Object, Object>();
        }
        final Map<Object, Object> result = new LinkedHashMap<Object, Object>(parts.size());
        for (int index = 0; index < parts.size(); ++index) {
            final Long value = parts.get(index);
            if (value != -2L || this.valueClass == Long.class) {
                if (this.valueClass == Boolean.class) {
                    result.put(this.args.get(index), value == 1L);
                }
                else {
                    result.put(this.args.get(index), value);
                }
            }
        }
        return result;
    }
}
