// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.decoder;

import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.StringCodec;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.Decoder;
import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.Codec;
import ru.elementcraft.commons.__libraries__.org.redisson.client.handler.State;
import java.util.List;

public class MapCacheKeyScanResultDecoder implements MultiDecoder<MapCacheKeyScanResult<Object>>
{
    @Override
    public MapCacheKeyScanResult<Object> decode(final List<Object> parts, final State state) {
        final String pos = parts.get(0);
        final List<Object> values = parts.get(1);
        final List<Object> idleKeys = parts.get(2);
        return new MapCacheKeyScanResult<Object>(pos, values, idleKeys);
    }
    
    @Override
    public Decoder<Object> getDecoder(final Codec codec, final int paramNum, final State state, final long size) {
        return StringCodec.INSTANCE.getValueDecoder();
    }
}
