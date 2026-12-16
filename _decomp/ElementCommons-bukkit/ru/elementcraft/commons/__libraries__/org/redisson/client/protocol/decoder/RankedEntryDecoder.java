// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.decoder;

import java.util.List;
import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.LongCodec;
import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.DoubleCodec;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.Decoder;
import ru.elementcraft.commons.__libraries__.org.redisson.client.handler.State;
import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.Codec;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.RankedEntry;

public class RankedEntryDecoder implements MultiDecoder<RankedEntry<?>>
{
    @Override
    public Decoder<Object> getDecoder(final Codec codec, final int paramNum, final State state, final long size) {
        if (paramNum % 2 != 0) {
            return DoubleCodec.INSTANCE.getValueDecoder();
        }
        return LongCodec.INSTANCE.getValueDecoder();
    }
    
    @Override
    public RankedEntry<?> decode(final List<Object> parts, final State state) {
        if (parts.isEmpty()) {
            return null;
        }
        return new RankedEntry<Object>(parts.get(0).intValue(), parts.get(1));
    }
}
