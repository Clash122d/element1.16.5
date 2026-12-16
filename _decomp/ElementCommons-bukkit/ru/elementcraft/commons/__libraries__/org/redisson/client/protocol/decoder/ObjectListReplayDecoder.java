// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.decoder;

import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.Codec;
import java.util.Collections;
import ru.elementcraft.commons.__libraries__.org.redisson.client.handler.State;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.Decoder;
import java.util.List;

public class ObjectListReplayDecoder<T> implements MultiDecoder<List<T>>
{
    private final Decoder<Object> decoder;
    private final boolean reverse;
    
    public ObjectListReplayDecoder() {
        this(false);
    }
    
    public ObjectListReplayDecoder(final boolean reverse) {
        this(reverse, null);
    }
    
    public ObjectListReplayDecoder(final boolean reverse, final Decoder<Object> decoder) {
        this.reverse = reverse;
        this.decoder = decoder;
    }
    
    @Override
    public List<T> decode(final List<Object> parts, final State state) {
        if (this.reverse) {
            Collections.reverse(parts);
        }
        return (List<T>)parts;
    }
    
    @Override
    public Decoder<Object> getDecoder(final Codec codec, final int paramNum, final State state, final long size) {
        if (this.decoder != null) {
            return this.decoder;
        }
        return super.getDecoder(codec, paramNum, state, size);
    }
}
