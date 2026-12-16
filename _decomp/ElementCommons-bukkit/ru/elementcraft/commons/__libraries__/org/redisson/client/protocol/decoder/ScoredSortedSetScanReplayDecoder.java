// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.decoder;

import java.util.List;
import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.StringCodec;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.Decoder;
import ru.elementcraft.commons.__libraries__.org.redisson.client.handler.State;
import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.Codec;

public class ScoredSortedSetScanReplayDecoder implements MultiDecoder<ListScanResult<Object>>
{
    @Override
    public Decoder<Object> getDecoder(final Codec codec, final int paramNum, final State state, final long size) {
        return StringCodec.INSTANCE.getValueDecoder();
    }
    
    @Override
    public ListScanResult<Object> decode(final List<Object> parts, final State state) {
        final List<Object> values = parts.get(1);
        for (int i = 1; i < values.size(); ++i) {
            values.remove(i);
        }
        return new ListScanResult<Object>(parts.get(0), values);
    }
}
