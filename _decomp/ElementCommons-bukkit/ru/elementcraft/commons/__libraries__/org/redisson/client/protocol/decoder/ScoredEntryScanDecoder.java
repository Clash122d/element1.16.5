// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.decoder;

import java.util.LinkedList;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.StringCodec;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.Decoder;
import ru.elementcraft.commons.__libraries__.org.redisson.client.handler.State;
import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.Codec;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.ScoredEntry;

public class ScoredEntryScanDecoder<T> implements MultiDecoder<ListScanResult<ScoredEntry<T>>>
{
    @Override
    public Decoder<Object> getDecoder(final Codec codec, final int paramNum, final State state, final long size) {
        return StringCodec.INSTANCE.getValueDecoder();
    }
    
    @Override
    public ListScanResult<ScoredEntry<T>> decode(final List<Object> parts, final State state) {
        final List<ScoredEntry<T>> result = new LinkedList<ScoredEntry<T>>();
        final List<Object> values = parts.get(1);
        for (int i = 0; i < values.size(); i += 2) {
            result.add(new ScoredEntry<T>(values.get(i + 1).doubleValue(), (T)values.get(i)));
        }
        return new ListScanResult<ScoredEntry<T>>(parts.get(0), result);
    }
}
