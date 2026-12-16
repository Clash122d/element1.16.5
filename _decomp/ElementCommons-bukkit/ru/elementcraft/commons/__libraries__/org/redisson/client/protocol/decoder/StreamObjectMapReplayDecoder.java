// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.decoder;

import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.Codec;
import java.util.LinkedHashMap;
import java.util.Collections;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.redisson.client.handler.State;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.Decoder;

public class StreamObjectMapReplayDecoder extends ObjectMapReplayDecoder<Object, Object>
{
    private Decoder<Object> codec;
    
    public StreamObjectMapReplayDecoder() {
    }
    
    public StreamObjectMapReplayDecoder(final Decoder<Object> codec) {
        this.codec = codec;
    }
    
    @Override
    public Map<Object, Object> decode(final List<Object> parts, final State state) {
        if (parts.isEmpty() || parts.get(0) == null || (parts.get(0) instanceof List && parts.get(0).isEmpty())) {
            parts.clear();
            return Collections.emptyMap();
        }
        if (parts.get(0) instanceof Map) {
            final Map<Object, Object> result = new LinkedHashMap<Object, Object>(parts.size());
            for (int i = 0; i < parts.size(); ++i) {
                result.putAll(parts.get(i));
            }
            return result;
        }
        return super.decode(parts, state);
    }
    
    @Override
    public Decoder<Object> getDecoder(final Codec codec, final int paramNum, final State state, final long size) {
        if (this.codec != null) {
            return this.codec;
        }
        return super.getDecoder(codec, paramNum, state, size);
    }
}
