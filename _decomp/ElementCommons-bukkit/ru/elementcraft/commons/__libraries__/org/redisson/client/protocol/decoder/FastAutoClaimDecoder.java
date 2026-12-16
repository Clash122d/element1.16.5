// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.decoder;

import ru.elementcraft.commons.__libraries__.org.redisson.api.StreamMessageId;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.Decoder;
import ru.elementcraft.commons.__libraries__.org.redisson.client.handler.State;
import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.Codec;
import ru.elementcraft.commons.__libraries__.org.redisson.api.FastAutoClaimResult;

public class FastAutoClaimDecoder implements MultiDecoder<FastAutoClaimResult>
{
    @Override
    public Decoder<Object> getDecoder(final Codec codec, final int paramNum, final State state, final long size) {
        return new StreamIdDecoder();
    }
    
    @Override
    public FastAutoClaimResult decode(final List<Object> parts, final State state) {
        return new FastAutoClaimResult(parts.get(0), parts.get(1));
    }
}
