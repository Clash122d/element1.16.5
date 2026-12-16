// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.decoder;

import java.util.Iterator;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.redisson.api.search.query.Document;
import java.util.ArrayList;
import java.util.HashMap;
import ru.elementcraft.commons.__libraries__.org.redisson.api.search.query.SearchResult;
import java.util.Collections;
import ru.elementcraft.commons.__libraries__.org.redisson.client.handler.State;
import java.util.List;

public class SearchResultDecoderV2 implements MultiDecoder<Object>
{
    @Override
    public Object decode(final List<Object> parts, final State state) {
        if (parts.isEmpty()) {
            return new SearchResult(0L, Collections.emptyList());
        }
        final Map<String, Object> m = new HashMap<String, Object>();
        for (int i = 0; i < parts.size(); ++i) {
            if (i % 2 != 0) {
                m.put(parts.get(i - 1).toString(), parts.get(i));
            }
        }
        final List<Document> docs = new ArrayList<Document>();
        final List<Map<String, Object>> results = m.get("results");
        for (final Map<String, Object> result : results) {
            final String id = result.get("id");
            final Map<String, Object> attrs = result.get("extra_attributes");
            docs.add(new Document(id, attrs));
        }
        final Long total = m.get("total_results");
        return new SearchResult(total, docs);
    }
}
