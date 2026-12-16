// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.decoder;

import java.util.List;
import java.util.Optional;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.Decoder;
import ru.elementcraft.commons.__libraries__.org.redisson.client.handler.State;
import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.Codec;
import java.util.Map;

public class ObjectMapReplayDecoder<K, V> implements MultiDecoder<Map<K, V>>
{
    private boolean swapKeyValue;
    private final Codec codec;
    
    public ObjectMapReplayDecoder(final Codec codec) {
        this.codec = codec;
    }
    
    public ObjectMapReplayDecoder() {
        this(null);
    }
    
    public ObjectMapReplayDecoder(final boolean swapKeyValue, final Codec codec) {
        this.swapKeyValue = swapKeyValue;
        this.codec = codec;
    }
    
    @Override
    public Decoder<Object> getDecoder(final Codec codec, final int paramNum, final State state, final long size) {
        final Codec c = Optional.ofNullable(this.codec).orElse(codec);
        if (paramNum % 2 != 0) {
            return c.getMapValueDecoder();
        }
        return c.getMapKeyDecoder();
    }
    
    @Override
    public Map<K, V> decode(final List<Object> parts, final State state) {
        final Map<K, V> result = (Map<K, V>)MultiDecoder.newLinkedHashMap(parts.size() / 2);
        for (int i = 0; i < parts.size(); ++i) {
            if (i % 2 != 0) {
                if (this.swapKeyValue) {
                    result.put((K)parts.get(i), (V)parts.get(i - 1));
                }
                else {
                    result.put((K)parts.get(i - 1), (V)parts.get(i));
                }
            }
        }
        return result;
    }
}
