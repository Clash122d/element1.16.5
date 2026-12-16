// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.decoder;

import java.util.Collection;
import java.util.LinkedHashSet;
import ru.elementcraft.commons.__libraries__.org.redisson.client.handler.State;
import java.util.List;
import java.util.Set;

public class ObjectSetReplayDecoder<T> implements MultiDecoder<Set<T>>
{
    @Override
    public Set<T> decode(final List<Object> parts, final State state) {
        return new LinkedHashSet<T>((Collection<? extends T>)parts);
    }
}
