// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.decoder;

import java.util.List;
import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.DoubleCodec;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.Decoder;
import ru.elementcraft.commons.__libraries__.org.redisson.client.handler.State;
import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.Codec;
import ru.elementcraft.commons.__libraries__.org.redisson.api.GeoPosition;

public class GeoPositionDecoder implements MultiDecoder<GeoPosition>
{
    @Override
    public Decoder<Object> getDecoder(final Codec codec, final int paramNum, final State state, final long size) {
        return DoubleCodec.INSTANCE.getValueDecoder();
    }
    
    @Override
    public GeoPosition decode(final List<Object> parts, final State state) {
        if (parts.isEmpty()) {
            return null;
        }
        final Double longitude = parts.get(0);
        final Double latitude = parts.get(1);
        return new GeoPosition(longitude, latitude);
    }
}
