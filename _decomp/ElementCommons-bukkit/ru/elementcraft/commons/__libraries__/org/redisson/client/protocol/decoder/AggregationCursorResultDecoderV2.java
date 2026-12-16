// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.decoder;

import java.util.Iterator;
import java.util.Map;
import java.util.ArrayList;
import java.util.HashMap;
import ru.elementcraft.commons.__libraries__.org.redisson.api.search.aggregate.AggregationResult;
import java.util.Collections;
import ru.elementcraft.commons.__libraries__.org.redisson.client.handler.State;
import java.util.List;

public class AggregationCursorResultDecoderV2 implements MultiDecoder<Object>
{
    @Override
    public Object decode(final List<Object> parts, final State state) {
        if (parts.isEmpty()) {
            return new AggregationResult(0L, Collections.emptyList(), -1L);
        }
        final List<Object> attrs = parts.get(0);
        final Map<String, Object> m = new HashMap<String, Object>();
        for (int i = 0; i < attrs.size(); ++i) {
            if (i % 2 != 0) {
                m.put(attrs.get(i - 1).toString(), attrs.get(i));
            }
        }
        final List<Map<String, Object>> docs = new ArrayList<Map<String, Object>>();
        final List<Map<String, Object>> results = m.get("results");
        for (final Map<String, Object> result : results) {
            final Map<String, Object> map = result.get("extra_attributes");
            docs.add(map);
        }
        final Long total = m.get("total_results");
        final long cursorId = parts.get(1);
        return new AggregationResult(total, docs, cursorId);
    }
}
