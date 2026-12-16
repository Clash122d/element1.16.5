// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.decoder;

import java.util.List;
import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.StringCodec;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.Decoder;
import ru.elementcraft.commons.__libraries__.org.redisson.client.handler.State;
import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.Codec;

public class ListObjectDecoder<T> implements MultiDecoder<T>
{
    private final int index;
    
    public ListObjectDecoder(final int index) {
        this.index = index;
    }
    
    @Override
    public Decoder<Object> getDecoder(final Codec codec, final int paramNum, final State state, final long size) {
        if (paramNum == 0) {
            return StringCodec.INSTANCE.getValueDecoder();
        }
        return super.getDecoder(codec, paramNum, state, size);
    }
    
    @Override
    public T decode(final List<Object> parts, final State state) {
        if (parts.isEmpty()) {
            return null;
        }
        return (T)parts.get(this.index);
    }
}
