// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xc_libs.redis.jedis.timeseries;

import java.util.Map;
import me.yic.xc_libs.redis.jedis.util.KeyValue;

public class TSKeyValue<V> extends KeyValue<String, V>
{
    private final Map<String, String> labels;
    
    public TSKeyValue(final String key, final Map<String, String> labels, final V value) {
        super(key, value);
        this.labels = labels;
    }
    
    public Map<String, String> getLabels() {
        return this.labels;
    }
}
