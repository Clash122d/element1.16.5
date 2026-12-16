// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api.search.aggregate;

import java.util.Map;
import java.util.List;

public final class AggregationResult
{
    private final long total;
    private final List<Map<String, Object>> attributes;
    private long cursorId;
    
    public AggregationResult(final long total, final List<Map<String, Object>> attributes) {
        this.cursorId = -1L;
        this.total = total;
        this.attributes = attributes;
    }
    
    public AggregationResult(final long total, final List<Map<String, Object>> attributes, final long cursorId) {
        this.cursorId = -1L;
        this.total = total;
        this.attributes = attributes;
        this.cursorId = cursorId;
    }
    
    public long getCursorId() {
        return this.cursorId;
    }
    
    public long getTotal() {
        return this.total;
    }
    
    public List<Map<String, Object>> getAttributes() {
        return this.attributes;
    }
}
