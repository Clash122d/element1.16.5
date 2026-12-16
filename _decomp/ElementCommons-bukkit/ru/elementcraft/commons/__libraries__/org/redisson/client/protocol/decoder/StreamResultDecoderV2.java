// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.decoder;

import java.util.Iterator;
import java.util.LinkedHashMap;
import ru.elementcraft.commons.__libraries__.org.redisson.api.StreamMessageId;
import java.util.Map;
import java.util.HashMap;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.StringCodec;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.Decoder;
import ru.elementcraft.commons.__libraries__.org.redisson.client.handler.State;
import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.Codec;

public class StreamResultDecoderV2 implements MultiDecoder<Object>
{
    private final boolean firstResult;
    
    public StreamResultDecoderV2(final boolean firstResult) {
        this.firstResult = firstResult;
    }
    
    @Override
    public Decoder<Object> getDecoder(final Codec codec, final int paramNum, final State state, final long size) {
        return StringCodec.INSTANCE.getValueDecoder();
    }
    
    @Override
    public Object decode(final List<Object> parts, final State state) {
        final List<Object> list = parts;
        final Map<String, Map<StreamMessageId, Map<Object, Object>>> result = new HashMap<String, Map<StreamMessageId, Map<Object, Object>>>();
        for (int i = 0; i < list.size(); i += 2) {
            final String name = list.get(i);
            final List<List<Object>> streamEntries = list.get(i + 1);
            if (!streamEntries.isEmpty()) {
                final Map<StreamMessageId, Map<Object, Object>> ee = new LinkedHashMap<StreamMessageId, Map<Object, Object>>();
                result.put(name, ee);
                for (final List<Object> se : streamEntries) {
                    ee.put(se.get(0), se.get(1));
                }
                if (this.firstResult) {
                    return ee;
                }
            }
        }
        return result;
    }
}
