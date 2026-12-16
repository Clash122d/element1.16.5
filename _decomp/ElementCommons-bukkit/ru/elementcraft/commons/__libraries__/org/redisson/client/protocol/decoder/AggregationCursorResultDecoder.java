// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.decoder;

import java.util.Map;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.org.redisson.api.search.aggregate.AggregationResult;
import java.util.Collections;
import ru.elementcraft.commons.__libraries__.org.redisson.client.handler.State;
import java.util.List;

public class AggregationCursorResultDecoder implements MultiDecoder<Object>
{
    @Override
    public Object decode(final List<Object> parts, final State state) {
        if (parts.isEmpty()) {
            return new AggregationResult(0L, Collections.emptyList(), -1L);
        }
        final List<Object> list = parts.get(0);
        final long total = list.get(0);
        final List<Map<String, Object>> docs = new ArrayList<Map<String, Object>>();
        if (total > 0L) {
            for (int i = 1; i < list.size(); ++i) {
                final Map<String, Object> attrs = list.get(i);
                docs.add(attrs);
            }
        }
        final long cursorId = parts.get(1);
        return new AggregationResult(total, docs, cursorId);
    }
}
