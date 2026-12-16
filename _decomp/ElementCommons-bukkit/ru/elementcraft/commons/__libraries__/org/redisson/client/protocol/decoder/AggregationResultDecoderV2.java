// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.decoder;

import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.redisson.api.search.aggregate.AggregationResult;
import java.util.Map;
import java.util.ArrayList;
import java.util.HashMap;
import ru.elementcraft.commons.__libraries__.org.redisson.client.handler.State;
import java.util.List;

public class AggregationResultDecoderV2 implements MultiDecoder<Object>
{
    @Override
    public Object decode(final List<Object> parts, final State state) {
        if (parts.isEmpty()) {
            return null;
        }
        final Map<String, Object> m = new HashMap<String, Object>();
        for (int i = 0; i < parts.size(); ++i) {
            if (i % 2 != 0) {
                m.put(parts.get(i - 1).toString(), parts.get(i));
            }
        }
        final List<Map<String, Object>> docs = new ArrayList<Map<String, Object>>();
        final List<Map<String, Object>> results = m.get("results");
        for (final Map<String, Object> result : results) {
            final Map<String, Object> attrs = result.get("extra_attributes");
            docs.add(attrs);
        }
        final Long total = m.get("total_results");
        return new AggregationResult(total, docs);
    }
}
