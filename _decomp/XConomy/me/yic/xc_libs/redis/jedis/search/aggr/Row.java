// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xc_libs.redis.jedis.search.aggr;

import java.util.Map;

public class Row
{
    private final Map<String, Object> fields;
    
    public Row(final Map<String, Object> fields) {
        this.fields = fields;
    }
    
    public boolean containsKey(final String key) {
        return this.fields.containsKey(key);
    }
    
    public String getString(final String key) {
        if (!this.containsKey(key)) {
            return "";
        }
        return new String(this.fields.get(key));
    }
    
    public long getLong(final String key) {
        if (!this.containsKey(key)) {
            return 0L;
        }
        return Long.parseLong(this.getString(key));
    }
    
    public double getDouble(final String key) {
        if (!this.containsKey(key)) {
            return 0.0;
        }
        return Double.parseDouble(this.getString(key));
    }
}
