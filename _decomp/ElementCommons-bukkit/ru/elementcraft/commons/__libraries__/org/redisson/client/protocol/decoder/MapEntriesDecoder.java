// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.decoder;

import java.util.List;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.Decoder;
import ru.elementcraft.commons.__libraries__.org.redisson.client.handler.State;
import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.Codec;

public class MapEntriesDecoder<T> implements MultiDecoder<Object>
{
    private final MultiDecoder<Object> decoder;
    
    public MapEntriesDecoder(final MultiDecoder<Object> decoder) {
        this.decoder = decoder;
    }
    
    public MapEntriesDecoder() {
        this(null);
    }
    
    @Override
    public Decoder<Object> getDecoder(final Codec codec, final int paramNum, final State state, final long size) {
        if (paramNum % 2 != 0) {
            return codec.getMapValueDecoder();
        }
        return codec.getMapKeyDecoder();
    }
    
    @Override
    public T decode(final List<Object> parts, final State state) {
        return (T)this.decoder.decode(parts, state);
    }
}
