// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.decoder;

import java.util.Map;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.Decoder;
import ru.elementcraft.commons.__libraries__.org.redisson.client.handler.State;
import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.Codec;

public class ObjectMapDecoder implements MultiDecoder<Object>
{
    private final boolean decodeList;
    
    public ObjectMapDecoder(final boolean decodeList) {
        this.decodeList = decodeList;
    }
    
    @Override
    public Decoder<Object> getDecoder(final Codec codec, final int paramNum, final State state, final long size) {
        if (state.getValue() != null && state.getValue()) {
            return codec.getMapKeyDecoder();
        }
        if (paramNum % 2 == 0) {
            return codec.getMapKeyDecoder();
        }
        return codec.getMapValueDecoder();
    }
    
    @Override
    public Object decode(final List<Object> parts, final State state) {
        if (this.decodeList && state.getValue() != null && state.getValue()) {
            return parts;
        }
        final Map<Object, Object> result = MultiDecoder.newLinkedHashMap(parts.size() / 2);
        for (int i = 0; i < parts.size(); ++i) {
            if (i % 2 != 0) {
                result.put(parts.get(i - 1), parts.get(i));
            }
        }
        state.setValue(true);
        return result;
    }
}
