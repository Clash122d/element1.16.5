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

public class MapGetAllDecoder implements MultiDecoder<Map<Object, Object>>
{
    private final int shiftIndex;
    private final List<Object> args;
    private final boolean allowNulls;
    
    public MapGetAllDecoder(final List<Object> args, final int shiftIndex) {
        this(args, shiftIndex, false);
    }
    
    public MapGetAllDecoder(final List<Object> args, final int shiftIndex, final boolean allowNulls) {
        this.args = args;
        this.shiftIndex = shiftIndex;
        this.allowNulls = allowNulls;
    }
    
    @Override
    public Map<Object, Object> decode(final List<Object> parts, final State state) {
        if (parts.isEmpty()) {
            return new HashMap<Object, Object>();
        }
        final Map<Object, Object> result = new LinkedHashMap<Object, Object>(parts.size());
        for (int index = 0; index < parts.size() - this.shiftIndex; ++index) {
            final Object value = parts.get(index);
            if (this.allowNulls || value != null) {
                result.put(this.args.get(index + this.shiftIndex), value);
            }
        }
        return result;
    }
}
