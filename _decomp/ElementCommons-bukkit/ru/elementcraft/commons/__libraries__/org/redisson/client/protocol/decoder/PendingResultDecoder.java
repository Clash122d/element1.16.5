// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.decoder;

import java.util.Iterator;
import java.util.Map;
import java.util.LinkedHashMap;
import ru.elementcraft.commons.__libraries__.org.redisson.api.StreamMessageId;
import ru.elementcraft.commons.__libraries__.org.redisson.api.PendingResult;
import java.util.Collections;
import ru.elementcraft.commons.__libraries__.org.redisson.client.handler.State;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.convertor.StreamIdConvertor;

public class PendingResultDecoder implements MultiDecoder<Object>
{
    private final StreamIdConvertor convertor;
    
    public PendingResultDecoder() {
        this.convertor = new StreamIdConvertor();
    }
    
    @Override
    public Object decode(final List<Object> parts, final State state) {
        if (parts.isEmpty()) {
            return null;
        }
        final List<List<String>> customerParts = parts.get(3);
        if (customerParts.isEmpty()) {
            return new PendingResult(0L, null, null, Collections.emptyMap());
        }
        final Map<String, Long> consumerNames = new LinkedHashMap<String, Long>();
        for (final List<String> mapping : customerParts) {
            consumerNames.put(mapping.get(0), Long.valueOf(mapping.get(1)));
        }
        return new PendingResult(parts.get(0), this.convertor.convert(parts.get(1)), this.convertor.convert(parts.get(2)), consumerNames);
    }
}
