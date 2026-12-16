// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.decoder;

import ru.elementcraft.commons.__libraries__.org.redisson.client.handler.State;
import java.util.List;

public class ListIteratorReplayDecoder implements MultiDecoder<ListIteratorResult<Object>>
{
    @Override
    public ListIteratorResult<Object> decode(final List<Object> parts, final State state) {
        return new ListIteratorResult<Object>(parts.get(0), Long.valueOf(parts.get(1).toString()));
    }
}
