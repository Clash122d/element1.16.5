// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.decoder;

import java.util.List;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.Decoder;
import ru.elementcraft.commons.__libraries__.org.redisson.client.handler.State;
import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.Codec;

public class MapKeyDecoder<T> implements MultiDecoder<Object>
{
    private final MultiDecoder<Object> decoder;
    
    public MapKeyDecoder(final MultiDecoder<Object> decoder) {
        this.decoder = decoder;
    }
    
    @Override
    public Decoder<Object> getDecoder(final Codec codec, final int paramNum, final State state, final long size) {
        return codec.getMapKeyDecoder();
    }
    
    @Override
    public T decode(final List<Object> parts, final State state) {
        return (T)this.decoder.decode(parts, state);
    }
}
