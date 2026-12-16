// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.decoder;

import ru.elementcraft.commons.__libraries__.org.redisson.api.search.aggregate.AggregationResult;
import java.util.Map;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.org.redisson.client.handler.State;
import java.util.List;

public class AggregationResultDecoder implements MultiDecoder<Object>
{
    @Override
    public Object decode(final List<Object> parts, final State state) {
        if (parts.isEmpty()) {
            return null;
        }
        final long total = parts.get(0);
        final List<Map<String, Object>> docs = new ArrayList<Map<String, Object>>();
        if (total > 0L) {
            for (int i = 1; i < parts.size(); ++i) {
                final Map<String, Object> attrs = parts.get(i);
                docs.add(attrs);
            }
        }
        return new AggregationResult(total, docs);
    }
}
