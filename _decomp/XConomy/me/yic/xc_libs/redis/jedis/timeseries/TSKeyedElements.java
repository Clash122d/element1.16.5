// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xc_libs.redis.jedis.timeseries;

import java.util.Map;
import java.util.List;

public class TSKeyedElements extends TSKeyValue<List<TSElement>>
{
    public TSKeyedElements(final String key, final Map<String, String> labels, final List<TSElement> elements) {
        super(key, labels, elements);
    }
}
