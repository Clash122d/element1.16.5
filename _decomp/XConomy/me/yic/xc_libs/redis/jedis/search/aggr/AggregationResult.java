// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xc_libs.redis.jedis.search.aggr;

import me.yic.xc_libs.redis.jedis.exceptions.JedisDataException;
import java.util.HashMap;
import java.util.ArrayList;
import java.util.Map;
import java.util.List;

public class AggregationResult
{
    @Deprecated
    public final long totalResults;
    private final List<Map<String, Object>> results;
    private long cursorId;
    
    public AggregationResult(final Object resp, final long cursorId) {
        this(resp);
        this.cursorId = cursorId;
    }
    
    public AggregationResult(final Object resp) {
        this.results = new ArrayList<Map<String, Object>>();
        this.cursorId = -1L;
        final List<Object> list = (List<Object>)resp;
        this.totalResults = list.get(0);
        for (int i = 1; i < list.size(); ++i) {
            final List<Object> raw = list.get(i);
            final Map<String, Object> cur = new HashMap<String, Object>();
            for (int j = 0; j < raw.size(); j += 2) {
                final Object r = raw.get(j);
                if (r instanceof JedisDataException) {
                    throw (JedisDataException)r;
                }
                cur.put(new String((byte[])r), raw.get(j + 1));
            }
            this.results.add(cur);
        }
    }
    
    public long getTotalResults() {
        return this.totalResults;
    }
    
    public List<Map<String, Object>> getResults() {
        return this.results;
    }
    
    public Row getRow(final int index) {
        if (index >= this.results.size()) {
            return null;
        }
        return new Row(this.results.get(index));
    }
    
    public long getCursorId() {
        return this.cursorId;
    }
}
