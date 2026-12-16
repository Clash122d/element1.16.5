// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.decoder;

import java.util.List;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.Decoder;
import ru.elementcraft.commons.__libraries__.org.redisson.client.handler.State;
import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.Codec;

public class MapValueDecoder<T> implements MultiDecoder<Object>
{
    private final MultiDecoder<Object> decoder;
    
    public MapValueDecoder(final MultiDecoder<Object> decoder) {
        this.decoder = decoder;
    }
    
    public MapValueDecoder() {
        this(null);
    }
    
    @Override
    public Decoder<Object> getDecoder(final Codec codec, final int paramNum, final State state, final long size) {
        return codec.getMapValueDecoder();
    }
    
    @Override
    public T decode(final List<Object> parts, final State state) {
        if (this.decoder != null) {
            return (T)this.decoder.decode(parts, state);
        }
        return (T)parts;
    }
}
