// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.decoder;

import java.util.Iterator;
import java.util.Map;
import java.util.HashSet;
import java.util.Set;
import ru.elementcraft.commons.__libraries__.org.redisson.cluster.ClusterSlotRange;
import java.util.HashMap;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.StringCodec;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.Decoder;
import ru.elementcraft.commons.__libraries__.org.redisson.client.handler.State;
import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.Codec;

public class SlotsDecoder implements MultiDecoder<Object>
{
    @Override
    public Decoder<Object> getDecoder(final Codec codec, final int paramNum, final State state, final long size) {
        return StringCodec.INSTANCE.getValueDecoder();
    }
    
    @Override
    public Object decode(final List<Object> parts, final State state) {
        if (!parts.isEmpty() && parts.get(0) instanceof List) {
            final Map<ClusterSlotRange, Set<String>> result = new HashMap<ClusterSlotRange, Set<String>>();
            final List<List<Object>> rows = (List<List<Object>>)parts;
            for (final List<Object> row : rows) {
                final Iterator<Object> iterator = row.iterator();
                final Long startSlot = iterator.next();
                final Long endSlot = iterator.next();
                final ClusterSlotRange range = new ClusterSlotRange(startSlot.intValue(), endSlot.intValue());
                final Set<String> addresses = new HashSet<String>();
                while (iterator.hasNext()) {
                    final List<Object> addressParts = iterator.next();
                    addresses.add(addressParts.get(0) + ":" + addressParts.get(1));
                }
                result.put(range, addresses);
            }
            return result;
        }
        return parts;
    }
}
