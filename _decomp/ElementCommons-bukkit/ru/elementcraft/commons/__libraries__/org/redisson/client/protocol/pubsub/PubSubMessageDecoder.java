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

public class PubSubMessageDecoder implements MultiDecoder<Object>
{
    private final Decoder<Object> decoder;
    
    public PubSubMessageDecoder(final Decoder<Object> decoder) {
        this.decoder = decoder;
    }
    
    @Override
    public Decoder<Object> getDecoder(final Codec codec, final int paramNum, final State state, final long size) {
        return this.decoder;
    }
    
    @Override
    public PubSubMessage decode(final List<Object> parts, final State state) {
        final ChannelName name = new ChannelName(parts.get(1));
        return new PubSubMessage(name, parts.get(2));
    }
}
