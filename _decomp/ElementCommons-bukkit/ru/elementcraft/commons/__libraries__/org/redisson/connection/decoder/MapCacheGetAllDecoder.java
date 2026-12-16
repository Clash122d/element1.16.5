// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.connection.decoder;

import java.util.ArrayList;
import java.util.Collections;
import ru.elementcraft.commons.__libraries__.org.redisson.client.handler.State;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.decoder.MultiDecoder;

public class MapCacheGetAllDecoder implements MultiDecoder<List<Object>>
{
    private final int shiftIndex;
    private final List<Object> args;
    private final boolean allowNulls;
    
    public MapCacheGetAllDecoder(final List<Object> args, final int shiftIndex) {
        this(args, shiftIndex, false);
    }
    
    public MapCacheGetAllDecoder(final List<Object> args, final int shiftIndex, final boolean allowNulls) {
        this.args = args;
        this.shiftIndex = shiftIndex;
        this.allowNulls = allowNulls;
    }
    
    @Override
    public List<Object> decode(final List<Object> parts, final State state) {
        if (parts.isEmpty()) {
            return Collections.emptyList();
        }
        final List<Object> result = new ArrayList<Object>(parts.size() * 5);
        for (int index = 0; index < parts.size(); index += 4) {
            final Object value = parts.get(index);
            if (this.allowNulls || value != null) {
                final Object key = this.args.get(index / 4 + this.shiftIndex);
                result.add(key);
                result.add(value);
                result.add(parts.get(index + 1));
                result.add(parts.get(index + 2));
                result.add(parts.get(index + 3));
            }
        }
        return result;
    }
}
