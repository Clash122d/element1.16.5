// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.decoder;

import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.StringCodec;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.Decoder;
import ru.elementcraft.commons.__libraries__.org.redisson.client.handler.State;
import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.Codec;

public class AggregationEntryDecoder extends ObjectMapReplayDecoder
{
    private final Codec codec;
    private final int reducers;
    
    public AggregationEntryDecoder(final Codec codec, final int reducers) {
        this.codec = codec;
        this.reducers = reducers * 2;
    }
    
    @Override
    public Decoder<Object> getDecoder(final Codec codec, final int paramNum, final State state, final long size) {
        if (this.reducers > 0 && paramNum >= size - this.reducers) {
            return StringCodec.INSTANCE.getValueDecoder();
        }
        if (paramNum % 2 != 0) {
            return this.codec.getMapValueDecoder();
        }
        return StringCodec.INSTANCE.getValueDecoder();
    }
}
