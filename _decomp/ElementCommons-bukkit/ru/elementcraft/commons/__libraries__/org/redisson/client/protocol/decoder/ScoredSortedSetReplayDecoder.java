// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.decoder;

import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.DoubleCodec;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.Decoder;
import ru.elementcraft.commons.__libraries__.org.redisson.client.handler.State;
import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.Codec;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.ScoredEntry;
import java.util.List;

public class ScoredSortedSetReplayDecoder<T> implements MultiDecoder<List<ScoredEntry<T>>>
{
    @Override
    public Decoder<Object> getDecoder(final Codec codec, final int paramNum, final State state, final long size) {
        if (paramNum % 2 != 0) {
            return DoubleCodec.INSTANCE.getValueDecoder();
        }
        return super.getDecoder(codec, paramNum, state, size);
    }
    
    @Override
    public List<ScoredEntry<T>> decode(final List<Object> parts, final State state) {
        final List<ScoredEntry<T>> result = new ArrayList<ScoredEntry<T>>();
        for (int i = 0; i < parts.size(); i += 2) {
            result.add(new ScoredEntry<T>(parts.get(i + 1).doubleValue(), (T)parts.get(i)));
        }
        return result;
    }
}
