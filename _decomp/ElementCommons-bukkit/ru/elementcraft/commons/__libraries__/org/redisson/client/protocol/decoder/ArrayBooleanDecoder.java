// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.decoder;

import ru.elementcraft.commons.__libraries__.org.redisson.client.handler.State;
import java.util.List;

public class ArrayBooleanDecoder implements MultiDecoder<boolean[]>
{
    @Override
    public boolean[] decode(final List<Object> parts, final State state) {
        if (parts.isEmpty()) {
            return new boolean[0];
        }
        final boolean[] result = new boolean[parts.size()];
        for (int i = 0; i < parts.size(); ++i) {
            final Object part = parts.get(i);
            if (part instanceof Boolean) {
                result[i] = (boolean)part;
            }
            else {
                result[i] = false;
            }
        }
        return result;
    }
}
