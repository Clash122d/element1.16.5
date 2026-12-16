// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.decoder;

import java.util.List;
import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.StringCodec;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.Decoder;
import ru.elementcraft.commons.__libraries__.org.redisson.client.handler.State;
import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.Codec;
import ru.elementcraft.commons.__libraries__.org.redisson.misc.RedisURI;

public class RedisURIDecoder implements MultiDecoder<RedisURI>
{
    private final String scheme;
    
    public RedisURIDecoder(final String scheme) {
        this.scheme = scheme;
    }
    
    @Override
    public Decoder<Object> getDecoder(final Codec codec, final int paramNum, final State state, final long size) {
        return StringCodec.INSTANCE.getValueDecoder();
    }
    
    @Override
    public RedisURI decode(final List<Object> parts, final State state) {
        if (parts.isEmpty()) {
            return null;
        }
        return new RedisURI(this.scheme, parts.get(0), Integer.valueOf(parts.get(1)));
    }
}
