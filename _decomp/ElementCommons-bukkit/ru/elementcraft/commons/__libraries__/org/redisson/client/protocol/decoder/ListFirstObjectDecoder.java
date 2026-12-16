// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.decoder;

import java.util.List;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.Decoder;
import ru.elementcraft.commons.__libraries__.org.redisson.client.handler.State;
import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.Codec;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.convertor.Convertor;

public class ListFirstObjectDecoder implements MultiDecoder<Object>
{
    private MultiDecoder<Object> inner;
    private Convertor<?> convertor;
    
    public ListFirstObjectDecoder() {
        this((Convertor<?>)null);
    }
    
    public ListFirstObjectDecoder(final Convertor<?> convertor) {
        this.convertor = convertor;
    }
    
    public ListFirstObjectDecoder(final MultiDecoder<Object> inner) {
        this.inner = inner;
    }
    
    @Override
    public Decoder<Object> getDecoder(final Codec codec, final int paramNum, final State state, final long size) {
        if (this.inner != null) {
            return this.inner.getDecoder(codec, paramNum, state, size);
        }
        return super.getDecoder(codec, paramNum, state, size);
    }
    
    @Override
    public Object decode(List<Object> parts, final State state) {
        if (this.inner != null) {
            parts = this.inner.decode(parts, state);
        }
        if (!parts.isEmpty()) {
            return parts.get(0);
        }
        if (this.convertor != null) {
            return this.convertor.convert(null);
        }
        return null;
    }
}
