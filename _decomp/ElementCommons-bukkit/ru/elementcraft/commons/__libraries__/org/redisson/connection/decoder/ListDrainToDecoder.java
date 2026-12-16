// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.connection.decoder;

import ru.elementcraft.commons.__libraries__.org.redisson.client.handler.State;
import java.util.List;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.decoder.MultiDecoder;

public class ListDrainToDecoder<V> implements MultiDecoder<Integer>
{
    private Collection<Object> list;
    
    public ListDrainToDecoder(final Collection<Object> list) {
        this.list = list;
    }
    
    @Override
    public Integer decode(final List<Object> parts, final State state) {
        this.list.addAll(parts);
        return parts.size();
    }
}
