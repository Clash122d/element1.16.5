// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.decoder;

import java.util.List;
import ru.elementcraft.commons.__libraries__.org.redisson.client.handler.State;
import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.Codec;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.Decoder;

public class ObjectDecoder<T> implements MultiDecoder<Object>
{
    private final Decoder<T> decoder;
    
    public ObjectDecoder(final Decoder<T> decoder) {
        this.decoder = decoder;
    }
    
    @Override
    public Decoder<Object> getDecoder(final Codec codec, final int paramNum, final State state, final long size) {
        return (Decoder<Object>)this.decoder;
    }
    
    @Override
    public Object decode(final List<Object> parts, final State state) {
        return parts;
    }
}
