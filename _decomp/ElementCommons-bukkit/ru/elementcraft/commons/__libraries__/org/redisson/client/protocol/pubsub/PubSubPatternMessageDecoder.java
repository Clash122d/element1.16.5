// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.pubsub;

import ru.elementcraft.commons.__libraries__.org.redisson.client.ChannelName;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.redisson.client.handler.State;
import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.Codec;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.Decoder;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.decoder.MultiDecoder;

public class PubSubPatternMessageDecoder implements MultiDecoder<Object>
{
    private final Decoder<Object> decoder;
    
    public PubSubPatternMessageDecoder(final Decoder<Object> decoder) {
        this.decoder = decoder;
    }
    
    @Override
    public Decoder<Object> getDecoder(final Codec codec, final int paramNum, final State state, final long size) {
        return this.decoder;
    }
    
    @Override
    public PubSubPatternMessage decode(final List<Object> parts, final State state) {
        final ChannelName patternName = new ChannelName(parts.get(1));
        final ChannelName name = new ChannelName(parts.get(2));
        return new PubSubPatternMessage(patternName, name, parts.get(3));
    }
}
