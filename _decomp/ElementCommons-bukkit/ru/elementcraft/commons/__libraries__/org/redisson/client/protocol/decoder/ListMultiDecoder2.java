// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.decoder;

import java.util.List;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.Decoder;
import ru.elementcraft.commons.__libraries__.org.redisson.client.handler.State;
import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.Codec;

public class ListMultiDecoder2<T> implements MultiDecoder<Object>
{
    private final MultiDecoder<?>[] decoders;
    
    public ListMultiDecoder2(final MultiDecoder<?>... decoders) {
        this.decoders = decoders;
    }
    
    @Override
    public Decoder<Object> getDecoder(final Codec codec, final int paramNum, final State state, final long size) {
        final int index = state.getLevel();
        return this.decoders[index].getDecoder(codec, paramNum, state, size);
    }
    
    @Override
    public Object decode(final List<Object> parts, final State state) {
        final int index = state.getLevel();
        return this.decoders[index].decode(parts, state);
    }
}
