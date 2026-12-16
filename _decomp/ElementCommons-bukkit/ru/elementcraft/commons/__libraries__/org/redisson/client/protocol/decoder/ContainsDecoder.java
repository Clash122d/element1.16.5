// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.decoder;

import java.util.Collections;
import ru.elementcraft.commons.__libraries__.org.redisson.client.handler.State;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

public class ContainsDecoder<T> implements MultiDecoder<List<T>>
{
    private final int shiftIndex = 0;
    private final List<T> args;
    
    public ContainsDecoder(final Collection<T> args) {
        if (args instanceof List) {
            this.args = (List)args;
        }
        else {
            this.args = new ArrayList<T>((Collection<? extends T>)args);
        }
    }
    
    @Override
    public List<T> decode(final List<Object> parts, final State state) {
        if (parts.isEmpty()) {
            return Collections.emptyList();
        }
        final List<T> result = new ArrayList<T>(parts.size());
        for (int index = 0; index < parts.size() - 0; ++index) {
            final Long value = parts.get(index);
            if (value == 1L) {
                result.add(this.args.get(index + 0));
            }
        }
        return result;
    }
}
