// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.decoder;

import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.redisson.api.search.query.Document;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.org.redisson.api.search.query.SearchResult;
import java.util.Collections;
import ru.elementcraft.commons.__libraries__.org.redisson.client.handler.State;
import java.util.List;

public class SearchResultDecoder implements MultiDecoder<Object>
{
    @Override
    public Object decode(final List<Object> parts, final State state) {
        if (parts.isEmpty()) {
            return new SearchResult(0L, Collections.emptyList());
        }
        final Long total = parts.get(0);
        final List<Document> docs = new ArrayList<Document>();
        if (total > 0L) {
            for (int i = 1; i < parts.size(); ++i) {
                final String id = parts.get(i);
                if (i + 1 < parts.size() && parts.get(i + 1) instanceof Map) {
                    final Map<String, Object> attrs = parts.get(++i);
                    docs.add(new Document(id, attrs));
                }
                else {
                    docs.add(new Document(id));
                }
            }
        }
        return new SearchResult(total, docs);
    }
}
